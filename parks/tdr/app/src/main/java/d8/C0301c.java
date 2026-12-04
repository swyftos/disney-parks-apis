package D8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\b\u0007\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0010\u0010\u0014R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b \u0010\"\"\u0004\b#\u0010$R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0016\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b\u0015\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"LD8/c;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "isCardExists", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "creditCardResponse", "Lta/a;", "creditStep", "isCardChanged", "isCardDeleted", "LB8/a;", "actionsError", "<init>", "(Lw8/t;ZLjp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;Lta/a;ZZLB8/a;)V", "a", "Lw8/t;", "e", "()Lw8/t;", "(Lw8/t;)V", "b", "Z", "h", "()Z", "l", "(Z)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "m", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "d", "Lta/a;", "()Lta/a;", "n", "(Lta/a;)V", "f", "j", "g", "k", "LB8/a;", "()LB8/a;", "i", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0301c implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private boolean isCardExists;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private CreditCardResponse creditCardResponse;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private p058ta.a creditStep;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private boolean isCardChanged;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean isCardDeleted;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private B8.a<C0301c> actionsError;

    public C0301c() {
        this(null, false, null, null, false, false, null, 127, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<C0301c> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CreditCardResponse getCreditCardResponse() {
        return this.creditCardResponse;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final p058ta.a getCreditStep() {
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

    public final void i(B8.a<C0301c> aVar) {
        this.actionsError = aVar;
    }

    public final void j(boolean z) {
        this.isCardChanged = z;
    }

    public final void k(boolean z) {
        this.isCardDeleted = z;
    }

    public final void l(boolean z) {
        this.isCardExists = z;
    }

    public final void m(CreditCardResponse creditCardResponse) {
        this.creditCardResponse = creditCardResponse;
    }

    public final void n(p058ta.a aVar) {
        this.creditStep = aVar;
    }

    public C0301c(RequestStatus requestStatus, boolean z, CreditCardResponse creditCardResponse, p058ta.a aVar, boolean z2, boolean z3, B8.a<C0301c> aVar2) {
        C1346t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.isCardExists = z;
        this.creditCardResponse = creditCardResponse;
        this.creditStep = aVar;
        this.isCardChanged = z2;
        this.isCardDeleted = z3;
        this.actionsError = aVar2;
    }

    public /* synthetic */ C0301c(RequestStatus requestStatus, boolean z, CreditCardResponse creditCardResponse, p058ta.a aVar, boolean z2, boolean z3, B8.a aVar2, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : creditCardResponse, (i & 8) != 0 ? p058ta.a.CREDIT_CONFIRM_STEP : aVar, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? null : aVar2);
    }
}
