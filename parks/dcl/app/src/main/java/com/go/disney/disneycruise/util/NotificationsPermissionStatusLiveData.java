package com.go.disney.disneycruise.util;

import androidx.lifecycle.LiveData;
import com.go.disney.disneycruise.vo.NotificationsPermissionStatus;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class NotificationsPermissionStatusLiveData extends LiveData<NotificationsPermissionStatus> {
    private final NotificationsPermissionHelper permissionHelper;

    @Inject
    public NotificationsPermissionStatusLiveData(NotificationsPermissionHelper notificationsPermissionHelper) {
        this.permissionHelper = notificationsPermissionHelper;
    }

    @Override // androidx.lifecycle.LiveData
    protected void onActive() {
        super.onActive();
        setValue(this.permissionHelper.getPermissionStatus());
    }
}
