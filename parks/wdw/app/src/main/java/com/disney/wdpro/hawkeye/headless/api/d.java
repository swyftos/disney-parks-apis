package com.disney.wdpro.hawkeye.headless.api;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.disney.wdpro.apcommerce.util.RecyclerViewConstants;
import com.disney.wdpro.hawkeye.headless.ble.Advertisement;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStatesDatabase;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.HawkeyePeripheralBatteryStatus;
import qt.HawkeyePeripheralDeviceStatus;
import rt.HawkeyeAGTAssetUpdateConfig;
import zt.HawkeyeDevice;
import zt.HawkeyeDeviceTokenConfig;
import zt.HawkeyePersonalizedColor;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J>\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010 \u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a¢\u0006\u0004\b \u0010!J1\u0010#\u001a\u00020\u001f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001a2\u0006\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J!\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0)0\u00120(H\u0016¢\u0006\u0004\b*\u0010+J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00122\u0006\u0010,\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b.\u0010/J\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0)0\u0012H\u0097@¢\u0006\u0004\b0\u00101J6\u00103\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b3\u00104J.\u00106\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u001f2\u0006\u00105\u001a\u00020\u0013H\u0016¢\u0006\u0004\b8\u00109J\u001e\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00122\u0006\u00105\u001a\u00020\u0013H\u0096@¢\u0006\u0004\b;\u0010<J&\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010>\u001a\u00020=H\u0096@¢\u0006\u0004\b@\u0010AJ6\u0010F\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\n2\u0006\u0010E\u001a\u00020DH\u0096@¢\u0006\u0004\bF\u0010GJ&\u0010J\u001a\b\u0012\u0004\u0012\u00020?0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010I\u001a\u00020HH\u0096@¢\u0006\u0004\bJ\u0010KJ\u001e\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u00122\u0006\u00105\u001a\u00020\u0013H\u0096@¢\u0006\u0004\bM\u0010<J&\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010N\u001a\u00020?H\u0096@¢\u0006\u0004\bO\u0010PJ&\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010N\u001a\u00020?H\u0096@¢\u0006\u0004\bQ\u0010PJ.\u0010T\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\f2\u0006\u0010S\u001a\u00020RH\u0096@¢\u0006\u0004\bT\u0010UJ&\u0010X\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010W\u001a\u00020VH\u0096@¢\u0006\u0004\bX\u0010YJ&\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010N\u001a\u00020?H\u0096@¢\u0006\u0004\bZ\u0010PJ&\u0010[\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010N\u001a\u00020?H\u0096@¢\u0006\u0004\b[\u0010PJ&\u0010]\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00122\u0006\u00105\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020?H\u0096@¢\u0006\u0004\b]\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u0016\u0010`\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010c\u001a\u00020b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010k\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001c\u0010n\u001a\n m*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010q\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010t\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010w\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{¨\u0006|"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/d;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;", "deviceStateDb", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;)V", "Lzt/b;", "device", "", "deviceAddress", "Lkotlinx/coroutines/p0;", "scope", "", "connectionTimeoutInMillis", "Lzt/a;", "retryStrategyType", "Lju/a;", "Lyt/a;", "B", "(Lzt/b;Ljava/lang/String;Lkotlinx/coroutines/p0;JLzt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/d;", "C", "(JLzt/a;)Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/connnection/d;", "", "Lcu/a;", "bleLoggers", "Lpt/a;", "agtLoggers", "", "D", "(Ljava/util/Set;Ljava/util/Set;)V", "bandConnectionKeepAliveTimeout", "E", "(Ljava/util/Set;Ljava/util/Set;J)V", "Lcom/disney/wdpro/hawkeye/headless/api/e;", "e", "()Lcom/disney/wdpro/hawkeye/headless/api/e;", "Lpo0/i;", "", "h", "()Lpo0/i;", "expirationTimestampInMillis", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "r", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "retryStrategy", "t", "(Lkotlinx/coroutines/p0;Lzt/b;JLzt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hub", "n", "(Lyt/a;JLzt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "(Lyt/a;)V", "Lqt/e;", "u", "(Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/d;", "animations", "", "d", "(Lyt/a;Lqt/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coroutineScope", "version", "", "firmwareFile", "l", "(Lyt/a;Lkotlinx/coroutines/p0;Ljava/lang/String;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/h;", "color", "p", "(Lyt/a;Lzt/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/g;", "q", "enabled", "g", "(Lyt/a;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "Lrt/c;", "assetUpdateConfig", "o", "(Lyt/a;Lkotlinx/coroutines/p0;Lrt/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzt/e;", "tokenConfig", "s", "(Lyt/a;Lzt/e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "f", "enable", "m", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStatesDatabase;", "Lcu/c;", "bleLogger", "Lcu/c;", "Lpt/c;", "agtLogger", "Lpt/c;", "Lcom/disney/wdpro/hawkeye/headless/ble/b;", "centralManager", "Lcom/disney/wdpro/hawkeye/headless/ble/b;", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/b;", "deviceOrchestratorCacheManager", "Lcom/disney/wdpro/hawkeye/headless/api/orchestrator/b;", "apiScope", "Lkotlinx/coroutines/p0;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/b;", "findDeviceTokensExpiringBy", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/b;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/a;", "completeBondedDeviceInformation", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/a;", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "permissionsAndFeaturesChecker", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "handshakeInfoRepository", "Lcom/disney/wdpro/hawkeye/headless/agt/handshake/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeHeadlessImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,473:1\n774#2:474\n865#2,2:475\n38#3,2:477\n50#3,3:479\n*S KotlinDebug\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl\n*L\n159#1:474\n159#1:475,2\n241#1:477,2\n463#1:479,3\n*E\n"})
public final class d implements com.disney.wdpro.hawkeye.headless.api.c {
    private pt.c agtLogger;

    @NotNull
    private final p0 apiScope;
    private final Context appContext;
    private cu.c bleLogger;
    private com.disney.wdpro.hawkeye.headless.ble.b centralManager;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.usecases.a completeBondedDeviceInformation;
    private com.disney.wdpro.hawkeye.headless.api.orchestrator.b deviceOrchestratorCacheManager;

