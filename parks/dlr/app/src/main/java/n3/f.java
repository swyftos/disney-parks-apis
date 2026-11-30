package n3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\"\u0018\u0010\u000f\u001a\u00020\u0000*\u00020\f8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "", "c", "(Ln3/e0;I)I", "", "isBold", "isItalic", "b", "(ZZ)I", "Ln3/e0$a;", "a", "(Ln3/e0$a;)Ln3/e0;", "AndroidBold", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f {
    @NotNull
    public static final FontWeight a(@NotNull FontWeight.Companion companion) {
        return companion.n();
    }

    public static final int b(boolean z5, boolean z6) {
        if (z6 && z5) {
            return 3;
        }
        if (z5) {
            return 1;
        }
        return z6 ? 2 : 0;
    }

    public static final int c(@NotNull FontWeight fontWeight, int i6) {
        return b(fontWeight.compareTo(a(FontWeight.INSTANCE)) >= 0, z.f(i6, z.INSTANCE.a()));
    }
}
