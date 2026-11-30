package p005k0;

import androidx.collection.g1;
import androidx.collection.t0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00050\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lk0/o1;", "", "<init>", "()V", "contentType", "Lk0/c;", "a", "(Ljava/lang/Object;)Lk0/c;", "Landroidx/collection/t0;", "Landroidx/collection/t0;", "averagesByContentType", "b", "Ljava/lang/Object;", "lastUsedContentType", "c", "Lk0/c;", "lastUsedAverage", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n+ 2 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,982:1\n683#2:983\n1#3:984\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchMetrics\n*L\n357#1:983\n357#1:984\n*E\n"})
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t0<Object, c> averagesByContentType = g1.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Object lastUsedContentType;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private c lastUsedAverage;

    @NotNull
    public final c a(@Nullable Object contentType) {
        c cVar = this.lastUsedAverage;
        if (this.lastUsedContentType == contentType && cVar != null) {
            return cVar;
        }
        t0<Object, c> t0Var = this.averagesByContentType;
        c cVarE = t0Var.e(contentType);
        if (cVarE == null) {
            cVarE = new c();
            t0Var.x(contentType, cVarE);
        }
        c cVar2 = cVarE;
        this.lastUsedContentType = contentType;
        this.lastUsedAverage = cVar2;
        return cVar2;
    }
}
