package com.adobe.marketing.mobile.internal;

import com.adobe.marketing.mobile.services.NamedCollection;
import com.adobe.marketing.mobile.services.ServiceProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: compiled from: AppResourceStore.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\bH\u0001J\b\u0010\u000b\u001a\u00020\bH\u0001J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0001J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bH\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/adobe/marketing/mobile/internal/AppResourceStore;", "", "()V", "DATASTORE_NAME", "", "LARGE_ICON_RESOURCE_ID_KEY", "SMALL_ICON_RESOURCE_ID_KEY", "largeIconResourceID", "", "smallIconResourceID", "getLargeIconResourceID", "getSmallIconResourceID", "setLargeIconResourceID", "", "resourceID", "setSmallIconResourceID", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AppResourceStore {
    private static final String DATASTORE_NAME = "ADOBE_MOBILE_APP_STATE";
    private static final String LARGE_ICON_RESOURCE_ID_KEY = "LARGE_ICON_RESOURCE_ID";
    private static final String SMALL_ICON_RESOURCE_ID_KEY = "SMALL_ICON_RESOURCE_ID";
    public static final AppResourceStore INSTANCE = new AppResourceStore();
    private static volatile int smallIconResourceID = -1;
    private static volatile int largeIconResourceID = -1;

    private AppResourceStore() {
    }

    @JvmName(name = "setSmallIconResourceID")
    public final void setSmallIconResourceID(int resourceID) {
        smallIconResourceID = resourceID;
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME);
        if (namedCollection != null) {
            namedCollection.setInt(SMALL_ICON_RESOURCE_ID_KEY, smallIconResourceID);
        }
    }

    @JvmName(name = "getSmallIconResourceID")
    public final int getSmallIconResourceID() {
        NamedCollection namedCollection;
        if (smallIconResourceID == -1 && (namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME)) != null) {
            smallIconResourceID = namedCollection.getInt(SMALL_ICON_RESOURCE_ID_KEY, -1);
        }
        return smallIconResourceID;
    }

    @JvmName(name = "setLargeIconResourceID")
    public final void setLargeIconResourceID(int resourceID) {
        largeIconResourceID = resourceID;
        NamedCollection namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME);
        if (namedCollection != null) {
            namedCollection.setInt(LARGE_ICON_RESOURCE_ID_KEY, largeIconResourceID);
        }
    }

    @JvmName(name = "getLargeIconResourceID")
    public final int getLargeIconResourceID() {
        NamedCollection namedCollection;
        if (largeIconResourceID == -1 && (namedCollection = ServiceProvider.getInstance().getDataStoreService().getNamedCollection(DATASTORE_NAME)) != null) {
            largeIconResourceID = namedCollection.getInt(LARGE_ICON_RESOURCE_ID_KEY, -1);
        }
        return largeIconResourceID;
    }
}
