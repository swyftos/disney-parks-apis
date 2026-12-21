package C8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ParkInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b(\u0010%\"\u0004\b/\u0010'R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u00100\u001a\u0004\b.\u00101\"\u0004\b2\u00103R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b\"\u00105\"\u0004\b6\u00107R*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u00108\u001a\u0004\b\u001c\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"LC8/H;", "Lo7/a;", "Lq7/a;", "requestStatus", "Ljava/util/Date;", "selectedDate", "", "useDateList", "LL7/N;", "selectedPark", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "parkCalendars", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "parkCondition", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "facilitySuspension", "LA8/a;", "actionsError", "<init>", "(Lq7/a;Ljava/util/Date;Ljava/util/List;LL7/N;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;LA8/a;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "Lq7/a;", "f", "()Lq7/a;", "n", "b", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "o", "(Ljava/util/Date;)V", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "d", "LL7/N;", "h", "()LL7/N;", "p", "(LL7/N;)V", "e", "l", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "m", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "k", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;)V", "LA8/a;", "()LA8/a;", "j", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends Date> useDateList;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private L7.N selectedPark;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private List<? extends ParkOperationCalendar> parkCalendars;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ParkConditionResponseV3 parkCondition;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private FacilitySuspensionResponse facilitySuspension;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private A8.a<H> actionsError;

    public H() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final A8.a<H> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FacilitySuspensionResponse getFacilitySuspension() {
        return this.facilitySuspension;
    }

    public final List<ParkOperationCalendar> d() {
        return this.parkCalendars;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ParkConditionResponseV3 getParkCondition() {
        return this.parkCondition;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final L7.N getSelectedPark() {
        return this.selectedPark;
    }

    public final List<Date> i() {
        return this.useDateList;
    }

    public final void j(A8.a<H> aVar) {
        this.actionsError = aVar;
    }

    public final void k(FacilitySuspensionResponse facilitySuspensionResponse) {
        this.facilitySuspension = facilitySuspensionResponse;
    }

    public final void l(List<? extends ParkOperationCalendar> list) {
        C4448t.f(list, "<set-?>");
        this.parkCalendars = list;
    }

    public final void m(ParkConditionResponseV3 parkConditionResponseV3) {
        this.parkCondition = parkConditionResponseV3;
    }

    public final void n(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void o(Date date) {
        C4448t.f(date, "<set-?>");
        this.selectedDate = date;
    }

    public final void p(L7.N n10) {
        this.selectedPark = n10;
    }

    public final void q(List<? extends Date> list) {
        C4448t.f(list, "<set-?>");
        this.useDateList = list;
    }

    public H(p217q7.a requestStatus, Date selectedDate, List<? extends Date> useDateList, L7.N n10, List<? extends ParkOperationCalendar> parkCalendars, ParkConditionResponseV3 parkConditionResponseV3, FacilitySuspensionResponse facilitySuspensionResponse, A8.a<H> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(selectedDate, "selectedDate");
        C4448t.f(useDateList, "useDateList");
        C4448t.f(parkCalendars, "parkCalendars");
        this.requestStatus = requestStatus;
        this.selectedDate = selectedDate;
        this.useDateList = useDateList;
        this.selectedPark = n10;
        this.parkCalendars = parkCalendars;
        this.parkCondition = parkConditionResponseV3;
        this.facilitySuspension = facilitySuspensionResponse;
        this.actionsError = aVar;
    }

    public /* synthetic */ H(p217q7.a aVar, Date date, List list, L7.N n10, List list2, ParkConditionResponseV3 parkConditionResponseV3, FacilitySuspensionResponse facilitySuspensionResponse, A8.a aVar2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p217q7.a.STILL : aVar, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? C4423q.k() : list, (i10 & 8) != 0 ? null : n10, (i10 & 16) != 0 ? C4423q.k() : list2, (i10 & 32) != 0 ? null : parkConditionResponseV3, (i10 & 64) != 0 ? null : facilitySuspensionResponse, (i10 & 128) != 0 ? null : aVar2);
    }
}
