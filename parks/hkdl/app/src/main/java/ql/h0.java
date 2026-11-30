package ql;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.q1;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.BaseTLSIdentity;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.analytics.AnalyticsTracker;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.ForbiddenError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.data.datasource.entity.SessionExpiredError;
import com.disney.hkdlcore.data.model.MyExperience;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.MaintenanceUseCase;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.EmptyStatusDisplayModel;
import com.disney.hkdlcore.views.loading.LoadingState;
import com.disney.hkdlprofile.apiHelper.HKDLDAPICallInterface;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdluilib.view.column.ItemStatusRowDisplayModel;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 §\u00012\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010H\u0082@¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0018J\r\u0010\u001b\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0018J\r\u0010\u001c\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0018J\u0015\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0012¢\u0006\u0004\b!\u0010\u0018J\r\u0010\"\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8\u0002X\u0082D¢\u0006\u0006\n\u0004\b3\u00101R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u001c\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001c\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010@R\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0B8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010FR\"\u0010Q\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020O\u0018\u00010N0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010@R%\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020O\u0018\u00010N0B8\u0006¢\u0006\f\n\u0004\bR\u0010D\u001a\u0004\bS\u0010FR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010@R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u001d0B8\u0006¢\u0006\f\n\u0004\bW\u0010D\u001a\u0004\bX\u0010FR\"\u0010[\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020O\u0018\u00010N0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010@R%\u0010^\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020O\u0018\u00010N0B8\u0006¢\u0006\f\n\u0004\b\\\u0010D\u001a\u0004\b]\u0010FR\u001c\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010@R\u001f\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0B8\u0006¢\u0006\f\n\u0004\ba\u0010D\u001a\u0004\bb\u0010FR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010@R\u001d\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00100B8\u0006¢\u0006\f\n\u0004\bf\u0010D\u001a\u0004\bg\u0010FR\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010@R\u001d\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00100B8\u0006¢\u0006\f\n\u0004\bk\u0010D\u001a\u0004\bl\u0010FR\u001c\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010@R\u001f\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0B8\u0006¢\u0006\f\n\u0004\bp\u0010D\u001a\u0004\bq\u0010FR\u001c\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010@R\u001f\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0B8\u0006¢\u0006\f\n\u0004\bu\u0010D\u001a\u0004\bv\u0010FR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010@R\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001d0B8\u0006¢\u0006\f\n\u0004\bz\u0010D\u001a\u0004\b{\u0010FR\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001d0=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010@R\u001f\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u001d0B8\u0006¢\u0006\r\n\u0004\b\u007f\u0010D\u001a\u0005\b\u0080\u0001\u0010FR\u001b\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010@R\u001b\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010@R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0086\u0001R\u001e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0086\u0001R#\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0092\u0001\u0010@R \u0010\u0095\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0086\u0001R%\u0010\u0098\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u008e\u0001\u001a\u0006\b\u0097\u0001\u0010\u0090\u0001R\u001e\u0010\u009a\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0086\u0001R\u001c\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100=8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010@R.\u0010 \u0001\u001a\u0014\u0012\u000f\u0012\r \u009e\u0001*\u0005\u0018\u00010\u009d\u00010\u009d\u00010\u008c\u00018\u0006¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u008e\u0001\u001a\u0006\b \u0001\u0010\u0090\u0001R\u001b\u0010¢\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u008c\u00018F¢\u0006\b\u001a\u0006\b¡\u0001\u0010\u0090\u0001R\u001b\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0\u008c\u00018F¢\u0006\b\u001a\u0006\b£\u0001\u0010\u0090\u0001R\u001b\u0010¦\u0001\u001a\t\u0012\u0004\u0012\u00020\u00120\u008c\u00018F¢\u0006\b\u001a\u0006\b¥\u0001\u0010\u0090\u0001¨\u0006¨\u0001"}, d2 = {"Lql/h0;", "Landroidx/lifecycle/r1;", "Landroid/content/Context;", "applicationContext", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lhl/g;", "fulfillmentUseCaseManager", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "maintenanceUseCase", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "analyticsTracker", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lhl/g;Lcom/disney/hkdlcore/domain/MaintenanceUseCase;Lcom/disney/hkdlcore/analytics/AnalyticsTracker;Lqm/n;)V", C4Constants.LogDomain.DEFAULT, "isFromPullToFresh", C4Constants.LogDomain.DEFAULT, "o0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCompleted", "E0", "D0", "()V", "onLoginSuccess", "F0", "G0", "C0", C4Constants.LogDomain.DEFAULT, MethodChannelParams.ID, "B0", "(Ljava/lang/String;)V", "onPullToRefresh", "retry", "a", "Landroid/content/Context;", "b", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "c", "Lhl/g;", "d", "Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", "e", "Lcom/disney/hkdlcore/analytics/AnalyticsTracker;", "f", "Lqm/n;", C4Constants.LogDomain.DEFAULT, "g", "J", "lastClickTime", "h", "debounceDuration", "Lkotlinx/coroutines/f2;", "i", "Lkotlinx/coroutines/f2;", "pollingJob", C4Constants.LogDomain.DEFAULT, "j", "I", "pollingInterval", "Lln0/d0;", "Lcom/disney/hkdlcore/views/loading/LoadingState;", "k", "Lln0/d0;", "_loadingState", "Lkotlinx/coroutines/flow/StateFlow;", "l", "Lkotlinx/coroutines/flow/StateFlow;", "getLoadingState", "()Lkotlinx/coroutines/flow/StateFlow;", "loadingState", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "m", "_emptyViewState", "n", "getEmptyViewState", "emptyViewState", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "o", "_nonUsedItemList", "p", "q0", "nonUsedItemList", "q", "_nonUsedItemListEmptyText", "r", "r0", "nonUsedItemListEmptyText", "s", "_usedItemList", "t", "x0", "usedItemList", "u", "_toggleUsedItemListLabel", "v", "w0", "toggleUsedItemListLabel", "w", "_isShowUsedItemList", "x", "A0", "isShowUsedItemList", "y", "_isPullToRefreshing", "z", "z0", "isPullToRefreshing", "A", "_prePullToRefreshMessage", "B", "t0", "prePullToRefreshMessage", BaseTLSIdentity.CERT_ATTRIBUTE_COUNTRY, "_postPullToRefreshMessage", "D", "s0", "postPullToRefreshMessage", "E", "_toolbarTitle", "F", "getToolbarTitle", "toolbarTitle", "G", "_usedSectionTitle", "H", "y0", "usedSectionTitle", "_isCallingApi", "_isFirstTimeCallApi", "Lkn0/g;", "K", "Lkn0/g;", "_routeToDetailEvent", BaseTLSIdentity.CERT_ATTRIBUTE_LOCALITY, "_routeToExternalPageEvent", "M", "_routeToLoginEvent", "Lln0/i;", "N", "Lln0/i;", "getRouteToLoginEvent", "()Lln0/i;", "routeToLoginEvent", BaseTLSIdentity.CERT_ATTRIBUTE_ORGANIZATION, "_isLoggingIn", "P", "_routeToMaintenanceEvent", "Q", "getRouteToMaintenanceEvent", "routeToMaintenanceEvent", "R", "_displayErrorBannerEvent", "S", "_isResourceReady", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType", "T", "isResourceUpdated", "u0", "routeToDetailEvent", "v0", "routeToExternalPageEvent", "n0", "displayErrorBannerEvent", "U", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceListingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceListingViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,431:1\n32#2:432\n69#2,2:433\n*S KotlinDebug\n*F\n+ 1 MyExperienceListingViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingViewModel\n*L\n62#1:432\n63#1:433,2\n*E\n"})
public final class h0 extends r1 {

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int V = 8;
    private static final u1.c W;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ln0.d0<String> _prePullToRefreshMessage;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final StateFlow<String> prePullToRefreshMessage;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final ln0.d0<String> _postPullToRefreshMessage;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final StateFlow<String> postPullToRefreshMessage;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ln0.d0<String> _toolbarTitle;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final StateFlow<String> toolbarTitle;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final ln0.d0<String> _usedSectionTitle;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final StateFlow<String> usedSectionTitle;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isCallingApi;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isFirstTimeCallApi;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final kn0.g<String> _routeToDetailEvent;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final kn0.g<String> _routeToExternalPageEvent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final kn0.g<Unit> _routeToLoginEvent;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final ln0.i<Unit> routeToLoginEvent;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isLoggingIn;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final kn0.g<String> _routeToMaintenanceEvent;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ln0.i<String> routeToMaintenanceEvent;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final kn0.g<Unit> _displayErrorBannerEvent;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isResourceReady;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final ln0.i<CommonResourceStatus> isResourceUpdated;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final HKDLCommonResourceManager commonResourceManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final hl.g fulfillmentUseCaseManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MaintenanceUseCase maintenanceUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final AnalyticsTracker analyticsTracker;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final qm.n crashHelper;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long lastClickTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final long debounceDuration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private f2 pollingJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int pollingInterval;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final ln0.d0<LoadingState> _loadingState;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final StateFlow<LoadingState> loadingState;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ln0.d0<EmptyStatus> _emptyViewState;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final StateFlow<EmptyStatus> emptyViewState;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ln0.d0<List<ItemStatusRowDisplayModel>> _nonUsedItemList;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final StateFlow<List<ItemStatusRowDisplayModel>> nonUsedItemList;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final ln0.d0<String> _nonUsedItemListEmptyText;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final StateFlow<String> nonUsedItemListEmptyText;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final ln0.d0<List<ItemStatusRowDisplayModel>> _usedItemList;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final StateFlow<List<ItemStatusRowDisplayModel>> usedItemList;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final ln0.d0<String> _toggleUsedItemListLabel;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final StateFlow<String> toggleUsedItemListLabel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isShowUsedItemList;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final StateFlow<Boolean> isShowUsedItemList;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ln0.d0<Boolean> _isPullToRefreshing;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final StateFlow<Boolean> isPullToRefreshing;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;

