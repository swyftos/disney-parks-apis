package k5;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a+\u0010\u0007\u001a\u00020\u00062\u001a\u0010\u0005\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\"\u0006\u0012\u0002\b\u00030\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lk5/f;", "a", "()Lk5/f;", "", "Lk5/f$b;", "pairs", "Lk5/c;", "b", "([Lk5/f$b;)Lk5/c;", "datastore-preferences-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "PreferencesFactory")
@SourceDebugExtension({"SMAP\nPreferencesFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferencesFactory.kt\nandroidx/datastore/preferences/core/PreferencesFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class g {
    @JvmName(name = "createEmpty")
    @NotNull
    public static final f a() {
        return new c(null, true, 1, null);
    }

    @JvmName(name = "createMutable")
    @NotNull
    public static final c b(@NotNull f.b<?>... bVarArr) {
        Intrinsics.checkNotNullParameter(bVarArr, "pairs");
        c cVar = new c(null, false, 1, null);
        cVar.i((f.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
        return cVar;
    }
}
