package p002ub;

import apptentive.com.android.feedback.Apptentive;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import okio.f;
import okio.g0;
import okio.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H¦@¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH¦@¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Lub/r;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "Lokio/f;", "sink", "", "e", "(Lokio/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/k;", "fileSystem", "Lokio/g0;", "path", "G1", "(Lokio/k;Lokio/g0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coil-network-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
public interface r extends AutoCloseable {
    @Nullable
    Object G1(@NotNull k kVar, @NotNull g0 g0Var, @NotNull Continuation<? super Unit> continuation);

    @Nullable
    Object e(@NotNull f fVar, @NotNull Continuation<? super Unit> continuation);
}
