package n3;

import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ln3/a0;", "", "typeface", "Ln3/l;", "font", "Ln3/e0;", "requestedWeight", "Ln3/z;", "requestedStyle", "a", "(ILjava/lang/Object;Ln3/l;Ln3/e0;I)Ljava/lang/Object;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b0 {
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    @NotNull
    public static final Object a(int i6, @NotNull Object obj, @NotNull l lVar, @NotNull FontWeight fontWeight, int i7) {
        boolean z5;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z6 = false;
        if (!a0.k(i6) || Intrinsics.areEqual(lVar.getWeight(), fontWeight)) {
            z5 = false;
        } else {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            if (fontWeight.compareTo(f.a(companion)) < 0 || lVar.getWeight().compareTo(f.a(companion)) >= 0) {
                z5 = false;
            } else {
                z5 = true;
            }
        }
        if (a0.j(i6) && !z.f(i7, lVar.getStyle())) {
            z6 = true;
        }
        if (z6 || z5) {
            return w0.f20035a.a((Typeface) obj, z5 ? fontWeight.v() : lVar.getWeight().v(), z6 ? z.f(i7, z.INSTANCE.a()) : z.f(lVar.getStyle(), z.INSTANCE.a()));
        }
        return obj;
    }
}
