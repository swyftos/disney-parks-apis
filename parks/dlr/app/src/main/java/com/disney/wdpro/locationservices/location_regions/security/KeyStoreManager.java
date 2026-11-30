package com.disney.wdpro.locationservices.location_regions.security;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.security.GeneralSecurityException;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/security/KeyStoreManager;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "initialize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getKey", "Ljava/security/Key;", "getFixedIV", "Ljavax/crypto/spec/IvParameterSpec;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface KeyStoreManager {
    @NotNull
    IvParameterSpec getFixedIV();

    @NotNull
    Key getKey();

    @Nullable
    Object initialize(@NotNull Continuation<? super Boolean> continuation) throws GeneralSecurityException;
}
