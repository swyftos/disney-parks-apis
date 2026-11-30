package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.AdapterKeys;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.h0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u0096\u00012\u00020\u0001:\u0002\u0097\u0001B}\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0018\u0010(\u001a\u00020!2\u0006\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020!2\b\b\u0002\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0018\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0082@¢\u0006\u0004\b0\u00101J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00104J\u0018\u00107\u001a\u00020!2\u0006\u00106\u001a\u000205H\u0082@¢\u0006\u0004\b7\u00108J\u0019\u0010:\u001a\u0004\u0018\u0001022\u0006\u00109\u001a\u000205H\u0002¢\u0006\u0004\b:\u0010;J\u001c\u0010>\u001a\u00020!2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<H\u0082@¢\u0006\u0004\b>\u0010?J3\u0010F\u001a\u00020!2!\u0010E\u001a\u001d\u0012\u0013\u0012\u00110A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020!0@H\u0082@¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020<H\u0082@¢\u0006\u0004\bH\u0010IJ)\u0010M\u001a\u00020!2\b\b\u0002\u0010J\u001a\u00020*2\u000e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020KH\u0002¢\u0006\u0004\bM\u0010NJ5\u0010S\u001a\u00020!2\u0006\u0010 \u001a\u00020O2\u001c\u0010R\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0P\u0012\u0006\u0012\u0004\u0018\u00010Q0@H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020!2\u0006\u0010 \u001a\u00020OH\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020!H\u0002¢\u0006\u0004\bW\u0010%J\u0010\u0010X\u001a\u00020!H\u0082@¢\u0006\u0004\bX\u0010IJ\u0017\u0010Z\u001a\u00020!2\u0006\u0010Y\u001a\u000202H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020!H\u0002¢\u0006\u0004\b\\\u0010%J\u000f\u0010]\u001a\u00020!H\u0002¢\u0006\u0004\b]\u0010%J\u000f\u0010^\u001a\u00020!H\u0002¢\u0006\u0004\b^\u0010%J\u000f\u0010_\u001a\u00020!H\u0002¢\u0006\u0004\b_\u0010%J\u000f\u0010a\u001a\u00020`H\u0002¢\u0006\u0004\ba\u0010bJ\u000f\u0010d\u001a\u00020cH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020!H\u0002¢\u0006\u0004\bf\u0010%J\u000f\u0010g\u001a\u00020!H\u0002¢\u0006\u0004\bg\u0010%J\u0017\u0010i\u001a\u00020!2\u0006\u0010h\u001a\u00020*H\u0002¢\u0006\u0004\bi\u0010-J\u0015\u0010l\u001a\u00020!2\u0006\u0010k\u001a\u00020j¢\u0006\u0004\bl\u0010mJ\r\u0010n\u001a\u00020!¢\u0006\u0004\bn\u0010%J\r\u0010o\u001a\u00020!¢\u0006\u0004\bo\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010pR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010qR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010rR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010tR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010uR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010vR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010wR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010xR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010yR\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010zR\u001c\u0010}\u001a\b\u0012\u0004\u0012\u00020|0{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R\u0017\u0010\u007f\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0019\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u0010k\u001a\u00020j8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\bk\u0010\u0086\u0001R\u0019\u0010\u0087\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001c\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008b\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008b\u0001R\u001c\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008b\u0001R\u001c\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u008b\u0001R\u001b\u0010\u0090\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0095\u0001\u001a\t\u0012\u0004\u0012\u00020|0\u0092\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/t;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "Ljw/a;", "updateScreenContentFactory", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "firmwareUpdateStateMachine", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;", "assetUpdateStateMachine", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "firmwareAndAssetUpdateStateMachine", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;", "updateScreenNavigator", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVid", "Lhr/b;", "Llr/a$b$a;", "mbpConfigurationRepository", "Lds/b;", "screenContentRepository", "Liw/a;", "analyticsHelper", "Lbt/d;", "otaUpdateReporter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/e;", "getInitialProblemForUpdate", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/headless/api/c;Ljw/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lhr/b;Lhr/b;Liw/a;Lbt/d;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/e;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "updateType", "", "N0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;)V", "G0", "()V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/a;", "assetUpdateState", "p0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isTakingTooLong", "k0", "(Z)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/g;", "firmwareUpdateState", "s0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Llw/i;", "A0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/g;)Llw/i;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/d;", "firmwareAndAssetUpdateState", "q0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "state", "C0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/d;)Llw/i;", "Llw/j;", "initialProblemType", "w0", "(Llw/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "Llw/a;", "Lkotlin/ParameterName;", "name", "batteryLevelInfo", "onBatteryLevelObtained", "i0", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showTakingTooLong", "Lkotlin/Function0;", "fourStepUpdateTypeLoaderProvider", "n0", "(ZLkotlin/jvm/functions/Function0;)V", "Lds/f;", "Lkotlin/coroutines/Continuation;", "", "onTakingTooLong", "L0", "(Lds/f;Lkotlin/jvm/functions/Function1;)V", "M0", "(Lds/f;)V", "K0", "u0", "updateTypeWithLoaderStep", "v0", "(Llw/i;)V", "onCloseClicked", "z0", "m0", "O0", "Llw/e$b;", "B0", "()Llw/e$b;", "Lbt/d$a;", "D0", "()Lbt/d$a;", "J0", "I0", "isMediaUpdated", "E0", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateConfiguration", "F0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "Q0", "P0", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Ljw/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/h;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/e;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/z;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Liw/a;", "Lbt/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/e;", "Landroidx/lifecycle/r0;", "Llw/e;", "_screenState", "Landroidx/lifecycle/r0;", "screenContent", "Lds/b;", "magicBandPlusConfig", "Llr/a$b$a;", "Lyt/a;", "mbpHub", "Lyt/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "isLinkingFlow", "Z", "Lkotlinx/coroutines/f2;", "updateJob", "Lkotlinx/coroutines/f2;", "takingTooLongJob", "reconnectionTimeout", "wholeProcessTimeoutJob", "reconnectionJob", "previousLoaderStep", "Llw/i;", "Landroidx/lifecycle/m0;", "getScreenState", "()Landroidx/lifecycle/m0;", "screenState", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusUpdateViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusUpdateViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeMagicBandPlusUpdateViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,622:1\n1#2:623\n*E\n"})
public final class t extends r1 {
    private static final long DEFAULT_CONNECTION_TIMEOUT_IN_SECONDS = 30;
    private static final long DEFAULT_TAKING_TOO_LONG = 390;

    @NotNull
    private r0<lw.e> _screenState;

    @NotNull
    private final iw.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b assetUpdateStateMachine;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e firmwareAndAssetUpdateStateMachine;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h firmwareUpdateStateMachine;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e getInitialProblemForUpdate;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headless;
    private boolean isLinkingFlow;

    @Nullable
    private final lr.a.b.a magicBandPlusConfig;
    private yt.a mbpHub;

    @NotNull
    private final bt.d otaUpdateReporter;

    @Nullable
    private lw.i previousLoaderStep;

    @Nullable
    private f2 reconnectionJob;

    @Nullable
    private f2 reconnectionTimeout;

    @Nullable
    private final ds.b screenContent;

    @Nullable
    private f2 takingTooLongJob;
    private HawkeyeOtaUpdateScreenConfig updateConfiguration;

    @Nullable
    private f2 updateJob;

    @NotNull
    private final jw.a updateScreenContentFactory;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z updateScreenNavigator;

    @Nullable
    private f2 wholeProcessTimeoutJob;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class a0 extends FunctionReferenceImpl implements Function2<a, Continuation<? super Unit>, Object>, SuspendFunction {
        a0(Object obj) {
            super(2, obj, t.class, "emitScreenContentStateForAssetUpdateState", "emitScreenContentStateForAssetUpdateState(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
            return ((t) ((CallableReference) this).receiver).p0(aVar, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.UPLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.values().length];
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.IMAGE_DOWNLOAD.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.UPLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.APPLYING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.RECONNECTING.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.FAILURE.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.DOWNLOAD_FAILURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g.RECONNECTION_FAILURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.values().length];
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.DOWNLOADING_FIRMWARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.INSTALLING_ASSETS.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.UPLOADING_FIRMWARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.APPLYING_FIRMWARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.RECONNECTING.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.FAILURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.DOWNLOAD_FAILURE.ordinal()] = 9;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr3[com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d.RECONNECTION_FAILURE.ordinal()] = 10;
            } catch (NoSuchFieldError unused23) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class b0 extends FunctionReferenceImpl implements Function2<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g, Continuation<? super Unit>, Object>, SuspendFunction {
        b0(Object obj) {
            super(2, obj, t.class, "emitScreenContentStateForFirmwareUpdateState", "emitScreenContentStateForFirmwareUpdateState(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g gVar, Continuation<? super Unit> continuation) {
            return ((t) ((CallableReference) this).receiver).s0(gVar, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 0}, l = {363}, m = "checkCurrentBatteryLevel", n = {"onBatteryLevelObtained", "batteryThreshold"}, s = {"L$0", "L$1"}, v = 1)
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
            return t.this.i0(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class c0 extends FunctionReferenceImpl implements Function2<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d, Continuation<? super Unit>, Object>, SuspendFunction {
        c0(Object obj) {
            super(2, obj, t.class, "emitScreenContentStateForFirmwareAndAssetUpdate", "emitScreenContentStateForFirmwareAndAssetUpdate(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeFirmwareAndAssetUpdateState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar, Continuation<? super Unit> continuation) {
            return ((t) ((CallableReference) this).receiver).q0(dVar, continuation);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {379, 380}, m = "checkForConnectionFailure", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.j0(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitAssetUpdateInProgress$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(1, continuation);
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return t.this.new e(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            t.this.k0(true);
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, t.class, "onSkipTapped", "onSkipTapped()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m417invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m417invoke() {
            ((t) ((CallableReference) this).receiver).I0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1, 2}, l = {191, 196, 210}, m = "emitScreenContentStateForAssetUpdateState", n = {"assetUpdateState", "assetUpdateState", "assetUpdateState"}, s = {"L$0", "L$0", "L$0"}, v = 1)
    static final class g extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.p0(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1, 2, 3, 4}, l = {291, 306, 306, 310, 313}, m = "emitScreenContentStateForFirmwareAndAssetUpdate", n = {"firmwareAndAssetUpdateState", "firmwareAndAssetUpdateState", "firmwareAndAssetUpdateState", "firmwareAndAssetUpdateState", "firmwareAndAssetUpdateState"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class h extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.q0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareAndAssetUpdate$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        i(Continuation<? super i> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final lw.i b(t tVar) {
            return tVar.C0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d) tVar.firmwareAndAssetUpdateStateMachine.b().getValue());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return t.this.new i(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final t tVar = t.this;
            tVar.n0(true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.u
                public final Object invoke() {
                    return t.i.b(tVar);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1, 2, 3, 4}, l = {241, 259, 259, 263, 267}, m = "emitScreenContentStateForFirmwareUpdateState", n = {"firmwareUpdateState", "firmwareUpdateState", "firmwareUpdateState", "firmwareUpdateState", "firmwareUpdateState"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"}, v = 1)
    static final class j extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.s0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitScreenContentStateForFirmwareUpdateState$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(1, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final lw.i b(t tVar) {
            return tVar.A0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g) tVar.firmwareUpdateStateMachine.getCurrentState().getValue());
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return t.this.new k(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final t tVar = t.this;
            tVar.n0(true, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.v
                public final Object invoke() {
                    return t.k.b(tVar);
                }
            });
            return Unit.INSTANCE;
        }

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1}, l = {481, 481}, m = "emitTroubleshootGuide", n = {"contentResult", "contentResult"}, s = {"L$0", "L$0"}, v = 1)
    static final class l extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        l(Continuation<? super l> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return t.this.u0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class m extends FunctionReferenceImpl implements Function0<Unit> {
        m(Object obj) {
            super(0, obj, t.class, "troubleshootGuideLink", "troubleshootGuideLink()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m418invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m418invoke() {
            ((t) ((CallableReference) this).receiver).O0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class n extends FunctionReferenceImpl implements Function0<Unit> {
        n(Object obj) {
            super(0, obj, t.class, "findBandAction", "findBandAction()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m419invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m419invoke() {
            ((t) ((CallableReference) this).receiver).z0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class o extends FunctionReferenceImpl implements Function0<Unit> {
        o(Object obj) {
            super(0, obj, t.class, "onSkipTapped", "onSkipTapped()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m420invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m420invoke() {
            ((t) ((CallableReference) this).receiver).I0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$emitUpdateCompleteScreenContentState$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {491}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class p extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        p(Continuation<? super p> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new p(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String guestId;
            bt.d dVar;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bt.d dVar2 = t.this.otaUpdateReporter;
                HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = t.this.updateConfiguration;
                yt.a aVar = null;
                if (hawkeyeOtaUpdateScreenConfig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeOtaUpdateScreenConfig = null;
                }
                guestId = hawkeyeOtaUpdateScreenConfig.getGuestId();
                HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = t.this.updateConfiguration;
                if (hawkeyeOtaUpdateScreenConfig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeOtaUpdateScreenConfig2 = null;
                }
                String strB = hawkeyeOtaUpdateScreenConfig2.getVid().b();
                com.disney.wdpro.hawkeye.headless.api.c cVar = t.this.headless;
                yt.a aVar2 = t.this.mbpHub;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                } else {
                    aVar = aVar2;
                }
                this.L$0 = dVar2;
                this.L$1 = guestId;
                this.L$2 = strB;
                this.label = 1;
                Object objQ = cVar.q(aVar, this);
                if (objQ == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dVar = dVar2;
                obj = objQ;
                str = strB;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$2;
                guestId = (String) this.L$1;
                dVar = (bt.d) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            dVar.b(guestId, str, (qt.g) ju.b.a((ju.a) obj), t.this.D0());
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class q extends FunctionReferenceImpl implements Function0<Unit> {
        q(Object obj) {
            super(0, obj, t.class, "onCloseClicked", "onCloseClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m421invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m421invoke() {
            ((t) ((CallableReference) this).receiver).onCloseClicked();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class r extends FunctionReferenceImpl implements Function0<Unit> {
        r(Object obj) {
            super(0, obj, t.class, "onUpdateCompleted", "onUpdateCompleted()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m422invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m422invoke() {
            ((t) ((CallableReference) this).receiver).J0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class s extends FunctionReferenceImpl implements Function0<bt.d.a> {
        s(Object obj) {
            super(0, obj, t.class, "getUpdateInformation", "getUpdateInformation()Lcom/disney/wdpro/hawkeye/domain/reporting/HawkeyeOTAUpdateReporter$HawkeyeOTAUpdateReportingInformation;", 0);
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final bt.d.a invoke() {
            return ((t) ((CallableReference) this).receiver).D0();
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.t$t, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class C0049t extends FunctionReferenceImpl implements Function0<Unit> {
        C0049t(Object obj) {
            super(0, obj, t.class, "onInstallClicked", "onInstallClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m423invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m423invoke() {
            ((t) ((CallableReference) this).receiver).G0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class u extends FunctionReferenceImpl implements Function0<Unit> {
        u(Object obj) {
            super(0, obj, t.class, "onSkipTapped", "onSkipTapped()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m424invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m424invoke() {
            ((t) ((CallableReference) this).receiver).I0();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0}, l = {528}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class v extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1}, l = {533, 535}, m = "invokeSuspend", n = {"connectionTimeoutInSeconds", "connectionTimeoutInSeconds"}, s = {"J$0", "J$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            long J$0;
            int label;
            final /* synthetic */ t this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t tVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = tVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
            
                if (r9.u0(r8) == r0) goto L22;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                long jD;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i == 1) {
                        jD = this.J$0;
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
                lr.a.b.a aVar = this.this$0.magicBandPlusConfig;
                jD = aVar != null ? aVar.d() : t.DEFAULT_CONNECTION_TIMEOUT_IN_SECONDS;
                long millis = TimeUnit.SECONDS.toMillis(jD);
                this.J$0 = jD;
                this.label = 1;
                if (z0.b(millis, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
                f2 f2Var = this.this$0.reconnectionJob;
                if (f2Var != null) {
                    f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                }
                t tVar = this.this$0;
                this.J$0 = jD;
                this.label = 2;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/c;", "it", "", "<anonymous>", "(Lcom/disney/wdpro/hawkeye/headless/agt/c;)Z"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$2", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<com.disney.wdpro.hawkeye.headless.agt.c, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            b(Continuation<? super b> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(com.disney.wdpro.hawkeye.headless.agt.c cVar, Continuation<? super Boolean> continuation) {
                return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                b bVar = new b(continuation);
                bVar.L$0 = obj;
                return bVar;
            }

            public final Object invokeSuspend(Object obj) {
                com.disney.wdpro.hawkeye.headless.agt.c cVar = (com.disney.wdpro.hawkeye.headless.agt.c) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(cVar != com.disney.wdpro.hawkeye.headless.agt.c.READY);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lpo0/j;", "Lcom/disney/wdpro/hawkeye/headless/agt/c;", "", "it", "", "<anonymous>", "(Lpo0/j;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {541}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function3<po0.j<? super com.disney.wdpro.hawkeye.headless.agt.c>, Throwable, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ t this$0;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$findBandAction$1$3$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ t this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(t tVar, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.this$0 = tVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new a(this.this$0, continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.this$0.v0(new lw.i.FirmwareUpdate(lw.b.COMPLETE));
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(t tVar, Continuation<? super c> continuation) {
                super(3, continuation);
                this.this$0 = tVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(po0.j<? super com.disney.wdpro.hawkeye.headless.agt.c> jVar, Throwable th, Continuation<? super Unit> continuation) {
                return new c(this.this$0, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    f2 f2Var = this.this$0.reconnectionTimeout;
                    if (f2Var != null) {
                        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
                    }
                    p2 p2VarC = g1.c();
                    a aVar = new a(this.this$0, null);
                    this.label = 1;
                    if (kotlinx.coroutines.i.g(p2VarC, aVar, this) == coroutine_suspended) {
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

        v(Continuation<? super v> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            v vVar = t.this.new v(continuation);
            vVar.L$0 = obj;
            return vVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                t.this.m0();
                com.disney.wdpro.hawkeye.headless.api.c cVar = t.this.headless;
                yt.a aVar = t.this.mbpHub;
                if (aVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    aVar = null;
                }
                this.L$0 = p0Var;
                this.label = 1;
                if (com.disney.wdpro.hawkeye.headless.api.c.a(cVar, aVar, 0L, (zt.a) null, this, 6, (Object) null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            t tVar = t.this;
            tVar.reconnectionTimeout = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new a(tVar, null), 3, (Object) null);
            t tVar2 = t.this;
            yt.a aVar2 = tVar2.mbpHub;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                aVar2 = null;
            }
            tVar2.reconnectionJob = po0.k.P(po0.k.T(po0.k.g0(aVar2.a(), new b(null)), new c(t.this, null)), q0.j(s1.a(t.this), g1.b()));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$init$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1, 1, 1, 1}, l = {114, 117}, m = "invokeSuspend", n = {"$this$viewModelScope", "$this$viewModelScope", "bondedDevices", "it", "$i$a$-let-HawkeyeMagicBandPlusUpdateViewModel$init$1$1"}, s = {"L$0", "L$0", "L$1", "L$4", "I$0"}, v = 1)
    static final class w extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ HawkeyeOtaUpdateScreenConfig $updateConfiguration;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        w(HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig, Continuation<? super w> continuation) {
            super(2, continuation);
            this.$updateConfiguration = hawkeyeOtaUpdateScreenConfig;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            w wVar = t.this.new w(this.$updateConfiguration, continuation);
            wVar.L$0 = obj;
            return wVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:23:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c3  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            t tVar;
            HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig;
            Result.Success successA;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = t.this.headless;
                this.L$0 = p0Var;
                this.label = 1;
                obj = cVar.j(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hawkeyeOtaUpdateScreenConfig = (HawkeyeOtaUpdateScreenConfig) this.L$3;
                tVar = (t) this.L$2;
                ResultKt.throwOnFailure(obj);
            }
            successA = ct.a.a((ju.a) obj);
            if (successA instanceof Result.Success) {
                tVar.mbpHub = (yt.a) successA.getData();
                tVar.N0(hawkeyeOtaUpdateScreenConfig.getUpdateType());
            } else {
                tVar._screenState.setValue(tVar.B0());
            }
            return Unit.INSTANCE;
            Result.Success successA2 = ct.a.a((ju.a) obj);
            if (successA2 instanceof Result.Success) {
                zt.b bVarA = t.this.findDeviceForVid.a(this.$updateConfiguration.getVid().b(), (List) successA2.getData());
                if (bVarA != null) {
                    t tVar2 = t.this;
                    HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = this.$updateConfiguration;
                    com.disney.wdpro.hawkeye.headless.api.c cVar2 = tVar2.headless;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(successA2);
                    this.L$2 = tVar2;
                    this.L$3 = hawkeyeOtaUpdateScreenConfig2;
                    this.L$4 = SpillingKt.nullOutSpilledVariable(bVarA);
                    this.I$0 = 0;
                    this.label = 2;
                    obj = com.disney.wdpro.hawkeye.headless.api.c.i(cVar2, p0Var, bVarA, 10000L, (zt.a) null, this, 8, (Object) null);
                    if (obj != coroutine_suspended) {
                        tVar = tVar2;
                        hawkeyeOtaUpdateScreenConfig = hawkeyeOtaUpdateScreenConfig2;
                        successA = ct.a.a((ju.a) obj);
                        if (successA instanceof Result.Success) {
                            tVar.mbpHub = (yt.a) successA.getData();
                            tVar.N0(hawkeyeOtaUpdateScreenConfig.getUpdateType());
                        } else {
                            tVar._screenState.setValue(tVar.B0());
                        }
                    }
                    return coroutine_suspended;
                }
            } else {
                if (!(successA2 instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                t.this._screenState.setValue(t.this.B0());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$onInstallClicked$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {1, 2, 2, 2, 3, 3, 3}, l = {163, 168, 170, 178}, m = "invokeSuspend", n = {"updateType", "updateType", "mbpConfig", "$i$a$-let-HawkeyeMagicBandPlusUpdateViewModel$onInstallClicked$1$1", "updateType", "mbpConfig", "$i$a$-let-HawkeyeMagicBandPlusUpdateViewModel$onInstallClicked$1$2"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class x extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        x(Continuation<? super x> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return t.this.new x(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00e5, code lost:
        
            if (r1.a(r2, r4, r15) == r6) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0138, code lost:
        
            if (r0.a(r3, r8, r4, r1, r15) == r6) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x0180, code lost:
        
            if (r3.a(r2, (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeUpdateType.AssetAndFirmwareUpdate) r0, r0, r15) == r6) goto L58;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object objQ;
            String str;
            String str2;
            bt.d dVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3 && i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    str2 = (String) this.L$2;
                    String str3 = (String) this.L$1;
                    bt.d dVar2 = (bt.d) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    dVar = dVar2;
                    str = str3;
                    objQ = obj;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            bt.d dVar3 = t.this.otaUpdateReporter;
            HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = t.this.updateConfiguration;
            if (hawkeyeOtaUpdateScreenConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeOtaUpdateScreenConfig = null;
            }
            String guestId = hawkeyeOtaUpdateScreenConfig.getGuestId();
            HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = t.this.updateConfiguration;
            if (hawkeyeOtaUpdateScreenConfig2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeOtaUpdateScreenConfig2 = null;
            }
            String strB = hawkeyeOtaUpdateScreenConfig2.getVid().b();
            com.disney.wdpro.hawkeye.headless.api.c cVar = t.this.headless;
            yt.a aVar = t.this.mbpHub;
            if (aVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                aVar = null;
            }
            this.L$0 = dVar3;
            this.L$1 = guestId;
            this.L$2 = strB;
            this.label = 1;
            objQ = cVar.q(aVar, this);
            if (objQ != coroutine_suspended) {
                str = guestId;
                str2 = strB;
                dVar = dVar3;
            }
            return coroutine_suspended;
            dVar.c(str, str2, (qt.g) ju.b.a((ju.a) objQ), t.this.D0());
            HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig3 = t.this.updateConfiguration;
            if (hawkeyeOtaUpdateScreenConfig3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                hawkeyeOtaUpdateScreenConfig3 = null;
            }
            HawkeyeUpdateType updateType = hawkeyeOtaUpdateScreenConfig3.getUpdateType();
            if (!(updateType instanceof HawkeyeUpdateType.AssetUpdate)) {
                if (!(updateType instanceof HawkeyeUpdateType.FirmwareUpdate)) {
                    if (!(updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    lr.a.b.a aVar2 = t.this.magicBandPlusConfig;
                    if (aVar2 != null) {
                        t tVar = t.this;
                        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e eVar = tVar.firmwareAndAssetUpdateStateMachine;
                        yt.a aVar3 = tVar.mbpHub;
                        if (aVar3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                            aVar3 = null;
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable(updateType);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(aVar2);
                        this.L$2 = null;
                        this.I$0 = 0;
                        this.label = 4;
                    } else {
                        t.this.crashHelper.recordHandledException(new NullPointerException("the MB+ config was null"));
                    }
                    return Unit.INSTANCE;
                }
                lr.a.b.a aVar4 = t.this.magicBandPlusConfig;
                if (aVar4 != null) {
                    t tVar2 = t.this;
                    com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h hVar = tVar2.firmwareUpdateStateMachine;
                    yt.a aVar5 = tVar2.mbpHub;
                    if (aVar5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                        aVar5 = null;
                    }
                    HawkeyeUpdateType.FirmwareUpdate firmwareUpdate = (HawkeyeUpdateType.FirmwareUpdate) updateType;
                    String firmwareVersion = firmwareUpdate.getConfig().getFirmwareVersion();
                    String firmwareFileUrl = firmwareUpdate.getConfig().getFirmwareFileUrl();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(updateType);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                    this.L$2 = null;
                    this.I$0 = 0;
                    this.label = 3;
                } else {
                    t.this.crashHelper.recordHandledException(new NullPointerException("the MB+ config was null"));
                }
                return Unit.INSTANCE;
            }
            com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b bVar = t.this.assetUpdateStateMachine;
            yt.a aVar6 = t.this.mbpHub;
            if (aVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                aVar6 = null;
            }
            HawkeyeMbpAssetUpdateConfig config = ((HawkeyeUpdateType.AssetUpdate) updateType).getConfig();
            this.L$0 = SpillingKt.nullOutSpilledVariable(updateType);
            this.L$1 = null;
            this.L$2 = null;
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {0, 1}, l = {423, 425}, m = "invokeSuspend", n = {"takingTooLongSeconds", "takingTooLongSeconds"}, s = {"L$0", "L$0"}, v = 1)
    static final class y extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onTakingTooLong;
        final /* synthetic */ Map<ds.f, Integer> $takingTooLongTimes;
        final /* synthetic */ ds.f $updateType;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(Map<ds.f, Integer> map, ds.f fVar, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super y> continuation) {
            super(2, continuation);
            this.$takingTooLongTimes = map;
            this.$updateType = fVar;
            this.$onTakingTooLong = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new y(this.$takingTooLongTimes, this.$updateType, this.$onTakingTooLong, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
        
            if (r7.invoke(r6) == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    Object obj3 = this.L$0;
                    ResultKt.throwOnFailure(obj);
                    obj2 = obj3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Integer numBoxLong = this.$takingTooLongTimes.get(this.$updateType);
            if (numBoxLong == null) {
                numBoxLong = Boxing.boxLong(t.DEFAULT_TAKING_TOO_LONG);
            }
            Number number = numBoxLong;
            Objects.toString(number);
            long millis = TimeUnit.SECONDS.toMillis(number.longValue());
            this.L$0 = SpillingKt.nullOutSpilledVariable(number);
            this.label = 1;
            obj2 = number;
            if (z0.b(millis, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            Function1<Continuation<? super Unit>, Object> function1 = this.$onTakingTooLong;
            this.L$0 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {438, 441, 441}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class z extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $timeoutInSeconds;
        Object L$0;
        int label;
        final /* synthetic */ t this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(int i, t tVar, Continuation<? super z> continuation) {
            super(2, continuation);
            this.$timeoutInSeconds = i;
            this.this$0 = tVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new z(this.$timeoutInSeconds, this.this$0, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
        
            if (r1.w0((lw.j) r9, r8) == r0) goto L23;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            t tVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long millis = TimeUnit.SECONDS.toMillis(this.$timeoutInSeconds);
                this.label = 1;
                if (z0.b(millis, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                tVar = (t) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            f2 f2Var = this.this$0.updateJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            tVar = this.this$0;
            this.L$0 = tVar;
            this.label = 2;
            obj = tVar.j0(this);
            if (obj != coroutine_suspended) {
                this.L$0 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public t(@NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull jw.a aVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.h hVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.b bVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.e eVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.z zVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar2, @NotNull hr.b<lr.a.b.a> bVar2, @NotNull hr.b<ds.b> bVar3, @NotNull iw.a aVar3, @NotNull bt.d dVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e eVar2) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(cVar, "headless");
        Intrinsics.checkNotNullParameter(aVar, "updateScreenContentFactory");
        Intrinsics.checkNotNullParameter(hVar, "firmwareUpdateStateMachine");
        Intrinsics.checkNotNullParameter(bVar, "assetUpdateStateMachine");
        Intrinsics.checkNotNullParameter(eVar, "firmwareAndAssetUpdateStateMachine");
        Intrinsics.checkNotNullParameter(zVar, "updateScreenNavigator");
        Intrinsics.checkNotNullParameter(aVar2, "findDeviceForVid");
        Intrinsics.checkNotNullParameter(bVar2, "mbpConfigurationRepository");
        Intrinsics.checkNotNullParameter(bVar3, "screenContentRepository");
        Intrinsics.checkNotNullParameter(aVar3, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dVar, "otaUpdateReporter");
        Intrinsics.checkNotNullParameter(eVar2, "getInitialProblemForUpdate");
        this.crashHelper = oVar;
        this.headless = cVar;
        this.updateScreenContentFactory = aVar;
        this.firmwareUpdateStateMachine = hVar;
        this.assetUpdateStateMachine = bVar;
        this.firmwareAndAssetUpdateStateMachine = eVar;
        this.updateScreenNavigator = zVar;
        this.findDeviceForVid = aVar2;
        this.analyticsHelper = aVar3;
        this.otaUpdateReporter = dVar;
        this.getInitialProblemForUpdate = eVar2;
        this._screenState = new r0<>();
        this.screenContent = (ds.b) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar3.getContent(), oVar);
        this.magicBandPlusConfig = (lr.a.b.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar2.getContent(), oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lw.i A0(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g firmwareUpdateState) {
        lw.b bVar;
        int i2 = b.$EnumSwitchMapping$1[firmwareUpdateState.ordinal()];
        if (i2 == 2) {
            bVar = lw.b.DOWNLOADING;
        } else if (i2 == 3) {
            bVar = lw.b.INSTALLING;
        } else if (i2 == 4 || i2 == 5) {
            bVar = lw.b.APPLYING_AND_RESTARTING;
        } else {
            this._screenState.setValue(B0());
            bVar = null;
        }
        if (bVar != null) {
            return new lw.i.FirmwareUpdate(bVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lw.e.GeneralErrorState B0() {
        return new lw.e.GeneralErrorState(new TextWithAccessibility("MagicBand+ Update", (String) null, 2, (DefaultConstructorMarker) null), new MABannerConfig("Something went wrong", (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final lw.i C0(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d state) {
        lw.b bVar;
        switch (b.$EnumSwitchMapping$2[state.ordinal()]) {
            case 2:
                bVar = lw.b.DOWNLOADING;
                break;
            case 3:
            case 4:
                bVar = lw.b.INSTALLING;
                break;
            case 5:
            case 6:
                bVar = lw.b.APPLYING_AND_RESTARTING;
                break;
            case 7:
                bVar = lw.b.COMPLETE;
                break;
            default:
                this._screenState.setValue(B0());
                bVar = null;
                break;
        }
        if (bVar != null) {
            return new lw.i.AssetAndFirmwareUpdate(bVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final bt.d.a D0() throws NoWhenBranchMatchedException {
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        HawkeyeUpdateType updateType = hawkeyeOtaUpdateScreenConfig.getUpdateType();
        if (updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate) {
            HawkeyeUpdateType.AssetAndFirmwareUpdate assetAndFirmwareUpdate = (HawkeyeUpdateType.AssetAndFirmwareUpdate) updateType;
            return new bt.d.a(assetAndFirmwareUpdate.getAssetConfig().getNewAssetVersion(), assetAndFirmwareUpdate.getFirmwareConfig().getFirmwareVersion(), bt.d.a.a.FIRMWARE_ASSET);
        }
        if (updateType instanceof HawkeyeUpdateType.AssetUpdate) {
            return new bt.d.a(((HawkeyeUpdateType.AssetUpdate) updateType).getConfig().getNewAssetVersion(), (String) null, bt.d.a.a.ASSET);
        }
        if (updateType instanceof HawkeyeUpdateType.FirmwareUpdate) {
            return new bt.d.a(((HawkeyeUpdateType.FirmwareUpdate) updateType).getConfig().getFirmwareVersion(), (String) null, bt.d.a.a.ASSET);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void E0(boolean isMediaUpdated) {
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        HawkeyeOtaUpdateScreenConfig.PairingFlowType pairingFlowType = (HawkeyeOtaUpdateScreenConfig.PairingFlowType) hawkeyeOtaUpdateScreenConfig;
        this.updateScreenNavigator.a(new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.y.LinkingConfirmation(pairingFlowType.getVid(), pairingFlowType.getLinkingFlowPassThroughInformation().getProductId(), pairingFlowType.getGuestId(), pairingFlowType.getLinkingFlowPassThroughInformation().getIsPrimaryGuest(), pairingFlowType.getLinkingFlowPassThroughInformation().getBandAsset(), pairingFlowType.getLinkingFlowPassThroughInformation().getLaunchedFromManageMedia(), isMediaUpdated));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G0() {
        if (this.updateConfiguration == null) {
            this.crashHelper.recordHandledException(new IllegalStateException("Installation button was clicked before initializing the view model"));
        } else {
            this.updateJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new x(null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0() {
        E0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J0() {
        E0(true);
    }

    private final void K0() {
        f2 f2Var = this.takingTooLongJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.takingTooLongJob = null;
        f2 f2Var2 = this.wholeProcessTimeoutJob;
        if (f2Var2 != null) {
            f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
        }
        this.wholeProcessTimeoutJob = null;
    }

    private final void L0(ds.f updateType, Function1<? super Continuation<? super Unit>, ? extends Object> onTakingTooLong) {
        ds.b bVar;
        ds.b.d dVarB;
        Map mapA;
        if (this.takingTooLongJob != null || (bVar = this.screenContent) == null || (dVarB = bVar.b()) == null || (mapA = dVarB.a()) == null) {
            return;
        }
        this.takingTooLongJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new y(mapA, updateType, onTakingTooLong, null), 3, (Object) null);
    }

    private final void M0(ds.f updateType) {
        ds.b bVar;
        ds.b.d dVarB;
        Map mapC;
        Integer num;
        if (this.wholeProcessTimeoutJob != null || (bVar = this.screenContent) == null || (dVarB = bVar.b()) == null || (mapC = dVarB.c()) == null || (num = (Integer) mapC.get(updateType)) == null) {
            return;
        }
        this.wholeProcessTimeoutJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new z(num.intValue(), this, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void N0(HawkeyeUpdateType updateType) throws NoWhenBranchMatchedException {
        if (updateType instanceof HawkeyeUpdateType.AssetUpdate) {
            po0.k.P(po0.k.U(this.assetUpdateStateMachine.getCurrentState(), new a0(this)), s1.a(this));
        } else if (updateType instanceof HawkeyeUpdateType.FirmwareUpdate) {
            po0.k.P(po0.k.U(this.firmwareUpdateStateMachine.getCurrentState(), new b0(this)), s1.a(this));
        } else {
            if (!(updateType instanceof HawkeyeUpdateType.AssetAndFirmwareUpdate)) {
                throw new NoWhenBranchMatchedException();
            }
            po0.k.P(po0.k.U(this.firmwareAndAssetUpdateStateMachine.b(), new c0(this)), s1.a(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O0() {
        ds.b.f fVarI;
        ds.b.f.a aVarA;
        ds.b bVar = this.screenContent;
        this.updateScreenNavigator.a(new com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.y.ViewTroubleshootingHelp((bVar == null || (fVarI = bVar.i()) == null || (aVarA = fVarI.a()) == null) ? null : aVarA.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i0(Function1<? super lw.a, Unit> function1, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        Function1<? super lw.a, Unit> function2;
        Integer num;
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
            lr.a.b.a aVar = this.magicBandPlusConfig;
            yt.a aVar2 = null;
            Integer numBoxInt = aVar != null ? Boxing.boxInt(aVar.e()) : null;
            if (numBoxInt == null) {
                com.disney.wdpro.analytics.o oVar = this.crashHelper;
                yt.a aVar3 = this.mbpHub;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                } else {
                    aVar2 = aVar3;
                }
                oVar.recordHandledException(new lw.f(aVar2.c()));
                this._screenState.setValue(B0());
                return Unit.INSTANCE;
            }
            com.disney.wdpro.hawkeye.headless.api.c cVar2 = this.headless;
            yt.a aVar4 = this.mbpHub;
            if (aVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
            } else {
                aVar2 = aVar4;
            }
            cVar.L$0 = function1;
            cVar.L$1 = numBoxInt;
            cVar.label = 1;
            Object objU = cVar2.u(aVar2, cVar);
            if (objU == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
            num = numBoxInt;
            obj = objU;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) cVar.L$1;
            function2 = (Function1) cVar.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Result.Success successA = ct.a.a((ju.a) obj);
        if (successA instanceof Result.Success) {
            function2.invoke(((qt.e) successA.getData()).a() < num.intValue() ? lw.a.BATTERY_LOW : lw.a.ENOUGH_BATTERY);
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            function2.invoke(lw.a.UNKNOWN);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (r8 == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j0(Continuation<? super lw.j> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.label = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objD = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.label;
        yt.a aVar = null;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objD);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objD);
            }
            if (objD == com.disney.wdpro.hawkeye.headless.agt.c.READY) {
                return lw.j.GENERAL;
            }
            return lw.j.CONNECTION_ERROR;
        }
        ResultKt.throwOnFailure(objD);
        yt.a aVar2 = this.mbpHub;
        if (aVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
            aVar2 = null;
        }
        h0 h0VarB = aVar2.b();
        dVar.label = 1;
        objD = po0.k.D(h0VarB, dVar);
        if (objD != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (Intrinsics.areEqual(objD, bu.a.a.INSTANCE)) {
            yt.a aVar3 = this.mbpHub;
            if (aVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
            } else {
                aVar = aVar3;
            }
            h0 h0VarA = aVar.a();
            dVar.label = 2;
            objD = po0.k.D(h0VarA, dVar);
        }
        return lw.j.CONNECTION_ERROR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void k0(boolean isTakingTooLong) throws NoWhenBranchMatchedException {
        Object objB0;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        lw.h.Started started = new lw.h.Started(hawkeyeOtaUpdateScreenConfig.getVid().a(), isTakingTooLong, this.isLinkingFlow, new lw.i.AssetUpdate(lw.g.INSTALLING));
        r0<lw.e> r0Var = this._screenState;
        Result.Success successC = this.updateScreenContentFactory.c(started);
        if (successC instanceof Result.Success) {
            ds.f fVar = ds.f.ASSET;
            L0(fVar, new e(null));
            M0(fVar);
            objB0 = (lw.e) successC.getData();
        } else {
            if (!(successC instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successC).getException());
            objB0 = B0();
        }
        r0Var.setValue(objB0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void l0(t tVar, boolean z2, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        tVar.k0(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void m0() throws NoWhenBranchMatchedException {
        Object objB0;
        r0<lw.e> r0Var = this._screenState;
        Result.Success successC = this.updateScreenContentFactory.c(new lw.h.FindingBand(this.isLinkingFlow, new f(this)));
        if (successC instanceof Result.Success) {
            objB0 = (lw.e) successC.getData();
        } else {
            if (!(successC instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successC).getException());
            objB0 = B0();
        }
        r0Var.setValue(objB0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void n0(boolean showTakingTooLong, Function0<? extends lw.i> fourStepUpdateTypeLoaderProvider) throws NoWhenBranchMatchedException {
        Object objB0;
        lw.i iVar = (lw.i) fourStepUpdateTypeLoaderProvider.invoke();
        if (iVar == null || Intrinsics.areEqual(this.previousLoaderStep, iVar)) {
            return;
        }
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        lw.h.Started started = new lw.h.Started(hawkeyeOtaUpdateScreenConfig.getVid().a(), showTakingTooLong, this.isLinkingFlow, iVar);
        r0<lw.e> r0Var = this._screenState;
        Result.Success successC = this.updateScreenContentFactory.c(started);
        if (successC instanceof Result.Success) {
            objB0 = (lw.e) successC.getData();
        } else {
            if (!(successC instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successC).getException());
            objB0 = B0();
        }
        r0Var.setValue(objB0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    static /* synthetic */ void o0(t tVar, boolean z2, Function0 function0, int i2, Object obj) throws NoWhenBranchMatchedException {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        tVar.n0(z2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCloseClicked() {
        this.updateScreenNavigator.a(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.y.a.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        if (w0(r11, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0100, code lost:
    
        if (x0(r9, null, r0, 1, null) == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p0(a aVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        g gVar;
        bt.d dVar;
        String str;
        String str2;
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
        Object obj = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = gVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            int i4 = b.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i4 == 1) {
                gVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                gVar.label = 1;
            } else if (i4 == 2) {
                dVar = this.otaUpdateReporter;
                HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
                if (hawkeyeOtaUpdateScreenConfig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeOtaUpdateScreenConfig = null;
                }
                String guestId = hawkeyeOtaUpdateScreenConfig.getGuestId();
                HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = this.updateConfiguration;
                if (hawkeyeOtaUpdateScreenConfig2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
                    hawkeyeOtaUpdateScreenConfig2 = null;
                }
                String strB = hawkeyeOtaUpdateScreenConfig2.getVid().b();
                com.disney.wdpro.hawkeye.headless.api.c cVar = this.headless;
                yt.a aVar2 = this.mbpHub;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpHub");
                    aVar2 = null;
                }
                gVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                gVar.L$1 = dVar;
                gVar.L$2 = guestId;
                gVar.L$3 = strB;
                gVar.label = 2;
                Object objQ = cVar.q(aVar2, gVar);
                if (objQ != coroutine_suspended) {
                    str = guestId;
                    obj = objQ;
                    str2 = strB;
                    dVar.c(str, str2, (qt.g) ju.b.a((ju.a) obj), D0());
                    l0(this, false, 1, null);
                }
            } else if (i4 == 3) {
                v0(new lw.i.AssetUpdate(lw.g.COMPLETE));
                K0();
            } else {
                if (i4 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                lw.j jVar = lw.j.GENERAL;
                gVar.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
                gVar.label = 3;
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i3 == 2) {
            str2 = (String) gVar.L$3;
            str = (String) gVar.L$2;
            dVar = (bt.d) gVar.L$1;
            ResultKt.throwOnFailure(obj);
            dVar.c(str, str2, (qt.g) ju.b.a((ju.a) obj), D0());
            l0(this, false, 1, null);
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            K0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (u0(r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x009d, code lost:
    
        if (w0(r11, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
    
        if (r10.w0((lw.j) r11, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0100, code lost:
    
        if (x0(r9, null, r0, 1, null) == r1) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q0(final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        h hVar;
        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar2;
        t tVar;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i2 = hVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hVar.label = i2 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objJ0 = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = hVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ0);
            switch (b.$EnumSwitchMapping$2[dVar.ordinal()]) {
                case 1:
                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                    hVar.label = 1;
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    o0(this, false, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.r
                        public final Object invoke() {
                            return t.r0(this.a, dVar);
                        }
                    }, 1, null);
                    ds.f fVar = ds.f.ASSET_AND_FIRMWARE;
                    L0(fVar, new i(null));
                    M0(fVar);
                    break;
                case 7:
                    v0(new lw.i.AssetAndFirmwareUpdate(lw.b.COMPLETE));
                    K0();
                    break;
                case 8:
                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                    hVar.L$1 = this;
                    hVar.label = 2;
                    objJ0 = j0(hVar);
                    if (objJ0 != coroutine_suspended) {
                        dVar2 = dVar;
                        tVar = this;
                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar2);
                        hVar.L$1 = null;
                        hVar.label = 3;
                        break;
                    }
                    return coroutine_suspended;
                case AdapterKeys.KEY_REVIEW_SERVICE_YOUR_WAY /* 9 */:
                    lw.j jVar = lw.j.DOWNLOAD_ERROR;
                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                    hVar.label = 4;
                    break;
                case 10:
                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar);
                    hVar.label = 5;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objJ0);
                return Unit.INSTANCE;
            }
            if (i3 == 2) {
                tVar = (t) hVar.L$1;
                dVar2 = (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d) hVar.L$0;
                ResultKt.throwOnFailure(objJ0);
                hVar.L$0 = SpillingKt.nullOutSpilledVariable(dVar2);
                hVar.L$1 = null;
                hVar.label = 3;
            } else {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ResultKt.throwOnFailure(objJ0);
                        return Unit.INSTANCE;
                    }
                    if (i3 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objJ0);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(objJ0);
            }
            K0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lw.i r0(t tVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.d dVar) {
        return tVar.C0(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        if (u0(r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a0, code lost:
    
        if (w0(r11, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cb, code lost:
    
        if (r10.w0((lw.j) r11, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0110, code lost:
    
        if (x0(r9, null, r0, 1, null) == r1) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s0(final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g gVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        j jVar;
        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g gVar2;
        t tVar;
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
        Object objJ0 = jVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = jVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ0);
            switch (b.$EnumSwitchMapping$1[gVar.ordinal()]) {
                case 1:
                    jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                    jVar.label = 1;
                    break;
                case 2:
                case 3:
                case 4:
                    o0(this, false, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.s
                        public final Object invoke() {
                            return t.t0(this.a, gVar);
                        }
                    }, 1, null);
                    ds.f fVar = ds.f.FIRMWARE;
                    L0(fVar, new k(null));
                    M0(fVar);
                    break;
                case 5:
                    Boxing.boxInt(yn.e.a("*** Band is reconnecting", new Object[0]));
                    break;
                case 6:
                    v0(new lw.i.FirmwareUpdate(lw.b.COMPLETE));
                    K0();
                    break;
                case 7:
                    jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                    jVar.L$1 = this;
                    jVar.label = 2;
                    objJ0 = j0(jVar);
                    if (objJ0 != coroutine_suspended) {
                        gVar2 = gVar;
                        tVar = this;
                        jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar2);
                        jVar.L$1 = null;
                        jVar.label = 3;
                        break;
                    }
                    return coroutine_suspended;
                case 8:
                    lw.j jVar2 = lw.j.DOWNLOAD_ERROR;
                    jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                    jVar.label = 4;
                    break;
                case AdapterKeys.KEY_REVIEW_SERVICE_YOUR_WAY /* 9 */:
                    jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar);
                    jVar.label = 5;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i3 == 1) {
                ResultKt.throwOnFailure(objJ0);
                return Unit.INSTANCE;
            }
            if (i3 == 2) {
                tVar = (t) jVar.L$1;
                gVar2 = (com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g) jVar.L$0;
                ResultKt.throwOnFailure(objJ0);
                jVar.L$0 = SpillingKt.nullOutSpilledVariable(gVar2);
                jVar.L$1 = null;
                jVar.label = 3;
            } else if (i3 == 3) {
                ResultKt.throwOnFailure(objJ0);
            } else if (i3 == 4) {
                ResultKt.throwOnFailure(objJ0);
                K0();
            } else {
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objJ0);
                K0();
            }
            K0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final lw.i t0(t tVar, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.g gVar) {
        return tVar.A0(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d6, code lost:
    
        if (r12.w0((lw.j) r13, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u0(Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        l lVar;
        Result<lw.e> resultC;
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
        Object objJ0 = lVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = lVar.label;
        if (i3 != 0) {
            if (i3 == 1) {
                this = (t) lVar.L$1;
                resultC = (Result) lVar.L$0;
                ResultKt.throwOnFailure(objJ0);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objJ0);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objJ0);
        bt.d dVar = this.otaUpdateReporter;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        String guestId = hawkeyeOtaUpdateScreenConfig.getGuestId();
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = this.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig2 = null;
        }
        dVar.a("Failed to reconnect to the band after Firmware OTA", guestId, hawkeyeOtaUpdateScreenConfig2.getVid().b(), (qt.g) null, D0());
        resultC = this.updateScreenContentFactory.c(new lw.h.Troubleshooting(this.isLinkingFlow, new m(this), new n(this), new o(this)));
        if (resultC instanceof Result.Success) {
            this._screenState.setValue((lw.e) ((Result.Success) resultC).getData());
            return Unit.INSTANCE;
        }
        if (!(resultC instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        this.crashHelper.recordHandledException(((Result.Failure) resultC).getException());
        lVar.L$0 = SpillingKt.nullOutSpilledVariable(resultC);
        lVar.L$1 = this;
        lVar.label = 1;
        objJ0 = j0(lVar);
        if (objJ0 != coroutine_suspended) {
        }
        return coroutine_suspended;
        lVar.L$0 = SpillingKt.nullOutSpilledVariable(resultC);
        lVar.L$1 = null;
        lVar.label = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void v0(lw.i updateTypeWithLoaderStep) throws NoWhenBranchMatchedException {
        Object objB0;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new p(null), 3, (Object) null);
        jw.a aVar = this.updateScreenContentFactory;
        boolean z2 = this.isLinkingFlow;
        Result.Success successC = aVar.c(new lw.h.Complete(z2, updateTypeWithLoaderStep, !z2 ? new q(this) : new r(this)));
        r0<lw.e> r0Var = this._screenState;
        if (successC instanceof Result.Success) {
            objB0 = (lw.e) successC.getData();
        } else {
            if (!(successC instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successC).getException());
            objB0 = B0();
        }
        r0Var.setValue(objB0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object w0(final lw.j jVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        Object objI0 = i0(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.q
            public final Object invoke(Object obj) {
                return t.y0(this.a, jVar, (lw.a) obj);
            }
        }, continuation);
        return objI0 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI0 : Unit.INSTANCE;
    }

    static /* synthetic */ Object x0(t tVar, lw.j jVar, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            jVar = null;
        }
        return tVar.w0(jVar, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit y0(t tVar, lw.j jVar, lw.a aVar) throws NoWhenBranchMatchedException {
        Object objB0;
        Intrinsics.checkNotNullParameter(aVar, "batteryLevelInfo");
        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.e eVar = tVar.getInitialProblemForUpdate;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig = tVar.updateConfiguration;
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig2 = null;
        if (hawkeyeOtaUpdateScreenConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
            hawkeyeOtaUpdateScreenConfig = null;
        }
        lw.j jVarA = eVar.a(hawkeyeOtaUpdateScreenConfig, aVar, jVar, new s(tVar));
        HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig3 = tVar.updateConfiguration;
        if (hawkeyeOtaUpdateScreenConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("updateConfiguration");
        } else {
            hawkeyeOtaUpdateScreenConfig2 = hawkeyeOtaUpdateScreenConfig3;
        }
        lw.h.NotStarted notStarted = new lw.h.NotStarted(hawkeyeOtaUpdateScreenConfig2.getVid().a(), jVarA, tVar.isLinkingFlow, new C0049t(tVar), new u(tVar));
        r0<lw.e> r0Var = tVar._screenState;
        Result.Success successC = tVar.updateScreenContentFactory.c(notStarted);
        if (successC instanceof Result.Success) {
            objB0 = (lw.e) successC.getData();
        } else {
            if (!(successC instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            objB0 = tVar.B0();
        }
        r0Var.setValue(objB0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new v(null), 3, (Object) null);
    }

    public final void F0(@NotNull HawkeyeOtaUpdateScreenConfig updateConfiguration) {
        Intrinsics.checkNotNullParameter(updateConfiguration, "updateConfiguration");
        this.updateConfiguration = updateConfiguration;
        this.isLinkingFlow = updateConfiguration instanceof HawkeyeOtaUpdateScreenConfig.PairingFlowType;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new w(updateConfiguration, null), 3, (Object) null);
    }

    public final void P0() {
        this.analyticsHelper.a();
    }

    public final void Q0() {
        this.analyticsHelper.b();
    }

    @NotNull
    public final m0<lw.e> getScreenState() {
        return this._screenState;
    }
}
