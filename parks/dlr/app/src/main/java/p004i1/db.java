package p004i1;

import androidx.compose.foundation.layout.u3;
import j1.c2;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Li1/db;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/u3;", "a", "(Ln1/m;I)Landroidx/compose/foundation/layout/u3;", "contentWindowInsets", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class db {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final db f13051a = new db();

    private db() {
    }

    @JvmName(name = "getContentWindowInsets")
    @NotNull
    public final u3 a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(757124140, i6, -1, "androidx.compose.material3.ScaffoldDefaults.<get-contentWindowInsets> (Scaffold.kt:301)");
        }
        u3 u3VarA = c2.a(u3.INSTANCE, mVar, 6);
        if (w.P()) {
            w.X();
        }
        return u3VarA;
    }
}
