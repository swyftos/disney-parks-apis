package k3;

import android.graphics.Typeface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lk3/z;", "", "typeface", "Lk3/k;", "font", "Lk3/d0;", "requestedWeight", "Lk3/y;", "requestedStyle", "a", "(ILjava/lang/Object;Lk3/k;Lk3/d0;I)Ljava/lang/Object;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a0 {
    /* JADX WARN: Code duplicated, block: B:14:0x0033  */
    public static final Object a(int i6, Object obj, k kVar, FontWeight fontWeight, int i7) {
        boolean z6;
        if (!(obj instanceof Typeface)) {
            return obj;
        }
        boolean z7 = false;
        if (!z.k(i6) || Intrinsics.areEqual(kVar.getWeight(), fontWeight)) {
            z6 = false;
        } else {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            if (fontWeight.compareTo(f.a(companion)) < 0 || kVar.getWeight().compareTo(f.a(companion)) >= 0) {
                z6 = false;
            } else {
                z6 = true;
            }
        }
        if (z.j(i6) && !y.f(i7, kVar.getStyle())) {
            z7 = true;
        }
        if (z7 || z6) {
            return v0.f19401a.a((Typeface) obj, z6 ? fontWeight.v() : kVar.getWeight().v(), z7 ? y.f(i7, y.INSTANCE.a()) : y.f(kVar.getStyle(), y.INSTANCE.a()));
        }
        return obj;
    }
}
