package O9;

import androidx.p013lifecycle.LiveData;
import androidx.p013lifecycle.t;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: O9.h, reason: from toString */
/* JADX INFO: compiled from: PhotoDownloadProcess.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR!\u0010\n\u001a\f\u0012\b\u0012\u00060\bj\u0002`\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001d"}, d2 = {"LO9/h;", "", "Landroidx/lifecycle/LiveData;", "", "completeCount", "Landroidx/lifecycle/t;", "", "canceled", "Ljava/lang/Exception;", "Lkotlin/Exception;", "error", "<init>", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/t;Landroidx/lifecycle/LiveData;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/lifecycle/LiveData;", "()Landroidx/lifecycle/LiveData;", "b", "Landroidx/lifecycle/t;", "getCanceled", "()Landroidx/lifecycle/t;", "c", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PhotoDownloadProcess {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final LiveData<Integer> completeCount;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final t<Boolean> canceled;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final LiveData<Exception> error;

    public PhotoDownloadProcess(LiveData<Integer> completeCount, t<Boolean> canceled, LiveData<Exception> error) {
        C4448t.f(completeCount, "completeCount");
        C4448t.f(canceled, "canceled");
        C4448t.f(error, "error");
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
        return C4448t.a(this.completeCount, photoDownloadProcess.completeCount) && C4448t.a(this.canceled, photoDownloadProcess.canceled) && C4448t.a(this.error, photoDownloadProcess.error);
    }

    public int hashCode() {
        return (((this.completeCount.hashCode() * 31) + this.canceled.hashCode()) * 31) + this.error.hashCode();
    }

    public String toString() {
        return "PhotoDownloadProcess(completeCount=" + this.completeCount + ", canceled=" + this.canceled + ", error=" + this.error + ")";
    }
}
