package h1;

import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/s3$a;", "Landroidx/compose/foundation/layout/s3;", "a", "(Landroidx/compose/foundation/layout/s3$a;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/s3;", "systemBarsForVisualComponents", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c2 {
    @JvmName(name = "getSystemBarsForVisualComponents")
    public static final s3 a(s3.Companion companion, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2011811170, i6, -1, "androidx.compose.material3.internal.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:25)");
        }
        int i7 = i6 & 14;
        s3 s3VarK = v3.k(a4.f(companion, composer, i7), a4.b(companion, composer, i7));
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return s3VarK;
    }
}
