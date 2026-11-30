package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.model.SectionInfo;
import com.disney.wdpro.myplanrevamp.model.TagFilter;
import com.disney.wdpro.myplanrevamp.model.TemplateInfo;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010!\u001a\u00020\"H\u0014J\b\u0010#\u001a\u00020\"H\u0007J\u0010\u0010$\u001a\u00020\"2\b\b\u0002\u0010 \u001a\u00020\u0018J\u0006\u0010%\u001a\u00020\"J\u000e\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(J\u0010\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateListViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;)V", "_templateInfo", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/TemplateInfo;", "templateInfo", "Landroidx/lifecycle/LiveData;", "getTemplateInfo", "()Landroidx/lifecycle/LiveData;", "_templateList", "", "Lcom/disney/wdpro/myplanrevamp/model/SectionInfo;", "templateList", "getTemplateList", "_showLoadFailedView", "", "showLoadFailedView", "getShowLoadFailedView", "_needResetFilterList", "needResetFilterList", "getNeedResetFilterList", "initialTemplateList", "", "isPullDownRefresh", "onCleared", "", "onCreate", "callTemplateListService", "resetTemplateListSort", "filterTemplateListByTagFilter", "selectedTagFilter", "Lcom/disney/wdpro/myplanrevamp/model/TagFilter;", "onTemplateListEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateListEvent;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateListViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _needResetFilterList;
    private final MutableLiveData _showLoadFailedView;
    private final MutableLiveData _templateInfo;
    private final MutableLiveData _templateList;
    private final Context context;
    private final StickyEventBus eventBus;
    private final List<SectionInfo> initialTemplateList;
    private boolean isPullDownRefresh;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData needResetFilterList;
    private final LiveData showLoadFailedView;
    private final LiveData templateInfo;
    private final LiveData templateList;

    @Inject
    public TemplateListViewModel(Context context, StickyEventBus eventBus, MyPlanViewAssemble myPlanViewAssemble) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        this.context = context;
        this.eventBus = eventBus;
        this.myPlanViewAssemble = myPlanViewAssemble;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._templateInfo = mutableLiveData;
        this.templateInfo = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._templateList = mutableLiveData2;
        this.templateList = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this._showLoadFailedView = mutableLiveData3;
        this.showLoadFailedView = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData();
        this._needResetFilterList = mutableLiveData4;
        this.needResetFilterList = mutableLiveData4;
        this.initialTemplateList = new ArrayList();
        eventBus.register(this);
    }

    public static /* synthetic */ void callTemplateListService$default(TemplateListViewModel templateListViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        templateListViewModel.callTemplateListService(z);
    }

    public final void callTemplateListService(boolean isPullDownRefresh) {
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
        } else {
            this.isPullDownRefresh = isPullDownRefresh;
            this.myPlanViewAssemble.callTemplateListService();
        }
    }

    public final void filterTemplateListByTagFilter(TagFilter selectedTagFilter) {
        Intrinsics.checkNotNullParameter(selectedTagFilter, "selectedTagFilter");
        List<SectionInfo> list = this.initialTemplateList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SectionInfo) obj).containsId(selectedTagFilter.getUrlFriendlyId())) {
                arrayList.add(obj);
            }
        }
        this._templateList.setValue(CollectionsKt.toList(arrayList));
    }

    public final LiveData getNeedResetFilterList() {
        return this.needResetFilterList;
    }

    public final LiveData getShowLoadFailedView() {
        return this.showLoadFailedView;
    }

    public final LiveData getTemplateInfo() {
        return this.templateInfo;
    }

    public final LiveData getTemplateList() {
        return this.templateList;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        callTemplateListService$default(this, false, 1, null);
    }

    @Subscribe
    public final void onTemplateListEvent(MyPlanViewAssemble.TemplateListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload().getData() == null) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
            return;
        }
        TemplateInfo data = event.getPayload().getData();
        List<SectionInfo> templateList = data != null ? data.getTemplateList() : null;
        this.initialTemplateList.clear();
        List<SectionInfo> list = templateList;
        if (list != null && !list.isEmpty()) {
            this.initialTemplateList.addAll(list);
        }
        this._needResetFilterList.setValue(Boolean.valueOf(this.isPullDownRefresh));
        this._templateInfo.setValue(event.getPayload().getData());
        this._templateList.setValue(templateList);
        this._showLoadFailedView.setValue(Boolean.FALSE);
    }

    public final void resetTemplateListSort() {
        this._templateList.setValue(this.initialTemplateList);
    }
}
