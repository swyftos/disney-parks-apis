package p032kotlin.jvm.internal;

import Qa.d;
import Qa.f;
import Qa.g;
import Qa.j;
import Qa.n;
import Qa.o;
import Qa.q;
import java.util.Collections;
import p032kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class O {
    private static final P a;
    private static final d[] b;

    static {
        P p = null;
        try {
            p = (P) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (p == null) {
            p = new P();
        }
        a = p;
        b = new d[0];
    }

    public static g a(C1343p c1343p) {
        return a.function(c1343p);
    }

    public static d b(Class cls) {
        return a.getOrCreateKotlinClass(cls);
    }

    public static f c(Class cls) {
        return a.getOrCreateKotlinPackage(cls, "");
    }

    public static j d(z zVar) {
        return a.mutableProperty1(zVar);
    }

    public static q e(Class cls) {
        return a.typeOf(b(cls), Collections.EMPTY_LIST, true);
    }

    public static n f(E e) {
        return a.property0(e);
    }

    public static o g(G g) {
        return a.property1(g);
    }

    public static String h(InterfaceC1342o interfaceC1342o) {
        return a.renderLambdaToString(interfaceC1342o);
    }

    public static String i(AbstractC1348v abstractC1348v) {
        return a.renderLambdaToString(abstractC1348v);
    }

    public static q j(Class cls) {
        return a.typeOf(b(cls), Collections.EMPTY_LIST, false);
    }
}
