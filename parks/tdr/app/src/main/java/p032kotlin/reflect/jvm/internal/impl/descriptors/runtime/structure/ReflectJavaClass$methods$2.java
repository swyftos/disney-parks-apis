package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Method;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$methods$2 extends C1344q implements l<Method, ReflectJavaMethod> {
    public static final ReflectJavaClass$methods$2 INSTANCE = new ReflectJavaClass$methods$2();

    ReflectJavaClass$methods$2() {
        super(1, ReflectJavaMethod.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
    }

    @Override // Ka.l
    public final ReflectJavaMethod invoke(Method p0) {
        C1346t.f(p0, "p0");
        return new ReflectJavaMethod(p0);
    }
}
