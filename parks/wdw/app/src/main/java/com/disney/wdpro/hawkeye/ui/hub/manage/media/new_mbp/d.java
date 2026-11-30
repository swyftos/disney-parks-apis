package com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp;

import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import bx.HawkeyeMagicBandPlusDetailsViewUiConfiguration;
import bx.HawkeyeMbpInfoWithDetails;
import bx.HawkeyeMbpSelectionDetailsData;
import com.coroutines.MMEConstants;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import com.disney.wdpro.hawkeye.domain.HawkeyeHubGuest;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.guest_products.model.HawkeyeMagicBandPlusDetails;
import com.disney.wdpro.hawkeye.ui.hub.manage.change_theme.ChangeThemeResult;
import com.disney.wdpro.hawkeye.ui.link.HawkeyePairingFlowActivity;
import com.disney.wdpro.ma.support.assets.MAAssetType;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¾\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 ±\u00012\u00020\u0001:\u0004²\u0001³\u0001Bu\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J1\u0010/\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010-\u001a\u00020,2\b\b\u0002\u0010.\u001a\u00020,H\u0002¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b1\u00102J \u00105\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u00104\u001a\u000203H\u0082@¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b7\u00108J'\u00109\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000203H\u0002¢\u0006\u0004\b;\u0010<J'\u0010@\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020\u00132\u0006\u0010=\u001a\u00020(2\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u001dH\u0002¢\u0006\u0004\bB\u0010\u001fJ\u0017\u0010E\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bG\u0010FJ\u0017\u0010H\u001a\u00020\u001d2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bH\u0010FJ\u0017\u0010K\u001a\u00020\u001d2\u0006\u0010J\u001a\u00020IH\u0002¢\u0006\u0004\bK\u0010LJ3\u0010P\u001a\u00020I2\b\b\u0002\u00104\u001a\u0002032\u0006\u0010M\u001a\u00020C2\u0010\b\u0002\u0010O\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010NH\u0002¢\u0006\u0004\bP\u0010QJ\u0010\u0010R\u001a\u00020\u001dH\u0082@¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u001dH\u0002¢\u0006\u0004\bV\u0010\u001fJ\u001f\u0010Y\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020 2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u001d2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u001dH\u0002¢\u0006\u0004\b]\u0010\u001fJ\u0017\u0010`\u001a\u00020\u001d2\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\b`\u0010aJ%\u0010f\u001a\u00020\u001d2\u0016\u0010e\u001a\u0012\u0012\u0004\u0012\u00020c0bj\b\u0012\u0004\u0012\u00020c`d¢\u0006\u0004\bf\u0010gJ\u0015\u0010i\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020h¢\u0006\u0004\bi\u0010jJ\u0015\u0010l\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020k¢\u0006\u0004\bl\u0010mJ\u0015\u0010p\u001a\u00020\u001d2\u0006\u0010o\u001a\u00020n¢\u0006\u0004\bp\u0010qR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010sR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010tR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010uR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010vR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010wR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010xR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010yR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010zR\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010{R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020\"0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u001e\u0010\u0081\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001f\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020C0\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0082\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001b\u0010\u0087\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0088\u0001R\u001b\u0010\u008a\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0019\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0091\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0093\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u0098\u0001\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009b\u0001\u001a\u00030\u009a\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010\u009d\u0001\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u001a\u0010 \u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0019\u0010¢\u0001\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R#\u0010¥\u0001\u001a\t\u0012\u0005\u0012\u00030¤\u00010\u007f8\u0006¢\u0006\u0010\n\u0006\b¥\u0001\u0010\u0082\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¨\u0001\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¨\u0001\u0010;R\u001b\u0010¬\u0001\u001a\t\u0012\u0004\u0012\u00020\"0©\u00018F¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\n\u0012\u0005\u0012\u00030\u0080\u00010\u00ad\u00018F¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001¨\u0006´\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "singleJobManager", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "getMbpDetailsUseCase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/b;", "connectionUsecase", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/f;", "detailsUiMapper", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVidUseCase", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/ui/common/d;", "throttledExecutor", "Lhr/b;", "Lzr/b;", "viewContentRepository", "Llr/a;", "magicbandPlusConfigurationRepository", "Lfv/d;", "manageReporter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/c;", "detailsResultMapper", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/b;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/f;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/ui/common/d;Lhr/b;Lhr/b;Lfv/d;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/c;)V", "", "b0", "()V", "", "vid", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;", "uiState", "j0", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/y0;)V", "Lvs/a;", "action", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "p0", "(Lvs/a;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "content", "", "isBandPaired", "forceUpdate", "l0", "(Lzr/b;Ljava/lang/String;ZZ)V", "t0", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbx/d$a;", "connectionStatus", "g0", "(Ljava/lang/String;Lbx/d$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h0", "(Ljava/lang/String;Lbx/d$a;)V", "w0", "(Lzr/b;Ljava/lang/String;Z)V", "Z", "()Lbx/d$a;", "loadingTextWithAccessibility", "Lbx/c;", "detailsUiModel", "i0", "(Lzr/b;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lbx/c;)V", "Y", "Lbx/e;", "mbpDevice", "c0", "(Lbx/e;)V", "f0", "F0", "Lbx/d;", "bandConfiguration", "d0", "(Lbx/d;)V", "magicBandModel", "Lkotlin/Function0;", "bannerActionListener", "r0", "(Lbx/d$a;Lbx/e;Lkotlin/jvm/functions/Function0;)Lbx/d;", "E0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "B0", "(Lvs/a;)V", "A0", "Lps/c;", "newStatus", "C0", "(Ljava/lang/String;Lps/c;)V", "e0", "(Lps/c;)V", "D0", "Lbx/f;", "mbpSelectionData", "k0", "(Lbx/f;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyePairingFlowActivity$PairingFlowResult;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "result", "z0", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;", "v0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/change_theme/ChangeThemeResult;)V", "Lmw/b;", "y0", "(Lmw/b;)V", "Ldx/d;", MMEConstants.CUSTOM_INFO_LOG, "u0", "(Ldx/d;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/f;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/ui/common/d;", "Lfv/d;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/mapper/c;", "Landroidx/lifecycle/r0;", "_detailsViewStateLiveData", "Landroidx/lifecycle/r0;", "Lpo0/c0;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "_bannerErrorEvents", "Lpo0/c0;", "mbpConnectionRequestsFlow", "", "mbpConnectionTimeoutInMillis", "J", "_isReportAsLostEnabled", "Ljava/lang/Boolean;", "_isDeactivateEnabled", "_isActivateEnabled", "_isFoundEnabled", "Lyt/a;", "magicBandPlusHub", "Lyt/a;", "viewContent", "Lzr/b;", "Lkotlinx/coroutines/f2;", "connectionJob", "Lkotlinx/coroutines/f2;", "detailsRefetchJob", "Lwo0/a;", "hubMutex", "Lwo0/a;", "mbpFullData", "Lbx/e;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", ParkReservationModuleDTO.GUEST_KEY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeHubGuest;", "requestVid", "Ljava/lang/String;", "Lbx/f$a;", "analyticsPassThrough", "Lbx/f$a;", "mbpConnectionStatus", "Lbx/d$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d$c;", "mbpRefreshEvent", "q0", "()Lpo0/c0;", "reconnectionTried", "Landroidx/lifecycle/m0;", "o0", "()Landroidx/lifecycle/m0;", "detailsViewStateLiveData", "Lpo0/h0;", "n0", "()Lpo0/h0;", "bannerErrorEvents", "Companion", "c", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel\n+ 2 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,661:1\n62#2,2:662\n71#2,2:664\n116#3,11:666\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel\n*L\n142#1:662,2\n151#1:664,2\n271#1:666,11\n*E\n"})
public final class d extends r1 {
    private static final long CONNECTION_TIMEOUT_NOT_INITIALIZED = 0;

    @NotNull
    private static final String INITIALIZATION_DETAILS_JOB_TAG = "magicbandplus_details_initialization_tag";
    private static final long MBP_DETAILS_DEBOUNCE = 500;

    @NotNull
    private final po0.c0<MABannerConfig> _bannerErrorEvents;

    @NotNull
    private final androidx.lifecycle.r0<y0> _detailsViewStateLiveData;

    @Nullable
    private Boolean _isActivateEnabled;

    @Nullable
    private Boolean _isDeactivateEnabled;

    @Nullable
    private Boolean _isFoundEnabled;

    @Nullable
    private Boolean _isReportAsLostEnabled;
    private HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough analyticsPassThrough;

    @Nullable
    private f2 connectionJob;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b connectionUsecase;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @Nullable
    private f2 detailsRefetchJob;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c detailsResultMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f detailsUiMapper;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVidUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d getMbpDetailsUseCase;
    private HawkeyeHubGuest guest;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @NotNull
    private final wo0.a hubMutex;

    @Nullable
    private yt.a magicBandPlusHub;

    @NotNull
    private final fv.d manageReporter;

    @NotNull
    private po0.c0<HawkeyeMbpInfoWithDetails> mbpConnectionRequestsFlow;

    @NotNull
    private HawkeyeMagicBandPlusDetailsViewUiConfiguration.a mbpConnectionStatus;
    private long mbpConnectionTimeoutInMillis;
    private HawkeyeMbpInfoWithDetails mbpFullData;

    @NotNull
    private final po0.c0<HawkeyeMbpRefreshEvent> mbpRefreshEvent;
    private boolean reconnectionTried;
    private String requestVid;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.b singleJobManager;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.common.d throttledExecutor;

    @Nullable
    private final zr.b viewContent;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbx/e;", "it", "", "<anonymous>", "(Lbx/e;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$3", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0}, l = {156}, m = "invokeSuspend", n = {"it"}, s = {"L$0"}, v = 1)
    static final class a extends SuspendLambda implements Function2<HawkeyeMbpInfoWithDetails, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
            dVar.c0(hawkeyeMbpInfoWithDetails);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit f(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails) {
            dVar.F0(hawkeyeMbpInfoWithDetails);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = d.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final Object invoke(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Continuation<? super Unit> continuation) {
            return create(hawkeyeMbpInfoWithDetails, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            final HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = (HawkeyeMbpInfoWithDetails) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.ui.common.d dVar = d.this.throttledExecutor;
                kotlinx.coroutines.p0 p0VarA = s1.a(d.this);
                final d dVar2 = d.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.b
                    public final Object invoke() {
                        return d.a.e(dVar2, hawkeyeMbpInfoWithDetails);
                    }
                };
                final d dVar3 = d.this;
                Function0 function1 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.c
                    public final Object invoke() {
                        return d.a.f(dVar3, hawkeyeMbpInfoWithDetails);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpInfoWithDetails);
                this.label = 1;
                if (dVar.c(p0VarA, function0, function1, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d$c, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/d$c;", "", "", "vid", "Lzt/b;", "physicalDevice", "<init>", "(Ljava/lang/String;Lzt/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lzt/b;", "a", "()Lzt/b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpRefreshEvent {
        public static final int $stable = 8;

        @NotNull
        private final zt.b physicalDevice;

        @NotNull
        private final String vid;

        public HawkeyeMbpRefreshEvent(@NotNull String str, @NotNull zt.b bVar) {
            Intrinsics.checkNotNullParameter(str, "vid");
            Intrinsics.checkNotNullParameter(bVar, "physicalDevice");
            this.vid = str;
            this.physicalDevice = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final zt.b getPhysicalDevice() {
            return this.physicalDevice;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpRefreshEvent)) {
                return false;
            }
            HawkeyeMbpRefreshEvent hawkeyeMbpRefreshEvent = (HawkeyeMbpRefreshEvent) other;
            return Intrinsics.areEqual(this.vid, hawkeyeMbpRefreshEvent.vid) && Intrinsics.areEqual(this.physicalDevice, hawkeyeMbpRefreshEvent.physicalDevice);
        }

        public int hashCode() {
            return (this.vid.hashCode() * 31) + this.physicalDevice.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpRefreshEvent(vid=" + this.vid + ", physicalDevice=" + this.physicalDevice + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {384, 667, 678}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "connectionStatus", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "connectionStatus", "$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,661:1\n116#2,11:662\n116#2,11:673\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1\n*L\n398#1:662,11\n404#1:673,11\n*E\n"})
    static final class C0061d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zt.b $device;
        final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.d$d$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/use_case/a;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$connectToMbpDevice$1$1$connectionStatus$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {385}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a>, Object> {
            final /* synthetic */ zt.b $device;
            final /* synthetic */ HawkeyeMbpInfoWithDetails $mbpDevice;
            int label;
            final /* synthetic */ d this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, zt.b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = dVar;
                this.$mbpDevice = hawkeyeMbpInfoWithDetails;
                this.$device = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$mbpDevice, this.$device, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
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
                com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b bVar = this.this$0.connectionUsecase;
                String strG = this.$mbpDevice.getBaseInfo().g();
                zt.b bVar2 = this.$device;
                yt.a aVar = this.this$0.magicBandPlusHub;
                long j = this.this$0.mbpConnectionTimeoutInMillis;
                kotlinx.coroutines.p0 p0VarA = s1.a(this.this$0);
                HawkeyeHubGuest hawkeyeHubGuest = this.this$0.guest;
                if (hawkeyeHubGuest == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                    hawkeyeHubGuest = null;
                }
                String strB = hawkeyeHubGuest.d().b();
                this.label = 1;
                Object objE = bVar.e(strG, bVar2, aVar, j, p0VarA, strB, this);
                return objE == coroutine_suspended ? coroutine_suspended : objE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0061d(HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, zt.b bVar, Continuation<? super C0061d> continuation) {
            super(2, continuation);
            this.$mbpDevice = hawkeyeMbpInfoWithDetails;
            this.$device = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0061d c0061d = d.this.new C0061d(this.$mbpDevice, this.$device, continuation);
            c0061d.L$0 = obj;
            return c0061d;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:36:0x0101  */
        /* JADX WARN: Code duplicated, block: B:37:0x0108  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a aVar;
            wo0.a aVar2;
            d dVar;
            wo0.a aVar3;
            d dVar2;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.l0 l0VarB = g1.b();
                a aVar4 = new a(d.this, this.$mbpDevice, this.$device, null);
                this.L$0 = p0Var;
                this.label = 1;
                obj = kotlinx.coroutines.i.g(l0VarB, aVar4, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    dVar2 = (d) this.L$3;
                    aVar3 = (wo0.a) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    try {
                        dVar2.magicBandPlusHub = null;
                        Unit unit = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    } finally {
                        aVar3.E((Object) null);
                    }
                }
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) this.L$3;
                aVar2 = (wo0.a) this.L$2;
                aVar = (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a) this.L$1;
                ResultKt.throwOnFailure(obj);
                try {
                    dVar.magicBandPlusHub = ((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected) aVar).getHub();
                    Unit unit2 = Unit.INSTANCE;
                    aVar2.E((Object) null);
                    d.this.Y();
                    d dVar3 = d.this;
                    HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar5 = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                    hawkeyeMbpInfoWithDetails = dVar3.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails2 = null;
                    } else {
                        hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                    }
                    dVar3.d0(d.s0(dVar3, aVar5, hawkeyeMbpInfoWithDetails2, null, 4, null));
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            ResultKt.throwOnFailure(obj);
            aVar = (com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a) obj;
            if (aVar instanceof com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected) {
                if (kotlinx.coroutines.q0.i(p0Var)) {
                    d.this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                    d.this.mbpFullData = HawkeyeMbpInfoWithDetails.b(this.$mbpDevice, null, null, null, ((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected) aVar).getDeviceStatus(), 7, null);
                    wo0.a aVar6 = d.this.hubMutex;
                    d dVar4 = d.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = aVar;
                    this.L$2 = aVar6;
                    this.L$3 = dVar4;
                    this.I$0 = 0;
                    this.label = 3;
                    if (aVar6.q((Object) null, this) != coroutine_suspended) {
                        aVar2 = aVar6;
                        dVar = dVar4;
                        dVar.magicBandPlusHub = ((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.Connected) aVar).getHub();
                        Unit unit3 = Unit.INSTANCE;
                        aVar2.E((Object) null);
                        d.this.Y();
                        d dVar5 = d.this;
                        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar7 = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
                        hawkeyeMbpInfoWithDetails = dVar5.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails2 = null;
                        } else {
                            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                        }
                        dVar5.d0(d.s0(dVar5, aVar7, hawkeyeMbpInfoWithDetails2, null, 4, null));
                    }
                } else {
                    wo0.a aVar8 = d.this.hubMutex;
                    d dVar6 = d.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                    this.L$2 = aVar8;
                    this.L$3 = dVar6;
                    this.I$0 = 0;
                    this.label = 2;
                    if (aVar8.q((Object) null, this) != coroutine_suspended) {
                        aVar3 = aVar8;
                        dVar2 = dVar6;
                        dVar2.magicBandPlusHub = null;
                        Unit unit4 = Unit.INSTANCE;
                        return Unit.INSTANCE;
                    }
                }
                return coroutine_suspended;
            }
            if (!(aVar instanceof com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.NotConnected)) {
                throw new NoWhenBranchMatchedException();
            }
            d.this.crashHelper.recordHandledException(((com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.a.NotConnected) aVar).getException());
            d.this.F0(this.$mbpDevice);
            if (d.this.reconnectionTried) {
                d.this.f0(this.$mbpDevice);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$emitConnectionErrorBanner$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {433}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MABannerConfig $bannerConfig;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(MABannerConfig mABannerConfig, Continuation<? super e> continuation) {
            super(2, continuation);
            this.$bannerConfig = mABannerConfig;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new e(this.$bannerConfig, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = d.this._bannerErrorEvents;
                MABannerConfig mABannerConfig = this.$bannerConfig;
                this.label = 1;
                if (c0Var.emit(mABannerConfig, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {236, 252, 254}, m = "invokeSuspend", n = {"$this$launchWithId", "connectionStatus", "detailsFetchInput", "$this$launchWithId", "connectionStatus", "detailsFetchInput", "detailsResult", "detailsInfo", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1$2", "$this$launchWithId", "connectionStatus", "detailsFetchInput", "detailsResult", "detailsInfo", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$fetchDetailsForVid$1$2"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        final /* synthetic */ boolean $forceUpdate;
        final /* synthetic */ boolean $isBandPaired;
        final /* synthetic */ String $vid;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, boolean z, boolean z2, zr.b bVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.$vid = str;
            this.$isBandPaired = z;
            this.$forceUpdate = z2;
            this.$content = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = d.this.new f(this.$vid, this.$isBandPaired, this.$forceUpdate, this.$content, continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0146, code lost:
        
            if (r9.t0(r12, r21) == r2) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x016f, code lost:
        
            if (r9.g0(r12, r10, r21) == r2) goto L47;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVarZ;
            List listListOf;
            Object objA;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    listListOf = (List) this.L$2;
                    HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a) this.L$1;
                    ResultKt.throwOnFailure(obj);
                    aVarZ = aVar;
                    objA = obj;
                } else {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            aVarZ = d.this.Z();
            com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar = d.this.detailsUiMapper;
            d dVar = d.this;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = dVar.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails2 = null;
            }
            bx.c cVarA = fVar.a(d.s0(dVar, aVarZ, hawkeyeMbpInfoWithDetails2, null, 4, null));
            if (cVarA != null) {
                d dVar2 = d.this;
                zr.b bVar = this.$content;
                dVar2.i0(bVar, bVar.m(), cVarA);
            }
            String str = this.$vid;
            HawkeyeHubGuest hawkeyeHubGuest = d.this.guest;
            if (hawkeyeHubGuest == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
                hawkeyeHubGuest = null;
            }
            listListOf = CollectionsKt.listOf(new com.disney.wdpro.hawkeye.domain.media.mbp.usecase.c(str, hawkeyeHubGuest.d().b(), this.$isBandPaired));
            com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar3 = d.this.getMbpDetailsUseCase;
            boolean z = this.$forceUpdate;
            this.L$0 = p0Var;
            this.L$1 = aVarZ;
            this.L$2 = SpillingKt.nullOutSpilledVariable(listListOf);
            this.label = 1;
            objA = dVar3.a(listListOf, z, this);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
            Result.Success success = (Result) objA;
            if (success instanceof Result.Success) {
                kotlinx.coroutines.q0.i(p0Var);
                if (!kotlinx.coroutines.q0.i(p0Var)) {
                    return Unit.INSTANCE;
                }
                com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c cVar = d.this.detailsResultMapper;
                Map<String, ? extends Result<HawkeyeMagicBandPlusDetails>> map = (Map) success.getData();
                String str2 = this.$vid;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = d.this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails3 = null;
                }
                HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo hawkeyeMBPDetailsInfoA = cVar.a(map, str2, hawkeyeMbpInfoWithDetails3.getPhysicalDevice());
                d dVar4 = d.this;
                zr.b bVar2 = this.$content;
                String str3 = this.$vid;
                boolean z2 = this.$isBandPaired;
                if (hawkeyeMBPDetailsInfoA == null) {
                    dVar4.w0(bVar2, str3, z2);
                } else {
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = dVar4.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails = null;
                    } else {
                        hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails4;
                    }
                    dVar4.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, null, hawkeyeMBPDetailsInfoA, null, null, 13, null);
                    if (aVarZ == HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(aVarZ);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(listListOf);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                        this.I$0 = 0;
                        this.label = 2;
                    } else {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(aVarZ);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(listListOf);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(success);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(hawkeyeMBPDetailsInfoA);
                        this.I$0 = 0;
                        this.label = 3;
                    }
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                d.this.crashHelper.recordHandledException(new IllegalStateException("Something went wrong mapping the mb+"));
                d.this.j0(this.$vid, y0.b.INSTANCE);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {667, 273}, m = "getStatusAndUpdateUiConfig", n = {"vid", "$this$withLock_u24default$iv", "$i$f$withLock", "vid", "$this$withLock_u24default$iv", "it", "$i$f$withLock", "$i$a$-withLock$default-HawkeyeMagicBandPlusDetailsViewModel$getStatusAndUpdateUiConfig$deviceStatusResult$1", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$getStatusAndUpdateUiConfig$deviceStatusResult$1$1"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0", "I$1", "I$2"}, v = 1)
    static final class g extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.t0(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onChangeThemeResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new h(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.D0();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onDetailsFetchFailed$bannerListener$1$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        final /* synthetic */ boolean $isBandPaired;
        final /* synthetic */ String $vid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(zr.b bVar, String str, boolean z, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$content = bVar;
            this.$vid = str;
            this.$isBandPaired = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new i(this.$content, this.$vid, this.$isBandPaired, continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.l0(this.$content, this.$vid, this.$isBandPaired, true);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onOtaResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ mw.b $result;
        int label;
        final /* synthetic */ d this$0;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[mw.b.values().length];
                try {
                    iArr[mw.b.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[mw.b.FAILURE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(mw.b bVar, d dVar, Continuation<? super j> continuation) {
            super(2, continuation);
            this.$result = bVar;
            this.this$0 = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.$result, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int i = a.$EnumSwitchMapping$0[this.$result.ordinal()];
            if (i == 1) {
                this.this$0.D0();
            } else if (i == 2) {
                HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVarZ = this.this$0.Z();
                Objects.toString(aVarZ);
                if (HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED == aVarZ) {
                    this.this$0.D0();
                } else {
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = null;
                    this.this$0.magicBandPlusHub = null;
                    com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar = this.this$0.detailsUiMapper;
                    d dVar = this.this$0;
                    HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = dVar.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                        hawkeyeMbpInfoWithDetails2 = null;
                    }
                    bx.c cVarA = fVar.a(d.s0(dVar, aVar, hawkeyeMbpInfoWithDetails2, null, 4, null));
                    d dVar2 = this.this$0;
                    HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = dVar2.mbpFullData;
                    if (hawkeyeMbpInfoWithDetails3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    } else {
                        hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails3;
                    }
                    dVar2.j0(hawkeyeMbpInfoWithDetails.getBaseInfo().g(), new y0.MagicBandPlusDetailsFetched(cVarA));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onPairingResult$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {497}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class k extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new k(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                this.label = 1;
                if (dVar.E0(this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onReconnectClicked$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {553}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        l(Continuation<? super l> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new l(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = d.this.mbpConnectionRequestsFlow;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = d.this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails = null;
                }
                this.label = 1;
                if (c0Var.emit(hawkeyeMbpInfoWithDetails, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onStatusUpdateInProgress$1$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {0, 0}, l = {667}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock"}, s = {"L$0", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusDetailsViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel$onStatusUpdateInProgress$1$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,661:1\n116#2,11:662\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusDetailsViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/new_mbp/HawkeyeMagicBandPlusDetailsViewModel$onStatusUpdateInProgress$1$1\n*L\n535#1:662,11\n*E\n"})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ vs.a $action;
        final /* synthetic */ zr.b $content;
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(zr.b bVar, vs.a aVar, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$content = bVar;
            this.$action = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new m(this.$content, this.$action, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            wo0.a aVar;
            d dVar;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = d.this.hubMutex;
                d dVar2 = d.this;
                this.L$0 = aVar;
                this.L$1 = dVar2;
                this.I$0 = 0;
                this.label = 1;
                if (aVar.q((Object) null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dVar = dVar2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) this.L$1;
                aVar = (wo0.a) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            try {
                boolean z = dVar.magicBandPlusHub != null;
                aVar.E((Object) null);
                com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar = d.this.detailsUiMapper;
                d dVar3 = d.this;
                HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar2 = z ? HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED : HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
                HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = dVar3.mbpFullData;
                if (hawkeyeMbpInfoWithDetails2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails = null;
                } else {
                    hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails2;
                }
                bx.c cVarA = fVar.a(d.s0(dVar3, aVar2, hawkeyeMbpInfoWithDetails, null, 4, null));
                if (cVarA != null) {
                    d dVar4 = d.this;
                    dVar4.i0(this.$content, dVar4.p0(this.$action), cVarA);
                }
                return Unit.INSTANCE;
            } catch (Throwable th) {
                aVar.E((Object) null);
                throw th;
            }
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel$onStatusUpdated$1", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return d.this.new n(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            d.this.D0();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.HawkeyeMagicBandPlusDetailsViewModel", f = "HawkeyeMagicBandPlusDetailsViewModel.kt", i = {1, 1}, l = {474, 482}, m = "updatePhysicalDeviceAndRefresh", n = {"it", "$i$a$-let-HawkeyeMagicBandPlusDetailsViewModel$updatePhysicalDeviceAndRefresh$2"}, s = {"L$0", "I$0"}, v = 1)
    static final class o extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        o(Continuation<? super o> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return d.this.E0(this);
        }
    }

    @Inject
    public d(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.d dVar, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.use_case.b bVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.ui.common.d dVar2, @NotNull hr.b<zr.b> bVar3, @NotNull hr.b<lr.a> bVar4, @NotNull fv.d dVar3, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.c cVar2) {
        Intrinsics.checkNotNullParameter(bVar, "singleJobManager");
        Intrinsics.checkNotNullParameter(dVar, "getMbpDetailsUseCase");
        Intrinsics.checkNotNullParameter(bVar2, "connectionUsecase");
        Intrinsics.checkNotNullParameter(fVar, "detailsUiMapper");
        Intrinsics.checkNotNullParameter(aVar, "findDeviceForVidUseCase");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(dVar2, "throttledExecutor");
        Intrinsics.checkNotNullParameter(bVar3, "viewContentRepository");
        Intrinsics.checkNotNullParameter(bVar4, "magicbandPlusConfigurationRepository");
        Intrinsics.checkNotNullParameter(dVar3, "manageReporter");
        Intrinsics.checkNotNullParameter(cVar2, "detailsResultMapper");
        this.singleJobManager = bVar;
        this.getMbpDetailsUseCase = dVar;
        this.connectionUsecase = bVar2;
        this.detailsUiMapper = fVar;
        this.findDeviceForVidUseCase = aVar;
        this.headlessApi = cVar;
        this.crashHelper = oVar;
        this.throttledExecutor = dVar2;
        this.manageReporter = dVar3;
        this.detailsResultMapper = cVar2;
        this._detailsViewStateLiveData = new androidx.lifecycle.r0<>();
        this._bannerErrorEvents = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.mbpConnectionRequestsFlow = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this.viewContent = (zr.b) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar3.getContent(), oVar);
        this.hubMutex = wo0.g.b(false, 1, (Object) null);
        this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.mbpRefreshEvent = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
        bVar.c(s1.a(this), 500L);
        Result.Success content = bVar4.getContent();
        if (content instanceof Result.Success) {
            lr.a.b.a aVar2 = (lr.a.b) ((lr.a) content.getData()).a().get("MAGICBAND_PLUS");
            lr.a.b.a aVar3 = aVar2 instanceof lr.a.b.a ? aVar2 : null;
            if (aVar3 != null) {
                this.mbpConnectionTimeoutInMillis = TimeUnit.SECONDS.toMillis(aVar3.d());
                this._isReportAsLostEnabled = Boolean.valueOf(aVar3.c());
                this._isDeactivateEnabled = Boolean.valueOf(aVar3.b());
                this._isActivateEnabled = Boolean.valueOf(aVar3.a());
                this._isFoundEnabled = Boolean.valueOf(aVar3.g());
            }
        }
        if (content instanceof Result.Failure) {
            oVar.recordHandledException(new Exception(((Result.Failure) content).getException()));
        }
        po0.k.P(po0.k.U(this.mbpConnectionRequestsFlow, new a(null)), s1.a(this));
    }

    private final void A0() {
        this.reconnectionTried = true;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(null), 3, (Object) null);
    }

    private final void B0(vs.a action) {
        zr.b bVar = this.viewContent;
        if (bVar != null) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(bVar, action, null), 3, (Object) null);
        }
    }

    private final void C0(String vid, ps.c newStatus) {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
        String str = this.requestVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str = null;
        }
        if (Intrinsics.areEqual(vid, str)) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails = null;
            } else {
                hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails2;
            }
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails3 = null;
            }
            this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo.b(hawkeyeMbpInfoWithDetails3.getBaseInfo(), (String) null, (String) null, (MAAssetType) null, (String) null, newStatus, 15, (Object) null), null, null, null, 14, null);
            e0(newStatus);
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new n(null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0() throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        zt.b.c cVarC;
        Boolean boolE;
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            this.crashHelper.recordHandledException(new hr.a());
            return;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = null;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        String strG = hawkeyeMbpInfoWithDetails.getBaseInfo().g();
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
        } else {
            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails3;
        }
        zt.b physicalDevice = hawkeyeMbpInfoWithDetails2.getPhysicalDevice();
        l0(bVar, strG, (physicalDevice == null || (cVarC = physicalDevice.c()) == null || (boolE = cVarC.e()) == null) ? false : boolE.booleanValue(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c8, code lost:
    
        if (r14.emit(r2, r0) == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(Continuation<? super Unit> continuation) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a, NoWhenBranchMatchedException {
        o oVar;
        zt.b bVarA;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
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
        Object objJ = oVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = oVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objJ);
            com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
            oVar.label = 1;
            objJ = cVar.j(oVar);
            if (objJ != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ResultKt.throwOnFailure(objJ);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objJ);
        }
        D0();
        return Unit.INSTANCE;
        Result.Success successA = ct.a.a((ju.a) objJ);
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = null;
        if (successA instanceof Result.Success) {
            com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar = this.findDeviceForVidUseCase;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails3 = null;
            }
            bVarA = aVar.a(hawkeyeMbpInfoWithDetails3.getBaseInfo().g(), (List) successA.getData());
        } else {
            if (!(successA instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            bVarA = null;
        }
        if (bVarA != null) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails = null;
            } else {
                hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails4;
            }
            this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, null, null, bVarA, null, 11, null);
            po0.c0<HawkeyeMbpRefreshEvent> c0Var = this.mbpRefreshEvent;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails5 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            } else {
                hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails5;
            }
            HawkeyeMbpRefreshEvent hawkeyeMbpRefreshEvent = new HawkeyeMbpRefreshEvent(hawkeyeMbpInfoWithDetails2.getBaseInfo().g(), bVarA);
            oVar.L$0 = SpillingKt.nullOutSpilledVariable(bVarA);
            oVar.I$0 = 0;
            oVar.label = 2;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(HawkeyeMbpInfoWithDetails mbpDevice) {
        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = this.reconnectionTried ? HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.REPAIR : HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.mbpConnectionStatus = aVar;
        d0(s0(this, aVar, mbpDevice, null, 4, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y() {
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo.HawkeyeUpdateDetail hawkeyeUpdateDetailE;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        HawkeyeHubGuest hawkeyeHubGuest = null;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMBPDetailsInfo detailsInfo = hawkeyeMbpInfoWithDetails.getDetailsInfo();
        if (((detailsInfo == null || (hawkeyeUpdateDetailE = detailsInfo.e()) == null) ? null : hawkeyeUpdateDetailE.b()) == ps.a.UPDATE_NEEDED) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails2 = null;
            }
            qt.g physicalDeviceStatus = hawkeyeMbpInfoWithDetails2.getPhysicalDeviceStatus();
            hv.b bVar = physicalDeviceStatus != null ? new hv.b(String.valueOf(physicalDeviceStatus.c().a()), physicalDeviceStatus.f().b(), physicalDeviceStatus.f().c(), physicalDeviceStatus.f().a()) : null;
            fv.d dVar = this.manageReporter;
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                hawkeyeMbpInfoWithDetails3 = null;
            }
            String strG = hawkeyeMbpInfoWithDetails3.getBaseInfo().g();
            HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
            if (hawkeyeHubGuest2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            } else {
                hawkeyeHubGuest = hawkeyeHubGuest2;
            }
            dVar.j(strG, hawkeyeHubGuest.d().b(), bVar, "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HawkeyeMagicBandPlusDetailsViewUiConfiguration.a Z() {
        po0.h0 h0VarB;
        List listB;
        yt.a aVar = this.magicBandPlusHub;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = null;
        if (((aVar == null || (h0VarB = aVar.b()) == null || (listB = h0VarB.b()) == null) ? null : (bu.a) CollectionsKt.lastOrNull(listB)) instanceof bu.a.a) {
            return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails2 = null;
        }
        if (hawkeyeMbpInfoWithDetails2.getPhysicalDevice() != null) {
            HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
            if (hawkeyeMbpInfoWithDetails3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            } else {
                hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails3;
            }
            if (hawkeyeMbpInfoWithDetails.getBaseInfo().c() == ps.c.ACTIVATED) {
                return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING;
            }
        }
        return HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
    }

    private final void b0() {
        f2 f2Var = this.detailsRefetchJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.detailsRefetchJob = null;
        this.magicBandPlusHub = null;
        this.requestVid = "";
        this.mbpConnectionStatus = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        this.reconnectionTried = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c0(HawkeyeMbpInfoWithDetails mbpDevice) {
        zt.b physicalDevice = mbpDevice.getPhysicalDevice();
        if (physicalDevice != null) {
            mbpDevice.getBaseInfo().g();
            mbpDevice.getBaseInfo().f();
            f2 f2Var = this.connectionJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            d0(s0(this, this.reconnectionTried ? HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING : HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.AUTO_RECONNECTING, mbpDevice, null, 4, null));
            this.connectionJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0061d(mbpDevice, physicalDevice, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d0(HawkeyeMagicBandPlusDetailsViewUiConfiguration bandConfiguration) {
        j0(bandConfiguration.getMagicBandModel().getBaseInfo().g(), new y0.MagicBandPlusDetailsFetched(this.detailsUiMapper.a(bandConfiguration)));
    }

    private final void e0(ps.c newStatus) {
        yt.a aVar = this.magicBandPlusHub;
        if (aVar == null || newStatus == ps.c.ACTIVATED) {
            return;
        }
        this.headlessApi.k(aVar);
        this.magicBandPlusHub = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(HawkeyeMbpInfoWithDetails mbpDevice) {
        kr.c cVarU;
        zr.b bVar = this.viewContent;
        if (bVar == null || (cVarU = bVar.u()) == null) {
            return;
        }
        String strG = mbpDevice.getBaseInfo().g();
        String str = this.requestVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str = null;
        }
        if (Intrinsics.areEqual(strG, str)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(new MABannerConfig(cVarU.a().getText(), cVarU.b().getText(), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null), null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g0(String str, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar, Continuation<? super Unit> continuation) {
        h0(str, aVar);
        po0.c0<HawkeyeMbpInfoWithDetails> c0Var = this.mbpConnectionRequestsFlow;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        Object objEmit = c0Var.emit(hawkeyeMbpInfoWithDetails, continuation);
        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    private final void h0(String vid, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a connectionStatus) {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar = this.detailsUiMapper;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        j0(vid, new y0.MagicBandPlusDetailsFetched(fVar.a(s0(this, connectionStatus, hawkeyeMbpInfoWithDetails, null, 4, null))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(zr.b content, TextWithAccessibility loadingTextWithAccessibility, bx.c detailsUiModel) {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = null;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        String strG = hawkeyeMbpInfoWithDetails.getBaseInfo().g();
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails3 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails3 = null;
        }
        TextWithAccessibility textWithAccessibilityE = content.e(hawkeyeMbpInfoWithDetails3.getBaseInfo().f());
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails4 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
        } else {
            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails4;
        }
        j0(strG, new y0.LoadingDetails(textWithAccessibilityE, content.c(hawkeyeMbpInfoWithDetails2.getBaseInfo().e()), detailsUiModel.getBatteryInfo(), loadingTextWithAccessibility));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j0(String vid, y0 uiState) {
        String str = this.requestVid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVid");
            str = null;
        }
        if (Intrinsics.areEqual(vid, str)) {
            this._detailsViewStateLiveData.setValue(uiState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(zr.b content, String vid, boolean isBandPaired, boolean forceUpdate) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.b(this.singleJobManager, INITIALIZATION_DETAILS_JOB_TAG, null, new f(vid, isBandPaired, forceUpdate, content, null), 2, null);
    }

    static /* synthetic */ void m0(d dVar, zr.b bVar, String str, boolean z, boolean z2, int i2, Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        dVar.l0(bVar, str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextWithAccessibility p0(vs.a action) {
        Map mapL;
        TextWithAccessibility textWithAccessibility;
        zr.b bVar = this.viewContent;
        return (bVar == null || (mapL = bVar.l()) == null || (textWithAccessibility = (TextWithAccessibility) mapL.get(action)) == null) ? TextWithAccessibility.Companion.toAccessibilityText(action.name(), action.name()) : textWithAccessibility;
    }

    private final HawkeyeMagicBandPlusDetailsViewUiConfiguration r0(HawkeyeMagicBandPlusDetailsViewUiConfiguration.a connectionStatus, HawkeyeMbpInfoWithDetails magicBandModel, Function0<Unit> bannerActionListener) {
        HawkeyeHubGuest hawkeyeHubGuest;
        HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough;
        HawkeyeHubGuest hawkeyeHubGuest2 = this.guest;
        if (hawkeyeHubGuest2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ParkReservationModuleDTO.GUEST_KEY);
            hawkeyeHubGuest = null;
        } else {
            hawkeyeHubGuest = hawkeyeHubGuest2;
        }
        HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough2 = this.analyticsPassThrough;
        if (hawkeyeMbpDetailsAnalyticsPassThrough2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analyticsPassThrough");
            hawkeyeMbpDetailsAnalyticsPassThrough = null;
        } else {
            hawkeyeMbpDetailsAnalyticsPassThrough = hawkeyeMbpDetailsAnalyticsPassThrough2;
        }
        Boolean bool = this._isReportAsLostEnabled;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        Boolean bool2 = this._isDeactivateEnabled;
        boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
        Boolean bool3 = this._isFoundEnabled;
        boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
        Boolean bool4 = this._isActivateEnabled;
        return new HawkeyeMagicBandPlusDetailsViewUiConfiguration(connectionStatus, hawkeyeHubGuest, hawkeyeMbpDetailsAnalyticsPassThrough, magicBandModel, bannerActionListener, zBooleanValue, bool4 != null ? bool4.booleanValue() : false, zBooleanValue3, zBooleanValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ HawkeyeMagicBandPlusDetailsViewUiConfiguration s0(d dVar, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar, HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTING;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        return dVar.r0(aVar, hawkeyeMbpInfoWithDetails, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:37:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:43:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object t0(String str, Continuation<? super Unit> continuation) throws Throwable {
        g gVar;
        wo0.a aVar;
        String str2;
        int i2;
        wo0.a aVar2;
        ju.a aVar3;
        String str3;
        Result resultA;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i3 = gVar.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gVar.label = i3 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object obj = gVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = gVar.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                aVar = this.hubMutex;
                str2 = str;
                gVar.L$0 = str2;
                gVar.L$1 = aVar;
                gVar.I$0 = 0;
                gVar.label = 1;
                if (aVar.q((Object) null, gVar) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (wo0.a) gVar.L$1;
                str3 = (String) gVar.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    aVar3 = (ju.a) obj;
                    str2 = str3;
                    aVar2.E((Object) null);
                    if (aVar3 != null) {
                        resultA = ct.a.a(aVar3);
                    } else {
                        resultA = null;
                    }
                    if (resultA instanceof Result.Success) {
                        hawkeyeMbpInfoWithDetails = this.mbpFullData;
                        if (hawkeyeMbpInfoWithDetails == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                            hawkeyeMbpInfoWithDetails2 = null;
                        } else {
                            hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                        }
                        this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails2, null, null, null, (qt.g) ((Result.Success) resultA).getData(), 7, null);
                        h0(str2, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED);
                    } else if (resultA instanceof Result.Failure) {
                        this.crashHelper.recordHandledException(((Result.Failure) resultA).getException());
                    } else {
                        if (resultA == null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.crashHelper.recordHandledException(new bx.a("MB+ Hub was null"));
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            int i5 = gVar.I$0;
            wo0.a aVar4 = (wo0.a) gVar.L$1;
            String str4 = (String) gVar.L$0;
            ResultKt.throwOnFailure(obj);
            aVar = aVar4;
            i2 = i5;
            str2 = str4;
            yt.a aVar5 = this.magicBandPlusHub;
            if (aVar5 != null) {
                com.disney.wdpro.hawkeye.headless.api.c cVar = this.headlessApi;
                gVar.L$0 = str2;
                gVar.L$1 = aVar;
                gVar.L$2 = SpillingKt.nullOutSpilledVariable(aVar5);
                gVar.I$0 = i2;
                gVar.I$1 = 0;
                gVar.I$2 = 0;
                gVar.label = 2;
                Object objQ = cVar.q(aVar5, gVar);
                if (objQ != coroutine_suspended) {
                    aVar2 = aVar;
                    obj = objQ;
                    str3 = str2;
                    aVar3 = (ju.a) obj;
                    str2 = str3;
                }
                return coroutine_suspended;
            }
            aVar2 = aVar;
            aVar3 = null;
            aVar2.E((Object) null);
            if (aVar3 != null) {
                resultA = ct.a.a(aVar3);
            } else {
                resultA = null;
            }
            if (resultA instanceof Result.Success) {
                hawkeyeMbpInfoWithDetails = this.mbpFullData;
                if (hawkeyeMbpInfoWithDetails == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
                    hawkeyeMbpInfoWithDetails2 = null;
                } else {
                    hawkeyeMbpInfoWithDetails2 = hawkeyeMbpInfoWithDetails;
                }
                this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails2, null, null, null, (qt.g) ((Result.Success) resultA).getData(), 7, null);
                h0(str2, HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.CONNECTED);
            } else if (resultA instanceof Result.Failure) {
                this.crashHelper.recordHandledException(((Result.Failure) resultA).getException());
            } else {
                if (resultA == null) {
                    throw new NoWhenBranchMatchedException();
                }
                this.crashHelper.recordHandledException(new bx.a("MB+ Hub was null"));
            }
            return Unit.INSTANCE;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.E((Object) null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w0(final zr.b content, final String vid, final boolean isBandPaired) {
        Function0<Unit> function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.a
            public final Object invoke() {
                return d.x0(this.a, content, vid, isBandPaired);
            }
        };
        com.disney.wdpro.hawkeye.ui.hub.manage.media.new_mbp.mapper.f fVar = this.detailsUiMapper;
        HawkeyeMagicBandPlusDetailsViewUiConfiguration.a aVar = HawkeyeMagicBandPlusDetailsViewUiConfiguration.a.NOT_CONNECTED;
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        }
        j0(vid, new y0.MagicBandPlusDetailsFetched(fVar.a(r0(aVar, hawkeyeMbpInfoWithDetails, function0))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(d dVar, zr.b bVar, String str, boolean z) {
        dVar._detailsViewStateLiveData.setValue(y0.c.INSTANCE);
        dVar.detailsRefetchJob = kotlinx.coroutines.i.d(s1.a(dVar), (CoroutineContext) null, (kotlinx.coroutines.r0) null, dVar.new i(bVar, str, z, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public final void k0(@Nullable HawkeyeMbpSelectionDetailsData mbpSelectionData) {
        HawkeyeMbpBaseInfoWithPhysicalDevice magicBandPlus;
        HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfoC;
        if (mbpSelectionData != null && (magicBandPlus = mbpSelectionData.getMagicBandPlus()) != null && (hawkeyeMagicBandPlusBaseInfoC = magicBandPlus.c()) != null) {
            hawkeyeMagicBandPlusBaseInfoC.g();
        }
        b0();
        if (mbpSelectionData != null) {
            HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo hawkeyeMagicBandPlusBaseInfoC2 = mbpSelectionData.getMagicBandPlus().c();
            this.guest = mbpSelectionData.getGuest();
            this.requestVid = hawkeyeMagicBandPlusBaseInfoC2.g();
            this.mbpFullData = new HawkeyeMbpInfoWithDetails(mbpSelectionData.getMagicBandPlus().c(), null, mbpSelectionData.getMagicBandPlus().d(), null, 8, null);
            this.analyticsPassThrough = mbpSelectionData.getAnalyticsPassThrough();
            zr.b bVar = this.viewContent;
            if (bVar != null) {
                m0(this, bVar, hawkeyeMagicBandPlusBaseInfoC2.g(), mbpSelectionData.getMagicBandPlus().d() != null, false, 8, null);
            }
        }
    }

    @NotNull
    public final po0.h0<MABannerConfig> n0() {
        return this._bannerErrorEvents;
    }

    @NotNull
    public final androidx.lifecycle.m0<y0> o0() {
        return this._detailsViewStateLiveData;
    }

    @NotNull
    public final po0.c0<HawkeyeMbpRefreshEvent> q0() {
        return this.mbpRefreshEvent;
    }

    public final synchronized void u0(@NotNull dx.d event) {
        try {
            Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
            if (event instanceof dx.d.GeneralErrorEvent) {
                j0(((dx.d.GeneralErrorEvent) event).getVid(), y0.b.INSTANCE);
            } else if (event instanceof dx.d.Reconnect) {
                A0();
            } else if (event instanceof dx.d.StatusChanged) {
                C0(((dx.d.StatusChanged) event).getVid(), ((dx.d.StatusChanged) event).getNewStatus());
            } else if (event instanceof dx.d.StatusUpdateInProgress) {
                B0(((dx.d.StatusUpdateInProgress) event).getAction());
            } else if (!(event instanceof dx.d.Unliked)) {
                throw new NoWhenBranchMatchedException();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void v0(@NotNull ChangeThemeResult result) {
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails;
        Intrinsics.checkNotNullParameter(result, "result");
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            this.crashHelper.recordHandledException(new zu.a("The content was null when obtaining the change theme result"));
            return;
        }
        if (!(result instanceof ChangeThemeResult.ThemeChanged)) {
            if (Intrinsics.areEqual(result, ChangeThemeResult.ThemeChangeFailed.INSTANCE)) {
                this._detailsViewStateLiveData.setValue(new y0.DetailsBannerError(new MABannerConfig(bVar.x().a().getText(), bVar.x().b().getText(), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null)));
                return;
            }
            return;
        }
        HawkeyeMbpInfoWithDetails hawkeyeMbpInfoWithDetails2 = this.mbpFullData;
        if (hawkeyeMbpInfoWithDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpFullData");
            hawkeyeMbpInfoWithDetails = null;
        } else {
            hawkeyeMbpInfoWithDetails = hawkeyeMbpInfoWithDetails2;
        }
        this.mbpFullData = HawkeyeMbpInfoWithDetails.b(hawkeyeMbpInfoWithDetails, null, null, null, null, 13, null);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new h(null), 3, (Object) null);
    }

    public final void y0(@NotNull mw.b result) {
        Intrinsics.checkNotNullParameter(result, "result");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(result, this, null), 3, (Object) null);
    }

    public final void z0(@NotNull Result<? extends HawkeyePairingFlowActivity.PairingFlowResult> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Result.Success) {
            if (Intrinsics.areEqual(((Result.Success) result).getData(), HawkeyePairingFlowActivity.PairingFlowResult.Paired.INSTANCE)) {
                kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new k(null), 3, (Object) null);
            }
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(((Result.Failure) result).getException());
        }
    }
}
