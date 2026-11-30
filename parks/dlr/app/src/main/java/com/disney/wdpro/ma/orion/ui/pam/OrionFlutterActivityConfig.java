package com.disney.wdpro.ma.orion.ui.pam;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.embedding.android.FlutterActivityLaunchConfigs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/OrionFlutterActivityConfig;", "Landroid/os/Parcelable;", "initialRoute", "", "dartEntrypoint", "backgroundMode", "Lio/flutter/embedding/android/FlutterActivityLaunchConfigs$BackgroundMode;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lio/flutter/embedding/android/FlutterActivityLaunchConfigs$BackgroundMode;)V", "getInitialRoute", "()Ljava/lang/String;", "getDartEntrypoint", "getBackgroundMode", "()Lio/flutter/embedding/android/FlutterActivityLaunchConfigs$BackgroundMode;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionFlutterActivityConfig implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<OrionFlutterActivityConfig> CREATOR = new Creator();

    @NotNull
    private final FlutterActivityLaunchConfigs.BackgroundMode backgroundMode;

    @NotNull
    private final String dartEntrypoint;

    @NotNull
    private final String initialRoute;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionFlutterActivityConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlutterActivityConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionFlutterActivityConfig(parcel.readString(), parcel.readString(), FlutterActivityLaunchConfigs.BackgroundMode.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionFlutterActivityConfig[] newArray(int i) {
            return new OrionFlutterActivityConfig[i];
        }
    }

    public OrionFlutterActivityConfig(@NotNull String str, @NotNull String str2, @NotNull FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
        Intrinsics.checkNotNullParameter(str, "initialRoute");
        Intrinsics.checkNotNullParameter(str2, "dartEntrypoint");
        Intrinsics.checkNotNullParameter(backgroundMode, "backgroundMode");
        this.initialRoute = str;
        this.dartEntrypoint = str2;
        this.backgroundMode = backgroundMode;
    }

    public static /* synthetic */ OrionFlutterActivityConfig copy$default(OrionFlutterActivityConfig orionFlutterActivityConfig, String str, String str2, FlutterActivityLaunchConfigs.BackgroundMode backgroundMode, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionFlutterActivityConfig.initialRoute;
        }
        if ((i & 2) != 0) {
            str2 = orionFlutterActivityConfig.dartEntrypoint;
        }
        if ((i & 4) != 0) {
            backgroundMode = orionFlutterActivityConfig.backgroundMode;
        }
        return orionFlutterActivityConfig.copy(str, str2, backgroundMode);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInitialRoute() {
        return this.initialRoute;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDartEntrypoint() {
        return this.dartEntrypoint;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FlutterActivityLaunchConfigs.BackgroundMode getBackgroundMode() {
        return this.backgroundMode;
    }

    @NotNull
    public final OrionFlutterActivityConfig copy(@NotNull String initialRoute, @NotNull String dartEntrypoint, @NotNull FlutterActivityLaunchConfigs.BackgroundMode backgroundMode) {
        Intrinsics.checkNotNullParameter(initialRoute, "initialRoute");
        Intrinsics.checkNotNullParameter(dartEntrypoint, "dartEntrypoint");
        Intrinsics.checkNotNullParameter(backgroundMode, "backgroundMode");
        return new OrionFlutterActivityConfig(initialRoute, dartEntrypoint, backgroundMode);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionFlutterActivityConfig)) {
            return false;
        }
        OrionFlutterActivityConfig orionFlutterActivityConfig = (OrionFlutterActivityConfig) other;
        return Intrinsics.areEqual(this.initialRoute, orionFlutterActivityConfig.initialRoute) && Intrinsics.areEqual(this.dartEntrypoint, orionFlutterActivityConfig.dartEntrypoint) && this.backgroundMode == orionFlutterActivityConfig.backgroundMode;
    }

    @NotNull
    public final FlutterActivityLaunchConfigs.BackgroundMode getBackgroundMode() {
        return this.backgroundMode;
    }

    @NotNull
    public final String getDartEntrypoint() {
        return this.dartEntrypoint;
    }

    @NotNull
    public final String getInitialRoute() {
        return this.initialRoute;
    }

    public int hashCode() {
        return (((this.initialRoute.hashCode() * 31) + this.dartEntrypoint.hashCode()) * 31) + this.backgroundMode.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionFlutterActivityConfig(initialRoute=" + this.initialRoute + ", dartEntrypoint=" + this.dartEntrypoint + ", backgroundMode=" + this.backgroundMode + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.initialRoute);
        dest.writeString(this.dartEntrypoint);
        dest.writeString(this.backgroundMode.name());
    }

    public /* synthetic */ OrionFlutterActivityConfig(String str, String str2, FlutterActivityLaunchConfigs.BackgroundMode backgroundMode, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? MagicAccessFlutterConstants.ENTRY_POINT : str2, (i & 4) != 0 ? FlutterActivityLaunchConfigs.BackgroundMode.opaque : backgroundMode);
    }
}
