package k3;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "resId", "Lk3/d0;", "weight", "Lk3/y;", "style", "Lk3/w;", "loadingStrategy", "Lk3/k;", "a", "(ILk3/d0;II)Lk3/k;", "Lk3/l;", "c", "(Lk3/k;)Lk3/l;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class s {
    public static final k a(int i6, FontWeight fontWeight, int i7, int i8) {
        return new ResourceFont(i6, fontWeight, i7, new c0(new b0[0]), i8, null);
    }

    public static /* synthetic */ k b(int i6, FontWeight fontWeight, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        if ((i9 & 4) != 0) {
            i7 = y.INSTANCE.b();
        }
        if ((i9 & 8) != 0) {
            i8 = w.INSTANCE.b();
        }
        return a(i6, fontWeight, i7, i8);
    }

    public static final l c(k kVar) {
        return m.b(kVar);
    }
}
