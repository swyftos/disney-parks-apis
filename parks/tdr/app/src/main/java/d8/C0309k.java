package D8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b\u0013\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"LD8/k;", "Lw8/j;", "Lw8/t;", "requestStatus", "LU7/c;", "fastPassInfo", "", "selectedPosition", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "futureMultiAssignResponse", "LB8/a;", "actionsError", "<init>", "(Lw8/t;LU7/c;ILjp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;LB8/a;)V", "a", "Lw8/t;", "e", "()Lw8/t;", "(Lw8/t;)V", "b", "LU7/c;", "c", "()LU7/c;", "h", "(LU7/c;)V", "I", "f", "()I", "j", "(I)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "LB8/a;", "()LB8/a;", "g", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0309k implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private U7.c fastPassInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private FutureMultiAssignResponse futureMultiAssignResponse;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private B8.a<C0309k> actionsError;

    public C0309k() {
        this(null, null, 0, null, null, 31, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<C0309k> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final U7.c getFastPassInfo() {
        return this.fastPassInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FutureMultiAssignResponse getFutureMultiAssignResponse() {
        return this.futureMultiAssignResponse;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void g(B8.a<C0309k> aVar) {
        this.actionsError = aVar;
    }

    public final void h(U7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public final void i(FutureMultiAssignResponse futureMultiAssignResponse) {
        this.futureMultiAssignResponse = futureMultiAssignResponse;
    }

    public final void j(int i) {
        this.selectedPosition = i;
    }

    public C0309k(RequestStatus requestStatus, U7.c cVar, int i, FutureMultiAssignResponse futureMultiAssignResponse, B8.a<C0309k> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.fastPassInfo = cVar;
        this.selectedPosition = i;
        this.futureMultiAssignResponse = futureMultiAssignResponse;
        this.actionsError = aVar;
    }

    public /* synthetic */ C0309k(RequestStatus requestStatus, U7.c cVar, int i, FutureMultiAssignResponse futureMultiAssignResponse, B8.a aVar, int i2, C1338k c1338k) {
        this((i2 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i2 & 2) != 0 ? null : cVar, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : futureMultiAssignResponse, (i2 & 16) != 0 ? null : aVar);
    }
}
