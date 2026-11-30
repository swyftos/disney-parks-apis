package com.disney.wdpro.photopass.services.apiclient.arplus;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/arplus/ARPlusBipaConsentApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "completeConsent", "", "appVersion", "", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface ARPlusBipaConsentApiClient extends CacheContextModifier<ARPlusBipaConsentApiClient> {
    boolean completeConsent(@NotNull String appVersion) throws IOException;
}
