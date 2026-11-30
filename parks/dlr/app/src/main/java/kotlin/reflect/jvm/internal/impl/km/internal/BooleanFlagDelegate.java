package kotlin.reflect.jvm.internal.impl.km.internal;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@SourceDebugExtension({"SMAP\nFlagDelegatesImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlagDelegatesImpl.kt\nkotlin/metadata/internal/BooleanFlagDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n1#2:89\n*E\n"})
public final class BooleanFlagDelegate<Node> {

    @NotNull
    private final FlagImpl flag;

    @NotNull
    private final KMutableProperty1<Node, Integer> flags;
    private final int mask;

    public BooleanFlagDelegate(@NotNull KMutableProperty1<Node, Integer> kMutableProperty1, @NotNull FlagImpl flagImpl) {
        Intrinsics.checkNotNullParameter(kMutableProperty1, "flags");
        Intrinsics.checkNotNullParameter(flagImpl, "flag");
        this.flags = kMutableProperty1;
        this.flag = flagImpl;
        if (flagImpl.getBitWidth$kotlin_metadata() == 1 && flagImpl.getValue$kotlin_metadata() == 1) {
            this.mask = 1 << flagImpl.getOffset$kotlin_metadata();
            return;
        }
        throw new IllegalArgumentException(("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but " + flagImpl + " was passed").toString());
    }

    public final boolean getValue(Node node, @NotNull KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return this.flag.invoke(((Number) this.flags.get(node)).intValue());
    }

    public final void setValue(Node node, @NotNull KProperty<?> kProperty, boolean z) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        int iIntValue = ((Number) this.flags.get(node)).intValue();
        this.flags.set(node, Integer.valueOf(z ? iIntValue | this.mask : iIntValue & (~this.mask)));
    }
}
