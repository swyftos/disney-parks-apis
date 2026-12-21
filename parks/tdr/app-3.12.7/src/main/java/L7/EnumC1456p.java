package L7;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: L7.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassNonStandardType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"LL7/p;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EnumC1456p {
    TODAY_FASTPASS("TODAY_FASTPASS"),
    FUTURE_FASTPASS("FUTURE_FASTPASS"),
    RECOVERY_FASTPASS("RECOVERY_FASTPASS"),
    RECOVERY_STANDBY_PASS("RECOVERY_STANDBY_PASS"),
    RECOVERY_PRIORITY_PASS("RECOVERY_PRIORITY_PASS"),
    RDS("RDS"),
    LRT("LRT"),
    DAS("DAS"),
    ENTRY_REQUEST("ENTRY_REQUEST"),
    TODAY_PREMIER_ACCESS("TODAY_PREMIER_ACCESS"),
    FUTURE_PREMIER_ACCESS("FUTURE_PREMIER_ACCESS"),
    TODAY_PREMIER_ACCESS_AND_REFUND("TODAY_PREMIER_ACCESS_AND_REFUND"),
    FUTURE_PREMIER_ACCESS_AND_REFUND("FUTURE_PREMIER_ACCESS_AND_REFUND"),
    REFUND("REFUND"),
    REFUND_ENTERTAINMENT("REFUND_ENTERTAINMENT"),
    REFUND_OR_MULTIEXP_UNDECIDED("REFUND_OR_MULTIEXP_UNDECIDED"),
    MULTIEXP_USE_DECIDED("MULTIEXP_USE_DECIDED"),
    REFUND_DECIDED("REFUND_DECIDED");


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f7089u = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    EnumC1456p(String str) {
        this.value = str;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
