package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "width", "height", "Landroidx/compose/ui/graphics/a1;", "config", "", "hasAlpha", "Lf2/c;", "colorSpace", "Landroidx/compose/ui/graphics/z0;", "a", "(IIIZLf2/c;)Landroidx/compose/ui/graphics/z0;", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class b1 {
    public static final z0 a(int i6, int i7, int i8, boolean z6, f2.c cVar) {
        return j.a(i6, i7, i8, z6, cVar);
    }

    public static /* synthetic */ z0 b(int i6, int i7, int i8, boolean z6, f2.c cVar, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            i8 = a1.INSTANCE.b();
        }
        if ((i9 & 8) != 0) {
            z6 = true;
        }
        if ((i9 & 16) != 0) {
            cVar = f2.k.f12344a.G();
        }
        return a(i6, i7, i8, z6, cVar);
    }
}
