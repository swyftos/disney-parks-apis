package tk;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: tk.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\n¨\u0006\u0016"}, d2 = {"Ltk/f;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "networkUrl", "fallbackAssetPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "(Ljava/lang/String;Ljava/lang/String;)Ltk/f;", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "c", "vista-components_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class VistaMoleculeIconModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String networkUrl;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String fallbackAssetPath;

    public VistaMoleculeIconModel(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "fallbackAssetPath");
        this.networkUrl = str;
        this.fallbackAssetPath = str2;
    }

    public static /* synthetic */ VistaMoleculeIconModel b(VistaMoleculeIconModel vistaMoleculeIconModel, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vistaMoleculeIconModel.networkUrl;
        }
        if ((i & 2) != 0) {
            str2 = vistaMoleculeIconModel.fallbackAssetPath;
        }
        return vistaMoleculeIconModel.a(str, str2);
    }

    public final VistaMoleculeIconModel a(String networkUrl, String fallbackAssetPath) {
        Intrinsics.checkNotNullParameter(fallbackAssetPath, "fallbackAssetPath");
        return new VistaMoleculeIconModel(networkUrl, fallbackAssetPath);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFallbackAssetPath() {
        return this.fallbackAssetPath;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getNetworkUrl() {
        return this.networkUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VistaMoleculeIconModel)) {
            return false;
        }
        VistaMoleculeIconModel vistaMoleculeIconModel = (VistaMoleculeIconModel) other;
        return Intrinsics.areEqual(this.networkUrl, vistaMoleculeIconModel.networkUrl) && Intrinsics.areEqual(this.fallbackAssetPath, vistaMoleculeIconModel.fallbackAssetPath);
    }

    public int hashCode() {
        String str = this.networkUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.fallbackAssetPath.hashCode();
    }

    public String toString() {
        return "VistaMoleculeIconModel(networkUrl=" + this.networkUrl + ", fallbackAssetPath=" + this.fallbackAssetPath + ")";
    }
}
