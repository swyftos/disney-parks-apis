package com.disney.id.android.version;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\f\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/version/SemanticVersion;", "", "description", "", "getDescription", "()Ljava/lang/String;", "major", "Lkotlin/UInt;", "getMajor-pVg5ArA", "()I", "minor", "getMinor-pVg5ArA", "patch", "getPatch-pVg5ArA", "compareTo", "", "other", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SemanticVersion extends Comparable<SemanticVersion> {
    int compareTo(@NotNull SemanticVersion other);

    @NotNull
    String getDescription();

    /* JADX INFO: renamed from: getMajor-pVg5ArA */
    int mo1158getMajorpVg5ArA();

    /* JADX INFO: renamed from: getMinor-pVg5ArA */
    int mo1159getMinorpVg5ArA();

    /* JADX INFO: renamed from: getPatch-pVg5ArA */
    int mo1160getPatchpVg5ArA();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        @NotNull
        public static String getDescription(@NotNull SemanticVersion semanticVersion) {
            return UInt.toString-impl(semanticVersion.mo1158getMajorpVg5ArA()) + "." + UInt.toString-impl(semanticVersion.mo1159getMinorpVg5ArA()) + "." + UInt.toString-impl(semanticVersion.mo1160getPatchpVg5ArA());
        }

        public static int compareTo(@NotNull SemanticVersion semanticVersion, @NotNull SemanticVersion semanticVersion2) {
            Intrinsics.checkNotNullParameter(semanticVersion2, "other");
            if (semanticVersion.mo1158getMajorpVg5ArA() != semanticVersion2.mo1158getMajorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo1158getMajorpVg5ArA(), semanticVersion2.mo1158getMajorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo1159getMinorpVg5ArA() != semanticVersion2.mo1159getMinorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo1159getMinorpVg5ArA(), semanticVersion2.mo1159getMinorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo1160getPatchpVg5ArA() != semanticVersion2.mo1160getPatchpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo1160getPatchpVg5ArA(), semanticVersion2.mo1160getPatchpVg5ArA()) > 0 ? 1 : -1;
            }
            return 0;
        }
    }
}
