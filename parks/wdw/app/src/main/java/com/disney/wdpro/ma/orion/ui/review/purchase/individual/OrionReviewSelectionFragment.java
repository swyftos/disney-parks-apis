package com.disney.wdpro.ma.orion.ui.review.purchase.individual;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.analytics.UniversalCheckoutAnalyticsConfiguration;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.config.RemoteConfigurationKt;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.before_we_get_started.OrionPamBWGSRouterViewModel;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.constants.OrionCommonConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener;
import com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter;
import com.disney.wdpro.ma.orion.ui.common.ui.loader.OrionVistaLoaderOverlay;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionReviewSelectionBinding;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResult;
import com.disney.wdpro.ma.orion.ui.party.change.navigation.OrionChangePartyActivityResultException;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.common.OrionNavBundleConstants;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionPaymentCancelledException;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionPaymentsSheetContract;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionUiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.purchase.individual.OrionSelectTimePaymentFailureScreenRefreshViewModel;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.di.OrionOneClickDomainModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.config.OrionReviewSelectionNavData;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.di.OrionReviewSelectionModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.individual.di.OrionReviewSelectionSubcomponent;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.MABannerFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.MAStackTraceAtCurrentLocation;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHyperionButtonDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAUnableToDisplayDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAWarningDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAYourPartyDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.recyclerview.MAViewHolderReUserItemAnimator;
import com.disney.wdpro.ma.support.review_selection.adapter.MAReviewSelectionAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewDateDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.MAReviewExperienceDetailsPriceDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_party.MAReviewSelectionPartyListDelegateAdapter;
import com.disney.wdpro.ma.support.review_selection.adapter.delegates.expanded_plans.MAReviewSelectionPlansListDelegateAdapter;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 ½\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002½\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u0006J\u0019\u0010#\u001a\u00020\t2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b#\u0010\u0017J\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u0006J\u0017\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J!\u0010.\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102R(\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010J\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR2\u0010T\u001a\u0012\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020R0Pj\u0002`S8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R3\u0010\u0080\u0001\u001a\f\u0012\u0004\u0012\u00020~0}j\u0002`\u007f8\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u0087\u0001\u001a\u00030\u0086\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001\"\u0006\b\u008b\u0001\u0010\u008c\u0001R*\u0010\u008e\u0001\u001a\u00030\u008d\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0097\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\u009e\u0001\u001a\u0005\u0018\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001R)\u0010£\u0001\u001a\u0014\u0012\u000f\u0012\r ¢\u0001*\u0005\u0018\u00010¡\u00010¡\u00010 \u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R \u0010©\u0001\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010«\u0001\u001a\u00030ª\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R!\u0010¯\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R!\u0010±\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010\u00ad\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010°\u0001R\u001a\u0010³\u0001\u001a\u00030²\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u001a\u0010¶\u0001\u001a\u00030µ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u0017\u0010¸\u0001\u001a\u00020\r8\u0002X\u0082D¢\u0006\b\n\u0006\b¸\u0001\u0010¹\u0001R\u0018\u0010¼\u0001\u001a\u00030\u009a\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bº\u0001\u0010»\u0001¨\u0006¾\u0001"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/ChangePartyActivityResultListener;", "Lbn/a;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;", "state", "", "handleViewState", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;)V", "initializeRecyclerView", "", "title", "message", "", "throwable", "showErrorBanner", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onActivityCreated", "onResume", "onPause", "Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;", "loginDataEvent", "onLoginEvent", "(Lcom/disney/wdpro/profile_ui/manager/ProfileManager$LoginDataEvent;)V", "", "resultCode", "Landroid/content/Intent;", "data", "onChangePartyActivityResult", "(ILandroid/content/Intent;)V", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime$orion_ui_release", "()Lcom/disney/wdpro/commons/x;", "setTime$orion_ui_release", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "assetRendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getAssetRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setAssetRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "getScreenNavigationHelper", "()Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "setScreenNavigationHelper", "(Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;)V", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrors;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/orion/ui/errors/OrionErrorBannerFactory;", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "getBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "maBannerFactory", "Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "getMaBannerFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/banner/MABannerFactory;", "setMaBannerFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/banner/MABannerFactory;)V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;)V", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "getRemoteConfig$orion_ui_release", "()Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "setRemoteConfig$orion_ui_release", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;)V", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/commons/utils/a;", "getAppVersionUtils$orion_ui_release", "()Lcom/disney/wdpro/commons/utils/a;", "setAppVersionUtils$orion_ui_release", "(Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "getCmsDynamicData$orion_ui_release", "()Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "setCmsDynamicData$orion_ui_release", "(Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "Lcom/squareup/otto/StickyEventBus;", "bus", "Lcom/squareup/otto/StickyEventBus;", "getBus$orion_ui_release", "()Lcom/squareup/otto/StickyEventBus;", "setBus$orion_ui_release", "(Lcom/squareup/otto/StickyEventBus;)V", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "universalCheckoutDataManager", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "getUniversalCheckoutDataManager$orion_ui_release", "()Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;", "setUniversalCheckoutDataManager$orion_ui_release", "(Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/managers/UniversalCheckoutDataManager;)V", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "paymentFailureViewModel", "Lcom/disney/wdpro/ma/orion/ui/purchase/individual/OrionSelectTimePaymentFailureScreenRefreshViewModel;", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "loaderOverlay", "Lcom/disney/wdpro/ma/orion/ui/common/ui/loader/OrionVistaLoaderOverlay;", "Lg/c;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/OrionUiPaymentsBottomSheetActivity$OrionUiPaymentSheetData;", "kotlin.jvm.PlatformType", "paymentActivityLauncher", "Lg/c;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/config/OrionReviewSelectionNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/config/OrionReviewSelectionNavData;", "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "eligiblePartyMembers", "Ljava/util/List;", "ineligiblePartyMembers", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerContainer", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "adapter", "Lcom/disney/wdpro/ma/support/review_selection/adapter/MAReviewSelectionAdapter;", "REVIEW_SELECTION_CONFIG_KEY", "Ljava/lang/String;", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionReviewSelectionBinding;", "binding", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionReviewSelectionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionReviewSelectionFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntentExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/IntentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,462:1\n9#2,4:463\n14#2,4:467\n14#2,4:471\n1#3:475\n9#4,4:476\n10#5,3:480\n13#5:484\n10#6:483\n*S KotlinDebug\n*F\n+ 1 OrionReviewSelectionFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionFragment\n*L\n189#1:463,4\n190#1:467,4\n191#1:471,4\n431#1:476,4\n178#1:480,3\n178#1:484\n178#1:483\n*E\n"})
public final class OrionReviewSelectionFragment extends Fragment implements MACoreCollectionExtensions, ChangePartyActivityResultListener, bn.a, TraceFieldInterface {

