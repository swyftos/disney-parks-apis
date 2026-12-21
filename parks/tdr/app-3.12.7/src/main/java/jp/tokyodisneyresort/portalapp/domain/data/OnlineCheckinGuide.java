package jp.tokyodisneyresort.portalapp.domain.data;

import L7.C;
import io.realm.AbstractC3465c0;
import io.realm.Q2;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: OnlineCheckinGuide.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u001eR\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u001eR(\u00101\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00107\u001a\u0004\u0018\u0001022\b\u0010,\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "Lio/realm/c0;", "", "id", "", "onlineCheckinGuideCodeValue", "sort", "title", "url", "locationTypeValue", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "Gn", "setId", "(I)V", "b", "Ljava/lang/String;", "Jn", "setOnlineCheckinGuideCodeValue", "(Ljava/lang/String;)V", "c", "Kn", "setSort", "d", "getTitle", "setTitle", "e", "i9", "setUrl", "f", "In", "setLocationTypeValue", "LL7/C;", "value", "Fn", "()LL7/C;", "setGuideCode", "(LL7/C;)V", "guideCode", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "setLocation", "(Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;)V", "location", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinGuide extends AbstractC3465c0 implements Q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private int id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("guideCode")
    private String onlineCheckinGuideCodeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("location")
    private String locationTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGuide() {
        this(0, null, 0, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: D8, reason: from getter */
    public String getLocationTypeValue() {
        return this.locationTypeValue;
    }

    /* JADX INFO: renamed from: Dm, reason: from getter */
    public String getOnlineCheckinGuideCodeValue() {
        return this.onlineCheckinGuideCodeValue;
    }

    public C Fn() {
        for (C c10 : C.values()) {
            if (C4448t.a(c10.getValue(), Jn())) {
                return c10;
            }
        }
        return null;
    }

    public int Gn() {
        return getId();
    }

    public LocationType Hn() {
        for (LocationType locationType : LocationType.values()) {
            if (C4448t.a(locationType.getValue(), In())) {
                return locationType;
            }
        }
        return null;
    }

    public String In() {
        return getLocationTypeValue();
    }

    public void Jk(String str) {
        this.locationTypeValue = str;
    }

    public String Jn() {
        return getOnlineCheckinGuideCodeValue();
    }

    public int Kn() {
        return getSort();
    }

    public void Qd(String str) {
        this.onlineCheckinGuideCodeValue = str;
    }

    public void R1(int i10) {
        this.sort = i10;
    }

    public void X2(int i10) {
        this.id = i10;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinGuide)) {
            return false;
        }
        OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) other;
        return Gn() == onlineCheckinGuide.Gn() && C4448t.a(Jn(), onlineCheckinGuide.Jn()) && Kn() == onlineCheckinGuide.Kn() && C4448t.a(getTitle(), onlineCheckinGuide.getTitle()) && C4448t.a(i9(), onlineCheckinGuide.i9()) && C4448t.a(In(), onlineCheckinGuide.In());
    }

    public String getTitle() {
        return getTitle();
    }

    public void h(String str) {
        this.title = str;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(Gn()) * 31) + Jn().hashCode()) * 31) + Integer.hashCode(Kn())) * 31) + getTitle().hashCode()) * 31) + i9().hashCode()) * 31) + (In() == null ? 0 : In().hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public String i9() {
        return getUrl();
    }

    public String toString() {
        return "OnlineCheckinGuide(id=" + Gn() + ", onlineCheckinGuideCodeValue=" + Jn() + ", sort=" + Kn() + ", title=" + getTitle() + ", url=" + i9() + ", locationTypeValue=" + In() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinGuide(int i10, String str, int i11, String str2, String str3, String str4, int i12, C4440k c4440k) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? "MONORAIL" : str, (i12 & 4) != 0 ? 0 : i11, (i12 & 8) != 0 ? "" : str2, (i12 & 16) != 0 ? "" : str3, (i12 & 32) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGuide(int i10, String onlineCheckinGuideCodeValue, int i11, String title, String url, String str) {
        C4448t.f(onlineCheckinGuideCodeValue, "onlineCheckinGuideCodeValue");
        C4448t.f(title, "title");
        C4448t.f(url, "url");
        if (this instanceof o) {
            ((o) this).jj();
        }
        X2(i10);
        Qd(onlineCheckinGuideCodeValue);
        R1(i11);
        h(title);
        u(url);
        Jk(str);
    }
}
