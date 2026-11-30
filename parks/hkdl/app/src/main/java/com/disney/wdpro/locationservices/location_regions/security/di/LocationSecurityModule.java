package com.disney.wdpro.locationservices.location_regions.security.di;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManager;
import com.disney.wdpro.locationservices.location_regions.security.KeyStoreManagerImpl;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/security/di/LocationSecurityModule;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "provideKeyStoreManager", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", "keyStoreManagerImpl", "Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManagerImpl;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class LocationSecurityModule {
    @Singleton
    public final KeyStoreManager provideKeyStoreManager(KeyStoreManagerImpl keyStoreManagerImpl) {
        Intrinsics.checkNotNullParameter(keyStoreManagerImpl, "keyStoreManagerImpl");
        return keyStoreManagerImpl;
    }
}
