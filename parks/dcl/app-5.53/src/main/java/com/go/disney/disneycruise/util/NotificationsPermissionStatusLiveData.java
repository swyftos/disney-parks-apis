package com.go.disney.disneycruise.util;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.vo.NotificationsPermissionStatus;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class NotificationsPermissionStatusLiveData extends LiveData<NotificationsPermissionStatus> {
    private final NotificationsPermissionHelper permissionHelper;

    @Inject
    public NotificationsPermissionStatusLiveData(NotificationsPermissionHelper notificationsPermissionHelper) {
        this.permissionHelper = notificationsPermissionHelper;
    }

    protected void onActive() {
        super.onActive();
        setValue(this.permissionHelper.getPermissionStatus());
    }
}
