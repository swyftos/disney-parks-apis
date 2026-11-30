package com.disney.wdpro.virtualqueue.core.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.ConflictActions;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.event.JoinQueueEvent;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentConflictBinding;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.PositionsResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.SnowballAnimationUtils;
import com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator;
import com.disney.wdpro.virtualqueue.ui.conflict.ConflictGuestAdapter;
import com.disney.wdpro.virtualqueue.ui.conflict.ConflictMainAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.q1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0006\u0086\u0001\u0087\u0001\u0085\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u001d\u0010\f\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0006J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0006J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0006J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J!\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0006J\u0019\u0010*\u001a\u00020\u00072\b\u0010\"\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\b*\u0010+J'\u00101\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u001d\u00104\u001a\u00020\u00072\f\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b4\u0010\rJ\u000f\u00105\u001a\u00020\u0012H\u0016¢\u0006\u0004\b5\u00106R\"\u00108\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001d\u0010f\u001a\u0004\u0018\u00010a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u001c\u0010j\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u001c\u0010m\u001a\b\u0012\u0004\u0012\u00020l0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010kR\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010kR\u0016\u0010n\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010p\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010r\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010qR\u0016\u0010s\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR.\u0010w\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020v0u8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R\u0016\u0010}\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010oR\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0084\u0001\u001a\u00030\u0081\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001¨\u0006\u0088\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/ConflictActions;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "handleContinueButton", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "joinQueue", "(Ljava/util/List;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;", "event", "onJoinQueue", "(Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;)V", "", "tryAgain", "handleJoinError", "(Z)V", "showGenericErrorMessage", "showTryAgainErrorMessage", "showQueueClosedErrorMessage", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "response", "showConfirmation", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "onActivityCreated", "(Landroid/os/Bundle;)V", "", "conflictTitle", "conflictMessage", "", "numGuestsInBucket", "guestRemoved", "(Ljava/lang/String;Ljava/lang/String;I)V", "guestsReadyToGo", "allConflictsResolved", "onBackPressed", "()Z", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$Factory;", "conflictGuestAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$Factory;", "getConflictGuestAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$Factory;", "setConflictGuestAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictGuestAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConflictBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConflictBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "guestsInParty", "Ljava/util/List;", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "initialConflicts", "totalPartySize", "I", VirtualQueueConstants.CONTENT_ID, "Ljava/lang/String;", "completionDeepLink", VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, "Z", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "notEligibleGuestCount", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictMainAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/conflict/ConflictMainAdapter;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "ConflictGuestsInParty", "ConflictList", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,384:1\n1374#2:385\n1460#2,5:386\n1563#2:391\n1634#2,3:392\n*S KotlinDebug\n*F\n+ 1 ConflictFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment\n*L\n117#1:385\n117#1:386,5\n227#1:391\n227#1:392,3\n*E\n"})
public final class ConflictFragment extends VirtualQueueBaseFragment implements ConflictActions, bn.a, kotlinx.coroutines.p0 {
    private ConflictMainAdapter adapter;

    @Inject
    public ConflictGuestAdapter.Factory conflictGuestAdapterFactory;

    @Inject
    public FacilityUtils facilityUtils;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;
    private int notEligibleGuestCount;

    @Inject
    public PerformanceTracking performanceTracking;
    private Queue queue;
    private boolean suppressCloseOnConfirmation;
    private int totalPartySize;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(ConflictFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentConflictBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, ConflictFragment$binding$2.INSTANCE);

    @NotNull
    private List<LinkedGuest> guestsInParty = CollectionsKt.emptyList();

    @NotNull
    private List<Conflict> initialConflicts = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> guestsReadyToGo = CollectionsKt.emptyList();

    @NotNull
    private String contentId = "";

