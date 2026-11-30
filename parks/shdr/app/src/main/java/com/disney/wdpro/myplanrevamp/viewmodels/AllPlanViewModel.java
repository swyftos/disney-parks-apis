package com.disney.wdpro.myplanrevamp.viewmodels;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.squareup.otto.StickyEventBus;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0016\u001a\u00020\u0017H\u0007J\u0006\u0010\u0018\u001a\u00020\u0017J\u0010\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bH\u0007J\b\u0010\u001c\u001a\u00020\u0017H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/AllPlanViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;)V", "_allPlanListData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/AllPlanListDataResponse;", "allPlanListData", "Landroidx/lifecycle/LiveData;", "getAllPlanListData", "()Landroidx/lifecycle/LiveData;", "_showLoadFailedView", "", "showLoadFailedView", "getShowLoadFailedView", "onCreate", "", "getAllPlanList", "onAllPlanListEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$AllPlanListEvent;", "onCleared", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AllPlanViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _allPlanListData;
    private final MutableLiveData _showLoadFailedView;
    private final LiveData allPlanListData;
    private final Context context;
    private final StickyEventBus eventBus;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private final LiveData showLoadFailedView;

    @Inject
    public AllPlanViewModel(Context context, StickyEventBus eventBus, MyPlanViewAssemble myPlanViewAssemble) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        this.context = context;
        this.eventBus = eventBus;
        this.myPlanViewAssemble = myPlanViewAssemble;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._allPlanListData = mutableLiveData;
        this.allPlanListData = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showLoadFailedView = mutableLiveData2;
        this.showLoadFailedView = mutableLiveData2;
        eventBus.register(this);
    }

    public final void getAllPlanList() {
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
        } else {
            this.myPlanViewAssemble.getAllPlanList();
        }
    }

    public final LiveData getAllPlanListData() {
        return this.allPlanListData;
    }

    public final LiveData getShowLoadFailedView() {
        return this.showLoadFailedView;
    }

    @Subscribe
    public final void onAllPlanListEvent(MyPlanViewAssemble.AllPlanListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload().getData() == null) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
        } else {
            this._allPlanListData.setValue(event.getPayload().getData());
            this._showLoadFailedView.setValue(Boolean.FALSE);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        getAllPlanList();
    }
}
