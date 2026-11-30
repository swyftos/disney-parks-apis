package com.disney.id.android.version;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0011\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0000H\u0096\u0002R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\f\u001a\u00020\u0007X¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\t\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/version/SemanticVersion;", "", ResortConfigurationModel.MB_DESC_KEY, "", "getDescription", "()Ljava/lang/String;", "major", "Lkotlin/UInt;", "getMajor-pVg5ArA", "()I", "minor", "getMinor-pVg5ArA", "patch", "getPatch-pVg5ArA", "compareTo", "", "other", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SemanticVersion extends Comparable<SemanticVersion> {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static int compareTo(SemanticVersion semanticVersion, SemanticVersion semanticVersion2) {
            Intrinsics.checkNotNullParameter(semanticVersion2, "other");
            if (semanticVersion.mo231getMajorpVg5ArA() != semanticVersion2.mo231getMajorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo231getMajorpVg5ArA(), semanticVersion2.mo231getMajorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo232getMinorpVg5ArA() != semanticVersion2.mo232getMinorpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo232getMinorpVg5ArA(), semanticVersion2.mo232getMinorpVg5ArA()) > 0 ? 1 : -1;
            }
            if (semanticVersion.mo233getPatchpVg5ArA() != semanticVersion2.mo233getPatchpVg5ArA()) {
                return Integer.compareUnsigned(semanticVersion.mo233getPatchpVg5ArA(), semanticVersion2.mo233getPatchpVg5ArA()) > 0 ? 1 : -1;
            }
            return 0;
        }

        public static String getDescription(SemanticVersion semanticVersion) {
            return UInt.toString-impl(semanticVersion.mo231getMajorpVg5ArA()) + "." + UInt.toString-impl(semanticVersion.mo232getMinorpVg5ArA()) + "." + UInt.toString-impl(semanticVersion.mo233getPatchpVg5ArA());
        }
    }

    int compareTo(SemanticVersion other);

    String getDescription();

    /* JADX INFO: renamed from: getMajor-pVg5ArA */
    int mo231getMajorpVg5ArA();

    /* JADX INFO: renamed from: getMinor-pVg5ArA */
    int mo232getMinorpVg5ArA();

    /* JADX INFO: renamed from: getPatch-pVg5ArA */
    int mo233getPatchpVg5ArA();
}
