package gl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gl.j, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lgl/j;", C4Constants.LogDomain.DEFAULT, "Lgl/e;", "navigationBar", "<init>", "(Lgl/e;)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Lgl/e;", "getNavigationBar", "()Lgl/e;", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VistaTheme {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @Nullable
    private final NavigationBarTheme navigationBar;

    public VistaTheme(@Nullable NavigationBarTheme navigationBarTheme) {
        this.navigationBar = navigationBarTheme;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof VistaTheme) && Intrinsics.areEqual(this.navigationBar, ((VistaTheme) other).navigationBar);
    }

    public int hashCode() {
        NavigationBarTheme navigationBarTheme = this.navigationBar;
        if (navigationBarTheme == null) {
            return 0;
        }
        return navigationBarTheme.hashCode();
    }

    @NotNull
    public String toString() {
        return "VistaTheme(navigationBar=" + this.navigationBar + ")";
    }
}
