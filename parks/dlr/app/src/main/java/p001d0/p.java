package p001d0;

import android.view.ViewConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import z2.h;
import z2.l;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz2/h;", "Ld0/m1;", "a", "(Lz2/h;)Ld0/m1;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {
    @NotNull
    public static final m1 a(@NotNull h hVar) {
        return new o(ViewConfiguration.get(l.a(hVar).getContext()));
    }
}
