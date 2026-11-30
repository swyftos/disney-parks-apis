package com.disney.wdpro.magicble.utils.analytics;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0006\u0010\u0016\u001a\u00020\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/magicble/utils/analytics/MbleAnalyticsState;", "", "optIn", "", "geofenceState", "", "vmmsApiFailCode", "startAdvReason", "startAdvFailReason", "stopAdvReason", "<init>", "(ZLjava/lang/Integer;IIII)V", "getOptIn", "()Z", "getGeofenceState", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getVmmsApiFailCode", "()I", "getStartAdvReason", "getStartAdvFailReason", "getStopAdvReason", "getFormattedString", "", "Companion", "magic-ble-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MbleAnalyticsState {

    @Nullable
    private final Integer geofenceState;
    private final boolean optIn;
    private final int startAdvFailReason;
    private final int startAdvReason;
    private final int stopAdvReason;
    private final int vmmsApiFailCode;

    @NotNull
    private static final String MBLE_INIT_DATA_OPTIN_KEY = "mOptIn";

    @NotNull
    private static final String MBLE_INIT_DATA_GEO_KEY = "mGeo";

    @NotNull
    private static final String MBLE_INIT_DATA_API_FAIL_CODE_KEY = "mApiFailCode";

    @NotNull
    private static final String MBLE_INIT_DATA_START_ADV_KEY = "mStartAdv";

    @NotNull
    private static final String MBLE_INIT_DATA_START_ADV_FAIL_KEY = "mStartAdvFailReason";

    @NotNull
    private static final String MBLE_INIT_DATA_STOP_ADV_KEY = "mStopAdv";

    @NotNull
    private static final String MBLE_INIT_DATA_SEPARATOR = ",";
    private static final int MBLE_STATE_DATA_DEFAULT_VALUE = -1;
    private static final int MBLE_STATE_DATA_DEFAULT_GEO_VALUE = -2;

    public MbleAnalyticsState(boolean z, @Nullable Integer num, int i, int i2, int i3, int i4) {
        this.optIn = z;
        this.geofenceState = num;
        this.vmmsApiFailCode = i;
        this.startAdvReason = i2;
        this.startAdvFailReason = i3;
        this.stopAdvReason = i4;
    }

    @NotNull
    public final String getFormattedString() {
        StringBuilder sb = new StringBuilder();
        boolean z = this.optIn;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(MBLE_INIT_DATA_OPTIN_KEY + ":%d,", Arrays.copyOf(new Object[]{Integer.valueOf(z ? 1 : 0)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        Integer num = this.geofenceState;
        int i = MBLE_STATE_DATA_DEFAULT_GEO_VALUE;
        if (num != null && num.intValue() == i) {
            sb.append(MBLE_INIT_DATA_SEPARATOR);
        } else {
            String str2 = String.format(MBLE_INIT_DATA_GEO_KEY + ":%d,", Arrays.copyOf(new Object[]{this.geofenceState}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            sb.append(str2);
        }
        int i2 = this.vmmsApiFailCode;
        int i3 = MBLE_STATE_DATA_DEFAULT_VALUE;
        if (i2 == i3) {
            sb.append(MBLE_INIT_DATA_SEPARATOR);
        } else {
            String str3 = String.format(MBLE_INIT_DATA_API_FAIL_CODE_KEY + ":%d,", Arrays.copyOf(new Object[]{Integer.valueOf(this.vmmsApiFailCode)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            sb.append(str3);
        }
        if (this.startAdvReason == i3) {
            sb.append(MBLE_INIT_DATA_SEPARATOR);
        } else {
            String str4 = String.format(MBLE_INIT_DATA_START_ADV_KEY + ":%d,", Arrays.copyOf(new Object[]{Integer.valueOf(this.startAdvReason)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            sb.append(str4);
        }
        if (this.startAdvFailReason == i3) {
            sb.append(MBLE_INIT_DATA_SEPARATOR);
        } else {
            String str5 = String.format(MBLE_INIT_DATA_START_ADV_FAIL_KEY + ":%d,", Arrays.copyOf(new Object[]{Integer.valueOf(this.startAdvFailReason)}, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            sb.append(str5);
        }
        if (this.stopAdvReason != i3) {
            String str6 = String.format(MBLE_INIT_DATA_STOP_ADV_KEY + ":%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.stopAdvReason)}, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            sb.append(str6);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public final Integer getGeofenceState() {
        return this.geofenceState;
    }

    public final boolean getOptIn() {
        return this.optIn;
    }

    public final int getStartAdvFailReason() {
        return this.startAdvFailReason;
    }

    public final int getStartAdvReason() {
        return this.startAdvReason;
    }

    public final int getStopAdvReason() {
        return this.stopAdvReason;
    }

    public final int getVmmsApiFailCode() {
        return this.vmmsApiFailCode;
    }

    public /* synthetic */ MbleAnalyticsState(boolean z, Integer num, int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i5 & 2) != 0 ? Integer.valueOf(MBLE_STATE_DATA_DEFAULT_GEO_VALUE) : num, (i5 & 4) != 0 ? MBLE_STATE_DATA_DEFAULT_VALUE : i, (i5 & 8) != 0 ? MBLE_STATE_DATA_DEFAULT_VALUE : i2, (i5 & 16) != 0 ? MBLE_STATE_DATA_DEFAULT_VALUE : i3, (i5 & 32) != 0 ? MBLE_STATE_DATA_DEFAULT_VALUE : i4);
    }
}
