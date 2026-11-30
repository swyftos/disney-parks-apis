package l9;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000e¨\u0006\u000f"}, d2 = {"Ll9/n;", "Lr9/d$c;", "delegate", "Ll9/b;", "autoCloser", "<init>", "(Lr9/d$c;Ll9/b;)V", "Lr9/d$b;", "configuration", "Ll9/i;", "b", "(Lr9/d$b;)Ll9/i;", "a", "Lr9/d$c;", "Ll9/b;", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class n implements r9.d.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final r9.d.c delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final b autoCloser;

    public n(@NotNull r9.d.c cVar, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(cVar, "delegate");
        Intrinsics.checkNotNullParameter(bVar, "autoCloser");
        this.delegate = cVar;
        this.autoCloser = bVar;
    }

    @Override // r9.d.c
    @NotNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i a(@NotNull r9.d.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new i(this.delegate.a(configuration), this.autoCloser);
    }
}
