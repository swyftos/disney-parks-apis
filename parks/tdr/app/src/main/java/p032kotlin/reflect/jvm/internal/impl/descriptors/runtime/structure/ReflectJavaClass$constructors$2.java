package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Constructor;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$constructors$2 extends C1344q implements l<Constructor<?>, ReflectJavaConstructor> {
    public static final ReflectJavaClass$constructors$2 INSTANCE = new ReflectJavaClass$constructors$2();

    ReflectJavaClass$constructors$2() {
        super(1, ReflectJavaConstructor.class, "<init>", "<init>(Ljava/lang/reflect/Constructor;)V", 0);
    }

    @Override // Ka.l
    public final ReflectJavaConstructor invoke(Constructor<?> p0) {
        C1346t.f(p0, "p0");
        return new ReflectJavaConstructor(p0);
    }
}
