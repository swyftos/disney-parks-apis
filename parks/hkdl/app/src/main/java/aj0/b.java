package aj0;

import android.os.Build;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u001a\u0010\u000e\u001a\u00020\u00048\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\r\u0010\b¨\u0006\u000f"}, d2 = {"Laj0/b;", "Laj0/c;", "<init>", "()V", "", "b", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "osName", "c", "e", "osVersion", "a", "deviceType", "data_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements c {
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final String osName = "Android";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final String osVersion = String.valueOf(Build.VERSION.SDK_INT);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final String deviceType = Build.MANUFACTURER + " " + Build.MODEL;

    private b() {
    }

    @Override // aj0.c
    public String a() {
        return deviceType;
    }

    @Override // aj0.c
    public String d() {
        return osName;
    }

    @Override // aj0.c
    public String e() {
        return osVersion;
    }
}
