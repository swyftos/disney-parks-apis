package com.disney.wdpro.locationservices.location_regions.security.crypto_workers;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0005"}, d2 = {"attemptAction", "Lcom/disney/wdpro/locationservices/location_regions/security/crypto_workers/CryptoResult;", "R", "block", "Lkotlin/Function0;", "location-regions_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CryptoResultKt {
    @NotNull
    public static final <R> CryptoResult<R> attemptAction(@NotNull Function0<? extends R> function0) {
        Intrinsics.checkNotNullParameter(function0, "block");
        try {
            return new CryptoResult.Success(function0.invoke());
        } catch (Exception e) {
            return new CryptoResult.Error(e);
        }
    }
}
