package p144kotlin.jvm.internal;

import Qa.d;
import Qa.f;
import Qa.g;
import Qa.j;
import Qa.n;
import Qa.o;
import Qa.q;
import java.util.Collections;
import p144kotlin.reflect.jvm.internal.ReflectionFactoryImpl;

/* JADX INFO: compiled from: Reflection.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final P f47258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d[] f47259b;

    static {
        P p10 = null;
        try {
            p10 = (P) ReflectionFactoryImpl.class.newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (p10 == null) {
            p10 = new P();
        }
        f47258a = p10;
        f47259b = new d[0];
    }

    public static g a(C4445p c4445p) {
        return f47258a.function(c4445p);
    }

    public static d b(Class cls) {
        return f47258a.getOrCreateKotlinClass(cls);
    }

    public static f c(Class cls) {
        return f47258a.getOrCreateKotlinPackage(cls, "");
    }

    public static j d(z zVar) {
        return f47258a.mutableProperty1(zVar);
    }

    public static q e(Class cls) {
        return f47258a.typeOf(b(cls), Collections.EMPTY_LIST, true);
    }

    public static n f(E e10) {
        return f47258a.property0(e10);
    }

    public static o g(G g10) {
        return f47258a.property1(g10);
    }

    public static String h(InterfaceC4444o interfaceC4444o) {
        return f47258a.renderLambdaToString(interfaceC4444o);
    }

    public static String i(AbstractC4450v abstractC4450v) {
        return f47258a.renderLambdaToString(abstractC4450v);
    }

    public static q j(Class cls) {
        return f47258a.typeOf(b(cls), Collections.EMPTY_LIST, false);
    }
}
