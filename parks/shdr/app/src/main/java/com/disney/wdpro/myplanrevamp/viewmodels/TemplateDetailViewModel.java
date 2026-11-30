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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0018\u001a\u00020\u0019H\u0014J\u0010\u0010\u001a\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017J\b\u0010\u001b\u001a\u00020\u0019H\u0007J\u0006\u0010\u001c\u001a\u00020\u0019J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "context", "Landroid/content/Context;", "eventBus", "Lcom/squareup/otto/StickyEventBus;", "myPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "<init>", "(Landroid/content/Context;Lcom/squareup/otto/StickyEventBus;Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;)V", "_templateDetail", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/wdpro/myplanrevamp/model/TemplateDetail;", "templateDetail", "Landroidx/lifecycle/LiveData;", "getTemplateDetail", "()Landroidx/lifecycle/LiveData;", "_showLoadFailedView", "", "showLoadFailedView", "getShowLoadFailedView", "planTemplateId", "", "onCleared", "", "setPlanTemplateId", "onCreate", "callTemplateDetailService", "onTemplateDetailEvent", "event", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble$TemplateDetailEvent;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TemplateDetailViewModel extends ViewModel implements LifecycleObserver {
    private final MutableLiveData _showLoadFailedView;
    private final MutableLiveData _templateDetail;
    private final Context context;
    private final StickyEventBus eventBus;
    private final MyPlanViewAssemble myPlanViewAssemble;
    private String planTemplateId;
    private final LiveData showLoadFailedView;
    private final LiveData templateDetail;

    @Inject
    public TemplateDetailViewModel(Context context, StickyEventBus eventBus, MyPlanViewAssemble myPlanViewAssemble) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventBus, "eventBus");
        Intrinsics.checkNotNullParameter(myPlanViewAssemble, "myPlanViewAssemble");
        this.context = context;
        this.eventBus = eventBus;
        this.myPlanViewAssemble = myPlanViewAssemble;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this._templateDetail = mutableLiveData;
        this.templateDetail = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this._showLoadFailedView = mutableLiveData2;
        this.showLoadFailedView = mutableLiveData2;
        eventBus.register(this);
    }

    public final void callTemplateDetailService() {
        if (ViewUtils.INSTANCE.isNotConnectNetwork(this.context)) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
            return;
        }
        String str = this.planTemplateId;
        if (str != null) {
            this.myPlanViewAssemble.callTemplateDetailService(str);
        }
    }

    public final LiveData getShowLoadFailedView() {
        return this.showLoadFailedView;
    }

    public final LiveData getTemplateDetail() {
        return this.templateDetail;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.eventBus.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        callTemplateDetailService();
    }

    @Subscribe
    public final void onTemplateDetailEvent(MyPlanViewAssemble.TemplateDetailEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isSuccess() || event.getPayload().getData() == null) {
            this._showLoadFailedView.setValue(Boolean.TRUE);
        } else {
            this._templateDetail.setValue(event.getPayload().getData());
            this._showLoadFailedView.setValue(Boolean.FALSE);
        }
    }

    public final void setPlanTemplateId(String planTemplateId) {
        this.planTemplateId = planTemplateId;
    }
}