    @NotNull
    private final HawkeyeDeviceStatesDatabase deviceStateDb;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.usecases.b findDeviceTokensExpiringBy;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.agt.handshake.c handshakeInfoRepository;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.ble.n permissionsAndFeaturesChecker;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {183, 187, 189, 194, 196, 204}, m = "connect", n = {"scope", "device", "retryStrategy", "deviceAddress", "connectionTimeoutInMillis", "scope", "device", "retryStrategy", "deviceAddress", "cachedOrchestrator", "connectionTimeoutInMillis", "scope", "device", "retryStrategy", "deviceAddress", "cachedOrchestrator", "connectionTimeoutInMillis", "scope", "device", "retryStrategy", "deviceAddress", "cachedOrchestrator", "hub", "connectionTimeoutInMillis", "scope", "device", "retryStrategy", "deviceAddress", "cachedOrchestrator", "hub", "connectionResult", "connectionTimeoutInMillis", "scope", "device", "retryStrategy", "deviceAddress", "cachedOrchestrator", "connectionTimeoutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0"}, v = 1)
    static final class a extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.t(null, null, 0L, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {226, 231, 234, 242}, m = "connect", n = {"hub", "retryStrategy", "connectionTimeoutInMillis", "hub", "retryStrategy", "orchestrator", "connectRetryStrategy", "connectionTimeoutInMillis", "hub", "retryStrategy", "orchestrator", "connectRetryStrategy", "connectionResult", "connectionTimeoutInMillis", "hub", "retryStrategy", "orchestrator", "connectRetryStrategy", "$this$onFailure$iv", "it", "connectionTimeoutInMillis", "$i$f$onFailure", "$i$a$-onFailure-HawkeyeHeadlessImpl$connect$4"}, s = {"L$0", "L$1", "J$0", "L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "I$1"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.n(null, 0L, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d $connectRetryStrategy;
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.orchestrator.a $orchestrator;
        int label;
        final /* synthetic */ d this$0;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/e;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connect$3$1", f = "HawkeyeHeadlessImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.e, Continuation<? super Unit>, Object> {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.e eVar, Continuation<? super Unit> continuation) {
                return create(eVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                com.disney.wdpro.hawkeye.headless.agt.e eVar = (com.disney.wdpro.hawkeye.headless.agt.e) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                pt.c cVar = this.this$0.agtLogger;
                if (cVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                    cVar = null;
                }
                cVar.a(new pt.b.DeviceReadyEvent("Device connected " + eVar.M()));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar, com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar, d dVar2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.$connectRetryStrategy = dVar;
            this.$orchestrator = aVar;
            this.this$0 = dVar2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.$connectRetryStrategy, this.$orchestrator, this.this$0, continuation);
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
            com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar = this.$connectRetryStrategy;
            com.disney.wdpro.hawkeye.headless.agt.e peripheral = this.$orchestrator.getPeripheral();
            a aVar = new a(this.this$0, null);
            this.label = 1;
            Object objA = dVar.a(peripheral, aVar, this);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.d$d, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {273, 277}, m = "connectToDevice", n = {"device", "deviceAddress", "scope", "retryStrategyType", "deviceCoroutineScope", "connectionTimeoutInMillis", "device", "deviceAddress", "scope", "retryStrategyType", "deviceCoroutineScope", "result", "peripheral", "connectionRetryStrategy", "connectionTimeoutInMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0"}, v = 1)
    static final class C0060d extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C0060d(Continuation<? super C0060d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.B(null, null, null, 0L, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "Lyt/b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2", f = "HawkeyeHeadlessImpl.kt", i = {1, 1, 1, 1}, l = {278, 297}, m = "invokeSuspend", n = {"$this$onFailure$iv", "it", "$i$f$onFailure", "$i$a$-onFailure-HawkeyeHeadlessImpl$connectToDevice$2$2"}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeHeadlessImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl$connectToDevice$2\n+ 2 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,473:1\n38#2,2:474\n*S KotlinDebug\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl$connectToDevice$2\n*L\n296#1:474,2\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends yt.b>>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d $connectionRetryStrategy;
        final /* synthetic */ HawkeyeDevice $device;
        final /* synthetic */ p0 $deviceCoroutineScope;
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.e $peripheral;
        final /* synthetic */ p0 $scope;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ d this$0;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/e;", "agtDevice", "Lyt/b;", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;)Lyt/b;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$connectToDevice$2$1", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1, 2, 2, 2}, l = {290, 292, 293}, m = "invokeSuspend", n = {"agtDevice", "orchestrator", "agtDevice", "orchestrator", "agtDevice", "orchestrator", "hub"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
        static final class a extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.e, Continuation<? super yt.b>, Object> {
            final /* synthetic */ HawkeyeDevice $device;
            final /* synthetic */ p0 $deviceCoroutineScope;
            final /* synthetic */ p0 $scope;
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, HawkeyeDevice hawkeyeDevice, p0 p0Var, p0 p0Var2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$device = hawkeyeDevice;
                this.$deviceCoroutineScope = p0Var;
                this.$scope = p0Var2;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.e eVar, Continuation<? super yt.b> continuation) {
                return create(eVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:27:0x00ba  */
            /* JADX WARN: Code duplicated, block: B:28:0x00c0  */
            /* JADX WARN: Code duplicated, block: B:32:0x00de A[RETURN] */
            public final Object invokeSuspend(Object obj) {
                com.disney.wdpro.hawkeye.headless.api.orchestrator.d dVar;
                yt.b bVar;
                com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar2;
                p0 p0Var;
                com.disney.wdpro.hawkeye.headless.agt.e eVar = (com.disney.wdpro.hawkeye.headless.agt.e) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar3 = null;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    pt.c cVar = this.this$0.agtLogger;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar = null;
                    }
                    cVar.a(new pt.b.DeviceReadyEvent("Device connected " + eVar.M()));
                    HawkeyeDevice hawkeyeDevice = this.$device;
                    pt.c cVar2 = this.this$0.agtLogger;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar2 = null;
                    }
                    dVar = new com.disney.wdpro.hawkeye.headless.api.orchestrator.d(hawkeyeDevice, eVar, cVar2, this.$deviceCoroutineScope, this.this$0.deviceStateDb.e());
                    p0 p0Var2 = this.$scope;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
                    this.L$1 = dVar;
                    this.label = 1;
                    if (dVar.f(p0Var2, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    dVar = (com.disney.wdpro.hawkeye.headless.api.orchestrator.d) this.L$1;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        yt.b bVar4 = (yt.b) this.L$2;
                        ResultKt.throwOnFailure(obj);
                        return bVar4;
                    }
                    dVar = (com.disney.wdpro.hawkeye.headless.api.orchestrator.d) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                bVar = (yt.b) obj;
                bVar2 = this.this$0.deviceOrchestratorCacheManager;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                } else {
                    bVar3 = bVar2;
                }
                p0Var = this.this$0.apiScope;
                this.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(dVar);
                this.L$2 = bVar;
                this.label = 3;
                if (bVar3.d(dVar, p0Var, this) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return bVar;
                p0 p0Var3 = this.$scope;
                this.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
                this.L$1 = dVar;
                this.label = 2;
                obj = dVar.z(p0Var3, this);
                if (obj != coroutine_suspended) {
                    bVar = (yt.b) obj;
                    bVar2 = this.this$0.deviceOrchestratorCacheManager;
                    if (bVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                    } else {
                        bVar3 = bVar2;
                    }
                    p0Var = this.this$0.apiScope;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(eVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(dVar);
                    this.L$2 = bVar;
                    this.label = 3;
                    if (bVar3.d(dVar, p0Var, this) != coroutine_suspended) {
                        return bVar;
                    }
                }
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar, com.disney.wdpro.hawkeye.headless.agt.e eVar, d dVar2, HawkeyeDevice hawkeyeDevice, p0 p0Var, p0 p0Var2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$connectionRetryStrategy = dVar;
            this.$peripheral = eVar;
            this.this$0 = dVar2;
            this.$device = hawkeyeDevice;
            this.$deviceCoroutineScope = p0Var;
            this.$scope = p0Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.$connectionRetryStrategy, this.$peripheral, this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar = this.$connectionRetryStrategy;
                com.disney.wdpro.hawkeye.headless.agt.e eVar = this.$peripheral;
                a aVar = new a(this.this$0, this.$device, this.$deviceCoroutineScope, this.$scope, null);
                this.label = 1;
                obj = dVar.a(eVar, aVar, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ju.a aVar2 = (ju.a) this.L$0;
                ResultKt.throwOnFailure(obj);
                return aVar2;
            }
            ResultKt.throwOnFailure(obj);
            ju.a aVar3 = (ju.a) obj;
            com.disney.wdpro.hawkeye.headless.agt.e eVar2 = this.$peripheral;
            if (aVar3 instanceof ju.a.Failure) {
                Exception exception = ((ju.a.Failure) aVar3).getException();
                this.L$0 = aVar3;
                this.L$1 = SpillingKt.nullOutSpilledVariable(exception);
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 2;
                if (eVar2.A(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return aVar3;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<yt.b>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$disconnectDevice$1", f = "HawkeyeHeadlessImpl.kt", i = {1, 1}, l = {252, 253}, m = "invokeSuspend", n = {"it", "$i$a$-let-HawkeyeHeadlessImpl$disconnectDevice$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ yt.a $hub;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(yt.a aVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$hub = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new f(this.$hub, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
        
            if (r2.b(r7, r6) == r0) goto L24;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = null;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar2 = d.this.deviceOrchestratorCacheManager;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar2 = null;
            }
            UUID id = this.$hub.getId();
            this.label = 1;
            obj = bVar2.a(id, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) obj;
            if (aVar != null) {
                com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar3 = d.this.deviceOrchestratorCacheManager;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                } else {
                    bVar = bVar3;
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                this.I$0 = 0;
                this.label = 2;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {468, 470}, m = "enableLeds", n = {"hub", "enable", "hub", "enable"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class g extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.m(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lju/a;", "", "Lzt/b;", "", "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {RecyclerViewConstants.BUTTON_ITEM, 145}, m = "invokeSuspend", n = {"$this$flow", "result", "$this$flow", "result"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class h extends SuspendLambda implements Function2<po0.j<? super ju.a<? extends List<? extends HawkeyeDevice>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lpo0/j;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/a;", "", "e", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl$findDevices$1$1", f = "HawkeyeHeadlessImpl.kt", i = {0}, l = {RecyclerViewConstants.SELECT_ALL_CHECKBOX_ITEM}, m = "invokeSuspend", n = {"e"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function3<po0.j<? super List<? extends Advertisement>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ po0.j<ju.a<? extends List<HawkeyeDevice>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(po0.j<? super ju.a<? extends List<HawkeyeDevice>>> jVar, Continuation<? super a> continuation) {
                super(3, continuation);
                this.$$this$flow = jVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(po0.j<? super List<Advertisement>> jVar, Throwable th, Continuation<? super Unit> continuation) {
                a aVar = new a(this.$$this$flow, continuation);
                aVar.L$0 = th;
                return aVar.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    po0.j<ju.a<? extends List<HawkeyeDevice>>> jVar = this.$$this$flow;
                    ju.a.Failure failure = new ju.a.Failure(new Exception(th));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(th);
                    this.label = 1;
                    if (jVar.emit(failure, this) == coroutine_suspended) {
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
        @SourceDebugExtension({"SMAP\nHawkeyeHeadlessImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl$findDevices$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,473:1\n1563#2:474\n1634#2,3:475\n*S KotlinDebug\n*F\n+ 1 HawkeyeHeadlessImpl.kt\ncom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadlessImpl$findDevices$1$2\n*L\n130#1:474\n130#1:475,3\n*E\n"})
        static final class b<T> implements po0.j {
            final /* synthetic */ po0.j<ju.a<? extends List<HawkeyeDevice>>> $$this$flow;

            /* JADX WARN: Multi-variable type inference failed */
            b(po0.j<? super ju.a<? extends List<HawkeyeDevice>>> jVar) {
                this.$$this$flow = jVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(List<Advertisement> list, Continuation<? super Unit> continuation) {
                po0.j<ju.a<? extends List<HawkeyeDevice>>> jVar = this.$$this$flow;
                List<Advertisement> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (Advertisement advertisement : list2) {
                    arrayList.add(new HawkeyeDevice(null, zt.f.BAND, new HawkeyeDevice.Properties(null, null, null, new HawkeyeDevice.BatteryStatus(null, null, 3, null), 7, null), new HawkeyeDevice.HardwareInfo(advertisement.c(), advertisement.a(), Boxing.boxBoolean(advertisement.getIsBonded()), null, null, 24, null), new HawkeyeDevice.Versions(null, null, 3, null)));
                }
                Object objEmit = jVar.emit(new ju.a.Success(arrayList), continuation);
                return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
            }
        }

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = d.this.new h(continuation);
            hVar.L$0 = obj;
            return hVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x006d, code lost:
        
            if (r2.collect(r3, r11) == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
        
            if (r0.emit(r12, r11) == r1) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0088, code lost:
        
            return r1;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.hawkeye.headless.ble.b bVar;
            po0.j jVar = (po0.j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.ble.b bVar2 = d.this.centralManager;
                if (bVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("centralManager");
                    bVar = null;
                } else {
                    bVar = bVar2;
                }
                ju.a aVarC = com.disney.wdpro.hawkeye.headless.ble.b.c(bVar, 0L, null, 3, null);
                if (aVarC instanceof ju.a.Success) {
                    po0.i iVarH = po0.k.h((po0.i) ((ju.a.Success) aVarC).a(), new a(jVar, null));
                    b bVar3 = new b(jVar);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVarC);
                    this.label = 1;
                } else {
                    if (!(aVarC instanceof ju.a.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVarC);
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

        public final Object invoke(po0.j<? super ju.a<? extends List<HawkeyeDevice>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 1, 1, 1}, l = {317, 318}, m = "getDeviceBatteryStatus", n = {"hub", "hub", "it", "$i$a$-let-HawkeyeHeadlessImpl$getDeviceBatteryStatus$2"}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class i extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.u(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 1}, l = {372, 372}, m = "getDeviceStatus", n = {"hub", "hub"}, s = {"L$0", "L$0"}, v = 1)
    static final class j extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.q(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {1, 1}, l = {156, 162}, m = "getPreviouslyBondedDevices", n = {"bondedDevicesResult", "magicBands"}, s = {"L$0", "L$1"}, v = 1)
    static final class k extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.j(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1, 1, 1}, l = {329, 330}, m = "playAnimation", n = {"hub", "animations", "hub", "animations", "it", "$i$a$-let-HawkeyeHeadlessImpl$playAnimation$2"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    static final class l extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.d(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {425, 425}, m = "setBleTokens", n = {"hub", "tokenConfig", "hub", "tokenConfig"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class m extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        m(Continuation<? super m> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.s(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {442, 444}, m = "setGestureAccessibility", n = {"hub", "enabled", "hub", "enabled"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class n extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        n(Continuation<? super n> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.c(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {383, 384}, m = "setHapticFeedbackEnabled", n = {"hub", "enabled", "hub", "enabled"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class o extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.g(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {398, 399}, m = "setInParkExperiencesEnabled", n = {"hub", "enabled", "hub", "enabled"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class p extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        p(Continuation<? super p> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.b(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {355, 356}, m = "setPersonalizedColor", n = {"hub", "color", "hub", "color"}, s = {"L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class q extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        q(Continuation<? super q> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.p(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 1, 1}, l = {454, 456}, m = "setReducedBrightness", n = {"hub", "enabled", "hub", "enabled"}, s = {"L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class r extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        r(Continuation<? super r> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.f(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 1, 1, 1}, l = {413, 413}, m = "startAssetUpdate", n = {"hub", "coroutineScope", "assetUpdateConfig", "hub", "coroutineScope", "assetUpdateConfig"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 1)
    static final class s extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        s(Continuation<? super s> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.o(null, null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadlessImpl", f = "HawkeyeHeadlessImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {345, 346}, m = "updateFirmware", n = {"hub", "coroutineScope", "version", "firmwareFile", "hub", "coroutineScope", "version", "firmwareFile"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class t extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        t(Continuation<? super t> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.l(null, null, null, null, this);
        }
    }

    public d(@NotNull Context context, @NotNull HawkeyeDeviceStatesDatabase hawkeyeDeviceStatesDatabase) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hawkeyeDeviceStatesDatabase, "deviceStateDb");
        this.deviceStateDb = hawkeyeDeviceStatesDatabase;
        this.apiScope = q0.b();
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        com.disney.wdpro.hawkeye.headless.device_db.b bVarE = hawkeyeDeviceStatesDatabase.e();
        com.disney.wdpro.hawkeye.headless.api.usecases.c cVar = new com.disney.wdpro.hawkeye.headless.api.usecases.c(bVarE);
        this.handshakeInfoRepository = new au.a(hawkeyeDeviceStatesDatabase.f());
        this.findDeviceTokensExpiringBy = new com.disney.wdpro.hawkeye.headless.api.usecases.b(bVarE, cVar);
        this.completeBondedDeviceInformation = new com.disney.wdpro.hawkeye.headless.api.usecases.a(bVarE, cVar);
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext");
        this.permissionsAndFeaturesChecker = new com.disney.wdpro.hawkeye.headless.ble.o(applicationContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x012c, code lost:
    
        if (r0 == r9) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(HawkeyeDevice hawkeyeDevice, String str, p0 p0Var, long j2, zt.a aVar, Continuation<? super ju.a<? extends yt.a>> continuation) throws NoWhenBranchMatchedException {
        C0060d c0060d;
        p0 p0VarB;
        p0 p0Var2;
        long j3;
        zt.a aVar2;
        String str2;
        HawkeyeDevice hawkeyeDevice2;
        if (continuation instanceof C0060d) {
            c0060d = (C0060d) continuation;
            int i2 = c0060d.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0060d.label = i2 - Integer.MIN_VALUE;
            } else {
                c0060d = new C0060d(continuation);
            }
        } else {
            c0060d = new C0060d(continuation);
        }
        C0060d c0060d2 = c0060d;
        Object objB = c0060d2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c0060d2.label;
        pt.c cVar = null;
        if (i3 != 0) {
            if (i3 == 1) {
                long j4 = c0060d2.J$0;
                p0VarB = (p0) c0060d2.L$4;
                zt.a aVar3 = (zt.a) c0060d2.L$3;
                p0Var2 = (p0) c0060d2.L$2;
                str2 = (String) c0060d2.L$1;
                HawkeyeDevice hawkeyeDevice3 = (HawkeyeDevice) c0060d2.L$0;
                ResultKt.throwOnFailure(objB);
                hawkeyeDevice2 = hawkeyeDevice3;
                j3 = j4;
                aVar2 = aVar3;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            return (ju.a) objB;
        }
        ResultKt.throwOnFailure(objB);
        p0VarB = q0.b();
        com.disney.wdpro.hawkeye.headless.ble.b bVar = this.centralManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centralManager");
            bVar = null;
        }
        Context context = this.appContext;
        Intrinsics.checkNotNullExpressionValue(context, "appContext");
        c0060d2.L$0 = hawkeyeDevice;
        c0060d2.L$1 = SpillingKt.nullOutSpilledVariable(str);
        p0Var2 = p0Var;
        c0060d2.L$2 = p0Var2;
        c0060d2.L$3 = aVar;
        c0060d2.L$4 = p0VarB;
        j3 = j2;
        c0060d2.J$0 = j3;
        c0060d2.label = 1;
        objB = bVar.b(context, str, p0VarB, c0060d2);
        if (objB != coroutine_suspended) {
            aVar2 = aVar;
            str2 = str;
            hawkeyeDevice2 = hawkeyeDevice;
        }
        return coroutine_suspended;
        p0 p0Var3 = p0VarB;
        p0 p0Var4 = p0Var2;
        ju.a aVar4 = (ju.a) objB;
        if (!(aVar4 instanceof ju.a.Success)) {
            if (aVar4 instanceof ju.a.Failure) {
                return aVar4;
            }
            throw new NoWhenBranchMatchedException();
        }
        com.disney.wdpro.hawkeye.headless.ble.h hVar = (com.disney.wdpro.hawkeye.headless.ble.h) ((ju.a.Success) aVar4).a();
        pt.c cVar2 = this.agtLogger;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
        } else {
            cVar = cVar2;
        }
        com.disney.wdpro.hawkeye.headless.agt.e eVarA = com.disney.wdpro.hawkeye.headless.agt.f.a(hVar, cVar, p0Var3, this.handshakeInfoRepository);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVarC = C(j3, aVar2);
        l0 l0VarA = g1.a();
        e eVar = new e(dVarC, eVarA, this, hawkeyeDevice2, p0Var3, p0Var4, null);
        c0060d2.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice2);
        c0060d2.L$1 = SpillingKt.nullOutSpilledVariable(str2);
        c0060d2.L$2 = SpillingKt.nullOutSpilledVariable(p0Var4);
        c0060d2.L$3 = SpillingKt.nullOutSpilledVariable(aVar2);
        c0060d2.L$4 = SpillingKt.nullOutSpilledVariable(p0Var3);
        c0060d2.L$5 = SpillingKt.nullOutSpilledVariable(aVar4);
        c0060d2.L$6 = SpillingKt.nullOutSpilledVariable(eVarA);
        c0060d2.L$7 = SpillingKt.nullOutSpilledVariable(dVarC);
        c0060d2.J$0 = j3;
        c0060d2.label = 2;
        objB = kotlinx.coroutines.i.g(l0VarA, eVar, c0060d2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d C(long timeoutInMillis, zt.a retryStrategyType) throws NoWhenBranchMatchedException {
        pt.c cVar;
        pt.c cVar2 = null;
        if (Intrinsics.areEqual(retryStrategyType, zt.a.C0128a.INSTANCE)) {
            pt.c cVar3 = this.agtLogger;
            if (cVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
            } else {
                cVar2 = cVar3;
            }
            return new com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.e(cVar2, timeoutInMillis);
        }
        if (!(retryStrategyType instanceof zt.a.b)) {
            throw new NoWhenBranchMatchedException();
        }
        int times = ((zt.a.b) retryStrategyType).getTimes();
        pt.c cVar4 = this.agtLogger;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
            cVar = null;
        } else {
            cVar = cVar4;
        }
        return new com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.f(times, timeoutInMillis, cVar, null);
    }

    public final void D(@NotNull Set<? extends cu.a> bleLoggers, @NotNull Set<? extends pt.a> agtLoggers) {
        Intrinsics.checkNotNullParameter(bleLoggers, "bleLoggers");
        Intrinsics.checkNotNullParameter(agtLoggers, "agtLoggers");
        E(bleLoggers, agtLoggers, com.disney.wdpro.hawkeye.domain.guest.repository.a.EXTRACT_PROFILE_DATA_TIMEOUT);
    }

    public final void E(@NotNull Set<? extends cu.a> bleLoggers, @NotNull Set<? extends pt.a> agtLoggers, long bandConnectionKeepAliveTimeout) {
        Intrinsics.checkNotNullParameter(bleLoggers, "bleLoggers");
        Intrinsics.checkNotNullParameter(agtLoggers, "agtLoggers");
        pt.c cVar = null;
        this.bleLogger = new cu.d(null, bleLoggers, 1, null);
        this.agtLogger = new pt.d(null, agtLoggers, 1, null);
        cu.c cVar2 = this.bleLogger;
        if (cVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleLogger");
            cVar2 = null;
        }
        cu.c cVar3 = this.bleLogger;
        if (cVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bleLogger");
            cVar3 = null;
        }
        this.centralManager = new com.disney.wdpro.hawkeye.headless.ble.d(cVar2, new com.disney.wdpro.hawkeye.headless.ble.g(cVar3, this.permissionsAndFeaturesChecker), this.permissionsAndFeaturesChecker);
        pt.c cVar4 = this.agtLogger;
        if (cVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
        } else {
            cVar = cVar4;
        }
        this.deviceOrchestratorCacheManager = new com.disney.wdpro.hawkeye.headless.api.orchestrator.c(cVar, bandConnectionKeepAliveTimeout);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        p pVar;
        if (continuation instanceof p) {
            pVar = (p) continuation;
            int i2 = pVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pVar.label = i2 - Integer.MIN_VALUE;
            } else {
                pVar = new p(continuation);
            }
        } else {
            pVar = new p(continuation);
        }
        Object objA = pVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = pVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                z = pVar.Z$0;
                aVar = (yt.a) pVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        pVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        pVar.Z$0 = z;
        pVar.label = 1;
        objA = bVar.a(id, pVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            pVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            pVar.Z$0 = z;
            pVar.label = 2;
            objA = aVar3.d(z, pVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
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
        Object objA = nVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = nVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                z = nVar.Z$0;
                aVar = (yt.a) nVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        nVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        nVar.Z$0 = z;
        nVar.label = 1;
        objA = bVar.a(id, nVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            nVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            nVar.Z$0 = z;
            nVar.label = 2;
            objA = aVar3.n(z, nVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0090, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object d(@NotNull yt.a aVar, @NotNull qt.d dVar, @NotNull Continuation<? super ju.a<Boolean>> continuation) throws NoWhenBranchMatchedException {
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
        Object objA = lVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            lVar.L$1 = dVar;
            lVar.label = 1;
            objA = bVar.a(id, lVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            dVar = (qt.d) lVar.L$1;
            aVar = (yt.a) lVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 instanceof ju.a.Success) {
            return new ju.a.Success(((ju.a.Success) aVar2).a());
        }
        if (aVar2 instanceof ju.a.Failure) {
            return new ju.a.Failure(((ju.a.Failure) aVar2).getException());
        }
        throw new NoWhenBranchMatchedException();
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 == null) {
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        lVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        lVar.L$1 = SpillingKt.nullOutSpilledVariable(dVar);
        lVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar3);
        lVar.I$0 = 0;
        lVar.label = 2;
        objA = aVar3.k(dVar, lVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @NotNull
    public com.disney.wdpro.hawkeye.headless.api.e e() throws NoWhenBranchMatchedException {
        ju.a<Unit> aVarA = this.permissionsAndFeaturesChecker.a();
        if (aVarA instanceof ju.a.Failure) {
            Exception exception = ((ju.a.Failure) aVarA).getException();
            return exception instanceof com.disney.wdpro.hawkeye.headless.ble.p ? new com.disney.wdpro.hawkeye.headless.api.e.PermissionsNeeded((com.disney.wdpro.hawkeye.headless.ble.p) exception) : new com.disney.wdpro.hawkeye.headless.api.e.Unknown(exception);
        }
        if (aVarA instanceof ju.a.Success) {
            return com.disney.wdpro.hawkeye.headless.api.e.b.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object f(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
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
        if (i3 != 0) {
            if (i3 == 1) {
                z = rVar.Z$0;
                aVar = (yt.a) rVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        rVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        rVar.Z$0 = z;
        rVar.label = 1;
        objA = bVar.a(id, rVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            rVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            rVar.Z$0 = z;
            rVar.label = 2;
            objA = aVar3.g(z, rVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object g(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        o oVar;
        if (continuation instanceof o) {
            oVar = (o) continuation;
            int i2 = oVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oVar.label = i2 - Integer.MIN_VALUE;
            } else {
                oVar = new o(continuation);
            }
        } else {
            oVar = new o(continuation);
        }
        Object objA = oVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                z = oVar.Z$0;
                aVar = (yt.a) oVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        oVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        oVar.Z$0 = z;
        oVar.label = 1;
        objA = bVar.a(id, oVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            oVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            oVar.Z$0 = z;
            oVar.label = 2;
            objA = aVar3.h(z, oVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @NotNull
    public po0.i<ju.a<List<HawkeyeDevice>>> h() {
        return po0.k.K(new h(null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b2, code lost:
    
        if (r11 == r1) goto L37;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @SuppressLint({"MissingPermission"})
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(@NotNull Continuation<? super ju.a<? extends List<HawkeyeDevice>>> continuation) throws NoWhenBranchMatchedException {
        k kVar;
        if (continuation instanceof k) {
            kVar = (k) continuation;
            int i2 = kVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kVar.label = i2 - Integer.MIN_VALUE;
            } else {
                kVar = new k(continuation);
            }
        } else {
            kVar = new k(continuation);
        }
        Object objA = kVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = kVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            return new ju.a.Success((List) objA);
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.ble.b bVar = this.centralManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("centralManager");
            bVar = null;
        }
        kVar.label = 1;
        objA = bVar.a(kVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        ju.a aVar = (ju.a) objA;
        if (aVar instanceof ju.a.Failure) {
            return aVar;
        }
        if (!(aVar instanceof ju.a.Success)) {
            throw new NoWhenBranchMatchedException();
        }
        Iterable iterable = (Iterable) ((ju.a.Success) aVar).a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            if (bluetoothDevice.getName() != null) {
                String name = bluetoothDevice.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.contains$default(name, "MagicBand", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
        }
        com.disney.wdpro.hawkeye.headless.api.usecases.a aVar2 = this.completeBondedDeviceInformation;
        kVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        kVar.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
        kVar.label = 2;
        objA = aVar2.c(arrayList, kVar);
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.c
    public void k(@NotNull yt.a hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        kotlinx.coroutines.i.d(this.apiScope, (CoroutineContext) null, (r0) null, new f(hub, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a5, code lost:
    
        if (r11 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object l(@NotNull yt.a aVar, @NotNull p0 p0Var, @NotNull String str, @NotNull byte[] bArr, @NotNull Continuation<? super ju.a<Unit>> continuation) {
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
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            tVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            tVar.L$1 = p0Var;
            tVar.L$2 = str;
            tVar.L$3 = bArr;
            tVar.label = 1;
            objA = bVar.a(id, tVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            bArr = (byte[]) tVar.L$3;
            str = (String) tVar.L$2;
            p0Var = (p0) tVar.L$1;
            aVar = (yt.a) tVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 != null) {
            return aVar2;
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            tVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            tVar.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
            tVar.L$2 = SpillingKt.nullOutSpilledVariable(str);
            tVar.L$3 = SpillingKt.nullOutSpilledVariable(bArr);
            tVar.label = 2;
            objA = aVar3.b(p0Var, str, bArr, tVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m(@NotNull yt.a aVar, boolean z, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i2 = gVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gVar.label = i2 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objA = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                z = gVar.Z$0;
                aVar = (yt.a) gVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        gVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        gVar.Z$0 = z;
        gVar.label = 1;
        objA = bVar.a(id, gVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            gVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            gVar.Z$0 = z;
            gVar.label = 2;
            objA = aVar3.p(!z, gVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134 A[PHI: r2 r5 r11 r13 r14 r15
  0x0134: PHI (r2v6 zt.a) = (r2v4 zt.a), (r2v10 zt.a) binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r5v4 yt.a) = (r5v3 yt.a), (r5v5 yt.a) binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r11v5 long) = (r11v4 long), (r11v6 long) binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r13v3 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d) = 
  (r13v1 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d)
  (r13v6 com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d)
 binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r14v5 com.disney.wdpro.hawkeye.headless.api.orchestrator.a) = 
  (r14v3 com.disney.wdpro.hawkeye.headless.api.orchestrator.a)
  (r14v7 com.disney.wdpro.hawkeye.headless.api.orchestrator.a)
 binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]
  0x0134: PHI (r15v13 ju.a) = (r15v11 ju.a), (r15v15 ju.a) binds: [B:36:0x00f3, B:44:0x012d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    public Object n(@NotNull yt.a aVar, long j2, @NotNull zt.a aVar2, @NotNull Continuation<? super ju.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        b bVar;
        yt.a aVar3;
        long j3;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar;
        zt.a aVar4;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar5;
        ju.a aVar6;
        long j4;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVar2;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar7;
        zt.a aVar8;
        yt.a aVar9;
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
        Object objA = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = bVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar2 = this.deviceOrchestratorCacheManager;
            if (bVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar2 = null;
            }
            UUID id = aVar.getId();
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            bVar.L$1 = aVar2;
            bVar.J$0 = j2;
            bVar.label = 1;
            objA = bVar2.a(id, bVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            j2 = bVar.J$0;
            aVar2 = (zt.a) bVar.L$1;
            aVar = (yt.a) bVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 == 2) {
                j3 = bVar.J$0;
                dVar = (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d) bVar.L$3;
                aVar5 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) bVar.L$2;
                aVar4 = (zt.a) bVar.L$1;
                aVar3 = (yt.a) bVar.L$0;
                ResultKt.throwOnFailure(objA);
                aVar6 = (ju.a) objA;
                if (!(aVar6 instanceof ju.a.Failure)) {
                    if (aVar6 instanceof ju.a.Failure) {
                        Exception exception = ((ju.a.Failure) aVar6).getException();
                        bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                        bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                        bVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                        bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
                        bVar.L$4 = aVar6;
                        bVar.L$5 = SpillingKt.nullOutSpilledVariable(exception);
                        bVar.J$0 = j3;
                        bVar.I$0 = 0;
                        bVar.I$1 = 0;
                        bVar.label = 4;
                        if (aVar5.o(bVar) == coroutine_suspended) {
                        }
                    }
                    return aVar6;
                }
                if (aVar6 instanceof ju.a.Success) {
                    throw new NoWhenBranchMatchedException();
                }
                l0 l0VarA = g1.a();
                c cVar = new c(dVar, aVar5, this, null);
                bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                bVar.L$2 = aVar5;
                bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
                bVar.L$4 = SpillingKt.nullOutSpilledVariable(aVar6);
                bVar.J$0 = j3;
                bVar.label = 3;
                objA = kotlinx.coroutines.i.g(l0VarA, cVar, bVar);
                if (objA != coroutine_suspended) {
                    j4 = j3;
                    dVar2 = dVar;
                    aVar7 = aVar5;
                    aVar8 = aVar4;
                    aVar9 = aVar3;
                }
                return coroutine_suspended;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ju.a aVar10 = (ju.a) bVar.L$4;
                ResultKt.throwOnFailure(objA);
                return aVar10;
            }
            j4 = bVar.J$0;
            dVar2 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d) bVar.L$3;
            aVar7 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) bVar.L$2;
            aVar8 = (zt.a) bVar.L$1;
            aVar9 = (yt.a) bVar.L$0;
            ResultKt.throwOnFailure(objA);
        }
        aVar6 = (ju.a) objA;
        aVar3 = aVar9;
        aVar4 = aVar8;
        aVar5 = aVar7;
        dVar = dVar2;
        j3 = j4;
        if (aVar6 instanceof ju.a.Failure) {
            Exception exception2 = ((ju.a.Failure) aVar6).getException();
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
            bVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
            bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
            bVar.L$4 = aVar6;
            bVar.L$5 = SpillingKt.nullOutSpilledVariable(exception2);
            bVar.J$0 = j3;
            bVar.I$0 = 0;
            bVar.I$1 = 0;
            bVar.label = 4;
            if (aVar5.o(bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return aVar6;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar11 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar11 == null) {
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        com.disney.wdpro.hawkeye.headless.api.orchestrator.connnection.d dVarC = C(j2, aVar2);
        bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
        bVar.L$2 = aVar11;
        bVar.L$3 = dVarC;
        bVar.J$0 = j2;
        bVar.label = 2;
        Object objA2 = aVar11.a(bVar);
        if (objA2 != coroutine_suspended) {
            aVar3 = aVar;
            j3 = j2;
            dVar = dVarC;
            aVar4 = aVar2;
            aVar5 = aVar11;
            objA = objA2;
            aVar6 = (ju.a) objA;
            if (!(aVar6 instanceof ju.a.Failure)) {
                if (aVar6 instanceof ju.a.Failure) {
                    Exception exception3 = ((ju.a.Failure) aVar6).getException();
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
                    bVar.L$4 = aVar6;
                    bVar.L$5 = SpillingKt.nullOutSpilledVariable(exception3);
                    bVar.J$0 = j3;
                    bVar.I$0 = 0;
                    bVar.I$1 = 0;
                    bVar.label = 4;
                    if (aVar5.o(bVar) == coroutine_suspended) {
                    }
                }
                return aVar6;
            }
            if (aVar6 instanceof ju.a.Success) {
                throw new NoWhenBranchMatchedException();
            }
            l0 l0VarA2 = g1.a();
            c cVar2 = new c(dVar, aVar5, this, null);
            bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
            bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
            bVar.L$2 = aVar5;
            bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
            bVar.L$4 = SpillingKt.nullOutSpilledVariable(aVar6);
            bVar.J$0 = j3;
            bVar.label = 3;
            objA = kotlinx.coroutines.i.g(l0VarA2, cVar2, bVar);
            if (objA != coroutine_suspended) {
                j4 = j3;
                dVar2 = dVar;
                aVar7 = aVar5;
                aVar8 = aVar4;
                aVar9 = aVar3;
                aVar6 = (ju.a) objA;
                aVar3 = aVar9;
                aVar4 = aVar8;
                aVar5 = aVar7;
                dVar = dVar2;
                j3 = j4;
                if (aVar6 instanceof ju.a.Failure) {
                    Exception exception4 = ((ju.a.Failure) aVar6).getException();
                    bVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar3);
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                    bVar.L$3 = SpillingKt.nullOutSpilledVariable(dVar);
                    bVar.L$4 = aVar6;
                    bVar.L$5 = SpillingKt.nullOutSpilledVariable(exception4);
                    bVar.J$0 = j3;
                    bVar.I$0 = 0;
                    bVar.I$1 = 0;
                    bVar.label = 4;
                    if (aVar5.o(bVar) == coroutine_suspended) {
                    }
                }
                return aVar6;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0094, code lost:
    
        if (r10 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(@NotNull yt.a aVar, @NotNull p0 p0Var, @NotNull HawkeyeAGTAssetUpdateConfig hawkeyeAGTAssetUpdateConfig, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        s sVar;
        if (continuation instanceof s) {
            sVar = (s) continuation;
            int i2 = sVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sVar.label = i2 - Integer.MIN_VALUE;
            } else {
                sVar = new s(continuation);
            }
        } else {
            sVar = new s(continuation);
        }
        Object objA = sVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            sVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            sVar.L$1 = p0Var;
            sVar.L$2 = hawkeyeAGTAssetUpdateConfig;
            sVar.label = 1;
            objA = bVar.a(id, sVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            hawkeyeAGTAssetUpdateConfig = (HawkeyeAGTAssetUpdateConfig) sVar.L$2;
            p0Var = (p0) sVar.L$1;
            aVar = (yt.a) sVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 != null) {
            return aVar2;
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            sVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            sVar.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
            sVar.L$2 = SpillingKt.nullOutSpilledVariable(hawkeyeAGTAssetUpdateConfig);
            sVar.label = 2;
            objA = aVar3.j(p0Var, hawkeyeAGTAssetUpdateConfig, sVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object p(@NotNull yt.a aVar, @NotNull HawkeyePersonalizedColor hawkeyePersonalizedColor, @NotNull Continuation<? super ju.a<Boolean>> continuation) {
        q qVar;
        if (continuation instanceof q) {
            qVar = (q) continuation;
            int i2 = qVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qVar.label = i2 - Integer.MIN_VALUE;
            } else {
                qVar = new q(continuation);
            }
        } else {
            qVar = new q(continuation);
        }
        Object objA = qVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = qVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            qVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            qVar.L$1 = hawkeyePersonalizedColor;
            qVar.label = 1;
            objA = bVar.a(id, qVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            hawkeyePersonalizedColor = (HawkeyePersonalizedColor) qVar.L$1;
            aVar = (yt.a) qVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 != null) {
            return aVar2;
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            qVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            qVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyePersonalizedColor);
            qVar.label = 2;
            objA = aVar3.s(hawkeyePersonalizedColor, qVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (r8 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object q(@NotNull yt.a aVar, @NotNull Continuation<? super ju.a<HawkeyePeripheralDeviceStatus>> continuation) {
        j jVar;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i2 = jVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jVar.label = i2 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objA = jVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                aVar = (yt.a) jVar.L$0;
                ResultKt.throwOnFailure(objA);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objA);
            }
            ju.a aVar2 = (ju.a) objA;
            if (aVar2 != null) {
                return aVar2;
            }
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        ResultKt.throwOnFailure(objA);
        com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
            bVar = null;
        }
        UUID id = aVar.getId();
        jVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        jVar.label = 1;
        objA = bVar.a(id, jVar);
        if (objA != coroutine_suspended) {
        }
        return coroutine_suspended;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            jVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            jVar.label = 2;
            objA = aVar3.l(jVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    public Object r(long j2, @NotNull Continuation<? super ju.a<? extends com.disney.wdpro.hawkeye.headless.api.usecases.d>> continuation) {
        return this.findDeviceTokensExpiringBy.c(this, j2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        if (r9 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(@NotNull yt.a aVar, @NotNull HawkeyeDeviceTokenConfig hawkeyeDeviceTokenConfig, @NotNull Continuation<? super ju.a<Unit>> continuation) {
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
        Object objA = mVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = mVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            mVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            mVar.L$1 = hawkeyeDeviceTokenConfig;
            mVar.label = 1;
            objA = bVar.a(id, mVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            hawkeyeDeviceTokenConfig = (HawkeyeDeviceTokenConfig) mVar.L$1;
            aVar = (yt.a) mVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 != null) {
            return aVar2;
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 != null) {
            mVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            mVar.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDeviceTokenConfig);
            mVar.label = 2;
            objA = aVar3.r(hawkeyeDeviceTokenConfig, mVar);
        }
        return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x0133  */
    /* JADX WARN: Code duplicated, block: B:36:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x017b  */
    /* JADX WARN: Code duplicated, block: B:43:0x018f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0193  */
    /* JADX WARN: Code duplicated, block: B:49:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:54:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0224  */
    /* JADX WARN: Code duplicated, block: B:61:0x022f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0261 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0262  */
    /* JADX WARN: Code duplicated, block: B:67:0x0266  */
    /* JADX WARN: Code duplicated, block: B:69:0x026c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0272  */
    /* JADX WARN: Code duplicated, block: B:73:0x0276  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    public Object t(@NotNull p0 p0Var, @NotNull HawkeyeDevice hawkeyeDevice, long j2, @NotNull zt.a aVar, @NotNull Continuation<? super ju.a<? extends yt.a>> continuation) throws NoWhenBranchMatchedException {
        a aVar2;
        Object obj;
        HawkeyeDevice hawkeyeDevice2;
        zt.a aVar3;
        String str;
        p0 p0Var2;
        long j3;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar4;
        pt.c cVar;
        Object objB;
        pt.c cVar2;
        Object objI;
        HawkeyeDevice hawkeyeDevice3;
        p0 p0Var3;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar5;
        zt.a aVar6;
        long j4;
        pt.c cVar3;
        yt.a hub;
        Object objN;
        long j5;
        zt.a aVar7;
        yt.a aVar8;
        String str2;
        HawkeyeDevice hawkeyeDevice4;
        pt.c cVar4;
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar9;
        ju.a aVar10;
        if (continuation instanceof a) {
            aVar2 = (a) continuation;
            int i2 = aVar2.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar2.label = i2 - Integer.MIN_VALUE;
            } else {
                aVar2 = new a(continuation);
            }
        } else {
            aVar2 = new a(continuation);
        }
        a aVar11 = aVar2;
        Object obj2 = aVar11.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (aVar11.label) {
            case 0:
                ResultKt.throwOnFailure(obj2);
                String deviceAddress = hawkeyeDevice.getHardwareInfo().getDeviceAddress();
                if (deviceAddress == null) {
                    return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.a("MAC address was null!"));
                }
                com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
                if (bVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                    bVar = null;
                }
                aVar11.L$0 = p0Var;
                aVar11.L$1 = hawkeyeDevice;
                aVar11.L$2 = aVar;
                aVar11.L$3 = deviceAddress;
                aVar11.J$0 = j2;
                aVar11.label = 1;
                Object objC = bVar.c(deviceAddress, aVar11);
                if (objC != coroutine_suspended) {
                    obj = objC;
                    hawkeyeDevice2 = hawkeyeDevice;
                    aVar3 = aVar;
                    str = deviceAddress;
                    p0Var2 = p0Var;
                    j3 = j2;
                    aVar4 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) obj;
                    if (aVar4 != null) {
                        cVar2 = this.agtLogger;
                        if (cVar2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                            cVar2 = null;
                        }
                        cVar2.a(new pt.b.OrchestratorConnectionEvent("Found cached Orchestrator: " + aVar4.getHub().getId()));
                        aVar11.L$0 = p0Var2;
                        aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice2);
                        aVar11.L$2 = aVar3;
                        aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        aVar11.L$4 = aVar4;
                        aVar11.J$0 = j3;
                        aVar11.label = 2;
                        objI = aVar4.i(aVar11);
                        if (objI != coroutine_suspended) {
                            p0 p0Var4 = p0Var2;
                            hawkeyeDevice3 = hawkeyeDevice2;
                            obj2 = objI;
                            p0Var3 = p0Var4;
                            long j6 = j3;
                            aVar5 = aVar4;
                            aVar6 = aVar3;
                            j4 = j6;
                            if (((Boolean) obj2).booleanValue()) {
                                cVar4 = this.agtLogger;
                                if (cVar4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                                    cVar4 = null;
                                }
                                cVar4.a(new pt.b.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                                aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                                aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                                aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                aVar11.L$4 = aVar5;
                                aVar11.J$0 = j4;
                                aVar11.label = 3;
                                if (aVar5.f(p0Var3, aVar11) != coroutine_suspended) {
                                    aVar9 = aVar5;
                                    return new ju.a.Success(aVar9.getHub());
                                }
                            } else {
                                cVar3 = this.agtLogger;
                                if (cVar3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                                    cVar3 = null;
                                }
                                cVar3.a(new pt.b.OrchestratorConnectionEvent("Device was not connected, connecting"));
                                hub = aVar5.getHub();
                                yt.a hub2 = aVar5.getHub();
                                aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                                aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                                aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                aVar11.L$4 = aVar5;
                                aVar11.L$5 = hub;
                                aVar11.J$0 = j4;
                                aVar11.label = 4;
                                zt.a aVar12 = aVar6;
                                long j7 = j4;
                                objN = n(hub2, j7, aVar12, aVar11);
                                j5 = j7;
                                aVar7 = aVar12;
                                if (objN != coroutine_suspended) {
                                    obj2 = objN;
                                    aVar8 = hub;
                                    str2 = str;
                                    hawkeyeDevice4 = hawkeyeDevice3;
                                    aVar10 = (ju.a) obj2;
                                    if (aVar10 instanceof ju.a.Failure) {
                                        if (aVar10 instanceof ju.a.Success) {
                                            return new ju.a.Success(aVar8);
                                        }
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice4);
                                    aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar7);
                                    aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                    aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar5);
                                    aVar11.L$5 = SpillingKt.nullOutSpilledVariable(aVar8);
                                    aVar11.L$6 = aVar10;
                                    aVar11.J$0 = j5;
                                    aVar11.label = 5;
                                    if (aVar5.o(aVar11) != coroutine_suspended) {
                                        return aVar10;
                                    }
                                }
                            }
                        }
                    } else {
                        cVar = this.agtLogger;
                        if (cVar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                            cVar = null;
                        }
                        cVar.a(new pt.b.OrchestratorConnectionEvent("Orchestrator not found, trying to create one"));
                        aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                        aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice2);
                        aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar3);
                        aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                        aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar4);
                        aVar11.J$0 = j3;
                        aVar11.label = 6;
                        objB = B(hawkeyeDevice2, str, p0Var2, j3, aVar3, aVar11);
                        if (objB == coroutine_suspended) {
                            return objB;
                        }
                    }
                }
                return coroutine_suspended;
            case 1:
                long j8 = aVar11.J$0;
                String str3 = (String) aVar11.L$3;
                zt.a aVar13 = (zt.a) aVar11.L$2;
                HawkeyeDevice hawkeyeDevice5 = (HawkeyeDevice) aVar11.L$1;
                p0Var2 = (p0) aVar11.L$0;
                ResultKt.throwOnFailure(obj2);
                obj = obj2;
                hawkeyeDevice2 = hawkeyeDevice5;
                j3 = j8;
                aVar3 = aVar13;
                str = str3;
                aVar4 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) obj;
                if (aVar4 != null) {
                    cVar2 = this.agtLogger;
                    if (cVar2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar2 = null;
                    }
                    cVar2.a(new pt.b.OrchestratorConnectionEvent("Found cached Orchestrator: " + aVar4.getHub().getId()));
                    aVar11.L$0 = p0Var2;
                    aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice2);
                    aVar11.L$2 = aVar3;
                    aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    aVar11.L$4 = aVar4;
                    aVar11.J$0 = j3;
                    aVar11.label = 2;
                    objI = aVar4.i(aVar11);
                    if (objI != coroutine_suspended) {
                        p0 p0Var5 = p0Var2;
                        hawkeyeDevice3 = hawkeyeDevice2;
                        obj2 = objI;
                        p0Var3 = p0Var5;
                        long j9 = j3;
                        aVar5 = aVar4;
                        aVar6 = aVar3;
                        j4 = j9;
                        if (((Boolean) obj2).booleanValue()) {
                            cVar4 = this.agtLogger;
                            if (cVar4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                                cVar4 = null;
                            }
                            cVar4.a(new pt.b.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                            aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                            aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                            aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            aVar11.L$4 = aVar5;
                            aVar11.J$0 = j4;
                            aVar11.label = 3;
                            if (aVar5.f(p0Var3, aVar11) != coroutine_suspended) {
                                aVar9 = aVar5;
                                return new ju.a.Success(aVar9.getHub());
                            }
                        } else {
                            cVar3 = this.agtLogger;
                            if (cVar3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                                cVar3 = null;
                            }
                            cVar3.a(new pt.b.OrchestratorConnectionEvent("Device was not connected, connecting"));
                            hub = aVar5.getHub();
                            yt.a hub3 = aVar5.getHub();
                            aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                            aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                            aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                            aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                            aVar11.L$4 = aVar5;
                            aVar11.L$5 = hub;
                            aVar11.J$0 = j4;
                            aVar11.label = 4;
                            zt.a aVar14 = aVar6;
                            long j10 = j4;
                            objN = n(hub3, j10, aVar14, aVar11);
                            j5 = j10;
                            aVar7 = aVar14;
                            if (objN != coroutine_suspended) {
                                obj2 = objN;
                                aVar8 = hub;
                                str2 = str;
                                hawkeyeDevice4 = hawkeyeDevice3;
                                aVar10 = (ju.a) obj2;
                                if (aVar10 instanceof ju.a.Failure) {
                                    if (aVar10 instanceof ju.a.Success) {
                                        return new ju.a.Success(aVar8);
                                    }
                                    throw new NoWhenBranchMatchedException();
                                }
                                aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                                aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice4);
                                aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar7);
                                aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar5);
                                aVar11.L$5 = SpillingKt.nullOutSpilledVariable(aVar8);
                                aVar11.L$6 = aVar10;
                                aVar11.J$0 = j5;
                                aVar11.label = 5;
                                if (aVar5.o(aVar11) != coroutine_suspended) {
                                    return aVar10;
                                }
                            }
                        }
                    }
                } else {
                    cVar = this.agtLogger;
                    if (cVar == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar = null;
                    }
                    cVar.a(new pt.b.OrchestratorConnectionEvent("Orchestrator not found, trying to create one"));
                    aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                    aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice2);
                    aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar3);
                    aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar4);
                    aVar11.J$0 = j3;
                    aVar11.label = 6;
                    objB = B(hawkeyeDevice2, str, p0Var2, j3, aVar3, aVar11);
                    if (objB == coroutine_suspended) {
                        return objB;
                    }
                }
                return coroutine_suspended;
            case 2:
                j4 = aVar11.J$0;
                com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar15 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) aVar11.L$4;
                str = (String) aVar11.L$3;
                zt.a aVar16 = (zt.a) aVar11.L$2;
                hawkeyeDevice3 = (HawkeyeDevice) aVar11.L$1;
                p0 p0Var6 = (p0) aVar11.L$0;
                ResultKt.throwOnFailure(obj2);
                aVar5 = aVar15;
                aVar6 = aVar16;
                p0Var3 = p0Var6;
                if (((Boolean) obj2).booleanValue()) {
                    cVar4 = this.agtLogger;
                    if (cVar4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar4 = null;
                    }
                    cVar4.a(new pt.b.OrchestratorConnectionEvent("Device was connected, registering subscriber and returning hub"));
                    aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                    aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                    aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                    aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    aVar11.L$4 = aVar5;
                    aVar11.J$0 = j4;
                    aVar11.label = 3;
                    if (aVar5.f(p0Var3, aVar11) != coroutine_suspended) {
                        aVar9 = aVar5;
                        return new ju.a.Success(aVar9.getHub());
                    }
                } else {
                    cVar3 = this.agtLogger;
                    if (cVar3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("agtLogger");
                        cVar3 = null;
                    }
                    cVar3.a(new pt.b.OrchestratorConnectionEvent("Device was not connected, connecting"));
                    hub = aVar5.getHub();
                    yt.a hub4 = aVar5.getHub();
                    aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                    aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice3);
                    aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar6);
                    aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str);
                    aVar11.L$4 = aVar5;
                    aVar11.L$5 = hub;
                    aVar11.J$0 = j4;
                    aVar11.label = 4;
                    zt.a aVar17 = aVar6;
                    long j11 = j4;
                    objN = n(hub4, j11, aVar17, aVar11);
                    j5 = j11;
                    aVar7 = aVar17;
                    if (objN != coroutine_suspended) {
                        obj2 = objN;
                        aVar8 = hub;
                        str2 = str;
                        hawkeyeDevice4 = hawkeyeDevice3;
                        aVar10 = (ju.a) obj2;
                        if (aVar10 instanceof ju.a.Failure) {
                            if (aVar10 instanceof ju.a.Success) {
                                return new ju.a.Success(aVar8);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                        aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice4);
                        aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar7);
                        aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar5);
                        aVar11.L$5 = SpillingKt.nullOutSpilledVariable(aVar8);
                        aVar11.L$6 = aVar10;
                        aVar11.J$0 = j5;
                        aVar11.label = 5;
                        if (aVar5.o(aVar11) != coroutine_suspended) {
                            return aVar10;
                        }
                    }
                }
                return coroutine_suspended;
            case 3:
                aVar9 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) aVar11.L$4;
                ResultKt.throwOnFailure(obj2);
                return new ju.a.Success(aVar9.getHub());
            case 4:
                j5 = aVar11.J$0;
                aVar8 = (yt.a) aVar11.L$5;
                aVar5 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) aVar11.L$4;
                str2 = (String) aVar11.L$3;
                aVar7 = (zt.a) aVar11.L$2;
                hawkeyeDevice4 = (HawkeyeDevice) aVar11.L$1;
                p0Var3 = (p0) aVar11.L$0;
                ResultKt.throwOnFailure(obj2);
                aVar10 = (ju.a) obj2;
                if (aVar10 instanceof ju.a.Failure) {
                    if (aVar10 instanceof ju.a.Success) {
                        return new ju.a.Success(aVar8);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                aVar11.L$0 = SpillingKt.nullOutSpilledVariable(p0Var3);
                aVar11.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeDevice4);
                aVar11.L$2 = SpillingKt.nullOutSpilledVariable(aVar7);
                aVar11.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                aVar11.L$4 = SpillingKt.nullOutSpilledVariable(aVar5);
                aVar11.L$5 = SpillingKt.nullOutSpilledVariable(aVar8);
                aVar11.L$6 = aVar10;
                aVar11.J$0 = j5;
                aVar11.label = 5;
                if (aVar5.o(aVar11) != coroutine_suspended) {
                    return coroutine_suspended;
                }
                return aVar10;
            case 5:
                ju.a aVar18 = (ju.a) aVar11.L$6;
                ResultKt.throwOnFailure(obj2);
                return aVar18;
            case 6:
                ResultKt.throwOnFailure(obj2);
                return obj2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
    
        if (r8 == r1) goto L26;
     */
    @Override // com.disney.wdpro.hawkeye.headless.api.c
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(@NotNull yt.a aVar, @NotNull Continuation<? super ju.a<HawkeyePeripheralBatteryStatus>> continuation) throws NoWhenBranchMatchedException {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.label = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objA = iVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            com.disney.wdpro.hawkeye.headless.api.orchestrator.b bVar = this.deviceOrchestratorCacheManager;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceOrchestratorCacheManager");
                bVar = null;
            }
            UUID id = aVar.getId();
            iVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            iVar.label = 1;
            objA = bVar.a(id, iVar);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            aVar = (yt.a) iVar.L$0;
            ResultKt.throwOnFailure(objA);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ju.a aVar2 = (ju.a) objA;
        if (aVar2 instanceof ju.a.Success) {
            return new ju.a.Success(((ju.a.Success) aVar2).a());
        }
        if (aVar2 instanceof ju.a.Failure) {
            return new ju.a.Failure(((ju.a.Failure) aVar2).getException());
        }
        throw new NoWhenBranchMatchedException();
        com.disney.wdpro.hawkeye.headless.api.orchestrator.a aVar3 = (com.disney.wdpro.hawkeye.headless.api.orchestrator.a) objA;
        if (aVar3 == null) {
            return new ju.a.Failure(new com.disney.wdpro.hawkeye.headless.api.b(null, 1, null));
        }
        iVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
        iVar.L$1 = SpillingKt.nullOutSpilledVariable(aVar3);
        iVar.I$0 = 0;
        iVar.label = 2;
        objA = aVar3.e(iVar);
    }
}
