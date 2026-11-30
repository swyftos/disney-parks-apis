package com.disney.wdpro.commons.monitor;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.core.content.a;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.facility.model.Facility;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u001b\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0086\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\u0004\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0001\u001a(\u0010\u0006\u001a\u00020\u0007*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u000e\b\u0004\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0086\bø\u0001\u0000\u001a\"\u0010\f\u001a\u00020\u000b*\u00020\u00072\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0010\u001a\u0016\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0012*\u00020\u0001\u001a \u0010\u0013\u001a\u00020\u000b*\u00060\u0014j\u0002`\u00152\u0006\u0010\u0016\u001a\u00020\u00012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u001a\u0012\u0010\u0019\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b\u001a\n\u0010\u001c\u001a\u00020\u0001*\u00020\u0001\u001a\u001c\u0010\u001d\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006!"}, d2 = {"ifNullOrEmptyThen", "", "other", "ifNullOrEmptyUse", "toHtml", "Landroid/text/Spanned;", "makeSubstringClickable", "Landroid/text/SpannableString;", "substring", "block", "Lkotlin/Function0;", "", "setLinkSpan", "text", "url", "context", "Landroid/content/Context;", "splitMeridiemOrEmpty", "Lkotlin/Pair;", "appendCommaSeparated", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "string", "withSpacing", "", "addEntityType", "facilityDataType", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "addTypeDining", "replaceDynamicArgument", "dynamicArg", "argumentFormat", "Lcom/disney/wdpro/dinecheckin/ext/ArgumentFormat;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StringExtKt {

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
    public static final String addTypeDining(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.contains$default(str, CheckInConstantsKt.TYPE_DINING, false, 2, (Object) null)) {
            return str;
        }
        return str + CheckInConstantsKt.TYPE_DINING;
    }

    public static final void appendCommaSeparated(@NotNull StringBuilder sb, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(str, "string");
        if (!StringsKt.isBlank(sb)) {
            sb.append(EventConstantsKt.CHECK_IN_COMMA_SYMBOL);
            if (z) {
                sb.append(" ");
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

    @Nullable
    public static final String ifNullOrEmptyThen(@Nullable String str, @Nullable String str2) {
        return (str == null || str.length() == 0) ? str2 : str;
    }

    @NotNull
    public static final String ifNullOrEmptyUse(@Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, "other");
        return (str == null || str.length() == 0) ? str2 : str;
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
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dinecheckin.ext.StringExtKt$makeSubstringClickable$1$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                function0.invoke();
            }
        }, iIndexOf$default, str2.length() + iIndexOf$default, 33);
        return spannableString;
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
        spannableString.setSpan(new ForegroundColorSpan(context.getResources().getColor(R.color.dine_check_in_generic_link)), iIndexOf$default, length, 33);
        spannableString.setSpan(new ClickableSpan() { // from class: com.disney.wdpro.dinecheckin.ext.StringExtKt.setLinkSpan.1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse(str2));
                a.startActivity(context, intent, (Bundle) null);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setUnderlineText(false);
            }
        }, iIndexOf$default, length, 33);
    }

    @NotNull
    public static final Pair<String, String> splitMeridiemOrEmpty(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default(str, new String[]{" "}, false, 0, 6, (Object) null);
        return listSplit$default.size() > 1 ? TuplesKt.to(CollectionsKt.first(listSplit$default), listSplit$default.get(1)) : TuplesKt.to(str, "");
    }

    @NotNull
    public static final Spanned toHtml(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }
}
