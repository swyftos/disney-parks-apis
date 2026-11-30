package j1;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00022\u0016\u0010\u0007\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00060\u0005\"\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lj1/a2;", "string", "", "b", "(ILn1/m;I)Ljava/lang/String;", "", "", "formatArgs", "c", "(I[Ljava/lang/Object;Ln1/m;I)Ljava/lang/String;", "a", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material3/internal/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,273:1\n75#2:274\n75#2:275\n75#2:276\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material3/internal/Strings_androidKt\n*L\n32#1:274\n33#1:275\n42#1:276\n*E\n"})
public final class b2 {
    @NotNull
    public static final String a(@NotNull String str, @NotNull Object... objArr) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @NotNull
    public static final String b(int i6, @Nullable p008n1.m mVar, int i7) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-907677715, i7, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:30)");
        }
        mVar.l(AndroidCompositionLocals_androidKt.f());
        String string = ((Context) mVar.l(AndroidCompositionLocals_androidKt.g())).getResources().getString(i6);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return string;
    }

    @NotNull
    public static final String c(int i6, @NotNull Object[] objArr, @Nullable p008n1.m mVar, int i7) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1427268608, i7, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:38)");
        }
        String strB = b(i6, mVar, i7 & 14);
        Locale localeC = t4.g.a((Configuration) mVar.l(AndroidCompositionLocals_androidKt.f())).c(0);
        if (localeC == null) {
            localeC = Locale.getDefault();
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str = String.format(localeC, strB, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return str;
    }
}
