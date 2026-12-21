package com.go.disney.disneycruise.athome.viewmodel;

import androidx.lifecycle.ViewModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.NotificationsPermissionStatusLiveData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotificationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/NotificationViewModel;", "Landroidx/lifecycle/ViewModel;", "notificationsPermissionStatusLiveData", "Lcom/go/disney/disneycruise/util/NotificationsPermissionStatusLiveData;", "<init>", "(Lcom/go/disney/disneycruise/util/NotificationsPermissionStatusLiveData;)V", "getNotificationsPermissionStatusLiveData", "()Lcom/go/disney/disneycruise/util/NotificationsPermissionStatusLiveData;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class NotificationViewModel extends ViewModel {
    public static final int $stable = 8;
    private final NotificationsPermissionStatusLiveData notificationsPermissionStatusLiveData;

    public NotificationViewModel(NotificationsPermissionStatusLiveData notificationsPermissionStatusLiveData) {
        Intrinsics.checkNotNullParameter(notificationsPermissionStatusLiveData, "notificationsPermissionStatusLiveData");
        this.notificationsPermissionStatusLiveData = notificationsPermissionStatusLiveData;
    }

    public final NotificationsPermissionStatusLiveData getNotificationsPermissionStatusLiveData() {
        return this.notificationsPermissionStatusLiveData;
    }
}
