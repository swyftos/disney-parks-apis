package C8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b\u0015\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"LC8/c;", "Lv8/k;", "Lv8/u;", "requestStatus", "", "isCardExists", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "creditCardResponse", "Lsa/a;", "creditStep", "isCardChanged", "isCardDeleted", "LA8/a;", "actionsError", "<init>", "(Lv8/u;ZLjp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;Lsa/a;ZZLA8/a;)V", "a", "Lv8/u;", "e", "()Lv8/u;", "(Lv8/u;)V", "b", "Z", "h", "()Z", "l", "(Z)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "m", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "d", "Lsa/a;", "()Lsa/a;", "n", "(Lsa/a;)V", "f", "j", "g", "k", "LA8/a;", "()LA8/a;", "i", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0744c implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean isCardExists;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private CreditCardResponse creditCardResponse;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private p246sa.a creditStep;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isCardChanged;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isCardDeleted;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private A8.a<C0744c> actionsError;

    public C0744c() {
        this(null, false, null, null, false, false, null, 127, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<C0744c> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CreditCardResponse getCreditCardResponse() {
        return this.creditCardResponse;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final p246sa.a getCreditStep() {
        return this.creditStep;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsCardChanged() {
        return this.isCardChanged;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsCardDeleted() {
        return this.isCardDeleted;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsCardExists() {
        return this.isCardExists;
    }

    public final void i(A8.a<C0744c> aVar) {
        this.actionsError = aVar;
    }

    public final void j(boolean z10) {
        this.isCardChanged = z10;
    }

    public final void k(boolean z10) {
        this.isCardDeleted = z10;
    }

    public final void l(boolean z10) {
        this.isCardExists = z10;
    }

    public final void m(CreditCardResponse creditCardResponse) {
        this.creditCardResponse = creditCardResponse;
    }

    public final void n(p246sa.a aVar) {
        this.creditStep = aVar;
    }

    public C0744c(RequestStatus requestStatus, boolean z10, CreditCardResponse creditCardResponse, p246sa.a aVar, boolean z11, boolean z12, A8.a<C0744c> aVar2) {
        C4448t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.isCardExists = z10;
        this.creditCardResponse = creditCardResponse;
        this.creditStep = aVar;
        this.isCardChanged = z11;
        this.isCardDeleted = z12;
        this.actionsError = aVar2;
    }

    public /* synthetic */ C0744c(RequestStatus requestStatus, boolean z10, CreditCardResponse creditCardResponse, p246sa.a aVar, boolean z11, boolean z12, A8.a aVar2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : creditCardResponse, (i10 & 8) != 0 ? p246sa.a.CREDIT_CONFIRM_STEP : aVar, (i10 & 16) != 0 ? false : z11, (i10 & 32) != 0 ? false : z12, (i10 & 64) != 0 ? null : aVar2);
    }
}
