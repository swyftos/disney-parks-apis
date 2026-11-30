package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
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
import com.disney.wdpro.virtualqueue.core.VirtualQueueFoundationActivity;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.FragmentActions;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectHubActions;
import com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions;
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
import com.disney.wdpro.virtualqueue.core.router.CreatePartyFragmentRouter;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.CategoryData;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.FilterData;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentSelectQueueBinding;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.PicassoUtils;
import com.disney.wdpro.virtualqueue.ui.common.SingleLiveEvent;
import com.disney.wdpro.virtualqueue.ui.common.VQPageType;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueMainAdapter;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueParkButton;
import com.disney.wdpro.virtualqueue.ui.sticky_headers.StickyHeadersItemDecoration;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ImagesContract;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\u0092\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Å\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002Å\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001c\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0017¢\u0006\u0004\b\u001e\u0010\u0013J\u000f\u0010\u001f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\bJ/\u0010(\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\t2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020!H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\bJ\r\u0010/\u001a\u00020\t¢\u0006\u0004\b/\u0010\bJ\u0017\u00100\u001a\u00020\t2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b0\u00101J'\u00104\u001a\u00020\t2\u0006\u00102\u001a\u00020&2\u0006\u0010%\u001a\u00020$2\u0006\u00103\u001a\u00020&H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\t2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010P\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010W\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010^\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010e\u001a\u00020d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\"\u0010l\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010s\u001a\u00020r8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\"\u0010z\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R#\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001a\u0010\u009c\u0001\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u009e\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010¡\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0019\u0010£\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¢\u0001R!\u0010¦\u0001\u001a\n\u0012\u0005\u0012\u00030¥\u00010¤\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u001c\u0010«\u0001\u001a\u0005\u0018\u00010¨\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010ª\u0001R\u0019\u0010¬\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R\u0019\u0010®\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010\u00ad\u0001R\u0019\u0010¯\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u00ad\u0001R\u0019\u0010°\u0001\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¢\u0001R\u001b\u0010±\u0001\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u00ad\u0001R\u0019\u0010²\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u00ad\u0001R!\u0010¸\u0001\u001a\u00030³\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R7\u0010»\u0001\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0005\u0012\u00030º\u00010¹\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bÂ\u0001\u0010Ã\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectQueueActions;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/SelectHubActions;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/FragmentActions;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "", "setupParkSelection", "showMyQueues", "displayPeekView", "observeViewModel", "getPositions", "showGenericErrorMessage", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onDestroy", "", "isAnonymous", VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "", "facilityId", "showCreateParty", "(ZZLcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "showReviewDetails", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "onBackPressed", "()Z", "showRequestEnableLocation", "triggerPeekView", "showFinderDetails", "(Ljava/lang/String;)V", ImagesContract.URL, "park", "showHyperlink", "(Ljava/lang/String;Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/lang/String;)V", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "hub", "showHubQueues", "(Lcom/disney/wdpro/virtualqueue/service/model/Hub;)V", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "getVqRegions", "()Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "setVqRegions", "(Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "picassoUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "getPicassoUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;", "setPicassoUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/PicassoUtils;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "vqAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVqAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVqAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Landroid/content/SharedPreferences;", "sharedPreferences", "Landroid/content/SharedPreferences;", "getSharedPreferences", "()Landroid/content/SharedPreferences;", "setSharedPreferences", "(Landroid/content/SharedPreferences;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Landroid/graphics/Point;", "screenSize", "Landroid/graphics/Point;", "getScreenSize", "()Landroid/graphics/Point;", "setScreenSize", "(Landroid/graphics/Point;)V", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "selectQueueMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "getSelectQueueMainAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;", "setSelectQueueMainAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "createPartyRouter", "Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "getCreatePartyRouter", "()Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;", "setCreatePartyRouter", "(Lcom/disney/wdpro/virtualqueue/core/router/CreatePartyFragmentRouter;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentSelectQueueBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentSelectQueueBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueMainAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "ptrHeaderView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "isInitialLoad", "Z", "isLinkedFromMyQueues", "", "Lcom/disney/wdpro/virtualqueue/couchbase/dto/model/FilterData;", "filters", "Ljava/util/List;", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "firstPark", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "selectedPark", "selectedParkTab", "Ljava/lang/String;", "primaryGuest", "peekViewQueueId", "didClickIcon", "linkedGuestId", "loggedUser", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel$delegate", "Lkotlin/Lazy;", "getPartyViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectQueueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,563:1\n774#2:564\n865#2,2:565\n1#3:567\n*S KotlinDebug\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment\n*L\n160#1:564\n160#1:565,2\n*E\n"})
public final class SelectQueueFragment extends VirtualQueueBaseFragment implements SelectQueueActions, SelectHubActions, FragmentActions, bn.a, kotlinx.coroutines.p0 {
    private SelectQueueMainAdapter adapter;

    @Inject
    public CreatePartyFragmentRouter createPartyRouter;
    private boolean didClickIcon;

    @Inject
    public FacilityUtils facilityUtils;
    private List<FilterData> filters;

    @Nullable
    private SelectQueueParkButton firstPark;
    private boolean isLinkedFromMyQueues;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public PicassoUtils picassoUtils;
    private PtrMyQueuesHeader ptrHeaderView;

    @Inject
    @Named("ScreenSize")
    public Point screenSize;

    @Inject
    public SelectQueueMainAdapter.Factory selectQueueMainAdapterFactory;

    @Nullable
    private SelectQueueParkButton selectedPark;

    @Inject
    public SharedPreferences sharedPreferences;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueManager virtualQueueManager;

    @Inject
    public VirtualQueueAnalytics vqAnalytics;

    @Inject
    public VirtualQueueRegions vqRegions;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(SelectQueueFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentSelectQueueBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, SelectQueueFragment$binding$2.INSTANCE);
    private boolean isInitialLoad = true;

    @NotNull
    private String selectedParkTab = "";

    @NotNull
    private String primaryGuest = "";

    @NotNull
    private String peekViewQueueId = "";

    @Nullable
    private String linkedGuestId = "";

    @NotNull
    private String loggedUser = "";

    /* JADX INFO: renamed from: partyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partyViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.j0
        public final Object invoke() {
            return SelectQueueFragment.partyViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment;", "data", "Landroid/os/Bundle;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SelectQueueFragment newInstance(@Nullable Bundle data) {
            SelectQueueFragment selectQueueFragment = new SelectQueueFragment();
            selectQueueFragment.setArguments(data);
            return selectQueueFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment$getPositions$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment$getPositions$1", f = "SelectQueueFragment.kt", i = {}, l = {504}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSelectQueueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment$getPositions$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,563:1\n295#2,2:564\n*S KotlinDebug\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment$getPositions$1\n*L\n507#1:564,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectQueueFragment.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0078  */
        public final Object invokeSuspend(Object obj) {
            String str;
            List<LinkedGuest> guests;
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = SelectQueueFragment.this.getVirtualQueueManager();
                this.label = 1;
                obj = virtualQueueManager.getPositions(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GetPositionsResponse getPositionsResponse = (GetPositionsResponse) ((GetPositionsEvent) obj).getPayload();
            SelectQueueFragment selectQueueFragment = SelectQueueFragment.this;
            if (getPositionsResponse == null || (guests = getPositionsResponse.getGuests()) == null) {
                str = "";
            } else {
                Iterator<T> it = guests.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((LinkedGuest) next).getIsPrimaryGuest());
                LinkedGuest linkedGuest = (LinkedGuest) next;
                if (linkedGuest != null) {
                    str = linkedGuest.getFirstName() + VirtualQueueConstants.SPACE + linkedGuest.getLastName();
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
            }
            selectQueueFragment.primaryGuest = str;
            SelectQueueFragment.this.displayPeekView();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment$observeViewModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment$observeViewModel$1", f = "SelectQueueFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nSelectQueueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment$observeViewModel$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,563:1\n295#2,2:564\n1563#2:566\n1634#2,3:567\n774#2:570\n865#2,2:571\n774#2:573\n865#2,2:574\n*S KotlinDebug\n*F\n+ 1 SelectQueueFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/SelectQueueFragment$observeViewModel$1\n*L\n407#1:564,2\n420#1:566\n420#1:567,3\n423#1:570\n423#1:571,2\n424#1:573\n424#1:574,2\n*E\n"})
    static final class C00761 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00761(Continuation<? super C00761> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(SelectQueueFragment selectQueueFragment, kotlinx.coroutines.p0 p0Var, PartyViewModel.UiState uiState) {
            PtrDisneyContainer ptrDisneyContainer;
            PtrDisneyContainer ptrDisneyContainer2;
            RecyclerView recyclerView;
            String queueId;
            SelectQueueMainAdapter selectQueueMainAdapter;
            PtrDisneyContainer ptrDisneyContainer3;
            String guestId;
            PtrDisneyContainer ptrDisneyContainer4;
            SelectQueueMainAdapter selectQueueMainAdapter2 = null;
            Object obj = null;
            if (uiState instanceof PartyViewModel.UiState.Error) {
                VqFragmentSelectQueueBinding binding = selectQueueFragment.getBinding();
                if (binding != null && (ptrDisneyContainer4 = binding.pullToRefreshContainer) != null) {
                    ptrDisneyContainer4.refreshComplete();
                }
                selectQueueFragment.showGenericErrorMessage();
                SelectQueueMainAdapter selectQueueMainAdapter3 = selectQueueFragment.adapter;
                if (selectQueueMainAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    selectQueueMainAdapter2 = selectQueueMainAdapter3;
                }
                selectQueueMainAdapter2.setEmptyParkView(true);
            } else {
                String str = "";
                if (uiState instanceof PartyViewModel.UiState.QueueOpen) {
                    PartyViewModel.UiState.QueueOpen queueOpen = (PartyViewModel.UiState.QueueOpen) uiState;
                    LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.firstOrNull(queueOpen.getAllGuests());
                    if (linkedGuest == null || (guestId = linkedGuest.getGuestId()) == null) {
                        guestId = "";
                    }
                    selectQueueFragment.linkedGuestId = guestId;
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
                    selectQueueFragment.primaryGuest = str;
                    if (selectQueueFragment.didClickIcon) {
                        selectQueueFragment.displayPeekView();
                        selectQueueFragment.didClickIcon = false;
                    }
                } else if (uiState instanceof PartyViewModel.UiState.LoadQueuesSucceed) {
                    selectQueueFragment.dismissErrorBanner();
                    VqFragmentSelectQueueBinding binding2 = selectQueueFragment.getBinding();
                    if (binding2 != null && (ptrDisneyContainer3 = binding2.pullToRefreshContainer) != null) {
                        ptrDisneyContainer3.refreshComplete();
                    }
                    VirtualQueueThemer vqThemer = selectQueueFragment.getVqThemer();
                    PartyViewModel.UiState.LoadQueuesSucceed loadQueuesSucceed = (PartyViewModel.UiState.LoadQueuesSucceed) uiState;
                    List<Queue> queuesLoaded = loadQueuesSucceed.getQueuesLoaded();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(queuesLoaded, 10));
                    Iterator<T> it = queuesLoaded.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Queue) it.next()).getContentId());
                    }
                    vqThemer.refreshDocuments(arrayList);
                    SelectQueueParkButton selectQueueParkButton = selectQueueFragment.selectedPark;
                    if (selectQueueParkButton != null) {
                        List<Queue> queuesLoaded2 = loadQueuesSucceed.getQueuesLoaded();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : queuesLoaded2) {
                            if (Intrinsics.areEqual(((Queue) obj3).getTabContentId(), selectQueueParkButton.getData().getFilter().getTabContentId())) {
                                arrayList2.add(obj3);
                            }
                        }
                        loadQueuesSucceed.setQueuesLoaded(arrayList2);
                        List<Hub> hubsLoaded = loadQueuesSucceed.getHubsLoaded();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj4 : hubsLoaded) {
                            if (Intrinsics.areEqual(((Hub) obj4).getTabContentId(), selectQueueParkButton.getData().getFilter().getTabContentId())) {
                                arrayList3.add(obj4);
                            }
                        }
                        loadQueuesSucceed.setHubsLoaded(arrayList3);
                        FilterData filter = selectQueueParkButton.getData().getFilter();
                        SelectQueueMainAdapter selectQueueMainAdapter4 = selectQueueFragment.adapter;
                        if (selectQueueMainAdapter4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("adapter");
                            selectQueueMainAdapter = null;
                        } else {
                            selectQueueMainAdapter = selectQueueMainAdapter4;
                        }
                        List<CategoryData> categories = filter.getCategories();
                        List<CategoryData> hubCategoryKey = filter.getHubCategoryKey();
                        selectQueueMainAdapter.setCategories(categories, hubCategoryKey != null ? CollectionsKt.toMutableList(hubCategoryKey) : null, loadQueuesSucceed.getQueuesLoaded(), loadQueuesSucceed.getHubsLoaded(), null, loadQueuesSucceed.getShowCastAssistanceCode());
                        VirtualQueueAnalytics vqAnalytics = selectQueueFragment.getVqAnalytics();
                        String simpleName = p0Var.getClass().getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        vqAnalytics.trackSelectQueuesLoad(simpleName, loadQueuesSucceed.getQueuesLoaded(), selectQueueParkButton.getData().getFilter().getTitle(), loadQueuesSucceed.getHubsLoaded());
                    }
                    Queue queue = (Queue) CollectionsKt.firstOrNull(loadQueuesSucceed.getQueuesLoaded());
                    if (queue != null && (queueId = queue.getQueueId()) != null) {
                        str = queueId;
                    }
                    selectQueueFragment.peekViewQueueId = str;
                    VQResponseEvent vQResponseEvent = new VQResponseEvent();
                    vQResponseEvent.setHeaders(loadQueuesSucceed.getEvent().getHeaders());
                    String headerValue = vQResponseEvent.getHeaderValue(VQResponseHeaderAttribute.CORRELATION_ID);
                    VqFragmentSelectQueueBinding binding3 = selectQueueFragment.getBinding();
                    if (binding3 != null && (recyclerView = binding3.queueList) != null) {
                        PerformanceTracking.logLoadTime$default(selectQueueFragment.getPerformanceTracking(), PerformanceTrackingScreenName.SELECT_QUEUE_SCREEN, recyclerView, headerValue, selectQueueFragment.isInitialLoad, false, 16, null);
                    }
                } else if (uiState instanceof PartyViewModel.UiState.SelectParkItem) {
                    SelectQueueParkButton selectQueueParkButton2 = selectQueueFragment.selectedPark;
                    if (selectQueueParkButton2 != null) {
                        selectQueueParkButton2.setParkSelected(false);
                    }
                    PartyViewModel.UiState.SelectParkItem selectParkItem = (PartyViewModel.UiState.SelectParkItem) uiState;
                    selectQueueFragment.selectedPark = selectParkItem.getParkItem();
                    SelectQueueParkButton selectQueueParkButton3 = selectQueueFragment.selectedPark;
                    if (selectQueueParkButton3 != null) {
                        selectQueueParkButton3.setParkSelected(true);
                    }
                    selectQueueFragment.selectedParkTab = String.valueOf(selectParkItem.getParkItem().getData().getFilter().getTitle());
                    selectQueueFragment.getVqAnalytics().trackSelectQueueParkTab(selectQueueFragment.selectedParkTab);
                } else if (uiState instanceof PartyViewModel.UiState.LoadingQueue) {
                    VqFragmentSelectQueueBinding binding4 = selectQueueFragment.getBinding();
                    if (binding4 != null && (ptrDisneyContainer2 = binding4.pullToRefreshContainer) != null) {
                        ptrDisneyContainer2.showLoadingHeader();
                    }
                } else if (uiState instanceof PartyViewModel.UiState.EmptyParks) {
                    SelectQueueMainAdapter selectQueueMainAdapter5 = selectQueueFragment.adapter;
                    if (selectQueueMainAdapter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("adapter");
                        selectQueueMainAdapter5 = null;
                    }
                    SelectQueueMainAdapter.setEmptyParkView$default(selectQueueMainAdapter5, false, 1, null);
                } else if (uiState instanceof PartyViewModel.UiState.NoActiveNetwork) {
                    VqFragmentSelectQueueBinding binding5 = selectQueueFragment.getBinding();
                    if (binding5 != null && (ptrDisneyContainer = binding5.pullToRefreshContainer) != null) {
                        ptrDisneyContainer.refreshComplete();
                    }
                    selectQueueFragment.showNoNetworkMessage();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(SelectQueueFragment selectQueueFragment, String str) {
            Intrinsics.checkNotNull(str);
            selectQueueFragment.loggedUser = str;
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00761 c00761 = SelectQueueFragment.this.new C00761(continuation);
            c00761.L$0 = obj;
            return c00761;
        }

        public final Object invokeSuspend(Object obj) {
            final kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SingleLiveEvent<PartyViewModel.UiState> state = SelectQueueFragment.this.getPartyViewModel().getState();
            final SelectQueueFragment selectQueueFragment = SelectQueueFragment.this;
            state.observe(selectQueueFragment, new SelectQueueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.p0
                public final Object invoke(Object obj2) {
                    return SelectQueueFragment.C00761.invokeSuspend$lambda$0(selectQueueFragment, p0Var, (PartyViewModel.UiState) obj2);
                }
            }));
            androidx.lifecycle.m0<String> loggedUserLiveData = SelectQueueFragment.this.getPartyViewModel().getLoggedUserLiveData();
            final SelectQueueFragment selectQueueFragment2 = SelectQueueFragment.this;
            loggedUserLiveData.observe(selectQueueFragment2, new SelectQueueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.q0
                public final Object invoke(Object obj2) {
                    return SelectQueueFragment.C00761.invokeSuspend$lambda$1(selectQueueFragment2, (String) obj2);
                }
            }));
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void displayPeekView() {
        this.didClickIcon = false;
        getPartyViewModel().virtualQueueAppType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentSelectQueueBinding getBinding() {
        return (VqFragmentSelectQueueBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PartyViewModel getPartyViewModel() {
        return (PartyViewModel) this.partyViewModel.getValue();
    }

    private final void getPositions() {
        kotlinx.coroutines.i.d(this, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void observeViewModel() {
        kotlinx.coroutines.i.d(androidx.lifecycle.f0.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00761(null), 3, (Object) null);
        getPartyViewModel().getParkConfigLiveData().observe(this, new SelectQueueFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.m0
            public final Object invoke(Object obj) {
                return SelectQueueFragment.observeViewModel$lambda$0(this.a, (String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$0(SelectQueueFragment selectQueueFragment, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(str, "parkType");
        VirtualQueueAnalytics vqAnalytics = selectQueueFragment.getVqAnalytics();
        String simpleName = SelectQueueFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        vqAnalytics.trackPeekViewLoad(simpleName, VQPageType.SELECTQUEUE, null, selectQueueFragment.selectedParkTab);
        String str3 = "";
        if (Intrinsics.areEqual(str, VirtualQueueConstants.DLR)) {
            String userSwid = selectQueueFragment.getVqAuthenticationManager().getUserSwid();
            if (userSwid != null && !StringsKt.contains$default(userSwid, FragmentConstants.SWID_COPY, false, 2, (Object) null)) {
                str3 = "swid:" + userSwid;
            }
        } else if (Intrinsics.areEqual(str, VirtualQueueConstants.WDW) && (str2 = selectQueueFragment.linkedGuestId) != null) {
            str3 = str2;
        }
        selectQueueFragment.showPeekView(selectQueueFragment.loggedUser, str3, VirtualQueueThemer.getString$default(selectQueueFragment.getVqThemer(), VQStringType.CommonPeekViewInstructionalText, null, false, 6, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$1(SelectQueueFragment selectQueueFragment) {
        selectQueueFragment.showMyQueues();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$1(SelectQueueFragment selectQueueFragment) {
        PtrDisneyContainer ptrDisneyContainer;
        VqFragmentSelectQueueBinding binding = selectQueueFragment.getBinding();
        if (binding == null || (ptrDisneyContainer = binding.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.performRefresh(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyViewModel partyViewModel_delegate$lambda$0(SelectQueueFragment selectQueueFragment) {
        return (PartyViewModel) v1.f(selectQueueFragment.requireActivity(), selectQueueFragment.getViewModelFactory()).a(PartyViewModel.class);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c6  */
    private final void setupParkSelection() {
        SelectQueueParkButton selectQueueParkButton;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        String tabContentId;
        this.selectedPark = null;
        this.filters = getVqThemer().getFilterData();
        float dimension = getResources().getDimension(R.dimen.vq_park_button_width);
        float f = getScreenSize().x;
        List<FilterData> list = this.filters;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filters");
            list = null;
        }
        if (f > list.size() * dimension) {
            float f2 = getScreenSize().x;
            List<FilterData> list2 = this.filters;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filters");
                list2 = null;
            }
            dimension = f2 / list2.size();
        }
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString(VirtualQueueConstants.PARK_ID_PARAM, null) : null;
        if (string == null) {
            selectQueueParkButton = null;
        } else {
            List<FilterData> list3 = this.filters;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filters");
                list3 = null;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                FilterData filterData = (FilterData) obj;
                boolean zContains$default = false;
                if (filterData != null && (tabContentId = filterData.getTabContentId()) != null) {
                    zContains$default = StringsKt.contains$default(tabContentId, string, false, 2, (Object) null);
                }
                if (zContains$default) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                selectQueueParkButton = null;
            } else {
                FilterData filterData2 = (FilterData) CollectionsKt.first(arrayList);
                int i = (int) dimension;
                List<FilterData> list4 = this.filters;
                if (list4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("filters");
                    list4 = null;
                }
                SelectQueueParkButton.Data data = new SelectQueueParkButton.Data(filterData2, i, "", String.valueOf(list4.size()));
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                selectQueueParkButton = new SelectQueueParkButton(contextRequireContext, data, getVqThemer(), getPicassoUtils());
            }
        }
        final ArrayList arrayList2 = new ArrayList();
        List<FilterData> list5 = this.filters;
        if (list5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("filters");
            list5 = null;
        }
        int i2 = 1;
        for (FilterData filterData3 : list5) {
            int i3 = i2 + 1;
            String strValueOf = String.valueOf(i2);
            List<FilterData> list6 = this.filters;
            if (list6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("filters");
                list6 = null;
            }
            SelectQueueParkButton.Data data2 = new SelectQueueParkButton.Data(filterData3, (int) dimension, strValueOf, String.valueOf(list6.size()));
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
            final SelectQueueParkButton selectQueueParkButton2 = new SelectQueueParkButton(contextRequireContext2, data2, getVqThemer(), getPicassoUtils());
            VqFragmentSelectQueueBinding binding = getBinding();
            if (binding != null && (linearLayout2 = binding.parkTabBar) != null) {
                linearLayout2.addView(selectQueueParkButton2);
            }
            arrayList2.add(selectQueueParkButton2);
            if (selectQueueParkButton != null) {
                if (Intrinsics.areEqual(selectQueueParkButton.getData().getFilter().getTabContentId(), selectQueueParkButton2.getData().getFilter().getTabContentId())) {
                    this.selectedPark = selectQueueParkButton2;
                    selectQueueParkButton2.setParkSelected(true);
                }
            } else if (this.selectedPark == null) {
                this.selectedPark = selectQueueParkButton2;
                selectQueueParkButton2.setParkSelected(true);
                this.selectedParkTab = String.valueOf(selectQueueParkButton2.getData().getFilter().getTitle());
            }
            selectQueueParkButton2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.virtualqueue.core.fragments.n0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectQueueFragment.setupParkSelection$lambda$1(this.a, selectQueueParkButton2, view);
                }
            });
            i2 = i3;
        }
        VqFragmentSelectQueueBinding binding2 = getBinding();
        if (binding2 != null && (linearLayout = binding2.parkTabBar) != null) {
            linearLayout.post(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.o0
                @Override // java.lang.Runnable
                public final void run() {
                    SelectQueueFragment.setupParkSelection$lambda$2(arrayList2);
                }
            });
        }
        if (this.selectedPark == null) {
            this.selectedPark = this.firstPark;
        }
        SelectQueueParkButton selectQueueParkButton3 = this.selectedPark;
        if (selectQueueParkButton3 != null) {
            selectQueueParkButton3.setParkSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupParkSelection$lambda$1(SelectQueueFragment selectQueueFragment, SelectQueueParkButton selectQueueParkButton, View view) {
        selectQueueFragment.getPartyViewModel().selectParkItem(selectQueueParkButton);
        Bundle arguments = selectQueueFragment.getArguments();
        if (arguments != null) {
            arguments.putString(VirtualQueueConstants.PARK_ID_PARAM, selectQueueParkButton.getData().getFilter().getTabContentId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupParkSelection$lambda$2(ArrayList arrayList) {
        SelectQueueParkButton.INSTANCE.adjustParkButtonsHeight(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showGenericErrorMessage() {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, null, false, 6, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, null, false, 6, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment.showGenericErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    private final void showMyQueues() {
        getVqAnalytics().trackSelectQueuesMyQueues();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        if (getActivity() != null) {
            requireActivity().finish();
        }
        if (!CommonExtensionsKt.isSafe(this) || this.isLinkedFromMyQueues) {
            return;
        }
        ActivityActions activityActions = getActivityActions();
        VirtualQueueFoundationActivity.Companion companion = VirtualQueueFoundationActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        activityActions.navigateTo(new IntentNavigationEntry.b(companion.createIntent(contextRequireContext)).withLoginCheck().m());
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final CreatePartyFragmentRouter getCreatePartyRouter() {
        CreatePartyFragmentRouter createPartyFragmentRouter = this.createPartyRouter;
        if (createPartyFragmentRouter != null) {
            return createPartyFragmentRouter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyRouter");
        return null;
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
    public final PerformanceTracking getPerformanceTracking() {
        PerformanceTracking performanceTracking = this.performanceTracking;
        if (performanceTracking != null) {
            return performanceTracking;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTracking");
        return null;
    }

    @NotNull
    public final PicassoUtils getPicassoUtils() {
        PicassoUtils picassoUtils = this.picassoUtils;
        if (picassoUtils != null) {
            return picassoUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("picassoUtils");
        return null;
    }

    @NotNull
    public final Point getScreenSize() {
        Point point = this.screenSize;
        if (point != null) {
            return point;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenSize");
        return null;
    }

    @NotNull
    public final SelectQueueMainAdapter.Factory getSelectQueueMainAdapterFactory() {
        SelectQueueMainAdapter.Factory factory = this.selectQueueMainAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectQueueMainAdapterFactory");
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
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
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

    @NotNull
    public final VirtualQueueRegions getVqRegions() {
        VirtualQueueRegions virtualQueueRegions = this.vqRegions;
        if (virtualQueueRegions != null) {
            return virtualQueueRegions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqRegions");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        Button button;
        Button button2;
        Button button3;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.isLinkedFromMyQueues = arguments.getBoolean(VirtualQueueConstants.IS_LINKED_FROM_MY_QUEUES);
        }
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        VqFragmentSelectQueueBinding binding = getBinding();
        SelectQueueMainAdapter selectQueueMainAdapter = null;
        viewGroup.removeView(binding != null ? binding.myQueues : null);
        VqFragmentSelectQueueBinding binding2 = getBinding();
        if (binding2 != null && (button3 = binding2.myQueues) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button3, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.l0
                public final Object invoke() {
                    return SelectQueueFragment.onActivityCreated$lambda$1(this.a);
                }
            }, 1, null);
        }
        VqFragmentSelectQueueBinding binding3 = getBinding();
        if (binding3 != null && (button2 = binding3.myQueues) != null) {
            button2.setText(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.SelectQueueMyStatusCta, null, false, 6, null));
        }
        VqFragmentSelectQueueBinding binding4 = getBinding();
        if (binding4 != null && (button = binding4.myQueues) != null) {
            getActivityActions().addHeaderRightView(button);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        this.adapter = getSelectQueueMainAdapterFactory().create(this, this, this, getVqThemer(), getPicassoUtils(), getFacilityUtils(), getVqAnalytics(), getVqRegions());
        VqFragmentSelectQueueBinding binding5 = getBinding();
        if (binding5 != null && (recyclerView3 = binding5.queueList) != null) {
            SelectQueueMainAdapter selectQueueMainAdapter2 = this.adapter;
            if (selectQueueMainAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                selectQueueMainAdapter2 = null;
            }
            recyclerView3.setAdapter(selectQueueMainAdapter2);
        }
        VqFragmentSelectQueueBinding binding6 = getBinding();
        if (binding6 != null && (recyclerView2 = binding6.queueList) != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        VqFragmentSelectQueueBinding binding7 = getBinding();
        if (binding7 != null && (recyclerView = binding7.queueList) != null) {
            SelectQueueMainAdapter selectQueueMainAdapter3 = this.adapter;
            if (selectQueueMainAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                selectQueueMainAdapter = selectQueueMainAdapter3;
            }
            recyclerView.addItemDecoration(new StickyHeadersItemDecoration(selectQueueMainAdapter));
        }
        getVqRegions().startTracking();
    }

    public boolean onBackPressed() {
        getVqAnalytics().trackSelectQueueBack();
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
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
        return VqFragmentSelectQueueBinding.inflate(inflater, container, false).getRoot();
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        Button button;
        super.onResume();
        SelectQueueParkButton selectQueueParkButton = this.selectedPark;
        if (selectQueueParkButton != null) {
            selectQueueParkButton.setParkSelected(true);
        }
        getActivityActions().setTitle(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.SelectQueueTitle, null, false, 6, null), true);
        VqFragmentSelectQueueBinding binding = getBinding();
        if (binding != null && (button = binding.myQueues) != null) {
            getActivityActions().addHeaderRightView(button);
        }
        this.isInitialLoad = true;
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.disney.wdpro.virtualqueue.core.fragments.k0
            @Override // java.lang.Runnable
            public final void run() {
                SelectQueueFragment.onResume$lambda$1(this.a);
            }
        }, 500L);
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.SELECT_QUEUE_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", this.isInitialLoad, false, 16, null);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        PtrDisneyContainer ptrDisneyContainer;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.SELECT_QUEUE_SCREEN.getScreenName());
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPartyViewModel().getLoggedUserFullName();
        setupParkSelection();
        this.isInitialLoad = true;
        VqFragmentSelectQueueBinding binding = getBinding();
        if (binding != null) {
            PtrDisneyContainer ptrDisneyContainer2 = binding.pullToRefreshContainer;
            Intrinsics.checkNotNullExpressionValue(ptrDisneyContainer2, "pullToRefreshContainer");
            setupCommonPullToRefresh(ptrDisneyContainer2, "VqSelectQueuePtrLoader");
        }
        VqFragmentSelectQueueBinding binding2 = getBinding();
        if (binding2 == null || (ptrDisneyContainer = binding2.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.SelectQueueFragment.onViewCreated.2
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                PtrDisneyContainer ptrDisneyContainer3;
                Intrinsics.checkNotNullParameter(frame, "frame");
                if (!SelectQueueFragment.this.isInitialLoad) {
                    SelectQueueFragment.this.getVqAnalytics().trackSelectQueueRefresh();
                }
                VqFragmentSelectQueueBinding binding3 = SelectQueueFragment.this.getBinding();
                if (binding3 != null && (ptrDisneyContainer3 = binding3.pullToRefreshContainer) != null) {
                    ptrDisneyContainer3.setEnabled(false);
                }
                SelectQueueFragment.this.getPartyViewModel().loadQueues();
            }

            public void onRefreshFinish() {
                PtrDisneyContainer ptrDisneyContainer3;
                if (CommonExtensionsKt.isSafe(SelectQueueFragment.this)) {
                    VqFragmentSelectQueueBinding binding3 = SelectQueueFragment.this.getBinding();
                    if (binding3 != null && (ptrDisneyContainer3 = binding3.pullToRefreshContainer) != null) {
                        ptrDisneyContainer3.setEnabled(true);
                    }
                    SelectQueueFragment.this.isInitialLoad = false;
                }
            }
        });
    }

    public final void setCreatePartyRouter(@NotNull CreatePartyFragmentRouter createPartyFragmentRouter) {
        Intrinsics.checkNotNullParameter(createPartyFragmentRouter, "<set-?>");
        this.createPartyRouter = createPartyFragmentRouter;
    }

    public final void setEventAttributes(@NotNull Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.eventAttributes = map;
    }

    public final void setFacilityUtils(@NotNull FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(facilityUtils, "<set-?>");
        this.facilityUtils = facilityUtils;
    }

    public final void setNavigationEntriesProvider(@NotNull VirtualQueueNavigationEntriesProvider virtualQueueNavigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(virtualQueueNavigationEntriesProvider, "<set-?>");
        this.navigationEntriesProvider = virtualQueueNavigationEntriesProvider;
    }

    public final void setParkAppConfiguration(@NotNull com.disney.wdpro.commons.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
    }

    public final void setPerformanceTracking(@NotNull PerformanceTracking performanceTracking) {
        Intrinsics.checkNotNullParameter(performanceTracking, "<set-?>");
        this.performanceTracking = performanceTracking;
    }

    public final void setPicassoUtils(@NotNull PicassoUtils picassoUtils) {
        Intrinsics.checkNotNullParameter(picassoUtils, "<set-?>");
        this.picassoUtils = picassoUtils;
    }

    public final void setScreenSize(@NotNull Point point) {
        Intrinsics.checkNotNullParameter(point, "<set-?>");
        this.screenSize = point;
    }

    public final void setSelectQueueMainAdapterFactory(@NotNull SelectQueueMainAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.selectQueueMainAdapterFactory = factory;
    }

    public final void setSharedPreferences(@NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<set-?>");
        this.sharedPreferences = sharedPreferences;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }

    public final void setVirtualQueueManager(@NotNull VirtualQueueManager virtualQueueManager) {
        Intrinsics.checkNotNullParameter(virtualQueueManager, "<set-?>");
        this.virtualQueueManager = virtualQueueManager;
    }

    public final void setVqAnalytics(@NotNull VirtualQueueAnalytics virtualQueueAnalytics) {
        Intrinsics.checkNotNullParameter(virtualQueueAnalytics, "<set-?>");
        this.vqAnalytics = virtualQueueAnalytics;
    }

    public final void setVqRegions(@NotNull VirtualQueueRegions virtualQueueRegions) {
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "<set-?>");
        this.vqRegions = virtualQueueRegions;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showCreateParty(boolean isAnonymous, boolean selectGuestInParty, @NotNull Queue queue, @NotNull String facilityId) {
        String string;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getPartyViewModel().clear();
        getVqAnalytics().trackSelectQueuesJoin(queue, facilityId);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, queue.getQueueId());
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("completionDeepLink")) != null) {
            bundle.putString("completionDeepLink", string);
        }
        ActivityActions.navigateTo$default(getActivityActions(), getCreatePartyRouter().getCreatePartyFragment(bundle, isAnonymous, false, selectGuestInParty), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showFinderDetails(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions activityActions = getActivityActions();
        VirtualQueueNavigationEntriesProvider navigationEntriesProvider = getNavigationEntriesProvider();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        activityActions.navigateTo(navigationEntriesProvider.getFinderDetailEntry(contextRequireContext, facilityId, true));
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectHubActions
    public void showHubQueues(@NotNull Hub hub) {
        String string;
        Intrinsics.checkNotNullParameter(hub, "hub");
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.HUB_ID_PARAM, hub.getId());
        bundle.putParcelable(VirtualQueueConstants.SELECTED_HUB, hub);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("completionDeepLink")) != null) {
            bundle.putString("completionDeepLink", string);
        }
        ActivityActions.navigateTo$default(getActivityActions(), HubLandingFragment.INSTANCE.newInstance(bundle), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showHyperlink(@NotNull String url, @NotNull Queue queue, @NotNull String park) {
        Intrinsics.checkNotNullParameter(url, ImagesContract.URL);
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(park, "park");
        super.showHyperlink(url);
        VirtualQueueAnalytics.trackHyperlinkClick$default(getVqAnalytics(), VQPageType.SELECTQUEUE, queue, park, false, 8, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showRequestEnableLocation() {
        getActivityActions().requestEnableLocation();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.SelectQueueActions
    public void showReviewDetails(@NotNull Queue queue, @NotNull String facilityId) {
        String string;
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        getPartyViewModel().clear();
        getVqAnalytics().trackSelectQueuesJoin(queue, facilityId);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, queue.getQueueId());
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("completionDeepLink")) != null) {
            bundle.putString("completionDeepLink", string);
        }
        ActivityActions.navigateTo$default(getActivityActions(), ReviewDetailsFragment.INSTANCE.newInstance(bundle), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    public final void triggerPeekView() {
        this.didClickIcon = true;
        if (!StringsKt.isBlank(this.primaryGuest)) {
            displayPeekView();
        } else if (Intrinsics.areEqual(getParkAppConfiguration().h(), VirtualQueueConstants.DLR)) {
            getPositions();
        } else {
            PartyViewModel.getLinkedGuests$default(getPartyViewModel(), this.peekViewQueueId, false, null, false, 12, null);
        }
    }
}
