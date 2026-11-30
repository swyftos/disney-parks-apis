package com.disney.wdpro.mmdp.manage;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.connectivity.errors.NoConnectionException;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.common.analytics.error.MmdpUiErrorsAnalyticsTracker;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.ext.passes.PassesCollectionsExtensionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpLearnMoreCard;
import com.disney.wdpro.mmdp.data.model.content.MmdpManagePassesScreenContent;
import com.disney.wdpro.mmdp.data.model.content.MmdpViewGooglePassesCtaContent;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.passes.MmdpDigitalPassInformation;
import com.disney.wdpro.mmdp.data.model.passes.MmdpGuestPassesDetail;
import com.disney.wdpro.mmdp.data.model.passes.MmdpPassError;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import com.disney.wdpro.mmdp.data.repositories.content.manage.MmdpManagePassesContentRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestDigitalPassInformationRepository;
import com.disney.wdpro.mmdp.data.repositories.passes.MmdpGuestPassesDetailRepository;
import com.disney.wdpro.mmdp.data.repositories.themes.MmdpThemesCache;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsViewGooglePassesCtaEnabledUseCase;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.manage.adapter.GuestDigitalPassDelegateAdapter;
import com.disney.wdpro.mmdp.manage.analytics.MmdpManagePassesAnalyticsHelper;
import com.disney.wdpro.mmdp.manage.factory.MmdpManagePassesViewFactory;
import com.disney.wdpro.mmdp.manage.model.MmdpManagePassesScreenType;
import com.disney.wdpro.mmdp.manage.model.MmdpViewGooglePassesConfig;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesDestination;
import com.disney.wdpro.mmdp.manage.navigator.MmdpManagePassesNavigationHelper;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001qBa\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b \u0010!J5\u0010\u001b\u001a\u00020\u001a2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u001c2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\b\b\u0002\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b\u001b\u0010(J'\u0010,\u001a\u00020+2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u0002022\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u0002022\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000202H\u0002¢\u0006\u0004\b=\u0010>J+\u0010A\u001a\u0002022\f\u0010?\u001a\b\u0012\u0004\u0012\u00020$0\u001c2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\"0\u001cH\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u000202H\u0002¢\u0006\u0004\bC\u0010>J\r\u0010D\u001a\u000202¢\u0006\u0004\bD\u0010>J\u0019\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020G0F0E¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u0002022\b\u0010\u000b\u001a\u0004\u0018\u00010J¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u000202¢\u0006\u0004\bM\u0010>J\u0017\u0010P\u001a\u0002022\b\u0010O\u001a\u0004\u0018\u00010N¢\u0006\u0004\bP\u0010QJ\r\u0010R\u001a\u000202¢\u0006\u0004\bR\u0010>J\u0015\u0010U\u001a\u0002022\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u000202¢\u0006\u0004\bW\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010[R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\\R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010]R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010^R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010_R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010`R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010aR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010bR\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020\u001f0c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010f\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010kR\u0018\u0010m\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0017\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001f0E8F¢\u0006\u0006\u001a\u0004\bo\u0010I¨\u0006r"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentRepository;", "managePassesContentRepository", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "themesCache", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;", "digitalPassInformationRepository", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "guestPassesDetail", "Lcom/disney/wdpro/mmdp/manage/analytics/MmdpManagePassesAnalyticsHelper;", "managePassesAnalyticsHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;", "managePassesNavigationHelper", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;", "managePassesViewsFactory", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsViewGooglePassesCtaEnabledUseCase;", "isViewGooglePassesCtaEnabled", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "nfcDisabledDialogViewModel", "<init>", "(Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentRepository;Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;Lcom/disney/wdpro/mmdp/manage/analytics/MmdpManagePassesAnalyticsHelper;Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsViewGooglePassesCtaEnabledUseCase;Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;)V", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$RenderScreenViews;", "showPasses", "", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpPassError;", "passErrors", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "checkForPassErrors", "(Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$RenderScreenViews;Ljava/util/List;)Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "passInfoList", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "allDesigns", "", "shouldRefreshProvisionedPasses", "(Ljava/util/List;Ljava/util/List;Z)Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$RenderScreenViews;", "Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "viewGooglePassesConfig", "Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "getScreenType", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;)Lcom/disney/wdpro/mmdp/manage/model/MmdpManagePassesScreenType;", "getViewGooglePassesCtaConfig", "()Lcom/disney/wdpro/mmdp/manage/model/MmdpViewGooglePassesConfig;", "Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;", "themeViewModel", "", "getThemeSelectionAction", "(Lcom/disney/wdpro/mmdp/manage/adapter/GuestDigitalPassDelegateAdapter$Model;)V", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;", "destination", "getLearnMoreAction", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;)V", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "intent", "getViewGooglePassesClickAction", "(Lcom/disney/wdpro/aligator/IntentNavigationEntry;)V", "retryToFetchPassData", "()V", "themeList", "provisionedPasses", "trackState", "(Ljava/util/List;Ljava/util/List;)V", "cancelManagePassesJobIfActive", "retrieveScreenContent", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "getShowNfcOffDialogLiveData", "()Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "initializePasses", "(Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;)V", "fetchPassesData", "", "newThemeId", "updateThemeForSelectedGuest", "(Ljava/lang/String;)V", "onAddPassesIconClicked", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "onBackPressed", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)V", "onPullToRefresh", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/mmdp/data/repositories/content/manage/MmdpManagePassesContentRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/themes/MmdpThemesCache;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestDigitalPassInformationRepository;", "Lcom/disney/wdpro/mmdp/data/repositories/passes/MmdpGuestPassesDetailRepository;", "Lcom/disney/wdpro/mmdp/manage/analytics/MmdpManagePassesAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/manage/navigator/MmdpManagePassesNavigationHelper;", "Lcom/disney/wdpro/mmdp/manage/factory/MmdpManagePassesViewFactory;", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsViewGooglePassesCtaEnabledUseCase;", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "Landroidx/lifecycle/r0;", "_stateLiveData", "Landroidx/lifecycle/r0;", "designChangeRequester", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "screenContent", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpManagePassesScreenContent;", "Ljava/util/List;", "Lkotlinx/coroutines/f2;", "managePassesJob", "Lkotlinx/coroutines/f2;", "getStateLiveData", "stateLiveData", "ManagePassesState", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMmdpManagePassesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpManagePassesViewModel.kt\ncom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,314:1\n1#2:315\n295#3,2:316\n*S KotlinDebug\n*F\n+ 1 MmdpManagePassesViewModel.kt\ncom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel\n*L\n222#1:316,2\n*E\n"})
public final class MmdpManagePassesViewModel extends r1 {

    @NotNull
    private final r0<ManagePassesState> _stateLiveData;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @Nullable
    private MmdpDigitalPassInformation designChangeRequester;

    @NotNull
    private final MmdpGuestDigitalPassInformationRepository digitalPassInformationRepository;

    @NotNull
    private final MmdpGuestPassesDetailRepository guestPassesDetail;

    @NotNull
    private final MmdpIsViewGooglePassesCtaEnabledUseCase isViewGooglePassesCtaEnabled;

    @NotNull
    private final MmdpManagePassesAnalyticsHelper managePassesAnalyticsHelper;

    @NotNull
    private final MmdpManagePassesContentRepository managePassesContentRepository;

    @Nullable
    private f2 managePassesJob;

    @NotNull
    private final MmdpManagePassesNavigationHelper managePassesNavigationHelper;

    @NotNull
    private final MmdpManagePassesViewFactory managePassesViewsFactory;

    @NotNull
    private final MmdpNfcDisabledDialogViewModel nfcDisabledDialogViewModel;

    @Nullable
    private List<MmdpDigitalPassInformation> provisionedPasses;
    private MmdpManagePassesScreenContent screenContent;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final MmdpThemesCache themesCache;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "", "<init>", "()V", "ScreenContentRetrieved", "RenderScreenViews", "SomePassesWithErrorsState", "WaitForChangeThemeResultState", "ErrorState", "LoadingState", "AddPassesInvokedWhileLoadingState", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$AddPassesInvokedWhileLoadingState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$ErrorState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$LoadingState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$RenderScreenViews;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$ScreenContentRetrieved;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$SomePassesWithErrorsState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$WaitForChangeThemeResultState;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class ManagePassesState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$AddPassesInvokedWhileLoadingState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class AddPassesInvokedWhileLoadingState extends ManagePassesState {

            @NotNull
            public static final AddPassesInvokedWhileLoadingState INSTANCE = new AddPassesInvokedWhileLoadingState();

            private AddPassesInvokedWhileLoadingState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$ErrorState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "bannerListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "getBannerListener", "()Lkotlin/jvm/functions/Function1;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ErrorState extends ManagePassesState {

            @Nullable
            private final Function1<BannerAction, Unit> bannerListener;

            @NotNull
            private final MmdpUiErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorState(@NotNull MmdpUiErrors mmdpUiErrors, @Nullable Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                this.errorType = mmdpUiErrors;
                this.bannerListener = function1;
            }

            @Nullable
            public final Function1<BannerAction, Unit> getBannerListener() {
                return this.bannerListener;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            public /* synthetic */ ErrorState(MmdpUiErrors mmdpUiErrors, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(mmdpUiErrors, (i & 2) != 0 ? null : function1);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$LoadingState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class LoadingState extends ManagePassesState {

            @NotNull
            public static final LoadingState INSTANCE = new LoadingState();

            private LoadingState() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$RenderScreenViews;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "models", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "<init>", "(Ljava/util/List;)V", "getModels", "()Ljava/util/List;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class RenderScreenViews extends ManagePassesState {

            @NotNull
            private final List<MADiffUtilAdapterItem> models;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public RenderScreenViews(@NotNull List<? extends MADiffUtilAdapterItem> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "models");
                this.models = list;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getModels() {
                return this.models;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$ScreenContentRetrieved;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "title", "", "rightViewContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getRightViewContentDescription", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class ScreenContentRetrieved extends ManagePassesState {

            @NotNull
            private final String rightViewContentDescription;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenContentRetrieved(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "rightViewContentDescription");
                this.title = str;
                this.rightViewContentDescription = str2;
            }

            @NotNull
            public final String getRightViewContentDescription() {
                return this.rightViewContentDescription;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$SomePassesWithErrorsState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "models", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;)V", "getModels", "()Ljava/util/List;", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class SomePassesWithErrorsState extends ManagePassesState {

            @NotNull
            private final MmdpUiErrors errorType;

            @NotNull
            private final List<MADiffUtilAdapterItem> models;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SomePassesWithErrorsState(@NotNull List<? extends MADiffUtilAdapterItem> list, @NotNull MmdpUiErrors mmdpUiErrors) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "models");
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                this.models = list;
                this.errorType = mmdpUiErrors;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final List<MADiffUtilAdapterItem> getModels() {
                return this.models;
            }
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState$WaitForChangeThemeResultState;", "Lcom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$ManagePassesState;", "currentThemeId", "", "passId", "currentGuest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;)V", "getCurrentThemeId", "()Ljava/lang/String;", "getPassId", "getCurrentGuest", "()Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class WaitForChangeThemeResultState extends ManagePassesState {

            @NotNull
            private final MmdpGuest currentGuest;

            @Nullable
            private final String currentThemeId;

            @NotNull
            private final String passId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public WaitForChangeThemeResultState(@Nullable String str, @NotNull String str2, @NotNull MmdpGuest mmdpGuest) {
                super(null);
                Intrinsics.checkNotNullParameter(str2, "passId");
                Intrinsics.checkNotNullParameter(mmdpGuest, "currentGuest");
                this.currentThemeId = str;
                this.passId = str2;
                this.currentGuest = mmdpGuest;
            }

            @NotNull
            public final MmdpGuest getCurrentGuest() {
                return this.currentGuest;
            }

            @Nullable
            public final String getCurrentThemeId() {
                return this.currentThemeId;
            }

            @NotNull
            public final String getPassId() {
                return this.passId;
            }
        }

        public /* synthetic */ ManagePassesState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ManagePassesState() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$fetchPassesData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$fetchPassesData$1", f = "MmdpManagePassesViewModel.kt", i = {0}, l = {137}, m = "invokeSuspend", n = {"allDesigns"}, s = {"L$0"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MmdpManagePassesViewModel mmdpManagePassesViewModel, BannerAction bannerAction) {
            if (bannerAction instanceof BannerAction.Retry) {
                mmdpManagePassesViewModel.retryToFetchPassData();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpManagePassesViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List<MmdpPassTheme> list;
            ManagePassesState.ErrorState errorState;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 2;
            Integer num = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<MmdpPassTheme> themes = MmdpManagePassesViewModel.this.themesCache.getThemes();
                if (themes.isEmpty()) {
                    MmdpManagePassesViewModel.this._stateLiveData.setValue(new ManagePassesState.ErrorState(new MmdpUiErrors.General(false, 1, null), num, i2, num));
                    return Unit.INSTANCE;
                }
                MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository = MmdpManagePassesViewModel.this.guestPassesDetail;
                String userSwid = MmdpManagePassesViewModel.this.authenticationManager.getUserSwid();
                if (userSwid == null) {
                    userSwid = "";
                }
                List<String> listListOf = CollectionsKt.listOf(userSwid);
                this.L$0 = themes;
                this.label = 1;
                Object guestPassesDetail = mmdpGuestPassesDetailRepository.getGuestPassesDetail(listListOf, this);
                if (guestPassesDetail == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = themes;
                obj = guestPassesDetail;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List<MmdpPassTheme> list2 = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list = list2;
            }
            Result.Success success = (Result) obj;
            if (success instanceof Result.Success) {
                MmdpManagePassesViewModel.this.managePassesJob = null;
                Result.Success success2 = success;
                MmdpGuestPassesDetail mmdpGuestPassesDetail = (MmdpGuestPassesDetail) success2.getData();
                r0 r0Var = MmdpManagePassesViewModel.this._stateLiveData;
                MmdpManagePassesViewModel mmdpManagePassesViewModel = MmdpManagePassesViewModel.this;
                r0Var.setValue(mmdpManagePassesViewModel.checkForPassErrors(MmdpManagePassesViewModel.showPasses$default(mmdpManagePassesViewModel, mmdpGuestPassesDetail.getGuestPasses(), list, false, 4, null), ((MmdpGuestPassesDetail) success2.getData()).getPassErrors()));
            } else {
                if (!(success instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MmdpManagePassesViewModel.this.managePassesJob = null;
                r0 r0Var2 = MmdpManagePassesViewModel.this._stateLiveData;
                i0 exception = ((Result.Failure) success).getException();
                if (exception instanceof NoConnectionException) {
                    errorState = new ManagePassesState.ErrorState(MmdpUiErrors.ConnectionError.INSTANCE, num, i2, num);
                    MmdpUiErrorsAnalyticsTracker.trackError$default(MmdpManagePassesViewModel.this.managePassesAnalyticsHelper, errorState.getErrorType(), null, 2, null);
                } else {
                    MmdpUiErrors.General general = new MmdpUiErrors.General(true);
                    final MmdpManagePassesViewModel mmdpManagePassesViewModel2 = MmdpManagePassesViewModel.this;
                    ManagePassesState.ErrorState errorState2 = new ManagePassesState.ErrorState(general, new Function1() { // from class: com.disney.wdpro.mmdp.manage.f
                        public final Object invoke(Object obj2) {
                            return MmdpManagePassesViewModel.AnonymousClass1.invokeSuspend$lambda$1(mmdpManagePassesViewModel2, (BannerAction) obj2);
                        }
                    });
                    MmdpManagePassesViewModel mmdpManagePassesViewModel3 = MmdpManagePassesViewModel.this;
                    i0 i0Var = exception instanceof i0 ? exception : null;
                    mmdpManagePassesViewModel3.managePassesAnalyticsHelper.trackError(errorState2.getErrorType(), i0Var != null ? Boxing.boxInt(i0Var.getStatusCode()) : null);
                    errorState = errorState2;
                }
                r0Var2.setValue(errorState);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$getScreenType$3, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<MmdpLearnMoreCard.LearnMoreCardDestination, Unit> {
        AnonymousClass3(Object obj) {
            super(1, obj, MmdpManagePassesViewModel.class, "getLearnMoreAction", "getLearnMoreAction(Lcom/disney/wdpro/mmdp/data/model/content/MmdpLearnMoreCard$LearnMoreCardDestination;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((MmdpLearnMoreCard.LearnMoreCardDestination) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(MmdpLearnMoreCard.LearnMoreCardDestination learnMoreCardDestination) {
            Intrinsics.checkNotNullParameter(learnMoreCardDestination, "p0");
            ((MmdpManagePassesViewModel) ((CallableReference) this).receiver).getLearnMoreAction(learnMoreCardDestination);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$initializePasses$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$initializePasses$1", f = "MmdpManagePassesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    @SourceDebugExtension({"SMAP\nMmdpManagePassesViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpManagePassesViewModel.kt\ncom/disney/wdpro/mmdp/manage/MmdpManagePassesViewModel$initializePasses$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,314:1\n1#2:315\n*E\n"})
    static final class C00091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MmdpGuestPassesDetail $guestPassesDetail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00091(MmdpGuestPassesDetail mmdpGuestPassesDetail, Continuation<? super C00091> continuation) {
            super(2, continuation);
            this.$guestPassesDetail = mmdpGuestPassesDetail;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpManagePassesViewModel.this.new C00091(this.$guestPassesDetail, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<MmdpPassTheme> themes = MmdpManagePassesViewModel.this.themesCache.getThemes();
            if (this.$guestPassesDetail == null || themes.isEmpty()) {
                Function1 function1 = null;
                MmdpManagePassesViewModel.this._stateLiveData.setValue(new ManagePassesState.ErrorState(new MmdpUiErrors.General(false, 1, null), function1, 2, function1));
                return Unit.INSTANCE;
            }
            MmdpManagePassesViewModel.this._stateLiveData.setValue(MmdpManagePassesViewModel.this.checkForPassErrors(MmdpManagePassesViewModel.this.showPasses(this.$guestPassesDetail.getGuestPasses(), themes, MmdpManagePassesViewModel.this.provisionedPasses == null), this.$guestPassesDetail.getPassErrors()));
            List list = MmdpManagePassesViewModel.this.provisionedPasses;
            if (list != null) {
                MmdpManagePassesViewModel.this.trackState(themes, list);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$retrieveScreenContent$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$retrieveScreenContent$1", f = "MmdpManagePassesViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00101(Continuation<? super C00101> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MmdpManagePassesViewModel mmdpManagePassesViewModel, BannerAction bannerAction) {
            if (bannerAction instanceof BannerAction.Dismiss) {
                mmdpManagePassesViewModel.screenNavigationHelper.finishContainingActivity();
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpManagePassesViewModel.this.new C00101(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Result.Success managePassesScreenContent = MmdpManagePassesViewModel.this.managePassesContentRepository.getManagePassesScreenContent();
            MmdpManagePassesScreenContent mmdpManagePassesScreenContent = null;
            if (managePassesScreenContent instanceof Result.Success) {
                Result.Success success = managePassesScreenContent;
                MmdpManagePassesViewModel.this.screenContent = (MmdpManagePassesScreenContent) success.getData();
                r0 r0Var = MmdpManagePassesViewModel.this._stateLiveData;
                String text = ((MmdpManagePassesScreenContent) success.getData()).getScreenTitle().getText();
                MmdpManagePassesScreenContent mmdpManagePassesScreenContent2 = MmdpManagePassesViewModel.this.screenContent;
                if (mmdpManagePassesScreenContent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    mmdpManagePassesScreenContent2 = null;
                }
                r0Var.setValue(new ManagePassesState.ScreenContentRetrieved(text, mmdpManagePassesScreenContent2.getRightHeaderViewContentDescription()));
                MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel = MmdpManagePassesViewModel.this.nfcDisabledDialogViewModel;
                MmdpManagePassesScreenContent mmdpManagePassesScreenContent3 = MmdpManagePassesViewModel.this.screenContent;
                if (mmdpManagePassesScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                } else {
                    mmdpManagePassesScreenContent = mmdpManagePassesScreenContent3;
                }
                mmdpNfcDisabledDialogViewModel.init(mmdpManagePassesScreenContent.getNfcDisabledDialogContent());
                MmdpManagePassesViewModel.this.nfcDisabledDialogViewModel.checkNfcState();
            } else {
                if (!(managePassesScreenContent instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                r0 r0Var2 = MmdpManagePassesViewModel.this._stateLiveData;
                MmdpUiErrors.General general = new MmdpUiErrors.General(false, 1, null);
                final MmdpManagePassesViewModel mmdpManagePassesViewModel = MmdpManagePassesViewModel.this;
                r0Var2.setValue(new ManagePassesState.ErrorState(general, new Function1() { // from class: com.disney.wdpro.mmdp.manage.g
                    public final Object invoke(Object obj2) {
                        return MmdpManagePassesViewModel.C00101.invokeSuspend$lambda$0(mmdpManagePassesViewModel, (BannerAction) obj2);
                    }
                }));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$updateThemeForSelectedGuest$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.mmdp.manage.MmdpManagePassesViewModel$updateThemeForSelectedGuest$1", f = "MmdpManagePassesViewModel.kt", i = {0, 0}, l = {262}, m = "invokeSuspend", n = {"validRequester", "updatedRequester"}, s = {"L$0", "L$1"}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $newThemeId;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00111(String str, Continuation<? super C00111> continuation) {
            super(2, continuation);
            this.$newThemeId = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invokeSuspend$lambda$0$0(MmdpDigitalPassInformation mmdpDigitalPassInformation, MmdpDigitalPassInformation mmdpDigitalPassInformation2) {
            return Intrinsics.areEqual(mmdpDigitalPassInformation2.getPassId(), mmdpDigitalPassInformation.getPassId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MmdpDigitalPassInformation invokeSuspend$lambda$0$1(String str, MmdpDigitalPassInformation mmdpDigitalPassInformation) {
            return MmdpDigitalPassInformation.copy$default(mmdpDigitalPassInformation, null, null, null, null, str, 15, null);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MmdpManagePassesViewModel.this.new C00111(this.$newThemeId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            final MmdpDigitalPassInformation mmdpDigitalPassInformation;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 2;
            Function1 function1 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MmdpDigitalPassInformation mmdpDigitalPassInformation2 = MmdpManagePassesViewModel.this.designChangeRequester;
                if (this.$newThemeId == null || MmdpManagePassesViewModel.this.themesCache.getThemeById(this.$newThemeId) == null || mmdpDigitalPassInformation2 == null) {
                    MmdpManagePassesViewModel.this._stateLiveData.setValue(new ManagePassesState.ErrorState(MmdpUiErrors.CantChangeDesign.INSTANCE, function1, i2, function1));
                    return Unit.INSTANCE;
                }
                MmdpDigitalPassInformation mmdpDigitalPassInformationCopy$default = MmdpDigitalPassInformation.copy$default(mmdpDigitalPassInformation2, null, null, null, null, this.$newThemeId, 15, null);
                MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository = MmdpManagePassesViewModel.this.digitalPassInformationRepository;
                List<MmdpDigitalPassInformation> listListOf = CollectionsKt.listOf(mmdpDigitalPassInformationCopy$default);
                this.L$0 = SpillingKt.nullOutSpilledVariable(mmdpDigitalPassInformation2);
                this.L$1 = mmdpDigitalPassInformationCopy$default;
                this.label = 1;
                Object objUpdatePassTheme = mmdpGuestDigitalPassInformationRepository.updatePassTheme(listListOf, this);
                if (objUpdatePassTheme == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mmdpDigitalPassInformation = mmdpDigitalPassInformationCopy$default;
                obj = objUpdatePassTheme;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mmdpDigitalPassInformation = (MmdpDigitalPassInformation) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            Result.Failure failure = (Result) obj;
            if (failure instanceof Result.Success) {
                MmdpManagePassesViewModel.this.managePassesJob = null;
                List list = MmdpManagePassesViewModel.this.provisionedPasses;
                if (list != null) {
                    MmdpManagePassesViewModel mmdpManagePassesViewModel = MmdpManagePassesViewModel.this;
                    final String str = this.$newThemeId;
                    mmdpManagePassesViewModel._stateLiveData.setValue(MmdpManagePassesViewModel.showPasses$default(mmdpManagePassesViewModel, KotlinExtKt.update(list, new Function1() { // from class: com.disney.wdpro.mmdp.manage.h
                        public final Object invoke(Object obj2) {
                            return Boolean.valueOf(MmdpManagePassesViewModel.C00111.invokeSuspend$lambda$0$0(mmdpDigitalPassInformation, (MmdpDigitalPassInformation) obj2));
                        }
                    }, new Function1() { // from class: com.disney.wdpro.mmdp.manage.i
                        public final Object invoke(Object obj2) {
                            return MmdpManagePassesViewModel.C00111.invokeSuspend$lambda$0$1(str, (MmdpDigitalPassInformation) obj2);
                        }
                    }), mmdpManagePassesViewModel.themesCache.getThemes(), false, 4, null));
                }
            } else {
                if (!(failure instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MmdpManagePassesViewModel.this.managePassesJob = null;
                i0 exception = failure.getException();
                if (exception instanceof NoConnectionException) {
                    MmdpManagePassesViewModel.this._stateLiveData.setValue(new ManagePassesState.ErrorState(MmdpUiErrors.ConnectionError.INSTANCE, function1, i2, function1));
                } else {
                    i0 i0Var = exception instanceof i0 ? exception : null;
                    Integer numBoxInt = i0Var != null ? Boxing.boxInt(i0Var.getStatusCode()) : null;
                    r0 r0Var = MmdpManagePassesViewModel.this._stateLiveData;
                    ManagePassesState.ErrorState errorState = new ManagePassesState.ErrorState(MmdpUiErrors.CantChangeDesign.INSTANCE, function1, i2, function1);
                    MmdpManagePassesViewModel.this.managePassesAnalyticsHelper.trackError(errorState.getErrorType(), numBoxInt);
                    r0Var.setValue(errorState);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MmdpManagePassesViewModel(@NotNull AuthenticationManager authenticationManager, @NotNull MmdpManagePassesContentRepository mmdpManagePassesContentRepository, @NotNull MmdpThemesCache mmdpThemesCache, @NotNull MmdpGuestDigitalPassInformationRepository mmdpGuestDigitalPassInformationRepository, @NotNull MmdpGuestPassesDetailRepository mmdpGuestPassesDetailRepository, @NotNull MmdpManagePassesAnalyticsHelper mmdpManagePassesAnalyticsHelper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull MmdpManagePassesNavigationHelper mmdpManagePassesNavigationHelper, @NotNull MmdpManagePassesViewFactory mmdpManagePassesViewFactory, @NotNull MmdpIsViewGooglePassesCtaEnabledUseCase mmdpIsViewGooglePassesCtaEnabledUseCase, @NotNull MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(mmdpManagePassesContentRepository, "managePassesContentRepository");
        Intrinsics.checkNotNullParameter(mmdpThemesCache, "themesCache");
        Intrinsics.checkNotNullParameter(mmdpGuestDigitalPassInformationRepository, "digitalPassInformationRepository");
        Intrinsics.checkNotNullParameter(mmdpGuestPassesDetailRepository, "guestPassesDetail");
        Intrinsics.checkNotNullParameter(mmdpManagePassesAnalyticsHelper, "managePassesAnalyticsHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(mmdpManagePassesNavigationHelper, "managePassesNavigationHelper");
        Intrinsics.checkNotNullParameter(mmdpManagePassesViewFactory, "managePassesViewsFactory");
        Intrinsics.checkNotNullParameter(mmdpIsViewGooglePassesCtaEnabledUseCase, "isViewGooglePassesCtaEnabled");
        Intrinsics.checkNotNullParameter(mmdpNfcDisabledDialogViewModel, "nfcDisabledDialogViewModel");
        this.authenticationManager = authenticationManager;
        this.managePassesContentRepository = mmdpManagePassesContentRepository;
        this.themesCache = mmdpThemesCache;
        this.digitalPassInformationRepository = mmdpGuestDigitalPassInformationRepository;
        this.guestPassesDetail = mmdpGuestPassesDetailRepository;
        this.managePassesAnalyticsHelper = mmdpManagePassesAnalyticsHelper;
        this.screenNavigationHelper = screenNavigationHelper;
        this.managePassesNavigationHelper = mmdpManagePassesNavigationHelper;
        this.managePassesViewsFactory = mmdpManagePassesViewFactory;
        this.isViewGooglePassesCtaEnabled = mmdpIsViewGooglePassesCtaEnabledUseCase;
        this.nfcDisabledDialogViewModel = mmdpNfcDisabledDialogViewModel;
        this._stateLiveData = new r0<>();
    }

    private final void cancelManagePassesJobIfActive() {
        f2 f2Var = this.managePassesJob;
        if (f2Var == null || !f2Var.isActive()) {
            return;
        }
        f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        this.managePassesJob = null;
        this._stateLiveData.setValue(ManagePassesState.AddPassesInvokedWhileLoadingState.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ManagePassesState checkForPassErrors(ManagePassesState.RenderScreenViews showPasses, List<MmdpPassError> passErrors) {
        return passErrors.isEmpty() ? showPasses : new ManagePassesState.SomePassesWithErrorsState(showPasses.getModels(), MmdpUiErrors.SomePassesHaveErrors.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLearnMoreAction(MmdpLearnMoreCard.LearnMoreCardDestination destination) {
        this.managePassesNavigationHelper.navigateTo(new MmdpManagePassesDestination.LearnMore(destination));
        this.managePassesAnalyticsHelper.trackLearnAboutDigitalPassAction();
    }

    private final MmdpManagePassesScreenType getScreenType(List<MmdpPassTheme> allDesigns, MmdpViewGooglePassesConfig viewGooglePassesConfig) {
        MmdpManagePassesScreenContent mmdpManagePassesScreenContent;
        List<MmdpDigitalPassInformation> list = this.provisionedPasses;
        MmdpManagePassesScreenContent mmdpManagePassesScreenContent2 = null;
        if (list != null) {
            List<MmdpDigitalPassInformation> list2 = !list.isEmpty() ? list : null;
            if (list2 != null) {
                MmdpManagePassesViewModel$getScreenType$2$1 mmdpManagePassesViewModel$getScreenType$2$1 = new MmdpManagePassesViewModel$getScreenType$2$1(this);
                MmdpManagePassesScreenContent mmdpManagePassesScreenContent3 = this.screenContent;
                if (mmdpManagePassesScreenContent3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("screenContent");
                    mmdpManagePassesScreenContent = null;
                } else {
                    mmdpManagePassesScreenContent = mmdpManagePassesScreenContent3;
                }
                return new MmdpManagePassesScreenType.WithPasses(list2, allDesigns, mmdpManagePassesViewModel$getScreenType$2$1, viewGooglePassesConfig, mmdpManagePassesScreenContent, new MmdpManagePassesViewModel$getScreenType$2$2(this));
            }
        }
        MmdpManagePassesScreenContent mmdpManagePassesScreenContent4 = this.screenContent;
        if (mmdpManagePassesScreenContent4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
        } else {
            mmdpManagePassesScreenContent2 = mmdpManagePassesScreenContent4;
        }
        return new MmdpManagePassesScreenType.NoPasses(mmdpManagePassesScreenContent2, new AnonymousClass3(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getThemeSelectionAction(GuestDigitalPassDelegateAdapter.Model themeViewModel) {
        MmdpDigitalPassInformation mmdpDigitalPassInformation;
        Object next;
        List<MmdpDigitalPassInformation> list = this.provisionedPasses;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(themeViewModel.getPassId(), ((MmdpDigitalPassInformation) next).getPassId()));
            mmdpDigitalPassInformation = (MmdpDigitalPassInformation) next;
        } else {
            mmdpDigitalPassInformation = null;
        }
        this.designChangeRequester = mmdpDigitalPassInformation;
        r0<ManagePassesState> r0Var = this._stateLiveData;
        MmdpPassTheme themeInformation = themeViewModel.getThemeInformation();
        r0Var.setValue(new ManagePassesState.WaitForChangeThemeResultState(themeInformation != null ? themeInformation.getThemeId() : null, themeViewModel.getPassId(), themeViewModel.getGuest()));
        MmdpPassTheme themeInformation2 = themeViewModel.getThemeInformation();
        if (themeInformation2 != null) {
            this.managePassesAnalyticsHelper.trackChangeDesignAction(themeInformation2.getAssetId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getViewGooglePassesClickAction(IntentNavigationEntry intent) {
        com.disney.wdpro.aligator.c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(intent);
        }
        this.managePassesAnalyticsHelper.trackViewGooglePassesCtaAction();
    }

    private final MmdpViewGooglePassesConfig getViewGooglePassesCtaConfig() {
        MmdpManagePassesScreenContent mmdpManagePassesScreenContent = this.screenContent;
        if (mmdpManagePassesScreenContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("screenContent");
            mmdpManagePassesScreenContent = null;
        }
        MmdpViewGooglePassesCtaContent viewGooglePassesCtaContent = mmdpManagePassesScreenContent.getViewGooglePassesCtaContent();
        if (viewGooglePassesCtaContent == null) {
            return null;
        }
        if (!this.isViewGooglePassesCtaEnabled.invoke()) {
            viewGooglePassesCtaContent = null;
        }
        if (viewGooglePassesCtaContent != null) {
            return new MmdpViewGooglePassesConfig(viewGooglePassesCtaContent, new MmdpManagePassesViewModel$getViewGooglePassesCtaConfig$2$1(this));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryToFetchPassData() {
        this._stateLiveData.setValue(ManagePassesState.LoadingState.INSTANCE);
        fetchPassesData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ManagePassesState.RenderScreenViews showPasses(List<MmdpDigitalPassInformation> passInfoList, List<MmdpPassTheme> allDesigns, boolean shouldRefreshProvisionedPasses) {
        if (shouldRefreshProvisionedPasses) {
            this.provisionedPasses = PassesCollectionsExtensionsKt.filterActivePasses(passInfoList);
        }
        return new ManagePassesState.RenderScreenViews(this.managePassesViewsFactory.createManagePassesViews(getScreenType(allDesigns, getViewGooglePassesCtaConfig())));
    }

    static /* synthetic */ ManagePassesState.RenderScreenViews showPasses$default(MmdpManagePassesViewModel mmdpManagePassesViewModel, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return mmdpManagePassesViewModel.showPasses(list, list2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackState(List<MmdpPassTheme> themeList, List<MmdpDigitalPassInformation> provisionedPasses) {
        this.managePassesAnalyticsHelper.trackState(themeList, provisionedPasses);
    }

    public final void fetchPassesData() {
        this.managePassesJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> getShowNfcOffDialogLiveData() {
        return this.nfcDisabledDialogViewModel.getShowNfcOffDialogLiveData();
    }

    @NotNull
    public final m0<ManagePassesState> getStateLiveData() {
        return this._stateLiveData;
    }

    public final void initializePasses(@Nullable MmdpGuestPassesDetail guestPassesDetail) {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00091(guestPassesDetail, null), 3, (Object) null);
    }

    public final void onAddPassesIconClicked() {
        this.managePassesAnalyticsHelper.trackAddGuestAction();
        cancelManagePassesJobIfActive();
    }

    public final void onBackPressed(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.managePassesAnalyticsHelper.trackBackAction(event);
    }

    public final void onPullToRefresh() {
        MmdpManagePassesAnalyticsHelper mmdpManagePassesAnalyticsHelper = this.managePassesAnalyticsHelper;
        List<MmdpDigitalPassInformation> list = this.provisionedPasses;
        mmdpManagePassesAnalyticsHelper.trackPullToRefresh(list != null ? list.size() : 0);
        fetchPassesData();
    }

    public final void retrieveScreenContent() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00101(null), 3, (Object) null);
    }

    public final void updateThemeForSelectedGuest(@Nullable String newThemeId) {
        this.managePassesJob = kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00111(newThemeId, null), 3, (Object) null);
    }
}