    @NotNull
    private static final String LOADER_TAG = "OrionReviewSelectionLoader";

    @NotNull
    private final String REVIEW_SELECTION_CONFIG_KEY;

    @Nullable
    private FragmentOrionReviewSelectionBinding _binding;
    public Trace _nr_trace;
    private MAReviewSelectionAdapter adapter;

    @Inject
    public com.disney.wdpro.commons.utils.a appVersionUtils;

    @Inject
    public MAAssetTypeRendererFactory assetRendererFactory;

    @Inject
    public BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory;

    @Inject
    public StickyEventBus bus;

    @Inject
    public MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;
    private OrionReviewSelectionNavData config;

    @Inject
    public o crashHelper;
    private List<OrionGuestModel> eligiblePartyMembers;
    private List<OrionGuestModel> ineligiblePartyMembers;

    @Nullable
    private OrionVistaLoaderOverlay loaderOverlay;

    @Inject
    public MABannerFactory maBannerFactory;

    @NotNull
    private final g.c<OrionUiPaymentsBottomSheetActivity.OrionUiPaymentSheetData> paymentActivityLauncher;
    private OrionSelectTimePaymentFailureScreenRefreshViewModel paymentFailureViewModel;
    private RecyclerView recyclerContainer;

    @Inject
    public RemoteConfiguration remoteConfig;

    @Inject
    public OrionPurchaseReviewScreenConfig screenConfig;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    @Nullable
    private SnowballHeader snowballHeader;

    @Inject
    public x time;

    @Inject
    public UniversalCheckoutDataManager universalCheckoutDataManager;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel;

