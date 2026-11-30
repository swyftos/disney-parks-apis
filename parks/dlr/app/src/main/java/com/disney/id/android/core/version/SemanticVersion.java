package com.disney.id.android.core.version;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b`\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/version/SemanticVersion;", "", "major", "Lkotlin/UInt;", "getMajor-pVg5ArA", "()I", "minor", "getMinor-pVg5ArA", "patch", "getPatch-pVg5ArA", "description", "", "getDescription", "()Ljava/lang/String;", "compareTo", "", "other", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface SemanticVersion extends Comparable<SemanticVersion> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
        @Deprecated
        public static int compareTo(@NotNull SemanticVersion semanticVersion, @NotNull SemanticVersion semanticVersion2) {
            Intrinsics.checkNotNullParameter(semanticVersion2, "other");
            return SemanticVersion.super.compareTo(semanticVersion2);
        }

        @Deprecated
        @NotNull
        public static String getDescription(@NotNull SemanticVersion semanticVersion) {
            return SemanticVersion.super.getDescription();
        }
    }

    @NotNull
    default String getDescription() {
        return UInt.toString-impl(mo27getMajorpVg5ArA()) + APCommerceConstants.POINT + UInt.toString-impl(mo28getMinorpVg5ArA()) + APCommerceConstants.POINT + UInt.toString-impl(mo29getPatchpVg5ArA());
    }

    /* JADX INFO: renamed from: getMajor-pVg5ArA */
    int mo27getMajorpVg5ArA();

    /* JADX INFO: renamed from: getMinor-pVg5ArA */
    int mo28getMinorpVg5ArA();

    /* JADX INFO: renamed from: getPatch-pVg5ArA */
    int mo29getPatchpVg5ArA();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.lang.Comparable
    default int compareTo(@NotNull SemanticVersion other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (mo27getMajorpVg5ArA() != other.mo27getMajorpVg5ArA()) {
            return Integer.compareUnsigned(mo27getMajorpVg5ArA(), other.mo27getMajorpVg5ArA()) > 0 ? 1 : -1;
        }
        if (mo28getMinorpVg5ArA() != other.mo28getMinorpVg5ArA()) {
            return Integer.compareUnsigned(mo28getMinorpVg5ArA(), other.mo28getMinorpVg5ArA()) > 0 ? 1 : -1;
        }
        if (mo29getPatchpVg5ArA() != other.mo29getPatchpVg5ArA()) {
            return Integer.compareUnsigned(mo29getPatchpVg5ArA(), other.mo29getPatchpVg5ArA()) > 0 ? 1 : -1;
        }
        return 0;
    }
}
