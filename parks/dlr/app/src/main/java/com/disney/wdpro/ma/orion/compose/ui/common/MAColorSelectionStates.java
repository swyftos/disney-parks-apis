package com.disney.wdpro.ma.orion.compose.ui.common;

import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.looksery.sdk.nlo.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/common/MAColorSelectionStates;", "", "enabled", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "pressed", BuildConfig.LIB_CAMPLAT_CUSTOM_MEMORY_ALLOCATION_PROFILE_OPTION, "<init>", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "getEnabled", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getPressed", "getDisabled", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAColorSelectionStates {
    public static final int $stable = 8;

    @NotNull
    private final MAColorType disabled;

    @NotNull
    private final MAColorType enabled;

    @NotNull
    private final MAColorType pressed;

    public MAColorSelectionStates(@NotNull MAColorType mAColorType, @NotNull MAColorType mAColorType2, @NotNull MAColorType mAColorType3) {
        Intrinsics.checkNotNullParameter(mAColorType, "enabled");
        Intrinsics.checkNotNullParameter(mAColorType2, "pressed");
        Intrinsics.checkNotNullParameter(mAColorType3, BuildConfig.LIB_CAMPLAT_CUSTOM_MEMORY_ALLOCATION_PROFILE_OPTION);
        this.enabled = mAColorType;
        this.pressed = mAColorType2;
        this.disabled = mAColorType3;
    }

    public static /* synthetic */ MAColorSelectionStates copy$default(MAColorSelectionStates mAColorSelectionStates, MAColorType mAColorType, MAColorType mAColorType2, MAColorType mAColorType3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAColorType = mAColorSelectionStates.enabled;
        }
        if ((i & 2) != 0) {
            mAColorType2 = mAColorSelectionStates.pressed;
        }
        if ((i & 4) != 0) {
            mAColorType3 = mAColorSelectionStates.disabled;
        }
        return mAColorSelectionStates.copy(mAColorType, mAColorType2, mAColorType3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAColorType getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAColorType getPressed() {
        return this.pressed;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAColorType getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final MAColorSelectionStates copy(@NotNull MAColorType enabled, @NotNull MAColorType pressed, @NotNull MAColorType disabled) {
        Intrinsics.checkNotNullParameter(enabled, "enabled");
        Intrinsics.checkNotNullParameter(pressed, "pressed");
        Intrinsics.checkNotNullParameter(disabled, BuildConfig.LIB_CAMPLAT_CUSTOM_MEMORY_ALLOCATION_PROFILE_OPTION);
        return new MAColorSelectionStates(enabled, pressed, disabled);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAColorSelectionStates)) {
            return false;
        }
        MAColorSelectionStates mAColorSelectionStates = (MAColorSelectionStates) other;
        return Intrinsics.areEqual(this.enabled, mAColorSelectionStates.enabled) && Intrinsics.areEqual(this.pressed, mAColorSelectionStates.pressed) && Intrinsics.areEqual(this.disabled, mAColorSelectionStates.disabled);
    }

    @NotNull
    public final MAColorType getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final MAColorType getEnabled() {
        return this.enabled;
    }

    @NotNull
    public final MAColorType getPressed() {
        return this.pressed;
    }

    public int hashCode() {
        return (((this.enabled.hashCode() * 31) + this.pressed.hashCode()) * 31) + this.disabled.hashCode();
    }

    @NotNull
    public String toString() {
        return "MAColorSelectionStates(enabled=" + this.enabled + ", pressed=" + this.pressed + ", disabled=" + this.disabled + ")";
    }
}