    @NotNull
    private String completionDeepLink = "";

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment;", "guestsInParty", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "queueToJoin", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "conflicts", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "completionDeepLink", "", VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ConflictFragment newInstance(@NotNull List<LinkedGuest> guestsInParty, @NotNull Queue queueToJoin, @NotNull List<Conflict> conflicts, @NotNull String completionDeepLink, boolean suppressCloseOnConfirmation) {
            Intrinsics.checkNotNullParameter(guestsInParty, "guestsInParty");
            Intrinsics.checkNotNullParameter(queueToJoin, "queueToJoin");
            Intrinsics.checkNotNullParameter(conflicts, "conflicts");
            Intrinsics.checkNotNullParameter(completionDeepLink, "completionDeepLink");
            ConflictFragment conflictFragment = new ConflictFragment();
            Bundle bundle = new Bundle();
            ArrayList arrayListJ = q1.j(guestsInParty);
            Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
            bundle.putSerializable(VirtualQueueConstants.LINKED_GUESTS_IN_PARTY, new ConflictGuestsInParty(arrayListJ));
            bundle.putSerializable(VirtualQueueConstants.QUEUE_PARAM, queueToJoin);
            ArrayList arrayListJ2 = q1.j(conflicts);
            Intrinsics.checkNotNullExpressionValue(arrayListJ2, "newArrayList(...)");
            bundle.putSerializable("conflicts", new ConflictList(arrayListJ2));
            bundle.putSerializable("completionDeepLink", completionDeepLink);
            bundle.putBoolean(VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, suppressCloseOnConfirmation);
            conflictFragment.setArguments(bundle);
            return conflictFragment;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment$ConflictGuestsInParty;", "Ljava/io/Serializable;", "guests", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getGuests", "()Ljava/util/ArrayList;", "setGuests", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ConflictGuestsInParty implements Serializable {

        @NotNull
        private ArrayList<LinkedGuest> guests;

        public ConflictGuestsInParty(@NotNull ArrayList<LinkedGuest> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "guests");
            this.guests = arrayList;
        }

        @NotNull
        public final ArrayList<LinkedGuest> getGuests() {
            return this.guests;
        }

