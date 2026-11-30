package jl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: jl.b, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, d2 = {"Ljl/b;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "buttonLabel", "buttonUrl", "buttonContentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class GoToPageSectionDisplayModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String buttonLabel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String buttonUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String buttonContentDescription;

    public GoToPageSectionDisplayModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "buttonLabel");
        Intrinsics.checkNotNullParameter(str2, "buttonUrl");
        this.buttonLabel = str;
        this.buttonUrl = str2;
        this.buttonContentDescription = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getButtonContentDescription() {
        return this.buttonContentDescription;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getButtonUrl() {
        return this.buttonUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoToPageSectionDisplayModel)) {
            return false;
        }
        GoToPageSectionDisplayModel goToPageSectionDisplayModel = (GoToPageSectionDisplayModel) other;
        return Intrinsics.areEqual(this.buttonLabel, goToPageSectionDisplayModel.buttonLabel) && Intrinsics.areEqual(this.buttonUrl, goToPageSectionDisplayModel.buttonUrl) && Intrinsics.areEqual(this.buttonContentDescription, goToPageSectionDisplayModel.buttonContentDescription);
    }

    public int hashCode() {
        int iHashCode = ((this.buttonLabel.hashCode() * 31) + this.buttonUrl.hashCode()) * 31;
        String str = this.buttonContentDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "GoToPageSectionDisplayModel(buttonLabel=" + this.buttonLabel + ", buttonUrl=" + this.buttonUrl + ", buttonContentDescription=" + this.buttonContentDescription + ")";
    }
}
