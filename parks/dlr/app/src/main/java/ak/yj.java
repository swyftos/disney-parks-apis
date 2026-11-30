package ak;

import android.view.View;
import android.widget.EditText;
import java.util.HashMap;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class yj {

    @NotNull
    public final dj.d a;

    @NotNull
    public final WeakHashMap<View, Boolean> b;

    @NotNull
    public final Set<a> c;

    @NotNull
    public final HashMap d;

    public static final class a {

        @NotNull
        public final Class<?> a;
        public final boolean b;

        public a(@NotNull Class<?> cls, boolean z) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            this.a = cls;
            this.b = z;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !Intrinsics.areEqual(a.class, obj.getClass())) {
                return false;
            }
            return Intrinsics.areEqual(this.a, ((a) obj).a);
        }

        public final int hashCode() {
            return this.a.hashCode();
        }
    }

    public yj(@NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
        this.b = new WeakHashMap<>();
        this.c = SetsKt.mutableSetOf(new a[]{new a(EditText.class, true)});
        this.d = new HashMap();
    }
}
