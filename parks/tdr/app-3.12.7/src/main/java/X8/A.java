package X8;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: OnlineCheckInPushEvent.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n\"\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"LX8/A;", "", "", "receiptNo", "hotelCodeValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setReceiptNo", "(Ljava/lang/String;)V", "setHotelCodeValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String receiptNo;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String hotelCodeValue;

    public A(String str, String str2) {
        this.receiptNo = str;
        this.hotelCodeValue = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getReceiptNo() {
        return this.receiptNo;
    }
}
