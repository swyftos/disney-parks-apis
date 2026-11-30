package k5;

import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\u0005\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u0005\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\u0005\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000e\u0010\u0005\u001a#\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\u000f0\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0010\u0010\u0005\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0005¨\u0006\u0013"}, d2 = {"", "name", "Lk5/f$a;", "", "e", "(Ljava/lang/String;)Lk5/f$a;", "", "c", "g", "", "a", "", "d", "", "f", "", "h", "", "b", "datastore-preferences-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PreferencesKeys")
public final class i {
    @JvmName(name = "booleanKey")
    @NotNull
    public static final f.a<Boolean> a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "byteArrayKey")
    @NotNull
    public static final f.a<byte[]> b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "doubleKey")
    @NotNull
    public static final f.a<Double> c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "floatKey")
    @NotNull
    public static final f.a<Float> d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "intKey")
    @NotNull
    public static final f.a<Integer> e(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "longKey")
    @NotNull
    public static final f.a<Long> f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "stringKey")
    @NotNull
    public static final f.a<String> g(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }

    @JvmName(name = "stringSetKey")
    @NotNull
    public static final f.a<Set<String>> h(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return new f.a<>(str);
    }
}
