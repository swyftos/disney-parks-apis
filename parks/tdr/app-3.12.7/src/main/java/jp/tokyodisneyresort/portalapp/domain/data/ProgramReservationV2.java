package jp.tokyodisneyresort.portalapp.domain.data;

import L7.N;
import M7.c;
import M7.f;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3620z3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.R$drawable;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ProgramReservationV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\bb\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003BÉ\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010 \"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010(\u001a\u0004\b3\u0010 \"\u0004\b4\u0010+R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\f\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010(\u001a\u0004\b<\u0010 \"\u0004\b=\u0010+R\"\u0010\r\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b>\u0010(\u001a\u0004\b?\u0010 \"\u0004\b@\u0010+R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bJ\u0010(\u001a\u0004\bK\u0010 \"\u0004\bL\u0010+R\"\u0010\u0012\u001a\u00020\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010-\u001a\u0004\bN\u0010/\"\u0004\bO\u00101R$\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bV\u0010(\u001a\u0004\bW\u0010 \"\u0004\bX\u0010+R\"\u0010\u0016\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010B\u001a\u0004\bZ\u0010D\"\u0004\b[\u0010FR$\u0010\u0017\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\\\u0010B\u001a\u0004\b]\u0010D\"\u0004\b^\u0010FR\"\u0010\u0019\u001a\u00020\u00188\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010\"\"\u0004\bb\u0010cR(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bd\u00106\u001a\u0004\be\u00108\"\u0004\bf\u0010:R\"\u0010\u001c\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bg\u0010(\u001a\u0004\bh\u0010 \"\u0004\bi\u0010+R\"\u0010m\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bj\u0010(\u001a\u0004\bk\u0010 \"\u0004\bl\u0010+R$\u0010q\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bn\u0010(\u001a\u0004\bo\u0010 \"\u0004\bp\u0010+R$\u0010u\u001a\u0004\u0018\u00010\u00048V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\br\u0010(\u001a\u0004\bs\u0010 \"\u0004\bt\u0010+R\"\u0010y\u001a\u00020\u00068V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bv\u0010-\u001a\u0004\bw\u0010/\"\u0004\bx\u00101R\"\u0010}\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bz\u0010`\u001a\u0004\b{\u0010\"\"\u0004\b|\u0010cR$\u0010\u0081\u0001\u001a\u00020\u00188V@\u0016X\u0096\u000e¢\u0006\u0013\n\u0004\b~\u0010`\u001a\u0004\b\u007f\u0010\"\"\u0005\b\u0080\u0001\u0010cR&\u0010\u0085\u0001\u001a\u00020\u00048V@\u0016X\u0096\u000e¢\u0006\u0015\n\u0005\b\u0082\u0001\u0010(\u001a\u0005\b\u0083\u0001\u0010 \"\u0005\b\u0084\u0001\u0010+R,\u0010\u008c\u0001\u001a\u00030\u0086\u00012\b\u0010\u0087\u0001\u001a\u00030\u0086\u00018V@VX\u0096\u000e¢\u0006\u0010\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001¨\u0006\u008d\u0001"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ProgramReservationV2;", "Lio/realm/c0;", "LM7/f;", "LM7/c;", "", "id", "", "owner", "url", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "displayDates", "receiptNo", "reservationNo", "Ljava/util/Date;", "receiptDatetime", "changeReceiptDatetime", "reservationName", "allInclusive", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "eventProgram", "programName", "useDate", "useDateTime", "", "seqNum", "Ljp/tokyodisneyresort/portalapp/domain/data/ChildDetail;", "childDetails", "analyticsName", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;ZLjp/tokyodisneyresort/portalapp/domain/data/EventProgram;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ILio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getId", "Rn", "(Ljava/lang/String;)V", "b", "Z", "getOwner", "()Z", "setOwner", "(Z)V", "c", "i9", "setUrl", "d", "Lio/realm/W;", "In", "()Lio/realm/W;", "setDisplayDates", "(Lio/realm/W;)V", "e", "S9", "setReceiptNo", "f", "Nn", "setReservationNo", "g", "Ljava/util/Date;", "Ln", "()Ljava/util/Date;", "setReceiptDatetime", "(Ljava/util/Date;)V", "h", "Gn", "setChangeReceiptDatetime", "i", "Mn", "setReservationName", "j", "za", "setAllInclusive", "k", "Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "Jn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;", "setEventProgram", "(Ljp/tokyodisneyresort/portalapp/domain/data/EventProgram;)V", "l", "Kn", "setProgramName", "m", "Pn", "setUseDate", "n", "Qn", "setUseDateTime", "o", "I", "On", "setSeqNum", "(I)V", "p", "Hn", "setChildDetails", "q", "Fn", "setAnalyticsName", "r", "pl", "setMapId", "mapId", "s", "getLatitude", "setLatitude", "latitude", "t", "getLongitude", "setLongitude", "longitude", "u", "m5", "setInsideMap", "insideMap", "v", "Ce", "setIconRes", "iconRes", "w", "wd", "setSelectedIconRes", "selectedIconRes", "x", "getTitle", "setTitle", "title", "LL7/N;", "value", "K6", "()LL7/N;", "setParkType", "(LL7/N;)V", "parkType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ProgramReservationV2 extends AbstractC3465c0 implements f, c, InterfaceC3620z3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("url")
    private String url;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("displayDates")
    private W<RealmString> displayDates;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("receiptNo")
    private String receiptNo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservationNo")
    private String reservationNo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("receiptDatetime")
    private Date receiptDatetime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("changeReceiptDatetime")
    private Date changeReceiptDatetime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("reservationName")
    private String reservationName;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("allInclusive")
    private boolean allInclusive;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("eventProgram")
    private EventProgram eventProgram;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("programName")
    private String programName;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDate")
    private Date useDate;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("useDateTime")
    private Date useDateTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("seqNum")
    private int seqNum;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("childDetails")
    private W<ChildDetail> childDetails;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @p177n6.c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mapId;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private String latitude;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private String longitude;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private boolean insideMap;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int iconRes;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int selectedIconRes;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private String title;

    /* JADX WARN: Multi-variable type inference failed */
    public ProgramReservationV2() {
        this(null, false, null, null, null, null, null, null, null, false, null, null, null, null, 0, null, null, 131071, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
    }

    public void B0(Date date) {
        this.changeReceiptDatetime = date;
    }

    @Override // M7.c
    public boolean Ba() {
        return c.a.a(this);
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public String getMapId() {
        return this.mapId;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: Ce */
    public int getIconRes() {
        return R$drawable.icon_vacation_package_04;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public int getSelectedIconRes() {
        return this.selectedIconRes;
    }

    public void E0(boolean z10) {
        this.allInclusive = z10;
    }

    public void F0(String str) {
        this.reservationName = str;
    }

    public String Fn() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public Date getChangeReceiptDatetime() {
        return this.changeReceiptDatetime;
    }

    public Date Gn() {
        return getChangeReceiptDatetime();
    }

    /* JADX INFO: renamed from: H6, reason: from getter */
    public EventProgram getEventProgram() {
        return this.eventProgram;
    }

    public W<ChildDetail> Hn() {
        return getChildDetails();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public W<RealmString> In() {
        return getDisplayDates();
    }

    public EventProgram Jn() {
        return getEventProgram();
    }

    @Override // M7.c
    /* JADX INFO: renamed from: K6 */
    public N getParkType() {
        N nK6;
        EventProgram eventProgramJn = Jn();
        return (eventProgramJn == null || (nK6 = eventProgramJn.K6()) == null) ? N.TDL : nK6;
    }

    public String Kn() {
        return getProgramName();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    public Date Ln() {
        return getReceiptDatetime();
    }

    public String Mn() {
        return getReservationName();
    }

    public void N(String str) {
        this.id = str;
    }

    public String Nn() {
        return getReservationNo();
    }

    public int On() {
        return getSeqNum();
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public String getReservationName() {
        return this.reservationName;
    }

    public Date Pn() {
        return getUseDate();
    }

    public void Q0(String str) {
        this.reservationNo = str;
    }

    public Date Qn() {
        return getUseDateTime();
    }

    public void Rn(String str) {
        C4448t.f(str, "<set-?>");
        N(str);
    }

    @Override // M7.f
    /* JADX INFO: renamed from: S9 */
    public String getReceiptNo() {
        return getReceiptNo();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public String getId() {
        return this.id;
    }

    public void a0(Date date) {
        this.useDate = date;
    }

    /* JADX INFO: renamed from: b1, reason: from getter */
    public W getChildDetails() {
        return this.childDetails;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public W getDisplayDates() {
        return this.displayDates;
    }

    /* JADX INFO: renamed from: d1, reason: from getter */
    public int getSeqNum() {
        return this.seqNum;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProgramReservationV2)) {
            return false;
        }
        ProgramReservationV2 programReservationV2 = (ProgramReservationV2) other;
        return C4448t.a(getId(), programReservationV2.getId()) && getOwner() == programReservationV2.getOwner() && C4448t.a(getUrl(), programReservationV2.getUrl()) && C4448t.a(In(), programReservationV2.In()) && C4448t.a(getReceiptNo(), programReservationV2.getReceiptNo()) && C4448t.a(Nn(), programReservationV2.Nn()) && C4448t.a(Ln(), programReservationV2.Ln()) && C4448t.a(Gn(), programReservationV2.Gn()) && C4448t.a(Mn(), programReservationV2.Mn()) && getAllInclusive() == programReservationV2.getAllInclusive() && C4448t.a(Jn(), programReservationV2.Jn()) && C4448t.a(Kn(), programReservationV2.Kn()) && C4448t.a(Pn(), programReservationV2.Pn()) && C4448t.a(Qn(), programReservationV2.Qn()) && On() == programReservationV2.On() && C4448t.a(Hn(), programReservationV2.Hn()) && C4448t.a(Fn(), programReservationV2.Fn());
    }

    public void g1(Date date) {
        this.useDateTime = date;
    }

    @Override // M7.e
    public String getId() {
        return getId();
    }

    @Override // M7.c
    public String getLatitude() {
        Venue venueIn;
        EventProgram eventProgramJn = Jn();
        if (eventProgramJn == null || (venueIn = eventProgramJn.In()) == null) {
            return null;
        }
        return venueIn.getLatitude();
    }

    @Override // M7.c
    public String getLongitude() {
        Venue venueIn;
        EventProgram eventProgramJn = Jn();
        if (eventProgramJn == null || (venueIn = eventProgramJn.In()) == null) {
            return null;
        }
        return venueIn.getLongitude();
    }

    @Override // M7.e
    public boolean getOwner() {
        return getOwner();
    }

    @Override // M7.c
    public String getTitle() {
        MeetingPlace meetingPlaceFn;
        String name;
        EventProgram eventProgramJn = Jn();
        return (eventProgramJn == null || (meetingPlaceFn = eventProgramJn.Fn()) == null || (name = meetingPlaceFn.getName()) == null) ? "" : name;
    }

    public void h(String str) {
        this.title = str;
    }

    public void h0(String str) {
        this.receiptNo = str;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((getId().hashCode() * 31) + Boolean.hashCode(getOwner())) * 31) + (getUrl() == null ? 0 : getUrl().hashCode())) * 31) + In().hashCode()) * 31) + getReceiptNo().hashCode()) * 31) + Nn().hashCode()) * 31) + Ln().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Boolean.hashCode(getAllInclusive())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + Pn().hashCode()) * 31) + (Qn() != null ? Qn().hashCode() : 0)) * 31) + Integer.hashCode(On())) * 31) + Hn().hashCode()) * 31) + Fn().hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public Date getUseDate() {
        return this.useDate;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public Date getUseDateTime() {
        return this.useDateTime;
    }

    @Override // M7.e
    /* JADX INFO: renamed from: i9 */
    public String getUrl() {
        return getUrl();
    }

    public void k0(W w10) {
        this.displayDates = w10;
    }

    public void k6(EventProgram eventProgram) {
        this.eventProgram = eventProgram;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public String getReceiptNo() {
        return this.receiptNo;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public String getLatitude() {
        return this.latitude;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: m5 */
    public boolean getInsideMap() {
        EventProgram eventProgramJn = Jn();
        if (eventProgramJn != null) {
            return eventProgramJn.m5();
        }
        return false;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public String getLongitude() {
        return this.longitude;
    }

    public void o(String str) {
        this.longitude = str;
    }

    public void o1(W w10) {
        this.childDetails = w10;
    }

    public void p(String str) {
        this.latitude = str;
    }

    @Override // M7.c
    /* JADX INFO: renamed from: pl */
    public String getMapId() {
        return getId();
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    public void q1(int i10) {
        this.seqNum = i10;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public boolean getInsideMap() {
        return this.insideMap;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public boolean getAllInclusive() {
        return this.allInclusive;
    }

    public void t(boolean z10) {
        this.insideMap = z10;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public String getReservationNo() {
        return this.reservationNo;
    }

    public String toString() {
        return "ProgramReservationV2(id=" + getId() + ", owner=" + getOwner() + ", url=" + getUrl() + ", displayDates=" + In() + ", receiptNo=" + getReceiptNo() + ", reservationNo=" + Nn() + ", receiptDatetime=" + Ln() + ", changeReceiptDatetime=" + Gn() + ", reservationName=" + Mn() + ", allInclusive=" + getAllInclusive() + ", eventProgram=" + Jn() + ", programName=" + Kn() + ", useDate=" + Pn() + ", useDateTime=" + Qn() + ", seqNum=" + On() + ", childDetails=" + Hn() + ", analyticsName=" + Fn() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    public void un(String str) {
        this.programName = str;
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

    @Override // M7.c
    /* JADX INFO: renamed from: wd */
    public int getSelectedIconRes() {
        return R$drawable.icon_vacation_package_05;
    }

    public void x(int i10) {
        this.selectedIconRes = i10;
    }

    public void y(int i10) {
        this.iconRes = i10;
    }

    /* JADX INFO: renamed from: yd, reason: from getter */
    public String getProgramName() {
        return this.programName;
    }

    public void z(String str) {
        this.mapId = str;
    }

    @Override // M7.f
    /* JADX INFO: renamed from: za */
    public boolean getAllInclusive() {
        return getAllInclusive();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ProgramReservationV2(String str, boolean z10, String str2, W w10, String str3, String str4, Date date, Date date2, String str5, boolean z11, EventProgram eventProgram, String str6, Date date3, Date date4, int i10, W w11, String str7, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? false : z10, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? new W() : w10, (i11 & 16) != 0 ? "" : str3, (i11 & 32) != 0 ? "" : str4, (i11 & 64) != 0 ? new Date() : date, (i11 & 128) != 0 ? null : date2, (i11 & 256) != 0 ? null : str5, (i11 & 512) != 0 ? false : z11, (i11 & 1024) != 0 ? null : eventProgram, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? new Date() : date3, (i11 & 8192) != 0 ? null : date4, (i11 & 16384) != 0 ? 0 : i10, (i11 & 32768) != 0 ? new W() : w11, (i11 & 65536) != 0 ? "" : str7);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ProgramReservationV2(String id, boolean z10, String str, W<RealmString> displayDates, String receiptNo, String reservationNo, Date receiptDatetime, Date date, String str2, boolean z11, EventProgram eventProgram, String str3, Date useDate, Date date2, int i10, W<ChildDetail> childDetails, String analyticsName) {
        C4448t.f(id, "id");
        C4448t.f(displayDates, "displayDates");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(reservationNo, "reservationNo");
        C4448t.f(receiptDatetime, "receiptDatetime");
        C4448t.f(useDate, "useDate");
        C4448t.f(childDetails, "childDetails");
        C4448t.f(analyticsName, "analyticsName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        N(id);
        I(z10);
        u(str);
        k0(displayDates);
        h0(receiptNo);
        Q0(reservationNo);
        w0(receiptDatetime);
        B0(date);
        F0(str2);
        E0(z11);
        k6(eventProgram);
        un(str3);
        a0(useDate);
        g1(date2);
        q1(i10);
        o1(childDetails);
        q(analyticsName);
        z("");
        p("");
        o("");
        h("");
    }
}
