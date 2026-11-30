package com.disney.wdpro.hawkeye.headless.agt;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.wdpro.hawkeye.headless.agt.control.AGTLogRetrievalLoggingUtilitiesKt;
import com.disney.wdpro.hawkeye.headless.agt.control.HawkeyeAGTControlResponse;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirective;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutor;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl;
import com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveResponse;
import com.disney.wdpro.hawkeye.headless.agt.directive.gesture.HawkeyeAGTGestureMapper;
import com.disney.wdpro.hawkeye.headless.agt.directive.gesture.HawkeyeGestureType;
import com.disney.wdpro.hawkeye.headless.agt.directive.operation.GetBatteryStatusAGTDirectiveOperation;
import com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetDisableLEDsOperation;
import com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetGestureAccessibilityOperation;
import com.disney.wdpro.hawkeye.headless.agt.directive.operation.SetReduceBrightnessOperation;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTGeneralException;
import com.disney.wdpro.hawkeye.headless.agt.exceptions.HawkeyeAGTHandshakeIncompleteException;
import com.disney.wdpro.hawkeye.headless.agt.extensions.ExtensionsKt;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInfo;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInformationRepository;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent;
import com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger;
import com.disney.wdpro.hawkeye.headless.agt.model.DeviceOperatingStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.Gadget;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralBatteryStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetType;
import com.disney.wdpro.hawkeye.headless.agt.model.asset.HawkeyeAGTAssetUpdateConfig;
import com.disney.wdpro.hawkeye.headless.agt.model.mapper.HawkeyeDeviceStatusMapper;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAGTAssetOTAException;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAGTAssetVersionException;
import com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAState;
import com.disney.wdpro.hawkeye.headless.agt.ota.firmware.HawkeyeFirmwareOTAOperationHandler;
import com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.HawkeyeAGTStreamTypeAssembler;
import com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.command.HawkeyeControlCommandParser;
import com.disney.wdpro.hawkeye.headless.agt.packets.deserialization.directive.HawkeyeAlexaDirectiveParser;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtNonExtendedPayloadAssembler;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtNonExtendedPayloadPackager;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtResponseBuffer;
import com.disney.wdpro.hawkeye.headless.agt.packets.serialization.HawkeyeAgtStreamType;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral;
import com.disney.wdpro.hawkeye.headless.ble.BondState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.OnCharacteristicChanged;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResultKt;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jivesoftware.smackx.address.packet.MultipleAddresses;
import org.jivesoftware.smackx.blocking.element.BlockContactsIQ;

/* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010)\u001a\u00020(H\u0082@ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\u0013\u0010,\u001a\u00020\fH\u0082@ø\u0001\u0000¢\u0006\u0004\b,\u0010-JU\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010.*\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/2(\u00102\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001701\u0012\u0006\u0012\u0004\u0018\u00010\u000100H\u0082@ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0013\u00105\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\b5\u0010-J\u0019\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b6\u0010-J1\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0018H\u0086@ø\u0001\u0000¢\u0006\u0004\b:\u0010;J\u0019\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b=\u0010-J!\u0010?\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010>\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\b?\u0010+J!\u0010@\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010>\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\b@\u0010+J!\u0010A\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010>\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\bA\u0010+J!\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010>\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\bB\u0010+J!\u0010D\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010C\u001a\u00020(H\u0086@ø\u0001\u0000¢\u0006\u0004\bD\u0010+J\u0019\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\bF\u0010-J)\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010H\u001a\u00020GH\u0086@ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ\u0013\u0010K\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\bK\u0010-J\u0013\u0010L\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\bL\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010MR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010NR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010OR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR\u0014\u0010Q\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010S\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010RR\u0014\u0010T\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010RR\u0014\u0010U\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010RR\u0014\u0010W\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010]\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010c\u001a\u00020b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020f0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020i0e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010hR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00180e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010hR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010p\u001a\u0004\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u001c\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010sR&\u0010v\u001a\b\u0012\u0004\u0012\u00020u0t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bv\u0010w\u0012\u0004\bz\u0010\u000e\u001a\u0004\bx\u0010yR\u001e\u0010}\u001a\b\u0012\u0004\u0012\u00020|0{8\u0006¢\u0006\r\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R!\u0010\u0082\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010t8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010w\u001a\u0005\b\u0083\u0001\u0010yR\u001f\u0010\u0086\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R!\u0010\u0088\u0001\u001a\t\u0012\u0005\u0012\u00030\u0085\u00010t8\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010w\u001a\u0005\b\u0089\u0001\u0010yR!\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010t8\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010w\u001a\u0005\b\u008c\u0001\u0010yR\u001c\u0010\u008d\u0001\u001a\u0002078\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0091\u0001\u001a\u0002078\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u008e\u0001\u001a\u0006\b\u0092\u0001\u0010\u0090\u0001R)\u0010\u0093\u0001\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u008e\u0001\u001a\u0006\b\u0094\u0001\u0010\u0090\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001d\u0010\u0098\u0001\u001a\t\u0012\u0005\u0012\u00030\u0097\u00010e8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010hR$\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u0097\u00010\u0099\u00018\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001d\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¢\u0001\u0010sR\"\u0010£\u0001\u001a\t\u0012\u0005\u0012\u00030¡\u00010{8\u0006¢\u0006\u000f\n\u0005\b£\u0001\u0010~\u001a\u0006\b¤\u0001\u0010\u0080\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006¥\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "logger", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "handshakeRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;)V", "", "observeForDisconnection", "()V", "onServicesDiscovered", "Landroid/bluetooth/BluetoothGattService;", "service", "logServiceCharacteristics", "(Landroid/bluetooth/BluetoothGattService;)V", "startListeningForGestures", "initializeGadgetListening", "observeForHandshake", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "payloadResult", "processControlResponse", "(Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;)V", "processAlexaDirective", "(Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processBulkPayload", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;", "gadget", "initializeDirectiveExecutor", "(Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;)V", "envelope", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "buffer", "logMessageTypeReceived", "([BLcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;)V", "", "disableGestures", "listenForGestures", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetHandshakeHandlerStage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ResT", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", BlockContactsIQ.ELEMENT, "withNonNullValue", "(Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isPeripheralConnected", "connect", "", "version", "otaFileData", "sendFirmwareOTAUpdate", "(Lkotlinx/coroutines/CoroutineScope;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralBatteryStatus;", "getDeviceBatteryStatus", "enabled", "setHapticFeedbackStatus", "setInParkExperiencesStatus", "setGestureAccessibility", "setReduceBrightness", "disable", "setDisableLeds", "Lcom/disney/wdpro/hawkeye/headless/agt/model/HawkeyePeripheralDeviceStatus;", "getDeviceStatus", "Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;", "assetUpdateConfig", "startAssetUpdate", "(Lkotlinx/coroutines/CoroutineScope;Lcom/disney/wdpro/hawkeye/headless/agt/model/asset/HawkeyeAGTAssetUpdateConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recycle", "disconnect", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "Lcom/disney/wdpro/hawkeye/headless/agt/log/HawkeyeAGTLogger;", "Lkotlinx/coroutines/CoroutineScope;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeHandshakeInformationRepository;", "controlResponseBuffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtResponseBuffer;", "alexaResponseBuffer", "otaResponseBuffer", "bulkResponseBuffer", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;", "streamTypeExtractor", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/HawkeyeAGTStreamTypeAssembler;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler;", "payloadAssembler", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/serialization/HawkeyeAgtNonExtendedPayloadAssembler;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeAGTHandshakeHandler;", "handshakeHandler", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/HawkeyeAGTHandshakeHandler;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/command/HawkeyeControlCommandParser;", "controlCommandParser", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/command/HawkeyeControlCommandParser;", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/directive/HawkeyeAlexaDirectiveParser;", "directiveParser", "Lcom/disney/wdpro/hawkeye/headless/agt/packets/deserialization/directive/HawkeyeAlexaDirectiveParser;", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/control/HawkeyeAGTControlResponse;", "controlResponsesChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "alexaDirectiveResponsesChannel", "bulkResponseChannel", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureMapper;", "gestureTypeMapper", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureMapper;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "directiveExecutor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveExecutor;", "gadgetFeed", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;", "handshakeStage", "Lkotlinx/coroutines/flow/SharedFlow;", "getHandshakeStage", "()Lkotlinx/coroutines/flow/SharedFlow;", "getHandshakeStage$annotations", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/DeviceOperatingStatus;", "operatingStatus", "Lkotlinx/coroutines/flow/StateFlow;", "getOperatingStatus", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "connectionState", "getConnectionState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeGestureType;", "_sharedGestureFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "sharedGestureFlow", "getSharedGestureFlow", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "bondStatus", "getBondStatus", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", MultipleAddresses.Address.ELEMENT, "getAddress", "vid", "getVid", "setVid", "(Ljava/lang/String;)V", "", "_firmwareOtaProgress", "Lkotlinx/coroutines/flow/Flow;", "firmwareOtaProgress", "Lkotlinx/coroutines/flow/Flow;", "getFirmwareOtaProgress", "()Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/wdpro/hawkeye/headless/agt/model/mapper/HawkeyeDeviceStatusMapper;", "deviceStatusMapper", "Lcom/disney/wdpro/hawkeye/headless/agt/model/mapper/HawkeyeDeviceStatusMapper;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/HawkeyeAssetOTAState;", "_assetOtaState", "assetOtaState", "getAssetOtaState", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeAGTPeripheral {
    private final MutableStateFlow<HawkeyeAssetOTAState> _assetOtaState;
    private final Channel<Integer> _firmwareOtaProgress;
    private final MutableSharedFlow<HawkeyeGestureType> _sharedGestureFlow;
    private final String address;
    private final Channel<HawkeyeAGTDirectiveResponse> alexaDirectiveResponsesChannel;
    private final HawkeyeAgtResponseBuffer alexaResponseBuffer;
    private final StateFlow<HawkeyeAssetOTAState> assetOtaState;
    private final SharedFlow<BondState> bondStatus;
    private final HawkeyeAgtResponseBuffer bulkResponseBuffer;
    private final Channel<byte[]> bulkResponseChannel;
    private final SharedFlow<BleGattConnectionState> connectionState;
    private final HawkeyeControlCommandParser controlCommandParser;
    private final HawkeyeAgtResponseBuffer controlResponseBuffer;
    private final Channel<HawkeyeAGTControlResponse> controlResponsesChannel;
    private final HawkeyeDeviceStatusMapper deviceStatusMapper;
    private HawkeyeAGTDirectiveExecutor directiveExecutor;
    private final HawkeyeAlexaDirectiveParser directiveParser;
    private final Flow<Integer> firmwareOtaProgress;
    private final MutableStateFlow<Gadget> gadgetFeed;
    private final HawkeyeAGTGestureMapper gestureTypeMapper;
    private final HawkeyeAGTHandshakeHandler handshakeHandler;
    private final HawkeyeHandshakeInformationRepository handshakeRepository;
    private final SharedFlow<HandshakeStage> handshakeStage;
    private final HawkeyeAGTLogger logger;
    private final String name;
    private final StateFlow<DeviceOperatingStatus> operatingStatus;
    private final HawkeyeAgtResponseBuffer otaResponseBuffer;
    private final HawkeyeAgtNonExtendedPayloadAssembler payloadAssembler;
    private final BluetoothPeripheral peripheral;
    private final CoroutineScope scope;
    private final SharedFlow<HawkeyeGestureType> sharedGestureFlow;
    private final HawkeyeAGTStreamTypeAssembler streamTypeExtractor;
    public String vid;

    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeAgtStreamType.values().length];
            try {
                iArr[HawkeyeAgtStreamType.CONTROL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeAgtStreamType.ALEXA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$disconnect$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {779, 780}, m = "disconnect", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.disconnect(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$getDeviceStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0}, l = {700}, m = "getDeviceStatus", n = {"this", "gadget", "directive"}, s = {"L$0", "L$1", "L$2"})
    static final class C12091 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C12091(Continuation<? super C12091> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.getDeviceStatus(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$isPeripheralConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {277, 278}, m = "isPeripheralConnected", n = {"this"}, s = {"L$0"})
    static final class C12111 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12111(Continuation<? super C12111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.isPeripheralConnected(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$listenForGestures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {653}, m = "listenForGestures", n = {"this"}, s = {"L$0"})
    static final class C12121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12121(Continuation<? super C12121> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.listenForGestures(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$processAlexaDirective$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {381}, m = "processAlexaDirective", n = {"this"}, s = {"L$0"})
    static final class C12161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12161(Continuation<? super C12161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.processAlexaDirective(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$recycle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {771}, m = "recycle", n = {"this"}, s = {"L$0"})
    static final class C12171 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12171(Continuation<? super C12171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.recycle(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$resetHandshakeHandlerStage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {784, 785}, m = "resetHandshakeHandlerStage", n = {"this"}, s = {"L$0"})
    static final class C12181 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C12181(Continuation<? super C12181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.resetHandshakeHandlerStage(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setHapticFeedbackStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {610}, m = "setHapticFeedbackStatus", n = {}, s = {})
    static final class C12231 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12231(Continuation<? super C12231> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.setHapticFeedbackStatus(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setInParkExperiencesStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {640}, m = "setInParkExperiencesStatus", n = {}, s = {})
    static final class C12241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12241(Continuation<? super C12241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.setInParkExperiencesStatus(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0}, l = {730, 759}, m = "startAssetUpdate", n = {"this", "scope", "assetUpdateConfig", "endpointId"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C12261 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C12261(Continuation<? super C12261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.startAssetUpdate(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$withNonNullValue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {836}, m = "withNonNullValue", n = {}, s = {})
    static final class C12281<ResT> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C12281(Continuation<? super C12281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeAGTPeripheral.this.withNonNullValue(null, null, this);
        }
    }

    public HawkeyeAGTPeripheral(BluetoothPeripheral peripheral, HawkeyeAGTLogger logger, CoroutineScope scope, HawkeyeHandshakeInformationRepository handshakeRepository) {
        Intrinsics.checkNotNullParameter(peripheral, "peripheral");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(handshakeRepository, "handshakeRepository");
        this.peripheral = peripheral;
        this.logger = logger;
        this.scope = scope;
        this.handshakeRepository = handshakeRepository;
        this.controlResponseBuffer = new HawkeyeAgtResponseBuffer(HawkeyeAgtStreamType.CONTROL);
        this.alexaResponseBuffer = new HawkeyeAgtResponseBuffer(HawkeyeAgtStreamType.ALEXA);
        this.otaResponseBuffer = new HawkeyeAgtResponseBuffer(HawkeyeAgtStreamType.OTA);
        this.bulkResponseBuffer = new HawkeyeAgtResponseBuffer(HawkeyeAgtStreamType.BULK);
        HawkeyeAGTStreamTypeAssembler hawkeyeAGTStreamTypeAssembler = new HawkeyeAGTStreamTypeAssembler();
        this.streamTypeExtractor = hawkeyeAGTStreamTypeAssembler;
        HawkeyeAgtNonExtendedPayloadAssembler hawkeyeAgtNonExtendedPayloadAssembler = new HawkeyeAgtNonExtendedPayloadAssembler(hawkeyeAGTStreamTypeAssembler);
        this.payloadAssembler = hawkeyeAgtNonExtendedPayloadAssembler;
        HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler = new HawkeyeAGTHandshakeHandler(logger, scope, peripheral, hawkeyeAgtNonExtendedPayloadAssembler, handshakeRepository);
        this.handshakeHandler = hawkeyeAGTHandshakeHandler;
        this.controlCommandParser = new HawkeyeControlCommandParser();
        this.directiveParser = new HawkeyeAlexaDirectiveParser();
        this.controlResponsesChannel = ChannelKt.Channel$default(-1, null, null, 6, null);
        this.alexaDirectiveResponsesChannel = ChannelKt.Channel$default(-1, null, null, 6, null);
        this.bulkResponseChannel = ChannelKt.Channel$default(-1, null, null, 6, null);
        this.gestureTypeMapper = new HawkeyeAGTGestureMapper();
        final MutableStateFlow<Gadget> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.gadgetFeed = MutableStateFlow;
        this.handshakeStage = hawkeyeAGTHandshakeHandler.getState();
        this.operatingStatus = FlowKt.stateIn(new Flow<DeviceOperatingStatus>() { // from class: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1
            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DeviceOperatingStatus> flowCollector, Continuation continuation) {
                Object objCollect = MutableStateFlow.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
            public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    DeviceOperatingStatus deviceOperatingStatus;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        if (((Gadget) obj) == null) {
                            deviceOperatingStatus = DeviceOperatingStatus.NOT_READY;
                        } else {
                            deviceOperatingStatus = DeviceOperatingStatus.READY_FOR_OPERATION;
                        }
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(deviceOperatingStatus, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }
        }, scope, SharingStarted.INSTANCE.getEagerly(), DeviceOperatingStatus.NOT_READY);
        this.connectionState = peripheral.getState();
        MutableSharedFlow<HawkeyeGestureType> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 6, null);
        this._sharedGestureFlow = mutableSharedFlowMutableSharedFlow$default;
        this.sharedGestureFlow = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
        this.bondStatus = peripheral.getBondState();
        this.name = peripheral.getDeviceName();
        this.address = peripheral.getDeviceAddress();
        onServicesDiscovered();
        initializeGadgetListening();
        observeForHandshake();
        observeForDisconnection();
        startListeningForGestures();
        Channel<Integer> channelChannel$default = ChannelKt.Channel$default(-1, null, null, 6, null);
        this._firmwareOtaProgress = channelChannel$default;
        this.firmwareOtaProgress = FlowKt.receiveAsFlow(channelChannel$default);
        this.deviceStatusMapper = new HawkeyeDeviceStatusMapper();
        MutableStateFlow<HawkeyeAssetOTAState> MutableStateFlow2 = StateFlowKt.MutableStateFlow(HawkeyeAssetOTAState.NotStarted.INSTANCE);
        this._assetOtaState = MutableStateFlow2;
        this.assetOtaState = MutableStateFlow2;
    }

    public final SharedFlow<HandshakeStage> getHandshakeStage() {
        return this.handshakeStage;
    }

    public final StateFlow<DeviceOperatingStatus> getOperatingStatus() {
        return this.operatingStatus;
    }

    public final SharedFlow<BleGattConnectionState> getConnectionState() {
        return this.connectionState;
    }

    public final SharedFlow<HawkeyeGestureType> getSharedGestureFlow() {
        return this.sharedGestureFlow;
    }

    public final SharedFlow<BondState> getBondStatus() {
        return this.bondStatus;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getVid() {
        String str = this.vid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vid");
        return null;
    }

    public final void setVid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForDisconnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForDisconnection$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
    static final class C12131 extends SuspendLambda implements Function2<BleGattConnectionState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C12131(Continuation<? super C12131> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12131 c12131 = HawkeyeAGTPeripheral.this.new C12131(continuation);
            c12131.L$0 = obj;
            return c12131;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BleGattConnectionState bleGattConnectionState, Continuation<? super Unit> continuation) {
            return ((C12131) create(bleGattConnectionState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((BleGattConnectionState) this.L$0) instanceof BleGattConnectionState.Disconnected) {
                    HawkeyeAGTPeripheral hawkeyeAGTPeripheral = HawkeyeAGTPeripheral.this;
                    this.label = 1;
                    if (hawkeyeAGTPeripheral.resetHandshakeHandlerStage(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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

    private final void observeForDisconnection() {
        FlowKt.launchIn(FlowKt.onEach(this.connectionState, new C12131(null)), CoroutineScopeKt.plus(this.scope, Dispatchers.getDefault()));
    }

    private final void onServicesDiscovered() {
        FlowKt.launchIn(FlowKt.onEach(this.peripheral.getServicesDiscovered(), new C12151(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$onServicesDiscovered$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "", "Landroid/bluetooth/BluetoothGattService;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$onServicesDiscovered$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    static final class C12151 extends SuspendLambda implements Function2<List<? extends BluetoothGattService>, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C12151(Continuation<? super C12151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12151 c12151 = HawkeyeAGTPeripheral.this.new C12151(continuation);
            c12151.L$0 = obj;
            return c12151;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends BluetoothGattService> list, Continuation<? super Unit> continuation) {
            return ((C12151) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0039  */
        /* JADX WARN: Code duplicated, block: B:14:0x005a  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a1 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:24:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:26:0x00bc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:0x0068 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:28:0x0078 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:0x0054 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:31:0x0054 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0039 -> B:12:0x0054). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x00a2 -> B:22:0x00a4). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x005a
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L24
                if (r1 != r2) goto L1c
                java.lang.Object r1 = r9.L$2
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r9.L$1
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r4 = r9.L$0
                com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral r4 = (com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral) r4
                kotlin.ResultKt.throwOnFailure(r10)
                goto La4
            L1c:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L24:
                kotlin.ResultKt.throwOnFailure(r10)
                java.lang.Object r10 = r9.L$0
                java.util.List r10 = (java.util.List) r10
                java.lang.Iterable r10 = (java.lang.Iterable) r10
                com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral r1 = com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.this
                java.util.Iterator r10 = r10.iterator()
            L33:
                boolean r3 = r10.hasNext()
                if (r3 == 0) goto Lbf
                java.lang.Object r3 = r10.next()
                android.bluetooth.BluetoothGattService r3 = (android.bluetooth.BluetoothGattService) r3
                com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.access$logServiceCharacteristics(r1, r3)
                java.util.List r3 = r3.getCharacteristics()
                java.lang.String r4 = "service.characteristics"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
                java.lang.Iterable r3 = (java.lang.Iterable) r3
                java.util.Iterator r3 = r3.iterator()
                r8 = r3
                r3 = r1
                r1 = r8
            L54:
                boolean r4 = r1.hasNext()
                if (r4 == 0) goto Lbc
                java.lang.Object r4 = r1.next()
                android.bluetooth.BluetoothGattCharacteristic r4 = (android.bluetooth.BluetoothGattCharacteristic) r4
                int r5 = r4.getProperties()
                r5 = r5 & 16
                if (r5 <= 0) goto L54
                java.util.UUID r5 = r4.getUuid()
                com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants r6 = com.disney.wdpro.hawkeye.headless.agt.common.AGTConstants.INSTANCE
                java.util.UUID r7 = r6.getCharacteristicRXUUID$hawkeye_headless_agt_release()
                boolean r5 = r5.equals(r7)
                if (r5 == 0) goto L54
                java.util.UUID r5 = r6.getAmazonCharacteristicsDescriptorUUID$hawkeye_headless_agt_release()
                android.bluetooth.BluetoothGattDescriptor r5 = r4.getDescriptor(r5)
                byte[] r6 = android.bluetooth.BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
                r5.setValue(r6)
                com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral r6 = com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.access$getPeripheral$p(r3)
                java.lang.String r7 = "characteristic"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r7)
                java.lang.String r7 = "descriptor"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r7)
                r9.L$0 = r3
                r9.L$1 = r10
                r9.L$2 = r1
                r9.label = r2
                java.lang.Object r4 = r6.setNotificationDescriptor(r4, r5, r9)
                if (r4 != r0) goto La2
                return r0
            La2:
                r4 = r3
                r3 = r10
            La4:
                com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogger r10 = com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.access$getLogger$p(r4)
                com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent$HandshakeEvent r5 = new com.disney.wdpro.hawkeye.headless.agt.log.HawkeyeAGTLogEvent$HandshakeEvent
                java.lang.String r6 = "Subscribed to the Rx characteristic, waiting for band to start handshake"
                r5.<init>(r6)
                r10.log(r5)
                com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeAGTHandshakeHandler r10 = com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.access$getHandshakeHandler$p(r4)
                r10.initializeHandShakeFallback()
                r10 = r3
                r3 = r4
                goto L54
            Lbc:
                r1 = r3
                goto L33
            Lbf:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral.C12151.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logServiceCharacteristics(BluetoothGattService service) {
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "service.characteristics");
        String strJoinToString$default = CollectionsKt.joinToString$default(characteristics, "\n|--", "|--", null, 0, null, new Function1<BluetoothGattCharacteristic, CharSequence>() { // from class: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$logServiceCharacteristics$characteristicsTable$1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                String string = bluetoothGattCharacteristic.getUuid().toString();
                Intrinsics.checkNotNullExpressionValue(string, "characteristic.uuid.toString()");
                return string;
            }
        }, 28, null);
        this.logger.log(new HawkeyeAGTLogEvent.CharacteristicSubscription("\nService " + service.getUuid() + "\nCharacteristics:\n" + strJoinToString$default));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/HandshakeStage;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12271 extends SuspendLambda implements Function2<HandshakeStage, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C12271(Continuation<? super C12271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12271 c12271 = HawkeyeAGTPeripheral.this.new C12271(continuation);
            c12271.L$0 = obj;
            return c12271;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(HandshakeStage handshakeStage, Continuation<? super Unit> continuation) {
            return ((C12271) create(handshakeStage, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (((HandshakeStage) this.L$0) == HandshakeStage.READY) {
                FlowKt.launchIn(FlowKt.onCompletion(FlowKt.onStart(ExtensionsKt.hasActiveSubscribers(HawkeyeAGTPeripheral.this._sharedGestureFlow, new C01361(HawkeyeAGTPeripheral.this, null)), new AnonymousClass2(null)), new AnonymousClass3(HawkeyeAGTPeripheral.this, null)), HawkeyeAGTPeripheral.this.scope);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "hasActiveSubscribers", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {262}, m = "invokeSuspend", n = {}, s = {})
        static final class C01361 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ HawkeyeAGTPeripheral this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01361(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super C01361> continuation) {
                super(2, continuation);
                this.this$0 = hawkeyeAGTPeripheral;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01361 c01361 = new C01361(this.this$0, continuation);
                c01361.Z$0 = ((Boolean) obj).booleanValue();
                return c01361;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                return ((C01361) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    boolean z = this.Z$0;
                    if (z) {
                        this.label = 1;
                        if (this.this$0.listenForGestures(!z, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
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

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Unit>, Continuation<? super Unit>, Object> {
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (DelayKt.delay(4000L, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "it", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ HawkeyeAGTPeripheral this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super AnonymousClass3> continuation) {
                super(3, continuation);
                this.this$0 = hawkeyeAGTPeripheral;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super Unit> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.logger.log(new HawkeyeAGTLogEvent.GestureEvent("Listening for gestures Flow completed"));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void startListeningForGestures() {
        FlowKt.launchIn(FlowKt.onEach(this.handshakeStage, new C12271(null)), this.scope);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isPeripheralConnected(Continuation<? super Boolean> continuation) {
        C12111 c12111;
        if (continuation instanceof C12111) {
            c12111 = (C12111) continuation;
            int i = c12111.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12111.label = i - Integer.MIN_VALUE;
            } else {
                c12111 = new C12111(continuation);
            }
        } else {
            c12111 = new C12111(continuation);
        }
        Object objIsBonded = c12111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsBonded);
            BluetoothPeripheral bluetoothPeripheral = this.peripheral;
            c12111.L$0 = this;
            c12111.label = 1;
            objIsBonded = bluetoothPeripheral.isBonded(c12111);
            if (objIsBonded != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objIsBonded);
            return objIsBonded;
        }
        this = (HawkeyeAGTPeripheral) c12111.L$0;
        ResultKt.throwOnFailure(objIsBonded);
        if (((Boolean) objIsBonded).booleanValue()) {
            BluetoothPeripheral bluetoothPeripheral2 = this.peripheral;
            c12111.L$0 = null;
            c12111.label = 2;
            Object objIsConnected = bluetoothPeripheral2.isConnected(c12111);
            return objIsConnected == coroutine_suspended ? coroutine_suspended : objIsConnected;
        }
        return Boxing.boxBoolean(false);
    }

    public final Object connect(Continuation<? super HawkeyeResult<Unit>> continuation) {
        observeForHandshake();
        return this.peripheral.connect(continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$initializeGadgetListening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$initializeGadgetListening$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12101 extends SuspendLambda implements Function2<Gadget, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C12101(Continuation<? super C12101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12101 c12101 = HawkeyeAGTPeripheral.this.new C12101(continuation);
            c12101.L$0 = obj;
            return c12101;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Gadget gadget, Continuation<? super Unit> continuation) {
            return ((C12101) create(gadget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Gadget gadget = (Gadget) this.L$0;
                MutableStateFlow mutableStateFlow = HawkeyeAGTPeripheral.this.gadgetFeed;
                if (gadget != null) {
                    HawkeyeAGTPeripheral hawkeyeAGTPeripheral = HawkeyeAGTPeripheral.this;
                    hawkeyeAGTPeripheral.logger.log(new HawkeyeAGTLogEvent.GadgetEvent("Gadget device retrieved: " + gadget));
                    hawkeyeAGTPeripheral.setVid(gadget.getSerialNumber());
                    hawkeyeAGTPeripheral.initializeDirectiveExecutor(gadget);
                    hawkeyeAGTPeripheral.handshakeRepository.save(new HawkeyeHandshakeInfo(hawkeyeAGTPeripheral.peripheral.getDeviceAddress(), gadget.getEndpointId(), gadget.getMtu(), gadget.getMaxTransactionalSize(), gadget.getSerialNumber()));
                } else {
                    gadget = null;
                }
                mutableStateFlow.setValue(gadget);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void initializeGadgetListening() {
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.onEach(this.handshakeHandler.getGadgetState$hawkeye_headless_agt_release(), new C12101(null)), Dispatchers.getIO()), this.scope);
    }

    private final void observeForHandshake() {
        FlowKt.launchIn(FlowKt.onCompletion(FlowKt.m8939catch(FlowKt.flowOn(FlowKt.onEach(this.peripheral.startObserve(), new C12141(null)), Dispatchers.getIO()), new AnonymousClass2(null)), new AnonymousClass3(null)), this.scope);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "characteristicChangePayload", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {320, 330}, m = "invokeSuspend", n = {}, s = {})
    static final class C12141 extends SuspendLambda implements Function2<OnCharacteristicChanged, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$1$WhenMappings */
        /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HawkeyeAgtStreamType.values().length];
                try {
                    iArr[HawkeyeAgtStreamType.CONTROL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HawkeyeAgtStreamType.ALEXA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HawkeyeAgtStreamType.BULK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        C12141(Continuation<? super C12141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12141 c12141 = HawkeyeAGTPeripheral.this.new C12141(continuation);
            c12141.L$0 = obj;
            return c12141;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(OnCharacteristicChanged onCharacteristicChanged, Continuation<? super Unit> continuation) {
            return ((C12141) create(onCharacteristicChanged, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
        
            if (r1.processNewPayload(r6, r2, r5) == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x010e, code lost:
        
            if (r1.processAlexaDirective(r6, r5) == r0) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0110, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            String serialNumber;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnCharacteristicChanged onCharacteristicChanged = (OnCharacteristicChanged) this.L$0;
                if (!CoroutineScopeKt.isActive(HawkeyeAGTPeripheral.this.scope)) {
                    return Unit.INSTANCE;
                }
                if (HawkeyeAGTPeripheral.this.handshakeHandler.getGadgetState$hawkeye_headless_agt_release().getValue() != null) {
                    Gadget gadget = (Gadget) HawkeyeAGTPeripheral.this.gadgetFeed.getValue();
                    if (gadget != null && (serialNumber = gadget.getSerialNumber()) != null) {
                        HawkeyeAGTPeripheral.this.setVid(serialNumber);
                    }
                    HawkeyeAgtStreamType hawkeyeAgtStreamTypeExtract = HawkeyeAGTPeripheral.this.streamTypeExtractor.extract(onCharacteristicChanged.getValue());
                    int i2 = hawkeyeAgtStreamTypeExtract == null ? -1 : WhenMappings.$EnumSwitchMapping$0[hawkeyeAgtStreamTypeExtract.ordinal()];
                    if (i2 == 1) {
                        HawkeyeAGTPeripheral.this.processControlResponse(HawkeyeAGTPeripheral.this.payloadAssembler.extractPayload(HawkeyeAGTPeripheral.this.controlResponseBuffer, onCharacteristicChanged.getValue()));
                    } else if (i2 == 2) {
                        HawkeyeResult<byte[]> hawkeyeResultExtractPayload = HawkeyeAGTPeripheral.this.payloadAssembler.extractPayload(HawkeyeAGTPeripheral.this.alexaResponseBuffer, onCharacteristicChanged.getValue());
                        HawkeyeAGTPeripheral hawkeyeAGTPeripheral = HawkeyeAGTPeripheral.this;
                        this.label = 2;
                    } else if (i2 != 3) {
                        HawkeyeAGTPeripheral.this.logger.log(new HawkeyeAGTLogEvent.UnknownFailureEvent(null, "AGTPeripheral received unexpected response type"));
                    } else {
                        HawkeyeResult<byte[]> hawkeyeResultExtractPayload2 = HawkeyeAGTPeripheral.this.payloadAssembler.extractPayload(HawkeyeAGTPeripheral.this.bulkResponseBuffer, onCharacteristicChanged.getValue());
                        AGTLogRetrievalLoggingUtilitiesKt.logRetrieval(HawkeyeAGTPeripheral.this.logger, "Received a bulk stream type");
                        HawkeyeAGTPeripheral.this.processBulkPayload(hawkeyeResultExtractPayload2);
                    }
                } else {
                    HawkeyeAGTPeripheral hawkeyeAGTPeripheral2 = HawkeyeAGTPeripheral.this;
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        hawkeyeAGTPeripheral2.logMessageTypeReceived((byte[]) onCharacteristicChanged.getValue().clone(), hawkeyeAGTPeripheral2.controlResponseBuffer);
                        Result.m7411constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m7411constructorimpl(ResultKt.createFailure(th));
                    }
                    HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler = HawkeyeAGTPeripheral.this.handshakeHandler;
                    byte[] value = onCharacteristicChanged.getValue();
                    HawkeyeAgtResponseBuffer hawkeyeAgtResponseBuffer = HawkeyeAGTPeripheral.this.controlResponseBuffer;
                    this.label = 1;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;", HexAttribute.HEX_ATTR_CAUSE, ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super OnCharacteristicChanged> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = HawkeyeAGTPeripheral.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = th;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Throwable th = (Throwable) this.L$0;
                HawkeyeAGTPeripheral.this.logger.log(new HawkeyeAGTLogEvent.HandshakeEvent("Handshake Flow Crashed. " + th.getMessage()));
                th.printStackTrace();
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral = HawkeyeAGTPeripheral.this;
                this.label = 1;
                if (hawkeyeAGTPeripheral.recycle(this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$3, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;", "it", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {Constants.ANIMATION_DURATION}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super OnCharacteristicChanged> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return HawkeyeAGTPeripheral.this.new AnonymousClass3(continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral = HawkeyeAGTPeripheral.this;
                this.label = 1;
                if (hawkeyeAGTPeripheral.resetHandshakeHandlerStage(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HawkeyeAGTPeripheral.this.logger.log(new HawkeyeAGTLogEvent.HandshakeEvent("Handshake Flow Finished"));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processControlResponse(HawkeyeResult<byte[]> payloadResult) {
        byte[] bArr = (byte[]) HawkeyeResultKt.getData(payloadResult);
        if (bArr != null) {
            HawkeyeResult<HawkeyeAGTControlResponse> hawkeyeResult = this.controlCommandParser.parse(bArr);
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                HawkeyeAGTLogger hawkeyeAGTLogger = this.logger;
                StringBuilder sb = new StringBuilder();
                HawkeyeResult.Failure failure = (HawkeyeResult.Failure) hawkeyeResult;
                sb.append(Reflection.getOrCreateKotlinClass(failure.getException().getClass()).getSimpleName());
                sb.append(": ");
                String message = failure.getException().getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.ControlCommandEvent(sb.toString()));
                return;
            }
            if (!(hawkeyeResult instanceof HawkeyeResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeAGTLogger hawkeyeAGTLogger2 = this.logger;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Reflection.getOrCreateKotlinClass(HawkeyeAgtStreamType.CONTROL.getClass()).getSimpleName());
            sb2.append("Control Command Parsed: ");
            HawkeyeResult.Success success = (HawkeyeResult.Success) hawkeyeResult;
            sb2.append(Reflection.getOrCreateKotlinClass(success.getData().getClass()).getSimpleName());
            hawkeyeAGTLogger2.log(new HawkeyeAGTLogEvent.ControlCommandEvent(sb2.toString()));
            ChannelResult.m8924boximpl(this.controlResponsesChannel.mo8921trySendJP2dKIU((HawkeyeAGTControlResponse) success.getData()));
            return;
        }
        this.logger.log(new HawkeyeAGTLogEvent.ControlCommandEvent(Reflection.getOrCreateKotlinClass(HawkeyeAgtStreamType.CONTROL.getClass()).getSimpleName() + " Control payload couldn't be extracted"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:31:0x00bb, please report this as an issue */
    public final Object processAlexaDirective(HawkeyeResult<byte[]> hawkeyeResult, Continuation<? super Unit> continuation) {
        C12161 c12161;
        Unit unit;
        if (continuation instanceof C12161) {
            c12161 = (C12161) continuation;
            int i = c12161.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12161.label = i - Integer.MIN_VALUE;
            } else {
                c12161 = new C12161(continuation);
            }
        } else {
            c12161 = new C12161(continuation);
        }
        Object obj = c12161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12161.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) HawkeyeResultKt.getData(hawkeyeResult);
            if (bArr != null) {
                HawkeyeResult<HawkeyeAGTDirectiveResponse> hawkeyeResult2 = this.directiveParser.parse(bArr);
                if (hawkeyeResult2 instanceof HawkeyeResult.Failure) {
                    this.logger.log(new HawkeyeAGTLogEvent.UnknownFailureEvent(null, ((HawkeyeResult.Failure) hawkeyeResult2).getException().toString(), 1, null));
                } else {
                    if (!(hawkeyeResult2 instanceof HawkeyeResult.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    HawkeyeAGTLogger hawkeyeAGTLogger = this.logger;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Directive Parsed: ");
                    HawkeyeResult.Success success = (HawkeyeResult.Success) hawkeyeResult2;
                    sb.append(Reflection.getOrCreateKotlinClass(success.getData().getClass()).getSimpleName());
                    hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.DirectiveEvent(sb.toString(), null, 2, null));
                    HawkeyeAGTDirectiveResponse hawkeyeAGTDirectiveResponse = (HawkeyeAGTDirectiveResponse) success.getData();
                    if (hawkeyeAGTDirectiveResponse instanceof HawkeyeAGTDirectiveResponse.GestureDetected) {
                        HawkeyeGestureType map = this.gestureTypeMapper.map((HawkeyeAGTDirectiveResponse.GestureDetected) hawkeyeAGTDirectiveResponse);
                        if (map != null) {
                            MutableSharedFlow<HawkeyeGestureType> mutableSharedFlow = this._sharedGestureFlow;
                            c12161.L$0 = this;
                            c12161.label = 1;
                            if (mutableSharedFlow.emit(map, c12161) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent(Reflection.getOrCreateKotlinClass(HawkeyeAgtStreamType.ALEXA.getClass()).getSimpleName() + "EventGesture mapping returned null", null, 2, null));
                        }
                    } else if (hawkeyeAGTDirectiveResponse instanceof HawkeyeAGTDirectiveResponse.AppId) {
                        HawkeyeAgtResponseBuffer.INSTANCE.setAppId(((HawkeyeAGTDirectiveResponse.AppId) hawkeyeAGTDirectiveResponse).getAppIDEventPayload().getAppId());
                    } else {
                        ChannelResult.m8924boximpl(this.alexaDirectiveResponsesChannel.mo8921trySendJP2dKIU((HawkeyeAGTDirectiveResponse) success.getData()));
                    }
                }
            } else {
                this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent("Alexa Directive payload couldn't be extracted", null, 2, null));
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (HawkeyeAGTPeripheral) c12161.L$0;
        ResultKt.throwOnFailure(obj);
        unit = Unit.INSTANCE;
        if (unit == null) {
            this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent(Reflection.getOrCreateKotlinClass(HawkeyeAgtStreamType.ALEXA.getClass()).getSimpleName() + "EventGesture mapping returned null", null, 2, null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processBulkPayload(HawkeyeResult<byte[]> payloadResult) {
        byte[] bArr = (byte[]) HawkeyeResultKt.getData(payloadResult);
        if (bArr != null) {
            ChannelResult.m8924boximpl(this.bulkResponseChannel.mo8921trySendJP2dKIU(bArr));
        } else {
            this.logger.log(HawkeyeAGTLogEvent.BulkDataWasNull.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeDirectiveExecutor(Gadget gadget) {
        this.directiveExecutor = new HawkeyeAGTDirectiveExecutorImpl(new HawkeyeAGTDirectiveExecutorImpl.DirectiveExecutorConfig(this.peripheral, 3000L, this.alexaResponseBuffer, this.alexaDirectiveResponsesChannel, new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(gadget.getMaxTransactionalSize(), gadget.getMtu()))), this.logger);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logMessageTypeReceived(byte[] envelope, HawkeyeAgtResponseBuffer buffer) {
        Accessories.ControlEnvelope from;
        Accessories.Command command;
        EnvelopeOuterClass.Envelope from2;
        HeaderOuterClass.Header header;
        HawkeyeResult<byte[]> hawkeyeResultExtractPayload = this.payloadAssembler.extractPayload(buffer, envelope);
        HawkeyeAgtStreamType hawkeyeAgtStreamTypeExtract = this.streamTypeExtractor.extract(envelope);
        int i = hawkeyeAgtStreamTypeExtract == null ? -1 : WhenMappings.$EnumSwitchMapping$0[hawkeyeAgtStreamTypeExtract.ordinal()];
        String strName = null;
        if (i == 1) {
            byte[] bArr = (byte[]) HawkeyeResultKt.getData(hawkeyeResultExtractPayload);
            if (bArr != null && (from = Accessories.ControlEnvelope.parseFrom(bArr)) != null && (command = from.getCommand()) != null) {
                strName = command.name();
            }
            this.logger.log(new HawkeyeAGTLogEvent.ControlCommandEvent("Received control command with Name: " + strName));
            return;
        }
        if (i == 2) {
            byte[] bArr2 = (byte[]) HawkeyeResultKt.getData(hawkeyeResultExtractPayload);
            String name = (bArr2 == null || (from2 = EnvelopeOuterClass.Envelope.parseFrom(bArr2)) == null || (header = from2.getHeader()) == null) ? null : header.getName();
            this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent("Alexa " + name + " received", null, 2, null));
            return;
        }
        HawkeyeAGTLogger hawkeyeAGTLogger = this.logger;
        StringBuilder sb = new StringBuilder();
        sb.append(hawkeyeAgtStreamTypeExtract != null ? hawkeyeAgtStreamTypeExtract.name() : null);
        sb.append("Event");
        hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.DirectiveEvent(sb.toString(), null, 2, null));
    }

    public final Flow<Integer> getFirmwareOtaProgress() {
        return this.firmwareOtaProgress;
    }

    public final Object sendFirmwareOTAUpdate(CoroutineScope coroutineScope, String str, byte[] bArr, Continuation<? super HawkeyeResult<Unit>> continuation) {
        Gadget value = this.gadgetFeed.getValue();
        if (value == null) {
            return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
        }
        this.logger.log(new HawkeyeAGTLogEvent.OTAEvent("Starting OTA - appId: " + HawkeyeAgtResponseBuffer.INSTANCE.getAppId()));
        HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler = new HawkeyeFirmwareOTAOperationHandler(this.peripheral, new HawkeyeAgtNonExtendedPayloadPackager(new HawkeyeAgtNonExtendedPayloadPackager.PackagerConfig(value.getMaxTransactionalSize(), value.getMtu())), this.controlResponseBuffer, this.otaResponseBuffer, this.controlResponsesChannel, value.getMaxTransactionalSize(), value.getMtu());
        FlowKt.launchIn(FlowKt.flowOn(FlowKt.m8939catch(FlowKt.onEach(FlowKt.receiveAsFlow(hawkeyeFirmwareOTAOperationHandler.getProgressState()), new C12192(this._firmwareOtaProgress)), new C12203(null)), Dispatchers.getMain()), coroutineScope);
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass4(hawkeyeFirmwareOTAOperationHandler, str, bArr, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class C12192 extends AdaptedFunctionReference implements Function2<Integer, Continuation<? super Unit>, Object>, SuspendFunction {
        C12192(Object obj) {
            super(2, obj, Channel.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 12);
        }

        public final Object invoke(int i, Continuation<? super Unit> continuation) {
            return HawkeyeAGTPeripheral.sendFirmwareOTAUpdate$trySend((Channel) this.receiver, i, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Integer num, Continuation<? super Unit> continuation) {
            return invoke(num.intValue(), continuation);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "e", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C12203 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C12203(Continuation<? super C12203> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(FlowCollector<? super Integer> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            C12203 c12203 = HawkeyeAGTPeripheral.this.new C12203(continuation);
            c12203.L$0 = th;
            return c12203.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Throwable th = (Throwable) this.L$0;
            HawkeyeAGTLogger hawkeyeAGTLogger = HawkeyeAGTPeripheral.this.logger;
            String localizedMessage = th.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "";
            }
            hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.OTAEvent(localizedMessage));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object sendFirmwareOTAUpdate$trySend(Channel channel, int i, Continuation continuation) {
        channel.mo8921trySendJP2dKIU(Boxing.boxInt(i));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$4, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$4", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {462}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ HawkeyeFirmwareOTAOperationHandler $operationHandler;
        final /* synthetic */ byte[] $otaFileData;
        final /* synthetic */ String $version;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler, String str, byte[] bArr, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$operationHandler = hawkeyeFirmwareOTAOperationHandler;
            this.$version = str;
            this.$otaFileData = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$operationHandler, this.$version, this.$otaFileData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            HawkeyeFirmwareOTAOperationHandler hawkeyeFirmwareOTAOperationHandler = this.$operationHandler;
            String str = this.$version;
            byte[] bArr = this.$otaFileData;
            this.label = 1;
            Object objExecute = hawkeyeFirmwareOTAOperationHandler.execute(str, bArr, this);
            return objExecute == coroutine_suspended ? coroutine_suspended : objExecute;
        }
    }

    public final Object getDeviceBatteryStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralBatteryStatus>> continuation) {
        return new GetBatteryStatusAGTDirectiveOperation(Dispatchers.getMain()).invoke(Unit.INSTANCE, this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setHapticFeedbackStatus(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        C12231 c12231;
        if (continuation instanceof C12231) {
            c12231 = (C12231) continuation;
            int i = c12231.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12231.label = i - Integer.MIN_VALUE;
            } else {
                c12231 = new C12231(continuation);
            }
        } else {
            c12231 = new C12231(continuation);
        }
        Object objExecute = c12231.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12231.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            Gadget value = this.gadgetFeed.getValue();
            if (value == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
            }
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
            if (hawkeyeAGTDirectiveExecutor != null) {
                HawkeyeAGTDirective.SetHapticsStatus setHapticsStatus = new HawkeyeAGTDirective.SetHapticsStatus(value, z);
                c12231.label = 1;
                objExecute = hawkeyeAGTDirectiveExecutor.execute(setHapticsStatus, null, c12231);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objExecute);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objExecute;
        if (hawkeyeResult != null) {
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return hawkeyeResult;
            }
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                return new HawkeyeResult.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object setInParkExperiencesStatus(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        C12241 c12241;
        if (continuation instanceof C12241) {
            c12241 = (C12241) continuation;
            int i = c12241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12241.label = i - Integer.MIN_VALUE;
            } else {
                c12241 = new C12241(continuation);
            }
        } else {
            c12241 = new C12241(continuation);
        }
        Object objExecute = c12241.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            Gadget value = this.gadgetFeed.getValue();
            if (value == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
            }
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
            if (hawkeyeAGTDirectiveExecutor != null) {
                HawkeyeAGTDirective.SetInParkExperiences setInParkExperiences = new HawkeyeAGTDirective.SetInParkExperiences(value, z);
                c12241.label = 1;
                objExecute = hawkeyeAGTDirectiveExecutor.execute(setInParkExperiences, null, c12241);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objExecute);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objExecute;
        if (hawkeyeResult != null) {
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return hawkeyeResult;
            }
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                return new HawkeyeResult.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object listenForGestures(boolean z, Continuation<? super HawkeyeResult<Boolean>> continuation) {
        C12121 c12121;
        if (continuation instanceof C12121) {
            c12121 = (C12121) continuation;
            int i = c12121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12121.label = i - Integer.MIN_VALUE;
            } else {
                c12121 = new C12121(continuation);
            }
        } else {
            c12121 = new C12121(continuation);
        }
        Object objExecute = c12121.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12121.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            Gadget value = this.gadgetFeed.getValue();
            if (value == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
            }
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
            if (hawkeyeAGTDirectiveExecutor != null) {
                HawkeyeAGTDirective.ListenForGestures listenForGestures = new HawkeyeAGTDirective.ListenForGestures(value, z);
                c12121.L$0 = this;
                c12121.label = 1;
                objExecute = hawkeyeAGTDirectiveExecutor.execute(listenForGestures, null, c12121);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = (HawkeyeAGTPeripheral) c12121.L$0;
        ResultKt.throwOnFailure(objExecute);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objExecute;
        if (hawkeyeResult != null) {
            if (hawkeyeResult instanceof HawkeyeResult.Success) {
                this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent("GestureListenDirective completed success " + ((HawkeyeResult.Success) hawkeyeResult).getData(), null, 2, null));
                return new HawkeyeResult.Success(Boxing.boxBoolean(true));
            }
            if (!(hawkeyeResult instanceof HawkeyeResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.logger.log(new HawkeyeAGTLogEvent.DirectiveEvent("GestureListenDirective completed with failure " + ((HawkeyeResult.Failure) hawkeyeResult).getException().getMessage(), null, 2, null));
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setGestureAccessibility$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setGestureAccessibility$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {675}, m = "invokeSuspend", n = {}, s = {})
    static final class C12222 extends SuspendLambda implements Function2<Gadget, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HawkeyeAGTPeripheral this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12222(boolean z, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super C12222> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = hawkeyeAGTPeripheral;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12222 c12222 = new C12222(this.$enabled, this.this$0, continuation);
            c12222.L$0 = obj;
            return c12222;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Gadget gadget, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((C12222) create(gadget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Gadget gadget, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(gadget, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Gadget gadget = (Gadget) this.L$0;
            SetGestureAccessibilityOperation setGestureAccessibilityOperation = new SetGestureAccessibilityOperation(Dispatchers.getMain());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$enabled);
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.this$0.directiveExecutor;
            this.label = 1;
            Object objInvoke = setGestureAccessibilityOperation.invoke(boolBoxBoolean, gadget, hawkeyeAGTDirectiveExecutor, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public final Object setGestureAccessibility(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return withNonNullValue(this.gadgetFeed, new C12222(z, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setReduceBrightness$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setReduceBrightness$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {683}, m = "invokeSuspend", n = {}, s = {})
    static final class C12252 extends SuspendLambda implements Function2<Gadget, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HawkeyeAGTPeripheral this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12252(boolean z, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super C12252> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = hawkeyeAGTPeripheral;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12252 c12252 = new C12252(this.$enabled, this.this$0, continuation);
            c12252.L$0 = obj;
            return c12252;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Gadget gadget, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((C12252) create(gadget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Gadget gadget, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(gadget, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Gadget gadget = (Gadget) this.L$0;
            SetReduceBrightnessOperation setReduceBrightnessOperation = new SetReduceBrightnessOperation(Dispatchers.getMain());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$enabled);
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.this$0.directiveExecutor;
            this.label = 1;
            Object objInvoke = setReduceBrightnessOperation.invoke(boolBoxBoolean, gadget, hawkeyeAGTDirectiveExecutor, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public final Object setReduceBrightness(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return withNonNullValue(this.gadgetFeed, new C12252(z, this, null), continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setDisableLeds$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HawkeyeAGTPeripheral.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "it", "Lcom/disney/wdpro/hawkeye/headless/agt/model/Gadget;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setDisableLeds$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {691}, m = "invokeSuspend", n = {}, s = {})
    static final class C12212 extends SuspendLambda implements Function2<Gadget, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ boolean $disable;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HawkeyeAGTPeripheral this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12212(boolean z, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Continuation<? super C12212> continuation) {
            super(2, continuation);
            this.$disable = z;
            this.this$0 = hawkeyeAGTPeripheral;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C12212 c12212 = new C12212(this.$disable, this.this$0, continuation);
            c12212.L$0 = obj;
            return c12212;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Gadget gadget, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((C12212) create(gadget, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Gadget gadget, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(gadget, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Gadget gadget = (Gadget) this.L$0;
            SetDisableLEDsOperation setDisableLEDsOperation = new SetDisableLEDsOperation(Dispatchers.getMain());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$disable);
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.this$0.directiveExecutor;
            this.label = 1;
            Object objInvoke = setDisableLEDsOperation.invoke(boolBoxBoolean, gadget, hawkeyeAGTDirectiveExecutor, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }
    }

    public final Object setDisableLeds(boolean z, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return withNonNullValue(this.gadgetFeed, new C12212(z, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getDeviceStatus(Continuation<? super HawkeyeResult<HawkeyePeripheralDeviceStatus>> continuation) {
        C12091 c12091;
        HawkeyeAGTDirective.GetDeviceStatus getDeviceStatus;
        Gadget gadget;
        Messages.DeviceStatusEventPayload getDeviceStatusPayload;
        if (continuation instanceof C12091) {
            c12091 = (C12091) continuation;
            int i = c12091.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12091.label = i - Integer.MIN_VALUE;
            } else {
                c12091 = new C12091(continuation);
            }
        } else {
            c12091 = new C12091(continuation);
        }
        Object obj = c12091.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12091.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Gadget value = this.gadgetFeed.getValue();
            if (value == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTHandshakeIncompleteException());
            }
            getDeviceStatus = new HawkeyeAGTDirective.GetDeviceStatus(value);
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
            if (hawkeyeAGTDirectiveExecutor != null) {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HawkeyeAGTDirectiveResponse.DeviceStatus.class);
                c12091.L$0 = this;
                c12091.L$1 = value;
                c12091.L$2 = getDeviceStatus;
                c12091.label = 1;
                Object objExecute = hawkeyeAGTDirectiveExecutor.execute(getDeviceStatus, orCreateKotlinClass, c12091);
                if (objExecute == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gadget = value;
                obj = objExecute;
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HawkeyeAGTDirective.GetDeviceStatus getDeviceStatus2 = (HawkeyeAGTDirective.GetDeviceStatus) c12091.L$2;
        gadget = (Gadget) c12091.L$1;
        HawkeyeAGTPeripheral hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) c12091.L$0;
        ResultKt.throwOnFailure(obj);
        getDeviceStatus = getDeviceStatus2;
        this = hawkeyeAGTPeripheral;
        HawkeyeResult hawkeyeResult = (HawkeyeResult) obj;
        if (hawkeyeResult != null) {
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                this.logger.log(new HawkeyeAGTLogEvent.UnknownFailureEvent(getDeviceStatus.getDescriptor().getDirectiveName(), ((HawkeyeResult.Failure) hawkeyeResult).getException().toString()));
                return new HawkeyeResult.Success(this.deviceStatusMapper.map(gadget, null));
            }
            if (!(hawkeyeResult instanceof HawkeyeResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeAGTDirectiveResponse.DeviceStatus deviceStatus = (HawkeyeAGTDirectiveResponse.DeviceStatus) ((HawkeyeResult.Success) hawkeyeResult).getData();
            if (deviceStatus != null && (getDeviceStatusPayload = deviceStatus.getGetDeviceStatusPayload()) != null) {
                return new HawkeyeResult.Success(this.deviceStatusMapper.map(gadget, getDeviceStatusPayload));
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }

    public final StateFlow<HawkeyeAssetOTAState> getAssetOtaState() {
        return this.assetOtaState;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
    
        if (r2 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0127, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.launchIn(kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.m8939catch(kotlinx.coroutines.flow.FlowKt.onEach(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler(r11.alexaDirectiveResponsesChannel).start(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.HawkeyeAssetOTAHandler.AssetOTASpec(r14, r2, r13)), new com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$1(r11, null)), new com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$2(r11, null)), kotlinx.coroutines.Dispatchers.getIO()), r12) == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0143, code lost:
    
        if (r11.emit(r12, r0) == r1) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startAssetUpdate(CoroutineScope coroutineScope, HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, Continuation<? super HawkeyeResult<Unit>> continuation) {
        C12261 c12261;
        String endpointId;
        HawkeyeResult hawkeyeResult;
        Object objExecute;
        String version;
        String version2;
        HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor;
        HawkeyeAGTDirectiveResponse.AssetsVersion assetsVersion;
        Messages.VersionEventPayload versionPayload;
        HawkeyeAGTDirectiveResponse.AssetsVersion assetsVersion2;
        Messages.VersionEventPayload versionPayload2;
        if (continuation instanceof C12261) {
            c12261 = (C12261) continuation;
            int i = c12261.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12261.label = i - Integer.MIN_VALUE;
            } else {
                c12261 = new C12261(continuation);
            }
        } else {
            c12261 = new C12261(continuation);
        }
        Object obj = c12261.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12261.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Gadget value = this.gadgetFeed.getValue();
            if (value == null || (endpointId = value.getEndpointId()) == null) {
                return new HawkeyeResult.Failure(new HawkeyeAGTAssetOTAException("Device was not properly initialized"));
            }
            HawkeyeAGTDirectiveExecutor hawkeyeAGTDirectiveExecutor2 = this.directiveExecutor;
            if (hawkeyeAGTDirectiveExecutor2 != null) {
                HawkeyeAGTDirective.GetAssetVersion getAssetVersion = new HawkeyeAGTDirective.GetAssetVersion(endpointId, HawkeyeAGTAssetType.LED);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HawkeyeAGTDirectiveResponse.AssetsVersion.class);
                c12261.L$0 = this;
                c12261.L$1 = coroutineScope;
                c12261.L$2 = hawkeyeAGTAssetUpdateConfig;
                c12261.L$3 = endpointId;
                c12261.label = 1;
                objExecute = hawkeyeAGTDirectiveExecutor2.execute(getAssetVersion, orCreateKotlinClass, c12261);
            } else {
                hawkeyeResult = null;
                HawkeyeAGTLogger hawkeyeAGTLogger = this.logger;
                StringBuilder sb = new StringBuilder();
                sb.append("Starting OTA : the current version is: ");
                if (hawkeyeResult != null || (assetsVersion2 = (HawkeyeAGTDirectiveResponse.AssetsVersion) HawkeyeResultKt.getData(hawkeyeResult)) == null || (versionPayload2 = assetsVersion2.getVersionPayload()) == null) {
                    version = null;
                } else {
                    version = versionPayload2.getVersion();
                }
                sb.append(version);
                hawkeyeAGTLogger.log(new HawkeyeAGTLogEvent.AssetEvent(sb.toString()));
                if (hawkeyeResult != null || (assetsVersion = (HawkeyeAGTDirectiveResponse.AssetsVersion) HawkeyeResultKt.getData(hawkeyeResult)) == null || (versionPayload = assetsVersion.getVersionPayload()) == null) {
                    version2 = null;
                } else {
                    version2 = versionPayload.getVersion();
                }
                if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
                    this.logger.log(new HawkeyeAGTLogEvent.AssetEvent("Version in device is the same as the intended one."));
                    return new HawkeyeResult.Failure(new HawkeyeAGTAssetVersionException("Version in device is the same as the intended one."));
                }
                hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
                if (hawkeyeAGTDirectiveExecutor != null) {
                }
                MutableStateFlow<HawkeyeAssetOTAState> mutableStateFlow = this._assetOtaState;
                HawkeyeAssetOTAState.Failed failed = new HawkeyeAssetOTAState.Failed(new HawkeyeAGTAssetOTAException("Device was not properly initialized"));
                c12261.L$0 = null;
                c12261.L$1 = null;
                c12261.L$2 = null;
                c12261.L$3 = null;
                c12261.label = 2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str = (String) c12261.L$3;
            hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) c12261.L$2;
            coroutineScope = (CoroutineScope) c12261.L$1;
            HawkeyeAGTPeripheral hawkeyeAGTPeripheral = (HawkeyeAGTPeripheral) c12261.L$0;
            ResultKt.throwOnFailure(obj);
            endpointId = str;
            this = hawkeyeAGTPeripheral;
            objExecute = obj;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Unit unit = Unit.INSTANCE;
        return new HawkeyeResult.Success(Unit.INSTANCE);
        hawkeyeResult = (HawkeyeResult) objExecute;
        HawkeyeAGTLogger hawkeyeAGTLogger2 = this.logger;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Starting OTA : the current version is: ");
        if (hawkeyeResult != null) {
            version = null;
        } else {
            version = null;
        }
        sb2.append(version);
        hawkeyeAGTLogger2.log(new HawkeyeAGTLogEvent.AssetEvent(sb2.toString()));
        if (hawkeyeResult != null) {
            version2 = null;
        } else {
            version2 = null;
        }
        if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
            this.logger.log(new HawkeyeAGTLogEvent.AssetEvent("Version in device is the same as the intended one."));
            return new HawkeyeResult.Failure(new HawkeyeAGTAssetVersionException("Version in device is the same as the intended one."));
        }
        hawkeyeAGTDirectiveExecutor = this.directiveExecutor;
        if (hawkeyeAGTDirectiveExecutor != null) {
        }
        MutableStateFlow<HawkeyeAssetOTAState> mutableStateFlow2 = this._assetOtaState;
        HawkeyeAssetOTAState.Failed failed2 = new HawkeyeAssetOTAState.Failed(new HawkeyeAGTAssetOTAException("Device was not properly initialized"));
        c12261.L$0 = null;
        c12261.L$1 = null;
        c12261.L$2 = null;
        c12261.L$3 = null;
        c12261.label = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object recycle(Continuation<? super Unit> continuation) {
        C12171 c12171;
        if (continuation instanceof C12171) {
            c12171 = (C12171) continuation;
            int i = c12171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12171.label = i - Integer.MIN_VALUE;
            } else {
                c12171 = new C12171(continuation);
            }
        } else {
            c12171 = new C12171(continuation);
        }
        Object obj = c12171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.logger.log(new HawkeyeAGTLogEvent.GadgetEvent("Disconnecting from " + this.peripheral.getDeviceName()));
            c12171.L$0 = this;
            c12171.label = 1;
            if (resetHandshakeHandlerStage(c12171) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (HawkeyeAGTPeripheral) c12171.L$0;
            ResultKt.throwOnFailure(obj);
        }
        this.peripheral.recycle();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r5.disconnect(r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object disconnect(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            if (resetHandshakeHandlerStage(anonymousClass1) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyeAGTPeripheral) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        BluetoothPeripheral bluetoothPeripheral = this.peripheral;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        if (r6.resetHandshakeHandlerStage(r7, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object resetHandshakeHandlerStage(Continuation<? super Unit> continuation) {
        C12181 c12181;
        if (continuation instanceof C12181) {
            c12181 = (C12181) continuation;
            int i = c12181.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12181.label = i - Integer.MIN_VALUE;
            } else {
                c12181 = new C12181(continuation);
            }
        } else {
            c12181 = new C12181(continuation);
        }
        Object obj = c12181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12181.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            MutableStateFlow<Gadget> mutableStateFlow = this.gadgetFeed;
            c12181.L$0 = this;
            c12181.label = 1;
            if (mutableStateFlow.emit(null, c12181) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            this = (HawkeyeAGTPeripheral) c12181.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        HawkeyeAGTHandshakeHandler hawkeyeAGTHandshakeHandler = this.handshakeHandler;
        HandshakeStage handshakeStage = HandshakeStage.EXPECTING_PV_PACKET;
        c12181.L$0 = null;
        c12181.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <ResT> Object withNonNullValue(MutableStateFlow<Gadget> mutableStateFlow, Function2<? super Gadget, ? super Continuation<? super HawkeyeResult<? extends ResT>>, ? extends Object> function2, Continuation<? super HawkeyeResult<? extends ResT>> continuation) {
        C12281 c12281;
        if (continuation instanceof C12281) {
            c12281 = (C12281) continuation;
            int i = c12281.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c12281.label = i - Integer.MIN_VALUE;
            } else {
                c12281 = new C12281(continuation);
            }
        } else {
            c12281 = new C12281(continuation);
        }
        Object objInvoke = c12281.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c12281.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Gadget value = mutableStateFlow.getValue();
            if (value != null) {
                c12281.label = 1;
                objInvoke = function2.invoke(value, c12281);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        HawkeyeResult hawkeyeResult = (HawkeyeResult) objInvoke;
        if (hawkeyeResult != null) {
            return hawkeyeResult;
        }
        return new HawkeyeResult.Failure(new HawkeyeAGTGeneralException(null, 1, null));
    }
}
