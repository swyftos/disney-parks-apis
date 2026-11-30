package com.disney.wdpro.family_and_friends_ui.util;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import com.disney.wdpro.commons.utils.m;
import com.disney.wdpro.facility.localization.GlueTextDataMap;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.MatchResult;
import p000kotlin.text.Regex;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a+\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0002\u0010\u0004\u001a5\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0002\u0010\n\u001a-\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0002\u0010\f\u001a/\u0010\r\u001a\u00020\u0001*\u0004\u0018\u00010\u000e2\b\b\u0001\u0010\u0007\u001a\u00020\b2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0002\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0002\"\u00020\u0001¢\u0006\u0002\u0010\u0011\u001a\n\u0010\u0012\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0013"}, d2 = {"asProfileGlueText", "", "", "values", "([Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "resolveGlueTextForPluralsRes", "Landroid/content/res/Resources;", "resId", "", "quantity", "(Landroid/content/res/Resources;II[Ljava/lang/String;)Ljava/lang/String;", "resolveGlueTextForRes", "(Landroid/content/res/Resources;I[Ljava/lang/String;)Ljava/lang/String;", "resolveGlueTextFromRes", "Landroid/content/Context;", "(Landroid/content/Context;I[Ljava/lang/String;)Ljava/lang/String;", "replacePlaceholdersSequential", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "asRequiredLabel", "family-and-friends-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ProfileGlueTextUtilsKt {
    @NotNull
    public static final String asProfileGlueText(@Nullable String[] strArr, @NotNull String... strArr2) {
        Intrinsics.checkNotNullParameter(strArr2, "values");
        String str = strArr != null ? (String) ArraysKt.firstOrNull(strArr) : null;
        if (str == null) {
            str = "";
        }
        String str2 = strArr != null ? (String) ArraysKt.lastOrNull(strArr) : null;
        String str3 = str2 != null ? str2 : "";
        try {
            GlueTextDataMap glueTextDataMapE = com.disney.wdpro.commons.repository.b.Companion.e();
            if (glueTextDataMapE == null) {
                return asProfileGlueText$fallbackText(str, str3, strArr2, "profile model is null");
            }
            if (StringsKt.isBlank(str)) {
                return asProfileGlueText$fallbackText(str, str3, strArr2, "key is blank");
            }
            String strB = m.b(str, glueTextDataMapE);
            if (!StringsKt.isBlank(strB) && !Intrinsics.areEqual(strB, str)) {
                return asProfileGlueText$applyValues(strArr2, str, strB);
            }
            return asProfileGlueText$fallbackText(str, str3, strArr2, "resolved value is blank or unresolved");
        } catch (Throwable unused) {
            return asProfileGlueText$fallbackText(str, str3, strArr2, "exception while resolving");
        }
    }

    private static final String asProfileGlueText$applyValues(String[] strArr, String str, String str2) {
        if (strArr.length == 0) {
            return str2;
        }
        try {
            String strReplacePlaceholdersSequential = replacePlaceholdersSequential(str2, (String[]) Arrays.copyOf(strArr, strArr.length));
            Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
            String str3 = String.format(strReplacePlaceholdersSequential, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        } catch (Throwable unused) {
            return replacePlaceholdersSequential(str2, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
    }

    private static final String asProfileGlueText$fallbackText(String str, String str2, String[] strArr, String str3) {
        return asProfileGlueText$applyValues(strArr, str, str2);
    }

    @NotNull
    public static final String asRequiredLabel(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt.isBlank(str) || StringsKt.endsWith$default(str, ComposeSessionReplayConstants.Masking.MASK_CHARACTER, false, 2, (Object) null)) {
            return str;
        }
        return str + ComposeSessionReplayConstants.Masking.MASK_CHARACTER;
    }

    @NotNull
    public static final String replacePlaceholdersSequential(@NotNull String str, @NotNull final String... strArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "values");
        Regex regex = new Regex("\\{\\{(.*?)\\}\\}");
        final Ref.IntRef intRef = new Ref.IntRef();
        return regex.replace(str, new Function1() { // from class: com.disney.wdpro.family_and_friends_ui.util.a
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

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    @NotNull
    public static final String resolveGlueTextForPluralsRes(@Nullable Resources resources, int i, int i2, @NotNull String... strArr) {
        String quantityString;
        String quantityString2;
        Intrinsics.checkNotNullParameter(strArr, "values");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        if (Intrinsics.areEqual(resources != null ? resources.getResourceTypeName(i) : null, "array")) {
            TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i);
            GlueTextDataMap glueTextDataMapE = com.disney.wdpro.commons.repository.b.Companion.e();
            if (glueTextDataMapE != null) {
                String quantityString3 = resources.getQuantityString(typedArrayObtainTypedArray.getResourceId(0, 0), i2);
                Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
                quantityString2 = replacePlaceholdersSequential(m.b(quantityString3, glueTextDataMapE), (String[]) Arrays.copyOf(strArr, strArr.length));
                if (quantityString2 == null) {
                    quantityString2 = resources.getQuantityString(typedArrayObtainTypedArray.getResourceId(1, 0), i2, Arrays.copyOf(strArr, strArr.length));
                    Intrinsics.checkNotNullExpressionValue(quantityString2, "run(...)");
                }
            } else {
                quantityString2 = resources.getQuantityString(typedArrayObtainTypedArray.getResourceId(1, 0), i2, Arrays.copyOf(strArr, strArr.length));
                Intrinsics.checkNotNullExpressionValue(quantityString2, "run(...)");
            }
            objectRef.element = quantityString2;
            typedArrayObtainTypedArray.recycle();
        } else {
            if (resources != null && (quantityString = resources.getQuantityString(i, i2, Arrays.copyOf(strArr, strArr.length))) != null) {
                str = quantityString;
            }
            objectRef.element = str;
        }
        return (String) objectRef.element;
    }

    @NotNull
    public static final String resolveGlueTextForRes(@Nullable Resources resources, int i, @NotNull String... strArr) {
        String string;
        Intrinsics.checkNotNullParameter(strArr, "values");
        if (Intrinsics.areEqual(resources != null ? resources.getResourceTypeName(i) : null, "array")) {
            return asProfileGlueText(resources.getStringArray(i), (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        return (resources == null || (string = resources.getString(i, Arrays.copyOf(strArr, strArr.length))) == null) ? "" : string;
    }

    @NotNull
    public static final String resolveGlueTextFromRes(@Nullable Context context, int i, @NotNull String... strArr) {
        Resources resources;
        String strResolveGlueTextForRes;
        Intrinsics.checkNotNullParameter(strArr, "values");
        return (context == null || (resources = context.getResources()) == null || (strResolveGlueTextForRes = resolveGlueTextForRes(resources, i, (String[]) Arrays.copyOf(strArr, strArr.length))) == null) ? "" : strResolveGlueTextForRes;
    }
}
