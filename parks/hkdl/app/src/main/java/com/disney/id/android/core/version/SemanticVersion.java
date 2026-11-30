package com.disney.id.android.core.version;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/version/SemanticVersion;", "", "major", "Lkotlin/UInt;", "getMajor-pVg5ArA", "()I", "minor", "getMinor-pVg5ArA", "patch", "getPatch-pVg5ArA", ResortConfigurationModel.MB_DESC_KEY, "", "getDescription", "()Ljava/lang/String;", "compareTo", "", "other", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface SemanticVersion extends Comparable<SemanticVersion> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int compareTo(SemanticVersion semanticVersion, SemanticVersion semanticVersion2) {
            Intrinsics.checkNotNullParameter(semanticVersion2, "other");
            return SemanticVersion.super.compareTo(semanticVersion2);
        }

        @Deprecated
        public static String getDescription(SemanticVersion semanticVersion) {
            return SemanticVersion.super.getDescription();
        }
    }

    default String getDescription() {
        return UInt.toString-impl(mo134getMajorpVg5ArA()) + "." + UInt.toString-impl(mo135getMinorpVg5ArA()) + "." + UInt.toString-impl(mo136getPatchpVg5ArA());
    }

    /* JADX INFO: renamed from: getMajor-pVg5ArA */
    int mo134getMajorpVg5ArA();

    /* JADX INFO: renamed from: getMinor-pVg5ArA */
    int mo135getMinorpVg5ArA();

    /* JADX INFO: renamed from: getPatch-pVg5ArA */
    int mo136getPatchpVg5ArA();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    default int compareTo(SemanticVersion other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (mo134getMajorpVg5ArA() != other.mo134getMajorpVg5ArA()) {
            return Integer.compareUnsigned(mo134getMajorpVg5ArA(), other.mo134getMajorpVg5ArA()) > 0 ? 1 : -1;
        }
        if (mo135getMinorpVg5ArA() != other.mo135getMinorpVg5ArA()) {
            return Integer.compareUnsigned(mo135getMinorpVg5ArA(), other.mo135getMinorpVg5ArA()) > 0 ? 1 : -1;
        }
        if (mo136getPatchpVg5ArA() != other.mo136getPatchpVg5ArA()) {
            return Integer.compareUnsigned(mo136getPatchpVg5ArA(), other.mo136getPatchpVg5ArA()) > 0 ? 1 : -1;
        }
        return 0;
    }
}
