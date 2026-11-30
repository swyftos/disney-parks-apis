package com.disney.wdpro.dinecheckin;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B7\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "", "locationCoordinatesOverride", "", "locationOffsetMetersOverride", "locationOffsetBearingDegreesOverride", "enableNewRelicLogs", "", "byPassGeolocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)V", "getLocationCoordinatesOverride", "()Ljava/lang/String;", "getLocationOffsetMetersOverride", "getLocationOffsetBearingDegreesOverride", "getEnableNewRelicLogs", "()Z", "getByPassGeolocation", "Builder", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DineCheckInConfiguration {
    public static final int $stable = 0;
    private final boolean byPassGeolocation;
    private final boolean enableNewRelicLogs;

    @Nullable
    private final String locationCoordinatesOverride;

    @Nullable
    private final String locationOffsetBearingDegreesOverride;

    @Nullable
    private final String locationOffsetMetersOverride;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration$Builder;", "", "<init>", "()V", "locationCoordinatesOverride", "", "locationOffsetMetersOverride", "locationOffsetBearingDegreesOverride", "enableNewRelicLogs", "", "byPassGeolocation", "setLocationCoordinates", "locationCoordinates", "setLocationOffsetMeters", "meters", "setLocationOffsetBearingDegrees", "bearingDegrees", "setEnableNewRelicLogs", "build", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDineCheckInConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineCheckInConfiguration.kt\ncom/disney/wdpro/dinecheckin/DineCheckInConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,62:1\n1#2:63\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;
        private boolean byPassGeolocation;
        private boolean enableNewRelicLogs;

        @Nullable
        private String locationCoordinatesOverride;

        @Nullable
        private String locationOffsetBearingDegreesOverride;

        @Nullable
        private String locationOffsetMetersOverride;

        @NotNull
        public final DineCheckInConfiguration build() {
            return new DineCheckInConfiguration(this.locationCoordinatesOverride, this.locationOffsetMetersOverride, this.locationOffsetBearingDegreesOverride, this.enableNewRelicLogs, this.byPassGeolocation, null);
        }

        @NotNull
        public final Builder byPassGeolocation(boolean byPassGeolocation) {
            this.byPassGeolocation = byPassGeolocation;
            return this;
        }

        @NotNull
        public final Builder setEnableNewRelicLogs(boolean enableNewRelicLogs) {
            this.enableNewRelicLogs = enableNewRelicLogs;
            return this;
        }

        @NotNull
        public final Builder setLocationCoordinates(@Nullable String locationCoordinates) {
            this.locationCoordinatesOverride = locationCoordinates;
            return this;
        }

        @NotNull
        public final Builder setLocationOffsetBearingDegrees(@Nullable String bearingDegrees) {
            this.locationOffsetBearingDegreesOverride = bearingDegrees;
            return this;
        }

        @NotNull
        public final Builder setLocationOffsetMeters(@Nullable String meters) {
            this.locationOffsetMetersOverride = meters;
            return this;
        }
    }

    public /* synthetic */ DineCheckInConfiguration(String str, String str2, String str3, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, z2);
    }

    public final boolean getByPassGeolocation() {
        return this.byPassGeolocation;
    }

    public final boolean getEnableNewRelicLogs() {
        return this.enableNewRelicLogs;
    }

    @Nullable
    public final String getLocationCoordinatesOverride() {
        return this.locationCoordinatesOverride;
    }

    @Nullable
    public final String getLocationOffsetBearingDegreesOverride() {
        return this.locationOffsetBearingDegreesOverride;
    }

    @Nullable
    public final String getLocationOffsetMetersOverride() {
        return this.locationOffsetMetersOverride;
    }

    private DineCheckInConfiguration(String str, String str2, String str3, boolean z, boolean z2) {
        this.locationCoordinatesOverride = str;
        this.locationOffsetMetersOverride = str2;
        this.locationOffsetBearingDegreesOverride = str3;
        this.enableNewRelicLogs = z;
        this.byPassGeolocation = z2;
    }
}
