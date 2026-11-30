package com.disney.id.android.extensions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Guest;
import com.disney.id.android.Profile;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: EditableFieldExtensions.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/extensions/Keys;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "ADDRESSES", "AGE_BANDS", "COMPLIANCE", "DATA", "DEFAULT", "EDITABLE", "PHONES", "PROFILE", "REQUIRED", "SITE_CONFIG", "TYPE", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
enum Keys {
    ADDRESSES(Profile.ADDRESSES),
    AGE_BANDS("ageBands"),
    COMPLIANCE("compliance"),
    DATA(Guest.DATA),
    DEFAULT("DEFAULT"),
    EDITABLE("editable"),
    PHONES(Profile.PHONES),
    PROFILE("profile"),
    REQUIRED("required"),
    SITE_CONFIG("siteConfig"),
    TYPE("type");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    public static EnumEntries<Keys> getEntries() {
        return $ENTRIES;
    }

    Keys(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
