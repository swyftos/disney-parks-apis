package com.disney.wdpro.dinecheckin.services.checkin.model;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.SuperscriptSpan;
import android.view.View;
import androidx.core.content.a;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.SuperscriptSpanAdjuster;
import com.disney.wdpro.facility.model.Facility;
import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\b\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0086\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0004\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0001\u001a(\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\bø\u0001\u0000\u001a\"\u0010\f\u001a\u00020\u000b*\u00020\u00072\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010\u001a\u0016\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0012*\u00020\u0001\u001a \u0010\u0013\u001a\u00020\u000b*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u001a\u0012\u0010\u0019\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u001c\u0010\u001c\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001f\u001a\f\u0010 \u001a\u00020\u0018*\u0004\u0018\u00010\u0001\u001a\u001e\u0010!\u001a\u00020\u0007*\u00020\u00012\b\b\u0001\u0010\"\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020%\u001a\u001c\u0010&\u001a\u00020\u0007*\u00020\u00012\u0006\u0010'\u001a\u00020#2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\f\u0010(\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\n\u0010)\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010*\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010+\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010,\u001a\u00020\u0001*\u00020\u0001\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006-"}, d2 = {"ifNullOrEmptyThen", "", "other", "ifNullOrEmptyUse", "toHtml", "Landroid/text/Spanned;", "makeSubstringClickable", "Landroid/text/SpannableString;", "substring", "block", "Lkotlin/Function0;", "", "setLinkSpan", "text", "url", "context", "Landroid/content/Context;", "splitMeridiemOrEmpty", "Lkotlin/Pair;", "appendCommaSeparated", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "string", "withSpacing", "", "addEntityType", "facilityDataType", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "replaceDynamicArgument", "dynamicArg", "argumentFormat", "Lcom/disney/wdpro/dine/mvvm/common/ext/ArgumentFormat;", "isDeepLinkValid", "createPriceValueSpannable", "smallTextSize", "", "verticalAdjustRatio", "", "getSpannableColoredText", "color", "removeParenthesis", "removeWhiteSpaceAndColon", "removeWhiteSpace", "removeColon", "addWhiteSpaceBetweenChar", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/StringExtensionsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,217:1\n492#2,12:218\n1198#2,2:230\n*S KotlinDebug\n*F\n+ 1 StringExtensions.kt\ncom/disney/wdpro/dine/mvvm/common/ext/StringExtensionsKt\n*L\n198#1:218,12\n213#1:230,2\n*E\n"})
public final class StringExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ArgumentFormat.values().length];
            try {
                iArr[ArgumentFormat.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ArgumentFormat.INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final String addEntityType(@NotNull String str, @NotNull Facility.FacilityDataType facilityDataType) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(facilityDataType, "facilityDataType");
        return str + ";entityType=" + facilityDataType.getType();
    }

    @NotNull
    public static final String addWhiteSpaceBetweenChar(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            sb.append(APCommerceConstants.BLANK_SPACE);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void appendCommaSeparated(@NotNull StringBuilder sb, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(str, "string");
        if (!StringsKt.isBlank(sb)) {
            sb.append(APCommerceConstants.COMMA);
            if (z) {
                sb.append(APCommerceConstants.BLANK_SPACE);
            }
        }
        sb.append(str);
    }

    public static /* synthetic */ void appendCommaSeparated$default(StringBuilder sb, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        appendCommaSeparated(sb, str, z);
    }

    @NotNull
    public static final SpannableString createPriceValueSpannable(@NotNull String str, int i, double d) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        int length = spannableString.length();
        spannableString.setSpan(new AbsoluteSizeSpan(i), 0, 1, 0);
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(i);
        int i2 = length - 3;
        spannableString.setSpan(absoluteSizeSpan, i2, length, 0);
        spannableString.setSpan(new SuperscriptSpan(), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpan(), i2, length, 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(d), 0, 1, 0);
        spannableString.setSpan(new SuperscriptSpanAdjuster(d), i2, length, 0);
        return spannableString;
    }

    public static /* synthetic */ SpannableString createPriceValueSpannable$default(String str, int i, double d, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            d = 0.0d;
        }
        return createPriceValueSpannable(str, i, d);
    }

    @NotNull
    public static final SpannableString getSpannableColoredText(@NotNull String str, int i, @Nullable Context context) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableString spannableString = new SpannableString(str);
        if (context != null) {
            spannableString.setSpan(new ForegroundColorSpan(a.getColor(context, i)), 0, str.length(), 33);
        }
        return spannableString;
    }

    @Nullable
    public static final String ifNullOrEmptyThen(@Nullable String str, @Nullable String str2) {
        return (str == null || str.length() == 0) ? str2 : str;
    }

    @NotNull
    public static final String ifNullOrEmptyUse(@Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "other");
        return (str == null || str.length() == 0) ? str2 : str;
    }

    public static final boolean isDeepLinkValid(@Nullable String str) {
        if (str != null) {
            return Pattern.compile("^(dlr|mdx)://(\\w+)").matcher(str).find();
        }
        return false;
    }

    @NotNull
    public static final SpannableString makeSubstringClickable(@NotNull String str, @NotNull String str2, @NotNull final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "substring");
        Intrinsics.checkNotNullParameter(function0, "block");
        int iIndexOf$default = StringsKt.indexOf$default(str, str2, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return new SpannableString(str);
        }
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.common.ext.StringExtensionsKt$makeSubstringClickable$1$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                function0.invoke();
            }
        }, iIndexOf$default, str2.length() + iIndexOf$default, 33);
        return spannableString;
    }

    @NotNull
    public static final String removeColon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[:]").replace(str, "");
    }

    @NotNull
    public static final String removeParenthesis(@Nullable String str) {
        String strReplace$default;
        String strReplace$default2;
        String string;
        return (str == null || (strReplace$default = StringsKt.replace$default(str, "(", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, ")", "", false, 4, (Object) null)) == null || (string = StringsKt.trim(strReplace$default2).toString()) == null) ? "" : string;
    }

    @NotNull
    public static final String removeWhiteSpace(@NotNull String str) throws IOException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!CharsKt.isWhitespace(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @NotNull
    public static final String removeWhiteSpaceAndColon(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("[\\s,:]").replace(str, "");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final String replaceDynamicArgument(@Nullable String str, @NotNull String str2, @NotNull ArgumentFormat argumentFormat) throws NoWhenBranchMatchedException {
        String str3;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(str2, "dynamicArg");
        Intrinsics.checkNotNullParameter(argumentFormat, "argumentFormat");
        int i = WhenMappings.$EnumSwitchMapping$0[argumentFormat.ordinal()];
        if (i == 1) {
            str3 = "%s";
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str3 = "%d";
        }
        return (str == null || (strReplace$default = StringsKt.replace$default(str, str2, str3, false, 4, (Object) null)) == null) ? "" : strReplace$default;
    }

    public static final void setLinkSpan(@NotNull SpannableString spannableString, @NotNull String str, @NotNull final String str2, @NotNull final Context context) {
        Intrinsics.checkNotNullParameter(spannableString, "<this>");
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        int iIndexOf$default = StringsKt.indexOf$default(spannableString, str, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return;
        }
        int length = str.length() + iIndexOf$default;
        spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.generic_dine_link)), iIndexOf$default, length, 33);
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dine.mvvm.common.ext.StringExtensionsKt.setLinkSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str2));
                a.startActivity(context, intent, (Bundle) null);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds2) {
                Intrinsics.checkNotNullParameter(ds2, "ds");
                ds2.setUnderlineText(false);
            }
        }, iIndexOf$default, length, 33);
    }

    @NotNull
    public static final Pair<String, String> splitMeridiemOrEmpty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit = new Regex("\\s").split(str, 0);
        return listSplit.size() > 1 ? TuplesKt.to(CollectionsKt.first(listSplit), listSplit.get(1)) : TuplesKt.to(str, "");
    }

    @NotNull
    public static final Spanned toHtml(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }
}