        /* JADX INFO: renamed from: ql.h0$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0153a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ h0 k;

            /* JADX INFO: renamed from: ql.h0$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "kotlin.jvm.PlatformType"}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1$1$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0154a extends SuspendLambda implements Function2<CommonResourceStatus, Continuation<? super Unit>, Object> {
                int j;
                /* synthetic */ Object k;
                final /* synthetic */ h0 l;

                /* JADX INFO: renamed from: ql.h0$a$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                public static final /* synthetic */ class C0155a {
                    public static final /* synthetic */ int[] a;

                    static {
                        int[] iArr = new int[CommonResourceStatus.values().length];
                        try {
                            iArr[CommonResourceStatus.failure.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[CommonResourceStatus.success.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[CommonResourceStatus.loading.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0154a(h0 h0Var, Continuation<? super C0154a> continuation) {
                    super(2, continuation);
                    this.l = h0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0154a c0154a = new C0154a(this.l, continuation);
                    c0154a.k = obj;
                    return c0154a;
                }

                public final Object invoke(CommonResourceStatus commonResourceStatus, Continuation<? super Unit> continuation) {
                    return create(commonResourceStatus, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    MyExperience myExperience;
                    Integer pollMyExperiencePerSecond;
                    CommonResourceStatus commonResourceStatus = (CommonResourceStatus) this.k;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.j != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    int i = commonResourceStatus == null ? -1 : C0155a.a[commonResourceStatus.ordinal()];
                    if (i == 1 || i == 2) {
                        this.l._isResourceReady.setValue(Boxing.boxBoolean(true));
                        h0 h0Var = this.l;
                        OnePlatformUiConfig uiConfig = h0Var.fulfillmentUseCaseManager.getUiConfigUseCase().getUiConfig();
                        h0Var.pollingInterval = (uiConfig == null || (myExperience = uiConfig.getMyExperience()) == null || (pollMyExperiencePerSecond = myExperience.getPollMyExperiencePerSecond()) == null) ? 10 : pollMyExperiencePerSecond.intValue();
                        this.l.F0();
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        this.l._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0153a(h0 h0Var, Continuation<? super C0153a> continuation) {
                super(2, continuation);
                this.k = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0153a(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.i<CommonResourceStatus> iVarIsResourceUpdated = this.k.isResourceUpdated();
                    C0154a c0154a = new C0154a(this.k, null);
                    this.j = 1;
                    if (ln0.k.l(iVarIsResourceUpdated, c0154a, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1$2", f = "MyExperienceListingViewModel.kt", i = {}, l = {186}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        @SourceDebugExtension({"SMAP\nMyExperienceListingViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceListingViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingViewModel$1$2\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,431:1\n17#2:432\n19#2:436\n46#3:433\n51#3:435\n105#4:434\n*S KotlinDebug\n*F\n+ 1 MyExperienceListingViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingViewModel$1$2\n*L\n186#1:432\n186#1:436\n186#1:433\n186#1:435\n186#1:434\n*E\n"})
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            final /* synthetic */ h0 k;

            /* JADX INFO: renamed from: ql.h0$a$b$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "it", C4Constants.LogDomain.DEFAULT}, k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1$2$2", f = "MyExperienceListingViewModel.kt", i = {}, l = {187}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class C0156a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
                int j;
                final /* synthetic */ h0 k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0156a(h0 h0Var, Continuation<? super C0156a> continuation) {
                    super(2, continuation);
                    this.k = h0Var;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0156a(this.k, continuation);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.j;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        kn0.g gVar = this.k._routeToMaintenanceEvent;
                        Object value = this.k._toolbarTitle.getValue();
                        this.j = 1;
                        if (gVar.o(value, this) == coroutine_suspended) {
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

                public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
                    return create(Boolean.valueOf(z), continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: renamed from: ql.h0$a$b$b, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lln0/i;", "Lln0/j;", "collector", C4Constants.LogDomain.DEFAULT, "collect", "(Lln0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
            public static final class C0157b implements ln0.i<Boolean> {
                final /* synthetic */ ln0.i a;

                /* JADX INFO: renamed from: ql.h0$a$b$b$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 MyExperienceListingViewModel.kt\ncom/disney/hkdlfulfillment/view/compose/myexperiencelisting/MyExperienceListingViewModel$1$2\n*L\n1#1,49:1\n18#2:50\n19#2:52\n186#3:51\n*E\n"})
                public static final class C0158a<T> implements ln0.j {
                    final /* synthetic */ ln0.j a;

                    /* JADX INFO: renamed from: ql.h0$a$b$b$a$a, reason: collision with other inner class name */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
                    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$1$2$invokeSuspend$$inlined$filter$1$2", f = "MyExperienceListingViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
                    public static final class C0159a extends ContinuationImpl {
                        /* synthetic */ Object j;
                        int k;
                        Object l;
                        Object m;
                        Object o;
                        Object p;
                        int q;

                        public C0159a(Continuation continuation) {
                            super(continuation);
                        }

                        public final Object invokeSuspend(Object obj) {
                            this.j = obj;
                            this.k |= Integer.MIN_VALUE;
                            return C0158a.this.emit(null, this);
                        }
                    }

                    public C0158a(ln0.j jVar) {
                        this.a = jVar;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    public final Object emit(Object obj, Continuation continuation) {
                        C0159a c0159a;
                        if (continuation instanceof C0159a) {
                            c0159a = (C0159a) continuation;
                            int i = c0159a.k;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                c0159a.k = i - Integer.MIN_VALUE;
                            } else {
                                c0159a = new C0159a(continuation);
                            }
                        } else {
                            c0159a = new C0159a(continuation);
                        }
                        Object obj2 = c0159a.j;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = c0159a.k;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            ln0.j jVar = this.a;
                            if (((Boolean) obj).booleanValue()) {
                                c0159a.l = SpillingKt.nullOutSpilledVariable(obj);
                                c0159a.m = SpillingKt.nullOutSpilledVariable(c0159a);
                                c0159a.o = SpillingKt.nullOutSpilledVariable(obj);
                                c0159a.p = SpillingKt.nullOutSpilledVariable(jVar);
                                c0159a.q = 0;
                                c0159a.k = 1;
                                if (jVar.emit(obj, c0159a) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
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

                public C0157b(ln0.i iVar) {
                    this.a = iVar;
                }

                public Object collect(ln0.j jVar, Continuation continuation) {
                    Object objCollect = this.a.collect(new C0158a(jVar), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(h0 h0Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.k = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.k, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    C0157b c0157b = new C0157b(this.k.maintenanceUseCase.isFulfillmentMaintenance());
                    C0156a c0156a = new C0156a(this.k, null);
                    this.j = 1;
                    if (ln0.k.l(c0157b, c0156a, this) == coroutine_suspended) {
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

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = h0.this.new a(continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.k;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
            h0.this._toolbarTitle.setValue(h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.title.listing_nav_bar.text"));
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new C0153a(h0.this, null), 3, (Object) null);
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new b(h0.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ql.h0$b, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lql/h0$b;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "a", "()Landroidx/lifecycle/u1$c;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c a() {
            return h0.W;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$getMyExperienceDisplayList$2", f = "MyExperienceListingViewModel.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5}, l = {299, 305, 309, 373, 380, 405}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceListingViewModel$getMyExperienceDisplayList$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceListingViewModel$getMyExperienceDisplayList$2$1", "$this$withContext", "$this$invokeSuspend_u24lambda_u240", "nonUsedItemList", "$i$a$-runCatching-MyExperienceListingViewModel$getMyExperienceDisplayList$2$1", "$this$withContext", "it", "customError", "$i$a$-onFailure-MyExperienceListingViewModel$getMyExperienceDisplayList$2$2", "$this$withContext", "it", "customError", "$i$a$-onFailure-MyExperienceListingViewModel$getMyExperienceDisplayList$2$2", "$this$withContext", "it", "customError", "$i$a$-onFailure-MyExperienceListingViewModel$getMyExperienceDisplayList$2$2"}, s = {"L$0", "L$2", "I$0", "L$0", "L$2", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0"}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        Object k;
        Object l;
        int m;
        int n;
        private /* synthetic */ Object o;
        final /* synthetic */ boolean q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(boolean z, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = h0.this.new c(this.q, continuation);
            cVar.o = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:33:0x0113  */
        /* JADX WARN: Code duplicated, block: B:34:0x0115  */
        /* JADX WARN: Code duplicated, block: B:37:0x011e A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:40:0x014d  */
        /* JADX WARN: Code duplicated, block: B:41:0x014f A[Catch: all -> 0x0040, PHI: r0 r9 r11
  0x014f: PHI (r0v55 java.lang.Object) = (r0v53 java.lang.Object), (r0v72 java.lang.Object) binds: [B:39:0x014b, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x014f: PHI (r9v17 ql.h0) = (r9v13 ql.h0), (r9v22 ql.h0) binds: [B:39:0x014b, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x014f: PHI (r11v20 java.util.List) = (r11v16 java.util.List), (r11v25 java.util.List) binds: [B:39:0x014b, B:9:0x003b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:43:0x0153 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x018a A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0192 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01a2 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01b1 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:55:0x01df A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {all -> 0x0040, blocks: (B:8:0x0038, B:41:0x014f, B:43:0x0153, B:44:0x0157, B:46:0x018a, B:53:0x01bf, B:55:0x01df, B:49:0x0192, B:51:0x01a2, B:52:0x01b1, B:13:0x004f, B:35:0x011a, B:37:0x011e, B:38:0x0122, B:16:0x0063, B:31:0x00ee, B:24:0x0093, B:26:0x00b0, B:27:0x00b9), top: B:109:0x0014 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x020f  */
        /* JADX WARN: Code duplicated, block: B:63:0x0222 A[Catch: all -> 0x020d, TryCatch #1 {all -> 0x020d, blocks: (B:57:0x0200, B:61:0x0212, B:63:0x0222, B:64:0x0229, B:65:0x0236), top: B:111:0x0200 }] */
        /* JADX WARN: Code duplicated, block: B:64:0x0229 A[Catch: all -> 0x020d, TryCatch #1 {all -> 0x020d, blocks: (B:57:0x0200, B:61:0x0212, B:63:0x0222, B:64:0x0229, B:65:0x0236), top: B:111:0x0200 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x024b  */
        /* JADX WARN: Code duplicated, block: B:71:0x0252  */
        /* JADX WARN: Code duplicated, block: B:72:0x0256  */
        /* JADX WARN: Code duplicated, block: B:74:0x0259  */
        /* JADX WARN: Code duplicated, block: B:75:0x026f  */
        /* JADX WARN: Code duplicated, block: B:77:0x0276  */
        /* JADX WARN: Code duplicated, block: B:78:0x027a  */
        /* JADX WARN: Code duplicated, block: B:81:0x027f  */
        /* JADX WARN: Code duplicated, block: B:84:0x02b3  */
        /* JADX WARN: Code duplicated, block: B:86:0x02b7  */
        /* JADX WARN: Code restructure failed: missing block: B:100:0x036a, code lost:
        
            if (r4.o(r5, r18) == r3) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x03a3, code lost:
        
            if (r4.o(r5, r18) == r3) goto L104;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x02af, code lost:
        
            if (r4.o(r5, r18) == r3) goto L104;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            boolean z;
            Object obj2;
            h0 h0Var;
            Throwable th;
            CancellationException cancellationException;
            CustomError customError;
            h0 h0Var2;
            p0 p0Var;
            int i;
            Object objI;
            p0 p0Var2;
            h0 h0Var3;
            List listEmptyList;
            Object objK;
            List listEmptyList2;
            List list;
            String strA;
            EmptyStatus emptyStatus;
            p0 p0Var3 = (p0) this.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.n) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        if (((Boolean) h0.this._isCallingApi.getValue()).booleanValue() || ((Boolean) h0.this._isLoggingIn.getValue()).booleanValue()) {
                            return Unit.INSTANCE;
                        }
                        h0Var2 = h0.this;
                        Result.Companion companion = Result.Companion;
                        h0Var2._isCallingApi.setValue(Boxing.boxBoolean(true));
                        if (((Boolean) h0Var2._isFirstTimeCallApi.getValue()).booleanValue()) {
                            h0Var2._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                        }
                        h0Var2._usedSectionTitle.setValue(ViewKt.localize(h0Var2.applicationContext, "my_exp.title.used.text"));
                        il.o myExperienceUseCase = h0Var2.fulfillmentUseCaseManager.getMyExperienceUseCase();
                        this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = h0Var2;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.m = 0;
                        this.n = 1;
                        if (myExperienceUseCase.m(this) != coroutine_suspended) {
                            p0Var = p0Var3;
                            i = 0;
                            il.o myExperienceUseCase2 = h0Var2.fulfillmentUseCaseManager.getMyExperienceUseCase();
                            HKDLCommonResourceManager hKDLCommonResourceManager = h0Var2.commonResourceManager;
                            this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.j = h0Var2;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.m = i;
                            this.n = 2;
                            objI = myExperienceUseCase2.i(hKDLCommonResourceManager, this);
                            if (objI == coroutine_suspended) {
                                h0 h0Var4 = h0Var2;
                                p0Var2 = p0Var;
                                h0Var3 = h0Var4;
                                listEmptyList = (List) objI;
                                if (listEmptyList == null) {
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                il.o myExperienceUseCase3 = h0Var3.fulfillmentUseCaseManager.getMyExperienceUseCase();
                                int size = listEmptyList.size();
                                HKDLCommonResourceManager hKDLCommonResourceManager2 = h0Var3.commonResourceManager;
                                this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                this.j = h0Var3;
                                this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                                this.l = listEmptyList;
                                this.m = i;
                                this.n = 3;
                                objK = myExperienceUseCase3.k(size, hKDLCommonResourceManager2, this);
                                if (objK != coroutine_suspended) {
                                    listEmptyList2 = (List) objK;
                                    if (listEmptyList2 == null) {
                                        listEmptyList2 = CollectionsKt.emptyList();
                                    }
                                    h0Var3._nonUsedItemList.setValue(listEmptyList);
                                    h0Var3._nonUsedItemListEmptyText.setValue(h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.label.no_available_items.text"));
                                    h0Var3._usedItemList.setValue(listEmptyList2);
                                    ln0.d0 d0Var = h0Var3._toggleUsedItemListLabel;
                                    list = (List) h0Var3._usedItemList.getValue();
                                    if (list == null && list.isEmpty()) {
                                        strA = null;
                                    } else if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                        strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                                    } else {
                                        strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                                    }
                                    d0Var.setValue(strA);
                                    h0Var3._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                                    ln0.d0 d0Var2 = h0Var3._emptyViewState;
                                    if (CollectionsKt.plus(listEmptyList, listEmptyList2).isEmpty()) {
                                        emptyStatus = EmptyStatus.FoodOrderListEmpty;
                                        String lowerCase = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
                                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                        z = false;
                                        try {
                                            emptyStatus.setDisplayModel(new EmptyStatusDisplayModel(kl.a.b(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM_EMPTY_LISTING, null, lowerCase, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_TITLE, null, lowerCase, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_DESCRIPTION, null, lowerCase, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_EMPTY_LISTING, null, lowerCase, 1, null)));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Result.Companion companion2 = Result.Companion;
                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                        }
                                    } else {
                                        z = false;
                                        emptyStatus = null;
                                    }
                                    d0Var2.setValue(emptyStatus);
                                    h0Var3.D0();
                                    if (kl.b.a(h0Var3.applicationContext)) {
                                        throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                    }
                                    obj2 = Result.constructor-impl(Unit.INSTANCE);
                                    h0Var = h0.this;
                                    boolean z2 = this.q;
                                    th = Result.exceptionOrNull-impl(obj2);
                                    if (th != null) {
                                        th.getLocalizedMessage();
                                        if (th instanceof CancellationException) {
                                            cancellationException = (CancellationException) th;
                                        } else {
                                            cancellationException = null;
                                        }
                                        if (cancellationException != null) {
                                            h0Var.D0();
                                            if (th instanceof CustomError) {
                                                customError = (CustomError) th;
                                            } else {
                                                customError = null;
                                            }
                                            if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                kn0.g gVar = h0Var._routeToLoginEvent;
                                                Unit unit = Unit.INSTANCE;
                                                this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.j = obj2;
                                                this.k = SpillingKt.nullOutSpilledVariable(th);
                                                this.l = SpillingKt.nullOutSpilledVariable(customError);
                                                this.m = z ? 1 : 0;
                                                this.n = 4;
                                            } else if (!(customError instanceof SessionExpiredError) || (customError instanceof ForbiddenError)) {
                                                HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                                h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                                kn0.g gVar2 = h0Var._routeToLoginEvent;
                                                Unit unit2 = Unit.INSTANCE;
                                                this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.j = obj2;
                                                this.k = SpillingKt.nullOutSpilledVariable(th);
                                                this.l = SpillingKt.nullOutSpilledVariable(customError);
                                                this.m = 0;
                                                this.n = 5;
                                            } else if (customError instanceof NotFoundError) {
                                                h0Var._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                                                ln0.d0 d0Var3 = h0Var._emptyViewState;
                                                EmptyStatus emptyStatus2 = EmptyStatus.FoodOrderListEmpty;
                                                String lowerCase2 = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
                                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                                emptyStatus2.setDisplayModel(new EmptyStatusDisplayModel(kl.a.b(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM_EMPTY_LISTING, null, lowerCase2, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_TITLE, null, lowerCase2, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_DESCRIPTION, null, lowerCase2, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_EMPTY_LISTING, null, lowerCase2, 1, null)));
                                                d0Var3.setValue(emptyStatus2);
                                            } else if (((Boolean) h0Var._isFirstTimeCallApi.getValue()).booleanValue()) {
                                                h0Var._emptyViewState.setValue(EmptyStatus.SystemError);
                                                h0Var.crashHelper.recordHandledException(new Exception("unexpected error : " + (customError != null ? customError.getLocalizedMessage() : null) + " \n first in my experience listing page and cannot call api"));
                                            } else if (z2) {
                                                kn0.g gVar3 = h0Var._displayErrorBannerEvent;
                                                Unit unit3 = Unit.INSTANCE;
                                                this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                                this.j = obj2;
                                                this.k = SpillingKt.nullOutSpilledVariable(th);
                                                this.l = SpillingKt.nullOutSpilledVariable(customError);
                                                this.m = 0;
                                                this.n = 6;
                                            }
                                        } else {
                                            h0Var._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                                            h0Var._isCallingApi.setValue(Boxing.boxBoolean(z));
                                        }
                                        break;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 1:
                        i = this.m;
                        p0Var = (p0) this.k;
                        h0Var2 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        il.o myExperienceUseCase4 = h0Var2.fulfillmentUseCaseManager.getMyExperienceUseCase();
                        HKDLCommonResourceManager hKDLCommonResourceManager3 = h0Var2.commonResourceManager;
                        this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = h0Var2;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.m = i;
                        this.n = 2;
                        objI = myExperienceUseCase4.i(hKDLCommonResourceManager3, this);
                        if (objI == coroutine_suspended) {
                            h0 h0Var5 = h0Var2;
                            p0Var2 = p0Var;
                            h0Var3 = h0Var5;
                            listEmptyList = (List) objI;
                            if (listEmptyList == null) {
                                listEmptyList = CollectionsKt.emptyList();
                            }
                            il.o myExperienceUseCase5 = h0Var3.fulfillmentUseCaseManager.getMyExperienceUseCase();
                            int size2 = listEmptyList.size();
                            HKDLCommonResourceManager hKDLCommonResourceManager4 = h0Var3.commonResourceManager;
                            this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                            this.j = h0Var3;
                            this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                            this.l = listEmptyList;
                            this.m = i;
                            this.n = 3;
                            objK = myExperienceUseCase5.k(size2, hKDLCommonResourceManager4, this);
                            if (objK != coroutine_suspended) {
                                listEmptyList2 = (List) objK;
                                if (listEmptyList2 == null) {
                                    listEmptyList2 = CollectionsKt.emptyList();
                                }
                                h0Var3._nonUsedItemList.setValue(listEmptyList);
                                h0Var3._nonUsedItemListEmptyText.setValue(h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.label.no_available_items.text"));
                                h0Var3._usedItemList.setValue(listEmptyList2);
                                ln0.d0 d0Var4 = h0Var3._toggleUsedItemListLabel;
                                list = (List) h0Var3._usedItemList.getValue();
                                if (list == null) {
                                    if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                        strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                                    } else {
                                        strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                                    }
                                } else if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                    strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                                } else {
                                    strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                                }
                                d0Var4.setValue(strA);
                                h0Var3._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                                ln0.d0 d0Var5 = h0Var3._emptyViewState;
                                if (CollectionsKt.plus(listEmptyList, listEmptyList2).isEmpty()) {
                                    emptyStatus = EmptyStatus.FoodOrderListEmpty;
                                    String lowerCase3 = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                                    z = false;
                                    emptyStatus.setDisplayModel(new EmptyStatusDisplayModel(kl.a.b(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM_EMPTY_LISTING, null, lowerCase3, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_TITLE, null, lowerCase3, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_DESCRIPTION, null, lowerCase3, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_EMPTY_LISTING, null, lowerCase3, 1, null)));
                                } else {
                                    z = false;
                                    emptyStatus = null;
                                }
                                d0Var5.setValue(emptyStatus);
                                h0Var3.D0();
                                if (kl.b.a(h0Var3.applicationContext)) {
                                    throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                                }
                                obj2 = Result.constructor-impl(Unit.INSTANCE);
                                h0Var = h0.this;
                                boolean z3 = this.q;
                                th = Result.exceptionOrNull-impl(obj2);
                                if (th != null) {
                                    th.getLocalizedMessage();
                                    if (th instanceof CancellationException) {
                                        cancellationException = (CancellationException) th;
                                    } else {
                                        cancellationException = null;
                                    }
                                    if (cancellationException != null) {
                                        h0Var.D0();
                                        if (th instanceof CustomError) {
                                            customError = (CustomError) th;
                                        } else {
                                            customError = null;
                                        }
                                        if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                            if (!(customError instanceof SessionExpiredError)) {
                                            }
                                            HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                            kn0.g gVar4 = h0Var._routeToLoginEvent;
                                            Unit unit4 = Unit.INSTANCE;
                                            this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.j = obj2;
                                            this.k = SpillingKt.nullOutSpilledVariable(th);
                                            this.l = SpillingKt.nullOutSpilledVariable(customError);
                                            this.m = 0;
                                            this.n = 5;
                                        } else {
                                            h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                            kn0.g gVar5 = h0Var._routeToLoginEvent;
                                            Unit unit5 = Unit.INSTANCE;
                                            this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                            this.j = obj2;
                                            this.k = SpillingKt.nullOutSpilledVariable(th);
                                            this.l = SpillingKt.nullOutSpilledVariable(customError);
                                            this.m = z ? 1 : 0;
                                            this.n = 4;
                                        }
                                    } else {
                                        h0Var._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                                        h0Var._isCallingApi.setValue(Boxing.boxBoolean(z));
                                    }
                                    break;
                                }
                                return Unit.INSTANCE;
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        i = this.m;
                        p0 p0Var4 = (p0) this.k;
                        h0 h0Var6 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        p0Var2 = p0Var4;
                        h0Var3 = h0Var6;
                        objI = obj;
                        listEmptyList = (List) objI;
                        if (listEmptyList == null) {
                            listEmptyList = CollectionsKt.emptyList();
                        }
                        il.o myExperienceUseCase6 = h0Var3.fulfillmentUseCaseManager.getMyExperienceUseCase();
                        int size3 = listEmptyList.size();
                        HKDLCommonResourceManager hKDLCommonResourceManager5 = h0Var3.commonResourceManager;
                        this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                        this.j = h0Var3;
                        this.k = SpillingKt.nullOutSpilledVariable(p0Var2);
                        this.l = listEmptyList;
                        this.m = i;
                        this.n = 3;
                        objK = myExperienceUseCase6.k(size3, hKDLCommonResourceManager5, this);
                        if (objK != coroutine_suspended) {
                            listEmptyList2 = (List) objK;
                            if (listEmptyList2 == null) {
                                listEmptyList2 = CollectionsKt.emptyList();
                            }
                            h0Var3._nonUsedItemList.setValue(listEmptyList);
                            h0Var3._nonUsedItemListEmptyText.setValue(h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.label.no_available_items.text"));
                            h0Var3._usedItemList.setValue(listEmptyList2);
                            ln0.d0 d0Var6 = h0Var3._toggleUsedItemListLabel;
                            list = (List) h0Var3._usedItemList.getValue();
                            if (list == null) {
                                if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                    strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                                } else {
                                    strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                                }
                            } else if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                            } else {
                                strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                            }
                            d0Var6.setValue(strA);
                            h0Var3._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                            ln0.d0 d0Var7 = h0Var3._emptyViewState;
                            if (CollectionsKt.plus(listEmptyList, listEmptyList2).isEmpty()) {
                                emptyStatus = EmptyStatus.FoodOrderListEmpty;
                                String lowerCase4 = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                                z = false;
                                emptyStatus.setDisplayModel(new EmptyStatusDisplayModel(kl.a.b(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM_EMPTY_LISTING, null, lowerCase4, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_TITLE, null, lowerCase4, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_DESCRIPTION, null, lowerCase4, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_EMPTY_LISTING, null, lowerCase4, 1, null)));
                            } else {
                                z = false;
                                emptyStatus = null;
                            }
                            d0Var7.setValue(emptyStatus);
                            h0Var3.D0();
                            if (kl.b.a(h0Var3.applicationContext)) {
                                throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                            }
                            obj2 = Result.constructor-impl(Unit.INSTANCE);
                            h0Var = h0.this;
                            boolean z4 = this.q;
                            th = Result.exceptionOrNull-impl(obj2);
                            if (th != null) {
                                th.getLocalizedMessage();
                                if (th instanceof CancellationException) {
                                    cancellationException = (CancellationException) th;
                                } else {
                                    cancellationException = null;
                                }
                                if (cancellationException != null) {
                                    h0Var.D0();
                                    if (th instanceof CustomError) {
                                        customError = (CustomError) th;
                                    } else {
                                        customError = null;
                                    }
                                    if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                        if (!(customError instanceof SessionExpiredError)) {
                                        }
                                        HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        kn0.g gVar6 = h0Var._routeToLoginEvent;
                                        Unit unit6 = Unit.INSTANCE;
                                        this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.j = obj2;
                                        this.k = SpillingKt.nullOutSpilledVariable(th);
                                        this.l = SpillingKt.nullOutSpilledVariable(customError);
                                        this.m = 0;
                                        this.n = 5;
                                    } else {
                                        h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                        kn0.g gVar7 = h0Var._routeToLoginEvent;
                                        Unit unit7 = Unit.INSTANCE;
                                        this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                        this.j = obj2;
                                        this.k = SpillingKt.nullOutSpilledVariable(th);
                                        this.l = SpillingKt.nullOutSpilledVariable(customError);
                                        this.m = z ? 1 : 0;
                                        this.n = 4;
                                    }
                                } else {
                                    h0Var._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                                    h0Var._isCallingApi.setValue(Boxing.boxBoolean(z));
                                }
                                break;
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 3:
                        List list2 = (List) this.l;
                        h0Var3 = (h0) this.j;
                        ResultKt.throwOnFailure(obj);
                        listEmptyList = list2;
                        objK = obj;
                        listEmptyList2 = (List) objK;
                        if (listEmptyList2 == null) {
                            listEmptyList2 = CollectionsKt.emptyList();
                        }
                        h0Var3._nonUsedItemList.setValue(listEmptyList);
                        h0Var3._nonUsedItemListEmptyText.setValue(h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.label.no_available_items.text"));
                        h0Var3._usedItemList.setValue(listEmptyList2);
                        ln0.d0 d0Var8 = h0Var3._toggleUsedItemListLabel;
                        list = (List) h0Var3._usedItemList.getValue();
                        if (list == null) {
                            if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                                strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                            } else {
                                strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                            }
                        } else if (((Boolean) h0Var3._isShowUsedItemList.getValue()).booleanValue()) {
                            strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text");
                        } else {
                            strA = h0Var3.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text");
                        }
                        d0Var8.setValue(strA);
                        h0Var3._isFirstTimeCallApi.setValue(Boxing.boxBoolean(false));
                        ln0.d0 d0Var9 = h0Var3._emptyViewState;
                        if (CollectionsKt.plus(listEmptyList, listEmptyList2).isEmpty()) {
                            emptyStatus = EmptyStatus.FoodOrderListEmpty;
                            String lowerCase5 = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                            z = false;
                            emptyStatus.setDisplayModel(new EmptyStatusDisplayModel(kl.a.b(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM_EMPTY_LISTING, null, lowerCase5, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_TITLE, null, lowerCase5, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_EMPTY_LISTING_DESCRIPTION, null, lowerCase5, 1, null), kl.a.b(bl.a.MY_EXP_TEMPLATE_BTN_LISTING_ITEM_EMPTY_LISTING, null, lowerCase5, 1, null)));
                        } else {
                            z = false;
                            emptyStatus = null;
                        }
                        d0Var9.setValue(emptyStatus);
                        h0Var3.D0();
                        if (kl.b.a(h0Var3.applicationContext)) {
                            throw new GenericError(null, null, "Network is unavailable", null, 11, null);
                        }
                        obj2 = Result.constructor-impl(Unit.INSTANCE);
                        h0Var = h0.this;
                        boolean z5 = this.q;
                        th = Result.exceptionOrNull-impl(obj2);
                        if (th != null) {
                            th.getLocalizedMessage();
                            if (th instanceof CancellationException) {
                                cancellationException = (CancellationException) th;
                            } else {
                                cancellationException = null;
                            }
                            if (cancellationException != null) {
                                h0Var.D0();
                                if (th instanceof CustomError) {
                                    customError = (CustomError) th;
                                } else {
                                    customError = null;
                                }
                                if (!(customError instanceof A2SAccessTokenNotFoundError)) {
                                    if (!(customError instanceof SessionExpiredError)) {
                                    }
                                    HKDLProfileUtils.signOut(h0Var.applicationContext, (HKDLDAPICallInterface) null);
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    kn0.g gVar8 = h0Var._routeToLoginEvent;
                                    Unit unit8 = Unit.INSTANCE;
                                    this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.j = obj2;
                                    this.k = SpillingKt.nullOutSpilledVariable(th);
                                    this.l = SpillingKt.nullOutSpilledVariable(customError);
                                    this.m = 0;
                                    this.n = 5;
                                } else {
                                    h0Var._isLoggingIn.setValue(Boxing.boxBoolean(true));
                                    kn0.g gVar9 = h0Var._routeToLoginEvent;
                                    Unit unit9 = Unit.INSTANCE;
                                    this.o = SpillingKt.nullOutSpilledVariable(p0Var3);
                                    this.j = obj2;
                                    this.k = SpillingKt.nullOutSpilledVariable(th);
                                    this.l = SpillingKt.nullOutSpilledVariable(customError);
                                    this.m = z ? 1 : 0;
                                    this.n = 4;
                                }
                            } else {
                                h0Var._loadingState.setValue(LoadingState.FullScreenLoadingEnableToolbar.INSTANCE);
                                h0Var._isCallingApi.setValue(Boxing.boxBoolean(z));
                            }
                            break;
                        }
                        return Unit.INSTANCE;
                    case 4:
                    case 5:
                    case 6:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
                z = false;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$onClickItem$1", f = "MyExperienceListingViewModel.kt", i = {0, 0, 0, 0}, l = {244}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyExperienceListingViewModel$onClickItem$1$1", "currentTime"}, s = {"L$0", "L$1", "I$0", "J$0"}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        long l;
        int m;
        private /* synthetic */ Object n;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Continuation<? super d> continuation) {
            super(2, continuation);
            this.p = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = h0.this.new d(this.p, continuation);
            dVar.n = obj;
            return dVar;
        }

        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.n;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.m;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0 h0Var = h0.this;
                    String str = this.p;
                    Result.Companion companion = Result.Companion;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - h0Var.lastClickTime >= h0Var.debounceDuration) {
                        h0Var.lastClickTime = jCurrentTimeMillis;
                        if (!StringsKt.isBlank(str)) {
                            kn0.g gVar = h0Var._routeToDetailEvent;
                            this.n = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.j = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.k = 0;
                            this.l = jCurrentTimeMillis;
                            this.m = 1;
                            if (gVar.o(str, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$onClickToggleUsedItemLabel$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._isShowUsedItemList.setValue(Boxing.boxBoolean(!((Boolean) h0.this.A0().getValue()).booleanValue()));
            h0.this._toggleUsedItemListLabel.setValue(((Boolean) h0.this._isShowUsedItemList.getValue()).booleanValue() ? h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.hide_used.text") : h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.show_used.text"));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$onLoginSuccess$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this._isLoggingIn.setValue(Boxing.boxBoolean(false));
            h0.this._isFirstTimeCallApi.setValue(Boxing.boxBoolean(true));
            h0.this.F0();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$onPullToRefresh$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {255, 256, 257, 258}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class g extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new g(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0073  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
        
            if (kotlinx.coroutines.z0.b(2000, r7) == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) h0.this._isPullToRefreshing.getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                h0.this._isPullToRefreshing.setValue(Boxing.boxBoolean(true));
                h0 h0Var2 = h0.this;
                this.j = 1;
                if (h0Var2.E0(false, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    h0Var = h0.this;
                    this.j = 3;
                    if (h0Var.E0(true, this) != coroutine_suspended) {
                        this.j = 4;
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    this.j = 4;
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            }
            h0.this._isPullToRefreshing.setValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
            h0 h0Var3 = h0.this;
            this.j = 2;
            if (h0Var3.o0(true, this) != coroutine_suspended) {
                h0Var = h0.this;
                this.j = 3;
                if (h0Var.E0(true, this) != coroutine_suspended) {
                    this.j = 4;
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$retry$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {267, 274}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class h extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[EmptyStatus.values().length];
                try {
                    iArr[EmptyStatus.FoodOrderListEmpty.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EmptyStatus.SystemError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                a = iArr;
            }
        }

        h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new h(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
        
            if (ql.h0.p0(r5, false, r4, 1, null) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0070, code lost:
        
            if (r5.o(r1, r4) == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0072, code lost:
        
            return r0;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EmptyStatus emptyStatus = (EmptyStatus) h0.this._emptyViewState.getValue();
                int i2 = emptyStatus == null ? -1 : a.a[emptyStatus.ordinal()];
                if (i2 == 1) {
                    kn0.g gVar = h0.this._routeToExternalPageEvent;
                    String strA = h0.this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.cta.empty.url");
                    this.j = 1;
                } else if (i2 == 2) {
                    h0.this._isFirstTimeCallApi.setValue(Boxing.boxBoolean(true));
                    h0 h0Var = h0.this;
                    this.j = 2;
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel", f = "MyExperienceListingViewModel.kt", i = {0}, l = {C4Constants.HttpError.IM_A_TEAPOT}, m = "setPollToFreshMessage", n = {"isCompleted"}, s = {"Z$0"}, v = 1)
    static final class i extends ContinuationImpl {
        boolean j;
        Object k;
        /* synthetic */ Object l;
        int n;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return h0.this.E0(false, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$startPolling$1", f = "MyExperienceListingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.view.compose.myexperiencelisting.MyExperienceListingViewModel$startPolling$1$1", f = "MyExperienceListingViewModel.kt", i = {0, 1}, l = {209, 210}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ h0 l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(h0 h0Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = h0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, continuation);
                aVar.k = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0022  */
            /* JADX WARN: Code duplicated, block: B:13:0x0028  */
            /* JADX WARN: Code duplicated, block: B:16:0x0037  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0048 -> B:11:0x0022). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    java.lang.Object r0 = r7.k
                    kotlinx.coroutines.p0 r0 = (kotlinx.coroutines.p0) r0
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r7.j
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L1f
                    if (r2 == r4) goto L1b
                    if (r2 != r3) goto L13
                    goto L1f
                L13:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L1b:
                    kotlin.ResultKt.throwOnFailure(r8)
                    goto L37
                L1f:
                    kotlin.ResultKt.throwOnFailure(r8)
                L22:
                    boolean r8 = kotlinx.coroutines.q0.i(r0)
                    if (r8 == 0) goto L4b
                    ql.h0 r8 = r7.l
                    r7.k = r0
                    r7.j = r4
                    r2 = 0
                    r5 = 0
                    java.lang.Object r8 = ql.h0.p0(r8, r2, r7, r4, r5)
                    if (r8 != r1) goto L37
                    goto L4a
                L37:
                    ql.h0 r8 = r7.l
                    int r8 = ql.h0.O(r8)
                    int r8 = r8 * 1000
                    long r5 = (long) r8
                    r7.k = r0
                    r7.j = r3
                    java.lang.Object r8 = kotlinx.coroutines.z0.b(r5, r7)
                    if (r8 != r1) goto L22
                L4a:
                    return r1
                L4b:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: ql.h0.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return h0.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            h0.this.G0();
            h0 h0Var = h0.this;
            h0Var.pollingJob = kotlinx.coroutines.i.d(s1.a(h0Var), (CoroutineContext) null, (r0) null, new a(h0.this, null), 3, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(h0.class), new Function1() { // from class: ql.g0
            public final Object invoke(Object obj) {
                return h0.F((t5.a) obj);
            }
        });
        W = cVar.b();
    }

    public h0(Context context, HKDLCommonResourceManager hKDLCommonResourceManager, hl.g gVar, MaintenanceUseCase maintenanceUseCase, AnalyticsTracker analyticsTracker, qm.n nVar) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(gVar, "fulfillmentUseCaseManager");
        Intrinsics.checkNotNullParameter(maintenanceUseCase, "maintenanceUseCase");
        Intrinsics.checkNotNullParameter(analyticsTracker, "analyticsTracker");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.applicationContext = context;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.fulfillmentUseCaseManager = gVar;
        this.maintenanceUseCase = maintenanceUseCase;
        this.analyticsTracker = analyticsTracker;
        this.crashHelper = nVar;
        this.debounceDuration = 500L;
        this.pollingInterval = 10;
        ln0.d0<LoadingState> d0VarA = s0.a((Object) null);
        this._loadingState = d0VarA;
        this.loadingState = d0VarA;
        ln0.d0<EmptyStatus> d0VarA2 = s0.a((Object) null);
        this._emptyViewState = d0VarA2;
        this.emptyViewState = d0VarA2;
        ln0.d0<List<ItemStatusRowDisplayModel>> d0VarA3 = s0.a((Object) null);
        this._nonUsedItemList = d0VarA3;
        this.nonUsedItemList = d0VarA3;
        ln0.d0<String> d0VarA4 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._nonUsedItemListEmptyText = d0VarA4;
        this.nonUsedItemListEmptyText = d0VarA4;
        ln0.d0<List<ItemStatusRowDisplayModel>> d0VarA5 = s0.a((Object) null);
        this._usedItemList = d0VarA5;
        this.usedItemList = d0VarA5;
        ln0.d0<String> d0VarA6 = s0.a((Object) null);
        this._toggleUsedItemListLabel = d0VarA6;
        this.toggleUsedItemListLabel = d0VarA6;
        Boolean bool = Boolean.FALSE;
        ln0.d0<Boolean> d0VarA7 = s0.a(bool);
        this._isShowUsedItemList = d0VarA7;
        this.isShowUsedItemList = d0VarA7;
        ln0.d0<Boolean> d0VarA8 = s0.a(bool);
        this._isPullToRefreshing = d0VarA8;
        this.isPullToRefreshing = d0VarA8;
        ln0.d0<String> d0VarA9 = s0.a((Object) null);
        this._prePullToRefreshMessage = d0VarA9;
        this.prePullToRefreshMessage = d0VarA9;
        ln0.d0<String> d0VarA10 = s0.a((Object) null);
        this._postPullToRefreshMessage = d0VarA10;
        this.postPullToRefreshMessage = d0VarA10;
        ln0.d0<String> d0VarA11 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._toolbarTitle = d0VarA11;
        this.toolbarTitle = d0VarA11;
        ln0.d0<String> d0VarA12 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._usedSectionTitle = d0VarA12;
        this.usedSectionTitle = d0VarA12;
        this._isCallingApi = s0.a(bool);
        this._isFirstTimeCallApi = s0.a(Boolean.TRUE);
        this._routeToDetailEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToExternalPageEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        kn0.g<Unit> gVarB = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToLoginEvent = gVarB;
        this.routeToLoginEvent = ln0.k.W(gVarB);
        this._isLoggingIn = s0.a(bool);
        kn0.g<String> gVarB2 = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._routeToMaintenanceEvent = gVarB2;
        this.routeToMaintenanceEvent = ln0.k.W(gVarB2);
        this._displayErrorBannerEvent = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._isResourceReady = s0.a(bool);
        this.isResourceUpdated = androidx.lifecycle.q.a(q1.e(hKDLCommonResourceManager.isResourceUpdated()));
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new a(null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0() {
        this._loadingState.setValue(LoadingState.Completed.INSTANCE);
        this._isCallingApi.setValue(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E0(boolean z, Continuation<? super Unit> continuation) {
        i iVar;
        ln0.d0<String> d0Var;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i2 = iVar.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iVar.n = i2 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object obj = iVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = iVar.n;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                this._prePullToRefreshMessage.setValue(C4Constants.LogDomain.DEFAULT);
                ln0.d0<String> d0Var2 = this._postPullToRefreshMessage;
                il.o myExperienceUseCase = this.fulfillmentUseCaseManager.getMyExperienceUseCase();
                iVar.k = d0Var2;
                iVar.j = z;
                iVar.n = 1;
                Object objG = myExperienceUseCase.g(iVar);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objG;
                d0Var = d0Var2;
            } else {
                this._prePullToRefreshMessage.setValue(this.fulfillmentUseCaseManager.getTranslationUseCase().a("my_exp.label.pull_to_refresh_loading.text"));
                this._postPullToRefreshMessage.setValue(C4Constants.LogDomain.DEFAULT);
            }
            return Unit.INSTANCE;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        d0Var = (ln0.d0) iVar.k;
        ResultKt.throwOnFailure(obj);
        d0Var.setValue(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h0 F(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        Object objA = aVar.a(u1.a.e);
        if (objA == null) {
            throw new IllegalStateException("Required value was null.");
        }
        po.b bVar = (Application) objA;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type com.disney.hkdlcore.di.interfaces.HKDLCoreComponentProvider");
        MaintenanceUseCase maintenanceUseCase = ((HKDLCoreComponentProvider) bVar).getHKDLCoreComponent().manager().getMaintenanceUseCase();
        po.a aVarS = bVar.s();
        Object applicationContext = bVar.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.hkdlfulfillment.constants.HKDLFulfillmentComponentProvider");
        bl.b bVarC = ((bl.c) applicationContext).c();
        Context applicationContext2 = bVar.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
        HKDLCommonResourceManager commonResourceManager = bVarC.getCommonResourceManager();
        hl.g gVarA = bVarC.a();
        AnalyticsTracker analyticsTracker = new AnalyticsTracker(aVarS.c());
        qm.n nVarA = aVarS.a();
        Intrinsics.checkNotNullExpressionValue(nVarA, "getCrashHelper(...)");
        return new h0(applicationContext2, commonResourceManager, gVarA, maintenanceUseCase, analyticsTracker, nVarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o0(boolean z, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new c(z, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    static /* synthetic */ Object p0(h0 h0Var, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        return h0Var.o0(z, continuation);
    }

    public final StateFlow<Boolean> A0() {
        return this.isShowUsedItemList;
    }

    public final void B0(String id) {
        Intrinsics.checkNotNullParameter(id, MethodChannelParams.ID);
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new d(id, null), 3, (Object) null);
    }

    public final void C0() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new e(null), 3, (Object) null);
    }

    public final void F0() {
        if (((Boolean) this._isResourceReady.getValue()).booleanValue()) {
            kotlinx.coroutines.i.d(s1.a(this), g1.b(), (r0) null, new j(null), 2, (Object) null);
        }
    }

    public final void G0() {
        f2 f2Var = this.pollingJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        this.pollingJob = null;
    }

    public final StateFlow<EmptyStatus> getEmptyViewState() {
        return this.emptyViewState;
    }

    public final StateFlow<LoadingState> getLoadingState() {
        return this.loadingState;
    }

    public final ln0.i<Unit> getRouteToLoginEvent() {
        return this.routeToLoginEvent;
    }

    public final ln0.i<String> getRouteToMaintenanceEvent() {
        return this.routeToMaintenanceEvent;
    }

    public final StateFlow<String> getToolbarTitle() {
        return this.toolbarTitle;
    }

    public final ln0.i<CommonResourceStatus> isResourceUpdated() {
        return this.isResourceUpdated;
    }

    public final ln0.i<Unit> n0() {
        return ln0.k.W(this._displayErrorBannerEvent);
    }

    public final void onLoginSuccess() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new f(null), 3, (Object) null);
    }

    public final void onPullToRefresh() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new g(null), 3, (Object) null);
    }

    public final StateFlow<List<ItemStatusRowDisplayModel>> q0() {
        return this.nonUsedItemList;
    }

    public final StateFlow<String> r0() {
        return this.nonUsedItemListEmptyText;
    }

    public final void retry() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new h(null), 3, (Object) null);
    }

    public final StateFlow<String> s0() {
        return this.postPullToRefreshMessage;
    }

    public final StateFlow<String> t0() {
        return this.prePullToRefreshMessage;
    }

    public final ln0.i<String> u0() {
        return ln0.k.W(this._routeToDetailEvent);
    }

    public final ln0.i<String> v0() {
        return ln0.k.W(this._routeToExternalPageEvent);
    }

    public final StateFlow<String> w0() {
        return this.toggleUsedItemListLabel;
    }

    public final StateFlow<List<ItemStatusRowDisplayModel>> x0() {
        return this.usedItemList;
    }

    public final StateFlow<String> y0() {
        return this.usedSectionTitle;
    }

    public final StateFlow<Boolean> z0() {
        return this.isPullToRefreshing;
    }
}
