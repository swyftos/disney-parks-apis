package com.disney.wdpro.hawkeye.headless.agt;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import com.disney.wdpro.hawkeye.headless.agt.handshake.HawkeyeHandshakeInfo;
import com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages;
import com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Accessories;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.EnvelopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.HeaderOuterClass;
import ct.Gadget;
import ct.HawkeyePeripheralBatteryStatus;
import ct.HawkeyePeripheralDeviceStatus;
import ct.HawkeyePeripheralPersonalizedColor;
import dt.HawkeyeAGTAssetUpdateConfig;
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
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ot.OnCharacteristicChanged;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.n0;
import zm0.s0;
import zs.HawkeyeInteractiveEvent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u001f\u0010\u001a\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\f2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010!\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010&\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001e\u0010*\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010)\u001a\u00020(H\u0082@¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\fH\u0082@¢\u0006\u0004\b,\u0010-JR\u00103\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010.*\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/2(\u00102\u001a$\b\u0001\u0012\u0004\u0012\u00020\u001f\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001701\u0012\u0006\u0012\u0004\u0018\u00010\u000100H\u0082@¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020(H\u0086@¢\u0006\u0004\b5\u0010-J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0086@¢\u0006\u0004\b6\u0010-J.\u0010:\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b:\u0010;J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010=\u001a\u00020<H\u0086@¢\u0006\u0004\b>\u0010?J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020@0\u0017H\u0086@¢\u0006\u0004\bA\u0010-J\u001e\u0010D\u001a\b\u0012\u0004\u0012\u00020(0\u00172\u0006\u0010C\u001a\u00020BH\u0086@¢\u0006\u0004\bD\u0010EJ\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010F\u001a\u00020(H\u0086@¢\u0006\u0004\bG\u0010+J\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010F\u001a\u00020(H\u0086@¢\u0006\u0004\bH\u0010+J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010F\u001a\u00020(H\u0086@¢\u0006\u0004\bI\u0010+J\u001e\u0010J\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010F\u001a\u00020(H\u0086@¢\u0006\u0004\bJ\u0010+J\u001e\u0010L\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010K\u001a\u00020(H\u0086@¢\u0006\u0004\bL\u0010+J\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020M0\u0017H\u0086@¢\u0006\u0004\bN\u0010-J&\u0010Q\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010P\u001a\u00020OH\u0086@¢\u0006\u0004\bQ\u0010RJ\u0010\u0010S\u001a\u00020\fH\u0086@¢\u0006\u0004\bS\u0010-J\u0010\u0010T\u001a\u00020\fH\u0086@¢\u0006\u0004\bT\u0010-R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010UR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010VR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010XR\u0014\u0010Y\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010[\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010ZR\u0014\u0010\\\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0014\u0010]\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010ZR\u0014\u0010_\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010b\u001a\u00020a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010e\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010h\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010k\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020n0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020q0m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010pR\u001a\u0010s\u001a\b\u0012\u0004\u0012\u00020\u00180m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010pR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010x\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010{\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001c\u0010}\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R-\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u0012\u0005\b\u0085\u0001\u0010\u000e\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R$\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R#\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u0082\u0001\u001a\u0006\b\u008e\u0001\u0010\u0084\u0001R\u001f\u0010\u0091\u0001\u001a\n\u0012\u0005\u0012\u00030\u0090\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R#\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0082\u0001\u001a\u0006\b\u0094\u0001\u0010\u0084\u0001R\u001f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0092\u0001R#\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0082\u0001\u001a\u0006\b\u0098\u0001\u0010\u0084\u0001R#\u0010\u009a\u0001\u001a\t\u0012\u0005\u0012\u00030\u0099\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u0082\u0001\u001a\u0006\b\u009b\u0001\u0010\u0084\u0001R\u001e\u0010\u009c\u0001\u001a\u0004\u0018\u0001078\u0006¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u001c\u0010 \u0001\u001a\u0002078\u0006¢\u0006\u0010\n\u0006\b \u0001\u0010\u009d\u0001\u001a\u0006\b¡\u0001\u0010\u009f\u0001R)\u0010¢\u0001\u001a\u0002078\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¢\u0001\u0010\u009d\u0001\u001a\u0006\b£\u0001\u0010\u009f\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\u001d\u0010§\u0001\u001a\t\u0012\u0005\u0012\u00030¦\u00010m8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010pR$\u0010©\u0001\u001a\n\u0012\u0005\u0012\u00030¦\u00010¨\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001R\u0018\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001d\u0010±\u0001\u001a\t\u0012\u0005\u0012\u00030°\u00010/8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b±\u0001\u0010~R$\u0010²\u0001\u001a\n\u0012\u0005\u0012\u00030°\u00010\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010\u0089\u0001\u001a\u0006\b³\u0001\u0010\u008b\u0001¨\u0006´\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/e;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "peripheral", "Lbt/c;", "logger", "Lkotlinx/coroutines/p0;", "scope", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "handshakeRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/ble/h;Lbt/c;Lkotlinx/coroutines/p0;Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;)V", StringUtils.EMPTY, "U", "()V", "W", "Landroid/bluetooth/BluetoothGattService;", "service", "S", "(Landroid/bluetooth/BluetoothGattService;)V", "n0", "O", "V", "Lwt/a;", StringUtils.EMPTY, "payloadResult", "a0", "(Lwt/a;)V", "Y", "(Lwt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Z", "Lct/b;", "gadget", "N", "(Lct/b;)V", "envelope", "Ljt/g;", "buffer", "R", "([BLjt/g;)V", StringUtils.EMPTY, "disableGestures", "Q", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ResT", "Lzm0/d0;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "block", "o0", "(Lzm0/d0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "P", "z", StringUtils.EMPTY, "version", "otaFileData", "d0", "(Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lct/g;", "colors", "j0", "(Lct/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lct/d;", "F", "Lct/c;", "peripheralAnimations", "X", "(Lct/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enabled", "h0", "i0", "g0", "k0", "disable", "f0", "Lct/f;", "G", "Ldt/c;", "assetUpdateConfig", "m0", "(Lkotlinx/coroutines/p0;Ldt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b0", "A", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Lbt/c;", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "controlResponseBuffer", "Ljt/g;", "alexaResponseBuffer", "otaResponseBuffer", "bulkResponseBuffer", "Lft/a;", "streamTypeExtractor", "Lft/a;", "Ljt/a;", "payloadAssembler", "Ljt/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/a;", "handshakeHandler", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/a;", "Lgt/a;", "controlCommandParser", "Lgt/a;", "Lht/i;", "directiveParser", "Lht/i;", "Lym0/g;", "Lvs/b;", "controlResponsesChannel", "Lym0/g;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i;", "alexaDirectiveResponsesChannel", "bulkResponseChannel", "Lys/b;", "gestureTypeMapper", "Lys/b;", "Lzs/b;", "interactiveEventMapper", "Lzs/b;", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "directiveExecutor", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/g;", "gadgetFeed", "Lzm0/d0;", "Lzm0/h0;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "handshakeStage", "Lzm0/h0;", "I", "()Lzm0/h0;", "getHandshakeStage$annotations", "Lkotlinx/coroutines/flow/StateFlow;", "Lct/a;", "operatingStatus", "Lkotlinx/coroutines/flow/StateFlow;", "J", "()Lkotlinx/coroutines/flow/StateFlow;", "Lot/a;", "connectionState", "E", "Lzm0/c0;", "Lys/c;", "_sharedGestureFlow", "Lzm0/c0;", "sharedGestureFlow", "K", "Lzs/a;", "_sharedInteractiveFlow", "sharedInteractiveFlow", "L", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondStatus", "D", "name", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "address", "B", "vid", "M", "l0", "(Ljava/lang/String;)V", StringUtils.EMPTY, "_firmwareOtaProgress", "Lzm0/i;", "firmwareOtaProgress", "Lzm0/i;", "H", "()Lzm0/i;", "Let/a;", "deviceStatusMapper", "Let/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/d;", "_assetOtaState", "assetOtaState", "C", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTPeripheral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,858:1\n49#2:859\n51#2:863\n46#3:860\n51#3:862\n105#4:861\n1#5:864\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n*L\n189#1:859\n189#1:863\n189#1:860\n189#1:862\n189#1:861\n*E\n"})
public final class e {

    @NotNull
    private final d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> _assetOtaState;

    @NotNull
    private final ym0.g<Integer> _firmwareOtaProgress;

    @NotNull
    private final c0<ys.c> _sharedGestureFlow;

    @NotNull
    private final c0<HawkeyeInteractiveEvent> _sharedInteractiveFlow;

    @NotNull
    private final String address;

    @NotNull
    private final ym0.g<com.disney.wdpro.hawkeye.headless.agt.directive.i> alexaDirectiveResponsesChannel;

    @NotNull
    private final jt.g alexaResponseBuffer;

    @NotNull
    private final StateFlow<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> assetOtaState;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.ble.m> bondStatus;

    @NotNull
    private final jt.g bulkResponseBuffer;

    @NotNull
    private final ym0.g<byte[]> bulkResponseChannel;

    @NotNull
    private final h0<ot.a> connectionState;

    @NotNull
    private final gt.a controlCommandParser;

    @NotNull
    private final jt.g controlResponseBuffer;

    @NotNull
    private final ym0.g<vs.b> controlResponsesChannel;

    @NotNull
    private final et.a deviceStatusMapper;

    @Nullable
    private com.disney.wdpro.hawkeye.headless.agt.directive.g directiveExecutor;

    @NotNull
    private final ht.i directiveParser;

    @NotNull
    private final zm0.i<Integer> firmwareOtaProgress;

    @NotNull
    private final d0<Gadget> gadgetFeed;

    @NotNull
    private final ys.b gestureTypeMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.a handshakeHandler;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.c handshakeRepository;

    @NotNull
    private final h0<com.disney.wdpro.hawkeye.headless.agt.c> handshakeStage;

    @NotNull
    private final zs.b interactiveEventMapper;

    @NotNull
    private final bt.c logger;

    @Nullable
    private final String name;

    @NotNull
    private final StateFlow<ct.a> operatingStatus;

    @NotNull
    private final jt.g otaResponseBuffer;

    @NotNull
    private final jt.a payloadAssembler;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.h peripheral;

    @NotNull
    private final p0 scope;

    @NotNull
    private final h0<ys.c> sharedGestureFlow;

    @NotNull
    private final h0<HawkeyeInteractiveEvent> sharedInteractiveFlow;

    @NotNull
    private final ft.a streamTypeExtractor;
    public String vid;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[jt.h.values().length];
            try {
                iArr[jt.h.CONTROL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[jt.h.ALEXA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "it", StringUtils.EMPTY, "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a0 extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.c, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY, "hasActiveSubscribers", StringUtils.EMPTY}, k = 3, mv = {2, 2, 0}, xi = 48)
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

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzm0/j;", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$2", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<zm0.j<? super Unit>, Continuation<? super Unit>, Object> {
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

            public final Object invoke(zm0.j<? super Unit> jVar, Continuation<? super Unit> continuation) {
                return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lzm0/j;", StringUtils.EMPTY, StringUtils.EMPTY, "it", "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startListeningForGestures$1$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function3<zm0.j<? super Unit>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ e this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(e eVar, Continuation<? super c> continuation) {
                super(3, continuation);
                this.this$0 = eVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(zm0.j<? super Unit> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new c(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.logger.a(new bt.b.GestureEvent("Listening for gestures Flow completed"));
                return Unit.INSTANCE;
            }
        }

        a0(Continuation<? super a0> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super Unit> continuation) {
            return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a0 a0Var = e.this.new a0(continuation);
            a0Var.L$0 = obj;
            return a0Var;
        }

        public final Object invokeSuspend(Object obj) {
            com.disney.wdpro.hawkeye.headless.agt.c cVar = (com.disney.wdpro.hawkeye.headless.agt.c) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (cVar == com.disney.wdpro.hawkeye.headless.agt.c.READY) {
                zm0.k.P(zm0.k.T(zm0.k.V(com.disney.wdpro.hawkeye.headless.agt.extensions.a.b(e.this._sharedGestureFlow, new a(e.this, null)), new b(null)), new c(e.this, null)), e.this.scope);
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0}, l = {854}, m = "withNonNullValue", n = {"$this$withNonNullValue", "block", "it", "$i$a$-let-HawkeyeAGTPeripheral$withNonNullValue$2"}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class b0<ResT> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        b0(Continuation<? super b0> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.o0(null, null, this);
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lct/b;", "it", StringUtils.EMPTY, "<anonymous>", "(Lct/b;)V"}, k = 3, mv = {2, 2, 0})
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
                eVar.logger.a(new bt.b.GadgetEvent("Gadget device retrieved: " + gadget));
                eVar.l0(gadget.getSerialNumber());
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
    static final class C0037e extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C0037e(Continuation<? super C0037e> continuation) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lot/a;", "it", StringUtils.EMPTY, "<anonymous>", "(Lot/a;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForDisconnection$1", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {227}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class g extends SuspendLambda implements Function2<ot.a, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ot.a aVar, Continuation<? super Unit> continuation) {
            return create(aVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = e.this.new g(continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            ot.a aVar = (ot.a) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (aVar instanceof ot.a.Disconnected) {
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

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lot/k;", "characteristicChangePayload", StringUtils.EMPTY, "<anonymous>", "(Lot/k;)V"}, k = 3, mv = {2, 2, 0})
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
                int[] iArr = new int[jt.h.values().length];
                try {
                    iArr[jt.h.CONTROL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[jt.h.ALEXA.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[jt.h.BULK.ordinal()] = 3;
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
                    jt.g gVar = e.this.controlResponseBuffer;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(onCharacteristicChanged);
                    this.label = 1;
                } else {
                    Gadget gadget = (Gadget) e.this.gadgetFeed.getValue();
                    if (gadget != null && (serialNumber = gadget.getSerialNumber()) != null) {
                        e.this.l0(serialNumber);
                    }
                    jt.h hVarA = e.this.streamTypeExtractor.a(onCharacteristicChanged.getValue());
                    int i2 = hVarA == null ? -1 : a.$EnumSwitchMapping$0[hVarA.ordinal()];
                    if (i2 == 1) {
                        e.this.a0(e.this.payloadAssembler.a(e.this.controlResponseBuffer, onCharacteristicChanged.getValue()));
                    } else if (i2 == 2) {
                        wt.a<byte[]> aVarA = e.this.payloadAssembler.a(e.this.alexaResponseBuffer, onCharacteristicChanged.getValue());
                        e eVar2 = e.this;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(onCharacteristicChanged);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(aVarA);
                        this.label = 2;
                    } else if (i2 != 3) {
                        e.this.logger.a(new bt.b.UnknownFailureEvent(null, "AGTPeripheral received unexpected response type"));
                    } else {
                        wt.a<byte[]> aVarA2 = e.this.payloadAssembler.a(e.this.bulkResponseBuffer, onCharacteristicChanged.getValue());
                        vs.a.a(e.this.logger, "Received a bulk stream type");
                        e.this.Z(aVarA2);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lot/k;", StringUtils.EMPTY, "cause", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {360}, m = "invokeSuspend", n = {"cause"}, s = {"L$0"}, v = 1)
    static final class i extends SuspendLambda implements Function3<zm0.j<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        i(Continuation<? super i> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super OnCharacteristicChanged> jVar, Throwable th, Continuation<? super Unit> continuation) {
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
                e.this.logger.a(new bt.b.HandshakeEvent("Handshake Flow Crashed. " + th.getMessage()));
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lot/k;", StringUtils.EMPTY, "it", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$observeForHandshake$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {363}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function3<zm0.j<? super OnCharacteristicChanged>, Throwable, Continuation<? super Unit>, Object> {
        int label;

        j(Continuation<? super j> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super OnCharacteristicChanged> jVar, Throwable th, Continuation<? super Unit> continuation) {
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
            e.this.logger.a(new bt.b.HandshakeEvent("Handshake Flow Finished"));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", StringUtils.EMPTY, "it", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothGattService;"}, k = 3, mv = {2, 2, 0}, xi = 48)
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
            super(2, obj, ym0.g.class, "trySend", "trySend-JP2dKIU(Ljava/lang/Object;)Ljava/lang/Object;", 12);
        }

        public final Object a(int i, Continuation<? super Unit> continuation) {
            return e.e0((ym0.g) ((AdaptedFunctionReference) this).receiver, i, continuation);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a(((Number) obj).intValue(), (Continuation) obj2);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", StringUtils.EMPTY, StringUtils.EMPTY, "e", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$3", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function3<zm0.j<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        p(Continuation<? super p> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super Integer> jVar, Throwable th, Continuation<? super Unit> continuation) {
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
            bt.c cVar = e.this.logger;
            String localizedMessage = th.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = StringUtils.EMPTY;
            }
            cVar.a(new bt.b.OTAEvent(localizedMessage));
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lwt/a;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lwt/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$sendFirmwareOTAUpdate$4", f = "HawkeyeAGTPeripheral.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class q extends SuspendLambda implements Function2<p0, Continuation<? super wt.a<? extends Unit>>, Object> {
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

        public final Object invoke(p0 p0Var, Continuation<? super wt.a<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lct/b;", "it", "Lwt/a;", StringUtils.EMPTY, "<anonymous>", "(Lct/b;)Lwt/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setDisableLeds$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {709}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class r extends SuspendLambda implements Function2<Gadget, Continuation<? super wt.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $disable;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        r(boolean z, e eVar, Continuation<? super r> continuation) {
            super(2, continuation);
            this.$disable = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super wt.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            r rVar = new r(this.$disable, this.this$0, continuation);
            rVar.L$0 = obj;
            return rVar;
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lct/b;", "it", "Lwt/a;", StringUtils.EMPTY, "<anonymous>", "(Lct/b;)Lwt/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setGestureAccessibility$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {693}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class s extends SuspendLambda implements Function2<Gadget, Continuation<? super wt.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(boolean z, e eVar, Continuation<? super s> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super wt.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            s sVar = new s(this.$enabled, this.this$0, continuation);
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
    static final class t extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.h0(false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0}, l = {658}, m = "setInParkExperiencesStatus", n = {"gadget", "enabled"}, s = {"L$0", "Z$0"}, v = 1)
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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lct/b;", "it", "Lwt/a;", StringUtils.EMPTY, "<anonymous>", "(Lct/b;)Lwt/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$setReduceBrightness$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {701}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class v extends SuspendLambda implements Function2<Gadget, Continuation<? super wt.a<? extends Unit>>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        v(boolean z, e eVar, Continuation<? super v> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.this$0 = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Gadget gadget, Continuation<? super wt.a<Unit>> continuation) {
            return create(gadget, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = new v(this.$enabled, this.this$0, continuation);
            vVar.L$0 = obj;
            return vVar;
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

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", StringUtils.EMPTY, "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class w implements zm0.i<ct.a> {
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HawkeyeAGTPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral\n*L\n1#1,49:1\n50#2:50\n190#3,4:51\n*E\n"})
        public static final class a<T> implements zm0.j {
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.e$w$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$special$$inlined$map$1$2", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0038a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0038a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(zm0.j jVar) {
                this.$this_unsafeFlow = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0038a c0038a;
                if (continuation instanceof C0038a) {
                    c0038a = (C0038a) continuation;
                    int i = c0038a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0038a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0038a = new C0038a(continuation);
                    }
                } else {
                    c0038a = new C0038a(continuation);
                }
                Object obj2 = c0038a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0038a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.$this_unsafeFlow;
                    ct.a aVar = ((Gadget) obj) == null ? ct.a.NOT_READY : ct.a.READY_FOR_OPERATION;
                    c0038a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                    c0038a.L$1 = SpillingKt.nullOutSpilledVariable(c0038a);
                    c0038a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                    c0038a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                    c0038a.I$0 = 0;
                    c0038a.label = 1;
                    if (jVar.emit(aVar, c0038a) == coroutine_suspended) {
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

        public w(zm0.i iVar) {
            this.$this_unsafeTransform$inlined = iVar;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral", f = "HawkeyeAGTPeripheral.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {748, 777}, m = "startAssetUpdate", n = {"scope", "assetUpdateConfig", "endpointId", "scope", "assetUpdateConfig", "endpointId", "getVersionResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class x extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        x(Continuation<? super x> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return e.this.m0(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", "it", StringUtils.EMPTY, "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$1", f = "HawkeyeAGTPeripheral.kt", i = {0, 1}, l = {766, 767}, m = "invokeSuspend", n = {"it", "it"}, s = {"L$0", "L$0"}, v = 1)
    static final class y extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        y(Continuation<? super y> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b bVar, Continuation<? super Unit> continuation) {
            return create(bVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            y yVar = e.this.new y(continuation);
            yVar.L$0 = obj;
            return yVar;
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

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/j;", "Lcom/disney/wdpro/hawkeye/headless/agt/ota/asset/c$b;", StringUtils.EMPTY, "throwable", StringUtils.EMPTY, "<anonymous>", "(Lzm0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral$startAssetUpdate$2$2", f = "HawkeyeAGTPeripheral.kt", i = {0}, l = {774}, m = "invokeSuspend", n = {"throwable"}, s = {"L$0"}, v = 1)
    static final class z extends SuspendLambda implements Function3<zm0.j<? super com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b>, Throwable, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        z(Continuation<? super z> continuation) {
            super(3, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.j<? super com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.b> jVar, Throwable th, Continuation<? super Unit> continuation) {
            z zVar = e.this.new z(continuation);
            zVar.L$0 = th;
            return zVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                e.this.logger.a(new bt.b.AssetEvent("An error in the ota was found " + th.getMessage()));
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

    public e(@NotNull com.disney.wdpro.hawkeye.headless.ble.h hVar, @NotNull bt.c cVar, @NotNull p0 p0Var, @NotNull com.disney.wdpro.hawkeye.headless.agt.handshake.c cVar2) {
        Intrinsics.checkNotNullParameter(hVar, "peripheral");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        Intrinsics.checkNotNullParameter(cVar2, "handshakeRepository");
        this.peripheral = hVar;
        this.logger = cVar;
        this.scope = p0Var;
        this.handshakeRepository = cVar2;
        this.controlResponseBuffer = new jt.g(jt.h.CONTROL);
        this.alexaResponseBuffer = new jt.g(jt.h.ALEXA);
        this.otaResponseBuffer = new jt.g(jt.h.OTA);
        this.bulkResponseBuffer = new jt.g(jt.h.BULK);
        ft.a aVar = new ft.a();
        this.streamTypeExtractor = aVar;
        jt.a aVar2 = new jt.a(aVar);
        this.payloadAssembler = aVar2;
        com.disney.wdpro.hawkeye.headless.agt.handshake.a aVar3 = new com.disney.wdpro.hawkeye.headless.agt.handshake.a(cVar, p0Var, hVar, aVar2, cVar2);
        this.handshakeHandler = aVar3;
        this.controlCommandParser = new gt.a();
        this.directiveParser = new ht.i();
        this.controlResponsesChannel = ym0.j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        this.alexaDirectiveResponsesChannel = ym0.j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        this.bulkResponseChannel = ym0.j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        this.gestureTypeMapper = new ys.b();
        this.interactiveEventMapper = new zs.b();
        d0<Gadget> d0VarA = s0.a((Object) null);
        this.gadgetFeed = d0VarA;
        this.handshakeStage = aVar3.l();
        this.operatingStatus = zm0.k.e0(new w(d0VarA), p0Var, n0.a.c(), ct.a.NOT_READY);
        this.connectionState = hVar.getState();
        c0<ys.c> c0VarB = j0.b(0, 0, (ym0.a) null, 6, (Object) null);
        this._sharedGestureFlow = c0VarB;
        this.sharedGestureFlow = zm0.k.b(c0VarB);
        c0<HawkeyeInteractiveEvent> c0VarB2 = j0.b(0, 0, (ym0.a) null, 6, (Object) null);
        this._sharedInteractiveFlow = c0VarB2;
        this.sharedInteractiveFlow = zm0.k.b(c0VarB2);
        this.bondStatus = hVar.i();
        this.name = hVar.getDeviceName();
        this.address = hVar.getDeviceAddress();
        W();
        O();
        V();
        U();
        n0();
        ym0.g<Integer> gVarB = ym0.j.b(-1, (ym0.a) null, (Function1) null, 6, (Object) null);
        this._firmwareOtaProgress = gVarB;
        this.firmwareOtaProgress = zm0.k.X(gVarB);
        this.deviceStatusMapper = new et.a();
        d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0VarA2 = s0.a(com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.C0048d.INSTANCE);
        this._assetOtaState = d0VarA2;
        this.assetOtaState = d0VarA2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N(Gadget gadget) {
        this.directiveExecutor = new com.disney.wdpro.hawkeye.headless.agt.directive.h(new com.disney.wdpro.hawkeye.headless.agt.directive.h.DirectiveExecutorConfig(this.peripheral, 3000L, this.alexaResponseBuffer, this.alexaDirectiveResponsesChannel, new jt.b(new jt.b.PackagerConfig(gadget.getMaxTransactionalSize(), gadget.getMtu()))), this.logger);
    }

    private final void O() {
        zm0.k.P(zm0.k.O(zm0.k.U(this.handshakeHandler.k(), new d(null)), g1.b()), this.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q(boolean z2, Continuation<? super wt.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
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
                return new wt.a.Failure(new at.b());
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
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        wt.a aVar = (wt.a) objA;
        if (aVar != null) {
            if (aVar instanceof wt.a.Success) {
                this.logger.a(new bt.b.DirectiveEvent("GestureListenDirective completed success " + ((wt.a.Success) aVar).a(), null, 2, null));
                return new wt.a.Success(Boxing.boxBoolean(true));
            }
            if (!(aVar instanceof wt.a.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.logger.a(new bt.b.DirectiveEvent("GestureListenDirective completed with failure " + ((wt.a.Failure) aVar).getException().getMessage(), null, 2, null));
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(byte[] envelope, jt.g buffer) {
        Accessories.ControlEnvelope from;
        Accessories.Command command;
        EnvelopeOuterClass.Envelope from2;
        HeaderOuterClass.Header header;
        wt.a<byte[]> aVarA = this.payloadAssembler.a(buffer, envelope);
        jt.h hVarA = this.streamTypeExtractor.a(envelope);
        int i2 = hVarA == null ? -1 : a.$EnumSwitchMapping$0[hVarA.ordinal()];
        String strName = null;
        if (i2 == 1) {
            byte[] bArr = (byte[]) wt.b.a(aVarA);
            if (bArr != null && (from = Accessories.ControlEnvelope.parseFrom(bArr)) != null && (command = from.getCommand()) != null) {
                strName = command.name();
            }
            this.logger.a(new bt.b.ControlCommandEvent("Received control command with Name: " + strName));
            return;
        }
        if (i2 != 2) {
            this.logger.a(new bt.b.DirectiveEvent((hVarA != null ? hVarA.name() : null) + "Event", null, 2, null));
            return;
        }
        byte[] bArr2 = (byte[]) wt.b.a(aVarA);
        String name = (bArr2 == null || (from2 = EnvelopeOuterClass.Envelope.parseFrom(bArr2)) == null || (header = from2.getHeader()) == null) ? null : header.getName();
        this.logger.a(new bt.b.DirectiveEvent("Alexa " + name + " received", null, 2, null));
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
        this.logger.a(new bt.b.CharacteristicSubscription("\nService " + service.getUuid() + "\nCharacteristics:\n" + strJoinToString$default));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence T(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        String string = bluetoothGattCharacteristic.getUuid().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void U() {
        zm0.k.P(zm0.k.U(this.connectionState, new g(null)), q0.j(this.scope, g1.a()));
    }

    private final void V() {
        zm0.k.P(zm0.k.T(zm0.k.h(zm0.k.O(zm0.k.U(this.peripheral.j(), new h(null)), g1.b()), new i(null)), new j(null)), this.scope);
    }

    private final void W() {
        zm0.k.P(zm0.k.U(this.peripheral.d(), new k(null)), this.scope);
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
    public final Object Y(wt.a<byte[]> aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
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
            byte[] bArr = (byte[]) wt.b.a(aVar);
            if (bArr != null) {
                wt.a<com.disney.wdpro.hawkeye.headless.agt.directive.i> aVarJ = this.directiveParser.j(bArr);
                if (aVarJ instanceof wt.a.Failure) {
                    this.logger.a(new bt.b.UnknownFailureEvent(null, ((wt.a.Failure) aVarJ).getException().toString(), 1, null));
                } else {
                    if (!(aVarJ instanceof wt.a.Success)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    wt.a.Success success = (wt.a.Success) aVarJ;
                    this.logger.a(new bt.b.DirectiveEvent("Directive Parsed: " + Reflection.getOrCreateKotlinClass(success.a().getClass()).getSimpleName(), null, 2, null));
                    com.disney.wdpro.hawkeye.headless.agt.directive.i iVar = (com.disney.wdpro.hawkeye.headless.agt.directive.i) success.a();
                    if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureDetected) {
                        ys.c cVarA = this.gestureTypeMapper.a((com.disney.wdpro.hawkeye.headless.agt.directive.i.GestureDetected) iVar);
                        if (cVarA != null) {
                            c0<ys.c> c0Var = this._sharedGestureFlow;
                            lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                            lVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                            lVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarJ);
                            lVar.L$3 = SpillingKt.nullOutSpilledVariable(iVar);
                            lVar.L$4 = SpillingKt.nullOutSpilledVariable(cVarA);
                            lVar.I$0 = 0;
                            lVar.I$1 = 0;
                            lVar.label = 1;
                        } else {
                            this.logger.a(new bt.b.DirectiveEvent(Reflection.getOrCreateKotlinClass(jt.h.ALEXA.getClass()).getSimpleName() + "EventGesture mapping returned null", null, 2, null));
                        }
                    } else if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.AppId) {
                        jt.g.INSTANCE.b(((com.disney.wdpro.hawkeye.headless.agt.directive.i.AppId) iVar).getAppIDEventPayload().getAppId());
                    } else if (iVar instanceof com.disney.wdpro.hawkeye.headless.agt.directive.i.m) {
                        HawkeyeInteractiveEvent hawkeyeInteractiveEventA = this.interactiveEventMapper.a((com.disney.wdpro.hawkeye.headless.agt.directive.i.m) iVar);
                        if (hawkeyeInteractiveEventA != null) {
                            c0<HawkeyeInteractiveEvent> c0Var2 = this._sharedInteractiveFlow;
                            lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                            lVar.L$1 = SpillingKt.nullOutSpilledVariable(bArr);
                            lVar.L$2 = SpillingKt.nullOutSpilledVariable(aVarJ);
                            lVar.L$3 = SpillingKt.nullOutSpilledVariable(iVar);
                            lVar.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeInteractiveEventA);
                            lVar.I$0 = 0;
                            lVar.I$1 = 0;
                            lVar.label = 2;
                        } else {
                            this.logger.a(new bt.b.DirectiveEvent(Reflection.getOrCreateKotlinClass(jt.h.ALEXA.getClass()).getSimpleName() + "EventInteractive mapping returned null", null, 2, null));
                        }
                    } else {
                        ym0.k.b(this.alexaDirectiveResponsesChannel.e(success.a()));
                    }
                }
            } else {
                this.logger.a(new bt.b.DirectiveEvent("Alexa Directive payload couldn't be extracted", null, 2, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(wt.a<byte[]> payloadResult) {
        byte[] bArr = (byte[]) wt.b.a(payloadResult);
        if (bArr != null) {
            ym0.k.b(this.bulkResponseChannel.e(bArr));
        } else {
            this.logger.a(bt.b.C0004b.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a0(wt.a<byte[]> payloadResult) throws NoWhenBranchMatchedException {
        byte[] bArr = (byte[]) wt.b.a(payloadResult);
        if (bArr == null) {
            this.logger.a(new bt.b.ControlCommandEvent(Reflection.getOrCreateKotlinClass(jt.h.CONTROL.getClass()).getSimpleName() + " Control payload couldn't be extracted"));
            return;
        }
        wt.a<vs.b> aVarA = this.controlCommandParser.a(bArr);
        if (aVarA instanceof wt.a.Failure) {
            bt.c cVar = this.logger;
            wt.a.Failure failure = (wt.a.Failure) aVarA;
            String simpleName = Reflection.getOrCreateKotlinClass(failure.getException().getClass()).getSimpleName();
            String message = failure.getException().getMessage();
            if (message == null) {
                message = StringUtils.EMPTY;
            }
            cVar.a(new bt.b.ControlCommandEvent(simpleName + ": " + message));
            return;
        }
        if (!(aVarA instanceof wt.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        wt.a.Success success = (wt.a.Success) aVarA;
        this.logger.a(new bt.b.ControlCommandEvent(Reflection.getOrCreateKotlinClass(jt.h.CONTROL.getClass()).getSimpleName() + "Control Command Parsed: " + Reflection.getOrCreateKotlinClass(success.a().getClass()).getSimpleName()));
        ym0.k.b(this.controlResponsesChannel.e(success.a()));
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
    public static final /* synthetic */ Object e0(ym0.g gVar, int i2, Continuation continuation) {
        gVar.e(Boxing.boxInt(i2));
        return Unit.INSTANCE;
    }

    private final void n0() {
        zm0.k.P(zm0.k.U(this.handshakeStage, new a0(null)), this.scope);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final <ResT> Object o0(d0<Gadget> d0Var, Function2<? super Gadget, ? super Continuation<? super wt.a<? extends ResT>>, ? extends Object> function2, Continuation<? super wt.a<? extends ResT>> continuation) {
        b0 b0Var;
        if (continuation instanceof b0) {
            b0Var = (b0) continuation;
            int i2 = b0Var.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b0Var.label = i2 - Integer.MIN_VALUE;
            } else {
                b0Var = new b0(continuation);
            }
        } else {
            b0Var = new b0(continuation);
        }
        Object objInvoke = b0Var.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = b0Var.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Gadget gadget = (Gadget) d0Var.getValue();
            if (gadget != null) {
                b0Var.L$0 = SpillingKt.nullOutSpilledVariable(d0Var);
                b0Var.L$1 = SpillingKt.nullOutSpilledVariable(function2);
                b0Var.L$2 = SpillingKt.nullOutSpilledVariable(gadget);
                b0Var.I$0 = 0;
                b0Var.label = 1;
                objInvoke = function2.invoke(gadget, b0Var);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objInvoke);
        wt.a aVar = (wt.a) objInvoke;
        if (aVar != null) {
            return aVar;
        }
        return new wt.a.Failure(new at.a(null, 1, null));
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
    public final h0<ot.a> E() {
        return this.connectionState;
    }

    @Nullable
    public final Object F(@NotNull Continuation<? super wt.a<HawkeyePeripheralBatteryStatus>> continuation) {
        return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.b(g1.c()).b(Unit.INSTANCE, (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object G(@NotNull Continuation<? super wt.a<HawkeyePeripheralDeviceStatus>> continuation) throws NoWhenBranchMatchedException {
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
                return new wt.a.Failure(new at.b());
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
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        getDeviceStatus = (com.disney.wdpro.hawkeye.headless.agt.directive.f.GetDeviceStatus) cVar.L$1;
        gadget = (Gadget) cVar.L$0;
        ResultKt.throwOnFailure(obj);
        wt.a aVar = (wt.a) obj;
        if (aVar != null) {
            if (aVar instanceof wt.a.Failure) {
                this.logger.a(new bt.b.UnknownFailureEvent(getDeviceStatus.getDescriptor().getDirectiveName(), ((wt.a.Failure) aVar).getException().toString()));
                return new wt.a.Success(this.deviceStatusMapper.a(gadget, null));
            }
            if (!(aVar instanceof wt.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus deviceStatus = (com.disney.wdpro.hawkeye.headless.agt.directive.i.DeviceStatus) ((wt.a.Success) aVar).a();
            return (deviceStatus == null || (getDeviceStatusPayload = deviceStatus.getGetDeviceStatusPayload()) == null) ? new wt.a.Failure(new at.a(null, 1, null)) : new wt.a.Success(this.deviceStatusMapper.a(gadget, getDeviceStatusPayload));
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }

    @NotNull
    public final zm0.i<Integer> H() {
        return this.firmwareOtaProgress;
    }

    @NotNull
    public final h0<com.disney.wdpro.hawkeye.headless.agt.c> I() {
        return this.handshakeStage;
    }

    @NotNull
    public final StateFlow<ct.a> J() {
        return this.operatingStatus;
    }

    @NotNull
    public final h0<ys.c> K() {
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
        C0037e c0037e;
        if (continuation instanceof C0037e) {
            c0037e = (C0037e) continuation;
            int i2 = c0037e.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0037e.label = i2 - Integer.MIN_VALUE;
            } else {
                c0037e = new C0037e(continuation);
            }
        } else {
            c0037e = new C0037e(continuation);
        }
        Object objF = c0037e.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0037e.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objF);
            com.disney.wdpro.hawkeye.headless.ble.h hVar = this.peripheral;
            c0037e.label = 1;
            objF = hVar.f(c0037e);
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
        c0037e.label = 2;
        Object objG = hVar2.g(c0037e);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object X(@NotNull ct.c cVar, @NotNull Continuation<? super wt.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar;
        if (cVar instanceof ct.c.CustomLed) {
            return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.d(g1.c()).b(((ct.c.CustomLed) cVar).getAnimationBytes(), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        if (cVar instanceof ct.c.HapticOnly) {
            com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar2 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) wt.b.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE.a(((ct.c.HapticOnly) cVar).getAnimationId()));
            return bVar2 == null ? new wt.a.Failure(new at.a(null, 1, null)) : new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.HAPTICS, bVar2, 0, 0, 0, 0, 60, null)), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        if (!(cVar instanceof ct.c.LedAndHaptic)) {
            if (!(cVar instanceof ct.c.LedOnly)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar3 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) wt.b.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE.a(((ct.c.LedOnly) cVar).getAnimationId()));
            return bVar3 == null ? new wt.a.Failure(new at.a(null, 1, null)) : new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.LED, bVar3, 0, 0, 0, 0, 60, null)), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.Companion companion = com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b.INSTANCE;
        ct.c.LedAndHaptic ledAndHaptic = (ct.c.LedAndHaptic) cVar;
        com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b bVar4 = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) wt.b.a(companion.a(ledAndHaptic.getLedAnimationId()));
        if (bVar4 != null && (bVar = (com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.b) wt.b.a(companion.a(ledAndHaptic.getHapticAnimationId()))) != null) {
            int i2 = 0;
            return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.c(g1.c()).b(CollectionsKt.listOf(new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a[]{new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.LED, bVar4, 0, 0, 0, i2, 60, null), new com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.a(com.disney.wdpro.hawkeye.headless.agt.directive.f.PlayAnimation.c.HAPTICS, bVar, i2, 0, 0, 0, 60, null)}), (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
        }
        return new wt.a.Failure(new at.a(null, 1, null));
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
            this.logger.a(new bt.b.GadgetEvent("Disconnecting from name=" + this.peripheral.getDeviceName()));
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
    public final Object d0(@NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        Gadget gadget = (Gadget) this.gadgetFeed.getValue();
        if (gadget == null) {
            return new wt.a.Failure(new at.b());
        }
        this.logger.a(new bt.b.OTAEvent("Starting OTA - appId: " + jt.g.INSTANCE.a()));
        com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c cVar = new com.disney.wdpro.hawkeye.headless.agt.ota.firmware.c(this.peripheral, new jt.b(new jt.b.PackagerConfig(gadget.getMaxTransactionalSize(), gadget.getMtu())), this.controlResponseBuffer, this.otaResponseBuffer, this.controlResponsesChannel, gadget.getMaxTransactionalSize(), gadget.getMtu());
        zm0.k.P(zm0.k.O(zm0.k.h(zm0.k.U(zm0.k.X(cVar.o()), new o(this._firmwareOtaProgress)), new p(null)), g1.c()), p0Var);
        return kotlinx.coroutines.i.g(g1.b(), new q(cVar, str, bArr, null), continuation);
    }

    @Nullable
    public final Object f0(boolean z2, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return o0(this.gadgetFeed, new r(z2, this, null), continuation);
    }

    @Nullable
    public final Object g0(boolean z2, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return o0(this.gadgetFeed, new s(z2, this, null), continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object h0(boolean z2, @NotNull Continuation<? super wt.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        t tVar;
        if (continuation instanceof t) {
            tVar = (t) continuation;
            int i2 = tVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tVar.label = i2 - Integer.MIN_VALUE;
            } else {
                tVar = new t(continuation);
            }
        } else {
            tVar = new t(continuation);
        }
        Object objA = tVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = tVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            Gadget gadget = (Gadget) this.gadgetFeed.getValue();
            if (gadget == null) {
                return new wt.a.Failure(new at.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetHapticsStatus setHapticsStatus = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetHapticsStatus(gadget, z2);
                tVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                tVar.Z$0 = z2;
                tVar.label = 1;
                objA = gVar.a(setHapticsStatus, null, tVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        wt.a aVar = (wt.a) objA;
        if (aVar != null) {
            if (aVar instanceof wt.a.Failure) {
                return aVar;
            }
            if (aVar instanceof wt.a.Success) {
                return new wt.a.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object i0(boolean z2, @NotNull Continuation<? super wt.a<Unit>> continuation) throws NoWhenBranchMatchedException {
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
                return new wt.a.Failure(new at.b());
            }
            com.disney.wdpro.hawkeye.headless.agt.directive.g gVar = this.directiveExecutor;
            if (gVar != null) {
                com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences setInParkExperiences = new com.disney.wdpro.hawkeye.headless.agt.directive.f.SetInParkExperiences(gadget, z2);
                uVar.L$0 = SpillingKt.nullOutSpilledVariable(gadget);
                uVar.Z$0 = z2;
                uVar.label = 1;
                objA = gVar.a(setInParkExperiences, null, uVar);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return new wt.a.Failure(new at.a(null, 1, null));
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objA);
        wt.a aVar = (wt.a) objA;
        if (aVar != null) {
            if (aVar instanceof wt.a.Failure) {
                return aVar;
            }
            if (aVar instanceof wt.a.Success) {
                return new wt.a.Success(Unit.INSTANCE);
            }
            throw new NoWhenBranchMatchedException();
        }
        return new wt.a.Failure(new at.a(null, 1, null));
    }

    @Nullable
    public final Object j0(@NotNull HawkeyePeripheralPersonalizedColor hawkeyePeripheralPersonalizedColor, @NotNull Continuation<? super wt.a<Boolean>> continuation) {
        return new com.disney.wdpro.hawkeye.headless.agt.directive.operation.g(g1.c()).b(hawkeyePeripheralPersonalizedColor, (Gadget) this.gadgetFeed.getValue(), this.directiveExecutor, continuation);
    }

    @Nullable
    public final Object k0(boolean z2, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        return o0(this.gadgetFeed, new v(z2, this, null), continuation);
    }

    public final void l0(@NotNull String str) {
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
    
        if (zm0.k.P(zm0.k.O(zm0.k.h(zm0.k.U(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.c(r12.alexaDirectiveResponsesChannel).c(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.c.a(r2, r5, r14)), new com.disney.wdpro.hawkeye.headless.agt.e.y(r12, null)), new com.disney.wdpro.hawkeye.headless.agt.e.z(r12, null)), kotlinx.coroutines.g1.b()), r13) == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0160, code lost:
    
        if (r12.emit(r5, r0) == r1) goto L55;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m0(@NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super wt.a<Unit>> continuation) {
        x xVar;
        String endpointId;
        String str;
        wt.a aVar;
        p0 p0Var2;
        String str2;
        String version;
        String version2;
        com.disney.wdpro.hawkeye.headless.agt.directive.g gVar;
        com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion assetsVersion;
        Messages.VersionEventPayload versionPayload;
        com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion assetsVersion2;
        Messages.VersionEventPayload versionPayload2;
        if (continuation instanceof x) {
            xVar = (x) continuation;
            int i2 = xVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xVar.label = i2 - Integer.MIN_VALUE;
            } else {
                xVar = new x(continuation);
            }
        } else {
            xVar = new x(continuation);
        }
        Object obj = xVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = xVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                str2 = (String) xVar.L$2;
                hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) xVar.L$1;
                p0Var2 = (p0) xVar.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Unit unit = Unit.INSTANCE;
            return new wt.a.Success(Unit.INSTANCE);
        }
        ResultKt.throwOnFailure(obj);
        Gadget gadget = (Gadget) this.gadgetFeed.getValue();
        if (gadget == null || (endpointId = gadget.getEndpointId()) == null) {
            return new wt.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
        }
        com.disney.wdpro.hawkeye.headless.agt.directive.g gVar2 = this.directiveExecutor;
        if (gVar2 != null) {
            com.disney.wdpro.hawkeye.headless.agt.directive.f.GetAssetVersion getAssetVersion = new com.disney.wdpro.hawkeye.headless.agt.directive.f.GetAssetVersion(endpointId, dt.b.LED);
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion.class);
            xVar.L$0 = p0Var;
            xVar.L$1 = hawkeyeAGTAssetUpdateConfig;
            xVar.L$2 = endpointId;
            xVar.label = 1;
            Object objA = gVar2.a(getAssetVersion, orCreateKotlinClass, xVar);
            if (objA != coroutine_suspended) {
                p0Var2 = p0Var;
                str2 = endpointId;
                obj = objA;
            }
        } else {
            str = endpointId;
            aVar = null;
            bt.c cVar = this.logger;
            if (aVar != null || (assetsVersion2 = (com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion) wt.b.a(aVar)) == null || (versionPayload2 = assetsVersion2.getVersionPayload()) == null) {
                version = null;
            } else {
                version = versionPayload2.getVersion();
            }
            cVar.a(new bt.b.AssetEvent("Starting OTA : the current version is: " + version));
            if (aVar != null || (assetsVersion = (com.disney.wdpro.hawkeye.headless.agt.directive.i.AssetsVersion) wt.b.a(aVar)) == null || (versionPayload = assetsVersion.getVersionPayload()) == null) {
                version2 = null;
            } else {
                version2 = versionPayload.getVersion();
            }
            if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
                this.logger.a(new bt.b.AssetEvent("Version in device is the same as the intended one."));
                return new wt.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.b("Version in device is the same as the intended one."));
            }
            gVar = this.directiveExecutor;
            if (gVar != null) {
            }
            d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0Var = this._assetOtaState;
            com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a aVar2 = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
            xVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            xVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeAGTAssetUpdateConfig);
            xVar.L$2 = SpillingKt.nullOutSpilledVariable(str);
            xVar.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
            xVar.label = 2;
        }
        return coroutine_suspended;
        aVar = (wt.a) obj;
        p0 p0Var3 = p0Var2;
        str = str2;
        p0Var = p0Var3;
        bt.c cVar2 = this.logger;
        if (aVar != null) {
            version = null;
        } else {
            version = null;
        }
        cVar2.a(new bt.b.AssetEvent("Starting OTA : the current version is: " + version));
        if (aVar != null) {
            version2 = null;
        } else {
            version2 = null;
        }
        if (Intrinsics.areEqual(version2, hawkeyeAGTAssetUpdateConfig.getNewVersion())) {
            this.logger.a(new bt.b.AssetEvent("Version in device is the same as the intended one."));
            return new wt.a.Failure(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.b("Version in device is the same as the intended one."));
        }
        gVar = this.directiveExecutor;
        if (gVar != null) {
        }
        d0<com.disney.wdpro.hawkeye.headless.agt.ota.asset.d> d0Var2 = this._assetOtaState;
        com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a aVar3 = new com.disney.wdpro.hawkeye.headless.agt.ota.asset.d.a(new com.disney.wdpro.hawkeye.headless.agt.ota.asset.a("Device was not properly initialized"));
        xVar.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
        xVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeAGTAssetUpdateConfig);
        xVar.L$2 = SpillingKt.nullOutSpilledVariable(str);
        xVar.L$3 = SpillingKt.nullOutSpilledVariable(aVar);
        xVar.label = 2;
    }

    @Nullable
    public final Object z(@NotNull Continuation<? super wt.a<Unit>> continuation) {
        V();
        return this.peripheral.a(continuation);
    }
}
