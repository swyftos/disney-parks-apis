package jh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H§@¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H§@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00028\u0000H§@¢\u0006\u0004\b\u000b\u0010\u0006¨\u0006\f"}, d2 = {"Ljh0/k;", "T", "", "obj", "", "b", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "c", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface k<T> {
    @Nullable
    Object a(@NotNull List<? extends T> list, @NotNull Continuation<? super List<Long>> continuation);

    @Nullable
    Object b(T t, @NotNull Continuation<? super Long> continuation);

    @Nullable
    Object c(T t, @NotNull Continuation<? super Integer> continuation);
}
