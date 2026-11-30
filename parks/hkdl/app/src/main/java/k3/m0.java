package k3;

import android.content.Context;
import android.os.Build;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lk3/c0;", "Lu3/d;", "density", "", "weightAdjustment", "", "e", "(Lk3/c0;Lu3/d;I)Ljava/lang/String;", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)I", "d", "(Lk3/c0;Landroid/content/Context;)Ljava/lang/String;", "", "b", "(F)F", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformFontVariationSettings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,130:1\n71#2,5:131\n*S KotlinDebug\n*F\n+ 1 PlatformFontVariationSettings.android.kt\nandroidx/compose/ui/text/font/PlatformFontVariationSettings_androidKt\n*L\n41#1:131,5\n*E\n"})
public final class m0 {
    private static final float b(float f6) {
        return RangesKt.coerceIn(f6, 1.0f, 1000.0f);
    }

    public static final int c(Context context) {
        if (context == null || Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) {
            return 0;
        }
        return context.getResources().getConfiguration().fontWeightAdjustment;
    }

    public static final String d(c0 c0Var, Context context) {
        return e(c0Var, u3.a.a(context), c(context));
    }

    public static final String e(c0 c0Var, final u3.d dVar, int i6) {
        boolean z6;
        float fA;
        if (i6 == 0) {
            return w3.b.e(c0Var.a(), null, null, null, 0, null, new Function1() { // from class: k3.l0
                public final Object invoke(Object obj) {
                    return m0.f(dVar, (b0) obj);
                }
            }, 31, null);
        }
        List<b0> listA = c0Var.a();
        int size = listA.size();
        int i7 = 0;
        String str = "";
        boolean z7 = false;
        while (i7 < size) {
            b0 b0Var = listA.get(i7);
            if (Intrinsics.areEqual(b0Var.b(), "wght")) {
                fA = b(b0Var.a(dVar) + i6);
                z6 = true;
            } else {
                z6 = z7;
                fA = b0Var.a(dVar);
            }
            if (i7 != 0) {
                str = str + ',';
            }
            str = str + '\'' + b0Var.b() + "' " + fA;
            i7++;
            z7 = z6;
        }
        if (z7) {
            return str;
        }
        float fB = b(i6 + 400.0f);
        if (!c0Var.a().isEmpty()) {
            str = str + ',';
        }
        return str + "'wght' " + fB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence f(u3.d dVar, b0 b0Var) {
        return '\'' + b0Var.b() + "' " + b0Var.a(dVar);
    }
}
