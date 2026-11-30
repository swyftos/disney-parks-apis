package ua;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lua/u;", "Lua/m;", "a", "(Lua/u;)Lua/m;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class z {
    @NotNull
    public static final WorkGenerationalId a(@NotNull u uVar) {
        Intrinsics.checkNotNullParameter(uVar, "<this>");
        return new WorkGenerationalId(uVar.id, uVar.getGeneration());
    }
}
