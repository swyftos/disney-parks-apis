package com.disney.cruise.disneycruise.feature.menu.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.cruise.disneycruise.repositories.DiningMenuListRepository;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningMenuListViewModelFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u0002H\f\"\b\b\u0000\u0010\f*\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\f0\u000fH\u0016¢\u0006\u0002\u0010\u0010R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/viewmodel/DiningMenuListViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", OnBoardMetricsAnalyticsConstants.MENUS, "", "", "repository", "Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "<init>", "(Ljava/util/List;Lcom/disney/cruise/disneycruise/repositories/DiningMenuListRepository;Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DiningMenuListViewModelFactory implements ViewModelProvider.Factory {
    private AppMetricsHelper appMetricsHelper;
    private List<String> menus;
    private DiningMenuListRepository repository;

    public DiningMenuListViewModelFactory(List<String> list, DiningMenuListRepository repository, AppMetricsHelper appMetricsHelper) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        this.menus = list;
        this.repository = repository;
        this.appMetricsHelper = appMetricsHelper;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(DiningMenuListViewModel.class)) {
            return new DiningMenuListViewModel(this.menus, this.repository, this.appMetricsHelper);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
