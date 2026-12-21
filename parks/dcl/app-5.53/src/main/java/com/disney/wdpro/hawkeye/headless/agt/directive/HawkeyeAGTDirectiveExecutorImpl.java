package com.disney.wdpro.hawkeye.headless.agt.directive;

import android.bluetooth.BluetoothGattCharacteristic;
import com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTAbortAssetUpdateRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTApplyAssetsRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTBatteryDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTBeginAssetOTAUpdateRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTDiscoverDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGestureListenDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetAssetsVersionRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetBleTokensDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetDeviceStatusDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetDisableLEDsStatusComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetGestureAccessibilityComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetHapticsStatusDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetParkExperiencesDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetPartyIdDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetPersonalizedColorDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTGetReducedBrightnessStatusComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTPlayAnimationDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSendDBeaconDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetBleTokensDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetDisableLEDsComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetGestureAccessibilityComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetHapticsStatusDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetParkExperiencesDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetPartyIdDirectiveRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetPersonalizedColorDirectiveComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTSetReduceBrightnessComposer;
import com.disney.wdpro.hawkeye.headless.agt.directive.composer.HawkeyeAGTUpdateAssetRequestComposer;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTGeneralException;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTUnexpectedResponseException;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtPayloadPackager;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtStreamType;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveExecutor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u00012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J;\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H*0)\"\b\b\u0000\u0010**\u00020!2\u0006\u0010+\u001a\u00020,2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u0002H*\u0018\u00010.H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010/J\u0010\u00100\u001a\u0002012\u0006\u0010+\u001a\u00020,H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u00063"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "config", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl$DirectiveExecutorConfig;", "agtLogger", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl$DirectiveExecutorConfig;Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;)V", "abortAssetUpdate", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTAbortAssetUpdateRequestComposer;", "applyAssetUpdateComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTApplyAssetsRequestComposer;", "batteryStatusComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTBatteryDirectiveRequestComposer;", "beginAssetOTAComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTBeginAssetOTAUpdateRequestComposer;", "buffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "discoverComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTDiscoverDirectiveRequestComposer;", "getAssetsVersionComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTGetAssetsVersionRequestComposer;", "getHapticsStatusComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTGetHapticsStatusDirectiveRequestComposer;", "payloadPackager", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "playAnimationComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayAnimationDirectiveRequestComposer;", "playCustomAnimationComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer;", "responseChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "setHapticStatusComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTSetHapticsStatusDirectiveRequestComposer;", "ttl", "", "updateAssetComposer", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/composer/HawkeyeAGTUpdateAssetRequestComposer;", "execute", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "T", "directive", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;", "responseClass", "Lkotlin/reflect/KClass;", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirective;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDirectiveRequest", "", "DirectiveExecutorConfig", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTDirectiveExecutorImpl implements HawkeyeAGTDirectiveExecutor {
    private final HawkeyeAGTAbortAssetUpdateRequestComposer abortAssetUpdate;
    private final HawkeyeAGTLogger agtLogger;
    private final HawkeyeAGTApplyAssetsRequestComposer applyAssetUpdateComposer;
    private final HawkeyeAGTBatteryDirectiveRequestComposer batteryStatusComposer;
    private final HawkeyeAGTBeginAssetOTAUpdateRequestComposer beginAssetOTAComposer;
    private final HawkeyeAgtResponseBuffer buffer;
    private final HawkeyeAGTDiscoverDirectiveRequestComposer discoverComposer;
    private final HawkeyeAGTGetAssetsVersionRequestComposer getAssetsVersionComposer;
    private final HawkeyeAGTGetHapticsStatusDirectiveRequestComposer getHapticsStatusComposer;
    private final HawkeyeAgtPayloadPackager payloadPackager;
    private final BluetoothPeripheral peripheral;
    private final HawkeyeAGTPlayAnimationDirectiveRequestComposer playAnimationComposer;
    private final HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer playCustomAnimationComposer;
    private final Channel<HawkeyeAGTDirectiveResponse> responseChannel;
    private final HawkeyeAGTSetHapticsStatusDirectiveRequestComposer setHapticStatusComposer;
    private final long ttl;
    private final HawkeyeAGTUpdateAssetRequestComposer updateAssetComposer;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl$execute$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTDirectiveExecutor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl", f = "HawkeyeAGTDirectiveExecutor.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {143, 148}, m = "execute", n = {"this", "directive", "responseClass", "this_$iv", "it", "nextId$iv", "directive", "responseClass", "this_$iv", "nextId$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "B$0", "L$0", "L$1", "L$2", "B$0"})
    static final class AnonymousClass1<T extends HawkeyeAGTDirectiveResponse> extends ContinuationImpl {
        byte B$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return HawkeyeAGTDirectiveExecutorImpl.this.execute(null, null, this);
        }
    }

    public HawkeyeAGTDirectiveExecutorImpl(DirectiveExecutorConfig config, HawkeyeAGTLogger agtLogger) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(agtLogger, "agtLogger");
        this.agtLogger = agtLogger;
        this.responseChannel = config.getDirectiveChannel();
        this.peripheral = config.getPeripheral();
        this.ttl = config.getTimeoutTTL();
        this.buffer = config.getDirectiveResponseBuffer();
        this.payloadPackager = config.getPayloadPackager();
        this.discoverComposer = new HawkeyeAGTDiscoverDirectiveRequestComposer();
        this.batteryStatusComposer = new HawkeyeAGTBatteryDirectiveRequestComposer();
        this.playAnimationComposer = new HawkeyeAGTPlayAnimationDirectiveRequestComposer();
        this.playCustomAnimationComposer = new HawkeyeAGTPlayCustomAnimationDirectiveRequestComposer();
        this.getHapticsStatusComposer = new HawkeyeAGTGetHapticsStatusDirectiveRequestComposer();
        this.setHapticStatusComposer = new HawkeyeAGTSetHapticsStatusDirectiveRequestComposer();
        this.beginAssetOTAComposer = new HawkeyeAGTBeginAssetOTAUpdateRequestComposer();
        this.updateAssetComposer = new HawkeyeAGTUpdateAssetRequestComposer();
        this.applyAssetUpdateComposer = new HawkeyeAGTApplyAssetsRequestComposer();
        this.getAssetsVersionComposer = new HawkeyeAGTGetAssetsVersionRequestComposer();
        this.abortAssetUpdate = new HawkeyeAGTAbortAssetUpdateRequestComposer();
    }

    /* JADX INFO: compiled from: HawkeyeAGTDirectiveExecutor.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutorImpl$DirectiveExecutorConfig;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "peripheral", "", "timeoutTTL", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "directiveResponseBuffer", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "directiveChannel", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "payloadPackager", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;JLcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;Lkotlinx/coroutines/channels/Channel;Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "getPeripheral", "()Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "J", "getTimeoutTTL", "()J", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "getDirectiveResponseBuffer", "()Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "Lkotlinx/coroutines/channels/Channel;", "getDirectiveChannel", "()Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "getPayloadPackager", "()Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtPayloadPackager;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final /* data */ class DirectiveExecutorConfig {
        private final Channel<HawkeyeAGTDirectiveResponse> directiveChannel;
        private final HawkeyeAgtResponseBuffer directiveResponseBuffer;
        private final HawkeyeAgtPayloadPackager payloadPackager;
        private final BluetoothPeripheral peripheral;
        private final long timeoutTTL;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DirectiveExecutorConfig)) {
                return false;
            }
            DirectiveExecutorConfig directiveExecutorConfig = (DirectiveExecutorConfig) other;
            return Intrinsics.areEqual(this.peripheral, directiveExecutorConfig.peripheral) && this.timeoutTTL == directiveExecutorConfig.timeoutTTL && Intrinsics.areEqual(this.directiveResponseBuffer, directiveExecutorConfig.directiveResponseBuffer) && Intrinsics.areEqual(this.directiveChannel, directiveExecutorConfig.directiveChannel) && Intrinsics.areEqual(this.payloadPackager, directiveExecutorConfig.payloadPackager);
        }

        public int hashCode() {
            return (((((((this.peripheral.hashCode() * 31) + Long.hashCode(this.timeoutTTL)) * 31) + this.directiveResponseBuffer.hashCode()) * 31) + this.directiveChannel.hashCode()) * 31) + this.payloadPackager.hashCode();
        }

        public String toString() {
            return "DirectiveExecutorConfig(peripheral=" + this.peripheral + ", timeoutTTL=" + this.timeoutTTL + ", directiveResponseBuffer=" + this.directiveResponseBuffer + ", directiveChannel=" + this.directiveChannel + ", payloadPackager=" + this.payloadPackager + ')';
        }

        public DirectiveExecutorConfig(BluetoothPeripheral peripheral, long j, HawkeyeAgtResponseBuffer directiveResponseBuffer, Channel<HawkeyeAGTDirectiveResponse> directiveChannel, HawkeyeAgtPayloadPackager payloadPackager) {
            Intrinsics.checkNotNullParameter(peripheral, "peripheral");
            Intrinsics.checkNotNullParameter(directiveResponseBuffer, "directiveResponseBuffer");
            Intrinsics.checkNotNullParameter(directiveChannel, "directiveChannel");
            Intrinsics.checkNotNullParameter(payloadPackager, "payloadPackager");
            this.peripheral = peripheral;
            this.timeoutTTL = j;
            this.directiveResponseBuffer = directiveResponseBuffer;
            this.directiveChannel = directiveChannel;
            this.payloadPackager = payloadPackager;
        }

        public final BluetoothPeripheral getPeripheral() {
            return this.peripheral;
        }

        public final long getTimeoutTTL() {
            return this.timeoutTTL;
        }

        public final HawkeyeAgtResponseBuffer getDirectiveResponseBuffer() {
            return this.directiveResponseBuffer;
        }

        public final Channel<HawkeyeAGTDirectiveResponse> getDirectiveChannel() {
            return this.directiveChannel;
        }

        public final HawkeyeAgtPayloadPackager getPayloadPackager() {
            return this.payloadPackager;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:45:0x010d A[Catch: all -> 0x012c, Exception -> 0x0131, TryCatch #7 {Exception -> 0x0131, all -> 0x012c, blocks: (B:43:0x0107, B:45:0x010d, B:53:0x0138, B:55:0x0141), top: B:84:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0138 A[Catch: all -> 0x012c, Exception -> 0x0131, TryCatch #7 {Exception -> 0x0131, all -> 0x012c, blocks: (B:43:0x0107, B:45:0x010d, B:53:0x0138, B:55:0x0141), top: B:84:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0141 A[Catch: all -> 0x012c, Exception -> 0x0131, TRY_LEAVE, TryCatch #7 {Exception -> 0x0131, all -> 0x012c, blocks: (B:43:0x0107, B:45:0x010d, B:53:0x0138, B:55:0x0141), top: B:84:0x0107 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x015f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0175 A[Catch: all -> 0x0041, Exception -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003c, B:59:0x0165, B:61:0x0175, B:66:0x0186, B:67:0x0193, B:72:0x01a0), top: B:79:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0186 A[Catch: all -> 0x0041, Exception -> 0x0044, TRY_ENTER, TryCatch #1 {all -> 0x0041, blocks: (B:13:0x003c, B:59:0x0165, B:61:0x0175, B:66:0x0186, B:67:0x0193, B:72:0x01a0), top: B:79:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:86:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[LOOP:0: B:84:0x0107->B:88:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer] */
    @Override // com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutor
    public <T extends HawkeyeAGTDirectiveResponse> Object execute(HawkeyeAGTDirective hawkeyeAGTDirective, KClass<T> kClass, Continuation<? super HawkeyeResult<? extends T>> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        byte nextAvailableTransactionId;
        HawkeyeResult<List<byte[]>> hawkeyeResultCreateAgtPackets;
        Iterator it;
        ?? r10;
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        byte b;
        HawkeyeAGTDirective hawkeyeAGTDirective2;
        KClass<T> kClass2;
        Object objWithTimeout;
        KClass<T> kClass3;
        HawkeyeAGTDirective hawkeyeAGTDirective3;
        byte b2;
        ?? r4;
        HawkeyeResult.Success success;
        ?? r5;
        byte[] bArr;
        BluetoothPeripheral bluetoothPeripheral;
        ?? r6;
        HawkeyeAGTDirectiveResponse hawkeyeAGTDirectiveResponse;
        HawkeyeAGTDirectiveExecutorImpl hawkeyeAGTDirectiveExecutorImpl = this;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = hawkeyeAGTDirectiveExecutorImpl.new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = hawkeyeAGTDirectiveExecutorImpl.new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r7 = anonymousClass1.label;
        try {
            try {
                if (r7 != 0) {
                    if (r7 == 1) {
                        byte b3 = anonymousClass1.B$0;
                        Iterator it2 = (Iterator) anonymousClass1.L$5;
                        BluetoothGattCharacteristic bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) anonymousClass1.L$4;
                        HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer = (HawkeyeAgtResponseBuffer) anonymousClass1.L$3;
                        KClass<T> kClass4 = (KClass) anonymousClass1.L$2;
                        HawkeyeAGTDirective hawkeyeAGTDirective4 = (HawkeyeAGTDirective) anonymousClass1.L$1;
                        HawkeyeAGTDirectiveExecutorImpl hawkeyeAGTDirectiveExecutorImpl2 = (HawkeyeAGTDirectiveExecutorImpl) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            kClass2 = kClass4;
                            r10 = hawkeyeAgtResponseBuffer;
                            b = b3;
                            hawkeyeAGTDirective2 = hawkeyeAGTDirective4;
                            bluetoothGattCharacteristic = bluetoothGattCharacteristic2;
                            it = it2;
                            hawkeyeAGTDirectiveExecutorImpl = hawkeyeAGTDirectiveExecutorImpl2;
                            while (it.hasNext()) {
                                try {
                                    bArr = (byte[]) it.next();
                                    bluetoothPeripheral = hawkeyeAGTDirectiveExecutorImpl.peripheral;
                                    anonymousClass1.L$0 = hawkeyeAGTDirectiveExecutorImpl;
                                    anonymousClass1.L$1 = hawkeyeAGTDirective2;
                                    anonymousClass1.L$2 = kClass2;
                                    anonymousClass1.L$3 = r10;
                                    anonymousClass1.L$4 = bluetoothGattCharacteristic;
                                    anonymousClass1.L$5 = it;
                                    anonymousClass1.B$0 = b;
                                    anonymousClass1.label = 1;
                                    if (bluetoothPeripheral.write(bluetoothGattCharacteristic, bArr, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } catch (Exception e) {
                                    throw e;
                                } catch (Throwable th) {
                                    th = th;
                                    coroutine_suspended = b;
                                    r7 = r10;
                                    r7.addTransactionIdBack((byte) coroutine_suspended);
                                    throw th;
                                }
                            }
                            if (kClass2 == null) {
                                success = new HawkeyeResult.Success(null);
                                nextAvailableTransactionId = b;
                                r5 = r10;
                            } else {
                                long j = hawkeyeAGTDirectiveExecutorImpl.ttl;
                                HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1 hawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1 = new HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1(hawkeyeAGTDirectiveExecutorImpl, null);
                                anonymousClass1.L$0 = hawkeyeAGTDirective2;
                                anonymousClass1.L$1 = kClass2;
                                anonymousClass1.L$2 = r10;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.B$0 = b;
                                anonymousClass1.label = 2;
                                objWithTimeout = TimeoutKt.withTimeout(j, hawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1, anonymousClass1);
                                if (objWithTimeout != coroutine_suspended) {
                                    HawkeyeAGTDirective hawkeyeAGTDirective5 = hawkeyeAGTDirective2;
                                    obj = objWithTimeout;
                                    kClass3 = kClass2;
                                    hawkeyeAGTDirective3 = hawkeyeAGTDirective5;
                                    b2 = b;
                                    r4 = r10;
                                }
                                return coroutine_suspended;
                            }
                            hawkeyeResultCreateAgtPackets = success;
                            r6 = r5;
                        } catch (Exception e2) {
                            throw e2;
                        } catch (Throwable th2) {
                            th = th2;
                            coroutine_suspended = b3;
                            r7 = hawkeyeAgtResponseBuffer;
                            r7.addTransactionIdBack((byte) coroutine_suspended);
                            throw th;
                        }
                    } else {
                        if (r7 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        b2 = anonymousClass1.B$0;
                        HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer2 = (HawkeyeAgtResponseBuffer) anonymousClass1.L$2;
                        kClass3 = (KClass) anonymousClass1.L$1;
                        hawkeyeAGTDirective3 = (HawkeyeAGTDirective) anonymousClass1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r4 = hawkeyeAgtResponseBuffer2;
                        } catch (Exception e3) {
                            throw e3;
                        }
                    }
                    hawkeyeAGTDirectiveResponse = (HawkeyeAGTDirectiveResponse) obj;
                    if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(hawkeyeAGTDirectiveResponse.getClass()), kClass3)) {
                        Intrinsics.checkNotNull(hawkeyeAGTDirectiveResponse, "null cannot be cast to non-null type T of com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl.execute$lambda$2$lambda$1");
                        success = new HawkeyeResult.Success(hawkeyeAGTDirectiveResponse);
                        nextAvailableTransactionId = b2;
                        r5 = r4;
                        hawkeyeResultCreateAgtPackets = success;
                        r6 = r5;
                    } else {
                        throw new HawkeyeAGTUnexpectedResponseException(hawkeyeAGTDirective3.getDescriptor().getDirectiveName());
                    }
                } else {
                    ResultKt.throwOnFailure(obj);
                    byte[] directiveRequest = getDirectiveRequest(hawkeyeAGTDirective);
                    r7 = hawkeyeAGTDirectiveExecutorImpl.buffer;
                    nextAvailableTransactionId = r7.getNextAvailableTransactionId();
                    try {
                        hawkeyeResultCreateAgtPackets = hawkeyeAGTDirectiveExecutorImpl.payloadPackager.createAgtPackets(HawkeyeAgtStreamType.ALEXA, HawkeyeAgtResponseBuffer.INSTANCE.getAppId(), nextAvailableTransactionId, directiveRequest, false);
                        if (hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Failure) {
                            hawkeyeAGTDirectiveExecutorImpl.agtLogger.log(new HawkeyeAGTLogEvent.AssetEvent("AssetOTA Packaging failed for directive: " + Reflection.getOrCreateKotlinClass(hawkeyeAGTDirective.getClass()).getSimpleName()));
                            r6 = r7;
                        } else {
                            if (!(hawkeyeResultCreateAgtPackets instanceof HawkeyeResult.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            BluetoothPeripheral bluetoothPeripheral2 = hawkeyeAGTDirectiveExecutorImpl.peripheral;
                            AGTConstants aGTConstants = AGTConstants.INSTANCE;
                            UUID serviceUUID$hawkeye_headless_agt_release = aGTConstants.getServiceUUID$hawkeye_headless_agt_release();
                            Intrinsics.checkNotNullExpressionValue(serviceUUID$hawkeye_headless_agt_release, "AGTConstants.serviceUUID");
                            UUID characteristicTXUUID$hawkeye_headless_agt_release = aGTConstants.getCharacteristicTXUUID$hawkeye_headless_agt_release();
                            Intrinsics.checkNotNullExpressionValue(characteristicTXUUID$hawkeye_headless_agt_release, "AGTConstants.characteristicTXUUID");
                            BluetoothGattCharacteristic characteristic = bluetoothPeripheral2.getCharacteristic(serviceUUID$hawkeye_headless_agt_release, characteristicTXUUID$hawkeye_headless_agt_release);
                            if (characteristic == null) {
                                throw new HawkeyeAGTGeneralException(null, 1, null);
                            }
                            it = ((Iterable) ((HawkeyeResult.Success) hawkeyeResultCreateAgtPackets).getData()).iterator();
                            r10 = r7;
                            bluetoothGattCharacteristic = characteristic;
                            b = nextAvailableTransactionId;
                            hawkeyeAGTDirective2 = hawkeyeAGTDirective;
                            kClass2 = kClass;
                            while (it.hasNext()) {
                                bArr = (byte[]) it.next();
                                bluetoothPeripheral = hawkeyeAGTDirectiveExecutorImpl.peripheral;
                                anonymousClass1.L$0 = hawkeyeAGTDirectiveExecutorImpl;
                                anonymousClass1.L$1 = hawkeyeAGTDirective2;
                                anonymousClass1.L$2 = kClass2;
                                anonymousClass1.L$3 = r10;
                                anonymousClass1.L$4 = bluetoothGattCharacteristic;
                                anonymousClass1.L$5 = it;
                                anonymousClass1.B$0 = b;
                                anonymousClass1.label = 1;
                                if (bluetoothPeripheral.write(bluetoothGattCharacteristic, bArr, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            if (kClass2 == null) {
                                success = new HawkeyeResult.Success(null);
                                nextAvailableTransactionId = b;
                                r5 = r10;
                            } else {
                                long j2 = hawkeyeAGTDirectiveExecutorImpl.ttl;
                                HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1 hawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$2 = new HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1(hawkeyeAGTDirectiveExecutorImpl, null);
                                anonymousClass1.L$0 = hawkeyeAGTDirective2;
                                anonymousClass1.L$1 = kClass2;
                                anonymousClass1.L$2 = r10;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.B$0 = b;
                                anonymousClass1.label = 2;
                                objWithTimeout = TimeoutKt.withTimeout(j2, hawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$2, anonymousClass1);
                                if (objWithTimeout != coroutine_suspended) {
                                    HawkeyeAGTDirective hawkeyeAGTDirective6 = hawkeyeAGTDirective2;
                                    obj = objWithTimeout;
                                    kClass3 = kClass2;
                                    hawkeyeAGTDirective3 = hawkeyeAGTDirective6;
                                    b2 = b;
                                    r4 = r10;
                                    hawkeyeAGTDirectiveResponse = (HawkeyeAGTDirectiveResponse) obj;
                                    if (Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(hawkeyeAGTDirectiveResponse.getClass()), kClass3)) {
                                        Intrinsics.checkNotNull(hawkeyeAGTDirectiveResponse, "null cannot be cast to non-null type T of com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl.execute$lambda$2$lambda$1");
                                        success = new HawkeyeResult.Success(hawkeyeAGTDirectiveResponse);
                                        nextAvailableTransactionId = b2;
                                        r5 = r4;
                                    } else {
                                        throw new HawkeyeAGTUnexpectedResponseException(hawkeyeAGTDirective3.getDescriptor().getDirectiveName());
                                    }
                                }
                                return coroutine_suspended;
                            }
                            hawkeyeResultCreateAgtPackets = success;
                            r6 = r5;
                        }
                    } catch (Exception e4) {
                        throw e4;
                    } catch (Throwable th3) {
                        th = th3;
                        coroutine_suspended = nextAvailableTransactionId;
                        r7.addTransactionIdBack((byte) coroutine_suspended);
                        throw th;
                    }
                }
                r6.addTransactionIdBack(nextAvailableTransactionId);
                return hawkeyeResultCreateAgtPackets;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e5) {
            return new HawkeyeResult.Failure(e5);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final byte[] getDirectiveRequest(HawkeyeAGTDirective directive) throws NoWhenBranchMatchedException {
        if (directive instanceof HawkeyeAGTDirective.Discover) {
            return this.discoverComposer.compose((HawkeyeAGTDirective.Discover) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetBatteryStatus) {
            return this.batteryStatusComposer.compose((HawkeyeAGTDirective.GetBatteryStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.PlayAnimation) {
            return this.playAnimationComposer.compose((HawkeyeAGTDirective.PlayAnimation) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.PlayCustomAnimation) {
            return this.playCustomAnimationComposer.compose((HawkeyeAGTDirective.PlayCustomAnimation) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetHapticStatus) {
            return this.getHapticsStatusComposer.compose((HawkeyeAGTDirective.GetHapticStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetHapticsStatus) {
            return this.setHapticStatusComposer.compose((HawkeyeAGTDirective.SetHapticsStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.StartAssetUpdate) {
            return this.beginAssetOTAComposer.compose((HawkeyeAGTDirective.StartAssetUpdate) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.UpdateAsset) {
            return this.updateAssetComposer.compose((HawkeyeAGTDirective.UpdateAsset) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.ApplyAssetUpdate) {
            return this.applyAssetUpdateComposer.compose((HawkeyeAGTDirective.ApplyAssetUpdate) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetAssetVersion) {
            return this.getAssetsVersionComposer.compose((HawkeyeAGTDirective.GetAssetVersion) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.AbortAssetUpdate) {
            return this.abortAssetUpdate.compose((HawkeyeAGTDirective.AbortAssetUpdate) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetInParkExperiences) {
            return new HawkeyeAGTGetParkExperiencesDirectiveRequestComposer().compose((HawkeyeAGTDirective.GetInParkExperiences) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetInParkExperiences) {
            return new HawkeyeAGTSetParkExperiencesDirectiveRequestComposer().compose((HawkeyeAGTDirective.SetInParkExperiences) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetDeviceStatus) {
            return new HawkeyeAGTGetDeviceStatusDirectiveComposer().compose((HawkeyeAGTDirective.GetDeviceStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.ListenForGestures) {
            return new HawkeyeAGTGestureListenDirectiveComposer().compose((HawkeyeAGTDirective.ListenForGestures) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetPartyId) {
            return new HawkeyeAGTGetPartyIdDirectiveRequestComposer().compose((HawkeyeAGTDirective.GetPartyId) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetPartyId) {
            return new HawkeyeAGTSetPartyIdDirectiveRequestComposer().compose((HawkeyeAGTDirective.SetPartyId) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SendDBeacon) {
            return new HawkeyeAGTSendDBeaconDirectiveRequestComposer().compose((HawkeyeAGTDirective.SendDBeacon) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetBLETokens) {
            return new HawkeyeAGTSetBleTokensDirectiveComposer().compose((HawkeyeAGTDirective.SetBLETokens) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetBLETokenStatus) {
            return new HawkeyeAGTGetBleTokensDirectiveComposer().compose((HawkeyeAGTDirective.GetBLETokenStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetPersonalizedColor) {
            return new HawkeyeAGTSetPersonalizedColorDirectiveComposer().compose((HawkeyeAGTDirective.SetPersonalizedColor) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetPersonalizedColor) {
            return new HawkeyeAGTGetPersonalizedColorDirectiveComposer().compose((HawkeyeAGTDirective.GetPersonalizedColor) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetReducedBrightnessStatus) {
            return new HawkeyeAGTGetReducedBrightnessStatusComposer().compose((HawkeyeAGTDirective.GetReducedBrightnessStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetReducedBrightnessEnabled) {
            return new HawkeyeAGTSetReduceBrightnessComposer().compose((HawkeyeAGTDirective.SetReducedBrightnessEnabled) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetGestureAccessibilityStatus) {
            return new HawkeyeAGTGetGestureAccessibilityComposer().compose((HawkeyeAGTDirective.GetGestureAccessibilityStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetGestureAccessibility) {
            return new HawkeyeAGTSetGestureAccessibilityComposer().compose((HawkeyeAGTDirective.SetGestureAccessibility) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.GetDisableLEDsStatus) {
            return new HawkeyeAGTGetDisableLEDsStatusComposer().compose((HawkeyeAGTDirective.GetDisableLEDsStatus) directive);
        }
        if (directive instanceof HawkeyeAGTDirective.SetDisableLEDs) {
            return new HawkeyeAGTSetDisableLEDsComposer().compose((HawkeyeAGTDirective.SetDisableLEDs) directive);
        }
        throw new NoWhenBranchMatchedException();
    }
}
