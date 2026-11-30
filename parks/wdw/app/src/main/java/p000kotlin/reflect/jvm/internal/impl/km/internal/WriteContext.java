package p000kotlin.reflect.jvm.internal.impl.km.internal;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p000kotlin.reflect.jvm.internal.impl.km.internal.extensions.MetadataExtensions;
import p000kotlin.reflect.jvm.internal.impl.metadata.serialization.MutableVersionRequirementTable;
import p000kotlin.reflect.jvm.internal.impl.metadata.serialization.StringTable;

/* JADX INFO: loaded from: classes4.dex */
public class WriteContext {

    @NotNull
    private final List<MetadataExtensions> extensions;

    @NotNull
    private final StringTable strings;

    @NotNull
    private final MutableVersionRequirementTable versionRequirements;

    public final int get(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "string");
        return this.strings.getStringIndex(str);
    }

    public final int getClassName$kotlin_metadata(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        return WriteUtilsKt.getClassNameIndex(this.strings, str);
    }

    @NotNull
    public final List<MetadataExtensions> getExtensions$kotlin_metadata() {
        return this.extensions;
    }

    @NotNull
    public final StringTable getStrings() {
        return this.strings;
    }

    @NotNull
    public final MutableVersionRequirementTable getVersionRequirements$kotlin_metadata() {
        return this.versionRequirements;
    }
}
