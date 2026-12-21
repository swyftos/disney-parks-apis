package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.Q1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntryRequestFacilityStage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b0\b\u0096\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010)\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010)\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010\u001e\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010!R$\u0010\r\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010\u001e\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u0010!R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010>\u001a\u0004\bG\u0010@\"\u0004\bH\u0010B¨\u0006I"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "Lio/realm/c0;", "", "stageId", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestAreaInfo;", "areaInfos", "Ljava/util/Date;", "curtainAt", "offerStartAt", "offerEndAt", "openAt", "statusMessage", "announcement", "", "announcementFlg", "stageEnabled", "offerEnabled", "<init>", "(Ljava/lang/String;Lio/realm/W;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "On", "setStageId", "(Ljava/lang/String;)V", "b", "Lio/realm/W;", "Hn", "()Lio/realm/W;", "setAreaInfos", "(Lio/realm/W;)V", "c", "Ljava/util/Date;", "In", "()Ljava/util/Date;", "setCurtainAt", "(Ljava/util/Date;)V", "d", "Ln", "setOfferStartAt", "e", "Kn", "setOfferEndAt", "f", "Mn", "setOpenAt", "g", "Pn", "setStatusMessage", "h", "Fn", "setAnnouncement", "i", "Ljava/lang/Boolean;", "Gn", "()Ljava/lang/Boolean;", "setAnnouncementFlg", "(Ljava/lang/Boolean;)V", "j", "Nn", "setStageEnabled", "k", "Jn", "setOfferEnabled", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntryRequestFacilityStage extends AbstractC3465c0 implements Q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("stageId")
    private String stageId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("areaInfos")
    private W<EntryRequestAreaInfo> areaInfos;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("curtainAt")
    private Date curtainAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("offerStartAt")
    private Date offerStartAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("offerEndAt")
    private Date offerEndAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("openAt")
    private Date openAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("statusMessage")
    private String statusMessage;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("announcement")
    private String announcement;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("announcementFlg")
    private Boolean announcementFlg;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("stageEnabled")
    private Boolean stageEnabled;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("offerEnabled")
    private Boolean offerEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityStage() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Bl(String str) {
        this.statusMessage = str;
    }

    /* JADX INFO: renamed from: D7, reason: from getter */
    public Date getOfferEndAt() {
        return this.offerEndAt;
    }

    /* JADX INFO: renamed from: Dj, reason: from getter */
    public Boolean getOfferEnabled() {
        return this.offerEnabled;
    }

    /* JADX INFO: renamed from: Ed, reason: from getter */
    public String getAnnouncement() {
        return this.announcement;
    }

    public String Fn() {
        return getAnnouncement();
    }

    /* JADX INFO: renamed from: Gb, reason: from getter */
    public Boolean getAnnouncementFlg() {
        return this.announcementFlg;
    }

    public Boolean Gn() {
        return getAnnouncementFlg();
    }

    /* JADX INFO: renamed from: H5, reason: from getter */
    public Date getCurtainAt() {
        return this.curtainAt;
    }

    public W<EntryRequestAreaInfo> Hn() {
        return getAreaInfos();
    }

    public Date In() {
        return getCurtainAt();
    }

    public void Jd(W w10) {
        this.areaInfos = w10;
    }

    /* JADX INFO: renamed from: Je, reason: from getter */
    public Boolean getStageEnabled() {
        return this.stageEnabled;
    }

    public Boolean Jn() {
        return getOfferEnabled();
    }

    public Date Kn() {
        return getOfferEndAt();
    }

    public Date Ln() {
        return getOfferStartAt();
    }

    public void M7(Boolean bool) {
        this.stageEnabled = bool;
    }

    public void Mb(Boolean bool) {
        this.announcementFlg = bool;
    }

    public Date Mn() {
        return getOpenAt();
    }

    public void N4(String str) {
        this.stageId = str;
    }

    public Boolean Nn() {
        return getStageEnabled();
    }

    public void Og(Date date) {
        this.offerEndAt = date;
    }

    public String On() {
        return getStageId();
    }

    public String Pn() {
        return getStatusMessage();
    }

    public void Vl(Date date) {
        this.offerStartAt = date;
    }

    public void W9(Boolean bool) {
        this.offerEnabled = bool;
    }

    /* JADX INFO: renamed from: cb, reason: from getter */
    public W getAreaInfos() {
        return this.areaInfos;
    }

    public void ce(String str) {
        this.announcement = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryRequestFacilityStage)) {
            return false;
        }
        EntryRequestFacilityStage entryRequestFacilityStage = (EntryRequestFacilityStage) other;
        return C4448t.a(On(), entryRequestFacilityStage.On()) && C4448t.a(Hn(), entryRequestFacilityStage.Hn()) && C4448t.a(In(), entryRequestFacilityStage.In()) && C4448t.a(Ln(), entryRequestFacilityStage.Ln()) && C4448t.a(Kn(), entryRequestFacilityStage.Kn()) && C4448t.a(Mn(), entryRequestFacilityStage.Mn()) && C4448t.a(Pn(), entryRequestFacilityStage.Pn()) && C4448t.a(Fn(), entryRequestFacilityStage.Fn()) && C4448t.a(Gn(), entryRequestFacilityStage.Gn()) && C4448t.a(Nn(), entryRequestFacilityStage.Nn()) && C4448t.a(Jn(), entryRequestFacilityStage.Jn());
    }

    /* JADX INFO: renamed from: ge, reason: from getter */
    public String getStatusMessage() {
        return this.statusMessage;
    }

    public int hashCode() {
        return (((((((((((((((((((On().hashCode() * 31) + Hn().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (Jn() != null ? Jn().hashCode() : 0);
    }

    public void i6(Date date) {
        this.curtainAt = date;
    }

    /* JADX INFO: renamed from: k4, reason: from getter */
    public Date getOpenAt() {
        return this.openAt;
    }

    /* JADX INFO: renamed from: n4, reason: from getter */
    public String getStageId() {
        return this.stageId;
    }

    /* JADX INFO: renamed from: pi, reason: from getter */
    public Date getOfferStartAt() {
        return this.offerStartAt;
    }

    public String toString() {
        return "EntryRequestFacilityStage(stageId=" + On() + ", areaInfos=" + Hn() + ", curtainAt=" + In() + ", offerStartAt=" + Ln() + ", offerEndAt=" + Kn() + ", openAt=" + Mn() + ", statusMessage=" + Pn() + ", announcement=" + Fn() + ", announcementFlg=" + Gn() + ", stageEnabled=" + Nn() + ", offerEnabled=" + Jn() + ")";
    }

    public void u5(Date date) {
        this.openAt = date;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntryRequestFacilityStage(String str, W w10, Date date, Date date2, Date date3, Date date4, String str2, String str3, Boolean bool, Boolean bool2, Boolean bool3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new W() : w10, (i10 & 4) != 0 ? null : date, (i10 & 8) != 0 ? null : date2, (i10 & 16) != 0 ? null : date3, (i10 & 32) != 0 ? null : date4, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : bool, (i10 & 512) != 0 ? null : bool2, (i10 & 1024) != 0 ? null : bool3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntryRequestFacilityStage(String stageId, W<EntryRequestAreaInfo> areaInfos, Date date, Date date2, Date date3, Date date4, String str, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        C4448t.f(stageId, "stageId");
        C4448t.f(areaInfos, "areaInfos");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N4(stageId);
        Jd(areaInfos);
        i6(date);
        Vl(date2);
        Og(date3);
        u5(date4);
        Bl(str);
        ce(str2);
        Mb(bool);
        M7(bool2);
        W9(bool3);
    }
}
