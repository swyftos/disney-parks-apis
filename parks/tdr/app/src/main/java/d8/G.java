package D8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: ParkInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b'\b\u0007\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010#\u001a\u0004\b(\u0010%\"\u0004\b/\u0010'R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u00100\u001a\u0004\b.\u00101\"\u0004\b2\u00103R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u00104\u001a\u0004\b\"\u00105\"\u0004\b6\u00107R*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u00108\u001a\u0004\b\u001c\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"LD8/G;", "Ls7/a;", "Lu7/a;", "requestStatus", "Ljava/util/Date;", "selectedDate", "", "useDateList", "LO7/N;", "selectedPark", "Ljp/tokyodisneyresort/portalapp/domain/data/ParkOperationCalendar;", "parkCalendars", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "parkCondition", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "facilitySuspension", "LB8/a;", "actionsError", "<init>", "(Lu7/a;Ljava/util/Date;Ljava/util/List;LO7/N;Ljava/util/List;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;LB8/a;)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "Lu7/a;", "f", "()Lu7/a;", "n", "b", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "o", "(Ljava/util/Date;)V", "c", "Ljava/util/List;", "i", "()Ljava/util/List;", "q", "(Ljava/util/List;)V", "d", "LO7/N;", "h", "()LO7/N;", "p", "(LO7/N;)V", "e", "l", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;", "m", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ParkConditionResponseV3;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;", "k", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FacilitySuspensionResponse;)V", "LB8/a;", "()LB8/a;", "j", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Date selectedDate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends Date> useDateList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private O7.N selectedPark;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private List<? extends ParkOperationCalendar> parkCalendars;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private ParkConditionResponseV3 parkCondition;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private FacilitySuspensionResponse facilitySuspension;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private B8.a<G> actionsError;

    public G() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final B8.a<G> b() {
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
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getSelectedDate() {
        return this.selectedDate;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final O7.N getSelectedPark() {
        return this.selectedPark;
    }

    public final List<Date> i() {
        return this.useDateList;
    }

    public final void j(B8.a<G> aVar) {
        this.actionsError = aVar;
    }

    public final void k(FacilitySuspensionResponse facilitySuspensionResponse) {
        this.facilitySuspension = facilitySuspensionResponse;
    }

    public final void l(List<? extends ParkOperationCalendar> list) {
        C1346t.f(list, "<set-?>");
        this.parkCalendars = list;
    }

    public final void m(ParkConditionResponseV3 parkConditionResponseV3) {
        this.parkCondition = parkConditionResponseV3;
    }

    public final void n(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public final void o(Date date) {
        C1346t.f(date, "<set-?>");
        this.selectedDate = date;
    }

    public final void p(O7.N n) {
        this.selectedPark = n;
    }

    public final void q(List<? extends Date> list) {
        C1346t.f(list, "<set-?>");
        this.useDateList = list;
    }

    public G(u7.a requestStatus, Date selectedDate, List<? extends Date> useDateList, O7.N n, List<? extends ParkOperationCalendar> parkCalendars, ParkConditionResponseV3 parkConditionResponseV3, FacilitySuspensionResponse facilitySuspensionResponse, B8.a<G> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(selectedDate, "selectedDate");
        C1346t.f(useDateList, "useDateList");
        C1346t.f(parkCalendars, "parkCalendars");
        this.requestStatus = requestStatus;
        this.selectedDate = selectedDate;
        this.useDateList = useDateList;
        this.selectedPark = n;
        this.parkCalendars = parkCalendars;
        this.parkCondition = parkConditionResponseV3;
        this.facilitySuspension = facilitySuspensionResponse;
        this.actionsError = aVar;
    }

    public /* synthetic */ G(u7.a aVar, Date date, List list, O7.N n, List list2, ParkConditionResponseV3 parkConditionResponseV3, FacilitySuspensionResponse facilitySuspensionResponse, B8.a aVar2, int i, C1338k c1338k) {
        this((i & 1) != 0 ? u7.a.b : aVar, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? C1321q.k() : list, (i & 8) != 0 ? null : n, (i & 16) != 0 ? C1321q.k() : list2, (i & 32) != 0 ? null : parkConditionResponseV3, (i & 64) != 0 ? null : facilitySuspensionResponse, (i & 128) != 0 ? null : aVar2);
    }
}
