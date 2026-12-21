package C8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010#\u001a\u0004\b\u0013\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"LC8/k;", "Lv8/k;", "Lv8/u;", "requestStatus", "LR7/c;", "fastPassInfo", "", "selectedPosition", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "futureMultiAssignResponse", "LA8/a;", "actionsError", "<init>", "(Lv8/u;LR7/c;ILjp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;LA8/a;)V", "a", "Lv8/u;", "e", "()Lv8/u;", "(Lv8/u;)V", "b", "LR7/c;", "c", "()LR7/c;", "h", "(LR7/c;)V", "I", "f", "()I", "j", "(I)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;", "i", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FutureMultiAssignResponse;)V", "LA8/a;", "()LA8/a;", "g", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0752k implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private R7.c fastPassInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int selectedPosition;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private FutureMultiAssignResponse futureMultiAssignResponse;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private A8.a<C0752k> actionsError;

    public C0752k() {
        this(null, null, 0, null, null, 31, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<C0752k> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final R7.c getFastPassInfo() {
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

    public final void g(A8.a<C0752k> aVar) {
        this.actionsError = aVar;
    }

    public final void h(R7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public final void i(FutureMultiAssignResponse futureMultiAssignResponse) {
        this.futureMultiAssignResponse = futureMultiAssignResponse;
    }

    public final void j(int i10) {
        this.selectedPosition = i10;
    }

    public C0752k(RequestStatus requestStatus, R7.c cVar, int i10, FutureMultiAssignResponse futureMultiAssignResponse, A8.a<C0752k> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.fastPassInfo = cVar;
        this.selectedPosition = i10;
        this.futureMultiAssignResponse = futureMultiAssignResponse;
        this.actionsError = aVar;
    }

    public /* synthetic */ C0752k(RequestStatus requestStatus, R7.c cVar, int i10, FutureMultiAssignResponse futureMultiAssignResponse, A8.a aVar, int i11, C4440k c4440k) {
        this((i11 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i11 & 2) != 0 ? null : cVar, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : futureMultiAssignResponse, (i11 & 16) != 0 ? null : aVar);
    }
}
