package b0;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\u001a1\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\t\u001a'\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\f\u001a'\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a'\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"", "position", "popupLength", "windowLength", "", "closeAffinity", "b", "(IIIZ)I", "h", "(IIIZ)Z", "g", "e", "(IIZ)I", "d", "f", "a", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class m {
    private static final int a(int i6, int i7, boolean z6) {
        return f(i6, i7, !z6);
    }

    public static final int b(int i6, int i7, int i8, boolean z6) {
        if (i7 >= i8) {
            return f(i7, i8, z6);
        }
        if (g(i6, i7, i8, z6)) {
            return e(i6, i7, z6);
        }
        return h(i6, i7, i8, z6) ? d(i6, i7, z6) : a(i7, i8, z6);
    }

    public static /* synthetic */ int c(int i6, int i7, int i8, boolean z6, int i9, Object obj) {
        if ((i9 & 8) != 0) {
            z6 = true;
        }
        return b(i6, i7, i8, z6);
    }

    private static final int d(int i6, int i7, boolean z6) {
        return e(i6, i7, !z6);
    }

    private static final int e(int i6, int i7, boolean z6) {
        return z6 ? i6 : i6 - i7;
    }

    private static final int f(int i6, int i7, boolean z6) {
        if (z6) {
            return 0;
        }
        return i7 - i6;
    }

    private static final boolean g(int i6, int i7, int i8, boolean z6) {
        return h(i6, i7, i8, !z6);
    }

    private static final boolean h(int i6, int i7, int i8, boolean z6) {
        if (z6) {
            return i7 <= i6;
        }
        return i8 - i7 > i6;
    }
}
