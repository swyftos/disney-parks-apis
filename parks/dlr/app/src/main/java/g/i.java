package g;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lh/f$f;", "mediaType", "", "maxItems", "", "isOrderedSelection", "Lh/f$b;", "defaultTab", "Lg/h;", "a", "(Lh/f$f;IZLh/f$b;)Lg/h;", "activity"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class i {
    @NotNull
    public static final h a(@NotNull h.f.InterfaceC0167f interfaceC0167f, int i6, boolean z5, @NotNull h.f.b bVar) {
        Intrinsics.checkNotNullParameter(interfaceC0167f, "mediaType");
        Intrinsics.checkNotNullParameter(bVar, "defaultTab");
        return new h.a().d(interfaceC0167f).c(i6).e(z5).b(bVar).a();
    }

    public static /* synthetic */ h b(h.f.InterfaceC0167f interfaceC0167f, int i6, boolean z5, h.f.b bVar, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            interfaceC0167f = h.f.c.f12013a;
        }
        if ((i7 & 2) != 0) {
            i6 = h.e.INSTANCE.a();
        }
        if ((i7 & 4) != 0) {
            z5 = false;
        }
        if ((i7 & 8) != 0) {
            bVar = h.f.b.a.f12011a;
        }
        return a(interfaceC0167f, i6, z5, bVar);
    }
}
