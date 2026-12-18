package photo;

import java.util.List;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.FactHandle;

public class SilnikRegul {

    private KieContainer kontener;
    private KieSession sesja;
    private PolaczenieGui gui;

    public SilnikRegul(PolaczenieGui gui) {
        this.gui = gui;
        KieServices ks = KieServices.Factory.get();
        kontener = ks.getKieClasspathContainer();
    }

    public void start() {
        if (sesja != null) {
            sesja.dispose();
        }
        gui.wyczyscWszystko();
        sesja = kontener.newKieSession("ksession-rules");
        sesja.setGlobal("gui", gui);
        sesja.fireAllRules();
    }

    public void odpowiedz(List<Object> wybrane) {
        Object pytanie = gui.getPytanie();
        gui.zapiszWybor(wybrane);
        gui.wyczyscPytanie();    

        FactHandle uchwyt = sesja.getFactHandle(pytanie);
        sesja.update(uchwyt, pytanie);
        sesja.fireAllRules();
    }
}
