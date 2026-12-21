package p246sa;

import Ea.b;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: ScanType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\u0005j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lsa/f;", "", "<init>", "(Ljava/lang/String;I)V", "", "b", "()Z", "isLimitedTicketType", "a", "c", "d", "e", "f", "g", "h", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum f {
    TPS,
    ENTRY_REQUEST,
    FASTPASS,
    PREMIER_ACCESS,
    TICKET_LINK,
    PRIORITY_PASS,
    MOBILE_ORDER,
    MOBILE_ORDER_PARK;


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f51653j = b.a(a());

    /* JADX INFO: compiled from: ScanType.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51654a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.FASTPASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.PRIORITY_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f51654a = iArr;
        }
    }

    public final boolean b() {
        int i10 = a.f51654a[ordinal()];
        return i10 == 1 || i10 == 2;
    }
}
