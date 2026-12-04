package S;

import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: ArraySet.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a1\u0010\b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\n\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"E", "LS/b;", "", "hash", "b", "(LS/b;I)I", "", "key", "c", "(LS/b;Ljava/lang/Object;I)I", "d", "(LS/b;)I", "size", "Lza/G;", "a", "(LS/b;I)V", "collection"}, k = 2, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class d {
    public static final <E> void a(b<E> bVar, int i5) {
        t.f(bVar, "<this>");
        bVar.r(new int[i5]);
        bVar.n(new Object[i5]);
    }

    public static final <E> int b(b<E> bVar, int i5) {
        t.f(bVar, "<this>");
        try {
            return T.a.a(bVar.getHashes(), bVar.i(), i5);
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final <E> int c(b<E> bVar, Object obj, int i5) {
        t.f(bVar, "<this>");
        int i6 = bVar.i();
        if (i6 == 0) {
            return -1;
        }
        int iB = b(bVar, i5);
        if (iB < 0 || t.a(obj, bVar.getArray()[iB])) {
            return iB;
        }
        int i7 = iB + 1;
        while (i7 < i6 && bVar.getHashes()[i7] == i5) {
            if (t.a(obj, bVar.getArray()[i7])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iB - 1; i8 >= 0 && bVar.getHashes()[i8] == i5; i8--) {
            if (t.a(obj, bVar.getArray()[i8])) {
                return i8;
            }
        }
        return ~i7;
    }

    public static final <E> int d(b<E> bVar) {
        t.f(bVar, "<this>");
        return c(bVar, null, 0);
    }
}
