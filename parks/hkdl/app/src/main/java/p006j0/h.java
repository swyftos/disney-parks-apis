package p006j0;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.c;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "Lm1/c;", "Lj0/g$a;", "", "itemIndex", "b", "(Lm1/c;I)I", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIntervalList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/IntervalListKt\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,204:1\n44#2:205\n472#2:206\n472#2:207\n*S KotlinDebug\n*F\n+ 1 IntervalList.kt\nandroidx/compose/foundation/lazy/layout/IntervalListKt\n*L\n180#1:205\n185#1:206\n194#1:207\n*E\n"})
public final class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> int b(c<g.a<T>> cVar, int i6) {
        int size = cVar.getSize() - 1;
        int i7 = 0;
        while (i7 < size) {
            int i8 = ((size - i7) / 2) + i7;
            int startIndex = cVar.content[i8].getStartIndex();
            if (startIndex != i6) {
                if (startIndex < i6) {
                    i7 = i8 + 1;
                    if (i6 < cVar.content[i7].getStartIndex()) {
                    }
                } else {
                    size = i8 - 1;
                }
            }
            return i8;
        }
        return i7;
    }
}
