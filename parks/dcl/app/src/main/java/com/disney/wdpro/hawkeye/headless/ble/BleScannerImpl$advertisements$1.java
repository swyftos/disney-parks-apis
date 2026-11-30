package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: BleScanner.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl$advertisements$1", f = "BleScanner.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
final class BleScannerImpl$advertisements$1 extends SuspendLambda implements Function2<ProducerScope<? super Advertisement>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BleScannerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BleScannerImpl$advertisements$1(BleScannerImpl bleScannerImpl, Continuation<? super BleScannerImpl$advertisements$1> continuation) {
        super(2, continuation);
        this.this$0 = bleScannerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BleScannerImpl$advertisements$1 bleScannerImpl$advertisements$1 = new BleScannerImpl$advertisements$1(this.this$0, continuation);
        bleScannerImpl$advertisements$1.L$0 = obj;
        return bleScannerImpl$advertisements$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProducerScope<? super Advertisement> producerScope, Continuation<? super Unit> continuation) {
        return ((BleScannerImpl$advertisements$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.bluetooth.le.ScanCallback, com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl$advertisements$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            final BleScannerImpl bleScannerImpl = this.this$0;
            final ?? r1 = new ScanCallback() { // from class: com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl$advertisements$1$callback$1
                @Override // android.bluetooth.le.ScanCallback
                public void onScanFailed(int errorCode) {
                    bleScannerImpl.bleLogger.log(new HawkeyeBleLogEvent.ScanFailedEvent(new Exception("Scan Failed Error Code : " + errorCode)));
                    CoroutineScopeKt.cancel(producerScope, "Bluetooth scan failed", new Exception(""));
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onScanResult(int callbackType, ScanResult result) {
                    Object objM7411constructorimpl;
                    Intrinsics.checkNotNullParameter(result, "result");
                    ProducerScope<Advertisement> producerScope2 = producerScope;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM7411constructorimpl = Result.m7411constructorimpl(ChannelResult.m8924boximpl(ChannelsKt.trySendBlocking(producerScope2, new Advertisement(result))));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
                    }
                    BleScannerImpl bleScannerImpl2 = bleScannerImpl;
                    Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                    if (thM7414exceptionOrNullimpl != null) {
                        bleScannerImpl2.bleLogger.log(new HawkeyeBleLogEvent.ScanFailedEvent(new Exception(thM7414exceptionOrNullimpl)));
                    }
                }

                @Override // android.bluetooth.le.ScanCallback
                public void onBatchScanResults(List<ScanResult> results) {
                    Object objM7411constructorimpl;
                    Intrinsics.checkNotNullParameter(results, "results");
                    ProducerScope<Advertisement> producerScope2 = producerScope;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Iterator<T> it = results.iterator();
                        while (it.hasNext()) {
                            ChannelsKt.trySendBlocking(producerScope2, new Advertisement((ScanResult) it.next()));
                        }
                        objM7411constructorimpl = Result.m7411constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
                    }
                    BleScannerImpl bleScannerImpl2 = bleScannerImpl;
                    Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
                    if (thM7414exceptionOrNullimpl != null) {
                        bleScannerImpl2.bleLogger.log(new HawkeyeBleLogEvent.ScanFailedEvent(new Exception(thM7414exceptionOrNullimpl)));
                    }
                }
            };
            BluetoothAdapter bluetoothAdapter = this.this$0.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            bluetoothAdapter.getBluetoothLeScanner().startScan(r1);
            final BleScannerImpl bleScannerImpl2 = this.this$0;
            Function0<Unit> function0 = new Function0<Unit>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl$advertisements$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    bleScannerImpl2.bluetoothAdapter.getBluetoothLeScanner().stopScan(r1);
                }
            };
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
