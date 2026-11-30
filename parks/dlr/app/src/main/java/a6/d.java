package a6;

import androidx.view.r1;
import androidx.view.u1;
import androidx.view.x1;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import n1.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import z5.CreationExtras;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"a6/e", "a6/f"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class d {
    @NotNull
    public static final <VM extends r1> VM a(@NotNull x1 x1Var, @NotNull KClass<VM> kClass, @Nullable String str, @Nullable u1.c cVar, @NotNull CreationExtras creationExtras) {
        return (VM) e.a(x1Var, kClass, str, cVar, creationExtras);
    }

    @NotNull
    public static final <VM extends r1> VM b(@NotNull Class<VM> cls, @Nullable x1 x1Var, @Nullable String str, @Nullable u1.c cVar, @Nullable CreationExtras creationExtras, @Nullable m mVar, int i, int i2) {
        return (VM) f.a(cls, x1Var, str, cVar, creationExtras, mVar, i, i2);
    }

    @NotNull
    public static final <VM extends r1> VM c(@NotNull KClass<VM> kClass, @Nullable x1 x1Var, @Nullable String str, @Nullable u1.c cVar, @Nullable CreationExtras creationExtras, @Nullable m mVar, int i, int i2) {
        return (VM) e.b(kClass, x1Var, str, cVar, creationExtras, mVar, i, i2);
    }
}
