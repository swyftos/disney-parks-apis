package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions;
import com.disney.wdpro.virtualqueue.core.interfaces.PositionActions;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.event.GetPositionsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.VQResponseEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.VQResponseHeaderAttribute;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentMyQueuesBinding;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Position;
import com.disney.wdpro.virtualqueue.service.model.PositionsResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQIconType;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter;
import com.disney.wdpro.virtualqueue.ui.common.SingleLiveEvent;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u009c\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u009c\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0007J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u0007J\u0017\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b#\u0010\u0015J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\n¢\u0006\u0004\b&\u0010\u0007J\r\u0010'\u001a\u00020\n¢\u0006\u0004\b'\u0010\u0007J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\fJ\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J-\u00107\u001a\u00020\n2\u0006\u0010+\u001a\u00020*2\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0016¢\u0006\u0004\b9\u0010\u0007J\u000f\u0010:\u001a\u00020\nH\u0016¢\u0006\u0004\b:\u0010\u0007J\u000f\u0010;\u001a\u00020\nH\u0016¢\u0006\u0004\b;\u0010\u0007R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010g\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001d\u0010y\u001a\u0004\u0018\u00010t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0016\u0010z\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u001c\u0010~\u001a\b\u0012\u0004\u0012\u00020.028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001a\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0083\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010}R\u0018\u0010\u0084\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010}R\u0018\u0010\u0085\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010{R\u0018\u0010\u0086\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0086\u0001\u0010}R!\u0010\u008c\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010{R\u0018\u0010\u008e\u0001\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008e\u0001\u0010}R7\u0010\u0091\u0001\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0005\u0012\u00030\u0090\u00010\u008f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\u0097\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0097\u0001\u0010{R\u0018\u0010\u009b\u0001\u001a\u00030\u0098\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/FragmentActions;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "deepLink", "", "startLoading", "(Z)V", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "event", "onGetPositions", "(Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;)V", "observeViewModel", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroy", "data", "refresh", "onBackPressed", "()Z", "triggerPeekView", "displayPeekView", "fromMainButton", "startJoinFlow", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "showLeaveQueue", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;)V", "", "facilityId", "showDirections", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "showRedeem", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "requestEnableBluetooth", "requestEnableLocation", "requestEnablePushNotifications", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Landroidx/recyclerview/widget/LinearLayoutManager;", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "setLayoutManager", "(Landroidx/recyclerview/widget/LinearLayoutManager;)V", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "headerView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "getHeaderView", "()Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "setHeaderView", "(Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "queuesPositionAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "getQueuesPositionAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "setQueuesPositionAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentMyQueuesBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentMyQueuesBinding;", "binding", "isLoadingDeepLink", "Z", "deepLinkedQueueId", "Ljava/lang/String;", "deepLinkedGuestIds", "Ljava/util/List;", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter;", "primaryGuestName", "peekViewQueueId", "didClickIcon", "loggedUser", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel$delegate", "Lkotlin/Lazy;", "getPartyViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel", "isInitialLoad", "linkedGuestId", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "isSummoned", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyQueuesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyQueuesFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,458:1\n295#2,2:459\n1563#2:461\n1634#2,3:462\n*S KotlinDebug\n*F\n+ 1 MyQueuesFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment\n*L\n284#1:459,2\n289#1:461\n289#1:462,3\n*E\n"})
public final class MyQueuesFragment extends VirtualQueueBaseFragment implements PositionActions, FragmentActions, bn.a, kotlinx.coroutines.p0 {
    private static final int AUTO_SCROLL_DELAY = 750;
    private QueuesPositionsAdapter adapter;

    @NotNull
    private List<String> deepLinkedGuestIds;
    private boolean didClickIcon;

    @NotNull
    private Map<String, Object> eventAttributes;

    @Inject
    public PtrMyQueuesHeader headerView;
    private boolean isInitialLoad;
    private boolean isLoadingDeepLink;
    private boolean isSummoned;

    @Inject
    public LinearLayoutManager layoutManager;

    @NotNull
    private String linkedGuestId;

    @NotNull
    private String loggedUser;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;

