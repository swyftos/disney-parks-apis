package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.P1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestFacilityMaster.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bL\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bï\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010 \"\u0004\b1\u00102R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b4\u0010 \"\u0004\b5\u00102R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010/\u001a\u0004\b=\u0010 \"\u0004\b>\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010/\u001a\u0004\b@\u0010 \"\u0004\bA\u00102R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u00107\u001a\u0004\bC\u00109\"\u0004\bD\u0010;R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010/\u001a\u0004\bF\u0010 \"\u0004\bG\u00102R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010/\u001a\u0004\bI\u0010 \"\u0004\bJ\u00102R$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u0010/\u001a\u0004\bL\u0010 \"\u0004\bM\u00102R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u0010/\u001a\u0004\bO\u0010 \"\u0004\bP\u00102R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u0010/\u001a\u0004\bR\u0010 \"\u0004\bS\u00102R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u0010/\u001a\u0004\bU\u0010 \"\u0004\bV\u00102R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u0010/\u001a\u0004\bX\u0010 \"\u0004\bY\u00102R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u0010/\u001a\u0004\b[\u0010 \"\u0004\b\\\u00102R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u0010/\u001a\u0004\b^\u0010 \"\u0004\b_\u00102R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR*\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bf\u0010g\u0012\u0004\bl\u0010m\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010\u001c\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bn\u0010)\u001a\u0004\bo\u0010+\"\u0004\bp\u0010-¨\u0006q"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityMaster;", "Lio/realm/c0;", "", "", "showId", "", "showName", "parkTypeValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SeatImage;", "seatImages", "description", "performanceTime", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "seatTypeInfos", "caution", "winningNote", "displayText1", "displayText2", "displayText3", "displayText4", "displayText5", "showVenue", "tip", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "entryRequestVenue", "weight", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "Rn", "()J", "fo", "(J)V", "b", "Ljava/lang/String;", "Sn", "go", "(Ljava/lang/String;)V", "c", "Nn", "ao", "d", "Lio/realm/W;", "Pn", "()Lio/realm/W;", "co", "(Lio/realm/W;)V", "e", "Fn", "Xn", "f", "On", "bo", "g", "Qn", "eo", "h", "c4", "Wn", "i", "Vn", "jo", "j", "Gn", "setDisplayText1", "k", "Hn", "setDisplayText2", "l", "In", "setDisplayText3", "m", "Jn", "setDisplayText4", "n", "Kn", "setDisplayText5", "o", "Tn", "ho", "p", "Un", "io", "q", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "Yn", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "r", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Mn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "Zn", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "getEntryRequestVenue$annotations", "()V", "s", "U9", "setWeight", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestFacilityMaster extends AbstractC3465c0 implements P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("showId")
    private long showId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("showName")
    private String showName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("seatImages")
    private W<SeatImage> seatImages;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("description")
    private String description;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("performanceTime")
    private String performanceTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("seatTypeInfos")
    private W<EntryRequestSeatTypeInfo> seatTypeInfos;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("winningNote")
    private String winningNote;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("displayText1")
    private String displayText1;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("displayText2")
    private String displayText2;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("displayText3")
    private String displayText3;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("displayText4")
    private String displayText4;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @c("displayText5")
    private String displayText5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @c("showVenue")
    private String showVenue;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @c("tip")
    private String tip;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @c("entertainment")
    private Entertainment entertainment;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @c("entryRequestVenue")
    private ServiceSpot entryRequestVenue;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityMaster() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, 524287, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: C4, reason: from getter */
    public W getSeatTypeInfos() {
        return this.seatTypeInfos;
    }

    public void C5(String str) {
        this.winningNote = str;
    }

    /* JADX INFO: renamed from: F5, reason: from getter */
    public W getSeatImages() {
        return this.seatImages;
    }

    public String Fn() {
        return getDescription();
    }

    public void G(String str) {
        this.caution = str;
    }

    public void G6(W w10) {
        this.seatTypeInfos = w10;
    }

    public String Gn() {
        return getDisplayText1();
    }

    public String Hn() {
        return getDisplayText2();
    }

    public void I5(String str) {
        this.displayText5 = str;
    }

    public String In() {
        return getDisplayText3();
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public String Jn() {
        return getDisplayText4();
    }

    public String Kn() {
        return getDisplayText5();
    }

    public Entertainment Ln() {
        return getEntertainment();
    }

    public void M3(String str) {
        this.description = str;
    }

    public void M6(ServiceSpot serviceSpot) {
        this.entryRequestVenue = serviceSpot;
    }

    public ServiceSpot Mn() {
        return getEntryRequestVenue();
    }

    public String Nn() {
        return getParkTypeValue();
    }

    public String On() {
        return getPerformanceTime();
    }

    public W<SeatImage> Pn() {
        return getSeatImages();
    }

    /* JADX INFO: renamed from: Q4, reason: from getter */
    public String getDisplayText5() {
        return this.displayText5;
    }

    public void Q5(String str) {
        this.displayText3 = str;
    }

    public W<EntryRequestSeatTypeInfo> Qn() {
        return getSeatTypeInfos();
    }

    public long Rn() {
        return getShowId();
    }

    public String Sn() {
        return getShowName();
    }

    public String Tn() {
        return getShowVenue();
    }

    public long U9() {
        return getWeight();
    }

    public String Un() {
        return getTip();
    }

    public String Vn() {
        return getWinningNote();
    }

    public void W2(Entertainment entertainment) {
        this.entertainment = entertainment;
    }

    /* JADX INFO: renamed from: W3, reason: from getter */
    public String getDescription() {
        return this.description;
    }

    public void Wn(String str) {
        G(str);
    }

    public void Xn(String str) {
        M3(str);
    }

    public void Y3(long j10) {
        this.showId = j10;
    }

    /* JADX INFO: renamed from: Y4, reason: from getter */
    public String getDisplayText4() {
        return this.displayText4;
    }

    public void Yn(Entertainment entertainment) {
        W2(entertainment);
    }

    public void Zn(ServiceSpot serviceSpot) {
        M6(serviceSpot);
    }

    public void ao(String str) {
        l(str);
    }

    public void b6(String str) {
        this.displayText4 = str;
    }

    public void bo(String str) {
        p5(str);
    }

    public String c4() {
        return getCaution();
    }

    public void c5(W w10) {
        this.seatImages = w10;
    }

    public void co(W<SeatImage> w10) {
        C4448t.f(w10, "<set-?>");
        c5(w10);
    }

    /* JADX INFO: renamed from: d6, reason: from getter */
    public ServiceSpot getEntryRequestVenue() {
        return this.entryRequestVenue;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public void eo(W<EntryRequestSeatTypeInfo> w10) {
        C4448t.f(w10, "<set-?>");
        G6(w10);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestFacilityMaster)) {
            return false;
        }
        EntryRequestFacilityMaster entryRequestFacilityMaster = (EntryRequestFacilityMaster) other;
        return Rn() == entryRequestFacilityMaster.Rn() && C4448t.a(Sn(), entryRequestFacilityMaster.Sn()) && C4448t.a(Nn(), entryRequestFacilityMaster.Nn()) && C4448t.a(Pn(), entryRequestFacilityMaster.Pn()) && C4448t.a(Fn(), entryRequestFacilityMaster.Fn()) && C4448t.a(On(), entryRequestFacilityMaster.On()) && C4448t.a(Qn(), entryRequestFacilityMaster.Qn()) && C4448t.a(c4(), entryRequestFacilityMaster.c4()) && C4448t.a(Vn(), entryRequestFacilityMaster.Vn()) && C4448t.a(Gn(), entryRequestFacilityMaster.Gn()) && C4448t.a(Hn(), entryRequestFacilityMaster.Hn()) && C4448t.a(In(), entryRequestFacilityMaster.In()) && C4448t.a(Jn(), entryRequestFacilityMaster.Jn()) && C4448t.a(Kn(), entryRequestFacilityMaster.Kn()) && C4448t.a(Tn(), entryRequestFacilityMaster.Tn()) && C4448t.a(Un(), entryRequestFacilityMaster.Un()) && C4448t.a(Ln(), entryRequestFacilityMaster.Ln()) && C4448t.a(Mn(), entryRequestFacilityMaster.Mn()) && U9() == entryRequestFacilityMaster.U9();
    }

    public void fo(long j10) {
        Y3(j10);
    }

    public void go(String str) {
        i3(str);
    }

    public void h6(String str) {
        this.showVenue = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((Long.hashCode(Rn()) * 31) + (Sn() == null ? 0 : Sn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + Pn().hashCode()) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + Qn().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (Vn() == null ? 0 : Vn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Tn() == null ? 0 : Tn().hashCode())) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Mn() != null ? Mn().hashCode() : 0)) * 31) + Long.hashCode(U9());
    }

    public void ho(String str) {
        h6(str);
    }

    public void i3(String str) {
        this.showName = str;
    }

    /* JADX INFO: renamed from: i4, reason: from getter */
    public String getTip() {
        return this.tip;
    }

    public void io(String str) {
        r6(str);
    }

    public void j(long j10) {
        this.weight = j10;
    }

    /* JADX INFO: renamed from: j4, reason: from getter */
    public String getDisplayText1() {
        return this.displayText1;
    }

    public void jo(String str) {
        C5(str);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: l6, reason: from getter */
    public String getWinningNote() {
        return this.winningNote;
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public long getShowId() {
        return this.showId;
    }

    public void p5(String str) {
        this.performanceTime = str;
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public Entertainment getEntertainment() {
        return this.entertainment;
    }

    public void q6(String str) {
        this.displayText1 = str;
    }

    /* JADX INFO: renamed from: r4, reason: from getter */
    public String getDisplayText3() {
        return this.displayText3;
    }

    public void r6(String str) {
        this.tip = str;
    }

    /* JADX INFO: renamed from: s6, reason: from getter */
    public String getShowVenue() {
        return this.showVenue;
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public String getShowName() {
        return this.showName;
    }

    public String toString() {
        return "EntryRequestFacilityMaster(showId=" + Rn() + ", showName=" + Sn() + ", parkTypeValue=" + Nn() + ", seatImages=" + Pn() + ", description=" + Fn() + ", performanceTime=" + On() + ", seatTypeInfos=" + Qn() + ", caution=" + c4() + ", winningNote=" + Vn() + ", displayText1=" + Gn() + ", displayText2=" + Hn() + ", displayText3=" + In() + ", displayText4=" + Jn() + ", displayText5=" + Kn() + ", showVenue=" + Tn() + ", tip=" + Un() + ", entertainment=" + Ln() + ", entryRequestVenue=" + Mn() + ", weight=" + U9() + ")";
    }

    public void x6(String str) {
        this.displayText2 = str;
    }

    /* JADX INFO: renamed from: y5, reason: from getter */
    public String getPerformanceTime() {
        return this.performanceTime;
    }

    /* JADX INFO: renamed from: z4, reason: from getter */
    public String getDisplayText2() {
        return this.displayText2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestFacilityMaster(long j10, String str, String str2, W w10, String str3, String str4, W w11, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? new W() : w10, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? new W() : w11, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? null : str9, (i10 & 4096) != 0 ? null : str10, (i10 & 8192) != 0 ? null : str11, (i10 & 16384) != 0 ? null : str12, (i10 & 32768) != 0 ? null : str13, (i10 & 65536) != 0 ? null : entertainment, (i10 & 131072) != 0 ? null : serviceSpot, (i10 & 262144) != 0 ? 0L : j11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityMaster(long j10, String str, String str2, W<SeatImage> seatImages, String str3, String str4, W<EntryRequestSeatTypeInfo> seatTypeInfos, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j11) {
        C4448t.f(seatImages, "seatImages");
        C4448t.f(seatTypeInfos, "seatTypeInfos");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Y3(j10);
        i3(str);
        l(str2);
        c5(seatImages);
        M3(str3);
        p5(str4);
        G6(seatTypeInfos);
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
        j(j11);
    }
}
