package n3;

import android.content.Context;
import android.os.Build;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Ln3/d0;", "Lx3/d;", "density", "", "weightAdjustment", "", "e", "(Ln3/d0;Lx3/d;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)I", "d", "(Ln3/d0;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformFontVariationSettings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,130:1\n71#2,5:131\n*S KotlinDebug\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n*L\n41#1:131,5\n*E\n"})
public final class n0 {
    private static final float b(float f6) {
        return RangesKt.coerceIn(f6, 1.0f, 1000.0f);
    }

    public static final int c(@Nullable Context context) {
        if (context == null || Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) {
            return 0;
        }
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }

    @NotNull
    public static final String d(@NotNull d0 d0Var, @NotNull Context context) {
        return e(d0Var, x3.a.a(context), c(context));
    }

    @NotNull
    public static final String e(@NotNull d0 d0Var, @NotNull final x3.d dVar, int i6) {
        boolean z5;
        float fA;
        if (i6 == 0) {
            return z3.b.e(d0Var.a(), null, null, null, 0, null, new Function1() { // from class: n3.m0
                public final Object invoke(Object obj) {
                    return n0.f(dVar, (c0) obj);
                }
            }, 31, null);
        }
        List<c0> listA = d0Var.a();
        int size = listA.size();
        int i7 = 0;
        String str = "";
        boolean z6 = false;
        while (i7 < size) {
            c0 c0Var = listA.get(i7);
            if (Intrinsics.areEqual(c0Var.b(), "wght")) {
                fA = b(c0Var.a(dVar) + i6);
                z5 = true;
            } else {
                z5 = z6;
                fA = c0Var.a(dVar);
            }
            if (i7 != 0) {
                str = str + ',';
            }
            str = str + '\'' + c0Var.b() + "' " + fA;
            i7++;
            z6 = z5;
        }
        if (z6) {
            return str;
        }
        float fB = b(i6 + 400.0f);
        if (!d0Var.a().isEmpty()) {
            str = str + ',';
        }
        return str + "'wght' " + fB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(x3.d dVar, c0 c0Var) {
        return '\'' + c0Var.b() + "' " + c0Var.a(dVar);
    }
}
