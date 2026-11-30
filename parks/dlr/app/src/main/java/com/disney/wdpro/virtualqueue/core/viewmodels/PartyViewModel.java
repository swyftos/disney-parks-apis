package com.disney.wdpro.virtualqueue.core.viewmodels;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.transportation.car_finder_ui.util.AESDecryptionHandler;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.interfaces.LoggedInUser;
import com.disney.wdpro.virtualqueue.core.manager.PerformanceTracking;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueAnalytics;
import com.disney.wdpro.virtualqueue.core.manager.VirtualQueueManager;
import com.disney.wdpro.virtualqueue.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetPositionsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetQueuesEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.JoinQueueEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.VQResponseEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.VQResponseHeaderAttribute;
import com.disney.wdpro.virtualqueue.service.model.Conflict;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetQueuesResponse;
import com.disney.wdpro.virtualqueue.service.model.GetTripLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.Hub;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponseStatus;
import com.disney.wdpro.virtualqueue.service.model.LinkedGuest;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueGuestIdMode;
import com.disney.wdpro.virtualqueue.service.model.QueueStatus;
import com.disney.wdpro.virtualqueue.service.model.TripLinkedGuestsResponseMapper;
import com.disney.wdpro.virtualqueue.themer.VQStringType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import com.disney.wdpro.virtualqueue.ui.common.FacilityUtils;
import com.disney.wdpro.virtualqueue.ui.common.SingleLiveEvent;
import com.disney.wdpro.virtualqueue.ui.select_queue.SelectQueueParkButton;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001:\u0004\u009b\u0001\u009c\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003JK\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u001c\u0010\u0016J1\u0010\"\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u000f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0004¢\u0006\u0004\b$\u0010\u0003J\r\u0010%\u001a\u00020\u0004¢\u0006\u0004\b%\u0010\u0003J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0003J\u0017\u0010)\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\u001b\u0010,\u001a\u00020\u00042\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b,\u0010-J#\u0010/\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0004¢\u0006\u0004\b5\u0010\u0003J\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0004¢\u0006\u0004\b:\u0010\u0003J\r\u0010;\u001a\u00020\u0004¢\u0006\u0004\b;\u0010\u0003J\r\u0010<\u001a\u00020\u000f¢\u0006\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010M\u001a\u00020L8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010T\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020p0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020t0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020w0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010vR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u000b0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010vR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000b0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010rR\u001c\u0010{\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010rR\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010|R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010}R\u001c\u0010~\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010}R\u001c\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u007f\u0010}R\u001e\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010}R\u001e\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010}R\u001e\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010}R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010}R\u001e\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010}R\u0019\u0010\u0084\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0019\u0010\u0088\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0087\u0001R\u0019\u0010\u0089\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u0087\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0085\u0001R\u0016\u0010\u008b\u0001\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010=R\u001b\u0010\u008f\u0001\u001a\t\u0012\u0004\u0012\u00020p0\u008c\u00018F¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\u001a\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020t0s8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0094\u0001\u001a\t\u0012\u0004\u0012\u00020w0\u008c\u00018F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u008e\u0001R\u001a\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0s8F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0091\u0001R\u001b\u0010\u0098\u0001\u001a\t\u0012\u0004\u0012\u00020\u000b0\u008c\u00018F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u008e\u0001R\u001d\u0010\u009a\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u008c\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u008e\u0001¨\u0006\u009d\u0001"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", "", "updateSelectedGuests", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "newQueue", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "newAllGuests", "", "newPlanningPartyIds", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "newConflicts", "", "forceRefresh", "setupParty", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "updateQueue", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;)V", "setupNewParty", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", VirtualQueueConstants.QUEUE_PARAM, "allGuests", "conflicts", "setupAnonParty", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;Ljava/util/List;)V", "mergeParty", VirtualQueueConstants.QUEUE_ID_PARAM, "isDeepLinkedFlow", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "requestType", "includeTripParty", "getLinkedGuests", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;Z)V", "showClosedQueueMessage", "getLoggedUserFullName", "virtualQueueAppType", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "setupQueueParkName", "(Lcom/disney/wdpro/facility/model/Facility;)V", "updatedSelectedIds", "modifyParty", "(Ljava/util/List;)V", "guestIds", "onJoinQueue", "(Ljava/lang/String;Ljava/util/List;)V", "", AnonymousPartySizeAdapter.PARTY_SIZE, "onJoinAnonymousQueue", "(Ljava/lang/String;I)V", "clear", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "parkItem", "selectParkItem", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;)V", "loadQueues", "getQueuePosition", "shouldReloadLinkedTickets", "()Z", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "virtualQueueManager", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "getVirtualQueueManager", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "setVirtualQueueManager", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;)V", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "facilityUtils", "Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "getFacilityUtils", "()Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;", "setFacilityUtils", "(Lcom/disney/wdpro/virtualqueue/ui/common/FacilityUtils;)V", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "getVqThemer", "()Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "setVqThemer", "(Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "virtualQueueAnalytics", "Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "getVirtualQueueAnalytics", "()Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;", "setVirtualQueueAnalytics", "(Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueAnalytics;)V", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "performanceTracking", "Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "getPerformanceTracking", "()Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;", "setPerformanceTracking", "(Lcom/disney/wdpro/virtualqueue/core/manager/PerformanceTracking;)V", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "getParkAppConfiguration", "()Lcom/disney/wdpro/commons/n;", "setParkAppConfiguration", "(Lcom/disney/wdpro/commons/n;)V", "Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "loggedInUser", "Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "getLoggedInUser", "()Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;", "setLoggedInUser", "(Lcom/disney/wdpro/virtualqueue/core/interfaces/LoggedInUser;)V", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "_getPositionEvent", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/virtualqueue/ui/common/SingleLiveEvent;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "_state", "Lcom/disney/wdpro/virtualqueue/ui/common/SingleLiveEvent;", "Lcom/disney/wdpro/virtualqueue/service/model/QueueGuestIdMode;", "_queueType", "_parkConfigLiveData", "_loggedUserLiveData", "_parkNameLiveData", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "Ljava/util/List;", "selectedGuests", "unselectedGuests", "conflictedGuests", "ineligiblePartyGuests", "planningPartyIds", "conflictedIds", "correlationId", "Ljava/lang/String;", "queuesLoading", "Z", "conflictOccurred", "shouldRefreshUI", "currentQueueId", "isOnboardedParty", "Landroidx/lifecycle/m0;", "getGetPositionEvent", "()Landroidx/lifecycle/m0;", "getPositionEvent", "getState", "()Lcom/disney/wdpro/virtualqueue/ui/common/SingleLiveEvent;", "state", "getQueueType", "queueType", "getParkConfigLiveData", "parkConfigLiveData", "getLoggedUserLiveData", "loggedUserLiveData", "getParkNameLiveData", "parkNameLiveData", "ErrorType", "UiState", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyViewModel.kt\ncom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,507:1\n774#2:508\n865#2,2:509\n774#2:511\n865#2,2:512\n1374#2:514\n1460#2,5:515\n774#2:520\n865#2,2:521\n774#2:523\n865#2,2:524\n774#2:526\n865#2,2:527\n774#2:529\n865#2,2:530\n1563#2:532\n1634#2,3:533\n1563#2:536\n1634#2,3:537\n1563#2:540\n1634#2,3:541\n774#2:544\n865#2,2:545\n1563#2:547\n1634#2,3:548\n1374#2:551\n1460#2,5:552\n1869#2,2:557\n1869#2,2:559\n774#2:561\n865#2,2:562\n1374#2:564\n1460#2,5:565\n774#2:570\n865#2,2:571\n774#2:573\n865#2,2:574\n774#2:576\n865#2,2:577\n774#2:579\n865#2,2:580\n*S KotlinDebug\n*F\n+ 1 PartyViewModel.kt\ncom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel\n*L\n264#1:508\n264#1:509,2\n267#1:511\n267#1:512,2\n369#1:514\n369#1:515,5\n373#1:520\n373#1:521,2\n376#1:523\n376#1:524,2\n379#1:526\n379#1:527,2\n382#1:529\n382#1:530,2\n403#1:532\n403#1:533,3\n404#1:536\n404#1:537,3\n406#1:540\n406#1:541,3\n407#1:544\n407#1:545,2\n407#1:547\n407#1:548,3\n408#1:551\n408#1:552,5\n417#1:557,2\n426#1:559,2\n433#1:561\n433#1:562,2\n442#1:564\n442#1:565,5\n446#1:570\n446#1:571,2\n449#1:573\n449#1:574,2\n452#1:576\n452#1:577,2\n455#1:579\n455#1:580,2\n*E\n"})
public final class PartyViewModel extends r1 {
    public static final int $stable = 8;
    private boolean conflictOccurred;

    @Inject
    public FacilityUtils facilityUtils;

    @Inject
    public LoggedInUser loggedInUser;

    @Inject
    public n parkAppConfiguration;

    @Inject
    public PerformanceTracking performanceTracking;
    private boolean queuesLoading;
    private boolean shouldRefreshUI;

    @Inject
    public VirtualQueueAnalytics virtualQueueAnalytics;

    @Inject
    public VirtualQueueManager virtualQueueManager;

    @Inject
    public VirtualQueueThemer vqThemer;

    @NotNull
    private final r0<GetPositionsEvent> _getPositionEvent = new r0<>();

    @NotNull
    private final SingleLiveEvent<UiState> _state = new SingleLiveEvent<>();

    @NotNull
    private final SingleLiveEvent<QueueGuestIdMode> _queueType = new SingleLiveEvent<>();

    @NotNull
    private final SingleLiveEvent<String> _parkConfigLiveData = new SingleLiveEvent<>();

    @NotNull
    private final r0<String> _loggedUserLiveData = new r0<>();

    @NotNull
    private final r0<String> _parkNameLiveData = new r0<>();

    @NotNull
    private Queue queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);

    @NotNull
    private List<LinkedGuest> allGuests = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> selectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> unselectedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> conflictedGuests = CollectionsKt.emptyList();

    @NotNull
    private List<LinkedGuest> ineligiblePartyGuests = CollectionsKt.emptyList();

    @NotNull
    private List<String> planningPartyIds = CollectionsKt.emptyList();

    @NotNull
    private List<Conflict> conflicts = CollectionsKt.emptyList();

    @NotNull
    private List<String> conflictedIds = CollectionsKt.emptyList();

    @NotNull
    private String correlationId = "";

    @NotNull
    private String currentQueueId = "";

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;", "", "<init>", "(Ljava/lang/String;I)V", "QUEUE_CLOSED", "TRY_AGAIN", "MAX_PARTY", "GENERIC", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ErrorType {
        QUEUE_CLOSED,
        TRY_AGAIN,
        MAX_PARTY,
        GENERIC;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "", "<init>", "()V", "QueueOpen", "JoinQueue", "JoinError", "SelectParkItem", "LoadingQueue", "EmptyParks", "NoActiveNetwork", "LoadQueuesSucceed", "Error", "TripQueueOpen", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$EmptyParks;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$Error;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$JoinError;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$JoinQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$LoadQueuesSucceed;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$LoadingQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$NoActiveNetwork;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$QueueOpen;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$SelectParkItem;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$TripQueueOpen;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$EmptyParks;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "<init>", "()V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class EmptyParks extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final EmptyParks INSTANCE = new EmptyParks();

            private EmptyParks() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$Error;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", CarLocatorNewRelicUtils.ERROR_TYPE, "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;", "<init>", "(Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;)V", "getErrorType", "()Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$ErrorType;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Error extends UiState {
            public static final int $stable = 0;

            @NotNull
            private final ErrorType errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull ErrorType errorType) {
                super(null);
                Intrinsics.checkNotNullParameter(errorType, CarLocatorNewRelicUtils.ERROR_TYPE);
                this.errorType = errorType;
            }

            public static /* synthetic */ Error copy$default(Error error, ErrorType errorType, int i, Object obj) {
                if ((i & 1) != 0) {
                    errorType = error.errorType;
                }
                return error.copy(errorType);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Error copy(@NotNull ErrorType errorType) {
                Intrinsics.checkNotNullParameter(errorType, CarLocatorNewRelicUtils.ERROR_TYPE);
                return new Error(errorType);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && this.errorType == ((Error) other).errorType;
            }

            @NotNull
            public final ErrorType getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                return this.errorType.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(errorType=" + this.errorType + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$JoinError;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "errorResponse", "Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;)V", "getErrorResponse", "()Lcom/disney/wdpro/virtualqueue/service/model/JoinQueueErrorResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class JoinError extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final JoinQueueErrorResponse errorResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JoinError(@NotNull JoinQueueErrorResponse joinQueueErrorResponse) {
                super(null);
                Intrinsics.checkNotNullParameter(joinQueueErrorResponse, "errorResponse");
                this.errorResponse = joinQueueErrorResponse;
            }

            public static /* synthetic */ JoinError copy$default(JoinError joinError, JoinQueueErrorResponse joinQueueErrorResponse, int i, Object obj) {
                if ((i & 1) != 0) {
                    joinQueueErrorResponse = joinError.errorResponse;
                }
                return joinError.copy(joinQueueErrorResponse);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final JoinQueueErrorResponse getErrorResponse() {
                return this.errorResponse;
            }

            @NotNull
            public final JoinError copy(@NotNull JoinQueueErrorResponse errorResponse) {
                Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
                return new JoinError(errorResponse);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof JoinError) && Intrinsics.areEqual(this.errorResponse, ((JoinError) other).errorResponse);
            }

            @NotNull
            public final JoinQueueErrorResponse getErrorResponse() {
                return this.errorResponse;
            }

            public int hashCode() {
                return this.errorResponse.hashCode();
            }

            @NotNull
            public String toString() {
                return "JoinError(errorResponse=" + this.errorResponse + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$JoinQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "response", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;)V", "getResponse", "()Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class JoinQueue extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final GetPositionsResponse response;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public JoinQueue(@NotNull GetPositionsResponse getPositionsResponse) {
                super(null);
                Intrinsics.checkNotNullParameter(getPositionsResponse, "response");
                this.response = getPositionsResponse;
            }

            public static /* synthetic */ JoinQueue copy$default(JoinQueue joinQueue, GetPositionsResponse getPositionsResponse, int i, Object obj) {
                if ((i & 1) != 0) {
                    getPositionsResponse = joinQueue.response;
                }
                return joinQueue.copy(getPositionsResponse);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final GetPositionsResponse getResponse() {
                return this.response;
            }

            @NotNull
            public final JoinQueue copy(@NotNull GetPositionsResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                return new JoinQueue(response);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof JoinQueue) && Intrinsics.areEqual(this.response, ((JoinQueue) other).response);
            }

            @NotNull
            public final GetPositionsResponse getResponse() {
                return this.response;
            }

            public int hashCode() {
                return this.response.hashCode();
            }

            @NotNull
            public String toString() {
                return "JoinQueue(response=" + this.response + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J=\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$LoadQueuesSucceed;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "queuesLoaded", "", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "hubsLoaded", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "event", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;", "showCastAssistanceCode", "", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;Z)V", "getQueuesLoaded", "()Ljava/util/List;", "setQueuesLoaded", "(Ljava/util/List;)V", "getHubsLoaded", "setHubsLoaded", "getEvent", "()Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;", "getShowCastAssistanceCode", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class LoadQueuesSucceed extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final GetQueuesEvent event;

            @NotNull
            private List<Hub> hubsLoaded;

            @NotNull
            private List<Queue> queuesLoaded;
            private final boolean showCastAssistanceCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LoadQueuesSucceed(@NotNull List<Queue> list, @NotNull List<Hub> list2, @NotNull GetQueuesEvent getQueuesEvent, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(list, "queuesLoaded");
                Intrinsics.checkNotNullParameter(list2, "hubsLoaded");
                Intrinsics.checkNotNullParameter(getQueuesEvent, "event");
                this.queuesLoaded = list;
                this.hubsLoaded = list2;
                this.event = getQueuesEvent;
                this.showCastAssistanceCode = z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LoadQueuesSucceed copy$default(LoadQueuesSucceed loadQueuesSucceed, List list, List list2, GetQueuesEvent getQueuesEvent, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = loadQueuesSucceed.queuesLoaded;
                }
                if ((i & 2) != 0) {
                    list2 = loadQueuesSucceed.hubsLoaded;
                }
                if ((i & 4) != 0) {
                    getQueuesEvent = loadQueuesSucceed.event;
                }
                if ((i & 8) != 0) {
                    z = loadQueuesSucceed.showCastAssistanceCode;
                }
                return loadQueuesSucceed.copy(list, list2, getQueuesEvent, z);
            }

            @NotNull
            public final List<Queue> component1() {
                return this.queuesLoaded;
            }

            @NotNull
            public final List<Hub> component2() {
                return this.hubsLoaded;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final GetQueuesEvent getEvent() {
                return this.event;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final boolean getShowCastAssistanceCode() {
                return this.showCastAssistanceCode;
            }

            @NotNull
            public final LoadQueuesSucceed copy(@NotNull List<Queue> queuesLoaded, @NotNull List<Hub> hubsLoaded, @NotNull GetQueuesEvent event, boolean showCastAssistanceCode) {
                Intrinsics.checkNotNullParameter(queuesLoaded, "queuesLoaded");
                Intrinsics.checkNotNullParameter(hubsLoaded, "hubsLoaded");
                Intrinsics.checkNotNullParameter(event, "event");
                return new LoadQueuesSucceed(queuesLoaded, hubsLoaded, event, showCastAssistanceCode);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LoadQueuesSucceed)) {
                    return false;
                }
                LoadQueuesSucceed loadQueuesSucceed = (LoadQueuesSucceed) other;
                return Intrinsics.areEqual(this.queuesLoaded, loadQueuesSucceed.queuesLoaded) && Intrinsics.areEqual(this.hubsLoaded, loadQueuesSucceed.hubsLoaded) && Intrinsics.areEqual(this.event, loadQueuesSucceed.event) && this.showCastAssistanceCode == loadQueuesSucceed.showCastAssistanceCode;
            }

            @NotNull
            public final GetQueuesEvent getEvent() {
                return this.event;
            }

            @NotNull
            public final List<Hub> getHubsLoaded() {
                return this.hubsLoaded;
            }

            @NotNull
            public final List<Queue> getQueuesLoaded() {
                return this.queuesLoaded;
            }

            public final boolean getShowCastAssistanceCode() {
                return this.showCastAssistanceCode;
            }

            public int hashCode() {
                return (((((this.queuesLoaded.hashCode() * 31) + this.hubsLoaded.hashCode()) * 31) + this.event.hashCode()) * 31) + Boolean.hashCode(this.showCastAssistanceCode);
            }

            public final void setHubsLoaded(@NotNull List<Hub> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.hubsLoaded = list;
            }

            public final void setQueuesLoaded(@NotNull List<Queue> list) {
                Intrinsics.checkNotNullParameter(list, "<set-?>");
                this.queuesLoaded = list;
            }

            @NotNull
            public String toString() {
                return "LoadQueuesSucceed(queuesLoaded=" + this.queuesLoaded + ", hubsLoaded=" + this.hubsLoaded + ", event=" + this.event + ", showCastAssistanceCode=" + this.showCastAssistanceCode + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$LoadingQueue;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "<init>", "()V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoadingQueue extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final LoadingQueue INSTANCE = new LoadingQueue();

            private LoadingQueue() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$NoActiveNetwork;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "<init>", "()V", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class NoActiveNetwork extends UiState {
            public static final int $stable = 0;

            @NotNull
            public static final NoActiveNetwork INSTANCE = new NoActiveNetwork();

            private NoActiveNetwork() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u000fHÆ\u0003J\u000f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005HÆ\u0003J\u0091\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020\f2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001cR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017¨\u00062"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$QueueOpen;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "allGuests", "", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "selectedGuests", "unselectedGuests", "conflictedGuests", "ineligiblePartyGuests", "isOnboardedParty", "", "shouldRefreshUI", "correlationId", "", "conflicts", "Lcom/disney/wdpro/virtualqueue/service/model/Conflict;", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLjava/lang/String;Ljava/util/List;)V", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "getAllGuests", "()Ljava/util/List;", "getSelectedGuests", "getUnselectedGuests", "getConflictedGuests", "getIneligiblePartyGuests", "()Z", "getShouldRefreshUI", "getCorrelationId", "()Ljava/lang/String;", "getConflicts", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class QueueOpen extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final List<LinkedGuest> allGuests;

            @NotNull
            private final List<LinkedGuest> conflictedGuests;

            @NotNull
            private final List<Conflict> conflicts;

            @NotNull
            private final String correlationId;

            @NotNull
            private final List<LinkedGuest> ineligiblePartyGuests;
            private final boolean isOnboardedParty;

            @NotNull
            private final Queue queue;

            @NotNull
            private final List<LinkedGuest> selectedGuests;
            private final boolean shouldRefreshUI;

            @NotNull
            private final List<LinkedGuest> unselectedGuests;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public QueueOpen(@NotNull Queue queue, @NotNull List<LinkedGuest> list, @NotNull List<LinkedGuest> list2, @NotNull List<LinkedGuest> list3, @NotNull List<LinkedGuest> list4, @NotNull List<LinkedGuest> list5, boolean z, boolean z2, @NotNull String str, @NotNull List<Conflict> list6) {
                super(null);
                Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
                Intrinsics.checkNotNullParameter(list, "allGuests");
                Intrinsics.checkNotNullParameter(list2, "selectedGuests");
                Intrinsics.checkNotNullParameter(list3, "unselectedGuests");
                Intrinsics.checkNotNullParameter(list4, "conflictedGuests");
                Intrinsics.checkNotNullParameter(list5, "ineligiblePartyGuests");
                Intrinsics.checkNotNullParameter(str, "correlationId");
                Intrinsics.checkNotNullParameter(list6, "conflicts");
                this.queue = queue;
                this.allGuests = list;
                this.selectedGuests = list2;
                this.unselectedGuests = list3;
                this.conflictedGuests = list4;
                this.ineligiblePartyGuests = list5;
                this.isOnboardedParty = z;
                this.shouldRefreshUI = z2;
                this.correlationId = str;
                this.conflicts = list6;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ QueueOpen copy$default(QueueOpen queueOpen, Queue queue, List list, List list2, List list3, List list4, List list5, boolean z, boolean z2, String str, List list6, int i, Object obj) {
                if ((i & 1) != 0) {
                    queue = queueOpen.queue;
                }
                if ((i & 2) != 0) {
                    list = queueOpen.allGuests;
                }
                if ((i & 4) != 0) {
                    list2 = queueOpen.selectedGuests;
                }
                if ((i & 8) != 0) {
                    list3 = queueOpen.unselectedGuests;
                }
                if ((i & 16) != 0) {
                    list4 = queueOpen.conflictedGuests;
                }
                if ((i & 32) != 0) {
                    list5 = queueOpen.ineligiblePartyGuests;
                }
                if ((i & 64) != 0) {
                    z = queueOpen.isOnboardedParty;
                }
                if ((i & AESDecryptionHandler.AUTHENTICATION_TAG_LENGTH) != 0) {
                    z2 = queueOpen.shouldRefreshUI;
                }
                if ((i & 256) != 0) {
                    str = queueOpen.correlationId;
                }
                if ((i & 512) != 0) {
                    list6 = queueOpen.conflicts;
                }
                String str2 = str;
                List list7 = list6;
                boolean z3 = z;
                boolean z4 = z2;
                List list8 = list4;
                List list9 = list5;
                return queueOpen.copy(queue, list, list2, list3, list8, list9, z3, z4, str2, list7);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Queue getQueue() {
                return this.queue;
            }

            @NotNull
            public final List<Conflict> component10() {
                return this.conflicts;
            }

            @NotNull
            public final List<LinkedGuest> component2() {
                return this.allGuests;
            }

            @NotNull
            public final List<LinkedGuest> component3() {
                return this.selectedGuests;
            }

            @NotNull
            public final List<LinkedGuest> component4() {
                return this.unselectedGuests;
            }

            @NotNull
            public final List<LinkedGuest> component5() {
                return this.conflictedGuests;
            }

            @NotNull
            public final List<LinkedGuest> component6() {
                return this.ineligiblePartyGuests;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getIsOnboardedParty() {
                return this.isOnboardedParty;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final boolean getShouldRefreshUI() {
                return this.shouldRefreshUI;
            }

            @NotNull
            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getCorrelationId() {
                return this.correlationId;
            }

            @NotNull
            public final QueueOpen copy(@NotNull Queue queue, @NotNull List<LinkedGuest> allGuests, @NotNull List<LinkedGuest> selectedGuests, @NotNull List<LinkedGuest> unselectedGuests, @NotNull List<LinkedGuest> conflictedGuests, @NotNull List<LinkedGuest> ineligiblePartyGuests, boolean isOnboardedParty, boolean shouldRefreshUI, @NotNull String correlationId, @NotNull List<Conflict> conflicts) {
                Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
                Intrinsics.checkNotNullParameter(allGuests, "allGuests");
                Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
                Intrinsics.checkNotNullParameter(unselectedGuests, "unselectedGuests");
                Intrinsics.checkNotNullParameter(conflictedGuests, "conflictedGuests");
                Intrinsics.checkNotNullParameter(ineligiblePartyGuests, "ineligiblePartyGuests");
                Intrinsics.checkNotNullParameter(correlationId, "correlationId");
                Intrinsics.checkNotNullParameter(conflicts, "conflicts");
                return new QueueOpen(queue, allGuests, selectedGuests, unselectedGuests, conflictedGuests, ineligiblePartyGuests, isOnboardedParty, shouldRefreshUI, correlationId, conflicts);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof QueueOpen)) {
                    return false;
                }
                QueueOpen queueOpen = (QueueOpen) other;
                return Intrinsics.areEqual(this.queue, queueOpen.queue) && Intrinsics.areEqual(this.allGuests, queueOpen.allGuests) && Intrinsics.areEqual(this.selectedGuests, queueOpen.selectedGuests) && Intrinsics.areEqual(this.unselectedGuests, queueOpen.unselectedGuests) && Intrinsics.areEqual(this.conflictedGuests, queueOpen.conflictedGuests) && Intrinsics.areEqual(this.ineligiblePartyGuests, queueOpen.ineligiblePartyGuests) && this.isOnboardedParty == queueOpen.isOnboardedParty && this.shouldRefreshUI == queueOpen.shouldRefreshUI && Intrinsics.areEqual(this.correlationId, queueOpen.correlationId) && Intrinsics.areEqual(this.conflicts, queueOpen.conflicts);
            }

            @NotNull
            public final List<LinkedGuest> getAllGuests() {
                return this.allGuests;
            }

            @NotNull
            public final List<LinkedGuest> getConflictedGuests() {
                return this.conflictedGuests;
            }

            @NotNull
            public final List<Conflict> getConflicts() {
                return this.conflicts;
            }

            @NotNull
            public final String getCorrelationId() {
                return this.correlationId;
            }

            @NotNull
            public final List<LinkedGuest> getIneligiblePartyGuests() {
                return this.ineligiblePartyGuests;
            }

            @NotNull
            public final Queue getQueue() {
                return this.queue;
            }

            @NotNull
            public final List<LinkedGuest> getSelectedGuests() {
                return this.selectedGuests;
            }

            public final boolean getShouldRefreshUI() {
                return this.shouldRefreshUI;
            }

            @NotNull
            public final List<LinkedGuest> getUnselectedGuests() {
                return this.unselectedGuests;
            }

            public int hashCode() {
                return (((((((((((((((((this.queue.hashCode() * 31) + this.allGuests.hashCode()) * 31) + this.selectedGuests.hashCode()) * 31) + this.unselectedGuests.hashCode()) * 31) + this.conflictedGuests.hashCode()) * 31) + this.ineligiblePartyGuests.hashCode()) * 31) + Boolean.hashCode(this.isOnboardedParty)) * 31) + Boolean.hashCode(this.shouldRefreshUI)) * 31) + this.correlationId.hashCode()) * 31) + this.conflicts.hashCode();
            }

            public final boolean isOnboardedParty() {
                return this.isOnboardedParty;
            }

            @NotNull
            public String toString() {
                return "QueueOpen(queue=" + this.queue + ", allGuests=" + this.allGuests + ", selectedGuests=" + this.selectedGuests + ", unselectedGuests=" + this.unselectedGuests + ", conflictedGuests=" + this.conflictedGuests + ", ineligiblePartyGuests=" + this.ineligiblePartyGuests + ", isOnboardedParty=" + this.isOnboardedParty + ", shouldRefreshUI=" + this.shouldRefreshUI + ", correlationId=" + this.correlationId + ", conflicts=" + this.conflicts + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$SelectParkItem;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", "parkItem", "Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "<init>", "(Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;)V", "getParkItem", "()Lcom/disney/wdpro/virtualqueue/ui/select_queue/SelectQueueParkButton;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SelectParkItem extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final SelectQueueParkButton parkItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SelectParkItem(@NotNull SelectQueueParkButton selectQueueParkButton) {
                super(null);
                Intrinsics.checkNotNullParameter(selectQueueParkButton, "parkItem");
                this.parkItem = selectQueueParkButton;
            }

            public static /* synthetic */ SelectParkItem copy$default(SelectParkItem selectParkItem, SelectQueueParkButton selectQueueParkButton, int i, Object obj) {
                if ((i & 1) != 0) {
                    selectQueueParkButton = selectParkItem.parkItem;
                }
                return selectParkItem.copy(selectQueueParkButton);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SelectQueueParkButton getParkItem() {
                return this.parkItem;
            }

            @NotNull
            public final SelectParkItem copy(@NotNull SelectQueueParkButton parkItem) {
                Intrinsics.checkNotNullParameter(parkItem, "parkItem");
                return new SelectParkItem(parkItem);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SelectParkItem) && Intrinsics.areEqual(this.parkItem, ((SelectParkItem) other).parkItem);
            }

            @NotNull
            public final SelectQueueParkButton getParkItem() {
                return this.parkItem;
            }

            public int hashCode() {
                return this.parkItem.hashCode();
            }

            @NotNull
            public String toString() {
                return "SelectParkItem(parkItem=" + this.parkItem + ")";
            }
        }

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState$TripQueueOpen;", "Lcom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$UiState;", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "tripResponse", "Lcom/disney/wdpro/virtualqueue/service/model/GetTripLinkedGuestsResponse;", "correlationId", "", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/Queue;Lcom/disney/wdpro/virtualqueue/service/model/GetTripLinkedGuestsResponse;Ljava/lang/String;)V", "getQueue", "()Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "getTripResponse", "()Lcom/disney/wdpro/virtualqueue/service/model/GetTripLinkedGuestsResponse;", "getCorrelationId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class TripQueueOpen extends UiState {
            public static final int $stable = 8;

            @NotNull
            private final String correlationId;

            @NotNull
            private final Queue queue;

            @NotNull
            private final GetTripLinkedGuestsResponse tripResponse;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public TripQueueOpen(@NotNull Queue queue, @NotNull GetTripLinkedGuestsResponse getTripLinkedGuestsResponse, @NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
                Intrinsics.checkNotNullParameter(getTripLinkedGuestsResponse, "tripResponse");
                Intrinsics.checkNotNullParameter(str, "correlationId");
                this.queue = queue;
                this.tripResponse = getTripLinkedGuestsResponse;
                this.correlationId = str;
            }

            public static /* synthetic */ TripQueueOpen copy$default(TripQueueOpen tripQueueOpen, Queue queue, GetTripLinkedGuestsResponse getTripLinkedGuestsResponse, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    queue = tripQueueOpen.queue;
                }
                if ((i & 2) != 0) {
                    getTripLinkedGuestsResponse = tripQueueOpen.tripResponse;
                }
                if ((i & 4) != 0) {
                    str = tripQueueOpen.correlationId;
                }
                return tripQueueOpen.copy(queue, getTripLinkedGuestsResponse, str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Queue getQueue() {
                return this.queue;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final GetTripLinkedGuestsResponse getTripResponse() {
                return this.tripResponse;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCorrelationId() {
                return this.correlationId;
            }

            @NotNull
            public final TripQueueOpen copy(@NotNull Queue queue, @NotNull GetTripLinkedGuestsResponse tripResponse, @NotNull String correlationId) {
                Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
                Intrinsics.checkNotNullParameter(tripResponse, "tripResponse");
                Intrinsics.checkNotNullParameter(correlationId, "correlationId");
                return new TripQueueOpen(queue, tripResponse, correlationId);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TripQueueOpen)) {
                    return false;
                }
                TripQueueOpen tripQueueOpen = (TripQueueOpen) other;
                return Intrinsics.areEqual(this.queue, tripQueueOpen.queue) && Intrinsics.areEqual(this.tripResponse, tripQueueOpen.tripResponse) && Intrinsics.areEqual(this.correlationId, tripQueueOpen.correlationId);
            }

            @NotNull
            public final String getCorrelationId() {
                return this.correlationId;
            }

            @NotNull
            public final Queue getQueue() {
                return this.queue;
            }

            @NotNull
            public final GetTripLinkedGuestsResponse getTripResponse() {
                return this.tripResponse;
            }

            public int hashCode() {
                return (((this.queue.hashCode() * 31) + this.tripResponse.hashCode()) * 31) + this.correlationId.hashCode();
            }

            @NotNull
            public String toString() {
                return "TripQueueOpen(queue=" + this.queue + ", tripResponse=" + this.tripResponse + ", correlationId=" + this.correlationId + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueueGuestIdMode.values().length];
            try {
                iArr[QueueGuestIdMode.ANONYMOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueueGuestIdMode.IDENTIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getLinkedGuests$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getLinkedGuests$1", f = "PartyViewModel.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPartyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PartyViewModel.kt\ncom/disney/wdpro/virtualqueue/core/viewmodels/PartyViewModel$getLinkedGuests$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,507:1\n1#2:508\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $includeTripParty;
        final /* synthetic */ boolean $isDeepLinkedFlow;
        final /* synthetic */ String $queueId;
        final /* synthetic */ GetLinkedGuestsRequestType $requestType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$isDeepLinkedFlow = z;
            this.$requestType = getLinkedGuestsRequestType;
            this.$includeTripParty = z2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new AnonymousClass1(this.$queueId, this.$isDeepLinkedFlow, this.$requestType, this.$includeTripParty, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object linkedGuests;
            Object next;
            Object error;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = PartyViewModel.this.getVirtualQueueManager();
                String str = this.$queueId;
                boolean z = this.$isDeepLinkedFlow;
                GetLinkedGuestsRequestType getLinkedGuestsRequestType = this.$requestType;
                boolean z2 = this.$includeTripParty;
                this.label = 1;
                linkedGuests = virtualQueueManager.getLinkedGuests(str, z, getLinkedGuestsRequestType, z2, this);
                if (linkedGuests == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                linkedGuests = obj;
            }
            GetLinkedGuestsEvent getLinkedGuestsEvent = (GetLinkedGuestsEvent) linkedGuests;
            GetLinkedGuestsResponse getLinkedGuestsResponse = (GetLinkedGuestsResponse) getLinkedGuestsEvent.getPayload();
            Map<String, List<String>> headers = getLinkedGuestsEvent.getHeaders();
            if (!getLinkedGuestsEvent.isSuccess() || getLinkedGuestsResponse == null || getLinkedGuestsResponse.getResponseStatus() != GetLinkedGuestsResponseStatus.OK) {
                PartyViewModel.this._state.setValue(new UiState.Error(ErrorType.GENERIC));
                return Unit.INSTANCE;
            }
            List<Queue> queues = getLinkedGuestsResponse.getQueues();
            PartyViewModel partyViewModel = PartyViewModel.this;
            Iterator<T> it = queues.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((Queue) next).getQueueId(), partyViewModel.currentQueueId));
            Queue queue = (Queue) next;
            if (queue == null) {
                PartyViewModel.this._state.setValue(new UiState.Error(ErrorType.GENERIC));
                return Unit.INSTANCE;
            }
            PartyViewModel.this.queue = queue;
            VQResponseEvent vQResponseEvent = new VQResponseEvent();
            vQResponseEvent.setHeaders(headers);
            PartyViewModel.this.correlationId = vQResponseEvent.getHeaderValue(VQResponseHeaderAttribute.CORRELATION_ID);
            if (this.$includeTripParty) {
                PartyViewModel.this._state.setValue(new UiState.TripQueueOpen(queue, TripLinkedGuestsResponseMapper.INSTANCE.map(getLinkedGuestsResponse, PartyViewModel.this.currentQueueId), PartyViewModel.this.correlationId));
            } else {
                if (getLinkedGuestsResponse.getGuests().isEmpty()) {
                    PartyViewModel partyViewModel2 = PartyViewModel.this;
                    partyViewModel2.updateQueue(partyViewModel2.queue);
                    PartyViewModel.this.shouldRefreshUI = false;
                } else {
                    PartyViewModel partyViewModel3 = PartyViewModel.this;
                    PartyViewModel.setupParty$default(partyViewModel3, partyViewModel3.queue, getLinkedGuestsResponse.getGuests(), getLinkedGuestsResponse.getPlanningPartyGuestIds(), getLinkedGuestsResponse.getConflicts(), false, 16, null);
                    PartyViewModel.this.shouldRefreshUI = true;
                }
                SingleLiveEvent singleLiveEvent = PartyViewModel.this._state;
                try {
                    PartyViewModel.this.updateSelectedGuests();
                    error = new UiState.QueueOpen(PartyViewModel.this.queue, PartyViewModel.this.allGuests, PartyViewModel.this.selectedGuests, PartyViewModel.this.unselectedGuests, PartyViewModel.this.conflictedGuests, PartyViewModel.this.ineligiblePartyGuests, PartyViewModel.this.isOnboardedParty(), PartyViewModel.this.shouldRefreshUI, PartyViewModel.this.correlationId, PartyViewModel.this.conflicts);
                } catch (Exception unused) {
                    error = new UiState.Error(ErrorType.GENERIC);
                }
                singleLiveEvent.setValue(error);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getLoggedUserFullName$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getLoggedUserFullName$1", f = "PartyViewModel.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00681 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C00681(Continuation<? super C00681> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new C00681(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            r0 r0Var;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r0 r0Var2 = PartyViewModel.this._loggedUserLiveData;
                LoggedInUser loggedInUser = PartyViewModel.this.getLoggedInUser();
                this.L$0 = r0Var2;
                this.label = 1;
                Object loggedInUserName = loggedInUser.getLoggedInUserName(this);
                if (loggedInUserName == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = loggedInUserName;
                r0Var = r0Var2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0Var = (r0) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            r0Var.setValue(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getQueuePosition$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$getQueuePosition$1", f = "PartyViewModel.kt", i = {}, l = {498}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00691 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00691(Continuation<? super C00691> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new C00691(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String activeNetworkConnection = PartyViewModel.this.getVqThemer().getActiveNetworkConnection();
                if (activeNetworkConnection == null || activeNetworkConnection.length() == 0) {
                    PartyViewModel.this._state.setValue(UiState.NoActiveNetwork.INSTANCE);
                } else {
                    VirtualQueueManager virtualQueueManager = PartyViewModel.this.getVirtualQueueManager();
                    this.label = 1;
                    obj = virtualQueueManager.getPositions(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PartyViewModel.this._getPositionEvent.setValue((GetPositionsEvent) obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$loadQueues$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$loadQueues$1", f = "PartyViewModel.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00701 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        C00701(Continuation<? super C00701> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new C00701(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = PartyViewModel.this.getVirtualQueueManager();
                this.label = 1;
                obj = virtualQueueManager.getAllQueues(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            GetQueuesEvent getQueuesEvent = (GetQueuesEvent) obj;
            GetQueuesResponse getQueuesResponse = (GetQueuesResponse) getQueuesEvent.getPayload();
            if (getQueuesEvent.isSuccess() && getQueuesResponse != null && getQueuesResponse.getResponseStatus() == QueueStatus.OK) {
                PartyViewModel.this._state.setValue(new UiState.LoadQueuesSucceed(getQueuesResponse.getQueues(), getQueuesResponse.getHubs(), getQueuesEvent, getQueuesResponse.getShowCastAssistanceCode()));
            } else {
                PartyViewModel.this._state.setValue(new UiState.Error(ErrorType.GENERIC));
            }
            PartyViewModel.this.queuesLoading = false;
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$onJoinAnonymousQueue$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$onJoinAnonymousQueue$1", f = "PartyViewModel.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00711 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $partySize;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00711(String str, int i, Continuation<? super C00711> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$partySize = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new C00711(this.$queueId, this.$partySize, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = PartyViewModel.this.getVirtualQueueManager();
                String str = this.$queueId;
                int i2 = this.$partySize;
                this.label = 1;
                obj = virtualQueueManager.joinAnonymousQueue(str, i2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JoinQueueEvent joinQueueEvent = (JoinQueueEvent) obj;
            if (joinQueueEvent.isSuccess()) {
                GetPositionsResponse successResponse = joinQueueEvent.getSuccessResponse();
                if (successResponse != null) {
                    PartyViewModel.this._state.setValue(new UiState.JoinQueue(successResponse));
                }
            } else {
                JoinQueueErrorResponse errorResponse = joinQueueEvent.getErrorResponse();
                if (errorResponse != null) {
                    PartyViewModel.this._state.setValue(new UiState.JoinError(errorResponse));
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$onJoinQueue$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.virtualqueue.core.viewmodels.PartyViewModel$onJoinQueue$1", f = "PartyViewModel.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00721 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $guestIds;
        final /* synthetic */ String $queueId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00721(String str, List<String> list, Continuation<? super C00721> continuation) {
            super(2, continuation);
            this.$queueId = str;
            this.$guestIds = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PartyViewModel.this.new C00721(this.$queueId, this.$guestIds, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueManager virtualQueueManager = PartyViewModel.this.getVirtualQueueManager();
                String str = this.$queueId;
                List<String> list = this.$guestIds;
                this.label = 1;
                obj = virtualQueueManager.joinQueue(str, list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            JoinQueueEvent joinQueueEvent = (JoinQueueEvent) obj;
            if (joinQueueEvent.isSuccess()) {
                GetPositionsResponse successResponse = joinQueueEvent.getSuccessResponse();
                if (successResponse != null) {
                    PartyViewModel.this._state.setValue(new UiState.JoinQueue(successResponse));
                }
            } else {
                JoinQueueErrorResponse errorResponse = joinQueueEvent.getErrorResponse();
                if (errorResponse != null) {
                    PartyViewModel.this._state.setValue(new UiState.JoinError(errorResponse));
                    if (errorResponse.getResponseStatus() == JoinQueueErrorResponseStatus.INVALID_GUEST) {
                        PartyViewModel.this.conflictOccurred = true;
                    }
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PartyViewModel() {
    }

    public static /* synthetic */ void getLinkedGuests$default(PartyViewModel partyViewModel, String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            getLinkedGuestsRequestType = GetLinkedGuestsRequestType.DEFAULT;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        partyViewModel.getLinkedGuests(str, z, getLinkedGuestsRequestType, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isOnboardedParty() {
        return !this.planningPartyIds.isEmpty();
    }

    private final void mergeParty(Queue newQueue, List<LinkedGuest> newAllGuests, List<String> newPlanningPartyIds, List<Conflict> newConflicts) {
        List<LinkedGuest> list = this.selectedGuests;
        ArrayList<String> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((LinkedGuest) it.next()).getGuestId());
        }
        List<LinkedGuest> list2 = this.unselectedGuests;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((LinkedGuest) it2.next()).getGuestId());
        }
        List<LinkedGuest> list3 = newAllGuests;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it3 = list3.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((LinkedGuest) it3.next()).getGuestId());
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : list3) {
            if (((LinkedGuest) obj).getIsPreselected()) {
                arrayList4.add(obj);
            }
        }
        ArrayList<String> arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList4, 10));
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((LinkedGuest) it4.next()).getGuestId());
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator<T> it5 = newConflicts.iterator();
        while (it5.hasNext()) {
            CollectionsKt.addAll(arrayList6, ((Conflict) it5.next()).getGuestIds());
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : arrayList) {
            if (arrayList3.contains(str) && !arrayList6.contains(str) && linkedHashSet.size() < newQueue.getMaxPartySize()) {
                linkedHashSet.add(str);
            }
        }
        for (String str2 : arrayList5) {
            if (!arrayList2.contains(str2) && !arrayList6.contains(str2) && linkedHashSet.size() < newQueue.getMaxPartySize()) {
                linkedHashSet.add(str2);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        for (Object obj2 : arrayList3) {
            String str3 = (String) obj2;
            if (!linkedHashSet.contains(str3) && !arrayList6.contains(str3)) {
                arrayList7.add(obj2);
            }
        }
        this.queue = newQueue;
        this.allGuests = newAllGuests;
        this.planningPartyIds = newPlanningPartyIds;
        this.conflicts = newConflicts;
        ArrayList arrayList8 = new ArrayList();
        Iterator<T> it6 = newConflicts.iterator();
        while (it6.hasNext()) {
            CollectionsKt.addAll(arrayList8, ((Conflict) it6.next()).getGuestIds());
        }
        this.conflictedIds = arrayList8;
        List<LinkedGuest> list4 = this.allGuests;
        ArrayList arrayList9 = new ArrayList();
        for (Object obj3 : list4) {
            if (linkedHashSet.contains(((LinkedGuest) obj3).getGuestId())) {
                arrayList9.add(obj3);
            }
        }
        this.selectedGuests = arrayList9;
        List<LinkedGuest> list5 = this.allGuests;
        ArrayList arrayList10 = new ArrayList();
        for (Object obj4 : list5) {
            if (arrayList7.contains(((LinkedGuest) obj4).getGuestId())) {
                arrayList10.add(obj4);
            }
        }
        this.unselectedGuests = arrayList10;
        List<LinkedGuest> list6 = this.allGuests;
        ArrayList arrayList11 = new ArrayList();
        for (Object obj5 : list6) {
            LinkedGuest linkedGuest = (LinkedGuest) obj5;
            if (this.planningPartyIds.contains(linkedGuest.getGuestId()) && this.conflictedIds.contains(linkedGuest.getGuestId())) {
                arrayList11.add(obj5);
            }
        }
        this.ineligiblePartyGuests = arrayList11;
        List<LinkedGuest> list7 = this.allGuests;
        ArrayList arrayList12 = new ArrayList();
        for (Object obj6 : list7) {
            if (this.conflictedIds.contains(((LinkedGuest) obj6).getGuestId())) {
                arrayList12.add(obj6);
            }
        }
        this.conflictedGuests = arrayList12;
    }

    private final void setupAnonParty(Queue queue, List<LinkedGuest> allGuests, List<Conflict> conflicts) {
        this.queue = queue;
        this.allGuests = allGuests;
        this.planningPartyIds = CollectionsKt.emptyList();
        this.conflicts = conflicts;
        LinkedGuest linkedGuest = (LinkedGuest) CollectionsKt.firstOrNull(allGuests);
        if (linkedGuest == null) {
            linkedGuest = new LinkedGuest(null, false, null, null, null, null, null, false, null, null, null, false, null, 8191, null);
        }
        this.selectedGuests = CollectionsKt.listOf(linkedGuest);
        this.unselectedGuests = CollectionsKt.emptyList();
        this.ineligiblePartyGuests = CollectionsKt.emptyList();
        this.conflictedGuests = CollectionsKt.emptyList();
    }

    private final void setupNewParty(Queue newQueue, List<LinkedGuest> newAllGuests, List<String> newPlanningPartyIds, List<Conflict> newConflicts) {
        this.queue = newQueue;
        this.allGuests = newAllGuests;
        this.planningPartyIds = newPlanningPartyIds;
        this.conflicts = newConflicts;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = newConflicts.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((Conflict) it.next()).getGuestIds());
        }
        this.conflictedIds = arrayList;
        List<LinkedGuest> list = this.allGuests;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            LinkedGuest linkedGuest = (LinkedGuest) obj;
            if (linkedGuest.getIsPreselected() && !this.conflictedIds.contains(linkedGuest.getGuestId())) {
                arrayList2.add(obj);
            }
        }
        this.selectedGuests = arrayList2;
        List<LinkedGuest> list2 = this.allGuests;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list2) {
            LinkedGuest linkedGuest2 = (LinkedGuest) obj2;
            if (!linkedGuest2.getIsPreselected() && !this.conflictedIds.contains(linkedGuest2.getGuestId())) {
                arrayList3.add(obj2);
            }
        }
        this.unselectedGuests = arrayList3;
        List<LinkedGuest> list3 = this.allGuests;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list3) {
            LinkedGuest linkedGuest3 = (LinkedGuest) obj3;
            if (this.planningPartyIds.contains(linkedGuest3.getGuestId()) && this.conflictedIds.contains(linkedGuest3.getGuestId())) {
                arrayList4.add(obj3);
            }
        }
        this.ineligiblePartyGuests = arrayList4;
        List<LinkedGuest> list4 = this.allGuests;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list4) {
            if (this.conflictedIds.contains(((LinkedGuest) obj4).getGuestId())) {
                arrayList5.add(obj4);
            }
        }
        this.conflictedGuests = arrayList5;
    }

    private final void setupParty(Queue newQueue, List<LinkedGuest> newAllGuests, List<String> newPlanningPartyIds, List<Conflict> newConflicts, boolean forceRefresh) {
        if (newQueue.getGuestIdMode() == QueueGuestIdMode.ANONYMOUS) {
            setupAnonParty(newQueue, newAllGuests, newConflicts);
        } else if (!Intrinsics.areEqual(this.queue.getQueueId(), newQueue.getQueueId()) || forceRefresh) {
            setupNewParty(newQueue, newAllGuests, newPlanningPartyIds, newConflicts);
        } else {
            mergeParty(newQueue, newAllGuests, newPlanningPartyIds, newConflicts);
        }
    }

    static /* synthetic */ void setupParty$default(PartyViewModel partyViewModel, Queue queue, List list, List list2, List list3, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        partyViewModel.setupParty(queue, list, list2, list3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateQueue(Queue newQueue) {
        if (Intrinsics.areEqual(this.queue.getQueueId(), newQueue.getQueueId())) {
            this.queue = newQueue;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelectedGuests() {
        if (this.selectedGuests.size() > this.queue.getMaxPartySize()) {
            this.selectedGuests = CollectionsKt.dropLast(this.selectedGuests, this.selectedGuests.size() - this.queue.getMaxPartySize());
        }
    }

    public final void clear() {
        this.queue = new Queue(null, null, 0, 0, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, null, 0, 0, false, null, null, null, null, false, false, 0, null, false, false, null, null, false, false, -1, 63, null);
        this.allGuests = CollectionsKt.emptyList();
        this.selectedGuests = CollectionsKt.emptyList();
        this.unselectedGuests = CollectionsKt.emptyList();
        this.conflictedGuests = CollectionsKt.emptyList();
        this.ineligiblePartyGuests = CollectionsKt.emptyList();
        this.planningPartyIds = CollectionsKt.emptyList();
        this.conflicts = CollectionsKt.emptyList();
        this.conflictedIds = CollectionsKt.emptyList();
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
    public final m0<GetPositionsEvent> getGetPositionEvent() {
        return this._getPositionEvent;
    }

    public final void getLinkedGuests(@NotNull String queueId, boolean isDeepLinkedFlow, @NotNull GetLinkedGuestsRequestType requestType, boolean includeTripParty) {
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.currentQueueId = queueId;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new AnonymousClass1(queueId, isDeepLinkedFlow, requestType, includeTripParty, null), 3, (Object) null);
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

    public final void getLoggedUserFullName() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00681(null), 3, (Object) null);
    }

    @NotNull
    public final m0<String> getLoggedUserLiveData() {
        return this._loggedUserLiveData;
    }

    @NotNull
    public final n getParkAppConfiguration() {
        n nVar = this.parkAppConfiguration;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
        return null;
    }

    @NotNull
    public final SingleLiveEvent<String> getParkConfigLiveData() {
        return this._parkConfigLiveData;
    }

    @NotNull
    public final m0<String> getParkNameLiveData() {
        return this._parkNameLiveData;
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

    public final void getQueuePosition() {
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00691(null), 3, (Object) null);
    }

    @NotNull
    public final m0<QueueGuestIdMode> getQueueType() {
        return this._queueType;
    }

    @NotNull
    public final SingleLiveEvent<UiState> getState() {
        return this._state;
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
    public final VirtualQueueThemer getVqThemer() {
        VirtualQueueThemer virtualQueueThemer = this.vqThemer;
        if (virtualQueueThemer != null) {
            return virtualQueueThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vqThemer");
        return null;
    }

    public final void loadQueues() {
        String activeNetworkConnection = getVqThemer().getActiveNetworkConnection();
        if (activeNetworkConnection == null || activeNetworkConnection.length() == 0) {
            this._state.setValue(UiState.NoActiveNetwork.INSTANCE);
        } else {
            if (getVqThemer().getFilterData().isEmpty()) {
                this._state.setValue(UiState.EmptyParks.INSTANCE);
                return;
            }
            this.queuesLoading = true;
            this._state.postValue(UiState.LoadingQueue.INSTANCE);
            i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00701(null), 3, (Object) null);
        }
    }

    public final void modifyParty(@NotNull List<String> updatedSelectedIds) {
        UiState error;
        Intrinsics.checkNotNullParameter(updatedSelectedIds, "updatedSelectedIds");
        List<LinkedGuest> list = this.allGuests;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (updatedSelectedIds.contains(((LinkedGuest) obj).getGuestId())) {
                arrayList.add(obj);
            }
        }
        this.selectedGuests = arrayList;
        List<LinkedGuest> list2 = this.allGuests;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list2) {
            LinkedGuest linkedGuest = (LinkedGuest) obj2;
            if (!this.selectedGuests.contains(linkedGuest) && !this.conflictedGuests.contains(linkedGuest)) {
                arrayList2.add(obj2);
            }
        }
        this.unselectedGuests = arrayList2;
        SingleLiveEvent<UiState> singleLiveEvent = this._state;
        try {
            updateSelectedGuests();
            error = new UiState.QueueOpen(this.queue, this.allGuests, this.selectedGuests, this.unselectedGuests, this.conflictedGuests, this.ineligiblePartyGuests, isOnboardedParty(), this.shouldRefreshUI, this.correlationId, this.conflicts);
        } catch (Exception unused) {
            error = new UiState.Error(ErrorType.GENERIC);
        }
        singleLiveEvent.setValue(error);
    }

    public final void onJoinAnonymousQueue(@NotNull String queueId, int partySize) {
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00711(queueId, partySize, null), 3, (Object) null);
    }

    public final void onJoinQueue(@NotNull String queueId, @NotNull List<String> guestIds) {
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        this.conflictOccurred = false;
        i.d(s1.a(this), (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C00721(queueId, guestIds, null), 3, (Object) null);
    }

    public final void selectParkItem(@NotNull SelectQueueParkButton parkItem) {
        Intrinsics.checkNotNullParameter(parkItem, "parkItem");
        if (this.queuesLoading) {
            return;
        }
        this._state.setValue(new UiState.SelectParkItem(parkItem));
        loadQueues();
    }

    public final void setFacilityUtils(@NotNull FacilityUtils facilityUtils) {
        Intrinsics.checkNotNullParameter(facilityUtils, "<set-?>");
        this.facilityUtils = facilityUtils;
    }

    public final void setLoggedInUser(@NotNull LoggedInUser loggedInUser) {
        Intrinsics.checkNotNullParameter(loggedInUser, "<set-?>");
        this.loggedInUser = loggedInUser;
    }

    public final void setParkAppConfiguration(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<set-?>");
        this.parkAppConfiguration = nVar;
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

    public final void setVqThemer(@NotNull VirtualQueueThemer virtualQueueThemer) {
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "<set-?>");
        this.vqThemer = virtualQueueThemer;
    }

    public final void setupQueueParkName(@Nullable Facility facility) {
        String ancestorEntertainmentVenue;
        String ancestorThemePark;
        String string$default = VirtualQueueThemer.getString$default(getVqThemer(), VQStringType.NonAttractionPark, this.queue.getContentId(), false, 4, null);
        r0<String> r0Var = this._parkNameLiveData;
        if (StringsKt.isBlank(string$default)) {
            if (facility == null || (ancestorThemePark = facility.getAncestorThemePark()) == null || !(!StringsKt.isBlank(ancestorThemePark))) {
                string$default = (facility == null || (ancestorEntertainmentVenue = facility.getAncestorEntertainmentVenue()) == null || !(StringsKt.isBlank(ancestorEntertainmentVenue) ^ true)) ? null : facility.getAncestorEntertainmentVenue();
            } else {
                string$default = facility.getAncestorThemePark();
            }
        }
        r0Var.setValue(string$default);
    }

    /* JADX INFO: renamed from: shouldReloadLinkedTickets, reason: from getter */
    public final boolean getConflictOccurred() {
        return this.conflictOccurred;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void showClosedQueueMessage() throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[this.queue.getGuestIdMode().ordinal()];
        if (i == 1) {
            this._queueType.setValue(QueueGuestIdMode.ANONYMOUS);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            this._queueType.setValue(QueueGuestIdMode.IDENTIFIED);
        }
    }

    public final void virtualQueueAppType() {
        String strH = getParkAppConfiguration().h();
        if (Intrinsics.areEqual(strH, VirtualQueueConstants.DLR)) {
            this._parkConfigLiveData.setValue(VirtualQueueConstants.DLR);
        } else if (Intrinsics.areEqual(strH, VirtualQueueConstants.WDW)) {
            this._parkConfigLiveData.setValue(VirtualQueueConstants.WDW);
        }
    }
}
