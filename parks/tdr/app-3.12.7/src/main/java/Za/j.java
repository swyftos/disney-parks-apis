package Za;

import p144kotlin.Metadata;
import p337za.G;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"E", "", "capacity", "LZa/a;", "onBufferOverflow", "Lkotlin/Function1;", "Lza/G;", "onUndeliveredElement", "LZa/g;", "a", "(ILZa/a;LKa/l;)LZa/g;", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class j {
    public static final <E> g<E> a(int i10, a aVar, Ka.l<? super E, G> lVar) {
        if (i10 == -2) {
            return aVar == a.SUSPEND ? new e(g.INSTANCE.a(), lVar) : new p(1, aVar, lVar);
        }
        if (i10 == -1) {
            if (aVar == a.SUSPEND) {
                return new p(1, a.DROP_OLDEST, lVar);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return aVar == a.SUSPEND ? new e(0, lVar) : new p(1, aVar, lVar);
        }
        if (i10 != Integer.MAX_VALUE) {
            return aVar == a.SUSPEND ? new e(i10, lVar) : new p(i10, aVar, lVar);
        }
        return new e(Integer.MAX_VALUE, lVar);
    }

    public static /* synthetic */ g b(int i10, a aVar, Ka.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            lVar = null;
        }
        return a(i10, aVar, lVar);
    }
}
