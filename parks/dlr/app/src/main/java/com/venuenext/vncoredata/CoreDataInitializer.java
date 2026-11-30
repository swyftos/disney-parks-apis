package com.venuenext.vncoredata;

import android.app.Application;
import com.venuenext.vncoredata.data.storage.file.FileStorage;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public class CoreDataInitializer {
    public static Application appContext;

    public static void init(Application application, CoreDataService coreDataService, String str, String str2, String str3, String str4, String str5, String str6, FileStorage.StorageListener storageListener) {
        appContext = application;
        CoreDataModule.initInstance(coreDataService, application).init(application, str, str2, str3, str4, str5, str6, storageListener);
    }

    public static void unInit() {
        CoreDataModule.getInstance().unInit();
    }
}
