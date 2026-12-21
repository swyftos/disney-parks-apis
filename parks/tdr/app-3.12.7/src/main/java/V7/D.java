package V7;

import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;

/* JADX INFO: compiled from: StartupApiCallPlan.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0007\u001a\u0004\b\u0006\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\t¨\u0006\u000f"}, d2 = {"LV7/D;", "", "<init>", "()V", "", "LV7/C;", "b", "Ljava/util/List;", "c", "()Ljava/util/List;", "requiredInformation", "optionalInformation", "d", "a", "directLoggedInAccountBasicInformation", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f12004a = new D();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final List<C> requiredInformation = C4423q.n(C.FACILITY_INFORMATION, C.PARK_AREAS, C.FACILITY_FILTERS);

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final List<C> optionalInformation = C4423q.n(C.PARK_CONDITION, C.FACILITY_SCHEDULES, C.FACILITY_CONDITIONS, C.SPOTLIGHT);

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final List<C> directLoggedInAccountBasicInformation = C4423q.n(C.USER_PROFILE, C.SMART_KEY_STATUS, C.PHOTO_KEYS);

    private D() {
    }

    public final List<C> a() {
        return directLoggedInAccountBasicInformation;
    }

    public final List<C> b() {
        return optionalInformation;
    }

    public final List<C> c() {
        return requiredInformation;
    }
}
