package p000;

import java.lang.reflect.InvocationTargetException;
import org.slf4j.Logger;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.κκϐκκϐκ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class RunnableC0280 implements Runnable {

    /* JADX INFO: renamed from: ѹ04790479ѹѹѹѹ, reason: contains not printable characters */
    public final /* synthetic */ C0006 f92404790479;

    public RunnableC0280(C0006 c0006) {
        this.f92404790479 = c0006;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Logger unused = this.f92404790479.f39042504250425;
        AbstractC0153 abstractC0153M630464 = C0006.m630464(this.f92404790479);
        this.f92404790479.f290425042504250425 = null;
        try {
            this.f92404790479.f3604250425 = ((Long) Class.forName(C0441.m1559040F040F040F("IUJWSLF\u000fOR\f0UNN>E\u001aBD7>", (char) (C0420.m1522046D046D() ^ 831682824), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)))).getMethod(C0441.m1557040F040F040F040F("u{o}\u007fpn[mhrympg", (char) (C0420.m1522046D046D() ^ 831683008), (char) (C0420.m1522046D046D() ^ 831683024), (char) (C0419.m1520046D046D046D() ^ 402053594)), new Class[0]).invoke(null, new Object[0])).longValue();
            abstractC0153M630464.m826041A041A041A041A041A();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }
}