        public final void setGuests(@NotNull ArrayList<LinkedGuest> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.guests = arrayList;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/ConflictFragment$ConflictList;", "Ljava/io/Serializable;", "conflicts", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/util/ArrayList;)V", "getConflicts", "()Ljava/util/ArrayList;", "setConflicts", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class ConflictList implements Serializable {

        @NotNull
        private ArrayList<Conflict> conflicts;

        public ConflictList(@NotNull ArrayList<Conflict> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "conflicts");
            this.conflicts = arrayList;
        }

        @NotNull
        public final ArrayList<Conflict> getConflicts() {
            return this.conflicts;
        }

        public final void setConflicts(@NotNull ArrayList<Conflict> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.conflicts = arrayList;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JoinQueueErrorResponseStatus.values().length];
            try {
                iArr[JoinQueueErrorResponseStatus.INVALID_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JoinQueueErrorResponseStatus.PAUSED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JoinQueueErrorResponseStatus.CLOSED_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment$joinQueue$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment$joinQueue$1", f = "ConflictFragment.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $guestIds;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<String> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConflictFragment.this.new AnonymousClass1(this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = ConflictFragment.this.getVirtualQueueManager();
                Queue queue = ConflictFragment.this.queue;
                if (queue == null) {
                    Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
                    queue = null;
                }
                String queueId = queue.getQueueId();
                List<String> list = this.$guestIds;
                this.label = 1;
                obj = virtualQueueManager.joinQueue(queueId, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ConflictFragment.this.onJoinQueue((JoinQueueEvent) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    private final VqFragmentConflictBinding getBinding() {
        return (VqFragmentConflictBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleContinueButton() {
        if (this.guestsReadyToGo.isEmpty()) {
            return;
        }
        joinQueue(this.guestsReadyToGo);
    }

    private final void handleJoinError(boolean tryAgain) {
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        List<LinkedGuest> list = this.guestsReadyToGo;
        Queue queue = this.queue;
        if (queue == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue = null;
        }
        VirtualQueueAnalytics.trackConflictContinue$default(virtualQueueAnalytics, list, queue, null, 4, null);
        if (tryAgain) {
            showTryAgainErrorMessage();
        } else {
            showGenericErrorMessage();
        }
    }

    static /* synthetic */ void handleJoinError$default(ConflictFragment conflictFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        conflictFragment.handleJoinError(z);
    }

    private final void joinQueue(List<LinkedGuest> guests) {
        Button button;
        VqFragmentConflictBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        ConflictMainAdapter conflictMainAdapter = this.adapter;
        if (conflictMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            conflictMainAdapter = null;
        }
        conflictMainAdapter.showLoading();
        ConflictMainAdapter conflictMainAdapter2 = this.adapter;
        if (conflictMainAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            conflictMainAdapter2 = null;
        }
        Queue queue = this.queue;
        if (queue == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue = null;
        }
        conflictMainAdapter2.setGuests(guests, queue);
        List<LinkedGuest> list = guests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkedGuest) it.next()).getGuestId());
        }
        kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(arrayList, null), 3, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onJoinQueue(JoinQueueEvent event) {
        Queue queue;
        ConflictMainAdapter conflictMainAdapter = null;
        Queue queue2 = null;
        if (event.isSuccess()) {
            GetPositionsResponse successResponse = event.getSuccessResponse();
            if (successResponse == null || successResponse.getResponseStatus() != PositionsResponseStatus.OK) {
                handleJoinError$default(this, false, 1, null);
            } else {
                if (successResponse.getPositions().isEmpty()) {
                    VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
                    List<LinkedGuest> list = this.guestsReadyToGo;
                    Queue queue3 = this.queue;
                    if (queue3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
                        queue = null;
                    } else {
                        queue = queue3;
                    }
                    VirtualQueueAnalytics.trackConflictContinue$default(virtualQueueAnalytics, list, queue, null, 4, null);
                } else {
                    VirtualQueueAnalytics virtualQueueAnalytics2 = getVirtualQueueAnalytics();
                    List<LinkedGuest> list2 = this.guestsReadyToGo;
                    Queue queue4 = this.queue;
                    if (queue4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
                    } else {
                        queue2 = queue4;
                    }
                    virtualQueueAnalytics2.trackConflictContinue(list2, queue2, String.valueOf(successResponse.getPositions().get(0).getBoardingGroup()));
                }
                getVirtualQueueAnalytics().trackLocation(getLocationMonitor());
                this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_SUCCESS.getAttrName());
                showConfirmation(successResponse);
            }
        } else {
            JoinQueueErrorResponse errorResponse = event.getErrorResponse();
            this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_FAILURE.getAttrName());
            if (errorResponse != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[errorResponse.getResponseStatus().ordinal()];
                if (i == 1) {
                    ConflictMainAdapter conflictMainAdapter2 = this.adapter;
                    if (conflictMainAdapter2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    } else {
                        conflictMainAdapter = conflictMainAdapter2;
                    }
                    conflictMainAdapter.updateGuestConflicts(errorResponse.getConflicts());
                } else if (i == 2 || i == 3) {
                    showQueueClosedErrorMessage();
                } else {
                    handleJoinError(errorResponse.getHttpStatus() == 429);
                }
            } else {
                handleJoinError$default(this, false, 1, null);
            }
        }
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.guestsReadyToGo.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.GUESTS_IN_CONFLICT_END.getAttrName(), Integer.valueOf(this.notEligibleGuestCount));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
    }

    private final void showConfirmation(GetPositionsResponse response) {
        ActivityActions.navigateTo$default(getActivityActions(), VirtualQueueConfirmationFragment.INSTANCE.newInstance(response, this.completionDeepLink, this.suppressCloseOnConfirmation, this.contentId), new com.disney.wdpro.support.anim.g(), true, false, false, 24, null);
    }

    private final void showGenericErrorMessage() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, this.contentId, false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, this.contentId, false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment.showGenericErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                ConflictFragment.this.getActivityActions().navigateBack();
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    private final void showQueueClosedErrorMessage() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedMessage, this.contentId, false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedTitle, this.contentId, false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment.showQueueClosedErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                androidx.fragment.app.r activity = ConflictFragment.this.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    private final void showTryAgainErrorMessage() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorMessage, this.contentId, false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorTitle, this.contentId, false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment.showTryAgainErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                ConflictFragment.this.getActivityActions().navigateBack();
            }

            public void onErrorBannerRetry(String tag) {
                ConflictFragment.this.handleContinueButton();
            }
        }, true, false);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ConflictActions
    public void allConflictsResolved(@NotNull List<LinkedGuest> guestsReadyToGo) {
        Button button;
        Intrinsics.checkNotNullParameter(guestsReadyToGo, "guestsReadyToGo");
        this.guestsReadyToGo = guestsReadyToGo;
        Queue queue = null;
        if (!guestsReadyToGo.isEmpty()) {
            ActivityActions.setTitle$default(getActivityActions(), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NsfReadyHeader, this.contentId, false, 4, null), false, 2, null);
            VqFragmentConflictBinding binding = getBinding();
            if (binding == null || (button = binding.continueButton) == null) {
                return;
            }
            button.setEnabled(true);
            return;
        }
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        int i = this.totalPartySize;
        int i2 = this.notEligibleGuestCount;
        Queue queue2 = this.queue;
        if (queue2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
        } else {
            queue = queue2;
        }
        virtualQueueAnalytics.trackConflictRemoveAll(i, i2, queue.getName());
        getActivityActions().navigateBack();
    }

    @NotNull
    public final ConflictGuestAdapter.Factory getConflictGuestAdapterFactory() {
        ConflictGuestAdapter.Factory factory = this.conflictGuestAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("conflictGuestAdapterFactory");
        return null;
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final Map<String, Object> getEventAttributes() {
        return this.eventAttributes;
    }

    @NotNull
    public final FacilityUtils getFacilityUtils() {
        FacilityUtils facilityUtils = this.facilityUtils;
        if (facilityUtils != null) {
            return facilityUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityUtils");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @NotNull
    public final PerformanceTracking getPerformanceTracking() {
        PerformanceTracking performanceTracking = this.performanceTracking;
        if (performanceTracking != null) {
            return performanceTracking;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTracking");
        return null;
    }

    @NotNull
    public final VirtualQueueAnalytics getVirtualQueueAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.virtualQueueAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueAnalytics");
        return null;
    }

    @NotNull
    public final VirtualQueueManager getVirtualQueueManager() {
        VirtualQueueManager virtualQueueManager = this.virtualQueueManager;
        if (virtualQueueManager != null) {
            return virtualQueueManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueManager");
        return null;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.ConflictActions
    public void guestRemoved(@NotNull String conflictTitle, @NotNull String conflictMessage, int numGuestsInBucket) {
        Intrinsics.checkNotNullParameter(conflictTitle, "conflictTitle");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        Queue queue = this.queue;
        if (queue == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue = null;
        }
        virtualQueueAnalytics.trackConflictRemoveGuest(queue.getName(), conflictTitle, conflictMessage, numGuestsInBucket, this.totalPartySize);
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Queue queue;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Queue queue2 = null;
        ActivityActions.setTitle$default(getActivityActions(), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NsfHeader, this.contentId, false, 4, null), false, 2, null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        FacilityUtils facilityUtils = getFacilityUtils();
        Queue queue3 = this.queue;
        if (queue3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue3 = null;
        }
        Facility facility = facilityUtils.getFacility(queue3.getExternalDefinitionId());
        String ancestorThemePark = facility != null ? facility.getAncestorThemePark() : null;
        if (ancestorThemePark == null) {
            ancestorThemePark = "";
        }
        String str = ancestorThemePark;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        VirtualQueueThemer vqThemer = getVqThemer();
        Queue queue4 = this.queue;
        if (queue4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue = null;
        } else {
            queue = queue4;
        }
        this.adapter = new ConflictMainAdapter(rVarRequireActivity, this, vqThemer, queue, str, getConflictGuestAdapterFactory());
        VqFragmentConflictBinding binding = getBinding();
        if (binding != null && (recyclerView3 = binding.itemList) != null) {
            recyclerView3.setItemAnimator(defaultItemAnimator);
        }
        VqFragmentConflictBinding binding2 = getBinding();
        if (binding2 != null && (recyclerView2 = binding2.itemList) != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        VqFragmentConflictBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView = binding3.itemList) != null) {
            ConflictMainAdapter conflictMainAdapter = this.adapter;
            if (conflictMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                conflictMainAdapter = null;
            }
            recyclerView.setAdapter(conflictMainAdapter);
        }
        ConflictMainAdapter conflictMainAdapter2 = this.adapter;
        if (conflictMainAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            conflictMainAdapter2 = null;
        }
        List<LinkedGuest> list = this.guestsInParty;
        List<Conflict> list2 = this.initialConflicts;
        Queue queue5 = this.queue;
        if (queue5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
        } else {
            queue2 = queue5;
        }
        conflictMainAdapter2.setGuestsAndQueue(list, list2, queue2);
    }

    public boolean onBackPressed() {
        getVirtualQueueAnalytics().trackBackPress();
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_BACK_PRESSED.getAttrName());
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), this.guestsReadyToGo);
        this.eventAttributes.put(PerformanceTrackingAttribute.GUESTS_IN_CONFLICT_END.getAttrName(), Integer.valueOf(this.notEligibleGuestCount));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        return false;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.vq_fragment_conflict, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable(VirtualQueueConstants.LINKED_GUESTS_IN_PARTY);
            if (serializable instanceof ConflictGuestsInParty) {
                this.guestsInParty = ((ConflictGuestsInParty) serializable).getGuests();
            }
            Serializable serializable2 = arguments.getSerializable(VirtualQueueConstants.QUEUE_PARAM);
            Queue queue = serializable2 instanceof Queue ? (Queue) serializable2 : null;
            if (queue == null) {
                queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
            }
            this.queue = queue;
            String string = arguments.getString(VirtualQueueConstants.QUEUE_CONTENT_ID_PARAM, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.contentId = string;
            String string2 = arguments.getString("completionDeepLink", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.completionDeepLink = string2;
            this.suppressCloseOnConfirmation = arguments.getBoolean(VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, false);
            Serializable serializable3 = arguments.getSerializable("conflicts");
            Intrinsics.checkNotNull(serializable3, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.core.fragments.ConflictFragment.ConflictList");
            this.initialConflicts = ((ConflictList) serializable3).getConflicts();
            this.totalPartySize = this.guestsInParty.size();
            List<Conflict> list = this.initialConflicts;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                CollectionsKt.addAll(arrayList, ((Conflict) it.next()).getGuestIds());
            }
            this.notEligibleGuestCount = CollectionsKt.distinct(arrayList).size();
        }
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String ancestorThemePark;
        FrameLayout frameLayout;
        Button button;
        Button button2;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        FacilityUtils facilityUtils = getFacilityUtils();
        Queue queue = this.queue;
        Queue queue2 = null;
        if (queue == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue = null;
        }
        Facility facility = facilityUtils.getFacility(queue.getExternalDefinitionId());
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        String str = ancestorThemePark;
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        List<Conflict> list = this.initialConflicts;
        int i = this.totalPartySize;
        int i2 = this.notEligibleGuestCount;
        Queue queue3 = this.queue;
        if (queue3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
            queue3 = null;
        }
        String name = queue3.getName();
        String simpleName = ConflictFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        virtualQueueAnalytics.trackConflictLoad(list, i, i2, name, simpleName, str);
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.CONFLICT_SCREEN.getScreenName());
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.totalPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.GUESTS_IN_CONFLICT_START.getAttrName(), Integer.valueOf(this.notEligibleGuestCount));
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        Queue queue4 = this.queue;
        if (queue4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(VirtualQueueConstants.QUEUE_PARAM);
        } else {
            queue2 = queue4;
        }
        if (queue2.getGuestIdMode() != QueueGuestIdMode.IDENTIFIED) {
            VqFragmentConflictBinding binding = getBinding();
            if (binding == null || (frameLayout = binding.continueWrapper) == null) {
                return;
            }
            frameLayout.setVisibility(8);
            return;
        }
        VqFragmentConflictBinding binding2 = getBinding();
        if (binding2 != null && (button2 = binding2.continueButton) != null) {
            button2.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NsfMainCta, this.contentId, false, 4, null));
        }
        VqFragmentConflictBinding binding3 = getBinding();
        if (binding3 == null || (button = binding3.continueButton) == null) {
            return;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.a.handleContinueButton();
            }
        });
    }

    public final void setConflictGuestAdapterFactory(@NotNull ConflictGuestAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.conflictGuestAdapterFactory = factory;
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setFacilityUtils(@NotNull FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(facilityUtils, "<set-?>");
        this.facilityUtils = facilityUtils;
    }

    public final void setLocationMonitor(@NotNull com.disney.wdpro.commons.monitor.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "<set-?>");
        this.locationMonitor = lVar;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }
}
