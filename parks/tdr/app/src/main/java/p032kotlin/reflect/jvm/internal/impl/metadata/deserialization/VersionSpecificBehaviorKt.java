package p032kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: versionSpecificBehavior.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class VersionSpecificBehaviorKt {
    public static final boolean isKotlin1Dot4OrLater(BinaryVersion version) {
        C1346t.f(version, "version");
        return (version.getMajor() == 1 && version.getMinor() >= 4) || version.getMajor() > 1;
    }

    public static final boolean isVersionRequirementTableWrittenCorrectly(BinaryVersion version) {
        C1346t.f(version, "version");
        return isKotlin1Dot4OrLater(version);
    }
}
