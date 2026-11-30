package r80;

import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import javax.inject.Named;
import kotlinx.coroutines.l0;
import qm.r;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements bl0.b<VistaRadialLoader> {
    @Named("ioDispatcher")
    public static void a(VistaRadialLoader vistaRadialLoader, l0 l0Var) {
        vistaRadialLoader.ioDispatcher = l0Var;
    }

    public static void b(VistaRadialLoader vistaRadialLoader, r rVar) {
        vistaRadialLoader.timeTracker = rVar;
    }
}
