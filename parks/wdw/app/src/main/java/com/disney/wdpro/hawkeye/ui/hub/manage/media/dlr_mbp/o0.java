package com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp;

import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import com.disney.wdpro.hawkeye.domain.products.model.HawkeyeProduct;
import com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.HawkeyeMbpImageModelFactoryData;
import com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.navigation.PhotoPassPopupUnlinkMBPResult;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import javax.inject.Inject;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tw.HawkeyeMbpSelectionDetailsData;
import tw.MagicBandPlusImageModel;
import yw.HawkeyeGuestAnalyticsData;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0096\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\u0001\u0018\u0000 \u0099\u00012\u00020\u00012\u00020\u0002:\b\u009a\u0001\u009b\u0001\u009c\u0001\u009d\u0001B}\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0019¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b(\u0010)J\u001b\u0010+\u001a\u00020'2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u00100J7\u00106\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010$2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u0010-\u001a\u00020\u001a2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020'2\u0006\u0010-\u001a\u00020\u001aH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020'H\u0002¢\u0006\u0004\b:\u0010)J\u001b\u0010=\u001a\u00020'2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010;H\u0002¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020'2\u0006\u0010?\u001a\u00020$H\u0002¢\u0006\u0004\b@\u0010,J\u000f\u0010A\u001a\u00020'H\u0002¢\u0006\u0004\bA\u0010)J3\u0010G\u001a\u00020'2\u0006\u0010B\u001a\u00020$2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C012\u0006\u0010F\u001a\u00020E2\u0006\u0010*\u001a\u00020$¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020'¢\u0006\u0004\bI\u0010)J\r\u0010J\u001a\u00020'¢\u0006\u0004\bJ\u0010)J\r\u0010K\u001a\u00020'¢\u0006\u0004\bK\u0010)J\u0015\u0010N\u001a\u00020'2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\u00020'2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u00020'2\u0006\u0010U\u001a\u00020T¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020'¢\u0006\u0004\bX\u0010)J\r\u0010Y\u001a\u00020'¢\u0006\u0004\bY\u0010)J%\u0010]\u001a\u00020'2\u0016\u0010\\\u001a\u0012\u0012\u0004\u0012\u00020'0Zj\b\u0012\u0004\u0012\u00020'`[¢\u0006\u0004\b]\u0010^R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010_R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010`R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010dR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010eR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010fR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010gR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010hR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010iR\u001a\u0010l\u001a\b\u0012\u0004\u0012\u00020k0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020n0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010mR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020p0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010mR\u001a\u0010t\u001a\b\u0012\u0004\u0012\u00020s0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u00020v0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010mR\u0016\u0010x\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010 \u001a\u0004\u0018\u00010\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010zR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010{R\u001c\u0010|\u001a\b\u0012\u0004\u0012\u00020C018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010\u007fR \u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u0019\u0010\u0082\u0001\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010*\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010\u007fR\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001f\u0010\u0088\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010uR\u001d\u0010\u008c\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010k0\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001b\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020n0\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008b\u0001R\u001b\u0010\u0090\u0001\u001a\t\u0012\u0004\u0012\u00020p0\u0089\u00018F¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u008b\u0001R\u001b\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020s0\u0091\u00018F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001b\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020v0\u0089\u00018F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u008b\u0001R\u001e\u0010\u0098\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010\u0091\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0093\u0001¨\u0006\u009e\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "singleJobManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headlessApi", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "findDeviceForVidUseCase", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;", "getMbpPhysicalDevicesUseCase", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;", "getGuestNameFromProfileUseCase", "Lfv/c;", "newRelicReporter", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/j;", "mbpImageModelFactory", "Luy/a;", "deepLinkNavigator", "Law/a;", "analyticsHelper", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;", "productStatusCompatibilityMapper", "Lhr/b;", "Lzr/b;", "viewContentRepository", "Lwr/a;", "headerScreenContentRepository", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/hawkeye/headless/api/c;Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;Lfv/c;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/j;Luy/a;Law/a;Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;Lhr/b;Lhr/b;)V", "headerContent", "Lcv/a;", "j0", "(Lwr/a;)Lcv/a;", "", "f0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "e0", "()V", "defaultMbpVid", "u0", "(Ljava/lang/String;)V", "content", "Ltw/g$b;", "h0", "(Lzr/b;)Ltw/g$b;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "data", "Lkotlinx/coroutines/p0;", "coroutineScope", "K0", "(Ljava/lang/String;Ljava/util/List;Lzr/b;Lkotlinx/coroutines/p0;)V", "I0", "(Lzr/b;)V", "s0", "Law/a$a;", "messageInfo", "N0", "(Law/a$a;)V", "unlinkedVid", "w0", "M0", "swid", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "magicBandList", "Lyw/a;", "guestAnalyticsData", "r0", "(Ljava/lang/String;Ljava/util/List;Lyw/a;Ljava/lang/String;)V", "d0", "L0", "onBackPressed", "", "position", "C0", "(I)V", "Lvw/c;", "rowEvent", "n0", "(Lvw/c;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;", "result", "E0", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/navigation/PhotoPassPopupUnlinkMBPResult;)V", "F0", "G0", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "permissionResult", "D0", "(Lcom/disney/wdpro/ma/support/core/result/Result;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/b;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/media/mbp/dlr/usecase/a;", "Lcom/disney/wdpro/hawkeye/domain/guest/usecase/g;", "Lfv/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/j;", "Luy/a;", "Law/a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/mapper/n;", "Landroidx/lifecycle/r0;", "Ltw/g;", "_viewState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "_errorState", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "_navBarState", "Lpo0/c0;", "Lww/b;", "_mbpScreenEventsFlow", "Lpo0/c0;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "_unlinkState", "viewContent", "Lzr/b;", "Lwr/a;", "Lyw/a;", "mbpList", "Ljava/util/List;", "guestSwid", "Ljava/lang/String;", "ownerName", "mbpDevices", "selectedPosition", "I", "Lww/a;", "permissionRequestState", "Lww/a;", "Ltw/i;", "_bandSelectionFlow", "Landroidx/lifecycle/m0;", "getViewState", "()Landroidx/lifecycle/m0;", "viewState", "i0", "errorState", "l0", "navBarState", "Lpo0/h0;", "k0", "()Lpo0/h0;", "mbpScreenEventsFlow", "m0", "unlinkState", "g0", "bandSelectionFlow", "Companion", "d", "c", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n1#2:533\n295#3,2:534\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel\n*L\n425#1:534,2\n*E\n"})
public final class o0 extends r1 implements MACoreCollectionExtensions {

    @NotNull
    private static final String INITIALIZATION_JOB_TAG = "magicbandplus_tag";

    @NotNull
    private final po0.c0<HawkeyeMbpSelectionDetailsData> _bandSelectionFlow;

    @NotNull
    private final r0<b> _errorState;

    @NotNull
    private final po0.c0<ww.b> _mbpScreenEventsFlow;

    @NotNull
    private final r0<d> _navBarState;

    @NotNull
    private final r0<c> _unlinkState;

    @NotNull
    private final r0<tw.g> _viewState;

    @NotNull
    private final aw.a analyticsHelper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final uy.a deepLinkNavigator;

    @Nullable
    private String defaultMbpVid;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a findDeviceForVidUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.guest.usecase.g getGuestNameFromProfileUseCase;

    @NotNull
    private final com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a getMbpPhysicalDevicesUseCase;
    private HawkeyeGuestAnalyticsData guestAnalyticsData;
    private String guestSwid;

    @Nullable
    private final wr.a headerContent;

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.api.c headlessApi;

    @Nullable
    private List<HawkeyeMbpBaseInfoWithPhysicalDevice> mbpDevices;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j mbpImageModelFactory;
    private List<HawkeyeProduct> mbpList;

    @NotNull
    private final fv.c newRelicReporter;

    @NotNull
    private String ownerName;

    @NotNull
    private ww.a permissionRequestState;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n productStatusCompatibilityMapper;
    private int selectedPosition;

    @NotNull
    private final com.disney.wdpro.hawkeye.ui.hub.manage.media.b singleJobManager;

    @Nullable
    private final zr.b viewContent;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "", "<init>", "()V", "b", "a", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class b {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends b {
            public static final int $stable = 0;

            @NotNull
            public static final a INSTANCE = new a();

            private a() {
                super(null);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$b$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ProductFetchError extends b {
            public static final int $stable = 8;

            @Nullable
            private final MABannerConfig bannerConfig;

            public ProductFetchError(@Nullable MABannerConfig mABannerConfig) {
                super(null);
                this.bannerConfig = mABannerConfig;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MABannerConfig getBannerConfig() {
                return this.bannerConfig;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ProductFetchError) && Intrinsics.areEqual(this.bannerConfig, ((ProductFetchError) other).bannerConfig);
            }

            public int hashCode() {
                MABannerConfig mABannerConfig = this.bannerConfig;
                if (mABannerConfig == null) {
                    return 0;
                }
                return mABannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "ProductFetchError(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$b;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c extends b {
            public static final int $stable = 0;

            @NotNull
            public static final c INSTANCE = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "", "<init>", "()V", "b", "c", "a", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class c {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$c$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "bannerConfig", "<init>", "(Lcom/disney/wdpro/ma/support/banner/MABannerConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "a", "()Lcom/disney/wdpro/ma/support/banner/MABannerConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkProductFailed extends c {
            public static final int $stable = 8;

            @NotNull
            private final MABannerConfig bannerConfig;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkProductFailed(@NotNull MABannerConfig mABannerConfig) {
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
                return (other instanceof UnlinkProductFailed) && Intrinsics.areEqual(this.bannerConfig, ((UnlinkProductFailed) other).bannerConfig);
            }

            public int hashCode() {
                return this.bannerConfig.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkProductFailed(bannerConfig=" + this.bannerConfig + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$c$b, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "text", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class UnlinkProductInProgress extends c {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility text;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UnlinkProductInProgress(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
                this.text = textWithAccessibility;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getText() {
                return this.text;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UnlinkProductInProgress) && Intrinsics.areEqual(this.text, ((UnlinkProductInProgress) other).text);
            }

            public int hashCode() {
                return this.text.hashCode();
            }

            @NotNull
            public String toString() {
                return "UnlinkProductInProgress(text=" + this.text + ")";
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$c$c, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$c;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0054c extends c {
            public static final int $stable = 0;

            @NotNull
            public static final C0054c INSTANCE = new C0054c();

            private C0054c() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "", "c", "a", "b", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$d$a, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "Lcv/a;", "headerIcon", "<init>", "(Lcv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcv/a;", "a", "()Lcv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NavBarAddHeader implements d {
            public static final int $stable = 0;

            @NotNull
            private final cv.a headerIcon;

            public NavBarAddHeader(@NotNull cv.a aVar) {
                Intrinsics.checkNotNullParameter(aVar, "headerIcon");
                this.headerIcon = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final cv.a getHeaderIcon() {
                return this.headerIcon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavBarAddHeader) && Intrinsics.areEqual(this.headerIcon, ((NavBarAddHeader) other).headerIcon);
            }

            public int hashCode() {
                return this.headerIcon.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavBarAddHeader(headerIcon=" + this.headerIcon + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class b implements d {
            public static final int $stable = 0;

            @NotNull
            public static final b INSTANCE = new b();

            private b() {
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.o0$d$c, reason: from toString */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/o0$d;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", "Lcv/a;", "headerIcon", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcv/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcv/a;", "a", "()Lcv/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class NavBarTitleAndHeader implements d {
            public static final int $stable = 8;

            @NotNull
            private final cv.a headerIcon;

            @NotNull
            private final TextWithAccessibility title;

            public NavBarTitleAndHeader(@NotNull TextWithAccessibility textWithAccessibility, @NotNull cv.a aVar) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
                Intrinsics.checkNotNullParameter(aVar, "headerIcon");
                this.title = textWithAccessibility;
                this.headerIcon = aVar;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final cv.a getHeaderIcon() {
                return this.headerIcon;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final TextWithAccessibility getTitle() {
                return this.title;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NavBarTitleAndHeader)) {
                    return false;
                }
                NavBarTitleAndHeader navBarTitleAndHeader = (NavBarTitleAndHeader) other;
                return Intrinsics.areEqual(this.title, navBarTitleAndHeader.title) && Intrinsics.areEqual(this.headerIcon, navBarTitleAndHeader.headerIcon);
            }

            public int hashCode() {
                return (this.title.hashCode() * 31) + this.headerIcon.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavBarTitleAndHeader(title=" + this.title + ", headerIcon=" + this.headerIcon + ")";
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$checkForPermissions$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o0.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (o0.this.permissionRequestState == ww.a.DENIED) {
                    o0 o0Var = o0.this;
                    o0Var.u0(o0Var.defaultMbpVid);
                    o0.this.defaultMbpVid = null;
                } else {
                    po0.c0 c0Var = o0.this._mbpScreenEventsFlow;
                    ww.b.a aVar = ww.b.a.INSTANCE;
                    this.label = 1;
                    if (c0Var.emit(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {218}, m = "fetchAndUpdateOwnerName", n = {}, s = {}, v = 1)
    static final class f extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return o0.this.f0(this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        g(Object obj) {
            super(0, obj, o0.class, "linkNewCtaClicked", "linkNewCtaClicked()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m425invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m425invoke() {
            ((o0) ((CallableReference) this).receiver).s0();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function5<String, Boolean, Boolean, Integer, Integer, String> {
        h(Object obj) {
            super(5, obj, zr.b.class, "getMediaAccessibility", "getMediaAccessibility(Ljava/lang/String;ZZII)Ljava/lang/String;", 0);
        }

        public final String a(String str, boolean z, boolean z2, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return ((zr.b) ((CallableReference) this).receiver).p(str, z, z2, i, i2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return a((String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$loadDataForMbp$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {0}, l = {244}, m = "invokeSuspend", n = {"$this$launchWithId"}, s = {"L$0"}, v = 1)
    static final class i extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $defaultMbpVid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.$defaultMbpVid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = o0.this.new i(this.$defaultMbpVid, continuation);
            iVar.L$0 = obj;
            return iVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar = o0.this.getMbpPhysicalDevicesUseCase;
                List list = o0.this.mbpList;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mbpList");
                    list = null;
                }
                this.L$0 = p0Var;
                this.label = 1;
                obj = aVar.e(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                if (kotlinx.coroutines.q0.i(p0Var)) {
                    o0.this.K0(this.$defaultMbpVid, (List) success.getData(), o0.this.viewContent, p0Var);
                }
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                o0.this.crashHelper.recordHandledException(((Result.Failure) success).getException());
                o0 o0Var = o0.this;
                o0Var.I0(o0Var.viewContent);
                o0.O0(o0.this, null, 1, null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$onMBPUnlinkSuccessful$3", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {465}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o0.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.c0 c0Var = o0.this._bandSelectionFlow;
                this.label = 1;
                if (c0Var.emit((Object) null, this) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class k extends FunctionReferenceImpl implements Function5<String, Boolean, Boolean, Integer, Integer, String> {
        k(Object obj) {
            super(5, obj, zr.b.class, "getMediaAccessibility", "getMediaAccessibility(Ljava/lang/String;ZZII)Ljava/lang/String;", 0);
        }

        public final String a(String str, boolean z, boolean z2, int i, int i2) {
            Intrinsics.checkNotNullParameter(str, "p0");
            return ((zr.b) ((CallableReference) this).receiver).p(str, z, z2, i, i2);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            return a((String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$onNewMagicBandSelected$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {0}, l = {407}, m = "invokeSuspend", n = {"selectedMbp"}, s = {"L$0"}, v = 1)
    static final class l extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<HawkeyeMbpBaseInfoWithPhysicalDevice> $localDevices;
        final /* synthetic */ int $position;
        Object L$0;
        int label;
        final /* synthetic */ o0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, int i, o0 o0Var, Continuation<? super l> continuation) {
            super(2, continuation);
            this.$localDevices = list;
            this.$position = i;
            this.this$0 = o0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.$localDevices, this.$position, this.this$0, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = this.$localDevices.get(this.$position);
                po0.c0 c0Var = this.this$0._bandSelectionFlow;
                String str = this.this$0.guestSwid;
                HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = null;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
                    str = null;
                }
                String str2 = this.this$0.ownerName;
                List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.$localDevices;
                HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData2 = this.this$0.guestAnalyticsData;
                if (hawkeyeGuestAnalyticsData2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
                } else {
                    hawkeyeGuestAnalyticsData = hawkeyeGuestAnalyticsData2;
                }
                HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData = new HawkeyeMbpSelectionDetailsData(hawkeyeMbpBaseInfoWithPhysicalDevice, str, str2, new HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough(list, hawkeyeGuestAnalyticsData.getNumberOfGuests(), this.$position + 1));
                this.L$0 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpBaseInfoWithPhysicalDevice);
                this.label = 1;
                if (c0Var.emit(hawkeyeMbpSelectionDetailsData, this) == coroutine_suspended) {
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
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$processDeviceList$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {1, 1, 2, 2, 2, 2, 2, 2}, l = {298, 317, 327}, m = "invokeSuspend", n = {"mbpImageModels", "defaultMediaPosition", "mbpImageModels", "it", "selectedMbp", "localDevices", "defaultMediaPosition", "$i$a$-also-HawkeyeMagicBandPlusViewModel$processDeviceList$1$2"}, s = {"L$0", "I$0", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel$processDeviceList$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n360#2,7:533\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel$processDeviceList$1\n*L\n310#1:533,7\n*E\n"})
    static final class m extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ zr.b $content;
        final /* synthetic */ List<HawkeyeMbpBaseInfoWithPhysicalDevice> $data;
        final /* synthetic */ String $defaultMbpVid;
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class a extends FunctionReferenceImpl implements Function5<String, Boolean, Boolean, Integer, Integer, String> {
            a(Object obj) {
                super(5, obj, zr.b.class, "getMediaAccessibility", "getMediaAccessibility(Ljava/lang/String;ZZII)Ljava/lang/String;", 0);
            }

            public final String a(String str, boolean z, boolean z2, int i, int i2) {
                Intrinsics.checkNotNullParameter(str, "p0");
                return ((zr.b) ((CallableReference) this).receiver).p(str, z, z2, i, i2);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return a((String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue(), ((Number) obj4).intValue(), ((Number) obj5).intValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, zr.b bVar, String str, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$data = list;
            this.$content = bVar;
            this.$defaultMbpVid = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final TextWithAccessibility b(zr.b bVar, int i, int i2) {
            return bVar.f(i, i2);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o0.this.new m(this.$data, this.$content, this.$defaultMbpVid, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:35:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:44:0x013e  */
        /* JADX WARN: Code duplicated, block: B:45:0x0141  */
        /* JADX WARN: Code duplicated, block: B:47:0x0153  */
        /* JADX WARN: Code duplicated, block: B:50:0x0165  */
        /* JADX WARN: Code duplicated, block: B:51:0x016d  */
        /* JADX WARN: Code duplicated, block: B:55:0x01a5  */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x011c, code lost:
        
            if (r4 == r1) goto L54;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            r0 r0Var;
            List<MagicBandPlusImageModel> listA;
            int iIntValue;
            o0 o0Var;
            Object objF0;
            r0 r0Var2;
            Object objH0;
            tw.g.MagicBandsLoaded magicBandsLoaded;
            o0 o0Var2;
            List list;
            po0.c0 c0Var;
            HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData;
            String str;
            HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData;
            HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData2;
            tw.g.MagicBandsLoaded magicBandsLoaded2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0Var = o0.this._viewState;
                if (this.$data.isEmpty()) {
                    po0.c0 c0Var2 = o0.this._bandSelectionFlow;
                    this.L$0 = r0Var;
                    this.label = 1;
                    if (c0Var2.emit((Object) null, this) != coroutine_suspended) {
                        r0Var2 = r0Var;
                        o0.this.N0(new aw.a.HawkeyeManageMBPAlertMessageInfo(this.$content.s().getText(), null, null, 6, null));
                        objH0 = o0.this.h0(this.$content);
                    }
                } else {
                    o0.this.mbpDevices = this.$data;
                    listA = o0.this.mbpImageModelFactory.a(new HawkeyeMbpImageModelFactoryData(this.$data, new a(this.$content)));
                    String str2 = this.$defaultMbpVid;
                    if (str2 != null) {
                        Iterator<HawkeyeMbpBaseInfoWithPhysicalDevice> it = this.$data.iterator();
                        int i2 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                i2 = -1;
                                break;
                            }
                            if (Intrinsics.areEqual(it.next().c().g(), str2)) {
                                break;
                            }
                            i2++;
                        }
                        Integer numBoxInt = Boxing.boxInt(i2);
                        if (numBoxInt.intValue() < 0) {
                            numBoxInt = null;
                        }
                        if (numBoxInt != null) {
                            iIntValue = numBoxInt.intValue();
                        } else {
                            iIntValue = 0;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    o0.this.selectedPosition = iIntValue;
                    if (o0.this.ownerName.length() == 0) {
                        o0Var = o0.this;
                        this.L$0 = listA;
                        this.L$1 = r0Var;
                        this.L$2 = o0Var;
                        this.I$0 = iIntValue;
                        this.label = 2;
                        objF0 = o0Var.f0(this);
                    } else {
                        o0.O0(o0.this, null, 1, null);
                        final zr.b bVar = this.$content;
                        magicBandsLoaded = new tw.g.MagicBandsLoaded(iIntValue, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.p0
                            public final Object invoke(Object obj2, Object obj3) {
                                return o0.m.b(bVar, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                            }
                        }, listA);
                        o0Var2 = o0.this;
                        list = o0Var2.mbpDevices;
                        if (list != null) {
                            objH0 = magicBandsLoaded;
                            r0Var2 = r0Var;
                        } else {
                            HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) list.get(iIntValue);
                            c0Var = o0Var2._bandSelectionFlow;
                            str = o0Var2.guestSwid;
                            if (str == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
                                str = null;
                            }
                            String str3 = o0Var2.ownerName;
                            hawkeyeGuestAnalyticsData = o0Var2.guestAnalyticsData;
                            if (hawkeyeGuestAnalyticsData == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
                                hawkeyeGuestAnalyticsData2 = null;
                            } else {
                                hawkeyeGuestAnalyticsData2 = hawkeyeGuestAnalyticsData;
                            }
                            hawkeyeMbpSelectionDetailsData = new HawkeyeMbpSelectionDetailsData(hawkeyeMbpBaseInfoWithPhysicalDevice, str, str3, new HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough(list, hawkeyeGuestAnalyticsData2.getNumberOfGuests(), iIntValue + 1));
                            this.L$0 = SpillingKt.nullOutSpilledVariable(listA);
                            this.L$1 = magicBandsLoaded;
                            this.L$2 = SpillingKt.nullOutSpilledVariable(magicBandsLoaded);
                            this.L$3 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpBaseInfoWithPhysicalDevice);
                            this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                            this.L$5 = r0Var;
                            this.I$0 = iIntValue;
                            this.I$1 = 0;
                            this.label = 3;
                            if (c0Var.emit(hawkeyeMbpSelectionDetailsData, this) != coroutine_suspended) {
                                magicBandsLoaded2 = magicBandsLoaded;
                                r0Var2 = r0Var;
                                objH0 = magicBandsLoaded2;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i == 2) {
                    iIntValue = this.I$0;
                    o0 o0Var3 = (o0) this.L$2;
                    r0Var = (r0) this.L$1;
                    listA = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    o0Var = o0Var3;
                    objF0 = obj;
                    o0Var.ownerName = (String) objF0;
                    o0.O0(o0.this, null, 1, null);
                    final zr.b bVar2 = this.$content;
                    magicBandsLoaded = new tw.g.MagicBandsLoaded(iIntValue, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.p0
                        public final Object invoke(Object obj2, Object obj3) {
                            return o0.m.b(bVar2, ((Integer) obj2).intValue(), ((Integer) obj3).intValue());
                        }
                    }, listA);
                    o0Var2 = o0.this;
                    list = o0Var2.mbpDevices;
                    if (list != null) {
                        HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice2 = (HawkeyeMbpBaseInfoWithPhysicalDevice) list.get(iIntValue);
                        c0Var = o0Var2._bandSelectionFlow;
                        str = o0Var2.guestSwid;
                        if (str == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
                            str = null;
                        }
                        String str4 = o0Var2.ownerName;
                        hawkeyeGuestAnalyticsData = o0Var2.guestAnalyticsData;
                        if (hawkeyeGuestAnalyticsData == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
                            hawkeyeGuestAnalyticsData2 = null;
                        } else {
                            hawkeyeGuestAnalyticsData2 = hawkeyeGuestAnalyticsData;
                        }
                        hawkeyeMbpSelectionDetailsData = new HawkeyeMbpSelectionDetailsData(hawkeyeMbpBaseInfoWithPhysicalDevice2, str, str4, new HawkeyeMbpSelectionDetailsData.HawkeyeMbpDetailsAnalyticsPassThrough(list, hawkeyeGuestAnalyticsData2.getNumberOfGuests(), iIntValue + 1));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(listA);
                        this.L$1 = magicBandsLoaded;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(magicBandsLoaded);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(hawkeyeMbpBaseInfoWithPhysicalDevice2);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(list);
                        this.L$5 = r0Var;
                        this.I$0 = iIntValue;
                        this.I$1 = 0;
                        this.label = 3;
                        if (c0Var.emit(hawkeyeMbpSelectionDetailsData, this) != coroutine_suspended) {
                            magicBandsLoaded2 = magicBandsLoaded;
                            r0Var2 = r0Var;
                        }
                        return coroutine_suspended;
                    }
                    objH0 = magicBandsLoaded;
                    r0Var2 = r0Var;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r0Var2 = (r0) this.L$5;
                    magicBandsLoaded2 = (tw.g.MagicBandsLoaded) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                objH0 = magicBandsLoaded2;
            } else {
                r0Var2 = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
                o0.this.N0(new aw.a.HawkeyeManageMBPAlertMessageInfo(this.$content.s().getText(), null, null, 6, null));
                objH0 = o0.this.h0(this.$content);
            }
            r0Var2.setValue(objH0);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.HawkeyeMagicBandPlusViewModel$refreshAvailableMbps$1", f = "HawkeyeMagicBandPlusViewModel.kt", i = {}, l = {263}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeMagicBandPlusViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel$refreshAvailableMbps$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,532:1\n1563#2:533\n1634#2,3:534\n*S KotlinDebug\n*F\n+ 1 HawkeyeMagicBandPlusViewModel.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/media/dlr_mbp/HawkeyeMagicBandPlusViewModel$refreshAvailableMbps$1\n*L\n265#1:533\n265#1:534,3\n*E\n"})
    static final class n extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        n(Continuation<? super n> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o0.this.new n(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = o0.this.headlessApi;
                this.label = 1;
                obj = cVar.j(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result.Success successA = ct.a.a((ju.a) obj);
            if (successA instanceof Result.Success) {
                o0 o0Var = o0.this;
                List list = o0Var.mbpDevices;
                ArrayList arrayList = null;
                if (list != null) {
                    List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = list;
                    o0 o0Var2 = o0.this;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    for (HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice : list2) {
                        arrayList2.add(HawkeyeMbpBaseInfoWithPhysicalDevice.b(hawkeyeMbpBaseInfoWithPhysicalDevice, (HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo) null, o0Var2.findDeviceForVidUseCase.a(hawkeyeMbpBaseInfoWithPhysicalDevice.c().g(), (List) successA.getData()), 1, (Object) null));
                    }
                    arrayList = arrayList2;
                }
                o0Var.mbpDevices = arrayList;
            } else {
                if (!(successA instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                o0.this.crashHelper.recordHandledException(((Result.Failure) successA).getException());
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public o0(@NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.b bVar, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.usecase.a aVar, @NotNull com.disney.wdpro.hawkeye.domain.media.mbp.dlr.usecase.a aVar2, @NotNull com.disney.wdpro.hawkeye.domain.guest.usecase.g gVar, @NotNull fv.c cVar2, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.j jVar, @NotNull uy.a aVar3, @NotNull aw.a aVar4, @NotNull com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.mapper.n nVar, @NotNull hr.b<zr.b> bVar2, @NotNull hr.b<wr.a> bVar3) {
        Intrinsics.checkNotNullParameter(bVar, "singleJobManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(cVar, "headlessApi");
        Intrinsics.checkNotNullParameter(aVar, "findDeviceForVidUseCase");
        Intrinsics.checkNotNullParameter(aVar2, "getMbpPhysicalDevicesUseCase");
        Intrinsics.checkNotNullParameter(gVar, "getGuestNameFromProfileUseCase");
        Intrinsics.checkNotNullParameter(cVar2, "newRelicReporter");
        Intrinsics.checkNotNullParameter(jVar, "mbpImageModelFactory");
        Intrinsics.checkNotNullParameter(aVar3, "deepLinkNavigator");
        Intrinsics.checkNotNullParameter(aVar4, "analyticsHelper");
        Intrinsics.checkNotNullParameter(nVar, "productStatusCompatibilityMapper");
        Intrinsics.checkNotNullParameter(bVar2, "viewContentRepository");
        Intrinsics.checkNotNullParameter(bVar3, "headerScreenContentRepository");
        this.singleJobManager = bVar;
        this.crashHelper = oVar;
        this.headlessApi = cVar;
        this.findDeviceForVidUseCase = aVar;
        this.getMbpPhysicalDevicesUseCase = aVar2;
        this.getGuestNameFromProfileUseCase = gVar;
        this.newRelicReporter = cVar2;
        this.mbpImageModelFactory = jVar;
        this.deepLinkNavigator = aVar3;
        this.analyticsHelper = aVar4;
        this.productStatusCompatibilityMapper = nVar;
        this._viewState = new r0<>();
        this._errorState = new r0<>();
        this._navBarState = new r0<>();
        this._mbpScreenEventsFlow = po0.j0.b(0, 0, (oo0.a) null, 7, (Object) null);
        this._unlinkState = new r0<>();
        this.viewContent = (zr.b) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar2.getContent(), oVar);
        this.headerContent = (wr.a) com.disney.wdpro.ma.support.core.result.ResultKt.getDataOrReportCrashAndNull(bVar3.getContent(), oVar);
        this.ownerName = "";
        this.selectedPosition = -1;
        this.permissionRequestState = ww.a.NOT_CHECKED;
        com.disney.wdpro.hawkeye.ui.hub.manage.media.b.d(bVar, s1.a(this), null, 2, null);
        this._bandSelectionFlow = po0.j0.b(0, 0, (oo0.a) null, 6, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextWithAccessibility B0(o0 o0Var, int i2, int i3) {
        return o0Var.viewContent.f(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I0(zr.b content) {
        MABannerConfig mABannerConfig = new MABannerConfig(content.t().b().a().getText(), content.t().b().b().getText(), new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.e0
            public final Object invoke(Object obj) {
                return o0.J0(this.a, (MABannerAction) obj);
            }
        }), (Throwable) null, 8, (DefaultConstructorMarker) null);
        r0<tw.g> r0Var = this._viewState;
        kr.e eVarA = content.t().a();
        r0Var.setValue(new tw.g.FullScreenError(kr.e.b(eVarA, (TextWithAccessibility) null, wu.a.a(eVarA.c()), 1, (Object) null)));
        this._errorState.setValue(new b.ProductFetchError(mABannerConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J0(o0 o0Var, MABannerAction mABannerAction) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        Intrinsics.checkNotNullParameter(mABannerAction, "it");
        if (mABannerAction instanceof MABannerAction.Retry) {
            o0Var._errorState.setValue(b.c.INSTANCE);
            zr.b bVar = o0Var.viewContent;
            if (bVar != null && bVar.n() != null) {
                o0Var._viewState.setValue(new tw.g.Loading(o0Var.viewContent.n()));
            }
            v0(o0Var, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K0(String defaultMbpVid, List<HawkeyeMbpBaseInfoWithPhysicalDevice> data, zr.b content, kotlinx.coroutines.p0 coroutineScope) {
        fv.c cVar = this.newRelicReporter;
        int size = data.size();
        String str = this.guestSwid;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestSwid");
            str = null;
        }
        cVar.a(size, str);
        if (kotlinx.coroutines.q0.i(coroutineScope)) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new m(data, content, defaultMbpVid, null), 3, (Object) null);
        }
    }

    private final void M0() {
        aw.a aVar = this.analyticsHelper;
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listEmptyList = this.mbpDevices;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        aVar.m(listEmptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N0(aw.a.HawkeyeManageMBPAlertMessageInfo messageInfo) {
        aw.a aVar = this.analyticsHelper;
        HawkeyeGuestAnalyticsData hawkeyeGuestAnalyticsData = this.guestAnalyticsData;
        if (hawkeyeGuestAnalyticsData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guestAnalyticsData");
            hawkeyeGuestAnalyticsData = null;
        }
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listEmptyList = this.mbpDevices;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        aVar.k(hawkeyeGuestAnalyticsData, listEmptyList, messageInfo);
    }

    static /* synthetic */ void O0(o0 o0Var, aw.a.HawkeyeManageMBPAlertMessageInfo hawkeyeManageMBPAlertMessageInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            hawkeyeManageMBPAlertMessageInfo = null;
        }
        o0Var.N0(hawkeyeManageMBPAlertMessageInfo);
    }

    private final void e0() {
        this.mbpList = CollectionsKt.emptyList();
        this.mbpDevices = CollectionsKt.emptyList();
        this.selectedPosition = -1;
        this.defaultMbpVid = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f0(Continuation<? super String> continuation) throws NoWhenBranchMatchedException {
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
        Object objInvoke = fVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            com.disney.wdpro.hawkeye.domain.guest.usecase.g gVar = this.getGuestNameFromProfileUseCase;
            fVar.label = 1;
            objInvoke = gVar.invoke(fVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objInvoke);
        }
        Result.Success success = (Result) objInvoke;
        if (success instanceof Result.Success) {
            return (String) success.getData();
        }
        if (success instanceof Result.Failure) {
            return "";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final tw.g.EmptyState h0(zr.b content) {
        return new tw.g.EmptyState(content.q(), content.r(), content.s());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    private final cv.a j0(wr.a headerContent) {
        String peptasiaText;
        String strA = headerContent.c().a();
        MAAssetType.MAImageAsset mAImageAssetC = headerContent.c().c();
        MAAssetType.MAImageAsset mAImageAsset = mAImageAssetC instanceof MAAssetType.MAImageAsset ? mAImageAssetC : null;
        if (mAImageAsset != null) {
            MAImageAssetType.MAPeptasiaIcon imageType = mAImageAsset.getImageType();
            MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType instanceof MAImageAssetType.MAPeptasiaIcon ? imageType : null;
            peptasiaText = mAPeptasiaIcon != null ? mAPeptasiaIcon.getPeptasiaText() : null;
            if (peptasiaText == null) {
                peptasiaText = "";
            }
        } else {
            peptasiaText = "";
        }
        return new cv.a(strA, peptasiaText, new g(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o0(vw.c cVar, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice, "old");
        return Intrinsics.areEqual(((vw.c.AbstractC0209c.StatusChanged) cVar).getNewProduct().d().b(), hawkeyeMbpBaseInfoWithPhysicalDevice.c().g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMbpBaseInfoWithPhysicalDevice p0(HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice2) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice2, "it");
        return hawkeyeMbpBaseInfoWithPhysicalDevice;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextWithAccessibility q0(o0 o0Var, int i2, int i3) {
        return o0Var.viewContent.f(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0() {
        wr.a.c cVarC;
        mr.a aVarB;
        aw.a aVar = this.analyticsHelper;
        aw.c cVar = aw.c.MAGIC_BAND_PLUS;
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> listEmptyList = this.mbpDevices;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        aVar.c(cVar, true, listEmptyList);
        wr.a aVar2 = this.headerContent;
        if (aVar2 == null || (cVarC = aVar2.c()) == null || (aVarB = cVarC.b()) == null) {
            return;
        }
        this.deepLinkNavigator.a(aVarB, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.f0
            public final Object invoke(Object obj) {
                return o0.t0((DeepLinkNavigationEntry.b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DeepLinkNavigationEntry.b t0(DeepLinkNavigationEntry.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "$this$navigateTo");
        DeepLinkNavigationEntry.b bVarWithAnimations = bVar.withAnimations(new com.disney.wdpro.support.anim.f());
        Intrinsics.checkNotNullExpressionValue(bVarWithAnimations, "withAnimations(...)");
        return bVarWithAnimations;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(String defaultMbpVid) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if (this.viewContent != null) {
            com.disney.wdpro.hawkeye.ui.hub.manage.media.b.b(this.singleJobManager, INITIALIZATION_JOB_TAG, null, new i(defaultMbpVid, null), 2, null);
        } else {
            this._viewState.setValue(tw.g.a.INSTANCE);
            this._errorState.setValue(b.a.INSTANCE);
        }
    }

    static /* synthetic */ void v0(o0 o0Var, String str, int i2, Object obj) throws com.disney.wdpro.hawkeye.ui.hub.manage.media.b.a {
        if ((i2 & 1) != 0) {
            str = null;
        }
        o0Var.u0(str);
    }

    private final void w0(final String unlinkedVid) {
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list;
        List mutableList;
        List<HawkeyeProduct> list2 = this.mbpList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpList");
            list2 = null;
        }
        List mutableList2 = CollectionsKt.toMutableList(list2);
        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.g0
            public final Object invoke(Object obj) {
                return Boolean.valueOf(o0.x0(unlinkedVid, (HawkeyeProduct) obj));
            }
        };
        mutableList2.removeIf(new Predicate() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.h0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return o0.y0(function1, obj);
            }
        });
        this.mbpList = CollectionsKt.toList(mutableList2);
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list3 = this.mbpDevices;
        if (list3 == null || (mutableList = CollectionsKt.toMutableList(list3)) == null) {
            list = null;
        } else {
            final Function1 function2 = new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.i0
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(o0.z0(unlinkedVid, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj));
                }
            };
            mutableList.removeIf(new Predicate() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.j0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return o0.A0(function2, obj);
                }
            });
            list = CollectionsKt.toList(mutableList);
        }
        this.mbpDevices = list;
        List<HawkeyeProduct> list4 = this.mbpList;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mbpList");
            list4 = null;
        }
        if (list4.isEmpty()) {
            e0();
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new j(null), 3, (Object) null);
            zr.b bVar = this.viewContent;
            if (bVar != null) {
                this._viewState.setValue(h0(bVar));
            }
        } else {
            List<HawkeyeMbpBaseInfoWithPhysicalDevice> list5 = this.mbpDevices;
            if (list5 == null) {
                return;
            }
            int size = this.selectedPosition < list5.size() ? this.selectedPosition : list5.size() - 1;
            this.selectedPosition = -1;
            if (this.viewContent != null) {
                this._viewState.setValue(new tw.g.MagicBandsLoaded(size, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.B0(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                    }
                }, this.mbpImageModelFactory.a(new HawkeyeMbpImageModelFactoryData(list5, new k(this.viewContent)))));
                C0(size);
            }
        }
        this._unlinkState.setValue(c.C0054c.INSTANCE);
        M0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x0(String str, HawkeyeProduct hawkeyeProduct) {
        Intrinsics.checkNotNullParameter(hawkeyeProduct, "it");
        return Intrinsics.areEqual(hawkeyeProduct.d().b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y0(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(String str, HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice, "it");
        return Intrinsics.areEqual(hawkeyeMbpBaseInfoWithPhysicalDevice.c().g(), str);
    }

    public final void C0(int position) {
        List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
        if (list == null || this.selectedPosition == position || position >= list.size()) {
            return;
        }
        this.selectedPosition = position;
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new l(list, position, this, null), 3, (Object) null);
    }

    public final void D0(@NotNull Result<Unit> permissionResult) {
        Intrinsics.checkNotNullParameter(permissionResult, "permissionResult");
        this.permissionRequestState = permissionResult instanceof Result.Success ? ww.a.GRANTED : ww.a.DENIED;
        u0(this.defaultMbpVid);
    }

    public final void E0(@NotNull PhotoPassPopupUnlinkMBPResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof PhotoPassPopupUnlinkMBPResult.UnlinkMBPSuccess) {
            w0(((PhotoPassPopupUnlinkMBPResult.UnlinkMBPSuccess) result).getVId());
        } else if (!(result instanceof PhotoPassPopupUnlinkMBPResult.UnlinkMBPFailure)) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void F0() {
        if (this.headerContent != null) {
            this._navBarState.setValue(new d.NavBarAddHeader(j0(this.headerContent)));
        }
    }

    public final void G0() {
        this._navBarState.setValue(d.b.INSTANCE);
    }

    public final void L0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new n(null), 3, (Object) null);
    }

    public final void d0() {
        zr.b bVar = this.viewContent;
        if (bVar == null) {
            return;
        }
        com.disney.wdpro.hawkeye.headless.api.e.c cVarE = this.headlessApi.e();
        if (Intrinsics.areEqual(cVarE, com.disney.wdpro.hawkeye.headless.api.e.b.INSTANCE)) {
            List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
            if (list == null || list.isEmpty()) {
                u0(this.defaultMbpVid);
            }
            this.defaultMbpVid = null;
            return;
        }
        if (cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.a) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new e(null), 3, (Object) null);
        } else {
            if (!(cVarE instanceof com.disney.wdpro.hawkeye.headless.api.e.c)) {
                throw new NoWhenBranchMatchedException();
            }
            this.crashHelper.recordHandledException(cVarE.a());
            I0(bVar);
            this.defaultMbpVid = null;
        }
    }

    @NotNull
    public final po0.h0<HawkeyeMbpSelectionDetailsData> g0() {
        return this._bandSelectionFlow;
    }

    @NotNull
    public final androidx.lifecycle.m0<tw.g> getViewState() {
        return this._viewState;
    }

    @NotNull
    public final androidx.lifecycle.m0<b> i0() {
        return this._errorState;
    }

    @NotNull
    public final po0.h0<ww.b> k0() {
        return this._mbpScreenEventsFlow;
    }

    @NotNull
    public final androidx.lifecycle.m0<d> l0() {
        return this._navBarState;
    }

    @NotNull
    public final androidx.lifecycle.m0<c> m0() {
        return this._unlinkState;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    public final synchronized void n0(@NotNull final vw.c rowEvent) {
        final HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDeviceB;
        Object next;
        try {
            Intrinsics.checkNotNullParameter(rowEvent, "rowEvent");
            if (rowEvent instanceof vw.c.AbstractC0209c.StatusChanged) {
                List<HawkeyeMbpBaseInfoWithPhysicalDevice> list = this.mbpDevices;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((HawkeyeMbpBaseInfoWithPhysicalDevice) next).c().g(), ((vw.c.AbstractC0209c.StatusChanged) rowEvent).getNewProduct().d().b()));
                    HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice = (HawkeyeMbpBaseInfoWithPhysicalDevice) next;
                    if (hawkeyeMbpBaseInfoWithPhysicalDevice != null) {
                        hawkeyeMbpBaseInfoWithPhysicalDeviceB = HawkeyeMbpBaseInfoWithPhysicalDevice.b(hawkeyeMbpBaseInfoWithPhysicalDevice, HawkeyeMbpBaseInfoWithPhysicalDevice.HawkeyeMagicBandPlusBaseInfo.b(hawkeyeMbpBaseInfoWithPhysicalDevice.c(), (String) null, (String) null, (MAAssetType) null, (String) null, this.productStatusCompatibilityMapper.a(((vw.c.AbstractC0209c.StatusChanged) rowEvent).getNewProduct().c()), 15, (Object) null), (zt.b) null, 2, (Object) null);
                    } else {
                        hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
                    }
                } else {
                    hawkeyeMbpBaseInfoWithPhysicalDeviceB = null;
                }
                if (hawkeyeMbpBaseInfoWithPhysicalDeviceB != null && this.viewContent != null) {
                    List<HawkeyeMbpBaseInfoWithPhysicalDevice> list2 = this.mbpDevices;
                    List<HawkeyeMbpBaseInfoWithPhysicalDevice> listUpdate = list2 != null ? update(list2, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.l0
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(o0.o0(rowEvent, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj));
                        }
                    }, new Function1() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.m0
                        public final Object invoke(Object obj) {
                            return o0.p0(hawkeyeMbpBaseInfoWithPhysicalDeviceB, (HawkeyeMbpBaseInfoWithPhysicalDevice) obj);
                        }
                    }) : null;
                    this.mbpDevices = listUpdate;
                    if (listUpdate == null) {
                    } else {
                        this._viewState.setValue(new tw.g.MagicBandsLoaded(this.selectedPosition, new Function2() { // from class: com.disney.wdpro.hawkeye.ui.hub.manage.media.dlr_mbp.n0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.q0(this.a, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                            }
                        }, this.mbpImageModelFactory.a(new HawkeyeMbpImageModelFactoryData(listUpdate, new h(this.viewContent)))));
                    }
                }
            } else if (rowEvent instanceof vw.c.d) {
                vw.c.d dVar = (vw.c.d) rowEvent;
                if (dVar instanceof vw.c.d.UnlinkFailed) {
                    this._unlinkState.setValue(new c.UnlinkProductFailed(((vw.c.d.UnlinkFailed) rowEvent).getBannerConfig()));
                } else if (dVar instanceof vw.c.d.UnlinkInProgress) {
                    this._unlinkState.setValue(new c.UnlinkProductInProgress(TextWithAccessibility.Companion.empty()));
                } else {
                    if (!(dVar instanceof vw.c.d.Unlinked)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    w0(((vw.c.d.Unlinked) rowEvent).getVid());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void onBackPressed() {
        this.analyticsHelper.b();
    }

    public final void r0(@NotNull String swid, @NotNull List<HawkeyeProduct> magicBandList, @NotNull HawkeyeGuestAnalyticsData guestAnalyticsData, @NotNull String defaultMbpVid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(magicBandList, "magicBandList");
        Intrinsics.checkNotNullParameter(guestAnalyticsData, "guestAnalyticsData");
        Intrinsics.checkNotNullParameter(defaultMbpVid, "defaultMbpVid");
        e0();
        if (this.viewContent == null || this.headerContent == null) {
            this._viewState.setValue(tw.g.a.INSTANCE);
            this._errorState.setValue(b.a.INSTANCE);
            return;
        }
        this._navBarState.setValue(new d.NavBarTitleAndHeader(this.headerContent.d(), j0(this.headerContent)));
        this._viewState.setValue(new tw.g.Loading(this.viewContent.n()));
        this.guestAnalyticsData = guestAnalyticsData;
        this.mbpList = magicBandList;
        this.guestSwid = swid;
        this.defaultMbpVid = defaultMbpVid;
    }
}
