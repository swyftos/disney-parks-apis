package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.ResponseListener;
import com.go.disney.disneycruise.athome.model.SingleCardItem;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.util.SingleEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DashboardStateroomViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0014J\u0006\u0010$\u001a\u00020\u000fJ\u000e\u0010%\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\u0014J\u000e\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u0014J\u0010\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*J\u0010\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\u0014J\u0006\u0010-\u001a\u00020\"J\u0010\u0010.\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\u0014J\u0010\u0010/\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010\u0014J\u0006\u00100\u001a\u00020\"J\u0006\u00101\u001a\u00020\"J\u0006\u00102\u001a\u00020\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00168F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u001f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d0\u00168F¢\u0006\u0006\u001a\u0004\b \u0010\u0018¨\u00063"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/DashboardStateroomViewModel;", "Landroidx/lifecycle/ViewModel;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;)V", "isSquareCardViewed", "", "isBiteSizeCardViewed", "hyperlinkWithConfirmationMutable", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/util/SingleEvent;", "", "hyperlinkWithConfirmation", "Landroidx/lifecycle/LiveData;", "getHyperlinkWithConfirmation", "()Landroidx/lifecycle/LiveData;", "hyperlinkWithoutConfirmationMutable", "hyperlinkWithoutConfirmation", "getHyperlinkWithoutConfirmation", "_reservationDetailsState", "Lcom/go/disney/disneycruise/data/model/Resource;", "Lcom/go/disney/disneycruise/athome/model/reservation/Item;", "reservationDetailsState", "getReservationDetailsState", "getReservationDetails", "", "confirmationNumber", "isFeatureLiteReservationEnabled", "isSelectedItemCompleted", "trackSingleCardClick", "trackAction", "onSingleCardSelect", "singleCardItem", "Lcom/go/disney/disneycruise/athome/model/SingleCardItem;", "trackSquareCardViewed", "state", "trackBiteSizeCardViewed", "trackSquareCardPurchase", "trackSquareCardLearnMore", "trackBiteSizeCardLearnMore", "trackBiteSizeCardManageBands", "trackConnectToShipAction", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDashboardStateroomViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DashboardStateroomViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/DashboardStateroomViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,124:1\n1#2:125\n*E\n"})
public final class DashboardStateroomViewModel extends ViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<Resource<Item>> _reservationDetailsState;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final CoroutineDispatcher defaultDispatcher;
    private final MutableLiveData<SingleEvent<String>> hyperlinkWithConfirmationMutable;
    private final MutableLiveData<SingleEvent<String>> hyperlinkWithoutConfirmationMutable;
    private boolean isBiteSizeCardViewed;
    private boolean isSquareCardViewed;
    private final ReservationsRepository reservationsRepository;

    public /* synthetic */ DashboardStateroomViewModel(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(atHomeAnalytics, reservationsRepository, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher, atHomeConfigPreference, atHomeGuestData);
    }

    public DashboardStateroomViewModel(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher defaultDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(defaultDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        this.atHomeAnalytics = atHomeAnalytics;
        this.reservationsRepository = reservationsRepository;
        this.defaultDispatcher = defaultDispatcher;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeGuestData = atHomeGuestData;
        this.hyperlinkWithConfirmationMutable = new MutableLiveData<>();
        this.hyperlinkWithoutConfirmationMutable = new MutableLiveData<>();
        this._reservationDetailsState = new MutableLiveData<>();
    }

    public final LiveData<SingleEvent<String>> getHyperlinkWithConfirmation() {
        return this.hyperlinkWithConfirmationMutable;
    }

    public final LiveData<SingleEvent<String>> getHyperlinkWithoutConfirmation() {
        return this.hyperlinkWithoutConfirmationMutable;
    }

    public final LiveData<Resource<Item>> getReservationDetailsState() {
        return this._reservationDetailsState;
    }

    public final void getReservationDetails(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        if (isSelectedItemCompleted(confirmationNumber) || (this._reservationDetailsState.getValue() instanceof Resource.Loading)) {
            return;
        }
        this._reservationDetailsState.setValue(new Resource.Loading());
        this.reservationsRepository.fetchReservationDetails(confirmationNumber, new ResponseListener<Item>() { // from class: com.go.disney.disneycruise.athome.viewmodel.DashboardStateroomViewModel.getReservationDetails.1
            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onSuccess(Item item) {
                Intrinsics.checkNotNullParameter(item, "item");
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(DashboardStateroomViewModel.this), DashboardStateroomViewModel.this.defaultDispatcher, null, new DashboardStateroomViewModel$getReservationDetails$1$onSuccess$1(DashboardStateroomViewModel.this, item, null), 2, null);
            }

            @Override // com.go.disney.disneycruise.athome.manager.ResponseListener
            public void onError(String msg) {
                DashboardStateroomViewModel.this.atHomeGuestData.clearSelectedReservationCompletedNumber();
                DashboardStateroomViewModel.this._reservationDetailsState.postValue(new Resource.Error(msg));
            }
        });
    }

    public final boolean isFeatureLiteReservationEnabled() {
        return this.atHomeConfigPreference.isLiteReservationEnabled();
    }

    public final boolean isSelectedItemCompleted(String confirmationNumber) {
        Intrinsics.checkNotNullParameter(confirmationNumber, "confirmationNumber");
        return !isFeatureLiteReservationEnabled() || this.atHomeGuestData.isSelectedReservationCompletedNumber(confirmationNumber);
    }

    public final void trackSingleCardClick(String trackAction) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.DASHBOARD_LINK_CATEGORY_CONTEXT).trackAction(trackAction);
    }

    public final void onSingleCardSelect(SingleCardItem singleCardItem) {
        if (singleCardItem != null) {
            String trackAction = singleCardItem.getTrackAction();
            if (trackAction != null) {
                trackSingleCardClick(trackAction);
            }
            if (singleCardItem.getLinkURL() != null) {
                if (singleCardItem.getShowConfirmationDialog()) {
                    this.hyperlinkWithConfirmationMutable.setValue(new SingleEvent<>(singleCardItem.getLinkURL()));
                } else {
                    this.hyperlinkWithoutConfirmationMutable.setValue(new SingleEvent<>(singleCardItem.getLinkURL()));
                }
            }
        }
    }

    public final void trackSquareCardViewed(String state) {
        if (this.isSquareCardViewed) {
            return;
        }
        this.atHomeAnalytics.trackSquareCardViewed(state);
        this.isSquareCardViewed = true;
    }

    public final void trackBiteSizeCardViewed() {
        if (this.isBiteSizeCardViewed) {
            return;
        }
        this.atHomeAnalytics.trackBiteSizeCardViewed();
        this.isBiteSizeCardViewed = true;
    }

    public final void trackSquareCardPurchase(String state) {
        this.atHomeAnalytics.trackSquareCardPurchase(state);
    }

    public final void trackSquareCardLearnMore(String state) {
        this.atHomeAnalytics.trackSquareCardLearnMore(state);
    }

    public final void trackBiteSizeCardLearnMore() {
        this.atHomeAnalytics.trackBiteSizeCardLearnMore();
    }

    public final void trackBiteSizeCardManageBands() {
        this.atHomeAnalytics.trackBiteSizeCardManageBands();
    }

    public final void trackConnectToShipAction() {
        this.atHomeAnalytics.trackConnectToShipAction();
    }
}
