package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import io.realm.AbstractC1490c0;
import io.realm.Q1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestFacilityV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\bW\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0089\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\b\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u001f2\b\u0010(\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b7\u0010$\"\u0004\b8\u00105R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u00102\u001a\u0004\b@\u0010$\"\u0004\bA\u00105R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u00102\u001a\u0004\bC\u0010$\"\u0004\bD\u00105R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bE\u0010:\u001a\u0004\bF\u0010<\"\u0004\bG\u0010>R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u00102\u001a\u0004\bI\u0010$\"\u0004\bJ\u00105R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bK\u00102\u001a\u0004\bL\u0010$\"\u0004\bM\u00105R$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bN\u00102\u001a\u0004\bO\u0010$\"\u0004\bP\u00105R$\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bQ\u00102\u001a\u0004\bR\u0010$\"\u0004\bS\u00105R$\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bT\u00102\u001a\u0004\bU\u0010$\"\u0004\bV\u00105R$\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bW\u00102\u001a\u0004\bX\u0010$\"\u0004\bY\u00105R$\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bZ\u00102\u001a\u0004\b[\u0010$\"\u0004\b\\\u00105R$\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b]\u00102\u001a\u0004\b^\u0010$\"\u0004\b_\u00105R$\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b`\u00102\u001a\u0004\ba\u0010$\"\u0004\bb\u00105R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR*\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bi\u0010j\u0012\u0004\bo\u0010p\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010\u001c\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bq\u0010,\u001a\u0004\br\u0010.\"\u0004\bs\u00100R(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bt\u0010:\u001a\u0004\bu\u0010<\"\u0004\bv\u0010>R\"\u0010 \u001a\u00020\u001f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R,\u0010\u0083\u0001\u001a\u0004\u0018\u00010}2\b\u0010~\u001a\u0004\u0018\u00010}8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0084\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "Lio/realm/c0;", "", "", "showId", "", "showName", "parkTypeValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SeatImage;", "seatImages", "description", "performanceTime", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestSeatTypeInfo;", "seatTypeInfos", "caution", "winningNote", "displayText1", "displayText2", "displayText3", "displayText4", "displayText5", "showVenue", "tip", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "entertainment", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "entryRequestVenue", "weight", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "stages", "", "hasEntryRequested", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;JLio/realm/W;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "mn", "()J", "setShowId", "(J)V", "b", "Ljava/lang/String;", "nn", "setShowName", "(Ljava/lang/String;)V", "c", "in", "setParkTypeValue", "d", "Lio/realm/W;", "kn", "()Lio/realm/W;", "setSeatImages", "(Lio/realm/W;)V", "e", "Zm", "setDescription", "f", "jn", "setPerformanceTime", "g", "ln", "setSeatTypeInfos", "h", "c4", "setCaution", "i", "rn", "setWinningNote", "j", "an", "setDisplayText1", "k", "bn", "setDisplayText2", "l", "cn", "setDisplayText3", "m", "dn", "setDisplayText4", "n", "en", "setDisplayText5", "o", "on", "setShowVenue", "p", "qn", "setTip", "q", "Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;", "setEntertainment", "(Ljp/tokyodisneyresort/portalapp/domain/data/Entertainment;)V", "r", "Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;", "setEntryRequestVenue", "(Ljp/tokyodisneyresort/portalapp/domain/data/ServiceSpot;)V", "getEntryRequestVenue$annotations", "()V", "s", "N9", "setWeight", "t", "pn", "setStages", "u", "Z", "hn", "()Z", "setHasEntryRequested", "(Z)V", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestFacilityV2 extends AbstractC1490c0 implements Q1 {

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

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    @c("stages")
    private W<EntryRequestFacilityStage> stages;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @c("hasEntryRequested")
    private boolean hasEntryRequested;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityV2() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, false, 2097151, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Bl(boolean z) {
        this.hasEntryRequested = z;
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

    public void G(String str) {
        this.caution = str;
    }

    public void G6(W w) {
        this.seatTypeInfos = w;
    }

    public void I5(String str) {
        this.displayText5 = str;
    }

    /* JADX INFO: renamed from: Id, reason: from getter */
    public W getStages() {
        return this.stages;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public N K6() {
        for (N n : N.values()) {
            if (t.a(n.getValue(), in())) {
                return n;
            }
        }
        return null;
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
        if (!(other instanceof EntryRequestFacilityV2)) {
            return false;
        }
        EntryRequestFacilityV2 entryRequestFacilityV2 = (EntryRequestFacilityV2) other;
        return mn() == entryRequestFacilityV2.mn() && t.a(nn(), entryRequestFacilityV2.nn()) && t.a(in(), entryRequestFacilityV2.in()) && t.a(kn(), entryRequestFacilityV2.kn()) && t.a(Zm(), entryRequestFacilityV2.Zm()) && t.a(jn(), entryRequestFacilityV2.jn()) && t.a(ln(), entryRequestFacilityV2.ln()) && t.a(c4(), entryRequestFacilityV2.c4()) && t.a(rn(), entryRequestFacilityV2.rn()) && t.a(an(), entryRequestFacilityV2.an()) && t.a(bn(), entryRequestFacilityV2.bn()) && t.a(cn(), entryRequestFacilityV2.cn()) && t.a(dn(), entryRequestFacilityV2.dn()) && t.a(en(), entryRequestFacilityV2.en()) && t.a(on(), entryRequestFacilityV2.on()) && t.a(qn(), entryRequestFacilityV2.qn()) && t.a(fn(), entryRequestFacilityV2.fn()) && t.a(gn(), entryRequestFacilityV2.gn()) && N9() == entryRequestFacilityV2.N9() && t.a(pn(), entryRequestFacilityV2.pn()) && hn() == entryRequestFacilityV2.hn();
    }

    public Entertainment fn() {
        return getEntertainment();
    }

    public void gf(W w) {
        this.stages = w;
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
        return (((((((((((((((((((((((((((((((((((((((Long.hashCode(mn()) * 31) + (nn() == null ? 0 : nn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + kn().hashCode()) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + ln().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + (rn() == null ? 0 : rn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (qn() == null ? 0 : qn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (gn() != null ? gn().hashCode() : 0)) * 31) + Long.hashCode(N9())) * 31) + pn().hashCode()) * 31) + Boolean.hashCode(hn());
    }

    public boolean hn() {
        return getHasEntryRequested();
    }

    public void i3(String str) {
        this.showName = str;
    }

    /* JADX INFO: renamed from: i4, reason: from getter */
    public String getTip() {
        return this.tip;
    }

    public String in() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: j4, reason: from getter */
    public String getDisplayText1() {
        return this.displayText1;
    }

    public String jn() {
        return getPerformanceTime();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public W<SeatImage> kn() {
        return getSeatImages();
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    /* JADX INFO: renamed from: l6, reason: from getter */
    public String getWinningNote() {
        return this.winningNote;
    }

    public W<EntryRequestSeatTypeInfo> ln() {
        return getSeatTypeInfos();
    }

    public long mn() {
        return getShowId();
    }

    /* JADX INFO: renamed from: n3, reason: from getter */
    public long getShowId() {
        return this.showId;
    }

    public String nn() {
        return getShowName();
    }

    public String on() {
        return getShowVenue();
    }

    public void p5(String str) {
        this.performanceTime = str;
    }

    public W<EntryRequestFacilityStage> pn() {
        return getStages();
    }

    /* JADX INFO: renamed from: q2, reason: from getter */
    public Entertainment getEntertainment() {
        return this.entertainment;
    }

    public void q6(String str) {
        this.displayText1 = str;
    }

    public String qn() {
        return getTip();
    }

    /* JADX INFO: renamed from: r4, reason: from getter */
    public String getDisplayText3() {
        return this.displayText3;
    }

    public void r6(String str) {
        this.tip = str;
    }

    /* JADX INFO: renamed from: rj, reason: from getter */
    public boolean getHasEntryRequested() {
        return this.hasEntryRequested;
    }

    public String rn() {
        return getWinningNote();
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
        return "EntryRequestFacilityV2(showId=" + mn() + ", showName=" + nn() + ", parkTypeValue=" + in() + ", seatImages=" + kn() + ", description=" + Zm() + ", performanceTime=" + jn() + ", seatTypeInfos=" + ln() + ", caution=" + c4() + ", winningNote=" + rn() + ", displayText1=" + an() + ", displayText2=" + bn() + ", displayText3=" + cn() + ", displayText4=" + dn() + ", displayText5=" + en() + ", showVenue=" + on() + ", tip=" + qn() + ", entertainment=" + fn() + ", entryRequestVenue=" + gn() + ", weight=" + N9() + ", stages=" + pn() + ", hasEntryRequested=" + hn() + ")";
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
    public /* synthetic */ EntryRequestFacilityV2(long j, String str, String str2, W w, String str3, String str4, W w2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j2, W w3, boolean z, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? new W() : w2, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : str9, (i & 4096) != 0 ? null : str10, (i & 8192) != 0 ? null : str11, (i & 16384) != 0 ? null : str12, (i & 32768) != 0 ? null : str13, (i & 65536) != 0 ? null : entertainment, (i & 131072) != 0 ? null : serviceSpot, (i & 262144) != 0 ? 0L : j2, (i & 524288) != 0 ? new W() : w3, (i & 1048576) != 0 ? false : z);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityV2(long j, String str, String str2, W<SeatImage> w, String str3, String str4, W<EntryRequestSeatTypeInfo> w2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Entertainment entertainment, ServiceSpot serviceSpot, long j2, W<EntryRequestFacilityStage> w3, boolean z) {
        t.f(w, "seatImages");
        t.f(w2, "seatTypeInfos");
        t.f(w3, "stages");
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
        gf(w3);
        Bl(z);
    }
}
