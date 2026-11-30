package ad;

import kotlin.Metadata;
import ld.k0;
import ld.v;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lad/c;", "", "<init>", "()V", "", "a", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class c {

    @NotNull
    public static final c a = new c();

    private c() {
    }

    public final void a() {
        v vVarA = k0.f().d().a("ADBMobileServices");
        if (vVarA != null) {
            vVarA.removeAll();
        }
    }
}
