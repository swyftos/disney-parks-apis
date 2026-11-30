package u5;

import androidx.compose.runtime.Composer;
import androidx.p001lifecycle.r1;
import androidx.p001lifecycle.u1;
import androidx.p001lifecycle.x1;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import t5.CreationExtras;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"u5/e", "u5/f"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class d {
    public static final <VM extends r1> VM a(x1 x1Var, KClass<VM> kClass, String str, u1.c cVar, CreationExtras creationExtras) {
        return (VM) e.a(x1Var, kClass, str, cVar, creationExtras);
    }

    public static final <VM extends r1> VM b(Class<VM> cls, x1 x1Var, String str, u1.c cVar, CreationExtras creationExtras, Composer composer, int i6, int i7) {
        return (VM) f.a(cls, x1Var, str, cVar, creationExtras, composer, i6, i7);
    }

    public static final <VM extends r1> VM c(KClass<VM> kClass, x1 x1Var, String str, u1.c cVar, CreationExtras creationExtras, Composer composer, int i6, int i7) {
        return (VM) e.b(kClass, x1Var, str, cVar, creationExtras, composer, i6, i7);
    }
}
