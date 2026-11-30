package p000kotlin.reflect.jvm.internal.impl.km.internal;

import java.lang.Enum;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import p000kotlin.reflect.jvm.internal.impl.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public final class EnumFlagDelegate<Node, E extends Enum<E>> {

    @NotNull
    private final EnumEntries<E> entries;

    @NotNull
    private final List<FlagImpl> flagValues;

    @NotNull
    private final KMutableProperty1<Node, Integer> flags;

    @NotNull
    private final Flags.FlagField<? extends Internal.EnumLite> protoSet;

    public EnumFlagDelegate(@NotNull KMutableProperty1<Node, Integer> kMutableProperty1, @NotNull Flags.FlagField<? extends Internal.EnumLite> flagField, @NotNull EnumEntries<E> enumEntries, @NotNull List<FlagImpl> list) {
        Intrinsics.checkNotNullParameter(kMutableProperty1, "flags");
        Intrinsics.checkNotNullParameter(flagField, "protoSet");
        Intrinsics.checkNotNullParameter(enumEntries, "entries");
        Intrinsics.checkNotNullParameter(list, "flagValues");
        this.flags = kMutableProperty1;
        this.protoSet = flagField;
        this.entries = enumEntries;
        this.flagValues = list;
    }

    @NotNull
    public final E getValue(Node node, @NotNull KProperty<?> kProperty) {
        Intrinsics.checkNotNullParameter(kProperty, "property");
        return (E) this.entries.get(this.protoSet.get(((Number) this.flags.get(node)).intValue()).getNumber());
    }
}
