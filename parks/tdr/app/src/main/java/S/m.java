package S;

import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: SparseArrayCompat.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a)\u0010\u0004\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"E", "LS/l;", "", "key", "c", "(LS/l;I)Ljava/lang/Object;", "Lza/G;", "d", "(LS/l;)V", "", "a", "Ljava/lang/Object;", "DELETED", "collection"}, k = 2, mv = {1, p123z0.e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f3938a = new Object();

    public static final <E> E c(l<E> lVar, int i5) {
        E e5;
        t.f(lVar, "<this>");
        int iA = T.a.a(lVar.f3935b, lVar.f3937d, i5);
        if (iA < 0 || (e5 = (E) lVar.f3936c[iA]) == f3938a) {
            return null;
        }
        return e5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <E> void d(l<E> lVar) {
        int i5 = lVar.f3937d;
        int[] iArr = lVar.f3935b;
        Object[] objArr = lVar.f3936c;
        int i6 = 0;
        for (int i7 = 0; i7 < i5; i7++) {
            Object obj = objArr[i7];
            if (obj != f3938a) {
                if (i7 != i6) {
                    iArr[i6] = iArr[i7];
                    objArr[i6] = obj;
                    objArr[i7] = null;
                }
                i6++;
            }
        }
        lVar.f3934a = false;
        lVar.f3937d = i6;
    }
}
