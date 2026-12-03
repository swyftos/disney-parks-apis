package P9;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: P9.h, reason: from toString */
/* JADX INFO: compiled from: PhotoDownloadProcess.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR!\u0010\n\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001d"}, d2 = {"LP9/h;", "", "Landroidx/lifecycle/LiveData;", "", "completeCount", "Landroidx/lifecycle/t;", "", "canceled", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "<init>", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/t;Landroidx/lifecycle/LiveData;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "b", "Landroidx/lifecycle/t;", "getCanceled", "()Landroidx/lifecycle/t;", "c", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PhotoDownloadProcess {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final LiveData<Integer> completeCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final t<Boolean> canceled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final LiveData<Exception> error;

    public PhotoDownloadProcess(LiveData<Integer> completeCount, t<Boolean> canceled, LiveData<Exception> error) {
        C1346t.f(completeCount, "completeCount");
        C1346t.f(canceled, "canceled");
        C1346t.f(error, "error");
        this.completeCount = completeCount;
        this.canceled = canceled;
        this.error = error;
    }

    public final LiveData<Integer> a() {
        return this.completeCount;
    }

    public final LiveData<Exception> b() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PhotoDownloadProcess)) {
            return false;
        }
        PhotoDownloadProcess photoDownloadProcess = (PhotoDownloadProcess) other;
        return C1346t.a(this.completeCount, photoDownloadProcess.completeCount) && C1346t.a(this.canceled, photoDownloadProcess.canceled) && C1346t.a(this.error, photoDownloadProcess.error);
    }

    public int hashCode() {
        return (((this.completeCount.hashCode() * 31) + this.canceled.hashCode()) * 31) + this.error.hashCode();
    }

    public String toString() {
        return "PhotoDownloadProcess(completeCount=" + this.completeCount + ", canceled=" + this.canceled + ", error=" + this.error + ")";
    }
}
