package p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Constructor;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$constructors$2 extends C4446q implements l<Constructor<?>, ReflectJavaConstructor> {
    public static final ReflectJavaClass$constructors$2 INSTANCE = new ReflectJavaClass$constructors$2();

    ReflectJavaClass$constructors$2() {
        super(1, ReflectJavaConstructor.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
    }

    @Override // Ka.l
    public final ReflectJavaConstructor invoke(Constructor<?> p10) {
        C4448t.f(p10, "p0");
        return new ReflectJavaConstructor(p10);
    }
}
