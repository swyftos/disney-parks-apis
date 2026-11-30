package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.CreatePartyAnalytics;
import com.disney.wdpro.recommender.core.analytics.onboarding.ExperiencesAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.CreatePartyActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.manager.RecommenderManager;
import com.disney.wdpro.recommender.core.model.PreferenceCategory;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.ValidatePartyAttempt;
import com.disney.wdpro.recommender.databinding.FragmentCreatePartyBinding;
import com.disney.wdpro.recommender.services.model.AnimUtils;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.IneligibleGuest;
import com.disney.wdpro.recommender.services.model.PerformanceUtils;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.ui.common.ChatWithCastFooterAdapter;
import com.disney.wdpro.recommender.ui.create_party.CreatePartyMainAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 ¤\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002¤\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0007J\u001d\u0010\u001d\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\"\u001a\u00020\b2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\b2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J-\u00101\u001a\u0004\u0018\u0001002\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\b2\u0006\u00103\u001a\u0002002\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u0010\u0007J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u0010\u0007J\u000f\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\b8\u0010\u0007J)\u0010=\u001a\u00020\b2\u0006\u00109\u001a\u00020\u000e2\u0006\u0010:\u001a\u00020\u000e2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010\u0007J\u0019\u0010A\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010\u0007J\u000f\u0010E\u001a\u00020\bH\u0016¢\u0006\u0004\bE\u0010\u0007J\u0017\u0010G\u001a\u00020\b2\u0006\u0010F\u001a\u00020\u000eH\u0016¢\u0006\u0004\bG\u0010\u0011J\u0017\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010H\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010JJ\u000f\u0010L\u001a\u00020\u000eH\u0016¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\b¢\u0006\u0004\bN\u0010\u0007R\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R!\u0010\u008f\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u0090\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001c\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0093\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0019\u0010\u0096\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010\u0098\u0001\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u0098\u0001\u0010\u0097\u0001\u001a\u0005\b\u0099\u0001\u0010\f\"\u0005\b\u009a\u0001\u0010JR\u001f\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001f\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009c\u0001R \u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u009e\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010\u009c\u0001R\u0019\u0010 \u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010\u0097\u0001R\u0019\u0010¡\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010\u0097\u0001R\u0019\u0010¢\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0097\u0001R\u0019\u0010£\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u0097\u0001¨\u0006¥\u0001"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/CreatePartyFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/CreatePartyActions;", "Lcom/disney/wdpro/recommender/ui/common/ChatWithCastFooterAdapter$CastChatActions;", "<init>", "()V", "", "handleContinue", "", "checkAndDisplayPartyRelatedErrorBanners", "()Z", "validateParty", "", "partySizeLimit", "showPartySizeLimitBanner", "(I)V", "showNoValidGuestBanner", "isValidPartySize", "(I)Z", "loadLinkedTickets", "", "partyMakeUp", "()Ljava/lang/String;", "setupViewObserving", "", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "linkedGuests", "processLinkedGuestsUpdate", "(Ljava/util/List;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/event/Event;", "Lcom/disney/wdpro/recommender/core/viewmodels/event/ValidatePartyAttempt;", "event", "processValidatePartyAttempt", "(Lcom/disney/wdpro/recommender/core/viewmodels/event/Event;)V", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onCurrentPageActivate", "onCurrentPageDeactivate", "onResume", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroyView", "tag", "onErrorBannerDismiss", "(Ljava/lang/String;)V", "onErrorBannerRetry", "onChatWithCastClicked", "showLinkTicket", "size", "updatedPartySize", "selected", "toggledSelectAll", "(Z)V", "toggledGuestSelection", "getPartySizeLimit", "()I", "retryGetLinkedGuests", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "recommenderManager", "Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "getRecommenderManager", "()Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;", "setRecommenderManager", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderManager;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "createPartyAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "getCreatePartyAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;", "setCreatePartyAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/CreatePartyAnalytics;)V", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "experiencesAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "getExperiencesAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;", "setExperiencesAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/ExperiencesAnalytics;)V", "Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", "binding", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "inlineLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/create_party/CreatePartyMainAdapter;", "needsRefresh", "Z", "awaitingValidatePartyResponse", "getAwaitingValidatePartyResponse", "setAwaitingValidatePartyResponse", "selectedGuests", "Ljava/util/List;", "unselectedGuests", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "ineligibleGuests", "hasCheckedForLinkedGuests", "hasLinkedTicketAttempt", "hasProcessedLinkedGuests", "hasProcessedIneligibleGuests", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCreatePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/recommender/core/fragments/CreatePartyFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,603:1\n295#2,2:604\n1869#2,2:606\n295#2,2:608\n774#2:610\n865#2,2:611\n1563#2:613\n1634#2,3:614\n774#2:617\n865#2,2:618\n774#2:620\n865#2,2:621\n1788#2,4:624\n774#2:629\n865#2,2:630\n13805#3:623\n13806#3:628\n*S KotlinDebug\n*F\n+ 1 CreatePartyFragment.kt\ncom/disney/wdpro/recommender/core/fragments/CreatePartyFragment\n*L\n322#1:604,2\n327#1:606,2\n363#1:608,2\n422#1:610\n422#1:611,2\n438#1:613\n438#1:614,3\n494#1:617\n494#1:618,2\n495#1:620\n495#1:621,2\n519#1:624,4\n554#1:629\n554#1:630,2\n517#1:623\n517#1:628\n*E\n"})
public final class CreatePartyFragment extends RecommenderBaseFragment implements ViewPageActions, ErrorBannerFragment.d, CreatePartyActions, ChatWithCastFooterAdapter.CastChatActions {

