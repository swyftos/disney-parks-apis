package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.models.requests.DeviceSearchRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/allegion/accesssdk/interfaces/DeviceSearchManagement;", "", "cancelSearch", "", "searchForDevices", "request", "Lcom/allegion/accesssdk/models/requests/DeviceSearchRequest;", "completion", "Lcom/allegion/accesssdk/interfaces/DeviceSearchDelegate;", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface DeviceSearchManagement {
    void cancelSearch() throws MobileAccessException;

    void searchForDevices(@NotNull DeviceSearchRequest request, @NotNull DeviceSearchDelegate completion) throws MobileAccessException;
}
