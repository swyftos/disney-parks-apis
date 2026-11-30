package lt;

import com.disney.wdpro.hawkeye.headless.agt.ota.asset.d;
import com.disney.wdpro.hawkeye.headless.ble.m;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ys.c;
import zm0.c0;
import zm0.h0;
import zm0.i;
import zm0.j0;
import zs.HawkeyeInteractiveEvent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001Bq\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0080@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b#\u0010$R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b%\u0010$R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b&\u0010$R&\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\n\u0010\"\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010$R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\"\u001a\u0004\b0\u0010$R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00101R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u0017028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R \u00105\u001a\b\u0012\u0004\u0012\u00020\u00170\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u0010$¨\u00067"}, d2 = {"Llt/b;", "Llt/a;", "Lzm0/h0;", "Lys/c;", "gestures", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondState", "Lot/a;", "connectionStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/d;", "assetOtaState", "Lzm0/i;", StringUtils.EMPTY, "firmwareProgress", "Lzs/a;", "interactiveFlow", "Lmt/c;", "id", "<init>", "(Lzm0/h0;Lzm0/h0;Lzm0/h0;Lzm0/h0;Lkotlinx/coroutines/flow/StateFlow;Lzm0/i;Lzm0/h0;Lmt/c;)V", "Lmt/b;", "device", StringUtils.EMPTY, "f", "(Lmt/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", StringUtils.EMPTY, "c", "()Ljava/lang/String;", "Lzm0/h0;", "e", "()Lzm0/h0;", "getBondState", "b", "a", "getHandshakeStage$annotations", "()V", "Lkotlinx/coroutines/flow/StateFlow;", "d", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/i;", "getFirmwareProgress", "()Lzm0/i;", "getInteractiveFlow", "Lmt/c;", "Lzm0/c0;", "_magicBandPlus", "Lzm0/c0;", "magicBandPlus", "getMagicBandPlus", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b implements a {

    @NotNull
    private final c0<HawkeyeDevice> _magicBandPlus;

    @NotNull
    private final StateFlow<d> assetOtaState;

    @NotNull
    private final h0<m> bondState;

    @NotNull
    private final h0<ot.a> connectionStatus;

    @NotNull
    private final i<Integer> firmwareProgress;

    @NotNull
    private final h0<c> gestures;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.agt.c> handshakeStage;

    @NotNull
    private final mt.c id;

    @NotNull
    private final h0<HawkeyeInteractiveEvent> interactiveFlow;

    @NotNull
    private final h0<HawkeyeDevice> magicBandPlus;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull h0<? extends c> h0Var, @NotNull h0<? extends m> h0Var2, @NotNull h0<? extends ot.a> h0Var3, @NotNull h0<? extends com.disney.wdpro.hawkeye.headless.agt.c> h0Var4, @NotNull StateFlow<? extends d> stateFlow, @NotNull i<Integer> iVar, @NotNull h0<HawkeyeInteractiveEvent> h0Var5, @NotNull mt.c cVar) {
        Intrinsics.checkNotNullParameter(h0Var, "gestures");
        Intrinsics.checkNotNullParameter(h0Var2, "bondState");
        Intrinsics.checkNotNullParameter(h0Var3, "connectionStatus");
        Intrinsics.checkNotNullParameter(h0Var4, "handshakeStage");
        Intrinsics.checkNotNullParameter(stateFlow, "assetOtaState");
        Intrinsics.checkNotNullParameter(iVar, "firmwareProgress");
        Intrinsics.checkNotNullParameter(h0Var5, "interactiveFlow");
        Intrinsics.checkNotNullParameter(cVar, "id");
        this.gestures = h0Var;
        this.bondState = h0Var2;
        this.connectionStatus = h0Var3;
        this.handshakeStage = h0Var4;
        this.assetOtaState = stateFlow;
        this.firmwareProgress = iVar;
        this.interactiveFlow = h0Var5;
        this.id = cVar;
        c0<HawkeyeDevice> c0VarB = j0.b(0, 0, (ym0.a) null, 6, (Object) null);
        this._magicBandPlus = c0VarB;
        this.magicBandPlus = c0VarB;
    }

    @Override // lt.a
    @NotNull
    public h0<com.disney.wdpro.hawkeye.headless.agt.c> a() {
        return this.handshakeStage;
    }

    @Override // lt.a
    @NotNull
    public h0<ot.a> b() {
        return this.connectionStatus;
    }

    @Override // lt.a
    @NotNull
    public String c() {
        return this.id.getVid();
    }

    @Override // lt.a
    @NotNull
    public StateFlow<d> d() {
        return this.assetOtaState;
    }

    @Override // lt.a
    @NotNull
    public h0<c> e() {
        return this.gestures;
    }

    @Nullable
    public final Object f(@NotNull HawkeyeDevice hawkeyeDevice, @NotNull Continuation<? super Unit> continuation) {
        Object objEmit = this._magicBandPlus.emit(hawkeyeDevice, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // lt.a
    @NotNull
    public UUID getId() {
        return this.id.getId();
    }
}
