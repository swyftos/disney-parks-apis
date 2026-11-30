package com.disney.wdpro.eservices_ui.commons.utils;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"SEMICOLON", "", "getFacilityIdLong", "", "(Ljava/lang/String;)Ljava/lang/Long;", "getFacilityId", "facility", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class FacilityUtilsKt {

    @NotNull
    private static final String SEMICOLON = ";";

    @Nullable
    public static final String getFacilityId(@Nullable String str) {
        if (str != null) {
            return StringsKt.substringBefore$default(str, ";", (String) null, 2, (Object) null);
        }
        return null;
    }

    @Nullable
    public static final Long getFacilityIdLong(@Nullable String str) {
        if (str != null) {
            try {
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, ";", (String) null, 2, (Object) null);
                if (strSubstringBefore$default != null) {
                    return Long.valueOf(Long.parseLong(strSubstringBefore$default));
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }
}
