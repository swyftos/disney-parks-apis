package p070x8;

import M8.d;
import O7.N;
import T7.f;
import U7.l;
import b8.j;
import h8.k;
import i8.h;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p074y8.b;
import p8.q;
import q8.a;

/* JADX INFO: compiled from: MobileOrderTicketSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010;\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R$\u0010B\u001a\u0004\u0018\u00010<8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010M\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\b2\u0010G\"\u0004\bL\u0010I¨\u0006N"}, d2 = {"Lx8/Q1;", "Ly8/b;", "LU7/l;", "fastPassLogic", "Lh8/k;", "premierAccessLogic", "Lp8/q;", "ticketLogic", "LT7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Li8/h;", "priorityPassLogic", "Lb8/f;", "mobileOrderLogic", "<init>", "(LU7/l;Lh8/k;Lp8/q;LT7/f;Lq8/a;Li8/h;Lb8/f;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "Lb8/j;", "y", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "b", "LU7/l;", "B", "()LU7/l;", "c", "Lh8/k;", "x", "()Lh8/k;", "d", "Lp8/q;", "o", "()Lp8/q;", "e", "LT7/f;", "E", "()LT7/f;", "f", "Lq8/a;", "j", "()Lq8/a;", "g", "Li8/h;", "G", "()Li8/h;", "h", "Lb8/f;", "w", "()Lb8/f;", "LM8/d;", "i", "LM8/d;", "A", "()LM8/d;", "serviceType", "LO7/l;", "LO7/l;", "a6", "()LO7/l;", "F", "(LO7/l;)V", "facilityCategory", "", "k", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "facilityCode", "l", "m", "mobileOrderId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Q1 implements b {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final b8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final d serviceType;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private O7.l facilityCategory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private String mobileOrderId;

    @o7.a
    public Q1(l fastPassLogic, k premierAccessLogic, q ticketLogic, f facilityLogic, a ticketAndHistoryLogic, h priorityPassLogic, b8.f mobileOrderLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(premierAccessLogic, "premierAccessLogic");
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        C1346t.f(mobileOrderLogic, "mobileOrderLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.serviceType = d.MOBILE_ORDER;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public d getServiceType() {
        return this.serviceType;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: B, reason: from getter */
    public l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p074y8.b
    public ActionCreate C() {
        return b.C0213b.c(this);
    }

    @Override // p074y8.b
    public ActionCreate D(p8.a aVar) {
        return b.C0213b.s(this, aVar);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: E, reason: from getter */
    public f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p074y8.b
    public void F(O7.l lVar) {
        this.facilityCategory = lVar;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: G, reason: from getter */
    public h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    @Override // p074y8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: a6, reason: from getter */
    public O7.l getFacilityCategory() {
        return this.facilityCategory;
    }

    @Override // p074y8.b
    public ActionCreate b() {
        return b.C0213b.k(this);
    }

    @Override // p074y8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return b.C0213b.h(this, bVar, str, str2);
    }

    @Override // p074y8.b
    public ActionCreate d(String str, String str2, String str3) {
        return b.C0213b.e(this, str, str2, str3);
    }

    @Override // p074y8.b
    public ActionCreate e() {
        return b.C0213b.g(this);
    }

    public ActionCreate f(String str) {
        return b.C0213b.m(this, str);
    }

    @Override // p074y8.b
    public ActionCreate g(String str) {
        return b.C0213b.r(this, str);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: h, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    @Override // p074y8.b
    public ActionCreate i() {
        return b.C0213b.f(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: j, reason: from getter */
    public a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    @Override // p074y8.b
    public ActionCreate k() {
        return b.C0213b.b(this);
    }

    @Override // p074y8.b
    public ActionCreate l() {
        return b.C0213b.d(this);
    }

    @Override // p074y8.b
    public void m(String str) {
        this.mobileOrderId = str;
    }

    @Override // p074y8.b
    public ActionCreate n() {
        return b.C0213b.o(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public q getTicketLogic() {
        return this.ticketLogic;
    }

    @Override // p074y8.b
    public ActionCreate q() {
        return b.C0213b.p(this);
    }

    @Override // p074y8.b
    public ActionCreate r(N n) {
        return b.C0213b.q(this, n);
    }

    @Override // p074y8.b
    public ActionCreate s(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0213b.n(this, bVar);
    }

    @Override // p074y8.b
    public ActionCreate t() {
        return b.C0213b.j(this);
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: w, reason: from getter */
    public b8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    @Override // p074y8.b
    /* JADX INFO: renamed from: x, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p074y8.b
    public List<j> y(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        C1346t.f(ticketGroupTickets, "ticketGroupTickets");
        return getMobileOrderLogic().j(ticketGroupTickets);
    }

    @Override // p074y8.b
    public ActionCreate z() {
        return b.C0213b.a(this);
    }
}
