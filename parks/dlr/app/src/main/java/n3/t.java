package n3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "resId", "Ln3/e0;", "weight", "Ln3/z;", "style", "Ln3/x;", "loadingStrategy", "Ln3/l;", "a", "(ILn3/e0;II)Ln3/l;", "Ln3/m;", "c", "(Ln3/l;)Ln3/m;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class t {
    @NotNull
    public static final l a(int i6, @NotNull FontWeight fontWeight, int i7, int i8) {
        return new ResourceFont(i6, fontWeight, i7, new d0(new c0[0]), i8, null);
    }

    public static /* synthetic */ l b(int i6, FontWeight fontWeight, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        if ((i9 & 4) != 0) {
            i7 = z.INSTANCE.b();
        }
        if ((i9 & 8) != 0) {
            i8 = x.INSTANCE.b();
        }
        return a(i6, fontWeight, i7, i8);
    }

    @NotNull
    public static final m c(@NotNull l lVar) {
        return n.c(lVar);
    }
}
