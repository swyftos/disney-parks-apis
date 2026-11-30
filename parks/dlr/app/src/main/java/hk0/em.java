package hk0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class em {
    public final /* synthetic */ bn a;

    public em(bn bnVar, bl leaseStatus) {
        Intrinsics.checkNotNullParameter(leaseStatus, "leaseStatus");
        this.a = bnVar;
        qc.b(bnVar.a(), bnVar.b().toString(), Long.valueOf(System.currentTimeMillis()));
    }
}
