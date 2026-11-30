package kj;

import ij.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.c;
import lj.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkj/b;", "Lij/f;", "Llj/e;", "urlProcessor", "Llj/a;", "eventCompressor", "Llj/c;", "encryptor", "<init>", "(Llj/e;Llj/a;Llj/c;)V", "Lwi/b;", "rawEvent", "a", "(Lwi/b;)Lwi/b;", "Llj/e;", "b", "Llj/a;", "c", "Llj/c;", "error-analysis_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final e urlProcessor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final lj.a eventCompressor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final c encryptor;

    public b(e eVar, lj.a aVar, c cVar) {
        Intrinsics.checkNotNullParameter(eVar, "urlProcessor");
        Intrinsics.checkNotNullParameter(aVar, "eventCompressor");
        Intrinsics.checkNotNullParameter(cVar, "encryptor");
        this.urlProcessor = eVar;
        this.eventCompressor = aVar;
        this.encryptor = cVar;
    }

    @Override // ij.f
    @Nullable
    public wi.b a(wi.b rawEvent) {
        Intrinsics.checkNotNullParameter(rawEvent, "rawEvent");
        if (rawEvent.getStatusCode() < 400) {
            return null;
        }
        return this.encryptor.a(this.eventCompressor.a(this.urlProcessor.a(rawEvent)));
    }
}
