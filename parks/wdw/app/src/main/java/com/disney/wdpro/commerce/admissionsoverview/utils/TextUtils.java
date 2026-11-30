package com.disney.wdpro.commerce.admissionsoverview.utils;

import android.content.Context;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.SuperscriptSpan;
import com.disney.wdpro.commerce.admissionsoverview.R;
import com.disney.wdpro.commerce.admissionsoverview.constants.AdmissionOverviewConstants;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.dash.dao.f0;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J \u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u000f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007J\u0016\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0013J\u0018\u0010\u0010\u001a\u00020\u00072\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0015J\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u00192\u0006\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0007J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0007¨\u0006 "}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/utils/TextUtils;", "", "<init>", "()V", "createSpannedFromHtml", "Landroid/text/Spanned;", "text", "", "createPriceValueSpannable", "Landroid/text/SpannableString;", "format", "value", "Ljava/math/BigDecimal;", "smallFontSize", "", "formatWithoutHtml", "appendWithSeparator", "formatStringWithBullets", "context", "Landroid/content/Context;", "stringList", "", "getAcronym", f0.NAME_PROPERTY, "stringSplitter", "", CheckoutCouchbaseConstants.DESCRIPTION, "splitter", "(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "removeSpecialCharacter", "getString", "str", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextUtils.kt\ncom/disney/wdpro/commerce/admissionsoverview/utils/TextUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,139:1\n739#2,9:140\n37#3,2:149\n*S KotlinDebug\n*F\n+ 1 TextUtils.kt\ncom/disney/wdpro/commerce/admissionsoverview/utils/TextUtils\n*L\n125#1:140,9\n125#1:149,2\n*E\n"})
public final class TextUtils {

    @NotNull
    public static final TextUtils INSTANCE = new TextUtils();

    private TextUtils() {
    }

    @NotNull
    public final String appendWithSeparator(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return text + ", ";
    }

    @NotNull
    public final SpannableString createPriceValueSpannable(@Nullable String format, @NotNull BigDecimal value, int smallFontSize) {
        Intrinsics.checkNotNullParameter(value, "value");
        int iIntValue = value.intValue();
        BigDecimal bigDecimalMultiply = value.subtract(BigDecimal.valueOf(iIntValue), new MathContext(2)).multiply(BigDecimal.valueOf(100L));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Intrinsics.checkNotNull(format);
        String str = String.format(format, Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue), Integer.valueOf(bigDecimalMultiply.intValue())}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new AbsoluteSizeSpan(smallFontSize), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpan(), 0, 1, 0);
        spannableString.setSpan(new AbsoluteSizeSpan(smallFontSize), spannableString.length() - 2, spannableString.length(), 0);
        spannableString.setSpan(new SuperscriptSpan(), spannableString.length() - 2, spannableString.length(), 0);
        return spannableString;
    }

    @NotNull
    public final Spanned createSpannedFromHtml(@Nullable String text) {
        if (text == null) {
            text = "";
        }
        Spanned spannedFromHtml = Html.fromHtml(text, 63);
        Intrinsics.checkNotNull(spannedFromHtml);
        return spannedFromHtml;
    }

    @NotNull
    public final String formatStringWithBullets(@NotNull String text, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.se_bullet_item);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return StringsKt.replace$default(text, "<li>", string, false, 4, (Object) null);
    }

    @NotNull
    public final String formatWithoutHtml(@Nullable String text) {
        return Html.fromHtml(text, 63).toString();
    }

    @NotNull
    public final String getAcronym(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        String strReplace = new Regex(AdmissionOverviewConstants.REGEX_GET_ACRONYM).replace(removeSpecialCharacter(StringsKt.replace$default(name, "-", " ", false, 4, (Object) null)), "");
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = strReplace.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Nullable
    public final String getString(@Nullable String str) {
        return (str == null || str.length() == 0) ? "" : str;
    }

    @NotNull
    public final String removeSpecialCharacter(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
        return new Regex(AdmissionOverviewConstants.REGEX_IGNORE_SPECIAL_CHARACTER).replace(name, "");
    }

    @NotNull
    public final String[] stringSplitter(@NotNull String description, @Nullable String splitter) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(description, CheckoutCouchbaseConstants.DESCRIPTION);
        Intrinsics.checkNotNull(splitter);
        List listSplit$default = StringsKt.split$default(description, new String[]{splitter}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit$default, listIterator.nextIndex() + 1);
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        return (String[]) listEmptyList.toArray(new String[0]);
    }

    @NotNull
    public final String appendWithSeparator(@Nullable List<String> stringList) {
        StringBuilder sb = new StringBuilder();
        Intrinsics.checkNotNull(stringList);
        for (String str : stringList) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
