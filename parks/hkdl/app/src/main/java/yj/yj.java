package yj;

import android.view.View;
import android.widget.EditText;
import java.util.HashMap;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class yj {
    public final bj.d a;
    public final WeakHashMap<View, Boolean> b;
    public final Set<a> c;
    public final HashMap d;

    public static final class a {
        public final Class<?> a;
        public final boolean b;

        public a(Class<?> cls, boolean z) {
            Intrinsics.checkNotNullParameter(cls, "clazz");
            this.a = cls;
            this.b = z;
        }

        public final boolean equals(Object obj) {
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

    public yj(bj.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = dVar;
        this.b = new WeakHashMap<>();
        this.c = SetsKt.mutableSetOf(new a[]{new a(EditText.class, true)});
        this.d = new HashMap();
    }
}
