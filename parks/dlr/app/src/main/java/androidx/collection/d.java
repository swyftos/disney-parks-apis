package androidx.collection;

import androidx.core.app.NotificationCompat;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"E", "Landroidx/collection/b;", "", "hash", "b", "(Landroidx/collection/b;I)I", "", "key", "c", "(Landroidx/collection/b;Ljava/lang/Object;I)I", "d", "(Landroidx/collection/b;)I", "size", "", "a", "(Landroidx/collection/b;I)V", "collection"}, k = 2, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
public final class d {
    public static final <E> void a(@NotNull b<E> bVar, int i6) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        bVar.l(new int[i6]);
        bVar.k(new Object[i6]);
    }

    public static final <E> int b(@NotNull b<E> bVar, int i6) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        try {
            return y.a.a(bVar.getHashes(), bVar.i(), i6);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> int c(@NotNull b<E> bVar, @Nullable Object obj, int i6) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        int i7 = bVar.i();
        if (i7 == 0) {
            return -1;
        }
        int iB = b(bVar, i6);
        if (iB < 0 || Intrinsics.areEqual(obj, bVar.getArray()[iB])) {
            return iB;
        }
        int i8 = iB + 1;
        while (i8 < i7 && bVar.getHashes()[i8] == i6) {
            if (Intrinsics.areEqual(obj, bVar.getArray()[i8])) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iB - 1; i9 >= 0 && bVar.getHashes()[i9] == i6; i9--) {
            if (Intrinsics.areEqual(obj, bVar.getArray()[i9])) {
                return i9;
            }
        }
        return ~i8;
    }

    public static final <E> int d(@NotNull b<E> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
