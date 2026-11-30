package okhttp3.internal.publicsuffix;

import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.g0;
import okio.k;
import okio.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/publicsuffix/ResourcePublicSuffixList;", "Lokhttp3/internal/publicsuffix/BasePublicSuffixList;", "Lokio/g0;", "path", "Lokio/k;", "fileSystem", "<init>", "(Lokio/g0;Lokio/k;)V", "Lokio/q0;", "listSource", "()Lokio/q0;", "Lokio/g0;", "getPath", "()Lokio/g0;", "Lokio/k;", "getFileSystem", "()Lokio/k;", "Companion", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ResourcePublicSuffixList extends BasePublicSuffixList {

    @JvmField
    @NotNull
    public static final g0 PUBLIC_SUFFIX_RESOURCE = g0.Companion.f(g0.INSTANCE, "okhttp3/internal/publicsuffix/" + PublicSuffixDatabase.class.getSimpleName() + ".list", false, 1, null);

    @NotNull
    private final k fileSystem;

    @NotNull
    private final g0 path;

    /* JADX WARN: Multi-variable type inference failed */
    public ResourcePublicSuffixList() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final k getFileSystem() {
        return this.fileSystem;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public q0 listSource() {
        return this.fileSystem.source(getPath());
    }

    public ResourcePublicSuffixList(@NotNull g0 g0Var, @NotNull k kVar) {
        Intrinsics.checkNotNullParameter(g0Var, "path");
        Intrinsics.checkNotNullParameter(kVar, "fileSystem");
        this.path = g0Var;
        this.fileSystem = kVar;
    }

    @Override // okhttp3.internal.publicsuffix.BasePublicSuffixList
    @NotNull
    public g0 getPath() {
        return this.path;
    }

    public /* synthetic */ ResourcePublicSuffixList(g0 g0Var, k kVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? PUBLIC_SUFFIX_RESOURCE : g0Var, (i & 2) != 0 ? k.RESOURCES : kVar);
    }
}
