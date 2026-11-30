package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueStackActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.interfaces.PeekViewActions;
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
import com.disney.wdpro.virtualqueue.databinding.VqFragmentDetailBinding;
import com.disney.wdpro.virtualqueue.service.model.BoardingGroupType;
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
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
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
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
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
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ¢\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002¢\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0007H\u0016¢\u0006\u0004\b%\u0010\u0006J\u000f\u0010&\u001a\u00020\u0007H\u0016¢\u0006\u0004\b&\u0010\u0006J\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\"H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u000bH\u0016¢\u0006\u0004\b/\u00100J-\u00106\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\f\u00103\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0006J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0006J\u000f\u0010:\u001a\u00020\u0007H\u0016¢\u0006\u0004\b:\u0010\u0006J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\u0006R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010D\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010`\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010f\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010E\u001a\u0004\bg\u0010G\"\u0004\bh\u0010IR\"\u0010j\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010q\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010x\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R!\u0010\u0083\u0001\u001a\u0004\u0018\u00010~8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\u008c\u0001\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0019\u0010\u008e\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010\u0090\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u008f\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u008f\u0001R\u0019\u0010\u0092\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u008b\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u008f\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u008f\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u008b\u0001R7\u0010\u0098\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0005\u0012\u00030\u0097\u00010\u0096\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010¡\u0001\u001a\u00030\u009e\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001¨\u0006£\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/DetailFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PositionActions;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "startLoading", "", "returnWindowMinutes", "", "getReturnTime", "(I)Ljava/lang/String;", "loadPositions", "showErrorMessage", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "response", "setupSecretTap", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "onBackPressed", "()Z", "onResume", "onDestroy", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "position", "showLeaveQueue", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;)V", "fromMainButton", "startJoinFlow", "(Z)V", "facilityId", "showDirections", "(Ljava/lang/String;)V", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "guests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "showRedeem", "(Lcom/disney/wdpro/virtualqueue/service/model/Position;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "requestEnableBluetooth", "requestEnableLocation", "requestEnablePushNotifications", "triggerPeekView", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "vqAnalytics", "getVqAnalytics", "setVqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "peekViewActions", "Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "getPeekViewActions", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;", "setPeekViewActions", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/PeekViewActions;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "loggedInUser", "Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "getLoggedInUser", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "setLoggedInUser", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "queuesPositionsAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "getQueuesPositionsAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;", "setQueuesPositionsAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentDetailBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentDetailBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/common/QueuesPositionsAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "headerView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "isInitialLoad", "Z", "positionsResponse", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "positionId", "Ljava/lang/String;", "completionDeepLink", "linkedGuestId", "triedRemovingGuests", VirtualQueueConstants.GUEST_NAME_PARAM, "loggedUser", "isSummoned", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DetailFragment extends VirtualQueueBaseFragment implements PositionActions, bn.a, kotlinx.coroutines.p0 {
    private QueuesPositionsAdapter adapter;
    private PtrMyQueuesHeader headerView;
    private boolean isSummoned;

    @Inject
    public LoggedInUser loggedInUser;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PeekViewActions peekViewActions;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public QueuesPositionsAdapter.Factory queuesPositionsAdapterFactory;

    @Inject
    public SharedPreferences sharedPreferences;
    private boolean triedRemovingGuests;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;

    @Inject
    public VirtualQueueAnalytics vqAnalytics;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(DetailFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentDetailBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, DetailFragment$binding$2.INSTANCE);
    private boolean isInitialLoad = true;

    @NotNull
    private GetPositionsResponse positionsResponse = new GetPositionsResponse(null, null, null, null, false, 31, null);

    @NotNull
    private String positionId = "";

    @NotNull
    private String completionDeepLink = "";

    @Nullable
    private String linkedGuestId = "";

    @NotNull
    private String guestName = "";

    @NotNull
    private String loggedUser = "";

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/DetailFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/DetailFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DetailFragment newInstance(@Nullable Bundle data) {
            DetailFragment detailFragment = new DetailFragment();
            detailFragment.setArguments(data);
            return detailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.DetailFragment$loadPositions$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.DetailFragment$loadPositions$1", f = "DetailFragment.kt", i = {0}, l = {TsExtractor.TS_STREAM_TYPE_AIT}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DetailFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/DetailFragment$loadPositions$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,438:1\n1#2:439\n295#3,2:440\n295#3,2:442\n295#3,2:444\n1563#3:446\n1634#3,3:447\n*S KotlinDebug\n*F\n+ 1 DetailFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/DetailFragment$loadPositions$1\n*L\n274#1:440,2\n275#1:442,2\n277#1:444,2\n336#1:446\n336#1:447,3\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = DetailFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:67:0x016a  */
        public final Object invokeSuspend(Object obj) {
            Object positions;
            CharSequence text;
            Object next;
            Object next2;
            Object next3;
            String str;
            LinearLayout linearLayout;
            LinearLayout linearLayout2;
            TextView textView;
            TextView textView2;
            LinearLayout linearLayout3;
            TextView textView3;
            TextView textView4;
            Queue queueById;
            LinearLayout linearLayout4;
            TextView textView5;
            TextView textView6;
            TextView textView7;
            TextView textView8;
            TextView textView9;
            ScrollView scrollView;
            PtrDisneyContainer ptrDisneyContainer;
            String guestId;
            String contentId;
            RecyclerView recyclerView;
            PtrDisneyContainer ptrDisneyContainer2;
            kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = DetailFragment.this.getVirtualQueueManager();
                this.L$0 = p0Var;
                this.label = 1;
                positions = virtualQueueManager.getPositions(this);
                if (positions == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                positions = obj;
            }
            GetPositionsEvent getPositionsEvent = (GetPositionsEvent) positions;
            VqFragmentDetailBinding binding = DetailFragment.this.getBinding();
            if (binding != null && (ptrDisneyContainer2 = binding.pullToRefreshContainer) != null) {
                ptrDisneyContainer2.refreshComplete();
            }
            if (!getPositionsEvent.isSuccess() || getPositionsEvent.getPayload() == null || ((GetPositionsResponse) getPositionsEvent.getPayload()).getResponseStatus() != PositionsResponseStatus.OK) {
                DetailFragment.this.showErrorMessage();
            }
            GetPositionsResponse getPositionsResponse = (GetPositionsResponse) getPositionsEvent.getPayload();
            if (getPositionsResponse == null) {
                getPositionsResponse = new GetPositionsResponse(null, null, null, null, false, 31, null);
            }
            VirtualQueueAnalytics virtualQueueAnalytics = DetailFragment.this.getVirtualQueueAnalytics();
            String simpleName = p0Var.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackDetailLoad(simpleName, getPositionsResponse);
            VQResponseEvent vQResponseEvent = new VQResponseEvent();
            vQResponseEvent.setHeaders(getPositionsEvent.getHeaders());
            String headerValue = vQResponseEvent.getHeaderValue(VQResponseHeaderAttribute.CORRELATION_ID);
            VqFragmentDetailBinding binding2 = DetailFragment.this.getBinding();
            if (binding2 != null && (recyclerView = binding2.queueList) != null) {
                DetailFragment detailFragment = DetailFragment.this;
                PerformanceTracking.logLoadTime$default(detailFragment.getPerformanceTracking(), PerformanceTrackingScreenName.DETAIL_SCREEN, recyclerView, headerValue, detailFragment.isInitialLoad, false, 16, null);
            }
            List<Position> positions2 = getPositionsResponse.getPositions();
            DetailFragment detailFragment2 = DetailFragment.this;
            Iterator<T> it = positions2.iterator();
            do {
                text = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Position) next).getPositionIdHash(), detailFragment2.positionId));
            Position position = (Position) next;
            Iterator<T> it2 = getPositionsResponse.getQueues().iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((Queue) next2).getQueueId(), position != null ? position.getQueueId() : null));
            Queue queue = (Queue) next2;
            String str2 = "";
            String str3 = (queue == null || (contentId = queue.getContentId()) == null) ? "" : contentId;
            DetailFragment detailFragment3 = DetailFragment.this;
            Iterator<T> it3 = getPositionsResponse.getGuests().iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (!((LinkedGuest) next3).getIsPrimaryGuest());
            LinkedGuest linkedGuest = (LinkedGuest) next3;
            if (linkedGuest != null) {
                str = linkedGuest.getFirstName() + VirtualQueueConstants.SPACE + linkedGuest.getLastName();
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            detailFragment3.guestName = str;
            DetailFragment detailFragment4 = DetailFragment.this;
            LinkedGuest linkedGuest2 = (LinkedGuest) CollectionsKt.firstOrNull(getPositionsResponse.getGuests());
            if (linkedGuest2 != null && (guestId = linkedGuest2.getGuestId()) != null) {
                str2 = guestId;
            }
            detailFragment4.linkedGuestId = str2;
            DetailFragment detailFragment5 = DetailFragment.this;
            Position position2 = (Position) CollectionsKt.firstOrNull(getPositionsResponse.getPositions());
            int postedSummonReturnWindowMinutes = 0;
            detailFragment5.isSummoned = position2 != null ? position2.getIsSummoned() : false;
            if (position != null) {
                DetailFragment.this.triedRemovingGuests = false;
                VqFragmentDetailBinding binding3 = DetailFragment.this.getBinding();
                if (binding3 != null && (scrollView = binding3.contentWrapper) != null) {
                    scrollView.setVisibility(0);
                }
                DetailFragment.this.positionsResponse = new GetPositionsResponse(getPositionsResponse.getResponseStatus(), getPositionsResponse.getQueues(), getPositionsResponse.getGuests(), CollectionsKt.listOf(position), false, 16, null);
                QueuesPositionsAdapter queuesPositionsAdapter = DetailFragment.this.adapter;
                if (queuesPositionsAdapter == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    queuesPositionsAdapter = null;
                }
                queuesPositionsAdapter.setPositions(DetailFragment.this.positionsResponse);
                if (position.getIsReleased() || position.getIsSummoned() || position.getIsExpired() || position.getBoardingGroupType() == BoardingGroupType.BACKUP) {
                    VqFragmentDetailBinding binding4 = DetailFragment.this.getBinding();
                    if (binding4 != null && (textView = binding4.whatsNext) != null) {
                        textView.setVisibility(8);
                    }
                    VqFragmentDetailBinding binding5 = DetailFragment.this.getBinding();
                    if (binding5 != null && (linearLayout2 = binding5.bullet1Container) != null) {
                        linearLayout2.setVisibility(8);
                    }
                    VqFragmentDetailBinding binding6 = DetailFragment.this.getBinding();
                    if (binding6 != null && (linearLayout = binding6.bullet2Container) != null) {
                        linearLayout.setVisibility(8);
                    }
                } else {
                    VqFragmentDetailBinding binding7 = DetailFragment.this.getBinding();
                    if (binding7 != null && (textView9 = binding7.whatsNext) != null) {
                        textView9.setText(VirtualQueueThemer.getString$default(DetailFragment.this.getVqThemer(), VQStringType.DetailFooterTitle, str3, false, 4, null));
                    }
                    VqFragmentDetailBinding binding8 = DetailFragment.this.getBinding();
                    if (binding8 != null && (textView8 = binding8.bullet1Icon) != null) {
                        textView8.setText(DetailFragment.this.getVqThemer().getPeptasiaIcon(VQIconType.DetailFooterBullet1Icon, str3));
                    }
                    VqFragmentDetailBinding binding9 = DetailFragment.this.getBinding();
                    if (binding9 != null && (textView7 = binding9.bullet2Icon) != null) {
                        textView7.setText(DetailFragment.this.getVqThemer().getPeptasiaIcon(VQIconType.DetailFooterBullet2Icon, str3));
                    }
                    VqFragmentDetailBinding binding10 = DetailFragment.this.getBinding();
                    if (binding10 != null && (textView6 = binding10.bullet1) != null) {
                        textView6.setText(VirtualQueueThemer.getString$default(DetailFragment.this.getVqThemer(), VQStringType.DetailFooterBullet1, str3, false, 4, null));
                    }
                    VqFragmentDetailBinding binding11 = DetailFragment.this.getBinding();
                    if (binding11 != null && (linearLayout4 = binding11.bullet1Container) != null) {
                        VqFragmentDetailBinding binding12 = DetailFragment.this.getBinding();
                        linearLayout4.setContentDescription((binding12 == null || (textView5 = binding12.bullet1) == null) ? null : textView5.getText());
                    }
                    if (!DetailFragment.this.positionsResponse.getPositions().isEmpty() && (queueById = DetailFragment.this.positionsResponse.getQueueById(DetailFragment.this.positionsResponse.getPositions().get(0).getQueueId())) != null) {
                        postedSummonReturnWindowMinutes = queueById.getPostedSummonReturnWindowMinutes();
                    }
                    String returnTime = DetailFragment.this.getReturnTime(postedSummonReturnWindowMinutes);
                    VqFragmentDetailBinding binding13 = DetailFragment.this.getBinding();
                    if (binding13 != null && (textView4 = binding13.bullet2) != null) {
                        String str4 = str3;
                        str3 = str4;
                        textView4.setText(VirtualQueueThemer.getString$default(DetailFragment.this.getVqThemer(), VQStringType.DetailFooterBullet2, MapsKt.mapOf(TuplesKt.to("returnTime", returnTime)), str4, false, 8, null));
                    }
                    VqFragmentDetailBinding binding14 = DetailFragment.this.getBinding();
                    if (binding14 != null && (linearLayout3 = binding14.bullet2Container) != null) {
                        VqFragmentDetailBinding binding15 = DetailFragment.this.getBinding();
                        if (binding15 != null && (textView3 = binding15.bullet2) != null) {
                            text = textView3.getText();
                        }
                        linearLayout3.setContentDescription(text);
                    }
                }
                VqFragmentDetailBinding binding16 = DetailFragment.this.getBinding();
                if (binding16 != null && (textView2 = binding16.virtualQueueTapIcon) != null) {
                    textView2.setText(DetailFragment.this.getVqThemer().getPeptasiaIcon(VQIconType.HowToVisitPlaceholderIcon, str3));
                }
                DetailFragment.this.setupSecretTap(getPositionsResponse);
            } else if (DetailFragment.this.triedRemovingGuests) {
                DetailFragment.this.requireActivity().finish();
            } else {
                DetailFragment.this.showErrorMessage();
                VqFragmentDetailBinding binding17 = DetailFragment.this.getBinding();
                if (binding17 != null && (ptrDisneyContainer = binding17.pullToRefreshContainer) != null) {
                    ptrDisneyContainer.setVisibility(8);
                }
            }
            VirtualQueueThemer vqThemer = DetailFragment.this.getVqThemer();
            List<Queue> queues = getPositionsResponse.getQueues();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(queues, 10));
            Iterator<T> it4 = queues.iterator();
            while (it4.hasNext()) {
                arrayList.add(((Queue) it4.next()).getContentId());
            }
            vqThemer.refreshDocuments(arrayList);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.DetailFragment$onViewCreated$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.DetailFragment$onViewCreated$3", f = "DetailFragment.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DetailFragment.this.new AnonymousClass3(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            DetailFragment detailFragment;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DetailFragment detailFragment2 = DetailFragment.this;
                LoggedInUser loggedInUser = detailFragment2.getLoggedInUser();
                this.L$0 = detailFragment2;
                this.label = 1;
                Object loggedInUserName = loggedInUser.getLoggedInUserName(this);
                if (loggedInUserName == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = loggedInUserName;
                detailFragment = detailFragment2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                detailFragment = (DetailFragment) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            detailFragment.loggedUser = (String) obj;
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentDetailBinding getBinding() {
        return (VqFragmentDetailBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getReturnTime(int returnWindowMinutes) {
        if (returnWindowMinutes <= 0) {
            return VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.DetailReturnTimeAllDay, null, false, 6, null);
        }
        if (returnWindowMinutes % 60 != 0) {
            return VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.DetailReturnTimeWithinMinutes, MapsKt.mapOf(TuplesKt.to("minutes", String.valueOf(returnWindowMinutes))), null, false, 12, null);
        }
        int i = (int) (returnWindowMinutes / 60.0f);
        return i == 1 ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.DetailReturnTimeWithinNextHour, null, false, 6, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.DetailReturnTimeWithinHours, MapsKt.mapOf(TuplesKt.to("hours", String.valueOf(i))), null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadPositions() {
        PtrDisneyContainer ptrDisneyContainer;
        String activeNetworkConnection = getVqThemer().getActiveNetworkConnection();
        if (activeNetworkConnection != null && activeNetworkConnection.length() != 0) {
            kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
            return;
        }
        VqFragmentDetailBinding binding = getBinding();
        if (binding != null && (ptrDisneyContainer = binding.pullToRefreshContainer) != null) {
            ptrDisneyContainer.refreshComplete();
        }
        showNoNetworkMessage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$0(DetailFragment detailFragment) {
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentDetailBinding binding = detailFragment.getBinding();
        if (binding == null || (ptrDisneyContainer = binding.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.performRefresh(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupSecretTap(final GetPositionsResponse response) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        if (!response.getShowCastAssistanceCode()) {
            VqFragmentDetailBinding binding = getBinding();
            if (binding == null || (textView = binding.virtualQueueTapIcon) == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        VqFragmentDetailBinding binding2 = getBinding();
        if (binding2 != null && (textView3 = binding2.virtualQueueTapIcon) != null) {
            textView3.setVisibility(0);
        }
        VqFragmentDetailBinding binding3 = getBinding();
        if (binding3 == null || (textView2 = binding3.virtualQueueTapIcon) == null) {
            return;
        }
        CommonExtensionsKt.setOnDebouncedClickListener$default(textView2, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.h
            public final Object invoke() {
                return DetailFragment.setupSecretTap$lambda$0(this.a, response);
            }
        }, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupSecretTap$lambda$0(DetailFragment detailFragment, GetPositionsResponse getPositionsResponse) {
        VirtualQueueAnalytics virtualQueueAnalytics = detailFragment.getVirtualQueueAnalytics();
        String simpleName = DetailFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        virtualQueueAnalytics.trackPeekViewLoad(simpleName, VQPageType.DETAIL, getPositionsResponse, null);
        String strH = detailFragment.getParkAppConfiguration().h();
        if (!Intrinsics.areEqual(strH, VirtualQueueConstants.DLR) && Intrinsics.areEqual(strH, VirtualQueueConstants.WDW)) {
            String str = detailFragment.loggedUser;
            String str2 = detailFragment.linkedGuestId;
            if (str2 == null) {
                str2 = "";
            }
            detailFragment.showPeekView(str, str2, VirtualQueueThemer.getString$default(detailFragment.getVqThemer(), VQStringType.CommonPeekViewInstructionalText, null, false, 6, null));
        } else {
            detailFragment.getPeekViewActions().triggerPeekView(detailFragment);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorMessage() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesErrorGeneralDetail, null, false, 6, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.MyLinesErrorGeneralTitle, null, false, 6, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.DetailFragment.showErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                DetailFragment.this.onBackPressed();
            }

            public void onErrorBannerRetry(String tag) {
                DetailFragment.this.loadPositions();
            }
        }, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startLoading() {
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentDetailBinding binding = getBinding();
        if (binding != null && (ptrDisneyContainer = binding.pullToRefreshContainer) != null) {
            ptrDisneyContainer.showLoadingHeader();
        }
        loadPositions();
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
    public final LoggedInUser getLoggedInUser() {
        LoggedInUser loggedInUser = this.loggedInUser;
        if (loggedInUser != null) {
            return loggedInUser;
        }
        Intrinsics.throwUninitializedPropertyAccessException("loggedInUser");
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
    public final com.disney.wdpro.commons.n getParkAppConfiguration() {
        com.disney.wdpro.commons.n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final PeekViewActions getPeekViewActions() {
        PeekViewActions peekViewActions = this.peekViewActions;
        if (peekViewActions != null) {
            return peekViewActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peekViewActions");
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
    public final QueuesPositionsAdapter.Factory getQueuesPositionsAdapterFactory() {
        QueuesPositionsAdapter.Factory factory = this.queuesPositionsAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("queuesPositionsAdapterFactory");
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

    @NotNull
    public final VirtualQueueAnalytics getVqAnalytics() {
        VirtualQueueAnalytics virtualQueueAnalytics = this.vqAnalytics;
        if (virtualQueueAnalytics != null) {
            return virtualQueueAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqAnalytics");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        getActivityActions().setTitle(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.DetailHeader, null, false, 6, null), true);
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setNavigationIcon((Drawable) null);
        }
    }

    public boolean onBackPressed() {
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        requireActivity().finish();
        return true;
    }

    @Override // com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.vq_fragment_detail, container, false);
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        super.onResume();
        Map<String, Object> map = this.eventAttributes;
        String attrName = PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.DETAIL_SCREEN;
        map.put(attrName, performanceTrackingScreenName.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        this.isInitialLoad = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.g
            @Override // java.lang.Runnable
            public final void run() {
                DetailFragment.onResume$lambda$0(this.a);
            }
        }, 500L);
        PerformanceTracking performanceTracking = getPerformanceTracking();
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        pageLoadTimeTracking(performanceTracking, performanceTrackingScreenName, viewRequireView, this.isInitialLoad, this.isSummoned);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        PtrDisneyContainer ptrDisneyContainer;
        PtrDisneyContainer ptrDisneyContainer2;
        PtrDisneyContainer ptrDisneyContainer3;
        PtrDisneyContainer ptrDisneyContainer4;
        PtrDisneyContainer ptrDisneyContainer5;
        PtrDisneyContainer ptrDisneyContainer6;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(VirtualQueueConstants.POSITION_ID_HASH_PARAM, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.positionId = string;
            String string2 = arguments.getString("completionDeepLink", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.completionDeepLink = string2;
            if (this.positionId.length() == 0) {
                String activeNetworkConnection = getVqThemer().getActiveNetworkConnection();
                if (activeNetworkConnection == null || activeNetworkConnection.length() == 0) {
                    showNoNetworkMessage();
                } else {
                    showErrorMessage();
                    VqFragmentDetailBinding binding = getBinding();
                    if (binding != null && (ptrDisneyContainer6 = binding.pullToRefreshContainer) != null) {
                        ptrDisneyContainer6.setVisibility(8);
                    }
                }
                VqFragmentDetailBinding binding2 = getBinding();
                if (binding2 != null && (ptrDisneyContainer5 = binding2.pullToRefreshContainer) != null) {
                    ptrDisneyContainer5.setVisibility(8);
                }
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PtrMyQueuesHeader ptrMyQueuesHeader = new PtrMyQueuesHeader(contextRequireContext);
        this.headerView = ptrMyQueuesHeader;
        ptrMyQueuesHeader.setVqThemer(getVqThemer());
        PtrMyQueuesHeader ptrMyQueuesHeader2 = this.headerView;
        if (ptrMyQueuesHeader2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            ptrMyQueuesHeader2 = null;
        }
        ptrMyQueuesHeader2.configureLoader("VqDetailPtrLoader", Reflection.getOrCreateKotlinClass(DetailFragment.class).getSimpleName());
        VqFragmentDetailBinding binding3 = getBinding();
        if (binding3 != null && (ptrDisneyContainer4 = binding3.pullToRefreshContainer) != null) {
            PtrMyQueuesHeader ptrMyQueuesHeader3 = this.headerView;
            if (ptrMyQueuesHeader3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader3 = null;
            }
            ptrDisneyContainer4.addPtrUIHandler(ptrMyQueuesHeader3);
        }
        VqFragmentDetailBinding binding4 = getBinding();
        if (binding4 != null && (ptrDisneyContainer3 = binding4.pullToRefreshContainer) != null) {
            PtrMyQueuesHeader ptrMyQueuesHeader4 = this.headerView;
            if (ptrMyQueuesHeader4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader4 = null;
            }
            ptrDisneyContainer3.setHeaderView(ptrMyQueuesHeader4);
        }
        VqFragmentDetailBinding binding5 = getBinding();
        if (binding5 != null && (ptrDisneyContainer2 = binding5.pullToRefreshContainer) != null) {
            ptrDisneyContainer2.setEnablePtr(true);
        }
        VqFragmentDetailBinding binding6 = getBinding();
        if (binding6 != null && (ptrDisneyContainer = binding6.pullToRefreshContainer) != null) {
            ptrDisneyContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.DetailFragment.onViewCreated.2
                public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                    return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
                }

                public void onRefreshBegin(PtrBaseContainer frame) {
                    PtrDisneyContainer ptrDisneyContainer7;
                    Intrinsics.checkNotNullParameter(frame, "frame");
                    if (!DetailFragment.this.isInitialLoad) {
                        DetailFragment.this.getVirtualQueueAnalytics().trackDetailRefresh();
                    }
                    VqFragmentDetailBinding binding7 = DetailFragment.this.getBinding();
                    if (binding7 != null && (ptrDisneyContainer7 = binding7.pullToRefreshContainer) != null) {
                        ptrDisneyContainer7.setEnabled(false);
                    }
                    DetailFragment.this.startLoading();
                }

                public void onRefreshFinish() {
                    PtrDisneyContainer ptrDisneyContainer7;
                    if (CommonExtensionsKt.isSafe(DetailFragment.this)) {
                        VqFragmentDetailBinding binding7 = DetailFragment.this.getBinding();
                        if (binding7 != null && (ptrDisneyContainer7 = binding7.pullToRefreshContainer) != null) {
                            ptrDisneyContainer7.setEnabled(true);
                        }
                        DetailFragment.this.isInitialLoad = false;
                        if ((DetailFragment.this.isSummoned ? this : null) != null) {
                            DetailFragment detailFragment = DetailFragment.this;
                            PerformanceTracking performanceTracking = detailFragment.getPerformanceTracking();
                            PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.DETAIL_SCREEN;
                            View viewRequireView = detailFragment.requireView();
                            Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
                            detailFragment.pageLoadTimeTracking(performanceTracking, performanceTrackingScreenName, viewRequireView, detailFragment.isInitialLoad, detailFragment.isSummoned);
                        }
                    }
                }
            });
        }
        QueuesPositionsAdapter queuesPositionsAdapterCreate = getQueuesPositionsAdapterFactory().create(this, this, this, getVqThemer(), VQPageType.DETAIL);
        this.adapter = queuesPositionsAdapterCreate;
        if (queuesPositionsAdapterCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            queuesPositionsAdapterCreate = null;
        }
        queuesPositionsAdapterCreate.addDelegates();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        VqFragmentDetailBinding binding7 = getBinding();
        if (binding7 != null && (recyclerView2 = binding7.queueList) != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        VqFragmentDetailBinding binding8 = getBinding();
        if (binding8 != null && (recyclerView = binding8.queueList) != null) {
            QueuesPositionsAdapter queuesPositionsAdapter = this.adapter;
            if (queuesPositionsAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                queuesPositionsAdapter = null;
            }
            recyclerView.setAdapter(queuesPositionsAdapter);
        }
        getSharedPreferences().edit().putBoolean(VirtualQueueConstants.HAS_REMOVED_GUESTS, false).apply();
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass3(null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableBluetooth() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnableLocation() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void requestEnablePushNotifications() {
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setLoggedInUser(@NotNull LoggedInUser loggedInUser) {
        Intrinsics.checkNotNullParameter(loggedInUser, "<set-?>");
        this.loggedInUser = loggedInUser;
    }

    public final void setNavigationEntriesProvider(@NotNull VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public final void setParkAppConfiguration(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPeekViewActions(@NotNull PeekViewActions peekViewActions) {
        Intrinsics.checkNotNullParameter(peekViewActions, "<set-?>");
        this.peekViewActions = peekViewActions;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setQueuesPositionsAdapterFactory(@NotNull QueuesPositionsAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.queuesPositionsAdapterFactory = factory;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setVirtualQueueAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.virtualQueueAnalytics = virtualQueueAnalytics;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    public final void setVqAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.vqAnalytics = virtualQueueAnalytics;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showDirections(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getVirtualQueueAnalytics().trackDetailDirections(this.positionsResponse);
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
        this.triedRemovingGuests = true;
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        VirtualQueueStackActivity.Companion companion = VirtualQueueStackActivity.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        Intent intentCreateIntent = companion.createIntent(rVarRequireActivity);
        intentCreateIntent.putExtra(VirtualQueueConstants.FLOW_PARAM, VirtualQueueConstants.FLOW_LEAVE_PARTY);
        intentCreateIntent.putExtras(LeaveQueueFragment.INSTANCE.createDataBundle(position, this.completionDeepLink));
        getActivityActions().navigateTo(new IntentNavigationEntry.b(intentCreateIntent).withLoginCheck().m());
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void showRedeem(@NotNull Position position, @NotNull List<LinkedGuest> guests, @NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(guests, "guests");
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        getVirtualQueueAnalytics().trackDetailRedeem(this.positionsResponse);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions activityActions = getActivityActions();
        RedeemFragment.Companion companion = RedeemFragment.INSTANCE;
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        activityActions.navigateTo(companion.navigationEntry(rVarRequireActivity, position, guests, queue));
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.PositionActions
    public void startJoinFlow(boolean fromMainButton) {
    }

    public final void triggerPeekView() {
        String userSwid = getVqAuthenticationManager().getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        showPeekView(this.loggedUser, "swid:" + userSwid, VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CommonPeekViewInstructionalText, null, false, 6, null));
    }
}