    /* JADX INFO: renamed from: partyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partyViewModel;

    @NotNull
    private String peekViewQueueId;

    @Inject
    public PerformanceTracking performanceTracking;

    @NotNull
    private String primaryGuestName;

    @Inject
    public QueuesPositionsAdapter.Factory queuesPositionAdapterFactory;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(MyQueuesFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentMyQueuesBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, MyQueuesFragment$binding$2.INSTANCE);

    @NotNull
    private String deepLinkedQueueId = "";

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment$Companion;", "", "<init>", "()V", "AUTO_SCROLL_DELAY", "", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MyQueuesFragment newInstance(@Nullable Bundle data) {
            MyQueuesFragment myQueuesFragment = new MyQueuesFragment();
            myQueuesFragment.setArguments(data);
            return myQueuesFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$observeViewModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$observeViewModel$1", f = "MyQueuesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMyQueuesFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyQueuesFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment$observeViewModel$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,458:1\n295#2,2:459\n*S KotlinDebug\n*F\n+ 1 MyQueuesFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment$observeViewModel$1\n*L\n347#1:459,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(MyQueuesFragment myQueuesFragment, PartyViewModel.UiState uiState) {
            String guestId;
            PtrDisneyContainer ptrDisneyContainer;
            PtrDisneyContainer ptrDisneyContainer2;
            if (uiState instanceof PartyViewModel.UiState.NoActiveNetwork) {
                VqFragmentMyQueuesBinding binding = myQueuesFragment.getBinding();
                if (binding != null && (ptrDisneyContainer2 = binding.pullToRefreshContainer) != null) {
                    ptrDisneyContainer2.refreshComplete();
                }
                myQueuesFragment.showNoNetworkMessage();
            } else {
                Object obj = null;
                if (uiState instanceof PartyViewModel.UiState.Error) {
                    VqFragmentMyQueuesBinding binding2 = myQueuesFragment.getBinding();
                    if (binding2 != null && (ptrDisneyContainer = binding2.pullToRefreshContainer) != null) {
                        ptrDisneyContainer.refreshComplete();
                    }
                    VirtualQueueBaseFragment.showDefaultGenericErrorMessage$default(myQueuesFragment, false, 1, null);
                } else if (uiState instanceof PartyViewModel.UiState.QueueOpen) {
                    PartyViewModel.UiState.QueueOpen queueOpen = (PartyViewModel.UiState.QueueOpen) uiState;
                    LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.firstOrNull(queueOpen.getAllGuests());
                    String str = "";
                    if (linkedGuest == null || (guestId = linkedGuest.getGuestId()) == null) {
                        guestId = "";
                    }
                    myQueuesFragment.linkedGuestId = guestId;
                    for (Object obj2 : queueOpen.getAllGuests()) {
                        if (((LinkedGuest) obj2).getIsPrimaryGuest()) {
                            obj = obj2;
                            break;
                        }
                    }
                    LinkedGuest linkedGuest2 = (LinkedGuest) obj;
                    if (linkedGuest2 != null) {
                        String str2 = linkedGuest2.getFirstName() + VirtualQueueConstants.SPACE + linkedGuest2.getLastName();
                        if (str2 != null) {
                            str = str2;
                        }
                    }
                    myQueuesFragment.primaryGuestName = str;
                    if (myQueuesFragment.didClickIcon) {
                        myQueuesFragment.displayPeekView();
                        myQueuesFragment.didClickIcon = false;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(MyQueuesFragment myQueuesFragment, kotlinx.coroutines.p0 p0Var, String str) {
            VirtualQueueAnalytics virtualQueueAnalytics = myQueuesFragment.getVirtualQueueAnalytics();
            String simpleName = p0Var.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackPeekViewLoad(simpleName, VQPageType.MYQUEUES, null, null);
            String userSwid = myQueuesFragment.getVqAuthenticationManager().getUserSwid();
            if (userSwid == null) {
                userSwid = "";
            }
            String string$default = VirtualQueueThemer.getString$default(myQueuesFragment.getVqThemer(), VQStringType.CommonPeekViewInstructionalText, null, false, 6, null);
            if (Intrinsics.areEqual(str, VirtualQueueConstants.DLR)) {
                myQueuesFragment.showPeekView(myQueuesFragment.loggedUser, "swid:" + userSwid, string$default);
            } else if (Intrinsics.areEqual(str, VirtualQueueConstants.WDW)) {
                myQueuesFragment.showPeekView(myQueuesFragment.loggedUser, myQueuesFragment.linkedGuestId, string$default);
            }
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MyQueuesFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SingleLiveEvent<PartyViewModel.UiState> state = MyQueuesFragment.this.getPartyViewModel().getState();
            final MyQueuesFragment myQueuesFragment = MyQueuesFragment.this;
            state.observe(myQueuesFragment, new MyQueuesFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.v
                public final Object invoke(Object obj2) {
                    return MyQueuesFragment.AnonymousClass1.invokeSuspend$lambda$0(myQueuesFragment, (PartyViewModel.UiState) obj2);
                }
            }));
            SingleLiveEvent<String> parkConfigLiveData = MyQueuesFragment.this.getPartyViewModel().getParkConfigLiveData();
            final MyQueuesFragment myQueuesFragment2 = MyQueuesFragment.this;
            parkConfigLiveData.observe(myQueuesFragment2, new MyQueuesFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.w
                public final Object invoke(Object obj2) {
                    return MyQueuesFragment.AnonymousClass1.invokeSuspend$lambda$1(myQueuesFragment2, p0Var, (String) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$onGetPositions$6, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/disney/wdpro/virtualqueue/core/fragments/MyQueuesFragment$onGetPositions$6", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "onGlobalLayout", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass6 implements ViewTreeObserver.OnGlobalLayoutListener {
        AnonymousClass6() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onGlobalLayout$lambda$0(MyQueuesFragment myQueuesFragment) {
            final Context contextRequireContext = myQueuesFragment.requireContext();
            androidx.recyclerview.widget.p pVar = new androidx.recyclerview.widget.p(contextRequireContext) { // from class: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$onGetPositions$6$onGlobalLayout$1$smoothScroller$1
                protected int getVerticalSnapPreference() {
                    return -1;
                }
            };
            QueuesPositionsAdapter queuesPositionsAdapter = myQueuesFragment.adapter;
            if (queuesPositionsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                queuesPositionsAdapter = null;
            }
            int itemCount = queuesPositionsAdapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                QueuesPositionsAdapter queuesPositionsAdapter2 = myQueuesFragment.adapter;
                if (queuesPositionsAdapter2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    queuesPositionsAdapter2 = null;
                }
                PositionAdapter.PositionViewItem item = queuesPositionsAdapter2.getItem(i);
                if (item != null && item.getPosition().equals(myQueuesFragment.deepLinkedQueueId, myQueuesFragment.deepLinkedGuestIds)) {
                    pVar.setTargetPosition(i);
                    myQueuesFragment.getLayoutManager().startSmoothScroll(pVar);
                }
            }
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            RecyclerView recyclerView;
            ViewTreeObserver viewTreeObserver;
            Handler handler = new Handler(Looper.getMainLooper());
            final MyQueuesFragment myQueuesFragment = MyQueuesFragment.this;
            handler.postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.x
                @Override // java.lang.Runnable
                public final void run() {
                    MyQueuesFragment.AnonymousClass6.onGlobalLayout$lambda$0(myQueuesFragment);
                }
            }, 750L);
            VqFragmentMyQueuesBinding binding = MyQueuesFragment.this.getBinding();
            if (binding == null || (recyclerView = binding.queueList) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$startLoading$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment$startLoading$1", f = "MyQueuesFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00691 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        C00691(Continuation<? super C00691> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MyQueuesFragment.this.new C00691(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MyQueuesFragment.this.getPartyViewModel().getQueuePosition();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MyQueuesFragment() {
        LinkedList linkedListM = q1.m();
        Intrinsics.checkNotNullExpressionValue(linkedListM, "newLinkedList(...)");
        this.deepLinkedGuestIds = linkedListM;
        this.primaryGuestName = "";
        this.peekViewQueueId = "";
        this.loggedUser = "";
        this.partyViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.q
            public final Object invoke() {
                return MyQueuesFragment.partyViewModel_delegate$lambda$0(this.a);
            }
        });
        this.isInitialLoad = true;
        this.linkedGuestId = "";
        this.eventAttributes = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentMyQueuesBinding getBinding() {
        return (VqFragmentMyQueuesBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartyViewModel getPartyViewModel() {
        return (PartyViewModel) this.partyViewModel.getValue();
    }

    private final void observeViewModel() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
        getPartyViewModel().getLoggedUserLiveData().observe(this, new MyQueuesFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.r
            public final Object invoke(Object obj) {
                return MyQueuesFragment.observeViewModel$lambda$0(this.a, (String) obj);
            }
        }));
        getPartyViewModel().getGetPositionEvent().observe(this, new MyQueuesFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.s
            public final Object invoke(Object obj) {
                return MyQueuesFragment.observeViewModel$lambda$1(this.a, (GetPositionsEvent) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(MyQueuesFragment myQueuesFragment, String str) {
        Intrinsics.checkNotNull(str);
        myQueuesFragment.loggedUser = str;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit observeViewModel$lambda$1(MyQueuesFragment myQueuesFragment, GetPositionsEvent getPositionsEvent) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(getPositionsEvent);
        myQueuesFragment.onGetPositions(getPositionsEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onGetPositions(GetPositionsEvent event) throws NoWhenBranchMatchedException {
        String queueId;
        String guestId;
        RecyclerView.h adapter;
        Object next;
        VqFragmentMyQueuesBinding binding;
        RecyclerView recyclerView;
        ViewTreeObserver viewTreeObserver;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentMyQueuesBinding binding2 = getBinding();
        if (binding2 != null && (ptrDisneyContainer = binding2.pullToRefreshContainer) != null) {
            ptrDisneyContainer.refreshComplete();
        }
        if (!event.isSuccess() || event.getPayload() == null || ((GetPositionsResponse) event.getPayload()).getResponseStatus() != PositionsResponseStatus.OK) {
            showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesErrorGeneralDetail, null, false, 6, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesErrorGeneralTitle, null, false, 6, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment.onGetPositions.1
                public void onErrorBannerDismiss(String tag) {
                }

                public void onErrorBannerRetry(String tag) {
                    MyQueuesFragment myQueuesFragment = MyQueuesFragment.this;
                    myQueuesFragment.startLoading(myQueuesFragment.isLoadingDeepLink);
                }
            }, true, false);
            return;
        }
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        String simpleName = MyQueuesFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        GetPositionsResponse getPositionsResponse = (GetPositionsResponse) event.getPayload();
        if (getPositionsResponse == null) {
            getPositionsResponse = new GetPositionsResponse(null, null, null, null, false, 31, null);
        }
        virtualQueueAnalytics.trackMyQueuesLoad(simpleName, getPositionsResponse);
        VQResponseEvent vQResponseEvent = new VQResponseEvent();
        vQResponseEvent.setHeaders(event.getHeaders());
        String headerValue = vQResponseEvent.getHeaderValue(VQResponseHeaderAttribute.CORRELATION_ID);
        VqFragmentMyQueuesBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView3 = binding3.queueList) != null) {
            PerformanceTracking.logLoadTime$default(getPerformanceTracking(), PerformanceTrackingScreenName.MY_QUEUES_SCREEN, recyclerView3, headerValue, this.isInitialLoad, false, 16, null);
        }
        GetPositionsResponse getPositionsResponse2 = (GetPositionsResponse) event.getPayload();
        if (getPositionsResponse2 == null) {
            getPositionsResponse2 = new GetPositionsResponse(null, null, null, null, false, 31, null);
        }
        Queue queue = (Queue) CollectionsKt.firstOrNull(getPositionsResponse2.getQueues());
        String str = "";
        if (queue == null || (queueId = queue.getQueueId()) == null) {
            queueId = "";
        }
        this.peekViewQueueId = queueId;
        LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.firstOrNull(getPositionsResponse2.getGuests());
        if (linkedGuest == null || (guestId = linkedGuest.getGuestId()) == null) {
            guestId = "";
        }
        this.linkedGuestId = guestId;
        Position position = (Position) CollectionsKt.firstOrNull(getPositionsResponse2.getPositions());
        this.isSummoned = position != null ? position.getIsSummoned() : false;
        Iterator<T> it = getPositionsResponse2.getGuests().iterator();
        do {
            adapter = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((LinkedGuest) next).getIsPrimaryGuest());
        LinkedGuest linkedGuest2 = (LinkedGuest) next;
        if (linkedGuest2 != null) {
            String str2 = linkedGuest2.getFirstName() + VirtualQueueConstants.SPACE + linkedGuest2.getLastName();
            if (str2 != null) {
                str = str2;
            }
        }
        this.primaryGuestName = str;
        VirtualQueueThemer vqThemer = getVqThemer();
        List<Queue> queues = getPositionsResponse2.getQueues();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(queues, 10));
        Iterator<T> it2 = queues.iterator();
        while (it2.hasNext()) {
            arrayList.add(((Queue) it2.next()).getContentId());
        }
        vqThemer.refreshDocuments(arrayList);
        VqFragmentMyQueuesBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView2 = binding4.queueList) != null) {
            adapter = recyclerView2.getAdapter();
        }
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter");
        ((QueuesPositionsAdapter) adapter).setPositions(getPositionsResponse2);
        if (!this.isLoadingDeepLink || StringsKt.isBlank(this.deepLinkedQueueId) || (binding = getBinding()) == null || (recyclerView = binding.queueList) == null || (viewTreeObserver = recyclerView.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new AnonymousClass6());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$0(MyQueuesFragment myQueuesFragment) {
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentMyQueuesBinding binding = myQueuesFragment.getBinding();
        if (binding == null || (ptrDisneyContainer = binding.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.performRefresh(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(MyQueuesFragment myQueuesFragment) {
        myQueuesFragment.startJoinFlow(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyViewModel partyViewModel_delegate$lambda$0(MyQueuesFragment myQueuesFragment) {
        return (PartyViewModel) v1.d(myQueuesFragment, myQueuesFragment.getViewModelFactory()).a(PartyViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading(boolean deepLink) {
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentMyQueuesBinding binding = getBinding();
        if (binding != null && (ptrDisneyContainer = binding.pullToRefreshContainer) != null) {
            ptrDisneyContainer.showLoadingHeader();
        }
        this.isLoadingDeepLink = deepLink;
        kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00691(null), 3, (Object) null);
    }

    public final void displayPeekView() {
        getPartyViewModel().virtualQueueAppType();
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
    public final PtrMyQueuesHeader getHeaderView() {
        PtrMyQueuesHeader ptrMyQueuesHeader = this.headerView;
        if (ptrMyQueuesHeader != null) {
            return ptrMyQueuesHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerView");
        return null;
    }

    @NotNull
    public final LinearLayoutManager getLayoutManager() {
        LinearLayoutManager linearLayoutManager = this.layoutManager;
        if (linearLayoutManager != null) {
            return linearLayoutManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
        return null;
    }

    @NotNull
    public final VirtualQueueNavigationEntriesProvider getNavigationEntriesProvider() {
        VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider = this.navigationEntriesProvider;
        if (virtualQueueNavigationEntriesProvider != null) {
            return virtualQueueNavigationEntriesProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("navigationEntriesProvider");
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
    public final QueuesPositionsAdapter.Factory getQueuesPositionAdapterFactory() {
        QueuesPositionsAdapter.Factory factory = this.queuesPositionAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("queuesPositionAdapterFactory");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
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

    public boolean onBackPressed() {
        RecyclerView recyclerView;
        getVirtualQueueAnalytics().trackMyQueuesBack();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VqFragmentMyQueuesBinding binding = getBinding();
        RecyclerView.h adapter = (binding == null || (recyclerView = binding.queueList) == null) ? null : recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.common.QueuesPositionsAdapter");
        ((QueuesPositionsAdapter) adapter).showLoading();
        return false;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        observeViewModel();
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_my_queues, container, false);
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        super.onResume();
        this.isInitialLoad = true;
        Map<String, Object> map = this.eventAttributes;
        String attrName = PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.MY_QUEUES_SCREEN;
        map.put(attrName, performanceTrackingScreenName.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        String activeNetworkConnection = getVqThemer().getActiveNetworkConnection();
        if (activeNetworkConnection == null || activeNetworkConnection.length() == 0) {
            showNoNetworkMessage();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.t
                @Override // java.lang.Runnable
                public final void run() {
                    MyQueuesFragment.onResume$lambda$0(this.a);
                }
            }, 500L);
        }
        PerformanceTracking performanceTracking = getPerformanceTracking();
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        pageLoadTimeTracking(performanceTracking, performanceTrackingScreenName, viewRequireView, this.isInitialLoad, this.isSummoned);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        String string;
        List<String> listM;
        Button button;
        Button button2;
        Button button3;
        Button button4;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        PtrDisneyContainer ptrDisneyContainer3;
        PtrDisneyContainer ptrDisneyContainer4;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        getActivityActions().setTitle(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesHeader, null, false, 6, null), true);
        getPartyViewModel().getLoggedUserFullName();
        this.isInitialLoad = true;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(VirtualQueueConstants.QUEUE_ID_PARAM, null)) == null) {
            string = "";
        }
        this.deepLinkedQueueId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (listM = arguments2.getStringArrayList(VirtualQueueConstants.GUEST_IDS_PARAM)) == null) {
            listM = q1.m();
            Intrinsics.checkNotNullExpressionValue(listM, "newLinkedList(...)");
        }
        this.deepLinkedGuestIds = listM;
        getHeaderView().setVqThemer(getVqThemer());
        getHeaderView().configureLoader("VqMyQueuesPtrLoader", Reflection.getOrCreateKotlinClass(MyQueuesFragment.class).getSimpleName());
        VqFragmentMyQueuesBinding binding = getBinding();
        if (binding != null && (ptrDisneyContainer4 = binding.pullToRefreshContainer) != null) {
            ptrDisneyContainer4.addPtrUIHandler(getHeaderView());
        }
        VqFragmentMyQueuesBinding binding2 = getBinding();
        if (binding2 != null && (ptrDisneyContainer3 = binding2.pullToRefreshContainer) != null) {
            ptrDisneyContainer3.setHeaderView(getHeaderView());
        }
        VqFragmentMyQueuesBinding binding3 = getBinding();
        if (binding3 != null && (ptrDisneyContainer2 = binding3.pullToRefreshContainer) != null) {
            ptrDisneyContainer2.setEnablePtr(true);
        }
        VqFragmentMyQueuesBinding binding4 = getBinding();
        if (binding4 != null && (ptrDisneyContainer = binding4.pullToRefreshContainer) != null) {
            ptrDisneyContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment.onViewCreated.1
                public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                    return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
                }

                public void onRefreshBegin(PtrBaseContainer frame) {
                    PtrDisneyContainer ptrDisneyContainer5;
                    Intrinsics.checkNotNullParameter(frame, "frame");
                    if (!MyQueuesFragment.this.isInitialLoad) {
                        MyQueuesFragment.this.getVirtualQueueAnalytics().trackMyQueuesRefresh();
                    }
                    VqFragmentMyQueuesBinding binding5 = MyQueuesFragment.this.getBinding();
                    if (binding5 != null && (ptrDisneyContainer5 = binding5.pullToRefreshContainer) != null) {
                        ptrDisneyContainer5.setEnabled(false);
                    }
                    MyQueuesFragment.this.startLoading(false);
                }

                public void onRefreshFinish() {
                    PtrDisneyContainer ptrDisneyContainer5;
                    if (CommonExtensionsKt.isSafe(MyQueuesFragment.this)) {
                        VqFragmentMyQueuesBinding binding5 = MyQueuesFragment.this.getBinding();
                        if (binding5 != null && (ptrDisneyContainer5 = binding5.pullToRefreshContainer) != null) {
                            ptrDisneyContainer5.setEnabled(true);
                        }
                        MyQueuesFragment.this.isInitialLoad = false;
                        if ((MyQueuesFragment.this.isSummoned ? this : null) != null) {
                            MyQueuesFragment myQueuesFragment = MyQueuesFragment.this;
                            PerformanceTracking performanceTracking = myQueuesFragment.getPerformanceTracking();
                            PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.MY_QUEUES_SCREEN;
                            View viewRequireView = myQueuesFragment.requireView();
                            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
                            myQueuesFragment.pageLoadTimeTracking(performanceTracking, performanceTrackingScreenName, viewRequireView, myQueuesFragment.isInitialLoad, myQueuesFragment.isSummoned);
                        }
                    }
                }
            });
        }
        QueuesPositionsAdapter queuesPositionsAdapterCreate = getQueuesPositionAdapterFactory().create(this, this, this, getVqThemer(), VQPageType.MYQUEUES);
        this.adapter = queuesPositionsAdapterCreate;
        if (queuesPositionsAdapterCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            queuesPositionsAdapterCreate = null;
        }
        queuesPositionsAdapterCreate.addDelegates();
        QueuesPositionsAdapter queuesPositionsAdapter = this.adapter;
        if (queuesPositionsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            queuesPositionsAdapter = null;
        }
        queuesPositionsAdapter.showLoading();
        getLayoutManager().setOrientation(1);
        VqFragmentMyQueuesBinding binding5 = getBinding();
        if (binding5 != null && (recyclerView3 = binding5.queueList) != null) {
            recyclerView3.setLayoutManager(getLayoutManager());
        }
        VqFragmentMyQueuesBinding binding6 = getBinding();
        if (binding6 != null && (recyclerView2 = binding6.queueList) != null) {
            QueuesPositionsAdapter queuesPositionsAdapter2 = this.adapter;
            if (queuesPositionsAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                queuesPositionsAdapter2 = null;
            }
            recyclerView2.setAdapter(queuesPositionsAdapter2);
        }
        VqFragmentMyQueuesBinding binding7 = getBinding();
        if (binding7 != null && (recyclerView = binding7.queueList) != null) {
            recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.s() { // from class: com.disney.wdpro.virtualqueue.core.fragments.MyQueuesFragment.onViewCreated.2
                public void onChildViewAttachedToWindow(View view2) {
                    RecyclerView recyclerView4;
                    RecyclerView recyclerView5;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    VqFragmentMyQueuesBinding binding8 = MyQueuesFragment.this.getBinding();
                    RecyclerView.g0 childViewHolder = null;
                    if (((binding8 == null || (recyclerView5 = binding8.queueList) == null) ? null : recyclerView5.getChildViewHolder(view2)) instanceof PositionAdapter.PositionViewHolder) {
                        VqFragmentMyQueuesBinding binding9 = MyQueuesFragment.this.getBinding();
                        if (binding9 != null && (recyclerView4 = binding9.queueList) != null) {
                            childViewHolder = recyclerView4.getChildViewHolder(view2);
                        }
                        Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter.PositionViewHolder");
                        ((PositionAdapter.PositionViewHolder) childViewHolder).viewAttached();
                    }
                }

                public void onChildViewDetachedFromWindow(View view2) {
                    RecyclerView recyclerView4;
                    RecyclerView recyclerView5;
                    Intrinsics.checkNotNullParameter(view2, "view");
                    VqFragmentMyQueuesBinding binding8 = MyQueuesFragment.this.getBinding();
                    RecyclerView.g0 childViewHolder = null;
                    if (((binding8 == null || (recyclerView5 = binding8.queueList) == null) ? null : recyclerView5.getChildViewHolder(view2)) instanceof PositionAdapter.PositionViewHolder) {
                        VqFragmentMyQueuesBinding binding9 = MyQueuesFragment.this.getBinding();
                        if (binding9 != null && (recyclerView4 = binding9.queueList) != null) {
                            childViewHolder = recyclerView4.getChildViewHolder(view2);
                        }
                        Intrinsics.checkNotNull(childViewHolder, "null cannot be cast to non-null type com.disney.wdpro.virtualqueue.ui.my_queues.PositionAdapter.PositionViewHolder");
                        ((PositionAdapter.PositionViewHolder) childViewHolder).viewDetached();
                    }
                }
            });
        }
        ViewGroup viewGroup = (ViewGroup) view;
        VqFragmentMyQueuesBinding binding8 = getBinding();
        viewGroup.removeView(binding8 != null ? binding8.addIcon : null);
        VqFragmentMyQueuesBinding binding9 = getBinding();
        if (binding9 != null && (button4 = binding9.addIcon) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button4, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.u
                public final Object invoke() {
                    return MyQueuesFragment.onViewCreated$lambda$0(this.a);
                }
            }, 1, null);
        }
        VqFragmentMyQueuesBinding binding10 = getBinding();
        if (binding10 != null && (button3 = binding10.addIcon) != null) {
            button3.setText(VirtualQueueThemer.getPeptasiaIcon$default(getVqThemer(), VQIconType.MyLinesHeaderAddIcon, null, 2, null));
        }
        VqFragmentMyQueuesBinding binding11 = getBinding();
        if (binding11 != null && (button2 = binding11.addIcon) != null) {
            button2.setContentDescription(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesJoinAccessibility, null, false, 6, null));
        }
        VqFragmentMyQueuesBinding binding12 = getBinding();
        if (binding12 == null || (button = binding12.addIcon) == null) {
            return;
        }
        getActivityActions().addHeaderRightView(button);
    }

    public final void refresh(@Nullable Bundle data) {
        List<String> listEmptyList;
        if (data != null) {
            String string = data.getString(VirtualQueueConstants.QUEUE_ID_PARAM, null);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.deepLinkedQueueId = string;
            ArrayList<String> stringArrayList = data.getStringArrayList(VirtualQueueConstants.GUEST_IDS_PARAM);
            if (stringArrayList == null || (listEmptyList = CollectionsKt.toList(stringArrayList)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            this.deepLinkedGuestIds = listEmptyList;
        }
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableBluetooth() {
        getActivityActions().requestEnableBluetooth();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableLocation() {
        getActivityActions().requestEnableLocation();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnablePushNotifications() {
        getActivityActions().requestEnablePushNotifications();
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setHeaderView(@NotNull PtrMyQueuesHeader ptrMyQueuesHeader) {
        Intrinsics.checkNotNullParameter(ptrMyQueuesHeader, "<set-?>");
        this.headerView = ptrMyQueuesHeader;
    }

    public final void setLayoutManager(@NotNull LinearLayoutManager linearLayoutManager) {
        Intrinsics.checkNotNullParameter(linearLayoutManager, "<set-?>");
        this.layoutManager = linearLayoutManager;
    }

    public final void setNavigationEntriesProvider(@NotNull VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setQueuesPositionAdapterFactory(@NotNull QueuesPositionsAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.queuesPositionAdapterFactory = factory;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getVirtualQueueAnalytics().trackMyQueuesDirections();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions activityActions = getActivityActions();
        VirtualQueueNavigationEntriesProvider navigationEntriesProvider = getNavigationEntriesProvider();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        activityActions.navigateTo(navigationEntriesProvider.getWayFindingNavigationEntry(contextRequireContext, facilityId, true));
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showLeaveQueue(@NotNull Position position) {
        Intrinsics.checkNotNullParameter(position, "position");
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VirtualQueueStackActivity.Companion companion = VirtualQueueStackActivity.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        Intent intentCreateIntent = companion.createIntent(rVarRequireActivity);
        intentCreateIntent.putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_LEAVE_PARTY);
        intentCreateIntent.putExtras(LeaveQueueFragment.Companion.createDataBundle$default(LeaveQueueFragment.INSTANCE, position, null, 2, null));
        getActivityActions().navigateTo(new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m());
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showRedeem(@NotNull Position position, @NotNull List<LinkedGuest> guests, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        getVirtualQueueAnalytics().trackMyQueuesRedeem();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions activityActions = getActivityActions();
        RedeemFragment.Companion companion = RedeemFragment.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        activityActions.navigateTo(companion.navigationEntry(rVarRequireActivity, position, guests, queue));
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void startJoinFlow(boolean fromMainButton) {
        getVirtualQueueAnalytics().trackMyQueuesJoin(fromMainButton);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VirtualQueueStackActivity.Companion companion = VirtualQueueStackActivity.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        Intent intentCreateIntent = companion.createIntent(rVarRequireActivity);
        intentCreateIntent.putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_JOIN_QUEUE);
        intentCreateIntent.putExtra(VirtualQueueConstants.IS_LINKED_FROM_MY_QUEUES, true);
        getActivityActions().navigateTo(new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new com.disney.wdpro.support.anim.f()).withLoginCheck().m());
    }

    public final void triggerPeekView() {
        this.didClickIcon = true;
        if (StringsKt.isBlank(this.primaryGuestName)) {
            PartyViewModel.getLinkedGuests$default(getPartyViewModel(), this.peekViewQueueId, false, null, false, 12, null);
        } else {
            displayPeekView();
        }
    }
}
