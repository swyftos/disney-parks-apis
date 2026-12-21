package p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Method;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$methods$2 extends C4446q implements l<Method, ReflectJavaMethod> {
    public static final ReflectJavaClass$methods$2 INSTANCE = new ReflectJavaClass$methods$2();

    ReflectJavaClass$methods$2() {
        super(1, ReflectJavaMethod.class, "<init>", "<init>(Ljava/lang/reflect/Method;)V", 0);
    }

    @Override // Ka.l
    public final ReflectJavaMethod invoke(Method p10) {
        C4448t.f(p10, "p0");
        return new ReflectJavaMethod(p10);
    }
}
