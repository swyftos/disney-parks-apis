package jm;

import com.disney.wdpro.dash.dao.f0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Ljm/f;", "", "", "permissionName", "analyticsName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getPermissionName", "()Ljava/lang/String;", "getAnalyticsName", "Companion", "a", "LOCATION_COURSE", "LOCATION", "BACKGROUND_LOCATION", "CAMERA", "STORAGE", "ACCOUNTS", "BLUETOOTH_SCAN", "BLUETOOTH_CONNECT", "BLUETOOTH_ADVERTISE", "MICROPHONE", "NOTIFICATIONS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum f {
    LOCATION_COURSE("android.permission.ACCESS_COARSE_LOCATION", "Location"),
    LOCATION("android.permission.ACCESS_FINE_LOCATION", "Location"),
    BACKGROUND_LOCATION("android.permission.ACCESS_BACKGROUND_LOCATION", "BackgroundLocation"),
    CAMERA("android.permission.CAMERA", "Camera"),
    STORAGE("android.permission.WRITE_EXTERNAL_STORAGE", "Storage"),
    ACCOUNTS("android.permission.GET_ACCOUNTS", "Accounts"),
    BLUETOOTH_SCAN("android.permission.BLUETOOTH_SCAN", "Bluetooth scan"),
    BLUETOOTH_CONNECT("android.permission.BLUETOOTH_CONNECT", "Bluetooth connect"),
    BLUETOOTH_ADVERTISE("android.permission.BLUETOOTH_ADVERTISE", "Bluetooth advertise"),
    MICROPHONE("android.permission.RECORD_AUDIO", "Microphone"),
    NOTIFICATIONS("android.permission.POST_NOTIFICATIONS", "Notifications");


    @NotNull
    private final String analyticsName;

    @NotNull
    private final String permissionName;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: jm.f$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljm/f$a;", "", "<init>", "()V", "", f0.NAME_PROPERTY, "Ljm/f;", "a", "(Ljava/lang/String;)Ljm/f;", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final f a(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, f0.NAME_PROPERTY);
            for (f fVar : f.values()) {
                if (Intrinsics.areEqual(fVar.getPermissionName(), name)) {
                    return fVar;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    f(String str, String str2) {
        this.permissionName = str;
        this.analyticsName = str2;
    }

    @NotNull
    public static EnumEntries<f> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    @NotNull
    public final String getPermissionName() {
        return this.permissionName;
    }
}
