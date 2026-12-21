package L7;

import p144kotlin.Metadata;

/* JADX INFO: compiled from: SiteIdType.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b-\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.¨\u0006/"}, d2 = {"LL7/y0;", "", "", "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "V", "W", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum y0 {
    TVC2_BUY_TICKET("TVC2_BUY_TICKET"),
    TVC2_RES_RESTAURANT("TVC2_RES_RESTAURANT"),
    TVC2_RES_SHOWRESTAURANT("TVC2_RES_SHOWRESTAURANT"),
    TVC2_RES_HOTEL("TVC2_RES_HOTEL"),
    TVC2_RES_PACKAGE("TVC2_RES_PACKAGE"),
    TVC2_RES_ORDER_LIST("TVC2_RES_ORDER_LIST"),
    TVC2_RES_GUIDE("TVC2_RES_GUIDE"),
    TVC2_RES_BBQ("TVC2_RES_BBQ"),
    TPS_BASE("TPS_BASE"),
    TVC2_ABOUT_LOGIN("TVC2_ABOUT_LOGIN"),
    APP_COPYRIGHT("APP_COPYRIGHT"),
    APP_USE("APP_USE"),
    APP_INQUIRY("APP_INQUIRY"),
    APP_SCT("APP_SCT"),
    APP_TRAVEL("APP_TRAVEL"),
    APP_AGREEMENT("APP_AGREEMENT"),
    APP_PRIVACY("APP_PRIVACY"),
    APP_LEGAL("APP_LEGAL"),
    APP_TERM("APP_TERM"),
    APP_FAQ("APP_FAQ"),
    APP_PHOTO_PRICE("APP_PHOTO_PRICE"),
    PHOTO_AGREEMENT("PHOTO_AGREEMENT"),
    PHOTO_SCT("PHOTO_SCT"),
    PHOTO_INQUIRY("PHOTO_INQUIRY"),
    APP_PREMIER_ACCESS_AGREEMENT("APP_PREMIER_ACCESS_AGREEMENT"),
    APP_PREMIER_ACCESS_SCT("APP_PREMIER_ACCESS_SCT"),
    APP_PHOTO_TUTORIAL("APP_PHOTO_TUTORIAL"),
    APP_SPOTLIGHT_EASTER_TDL("APP_SPOTLIGHT_EASTER_TDL"),
    APP_SPOTLIGHT_EASTER_TDS("APP_SPOTLIGHT_EASTER_TDS"),
    APP_GROUP_JOIN_LANDING("APP_GROUP_JOIN_LANDING"),
    APP_THEME_PARK_TERMS_OF_USE("APP_THEME_PARK_TERMS_OF_USE"),
    APP_MOBILE_ORDER_STORE("APP_MOBILE_ORDER_STORE"),
    APP_MOBILE_ORDER_TIME("APP_MOBILE_ORDER_TIME"),
    APP_MOBILE_ORDER_DETAIL("APP_MOBILE_ORDER_DETAIL"),
    APP_MOBILE_ORDER_HISTORY("APP_MOBILE_ORDER_HISTORY"),
    APP_MOBILE_ORDER_AGREEMENT("APP_MOBILE_ORDER_AGREEMENT"),
    APP_MOBILE_ORDER_SCT("APP_MOBILE_ORDER_SCT");


    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private static final /* synthetic */ Ea.a f7252Y = Ea.b.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String value;

    y0(String str) {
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
