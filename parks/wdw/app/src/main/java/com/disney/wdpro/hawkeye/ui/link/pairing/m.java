package com.disney.wdpro.hawkeye.ui.link.pairing;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.eservices_ui.resort.ui.fragments.listeners.CallDialogFragment;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.headless.ble.p;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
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
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.m3;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001:\u0002tuB\u007f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!J \u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b'\u0010(J \u0010*\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020&2\u0006\u0010$\u001a\u00020#H\u0082@¢\u0006\u0004\b*\u0010+JH\u00103\u001a\u0012\u0012\u0004\u0012\u00020,0%j\b\u0012\u0004\u0012\u00020,`-2\u0016\u0010.\u001a\u0012\u0012\u0004\u0012\u00020,0%j\b\u0012\u0004\u0012\u00020,`-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0082@¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u001fH\u0002¢\u0006\u0004\b5\u0010!J\u0017\u00108\u001a\u00020\u001f2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u001f2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020,0:H\u0002¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u001fH\u0002¢\u0006\u0004\b>\u0010!J\u000f\u0010?\u001a\u00020\u001fH\u0002¢\u0006\u0004\b?\u0010!J!\u0010C\u001a\u00020\u001f2\b\u0010@\u001a\u0004\u0018\u00010\u00102\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\u001fH\u0002¢\u0006\u0004\bE\u0010!J\u000f\u0010F\u001a\u00020\u001fH\u0002¢\u0006\u0004\bF\u0010!J\u000f\u0010G\u001a\u00020\u001fH\u0002¢\u0006\u0004\bG\u0010!JO\u0010R\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u00102\u0006\u0010I\u001a\u00020\u00102\u0006\u0010J\u001a\u00020\u00102\b\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u00102\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020O¢\u0006\u0004\bR\u0010SJ%\u0010U\u001a\u00020\u001f2\u0016\u0010T\u001a\u0012\u0012\u0004\u0012\u00020\u001f0%j\b\u0012\u0004\u0012\u00020\u001f`-¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u001f¢\u0006\u0004\bW\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010_R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010`R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010aR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010bR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020d0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010g\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010I\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010_R\u0016\u0010H\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010_R\u0016\u0010M\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bM\u0010_R\u0016\u0010N\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010_R\u0016\u0010J\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010_R\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010iR\u0016\u0010j\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010hR\u0016\u0010k\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0018\u0010n\u001a\u0004\u0018\u00010m8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010P\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010*R\u0016\u0010Q\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010*R\u0017\u0010s\u001a\b\u0012\u0004\u0012\u00020d0p8F¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006v"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Loy/b;", "navigationHelper", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i;", "screenFactory", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "hawkeyeHeadless", "Lpy/b;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVid", "Lfv/f;", "pairingReporter", "", "generalErrorMessage", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "getMagicBandPlusDetailsUseCase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/a;", "checkForSoftwareUpdates", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "uploadNewMbpThemeToBandUseCase", "Lhr/b;", "Llr/a$b$a;", "mbPlusConfigurationRepository", "Lur/a;", "contentRepository", "<init>", "(Lcom/disney/wdpro/analytics/o;Loy/b;Lcom/disney/wdpro/hawkeye/ui/link/pairing/i;Lcom/disney/wdpro/hawkeye/headless/api/c;Lpy/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lfv/f;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/a;Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;Lhr/b;Lhr/b;)V", "", "f0", "()V", "b0", "", "scanOrConnectTimeoutMillis", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lzt/b;", "S", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mbpDevice", "Z", "(Lzt/b;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lqt/g;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "mbpDeviceStatusResult", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "mbpDetails", "Lyt/a;", "mbpHub", "R", "(Lcom/disney/wdpro/ma/support/core/result/Result;Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;Lyt/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;", "softwareUpdateStatusResult", "e0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/g;)V", "Lju/a;", "deviceStatusResult", "c0", "(Lju/a;)V", "V", "d0", CallDialogFragment.MESSAGE_ARGS, "Lpy/a;", "analyticsReason", "W", "(Ljava/lang/String;Lpy/a;)V", "emitGeneralError", "h0", "i0", uy.c.GUEST_ID, "deviceVid", "displayDeviceVid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "productId", uy.c.MEDIA_TYPE, "", "launchedFromManageMedia", "isPrimary", "T", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;ZZ)V", "result", "Y", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "onBackPressed", "Lcom/disney/wdpro/analytics/o;", "Loy/b;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/i;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lpy/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lfv/f;", "Ljava/lang/String;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/use_case/a;", "Lcom/disney/wdpro/hawkeye/domain/mbp/update/b;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "_uiStateLiveData", "Landroidx/lifecycle/r0;", "pairingContent", "Lur/a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "content", "magicBandPlusConfig", "Llr/a$b$a;", "Lkotlinx/coroutines/f2;", "pairingJob", "Lkotlinx/coroutines/f2;", "Landroidx/lifecycle/m0;", "getUiStateLiveData", "()Landroidx/lifecycle/m0;", "uiStateLiveData", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePairingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 HawkeyeResult.kt\ncom/disney/wdpro/hawkeye/headless/result/HawkeyeResultKt\n*L\n1#1,547:1\n71#2,2:548\n71#2,2:550\n29#3,2:552\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel\n*L\n313#1:548,2\n316#1:550,2\n437#1:552,2\n*E\n"})
public final class m extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final r0<b> _uiStateLiveData;

    @NotNull
    private final py.b analyticsHelper;

    @Nullable
    private MAAssetType asset;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a checkForSoftwareUpdates;

    @Nullable
    private final ur.a content;

    @NotNull
    private final o crashHelper;
    private String deviceVid;
    private String displayDeviceVid;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVid;

    @NotNull
    private final String generalErrorMessage;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d getMagicBandPlusDetailsUseCase;
    private String guestId;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c hawkeyeHeadless;
    private boolean isPrimary;
    private boolean launchedFromManageMedia;

    @Nullable
    private final lr.a.b.a magicBandPlusConfig;
    private String mediaType;

    @NotNull
    private final oy.b navigationHelper;
    private ur.a pairingContent;

    @Nullable
    private f2 pairingJob;

    @NotNull
    private final fv.f pairingReporter;
    private String productId;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.link.pairing.i screenFactory;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.mbp.update.b uploadNewMbpThemeToBandUseCase;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends Exception {
        public static final int $stable = 8;

        public a() {
            super("Required device not found during scan");
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "", "<init>", "()V", "g", "a", "f", "e", "d", "b", "c", "h", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$d;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$e;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$f;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$g;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$h;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$a, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$a;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "", "title", CallDialogFragment.MESSAGE_ARGS, "positiveButtonText", "negativeButtonText", "Lkotlin/Function0;", "", "positiveButtonHandler", "negativeButtonHandler", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "a", "e", "c", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class BluetoothScanningTimedOut extends b {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final Function0<Unit> negativeButtonHandler;

            @NotNull
            private final String negativeButtonText;

            @NotNull
            private final Function0<Unit> positiveButtonHandler;

            @NotNull
            private final String positiveButtonText;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public BluetoothScanningTimedOut(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, CallDialogFragment.MESSAGE_ARGS);
                Intrinsics.checkNotNullParameter(str3, "positiveButtonText");
                Intrinsics.checkNotNullParameter(str4, "negativeButtonText");
                Intrinsics.checkNotNullParameter(function0, "positiveButtonHandler");
                Intrinsics.checkNotNullParameter(function1, "negativeButtonHandler");
                this.title = str;
                this.message = str2;
                this.positiveButtonText = str3;
                this.negativeButtonText = str4;
                this.positiveButtonHandler = function0;
                this.negativeButtonHandler = function1;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Function0<Unit> b() {
                return this.negativeButtonHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getNegativeButtonText() {
                return this.negativeButtonText;
            }

            @NotNull
            public final Function0<Unit> d() {
                return this.positiveButtonHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getPositiveButtonText() {
                return this.positiveButtonText;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof BluetoothScanningTimedOut)) {
                    return false;
                }
                BluetoothScanningTimedOut bluetoothScanningTimedOut = (BluetoothScanningTimedOut) other;
                return Intrinsics.areEqual(this.title, bluetoothScanningTimedOut.title) && Intrinsics.areEqual(this.message, bluetoothScanningTimedOut.message) && Intrinsics.areEqual(this.positiveButtonText, bluetoothScanningTimedOut.positiveButtonText) && Intrinsics.areEqual(this.negativeButtonText, bluetoothScanningTimedOut.negativeButtonText) && Intrinsics.areEqual(this.positiveButtonHandler, bluetoothScanningTimedOut.positiveButtonHandler) && Intrinsics.areEqual(this.negativeButtonHandler, bluetoothScanningTimedOut.negativeButtonHandler);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.positiveButtonText.hashCode()) * 31) + this.negativeButtonText.hashCode()) * 31) + this.positiveButtonHandler.hashCode()) * 31) + this.negativeButtonHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "BluetoothScanningTimedOut(title=" + this.title + ", message=" + this.message + ", positiveButtonText=" + this.positiveButtonText + ", negativeButtonText=" + this.negativeButtonText + ", positiveButtonHandler=" + this.positiveButtonHandler + ", negativeButtonHandler=" + this.negativeButtonHandler + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$b;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ContentError extends b {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ContentError(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ContentError) && Intrinsics.areEqual(this.bannerConfig, ((ContentError) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ContentError(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$c, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$c;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GeneralError extends b {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public GeneralError(@NotNull MABannerConfig mABannerConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(mABannerConfig, "bannerConfig");
                this.bannerConfig = mABannerConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GeneralError) && Intrinsics.areEqual(this.bannerConfig, ((GeneralError) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "GeneralError(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$d, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$d;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "skipCta", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewTypes", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSkipCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingCompleted extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility skipCta;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingCompleted(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "skipCta");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.skipCta = textWithAccessibility;
                this.viewTypes = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.viewTypes;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PairingCompleted)) {
                    return false;
                }
                PairingCompleted pairingCompleted = (PairingCompleted) other;
                return Intrinsics.areEqual(this.skipCta, pairingCompleted.skipCta) && Intrinsics.areEqual(this.viewTypes, pairingCompleted.viewTypes);
            }

            public int hashCode() {
                return (this.skipCta.hashCode() * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairingCompleted(skipCta=" + this.skipCta + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$e, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$e;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "skipCta", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewTypes", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSkipCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingInProgress extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility skipCta;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingInProgress(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "skipCta");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.skipCta = textWithAccessibility;
                this.viewTypes = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.viewTypes;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PairingInProgress)) {
                    return false;
                }
                PairingInProgress pairingInProgress = (PairingInProgress) other;
                return Intrinsics.areEqual(this.skipCta, pairingInProgress.skipCta) && Intrinsics.areEqual(this.viewTypes, pairingInProgress.viewTypes);
            }

            public int hashCode() {
                return (this.skipCta.hashCode() * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairingInProgress(skipCta=" + this.skipCta + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$f, reason: from toString */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\u000eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001e¨\u0006 "}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$f;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "", "title", CallDialogFragment.MESSAGE_ARGS, "positiveButtonText", "negativeButtonText", "Lkotlin/Function0;", "", "positiveButtonHandler", "negativeButtonHandler", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "a", "e", "c", "Lkotlin/jvm/functions/Function0;", "d", "()Lkotlin/jvm/functions/Function0;", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairingUnsuccessful extends b {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final Function0<Unit> negativeButtonHandler;

            @NotNull
            private final String negativeButtonText;

            @NotNull
            private final Function0<Unit> positiveButtonHandler;

            @NotNull
            private final String positiveButtonText;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairingUnsuccessful(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, CallDialogFragment.MESSAGE_ARGS);
                Intrinsics.checkNotNullParameter(str3, "positiveButtonText");
                Intrinsics.checkNotNullParameter(str4, "negativeButtonText");
                Intrinsics.checkNotNullParameter(function0, "positiveButtonHandler");
                Intrinsics.checkNotNullParameter(function1, "negativeButtonHandler");
                this.title = str;
                this.message = str2;
                this.positiveButtonText = str3;
                this.negativeButtonText = str4;
                this.positiveButtonHandler = function0;
                this.negativeButtonHandler = function1;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Function0<Unit> b() {
                return this.negativeButtonHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getNegativeButtonText() {
                return this.negativeButtonText;
            }

            @NotNull
            public final Function0<Unit> d() {
                return this.positiveButtonHandler;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getPositiveButtonText() {
                return this.positiveButtonText;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PairingUnsuccessful)) {
                    return false;
                }
                PairingUnsuccessful pairingUnsuccessful = (PairingUnsuccessful) other;
                return Intrinsics.areEqual(this.title, pairingUnsuccessful.title) && Intrinsics.areEqual(this.message, pairingUnsuccessful.message) && Intrinsics.areEqual(this.positiveButtonText, pairingUnsuccessful.positiveButtonText) && Intrinsics.areEqual(this.negativeButtonText, pairingUnsuccessful.negativeButtonText) && Intrinsics.areEqual(this.positiveButtonHandler, pairingUnsuccessful.positiveButtonHandler) && Intrinsics.areEqual(this.negativeButtonHandler, pairingUnsuccessful.negativeButtonHandler);
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return (((((((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + this.positiveButtonText.hashCode()) * 31) + this.negativeButtonText.hashCode()) * 31) + this.positiveButtonHandler.hashCode()) * 31) + this.negativeButtonHandler.hashCode();
            }

            @NotNull
            public String toString() {
                return "PairingUnsuccessful(title=" + this.title + ", message=" + this.message + ", positiveButtonText=" + this.positiveButtonText + ", negativeButtonText=" + this.negativeButtonText + ", positiveButtonHandler=" + this.positiveButtonHandler + ", negativeButtonHandler=" + this.negativeButtonHandler + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$b$g, reason: from toString */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$g;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "skipCta", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "viewTypes", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSkipCta", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/List;", "a", "()Ljava/util/List;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ReadyToPair extends b {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility skipCta;

            @NotNull
            private final List<MADiffUtilAdapterItem> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReadyToPair(@NotNull TextWithAccessibility textWithAccessibility, @NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "skipCta");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.skipCta = textWithAccessibility;
                this.viewTypes = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> a() {
                return this.viewTypes;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReadyToPair)) {
                    return false;
                }
                ReadyToPair readyToPair = (ReadyToPair) other;
                return Intrinsics.areEqual(this.skipCta, readyToPair.skipCta) && Intrinsics.areEqual(this.viewTypes, readyToPair.viewTypes);
            }

            public int hashCode() {
                return (this.skipCta.hashCode() * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ReadyToPair(skipCta=" + this.skipCta + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b$h;", "Lcom/disney/wdpro/hawkeye/ui/link/pairing/m$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class h extends b {
            public static final int $stable = 0;

            @NotNull
            public static final h INSTANCE = new h();

            private h() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel", f = "HawkeyePairingViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {376, 389}, m = "checkForAutoAssetUpdate", n = {"mbpDeviceStatusResult", "mbpDetails", "mbpHub", "assetData", "mbpDeviceStatusResult", "mbpDetails", "mbpHub", "assetData", "updateResult"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class c extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.R(null, null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lzt/b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$findMagicBandPlus$2", f = "HawkeyePairingViewModel.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyePairingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,547:1\n49#2:548\n51#2:552\n46#3:549\n51#3:551\n105#4:550\n*S KotlinDebug\n*F\n+ 1 HawkeyePairingViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n*L\n260#1:548\n260#1:552\n260#1:549\n260#1:551\n260#1:550\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends zt.b>>, Object> {
        int label;

        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lpo0/i;", "Lpo0/j;", "collector", "", "collect", "(Lpo0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
        public static final class a implements po0.i<Result<? extends zt.b>> {
            final /* synthetic */ po0.i $this_unsafeTransform$inlined;
            final /* synthetic */ m this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$d$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HawkeyePairingViewModel.kt\ncom/disney/wdpro/hawkeye/ui/link/pairing/HawkeyePairingViewModel$findMagicBandPlus$2\n*L\n1#1,49:1\n50#2:50\n261#3,23:51\n*E\n"})
            public static final class C0092a<T> implements po0.j {
                final /* synthetic */ po0.j $this_unsafeFlow;
                final /* synthetic */ m this$0;

                /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$d$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
                @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$findMagicBandPlus$2$invokeSuspend$$inlined$map$1$2", f = "HawkeyePairingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                public static final class C0093a extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public C0093a(Continuation continuation) {
                        super(continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return C0092a.this.emit(null, this);
                    }
                }

                public C0092a(po0.j jVar, m mVar) {
                    this.$this_unsafeFlow = jVar;
                    this.this$0 = mVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                public final Object emit(Object obj, Continuation continuation) throws NoWhenBranchMatchedException {
                    C0093a c0093a;
                    String str;
                    String str2;
                    Result.Success success;
                    String str3;
                    String str4;
                    if (continuation instanceof C0093a) {
                        c0093a = (C0093a) continuation;
                        int i = c0093a.label;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            c0093a.label = i - Integer.MIN_VALUE;
                        } else {
                            c0093a = new C0093a(continuation);
                        }
                    } else {
                        c0093a = new C0093a(continuation);
                    }
                    Object obj2 = c0093a.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = c0093a.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        po0.j jVar = this.$this_unsafeFlow;
                        ju.a.b bVar = (ju.a) obj;
                        Objects.toString(bVar);
                        if (bVar instanceof ju.a.b) {
                            com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar = this.this$0.findDeviceForVid;
                            String str5 = this.this$0.deviceVid;
                            if (str5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                str5 = null;
                            }
                            zt.b bVarA = aVar.a(str5, (List) bVar.a());
                            if (bVarA != null) {
                                success = new Result.Success(bVarA);
                            } else {
                                Result.Success failure = new Result.Failure(new a());
                                fv.f fVar = this.this$0.pairingReporter;
                                String str6 = this.this$0.deviceVid;
                                if (str6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                    str3 = null;
                                } else {
                                    str3 = str6;
                                }
                                String str7 = this.this$0.guestId;
                                if (str7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                                    str4 = null;
                                } else {
                                    str4 = str7;
                                }
                                fv.f.e(fVar, str3, str4, failure.getException().getMessage(), false, 8, (Object) null);
                                success = failure;
                            }
                        } else {
                            if (!(bVar instanceof ju.a.a)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            ju.a.a aVar2 = (ju.a.a) bVar;
                            Result.Success failure2 = new Result.Failure(aVar2.a());
                            fv.f fVar2 = this.this$0.pairingReporter;
                            String str8 = this.this$0.deviceVid;
                            if (str8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                str = null;
                            } else {
                                str = str8;
                            }
                            String str9 = this.this$0.guestId;
                            if (str9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                                str2 = null;
                            } else {
                                str2 = str9;
                            }
                            fv.f.e(fVar2, str, str2, aVar2.a().getMessage(), false, 8, (Object) null);
                            success = failure2;
                        }
                        c0093a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        c0093a.L$1 = SpillingKt.nullOutSpilledVariable(c0093a);
                        c0093a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        c0093a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        c0093a.I$0 = 0;
                        c0093a.label = 1;
                        if (jVar.emit(success, c0093a) == coroutine_suspended) {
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

            public a(po0.i iVar, m mVar) {
                this.$this_unsafeTransform$inlined = iVar;
                this.this$0 = mVar;
            }

            public Object collect(po0.j jVar, Continuation continuation) {
                Object objCollect = this.$this_unsafeTransform$inlined.collect(new C0092a(jVar, this.this$0), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }

        d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new d(continuation);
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
            a aVar = new a(m.this.hawkeyeHeadless.h(), m.this);
            this.label = 1;
            Object objD = po0.k.D(aVar, this);
            return objD == coroutine_suspended ? coroutine_suspended : objD;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<zt.b>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$initialize$1$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $guestId;
        final /* synthetic */ boolean $isPrimary;
        final /* synthetic */ String $productId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, boolean z, String str2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$productId = str;
            this.$isPrimary = z;
            this.$guestId = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new e(this.$productId, this.$isPrimary, this.$guestId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m.this.f0();
                m.this.analyticsHelper.h(this.$productId, this.$isPrimary);
                this.label = 1;
                if (z0.b(50L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            com.disney.wdpro.hawkeye.headless.api.e.c cVarE = m.this.hawkeyeHeadless.e();
            if (Intrinsics.areEqual(cVarE, com.disney.wdpro.hawkeye.headless.api.e.b.INSTANCE)) {
                m.this.b0();
            } else if (cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.a) {
                fv.f fVar = m.this.pairingReporter;
                String str = m.this.deviceVid;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                    str = null;
                }
                fVar.g(str, this.$guestId);
                m.this._uiStateLiveData.setValue(b.h.INSTANCE);
            } else {
                if (!(cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                Objects.toString(cVarE.a());
                m.this._uiStateLiveData.setValue(new b.GeneralError(new MABannerConfig(m.this.generalErrorMessage, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null)));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function0<Unit> {
        f(Object obj) {
            super(0, obj, m.class, "skipPairingClickedUnsuccessful", "skipPairingClickedUnsuccessful()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m455invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m455invoke() {
            ((m) ((CallableReference) this).receiver).i0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, m.class, "retryScanAndPair", "retryScanAndPair()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m456invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m456invoke() {
            ((m) ((CallableReference) this).receiver).d0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, m.class, "skipPairingClickedUnsuccessful", "skipPairingClickedUnsuccessful()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m457invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m457invoke() {
            ((m) ((CallableReference) this).receiver).i0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel", f = "HawkeyePairingViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {295, 306, 312, 319}, m = "pairAndConnectToMbp", n = {"mbpDevice", "scanOrConnectTimeoutMillis", "mbpDevice", "connectResult", "mbpHub", "mbpDetailsDeferred", "getDeviceStatusDeferred", "scanOrConnectTimeoutMillis", "mbpDevice", "connectResult", "mbpHub", "mbpDetailsDeferred", "getDeviceStatusDeferred", "mbpDeviceStatusResult", "scanOrConnectTimeoutMillis", "mbpDevice", "connectResult", "mbpHub", "mbpDetailsDeferred", "getDeviceStatusDeferred", "mbpDeviceStatusResult", "mbpDetails", "scanOrConnectTimeoutMillis", "$i$a$-let-HawkeyePairingViewModel$pairAndConnectToMbp$softwareUpdateStatusResult$3"}, s = {"L$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0"}, v = 1)
    static final class i extends ContinuationImpl {
        int I$0;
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

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return m.this.Z(null, 0L, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "Lqt/g;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$getDeviceStatusDeferred$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends qt.g>>, Object> {
        final /* synthetic */ yt.a $mbpHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(yt.a aVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$mbpHub = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new j(this.$mbpHub, continuation);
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
            com.disney.wdpro.hawkeye.headless.api.c cVar = m.this.hawkeyeHeadless;
            yt.a aVar = this.$mbpHub;
            this.label = 1;
            Object objQ = cVar.q(aVar, this);
            return objQ == coroutine_suspended ? coroutine_suspended : objQ;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<qt.g>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0001j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u00020\u0001j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00040\u0001j\b\u0012\u0004\u0012\u00020\u0004`\u00050\u0002`\u0005*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "", "Lcom/disney/wdpro/hawkeye/domain/guest_products/model/HawkeyeMagicBandPlusDetails;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$pairAndConnectToMbp$mbpDetailsDeferred$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Map<String, ? extends Result<? extends HawkeyeMagicBandPlusDetails>>>>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new k(continuation);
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
            com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar = m.this.getMagicBandPlusDetailsUseCase;
            String str = m.this.deviceVid;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                str = null;
            }
            String str3 = m.this.guestId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            } else {
                str2 = str3;
            }
            List listListOf = CollectionsKt.listOf(new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.c(str, str2, true));
            this.label = 1;
            Object objB = com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d.b(dVar, listListOf, false, this, 2, (Object) null);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Result<? extends Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>>>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$pairDevice$1", f = "HawkeyePairingViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {226, 236}, m = "invokeSuspend", n = {"scanOrConnectTimeout", "scanOrConnectTimeoutMillis", "mbpDeviceResult", "mbpDevice", "scanOrConnectTimeout", "scanOrConnectTimeoutMillis"}, s = {"J$0", "J$1", "L$0", "L$1", "J$0", "J$1"}, v = 1)
    static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new l(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x010c, code lost:
        
            if (r5.Z(r4, r6, r16) == r1) goto L41;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            long jD;
            long millis;
            Object objS;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    millis = this.J$1;
                    jD = this.J$0;
                    ResultKt.throwOnFailure(obj);
                    objS = obj;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            fv.f fVar = m.this.pairingReporter;
            String str = m.this.deviceVid;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                str = null;
            }
            String str2 = m.this.guestId;
            if (str2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                str2 = null;
            }
            fVar.c(str, str2);
            lr.a.b.a aVar = m.this.magicBandPlusConfig;
            jD = aVar != null ? aVar.d() : 60;
            millis = TimeUnit.SECONDS.toMillis(jD);
            m mVar = m.this;
            this.J$0 = jD;
            this.J$1 = millis;
            this.label = 1;
            objS = mVar.S(millis, this);
            if (objS != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Success success = (Result) objS;
            if (success == null) {
                m.this.V();
            } else if (success instanceof Result.Success) {
                zt.b bVar = (zt.b) success.getData();
                py.b bVar2 = m.this.analyticsHelper;
                String str3 = m.this.productId;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productId");
                    str3 = null;
                }
                bVar2.g(str3, m.this.isPrimary);
                r0 r0Var = m.this._uiStateLiveData;
                ur.a aVar2 = m.this.pairingContent;
                if (aVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                    aVar2 = null;
                }
                TextWithAccessibility textWithAccessibilityO = aVar2.o();
                com.disney.wdpro.hawkeye.ui.link.pairing.i iVar = m.this.screenFactory;
                String str4 = m.this.displayDeviceVid;
                if (str4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                    str4 = null;
                }
                com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingInProgress pairingInProgress = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingInProgress(str4);
                ur.a aVar3 = m.this.pairingContent;
                if (aVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                    aVar3 = null;
                }
                r0Var.setValue(new b.PairingInProgress(textWithAccessibilityO, iVar.a(pairingInProgress, aVar3)));
                m mVar2 = m.this;
                this.L$0 = SpillingKt.nullOutSpilledVariable(success);
                this.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                this.J$0 = jD;
                this.J$1 = millis;
                this.label = 2;
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) success;
                if (failure.getException() instanceof p.a) {
                    m.this.W(failure.getException().getMessage(), py.a.PERMISSION_NOT_GRANTED);
                } else {
                    m.this.W(failure.getException().getMessage(), py.a.DEVICE_NOT_FOUND);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.link.pairing.m$m, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.link.pairing.HawkeyePairingViewModel$retryScanAndPair$1", f = "HawkeyePairingViewModel.kt", i = {}, l = {474}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C0094m extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C0094m(Continuation<? super C0094m> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return m.this.new C0094m(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                m.this.f0();
                this.label = 1;
                if (z0.b(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            m.this.b0();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public m(@NotNull o oVar, @NotNull oy.b bVar, @NotNull com.disney.wdpro.hawkeye.ui.link.pairing.i iVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull py.b bVar2, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, @NotNull fv.f fVar, @NotNull String str, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a aVar2, @NotNull com.disney.wdpro.hawkeye.domain.mbp.update.b bVar3, @NotNull hr.b<lr.a.b.a> bVar4, @NotNull hr.b<ur.a> bVar5) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "navigationHelper");
        Intrinsics.checkNotNullParameter(iVar, "screenFactory");
        Intrinsics.checkNotNullParameter(cVar, "hawkeyeHeadless");
        Intrinsics.checkNotNullParameter(bVar2, "analyticsHelper");
        Intrinsics.checkNotNullParameter(aVar, "findDeviceForVid");
        Intrinsics.checkNotNullParameter(fVar, "pairingReporter");
        Intrinsics.checkNotNullParameter(str, "generalErrorMessage");
        Intrinsics.checkNotNullParameter(dVar, "getMagicBandPlusDetailsUseCase");
        Intrinsics.checkNotNullParameter(aVar2, "checkForSoftwareUpdates");
        Intrinsics.checkNotNullParameter(bVar3, "uploadNewMbpThemeToBandUseCase");
        Intrinsics.checkNotNullParameter(bVar4, "mbPlusConfigurationRepository");
        Intrinsics.checkNotNullParameter(bVar5, "contentRepository");
        this.crashHelper = oVar;
        this.navigationHelper = bVar;
        this.screenFactory = iVar;
        this.hawkeyeHeadless = cVar;
        this.analyticsHelper = bVar2;
        this.findDeviceForVid = aVar;
        this.pairingReporter = fVar;
        this.generalErrorMessage = str;
        this.getMagicBandPlusDetailsUseCase = dVar;
        this.checkForSoftwareUpdates = aVar2;
        this.uploadNewMbpThemeToBandUseCase = bVar3;
        this._uiStateLiveData = new r0<>();
        this.content = (ur.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar5.getContent(), oVar);
        this.magicBandPlusConfig = (lr.a.b.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar4.getContent(), oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0100, code lost:
    
        if (r14 == r0) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object R(Result<qt.g> result, HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails, yt.a aVar, Continuation<? super Result<qt.g>> continuation) throws NoWhenBranchMatchedException {
        c cVar;
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsDataA;
        Object obj;
        yt.a aVar2;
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
        c cVar2 = cVar;
        Object objQ = cVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar2.label;
        if (i3 != 0) {
            if (i3 == 1) {
                HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData hawkeyeMbpAssetsData = (HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData) cVar2.L$3;
                aVar2 = (yt.a) cVar2.L$2;
                hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) cVar2.L$1;
                Result<qt.g> result2 = (Result) cVar2.L$0;
                ResultKt.throwOnFailure(objQ);
                hawkeyeMbpAssetsDataA = hawkeyeMbpAssetsData;
                result = result2;
                obj = objQ;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objQ);
            }
            return ct.a.a((ju.a) objQ);
        }
        ResultKt.throwOnFailure(objQ);
        if (!(result instanceof Result.Success)) {
            if (result instanceof Result.Failure) {
                return result;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (((qt.g) ((Result.Success) result).getData()).f().b().length() > 0) {
            return result;
        }
        hawkeyeMbpAssetsDataA = hawkeyeMagicBandPlusDetails.e().a();
        com.disney.wdpro.hawkeye.domain.mbp.update.b bVar = this.uploadNewMbpThemeToBandUseCase;
        String strF = hawkeyeMbpAssetsDataA.f();
        Map mapD = hawkeyeMbpAssetsDataA.d();
        HawkeyeMagicBandPlusDetails.HawkeyeMbpAssetsData.HawkeyeMbpPersonalizedColor hawkeyeMbpPersonalizedColorE = hawkeyeMbpAssetsDataA.e();
        cVar2.L$0 = SpillingKt.nullOutSpilledVariable(result);
        cVar2.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeMagicBandPlusDetails);
        cVar2.L$2 = aVar;
        cVar2.L$3 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpAssetsDataA);
        cVar2.label = 1;
        Object objD = bVar.d(aVar, strF, mapD, hawkeyeMbpPersonalizedColorE, cVar2);
        if (objD != coroutine_suspended) {
            obj = objD;
            aVar2 = aVar;
        }
        return coroutine_suspended;
        Result result3 = (Result) obj;
        if (!(result3 instanceof Result.Success)) {
            if (result3 instanceof Result.Failure) {
                return result3;
            }
            throw new NoWhenBranchMatchedException();
        }
        fv.f fVar = this.pairingReporter;
        String str = this.deviceVid;
        String str2 = null;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        }
        String str3 = this.guestId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
        } else {
            str2 = str3;
        }
        fVar.a(str, str2);
        com.disney.wdpro.hawkeye.headless.api.c cVar3 = this.hawkeyeHeadless;
        cVar2.L$0 = SpillingKt.nullOutSpilledVariable(result);
        cVar2.L$1 = SpillingKt.nullOutSpilledVariable(hawkeyeMagicBandPlusDetails);
        cVar2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
        cVar2.L$3 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpAssetsDataA);
        cVar2.L$4 = SpillingKt.nullOutSpilledVariable(result3);
        cVar2.label = 2;
        objQ = cVar3.q(aVar2, cVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object S(long j2, Continuation<? super Result<zt.b>> continuation) {
        return m3.e(j2, new d(null), continuation);
    }

    private final void U() {
        String str;
        oy.b bVar = this.navigationHelper;
        String str2 = this.guestId;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str2 = null;
        }
        String str3 = this.deviceVid;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str3 = null;
        }
        MAAssetType mAAssetType = this.asset;
        boolean z = this.launchedFromManageMedia;
        String str4 = this.productId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        } else {
            str = str4;
        }
        bVar.a(new oy.b.a.Confirmation(str2, str3, false, false, mAAssetType, z, str, this.isPrimary, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V() {
        kr.a aVarK;
        String str;
        String str2;
        py.b bVar = this.analyticsHelper;
        String str3 = this.productId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str3 = null;
        }
        bVar.f(str3, this.isPrimary, py.a.DEVICE_NOT_FOUND);
        ur.a aVar = this.content;
        if (aVar == null || (aVarK = aVar.k()) == null) {
            emitGeneralError();
            return;
        }
        r0<b> r0Var = this._uiStateLiveData;
        b.BluetoothScanningTimedOut bluetoothScanningTimedOut = new b.BluetoothScanningTimedOut(aVarK.d(), aVarK.a(), aVarK.b(), aVarK.c(), new f(this), new g(this));
        fv.f fVar = this.pairingReporter;
        String str4 = this.deviceVid;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        } else {
            str = str4;
        }
        String str5 = this.guestId;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str2 = null;
        } else {
            str2 = str5;
        }
        fv.f.e(fVar, str, str2, "BluetoothScanningTimedOut", false, 8, (Object) null);
        r0Var.setValue(bluetoothScanningTimedOut);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(String message, final py.a analyticsReason) {
        kr.a aVarI;
        String str;
        String str2;
        py.b bVar = this.analyticsHelper;
        String str3 = this.productId;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str3 = null;
        }
        bVar.f(str3, this.isPrimary, analyticsReason);
        ur.a aVar = this.content;
        if (aVar == null || (aVarI = aVar.i()) == null) {
            return;
        }
        r0<b> r0Var = this._uiStateLiveData;
        b.PairingUnsuccessful pairingUnsuccessful = new b.PairingUnsuccessful(aVarI.d(), aVarI.a(), aVarI.b(), aVarI.c(), new h(this), new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.l
            public final Object invoke() {
                return m.X(analyticsReason, this);
            }
        });
        fv.f fVar = this.pairingReporter;
        String str4 = this.deviceVid;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str = null;
        } else {
            str = str4;
        }
        String str5 = this.guestId;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str2 = null;
        } else {
            str2 = str5;
        }
        fv.f.e(fVar, str, str2, message, false, 8, (Object) null);
        r0Var.setValue(pairingUnsuccessful);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(py.a aVar, m mVar) {
        if (aVar == py.a.PERMISSION_NOT_GRANTED) {
            mVar._uiStateLiveData.setValue(b.h.INSTANCE);
        } else {
            mVar.d0();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x0158  */
    /* JADX WARN: Code duplicated, block: B:38:0x018c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0196  */
    /* JADX WARN: Code duplicated, block: B:42:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:47:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:52:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:53:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:56:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:59:0x021f  */
    /* JADX WARN: Code duplicated, block: B:62:0x022b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0233  */
    /* JADX WARN: Code duplicated, block: B:68:0x023e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0254  */
    /* JADX WARN: Code duplicated, block: B:76:0x0264  */
    /* JADX WARN: Code duplicated, block: B:79:0x026f  */
    /* JADX WARN: Code duplicated, block: B:82:0x027f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0285  */
    /* JADX WARN: Code duplicated, block: B:86:0x0289  */
    /* JADX WARN: Code duplicated, block: B:87:0x0295  */
    /* JADX WARN: Code duplicated, block: B:89:0x0299  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x02a8  */
    public final Object Z(zt.b bVar, long j2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        i iVar;
        int i2;
        long j3;
        Object obj;
        zt.b bVar2;
        Object objAwait;
        w0 w0Var;
        zt.b bVar3;
        ju.a aVar;
        long j4;
        w0 w0Var2;
        yt.a aVar2;
        w0 w0Var3;
        ju.a<qt.g> aVar3;
        String str;
        ju.a aVar4;
        ju.a<qt.g> aVar5;
        zt.b bVar4;
        Result.Failure failure;
        Map map;
        Result<com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g> resultB;
        String str2;
        Result.Failure failure2;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails;
        Object objR;
        HawkeyeMagicBandPlusDetails hawkeyeMagicBandPlusDetails2;
        ur.a aVar6;
        String str3;
        ur.a aVar7;
        String str4;
        String str5;
        String str6;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i3 = iVar.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iVar.label = i3 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        i iVar2 = iVar;
        Object objAwait2 = iVar2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = iVar2.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objAwait2);
            bVar.c().d();
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.hawkeyeHeadless;
            p0 p0VarA = s1.a(this);
            iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
            iVar2.J$0 = j2;
            iVar2.label = 1;
            i2 = 2;
            Object objI = com.disney.wdpro.hawkeye.headless.api.c.i(cVar, p0VarA, bVar, j2, (zt.a) null, iVar2, 8, (Object) null);
            if (objI != coroutine_suspended) {
                j3 = j2;
                obj = objI;
                bVar2 = bVar;
            }
            return coroutine_suspended;
        }
        if (i4 == 1) {
            j3 = iVar2.J$0;
            bVar2 = (zt.b) iVar2.L$0;
            ResultKt.throwOnFailure(objAwait2);
            i2 = 2;
            obj = objAwait2;
        } else {
            if (i4 == 2) {
                j4 = iVar2.J$0;
                w0 w0Var4 = (w0) iVar2.L$4;
                w0 w0Var5 = (w0) iVar2.L$3;
                yt.a aVar8 = (yt.a) iVar2.L$2;
                ju.a aVar9 = (ju.a) iVar2.L$1;
                zt.b bVar5 = (zt.b) iVar2.L$0;
                ResultKt.throwOnFailure(objAwait2);
                objAwait = objAwait2;
                bVar3 = bVar5;
                w0Var = w0Var5;
                w0Var2 = w0Var4;
                aVar = aVar9;
                aVar2 = aVar8;
                w0Var3 = w0Var;
                aVar3 = (ju.a) objAwait;
                c0(aVar3);
                py.b bVar6 = this.analyticsHelper;
                str = this.productId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productId");
                    str = null;
                }
                bVar6.e(str, this.isPrimary);
                iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar3);
                iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                iVar2.L$2 = aVar2;
                iVar2.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                iVar2.L$5 = aVar3;
                iVar2.J$0 = j4;
                iVar2.label = 3;
                objAwait2 = w0Var3.await(iVar2);
                if (objAwait2 != coroutine_suspended) {
                    aVar4 = aVar;
                    aVar5 = aVar3;
                    bVar4 = bVar3;
                    failure = (Result) objAwait2;
                    if (failure instanceof Result.Failure) {
                        this.crashHelper.recordHandledException(new Exception(failure.getException()));
                    }
                    map = (Map) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure);
                    if (map != null) {
                        str2 = this.deviceVid;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                            str2 = null;
                        }
                        failure2 = (Result) map.get(str2);
                        if (failure2 != null) {
                            if (failure2 instanceof Result.Failure) {
                                this.crashHelper.recordHandledException(new Exception(failure2.getException()));
                            }
                            hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure2);
                            if (hawkeyeMagicBandPlusDetails != null) {
                                Result<qt.g> resultA = ct.a.a(aVar5);
                                iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar4);
                                iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                                iVar2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
                                iVar2.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                iVar2.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                                iVar2.L$6 = hawkeyeMagicBandPlusDetails;
                                iVar2.J$0 = j4;
                                iVar2.I$0 = 0;
                                iVar2.label = 4;
                                objR = R(resultA, hawkeyeMagicBandPlusDetails, aVar2, iVar2);
                                if (objR != coroutine_suspended) {
                                    hawkeyeMagicBandPlusDetails2 = hawkeyeMagicBandPlusDetails;
                                    objAwait2 = objR;
                                }
                            }
                            r0<b> r0Var = this._uiStateLiveData;
                            aVar6 = this.pairingContent;
                            if (aVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                                aVar6 = null;
                            }
                            TextWithAccessibility textWithAccessibilityO = aVar6.o();
                            com.disney.wdpro.hawkeye.ui.link.pairing.i iVar3 = this.screenFactory;
                            str3 = this.displayDeviceVid;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                                str3 = null;
                            }
                            com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                            aVar7 = this.pairingContent;
                            if (aVar7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                                aVar7 = null;
                            }
                            r0Var.setValue(new b.PairingCompleted(textWithAccessibilityO, iVar3.a(pairingComplete, aVar7)));
                            if (resultB == null) {
                                U();
                                return Unit.INSTANCE;
                            }
                            if (resultB instanceof Result.Success) {
                                e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                            } else {
                                if (!(resultB instanceof Result.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                                U();
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    resultB = null;
                    r0<b> r0Var2 = this._uiStateLiveData;
                    aVar6 = this.pairingContent;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                        aVar6 = null;
                    }
                    TextWithAccessibility textWithAccessibilityO2 = aVar6.o();
                    com.disney.wdpro.hawkeye.ui.link.pairing.i iVar4 = this.screenFactory;
                    str3 = this.displayDeviceVid;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                        str3 = null;
                    }
                    com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete2 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                    aVar7 = this.pairingContent;
                    if (aVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                        aVar7 = null;
                    }
                    r0Var2.setValue(new b.PairingCompleted(textWithAccessibilityO2, iVar4.a(pairingComplete2, aVar7)));
                    if (resultB == null) {
                        U();
                        return Unit.INSTANCE;
                    }
                    if (resultB instanceof Result.Success) {
                        e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                    } else {
                        if (!(resultB instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                        U();
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            if (i4 == 3) {
                j4 = iVar2.J$0;
                aVar5 = (ju.a) iVar2.L$5;
                w0Var2 = (w0) iVar2.L$4;
                w0Var3 = (w0) iVar2.L$3;
                aVar2 = (yt.a) iVar2.L$2;
                aVar4 = (ju.a) iVar2.L$1;
                bVar4 = (zt.b) iVar2.L$0;
                ResultKt.throwOnFailure(objAwait2);
                failure = (Result) objAwait2;
                if (failure instanceof Result.Failure) {
                    this.crashHelper.recordHandledException(new Exception(failure.getException()));
                }
                map = (Map) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure);
                if (map != null) {
                    str2 = this.deviceVid;
                    if (str2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                        str2 = null;
                    }
                    failure2 = (Result) map.get(str2);
                    if (failure2 != null) {
                        if (failure2 instanceof Result.Failure) {
                            this.crashHelper.recordHandledException(new Exception(failure2.getException()));
                        }
                        hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure2);
                        if (hawkeyeMagicBandPlusDetails != null) {
                            Result<qt.g> resultA2 = ct.a.a(aVar5);
                            iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar4);
                            iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                            iVar2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
                            iVar2.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                            iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                            iVar2.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                            iVar2.L$6 = hawkeyeMagicBandPlusDetails;
                            iVar2.J$0 = j4;
                            iVar2.I$0 = 0;
                            iVar2.label = 4;
                            objR = R(resultA2, hawkeyeMagicBandPlusDetails, aVar2, iVar2);
                            if (objR != coroutine_suspended) {
                                hawkeyeMagicBandPlusDetails2 = hawkeyeMagicBandPlusDetails;
                                objAwait2 = objR;
                            }
                            return coroutine_suspended;
                        }
                        r0<b> r0Var3 = this._uiStateLiveData;
                        aVar6 = this.pairingContent;
                        if (aVar6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                            aVar6 = null;
                        }
                        TextWithAccessibility textWithAccessibilityO3 = aVar6.o();
                        com.disney.wdpro.hawkeye.ui.link.pairing.i iVar5 = this.screenFactory;
                        str3 = this.displayDeviceVid;
                        if (str3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                            str3 = null;
                        }
                        com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete3 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                        aVar7 = this.pairingContent;
                        if (aVar7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                            aVar7 = null;
                        }
                        r0Var3.setValue(new b.PairingCompleted(textWithAccessibilityO3, iVar5.a(pairingComplete3, aVar7)));
                        if (resultB == null) {
                            U();
                            return Unit.INSTANCE;
                        }
                        if (resultB instanceof Result.Success) {
                            e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                        } else {
                            if (!(resultB instanceof Result.Failure)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                            U();
                        }
                        return Unit.INSTANCE;
                    }
                }
                resultB = null;
                r0<b> r0Var4 = this._uiStateLiveData;
                aVar6 = this.pairingContent;
                if (aVar6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                    aVar6 = null;
                }
                TextWithAccessibility textWithAccessibilityO4 = aVar6.o();
                com.disney.wdpro.hawkeye.ui.link.pairing.i iVar6 = this.screenFactory;
                str3 = this.displayDeviceVid;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                    str3 = null;
                }
                com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete4 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                aVar7 = this.pairingContent;
                if (aVar7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                    aVar7 = null;
                }
                r0Var4.setValue(new b.PairingCompleted(textWithAccessibilityO4, iVar6.a(pairingComplete4, aVar7)));
                if (resultB == null) {
                    U();
                    return Unit.INSTANCE;
                }
                if (resultB instanceof Result.Success) {
                    e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                } else {
                    if (!(resultB instanceof Result.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                    U();
                }
                return Unit.INSTANCE;
            }
            if (i4 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hawkeyeMagicBandPlusDetails2 = (HawkeyeMagicBandPlusDetails) iVar2.L$6;
            ResultKt.throwOnFailure(objAwait2);
        }
        Result<qt.g> result = (Result) objAwait2;
        com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a aVar10 = this.checkForSoftwareUpdates;
        str4 = this.deviceVid;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str4 = null;
        }
        str5 = this.displayDeviceVid;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
            str5 = null;
        }
        HawkeyeVid hawkeyeVid = new HawkeyeVid(str4, str5);
        str6 = this.guestId;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str6 = null;
        }
        resultB = aVar10.b(hawkeyeVid, str6, hawkeyeMagicBandPlusDetails2, result);
        r0<b> r0Var5 = this._uiStateLiveData;
        aVar6 = this.pairingContent;
        if (aVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
            aVar6 = null;
        }
        TextWithAccessibility textWithAccessibilityO5 = aVar6.o();
        com.disney.wdpro.hawkeye.ui.link.pairing.i iVar7 = this.screenFactory;
        str3 = this.displayDeviceVid;
        if (str3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
            str3 = null;
        }
        com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete5 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
        aVar7 = this.pairingContent;
        if (aVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
            aVar7 = null;
        }
        r0Var5.setValue(new b.PairingCompleted(textWithAccessibilityO5, iVar7.a(pairingComplete5, aVar7)));
        if (resultB == null) {
            U();
            return Unit.INSTANCE;
        }
        if (resultB instanceof Result.Success) {
            e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
        } else {
            if (!(resultB instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
            U();
        }
        return Unit.INSTANCE;
        ju.a aVar11 = (ju.a) obj;
        if (aVar11 instanceof ju.a.b) {
            yt.a aVar12 = (yt.a) ((ju.a.b) aVar11).a();
            w0 w0VarB = kotlinx.coroutines.i.b(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(r6), 3, (Object) null);
            w0 w0VarB2 = kotlinx.coroutines.i.b(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(aVar12, 0), 3, (Object) null);
            iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar2);
            iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar11);
            iVar2.L$2 = aVar12;
            iVar2.L$3 = w0VarB;
            iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            iVar2.J$0 = j3;
            iVar2.label = i2;
            objAwait = w0VarB2.await(iVar2);
            if (objAwait != coroutine_suspended) {
                w0Var = w0VarB;
                bVar3 = bVar2;
                aVar = aVar11;
                j4 = j3;
                w0Var2 = w0VarB2;
                aVar2 = aVar12;
                w0Var3 = w0Var;
                aVar3 = (ju.a) objAwait;
                c0(aVar3);
                py.b bVar7 = this.analyticsHelper;
                str = this.productId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("productId");
                    str = null;
                }
                bVar7.e(str, this.isPrimary);
                iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar3);
                iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                iVar2.L$2 = aVar2;
                iVar2.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                iVar2.L$5 = aVar3;
                iVar2.J$0 = j4;
                iVar2.label = 3;
                objAwait2 = w0Var3.await(iVar2);
                if (objAwait2 != coroutine_suspended) {
                    aVar4 = aVar;
                    aVar5 = aVar3;
                    bVar4 = bVar3;
                    failure = (Result) objAwait2;
                    if (failure instanceof Result.Failure) {
                        this.crashHelper.recordHandledException(new Exception(failure.getException()));
                    }
                    map = (Map) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure);
                    if (map != null) {
                        str2 = this.deviceVid;
                        if (str2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                            str2 = null;
                        }
                        failure2 = (Result) map.get(str2);
                        if (failure2 != null) {
                            if (failure2 instanceof Result.Failure) {
                                this.crashHelper.recordHandledException(new Exception(failure2.getException()));
                            }
                            hawkeyeMagicBandPlusDetails = (HawkeyeMagicBandPlusDetails) com.disney.wdpro.ma.support.core.result.ResultKt.getData(failure2);
                            if (hawkeyeMagicBandPlusDetails != null) {
                                Result<qt.g> resultA3 = ct.a.a(aVar5);
                                iVar2.L$0 = SpillingKt.nullOutSpilledVariable(bVar4);
                                iVar2.L$1 = SpillingKt.nullOutSpilledVariable(aVar4);
                                iVar2.L$2 = SpillingKt.nullOutSpilledVariable(aVar2);
                                iVar2.L$3 = SpillingKt.nullOutSpilledVariable(w0Var3);
                                iVar2.L$4 = SpillingKt.nullOutSpilledVariable(w0Var2);
                                iVar2.L$5 = SpillingKt.nullOutSpilledVariable(aVar5);
                                iVar2.L$6 = hawkeyeMagicBandPlusDetails;
                                iVar2.J$0 = j4;
                                iVar2.I$0 = 0;
                                iVar2.label = 4;
                                objR = R(resultA3, hawkeyeMagicBandPlusDetails, aVar2, iVar2);
                                if (objR != coroutine_suspended) {
                                    hawkeyeMagicBandPlusDetails2 = hawkeyeMagicBandPlusDetails;
                                    objAwait2 = objR;
                                    Result<qt.g> result2 = (Result) objAwait2;
                                    com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.a aVar13 = this.checkForSoftwareUpdates;
                                    str4 = this.deviceVid;
                                    if (str4 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                                        str4 = null;
                                    }
                                    str5 = this.displayDeviceVid;
                                    if (str5 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                                        str5 = null;
                                    }
                                    HawkeyeVid hawkeyeVid2 = new HawkeyeVid(str4, str5);
                                    str6 = this.guestId;
                                    if (str6 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                                        str6 = null;
                                    }
                                    resultB = aVar13.b(hawkeyeVid2, str6, hawkeyeMagicBandPlusDetails2, result2);
                                }
                            }
                            r0<b> r0Var6 = this._uiStateLiveData;
                            aVar6 = this.pairingContent;
                            if (aVar6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                                aVar6 = null;
                            }
                            TextWithAccessibility textWithAccessibilityO6 = aVar6.o();
                            com.disney.wdpro.hawkeye.ui.link.pairing.i iVar8 = this.screenFactory;
                            str3 = this.displayDeviceVid;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                                str3 = null;
                            }
                            com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete6 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                            aVar7 = this.pairingContent;
                            if (aVar7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                                aVar7 = null;
                            }
                            r0Var6.setValue(new b.PairingCompleted(textWithAccessibilityO6, iVar8.a(pairingComplete6, aVar7)));
                            if (resultB == null) {
                                U();
                                return Unit.INSTANCE;
                            }
                            if (resultB instanceof Result.Success) {
                                e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                            } else {
                                if (!(resultB instanceof Result.Failure)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                                U();
                            }
                        }
                    }
                    resultB = null;
                    r0<b> r0Var7 = this._uiStateLiveData;
                    aVar6 = this.pairingContent;
                    if (aVar6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                        aVar6 = null;
                    }
                    TextWithAccessibility textWithAccessibilityO7 = aVar6.o();
                    com.disney.wdpro.hawkeye.ui.link.pairing.i iVar9 = this.screenFactory;
                    str3 = this.displayDeviceVid;
                    if (str3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
                        str3 = null;
                    }
                    com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete pairingComplete7 = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.PairingComplete(str3);
                    aVar7 = this.pairingContent;
                    if (aVar7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
                        aVar7 = null;
                    }
                    r0Var7.setValue(new b.PairingCompleted(textWithAccessibilityO7, iVar9.a(pairingComplete7, aVar7)));
                    if (resultB == null) {
                        U();
                        return Unit.INSTANCE;
                    }
                    if (resultB instanceof Result.Success) {
                        e0((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g) ((Result.Success) resultB).getData());
                    } else {
                        if (!(resultB instanceof Result.Failure)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.crashHelper.recordHandledException(((Result.Failure) resultB).getException());
                        U();
                    }
                }
            }
            return coroutine_suspended;
        }
        if (!(aVar11 instanceof ju.a.a)) {
            throw new NoWhenBranchMatchedException();
        }
        ju.a.a aVar14 = (ju.a.a) aVar11;
        aVar14.a();
        W(aVar14.a().getMessage(), py.a.DEVICE_NOT_FOUND);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b0() {
        this.pairingJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(null), 3, (Object) null);
    }

    private final void c0(ju.a<qt.g> deviceStatusResult) {
        if (deviceStatusResult instanceof ju.a.b) {
            qt.g gVar = (qt.g) ((ju.a.b) deviceStatusResult).a();
            fv.f fVar = this.pairingReporter;
            String str = this.deviceVid;
            String str2 = null;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                str = null;
            }
            String str3 = this.guestId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            } else {
                str2 = str3;
            }
            fVar.f(str, str2, gVar.c().a(), gVar.f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0() {
        py.b bVar = this.analyticsHelper;
        String str = this.productId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        }
        bVar.b(str, this.isPrimary);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0094m(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void e0(com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g softwareUpdateStatusResult) throws NoWhenBranchMatchedException {
        oy.b.a softwareUpdate;
        String str;
        String str2;
        String str3;
        if (Intrinsics.areEqual(softwareUpdateStatusResult, com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g.a.INSTANCE)) {
            String str4 = this.guestId;
            if (str4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
                str = null;
            } else {
                str = str4;
            }
            String str5 = this.deviceVid;
            if (str5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
                str2 = null;
            } else {
                str2 = str5;
            }
            MAAssetType mAAssetType = this.asset;
            boolean z = this.launchedFromManageMedia;
            String str6 = this.productId;
            if (str6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("productId");
                str3 = null;
            } else {
                str3 = str6;
            }
            softwareUpdate = new oy.b.a.Confirmation(str, str2, false, false, mAAssetType, z, str3, this.isPrimary, true);
        } else {
            if (!(softwareUpdateStatusResult instanceof com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g.SoftwareUpdateNeeded)) {
                throw new NoWhenBranchMatchedException();
            }
            softwareUpdate = new oy.b.a.SoftwareUpdate(((com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.use_case.g.SoftwareUpdateNeeded) softwareUpdateStatusResult).getUpdateScreenParams());
        }
        this.navigationHelper.a(softwareUpdate);
    }

    private final void emitGeneralError() {
        this._uiStateLiveData.setValue(new b.ContentError(new MABannerConfig(this.generalErrorMessage, (String) null, (MABannerConfig.CtaConfig) null, (Throwable) null, 14, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0() {
        r0<b> r0Var = this._uiStateLiveData;
        ur.a aVar = this.pairingContent;
        ur.a aVar2 = null;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
            aVar = null;
        }
        TextWithAccessibility textWithAccessibilityO = aVar.o();
        com.disney.wdpro.hawkeye.ui.link.pairing.i iVar = this.screenFactory;
        String str = this.displayDeviceVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("displayDeviceVid");
            str = null;
        }
        com.disney.wdpro.hawkeye.ui.link.pairing.i.a.ScanningForBand scanningForBand = new com.disney.wdpro.hawkeye.ui.link.pairing.i.a.ScanningForBand(str, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.link.pairing.k
            public final Object invoke() {
                return m.g0(this.a);
            }
        });
        ur.a aVar3 = this.pairingContent;
        if (aVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pairingContent");
        } else {
            aVar2 = aVar3;
        }
        r0Var.setValue(new b.ReadyToPair(textWithAccessibilityO, iVar.a(scanningForBand, aVar2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(m mVar) {
        mVar.h0();
        return Unit.INSTANCE;
    }

    private final void h0() {
        String str;
        String str2;
        String str3;
        f2 f2Var;
        this.analyticsHelper.d();
        f2 f2Var2 = this.pairingJob;
        if (f2Var2 != null && f2Var2.isActive() && (f2Var = this.pairingJob) != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        oy.b bVar = this.navigationHelper;
        String str4 = this.guestId;
        if (str4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str = null;
        } else {
            str = str4;
        }
        String str5 = this.deviceVid;
        if (str5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str2 = null;
        } else {
            str2 = str5;
        }
        MAAssetType mAAssetType = this.asset;
        boolean z = this.launchedFromManageMedia;
        String str6 = this.productId;
        if (str6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str3 = null;
        } else {
            str3 = str6;
        }
        bVar.a(new oy.b.a.Confirmation(str, str2, false, true, mAAssetType, z, str3, this.isPrimary, false));
        fv.f fVar = this.pairingReporter;
        String str7 = this.deviceVid;
        if (str7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceVid");
            str7 = null;
        }
        String str8 = this.guestId;
        if (str8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(uy.c.GUEST_ID);
            str8 = null;
        }
        fVar.d(str7, str8, (String) null, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0() {
        py.b bVar = this.analyticsHelper;
        String str = this.productId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("productId");
            str = null;
        }
        bVar.a(str, this.isPrimary);
        h0();
    }

    public final void T(@NotNull String guestId, @NotNull String deviceVid, @NotNull String displayDeviceVid, @Nullable MAAssetType asset, @NotNull String productId, @NotNull String mediaType, boolean launchedFromManageMedia, boolean isPrimary) {
        m mVar;
        Intrinsics.checkNotNullParameter(guestId, uy.c.GUEST_ID);
        Intrinsics.checkNotNullParameter(deviceVid, "deviceVid");
        Intrinsics.checkNotNullParameter(displayDeviceVid, "displayDeviceVid");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(mediaType, uy.c.MEDIA_TYPE);
        this.deviceVid = deviceVid;
        this.displayDeviceVid = displayDeviceVid;
        this.guestId = guestId;
        this.asset = asset;
        this.productId = productId;
        this.mediaType = mediaType;
        this.launchedFromManageMedia = launchedFromManageMedia;
        this.isPrimary = isPrimary;
        ur.a aVar = this.content;
        if (aVar != null) {
            this.pairingContent = aVar;
            mVar = this;
            if (kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, mVar.new e(productId, isPrimary, guestId, null), 3, (Object) null) != null) {
                return;
            }
        } else {
            mVar = this;
        }
        mVar.emitGeneralError();
        Unit unit = Unit.INSTANCE;
    }

    public final void Y(@NotNull Result<Unit> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Result.Success) {
            d0();
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            W("FTUE Modal closed without permissions", py.a.PERMISSION_NOT_GRANTED);
        }
    }

    @NotNull
    public final m0<b> getUiStateLiveData() {
        return this._uiStateLiveData;
    }

    public final void onBackPressed() {
        f2 f2Var;
        this.analyticsHelper.c();
        f2 f2Var2 = this.pairingJob;
        if (f2Var2 == null || !f2Var2.isActive() || (f2Var = this.pairingJob) == null) {
            return;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
    }
}
