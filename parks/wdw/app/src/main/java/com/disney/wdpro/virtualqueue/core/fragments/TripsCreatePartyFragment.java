package com.disney.wdpro.virtualqueue.core.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.disney.wdpro.virtualqueue.R;
import com.disney.wdpro.virtualqueue.core.VirtualQueueBaseFragment;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.ActivityActions;
import com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions;
import com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement;
import com.disney.wdpro.virtualqueue.core.interfaces.VirtualQueueNavigationEntriesProvider;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingAttribute;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingEventName;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTrackingScreenName;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel;
import com.disney.wdpro.virtualqueue.databinding.VqFragmentCreatePartyBinding;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetTripLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueDayPhase;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.service.model.TripGuest;
import com.disney.wdpro.virtualqueue.service.model.TripGuestIneligibleReason;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.CommonExtensionsKt;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegate;
import com.disney.wdpro.virtualqueue.ui.common.FragmentViewBindingDelegateKt;
import com.disney.wdpro.virtualqueue.ui.common.SnowballAnimationUtils;
import com.disney.wdpro.virtualqueue.ui.common.SnowballItemAnimator;
import com.disney.wdpro.virtualqueue.ui.create_party.TripsCreatePartyMainAdapter;
import com.disney.wdpro.virtualqueue.ui.my_queues.PtrMyQueuesHeader;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.CoroutineContext;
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

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 Õ\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002Õ\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0006J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0006J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010 \u001a\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001bH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0006J\u000f\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0006J\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010\u0006J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\u0006J\u001f\u0010*\u001a\u00020\t2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010.\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J-\u00105\u001a\u0004\u0018\u0001042\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\t2\u0006\u00107\u001a\u0002042\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010:\u001a\u00020\t2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b:\u0010/J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010\u0006J\u000f\u0010<\u001a\u00020\tH\u0016¢\u0006\u0004\b<\u0010\u0006J)\u0010A\u001a\u00020\t2\u0006\u0010=\u001a\u00020(2\u0006\u0010>\u001a\u00020(2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\tH\u0016¢\u0006\u0004\bC\u0010\u0006J\u0017\u0010D\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\bD\u0010\u0016J\u0017\u0010F\u001a\u00020\t2\u0006\u0010E\u001a\u00020(H\u0016¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020&H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\t2\u0006\u0010H\u001a\u00020&H\u0016¢\u0006\u0004\bK\u0010JJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010L\u001a\u00020&H\u0016¢\u0006\u0004\bM\u0010JJ\u0017\u0010O\u001a\u00020\t2\u0006\u0010N\u001a\u00020(H\u0016¢\u0006\u0004\bO\u0010GJ'\u0010U\u001a\u00020\t2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020P2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020&H\u0016¢\u0006\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010a\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010h\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010v\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R%\u0010}\u001a\u00020|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001R*\u0010\u0084\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u008b\u0001\u001a\u00030\u008a\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010\u0099\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R#\u0010¤\u0001\u001a\u0005\u0018\u00010\u009f\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¦\u0001\u001a\u00030¥\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001R\u001a\u0010©\u0001\u001a\u00030¨\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0019\u0010«\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u001a\u0010®\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001a\u0010°\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010¯\u0001R\u0019\u0010±\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010¬\u0001R\u0019\u0010²\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010¬\u0001R\u0019\u0010³\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010¬\u0001R\u0019\u0010´\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010¬\u0001R\u0019\u0010µ\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010¬\u0001R\u0019\u0010¶\u0001\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010¬\u0001R\u001a\u0010·\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¯\u0001R\u001a\u0010¸\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010¯\u0001R8\u0010»\u0001\u001a\u0011\u0012\u0005\u0012\u00030\u00ad\u0001\u0012\u0005\u0012\u00030º\u00010¹\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010¼\u0001\u001a\u0006\b½\u0001\u0010¾\u0001\"\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Á\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0017\u0010F\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bF\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Â\u0001R!\u0010É\u0001\u001a\u00030Ä\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010Ê\u0001R\u001f\u0010Ë\u0001\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Ê\u0001R\u001a\u0010Í\u0001\u001a\u00030Ì\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u001a\u0010Ï\u0001\u001a\u00030\u00ad\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010¯\u0001R\u001f\u0010Ð\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ê\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018\u0016X\u0096\u0005¢\u0006\b\u001a\u0006\bÒ\u0001\u0010Ó\u0001¨\u0006Ö\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment;", "Lcom/disney/wdpro/virtualqueue/core/VirtualQueueBaseFragment;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/CreatePartyActions;", "Lbn/a;", "Lkotlinx/coroutines/p0;", "<init>", "()V", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "requestType", "", "loadLinkedTickets", "(Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;)V", "observeViewModel", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$TripQueueOpen;", "state", "handleTripQueueOpen", "(Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$TripQueueOpen;)V", "handleContinue", "showReviewDetailsInEarlyCreation", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "response", "onJoinQueueSuccess", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "errorResponse", "onJoinQueueError", "(Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;)V", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "selectedGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "initialConflicts", "showConflictScreen", "(Ljava/util/List;Ljava/util/List;)V", "showIdentifiedQueueClosedErrorMessage", "showQueueClosedErrorMessage", "showGenericErrorMessage", "showTryAgainErrorMessage", "", "refreshOnDismiss", "", "maxParty", "showMaxPartySizeExceededErrorMessage", "(ZI)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "onResume", "onDestroy", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "showLinkTicket", "showConfirmation", "size", "updatedPartySize", "(I)V", "selected", "toggledSelectAll", "(Z)V", "toggledGuestSelection", "expanded", "onTripsFnfDrawerToggled", AnonymousPartySizeAdapter.PARTY_SIZE, "updateAnonymousPartySize", "Landroid/widget/TextView;", "minus", "plus", "Landroid/widget/LinearLayout;", "warningLayout", "closedQuMessage", "(Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/LinearLayout;)V", "onBackPressed", "()Z", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "navigationEntriesProvider", "Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;", "setNavigationEntriesProvider", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/VirtualQueueNavigationEntriesProvider;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "queueStateManagement", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "getQueueStateManagement", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "setQueueStateManagement", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;)V", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter$Factory;", "createPartyMainAdapterFactory", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter$Factory;", "getCreatePartyMainAdapterFactory", "()Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter$Factory;", "setCreatePartyMainAdapterFactory", "(Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter$Factory;)V", "Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", "binding$delegate", "Lcom/disney/wdpro/virtualqueue/ui/common/FragmentViewBindingDelegate;", "getBinding", "()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", "binding", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter;", "adapter", "Lcom/disney/wdpro/virtualqueue/ui/create_party/TripsCreatePartyMainAdapter;", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "headerView", "Lcom/disney/wdpro/virtualqueue/ui/my_queues/PtrMyQueuesHeader;", "fromHubLanding", "Z", "", VirtualQueueConstants.QUEUE_ID_PARAM, "Ljava/lang/String;", "completionDeepLink", "isDeepLinkedFlow", "isAnonymous", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SUPPRESS_CLOSE_ON_CONFIRMATION, VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, "needsRefreshForLinkedTickets", "headerText", "parkName", "", "", "eventAttributes", "Ljava/util/Map;", "getEventAttributes", "()Ljava/util/Map;", "setEventAttributes", "(Ljava/util/Map;)V", "changesMade", "I", "currentMaxParty", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel$delegate", "Lkotlin/Lazy;", "getPartyViewModel", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "partyViewModel", "Ljava/util/List;", "allGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "correlationId", "conflicts", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Companion", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTripsCreatePartyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TripsCreatePartyFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,642:1\n1#2:643\n1#2:665\n1#2:678\n1563#3:644\n1634#3,3:645\n774#3:648\n865#3,2:649\n1563#3:651\n1634#3,3:652\n1617#3,9:655\n1869#3:664\n1870#3:666\n1626#3:667\n1617#3,9:668\n1869#3:677\n1870#3:679\n1626#3:680\n1563#3:681\n1634#3,3:682\n1563#3:685\n1634#3,3:686\n*S KotlinDebug\n*F\n+ 1 TripsCreatePartyFragment.kt\ncom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment\n*L\n348#1:665\n351#1:678\n305#1:644\n305#1:645,3\n306#1:648\n306#1:649,2\n306#1:651\n306#1:652,3\n348#1:655,9\n348#1:664\n348#1:666\n348#1:667\n351#1:668,9\n351#1:677\n351#1:679\n351#1:680\n385#1:681\n385#1:682,3\n400#1:685\n400#1:686,3\n*E\n"})
public final class TripsCreatePartyFragment extends VirtualQueueBaseFragment implements CreatePartyActions, bn.a, kotlinx.coroutines.p0 {
    private TripsCreatePartyMainAdapter adapter;
    private int changesMade;

    @Inject
    public TripsCreatePartyMainAdapter.Factory createPartyMainAdapterFactory;
    private int currentMaxParty;

    @Inject
    public FacilityUtils facilityUtils;
    private boolean fromHubLanding;
    private PtrMyQueuesHeader headerView;
    private boolean isAnonymous;
    private boolean isDeepLinkedFlow;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @Inject
    public VirtualQueueNavigationEntriesProvider navigationEntriesProvider;
    private boolean needsRefreshForLinkedTickets;
    private boolean originatedFromDeeplink;

    @Inject
    public com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;

    @Inject
    public QueueStateManagement queueStateManagement;
    private boolean suppressCloseOnConfirmation;
    private boolean suppressHowToEnter;
    private int updatedPartySize;

    @Inject
    public u1.c viewModelFactory;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(TripsCreatePartyFragment.class, "binding", "getBinding()Lcom/disney/wdpro/virtualqueue/databinding/VqFragmentCreatePartyBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final /* synthetic */ kotlinx.coroutines.p0 $$delegate_0 = kotlinx.coroutines.q0.b();

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    @NotNull
    private final FragmentViewBindingDelegate binding = FragmentViewBindingDelegateKt.viewBinding(this, TripsCreatePartyFragment$binding$2.INSTANCE);

    @NotNull
    private String queueId = "";

    @NotNull
    private String completionDeepLink = "";

    @NotNull
    private String headerText = "";

    @NotNull
    private String parkName = "";

    @NotNull
    private Map<String, Object> eventAttributes = new LinkedHashMap();

    /* JADX INFO: renamed from: partyViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partyViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.r0
        public final Object invoke() {
            return TripsCreatePartyFragment.partyViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private List<LinkedGuest> selectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> allGuests = CollectionsKt.emptyList();

    @NotNull
    private Queue queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);

    @NotNull
    private String correlationId = "";

    @NotNull
    private List<Conflict> conflicts = CollectionsKt.emptyList();

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/disney/wdpro/virtualqueue/core/fragments/TripsCreatePartyFragment;", "data", "Landroid/os/Bundle;", "isAnonymous", "", VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, VirtualQueueConstants.SELECT_GUEST_IN_PARTY, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ TripsCreatePartyFragment newInstance$default(Companion companion, Bundle bundle, boolean z, boolean z2, boolean z3, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = true;
            }
            if ((i & 8) != 0) {
                z3 = true;
            }
            return companion.newInstance(bundle, z, z2, z3);
        }

        @NotNull
        public final TripsCreatePartyFragment newInstance(@Nullable Bundle data, boolean isAnonymous, boolean suppressHowToEnter, boolean selectGuestInParty) {
            TripsCreatePartyFragment tripsCreatePartyFragment = new TripsCreatePartyFragment();
            if (data == null) {
                data = new Bundle();
            }
            data.putBoolean("isAnonymous", isAnonymous);
            data.putBoolean(VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, suppressHowToEnter);
            data.putBoolean(VirtualQueueConstants.SELECT_GUEST_IN_PARTY, selectGuestInParty);
            tripsCreatePartyFragment.setArguments(data);
            return tripsCreatePartyFragment;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[QueueGuestIdMode.values().length];
            try {
                iArr[QueueGuestIdMode.IDENTIFIED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[JoinQueueErrorResponseStatus.values().length];
            try {
                iArr2[JoinQueueErrorResponseStatus.INVALID_GUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.PAUSED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.CLOSED_QUEUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[JoinQueueErrorResponseStatus.MAX_PARTY_SIZE_EXCEEDED.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VqFragmentCreatePartyBinding getBinding() {
        return (VqFragmentCreatePartyBinding) this.binding.getValue((Fragment) this, $$delegatedProperties[0]);
    }

    private final PartyViewModel getPartyViewModel() {
        return (PartyViewModel) this.partyViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleContinue() {
        Button button;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        PartyViewModel partyViewModel = getPartyViewModel();
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter = this.adapter;
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter2 = null;
        if (tripsCreatePartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter = null;
        }
        List<LinkedGuest> selectedGuests = tripsCreatePartyMainAdapter.getSelectedGuests();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedGuests, 10));
        Iterator<T> it = selectedGuests.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkedGuest) it.next()).getGuestId());
        }
        partyViewModel.modifyParty(arrayList);
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter3 = this.adapter;
        if (tripsCreatePartyMainAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter3 = null;
        }
        int selectedTripPartyCount = tripsCreatePartyMainAdapter3.getSelectedTripPartyCount();
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter4 = this.adapter;
        if (tripsCreatePartyMainAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter4 = null;
        }
        getVirtualQueueAnalytics().trackTripsConfirmPartyStart(selectedTripPartyCount, tripsCreatePartyMainAdapter4.getSelectedFamilyFriendsCount(), this.queue);
        if (!this.queue.getIsAcceptingJoins()) {
            if (!this.queue.getIsAcceptingPartyCreation()) {
                showQueueClosedErrorMessage();
                return;
            } else if (this.queue.getIsPlanningPartyPreselectionEnabled()) {
                getActivityActions().navigateBack();
                return;
            } else {
                showReviewDetailsInEarlyCreation();
                return;
            }
        }
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter5 = this.adapter;
        if (tripsCreatePartyMainAdapter5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter5 = null;
        }
        tripsCreatePartyMainAdapter5.showLoading(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyJoinLoading, this.queue.getContentId(), false, 4, null));
        PartyViewModel partyViewModel2 = getPartyViewModel();
        String queueId = this.queue.getQueueId();
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter6 = this.adapter;
        if (tripsCreatePartyMainAdapter6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            tripsCreatePartyMainAdapter2 = tripsCreatePartyMainAdapter6;
        }
        List<LinkedGuest> selectedGuests2 = tripsCreatePartyMainAdapter2.getSelectedGuests();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(selectedGuests2, 10));
        Iterator<T> it2 = selectedGuests2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LinkedGuest) it2.next()).getGuestId());
        }
        partyViewModel2.onJoinQueue(queueId, arrayList2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleTripQueueOpen(PartyViewModel.UiState.TripQueueOpen state) throws NoWhenBranchMatchedException {
        String ancestorThemePark;
        RecyclerView recyclerView;
        Button button;
        this.queue = state.getQueue();
        this.correlationId = state.getCorrelationId();
        GetTripLinkedGuestsResponse tripResponse = state.getTripResponse();
        this.currentMaxParty = tripResponse.getSelectionLimit();
        Facility facility = getFacilityUtils().getFacility(this.queue.getExternalDefinitionId());
        if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null) {
            ancestorThemePark = "";
        }
        this.parkName = ancestorThemePark;
        List<TripGuest> guests = tripResponse.getTripGuests().getGuests();
        List<TripGuest> ineligibleGuests = tripResponse.getTripGuests().getIneligibleGuests();
        List<TripGuest> guests2 = tripResponse.getOtherGuests().getGuests();
        List<TripGuest> ineligibleGuests2 = tripResponse.getOtherGuests().getIneligibleGuests();
        List<TripGuest> list = guests;
        List<TripGuest> list2 = ineligibleGuests;
        List<TripGuest> list3 = guests2;
        List<TripGuest> list4 = ineligibleGuests2;
        List listPlus = CollectionsKt.plus(CollectionsKt.plus(CollectionsKt.plus(list, list2), list3), list4);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listPlus, 10));
        Iterator it = listPlus.iterator();
        while (it.hasNext()) {
            arrayList.add(CommonExtensionsKt.toLinkedGuest((TripGuest) it.next()));
        }
        this.allGuests = arrayList;
        List listPlus2 = CollectionsKt.plus(list, list3);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus2) {
            if (((TripGuest) obj).getIsSelected()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(CommonExtensionsKt.toLinkedGuest((TripGuest) it2.next()));
        }
        this.selectedGuests = arrayList3;
        VqFragmentCreatePartyBinding binding = getBinding();
        boolean z = false;
        if (binding != null) {
            binding.updateScreenContainer.setVisibility(8);
            binding.continueButton.setEnabled(!this.selectedGuests.isEmpty());
            binding.continueButton.setVisibility(0);
            binding.continueButton.sendAccessibilityEvent(8);
            binding.refreshMessage.setVisibility(8);
            binding.refreshButton.setVisibility(8);
        }
        if (!this.queue.getIsAcceptingPartyCreation()) {
            CommonExtensionsKt.refreshTipBoard(this);
            getPartyViewModel().showClosedQueueMessage();
        }
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionHeight, this.queue.getContentId(), false, 4, null);
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter = this.adapter;
        if (tripsCreatePartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter = null;
        }
        tripsCreatePartyMainAdapter.setQueueNameHeader(this.queue, string$default);
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter2 = this.adapter;
        if (tripsCreatePartyMainAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter2 = null;
        }
        tripsCreatePartyMainAdapter2.setGuests(guests, ineligibleGuests, guests2, ineligibleGuests2);
        this.conflicts = tripResponse.getConflicts();
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter3 = this.adapter;
        if (tripsCreatePartyMainAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter3 = null;
        }
        tripsCreatePartyMainAdapter3.updateGuestConflicts(this.conflicts, this.queue, this.parkName);
        if (this.queue.getIsAcceptingPartyCreation() && !this.queue.getIsAcceptingJoins()) {
            z = true;
        }
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (button = binding2.continueButton) != null) {
            button.setText(z ? (this.queue.getDayPhase() == QueueDayPhase.PRE_OPEN || this.queue.getIsAcceptingPartyCreation()) ? VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyAlternateCta, this.queue.getContentId(), false, 4, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyMainCta, this.queue.getContentId(), false, 4, null) : VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyMainCta, this.queue.getContentId(), false, 4, null));
        }
        VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it3 = list4.iterator();
        while (it3.hasNext()) {
            TripGuestIneligibleReason ineligibleReason = ((TripGuest) it3.next()).getIneligibleReason();
            String ineligibleReason2 = ineligibleReason != null ? ineligibleReason.getIneligibleReason() : null;
            if (ineligibleReason2 != null) {
                arrayList4.add(ineligibleReason2);
            }
        }
        String strBuildIneligibleReasonsString = virtualQueueAnalytics.buildIneligibleReasonsString(arrayList4);
        VirtualQueueAnalytics virtualQueueAnalytics2 = getVirtualQueueAnalytics();
        ArrayList arrayList5 = new ArrayList();
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            TripGuestIneligibleReason ineligibleReason3 = ((TripGuest) it4.next()).getIneligibleReason();
            String ineligibleReason4 = ineligibleReason3 != null ? ineligibleReason3.getIneligibleReason() : null;
            if (ineligibleReason4 != null) {
                arrayList5.add(ineligibleReason4);
            }
        }
        String strBuildIneligibleReasonsString2 = virtualQueueAnalytics2.buildIneligibleReasonsString(arrayList5);
        VirtualQueueAnalytics virtualQueueAnalytics3 = getVirtualQueueAnalytics();
        int size = guests2.size();
        int size2 = ineligibleGuests2.size();
        int size3 = guests.size() + ineligibleGuests.size();
        int size4 = guests.size();
        int size5 = ineligibleGuests.size();
        Queue queue = this.queue;
        String simpleName = TripsCreatePartyFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        virtualQueueAnalytics3.trackTripsConfirmPartyLoad(size, size2, strBuildIneligibleReasonsString, size3, size4, size5, strBuildIneligibleReasonsString2, queue, simpleName);
        this.eventAttributes.put(PerformanceTrackingAttribute.LINKED_GUESTS.getAttrName(), Integer.valueOf(this.allGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.selectedGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.UNSELECTED_GUESTS_START.getAttrName(), Integer.valueOf(this.allGuests.size() - this.selectedGuests.size()));
        this.eventAttributes.put(PerformanceTrackingAttribute.ANONYMOUS_GUEST.getAttrName(), Boolean.FALSE);
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView = binding3.itemList) != null) {
            PerformanceTracking.logLoadTime$default(getPerformanceTracking(), PerformanceTrackingScreenName.CREATE_PARTY_SCREEN, recyclerView, this.correlationId, false, false, 16, null);
        }
        getPerformanceTracking().logTimedActionStart(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
    }

    private final void loadLinkedTickets(GetLinkedGuestsRequestType requestType) {
        Button button;
        this.needsRefreshForLinkedTickets = false;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (button = binding.continueButton) != null) {
            button.setEnabled(false);
        }
        PartyViewModel.getLinkedGuests$default(getPartyViewModel(), this.queueId, false, null, true, 4, null);
    }

    static /* synthetic */ void loadLinkedTickets$default(TripsCreatePartyFragment tripsCreatePartyFragment, GetLinkedGuestsRequestType getLinkedGuestsRequestType, int i, Object obj) {
        if ((i & 1) != 0) {
            getLinkedGuestsRequestType = GetLinkedGuestsRequestType.DEFAULT;
        }
        tripsCreatePartyFragment.loadLinkedTickets(getLinkedGuestsRequestType);
    }

    private final void observeViewModel() {
        getPartyViewModel().getState().observe(this, new TripsCreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.t0
            public final Object invoke(Object obj) {
                return TripsCreatePartyFragment.observeViewModel$lambda$0(this.a, (PartyViewModel.UiState) obj);
            }
        }));
        getPartyViewModel().getQueueType().observe(this, new TripsCreatePartyFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.virtualqueue.core.fragments.u0
            public final Object invoke(Object obj) {
                return TripsCreatePartyFragment.observeViewModel$lambda$1(this.a, (QueueGuestIdMode) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit observeViewModel$lambda$0(TripsCreatePartyFragment tripsCreatePartyFragment, PartyViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        PtrDisneyContainer ptrDisneyContainer;
        Intrinsics.checkNotNullParameter(uiState, "it");
        if (uiState instanceof PartyViewModel.UiState.Error) {
            tripsCreatePartyFragment.showGenericErrorMessage();
        } else if (uiState instanceof PartyViewModel.UiState.TripQueueOpen) {
            tripsCreatePartyFragment.handleTripQueueOpen((PartyViewModel.UiState.TripQueueOpen) uiState);
            ActivityActions.setTitle$default(tripsCreatePartyFragment.getActivityActions(), tripsCreatePartyFragment.headerText, false, 2, null);
            VqFragmentCreatePartyBinding binding = tripsCreatePartyFragment.getBinding();
            if (binding != null && (ptrDisneyContainer = binding.pullToRefreshContainer) != null) {
                ptrDisneyContainer.refreshComplete();
            }
        } else if (uiState instanceof PartyViewModel.UiState.JoinQueue) {
            tripsCreatePartyFragment.onJoinQueueSuccess(((PartyViewModel.UiState.JoinQueue) uiState).getResponse());
        } else if (uiState instanceof PartyViewModel.UiState.JoinError) {
            tripsCreatePartyFragment.onJoinQueueError(((PartyViewModel.UiState.JoinError) uiState).getErrorResponse());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeViewModel$lambda$1(TripsCreatePartyFragment tripsCreatePartyFragment, QueueGuestIdMode queueGuestIdMode) {
        if ((queueGuestIdMode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[queueGuestIdMode.ordinal()]) == 1) {
            tripsCreatePartyFragment.showIdentifiedQueueClosedErrorMessage();
        }
        if (tripsCreatePartyFragment.queue.getIsAcceptingPartyCreation() && tripsCreatePartyFragment.queue.getIsAcceptingJoins()) {
            tripsCreatePartyFragment.showQueueClosedErrorMessage();
        }
        return Unit.INSTANCE;
    }

    private final void onJoinQueueError(JoinQueueErrorResponse errorResponse) {
        CommonExtensionsKt.refreshTipBoard(this);
        int i = WhenMappings.$EnumSwitchMapping$1[errorResponse.getResponseStatus().ordinal()];
        if (i == 1) {
            showConflictScreen(this.selectedGuests, errorResponse.getConflicts());
            return;
        }
        if (i == 2 || i == 3) {
            showQueueClosedErrorMessage();
            return;
        }
        if (i == 4) {
            int iIntValue = errorResponse.getErrorData().getOrDefault("maxPartySize", Integer.valueOf(this.queue.getMaxPartySize())).intValue();
            this.currentMaxParty = iIntValue;
            showMaxPartySizeExceededErrorMessage(true, iIntValue);
        } else if (errorResponse.getHttpStatus() == 429) {
            showTryAgainErrorMessage();
        } else {
            showGenericErrorMessage();
        }
    }

    private final void onJoinQueueSuccess(GetPositionsResponse response) {
        getVirtualQueueAnalytics().trackLocation(getLocationMonitor());
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_SUCCESS.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.JOIN_FLOW_TIME, this.eventAttributes);
        showConfirmation(response);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(TripsCreatePartyFragment tripsCreatePartyFragment) {
        tripsCreatePartyFragment.handleContinue();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PartyViewModel partyViewModel_delegate$lambda$0(TripsCreatePartyFragment tripsCreatePartyFragment) {
        return (PartyViewModel) v1.f(tripsCreatePartyFragment.requireActivity(), tripsCreatePartyFragment.getViewModelFactory()).a(PartyViewModel.class);
    }

    private final void showConflictScreen(List<LinkedGuest> selectedGuests, List<Conflict> initialConflicts) {
        ConflictFragment conflictFragmentNewInstance = ConflictFragment.INSTANCE.newInstance(selectedGuests, this.queue, initialConflicts, this.completionDeepLink, this.suppressCloseOnConfirmation);
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), selectedGuests);
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_NSF.getAttrName());
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        ActivityActions.navigateTo$default(getActivityActions(), conflictFragmentNewInstance, new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void showConflictScreen$default(TripsCreatePartyFragment tripsCreatePartyFragment, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        tripsCreatePartyFragment.showConflictScreen(list, list2);
    }

    private final void showGenericErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersJoinErrorTitle, this.queue.getContentId(), false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment.showGenericErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                androidx.fragment.app.r activity = TripsCreatePartyFragment.this.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, true);
    }

    private final void showIdentifiedQueueClosedErrorMessage() {
        Button button;
        CommonExtensionsKt.refreshTipBoard(this);
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter = this.adapter;
        if (tripsCreatePartyMainAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapter = null;
        }
        tripsCreatePartyMainAdapter.updateGuestConflicts(this.conflicts, this.queue, this.parkName);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding == null || (button = binding.continueButton) == null) {
            return;
        }
        button.setEnabled(!this.selectedGuests.isEmpty());
    }

    private final void showMaxPartySizeExceededErrorMessage(final boolean refreshOnDismiss, int maxParty) {
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededMessage, MapsKt.mapOf(TuplesKt.to("maxPartySize", Integer.valueOf(maxParty))), this.queue.getContentId(), false, 8, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersMaxPartyExceededTitle, this.queue.getContentId(), false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment.showMaxPartySizeExceededErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                if (refreshOnDismiss) {
                    TripsCreatePartyFragment.loadLinkedTickets$default(this, null, 1, null);
                }
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    private final void showQueueClosedErrorMessage() {
        CommonExtensionsKt.refreshTipBoard(this);
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersLandClosedTitle, this.queue.getContentId(), false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment.showQueueClosedErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
                FragmentManager supportFragmentManager;
                if (TripsCreatePartyFragment.this.fromHubLanding) {
                    androidx.fragment.app.r activity = TripsCreatePartyFragment.this.getActivity();
                    if (activity != null) {
                        activity.onBackPressed();
                        return;
                    }
                    return;
                }
                if ((TripsCreatePartyFragment.this.originatedFromDeeplink ? this : null) != null) {
                    androidx.fragment.app.r activity2 = TripsCreatePartyFragment.this.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                        return;
                    }
                    return;
                }
                androidx.fragment.app.r activity3 = TripsCreatePartyFragment.this.getActivity();
                if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                    return;
                }
                supportFragmentManager.l1((String) null, 1);
            }

            public void onErrorBannerRetry(String tag) {
            }
        }, false, false);
    }

    private final void showReviewDetailsInEarlyCreation() {
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        androidx.fragment.app.r activity = getActivity();
        if (((activity == null || (supportFragmentManager2 = activity.getSupportFragmentManager()) == null) ? 0 : supportFragmentManager2.y0()) > 1) {
            androidx.fragment.app.r activity2 = getActivity();
            if (activity2 == null || (supportFragmentManager = activity2.getSupportFragmentManager()) == null) {
                return;
            }
            supportFragmentManager.m1();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(VirtualQueueConstants.QUEUE_ID_PARAM, this.queue.getQueueId());
        bundle.putBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, this.originatedFromDeeplink);
        bundle.putBoolean(VirtualQueueConstants.HUB_LANDING, this.fromHubLanding);
        ActivityActions.navigateTo$default(getActivityActions(), ReviewDetailsFragment.INSTANCE.newInstance(bundle), new com.disney.wdpro.support.anim.g(), false, false, false, 28, null);
    }

    private final void showTryAgainErrorMessage() {
        showIdentifiedQueueClosedErrorMessage();
        showErrorBanner(VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorMessage, this.queue.getContentId(), false, 4, null), VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.ErrorBannersRetryErrorTitle, this.queue.getContentId(), false, 4, null), new com.disney.wdpro.support.dialog.p.d() { // from class: com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment.showTryAgainErrorMessage.1
            public void onErrorBannerDismiss(String tag) {
            }

            public void onErrorBannerRetry(String tag) {
                TripsCreatePartyFragment.this.handleContinue();
            }
        }, true, false);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void closedQuMessage(@NotNull TextView minus, @NotNull TextView plus, @NotNull LinearLayout warningLayout) {
        Intrinsics.checkNotNullParameter(minus, "minus");
        Intrinsics.checkNotNullParameter(plus, "plus");
        Intrinsics.checkNotNullParameter(warningLayout, "warningLayout");
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @NotNull
    public final TripsCreatePartyMainAdapter.Factory getCreatePartyMainAdapterFactory() {
        TripsCreatePartyMainAdapter.Factory factory = this.createPartyMainAdapterFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("createPartyMainAdapterFactory");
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
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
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
    public final QueueStateManagement getQueueStateManagement() {
        QueueStateManagement queueStateManagement = this.queueStateManagement;
        if (queueStateManagement != null) {
            return queueStateManagement;
        }
        Intrinsics.throwUninitializedPropertyAccessException("queueStateManagement");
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

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        LinearLayout linearLayout;
        TextView textView;
        Button button;
        ConstraintLayout constraintLayout;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        LinearLayout linearLayout2;
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding != null && (linearLayout2 = binding.launchingContainer) != null) {
            linearLayout2.setVisibility(8);
        }
        ActivityActions.setTitle$default(getActivityActions(), this.headerText, false, 2, null);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(1);
        SnowballItemAnimator defaultItemAnimator = SnowballAnimationUtils.getDefaultItemAnimator(getResources());
        TripsCreatePartyMainAdapter.Factory createPartyMainAdapterFactory = getCreatePartyMainAdapterFactory();
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        TripsCreatePartyMainAdapter tripsCreatePartyMainAdapterCreate = createPartyMainAdapterFactory.create(rVarRequireActivity, this, getVqThemer());
        this.adapter = tripsCreatePartyMainAdapterCreate;
        if (tripsCreatePartyMainAdapterCreate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tripsCreatePartyMainAdapterCreate = null;
        }
        com.disney.wdpro.support.sticky_header.m mVar = new com.disney.wdpro.support.sticky_header.m(tripsCreatePartyMainAdapterCreate);
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null && (recyclerView4 = binding2.itemList) != null) {
            recyclerView4.setItemAnimator(defaultItemAnimator);
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 != null && (recyclerView3 = binding3.itemList) != null) {
            recyclerView3.setLayoutManager(linearLayoutManager);
        }
        VqFragmentCreatePartyBinding binding4 = getBinding();
        if (binding4 != null && (recyclerView2 = binding4.itemList) != null) {
            TripsCreatePartyMainAdapter tripsCreatePartyMainAdapter = this.adapter;
            if (tripsCreatePartyMainAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                tripsCreatePartyMainAdapter = null;
            }
            recyclerView2.setAdapter(tripsCreatePartyMainAdapter);
        }
        VqFragmentCreatePartyBinding binding5 = getBinding();
        if (binding5 != null && (recyclerView = binding5.itemList) != null) {
            recyclerView.addItemDecoration(mVar);
        }
        VqFragmentCreatePartyBinding binding6 = getBinding();
        if (binding6 != null && (constraintLayout = binding6.updateScreenContainer) != null) {
            constraintLayout.setVisibility(8);
        }
        VqFragmentCreatePartyBinding binding7 = getBinding();
        if (binding7 != null && (button = binding7.refreshButton) != null) {
            button.setVisibility(8);
        }
        VqFragmentCreatePartyBinding binding8 = getBinding();
        if (binding8 != null && (textView = binding8.refreshMessage) != null) {
            textView.setVisibility(8);
        }
        VqFragmentCreatePartyBinding binding9 = getBinding();
        if (binding9 != null && (linearLayout = binding9.totalGuestsWarningContainer) != null) {
            linearLayout.setVisibility(8);
        }
        loadLinkedTickets$default(this, null, 1, null);
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == getNavigationEntriesProvider().getLinkingRequestCode()) {
            if (resultCode == -1) {
                loadLinkedTickets$default(this, null, 1, null);
                return;
            }
            VirtualQueueAnalytics virtualQueueAnalytics = getVirtualQueueAnalytics();
            List<LinkedGuest> list = this.allGuests;
            Queue queue = this.queue;
            int size = this.selectedGuests.size();
            String simpleName = TripsCreatePartyFragment.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            virtualQueueAnalytics.trackCreatePartyLoad(list, queue, size, simpleName);
        }
    }

    public boolean onBackPressed() {
        getVirtualQueueAnalytics().trackBackPress();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        this.eventAttributes.put(PerformanceTrackingAttribute.EXIT_POINT.getAttrName(), PerformanceTrackingAttribute.EXIT_BACK_PRESSED.getAttrName());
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
        View viewInflate = inflater.inflate(R.layout.vq_fragment_create_party, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(VirtualQueueConstants.QUEUE_ID_PARAM, "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.queueId = string;
            this.fromHubLanding = arguments.getBoolean(VirtualQueueConstants.HUB_LANDING, false);
            String string2 = arguments.getString("completionDeepLink", "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.completionDeepLink = string2;
            this.isDeepLinkedFlow = !StringsKt.isBlank(string2);
            this.isAnonymous = arguments.getBoolean("isAnonymous", false);
            this.suppressHowToEnter = arguments.getBoolean(VirtualQueueConstants.SUPPRESS_HOW_TO_ENTER, false);
            this.originatedFromDeeplink = arguments.getBoolean(VirtualQueueConstants.ORIGINATED_FROM_DEEPLINK_PARAM, false);
            this.suppressCloseOnConfirmation = Intrinsics.areEqual(arguments.getString(VirtualQueueConstants.SUPPRESS_OVERVIEW_PARAM), "yes");
        }
        return viewInflate;
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
        kotlinx.coroutines.q0.f(this, (CancellationException) null, 1, (Object) null);
    }

    public void onResume() {
        super.onResume();
        SnowballHeader header = getActivityActions().getHeader();
        if (header != null) {
            header.setVisibility(0);
        }
        if (this.needsRefreshForLinkedTickets) {
            loadLinkedTickets$default(this, null, 1, null);
        }
        PerformanceTracking performanceTracking = getPerformanceTracking();
        PerformanceTrackingScreenName performanceTrackingScreenName = PerformanceTrackingScreenName.CREATE_PARTY_SCREEN;
        View viewRequireView = requireView();
        Intrinsics.checkNotNullExpressionValue(viewRequireView, "requireView(...)");
        PerformanceTracking.logLoadTime$default(performanceTracking, performanceTrackingScreenName, viewRequireView, "", true, false, 16, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void onTripsFnfDrawerToggled(boolean expanded) {
        getVirtualQueueAnalytics().trackTripsFamilyFriendsDrawer(expanded);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        PtrDisneyContainer ptrDisneyContainer;
        Button button;
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.eventAttributes.put(PerformanceTrackingAttribute.LOAD_TIME_SCREEN_NAME.getAttrName(), PerformanceTrackingScreenName.CREATE_PARTY_SCREEN.getScreenName());
        this.headerText = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.CreatePartyHeaderWithDeepLink, null, false, 6, null);
        VqFragmentCreatePartyBinding binding = getBinding();
        PtrMyQueuesHeader ptrMyQueuesHeader = null;
        if (binding != null && (button = binding.continueButton) != null) {
            CommonExtensionsKt.setOnDebouncedClickListener$default(button, 0, new Function0() { // from class: com.disney.wdpro.virtualqueue.core.fragments.s0
                public final Object invoke() {
                    return TripsCreatePartyFragment.onViewCreated$lambda$0(this.a);
                }
            }, 1, null);
        }
        if (getLocationMonitor().c(true) == null) {
            getLocationMonitor().b(true);
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        PtrMyQueuesHeader ptrMyQueuesHeader2 = new PtrMyQueuesHeader(contextRequireContext);
        this.headerView = ptrMyQueuesHeader2;
        ptrMyQueuesHeader2.setVqThemer(getVqThemer());
        PtrMyQueuesHeader ptrMyQueuesHeader3 = this.headerView;
        if (ptrMyQueuesHeader3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            ptrMyQueuesHeader3 = null;
        }
        ptrMyQueuesHeader3.configureLoader("VqTripsCreatePartyPtrLoader", Reflection.getOrCreateKotlinClass(TripsCreatePartyFragment.class).getSimpleName());
        PtrMyQueuesHeader ptrMyQueuesHeader4 = this.headerView;
        if (ptrMyQueuesHeader4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerView");
            ptrMyQueuesHeader4 = null;
        }
        ptrMyQueuesHeader4.setVisibility(8);
        VqFragmentCreatePartyBinding binding2 = getBinding();
        if (binding2 != null) {
            PtrDisneyContainer ptrDisneyContainer2 = binding2.pullToRefreshContainer;
            PtrMyQueuesHeader ptrMyQueuesHeader5 = this.headerView;
            if (ptrMyQueuesHeader5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
                ptrMyQueuesHeader5 = null;
            }
            ptrDisneyContainer2.addPtrUIHandler(ptrMyQueuesHeader5);
            PtrDisneyContainer ptrDisneyContainer3 = binding2.pullToRefreshContainer;
            PtrMyQueuesHeader ptrMyQueuesHeader6 = this.headerView;
            if (ptrMyQueuesHeader6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerView");
            } else {
                ptrMyQueuesHeader = ptrMyQueuesHeader6;
            }
            ptrDisneyContainer3.setHeaderView(ptrMyQueuesHeader);
            binding2.pullToRefreshContainer.setEnablePtr(true);
        }
        VqFragmentCreatePartyBinding binding3 = getBinding();
        if (binding3 == null || (ptrDisneyContainer = binding3.pullToRefreshContainer) == null) {
            return;
        }
        ptrDisneyContainer.setPtrHandler(new d90.b() { // from class: com.disney.wdpro.virtualqueue.core.fragments.TripsCreatePartyFragment.onViewCreated.4
            public /* bridge */ /* synthetic */ boolean checkCanDoRefresh(PtrBaseContainer ptrBaseContainer, View view2, View view3) {
                return super.checkCanDoRefresh(ptrBaseContainer, view2, view3);
            }

            public void onRefreshBegin(PtrBaseContainer frame) {
                PtrDisneyContainer ptrDisneyContainer4;
                Intrinsics.checkNotNullParameter(frame, "frame");
                VqFragmentCreatePartyBinding binding4 = TripsCreatePartyFragment.this.getBinding();
                if (binding4 == null || (ptrDisneyContainer4 = binding4.pullToRefreshContainer) == null) {
                    return;
                }
                ptrDisneyContainer4.refreshComplete();
            }

            public void onRefreshFinish() {
            }
        });
    }

    public final void setCreatePartyMainAdapterFactory(@NotNull TripsCreatePartyMainAdapter.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.createPartyMainAdapterFactory = factory;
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

    public final void setQueueStateManagement(@NotNull QueueStateManagement queueStateManagement) {
        Intrinsics.checkNotNullParameter(queueStateManagement, "<set-?>");
        this.queueStateManagement = queueStateManagement;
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

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void showConfirmation(@NotNull GetPositionsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        ActivityActions.navigateTo$default(getActivityActions(), VirtualQueueConfirmationFragment.INSTANCE.newInstance(response, this.completionDeepLink, this.suppressCloseOnConfirmation, this.queue.getContentId()), new com.disney.wdpro.support.anim.g(), true, false, false, 24, null);
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void showLinkTicket() {
        getVirtualQueueAnalytics().trackLinkTicketOrPass();
        this.eventAttributes.put(PerformanceTrackingAttribute.SELECTED_GUESTS_END.getAttrName(), Integer.valueOf(this.updatedPartySize));
        this.eventAttributes.put(PerformanceTrackingAttribute.CHANGES_MADE.getAttrName(), Integer.valueOf(this.changesMade));
        getPerformanceTracking().logTimedActionEnd(PerformanceTrackingEventName.SCREEN_TIME, this.eventAttributes);
        getActivityActions().navigateTo(getNavigationEntriesProvider().getLinkTicketsAndPassesNavigationEntry());
        this.needsRefreshForLinkedTickets = true;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void toggledGuestSelection(boolean selected) {
        VirtualQueueAnalytics.trackGuestSelectionToggled$default(getVirtualQueueAnalytics(), selected, null, 2, null);
        this.changesMade++;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void toggledSelectAll(boolean selected) {
        if (selected) {
            int i = this.updatedPartySize;
            int i2 = this.currentMaxParty;
            if (i > i2) {
                showMaxPartySizeExceededErrorMessage(false, i2);
            }
        }
        if (selected) {
            getVirtualQueueAnalytics().trackTripsSelectAllEligible(this.queue.getName());
        }
        this.changesMade++;
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void updateAnonymousPartySize(int partySize) {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.CreatePartyActions
    public void updatedPartySize(int size) {
        Button button;
        this.updatedPartySize = size;
        VqFragmentCreatePartyBinding binding = getBinding();
        if (binding == null || (button = binding.continueButton) == null) {
            return;
        }
        boolean z = false;
        if (1 <= size && size <= this.currentMaxParty) {
            z = true;
        }
        button.setEnabled(z);
    }
}
