package com.disney.cruise.disneycruise.myplans.presentation;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.analytics.MyPlansAnalytics;
import com.disney.cruise.disneycruise.manager.MyPlansDataProvider;
import com.disney.cruise.disneycruise.model.VoyageDay;
import com.disney.cruise.disneycruise.restclient.DatabaseCallback;
import com.disney.id.android.Guest;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.onboard.data.favorites.FavoritesRepository;
import com.go.disney.disneycruise.onboard.data.favorites.model.Favorite;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MyPlansFragmentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0006\u0010\u001a\u001a\u00020\u0012J\u000e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/cruise/disneycruise/myplans/presentation/MyPlansFragmentViewModel;", "Landroidx/lifecycle/ViewModel;", "favoritesRepository", "Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesRepository;", "myPlansAnalytics", "Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;", "myPlansDataProvider", "Lcom/disney/cruise/disneycruise/manager/MyPlansDataProvider;", "<init>", "(Lcom/go/disney/disneycruise/onboard/data/favorites/FavoritesRepository;Lcom/disney/cruise/disneycruise/analytics/MyPlansAnalytics;Lcom/disney/cruise/disneycruise/manager/MyPlansDataProvider;)V", "_myPlansLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/disney/cruise/disneycruise/myplans/presentation/MyPlansResult;", "myPlansLiveData", "Landroidx/lifecycle/LiveData;", "getMyPlansLiveData", "()Landroidx/lifecycle/LiveData;", "updateFavorite", "", "favorite", "Lcom/go/disney/disneycruise/onboard/data/favorites/model/Favorite;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "callback", "Lcom/go/disney/disneycruise/onboard/remote/MegalodonCallback;", "Ljava/lang/Void;", "trackMyPlansState", "trackMyPlansDestinationTap", "location", "", "fetchMyPlans", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public class MyPlansFragmentViewModel extends ViewModel {
    private final MutableLiveData<MyPlansResult> _myPlansLiveData;
    private final FavoritesRepository favoritesRepository;
    private final MyPlansAnalytics myPlansAnalytics;
    private final MyPlansDataProvider myPlansDataProvider;

    @Inject
    public MyPlansFragmentViewModel(FavoritesRepository favoritesRepository, MyPlansAnalytics myPlansAnalytics, MyPlansDataProvider myPlansDataProvider) {
        Intrinsics.checkNotNullParameter(favoritesRepository, "favoritesRepository");
        Intrinsics.checkNotNullParameter(myPlansAnalytics, "myPlansAnalytics");
        Intrinsics.checkNotNullParameter(myPlansDataProvider, "myPlansDataProvider");
        this.favoritesRepository = favoritesRepository;
        this.myPlansAnalytics = myPlansAnalytics;
        this.myPlansDataProvider = myPlansDataProvider;
        this._myPlansLiveData = new MutableLiveData<>();
    }

    public final LiveData<MyPlansResult> getMyPlansLiveData() {
        return this._myPlansLiveData;
    }

    public final void updateFavorite(Favorite favorite, GuestData guestData, MegalodonCallback<Void> callback) {
        Intrinsics.checkNotNullParameter(favorite, "favorite");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FavoritesRepository favoritesRepository = this.favoritesRepository;
        String token = guestData.getToken();
        Intrinsics.checkNotNullExpressionValue(token, "getToken(...)");
        favoritesRepository.updateFavorite(favorite, token, String.valueOf(guestData.getGuestId()), callback);
    }

    public final void trackMyPlansState() {
        this.myPlansAnalytics.trackMyPlansState();
    }

    public final void trackMyPlansDestinationTap(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        this.myPlansAnalytics.trackMyPlansDestinationTap(location);
    }

    public final void fetchMyPlans() {
        this.myPlansDataProvider.executeTransaction(new DatabaseCallback<List<? extends VoyageDay>>() { // from class: com.disney.cruise.disneycruise.myplans.presentation.MyPlansFragmentViewModel.fetchMyPlans.1
            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onSuccess(List<? extends VoyageDay> data) {
                Intrinsics.checkNotNullParameter(data, Guest.DATA);
                MyPlansFragmentViewModel.this._myPlansLiveData.postValue(new MyPlansResult.Success(data));
            }

            @Override // com.disney.cruise.disneycruise.restclient.DatabaseCallback
            public void onFailure(Exception e) {
                MyPlansFragmentViewModel.this._myPlansLiveData.postValue(new MyPlansResult.Failure(e));
            }
        });
    }
}
