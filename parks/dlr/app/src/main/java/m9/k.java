package m9;

import androidx.collection.b0;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"m9/l", "m9/m"}, d2 = {}, k = 4, mv = {2, 1, 0}, xi = 48)
public final class k {
    public static final <K, V> void a(@NotNull androidx.collection.a<K, V> aVar, boolean z, @NotNull Function1<? super androidx.collection.a<K, V>, Unit> function1) {
        m.a(aVar, z, function1);
    }

    public static final <K, V> void b(@NotNull HashMap<K, V> map, boolean z, @NotNull Function1<? super HashMap<K, V>, Unit> function1) {
        m.b(map, z, function1);
    }

    public static final <V> void c(@NotNull b0<V> b0Var, boolean z, @NotNull Function1<? super b0<V>, Unit> function1) {
        l.a(b0Var, z, function1);
    }
}
