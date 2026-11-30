package com.disney.wdpro.photopass.services.apiclient;

import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/ExtensionApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "fetchExtensionEligibility", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "processComplimentaryExtension", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface ExtensionApiClient extends CacheContextModifier<ExtensionApiClient> {
    @NotNull
    ExtensionEligibility fetchExtensionEligibility() throws IOException;

    @NotNull
    RedemptionResult processComplimentaryExtension() throws IOException;
}