    @Nullable
    private CreatePartyMainAdapter adapter;
    private boolean awaitingValidatePartyResponse;

    @Inject
    public CreatePartyAnalytics createPartyAnalytics;

    @Inject
    public ExperiencesAnalytics experiencesAnalytics;

    @Inject
    public FacilityManager facilityManager;
    private boolean hasCheckedForLinkedGuests;
    private boolean hasLinkedTicketAttempt;
    private boolean hasProcessedIneligibleGuests;
    private boolean hasProcessedLinkedGuests;

    @Nullable
    private VistaRadialLoader inlineLoader;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;
    private boolean needsRefresh;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public RecommenderManager recommenderManager;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(CreatePartyFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentCreatePartyBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, CreatePartyFragment$binding$2.INSTANCE);

    @NotNull
    private List<? extends ILinkedGuest> selectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<? extends ILinkedGuest> unselectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<V3LinkedGuest> ineligibleGuests = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/CreatePartyFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/CreatePartyFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ CreatePartyFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final CreatePartyFragment newInstance(@Nullable Bundle args) {
            CreatePartyFragment createPartyFragment = new CreatePartyFragment();
            createPartyFragment.setArguments(args);
            return createPartyFragment;
        }

        private Companion() {
        }
    }

    private final boolean checkAndDisplayPartyRelatedErrorBanners() {
        Object next;
        ILinkedGuest iLinkedGuest;
        Boolean bool;
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        final int partySizeLimit = getPartySizeLimit();
        if (!isValidPartySize(partySizeLimit)) {
            showPartySizeLimitBanner(partySizeLimit);
            return false;
        }
        if (getDestinationCode() == DestinationCode.WDW) {
            Iterator<T> it = this.selectedGuests.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                iLinkedGuest = (ILinkedGuest) next;
                Boolean boolIsPrimaryGuest = iLinkedGuest.isPrimaryGuest();
                bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolIsPrimaryGuest, bool)) {
                    break;
                }
            } while (!Intrinsics.areEqual(iLinkedGuest.isManagedGuest(), bool));
            if (next == null) {
                showNoValidGuestBanner();
                return false;
            }
        }
        if (getDestinationCode() == DestinationCode.DLR) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = this.selectedGuests.iterator();
            while (it2.hasNext()) {
                String parkPassParkId = ((ILinkedGuest) it2.next()).getParkPassParkId();
                if (parkPassParkId == null) {
                    parkPassParkId = "";
                }
                if (parkPassParkId.length() > 0 && !arrayList.contains(parkPassParkId)) {
                    arrayList.add(parkPassParkId);
                }
            }
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            boolean isParkHopperFlow = oldOnboardingViewModel != null ? oldOnboardingViewModel.getIsParkHopperFlow() : false;
            if (arrayList.size() > 1 && !isParkHopperFlow) {
                showErrorBanner(recommenderThemer.getString(MerlinStringType.CreatePartyMixedParksErrorMessage), recommenderThemer.getString(MerlinStringType.CreatePartyMixedParksErrorTitle), new ErrorBannerFragment.d() { // from class: com.disney.wdpro.recommender.core.fragments.CreatePartyFragment$checkAndDisplayPartyRelatedErrorBanners$1$mixedPartyErrorBannerListener$1
                    public void onErrorBannerDismiss(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        this.this$0.getBinding().continueButton.setEnabled(!this.this$0.selectedGuests.isEmpty() && this.this$0.isValidPartySize(partySizeLimit));
                    }

                    public void onErrorBannerRetry(String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                    }
                }, false, false);
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentCreatePartyBinding getBinding() {
        return (FragmentCreatePartyBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleContinue() {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        com.disney.wdpro.commons.x time = getTime();
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        long jOrTodayTrimedTime = DateTimeUtilsKt.orTodayTrimedTime(time, (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue());
        CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
        int size = this.selectedGuests.size();
        String strPartyMakeUp = partyMakeUp();
        if (strPartyMakeUp == null) {
            strPartyMakeUp = "";
        }
        createPartyAnalytics.trackCreatePartyContinue(size, strPartyMakeUp, jOrTodayTrimedTime);
        getBinding().continueButton.setEnabled(false);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment == null || !prePlanningFragment.isDownForMaintenance()) {
            validateParty();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isValidPartySize(int partySizeLimit) {
        List selectedGuests;
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        return ((createPartyMainAdapter == null || (selectedGuests = createPartyMainAdapter.getSelectedGuests()) == null) ? 0 : selectedGuests.size()) <= partySizeLimit;
    }

    private final void loadLinkedTickets() {
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarIneligibleLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        this.needsRefresh = false;
        this.hasCheckedForLinkedGuests = true;
        getBinding().continueButton.setEnabled(false);
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        List list = (oldOnboardingViewModel == null || (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel.linkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarLinkedGuests$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        List list2 = (oldOnboardingViewModel2 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel2.guestsInParty$recommender_lib_release()) == null) ? null : (List) r0VarGuestsInParty$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        List list3 = (oldOnboardingViewModel3 == null || (r0VarIneligibleLinkedGuests$recommender_lib_release = oldOnboardingViewModel3.ineligibleLinkedGuests$recommender_lib_release()) == null) ? null : (List) r0VarIneligibleLinkedGuests$recommender_lib_release.getValue();
        if (list == null || list2 == null || list.isEmpty()) {
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 != null) {
                oldOnboardingViewModel4.getLinkedGuests$recommender_lib_release();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!list2.contains((ILinkedGuest) obj)) {
                arrayList.add(obj);
            }
        }
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter != null) {
            createPartyMainAdapter.setGuests(list2, arrayList, list3);
        }
        getBinding().getRoot().setVisibility(0);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            PrePlanningFragment.fadeIn$default(prePlanningFragment2, null, 1, null);
        }
        getBinding().continueButton.setEnabled(!list2.isEmpty());
    }

    private final String partyMakeUp() {
        List<? extends ILinkedGuest> list = this.selectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
        }
        return (String) getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList).getSecond();
    }

    private final void processLinkedGuestsUpdate(List<? extends ILinkedGuest> linkedGuests) {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        int i;
        getBinding().continueButton.setAlpha(1.0f);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
        List<? extends ILinkedGuest> list = linkedGuests;
        if (list.isEmpty() && this.ineligibleGuests.isEmpty()) {
            CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
            if (createPartyMainAdapter != null) {
                createPartyMainAdapter.setGuests(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            this.selectedGuests = CollectionsKt.emptyList();
            this.unselectedGuests = CollectionsKt.emptyList();
            this.ineligibleGuests = CollectionsKt.emptyList();
            getBinding().getRoot().setVisibility(0);
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.hideLoader();
            }
            getBinding().continueButton.setEnabled(false);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("numGuests", Integer.valueOf(linkedGuests.size()));
            PerformanceUtils performanceUtils = PerformanceUtils.INSTANCE;
            com.disney.wdpro.analytics.o oVar = ((com.disney.wdpro.commons.f) this).crashHelper;
            Intrinsics.checkNotNullExpressionValue(oVar, "crashHelper");
            RecyclerView recyclerView = getBinding().rvContent;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "rvContent");
            performanceUtils.logLoadTime(oVar, RecommenderConstants.CHOOSE_PARTY_SCREEN, recyclerView, linkedHashMap);
            List<? extends ILinkedGuest> list2 = linkedGuests;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (((ILinkedGuest) obj).getSelected()) {
                    arrayList.add(obj);
                }
            }
            this.selectedGuests = arrayList;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (!((ILinkedGuest) obj2).getSelected()) {
                    arrayList2.add(obj2);
                }
            }
            this.unselectedGuests = arrayList2;
            getBinding().getRoot().setVisibility(0);
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.hideLoader();
            }
            CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
            if (createPartyMainAdapter2 != null) {
                createPartyMainAdapter2.setGuests(this.selectedGuests, this.unselectedGuests, this.ineligibleGuests);
            }
            getBinding().continueButton.setEnabled(!this.selectedGuests.isEmpty());
        }
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || !oldOnboardingViewModel.getIsLinkedGuestsAttempted()) {
            return;
        }
        int size = list.size() + this.ineligibleGuests.size();
        List list3 = (List) oldOnboardingViewModel.linkedGuests$recommender_lib_release().getValue();
        Long l = null;
        Integer numValueOf = list3 != null ? Integer.valueOf(list3.size()) : null;
        ArrayList arrayList3 = new ArrayList();
        for (IneligibleGuest.MissingEntitlement missingEntitlement : IneligibleGuest.MissingEntitlement.values()) {
            String str = missingEntitlement.getValue() + RecommenderConstants.COLON;
            List<V3LinkedGuest> list4 = this.ineligibleGuests;
            if ((list4 instanceof Collection) && list4.isEmpty()) {
                i = 0;
            } else {
                Iterator<T> it = list4.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((V3LinkedGuest) it.next()).getMissingEntitlement() == missingEntitlement && (i = i + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            if (i > 0) {
                arrayList3.add(str + i);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, RecommenderConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
        String str2 = "Eligible:" + numValueOf + ",Ineligible:" + this.ineligibleGuests.size();
        if (!StringsKt.isBlank(strJoinToString$default)) {
            str2 = str2 + RecommenderConstants.COMMA + strJoinToString$default;
        }
        String str3 = str2;
        CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
        String simpleName = CreatePartyFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        int size2 = this.selectedGuests.size();
        String strPartyMakeUp = partyMakeUp();
        if (strPartyMakeUp == null) {
            strPartyMakeUp = "";
        }
        String str4 = strPartyMakeUp;
        com.disney.wdpro.commons.x time = getTime();
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel2.selectedDate$recommender_lib_release()) != null) {
            l = (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        }
        createPartyAnalytics.trackCreatePartyLoaded(simpleName, size, str3, size2, str4, DateTimeUtilsKt.orTodayTrimedTime(time, l));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void processValidatePartyAttempt(Event<ValidatePartyAttempt> event) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarIneligibleLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        if (this.awaitingValidatePartyResponse) {
            this.awaitingValidatePartyResponse = false;
            ValidatePartyAttempt validatePartyAttemptPeekContent = event.peekContent();
            Object[] objArr = (Object[]) validatePartyAttemptPeekContent.getConflicts().getValue();
            List<? extends ILinkedGuest> list2 = null;
            if (objArr != null && objArr.length != 0) {
                getBinding().getRoot().setVisibility(4);
                PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
                if (prePlanningFragment != null) {
                    OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                    if (oldOnboardingViewModel != null && (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) != null) {
                        list2 = (List) r0VarGuestsInParty$recommender_lib_release.getValue();
                    }
                    prePlanningFragment.showJamFragment(list2, (Conflict[]) validatePartyAttemptPeekContent.getConflicts().getValue());
                    return;
                }
                return;
            }
            getBinding().getRoot().setVisibility(0);
            OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
            if (oldOnboardingViewModel2 != null) {
                oldOnboardingViewModel2.updateSelectedGuests$recommender_lib_release(this.selectedGuests);
            }
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if (oldOnboardingViewModel3 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel3.linkedGuests$recommender_lib_release()) != null && (list = (List) r0VarLinkedGuests$recommender_lib_release.getValue()) != null && !list.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!this.selectedGuests.contains((ILinkedGuest) obj)) {
                        arrayList.add(obj);
                    }
                }
                this.unselectedGuests = arrayList;
                CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
                if (createPartyMainAdapter != null) {
                    createPartyMainAdapter.setGuests(this.selectedGuests, arrayList, this.ineligibleGuests);
                }
                getBinding().continueButton.setEnabled(!this.selectedGuests.isEmpty());
            }
            OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
            if (oldOnboardingViewModel4 != null && (r0VarIneligibleLinkedGuests$recommender_lib_release = oldOnboardingViewModel4.ineligibleLinkedGuests$recommender_lib_release()) != null) {
            }
            CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
            if (createPartyMainAdapter2 != null) {
                createPartyMainAdapter2.setGuests(this.selectedGuests, this.unselectedGuests, this.ineligibleGuests);
            }
            if (validatePartyAttemptPeekContent.getPriorityExperiences().getValue() == null) {
                if (validatePartyAttemptPeekContent.getConflicts().getValue() == null) {
                    PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
                    if (prePlanningFragment2 != null) {
                        prePlanningFragment2.hideLoader();
                    }
                    PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
                    if (prePlanningFragment3 != null) {
                        PrePlanningFragment.fadeIn$default(prePlanningFragment3, null, 1, null);
                    }
                    showErrorBanner(getRecommenderThemer().getString(MerlinStringType.CreatePartyValidatePartyErrorMessage), getRecommenderThemer().getString(MerlinStringType.CreatePartyValidatePartyErrorTitle), null, false, false);
                    return;
                }
                return;
            }
            PrePlanningFragment prePlanningFragment4 = getPrePlanningFragment();
            if (prePlanningFragment4 != null) {
                prePlanningFragment4.hideLoader();
            }
            OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
            if (((oldOnboardingViewModel5 == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel5.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue()) == RecommenderEntryPoint.Onboarding_ParkHopper) {
                PrePlanningFragment prePlanningFragment5 = getPrePlanningFragment();
                if (prePlanningFragment5 != null) {
                    PrePlanningFragment.onContinuePressed$default(prePlanningFragment5, false, 1, null);
                    return;
                }
                return;
            }
            PrePlanningFragment prePlanningFragment6 = getPrePlanningFragment();
            if (prePlanningFragment6 != null) {
                PrePlanningFragment.onContinuePressed$default(prePlanningFragment6, false, 1, null);
            }
        }
    }

    private final void setupViewObserving() {
        androidx.lifecycle.m0<Event<ValidatePartyAttempt>> validatePartyAttempt;
        androidx.lifecycle.r0<PreferenceCategory> r0VarPriorityExperiences$recommender_lib_release;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<List<V3LinkedGuest>> r0VarIneligibleLinkedGuests$recommender_lib_release;
        androidx.lifecycle.r0<Conflict[]> r0VarConflicts$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarConflicts$recommender_lib_release = oldOnboardingViewModel.conflicts$recommender_lib_release()) != null) {
            r0VarConflicts$recommender_lib_release.observe(getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.c
                public final Object invoke(Object obj) {
                    return CreatePartyFragment.setupViewObserving$lambda$0(this.a, (Conflict[]) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 != null && (r0VarIneligibleLinkedGuests$recommender_lib_release = oldOnboardingViewModel2.ineligibleLinkedGuests$recommender_lib_release()) != null) {
            r0VarIneligibleLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.d
                public final Object invoke(Object obj) {
                    return CreatePartyFragment.setupViewObserving$lambda$1(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
        if (oldOnboardingViewModel3 != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel3.linkedGuests$recommender_lib_release()) != null) {
            r0VarLinkedGuests$recommender_lib_release.observe(getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.e
                public final Object invoke(Object obj) {
                    return CreatePartyFragment.setupViewObserving$lambda$2(this.a, (List) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarPriorityExperiences$recommender_lib_release = oldOnboardingViewModel4.priorityExperiences$recommender_lib_release()) != null) {
            r0VarPriorityExperiences$recommender_lib_release.observe(getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.f
                public final Object invoke(Object obj) {
                    return CreatePartyFragment.setupViewObserving$lambda$3(this.a, (PreferenceCategory) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
        if (oldOnboardingViewModel5 == null || (validatePartyAttempt = oldOnboardingViewModel5.getValidatePartyAttempt()) == null) {
            return;
        }
        validatePartyAttempt.observe(getViewLifecycleOwner(), new CreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.g
            public final Object invoke(Object obj) {
                return CreatePartyFragment.setupViewObserving$lambda$4(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$0(CreatePartyFragment createPartyFragment, Conflict[] conflictArr) {
        if (conflictArr != null && conflictArr.length != 0) {
            createPartyFragment.getBinding().getRoot().setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$1(CreatePartyFragment createPartyFragment, List list) {
        OldOnboardingViewModel oldOnboardingViewModel;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarLinkedGuests$recommender_lib_release;
        List<? extends ILinkedGuest> list2;
        if (list != null) {
            createPartyFragment.ineligibleGuests = list;
            CreatePartyMainAdapter createPartyMainAdapter = createPartyFragment.adapter;
            if (createPartyMainAdapter != null) {
                createPartyMainAdapter.setGuests(createPartyFragment.selectedGuests, createPartyFragment.unselectedGuests, list);
            }
        }
        createPartyFragment.hasProcessedIneligibleGuests = true;
        if (createPartyFragment.hasProcessedLinkedGuests && (oldOnboardingViewModel = createPartyFragment.viewModel) != null && (r0VarLinkedGuests$recommender_lib_release = oldOnboardingViewModel.linkedGuests$recommender_lib_release()) != null && (list2 = (List) r0VarLinkedGuests$recommender_lib_release.getValue()) != null) {
            createPartyFragment.processLinkedGuestsUpdate(list2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$2(CreatePartyFragment createPartyFragment, List list) {
        createPartyFragment.hasProcessedLinkedGuests = true;
        if (list != null && createPartyFragment.hasProcessedIneligibleGuests) {
            createPartyFragment.processLinkedGuestsUpdate(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupViewObserving$lambda$3(CreatePartyFragment createPartyFragment, PreferenceCategory preferenceCategory) {
        if (preferenceCategory == null) {
            createPartyFragment.getBinding().getRoot().setVisibility(4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$4(CreatePartyFragment createPartyFragment, Event event) throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = createPartyFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.isViewPagerOnFragment(createPartyFragment)) {
            Intrinsics.checkNotNull(event);
            createPartyFragment.processValidatePartyAttempt(event);
        }
        return Unit.INSTANCE;
    }

    private final void showNoValidGuestBanner() {
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        showErrorBanner(recommenderThemer.getString(MerlinStringType.CreatePartyNoValidGuestErrorMessage), recommenderThemer.getString(MerlinStringType.CreatePartyNoValidGuestErrorTitle), null, false, false);
    }

    private final void showPartySizeLimitBanner(int partySizeLimit) {
        RecommenderThemer recommenderThemer = getRecommenderThemer();
        showErrorBanner(recommenderThemer.getString(MerlinStringType.CreatePartyPartySizeLimitErrorMessage), recommenderThemer.getString(MerlinStringType.CreatePartyPartySizeLimitErrorTitle, MapsKt.mapOf(TuplesKt.to("numGuests", String.valueOf(partySizeLimit)))), null, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    private final void validateParty() {
        String guestId;
        List<? extends ILinkedGuest> selectedGuests;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        List selectedGuests2;
        Object next;
        if (checkAndDisplayPartyRelatedErrorBanners()) {
            CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
            RecommenderEntryPoint recommenderEntryPoint = null;
            if (createPartyMainAdapter == null || (selectedGuests2 = createPartyMainAdapter.getSelectedGuests()) == null) {
                guestId = "";
            } else {
                Iterator it = selectedGuests2.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ILinkedGuest) next).isPrimaryGuest(), Boolean.TRUE));
                ILinkedGuest iLinkedGuest = (ILinkedGuest) next;
                if (iLinkedGuest == null || (guestId = iLinkedGuest.getGuestId()) == null) {
                    guestId = "";
                }
            }
            CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
            if (createPartyMainAdapter2 == null || (selectedGuests = createPartyMainAdapter2.getSelectedGuests()) == null) {
                return;
            }
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                PrePlanningFragment.fadeOut$default(prePlanningFragment, null, 1, null);
            }
            OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
            if (oldOnboardingViewModel != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
                recommenderEntryPoint = (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
            }
            if (recommenderEntryPoint == RecommenderEntryPoint.Onboarding_ParkHopper) {
                ExperiencesAnalytics experiencesAnalytics = getExperiencesAnalytics();
                String name = CreatePartyFragment.class.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                experiencesAnalytics.trackLoadingFavoriteExperiences$recommender_lib_release(name, (oldOnboardingViewModel2 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel2.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 0 : list.size());
            } else {
                ExperiencesAnalytics experiencesAnalytics2 = getExperiencesAnalytics();
                String simpleName = CreatePartyFragment.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                experiencesAnalytics2.trackLoadingFavoriteExperiences$recommender_lib_release(simpleName, selectedGuests.size());
            }
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.showLoader(getRecommenderThemer().getString(MerlinStringType.CreatePartyTransitionDescription));
            }
            this.awaitingValidatePartyResponse = true;
            OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
            if (oldOnboardingViewModel3 != null) {
                oldOnboardingViewModel3.validateParty$recommender_lib_release(selectedGuests, guestId);
            }
        }
    }

    public final boolean getAwaitingValidatePartyResponse() {
        return this.awaitingValidatePartyResponse;
    }

    @NotNull
    public final CreatePartyAnalytics getCreatePartyAnalytics() {
        CreatePartyAnalytics createPartyAnalytics = this.createPartyAnalytics;
        if (createPartyAnalytics != null) {
            return createPartyAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyAnalytics");
        return null;
    }

    @NotNull
    public final ExperiencesAnalytics getExperiencesAnalytics() {
        ExperiencesAnalytics experiencesAnalytics = this.experiencesAnalytics;
        if (experiencesAnalytics != null) {
            return experiencesAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("experiencesAnalytics");
        return null;
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public int getPartySizeLimit() {
        androidx.lifecycle.r0<Integer> r0VarPartySizeLimit$recommender_lib_release;
        Integer num;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        return (oldOnboardingViewModel == null || (r0VarPartySizeLimit$recommender_lib_release = oldOnboardingViewModel.partySizeLimit$recommender_lib_release()) == null || (num = (Integer) r0VarPartySizeLimit$recommender_lib_release.getValue()) == null) ? getRecommenderThemer().getInt(MerlinIntType.CreatePartyPartySizeLimit) : num.intValue();
    }

    @NotNull
    public final RecommenderManager getRecommenderManager() {
        RecommenderManager recommenderManager = this.recommenderManager;
        if (recommenderManager != null) {
            return recommenderManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recommenderManager");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.x getTime() {
        com.disney.wdpro.commons.x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    @NotNull
    public final androidx.lifecycle.u1.c getViewModelFactory() {
        androidx.lifecycle.u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    protected void inject(@NotNull RecommenderComponentProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        super.inject(provider);
        provider.getRecommenderComponent().inject(this);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (resultCode == -1 && this.needsRefresh) {
            getRecommenderManager().cleanCache();
            loadLinkedTickets();
        }
    }

    public void onChatWithCastClicked() {
        com.disney.wdpro.aligator.c baseNavigator;
        getCreatePartyAnalytics().trackCreatePartyChat();
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.ChatWithCastFooterCtaDeepLink)).k();
        ActivityActions activityActions = getActivityActions();
        if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
            return;
        }
        baseNavigator.o(deepLinkNavigationEntryK);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        this.viewModel = (OldOnboardingViewModel) androidx.lifecycle.v1.f(requireActivity(), getViewModelFactory()).a(OldOnboardingViewModel.class);
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_create_party, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        if (getView() != null) {
            getBinding().getRoot().setVisibility(4);
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                PrePlanningFragment.fadeOut$default(prePlanningFragment, null, 1, null);
            }
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                prePlanningFragment2.showLoader(getRecommenderThemer().getString(MerlinStringType.CreatePartyLoadingDescription));
            }
            CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
            String simpleName = CreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            createPartyAnalytics.trackLoadingGuests(simpleName);
            loadLinkedTickets();
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
        this.awaitingValidatePartyResponse = false;
        this.hasProcessedIneligibleGuests = false;
        this.hasProcessedLinkedGuests = false;
    }

    public void onDestroyView() {
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        this.inlineLoader = null;
        super/*com.disney.wdpro.commons.f*/.onDestroyView();
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
    }

    public void onErrorBannerRetry(@Nullable String tag) {
        getBinding().continueButton.setAlpha(AnimUtils.SCALE_DOWN);
        getBinding().continueButton.setEnabled(false);
        getBinding().spinnerAnimationView.setVisibility(0);
        VistaRadialLoader vistaRadialLoader = this.inlineLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.setVisibility(0);
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.u();
        }
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        if (this.hasLinkedTicketAttempt) {
            this.hasLinkedTicketAttempt = false;
            PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.exitFlow();
                return;
            }
            return;
        }
        if (this.needsRefresh) {
            getBinding().getRoot().setVisibility(4);
            PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
            if (prePlanningFragment2 != null) {
                PrePlanningFragment.fadeOut$default(prePlanningFragment2, null, 1, null);
            }
            PrePlanningFragment prePlanningFragment3 = getPrePlanningFragment();
            if (prePlanningFragment3 != null) {
                prePlanningFragment3.showLoader(getRecommenderThemer().getString(MerlinStringType.CreatePartyLoadingDescription));
            }
            CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
            String simpleName = CreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            createPartyAnalytics.trackLoadingGuests(simpleName);
            getRecommenderManager().cleanCache();
            loadLinkedTickets();
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        getRecommenderThemer().refreshDocuments();
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.CreatePartyContinueCta));
        getBinding().continueButton.setEnabled(false);
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.handleContinue();
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        CreatePartyMainAdapter createPartyMainAdapter = new CreatePartyMainAdapter(rVarRequireActivity, (oldOnboardingViewModel == null || (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) == null) ? null : (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue(), this, this);
        this.adapter = createPartyMainAdapter;
        StickyHeadersItemDecoration stickyHeadersItemDecoration = new StickyHeadersItemDecoration(createPartyMainAdapter);
        getBinding().rvContent.setItemAnimator(defaultItemAnimator);
        getBinding().rvContent.setLayoutManager(linearLayoutManager);
        getBinding().rvContent.setAdapter(this.adapter);
        getBinding().rvContent.addItemDecoration(stickyHeadersItemDecoration);
        getBinding().spinnerAnimationView.setVisibility(8);
        VistaRadialLoader vistaRadialLoader = getBinding().loader;
        this.inlineLoader = vistaRadialLoader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.i(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i("", "", (Integer) null, 4, (DefaultConstructorMarker) null), com.disney.wdpro.support.radial_spinner.h.SMALL, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a("RecommenderCreatePartyLoader", Reflection.getOrCreateKotlinClass(CreatePartyFragment.class).getSimpleName(), com.disney.wdpro.analytics.t.c.MA, com.disney.wdpro.analytics.t.b.PARTIAL, MapsKt.emptyMap()));
        }
        VistaRadialLoader vistaRadialLoader2 = this.inlineLoader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.setVisibility(8);
        }
    }

    public final void retryGetLinkedGuests() {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.CreatePartyLoadingDescription));
        }
        CreatePartyAnalytics createPartyAnalytics = getCreatePartyAnalytics();
        String simpleName = CreatePartyFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        createPartyAnalytics.trackLoadingGuests(simpleName);
        loadLinkedTickets();
    }

    public final void setAwaitingValidatePartyResponse(boolean z) {
        this.awaitingValidatePartyResponse = z;
    }

    public final void setCreatePartyAnalytics(@NotNull CreatePartyAnalytics createPartyAnalytics) {
        Intrinsics.checkNotNullParameter(createPartyAnalytics, "<set-?>");
        this.createPartyAnalytics = createPartyAnalytics;
    }

    public final void setExperiencesAnalytics(@NotNull ExperiencesAnalytics experiencesAnalytics) {
        Intrinsics.checkNotNullParameter(experiencesAnalytics, "<set-?>");
        this.experiencesAnalytics = experiencesAnalytics;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setParkAppConfiguration(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setRecommenderManager(@NotNull RecommenderManager recommenderManager) {
        Intrinsics.checkNotNullParameter(recommenderManager, "<set-?>");
        this.recommenderManager = recommenderManager;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void showLinkTicket() {
        com.disney.wdpro.aligator.c baseNavigator;
        getCreatePartyAnalytics().trackCreatePartyLinkTicketOrPass();
        this.hasLinkedTicketAttempt = true;
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.CreatePartyLinkTicketsDeeplink)).k();
        ActivityActions activityActions = getActivityActions();
        if (activityActions != null && (baseNavigator = activityActions.getBaseNavigator()) != null) {
            baseNavigator.o(deepLinkNavigationEntryK);
        }
        this.needsRefresh = true;
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void toggledGuestSelection(boolean selected) {
        List<? extends ILinkedGuest> listEmptyList;
        List<? extends ILinkedGuest> listEmptyList2;
        PrePlanningFragment prePlanningFragment;
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("accessibility") : null;
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && accessibilityManager.isEnabled() && (prePlanningFragment = getPrePlanningFragment()) != null) {
            prePlanningFragment.requestFragmentNameFocusForAccessibility();
        }
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter == null || (listEmptyList = createPartyMainAdapter.getSelectedGuests()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.selectedGuests = listEmptyList;
        CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
        if (createPartyMainAdapter2 == null || (listEmptyList2 = createPartyMainAdapter2.getUnselectedGuests()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        this.unselectedGuests = listEmptyList2;
        String strPartyMakeUp = partyMakeUp();
        if (strPartyMakeUp == null) {
            strPartyMakeUp = "";
        }
        String strValueOf = String.valueOf(this.selectedGuests.size());
        if (selected) {
            getCreatePartyAnalytics().trackCreatePartyAddGuest(strPartyMakeUp, strValueOf);
        } else {
            getCreatePartyAnalytics().trackCreatePartyRemoveGuest(strPartyMakeUp, strValueOf);
        }
        int partySizeLimit = getPartySizeLimit();
        if (!selected || isValidPartySize(partySizeLimit)) {
            return;
        }
        showPartySizeLimitBanner(partySizeLimit);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void toggledSelectAll(boolean selected) {
        List<? extends ILinkedGuest> listEmptyList;
        List<? extends ILinkedGuest> listEmptyList2;
        int partySizeLimit = getPartySizeLimit();
        if (selected && !isValidPartySize(partySizeLimit)) {
            showPartySizeLimitBanner(partySizeLimit);
            return;
        }
        CreatePartyMainAdapter createPartyMainAdapter = this.adapter;
        if (createPartyMainAdapter == null || (listEmptyList = createPartyMainAdapter.getSelectedGuests()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        this.selectedGuests = listEmptyList;
        CreatePartyMainAdapter createPartyMainAdapter2 = this.adapter;
        if (createPartyMainAdapter2 == null || (listEmptyList2 = createPartyMainAdapter2.getUnselectedGuests()) == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        this.unselectedGuests = listEmptyList2;
        String strPartyMakeUp = partyMakeUp();
        if (strPartyMakeUp == null) {
            strPartyMakeUp = "";
        }
        String strValueOf = String.valueOf(this.selectedGuests.size());
        if (selected) {
            getCreatePartyAnalytics().trackCreatePartySelectAll(strPartyMakeUp, strValueOf);
        } else {
            getCreatePartyAnalytics().trackCreatePartyUnselectAll(strPartyMakeUp, strValueOf);
        }
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.CreatePartyActions
    public void updatedPartySize(int size) {
        getBinding().continueButton.setEnabled(size > 0);
    }
}
