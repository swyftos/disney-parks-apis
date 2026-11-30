package androidx.coroutines;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q9.d;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/room/w;", ResidentOffersDataFactory.EMPTY_STRING, "sql", ResidentOffersDataFactory.EMPTY_STRING, "b", "(Landroidx/room/w;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class c1 {
    @Nullable
    public static final Object b(@NotNull w wVar, @NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objB = wVar.b(str, new Function1() { // from class: androidx.room.b1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(c1.c((d) obj));
            }
        }, continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean c(d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        return dVar.A0();
    }
}
