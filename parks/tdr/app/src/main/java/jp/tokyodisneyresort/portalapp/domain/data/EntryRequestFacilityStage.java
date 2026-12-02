package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.P1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntryRequestFacilityStage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b0\b\u0096\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010!R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001e\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u0010!R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010>\u001a\u0004\bG\u0010@\"\u0004\bH\u0010B¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "Lio/realm/c0;", "", "stageId", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areaInfos", "Ljava/util/Date;", "curtainAt", "offerStartAt", "offerEndAt", "openAt", "statusMessage", "announcement", "", "announcementFlg", "stageEnabled", "offerEnabled", "<init>", "(Ljava/lang/String;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "in", "setStageId", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "bn", "()Lio/realm/W;", "setAreaInfos", "(Lio/realm/W;)V", "c", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setCurtainAt", "(Ljava/util/Date;)V", "d", "fn", "setOfferStartAt", "e", "en", "setOfferEndAt", "f", "gn", "setOpenAt", "g", "jn", "setStatusMessage", "h", "Zm", "setAnnouncement", "i", "Ljava/lang/Boolean;", "an", "()Ljava/lang/Boolean;", "setAnnouncementFlg", "(Ljava/lang/Boolean;)V", "j", "hn", "setStageEnabled", "k", "dn", "setOfferEnabled", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestFacilityStage extends AbstractC1490c0 implements P1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("stageId")
    private String stageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("areaInfos")
    private W<EntryRequestAreaInfo> areaInfos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("curtainAt")
    private Date curtainAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("offerStartAt")
    private Date offerStartAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("offerEndAt")
    private Date offerEndAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("openAt")
    private Date openAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("statusMessage")
    private String statusMessage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("announcement")
    private String announcement;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("announcementFlg")
    private Boolean announcementFlg;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("stageEnabled")
    private Boolean stageEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("offerEnabled")
    private Boolean offerEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityStage() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: B7, reason: from getter */
    public Date getOfferEndAt() {
        return this.offerEndAt;
    }

    public void Bb(Boolean bool) {
        this.announcementFlg = bool;
    }

    /* JADX INFO: renamed from: H5, reason: from getter */
    public Date getCurtainAt() {
        return this.curtainAt;
    }

    public void K7(Boolean bool) {
        this.stageEnabled = bool;
    }

    public void N4(String str) {
        this.stageId = str;
    }

    public void Od(String str) {
        this.announcement = str;
    }

    public void P9(Boolean bool) {
        this.offerEnabled = bool;
    }

    /* JADX INFO: renamed from: Sa, reason: from getter */
    public W getAreaInfos() {
        return this.areaInfos;
    }

    /* JADX INFO: renamed from: Sd, reason: from getter */
    public String getStatusMessage() {
        return this.statusMessage;
    }

    /* JADX INFO: renamed from: Th, reason: from getter */
    public Date getOfferStartAt() {
        return this.offerStartAt;
    }

    public void Zk(String str) {
        this.statusMessage = str;
    }

    public String Zm() {
        return getAnnouncement();
    }

    public Boolean an() {
        return getAnnouncementFlg();
    }

    public W<EntryRequestAreaInfo> bn() {
        return getAreaInfos();
    }

    public Date cn() {
        return getCurtainAt();
    }

    /* JADX INFO: renamed from: dj, reason: from getter */
    public Boolean getOfferEnabled() {
        return this.offerEnabled;
    }

    public Boolean dn() {
        return getOfferEnabled();
    }

    public Date en() {
        return getOfferEndAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestFacilityStage)) {
            return false;
        }
        EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) other;
        return t.a(in(), entryRequestFacilityStage.in()) && t.a(bn(), entryRequestFacilityStage.bn()) && t.a(cn(), entryRequestFacilityStage.cn()) && t.a(fn(), entryRequestFacilityStage.fn()) && t.a(en(), entryRequestFacilityStage.en()) && t.a(gn(), entryRequestFacilityStage.gn()) && t.a(jn(), entryRequestFacilityStage.jn()) && t.a(Zm(), entryRequestFacilityStage.Zm()) && t.a(an(), entryRequestFacilityStage.an()) && t.a(hn(), entryRequestFacilityStage.hn()) && t.a(dn(), entryRequestFacilityStage.dn());
    }

    public Date fn() {
        return getOfferStartAt();
    }

    public Date gn() {
        return getOpenAt();
    }

    public int hashCode() {
        return (((((((((((((((((((in().hashCode() * 31) + bn().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (hn() == null ? 0 : hn().hashCode())) * 31) + (dn() != null ? dn().hashCode() : 0);
    }

    public Boolean hn() {
        return getStageEnabled();
    }

    public void i6(Date date) {
        this.curtainAt = date;
    }

    public String in() {
        return getStageId();
    }

    public String jn() {
        return getStatusMessage();
    }

    /* JADX INFO: renamed from: k4, reason: from getter */
    public Date getOpenAt() {
        return this.openAt;
    }

    /* JADX INFO: renamed from: n4, reason: from getter */
    public String getStageId() {
        return this.stageId;
    }

    /* JADX INFO: renamed from: qd, reason: from getter */
    public String getAnnouncement() {
        return this.announcement;
    }

    public void sl(Date date) {
        this.offerStartAt = date;
    }

    public String toString() {
        return "EntryRequestFacilityStage(stageId=" + in() + ", areaInfos=" + bn() + ", curtainAt=" + cn() + ", offerStartAt=" + fn() + ", offerEndAt=" + en() + ", openAt=" + gn() + ", statusMessage=" + jn() + ", announcement=" + Zm() + ", announcementFlg=" + an() + ", stageEnabled=" + hn() + ", offerEnabled=" + dn() + ")";
    }

    public void u5(Date date) {
        this.openAt = date;
    }

    /* JADX INFO: renamed from: ue, reason: from getter */
    public Boolean getStageEnabled() {
        return this.stageEnabled;
    }

    public void vd(W w) {
        this.areaInfos = w;
    }

    /* JADX INFO: renamed from: wb, reason: from getter */
    public Boolean getAnnouncementFlg() {
        return this.announcementFlg;
    }

    public void wg(Date date) {
        this.offerEndAt = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestFacilityStage(String str, W w, Date date, Date date2, Date date3, Date date4, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new W() : w, (i & 4) != 0 ? null : date, (i & 8) != 0 ? null : date2, (i & 16) != 0 ? null : date3, (i & 32) != 0 ? null : date4, (i & 64) != 0 ? null : str2, (i & 128) != 0 ? null : str3, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : bool2, (i & 1024) != 0 ? null : bool3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityStage(String str, W<EntryRequestAreaInfo> w, Date date, Date date2, Date date3, Date date4, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3) {
        t.f(str, "stageId");
        t.f(w, "areaInfos");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N4(str);
        vd(w);
        i6(date);
        sl(date2);
        wg(date3);
        u5(date4);
        Zk(str2);
        Od(str3);
        Bb(bool);
        K7(bool2);
        P9(bool3);
    }
}
