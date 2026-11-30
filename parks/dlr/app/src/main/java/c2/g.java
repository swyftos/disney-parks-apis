package c2;

import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lc2/g;", "Lc2/s;", "", "", "androidAutofillHints", "<init>", "(Ljava/util/Set;)V", "b", "Ljava/util/Set;", "a", "()Ljava/util/Set;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class g implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Set<String> androidAutofillHints;

    public g(@NotNull Set<String> set) {
        this.androidAutofillHints = set;
    }

    @NotNull
    public final Set<String> a() {
        return this.androidAutofillHints;
    }
}