    @Inject
    public MAViewModelFactory<OrionReviewSelectionViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionFragment$Companion;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "<init>", "()V", "LOADER_TAG", "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/config/OrionReviewSelectionNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion implements MACoreCollectionExtensions {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final OrionReviewSelectionFragment createNewInstance(@NotNull OrionReviewSelectionNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionReviewSelectionFragment orionReviewSelectionFragment = new OrionReviewSelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(orionReviewSelectionFragment.REVIEW_SELECTION_CONFIG_KEY, config);
            bundle.putParcelableArrayList(OrionNavBundleConstants.ELIGIBLE_PARTY_KEY, orionReviewSelectionFragment.toArrayList(config.getEligibleGuests()));
            bundle.putParcelableArrayList(OrionNavBundleConstants.INELIGIBLE_PARTY_KEY, orionReviewSelectionFragment.toArrayList(config.getIneligibleGuests()));
            orionReviewSelectionFragment.setArguments(bundle);
            return orionReviewSelectionFragment;
        }

        @NotNull
        public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
            return super.toArrayList(collection);
        }

        @NotNull
        public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
            return super.transformMapValue(map, function1);
        }

        @NotNull
        public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
            return super.update(list, function1, function2);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.individual.OrionReviewSelectionFragment$onActivityCreated$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<OrionReviewSelectionViewModel.UiState, Unit> {
        AnonymousClass2(Object obj) {
            super(1, obj, OrionReviewSelectionFragment.class, "handleViewState", "handleViewState(Lcom/disney/wdpro/ma/orion/ui/review/purchase/individual/OrionReviewSelectionViewModel$UiState;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            invoke((OrionReviewSelectionViewModel.UiState) obj);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void invoke(OrionReviewSelectionViewModel.UiState uiState) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(uiState, "p0");
            ((OrionReviewSelectionFragment) ((CallableReference) this).receiver).handleViewState(uiState);
        }
    }

    public OrionReviewSelectionFragment() {
        g.c<OrionUiPaymentsBottomSheetActivity.OrionUiPaymentSheetData> cVarRegisterForActivityResult = registerForActivityResult(new OrionPaymentsSheetContract(), new g.a() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.i
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(Object obj) throws NoWhenBranchMatchedException {
                OrionReviewSelectionFragment.paymentActivityLauncher$lambda$0(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.paymentActivityLauncher = cVarRegisterForActivityResult;
        this.viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.j
            public final Object invoke() {
                return OrionReviewSelectionFragment.viewModel_delegate$lambda$0(this.a);
            }
        });
        this.REVIEW_SELECTION_CONFIG_KEY = "reviewSelectionConfigKey";
    }

    @JvmStatic
    @NotNull
    public static final OrionReviewSelectionFragment createNewInstance(@NotNull OrionReviewSelectionNavData orionReviewSelectionNavData) {
        return INSTANCE.createNewInstance(orionReviewSelectionNavData);
    }

    private final FragmentOrionReviewSelectionBinding getBinding() {
        FragmentOrionReviewSelectionBinding fragmentOrionReviewSelectionBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionReviewSelectionBinding);
        return fragmentOrionReviewSelectionBinding;
    }

    private final OrionReviewSelectionViewModel getViewModel() {
        return (OrionReviewSelectionViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleViewState(final OrionReviewSelectionViewModel.UiState state) throws NoWhenBranchMatchedException {
        String loadingScreenErrorTitle;
        String loadingScreenErrorMessage;
        CommonContent.CommonErrorBanners errorBanners;
        CommonContent.CommonErrorBanners errorBanners2;
        if (state instanceof OrionReviewSelectionViewModel.UiState.ScreenContentRetrieved) {
            SnowballHeader snowballHeader = this.snowballHeader;
            if (snowballHeader != null) {
                snowballHeader.setHeaderTitle(((OrionReviewSelectionViewModel.UiState.ScreenContentRetrieved) state).getTitle().getText());
            }
            getBinding().btnContinue.setEnabled(false);
            OrionReviewSelectionViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionReviewSelectionViewModel.UiState.ScreenContentRetrieved) state;
            getBinding().btnContinue.setText(screenContentRetrieved.getCta().getText());
            getBinding().btnContinue.setContentDescription(screenContentRetrieved.getCta().getAccessibilityText());
            return;
        }
        r common = null;
        if (state instanceof OrionReviewSelectionViewModel.UiState.UnableToDisplay) {
            getBinding().btnContinue.setVisibility(8);
            r rVar = this.adapter;
            if (rVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                common = rVar;
            }
            OrionReviewSelectionViewModel.UiState.UnableToDisplay unableToDisplay = (OrionReviewSelectionViewModel.UiState.UnableToDisplay) state;
            common.submitList(unableToDisplay.getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.f
                @Override // java.lang.Runnable
                public final void run() {
                    OrionReviewSelectionFragment.handleViewState$lambda$0(this.a);
                }
            });
            getBannerFactory$orion_ui_release().showBannerForMessageType(unableToDisplay.getErrorType(), unableToDisplay.getThrowable(), unableToDisplay.getBannerActionListener());
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.OfferFound) {
            r rVar2 = this.adapter;
            if (rVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                common = rVar2;
            }
            common.submitList(((OrionReviewSelectionViewModel.UiState.OfferFound) state).getItems(), new Runnable() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.g
                @Override // java.lang.Runnable
                public final void run() {
                    OrionReviewSelectionFragment.handleViewState$lambda$1(this.a);
                }
            });
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.PlanStateUpdated) {
            getBinding().btnContinue.setVisibility(0);
            r rVar3 = this.adapter;
            if (rVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                common = rVar3;
            }
            common.submitList(((OrionReviewSelectionViewModel.UiState.PlanStateUpdated) state).getItems());
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.OfferNotAvailable) {
            getBinding().btnContinue.setVisibility(8);
            SnowballHeader snowballHeader2 = this.snowballHeader;
            if (snowballHeader2 != null) {
                snowballHeader2.setHeaderTitle(((OrionReviewSelectionViewModel.UiState.OfferNotAvailable) state).getTitle().getText());
            }
            OrionVistaLoaderOverlay orionVistaLoaderOverlay = this.loaderOverlay;
            if (orionVistaLoaderOverlay != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
            }
            r rVar4 = this.adapter;
            if (rVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                common = rVar4;
            }
            common.submitList(((OrionReviewSelectionViewModel.UiState.OfferNotAvailable) state).getItems());
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.AllGuestsIneligible) {
            r rVar5 = this.adapter;
            if (rVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                rVar5 = null;
            }
            rVar5.submitList(((OrionReviewSelectionViewModel.UiState.AllGuestsIneligible) state).getItems());
            OrionVistaLoaderOverlay orionVistaLoaderOverlay2 = this.loaderOverlay;
            if (orionVistaLoaderOverlay2 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay2, false, 1, null);
            }
            getBinding().btnContinue.setEnabled(false);
            getBinding().btnContinue.setVisibility(0);
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.OrderCreated.CommerceOrderCreated) {
            String asString = RemoteConfigurationKt.getAsString(getRemoteConfig$orion_ui_release(), OrionCommonConstants.MIN_APP_VERSION_FOR_UNIFIED_CHECKOUT_FP_PRODUCT_ANDROID);
            Intent intentCreateIntent = UniversalCheckoutActivity.Companion.createIntent(requireActivity(), ((OrionReviewSelectionViewModel.UiState.OrderCreated.CommerceOrderCreated) state).getBasketJson(), (Calendar) null, new UniversalCheckoutAnalyticsConfiguration("magicaccess/orionselection/", "OrionSelection"), asString != null ? getAppVersionUtils$orion_ui_release().b(asString, false) : false, "ORION_HELP_PHONE", R.anim.do_nothing, R.anim.fade_out);
            OrionVistaLoaderOverlay orionVistaLoaderOverlay3 = this.loaderOverlay;
            if (orionVistaLoaderOverlay3 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay3, false, 1, null);
            }
            com.disney.wdpro.aligator.c navigator = getScreenNavigationHelper().getNavigator();
            if (navigator != null) {
                navigator.o(new IntentNavigationEntry.b(intentCreateIntent).w(com.disney.wdpro.aligator.d.STACK).withAnimations(new com.disney.wdpro.support.anim.c()).m());
                return;
            }
            OrionCMSDocument orionCMSDocument = (OrionCMSDocument) getCmsDynamicData$orion_ui_release().getDocument();
            common = orionCMSDocument != null ? orionCMSDocument.getCommon() : null;
            if (common == null || (errorBanners2 = common.getErrorBanners()) == null || (loadingScreenErrorTitle = errorBanners2.getLoadingScreenErrorTitle()) == null) {
                loadingScreenErrorTitle = OrionPamBWGSRouterViewModel.FALLBACK_ERROR_MESSAGE;
            }
            if (common == null || (errorBanners = common.getErrorBanners()) == null || (loadingScreenErrorMessage = errorBanners.getLoadingScreenErrorMessage()) == null) {
                loadingScreenErrorMessage = "Please go back and try again.";
            }
            showErrorBanner(loadingScreenErrorTitle, loadingScreenErrorMessage, MAStackTraceAtCurrentLocation.Companion.getThrowable());
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.OrderCreated.OneClickOrderCreated) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay4 = this.loaderOverlay;
            if (orionVistaLoaderOverlay4 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay4, false, 1, null);
            }
            OrionReviewSelectionViewModel.UiState.OrderCreated.OneClickOrderCreated oneClickOrderCreated = (OrionReviewSelectionViewModel.UiState.OrderCreated.OneClickOrderCreated) state;
            this.paymentActivityLauncher.a(new OrionUiPaymentsBottomSheetActivity.OrionUiPaymentSheetData(oneClickOrderCreated.getReviewPassThrough(), new OrionPaymentsSheetActivity.PaymentSheetConfiguration(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.INDIVIDUAL, oneClickOrderCreated.getOrderInformation(), new OrionPaymentsSheetActivity.PaymentSheetConfiguration.ExternalNavigationData(oneClickOrderCreated.getOriginDeeplink(), oneClickOrderCreated.getCompletionDeepLink()), CollectionsKt.listOf(oneClickOrderCreated.getAnalyticsPassThrough()), oneClickOrderCreated.getFacilityInfo())));
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.Loading) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay5 = this.loaderOverlay;
            if (orionVistaLoaderOverlay5 != null) {
                OrionVistaLoaderOverlay.show$default(orionVistaLoaderOverlay5, null, null, null, true, 7, null);
                return;
            }
            return;
        }
        if (state instanceof OrionReviewSelectionViewModel.UiState.Error) {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay6 = this.loaderOverlay;
            if (orionVistaLoaderOverlay6 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay6, false, 1, null);
            }
            OrionReviewSelectionViewModel.UiState.Error error = (OrionReviewSelectionViewModel.UiState.Error) state;
            getBannerFactory$orion_ui_release().showBannerForMessageType(error.getErrorType(), error.getThrowable(), error.getBannerActionListener());
            return;
        }
        if (!(state instanceof OrionReviewSelectionViewModel.UiState.ShowErrorDialog)) {
            if (!Intrinsics.areEqual(state, OrionReviewSelectionViewModel.UiState.BannerDismissal.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Banner.dismissCurrentBanner();
        } else {
            OrionVistaLoaderOverlay orionVistaLoaderOverlay7 = this.loaderOverlay;
            if (orionVistaLoaderOverlay7 != null) {
                OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay7, false, 1, null);
            }
            OrionReviewSelectionErrorDialog orionReviewSelectionErrorDialog = new OrionReviewSelectionErrorDialog(((OrionReviewSelectionViewModel.UiState.ShowErrorDialog) state).getDialogContent(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.h
                public final Object invoke() {
                    return OrionReviewSelectionFragment.handleViewState$lambda$4(state);
                }
            });
            orionReviewSelectionErrorDialog.setCancelable(false);
            orionReviewSelectionErrorDialog.show(requireActivity().getSupportFragmentManager(), "tag");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleViewState$lambda$0(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionReviewSelectionFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleViewState$lambda$1(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = orionReviewSelectionFragment.loaderOverlay;
        if (orionVistaLoaderOverlay != null) {
            OrionVistaLoaderOverlay.dismiss$default(orionVistaLoaderOverlay, false, 1, null);
        }
        orionReviewSelectionFragment.getBinding().btnContinue.setEnabled(true);
        orionReviewSelectionFragment.getBinding().btnContinue.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleViewState$lambda$4(OrionReviewSelectionViewModel.UiState uiState) {
        ((OrionReviewSelectionViewModel.UiState.ShowErrorDialog) uiState).getButtonAction().invoke();
        return Unit.INSTANCE;
    }

    private final void initializeRecyclerView() {
        RecyclerView recyclerView = null;
        this.adapter = new MAReviewSelectionAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(Integer.valueOf(MAReviewDateDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewDateDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null)), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewExperienceDetailsPriceDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewExperienceDetailsPriceDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAReviewSelectionPartyListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPartyListDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUseAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(MAYourPartyDelegateAdapter.Companion.getVIEW_TYPE()), new MAYourPartyDelegateAdapter(getAssetRendererFactory(), getScreenConfig().getUseAdmissionTypeIcons())), TuplesKt.to(Integer.valueOf(MAPartyMemberDelegateAdapter.Companion.getVIEW_TYPE()), new MAPartyMemberDelegateAdapter((MAPartyMemberDelegateAdapter.Listener) null, getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAReviewSelectionPlansListDelegateAdapter.Companion.getVIEW_TYPE()), new MAReviewSelectionPlansListDelegateAdapter()), TuplesKt.to(Integer.valueOf(MAUnableToDisplayDelegateAdapter.Companion.getVIEW_TYPE()), new MAUnableToDisplayDelegateAdapter(getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAWarningDelegateAdapter.Companion.getVIEW_TYPE()), new MAWarningDelegateAdapter(getAssetRendererFactory())), TuplesKt.to(Integer.valueOf(MAHyperionButtonDelegateAdapter.Companion.getVIEW_TYPE()), new MAHyperionButtonDelegateAdapter())}));
        RecyclerView recyclerView2 = this.recyclerContainer;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
            recyclerView2 = null;
        }
        recyclerView2.setItemAnimator(new MAViewHolderReUserItemAnimator());
        RecyclerView recyclerView3 = this.recyclerContainer;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
            recyclerView3 = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView3.setAdapter(hVar);
        RecyclerView recyclerView4 = this.recyclerContainer;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerContainer");
        } else {
            recyclerView = recyclerView4;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$0(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        orionReviewSelectionFragment.getViewModel().proceedToPayment();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$1(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        orionReviewSelectionFragment.getViewModel().deleteOffer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void paymentActivityLauncher$lambda$0(final OrionReviewSelectionFragment orionReviewSelectionFragment, Result result) throws NoWhenBranchMatchedException {
        androidx.fragment.app.r activity;
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof Result.Success)) {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Exception exception = ((Result.Failure) result).getException();
            if (exception instanceof OrionPaymentCancelledException) {
                orionReviewSelectionFragment.getViewModel().onPaymentCancelled(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.e
                    public final Object invoke() {
                        return OrionReviewSelectionFragment.paymentActivityLauncher$lambda$0$0(this.a);
                    }
                });
                return;
            } else {
                orionReviewSelectionFragment.getCrashHelper$orion_ui_release().recordHandledException(exception);
                return;
            }
        }
        Result.Success success = (Result.Success) result;
        if (Intrinsics.areEqual(success.getData(), OrionPaymentsSheetActivity.PaymentSheetResult.TimerExpired.INSTANCE)) {
            orionReviewSelectionFragment.getViewModel().refreshOffer();
        } else {
            if (!Intrinsics.areEqual(success.getData(), OrionPaymentsSheetActivity.PaymentSheetResult.BookingSuccess.INSTANCE) || (activity = orionReviewSelectionFragment.getActivity()) == null) {
                return;
            }
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit paymentActivityLauncher$lambda$0$0(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        OrionSelectTimePaymentFailureScreenRefreshViewModel orionSelectTimePaymentFailureScreenRefreshViewModel = orionReviewSelectionFragment.paymentFailureViewModel;
        if (orionSelectTimePaymentFailureScreenRefreshViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paymentFailureViewModel");
            orionSelectTimePaymentFailureScreenRefreshViewModel = null;
        }
        orionSelectTimePaymentFailureScreenRefreshViewModel.onPaymentFailed();
        return Unit.INSTANCE;
    }

    private final void showErrorBanner(String title, String message, Throwable throwable) {
        getMaBannerFactory$orion_ui_release().showBanner(new MABannerConfig(message, title, (MABannerConfig.CtaConfig) null, throwable, 4, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionReviewSelectionViewModel viewModel_delegate$lambda$0(OrionReviewSelectionFragment orionReviewSelectionFragment) {
        return (OrionReviewSelectionViewModel) v1.d(orionReviewSelectionFragment, orionReviewSelectionFragment.getViewModelFactory$orion_ui_release()).a(OrionReviewSelectionViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.a getAppVersionUtils$orion_ui_release() {
        com.disney.wdpro.commons.utils.a aVar = this.appVersionUtils;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appVersionUtils");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getAssetRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.assetRendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("assetRendererFactory");
        return null;
    }

    @NotNull
    public final BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> getBannerFactory$orion_ui_release() {
        BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final StickyEventBus getBus$orion_ui_release() {
        StickyEventBus stickyEventBus = this.bus;
        if (stickyEventBus != null) {
            return stickyEventBus;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bus");
        return null;
    }

    @NotNull
    public final MagicAccessDynamicData<OrionCMSDocument> getCmsDynamicData$orion_ui_release() {
        MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData = this.cmsDynamicData;
        if (magicAccessDynamicData != null) {
            return magicAccessDynamicData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cmsDynamicData");
        return null;
    }

    @NotNull
    public final o getCrashHelper$orion_ui_release() {
        o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MABannerFactory getMaBannerFactory$orion_ui_release() {
        MABannerFactory mABannerFactory = this.maBannerFactory;
        if (mABannerFactory != null) {
            return mABannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("maBannerFactory");
        return null;
    }

    @NotNull
    public final RemoteConfiguration getRemoteConfig$orion_ui_release() {
        RemoteConfiguration remoteConfiguration = this.remoteConfig;
        if (remoteConfiguration != null) {
            return remoteConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
        return null;
    }

    @NotNull
    public final OrionPurchaseReviewScreenConfig getScreenConfig() {
        OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig = this.screenConfig;
        if (orionPurchaseReviewScreenConfig != null) {
            return orionPurchaseReviewScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @NotNull
    public final x getTime$orion_ui_release() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final UniversalCheckoutDataManager getUniversalCheckoutDataManager$orion_ui_release() {
        UniversalCheckoutDataManager universalCheckoutDataManager = this.universalCheckoutDataManager;
        if (universalCheckoutDataManager != null) {
            return universalCheckoutDataManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionReviewSelectionViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionReviewSelectionViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OrionSelectionActivitySubComponentProvider orionSelectionActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionSelectionActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider");
        OrionReviewSelectionSubcomponent.Builder builderReviewSelectionModule = orionSelectionActivitySubComponentProviderRequireActivity.getSelectionActivitySubComponent().getReviewSelectionSubComponentBuilder().reviewSelectionModule(new OrionReviewSelectionModule(this));
        androidx.fragment.app.r activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        builderReviewSelectionModule.oneClickDomainModule(new OrionOneClickDomainModule(activity)).build().inject(this);
        this.snowballHeader = requireActivity().findViewById(R.id.toolbar);
        initializeRecyclerView();
        HyperionButton hyperionButton = getBinding().btnContinue;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnContinue");
        OrionReviewSelectionNavData orionReviewSelectionNavData = null;
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.c
            public final Object invoke() {
                return OrionReviewSelectionFragment.onActivityCreated$lambda$0(this.a);
            }
        }, 1, (Object) null);
        getViewModel().getState().observe(getViewLifecycleOwner(), new OrionReviewSelectionFragment$sam$androidx_lifecycle_Observer$0(new AnonymousClass2(this)));
        OrionReviewSelectionViewModel viewModel = getViewModel();
        List<OrionGuestModel> list = this.eligiblePartyMembers;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eligiblePartyMembers");
            list = null;
        }
        Set<OrionGuestModel> set = CollectionsKt.toSet(list);
        List<OrionGuestModel> list2 = this.ineligiblePartyMembers;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ineligiblePartyMembers");
            list2 = null;
        }
        Set<OrionGuestModel> set2 = CollectionsKt.toSet(list2);
        OrionReviewSelectionNavData orionReviewSelectionNavData2 = this.config;
        if (orionReviewSelectionNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData2 = null;
        }
        String activeGuestId = orionReviewSelectionNavData2.getActiveGuestId();
        OrionReviewSelectionNavData orionReviewSelectionNavData3 = this.config;
        if (orionReviewSelectionNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData3 = null;
        }
        OrionFacilityInfo facilityInfo = orionReviewSelectionNavData3.getFacilityInfo();
        OrionReviewSelectionNavData orionReviewSelectionNavData4 = this.config;
        if (orionReviewSelectionNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData4 = null;
        }
        String productId = orionReviewSelectionNavData4.getProductId();
        OrionReviewSelectionNavData orionReviewSelectionNavData5 = this.config;
        if (orionReviewSelectionNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData5 = null;
        }
        LocalTime availTime = orionReviewSelectionNavData5.getAvailTime();
        OrionReviewSelectionNavData orionReviewSelectionNavData6 = this.config;
        if (orionReviewSelectionNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData6 = null;
        }
        String completionDeepLink = orionReviewSelectionNavData6.getCompletionDeepLink();
        OrionReviewSelectionNavData orionReviewSelectionNavData7 = this.config;
        if (orionReviewSelectionNavData7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData7 = null;
        }
        String attractionName = orionReviewSelectionNavData7.getAttractionName();
        OrionReviewSelectionNavData orionReviewSelectionNavData8 = this.config;
        if (orionReviewSelectionNavData8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData8 = null;
        }
        String parkName = orionReviewSelectionNavData8.getParkName();
        OrionReviewSelectionNavData orionReviewSelectionNavData9 = this.config;
        if (orionReviewSelectionNavData9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionReviewSelectionNavData9 = null;
        }
        String parkId = orionReviewSelectionNavData9.getParkId();
        OrionReviewSelectionNavData orionReviewSelectionNavData10 = this.config;
        if (orionReviewSelectionNavData10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        } else {
            orionReviewSelectionNavData = orionReviewSelectionNavData10;
        }
        viewModel.initFlow(set, set2, activeGuestId, facilityInfo, productId, availTime, completionDeepLink, attractionName, parkName, parkId, orionReviewSelectionNavData.getCanChangeParty(), getScreenConfig().isOneClickPurchaseEnabled(), getScreenConfig().getUseAdmissionTypeIcons());
        OnCloseButtonClickListenerSetter onCloseButtonClickListenerSetterRequireActivity = requireActivity();
        Intrinsics.checkNotNull(onCloseButtonClickListenerSetterRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ui.OnCloseButtonClickListenerSetter");
        onCloseButtonClickListenerSetterRequireActivity.setOnCloseButtonClickListener(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.individual.d
            public final Object invoke() {
                return OrionReviewSelectionFragment.onActivityCreated$lambda$1(this.a);
            }
        });
    }

    public boolean onBackPressed() {
        getViewModel().deleteOffer();
        return false;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.ChangePartyActivityResultListener
    public void onChangePartyActivityResult(int resultCode, @Nullable Intent data) {
        Parcelable parcelable;
        if (resultCode == -1) {
            Parcelable parcelable2 = null;
            if (data != null) {
                if (Build.VERSION.SDK_INT >= 33) {
                    parcelable = (Parcelable) data.getParcelableExtra("changePartyActivityResultKey", OrionChangePartyActivityResult.class);
                } else {
                    Parcelable parcelableExtra = data.getParcelableExtra("changePartyActivityResultKey");
                    parcelable = (OrionChangePartyActivityResult) (parcelableExtra instanceof OrionChangePartyActivityResult ? parcelableExtra : null);
                }
                parcelable2 = (OrionChangePartyActivityResult) parcelable;
            }
            if (parcelable2 instanceof OrionChangePartyActivityResult.ChangeParty) {
                getViewModel().onPartyChanged(((OrionChangePartyActivityResult.ChangeParty) parcelable2).getUpdatedGuests());
            } else {
                getCrashHelper$orion_ui_release().recordHandledException(new OrionChangePartyActivityResultException());
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        OrionReviewSelectionNavData orionReviewSelectionNavData;
        ArrayList parcelableArrayList;
        Parcelable parcelable;
        TraceMachine.startTracing("OrionReviewSelectionFragment");
        ArrayList parcelableArrayList2 = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionReviewSelectionFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionReviewSelectionFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String str = this.REVIEW_SELECTION_CONFIG_KEY;
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(str, OrionReviewSelectionNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(str);
                if (!(parcelable2 instanceof OrionReviewSelectionNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionReviewSelectionNavData) parcelable2;
            }
            orionReviewSelectionNavData = (OrionReviewSelectionNavData) parcelable;
        } else {
            orionReviewSelectionNavData = null;
        }
        if (orionReviewSelectionNavData == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
        this.config = orionReviewSelectionNavData;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            parcelableArrayList = Build.VERSION.SDK_INT >= 33 ? arguments2.getParcelableArrayList(OrionNavBundleConstants.ELIGIBLE_PARTY_KEY, OrionGuestModel.class) : arguments2.getParcelableArrayList(OrionNavBundleConstants.ELIGIBLE_PARTY_KEY);
        } else {
            parcelableArrayList = null;
        }
        if (parcelableArrayList == null) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException2;
        }
        this.eligiblePartyMembers = parcelableArrayList;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            parcelableArrayList2 = Build.VERSION.SDK_INT >= 33 ? arguments3.getParcelableArrayList(OrionNavBundleConstants.INELIGIBLE_PARTY_KEY, OrionGuestModel.class) : arguments3.getParcelableArrayList(OrionNavBundleConstants.INELIGIBLE_PARTY_KEY);
        }
        if (parcelableArrayList2 != null) {
            this.ineligiblePartyMembers = parcelableArrayList2;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException3;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionReviewSelectionFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionReviewSelectionFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionReviewSelectionBinding.inflate(inflater, container, false);
        OrionVistaLoaderOverlay orionVistaLoaderOverlay = getBinding().loaderOverlay;
        Intrinsics.checkNotNull(orionVistaLoaderOverlay);
        OrionVistaLoaderOverlay.configure$default(orionVistaLoaderOverlay, LOADER_TAG, Reflection.getOrCreateKotlinClass(OrionReviewSelectionFragment.class).getSimpleName(), null, null, 12, null);
        this.loaderOverlay = orionVistaLoaderOverlay;
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        this.loaderOverlay = null;
        super.onDestroyView();
        this._binding = null;
    }

    @Subscribe
    public final void onLoginEvent(@NotNull ProfileManager.LoginDataEvent loginDataEvent) {
        Intrinsics.checkNotNullParameter(loginDataEvent, "loginDataEvent");
        getUniversalCheckoutDataManager$orion_ui_release().setJwt((String) null);
        if (loginDataEvent.isSuccess()) {
            getUniversalCheckoutDataManager$orion_ui_release().fetchJwtToken();
        }
    }

    public void onPause() {
        super.onPause();
        getBus$orion_ui_release().unregister(this);
    }

    public void onResume() {
        super.onResume();
        getBus$orion_ui_release().register(this);
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerView = getBinding().reviewDetailsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "reviewDetailsRecyclerView");
        this.recyclerContainer = recyclerView;
        this.paymentFailureViewModel = (OrionSelectTimePaymentFailureScreenRefreshViewModel) v1.e(requireActivity()).a(OrionSelectTimePaymentFailureScreenRefreshViewModel.class);
    }

    public final void setAppVersionUtils$orion_ui_release(@NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.appVersionUtils = aVar;
    }

    public final void setAssetRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.assetRendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setBannerFactory$orion_ui_release(@NotNull BannerFactory<OrionErrors, OrionErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setBus$orion_ui_release(@NotNull StickyEventBus stickyEventBus) {
        Intrinsics.checkNotNullParameter(stickyEventBus, "<set-?>");
        this.bus = stickyEventBus;
    }

    public final void setCmsDynamicData$orion_ui_release(@NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "<set-?>");
        this.cmsDynamicData = magicAccessDynamicData;
    }

    public final void setCrashHelper$orion_ui_release(@NotNull o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setMaBannerFactory$orion_ui_release(@NotNull MABannerFactory mABannerFactory) {
        Intrinsics.checkNotNullParameter(mABannerFactory, "<set-?>");
        this.maBannerFactory = mABannerFactory;
    }

    public final void setRemoteConfig$orion_ui_release(@NotNull RemoteConfiguration remoteConfiguration) {
        Intrinsics.checkNotNullParameter(remoteConfiguration, "<set-?>");
        this.remoteConfig = remoteConfiguration;
    }

    public final void setScreenConfig(@NotNull OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPurchaseReviewScreenConfig, "<set-?>");
        this.screenConfig = orionPurchaseReviewScreenConfig;
    }

    public final void setScreenNavigationHelper(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }

    public final void setTime$orion_ui_release(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setUniversalCheckoutDataManager$orion_ui_release(@NotNull UniversalCheckoutDataManager universalCheckoutDataManager) {
        Intrinsics.checkNotNullParameter(universalCheckoutDataManager, "<set-?>");
        this.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionReviewSelectionViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @NotNull
    public /* bridge */ <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        return super.toArrayList(collection);
    }

    @NotNull
    public /* bridge */ <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        return super.transformMapValue(map, function1);
    }

    @NotNull
    public /* bridge */ <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
        return super.update(list, function1, function2);
    }
}
