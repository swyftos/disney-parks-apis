package ym0;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"E", "", "capacity", "Lym0/a;", "onBufferOverflow", "Lkotlin/Function1;", "", "onUndeliveredElement", "Lym0/g;", "a", "(ILym0/a;Lkotlin/jvm/functions/Function1;)Lym0/g;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    @NotNull
    public static final <E> g<E> a(int i, @NotNull a aVar, @Nullable Function1<? super E, Unit> function1) {
        if (i == -2) {
            return aVar == a.SUSPEND ? new e(g.INSTANCE.a(), function1) : new r(1, aVar, function1);
        }
        if (i == -1) {
            if (aVar == a.SUSPEND) {
                return new r(1, a.DROP_OLDEST, function1);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i == 0) {
            return aVar == a.SUSPEND ? new e(0, function1) : new r(1, aVar, function1);
        }
        if (i != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new e(i, function1) : new r(i, aVar, function1);
        }
        return new e(Integer.MAX_VALUE, function1);
    }

    public static /* synthetic */ g b(int i, a aVar, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        return a(i, aVar, function1);
    }
}
