package androidx.view;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.i1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H¦@¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/n0;", "T", ResidentOffersDataFactory.EMPTY_STRING, "value", ResidentOffersDataFactory.EMPTY_STRING, "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/m0;", "source", "Lkotlinx/coroutines/i1;", "a", "(Landroidx/lifecycle/m0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-livedata"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface n0<T> {
    @Nullable
    Object a(@NotNull m0<T> m0Var, @NotNull Continuation<? super i1> continuation);

    @Nullable
    Object emit(T t, @NotNull Continuation<? super Unit> continuation);
}
