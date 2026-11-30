package com.disney.wdpro.photopass_plus.localization;

import com.disney.wdpro.commons.repository.b;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001¨\u0006\u0002"}, d2 = {"asPhotoPassGlueText", "", "photopass-plus_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PhotoPassGlueTextExtensionsKt {
    @NotNull
    public static final String asPhotoPassGlueText(@Nullable String str) {
        GlueTextDataMap glueTextDataMapD = b.Companion.d();
        if (glueTextDataMapD == null) {
            return str == null ? "" : str;
        }
        try {
            String strB = m.b(str, glueTextDataMapD);
            if (strB == null || StringsKt.isBlank(strB)) {
                return str == null ? "" : str;
            }
            return strB;
        } catch (Throwable unused) {
            return str == null ? "" : str;
        }
    }
}
