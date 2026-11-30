package com.disney.wdpro.ma.das.api.usecases;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0001H\u0002¨\u0006\u0002"}, d2 = {"toExperienceId", "", "ma-das-api_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final class FdsGetAvailableFacilitiesUseCaseKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String toExperienceId(String str) {
        return StringsKt.substringBefore$default(str, ";", (String) null, 2, (Object) null);
    }
}
