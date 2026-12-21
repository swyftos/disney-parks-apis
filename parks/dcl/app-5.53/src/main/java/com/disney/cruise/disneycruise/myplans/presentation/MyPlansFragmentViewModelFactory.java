package com.disney.cruise.disneycruise.myplans.presentation;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.manager.MyPlansDataProvider;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPlansFragmentViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ%\u0010\n\u001a\u0002H\u000b\"\b\b\u0000\u0010\u000b*\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u000eH\u0016¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/myplans/presentation/MyPlansFragmentViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "favoritesRepository", "Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesRepository;", "myPlansAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansDataProvider", "Lcom/disney/cruise/disneycruise/manager/MyPlansDataProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesRepository;Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;Lcom/disney/cruise/disneycruise/manager/MyPlansDataProvider;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MyPlansFragmentViewModelFactory implements ViewModelProvider.Factory {
    private final FavoritesRepository favoritesRepository;
    private final MyPlansAnalytics myPlansAnalytics;
    private final MyPlansDataProvider myPlansDataProvider;

    @Inject
    public MyPlansFragmentViewModelFactory(FavoritesRepository favoritesRepository, MyPlansAnalytics myPlansAnalytics, MyPlansDataProvider myPlansDataProvider) {
        Intrinsics.checkNotNullParameter(favoritesRepository, "favoritesRepository");
        Intrinsics.checkNotNullParameter(myPlansAnalytics, "myPlansAnalytics");
        Intrinsics.checkNotNullParameter(myPlansDataProvider, "myPlansDataProvider");
        this.favoritesRepository = favoritesRepository;
        this.myPlansAnalytics = myPlansAnalytics;
        this.myPlansDataProvider = myPlansDataProvider;
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return new MyPlansFragmentViewModel(this.favoritesRepository, this.myPlansAnalytics, this.myPlansDataProvider);
    }
}
