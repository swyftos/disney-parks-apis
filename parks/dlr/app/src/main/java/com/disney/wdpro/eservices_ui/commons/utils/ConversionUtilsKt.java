package com.disney.wdpro.eservices_ui.commons.utils;

import android.text.Html;
import android.text.Spannable;
import android.text.Spanned;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\u001a\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u001a\u000e\u0010\b\u001a\u0004\u0018\u00010\u0003*\u0004\u0018\u00010\u0003\u001a\u0018\u0010\t\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"RADIX", "", "iconToHex", "", "icon", "stringToHtml", "Landroid/text/Spanned;", "str", "removeHTML", "getCharSequenceFromHTML", "", "textColor", "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ConversionUtilsKt {
    public static final int RADIX = 16;

    @Nullable
    public static final CharSequence getCharSequenceFromHTML(@Nullable String str, int i) {
        URLSpanNoUnderline.Companion companion = URLSpanNoUnderline.INSTANCE;
        if (str == null) {
            str = "";
        }
        Spanned spannedB = v4.b.b(str, 0, (Html.ImageGetter) null, new ListTagHandler());
        return URLSpanNoUnderline.Companion.replaceURLSpans$default(companion, spannedB instanceof Spannable ? (Spannable) spannedB : null, i, ResortKeyFragment.ALPHA_INVISIBLE, null, null, null, 60, null);
    }

    public static /* synthetic */ CharSequence getCharSequenceFromHTML$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return getCharSequenceFromHTML(str, i);
    }

    @Nullable
    public static final String iconToHex(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "icon");
        Integer intOrNull = StringsKt.toIntOrNull(str, 16);
        if (intOrNull != null) {
            return String.valueOf((char) intOrNull.intValue());
        }
        return null;
    }

    @Nullable
    public static final String removeHTML(@Nullable String str) {
        if (str != null) {
            return bq0.a.a(str).M0();
        }
        return null;
    }

    @Nullable
    public static final Spanned stringToHtml(@Nullable String str) {
        if (str != null) {
            return v4.b.a(str, 63);
        }
        return null;
    }
}
