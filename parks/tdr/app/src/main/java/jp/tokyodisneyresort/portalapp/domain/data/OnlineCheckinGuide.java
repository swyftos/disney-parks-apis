package jp.tokyodisneyresort.portalapp.domain.data;

import O7.C;
import io.realm.AbstractC1490c0;
import io.realm.M2;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: OnlineCheckinGuide.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u001eR\"\u0010\b\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u001eR$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001b\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u001eR(\u00101\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R(\u00107\u001a\u0004\u0018\u0001022\b\u0010,\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00068"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "Lio/realm/c0;", "", "id", "", "onlineCheckinGuideCodeValue", "sort", "title", "url", "locationTypeValue", "<init>", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "an", "setId", "(I)V", "b", "Ljava/lang/String;", "dn", "setOnlineCheckinGuideCodeValue", "(Ljava/lang/String;)V", "c", "en", "setSort", "d", "getTitle", "setTitle", "e", "e9", "setUrl", "f", "cn", "setLocationTypeValue", "LO7/C;", "value", "Zm", "()LO7/C;", "setGuideCode", "(LO7/C;)V", "guideCode", "Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;", "setLocation", "(Ljp/tokyodisneyresort/portalapp/domain/data/LocationType;)V", "location", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class OnlineCheckinGuide extends AbstractC1490c0 implements M2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private int id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("guideCode")
    private String onlineCheckinGuideCodeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("sort")
    private int sort;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("title")
    private String title;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("url")
    private String url;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("location")
    private String locationTypeValue;

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGuide() {
        this(0, null, 0, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void Cd(String str) {
        this.onlineCheckinGuideCodeValue = str;
    }

    public void P1(int i) {
        this.sort = i;
    }

    public void X2(int i) {
        this.id = i;
    }

    public C Zm() {
        for (C c : C.values()) {
            if (t.a(c.getValue(), dn())) {
                return c;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: a2, reason: from getter */
    public int getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: am, reason: from getter */
    public String getOnlineCheckinGuideCodeValue() {
        return this.onlineCheckinGuideCodeValue;
    }

    public int an() {
        return getId();
    }

    public LocationType bn() {
        for (LocationType locationType : LocationType.values()) {
            if (t.a(locationType.getValue(), cn())) {
                return locationType;
            }
        }
        return null;
    }

    public String cn() {
        return getLocationTypeValue();
    }

    public String dn() {
        return getOnlineCheckinGuideCodeValue();
    }

    public String e9() {
        return getUrl();
    }

    public int en() {
        return getSort();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinGuide)) {
            return false;
        }
        OnlineCheckinGuide onlineCheckinGuide = (OnlineCheckinGuide) other;
        return an() == onlineCheckinGuide.an() && t.a(dn(), onlineCheckinGuide.dn()) && en() == onlineCheckinGuide.en() && t.a(getTitle(), onlineCheckinGuide.getTitle()) && t.a(e9(), onlineCheckinGuide.e9()) && t.a(cn(), onlineCheckinGuide.cn());
    }

    public String getTitle() {
        return getTitle();
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(an()) * 31) + dn().hashCode()) * 31) + Integer.hashCode(en())) * 31) + getTitle().hashCode()) * 31) + e9().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode());
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public void jk(String str) {
        this.locationTypeValue = str;
    }

    public String toString() {
        return "OnlineCheckinGuide(id=" + an() + ", onlineCheckinGuideCodeValue=" + dn() + ", sort=" + en() + ", title=" + getTitle() + ", url=" + e9() + ", locationTypeValue=" + cn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: z8, reason: from getter */
    public String getLocationTypeValue() {
        return this.locationTypeValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ OnlineCheckinGuide(int i, String str, int i2, String str2, String str3, String str4, int i3, k kVar) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? "MONORAIL" : str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OnlineCheckinGuide(int i, String str, int i2, String str2, String str3, String str4) {
        t.f(str, "onlineCheckinGuideCodeValue");
        t.f(str2, "title");
        t.f(str3, "url");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        X2(i);
        Cd(str);
        P1(i2);
        i(str2);
        u(str3);
        jk(str4);
    }
}
