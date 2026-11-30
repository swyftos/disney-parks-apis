package com.disney.wdpro.tangram.config.viewModel;

import android.os.Looper;
import androidx.collection.LruCache;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.tangram.config.model.BaseData;
import com.disney.wdpro.tangram.config.model.SegmentBean;
import com.disney.wdpro.tangram.config.repository.TangramDataRepository;
import com.disney.wdpro.tangram.core.service.ServiceManager;
import com.disney.wdpro.tangram.util.coroutines.HelperKt;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u0001:\u0001(B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\u0006\u0010\u001a\u001a\u00020\bH\u0007J8\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00192\b\b\u0002\u0010\u001c\u001a\u00020\b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019J\u0006\u0010\u000e\u001a\u00020!J\u0006\u0010\"\u001a\u00020!J\u000e\u0010#\u001a\u00020!2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010$\u001a\u00020!2\u0006\u0010\u0012\u001a\u00020\u0013J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019J\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019J8\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u001c\u001a\u00020\b2\u0016\b\u0002\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006)"}, d2 = {"Lcom/disney/wdpro/tangram/config/viewModel/TangramViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;", "<init>", "(Lcom/disney/wdpro/tangram/config/repository/TangramDataRepository;)V", "resultMap", "", "", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/tangram/config/viewModel/JobResult;", "jobMap", "Landroidx/collection/LruCache;", "Lkotlinx/coroutines/Job;", "jobSuccess", "", "cardData", "Lcom/disney/wdpro/tangram/config/model/SegmentBean;", "baseData", "Lcom/disney/wdpro/tangram/config/model/BaseData;", "currentPageBean", "Lcom/disney/wdpro/tangram/config/model/PageBean;", "getCurrentPageBean", "()Landroidx/lifecycle/MutableLiveData;", "getJobResultLiveData", "Landroidx/lifecycle/LiveData;", ConfigurationName.KEY, "refreshPageAsync", "pageCategory", "queryParams", "engine", "Lcom/disney/wdpro/tangram/core/service/ServiceManager;", "getJobStatusLiveData", "", "jobFail", "setSiteMapTabData", "setBaseData", "getBaseData", "getSiteMapTabData", "getQueryParams", "Companion", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TangramViewModel extends ViewModel {
    public static final String REFRESH_ALL_PAGE_KEY = "REFRESH_ALL_PAGE_KEY";
    private final MutableLiveData baseData;
    private final MutableLiveData cardData;
    private final MutableLiveData currentPageBean;
    private final LruCache jobMap;
    private final MutableLiveData jobSuccess;
    private final TangramDataRepository repository;
    private final Map<String, MutableLiveData> resultMap;

    public TangramViewModel(TangramDataRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.resultMap = new LinkedHashMap();
        this.jobMap = new LruCache(10);
        this.jobSuccess = new MutableLiveData();
        this.cardData = new MutableLiveData();
        this.baseData = new MutableLiveData();
        this.currentPageBean = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> getQueryParams(String pageCategory, Map<String, String> queryParams) {
        if (!Intrinsics.areEqual(pageCategory, REFRESH_ALL_PAGE_KEY)) {
            return (queryParams == null || queryParams.isEmpty()) ? MapsKt.mutableMapOf(TuplesKt.to("pageCategory", pageCategory)) : queryParams;
        }
        String string = SharedPreferenceUtility.getString(this.repository.getApplication(), "change_tab_items_by_tabCategory", "");
        Intrinsics.checkNotNull(string);
        if (string.length() > 0) {
            if (queryParams != null) {
                queryParams.put("type", "tab");
            }
            if (queryParams != null) {
                queryParams.put("pageCategory", string);
            }
        }
        return queryParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Map getQueryParams$default(TangramViewModel tangramViewModel, String str, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = REFRESH_ALL_PAGE_KEY;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        return tangramViewModel.getQueryParams(str, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LiveData refreshPageAsync$default(TangramViewModel tangramViewModel, String str, Map map, ServiceManager serviceManager, int i, Object obj) {
        if ((i & 1) != 0) {
            str = REFRESH_ALL_PAGE_KEY;
        }
        if ((i & 2) != 0) {
            map = null;
        }
        return tangramViewModel.refreshPageAsync(str, map, serviceManager);
    }

    public final LiveData getBaseData() {
        return this.baseData;
    }

    public final MutableLiveData getCurrentPageBean() {
        return this.currentPageBean;
    }

    public final LiveData getJobResultLiveData(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("getJobResultLiveData must call on Main thread");
        }
        MutableLiveData mutableLiveData = this.resultMap.get(key);
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData(new JobResult(JobStatus.NO_ENQUEUED));
        }
        this.resultMap.put(key, mutableLiveData);
        return mutableLiveData;
    }

    public final LiveData getJobStatusLiveData() {
        return this.jobSuccess;
    }

    public final LiveData getSiteMapTabData() {
        return this.cardData;
    }

    public final void jobFail() {
        this.jobSuccess.setValue(Boolean.FALSE);
    }

    public final void jobSuccess() {
        this.jobSuccess.setValue(Boolean.TRUE);
    }

    public final LiveData refreshPageAsync(ServiceManager engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        return refreshPageAsync$default(this, null, null, engine, 3, null);
    }

    public final LiveData refreshPageAsync(String pageCategory, ServiceManager engine) {
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        Intrinsics.checkNotNullParameter(engine, "engine");
        return refreshPageAsync$default(this, pageCategory, null, engine, 2, null);
    }

    public final LiveData refreshPageAsync(String pageCategory, Map<String, String> queryParams, ServiceManager engine) {
        Intrinsics.checkNotNullParameter(pageCategory, "pageCategory");
        Intrinsics.checkNotNullParameter(engine, "engine");
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new RuntimeException("refreshPageAsync must call on Main thread");
        }
        MutableLiveData mutableLiveData = this.resultMap.get(pageCategory);
        if (mutableLiveData == null) {
            mutableLiveData = new MutableLiveData(new JobResult(null, 1, null));
        }
        MutableLiveData mutableLiveData2 = mutableLiveData;
        this.resultMap.put(pageCategory, mutableLiveData2);
        JobResult jobResult = (JobResult) mutableLiveData2.getValue();
        mutableLiveData2.setValue(jobResult != null ? jobResult.copy(JobStatus.RUNNING) : null);
        this.jobMap.put(pageCategory, BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO().plus(HelperKt.getDefaultExceptionHandler()), null, new TangramViewModel$refreshPageAsync$refreshJob$1((Job) this.jobMap.get(pageCategory), this, pageCategory, queryParams, mutableLiveData2, engine, null), 2, null));
        return mutableLiveData2;
    }

    public final void setBaseData(BaseData baseData) {
        Intrinsics.checkNotNullParameter(baseData, "baseData");
        this.baseData.setValue(baseData);
    }

    public final void setSiteMapTabData(SegmentBean cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.cardData.setValue(cardData);
    }
}
