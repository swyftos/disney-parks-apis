package p051r9;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: r9.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: IgnoredLoadingError.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lr9/a;", "", "", "exception", "Lr9/b;", "type", "<init>", "(Ljava/lang/Throwable;Lr9/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Throwable;", "()Ljava/lang/Throwable;", "b", "Lr9/b;", "()Lr9/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class IgnoredLoadingError {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final Throwable exception;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final EnumC1573b type;

    public IgnoredLoadingError(Throwable th, EnumC1573b type) {
        C1346t.f(type, "type");
        this.exception = th;
        this.type = type;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Throwable getException() {
        return this.exception;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC1573b getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IgnoredLoadingError)) {
            return false;
        }
        IgnoredLoadingError ignoredLoadingError = (IgnoredLoadingError) other;
        return C1346t.a(this.exception, ignoredLoadingError.exception) && this.type == ignoredLoadingError.type;
    }

    public int hashCode() {
        Throwable th = this.exception;
        return ((th == null ? 0 : th.hashCode()) * 31) + this.type.hashCode();
    }

    public String toString() {
        return "IgnoredLoadingError(exception=" + this.exception + ", type=" + this.type + ")";
    }
}
