package f00;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;
import ln0.h0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001@J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00103R\u0018\u00105\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u0018\u00106\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00103R\u0016\u00107\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010\u0010R\u0016\u00108\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00109R\u0016\u0010;\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006A"}, d2 = {"Lf00/l;", "Landroidx/lifecycle/r1;", "Lf00/q;", "gate", "", "L", "(Lf00/q;)V", "G", "()V", "H", "", "F", "()Z", "N", "", "sizePx", "I", "(I)V", "", "screenWidthDp", "", "milPerPoint", "J", "(FD)V", "onCleared", "O", "E", "", "content", "K", "(Ljava/lang/String;)D", "Lf00/k;", "state", "M", "(Lf00/k;)Ljava/lang/String;", "Lln0/d0;", "_uiState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lln0/h0;", "Lf00/j;", "events", "Lln0/h0;", "getEvents", "()Lln0/h0;", "Lkotlinx/coroutines/f2;", "encodeJob", "Lkotlinx/coroutines/f2;", "refreshJob", "loadBarcodeJob", "statusErrorRetryJob", "lastViewportPx", "lastScreenWidthDp", "D", "lastMilPerPoint", "geofenceGate", "Lf00/q;", "returnGeofenceRequiredOnNextAppear", "Z", "Companion", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVendedOrderDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,1062:1\n230#2,5:1063\n230#2,5:1068\n230#2,5:1073\n230#2,3:1078\n233#2,2:1082\n230#2,5:1084\n230#2,5:1089\n230#2,5:1094\n230#2,5:1099\n230#2,5:1117\n230#2,5:1122\n230#2,5:1127\n230#2,5:1132\n230#2,5:1137\n230#2,5:1142\n1#3:1081\n375#4:1104\n375#4:1105\n116#5,11:1106\n*S KotlinDebug\n*F\n+ 1 VendedOrderDetailsViewModel.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/VendedOrderDetailsViewModel\n*L\n98#1:1063,5\n120#1:1068,5\n142#1:1073,5\n171#1:1078,3\n171#1:1082,2\n193#1:1084,5\n388#1:1089,5\n395#1:1094,5\n548#1:1099,5\n730#1:1117,5\n758#1:1122,5\n822#1:1127,5\n845#1:1132,5\n864#1:1137,5\n883#1:1142,5\n580#1:1104\n631#1:1105\n672#1:1106,11\n*E\n"})
public final class l extends r1 {
    private final d0<VendedOrderDetailsUiState> _uiState;
    private f2 encodeJob;
    private final h0<j> events;
    private q geofenceGate;
    private double lastMilPerPoint;
    private double lastScreenWidthDp;
    private int lastViewportPx;
    private f2 loadBarcodeJob;
    private f2 refreshJob;
    private boolean returnGeofenceRequiredOnNextAppear;
    private f2 statusErrorRetryJob;
    private final StateFlow<VendedOrderDetailsUiState> uiState;
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lf00/l$a;", "", "<init>", "()V", "", "MILLIS_PER_SECOND", "J", "", "ON_APPEAR_SKIP", "Ljava/lang/String;", "LOAD_BARCODE_SKIP", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void E() {
        if (((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload() != null && this.lastViewportPx > 0) {
            f2 f2Var = this.encodeJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            s1.a(this);
            throw null;
        }
    }

    private final double K(String content) {
        if (this.lastScreenWidthDp <= 0.0d) {
            return 0.75d;
        }
        Double dValueOf = Double.valueOf(this.lastMilPerPoint);
        if (dValueOf.doubleValue() <= 0.0d) {
            dValueOf = null;
        }
        return e00.a.INSTANCE.b(content, this.lastScreenWidthDp, dValueOf != null ? dValueOf.doubleValue() : 6.15d);
    }

    private final String M(VendedOrderDetailsUiState state) {
        c panelStyle = state.getPanelStyle();
        boolean isLoading = state.getIsLoading();
        h materialState = state.getMaterialState();
        String inlineErrorTitle = state.getInlineErrorTitle();
        return "visiblePanel=" + panelStyle + " loading=" + isLoading + " material=" + materialState + " inlineTitle=" + (inlineErrorTitle != null ? StringsKt.take(inlineErrorTitle, 24) : null) + " qr=" + (state.getQrPayload() != null) + " orderState=" + state.getOrderState() + " orderId=" + StringsKt.takeLast(state.getOrderVnId(), 8);
    }

    private final void O() {
        f2 f2Var = this.statusErrorRetryJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.statusErrorRetryJob = null;
    }

    public final boolean F() {
        ((VendedOrderDetailsUiState) this._uiState.getValue()).getMaterialState();
        return false;
    }

    public final void G() {
        this.returnGeofenceRequiredOnNextAppear = true;
    }

    public final void H() {
        p.a("onDisappear", M((VendedOrderDetailsUiState) this._uiState.getValue()));
        if (((VendedOrderDetailsUiState) this._uiState.getValue()).getOrderState() == 2) {
            G();
        }
        N();
        O();
        f2 f2Var = this.loadBarcodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.loadBarcodeJob = null;
    }

    public final void I(int sizePx) {
        this.lastViewportPx = sizePx;
        E();
    }

    public final void J(float screenWidthDp, double milPerPoint) {
        Object value;
        this.lastScreenWidthDp = screenWidthDp;
        this.lastMilPerPoint = milPerPoint;
        String qrPayload = ((VendedOrderDetailsUiState) this._uiState.getValue()).getQrPayload();
        if (qrPayload != null) {
            double dK = K(qrPayload);
            if (dK == ((VendedOrderDetailsUiState) this._uiState.getValue()).getBarcodeWidthRatio()) {
                return;
            }
            d0<VendedOrderDetailsUiState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, VendedOrderDetailsUiState.b((VendedOrderDetailsUiState) value, null, null, null, null, null, null, null, false, false, 0, dK, null, false, null, null, null, false, false, false, 0, false, false, 4193279, null)));
        }
    }

    public final void L(q gate) {
        if (gate == null) {
            gate = q.INSTANCE.a();
        }
        this.geofenceGate = gate;
    }

    public final void N() {
        f2 f2Var = this.refreshJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.refreshJob = null;
    }

    public final h0<j> getEvents() {
        return this.events;
    }

    public final StateFlow<VendedOrderDetailsUiState> getUiState() {
        return this.uiState;
    }

    protected void onCleared() {
        H();
        f2 f2Var = this.encodeJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        super.onCleared();
    }
}
