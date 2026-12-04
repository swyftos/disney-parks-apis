package p032kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Member;
import p032kotlin.jvm.internal.C1344q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$constructors$1 extends C1344q implements l<Member, Boolean> {
    public static final ReflectJavaClass$constructors$1 INSTANCE = new ReflectJavaClass$constructors$1();

    ReflectJavaClass$constructors$1() {
        super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
    }

    @Override // Ka.l
    public final Boolean invoke(Member p0) {
        C1346t.f(p0, "p0");
        return Boolean.valueOf(p0.isSynthetic());
    }
}
