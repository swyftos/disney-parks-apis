package p296w8;

import L7.EnumC1451l;
import L7.N;
import L8.d;
import Q7.f;
import R7.l;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import p009a8.MobileOrderTicket;
import p088g8.k;
import p101h8.h;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p205p8.InterfaceC4805a;
import p218q8.a;
import p283v8.ActionCreate;
import p309x8.b;

/* JADX INFO: renamed from: w8.b2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MobileOrderTicketSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010:\u001a\u0002068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u00107\u001a\u0004\b8\u00109R$\u0010B\u001a\u0004\u0018\u00010;8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010J\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010L\u001a\u0004\u0018\u00010C8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010E\u001a\u0004\b.\u0010G\"\u0004\bK\u0010I¨\u0006M"}, d2 = {"Lw8/b2;", "Lx8/b;", "LR7/l;", "fastPassLogic", "Lg8/k;", "premierAccessLogic", "Lp8/C;", "ticketLogic", "LQ7/f;", "facilityLogic", "Lq8/a;", "ticketAndHistoryLogic", "Lh8/h;", "priorityPassLogic", "La8/f;", "mobileOrderLogic", "<init>", "(LR7/l;Lg8/k;Lp8/C;LQ7/f;Lq8/a;Lh8/h;La8/f;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "type", "", "Ljp/tokyodisneyresort/portalapp/domain/data/TicketGroupTicketV3;", "ticketGroupTickets", "La8/j;", "x", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;Ljava/util/List;)Ljava/util/List;", "b", "LR7/l;", "A", "()LR7/l;", "c", "Lg8/k;", "v", "()Lg8/k;", "d", "Lp8/C;", "o", "()Lp8/C;", "e", "LQ7/f;", "D", "()LQ7/f;", "f", "Lq8/a;", "i", "()Lq8/a;", "g", "Lh8/h;", "F", "()Lh8/h;", "h", "La8/f;", "u", "()La8/f;", "LL8/d;", "LL8/d;", "z", "()LL8/d;", "serviceType", "LL7/l;", "j", "LL7/l;", "a6", "()LL7/l;", "E", "(LL7/l;)V", "facilityCategory", "", "k", "Ljava/lang/String;", "a4", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", "facilityCode", "l", "mobileOrderId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5488b2 implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final k premierAccessLogic;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final a ticketAndHistoryLogic;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final h priorityPassLogic;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final p009a8.f mobileOrderLogic;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final d serviceType;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private EnumC1451l facilityCategory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String facilityCode;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private String mobileOrderId;

    @p139k7.a
    public C5488b2(l fastPassLogic, k premierAccessLogic, C ticketLogic, f facilityLogic, a ticketAndHistoryLogic, h priorityPassLogic, p009a8.f mobileOrderLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(premierAccessLogic, "premierAccessLogic");
        C4448t.f(ticketLogic, "ticketLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(ticketAndHistoryLogic, "ticketAndHistoryLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        C4448t.f(mobileOrderLogic, "mobileOrderLogic");
        this.fastPassLogic = fastPassLogic;
        this.premierAccessLogic = premierAccessLogic;
        this.ticketLogic = ticketLogic;
        this.facilityLogic = facilityLogic;
        this.ticketAndHistoryLogic = ticketAndHistoryLogic;
        this.priorityPassLogic = priorityPassLogic;
        this.mobileOrderLogic = mobileOrderLogic;
        this.serviceType = d.MOBILE_ORDER;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: A, reason: from getter */
    public l getFastPassLogic() {
        return this.fastPassLogic;
    }

    @Override // p309x8.b
    public ActionCreate B() {
        return b.C0570b.c(this);
    }

    @Override // p309x8.b
    public ActionCreate C(InterfaceC4805a interfaceC4805a) {
        return b.C0570b.r(this, interfaceC4805a);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: D, reason: from getter */
    public f getFacilityLogic() {
        return this.facilityLogic;
    }

    @Override // p309x8.b
    public void E(EnumC1451l enumC1451l) {
        this.facilityCategory = enumC1451l;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: F, reason: from getter */
    public h getPriorityPassLogic() {
        return this.priorityPassLogic;
    }

    @Override // p309x8.b
    public void a(String str) {
        this.facilityCode = str;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: a4, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: a6, reason: from getter */
    public EnumC1451l getFacilityCategory() {
        return this.facilityCategory;
    }

    @Override // p309x8.b
    public ActionCreate b() {
        return b.C0570b.j(this);
    }

    @Override // p309x8.b
    public ActionCreate c(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, String str, String str2) {
        return b.C0570b.g(this, bVar, str, str2);
    }

    @Override // p309x8.b
    public ActionCreate d(String str, String str2, String str3) {
        return b.C0570b.e(this, str, str2, str3);
    }

    public ActionCreate e(String str) {
        return b.C0570b.l(this, str);
    }

    @Override // p309x8.b
    public ActionCreate f(String str) {
        return b.C0570b.q(this, str);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: g, reason: from getter */
    public String getMobileOrderId() {
        return this.mobileOrderId;
    }

    @Override // p309x8.b
    public ActionCreate h() {
        return b.C0570b.f(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: i, reason: from getter */
    public a getTicketAndHistoryLogic() {
        return this.ticketAndHistoryLogic;
    }

    @Override // p309x8.b
    public ActionCreate j() {
        return b.C0570b.b(this);
    }

    @Override // p309x8.b
    public ActionCreate k() {
        return b.C0570b.d(this);
    }

    @Override // p309x8.b
    public void l(String str) {
        this.mobileOrderId = str;
    }

    @Override // p309x8.b
    public ActionCreate n() {
        return b.C0570b.n(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: o, reason: from getter */
    public C getTicketLogic() {
        return this.ticketLogic;
    }

    @Override // p309x8.b
    public ActionCreate p() {
        return b.C0570b.o(this);
    }

    @Override // p309x8.b
    public ActionCreate q(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar) {
        return b.C0570b.m(this, bVar);
    }

    @Override // p309x8.b
    public ActionCreate r() {
        return b.C0570b.i(this);
    }

    @Override // p309x8.b
    public ActionCreate t(N n10) {
        return b.C0570b.p(this, n10);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: u, reason: from getter */
    public p009a8.f getMobileOrderLogic() {
        return this.mobileOrderLogic;
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: v, reason: from getter */
    public k getPremierAccessLogic() {
        return this.premierAccessLogic;
    }

    @Override // p309x8.b
    public List<MobileOrderTicket> x(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b type, List<? extends TicketGroupTicketV3> ticketGroupTickets) {
        C4448t.f(ticketGroupTickets, "ticketGroupTickets");
        return getMobileOrderLogic().j(ticketGroupTickets);
    }

    @Override // p309x8.b
    public ActionCreate y() {
        return b.C0570b.a(this);
    }

    @Override // p309x8.b
    /* JADX INFO: renamed from: z, reason: from getter */
    public d getServiceType() {
        return this.serviceType;
    }
}
