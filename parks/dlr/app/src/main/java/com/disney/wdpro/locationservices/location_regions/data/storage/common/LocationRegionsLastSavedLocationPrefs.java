package com.disney.wdpro.locationservices.location_regions.data.storage.common;

import android.content.Context;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.crypto_workers.AESCryptoWorker;
import com.google.gson.Gson;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B/\b\u0007\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002J\u0006\u0010\u0013\u001a\u00020\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationRegionsLastSavedLocationPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/EncryptedSharedPrefs;", "Lcom/disney/wdpro/locationservices/location_regions/data/storage/common/LocationData;", "appContext", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "keyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "cryptoWorker", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;", "gson", "Lcom/google/gson/Gson;", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/AESCryptoWorker;Lcom/google/gson/Gson;)V", "getLastSavedLocation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveLocation", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "locationData", "deleteSavedData", "Companion", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationRegionsLastSavedLocationPrefs extends EncryptedSharedPrefs<LocationData> {

    @NotNull
    private static final String LAST_SAVED_LOCATION_KEY = "LAST_SAVED_LOCATION";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public LocationRegionsLastSavedLocationPrefs(@NotNull WeakReference<Context> weakReference, @NotNull KeyStoreManager keyStoreManager, @NotNull AESCryptoWorker aESCryptoWorker, @NotNull Gson gson) {
        super(weakReference, keyStoreManager, aESCryptoWorker, gson);
        Intrinsics.checkNotNullParameter(weakReference, "appContext");
        Intrinsics.checkNotNullParameter(keyStoreManager, "keyStoreManager");
        Intrinsics.checkNotNullParameter(aESCryptoWorker, "cryptoWorker");
        Intrinsics.checkNotNullParameter(gson, "gson");
    }

    public final void deleteSavedData() {
        delete(LAST_SAVED_LOCATION_KEY);
    }

    @Nullable
    public final Object getLastSavedLocation(@NotNull Continuation<? super LocationData> continuation) {
        return load(LAST_SAVED_LOCATION_KEY, null, LocationData.class, continuation);
    }

    public final void saveLocation(@NotNull LocationData locationData) {
        Intrinsics.checkNotNullParameter(locationData, "locationData");
        save(LAST_SAVED_LOCATION_KEY, locationData);
    }
}
