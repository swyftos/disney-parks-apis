package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class z9 implements f7 {
    public long a;

    @Override // yj.f7
    public final void a(da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "event");
        if (daVar.a() > this.a) {
            this.a = daVar.a();
        }
    }

    @Override // yj.f7
    public final void a() {
        this.a = 0L;
    }
}
