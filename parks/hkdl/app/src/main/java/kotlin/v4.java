package kotlin;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.SourceDebugExtension;
import y1.m;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lb1/u4;", "string", "", "a", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStrings.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,41:1\n75#2:42\n75#2:43\n*S KotlinDebug\n*F\n+ 1 Strings.android.kt\nandroidx/compose/material/Strings_androidKt\n*L\n27#1:42\n28#1:43\n*E\n"})
public final class v4 {
    public static final String a(int i6, Composer composer, int i7) {
        String string;
        if (d.P()) {
            d.Y(-726638443, i7, -1, "androidx.compose.material.getString (Strings.android.kt:25)");
        }
        composer.p(AndroidCompositionLocals_androidKt.f());
        Resources resources = ((Context) composer.p(AndroidCompositionLocals_androidKt.g())).getResources();
        u4.Companion companion = u4.INSTANCE;
        if (u4.j(i6, companion.e())) {
            string = resources.getString(m.f23805h);
        } else if (u4.j(i6, companion.a())) {
            string = resources.getString(m.f23798a);
        } else if (u4.j(i6, companion.b())) {
            string = resources.getString(m.f23799b);
        } else if (u4.j(i6, companion.c())) {
            string = resources.getString(m.f23800c);
        } else if (u4.j(i6, companion.d())) {
            string = resources.getString(m.f23802e);
        } else if (u4.j(i6, companion.g())) {
            string = resources.getString(m.f23808k);
        } else if (u4.j(i6, companion.f())) {
            string = resources.getString(m.f23807j);
        } else {
            string = u4.j(i6, companion.h()) ? resources.getString(g3.f9204a) : "";
        }
        if (d.P()) {
            d.X();
        }
        return string;
    }
}
