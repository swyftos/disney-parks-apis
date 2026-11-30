package j50;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a-\u0010\u0003\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a7\u0010\t\u001a\u00020\u0001*\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000e\u001a\u00020\u0001*\u0004\u0018\u00010\r2\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0010\u001a\u00020\u0001*\u00020\u00012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000\"\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "", "values", "b", "([Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/res/Resources;", "", "resId", "quantity", "e", "(Landroid/content/res/Resources;II[Ljava/lang/String;)Ljava/lang/String;", "f", "(Landroid/content/res/Resources;I[Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "g", "(Landroid/content/Context;I[Ljava/lang/String;)Ljava/lang/String;", "c", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "profile-qr-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class b {
    @NotNull
    public static final String b(@Nullable String[] strArr, @NotNull String... strArr2) {
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(strArr2, "values");
        GlueTextDataMap glueTextDataMapE = com.disney.wdpro.commons.repository.b.Companion.e();
        if (strArr != null) {
            try {
                str2 = (String) ArraysKt.first(strArr);
            } catch (Throwable unused) {
                if (strArr == null || (str = (String) ArraysKt.last(strArr)) == null) {
                    return "";
                }
                Object[] objArrCopyOf = Arrays.copyOf(strArr2, strArr2.length);
                String str4 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                return str4;
            }
        } else {
            str2 = null;
        }
        if (glueTextDataMapE != null) {
            return c(m.b(str2, glueTextDataMapE), (String[]) Arrays.copyOf(strArr2, strArr2.length));
        }
        if (strArr == null || (str3 = (String) ArraysKt.lastOrNull(strArr)) == null) {
            str3 = "";
        }
        if (strArr2.length == 0) {
            return str3;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(strArr2, strArr2.length);
        String str5 = String.format(str3, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        return str5;
    }

    @NotNull
    public static final String c(@NotNull String str, @NotNull final String... strArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(strArr, "values");
        Regex regex = new Regex("\\{\\{(.*?)\\}\\}");
        final Ref.IntRef intRef = new Ref.IntRef();
        return regex.replace(str, new Function1() { // from class: j50.a
            public final Object invoke(Object obj) {
                return b.d(strArr, intRef, (MatchResult) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(String[] strArr, Ref.IntRef intRef, MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        int i = intRef.element;
        intRef.element = i + 1;
        String str = (String) ArraysKt.getOrNull(strArr, i);
        return str != null ? str : matchResult.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0049  */
    @NotNull
    public static final String e(@Nullable Resources resources, int i, int i2, @NotNull String... strArr) {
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
                quantityString2 = c(m.b(quantityString3, glueTextDataMapE), (String[]) Arrays.copyOf(strArr, strArr.length));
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
    public static final String f(@Nullable Resources resources, int i, @NotNull String... strArr) {
        String string;
        Intrinsics.checkNotNullParameter(strArr, "values");
        if (Intrinsics.areEqual(resources != null ? resources.getResourceTypeName(i) : null, "array")) {
            return b(resources.getStringArray(i), (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        return (resources == null || (string = resources.getString(i, strArr)) == null) ? "" : string;
    }

    @NotNull
    public static final String g(@Nullable Context context, int i, @NotNull String... strArr) {
        Resources resources;
        String strF;
        Intrinsics.checkNotNullParameter(strArr, "values");
        return (context == null || (resources = context.getResources()) == null || (strF = f(resources, i, (String[]) Arrays.copyOf(strArr, strArr.length))) == null) ? "" : strF;
    }
}
