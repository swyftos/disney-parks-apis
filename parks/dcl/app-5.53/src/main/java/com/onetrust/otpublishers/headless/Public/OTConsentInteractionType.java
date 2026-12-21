package com.onetrust.otpublishers.headless.Public;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class OTConsentInteractionType {
    public static final String BANNER_ALLOW_ALL = "Banner - Allow All";
    public static final String BANNER_BACK = "Banner - Back";
    public static final String BANNER_CLOSE = "Banner - Close";
    public static final String BANNER_CONTINUE_WITHOUT_ACCEPTING = "Banner - Continue Without Accepting";
    public static final String BANNER_REJECT_ALL = "Banner - Reject All";
    public static final String GOOGLE_ADS_CONFIRM = "Google Ads - Confirm";
    public static final String GOOGLE_ADS_OPT_OUT = "Google Ads - OptOut";
    public static final String PC_ALLOW_ALL = "Preference Center - Allow All";
    public static final String PC_CLOSE = "Preference Center - Close";
    public static final String PC_CONFIRM = "Preference Center - Confirm";
    public static final String PC_REJECT_ALL = "Preference Center - Reject All";
    public static final String PREFERENCE_CENTER_CLOSE = "PREFERENCE_CENTER_CLOSE";
    public static final String PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING = "PREFERENCE_CENTER_CONTINUE_WITHOUT_ACCEPTING";
    public static final String SDK_LIST_ALLOW_ALL = "SDKList - Allow All";
    public static final String SDK_LIST_CLOSE = "SDK_LIST_CLOSE";
    public static final String SDK_LIST_CONFIRM = "SDKList - Confirm";
    public static final String SDK_LIST_CONTINUE_WITHOUT_ACCEPTING = "SDK_LIST_CONTINUE_WITHOUT_ACCEPTING";
    public static final String SDK_LIST_REJECT_ALL = "SDKList - Reject All";
    public static final String SYNC_PROFILE = "SYNC_PROFILE";
    public static final String UC_PC_CONFIRM = "UC Preference Center - Confirm";
    public static final String VENDOR_LIST_ALLOW_ALL = "VendorList - Allow All";
    public static final String VENDOR_LIST_CLOSE = "VENDOR_LIST_CLOSE";
    public static final String VENDOR_LIST_CONFIRM = "VendorList - Confirm";
    public static final String VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING = "VENDOR_LIST_CONTINUE_WITHOUT_ACCEPTING";
    public static final String VENDOR_LIST_REJECT_ALL = "VendorList - Reject All";

    @Retention(RetentionPolicy.SOURCE)
    public @interface InteractionType {
    }
}
