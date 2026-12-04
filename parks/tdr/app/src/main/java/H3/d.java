package H3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.l;

/* JADX INFO: compiled from: DrawableTransitionOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class d extends l<d, Drawable> {
    public static d n() {
        return new d().g();
    }

    public static d o(int i5) {
        return new d().j(i5);
    }

    @Override // com.bumptech.glide.l
    public boolean equals(Object obj) {
        return (obj instanceof d) && super.equals(obj);
    }

    public d g() {
        return l(new P3.a.C0042a());
    }

    @Override // com.bumptech.glide.l
    public int hashCode() {
        return super.hashCode();
    }

    public d j(int i5) {
        return l(new P3.a.C0042a(i5));
    }

    public d l(P3.a.C0042a c0042a) {
        return m(c0042a.a());
    }

    public d m(P3.a aVar) {
        return f(aVar);
    }
}
