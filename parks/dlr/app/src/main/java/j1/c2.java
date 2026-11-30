package j1;

import androidx.compose.foundation.layout.c4;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/foundation/layout/u3$a;", "Landroidx/compose/foundation/layout/u3;", "a", "(Landroidx/compose/foundation/layout/u3$a;Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "systemBarsForVisualComponents", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class c2 {
    @JvmName(name = "getSystemBarsForVisualComponents")
    @NotNull
    public static final u3 a(@NotNull u3.Companion companion, @Nullable p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(2011811170, i6, -1, "androidx.compose.material3.internal.<get-systemBarsForVisualComponents> (SystemBarsDefaultInsets.android.kt:25)");
        }
        int i7 = i6 & 14;
        u3 u3VarJ = x3.j(c4.g(companion, mVar, i7), c4.b(companion, mVar, i7));
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return u3VarJ;
    }
}
