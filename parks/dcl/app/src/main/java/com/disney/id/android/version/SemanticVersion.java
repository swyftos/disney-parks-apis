package com.disney.id.android.version;

import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SemanticVersion.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u001a\u0010\u0005\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\u0007\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u001a\u0010\t\u001a\u00020\u00028&X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\n"}, d2 = {"Lcom/disney/id/android/version/SemanticVersion;", "", "Lkotlin/UInt;", "getMajor-pVg5ArA", "()I", "major", "getMinor-pVg5ArA", "minor", "getPatch-pVg5ArA", "patch", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SemanticVersion extends Comparable<SemanticVersion> {
    /* JADX INFO: renamed from: getMajor-pVg5ArA */
    int mo3380getMajorpVg5ArA();

    /* JADX INFO: renamed from: getMinor-pVg5ArA */
    int mo3381getMinorpVg5ArA();

    /* JADX INFO: renamed from: getPatch-pVg5ArA */
    int mo3382getPatchpVg5ArA();

    /* JADX INFO: compiled from: SemanticVersion.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static String getDescription(SemanticVersion semanticVersion) {
            return UInt.m7552toStringimpl(semanticVersion.mo3380getMajorpVg5ArA()) + "." + UInt.m7552toStringimpl(semanticVersion.mo3381getMinorpVg5ArA()) + "." + UInt.m7552toStringimpl(semanticVersion.mo3382getPatchpVg5ArA());
        }

        public static int compareTo(SemanticVersion semanticVersion, SemanticVersion other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (semanticVersion.mo3380getMajorpVg5ArA() != other.mo3380getMajorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo3380getMajorpVg5ArA(), other.mo3380getMajorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo3381getMinorpVg5ArA() != other.mo3381getMinorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo3381getMinorpVg5ArA(), other.mo3381getMinorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo3382getPatchpVg5ArA() != other.mo3382getPatchpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo3382getPatchpVg5ArA(), other.mo3382getPatchpVg5ArA()) > 0 ? 1 : -1;
            }
            return 0;
        }
    }
}
