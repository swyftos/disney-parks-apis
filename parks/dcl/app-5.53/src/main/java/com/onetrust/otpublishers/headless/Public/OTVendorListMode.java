package com.onetrust.otpublishers.headless.Public;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OTVendorListMode {
    public static final String GENERAL = "general";
    public static final String GOOGLE = "google";
    public static final String IAB = "iab";

    @Retention(RetentionPolicy.SOURCE)
    public @interface VendorListMode {
    }
}
