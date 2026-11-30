package com.disney.wdpro.tangram.config.viewModel;

import androidx.lifecycle.MutableLiveData;
import com.disney.wdpro.tangram.config.api.RemoteTangramApiClient;
import com.disney.wdpro.tangram.config.model.PageBean;
import com.disney.wdpro.tangram.config.model.RemoteStructureBean;
import com.disney.wdpro.tangram.config.model.RemoteStructureResponse;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.core.service.PageDataManager;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.tangram.config.viewModel.TangramViewModel$refreshPageAsync$refreshJob$1", f = "TangramViewModel.kt", l = {72, 75, 88}, m = "invokeSuspend")
final class TangramViewModel$refreshPageAsync$refreshJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ServiceManager $engine;
    final /* synthetic */ MutableLiveData $liveData;
    final /* synthetic */ String $pageCategory;
    final /* synthetic */ Job $preJob;
    final /* synthetic */ Map<String, String> $queryParams;
    Object L$0;
    int label;
    final /* synthetic */ TangramViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TangramViewModel$refreshPageAsync$refreshJob$1(Job job, TangramViewModel tangramViewModel, String str, Map<String, String> map, MutableLiveData mutableLiveData, ServiceManager serviceManager, Continuation continuation) {
        super(2, continuation);
        this.$preJob = job;
        this.this$0 = tangramViewModel;
        this.$pageCategory = str;
        this.$queryParams = map;
        this.$liveData = mutableLiveData;
        this.$engine = serviceManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TangramViewModel$refreshPageAsync$refreshJob$1(this.$preJob, this.this$0, this.$pageCategory, this.$queryParams, this.$liveData, this.$engine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((TangramViewModel$refreshPageAsync$refreshJob$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x0103  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        TangramViewModel$refreshPageAsync$refreshJob$1 tangramViewModel$refreshPageAsync$refreshJob$1;
        RemoteStructureBean data;
        TangramDataRepository tangramDataRepository;
        ServiceManager serviceManager;
        RemoteStructureBean remoteStructureBean;
        List<PageBean> pages;
        List<PageBean> pages2;
        PageBean pageBean;
        List<SegmentBean> segmentsList;
        PageDataManager pageDataManager;
        PageBean pageBean2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Job job = this.$preJob;
            if (job != null && job.isActive()) {
                Job job2 = this.$preJob;
                this.label = 1;
                if (JobKt.cancelAndJoin(job2, this) != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                tangramViewModel$refreshPageAsync$refreshJob$1 = this;
                data = ((RemoteStructureResponse) obj).getData();
                if (data == null) {
                    MutableLiveData mutableLiveData = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
                    JobResult jobResult = (JobResult) mutableLiveData.getValue();
                    mutableLiveData.postValue(jobResult != null ? jobResult.copy(JobStatus.FAIL) : null);
                    return Unit.INSTANCE;
                }
                tangramDataRepository = tangramViewModel$refreshPageAsync$refreshJob$1.this$0.repository;
                serviceManager = tangramViewModel$refreshPageAsync$refreshJob$1.$engine;
                tangramViewModel$refreshPageAsync$refreshJob$1.L$0 = data;
                tangramViewModel$refreshPageAsync$refreshJob$1.label = 3;
                if (tangramDataRepository.insertOrUpdateStructureData(data, serviceManager, tangramViewModel$refreshPageAsync$refreshJob$1) != coroutine_suspended) {
                    remoteStructureBean = data;
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            remoteStructureBean = (RemoteStructureBean) this.L$0;
            ResultKt.throwOnFailure(obj);
            tangramViewModel$refreshPageAsync$refreshJob$1 = this;
        }
        if (!Intrinsics.areEqual(tangramViewModel$refreshPageAsync$refreshJob$1.$pageCategory, TangramViewModel.REFRESH_ALL_PAGE_KEY)) {
            pageDataManager = (PageDataManager) tangramViewModel$refreshPageAsync$refreshJob$1.$engine.getService(PageDataManager.class);
            MutableLiveData currentPageBean = tangramViewModel$refreshPageAsync$refreshJob$1.this$0.getCurrentPageBean();
            if (pageDataManager != null) {
                pageBean2 = pageDataManager.getPageBean(tangramViewModel$refreshPageAsync$refreshJob$1.$pageCategory);
            } else {
                pageBean2 = null;
            }
            currentPageBean.postValue(pageBean2);
        }
        pages = remoteStructureBean.getPages();
        if (!(pages == null && pages.isEmpty()) && ((pages2 = remoteStructureBean.getPages()) == null || (pageBean = pages2.get(0)) == null || (segmentsList = pageBean.getSegmentsList()) == null || !segmentsList.isEmpty())) {
            MutableLiveData mutableLiveData2 = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
            JobResult jobResult2 = (JobResult) mutableLiveData2.getValue();
            mutableLiveData2.postValue(jobResult2 != null ? jobResult2.copy(JobStatus.SUCCESS) : null);
        } else {
            MutableLiveData mutableLiveData3 = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
            JobResult jobResult3 = (JobResult) mutableLiveData3.getValue();
            mutableLiveData3.postValue(jobResult3 != null ? jobResult3.copy(JobStatus.FAIL) : null);
        }
        return Unit.INSTANCE;
        TangramDataRepository tangramDataRepository2 = this.this$0.repository;
        Map queryParams = this.this$0.getQueryParams(this.$pageCategory, this.$queryParams);
        this.label = 2;
        tangramViewModel$refreshPageAsync$refreshJob$1 = this;
        obj = RemoteTangramApiClient.DefaultImpls.fetchRemoteStructureSync$default(tangramDataRepository2, queryParams, null, tangramViewModel$refreshPageAsync$refreshJob$1, 2, null);
        if (obj != coroutine_suspended) {
            data = ((RemoteStructureResponse) obj).getData();
            if (data == null) {
                MutableLiveData mutableLiveData4 = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
                JobResult jobResult4 = (JobResult) mutableLiveData4.getValue();
                mutableLiveData4.postValue(jobResult4 != null ? jobResult4.copy(JobStatus.FAIL) : null);
                return Unit.INSTANCE;
            }
            tangramDataRepository = tangramViewModel$refreshPageAsync$refreshJob$1.this$0.repository;
            serviceManager = tangramViewModel$refreshPageAsync$refreshJob$1.$engine;
            tangramViewModel$refreshPageAsync$refreshJob$1.L$0 = data;
            tangramViewModel$refreshPageAsync$refreshJob$1.label = 3;
            if (tangramDataRepository.insertOrUpdateStructureData(data, serviceManager, tangramViewModel$refreshPageAsync$refreshJob$1) != coroutine_suspended) {
                remoteStructureBean = data;
                if (!Intrinsics.areEqual(tangramViewModel$refreshPageAsync$refreshJob$1.$pageCategory, TangramViewModel.REFRESH_ALL_PAGE_KEY)) {
                    pageDataManager = (PageDataManager) tangramViewModel$refreshPageAsync$refreshJob$1.$engine.getService(PageDataManager.class);
                    MutableLiveData currentPageBean2 = tangramViewModel$refreshPageAsync$refreshJob$1.this$0.getCurrentPageBean();
                    if (pageDataManager != null) {
                        pageBean2 = pageDataManager.getPageBean(tangramViewModel$refreshPageAsync$refreshJob$1.$pageCategory);
                    } else {
                        pageBean2 = null;
                    }
                    currentPageBean2.postValue(pageBean2);
                }
                pages = remoteStructureBean.getPages();
                if (pages == null) {
                    MutableLiveData mutableLiveData5 = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
                    JobResult jobResult5 = (JobResult) mutableLiveData5.getValue();
                    mutableLiveData5.postValue(jobResult5 != null ? jobResult5.copy(JobStatus.SUCCESS) : null);
                } else {
                    MutableLiveData mutableLiveData6 = tangramViewModel$refreshPageAsync$refreshJob$1.$liveData;
                    JobResult jobResult6 = (JobResult) mutableLiveData6.getValue();
                    mutableLiveData6.postValue(jobResult6 != null ? jobResult6.copy(JobStatus.SUCCESS) : null);
                }
                return Unit.INSTANCE;
            }
        }
        return coroutine_suspended;
    }
}
