package hk0;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class cd extends Lambda implements Function0 {
    public final /* synthetic */ xa l;
    public final /* synthetic */ long p;
    public final /* synthetic */ long q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(xa xaVar, long j, long j2) {
        super(0);
        this.l = xaVar;
        this.p = j;
        this.q = j2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return "Timestamp for " + this.l + " is " + this.p + ", duration is " + this.q;
    }
}
