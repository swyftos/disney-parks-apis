package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.manager.APIRepo;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: DashboardStateroomViewModelFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0012\u001a\u0002H\u0013\"\b\b\u0000\u0010\u0013*\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0016H\u0016¢\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/DashboardStateroomViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "apiRepo", "Lcom/go/disney/disneycruise/athome/manager/APIRepo;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/manager/APIRepo;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DashboardStateroomViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final APIRepo apiRepo;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AuthenticationManager authenticationManager;
    private final CoroutineDispatcher defaultDispatcher;
    private final ReservationsRepository reservationsRepository;

    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public DashboardStateroomViewModelFactory(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, APIRepo aPIRepo, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(aPIRepo, "apiRepo");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.atHomeAnalytics = atHomeAnalytics;
        this.reservationsRepository = reservationsRepository;
        this.defaultDispatcher = coroutineDispatcher;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.atHomeGuestData = atHomeGuestData;
        this.apiRepo = aPIRepo;
        this.authenticationManager = authenticationManager;
    }

    public /* synthetic */ DashboardStateroomViewModelFactory(AtHomeAnalytics atHomeAnalytics, ReservationsRepository reservationsRepository, CoroutineDispatcher coroutineDispatcher, AtHomeConfigPreference atHomeConfigPreference, AtHomeGuestData atHomeGuestData, APIRepo aPIRepo, AuthenticationManager authenticationManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(atHomeAnalytics, reservationsRepository, (i & 4) != 0 ? Dispatchers.getIO() : coroutineDispatcher, atHomeConfigPreference, atHomeGuestData, aPIRepo, authenticationManager);
    }

    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (DashboardStateroomViewModel.class.isAssignableFrom(modelClass)) {
            return new DashboardStateroomViewModel(this.atHomeAnalytics, this.reservationsRepository, this.defaultDispatcher, this.atHomeConfigPreference, this.atHomeGuestData, this.apiRepo, this.authenticationManager);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
