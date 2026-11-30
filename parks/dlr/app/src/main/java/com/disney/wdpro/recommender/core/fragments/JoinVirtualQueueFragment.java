package com.disney.wdpro.recommender.core.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.RecommenderBaseFragment;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.onboarding.JoinVQAnalytics;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.di.RecommenderEntryPoint;
import com.disney.wdpro.recommender.core.interfaces.ActivityActions;
import com.disney.wdpro.recommender.core.interfaces.JoinVirtualQueueActions;
import com.disney.wdpro.recommender.core.interfaces.ViewPageActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.model.SList1;
import com.disney.wdpro.recommender.core.themer.MerlinBooleanType;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.core.viewmodels.event.Event;
import com.disney.wdpro.recommender.core.viewmodels.event.JoinVirtualQueueAttempt;
import com.disney.wdpro.recommender.databinding.FragmentJoinVqBinding;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegate;
import com.disney.wdpro.recommender.services.model.FragmentViewBindingDelegateKt;
import com.disney.wdpro.recommender.services.model.GuestType;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.services.model.virtualqueue.GetVirtualQueuesPositionsResponse;
import com.disney.wdpro.recommender.services.model.virtualqueue.JoinQueueResponseStatus;
import com.disney.wdpro.recommender.services.model.virtualqueue.PositionsConflict;
import com.disney.wdpro.recommender.services.model.virtualqueue.V3VirtualQueue;
import com.disney.wdpro.recommender.services.model.virtualqueue.VirtualQueuePosition;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueMainAdapter;
import com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueuePtrHeader;
import com.disney.wdpro.recommender.ui.sticky_headers.StickyHeadersItemDecoration;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballAnimationUtils;
import com.disney.wdpro.recommender.ui.utils.SnowballItemAnimator;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 o2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001oB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\t2\u0006\u0010$\u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u0006J\u0019\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b)\u0010\u000bJ\u0019\u0010*\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u0006J\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b-\u0010\u000bJ\u0017\u0010.\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u000bJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\u0006J\r\u00100\u001a\u00020\t¢\u0006\u0004\b0\u0010\u0006R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00109\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u0018\u0010@\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR(\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bM\u0010N\u0012\u0004\bS\u0010\u0006\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0018\u0010i\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010m¨\u0006p"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment;", "Lcom/disney/wdpro/recommender/core/RecommenderBaseFragment;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "Lcom/disney/wdpro/recommender/core/interfaces/ViewPageActions;", "Lcom/disney/wdpro/recommender/core/interfaces/JoinVirtualQueueActions;", "<init>", "()V", "", "joinVQResponseAsString", "", "navigateToConfirmation", "(Ljava/lang/String;)V", "setupViewObserving", "loadAvailableVirtualQueues", "showNoAvailableQueues", "queueId", "joinVirtualQueue", "handleContinue", "getPartyMakeup", "()Ljava/lang/String;", "getSList1", "Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;", "provider", "inject", "(Lcom/disney/wdpro/recommender/core/di/RecommenderComponentProvider;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "tag", "onErrorBannerRetry", "onErrorBannerDismiss", "onCurrentPageActivate", "onCurrentPageDeactivate", "joinQueue", "navigateToChooseAQueue", "refreshAvailableVirtualQueues", "retryGetVirtualQueues", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics;", "joinVQAnalytics", "Lcom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics;", "getJoinVQAnalytics", "()Lcom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics;", "setJoinVQAnalytics", "(Lcom/disney/wdpro/recommender/core/analytics/onboarding/JoinVQAnalytics;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "viewModel", "Lcom/disney/wdpro/recommender/core/viewmodels/OldOnboardingViewModel;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "headerView", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueuePtrHeader;", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "getSharedPreferences$annotations", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", "binding$delegate", "Lcom/disney/wdpro/recommender/core/utils/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", "binding", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter;", "adapter", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter;", "", "hasRanCurrentPageActivate", "Z", "isVQJoined", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Deprecated(message = "Join Virtual Queue flow is deprecated and will be removed in future releases.")
@Instrumented
@SourceDebugExtension({"SMAP\nJoinVirtualQueueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVirtualQueueFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,538:1\n1400#2,2:539\n13805#2,2:549\n1563#3:541\n1634#3,3:542\n1869#3,2:545\n1869#3,2:547\n37#4,2:551\n*S KotlinDebug\n*F\n+ 1 JoinVirtualQueueFragment.kt\ncom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment\n*L\n270#1:539,2\n400#1:549,2\n484#1:541\n484#1:542,3\n497#1:545,2\n512#1:547,2\n413#1:551,2\n*E\n"})
public final class JoinVirtualQueueFragment extends RecommenderBaseFragment implements ErrorBannerFragment.d, ViewPageActions, JoinVirtualQueueActions {

    @Nullable
    private JoinVirtualQueueMainAdapter adapter;

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, JoinVirtualQueueFragment$binding$2.INSTANCE);

    @Inject
    public FacilityManager facilityManager;
    private boolean hasRanCurrentPageActivate;
    private JoinVirtualQueuePtrHeader headerView;
    private boolean isVQJoined;

    @Inject
    public JoinVQAnalytics joinVQAnalytics;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public com.disney.wdpro.commons.x time;

    @Nullable
    private OldOnboardingViewModel viewModel;

    @Inject
    public androidx.lifecycle.u1.c viewModelFactory;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(JoinVirtualQueueFragment.class, "binding", "getBinding()Lcom/disney/wdpro/recommender/databinding/FragmentJoinVqBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment;", "args", "Landroid/os/Bundle;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ JoinVirtualQueueFragment newInstance$default(Companion companion, Bundle bundle, int i, Object obj) {
            if ((i & 1) != 0) {
                bundle = null;
            }
            return companion.newInstance(bundle);
        }

        @NotNull
        public final JoinVirtualQueueFragment newInstance(@Nullable Bundle args) {
            JoinVirtualQueueFragment joinVirtualQueueFragment = new JoinVirtualQueueFragment();
            joinVirtualQueueFragment.setArguments(args);
            return joinVirtualQueueFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DestinationCode.values().length];
            try {
                iArr[DestinationCode.WDW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[JoinQueueResponseStatus.values().length];
            try {
                iArr2[JoinQueueResponseStatus.INVALID_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[JoinQueueResponseStatus.CLOSED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[JoinQueueResponseStatus.INVALID_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[JoinQueueResponseStatus.RELEASED.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[JoinQueueResponseStatus.OK.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment$onViewCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/recommender/core/fragments/JoinVirtualQueueFragment$onViewCreated$1", "Le80/b;", "Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;", "frame", "", "onRefreshBegin", "(Lcom/disney/wdpro/support/widget/pull_to_refresh/view/PtrBaseContainer;)V", "onRefreshFinish", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements e80.b {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onRefreshFinish$lambda$0(JoinVirtualQueueFragment joinVirtualQueueFragment) {
            joinVirtualQueueFragment.getBinding().pullToRefreshContainer.setEnabled(true);
            return Unit.INSTANCE;
        }

        public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view, View view2) {
            return super.checkCanDoRefresh(ptrBaseContainer, view, view2);
        }

        public void onRefreshBegin(PtrBaseContainer frame) {
            JoinVirtualQueueFragment.this.getBinding().pullToRefreshContainer.setEnabled(false);
            JoinVirtualQueueFragment.this.getBinding().pullToRefreshContainer.showLoadingHeader();
            JoinVirtualQueueFragment.this.loadAvailableVirtualQueues();
        }

        public void onRefreshFinish() {
            final JoinVirtualQueueFragment joinVirtualQueueFragment = JoinVirtualQueueFragment.this;
            joinVirtualQueueFragment.executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.e2
                public final Object invoke() {
                    return JoinVirtualQueueFragment.AnonymousClass1.onRefreshFinish$lambda$0(joinVirtualQueueFragment);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment$showNoAvailableQueues$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.JoinVirtualQueueFragment$showNoAvailableQueues$1", f = "JoinVirtualQueueFragment.kt", i = {}, l = {464}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00071 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $delay;
        int label;
        final /* synthetic */ JoinVirtualQueueFragment this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00071(int i, JoinVirtualQueueFragment joinVirtualQueueFragment, Continuation<? super C00071> continuation) {
            super(2, continuation);
            this.$delay = i;
            this.this$0 = joinVirtualQueueFragment;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00071(this.$delay, this.this$0, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = this.$delay;
                this.label = 1;
                if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PrePlanningFragment prePlanningFragment = this.this$0.getPrePlanningFragment();
            if ((prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null) instanceof JoinVirtualQueueFragment) {
                this.this$0.handleContinue();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentJoinVqBinding getBinding() {
        return (FragmentJoinVqBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final String getPartyMakeup() {
        Object second;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) {
            second = "";
        } else {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(getLinkedGuestUtils().toGuest((ILinkedGuest) it.next()));
            }
            second = getAnalyticsUtils().formatPartyInfo$recommender_lib_release(arrayList).getSecond();
        }
        return (String) second;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final String getSList1() throws NoWhenBranchMatchedException {
        Pair filterItems;
        List<IQueue> list;
        Pair filterItems2;
        List<IQueue> list2;
        String partyMakeup = getPartyMakeup();
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter = this.adapter;
        String headerTitle = joinVirtualQueueMainAdapter != null ? joinVirtualQueueMainAdapter.getHeaderTitle() : null;
        String string = getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueStandbyHeaderTitle);
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter2 = this.adapter;
        int i = 1;
        String str = "";
        if (joinVirtualQueueMainAdapter2 != null && (filterItems2 = joinVirtualQueueMainAdapter2.getFilterItems()) != null && (list2 = (List) filterItems2.getFirst()) != null) {
            int i2 = 1;
            for (IQueue iQueue : list2) {
                SList1.Builder builderType = new SList1.Builder().order(Integer.valueOf(i2)).subOrder(1).partySizeMakeupData(partyMakeup).waitTime(iQueue.getWaitTime()).section(headerTitle).type(ItineraryItem.ItemType.VQ.getValue());
                String externalDefinitionId = iQueue.getExternalDefinitionId();
                str = ((Object) str) + builderType.oneSourceId(externalDefinitionId != null ? StringsKt.substringBefore$default(externalDefinitionId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null).build() + RecommenderConstants.COMMA;
                i2++;
            }
        }
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter3 = this.adapter;
        if (joinVirtualQueueMainAdapter3 != null && (filterItems = joinVirtualQueueMainAdapter3.getFilterItems()) != null && (list = (List) filterItems.getSecond()) != null) {
            for (IQueue iQueue2 : list) {
                SList1.Builder builderType2 = new SList1.Builder().order(Integer.valueOf(i)).subOrder(2).partySizeMakeupData(partyMakeup).waitTime(iQueue2.getWaitTime()).section(string).type(ItineraryItem.ItemType.VQ.getValue());
                String externalDefinitionId2 = iQueue2.getExternalDefinitionId();
                str = ((Object) str) + builderType2.oneSourceId(externalDefinitionId2 != null ? StringsKt.substringBefore$default(externalDefinitionId2, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null) : null).build() + RecommenderConstants.COMMA;
                i++;
            }
        }
        return StringsKt.removeSuffix(str, RecommenderConstants.COMMA);
    }

    public static /* synthetic */ void getSharedPreferences$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void handleContinue() throws NoWhenBranchMatchedException {
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.hideLoader();
        }
        PrePlanningFragment prePlanningFragment2 = getPrePlanningFragment();
        if (prePlanningFragment2 != null) {
            PrePlanningFragment.onContinuePressed$default(prePlanningFragment2, false, 1, null);
        }
    }

    @Deprecated(message = "Feature no longer in use")
    private final void joinVirtualQueue(String queueId) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAvailableVirtualQueues() {
        androidx.lifecycle.r0<Set<String>> r0VarSelectedPriorityExperiences$recommender_lib_release;
        Set<String> set;
        OldOnboardingViewModel oldOnboardingViewModel;
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (r0VarSelectedPriorityExperiences$recommender_lib_release = oldOnboardingViewModel2.selectedPriorityExperiences$recommender_lib_release()) == null || (set = (Set) r0VarSelectedPriorityExperiences$recommender_lib_release.getValue()) == null || (oldOnboardingViewModel = this.viewModel) == null) {
            return;
        }
        oldOnboardingViewModel.getAvailableVirtualQueues$recommender_lib_release(set);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void navigateToConfirmation(String joinVQResponseAsString) throws NoWhenBranchMatchedException {
        com.disney.wdpro.aligator.c baseNavigator;
        int iIntValue;
        String string = getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueCompletionDeepLink);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        Integer merlinStep = prePlanningFragment != null ? prePlanningFragment.getMerlinStep(this) : null;
        if (merlinStep != null && (iIntValue = merlinStep.intValue()) > -1) {
            string = StringsKt.replace$default(string, "5", String.valueOf(iIntValue + 1), false, 4, (Object) null);
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueConfirmationDeepLink)).i(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueCompletionDeepLinkParam), string).i(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueConfirmationJsonResponseParam), joinVQResponseAsString).k();
        ActivityActions activityActions = getActivityActions();
        if (activityActions == null || (baseNavigator = activityActions.getBaseNavigator()) == null) {
            return;
        }
        baseNavigator.o(deepLinkNavigationEntryK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCurrentPageActivate$lambda$0(JoinVirtualQueueFragment joinVirtualQueueFragment) {
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        if (!joinVirtualQueueFragment.hasRanCurrentPageActivate) {
            joinVirtualQueueFragment.getBinding().joinQueueGroup.setVisibility(4);
            PrePlanningFragment prePlanningFragment = joinVirtualQueueFragment.getPrePlanningFragment();
            if (prePlanningFragment != null) {
                prePlanningFragment.showLoader(joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueLoadingMessage));
            }
            OldOnboardingViewModel oldOnboardingViewModel = joinVirtualQueueFragment.viewModel;
            long time = (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? joinVirtualQueueFragment.getTime().w().getTime() : l.longValue();
            JoinVQAnalytics joinVQAnalytics = joinVirtualQueueFragment.getJoinVQAnalytics();
            String simpleName = JoinVirtualQueueFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            joinVQAnalytics.trackJoinVirtualQueuesLoadingScreen(simpleName, time);
            joinVirtualQueueFragment.loadAvailableVirtualQueues();
            joinVirtualQueueFragment.hasRanCurrentPageActivate = true;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x0062 A[PHI: r0
  0x0062: PHI (r0v7 java.lang.String) = (r0v5 java.lang.String), (r0v10 java.lang.String) binds: [B:41:0x007a, B:31:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void onViewCreated$lambda$0(JoinVirtualQueueFragment joinVirtualQueueFragment, View view) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        String ancestorThemePark;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = joinVirtualQueueFragment.viewModel;
        Long l = (oldOnboardingViewModel == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel.selectedDate$recommender_lib_release()) == null) ? null : (Long) r0VarSelectedDate$recommender_lib_release.getValue();
        OldOnboardingViewModel oldOnboardingViewModel2 = joinVirtualQueueFragment.viewModel;
        String strSubstringBefore$default = (oldOnboardingViewModel2 == null || (r0VarSelectedPark$recommender_lib_release2 = oldOnboardingViewModel2.selectedPark$recommender_lib_release()) == null || (facility2 = (Facility) r0VarSelectedPark$recommender_lib_release2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
        String str = "";
        if (strSubstringBefore$default == null || joinVirtualQueueFragment.getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) == null) {
            OldOnboardingViewModel oldOnboardingViewModel3 = joinVirtualQueueFragment.viewModel;
            if (oldOnboardingViewModel3 != null && (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel3.selectedPark$recommender_lib_release()) != null && (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) != null && (ancestorThemePark = facility.getAncestorThemePark()) != null) {
                str = ancestorThemePark;
            }
        } else {
            ItineraryParkHeaderData itineraryParkHeader = joinVirtualQueueFragment.getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName != null && !StringsKt.isBlank(parkName) && itineraryParkHeader != null && (ancestorThemePark = itineraryParkHeader.getParkName()) != null) {
                str = ancestorThemePark;
            }
        }
        if (l != null) {
            joinVirtualQueueFragment.getJoinVQAnalytics().trackJoinVirtualQueue_Skip(l.longValue(), str);
        }
        joinVirtualQueueFragment.handleContinue();
    }

    private final void setupViewObserving() {
        androidx.lifecycle.m0<Event<JoinVirtualQueueAttempt>> joinVirtualQueueAttempt;
        androidx.lifecycle.r0<IQueue[]> r0VarAvailableVirtualQueues$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarAvailableVirtualQueues$recommender_lib_release = oldOnboardingViewModel.availableVirtualQueues$recommender_lib_release()) != null) {
            r0VarAvailableVirtualQueues$recommender_lib_release.observe(getViewLifecycleOwner(), new JoinVirtualQueueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.a2
                public final Object invoke(Object obj) {
                    return JoinVirtualQueueFragment.setupViewObserving$lambda$0(this.a, (IQueue[]) obj);
                }
            }));
        }
        OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
        if (oldOnboardingViewModel2 == null || (joinVirtualQueueAttempt = oldOnboardingViewModel2.getJoinVirtualQueueAttempt()) == null) {
            return;
        }
        joinVirtualQueueAttempt.observe(getViewLifecycleOwner(), new JoinVirtualQueueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.b2
            public final Object invoke(Object obj) {
                return JoinVirtualQueueFragment.setupViewObserving$lambda$1(this.a, (Event) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:69:0x00de  */
    public static final Unit setupViewObserving$lambda$0(JoinVirtualQueueFragment joinVirtualQueueFragment, IQueue[] iQueueArr) throws NoWhenBranchMatchedException {
        androidx.lifecycle.r0<IQueue[]> r0VarAvailableVirtualQueues$recommender_lib_release;
        IQueue[] iQueueArr2;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release;
        Facility facility;
        String ancestorThemePark;
        String str;
        String headerAnalyticsString;
        androidx.lifecycle.r0<Facility> r0VarSelectedPark$recommender_lib_release2;
        Facility facility2;
        String ancestorThemeParkId;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<IQueue[]> r0VarAvailableVirtualQueues$recommender_lib_release2;
        PrePlanningFragment prePlanningFragment = joinVirtualQueueFragment.getPrePlanningFragment();
        if (prePlanningFragment != null && prePlanningFragment.isViewPagerOnFragment(joinVirtualQueueFragment)) {
            OldOnboardingViewModel oldOnboardingViewModel = joinVirtualQueueFragment.viewModel;
            if (((oldOnboardingViewModel == null || (r0VarAvailableVirtualQueues$recommender_lib_release2 = oldOnboardingViewModel.availableVirtualQueues$recommender_lib_release()) == null) ? null : (IQueue[]) r0VarAvailableVirtualQueues$recommender_lib_release2.getValue()) != null) {
                OldOnboardingViewModel oldOnboardingViewModel2 = joinVirtualQueueFragment.viewModel;
                if (oldOnboardingViewModel2 != null && (r0VarAvailableVirtualQueues$recommender_lib_release = oldOnboardingViewModel2.availableVirtualQueues$recommender_lib_release()) != null && (iQueueArr2 = (IQueue[]) r0VarAvailableVirtualQueues$recommender_lib_release.getValue()) != null) {
                    PrePlanningFragment prePlanningFragment2 = joinVirtualQueueFragment.getPrePlanningFragment();
                    if (prePlanningFragment2 != null) {
                        prePlanningFragment2.hideLoader();
                    }
                    if (iQueueArr2.length == 0) {
                        joinVirtualQueueFragment.showNoAvailableQueues();
                    } else {
                        joinVirtualQueueFragment.getBinding().joinQueueGroup.setVisibility(0);
                        OldOnboardingViewModel oldOnboardingViewModel3 = joinVirtualQueueFragment.viewModel;
                        int size = (oldOnboardingViewModel3 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel3.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 1 : list.size();
                        OldOnboardingViewModel oldOnboardingViewModel4 = joinVirtualQueueFragment.viewModel;
                        long time = (oldOnboardingViewModel4 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel4.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? joinVirtualQueueFragment.getTime().w().getTime() : l.longValue();
                        OldOnboardingViewModel oldOnboardingViewModel5 = joinVirtualQueueFragment.viewModel;
                        String strSubstringBefore$default = (oldOnboardingViewModel5 == null || (r0VarSelectedPark$recommender_lib_release2 = oldOnboardingViewModel5.selectedPark$recommender_lib_release()) == null || (facility2 = (Facility) r0VarSelectedPark$recommender_lib_release2.getValue()) == null || (ancestorThemeParkId = facility2.getAncestorThemeParkId()) == null) ? null : StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                        if (strSubstringBefore$default == null || joinVirtualQueueFragment.getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) == null) {
                            OldOnboardingViewModel oldOnboardingViewModel6 = joinVirtualQueueFragment.viewModel;
                            if (oldOnboardingViewModel6 == null || (r0VarSelectedPark$recommender_lib_release = oldOnboardingViewModel6.selectedPark$recommender_lib_release()) == null || (facility = (Facility) r0VarSelectedPark$recommender_lib_release.getValue()) == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
                                ancestorThemePark = "";
                            }
                            str = ancestorThemePark;
                        } else {
                            ItineraryParkHeaderData itineraryParkHeader = joinVirtualQueueFragment.getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
                            String parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                            if (parkName == null || StringsKt.isBlank(parkName)) {
                                str = "";
                            } else {
                                if (itineraryParkHeader == null || (ancestorThemePark = itineraryParkHeader.getParkName()) == null) {
                                    ancestorThemePark = "";
                                }
                                str = ancestorThemePark;
                            }
                        }
                        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter = joinVirtualQueueFragment.adapter;
                        if (joinVirtualQueueMainAdapter == null || !joinVirtualQueueMainAdapter.setVirtualQueues(iQueueArr2)) {
                            joinVirtualQueueFragment.showNoAvailableQueues();
                        } else {
                            JoinVQAnalytics joinVQAnalytics = joinVirtualQueueFragment.getJoinVQAnalytics();
                            String simpleName = JoinVirtualQueueFragment.class.getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            String partyMakeup = joinVirtualQueueFragment.getPartyMakeup();
                            OldOnboardingViewModel oldOnboardingViewModel7 = joinVirtualQueueFragment.viewModel;
                            String itineraryAnalyticsEntitlements$recommender_lib_release = oldOnboardingViewModel7 != null ? oldOnboardingViewModel7.getItineraryAnalyticsEntitlements$recommender_lib_release() : null;
                            String str2 = itineraryAnalyticsEntitlements$recommender_lib_release == null ? "" : itineraryAnalyticsEntitlements$recommender_lib_release;
                            JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter2 = joinVirtualQueueFragment.adapter;
                            joinVQAnalytics.trackJoinVirtualQueuesLoaded(simpleName, iQueueArr2, size, time, str, partyMakeup, str2, (joinVirtualQueueMainAdapter2 == null || (headerAnalyticsString = joinVirtualQueueMainAdapter2.getHeaderAnalyticsString()) == null) ? "" : headerAnalyticsString, joinVirtualQueueFragment.getSList1());
                            joinVirtualQueueFragment.getBinding().pullToRefreshContainer.refreshComplete();
                        }
                    }
                }
            } else {
                PrePlanningFragment prePlanningFragment3 = joinVirtualQueueFragment.getPrePlanningFragment();
                if (prePlanningFragment3 != null) {
                    if (prePlanningFragment3.getPreviousPage() > prePlanningFragment3.getCurrentPage()) {
                        prePlanningFragment3.onBackPressed();
                    } else {
                        joinVirtualQueueFragment.handleContinue();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setupViewObserving$lambda$1(JoinVirtualQueueFragment joinVirtualQueueFragment, Event event) throws NoWhenBranchMatchedException {
        JoinVirtualQueueAttempt joinVirtualQueueAttempt = event != null ? (JoinVirtualQueueAttempt) event.getContentIfNotHandled() : null;
        if ((joinVirtualQueueAttempt != null ? joinVirtualQueueAttempt.getError() : null) != null) {
            int i = WhenMappings.$EnumSwitchMapping$1[joinVirtualQueueAttempt.getError().getResponseStatus().ordinal()];
            if (i == 1 || i == 2 || i == 3 || i == 4) {
                joinVirtualQueueFragment.refreshAvailableVirtualQueues();
            } else {
                joinVirtualQueueFragment.showErrorBanner(joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerText), joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerTitle), joinVirtualQueueFragment, false, false);
            }
        } else if ((joinVirtualQueueAttempt != null ? joinVirtualQueueAttempt.getVirtualQueuePositionsResponse() : null) != null) {
            joinVirtualQueueFragment.getBinding().continueButton.setText(joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.CommonContinue));
            joinVirtualQueueFragment.getBinding().continueButton.setContentDescription(joinVirtualQueueFragment.getBinding().continueButton.getText());
            joinVirtualQueueFragment.refreshAvailableVirtualQueues();
            JoinQueueResponseStatus responseStatus = joinVirtualQueueAttempt.getVirtualQueuePositionsResponse().getResponseStatus();
            if ((responseStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$1[responseStatus.ordinal()]) == 5) {
                GetVirtualQueuesPositionsResponse virtualQueuePositionsResponse = joinVirtualQueueAttempt.getVirtualQueuePositionsResponse();
                ArrayList arrayList = new ArrayList();
                VirtualQueuePosition[] positions = virtualQueuePositionsResponse.getPositions();
                V3VirtualQueue[] queues = virtualQueuePositionsResponse.getQueues();
                if (positions != null && queues != null) {
                    for (final V3VirtualQueue v3VirtualQueue : queues) {
                        Stream stream = Arrays.stream(positions);
                        final Function1 function1 = new Function1() { // from class: com.disney.wdpro.recommender.core.fragments.c2
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(JoinVirtualQueueFragment.setupViewObserving$lambda$1$0$0$0$0(v3VirtualQueue, (VirtualQueuePosition) obj));
                            }
                        };
                        if (stream.anyMatch(new Predicate() { // from class: com.disney.wdpro.recommender.core.fragments.d2
                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj) {
                                return JoinVirtualQueueFragment.setupViewObserving$lambda$1$0$0$0$1(function1, obj);
                            }
                        })) {
                            arrayList.add(v3VirtualQueue);
                        }
                    }
                }
                String json = GsonInstrumentation.toJson(new Gson(), new GetVirtualQueuesPositionsResponse((JoinQueueResponseStatus) null, (V3VirtualQueue[]) arrayList.toArray(new V3VirtualQueue[0]), virtualQueuePositionsResponse.getGuests(), virtualQueuePositionsResponse.getPositions(), (PositionsConflict[]) null, 17, (DefaultConstructorMarker) null));
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                joinVirtualQueueFragment.navigateToConfirmation(json);
            }
        } else {
            joinVirtualQueueFragment.showErrorBanner(joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerText), joinVirtualQueueFragment.getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueQuickFlowErrorBannerTitle), joinVirtualQueueFragment, false, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupViewObserving$lambda$1$0$0$0$0(V3VirtualQueue v3VirtualQueue, VirtualQueuePosition virtualQueuePosition) {
        return Intrinsics.areEqual(virtualQueuePosition.getQueueId(), v3VirtualQueue.getQueueId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setupViewObserving$lambda$1$0$0$0$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void showNoAvailableQueues() throws NoWhenBranchMatchedException {
        getBinding().joinQueueGroup.setVisibility(4);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        if (prePlanningFragment != null) {
            prePlanningFragment.showLoader(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueNoQueuesMessage));
        }
        JoinVQAnalytics joinVQAnalytics = getJoinVQAnalytics();
        String simpleName = JoinVirtualQueueFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        joinVQAnalytics.trackNoJoinVirtualQueuesLoadingScreen(simpleName);
        int i = getRecommenderThemer().getInt(MerlinIntType.JoinVirtualQueueNoQueuesDelayMilliseconds);
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(viewLifecycleOwner), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00071(i, this, null), 3, (Object) null);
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
    public final JoinVQAnalytics getJoinVQAnalytics() {
        JoinVQAnalytics joinVQAnalytics = this.joinVQAnalytics;
        if (joinVQAnalytics != null) {
            return joinVQAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("joinVQAnalytics");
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
    public final SharedPreferences getSharedPreferences() {
        SharedPreferences sharedPreferences = this.sharedPreferences;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.recommender.core.interfaces.JoinVirtualQueueActions
    public void joinQueue(@NotNull String queueId) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        RecommenderEntryPoint entryPoint = getEntryPoint(this.viewModel);
        if (getRecommenderThemer().getBoolean(MerlinBooleanType.UseQuickFlow) && (entryPoint == RecommenderEntryPoint.Onboarding_DayOf_NotOnboarded || entryPoint == RecommenderEntryPoint.Onboarding_PreArrival || entryPoint == RecommenderEntryPoint.Onboarding_DayOf_Onboarded || entryPoint == RecommenderEntryPoint.Onboarding_ParkHopper || getSharedPreferences().getBoolean(RecommenderConstants.REC_FORCE_V3, false))) {
            joinVirtualQueue(queueId);
        } else {
            navigateToChooseAQueue(queueId);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    @Override // com.disney.wdpro.recommender.core.interfaces.JoinVirtualQueueActions
    public void navigateToChooseAQueue(@NotNull String queueId) throws NoWhenBranchMatchedException {
        IQueue iQueue;
        com.disney.wdpro.aligator.c baseNavigator;
        String externalDefinitionId;
        String parkName;
        androidx.lifecycle.r0<List<ILinkedGuest>> r0VarGuestsInParty$recommender_lib_release;
        List list;
        androidx.lifecycle.r0<Long> r0VarSelectedDate$recommender_lib_release;
        Long l;
        androidx.lifecycle.r0<IQueue[]> r0VarAvailableVirtualQueues$recommender_lib_release;
        IQueue[] iQueueArr;
        int iIntValue;
        androidx.lifecycle.r0<Boolean> r0VarHasEnteredPark$recommender_lib_release;
        boolean z;
        String str;
        androidx.lifecycle.r0<String> r0VarSelectedParkId$recommender_lib_release;
        androidx.lifecycle.r0<GuestType> r0VarGuestType$recommender_lib_release;
        Intrinsics.checkNotNullParameter(queueId, "queueId");
        String string = getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueCompletionDeepLink);
        PrePlanningFragment prePlanningFragment = getPrePlanningFragment();
        Integer merlinStep = prePlanningFragment != null ? prePlanningFragment.getMerlinStep(this) : null;
        String ancestorThemePark = "";
        if (merlinStep != null && (iIntValue = merlinStep.intValue()) > -1) {
            int i = iIntValue + 1;
            if (WhenMappings.$EnumSwitchMapping$0[getDestinationCode().ordinal()] == 1) {
                OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
                if (((oldOnboardingViewModel == null || (r0VarGuestType$recommender_lib_release = oldOnboardingViewModel.guestType$recommender_lib_release()) == null) ? null : (GuestType) r0VarGuestType$recommender_lib_release.getValue()) != GuestType.RESORT_GUEST) {
                    RecommenderItineraryUtils.Companion companion = RecommenderItineraryUtils.INSTANCE;
                    OldOnboardingViewModel oldOnboardingViewModel2 = this.viewModel;
                    if (oldOnboardingViewModel2 == null || (r0VarSelectedParkId$recommender_lib_release = oldOnboardingViewModel2.selectedParkId$recommender_lib_release()) == null || (str = (String) r0VarSelectedParkId$recommender_lib_release.getValue()) == null) {
                        str = "";
                    }
                    if (companion.isPreParkOpen(str, getFacilityManager(), getTime())) {
                        z = true;
                    }
                }
                z = false;
            } else {
                OldOnboardingViewModel oldOnboardingViewModel3 = this.viewModel;
                if ((oldOnboardingViewModel3 == null || (r0VarHasEnteredPark$recommender_lib_release = oldOnboardingViewModel3.hasEnteredPark$recommender_lib_release()) == null) ? false : Intrinsics.areEqual(r0VarHasEnteredPark$recommender_lib_release.getValue(), Boolean.TRUE)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            if (z) {
                i = iIntValue + 2;
            }
            string = StringsKt.replace$default(string, "merlinStep=5", "merlinStep=" + i, false, 4, (Object) null);
        }
        DeepLinkNavigationEntry deepLinkNavigationEntryK = new DeepLinkNavigationEntry.b(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueDeepLink)).i(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueDeepLinkQueueIdParam), queueId).i(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueCompletionDeepLinkParam), string).k();
        OldOnboardingViewModel oldOnboardingViewModel4 = this.viewModel;
        if (oldOnboardingViewModel4 != null && (r0VarAvailableVirtualQueues$recommender_lib_release = oldOnboardingViewModel4.availableVirtualQueues$recommender_lib_release()) != null && (iQueueArr = (IQueue[]) r0VarAvailableVirtualQueues$recommender_lib_release.getValue()) != null) {
            int length = iQueueArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    iQueue = null;
                    break;
                }
                IQueue iQueue2 = iQueueArr[i2];
                if (Intrinsics.areEqual(iQueue2.getQueueId(), queueId)) {
                    iQueue = iQueue2;
                    break;
                }
                i2++;
            }
        } else {
            iQueue = null;
            break;
        }
        if (iQueue != null && (externalDefinitionId = iQueue.getExternalDefinitionId()) != null) {
            Facility facility = getFacilityManager().getFacility(externalDefinitionId);
            OldOnboardingViewModel oldOnboardingViewModel5 = this.viewModel;
            long time = (oldOnboardingViewModel5 == null || (r0VarSelectedDate$recommender_lib_release = oldOnboardingViewModel5.selectedDate$recommender_lib_release()) == null || (l = (Long) r0VarSelectedDate$recommender_lib_release.getValue()) == null) ? getTime().w().getTime() : l.longValue();
            OldOnboardingViewModel oldOnboardingViewModel6 = this.viewModel;
            int size = (oldOnboardingViewModel6 == null || (r0VarGuestsInParty$recommender_lib_release = oldOnboardingViewModel6.guestsInParty$recommender_lib_release()) == null || (list = (List) r0VarGuestsInParty$recommender_lib_release.getValue()) == null) ? 1 : list.size();
            if (facility != null) {
                String ancestorThemeParkId = facility.getAncestorThemeParkId();
                Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
                String strSubstringBefore$default = StringsKt.substringBefore$default(ancestorThemeParkId, RecommenderConstants.SEMI_COLON, (String) null, 2, (Object) null);
                if (getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default) != null) {
                    ItineraryParkHeaderData itineraryParkHeader = getRecommenderThemer().getItineraryParkHeader(strSubstringBefore$default);
                    String parkName2 = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
                    if (!(parkName2 == null || StringsKt.isBlank(parkName2)) && itineraryParkHeader != null && (parkName = itineraryParkHeader.getParkName()) != null) {
                        ancestorThemePark = parkName;
                    }
                } else {
                    ancestorThemePark = facility.getAncestorThemePark();
                    Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
                }
                getJoinVQAnalytics().trackJoinVirtualQueueSelect(iQueue, facility, ancestorThemePark, time, size, "standard", getPartyMakeup());
            }
        }
        this.isVQJoined = true;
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
        return inflater.inflate(R.layout.fragment_join_vq, container, false);
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageActivate() {
        executeSecureBinding(new Function0() { // from class: com.disney.wdpro.recommender.core.fragments.z1
            public final Object invoke() {
                return JoinVirtualQueueFragment.onCurrentPageActivate$lambda$0(this.a);
            }
        });
    }

    @Override // com.disney.wdpro.recommender.core.interfaces.ViewPageActions
    public void onCurrentPageDeactivate() {
    }

    public void onErrorBannerDismiss(@Nullable String tag) {
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter = this.adapter;
        if (joinVirtualQueueMainAdapter != null) {
            joinVirtualQueueMainAdapter.updateQueueItem();
        }
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter2 = this.adapter;
        if (joinVirtualQueueMainAdapter2 != null) {
            joinVirtualQueueMainAdapter2.notifyDataSetChanged();
        }
    }

    public void onErrorBannerRetry(@Nullable String tag) {
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        this.hasRanCurrentPageActivate = false;
        if (this.isVQJoined) {
            this.isVQJoined = false;
            getBinding().pullToRefreshContainer.setEnabled(false);
            getBinding().pullToRefreshContainer.showLoadingHeader();
            loadAvailableVirtualQueues();
            getBinding().pullToRefreshContainer.refreshComplete();
        }
    }

    @Override // com.disney.wdpro.recommender.core.RecommenderBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        androidx.lifecycle.r0<RecommenderEntryPoint> r0VarOnboardingFlowEntryPoint$recommender_lib_release;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        setupViewObserving();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        JoinVirtualQueuePtrHeader joinVirtualQueuePtrHeader = new JoinVirtualQueuePtrHeader(contextRequireContext);
        this.headerView = joinVirtualQueuePtrHeader;
        joinVirtualQueuePtrHeader.setRecommenderThemer(getRecommenderThemer());
        PtrDisneyContainer ptrDisneyContainer = getBinding().pullToRefreshContainer;
        e80.c cVar = this.headerView;
        RecommenderEntryPoint recommenderEntryPoint = null;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            cVar = null;
        }
        ptrDisneyContainer.addPtrUIHandler(cVar);
        PtrDisneyContainer ptrDisneyContainer2 = getBinding().pullToRefreshContainer;
        View view2 = this.headerView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            view2 = null;
        }
        ptrDisneyContainer2.setHeaderView(view2);
        getBinding().pullToRefreshContainer.setEnabled(true);
        getBinding().pullToRefreshContainer.setContentDescription(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueuePTRHeaderMessage));
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        if (oldOnboardingViewModel != null && (r0VarOnboardingFlowEntryPoint$recommender_lib_release = oldOnboardingViewModel.onboardingFlowEntryPoint$recommender_lib_release()) != null) {
            recommenderEntryPoint = (RecommenderEntryPoint) r0VarOnboardingFlowEntryPoint$recommender_lib_release.getValue();
        }
        if (recommenderEntryPoint == RecommenderEntryPoint.Onboarding_RopeDrop) {
            loadAvailableVirtualQueues();
        }
        getBinding().pullToRefreshContainer.setPtrHandler(new AnonymousClass1());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter = new JoinVirtualQueueMainAdapter(rVarRequireActivity, this);
        this.adapter = joinVirtualQueueMainAdapter;
        StickyHeadersItemDecoration stickyHeadersItemDecoration = new StickyHeadersItemDecoration(joinVirtualQueueMainAdapter);
        getBinding().rvContent.setItemAnimator(defaultItemAnimator);
        getBinding().rvContent.setLayoutManager(linearLayoutManager);
        getBinding().rvContent.setAdapter(this.adapter);
        getBinding().rvContent.addItemDecoration(stickyHeadersItemDecoration);
        getBinding().continueButton.setText(getRecommenderThemer().getString(MerlinStringType.JoinVirtualQueueContinueCta));
        getBinding().continueButton.setContentDescription(getBinding().continueButton.getText());
        getBinding().continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.core.fragments.y1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) throws NoWhenBranchMatchedException {
                JoinVirtualQueueFragment.onViewCreated$lambda$0(this.a, view3);
            }
        });
    }

    public final void refreshAvailableVirtualQueues() {
        JoinVirtualQueueMainAdapter joinVirtualQueueMainAdapter;
        androidx.lifecycle.r0<IQueue[]> r0VarAvailableVirtualQueues$recommender_lib_release;
        OldOnboardingViewModel oldOnboardingViewModel = this.viewModel;
        IQueue[] iQueueArr = (oldOnboardingViewModel == null || (r0VarAvailableVirtualQueues$recommender_lib_release = oldOnboardingViewModel.availableVirtualQueues$recommender_lib_release()) == null) ? null : (IQueue[]) r0VarAvailableVirtualQueues$recommender_lib_release.getValue();
        if (iQueueArr == null || (joinVirtualQueueMainAdapter = this.adapter) == null) {
            return;
        }
        joinVirtualQueueMainAdapter.setVirtualQueues(iQueueArr);
    }

    public final void retryGetVirtualQueues() {
        loadAvailableVirtualQueues();
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setJoinVQAnalytics(@NotNull JoinVQAnalytics joinVQAnalytics) {
        Intrinsics.checkNotNullParameter(joinVQAnalytics, "<set-?>");
        this.joinVQAnalytics = joinVQAnalytics;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setTime(@NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    public final void setViewModelFactory(@NotNull androidx.lifecycle.u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
