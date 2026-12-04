package com.allegion.accesssdk.interfaces;

import com.allegion.accesssdk.enums.AlDeviceType;
import com.allegion.accesssdk.listeners.IAlDeviceSearchListener;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public interface IAlDeviceSearchUtility {
    void cancelSearch(AlDeviceType[] alDeviceTypeArr);

    void searchForDevices(AlDeviceType[] alDeviceTypeArr, int i);

    void setDeviceSearchListener(@Nullable IAlDeviceSearchListener iAlDeviceSearchListener);
}
