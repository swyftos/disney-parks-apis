package cl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\f"}, d2 = {"Lcl/d;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Lcl/i;", "provider", C4Constants.LogDomain.DEFAULT, "a", "(Lcl/i;)V", "b", "()Lcl/i;", "Lcl/i;", "native_map_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class d {

    @NotNull
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private static volatile i provider;

    private d() {
    }

    public final void a(@NotNull i provider2) {
        Intrinsics.checkNotNullParameter(provider2, "provider");
        provider = provider2;
    }

    @Nullable
    public final i b() {
        return provider;
    }
}
