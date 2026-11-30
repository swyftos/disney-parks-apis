package ak;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension({"SMAP\nBaseProfiler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseProfiler.kt\ncom/contentsquare/android/internal/features/profiler/BaseProfiler\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n361#2,7:107\n766#3:114\n857#3,2:115\n1549#3:117\n1620#3,3:118\n*S KotlinDebug\n*F\n+ 1 BaseProfiler.kt\ncom/contentsquare/android/internal/features/profiler/BaseProfiler\n*L\n38#1:107,7\n52#1:114\n52#1:115,2\n52#1:117\n52#1:118,3\n*E\n"})
public abstract class h4<T> {

    @NotNull
    public final gj.t a;
    public final int b;

    @NotNull
    public final LinkedHashMap c;

    @NotNull
    public final LinkedHashSet d;
    public boolean e;

    public static final class a<V> {
        public final long a;
        public final Long b;

        public a(long j, Long l) {
            this.a = j;
            this.b = l;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && Intrinsics.areEqual(this.b, aVar.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (Long.hashCode(this.a) * 31);
        }

        @NotNull
        public final String toString() {
            return "ValueEntry(timestamp=" + this.a + ", value=" + this.b + ')';
        }
    }

    public h4(int i) {
        gj.t tVar = new gj.t();
        Intrinsics.checkNotNullParameter(tVar, "systemInstantiable");
        this.a = tVar;
        this.b = 50;
        this.c = new LinkedHashMap();
        this.d = new LinkedHashSet();
    }

    public final synchronized void a(T t) {
        this.d.remove(t);
    }

    public final synchronized boolean b() {
        return this.d.contains(com.contentsquare.android.internal.features.sessionreplay.a.b.ANDROID_VIEW_TO_VIEW_LIGHT_PROCESS);
    }
}
