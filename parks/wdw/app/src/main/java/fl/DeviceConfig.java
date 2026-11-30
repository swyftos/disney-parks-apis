package fl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fl.a, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, d2 = {"Lfl/a;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "isDarkMode", "isHighContrast", C4Constants.LogDomain.DEFAULT, "viewportWidthDp", "<init>", "(ZZD)V", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "c", "D", "()D", "vista-theme-engine_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class DeviceConfig {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final boolean isDarkMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isHighContrast;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final double viewportWidthDp;

    public DeviceConfig(boolean z, boolean z2, double d) {
        this.isDarkMode = z;
        this.isHighContrast = z2;
        this.viewportWidthDp = d;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getViewportWidthDp() {
        return this.viewportWidthDp;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsDarkMode() {
        return this.isDarkMode;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsHighContrast() {
        return this.isHighContrast;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceConfig)) {
            return false;
        }
        DeviceConfig deviceConfig = (DeviceConfig) other;
        return this.isDarkMode == deviceConfig.isDarkMode && this.isHighContrast == deviceConfig.isHighContrast && Double.compare(this.viewportWidthDp, deviceConfig.viewportWidthDp) == 0;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.isDarkMode) * 31) + Boolean.hashCode(this.isHighContrast)) * 31) + Double.hashCode(this.viewportWidthDp);
    }

    @NotNull
    public String toString() {
        return "DeviceConfig(isDarkMode=" + this.isDarkMode + ", isHighContrast=" + this.isHighContrast + ", viewportWidthDp=" + this.viewportWidthDp + ")";
    }
}
