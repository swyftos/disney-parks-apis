package com.disney.wdpro.park.checklist.dao;

import androidx.annotation.Keep;
import com.disney.wdpro.facility.flex.IconDTO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/park/checklist/dao/CheckboxIconDto;", "", "background", "Lcom/disney/wdpro/facility/flex/IconDTO;", "primaryIcon", "accessibility", "", "accessibilityAction", "<init>", "(Lcom/disney/wdpro/facility/flex/IconDTO;Lcom/disney/wdpro/facility/flex/IconDTO;Ljava/lang/String;Ljava/lang/String;)V", "getBackground", "()Lcom/disney/wdpro/facility/flex/IconDTO;", "getPrimaryIcon", "getAccessibility", "()Ljava/lang/String;", "getAccessibilityAction", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckboxIconDto {
    public static final int $stable = 8;

    @Nullable
    private final String accessibility;

    @Nullable
    private final String accessibilityAction;

    @Nullable
    private final IconDTO background;

    @Nullable
    private final IconDTO primaryIcon;

    public CheckboxIconDto(@Nullable IconDTO iconDTO, @Nullable IconDTO iconDTO2, @Nullable String str, @Nullable String str2) {
        this.background = iconDTO;
        this.primaryIcon = iconDTO2;
        this.accessibility = str;
        this.accessibilityAction = str2;
    }

    public static /* synthetic */ CheckboxIconDto copy$default(CheckboxIconDto checkboxIconDto, IconDTO iconDTO, IconDTO iconDTO2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            iconDTO = checkboxIconDto.background;
        }
        if ((i & 2) != 0) {
            iconDTO2 = checkboxIconDto.primaryIcon;
        }
        if ((i & 4) != 0) {
            str = checkboxIconDto.accessibility;
        }
        if ((i & 8) != 0) {
            str2 = checkboxIconDto.accessibilityAction;
        }
        return checkboxIconDto.copy(iconDTO, iconDTO2, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IconDTO getBackground() {
        return this.background;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IconDTO getPrimaryIcon() {
        return this.primaryIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAccessibilityAction() {
        return this.accessibilityAction;
    }

    @NotNull
    public final CheckboxIconDto copy(@Nullable IconDTO background, @Nullable IconDTO primaryIcon, @Nullable String accessibility, @Nullable String accessibilityAction) {
        return new CheckboxIconDto(background, primaryIcon, accessibility, accessibilityAction);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckboxIconDto)) {
            return false;
        }
        CheckboxIconDto checkboxIconDto = (CheckboxIconDto) other;
        return Intrinsics.areEqual(this.background, checkboxIconDto.background) && Intrinsics.areEqual(this.primaryIcon, checkboxIconDto.primaryIcon) && Intrinsics.areEqual(this.accessibility, checkboxIconDto.accessibility) && Intrinsics.areEqual(this.accessibilityAction, checkboxIconDto.accessibilityAction);
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getAccessibilityAction() {
        return this.accessibilityAction;
    }

    @Nullable
    public final IconDTO getBackground() {
        return this.background;
    }

    @Nullable
    public final IconDTO getPrimaryIcon() {
        return this.primaryIcon;
    }

    public int hashCode() {
        IconDTO iconDTO = this.background;
        int iHashCode = (iconDTO == null ? 0 : iconDTO.hashCode()) * 31;
        IconDTO iconDTO2 = this.primaryIcon;
        int iHashCode2 = (iHashCode + (iconDTO2 == null ? 0 : iconDTO2.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityAction;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckboxIconDto(background=" + this.background + ", primaryIcon=" + this.primaryIcon + ", accessibility=" + this.accessibility + ", accessibilityAction=" + this.accessibilityAction + ")";
    }

    public /* synthetic */ CheckboxIconDto(IconDTO iconDTO, IconDTO iconDTO2, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : iconDTO, (i & 2) != 0 ? null : iconDTO2, str, (i & 8) != 0 ? null : str2);
    }
}
