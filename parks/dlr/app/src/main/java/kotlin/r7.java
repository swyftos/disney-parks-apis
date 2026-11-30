package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lc1/q7;", "string", "", "a", "(ILn1/m;I)Ljava/lang/String;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,41:1\n75#2:42\n75#2:43\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:42\n28#1:43\n*E\n"})
public final class r7 {
    @NotNull
    public static final String a(int i6, @Nullable m mVar, int i7) {
        String string;
        if (w.P()) {
            w.Y(-726638443, i7, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
        }
        mVar.l(AndroidCompositionLocals_androidKt.f());
        Resources resources = ((Context) mVar.l(AndroidCompositionLocals_androidKt.g())).getResources();
        q7.Companion companion = q7.INSTANCE;
        if (q7.j(i6, companion.e())) {
            string = resources.getString(b2.m.f8433h);
        } else if (q7.j(i6, companion.a())) {
            string = resources.getString(b2.m.f8426a);
        } else if (q7.j(i6, companion.b())) {
            string = resources.getString(b2.m.f8427b);
        } else if (q7.j(i6, companion.c())) {
            string = resources.getString(b2.m.f8428c);
        } else if (q7.j(i6, companion.d())) {
            string = resources.getString(b2.m.f8430e);
        } else if (q7.j(i6, companion.g())) {
            string = resources.getString(b2.m.f8436k);
        } else if (q7.j(i6, companion.f())) {
            string = resources.getString(b2.m.f8435j);
        } else {
            string = q7.j(i6, companion.h()) ? resources.getString(b6.f8765a) : "";
        }
        if (w.P()) {
            w.X();
        }
        return string;
    }
}
