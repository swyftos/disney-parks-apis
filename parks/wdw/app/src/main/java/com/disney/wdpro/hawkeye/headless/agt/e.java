package com.disney.wdpro.hawkeye.headless.agt;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import bu.OnCharacteristicChanged;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInfo;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;
import nt.HawkeyeInteractiveEvent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.d0;
import po0.h0;
import po0.j0;
import po0.n0;
import po0.s0;
import qt.Gadget;
import qt.HawkeyeAckStatus;
import qt.HawkeyePeripheralBatteryStatus;
import qt.HawkeyePeripheralDeviceStatus;
import qt.HawkeyePeripheralPersonalizedColor;
import rt.HawkeyeAGTAssetUpdateConfig;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000Î\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\fH\u0082@¢\u0006\u0004\b,\u0010-JR\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010.*\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/2(\u00102\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001701\u0012\u0006\u0012\u0004\u0018\u00010\u000100H\u0082@¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020(H\u0086@¢\u0006\u0004\b5\u0010-J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0086@¢\u0006\u0004\b6\u0010-J.\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b:\u0010;J$\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u00172\f\u0010=\u001a\b\u0012\u0004\u0012\u0002070<H\u0086@¢\u0006\u0004\b?\u0010@J\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010B\u001a\u00020AH\u0086@¢\u0006\u0004\bC\u0010DJ\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\u0017H\u0086@¢\u0006\u0004\bF\u0010-J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010H\u001a\u00020GH\u0086@¢\u0006\u0004\bI\u0010JJ\u001e\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010K\u001a\u00020(H\u0086@¢\u0006\u0004\bL\u0010+J\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010K\u001a\u00020(H\u0086@¢\u0006\u0004\bM\u0010+J\u001e\u0010N\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010K\u001a\u00020(H\u0086@¢\u0006\u0004\bN\u0010+J\u001e\u0010O\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010K\u001a\u00020(H\u0086@¢\u0006\u0004\bO\u0010+J\u001e\u0010Q\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010P\u001a\u00020(H\u0086@¢\u0006\u0004\bQ\u0010+J\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020R0\u0017H\u0086@¢\u0006\u0004\bS\u0010-J&\u0010V\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010U\u001a\u00020TH\u0086@¢\u0006\u0004\bV\u0010WJ\u0010\u0010X\u001a\u00020\fH\u0086@¢\u0006\u0004\bX\u0010-J\u0010\u0010Y\u001a\u00020\fH\u0086@¢\u0006\u0004\bY\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ZR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010[R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\\R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010]R\u0014\u0010^\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010_R\u0014\u0010a\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0014\u0010b\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010_R\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010j\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010p\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020v0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010uR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u00180r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010uR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R\u0014\u0010}\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001b\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R.\u0010\u0086\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00018\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u0012\u0005\b\u008a\u0001\u0010\u000e\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R$\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u008c\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R$\u0010\u0092\u0001\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0087\u0001\u001a\u0006\b\u0093\u0001\u0010\u0089\u0001R\u001f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R$\u0010\u0098\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0087\u0001\u001a\u0006\b\u0099\u0001\u0010\u0089\u0001R\u001f\u0010\u009b\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0097\u0001R$\u0010\u009c\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0087\u0001\u001a\u0006\b\u009d\u0001\u0010\u0089\u0001R$\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u0084\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0087\u0001\u001a\u0006\b \u0001\u0010\u0089\u0001R\u001e\u0010¡\u0001\u001a\u0004\u0018\u0001078\u0006¢\u0006\u0010\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010¥\u0001\u001a\u0002078\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010¢\u0001\u001a\u0006\b¦\u0001\u0010¤\u0001R)\u0010§\u0001\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b§\u0001\u0010¢\u0001\u001a\u0006\b¨\u0001\u0010¤\u0001\"\u0006\b©\u0001\u0010ª\u0001R\u001d\u0010¬\u0001\u001a\t\u0012\u0005\u0012\u00030«\u00010r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¬\u0001\u0010uR$\u0010®\u0001\u001a\n\u0012\u0005\u0012\u00030«\u00010\u00ad\u00018\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u0018\u0010³\u0001\u001a\u00030²\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001e\u0010¶\u0001\u001a\t\u0012\u0005\u0012\u00030µ\u00010/8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010\u0083\u0001R$\u0010·\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010\u008b\u00018\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010\u008e\u0001\u001a\u0006\b¸\u0001\u0010\u0090\u0001¨\u0006¹\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/e;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "peripheral", "Lpt/c;", "logger", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "handshakeRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lpt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;)V", "", "U", "()V", "W", "Landroid/bluetooth/BluetoothGattService;", "service", "S", "(Landroid/bluetooth/BluetoothGattService;)V", "o0", "O", "V", "Lju/a;", "", "payloadResult", "a0", "(Lju/a;)V", "Y", "(Lju/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "Lqt/b;", "gadget", "N", "(Lqt/b;)V", "envelope", "Lwt/g;", "buffer", "R", "([BLwt/g;)V", "", "disableGestures", "Q", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ResT", "Lpo0/d0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "p0", "(Lpo0/d0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "z", "", "version", "otaFileData", "d0", "(Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tokens", "Lqt/c;", "f0", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/h;", "colors", "k0", "(Lqt/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/e;", "F", "Lqt/d;", "peripheralAnimations", "X", "(Lqt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enabled", "i0", "j0", "h0", "l0", "disable", "g0", "Lqt/g;", "G", "Lrt/c;", "assetUpdateConfig", "n0", "(Lkotlinx/coroutines/p0;Lrt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b0", "A", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Lpt/c;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "controlResponseBuffer", "Lwt/g;", "alexaResponseBuffer", "otaResponseBuffer", "bulkResponseBuffer", "Ltt/a;", "streamTypeExtractor", "Ltt/a;", "Lwt/a;", "payloadAssembler", "Lwt/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/a;", "handshakeHandler", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/a;", "Lut/a;", "controlCommandParser", "Lut/a;", "Lvt/i;", "directiveParser", "Lvt/i;", "Loo0/g;", "Ljt/b;", "controlResponsesChannel", "Loo0/g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "alexaDirectiveResponsesChannel", "bulkResponseChannel", "Lmt/b;", "gestureTypeMapper", "Lmt/b;", "Lnt/b;", "interactiveEventMapper", "Lnt/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "gadgetFeed", "Lpo0/d0;", "Lpo0/h0;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "Lpo0/h0;", "I", "()Lpo0/h0;", "getHandshakeStage$annotations", "Lkotlinx/coroutines/flow/StateFlow;", "Lqt/a;", "operatingStatus", "Lkotlinx/coroutines/flow/StateFlow;", "J", "()Lkotlinx/coroutines/flow/StateFlow;", "Lbu/a;", "connectionState", "E", "Lpo0/c0;", "Lmt/c;", "_sharedGestureFlow", "Lpo0/c0;", "sharedGestureFlow", "K", "Lnt/a;", "_sharedInteractiveFlow", "sharedInteractiveFlow", "L", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondStatus", "D", PassesResourceConstants.AffiliationConstants.NAME, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "address", "B", "vid", "M", "m0", "(Ljava/lang/String;)V", "", "_firmwareOtaProgress", "Lpo0/i;", "firmwareOtaProgress", "Lpo0/i;", "H", "()Lpo0/i;", "Lst/a;", "deviceStatusMapper", "Lst/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/d;", "_assetOtaState", "assetOtaState", "C", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTPeripheral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n49#2:859\n51#2:863\n46#3:860\n51#3:862\n105#4:861\n1#5:864\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n*L\n189#1:859\n189#1:863\n189#1:860\n189#1:862\n189#1:861\n*E\n"})
public final class e {

    @NotNull
    private final d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> _assetOtaState;

    @NotNull
    private final oo0.g<Integer> _firmwareOtaProgress;

    @NotNull
    private final po0.c0<mt.c> _sharedGestureFlow;

    @NotNull
    private final po0.c0<HawkeyeInteractiveEvent> _sharedInteractiveFlow;

    @NotNull
    private final String address;

    @NotNull
    private final oo0.g<com.disney.wdpro.hawkeye.headless.agt.directive.i> alexaDirectiveResponsesChannel;

    @NotNull
    private final wt.g alexaResponseBuffer;

    @NotNull
    private final StateFlow<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> assetOtaState;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.ble.m> bondStatus;

    @NotNull
    private final wt.g bulkResponseBuffer;

    @NotNull
    private final oo0.g<byte[]> bulkResponseChannel;

    @NotNull
    private final h0<bu.a> connectionState;

    @NotNull
    private final ut.a controlCommandParser;

    @NotNull
    private final wt.g controlResponseBuffer;

    @NotNull
    private final oo0.g<jt.b> controlResponsesChannel;

    @NotNull
    private final st.a deviceStatusMapper;

    @Nullable
    private com.disney.wdpro.hawkeye.headless.agt.directive.g directiveExecutor;

    @NotNull
    private final vt.i directiveParser;

    @NotNull
    private final po0.i<Integer> firmwareOtaProgress;

    @NotNull
    private final d0<Gadget> gadgetFeed;

    @NotNull
    private final mt.b gestureTypeMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.a handshakeHandler;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.c handshakeRepository;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.agt.c> handshakeStage;

    @NotNull
    private final nt.b interactiveEventMapper;

    @NotNull
    private final pt.c logger;

    @Nullable
    private final String name;

    @NotNull
    private final StateFlow<qt.a> operatingStatus;

    @NotNull
    private final wt.g otaResponseBuffer;

    @NotNull
    private final wt.a payloadAssembler;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.h peripheral;

    @NotNull
    private final p0 scope;

    @NotNull
    private final h0<mt.c> sharedGestureFlow;

    @NotNull
    private final h0<HawkeyeInteractiveEvent> sharedInteractiveFlow;

    @NotNull
    private final tt.a streamTypeExtractor;
    public String vid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[wt.h.values().length];
            try {
                iArr[wt.h.CONTROL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[wt.h.ALEXA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "", "throwable", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {774}, m = "invokeSuspend", n = {"throwable"}, s = {"L$0"}, v = 1)
    static final class a0 extends SuspendLambda implements Function3<po0.j<? super com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        a0(Continuation<? super a0> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b> jVar, Throwable th, Continuation<? super Unit> continuation) {
            a0 a0Var = e.this.new a0(continuation);
            a0Var.L$0 = th;
            return a0Var.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e.this.logger.a(new pt.b.AssetEvent("An error in the ota was found " + th.getMessage()));
                d0 d0Var = e.this._assetOtaState;
                com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a aVar = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a(th));
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (d0Var.emit(aVar, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {797, 798}, m = "disconnect", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.A(this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b0 extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "hasActiveSubscribers", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$1", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {268}, m = "invokeSuspend", n = {"hasActiveSubscribers"}, s = {"Z$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            /* synthetic */ boolean Z$0;
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = eVar;
            }

            public final Object a(boolean z, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.Z$0 = ((Boolean) obj).booleanValue();
                return aVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z) {
                        this.Z$0 = z;
                        this.label = 1;
                        if (this.this$0.Q(!z, this) == coroutine_suspended) {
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lpo0/j;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<po0.j<? super Unit>, Continuation<? super Unit>, Object> {
            int label;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (z0.b(4000L, this) == coroutine_suspended) {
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

            public final Object invoke(po0.j<? super Unit> jVar, Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lpo0/j;", "", "", "it", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function3<po0.j<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(e eVar, Continuation<? super c> continuation) {
                super(3, continuation);
                this.this$0 = eVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(po0.j<? super Unit> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new c(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.logger.a(new pt.b.GestureEvent("Listening for gestures Flow completed"));
                return Unit.INSTANCE;
            }
        }

        b0(Continuation<? super b0> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b0 b0Var = e.this.new b0(continuation);
            b0Var.L$0 = obj;
            return b0Var;
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.hawkeye.headless.agt.c cVar = (com.disney.wdpro.hawkeye.headless.agt.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (cVar == com.disney.wdpro.hawkeye.headless.agt.c.READY) {
                po0.k.P(po0.k.T(po0.k.V(com.disney.wdpro.hawkeye.headless.agt.extensions.a.b(e.this._sharedGestureFlow, new a(e.this, null)), new b(null)), new c(e.this, null)), e.this.scope);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {718}, m = "getDeviceStatus", n = {"gadget", "directive"}, s = {"L$0", "L$1"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.G(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0}, l = {854}, m = "withNonNullValue", n = {"$this$withNonNullValue", "block", "it", "$i$a$-let-HawkeyeAGTPeripheral$withNonNullValue$2"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class c0<ResT> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        c0(Continuation<? super c0> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.p0(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lqt/b;", "it", "", "<anonymous>", "(Lqt/b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$initializeGadgetListening$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<Gadget, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super Unit> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = e.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            Gadget gadget = (Gadget) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d0 d0Var = e.this.gadgetFeed;
            if (gadget != null) {
                e eVar = e.this;
                eVar.logger.a(new pt.b.GadgetEvent("Gadget device retrieved: " + gadget));
                eVar.m0(gadget.getSerialNumber());
                eVar.N(gadget);
                eVar.handshakeRepository.b(new HawkeyeHandshakeInfo(eVar.peripheral.getDeviceAddress(), gadget.getEndpointId(), gadget.getMtu(), gadget.getMaxTransactionalSize(), gadget.getSerialNumber()));
            } else {
                gadget = null;
            }
            d0Var.setValue(gadget);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.e$e, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {290, 291}, m = "isPeripheralConnected", n = {}, s = {}, v = 1)
    static final class C0047e extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0047e(Continuation<? super C0047e> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.P(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {671}, m = "listenForGestures", n = {"gadget", "disableGestures"}, s = {"L$0", "Z$0"}, v = 1)
    static final class f extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.Q(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbu/a;", "it", "", "<anonymous>", "(Lbu/a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForDisconnection$1", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {227}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<bu.a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(bu.a aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = e.this.new g(continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            bu.a aVar = (bu.a) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (aVar instanceof bu.a.Disconnected) {
                    e eVar = e.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.label = 1;
                    if (eVar.c0(this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbu/k;", "characteristicChangePayload", "", "<anonymous>", "(Lbu/k;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$1", f = "HawkeyeAGTPeripheral.kt", i = {0, 1, 1}, l = {333, 343}, m = "invokeSuspend", n = {"characteristicChangePayload", "characteristicChangePayload", "payloadResult"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTPeripheral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral$observeForHandshake$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n1#2:859\n*E\n"})
    static final class h extends SuspendLambda implements Function2<OnCharacteristicChanged, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[wt.h.values().length];
                try {
                    iArr[wt.h.CONTROL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[wt.h.ALEXA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[wt.h.BULK.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(OnCharacteristicChanged onCharacteristicChanged, Continuation<? super Unit> continuation) {
            return create(onCharacteristicChanged, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = e.this.new h(continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
        
            if (r6.n(r2, r3, r5) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0124, code lost:
        
            if (r2.Y(r6, r5) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0126, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            String serialNumber;
            OnCharacteristicChanged onCharacteristicChanged = (OnCharacteristicChanged) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (!q0.i(e.this.scope)) {
                    return Unit.INSTANCE;
                }
                if (e.this.handshakeHandler.k().getValue() == null) {
                    e eVar = e.this;
                    try {
                        Result.Companion companion = Result.Companion;
                        eVar.R((byte[]) onCharacteristicChanged.getValue().clone(), eVar.controlResponseBuffer);
                        Result.constructor-impl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    com.disney.wdpro.hawkeye.headless.agt.handshake.a aVar = e.this.handshakeHandler;
                    byte[] value = onCharacteristicChanged.getValue();
                    wt.g gVar = e.this.controlResponseBuffer;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(onCharacteristicChanged);
                    this.label = 1;
                } else {
                    Gadget gadget = (Gadget) e.this.gadgetFeed.getValue();
                    if (gadget != null && (serialNumber = gadget.getSerialNumber()) != null) {
                        e.this.m0(serialNumber);
                    }
                    wt.h hVarA = e.this.streamTypeExtractor.a(onCharacteristicChanged.getValue());
                    int i2 = hVarA == null ? -1 : a.$EnumSwitchMapping$0[hVarA.ordinal()];
                    if (i2 == 1) {
                        e.this.a0(e.this.payloadAssembler.a(e.this.controlResponseBuffer, onCharacteristicChanged.getValue()));
                    } else if (i2 == 2) {
                        ju.a<byte[]> aVarA = e.this.payloadAssembler.a(e.this.alexaResponseBuffer, onCharacteristicChanged.getValue());
                        e eVar2 = e.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(onCharacteristicChanged);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(aVarA);
                        this.label = 2;
                    } else if (i2 != 3) {
                        e.this.logger.a(new pt.b.UnknownFailureEvent(null, "AGTPeripheral received unexpected response type"));
                    } else {
                        ju.a<byte[]> aVarA2 = e.this.payloadAssembler.a(e.this.bulkResponseBuffer, onCharacteristicChanged.getValue());
                        jt.a.a(e.this.logger, "Received a bulk stream type");
                        e.this.Z(aVarA2);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lbu/k;", "", "cause", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {360}, m = "invokeSuspend", n = {"cause"}, s = {"L$0"}, v = 1)
    static final class i extends SuspendLambda implements Function3<po0.j<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        i(Continuation<? super i> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super OnCharacteristicChanged> jVar, Throwable th, Continuation<? super Unit> continuation) {
            i iVar = e.this.new i(continuation);
            iVar.L$0 = th;
            return iVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e.this.logger.a(new pt.b.HandshakeEvent("Handshake Flow Crashed. " + th.getMessage()));
                th.printStackTrace();
                e eVar = e.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                this.label = 1;
                if (eVar.b0(this) == coroutine_suspended) {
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lbu/k;", "", "it", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function3<po0.j<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super OnCharacteristicChanged> jVar, Throwable th, Continuation<? super Unit> continuation) {
            return e.this.new j(continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e eVar = e.this;
                this.label = 1;
                if (eVar.c0(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            e.this.logger.a(new pt.b.HandshakeEvent("Handshake Flow Finished"));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "", "Landroid/bluetooth/BluetoothGattService;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$onServicesDiscovered$1", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {244}, m = "invokeSuspend", n = {"it", "$this$forEach$iv", "element$iv", "service", "$this$forEach$iv", "element$iv", "characteristic", "descriptor", "$i$f$forEach", "$i$a$-forEach-HawkeyeAGTPeripheral$onServicesDiscovered$1$1", "$i$f$forEach", "$i$a$-forEach-HawkeyeAGTPeripheral$onServicesDiscovered$1$1$1"}, s = {"L$0", "L$1", "L$4", "L$5", "L$6", "L$8", "L$9", "L$10", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeAGTPeripheral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral$onServicesDiscovered$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,858:1\n1869#2:859\n1869#2,2:860\n1870#2:862\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral$onServicesDiscovered$1\n*L\n235#1:859\n238#1:860,2\n235#1:862\n*E\n"})
    static final class k extends SuspendLambda implements Function2<List<? extends BluetoothGattService>, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        /* synthetic */ Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            k kVar = e.this.new k(continuation);
            kVar.L$0 = obj;
            return kVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0061  */
        /* JADX WARN: Code duplicated, block: B:14:0x0087  */
        /* JADX WARN: Code duplicated, block: B:16:0x0096  */
        /* JADX WARN: Code duplicated, block: B:18:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:20:0x0109 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x010a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0135  */
        /* JADX WARN: Code duplicated, block: B:27:0x013f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0061 -> B:12:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x010a -> B:22:0x0113). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0138 -> B:26:0x013a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 329
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.hawkeye.headless.agt.e.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(List<? extends BluetoothGattService> list, Continuation<? super Unit> continuation) {
            return create(list, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {394, 403}, m = "processAlexaDirective", n = {"payloadResult", "it", "result", "data", "gesture", "$i$a$-let-HawkeyeAGTPeripheral$processAlexaDirective$2", "$i$a$-let-HawkeyeAGTPeripheral$processAlexaDirective$2$1", "payloadResult", "it", "result", "data", "event", "$i$a$-let-HawkeyeAGTPeripheral$processAlexaDirective$2", "$i$a$-let-HawkeyeAGTPeripheral$processAlexaDirective$2$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    static final class l extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.Y(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {789}, m = "recycle", n = {}, s = {}, v = 1)
    static final class m extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.b0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {802, 803}, m = "resetHandshakeHandlerStage", n = {}, s = {}, v = 1)
    static final class n extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.c0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class o extends AdaptedFunctionReference implements Function2<Integer, Continuation<? super Unit>, Object>, SuspendFunction {
        o(Object obj) {
            super(2, obj, oo0.g.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 12);
        }

        public final Object a(int i, Continuation<? super Unit> continuation) {
            return e.e0((oo0.g) ((AdaptedFunctionReference) this).receiver, i, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Continuation) obj2);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "", "", "e", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function3<po0.j<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        p(Continuation<? super p> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(po0.j<? super Integer> jVar, Throwable th, Continuation<? super Unit> continuation) {
            p pVar = e.this.new p(continuation);
            pVar.L$0 = th;
            return pVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            pt.c cVar = e.this.logger;
            String localizedMessage = th.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "";
            }
            cVar.a(new pt.b.OTAEvent(localizedMessage));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$4", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c $operationHandler;
        final /* synthetic */ byte[] $otaFileData;
        final /* synthetic */ String $version;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c cVar, String str, byte[] bArr, Continuation<? super q> continuation) {
            super(2, continuation);
            this.$operationHandler = cVar;
            this.$version = str;
            this.$otaFileData = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new q(this.$operationHandler, this.$version, this.$otaFileData, continuation);
        }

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
            com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c cVar = this.$operationHandler;
            String str = this.$version;
            byte[] bArr = this.$otaFileData;
            this.label = 1;
            Object objN = cVar.n(str, bArr, this);
            return objN == coroutine_suspended ? coroutine_suspended : objN;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {512}, m = "setBleTokens", n = {"tokens", "gadget"}, s = {"L$0", "L$1"}, v = 1)
    static final class r extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.f0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lqt/b;", "it", "Lju/a;", "", "<anonymous>", "(Lqt/b;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setDisableLeds$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {709}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class s extends SuspendLambda implements Function2<Gadget, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $disable;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(boolean z, e eVar, Continuation<? super s> continuation) {
            super(2, continuation);
            this.$disable = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super ju.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            s sVar = new s(this.$disable, this.this$0, continuation);
            sVar.L$0 = obj;
            return sVar;
        }

        public final Object invokeSuspend(Object obj) {
            Gadget gadget = (Gadget) this.L$0;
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
            com.disney.wdpro.hawkeye.headless.agt.directive.operation.e eVar = new com.disney.wdpro.hawkeye.headless.agt.directive.operation.e(g1.c());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$disable);
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.this$0.directiveExecutor;
            this.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
            this.label = 1;
            Object objB = eVar.b(boolBoxBoolean, gadget, gVar, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lqt/b;", "it", "Lju/a;", "", "<anonymous>", "(Lqt/b;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setGestureAccessibility$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {693}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class t extends SuspendLambda implements Function2<Gadget, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(boolean z, e eVar, Continuation<? super t> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super ju.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            t tVar = new t(this.$enabled, this.this$0, continuation);
            tVar.L$0 = obj;
            return tVar;
        }

        public final Object invokeSuspend(Object obj) {
            Gadget gadget = (Gadget) this.L$0;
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
            com.disney.wdpro.hawkeye.headless.agt.directive.operation.f fVar = new com.disney.wdpro.hawkeye.headless.agt.directive.operation.f(g1.c());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$enabled);
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.this$0.directiveExecutor;
            this.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
            this.label = 1;
            Object objB = fVar.b(boolBoxBoolean, gadget, gVar, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {628}, m = "setHapticFeedbackStatus", n = {"gadget", "enabled"}, s = {"L$0", "Z$0"}, v = 1)
    static final class u extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        u(Continuation<? super u> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.i0(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {658}, m = "setInParkExperiencesStatus", n = {"gadget", "enabled"}, s = {"L$0", "Z$0"}, v = 1)
    static final class v extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        v(Continuation<? super v> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.j0(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lqt/b;", "it", "Lju/a;", "", "<anonymous>", "(Lqt/b;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setReduceBrightness$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {701}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class w extends SuspendLambda implements Function2<Gadget, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(boolean z, e eVar, Continuation<? super w> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super ju.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            w wVar = new w(this.$enabled, this.this$0, continuation);
            wVar.L$0 = obj;
            return wVar;
        }

        public final Object invokeSuspend(Object obj) {
            Gadget gadget = (Gadget) this.L$0;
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
            com.disney.wdpro.hawkeye.headless.agt.directive.operation.h hVar = new com.disney.wdpro.hawkeye.headless.agt.directive.operation.h(g1.c());
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.$enabled);
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.this$0.directiveExecutor;
            this.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
            this.label = 1;
            Object objB = hVar.b(boolBoxBoolean, gadget, gVar, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class x implements po0.i<qt.a> {
        final /* synthetic */ po0.i $this_unsafeTransform$inlined;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n*L\n1#1,49:1\n50#2:50\n190#3,4:51\n*E\n"})
        public static final class a<T> implements po0.j {
            final /* synthetic */ po0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.e$x$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1$2", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0048a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0048a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(po0.j jVar) {
                this.$this_unsafeFlow = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0048a c0048a;
                if (continuation instanceof C0048a) {
                    c0048a = (C0048a) continuation;
                    int i = c0048a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0048a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0048a = new C0048a(continuation);
                    }
                } else {
                    c0048a = new C0048a(continuation);
                }
                Object obj2 = c0048a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0048a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    po0.j jVar = this.$this_unsafeFlow;
                    qt.a aVar = ((Gadget) obj) == null ? qt.a.NOT_READY : qt.a.READY_FOR_OPERATION;
                    c0048a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0048a.L$1 = SpillingKt.nullOutSpilledVariable(c0048a);
                    c0048a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0048a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0048a.I$0 = 0;
                    c0048a.label = 1;
                    if (jVar.emit(aVar, c0048a) == coroutine_suspended) {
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

        public x(po0.i iVar) {
            this.$this_unsafeTransform$inlined = iVar;
        }

        public Object collect(po0.j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {748, 777}, m = "startAssetUpdate", n = {"scope", "assetUpdateConfig", "endpointId", "scope", "assetUpdateConfig", "endpointId", "getVersionResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class y extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        y(Continuation<? super y> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.n0(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$1", f = "HawkeyeAGTPeripheral.kt", i = {0, 1}, l = {766, 767}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$0", "L$0"}, v = 1)
    static final class z extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        z(Continuation<? super z> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            z zVar = e.this.new z(continuation);
            zVar.L$0 = obj;
            return zVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        
            if (r6.emit(r2, r5) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        
            if (r6.emit(r2, r5) == r1) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b bVar = (com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (bVar instanceof com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b.Done) {
                    d0 d0Var = e.this._assetOtaState;
                    com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.Finished finished = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.Finished(((com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b.Done) bVar).getNewVersion());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
                    this.label = 1;
                } else if (bVar instanceof com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b.Transmitting) {
                    d0 d0Var2 = e.this._assetOtaState;
                    com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.InProgress inProgress = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.InProgress(((com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b.Transmitting) bVar).getProgress());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
                    this.label = 2;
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

    public e(@NotNull com.disney.wdpro.hawkeye.headless.ble.h hVar, @NotNull pt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.agt.handshake.c cVar2) {
        Intrinsics.checkNotNullParameter(hVar, "peripheral");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(cVar2, "handshakeRepository");
        this.peripheral = hVar;
        this.logger = cVar;
        this.scope = p0Var;
        this.handshakeRepository = cVar2;
        this.controlResponseBuffer = new wt.g(wt.h.CONTROL);
        this.alexaResponseBuffer = new wt.g(wt.h.ALEXA);
        this.otaResponseBuffer = new wt.g(wt.h.OTA);
        this.bulkResponseBuffer = new wt.g(wt.h.BULK);
        tt.a aVar = new tt.a();
        this.streamTypeExtractor = aVar;
        wt.a aVar2 = new wt.a(aVar);
        this.payloadAssembler = aVar2;
        com.disney.wdpro.hawkeye.headless.agt.handshake.a aVar3 = new com.disney.wdpro.hawkeye.headless.agt.handshake.a(cVar, p0Var, hVar, aVar2, cVar2);
        this.handshakeHandler = aVar3;
        this.controlCommandParser = new ut.a();
        this.directiveParser = new vt.i();
        this.controlResponsesChannel = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.alexaDirectiveResponsesChannel = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.bulkResponseChannel = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this.gestureTypeMapper = new mt.b();
        this.interactiveEventMapper = new nt.b();
        d0<Gadget> d0VarA = s0.a((Object) null);
        this.gadgetFeed = d0VarA;
        this.handshakeStage = aVar3.l();
        this.operatingStatus = po0.k.e0(new x(d0VarA), p0Var, n0.a.c(), qt.a.NOT_READY);
        this.connectionState = hVar.getState();
        po0.c0<mt.c> c0VarB = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this._sharedGestureFlow = c0VarB;
        this.sharedGestureFlow = po0.k.b(c0VarB);
        po0.c0<HawkeyeInteractiveEvent> c0VarB2 = j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        this._sharedInteractiveFlow = c0VarB2;
        this.sharedInteractiveFlow = po0.k.b(c0VarB2);
        this.bondStatus = hVar.i();
        this.name = hVar.getDeviceName();
        this.address = hVar.getDeviceAddress();
        W();
        O();
        V();
        U();
        o0();
        oo0.g<Integer> gVarB = oo0.j.b(-1, (oo0.a) null, (Function1) null, 6, (Object) null);
        this._firmwareOtaProgress = gVarB;
        this.firmwareOtaProgress = po0.k.X(gVarB);
        this.deviceStatusMapper = new st.a();
        d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0VarA2 = s0.a(com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.C0058d.INSTANCE);
        this._assetOtaState = d0VarA2;
        this.assetOtaState = d0VarA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(Gadget gadget) {
        this.directiveExecutor = new com.disney.wdpro.hawkeye.headless.agt.directive.h(new com.disney.wdpro.hawkeye.headless.agt.directive.h.DirectiveExecutorConfig(this.peripheral, 3000L, this.alexaResponseBuffer, this.alexaDirectiveResponsesChannel, new wt.b(new wt.b.PackagerConfig(gadget.getMaxTransactionalSize(), gadget.getMtu()))), this.logger);
    }

    private final void O() {
        po0.k.P(po0.k.O(po0.k.U(this.handshakeHandler.k(), new d(null)), g1.b()), this.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(boolean z2, Continuation<? super ju.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
        f fVar;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.label = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object objA = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Gadget gadget = (Gadget) this.gadgetFeed.getValue();
            if (gadget == null) {
                return new ju.a.Failure(new ot.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.ListenForGestures listenForGestures = new com.disney.wdpro.hawkeye.headless.agt.directive.f.ListenForGestures(gadget, z2);
                fVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                fVar.Z$0 = z2;
                fVar.label = 1;
                objA = gVar.a(listenForGestures, null, fVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        ju.a aVar = (ju.a) objA;
        if (aVar != null) {
            if (aVar instanceof ju.a.Success) {
                this.logger.a(new pt.b.DirectiveEvent("GestureListenDirective completed success " + ((ju.a.Success) aVar).a(), null, 2, null));
                return new ju.a.Success(Boxing.boxBoolean(true));
            }
            if (!(aVar instanceof ju.a.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.logger.a(new pt.b.DirectiveEvent("GestureListenDirective completed with failure " + ((ju.a.Failure) aVar).getException().getMessage(), null, 2, null));
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(byte[] envelope, wt.g buffer) {
        Accessories.ControlEnvelope from;
        Accessories.Command command;
        EnvelopeOuterClass.Envelope from2;
        HeaderOuterClass.Header header;
        ju.a<byte[]> aVarA = this.payloadAssembler.a(buffer, envelope);
        wt.h hVarA = this.streamTypeExtractor.a(envelope);
        int i2 = hVarA == null ? -1 : a.$EnumSwitchMapping$0[hVarA.ordinal()];
        String strName = null;
        if (i2 == 1) {
            byte[] bArr = (byte[]) ju.b.a(aVarA);
            if (bArr != null && (from = Accessories.ControlEnvelope.parseFrom(bArr)) != null && (command = from.getCommand()) != null) {
                strName = command.name();
            }
            this.logger.a(new pt.b.ControlCommandEvent("Received control command with Name: " + strName));
            return;
        }
        if (i2 != 2) {
            this.logger.a(new pt.b.DirectiveEvent((hVarA != null ? hVarA.name() : null) + "Event", null, 2, null));
            return;
        }
        byte[] bArr2 = (byte[]) ju.b.a(aVarA);
        String name = (bArr2 == null || (from2 = EnvelopeOuterClass.Envelope.parseFrom(bArr2)) == null || (header = from2.getHeader()) == null) ? null : header.getName();
        this.logger.a(new pt.b.DirectiveEvent("Alexa " + name + " received", null, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S(BluetoothGattService service) {
        List<BluetoothGattCharacteristic> characteristics = service.getCharacteristics();
        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
        String strJoinToString$default = CollectionsKt.joinToString$default(characteristics, "\n|--", "|--", (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.hawkeye.headless.agt.d
            public final Object invoke(Object obj) {
                return e.T((BluetoothGattCharacteristic) obj);
            }
        }, 28, (Object) null);
        this.logger.a(new pt.b.CharacteristicSubscription("\nService " + service.getUuid() + "\nCharacteristics:\n" + strJoinToString$default));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence T(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        String string = bluetoothGattCharacteristic.getUuid().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void U() {
        po0.k.P(po0.k.U(this.connectionState, new g(null)), q0.j(this.scope, g1.a()));
    }

    private final void V() {
        po0.k.P(po0.k.T(po0.k.h(po0.k.O(po0.k.U(this.peripheral.j(), new h(null)), g1.b()), new i(null)), new j(null)), this.scope);
    }

    private final void W() {
        po0.k.P(po0.k.U(this.peripheral.d(), new k(null)), this.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ec, code lost:
    
        if (r12.emit(r7, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0169, code lost:
    
        if (r12.emit(r3, r0) == r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x016b, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object Y(ju.a<byte[]> aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        l lVar;
        if (continuation instanceof l) {
            lVar = (l) continuation;
            int i2 = lVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lVar.label = i2 - Integer.MIN_VALUE;
            } else {
                lVar = new l(continuation);
            }
        } else {
            lVar = new l(continuation);
        }
        Object obj = lVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            byte[] bArr = (byte[]) ju.b.a(aVar);
            if (bArr != null) {
                ju.a<com.disney.wdpro.hawkeye.headless.agt.directive.i> aVarJ = this.directiveParser.j(bArr);
                if (aVarJ instanceof ju.a.Failure) {
                    this.logger.a(new pt.b.UnknownFailureEvent(null, ((ju.a.Failure) aVarJ).getException().toString(), 1, null));
                } else {
                    if (!(aVarJ instanceof ju.a.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ju.a.Success success = (ju.a.Success) aVarJ;
                    this.logger.a(new pt.b.DirectiveEvent("Directive Parsed: " + Reflection.getOrCreateKotlinClass(success.a().getClass()).getSimpleName(), null, 2, null));
                    com.disney.wdpro.hawkeye.headless.agt.directive.i iVar = (com.disney.wdpro.hawkeye.headless.agt.directive.i) success.a();
                    if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureDetected) {
                        mt.c cVarA = this.gestureTypeMapper.a((com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureDetected) iVar);
                        if (cVarA != null) {
                            po0.c0<mt.c> c0Var = this._sharedGestureFlow;
                            lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                            lVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                            lVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarJ);
                            lVar.L$3 = SpillingKt.nullOutSpilledVariable(iVar);
                            lVar.L$4 = SpillingKt.nullOutSpilledVariable(cVarA);
                            lVar.I$0 = 0;
                            lVar.I$1 = 0;
                            lVar.label = 1;
                        } else {
                            this.logger.a(new pt.b.DirectiveEvent(Reflection.getOrCreateKotlinClass(wt.h.ALEXA.getClass()).getSimpleName() + "EventGesture mapping returned null", null, 2, null));
                        }
                    } else if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.AppId) {
                        wt.g.INSTANCE.b(((com.disney.wdpro.hawkeye.headless.agt.directive.i.AppId) iVar).getAppIDEventPayload().getAppId());
                    } else if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.m) {
                        HawkeyeInteractiveEvent hawkeyeInteractiveEventA = this.interactiveEventMapper.a((com.disney.wdpro.hawkeye.headless.agt.directive.i.m) iVar);
                        if (hawkeyeInteractiveEventA != null) {
                            po0.c0<HawkeyeInteractiveEvent> c0Var2 = this._sharedInteractiveFlow;
                            lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                            lVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                            lVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarJ);
                            lVar.L$3 = SpillingKt.nullOutSpilledVariable(iVar);
                            lVar.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeInteractiveEventA);
                            lVar.I$0 = 0;
                            lVar.I$1 = 0;
                            lVar.label = 2;
                        } else {
                            this.logger.a(new pt.b.DirectiveEvent(Reflection.getOrCreateKotlinClass(wt.h.ALEXA.getClass()).getSimpleName() + "EventInteractive mapping returned null", null, 2, null));
                        }
                    } else {
                        oo0.k.b(this.alexaDirectiveResponsesChannel.e(success.a()));
                    }
                }
            } else {
                this.logger.a(new pt.b.DirectiveEvent("Alexa Directive payload couldn't be extracted", null, 2, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(ju.a<byte[]> payloadResult) {
        byte[] bArr = (byte[]) ju.b.a(payloadResult);
        if (bArr != null) {
            oo0.k.b(this.bulkResponseChannel.e(bArr));
        } else {
            this.logger.a(pt.b.C0107b.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a0(ju.a<byte[]> payloadResult) throws NoWhenBranchMatchedException {
        byte[] bArr = (byte[]) ju.b.a(payloadResult);
        if (bArr == null) {
            this.logger.a(new pt.b.ControlCommandEvent(Reflection.getOrCreateKotlinClass(wt.h.CONTROL.getClass()).getSimpleName() + " Control payload couldn't be extracted"));
            return;
        }
        ju.a<jt.b> aVarA = this.controlCommandParser.a(bArr);
        if (aVarA instanceof ju.a.Failure) {
            pt.c cVar = this.logger;
            ju.a.Failure failure = (ju.a.Failure) aVarA;
            String simpleName = Reflection.getOrCreateKotlinClass(failure.getException().getClass()).getSimpleName();
            String message = failure.getException().getMessage();
            if (message == null) {
                message = "";
            }
            cVar.a(new pt.b.ControlCommandEvent(simpleName + ": " + message));
            return;
        }
        if (!(aVarA instanceof ju.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        ju.a.Success success = (ju.a.Success) aVarA;
        this.logger.a(new pt.b.ControlCommandEvent(Reflection.getOrCreateKotlinClass(wt.h.CONTROL.getClass()).getSimpleName() + "Control Command Parsed: " + Reflection.getOrCreateKotlinClass(success.a().getClass()).getSimpleName()));
        oo0.k.b(this.controlResponsesChannel.e(success.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r5.o(r6, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c0(Continuation<? super Unit> continuation) {
        n nVar;
        if (continuation instanceof n) {
            nVar = (n) continuation;
            int i2 = nVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nVar.label = i2 - Integer.MIN_VALUE;
            } else {
                nVar = new n(continuation);
            }
        } else {
            nVar = new n(continuation);
        }
        Object obj = nVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            d0<Gadget> d0Var = this.gadgetFeed;
            nVar.label = 1;
            if (d0Var.emit((Object) null, nVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        com.disney.wdpro.hawkeye.headless.agt.handshake.a aVar = this.handshakeHandler;
        com.disney.wdpro.hawkeye.headless.agt.c cVar = com.disney.wdpro.hawkeye.headless.agt.c.EXPECTING_PV_PACKET;
        nVar.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object e0(oo0.g gVar, int i2, Continuation continuation) {
        gVar.e(Boxing.boxInt(i2));
        return Unit.INSTANCE;
    }

    private final void o0() {
        po0.k.P(po0.k.U(this.handshakeStage, new b0(null)), this.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <ResT> Object p0(d0<Gadget> d0Var, Function2<? super Gadget, ? super Continuation<? super ju.a<? extends ResT>>, ? extends Object> function2, Continuation<? super ju.a<? extends ResT>> continuation) {
        c0 c0Var;
        if (continuation instanceof c0) {
            c0Var = (c0) continuation;
            int i2 = c0Var.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0Var.label = i2 - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(continuation);
            }
        } else {
            c0Var = new c0(continuation);
        }
        Object objInvoke = c0Var.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0Var.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Gadget gadget = (Gadget) d0Var.getValue();
            if (gadget != null) {
                c0Var.L$0 = SpillingKt.nullOutSpilledVariable(d0Var);
                c0Var.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                c0Var.L$2 = SpillingKt.nullOutSpilledVariable(gadget);
                c0Var.I$0 = 0;
                c0Var.label = 1;
                objInvoke = function2.invoke(gadget, c0Var);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        ju.a aVar = (ju.a) objInvoke;
        if (aVar != null) {
            return aVar;
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        if (r5.m(r0) == r1) goto L21;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(@NotNull Continuation<? super Unit> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i2 = bVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bVar.label = i2 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            bVar.label = 1;
            if (c0(bVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
        bVar.label = 2;
    }

    @NotNull
    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final StateFlow<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> C() {
        return this.assetOtaState;
    }

    @NotNull
    public final h0<com.disney.wdpro.hawkeye.headless.ble.m> D() {
        return this.bondStatus;
    }

    @NotNull
    public final h0<bu.a> E() {
        return this.connectionState;
    }

    @Nullable
    public final Object F(@NotNull Continuation<? super ju.a<HawkeyePeripheralBatteryStatus>> continuation) {
        return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.b(g1.c()).b(Unit.INSTANCE, (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object G(@NotNull Continuation<? super ju.a<HawkeyePeripheralDeviceStatus>> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        Gadget gadget;
        com.disney.wdpro.hawkeye.headless.agt.directive.f.GetDeviceStatus getDeviceStatus;
        Messages.DeviceStatusEventPayload getDeviceStatusPayload;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.label = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Gadget gadget2 = (Gadget) this.gadgetFeed.getValue();
            if (gadget2 == null) {
                return new ju.a.Failure(new ot.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.f.GetDeviceStatus getDeviceStatus2 = new com.disney.wdpro.hawkeye.headless.agt.directive.f.GetDeviceStatus(gadget2);
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus.class);
                cVar.L$0 = gadget2;
                cVar.L$1 = getDeviceStatus2;
                cVar.label = 1;
                Object objA = gVar.a(getDeviceStatus2, orCreateKotlinClass, cVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                gadget = gadget2;
                obj = objA;
                getDeviceStatus = getDeviceStatus2;
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        getDeviceStatus = (com.disney.wdpro.hawkeye.headless.agt.directive.f.GetDeviceStatus) cVar.L$1;
        gadget = (Gadget) cVar.L$0;
        ResultKt.throwOnFailure(obj);
        ju.a aVar = (ju.a) obj;
        if (aVar != null) {
            if (aVar instanceof ju.a.Failure) {
                this.logger.a(new pt.b.UnknownFailureEvent(getDeviceStatus.getDescriptor().getDirectiveName(), ((ju.a.Failure) aVar).getException().toString()));
                return new ju.a.Success(this.deviceStatusMapper.a(gadget, null));
            }
            if (!(aVar instanceof ju.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus deviceStatus = (com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus) ((ju.a.Success) aVar).a();
            return (deviceStatus == null || (getDeviceStatusPayload = deviceStatus.getGetDeviceStatusPayload()) == null) ? new ju.a.Failure(new ot.a(null, 1, null)) : new ju.a.Success(this.deviceStatusMapper.a(gadget, getDeviceStatusPayload));
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    @NotNull
    public final po0.i<Integer> H() {
        return this.firmwareOtaProgress;
    }

    @NotNull
    public final h0<com.disney.wdpro.hawkeye.headless.agt.c> I() {
        return this.handshakeStage;
    }

    @NotNull
    public final StateFlow<qt.a> J() {
        return this.operatingStatus;
    }

    @NotNull
    public final h0<mt.c> K() {
        return this.sharedGestureFlow;
    }

    @NotNull
    public final h0<HawkeyeInteractiveEvent> L() {
        return this.sharedInteractiveFlow;
    }

    @NotNull
    public final String M() {
        String str = this.vid;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vid");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object P(@NotNull Continuation<? super Boolean> continuation) {
        C0047e c0047e;
        if (continuation instanceof C0047e) {
            c0047e = (C0047e) continuation;
            int i2 = c0047e.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0047e.label = i2 - Integer.MIN_VALUE;
            } else {
                c0047e = new C0047e(continuation);
            }
        } else {
            c0047e = new C0047e(continuation);
        }
        Object objF = c0047e.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0047e.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
            c0047e.label = 1;
            objF = hVar.f(c0047e);
            if (objF != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objF);
            return objF;
        }
        ResultKt.throwOnFailure(objF);
        if (!((Boolean) objF).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        com.disney.wdpro.hawkeye.headless.ble.h hVar2 = this.peripheral;
        c0047e.label = 2;
        Object objG = hVar2.g(c0047e);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object X(@NotNull qt.d dVar, @NotNull Continuation<? super ju.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar;
        if (dVar instanceof qt.d.CustomLed) {
            return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.d(g1.c()).b(((qt.d.CustomLed) dVar).getAnimationBytes(), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        if (dVar instanceof qt.d.HapticOnly) {
            com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar2 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) ju.b.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE.a(((qt.d.HapticOnly) dVar).getAnimationId()));
            return bVar2 == null ? new ju.a.Failure(new ot.a(null, 1, null)) : new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.HAPTICS, bVar2, 0, 0, 0, 0, 60, null)), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        if (!(dVar instanceof qt.d.LedAndHaptic)) {
            if (!(dVar instanceof qt.d.LedOnly)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar3 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) ju.b.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE.a(((qt.d.LedOnly) dVar).getAnimationId()));
            return bVar3 == null ? new ju.a.Failure(new ot.a(null, 1, null)) : new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.LED, bVar3, 0, 0, 0, 0, 60, null)), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.Companion companion = com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE;
        qt.d.LedAndHaptic ledAndHaptic = (qt.d.LedAndHaptic) dVar;
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar4 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) ju.b.a(companion.a(ledAndHaptic.getLedAnimationId()));
        if (bVar4 != null && (bVar = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) ju.b.a(companion.a(ledAndHaptic.getHapticAnimationId()))) != null) {
            int i2 = 0;
            return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a[]{new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.LED, bVar4, 0, 0, 0, i2, 60, null), new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.HAPTICS, bVar, i2, 0, 0, 0, 60, null)}), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b0(@NotNull Continuation<? super Unit> continuation) {
        m mVar;
        if (continuation instanceof m) {
            mVar = (m) continuation;
            int i2 = mVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mVar.label = i2 - Integer.MIN_VALUE;
            } else {
                mVar = new m(continuation);
            }
        } else {
            mVar = new m(continuation);
        }
        Object obj = mVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            this.logger.a(new pt.b.GadgetEvent("Disconnecting from name=" + this.peripheral.getDeviceName()));
            mVar.label = 1;
            if (c0(mVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.peripheral.c();
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object d0(@NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        Gadget gadget = (Gadget) this.gadgetFeed.getValue();
        if (gadget == null) {
            return new ju.a.Failure(new ot.b());
        }
        this.logger.a(new pt.b.OTAEvent("Starting OTA - appId: " + wt.g.INSTANCE.a()));
        com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c cVar = new com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c(this.peripheral, new wt.b(new wt.b.PackagerConfig(gadget.getMaxTransactionalSize(), gadget.getMtu())), this.controlResponseBuffer, this.otaResponseBuffer, this.controlResponsesChannel, gadget.getMaxTransactionalSize(), gadget.getMtu());
        po0.k.P(po0.k.O(po0.k.h(po0.k.U(po0.k.X(cVar.o()), new o(this._firmwareOtaProgress)), new p(null)), g1.c()), p0Var);
        return kotlinx.coroutines.i.g(g1.b(), new q(cVar, str, bArr, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object f0(@NotNull List<String> list, @NotNull Continuation<? super ju.a<HawkeyeAckStatus>> continuation) throws NoWhenBranchMatchedException {
        r rVar;
        if (continuation instanceof r) {
            rVar = (r) continuation;
            int i2 = rVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rVar.label = i2 - Integer.MIN_VALUE;
            } else {
                rVar = new r(continuation);
            }
        } else {
            rVar = new r(continuation);
        }
        Object objA = rVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = rVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Gadget gadget = (Gadget) this.gadgetFeed.getValue();
            if (gadget == null) {
                return new ju.a.Failure(new ot.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetBLETokens setBLETokens = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetBLETokens(gadget, list);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(com.disney.wdpro.hawkeye.headless.agt.directive.i.SetBleTokenAck.class);
                rVar.L$0 = SpillingKt.nullOutSpilledVariable(list);
                rVar.L$1 = SpillingKt.nullOutSpilledVariable(gadget);
                rVar.label = 1;
                objA = gVar.a(setBLETokens, orCreateKotlinClass, rVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        ju.a aVar = (ju.a) objA;
        if (aVar != null) {
            if (aVar instanceof ju.a.Failure) {
                return aVar;
            }
            if (!(aVar instanceof ju.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.i.SetBleTokenAck setBleTokenAck = (com.disney.wdpro.hawkeye.headless.agt.directive.i.SetBleTokenAck) ((ju.a.Success) aVar).a();
            return setBleTokenAck != null ? new ju.a.Success(new HawkeyeAckStatus(setBleTokenAck.getSuccess())) : new ju.a.Failure(new ot.a(null, 1, null));
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    @Nullable
    public final Object g0(boolean z2, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return p0(this.gadgetFeed, new s(z2, this, null), continuation);
    }

    @Nullable
    public final Object h0(boolean z2, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return p0(this.gadgetFeed, new t(z2, this, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object i0(boolean z2, @NotNull Continuation<? super ju.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        u uVar;
        if (continuation instanceof u) {
            uVar = (u) continuation;
            int i2 = uVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uVar.label = i2 - Integer.MIN_VALUE;
            } else {
                uVar = new u(continuation);
            }
        } else {
            uVar = new u(continuation);
        }
        Object objA = uVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = uVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Gadget gadget = (Gadget) this.gadgetFeed.getValue();
            if (gadget == null) {
                return new ju.a.Failure(new ot.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetHapticsStatus setHapticsStatus = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetHapticsStatus(gadget, z2);
                uVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                uVar.Z$0 = z2;
                uVar.label = 1;
                objA = gVar.a(setHapticsStatus, null, uVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        ju.a aVar = (ju.a) objA;
        if (aVar != null) {
            if (aVar instanceof ju.a.Failure) {
                return aVar;
            }
            if (aVar instanceof ju.a.Success) {
                return new ju.a.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object j0(boolean z2, @NotNull Continuation<? super ju.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        v vVar;
        if (continuation instanceof v) {
            vVar = (v) continuation;
            int i2 = vVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vVar.label = i2 - Integer.MIN_VALUE;
            } else {
                vVar = new v(continuation);
            }
        } else {
            vVar = new v(continuation);
        }
        Object objA = vVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = vVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Gadget gadget = (Gadget) this.gadgetFeed.getValue();
            if (gadget == null) {
                return new ju.a.Failure(new ot.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences setInParkExperiences = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences(gadget, z2);
                vVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                vVar.Z$0 = z2;
                vVar.label = 1;
                objA = gVar.a(setInParkExperiences, null, vVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new ju.a.Failure(new ot.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        ju.a aVar = (ju.a) objA;
        if (aVar != null) {
            if (aVar instanceof ju.a.Failure) {
                return aVar;
            }
            if (aVar instanceof ju.a.Success) {
                return new ju.a.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new ju.a.Failure(new ot.a(null, 1, null));
    }

    @Nullable
    public final Object k0(@NotNull HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor, @NotNull Continuation<? super ju.a<Boolean>> continuation) {
        return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.g(g1.c()).b(hawkeyePeripheralPersonalizedColor, (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
    }

    @Nullable
    public final Object l0(boolean z2, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return p0(this.gadgetFeed, new w(z2, this, null), continuation);
    }

    public final void m0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vid = str;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0134, code lost:
    
        if (po0.k.P(po0.k.O(po0.k.h(po0.k.U(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.c(r12.alexaDirectiveResponsesChannel).c(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.a(r2, r5, r14)), new com.disney.wdpro.hawkeye.headless.agt.e.z(r12, null)), new com.disney.wdpro.hawkeye.headless.agt.e.a0(r12, null)), kotlinx.coroutines.g1.b()), r13) == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0160, code lost:
    
        if (r12.emit(r5, r0) == r1) goto L55;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n0(@NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        y yVar;
        String endpointId;
        String str;
        ju.a aVar;
        p0 p0Var2;
        String str2;
        String version;
        String version2;
        com.disney.wdpro.hawkeye.headless.agt.directive.g gVar;
        com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion assetsVersion;
        Messages.VersionEventPayload versionPayload;
        com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion assetsVersion2;
        Messages.VersionEventPayload versionPayload2;
        if (continuation instanceof y) {
            yVar = (y) continuation;
            int i2 = yVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yVar.label = i2 - Integer.MIN_VALUE;
            } else {
                yVar = new y(continuation);
            }
        } else {
            yVar = new y(continuation);
        }
        Object obj = yVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = yVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = (String) yVar.L$2;
                hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) yVar.L$1;
                p0Var2 = (p0) yVar.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Unit unit = Unit.INSTANCE;
            return new ju.a.Success(Unit.INSTANCE);
        }
        ResultKt.throwOnFailure(obj);
        Gadget gadget = (Gadget) this.gadgetFeed.getValue();
        if (gadget == null || (endpointId = gadget.getEndpointId()) == null) {
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
        }
        com.disney.wdpro.hawkeye.headless.agt.directive.g gVar2 = this.directiveExecutor;
        if (gVar2 != null) {
            com.disney.wdpro.hawkeye.headless.agt.directive.f.GetAssetVersion getAssetVersion = new com.disney.wdpro.hawkeye.headless.agt.directive.f.GetAssetVersion(endpointId, rt.b.LED);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion.class);
            yVar.L$0 = p0Var;
            yVar.L$1 = hawkeyeAGTAssetUpdateConfig;
            yVar.L$2 = endpointId;
            yVar.label = 1;
            Object objA = gVar2.a(getAssetVersion, orCreateKotlinClass, yVar);
            if (objA != coroutine_suspended) {
                p0Var2 = p0Var;
                str2 = endpointId;
                obj = objA;
            }
        } else {
            str = endpointId;
            aVar = null;
            pt.c cVar = this.logger;
            if (aVar != null || (assetsVersion2 = (com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion) ju.b.a(aVar)) == null || (versionPayload2 = assetsVersion2.getVersionPayload()) == null) {
                version = null;
            } else {
                version = versionPayload2.getVersion();
            }
            cVar.a(new pt.b.AssetEvent("Starting OTA : the current version is: " + version));
            if (aVar != null || (assetsVersion = (com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion) ju.b.a(aVar)) == null || (versionPayload = assetsVersion.getVersionPayload()) == null) {
                version2 = null;
            } else {
                version2 = versionPayload.getVersion();
            }
            if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
                this.logger.a(new pt.b.AssetEvent("Version in device is the same as the intended one."));
                return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.b("Version in device is the same as the intended one."));
            }
            gVar = this.directiveExecutor;
            if (gVar != null) {
            }
            d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0Var = this._assetOtaState;
            com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a aVar2 = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
            yVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            yVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeAGTAssetUpdateConfig);
            yVar.L$2 = SpillingKt.nullOutSpilledVariable(str);
            yVar.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
            yVar.label = 2;
        }
        return coroutine_suspended;
        aVar = (ju.a) obj;
        p0 p0Var3 = p0Var2;
        str = str2;
        p0Var = p0Var3;
        pt.c cVar2 = this.logger;
        if (aVar != null) {
            version = null;
        } else {
            version = null;
        }
        cVar2.a(new pt.b.AssetEvent("Starting OTA : the current version is: " + version));
        if (aVar != null) {
            version2 = null;
        } else {
            version2 = null;
        }
        if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
            this.logger.a(new pt.b.AssetEvent("Version in device is the same as the intended one."));
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.b("Version in device is the same as the intended one."));
        }
        gVar = this.directiveExecutor;
        if (gVar != null) {
        }
        d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0Var2 = this._assetOtaState;
        com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a aVar3 = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
        yVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
        yVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeAGTAssetUpdateConfig);
        yVar.L$2 = SpillingKt.nullOutSpilledVariable(str);
        yVar.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
        yVar.label = 2;
    }

    @Nullable
    public final Object z(@NotNull Continuation<? super ju.a<Unit>> continuation) {
        V();
        return this.peripheral.a(continuation);
    }
}
