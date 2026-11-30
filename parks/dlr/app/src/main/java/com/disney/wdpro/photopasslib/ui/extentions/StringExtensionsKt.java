package com.disney.wdpro.photopasslib.ui.extentions;

import android.graphics.Color;
import androidx.compose.ui.graphics.k0;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"", "Landroidx/compose/ui/graphics/i0;", "default", "toComposeColor-4WTKRHQ", "(Ljava/lang/String;J)J", "toComposeColor", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StringExtensionsKt {
    /* JADX INFO: renamed from: toComposeColor-4WTKRHQ, reason: not valid java name */
    public static final long m429toComposeColor4WTKRHQ(@Nullable String str, long j) {
        if (str != null && !StringsKt.isBlank(str)) {
            if (!StringsKt.startsWith$default(str, "#", false, 2, (Object) null)) {
                str = "#" + str;
            }
            try {
                return k0.b(Color.parseColor(str));
            } catch (IllegalArgumentException unused) {
            }
        }
        return j;
    }
}
