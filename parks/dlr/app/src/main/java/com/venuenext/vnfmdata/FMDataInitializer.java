package com.venuenext.vnfmdata;

import android.app.Application;
import com.venuenext.vnfmdata.facade.FMDataManager;
import com.venuenext.vnfmdata.facade.FMLogicDataManager;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class FMDataInitializer {
    public static Application appContext;

    public static void init(Application application, FBMerchService fBMerchService) {
        appContext = application;
        FMDataManager.initInstance(application);
        FMData fMDataInitInstance = FMData.initInstance(fBMerchService, application);
        FMLogicDataManager.initInstance(application);
        fMDataInitInstance.init(application);
    }

    public static void unInit() {
        FMData.getInstance().unInit();
        FMData.clearInstance();
        FMLogicDataManager.clearInstance();
        FMDataManager.clearInstance();
    }
}
