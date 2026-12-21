package com.go.disney.disneycruise.onboard.folio.utils;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;

/* JADX INFO: compiled from: FolioConstants.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/utils/FolioConstants;", "", "<init>", "()V", "GUEST_SERVICES", "", "PATTERN_DISPLAY_TIME", "PATTERN_DISPLAY_DATE", "AMOUNT_ZERO", "", "ERROR_CODE_LOCKED", "", "folioGson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getFolioGson", "()Lcom/google/gson/Gson;", "Lcom/google/gson/Gson;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class FolioConstants {
    public static final double AMOUNT_ZERO = 0.0d;
    public static final int ERROR_CODE_LOCKED = 423;
    public static final String GUEST_SERVICES = "any/onboardhybridflow?url=https://latest.guestdclm.dcl.wdpr.disney.com/dclm-product-spa/bookables/appointments";
    public static final String PATTERN_DISPLAY_DATE = "MMMM d, yyyy";
    public static final String PATTERN_DISPLAY_TIME = "h:mm a";
    public static final FolioConstants INSTANCE = new FolioConstants();
    private static final Gson folioGson = new GsonBuilder().setLenient().setDateFormat("yyyy-MM-dd'T'HH:mm:ss").create();

    private FolioConstants() {
    }

    public final Gson getFolioGson() {
        return folioGson;
    }
}
