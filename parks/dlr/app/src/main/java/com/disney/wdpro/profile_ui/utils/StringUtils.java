package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import com.disney.wdpro.profile_ui.R;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/profile_ui/utils/StringUtils;", "", "<init>", "()V", "capitalizeFirstLetter", "", "input", "getFormattedText", "Landroid/text/SpannableStringBuilder;", "context", "Landroid/content/Context;", "boldStyledTextId", "", "normalStyledTextId", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class StringUtils {

    @NotNull
    public static final StringUtils INSTANCE = new StringUtils();

    private StringUtils() {
    }

    @JvmStatic
    @Nullable
    public static final String capitalizeFirstLetter(@Nullable String input) {
        if (input == null || input.length() == 0) {
            return input;
        }
        Intrinsics.checkNotNull(input);
        String strSubstring = input.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = strSubstring.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strSubstring2 = input.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        Locale locale2 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
        String lowerCase = strSubstring2.toLowerCase(locale2);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return upperCase + lowerCase;
    }

    @JvmStatic
    @NotNull
    public static final SpannableStringBuilder getFormattedText(@NotNull Context context, int boldStyledTextId, int normalStyledTextId) {
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableStringBuilder spannableStringBuilderA = com.disney.wdpro.support.font.a.a(context, CollectionsKt.listOf(new s70.a[]{new s70.a(context.getString(boldStyledTextId), R.style.TWDCFont_Heavy_B1_D, com.disney.wdpro.support.font.a.d(context)), new s70.a(context.getString(normalStyledTextId), R.style.TWDCFont_Light_B2_D, com.disney.wdpro.support.font.a.e(context))}));
        Intrinsics.checkNotNullExpressionValue(spannableStringBuilderA, "createSpannableStringBuilder(...)");
        return spannableStringBuilderA;
    }
}
