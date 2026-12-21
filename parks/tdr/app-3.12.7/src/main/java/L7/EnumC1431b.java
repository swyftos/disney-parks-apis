package L7;

import p144kotlin.Metadata;

/* JADX INFO: renamed from: L7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: APIExecutionScene.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"LL7/b;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getValue", "b", "c", "d", "e", "f", "g", "h", "i", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum EnumC1431b {
    PARTY_GROUP_JOIN_BY_URL_SHARING("PARTY_GROUP_JOIN_BY_URL_SHARING"),
    PARTY_GROUP_JOIN_BY_ENTERING_CODE("PARTY_GROUP_JOIN_BY_ENTERING_CODE"),
    TICKET_SCAN_BY_USING_TODAY("TICKET_SCAN_BY_USING_TODAY"),
    TICKET_SCAN_BY_ANY("TICKET_SCAN_BY_ANY"),
    RIDE_PHOTO_QR_SCAN("RIDE_PHOTO_QR_SCAN"),
    RIDE_PHOTO_OTHER("RIDE_PHOTO_OTHER"),
    GET_CREDITCARD_EMAIL_BY_DPA("GET_CREDITCARD_EMAIL_BY_DPA"),
    GET_CREDITCARD_EMAIL_BY_PHOTO("GET_CREDITCARD_EMAIL_BY_PHOTO");


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f6889k = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    EnumC1431b(String str) {
        this.value = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
