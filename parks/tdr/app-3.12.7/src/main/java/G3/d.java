package G3;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.l;

/* JADX INFO: compiled from: DrawableTransitionOptions.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d extends l<d, Drawable> {
    public static d n() {
        return new d().g();
    }

    public static d o(int i10) {
        return new d().j(i10);
    }

    @Override // com.bumptech.glide.l
    public boolean equals(Object obj) {
        return (obj instanceof d) && super.equals(obj);
    }

    public d g() {
        return l(new O3.a.C0097a());
    }

    @Override // com.bumptech.glide.l
    public int hashCode() {
        return super.hashCode();
    }

    public d j(int i10) {
        return l(new O3.a.C0097a(i10));
    }

    public d l(O3.a.C0097a c0097a) {
        return m(c0097a.a());
    }

    public d m(O3.a aVar) {
        return f(aVar);
    }
}
