package cl;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: cl.a, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcl/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "interactive", C4Constants.LogDomain.DEFAULT, "Lcl/b;", "pins", "<init>", "(ZLjava/util/List;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getInteractive", "()Z", "b", "Ljava/util/List;", "()Ljava/util/List;", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class NativeMapConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean interactive;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<NativeMapPin> pins;

    public NativeMapConfig(boolean z, @NotNull List<NativeMapPin> list) {
        Intrinsics.checkNotNullParameter(list, "pins");
        this.interactive = z;
        this.pins = list;
    }

    @NotNull
    public final List<NativeMapPin> a() {
        return this.pins;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeMapConfig)) {
            return false;
        }
        NativeMapConfig nativeMapConfig = (NativeMapConfig) other;
        return this.interactive == nativeMapConfig.interactive && Intrinsics.areEqual(this.pins, nativeMapConfig.pins);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.interactive) * 31) + this.pins.hashCode();
    }

    @NotNull
    public String toString() {
        return "NativeMapConfig(interactive=" + this.interactive + ", pins=" + this.pins + ")";
    }
}
