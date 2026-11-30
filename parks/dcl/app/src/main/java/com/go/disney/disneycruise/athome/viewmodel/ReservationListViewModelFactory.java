package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.athome.data.AtHomeGuestData;
import com.go.disney.disneycruise.athome.embarking.AtHomeToOnboardDataBinder;
import com.go.disney.disneycruise.athome.repository.ReservationsRepository;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.settings.GtmConfig;
import com.go.disney.disneycruise.util.NotificationsPermissionHelper;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ReservationListViewModelFactory.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u0002H\u0017\"\b\b\u0000\u0010\u0017*\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00170\u001aH\u0016¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/ReservationListViewModelFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "reservationsRepository", "Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;", "notificationsPermissionHelper", "Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "atHomeToOnboardDataBinder", "Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;", "gtmConfig", "Lcom/go/disney/disneycruise/settings/GtmConfig;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "adobeIdentityHelper", "Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;", "atHomeGuestData", "Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/repository/ReservationsRepository;Lcom/go/disney/disneycruise/util/NotificationsPermissionHelper;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/athome/embarking/AtHomeToOnboardDataBinder;Lcom/go/disney/disneycruise/settings/GtmConfig;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/disneycruise/identity/AdobeIdentityHelper;Lcom/go/disney/disneycruise/athome/data/AtHomeGuestData;Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)Landroidx/lifecycle/ViewModel;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReservationListViewModelFactory implements ViewModelProvider.Factory {
    public static final int $stable = 8;
    private final AdobeIdentityHelper adobeIdentityHelper;
    private final AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final AtHomeGuestData atHomeGuestData;
    private final AtHomeToOnboardDataBinder atHomeToOnboardDataBinder;
    private final GtmConfig gtmConfig;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final NotificationsPermissionHelper notificationsPermissionHelper;
    private final ReservationsRepository reservationsRepository;

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return super.create(cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return super.create(kClass, creationExtras);
    }

    @Inject
    public ReservationListViewModelFactory(ReservationsRepository reservationsRepository, NotificationsPermissionHelper notificationsPermissionHelper, NetworkConnectionHelper networkConnectionHelper, AtHomeToOnboardDataBinder atHomeToOnboardDataBinder, GtmConfig gtmConfig, AtHomeConfigPreference atHomeConfigPreference, AdobeIdentityHelper adobeIdentityHelper, AtHomeGuestData atHomeGuestData, AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(reservationsRepository, "reservationsRepository");
        Intrinsics.checkNotNullParameter(notificationsPermissionHelper, "notificationsPermissionHelper");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(atHomeToOnboardDataBinder, "atHomeToOnboardDataBinder");
        Intrinsics.checkNotNullParameter(gtmConfig, "gtmConfig");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(adobeIdentityHelper, "adobeIdentityHelper");
        Intrinsics.checkNotNullParameter(atHomeGuestData, "atHomeGuestData");
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.reservationsRepository = reservationsRepository;
        this.notificationsPermissionHelper = notificationsPermissionHelper;
        this.networkConnectionHelper = networkConnectionHelper;
        this.atHomeToOnboardDataBinder = atHomeToOnboardDataBinder;
        this.gtmConfig = gtmConfig;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.adobeIdentityHelper = adobeIdentityHelper;
        this.atHomeGuestData = atHomeGuestData;
        this.atHomeAnalytics = atHomeAnalytics;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(ReservationListViewModel.class)) {
            return new ReservationListViewModel(this.reservationsRepository, this.notificationsPermissionHelper, this.networkConnectionHelper, this.atHomeToOnboardDataBinder, this.gtmConfig, this.atHomeConfigPreference, Dispatchers.getIO(), this.adobeIdentityHelper, this.atHomeGuestData, this.atHomeAnalytics);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
