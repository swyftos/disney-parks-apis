package ki0;

import android.os.Build;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"Lki0/b;", "Lki0/c;", "<init>", "()V", "", "b", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "osName", "getOsVersion", "osVersion", "d", "getDeviceType", "deviceType", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final String osName = "Android";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final String osVersion = String.valueOf(Build.VERSION.SDK_INT);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private static final String deviceType = Build.MANUFACTURER + EADetailsManagerImpl.NAME_SPACER + Build.MODEL;

    private b() {
    }

    @Override // ki0.c
    @NotNull
    public String c() {
        return osName;
    }

    @Override // ki0.c
    @NotNull
    public String getDeviceType() {
        return deviceType;
    }

    @Override // ki0.c
    @NotNull
    public String getOsVersion() {
        return osVersion;
    }
}
