package com.disney.wdpro.myplanrevamp.di;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.commons.di.CommonsModule;
import com.disney.wdpro.commons.viewmodels.ViewModelKey;
import com.disney.wdpro.midichlorian.ProxyFactory;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClient;
import com.disney.wdpro.myplanrevamp.manager.MyPlanRevampApiClientImpl;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssemble;
import com.disney.wdpro.myplanrevamp.manager.MyPlanViewAssembleImpl;
import com.disney.wdpro.myplanrevamp.tracking.MyPlanTrackingHelper;
import com.disney.wdpro.myplanrevamp.viewmodels.AddMyPlanListViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.AllPlanViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.EditPlanInfoViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.HistoryPlanDetailViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCalenderViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanCancelDSPViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanDetailsViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanEntryPassViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanMapListViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanRevampViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSearchViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSetReminderViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.MyPlanSharedViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateDetailViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateFilterViewModel;
import com.disney.wdpro.myplanrevamp.viewmodels.TemplateListViewModel;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0007J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020+H\u0007J\u0010\u0010,\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020-H\u0007J\u0010\u0010.\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020/H\u0007J\u0010\u00100\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u000201H\u0007J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u000205H\u0007¨\u00066"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/di/MyPlanRevampUIModule;", "", "<init>", "()V", "provideMyPlanViewAssemble", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssemble;", "proxyFactory", "Lcom/disney/wdpro/midichlorian/ProxyFactory;", "myPlanViewAssembleImpl", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanViewAssembleImpl;", "provideMyPlanRevampApiClient", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClient;", "myPlanRevampApiClientImpl", "Lcom/disney/wdpro/myplanrevamp/manager/MyPlanRevampApiClientImpl;", "provideMyPlanRevampViewModel", "Landroidx/lifecycle/ViewModel;", "model", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanRevampViewModel;", "provideMyPlanCalenderViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCalenderViewModel;", "provideMyPlanEntryPassViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanEntryPassViewModel;", "provideMyPlanCancelDSPViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanCancelDSPViewModel;", "provideAddMyPlanListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/AddMyPlanListViewModel;", "provideMyPlanMapListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanMapListViewModel;", "provideMyPlanSetReminderViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSetReminderViewModel;", "provideMyPlanSharedViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSharedViewModel;", "context", "Landroid/content/Context;", "provideMyPlanSearchViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanSearchViewModel;", "provideMyPlanDetailsViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/MyPlanDetailsViewModel;", "provideEditPlanInfoViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/EditPlanInfoViewModel;", "provideAllPlanViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/AllPlanViewModel;", "provideHistoryPlanDetailViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/HistoryPlanDetailViewModel;", "provideTemplateListViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateListViewModel;", "provideTemplateDetailViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateDetailViewModel;", "provideTemplateFilterViewModel", "Lcom/disney/wdpro/myplanrevamp/viewmodels/TemplateFilterViewModel;", "provideMyPlanTrackingHelper", "Lcom/disney/wdpro/myplanrevamp/tracking/MyPlanTrackingHelper;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanRevampUIModule {
    @ViewModelKey(AddMyPlanListViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideAddMyPlanListViewModel(AddMyPlanListViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(AllPlanViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideAllPlanViewModel(AllPlanViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(EditPlanInfoViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideEditPlanInfoViewModel(EditPlanInfoViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(HistoryPlanDetailViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideHistoryPlanDetailViewModel(HistoryPlanDetailViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanCalenderViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanCalenderViewModel(MyPlanCalenderViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanCancelDSPViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanCancelDSPViewModel(MyPlanCancelDSPViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanDetailsViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanDetailsViewModel(MyPlanDetailsViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanEntryPassViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanEntryPassViewModel(MyPlanEntryPassViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanMapListViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanMapListViewModel(MyPlanMapListViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    public final MyPlanRevampApiClient provideMyPlanRevampApiClient(ProxyFactory proxyFactory, MyPlanRevampApiClientImpl myPlanRevampApiClientImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(myPlanRevampApiClientImpl, "myPlanRevampApiClientImpl");
        Object objCreateProxy = proxyFactory.createProxy(myPlanRevampApiClientImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MyPlanRevampApiClient) objCreateProxy;
    }

    @ViewModelKey(MyPlanRevampViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanRevampViewModel(MyPlanRevampViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanSearchViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanSearchViewModel(MyPlanSearchViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(MyPlanSetReminderViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideMyPlanSetReminderViewModel(MyPlanSetReminderViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @Singleton
    public final MyPlanSharedViewModel provideMyPlanSharedViewModel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        return new MyPlanSharedViewModel((Application) applicationContext);
    }

    @Singleton
    public final MyPlanTrackingHelper provideMyPlanTrackingHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        return new MyPlanTrackingHelper(analyticsHelper);
    }

    @Singleton
    public final MyPlanViewAssemble provideMyPlanViewAssemble(ProxyFactory proxyFactory, MyPlanViewAssembleImpl myPlanViewAssembleImpl) {
        Intrinsics.checkNotNullParameter(proxyFactory, "proxyFactory");
        Intrinsics.checkNotNullParameter(myPlanViewAssembleImpl, "myPlanViewAssembleImpl");
        Object objCreateProxy = proxyFactory.createProxy(myPlanViewAssembleImpl);
        Intrinsics.checkNotNullExpressionValue(objCreateProxy, "createProxy(...)");
        return (MyPlanViewAssemble) objCreateProxy;
    }

    @ViewModelKey(TemplateDetailViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideTemplateDetailViewModel(TemplateDetailViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(TemplateFilterViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideTemplateFilterViewModel(TemplateFilterViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }

    @ViewModelKey(TemplateListViewModel.class)
    @Named(CommonsModule.VIEW_MODELS)
    public final ViewModel provideTemplateListViewModel(TemplateListViewModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model;
    }
}
