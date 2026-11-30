package com.disney.wdpro.profile_ui.utils;

import android.content.Context;
import android.content.res.Resources;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a)\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006\u001a-\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00042\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001¢\u0006\u0002\u0010\u0007\u001a'\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001H\u0002¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001¢\u0006\u0002\u0010\t\u001a-\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001¢\u0006\u0002\u0010\u000f\u001a/\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u00102\b\b\u0001\u0010\r\u001a\u00020\u000e2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0004\"\u00020\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"asProfileGlueText", "", "asProfileGlueTextFormatted", "formatArgs", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "([Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "toFormatted", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "replacePlaceholdersSequential", "resolveGlueTextFromRes", "Landroid/content/res/Resources;", "resId", "", "(Landroid/content/res/Resources;I[Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "(Landroid/content/Context;I[Ljava/lang/String;)Ljava/lang/String;", "profile-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProfileGlueTextUtilsKt {
    @NotNull
    public static final String asProfileGlueText(@Nullable String str) {
        return ProfileGlueTextUtil.asGlueText(str);
    }

    @NotNull
    public static final String asProfileGlueTextFormatted(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return ProfileGlueTextUtil.asGlueTextFormatted(str, Arrays.copyOf(objArr, objArr.length));
    }

    @NotNull
    public static final String replacePlaceholdersSequential(@NotNull String str, @NotNull final String... strArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "formatArgs");
        final Ref.IntRef intRef = new Ref.IntRef();
        return new Regex("\\{\\{(.*?)\\}\\}").replace(str, new Function1() { // from class: com.disney.wdpro.profile_ui.utils.k
            public final Object invoke(Object obj) {
                return ProfileGlueTextUtilsKt.replacePlaceholdersSequential$lambda$0(strArr, intRef, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence replacePlaceholdersSequential$lambda$0(String[] strArr, Ref.IntRef intRef, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        int i = intRef.element;
        intRef.element = i + 1;
        String str = (String) ArraysKt.getOrNull(strArr, i);
        return str != null ? str : matchResult.getValue();
    }

    @NotNull
    public static final String resolveGlueTextFromRes(@Nullable Resources resources, int i, @NotNull String... strArr) {
        Intrinsics.checkNotNullParameter(strArr, "formatArgs");
        String string = null;
        if (Intrinsics.areEqual(resources != null ? resources.getResourceTypeName(i) : null, "array")) {
            string = asProfileGlueText(resources.getStringArray(i), (String[]) Arrays.copyOf(strArr, strArr.length));
        } else if (resources != null) {
            string = resources.getString(i, strArr);
        }
        return string == null ? "" : string;
    }

    private static final String toFormatted(String str, String... strArr) {
        if (str != null) {
            if (!(strArr.length == 0)) {
                Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
        } else {
            str = null;
        }
        return str == null ? "" : str;
    }

    @Nullable
    public static final String asProfileGlueText(@Nullable String[] strArr, @NotNull String... strArr2) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(strArr2, "formatArgs");
        try {
            GlueTextDataMap glueTextDataMapE = com.disney.wdpro.commons.repository.b.Companion.e();
            String str3 = strArr != null ? (String) ArraysKt.firstOrNull(strArr) : null;
            if (glueTextDataMapE != null) {
                return replacePlaceholdersSequential(m.b(str3, glueTextDataMapE), (String[]) Arrays.copyOf(strArr2, strArr2.length));
            }
            if (strArr == null || (str2 = (String) ArraysKt.lastOrNull(strArr)) == null) {
                return null;
            }
            return toFormatted(str2, (String[]) Arrays.copyOf(strArr2, strArr2.length));
        } catch (Throwable unused) {
            if (strArr == null || (str = (String) ArraysKt.lastOrNull(strArr)) == null) {
                return null;
            }
            return toFormatted(str, (String[]) Arrays.copyOf(strArr2, strArr2.length));
        }
    }

    @NotNull
    public static final String resolveGlueTextFromRes(@Nullable Context context, int i, @NotNull String... strArr) {
        Resources resources;
        Intrinsics.checkNotNullParameter(strArr, "formatArgs");
        String strResolveGlueTextFromRes = (context == null || (resources = context.getResources()) == null) ? null : resolveGlueTextFromRes(resources, i, (String[]) Arrays.copyOf(strArr, strArr.length));
        return strResolveGlueTextFromRes == null ? "" : strResolveGlueTextFromRes;
    }
}
