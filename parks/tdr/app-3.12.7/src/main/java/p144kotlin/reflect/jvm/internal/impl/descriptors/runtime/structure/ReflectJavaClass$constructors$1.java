package p144kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import Ka.l;
import java.lang.reflect.Member;
import p144kotlin.jvm.internal.C4446q;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
/* synthetic */ class ReflectJavaClass$constructors$1 extends C4446q implements l<Member, Boolean> {
    public static final ReflectJavaClass$constructors$1 INSTANCE = new ReflectJavaClass$constructors$1();

    ReflectJavaClass$constructors$1() {
        super(1, Member.class, "isSynthetic", "isSynthetic()Z", 0);
    }

    @Override // Ka.l
    public final Boolean invoke(Member p10) {
        C4448t.f(p10, "p0");
        return Boolean.valueOf(p10.isSynthetic());
    }
}
