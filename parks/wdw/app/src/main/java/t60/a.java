package t60;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.disney.wdpro.reservations_linking_ui.fragment.j;
import com.disney.wdpro.support.activities.k;

/* JADX INFO: loaded from: classes26.dex */
public class a extends k implements j.d {

    /* JADX INFO: renamed from: t60.a$a, reason: collision with other inner class name */
    public interface InterfaceC0022a {
        void t();
    }

    private InterfaceC0022a i1() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        InterfaceC0022a interfaceC0022a = null;
        if (supportFragmentManager.F0() != null) {
            for (Fragment fragment : supportFragmentManager.F0()) {
                if ((fragment instanceof InterfaceC0022a) && fragment.isResumed()) {
                    interfaceC0022a = (InterfaceC0022a) fragment;
                }
            }
        }
        return interfaceC0022a;
    }

    @Override // com.disney.wdpro.reservations_linking_ui.fragment.j.d
    public void c(String str) {
        setTitle(str);
        getSnowballHeader().getHeaderViewTitle().setFocusable(true);
    }

    protected void trackDismiss() {
        InterfaceC0022a interfaceC0022aI1 = i1();
        if (interfaceC0022aI1 != null) {
            interfaceC0022aI1.t();
        }
    }
}
