package com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.couchbase.lite.internal.core.C4Constants;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.assemblyservice.AssemblyServiceApiClient;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.VirtualQueueFeatureSettings;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.jobscheduler.VirtualQueueJobServiceHelper;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueCardIntroAnimationCache;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.data.local.VirtualQueueDao;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueScope;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.model.VirtualQueueErrorModel;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.QueueState;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: VirtualQueueRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
@DclOnBoardVirtualQueueScope
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001c0\u001bJ\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u001b2\u0006\u0010\u001e\u001a\u00020\u001fJ\u001c\u0010 \u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010#J\u0010\u0010$\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\"\u0010%\u001a\u00020!2\u001a\u0010&\u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0018\u00010'j\n\u0012\u0004\u0012\u00020\u001f\u0018\u0001`(J\u001c\u0010)\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+J\u0010\u0010,\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0018\u0010-\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020#H\u0002J\u0006\u0010/\u001a\u00020!J\u0010\u00100\u001a\u00020!2\u0006\u00101\u001a\u000202H\u0002J\u0006\u00103\u001a\u00020!J\u000e\u00104\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001fJ,\u00105\u001a\u00020!2\u0006\u00106\u001a\u0002022\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020!H\u0002J\u0010\u0010:\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0006\u0010;\u001a\u00020!J\u0006\u0010<\u001a\u00020!R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006="}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository;", "", "assemblyServiceApiClient", "Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;", "virtualQueueDao", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueDao;", "vqJobServiceHelper", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/jobscheduler/VirtualQueueJobServiceHelper;", "virtualQueueFeatureSettings", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;", "virtualQueueCardIntroAnimationCache", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;", "dclApplicationGlobalActionListener", "Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/assemblyservice/AssemblyServiceApiClient;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueDao;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/jobscheduler/VirtualQueueJobServiceHelper;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/VirtualQueueFeatureSettings;Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/data/local/VirtualQueueCardIntroAnimationCache;Lcom/go/disney/disneycruise/onboard/listeners/DclApplicationGlobalActionListener;)V", "repoScope", "Lkotlinx/coroutines/CoroutineScope;", "serviceErrorListener", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/model/VirtualQueueErrorModel;", "getServiceErrorListener", "()Landroidx/lifecycle/MutableLiveData;", "onQueueJoinedListener", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "getOnQueueJoinedListener", "getAllVirtualQueues", "Landroidx/lifecycle/LiveData;", "", "getVirtualQueue", "queueName", "", "getQueueStatus", "", "queueState", "Lcom/go/disney/disneycruise/onboard/model/QueueState;", "scheduleJob", "setVirtualQueues", "virtualQueues", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "joinQueue", "partySelectRequestBody", "Lcom/go/disney/disneycruise/onboard/model/PartySelectRequestBody;", "leaveQueue", "updateState", "state", "resetLoadingState", "stopVirtualQueueRefresh", "jobId", "", "refreshExpiredQueues", "updateRequireRefresh", "handleError", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "isAction", "", "clearAppData", "deleteQueue", "resetCardCounterAnimation", "resetOnQueueJoinedListener", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VirtualQueueRepository {
    private final AssemblyServiceApiClient assemblyServiceApiClient;
    private final DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private final MutableLiveData<VirtualQueue> onQueueJoinedListener;
    private final CoroutineScope repoScope;
    private final MutableLiveData<VirtualQueueErrorModel> serviceErrorListener;
    private final VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache;
    private final VirtualQueueDao virtualQueueDao;
    private final VirtualQueueFeatureSettings virtualQueueFeatureSettings;
    private final VirtualQueueJobServiceHelper vqJobServiceHelper;

    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[QueueState.values().length];
            try {
                iArr[QueueState.JOIN_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QueueState.LEAVE_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public VirtualQueueRepository(AssemblyServiceApiClient assemblyServiceApiClient, VirtualQueueDao virtualQueueDao, VirtualQueueJobServiceHelper vqJobServiceHelper, VirtualQueueFeatureSettings virtualQueueFeatureSettings, VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache, DclApplicationGlobalActionListener dclApplicationGlobalActionListener) {
        Intrinsics.checkNotNullParameter(assemblyServiceApiClient, "assemblyServiceApiClient");
        Intrinsics.checkNotNullParameter(virtualQueueDao, "virtualQueueDao");
        Intrinsics.checkNotNullParameter(vqJobServiceHelper, "vqJobServiceHelper");
        Intrinsics.checkNotNullParameter(virtualQueueFeatureSettings, "virtualQueueFeatureSettings");
        Intrinsics.checkNotNullParameter(virtualQueueCardIntroAnimationCache, "virtualQueueCardIntroAnimationCache");
        this.assemblyServiceApiClient = assemblyServiceApiClient;
        this.virtualQueueDao = virtualQueueDao;
        this.vqJobServiceHelper = vqJobServiceHelper;
        this.virtualQueueFeatureSettings = virtualQueueFeatureSettings;
        this.virtualQueueCardIntroAnimationCache = virtualQueueCardIntroAnimationCache;
        this.dclApplicationGlobalActionListener = dclApplicationGlobalActionListener;
        this.repoScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
        this.serviceErrorListener = new MutableLiveData<>();
        this.onQueueJoinedListener = new MutableLiveData<>();
    }

    public final MutableLiveData<VirtualQueueErrorModel> getServiceErrorListener() {
        return this.serviceErrorListener;
    }

    public final MutableLiveData<VirtualQueue> getOnQueueJoinedListener() {
        return this.onQueueJoinedListener;
    }

    public final LiveData<List<VirtualQueue>> getAllVirtualQueues() {
        return this.virtualQueueDao.getAllQueueHaveEnoughData();
    }

    public final LiveData<VirtualQueue> getVirtualQueue(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        return this.virtualQueueDao.get(queueName);
    }

    public static /* synthetic */ void getQueueStatus$default(VirtualQueueRepository virtualQueueRepository, String str, QueueState queueState, int i, Object obj) {
        if ((i & 2) != 0) {
            queueState = null;
        }
        virtualQueueRepository.getQueueStatus(str, queueState);
    }

    public final void getQueueStatus(final String queueName, final QueueState queueState) {
        if (!this.virtualQueueFeatureSettings.isVirtualQueueEnabled() || queueName == null) {
            return;
        }
        this.assemblyServiceApiClient.getVirtualQueue(queueName, new DclApiCallback<VirtualQueue>() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$getQueueStatus$1$1
            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseSuccess(VirtualQueue virtualQueue, boolean fromCache) {
                String queueName2;
                this.this$0.getServiceErrorListener().postValue(new VirtualQueueErrorModel(null, 0, false, 0, true, 15, null));
                if (virtualQueue == null || (queueName2 = virtualQueue.getQueueName()) == null) {
                    return;
                }
                QueueState queueState2 = queueState;
                VirtualQueueRepository virtualQueueRepository = this.this$0;
                if (QueueState.JOIN_QUEUE == queueState2) {
                    virtualQueueRepository.getOnQueueJoinedListener().postValue(virtualQueue);
                }
                BuildersKt__Builders_commonKt.launch$default(virtualQueueRepository.repoScope, null, null, new VirtualQueueRepository$getQueueStatus$1$1$onResponseSuccess$1$1(virtualQueueRepository, queueName2, virtualQueue, null), 3, null);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onResponseError(int errorCode, ResponseBody responseBody) {
                VirtualQueueRepository.handleError$default(this.this$0, errorCode, queueState, queueName, false, 8, null);
            }

            @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
            public void onFailure(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                VirtualQueueRepository.handleError$default(this.this$0, C4Constants.HttpError.NOT_IMPLEMENTED, queueState, queueName, false, 8, null);
            }
        });
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$scheduleJob$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$scheduleJob$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $queueName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14261(String str, Continuation<? super C14261> continuation) {
            super(2, continuation);
            this.$queueName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14261(this.$queueName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueue queue = VirtualQueueRepository.this.virtualQueueDao.getQueue(this.$queueName);
                if (queue != null) {
                    VirtualQueueRepository virtualQueueRepository = VirtualQueueRepository.this;
                    String str = this.$queueName;
                    Integer refreshInterval = queue.getRefreshInterval();
                    int iIntValue = refreshInterval != null ? refreshInterval.intValue() : 0;
                    if (iIntValue > 0) {
                        virtualQueueRepository.vqJobServiceHelper.scheduleJob(queue.getId(), str, iIntValue);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleJob(String queueName) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14261(queueName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$setVirtualQueues$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$setVirtualQueues$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVirtualQueueRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$setVirtualQueues$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1863#2,2:346\n1863#2,2:348\n1872#2,2:350\n1874#2:353\n1863#2,2:354\n1#3:352\n*S KotlinDebug\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$setVirtualQueues$1\n*L\n141#1:346,2\n147#1:348,2\n153#1:350,2\n153#1:353\n160#1:354,2\n*E\n"})
    static final class C14271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ArrayList<String> $virtualQueues;
        int label;
        final /* synthetic */ VirtualQueueRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14271(ArrayList<String> arrayList, VirtualQueueRepository virtualQueueRepository, Continuation<? super C14271> continuation) {
            super(2, continuation);
            this.$virtualQueues = arrayList;
            this.this$0 = virtualQueueRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14271(this.$virtualQueues, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ArrayList<String> arrayList = this.$virtualQueues;
            if (arrayList == null || arrayList.isEmpty()) {
                List<VirtualQueue> allQueue = this.this$0.virtualQueueDao.getAllQueue();
                VirtualQueueRepository virtualQueueRepository = this.this$0;
                Iterator<T> it = allQueue.iterator();
                while (it.hasNext()) {
                    virtualQueueRepository.stopVirtualQueueRefresh(((VirtualQueue) it.next()).getId());
                }
                this.this$0.virtualQueueDao.deleteAll();
            } else {
                List<VirtualQueue> allNotInQueue = this.this$0.virtualQueueDao.getAllNotInQueue(this.$virtualQueues);
                if (allNotInQueue != null) {
                    VirtualQueueRepository virtualQueueRepository2 = this.this$0;
                    Iterator<T> it2 = allNotInQueue.iterator();
                    while (it2.hasNext()) {
                        virtualQueueRepository2.stopVirtualQueueRefresh(((VirtualQueue) it2.next()).getId());
                    }
                }
                this.this$0.virtualQueueDao.deleteQueuesNotIn(this.$virtualQueues);
                List<VirtualQueue> allQueue2 = this.this$0.virtualQueueDao.getAllQueue();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it3 = this.$virtualQueues.iterator();
                int i = 0;
                while (true) {
                    Object obj2 = null;
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    String str = (String) next;
                    for (Object obj3 : allQueue2) {
                        if (Intrinsics.areEqual(((VirtualQueue) obj3).getQueueName(), str)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    VirtualQueue virtualQueue = (VirtualQueue) obj2;
                    if (virtualQueue != null) {
                        virtualQueue.setSortOrder(i);
                    } else {
                        Boxing.boxBoolean(arrayList2.add(new VirtualQueue(0, str, null, null, null, null, null, null, null, null, false, i, 2045, null)));
                    }
                    i = i2;
                }
                arrayList2.addAll(allQueue2);
                this.this$0.virtualQueueDao.insertAll(arrayList2);
                ArrayList<String> arrayList3 = this.$virtualQueues;
                VirtualQueueRepository virtualQueueRepository3 = this.this$0;
                Iterator<T> it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    VirtualQueueRepository.getQueueStatus$default(virtualQueueRepository3, (String) it4.next(), null, 2, null);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void setVirtualQueues(ArrayList<String> virtualQueues) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14271(virtualQueues, this, null), 3, null);
    }

    public static /* synthetic */ void joinQueue$default(VirtualQueueRepository virtualQueueRepository, String str, PartySelectRequestBody partySelectRequestBody, int i, Object obj) {
        if ((i & 2) != 0) {
            partySelectRequestBody = null;
        }
        virtualQueueRepository.joinQueue(str, partySelectRequestBody);
    }

    public final void joinQueue(final String queueName, PartySelectRequestBody partySelectRequestBody) {
        if (queueName != null) {
            updateState(queueName, QueueState.JOIN_QUEUE);
            AssemblyServiceApiClient assemblyServiceApiClient = this.assemblyServiceApiClient;
            if (partySelectRequestBody == null) {
                partySelectRequestBody = new PartySelectRequestBody(0, 1, null);
            }
            assemblyServiceApiClient.joinQueue(queueName, partySelectRequestBody, new DclApiCallback<Unit>() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$joinQueue$1$1
                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onResponseSuccess(Unit unit, boolean fromCache) {
                    this.this$0.getQueueStatus(queueName, QueueState.JOIN_QUEUE);
                }

                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onResponseError(int errorCode, ResponseBody responseBody) {
                    VirtualQueueRepository virtualQueueRepository = this.this$0;
                    QueueState queueState = QueueState.JOIN_QUEUE;
                    virtualQueueRepository.handleError(errorCode, queueState, queueName, true);
                    this.this$0.getQueueStatus(queueName, queueState);
                }

                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onFailure(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    VirtualQueueRepository virtualQueueRepository = this.this$0;
                    QueueState queueState = QueueState.JOIN_QUEUE;
                    virtualQueueRepository.handleError(C4Constants.HttpError.NOT_IMPLEMENTED, queueState, queueName, true);
                    this.this$0.getQueueStatus(queueName, queueState);
                }
            });
        }
    }

    public final void leaveQueue(final String queueName) {
        if (queueName != null) {
            updateState(queueName, QueueState.LEAVE_QUEUE);
            this.assemblyServiceApiClient.leaveQueue(queueName, new DclApiCallback<Unit>() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$leaveQueue$1$1
                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onResponseSuccess(Unit unit, boolean fromCache) {
                    this.this$0.getQueueStatus(queueName, QueueState.LEAVE_QUEUE);
                }

                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onResponseError(int errorCode, ResponseBody responseBody) {
                    VirtualQueueRepository virtualQueueRepository = this.this$0;
                    QueueState queueState = QueueState.LEAVE_QUEUE;
                    virtualQueueRepository.handleError(errorCode, queueState, queueName, true);
                    this.this$0.getQueueStatus(queueName, queueState);
                }

                @Override // com.go.disney.disneycruise.onboard.remote.DclApiCallback
                public void onFailure(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    VirtualQueueRepository virtualQueueRepository = this.this$0;
                    QueueState queueState = QueueState.LEAVE_QUEUE;
                    virtualQueueRepository.handleError(C4Constants.HttpError.NOT_IMPLEMENTED, queueState, queueName, true);
                    this.this$0.getQueueStatus(queueName, queueState);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$updateState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$updateState$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $queueName;
        final /* synthetic */ QueueState $state;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14291(String str, QueueState queueState, Continuation<? super C14291> continuation) {
            super(2, continuation);
            this.$queueName = str;
            this.$state = queueState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14291(this.$queueName, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueRepository.this.virtualQueueDao.updateState(this.$queueName, this.$state.name());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void updateState(String queueName, QueueState state) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14291(queueName, state, null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$resetLoadingState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$resetLoadingState$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14251 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14251(Continuation<? super C14251> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14251(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14251) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueRepository.this.virtualQueueDao.resetLoadingState("JOIN_QUEUE", "ACTIVE");
                VirtualQueueRepository.this.virtualQueueDao.resetLoadingState("LEAVE_QUEUE", "IN_QUEUE");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void resetLoadingState() {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14251(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopVirtualQueueRefresh(int jobId) {
        this.vqJobServiceHelper.stopVQJobScheduler(jobId);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$refreshExpiredQueues$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$refreshExpiredQueues$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVirtualQueueRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$refreshExpiredQueues$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n1863#2,2:346\n*S KotlinDebug\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$refreshExpiredQueues$1\n*L\n255#1:346,2\n*E\n"})
    static final class C14231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14231(Continuation<? super C14231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<VirtualQueue> allExpiredQueue = VirtualQueueRepository.this.virtualQueueDao.getAllExpiredQueue();
                VirtualQueueRepository virtualQueueRepository = VirtualQueueRepository.this;
                Iterator<T> it = allExpiredQueue.iterator();
                while (it.hasNext()) {
                    VirtualQueueRepository.getQueueStatus$default(virtualQueueRepository, ((VirtualQueue) it.next()).getQueueName(), null, 2, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void refreshExpiredQueues() {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14231(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$updateRequireRefresh$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$updateRequireRefresh$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C14281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $queueName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C14281(String str, Continuation<? super C14281> continuation) {
            super(2, continuation);
            this.$queueName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14281(this.$queueName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueRepository.this.virtualQueueDao.updateRequireRefresh(this.$queueName, true);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void updateRequireRefresh(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14281(queueName, null), 3, null);
    }

    static /* synthetic */ void handleError$default(VirtualQueueRepository virtualQueueRepository, int i, QueueState queueState, String str, boolean z, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            z = false;
        }
        virtualQueueRepository.handleError(i, queueState, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleError(int errorCode, QueueState queueState, String queueName, boolean isAction) {
        if (errorCode == 401) {
            clearAppData();
            return;
        }
        if (errorCode == 403 || errorCode == 404) {
            if (isAction) {
                return;
            }
            deleteQueue(queueName);
        } else {
            if (isAction) {
                return;
            }
            int i = queueState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[queueState.ordinal()];
            if (i == 1) {
                this.serviceErrorListener.postValue(new VirtualQueueErrorModel(queueName, R$string.service_error_virtual_queue_join_queue, false, errorCode, false, 20, null));
                updateState(queueName, QueueState.ACTIVE);
            } else if (i == 2) {
                this.serviceErrorListener.postValue(new VirtualQueueErrorModel(queueName, R$string.service_error_virtual_queue_leave_queue, false, errorCode, false, 20, null));
                updateState(queueName, QueueState.IN_QUEUE);
            } else {
                scheduleJob(queueName);
            }
        }
    }

    private final void clearAppData() {
        DclApplicationGlobalActionListener dclApplicationGlobalActionListener = this.dclApplicationGlobalActionListener;
        if (dclApplicationGlobalActionListener != null) {
            dclApplicationGlobalActionListener.clearAppData();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$deleteQueue$1, reason: invalid class name */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$deleteQueue$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $queueName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$queueName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new AnonymousClass1(this.$queueName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualQueueRepository.this.virtualQueueDao.deleteQueue(this.$queueName);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void deleteQueue(String queueName) {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new AnonymousClass1(queueName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$resetCardCounterAnimation$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: VirtualQueueRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.feature.virtualqueue.data.repository.VirtualQueueRepository$resetCardCounterAnimation$1", f = "VirtualQueueRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nVirtualQueueRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$resetCardCounterAnimation$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n1863#2,2:346\n*S KotlinDebug\n*F\n+ 1 VirtualQueueRepository.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/data/repository/VirtualQueueRepository$resetCardCounterAnimation$1\n*L\n334#1:346,2\n*E\n"})
    static final class C14241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C14241(Continuation<? super C14241> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualQueueRepository.this.new C14241(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C14241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<VirtualQueue> allQueue = VirtualQueueRepository.this.virtualQueueDao.getAllQueue();
                VirtualQueueRepository virtualQueueRepository = VirtualQueueRepository.this;
                for (VirtualQueue virtualQueue : allQueue) {
                    VirtualQueueCardIntroAnimationCache virtualQueueCardIntroAnimationCache = virtualQueueRepository.virtualQueueCardIntroAnimationCache;
                    String queueName = virtualQueue.getQueueName();
                    if (queueName == null) {
                        queueName = "";
                    }
                    virtualQueueCardIntroAnimationCache.setCardAnimated(queueName, false);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void resetCardCounterAnimation() {
        BuildersKt__Builders_commonKt.launch$default(this.repoScope, null, null, new C14241(null), 3, null);
    }

    public final void resetOnQueueJoinedListener() {
        this.onQueueJoinedListener.postValue(null);
    }
}
