package jp.tokyodisneyresort.portalapp.domain.data;

import O7.N;
import P7.c;
import P7.f;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1619v3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ProgramReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\ba\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BÉ\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 \"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010 \"\u0004\b4\u0010+R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010(\u001a\u0004\b<\u0010 \"\u0004\b=\u0010+R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010 \"\u0004\b@\u0010+R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010 \"\u0004\bL\u0010+R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010-\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010(\u001a\u0004\bW\u0010 \"\u0004\bX\u0010+R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010B\u001a\u0004\bZ\u0010D\"\u0004\b[\u0010FR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010B\u001a\u0004\b]\u0010D\"\u0004\b^\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010\"\"\u0004\bb\u0010cR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u00106\u001a\u0004\be\u00108\"\u0004\bf\u0010:R\"\u0010\u001c\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bg\u0010(\u001a\u0004\bh\u0010 \"\u0004\bi\u0010+R\"\u0010m\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010(\u001a\u0004\bk\u0010 \"\u0004\bl\u0010+R$\u0010q\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010(\u001a\u0004\bo\u0010 \"\u0004\bp\u0010+R$\u0010u\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010(\u001a\u0004\bs\u0010 \"\u0004\bt\u0010+R\"\u0010y\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010-\u001a\u0004\bw\u0010/\"\u0004\bx\u00101R\"\u0010}\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010`\u001a\u0004\b{\u0010\"\"\u0004\b|\u0010cR#\u0010\u0080\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b~\u0010`\u001a\u0004\b\u0005\u0010\"\"\u0004\b\u007f\u0010cR&\u0010\u0084\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0081\u0001\u0010(\u001a\u0005\b\u0082\u0001\u0010 \"\u0005\b\u0083\u0001\u0010+R,\u0010\u008b\u0001\u001a\u00030\u0085\u00012\b\u0010\u0086\u0001\u001a\u00030\u0085\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008c\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "Lio/realm/c0;", "LP7/f;", "LP7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "eventProgram", "programName", "useDate", "useDateTime", "", "seqNum", "Ljp/tokyodisneyresort/portalapp/domain/data/ChildDetail;", "childDetails", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/EventProgram;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "ln", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "e9", "setUrl", "d", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "L9", "setReceiptNo", "f", "hn", "setReservationNo", "g", "Ljava/util/Date;", "fn", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "an", "setChangeReceiptDatetime", "i", "gn", "setReservationName", "j", "ra", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "dn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "setEventProgram", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;)V", "l", "en", "setProgramName", "m", "jn", "setUseDate", "n", "kn", "setUseDateTime", "o", "I", "in", "setSeqNum", "(I)V", "p", "bn", "setChildDetails", "q", "Zm", "setAnalyticsName", "r", "Ok", "setMapId", "mapId", "s", "getLatitude", "setLatitude", "latitude", "t", "getLongitude", "setLongitude", "longitude", "u", "m5", "setInsideMap", "insideMap", "v", "ne", "setIconRes", "iconRes", "w", "setSelectedIconRes", "selectedIconRes", "x", "getTitle", "setTitle", "title", "LO7/N;", "value", "K6", "()LO7/N;", "setParkType", "(LO7/N;)V", "parkType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ProgramReservationV2 extends AbstractC1490c0 implements f, c, InterfaceC1619v3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @p050r6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @p050r6.c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @p050r6.c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @p050r6.c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @p050r6.c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @p050r6.c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @p050r6.c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @p050r6.c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @p050r6.c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @p050r6.c("eventProgram")
    private EventProgram eventProgram;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @p050r6.c("programName")
    private String programName;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @p050r6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @p050r6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @p050r6.c("seqNum")
    private int seqNum;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @p050r6.c("childDetails")
    private W<ChildDetail> childDetails;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @p050r6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ProgramReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 131071, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B0(Date date) {
        this.changeReceiptDatetime = date;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void E0(boolean z) {
        this.allInclusive = z;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    /* JADX INFO: renamed from: H6, reason: from getter */
    public EventProgram getEventProgram() {
        return this.eventProgram;
    }

    public void I(boolean z) {
        this.owner = z;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N nK6;
        EventProgram eventProgramDn = dn();
        return (eventProgramDn == null || (nK6 = eventProgramDn.K6()) == null) ? N.TDL : nK6;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: L9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    public void N(String str) {
        this.id = str;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: Ok */
    public String getMapId() {
        return getId();
    }

    public void Om(String str) {
        this.programName = str;
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public String Zm() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    public Date an() {
        return getChangeReceiptDatetime();
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public W getChildDetails() {
        return this.childDetails;
    }

    public W<ChildDetail> bn() {
        return getChildDetails();
    }

    public W<RealmString> cn() {
        return getDisplayDates();
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public EventProgram dn() {
        return getEventProgram();
    }

    @Override // P7.e
    /* JADX INFO: renamed from: e9 */
    public String getUrl() {
        return getUrl();
    }

    public String en() {
        return getProgramName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgramReservationV2)) {
            return false;
        }
        ProgramReservationV2 programReservationV2 = (ProgramReservationV2) other;
        return t.a(getId(), programReservationV2.getId()) && getOwner() == programReservationV2.getOwner() && t.a(getUrl(), programReservationV2.getUrl()) && t.a(cn(), programReservationV2.cn()) && t.a(getReceiptNo(), programReservationV2.getReceiptNo()) && t.a(hn(), programReservationV2.hn()) && t.a(fn(), programReservationV2.fn()) && t.a(an(), programReservationV2.an()) && t.a(gn(), programReservationV2.gn()) && getAllInclusive() == programReservationV2.getAllInclusive() && t.a(dn(), programReservationV2.dn()) && t.a(en(), programReservationV2.en()) && t.a(jn(), programReservationV2.jn()) && t.a(kn(), programReservationV2.kn()) && in() == programReservationV2.in() && t.a(bn(), programReservationV2.bn()) && t.a(Zm(), programReservationV2.Zm());
    }

    public Date fn() {
        return getReceiptDatetime();
    }

    public void g1(Date date) {
        this.useDateTime = date;
    }

    @Override // P7.e
    public String getId() {
        return getId();
    }

    @Override // P7.c
    public String getLatitude() {
        Venue venueCn;
        EventProgram eventProgramDn = dn();
        if (eventProgramDn == null || (venueCn = eventProgramDn.cn()) == null) {
            return null;
        }
        return venueCn.getLatitude();
    }

    @Override // P7.c
    public String getLongitude() {
        Venue venueCn;
        EventProgram eventProgramDn = dn();
        if (eventProgramDn == null || (venueCn = eventProgramDn.cn()) == null) {
            return null;
        }
        return venueCn.getLongitude();
    }

    @Override // P7.e
    public boolean getOwner() {
        return getOwner();
    }

    @Override // P7.c
    public String getTitle() {
        MeetingPlace meetingPlaceZm;
        String name;
        EventProgram eventProgramDn = dn();
        return (eventProgramDn == null || (meetingPlaceZm = eventProgramDn.Zm()) == null || (name = meetingPlaceZm.getName()) == null) ? "" : name;
    }

    public String gn() {
        return getReservationName();
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + cn().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + hn().hashCode()) * 31) + fn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + jn().hashCode()) * 31) + (kn() != null ? kn().hashCode() : 0)) * 31) + Integer.hashCode(in())) * 31) + bn().hashCode()) * 31) + Zm().hashCode();
    }

    public String hn() {
        return getReservationNo();
    }

    public void i(String str) {
        this.title = str;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public Date getUseDateTime() {
        return this.useDateTime;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: id */
    public int getSelectedIconRes() {
        return R$drawable.icon_vacation_package_05;
    }

    public int in() {
        return getSeqNum();
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    public Date jn() {
        return getUseDate();
    }

    public void k0(W w) {
        this.displayDates = w;
    }

    public void k6(EventProgram eventProgram) {
        this.eventProgram = eventProgram;
    }

    /* JADX INFO: renamed from: kd, reason: from getter */
    public String getProgramName() {
        return this.programName;
    }

    public Date kn() {
        return getUseDateTime();
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    public void ln(String str) {
        t.f(str, "<set-?>");
        N(str);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        EventProgram eventProgramDn = dn();
        if (eventProgramDn != null) {
            return eventProgramDn.m5();
        }
        return false;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    @Override // P7.c
    /* JADX INFO: renamed from: ne */
    public int getIconRes() {
        return R$drawable.icon_vacation_package_04;
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w) {
        this.childDetails = w;
    }

    public void p(String str) {
        this.latitude = str;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i) {
        this.seqNum = i;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    @Override // P7.f
    /* JADX INFO: renamed from: ra */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    public void t(boolean z) {
        this.insideMap = z;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getReservationNo() {
        return this.reservationNo;
    }

    @Override // P7.c
    public boolean ta() {
        return c.a.a(this);
    }

    public String toString() {
        return "ProgramReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + cn() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + hn() + ", receiptDatetime=" + fn() + ", changeReceiptDatetime=" + an() + ", reservationName=" + gn() + ", allInclusive=" + getAllInclusive() + ", eventProgram=" + dn() + ", programName=" + en() + ", useDate=" + jn() + ", useDateTime=" + kn() + ", seqNum=" + in() + ", childDetails=" + bn() + ", analyticsName=" + Zm() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public Date getReceiptDatetime() {
        return this.receiptDatetime;
    }

    public void w0(Date date) {
        this.receiptDatetime = date;
    }

    public void x(int i) {
        this.selectedIconRes = i;
    }

    public void y(int i) {
        this.iconRes = i;
    }

    public void z(String str) {
        this.mapId = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ProgramReservationV2(String str, boolean z, String str2, W w, String str3, String str4, Date date, Date date2, String str5, boolean z2, EventProgram eventProgram, String str6, Date date3, Date date4, int i, W w2, String str7, int i2, k kVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : str2, (i2 & 8) != 0 ? new W() : w, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? new Date() : date, (i2 & 128) != 0 ? null : date2, (i2 & 256) != 0 ? null : str5, (i2 & 512) != 0 ? false : z2, (i2 & 1024) != 0 ? null : eventProgram, (i2 & 2048) != 0 ? null : str6, (i2 & 4096) != 0 ? new Date() : date3, (i2 & 8192) != 0 ? null : date4, (i2 & 16384) != 0 ? 0 : i, (i2 & 32768) != 0 ? new W() : w2, (i2 & 65536) != 0 ? "" : str7);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProgramReservationV2(String str, boolean z, String str2, W<RealmString> w, String str3, String str4, Date date, Date date2, String str5, boolean z2, EventProgram eventProgram, String str6, Date date3, Date date4, int i, W<ChildDetail> w2, String str7) {
        t.f(str, "id");
        t.f(w, "displayDates");
        t.f(str3, "receiptNo");
        t.f(str4, "reservationNo");
        t.f(date, "receiptDatetime");
        t.f(date3, "useDate");
        t.f(w2, "childDetails");
        t.f(str7, "analyticsName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        N(str);
        I(z);
        u(str2);
        k0(w);
        h0(str3);
        Q0(str4);
        w0(date);
        B0(date2);
        F0(str5);
        E0(z2);
        k6(eventProgram);
        Om(str6);
        a0(date3);
        g1(date4);
        q1(i);
        o1(w2);
        q(str7);
        z("");
        p("");
        o("");
        i("");
    }
}
