package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.O1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestFacilityMaster.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bL\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bï\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010 \"\u0004\b1\u00102R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b4\u0010 \"\u0004\b5\u00102R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010/\u001a\u0004\b=\u0010 \"\u0004\b>\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010/\u001a\u0004\b@\u0010 \"\u0004\bA\u00102R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010/\u001a\u0004\bF\u0010 \"\u0004\bG\u00102R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010/\u001a\u0004\bI\u0010 \"\u0004\bJ\u00102R$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010/\u001a\u0004\bL\u0010 \"\u0004\bM\u00102R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010/\u001a\u0004\bO\u0010 \"\u0004\bP\u00102R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010/\u001a\u0004\bR\u0010 \"\u0004\bS\u00102R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010/\u001a\u0004\bU\u0010 \"\u0004\bV\u00102R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010/\u001a\u0004\bX\u0010 \"\u0004\bY\u00102R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010/\u001a\u0004\b[\u0010 \"\u0004\b\\\u00102R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010/\u001a\u0004\b^\u0010 \"\u0004\b_\u00102R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR*\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bf\u0010g\u0012\u0004\bl\u0010m\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010\u001c\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010)\u001a\u0004\bo\u0010+\"\u0004\bp\u0010-¨\u0006q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "Lio/realm/c0;", "", "", "showId", "", "showName", "parkTypeValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SeatImage;", "seatImages", "description", "performanceTime", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "seatTypeInfos", "caution", "winningNote", "displayText1", "displayText2", "displayText3", "displayText4", "displayText5", "showVenue", "tip", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "entryRequestVenue", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "ln", "()J", "yn", "(J)V", "b", "Ljava/lang/String;", "mn", "zn", "(Ljava/lang/String;)V", "c", "hn", "un", "d", "Lio/realm/W;", "jn", "()Lio/realm/W;", "wn", "(Lio/realm/W;)V", "e", "Zm", "rn", "f", "in", "vn", "g", "kn", "xn", "h", "c4", "qn", "i", "pn", "Cn", "j", "an", "setDisplayText1", "k", "bn", "setDisplayText2", "l", "cn", "setDisplayText3", "m", "dn", "setDisplayText4", "n", "en", "setDisplayText5", "o", "nn", "An", "p", "on", "Bn", "q", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "sn", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "r", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "tn", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "getEntryRequestVenue$annotations", "()V", "s", "N9", "setWeight", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestFacilityMaster extends AbstractC1490c0 implements O1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("showId")
    private long showId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("showName")
    private String showName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("seatImages")
    private W<SeatImage> seatImages;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("description")
    private String description;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("performanceTime")
    private String performanceTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("seatTypeInfos")
    private W<EntryRequestSeatTypeInfo> seatTypeInfos;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("winningNote")
    private String winningNote;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("displayText1")
    private String displayText1;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("displayText2")
    private String displayText2;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("displayText3")
    private String displayText3;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("displayText4")
    private String displayText4;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @c("displayText5")
    private String displayText5;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @c("showVenue")
    private String showVenue;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @c("tip")
    private String tip;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @c("entertainment")
    private Entertainment entertainment;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @c("entryRequestVenue")
    private ServiceSpot entryRequestVenue;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityMaster() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 524287, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void An(String str) {
        h6(str);
    }

    public void Bn(String str) {
        r6(str);
    }

    /* JADX INFO: renamed from: C4, reason: from getter */
    public W getSeatTypeInfos() {
        return this.seatTypeInfos;
    }

    public void C5(String str) {
        this.winningNote = str;
    }

    public void Cn(String str) {
        C5(str);
    }

    /* JADX INFO: renamed from: F5, reason: from getter */
    public W getSeatImages() {
        return this.seatImages;
    }

    public void G(String str) {
        this.caution = str;
    }

    public void G6(W w) {
        this.seatTypeInfos = w;
    }

    public void I5(String str) {
        this.displayText5 = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void M3(String str) {
        this.description = str;
    }

    public void M6(ServiceSpot serviceSpot) {
        this.entryRequestVenue = serviceSpot;
    }

    public long N9() {
        return getWeight();
    }

    /* JADX INFO: renamed from: Q4, reason: from getter */
    public String getDisplayText5() {
        return this.displayText5;
    }

    public void Q5(String str) {
        this.displayText3 = str;
    }

    public void W2(Entertainment entertainment) {
        this.entertainment = entertainment;
    }

    /* JADX INFO: renamed from: W3, reason: from getter */
    public String getDescription() {
        return this.description;
    }

    public void Y3(long j) {
        this.showId = j;
    }

    /* JADX INFO: renamed from: Y4, reason: from getter */
    public String getDisplayText4() {
        return this.displayText4;
    }

    public String Zm() {
        return getDescription();
    }

    public String an() {
        return getDisplayText1();
    }

    public void b6(String str) {
        this.displayText4 = str;
    }

    public String bn() {
        return getDisplayText2();
    }

    public String c4() {
        return getCaution();
    }

    public void c5(W w) {
        this.seatImages = w;
    }

    public String cn() {
        return getDisplayText3();
    }

    /* JADX INFO: renamed from: d6, reason: from getter */
    public ServiceSpot getEntryRequestVenue() {
        return this.entryRequestVenue;
    }

    public String dn() {
        return getDisplayText4();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public String en() {
        return getDisplayText5();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestFacilityMaster)) {
            return false;
        }
        EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) other;
        return ln() == entryRequestFacilityMaster.ln() && t.a(mn(), entryRequestFacilityMaster.mn()) && t.a(hn(), entryRequestFacilityMaster.hn()) && t.a(jn(), entryRequestFacilityMaster.jn()) && t.a(Zm(), entryRequestFacilityMaster.Zm()) && t.a(in(), entryRequestFacilityMaster.in()) && t.a(kn(), entryRequestFacilityMaster.kn()) && t.a(c4(), entryRequestFacilityMaster.c4()) && t.a(pn(), entryRequestFacilityMaster.pn()) && t.a(an(), entryRequestFacilityMaster.an()) && t.a(bn(), entryRequestFacilityMaster.bn()) && t.a(cn(), entryRequestFacilityMaster.cn()) && t.a(dn(), entryRequestFacilityMaster.dn()) && t.a(en(), entryRequestFacilityMaster.en()) && t.a(nn(), entryRequestFacilityMaster.nn()) && t.a(on(), entryRequestFacilityMaster.on()) && t.a(fn(), entryRequestFacilityMaster.fn()) && t.a(gn(), entryRequestFacilityMaster.gn()) && N9() == entryRequestFacilityMaster.N9();
    }

    public Entertainment fn() {
        return getEntertainment();
    }

    public ServiceSpot gn() {
        return getEntryRequestVenue();
    }

    public void h(long j) {
        this.weight = j;
    }

    public void h6(String str) {
        this.showVenue = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((Long.hashCode(ln()) * 31) + (mn() == null ? 0 : mn().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + jn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + kn().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (pn() == null ? 0 : pn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (gn() != null ? gn().hashCode() : 0)) * 31) + Long.hashCode(N9());
    }

    public String hn() {
        return getParkTypeValue();
    }

    public void i3(String str) {
        this.showName = str;
    }

    /* JADX INFO: renamed from: i4, reason: from getter */
    public String getTip() {
        return this.tip;
    }

    public String in() {
        return getPerformanceTime();
    }

    /* JADX INFO: renamed from: j4, reason: from getter */
    public String getDisplayText1() {
        return this.displayText1;
    }

    public W<SeatImage> jn() {
        return getSeatImages();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public W<EntryRequestSeatTypeInfo> kn() {
        return getSeatTypeInfos();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: l6, reason: from getter */
    public String getWinningNote() {
        return this.winningNote;
    }

    public long ln() {
        return getShowId();
    }

    public String mn() {
        return getShowName();
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public long getShowId() {
        return this.showId;
    }

    public String nn() {
        return getShowVenue();
    }

    public String on() {
        return getTip();
    }

    public void p5(String str) {
        this.performanceTime = str;
    }

    public String pn() {
        return getWinningNote();
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public Entertainment getEntertainment() {
        return this.entertainment;
    }

    public void q6(String str) {
        this.displayText1 = str;
    }

    public void qn(String str) {
        G(str);
    }

    /* JADX INFO: renamed from: r4, reason: from getter */
    public String getDisplayText3() {
        return this.displayText3;
    }

    public void r6(String str) {
        this.tip = str;
    }

    public void rn(String str) {
        M3(str);
    }

    /* JADX INFO: renamed from: s6, reason: from getter */
    public String getShowVenue() {
        return this.showVenue;
    }

    public void sn(Entertainment entertainment) {
        W2(entertainment);
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public String getShowName() {
        return this.showName;
    }

    public void tn(ServiceSpot serviceSpot) {
        M6(serviceSpot);
    }

    public String toString() {
        return "EntryRequestFacilityMaster(showId=" + ln() + ", showName=" + mn() + ", parkTypeValue=" + hn() + ", seatImages=" + jn() + ", description=" + Zm() + ", performanceTime=" + in() + ", seatTypeInfos=" + kn() + ", caution=" + c4() + ", winningNote=" + pn() + ", displayText1=" + an() + ", displayText2=" + bn() + ", displayText3=" + cn() + ", displayText4=" + dn() + ", displayText5=" + en() + ", showVenue=" + nn() + ", tip=" + on() + ", entertainment=" + fn() + ", entryRequestVenue=" + gn() + ", weight=" + N9() + ")";
    }

    public void un(String str) {
        l(str);
    }

    public void vn(String str) {
        p5(str);
    }

    public void wn(W<SeatImage> w) {
        t.f(w, "<set-?>");
        c5(w);
    }

    public void x6(String str) {
        this.displayText2 = str;
    }

    public void xn(W<EntryRequestSeatTypeInfo> w) {
        t.f(w, "<set-?>");
        G6(w);
    }

    /* JADX INFO: renamed from: y5, reason: from getter */
    public String getPerformanceTime() {
        return this.performanceTime;
    }

    public void yn(long j) {
        Y3(j);
    }

    /* JADX INFO: renamed from: z4, reason: from getter */
    public String getDisplayText2() {
        return this.displayText2;
    }

    public void zn(String str) {
        i3(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestFacilityMaster(long j, String str, String str2, W w, String str3, String str4, W w2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? new W() : w2, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : str10, (i & 8192) != 0 ? null : str11, (i & 16384) != 0 ? null : str12, (i & 32768) != 0 ? null : str13, (i & 65536) != 0 ? null : entertainment, (i & 131072) != 0 ? null : serviceSpot, (i & 262144) != 0 ? 0L : j2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityMaster(long j, String str, String str2, W<SeatImage> w, String str3, String str4, W<EntryRequestSeatTypeInfo> w2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j2) {
        t.f(w, "seatImages");
        t.f(w2, "seatTypeInfos");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        Y3(j);
        i3(str);
        l(str2);
        c5(w);
        M3(str3);
        p5(str4);
        G6(w2);
        G(str5);
        C5(str6);
        q6(str7);
        x6(str8);
        Q5(str9);
        b6(str10);
        I5(str11);
        h6(str12);
        r6(str13);
        W2(entertainment);
        M6(serviceSpot);
        h(j2);
    }
}
