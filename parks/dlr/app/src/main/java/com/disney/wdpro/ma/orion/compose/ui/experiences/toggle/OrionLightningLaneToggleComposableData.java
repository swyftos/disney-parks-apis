package com.disney.wdpro.ma.orion.compose.ui.experiences.toggle;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleComposableData;", "", "checked", "", "textConfiguration", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;", "contentDescription", "", "onCheckedChange", "Lkotlin/Function1;", "", "<init>", "(ZLcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getChecked", "()Z", "getTextConfiguration", "()Lcom/disney/wdpro/ma/orion/compose/ui/experiences/toggle/OrionLightningLaneToggleTextConfiguration;", "getContentDescription", "()Ljava/lang/String;", "getOnCheckedChange", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionLightningLaneToggleComposableData {
    public static final int $stable = 0;
    private final boolean checked;

    @NotNull
    private final String contentDescription;

    @NotNull
    private final Function1<Boolean, Unit> onCheckedChange;

    @NotNull
    private final OrionLightningLaneToggleTextConfiguration textConfiguration;

    /* JADX WARN: Multi-variable type inference failed */
    public OrionLightningLaneToggleComposableData(boolean z, @NotNull OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, @NotNull String str, @NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(orionLightningLaneToggleTextConfiguration, "textConfiguration");
        Intrinsics.checkNotNullParameter(str, "contentDescription");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        this.checked = z;
        this.textConfiguration = orionLightningLaneToggleTextConfiguration;
        this.contentDescription = str;
        this.onCheckedChange = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionLightningLaneToggleComposableData copy$default(OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData, boolean z, OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionLightningLaneToggleComposableData.checked;
        }
        if ((i & 2) != 0) {
            orionLightningLaneToggleTextConfiguration = orionLightningLaneToggleComposableData.textConfiguration;
        }
        if ((i & 4) != 0) {
            str = orionLightningLaneToggleComposableData.contentDescription;
        }
        if ((i & 8) != 0) {
            function1 = orionLightningLaneToggleComposableData.onCheckedChange;
        }
        return orionLightningLaneToggleComposableData.copy(z, orionLightningLaneToggleTextConfiguration, str, function1);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionLightningLaneToggleTextConfiguration getTextConfiguration() {
        return this.textConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final Function1<Boolean, Unit> component4() {
        return this.onCheckedChange;
    }

    @NotNull
    public final OrionLightningLaneToggleComposableData copy(boolean checked, @NotNull OrionLightningLaneToggleTextConfiguration textConfiguration, @NotNull String contentDescription, @NotNull Function1<? super Boolean, Unit> onCheckedChange) {
        Intrinsics.checkNotNullParameter(textConfiguration, "textConfiguration");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        return new OrionLightningLaneToggleComposableData(checked, textConfiguration, contentDescription, onCheckedChange);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionLightningLaneToggleComposableData)) {
            return false;
        }
        OrionLightningLaneToggleComposableData orionLightningLaneToggleComposableData = (OrionLightningLaneToggleComposableData) other;
        return this.checked == orionLightningLaneToggleComposableData.checked && Intrinsics.areEqual(this.textConfiguration, orionLightningLaneToggleComposableData.textConfiguration) && Intrinsics.areEqual(this.contentDescription, orionLightningLaneToggleComposableData.contentDescription) && Intrinsics.areEqual(this.onCheckedChange, orionLightningLaneToggleComposableData.onCheckedChange);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    public final Function1<Boolean, Unit> getOnCheckedChange() {
        return this.onCheckedChange;
    }

    @NotNull
    public final OrionLightningLaneToggleTextConfiguration getTextConfiguration() {
        return this.textConfiguration;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.checked) * 31) + this.textConfiguration.hashCode()) * 31) + this.contentDescription.hashCode()) * 31) + this.onCheckedChange.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionLightningLaneToggleComposableData(checked=" + this.checked + ", textConfiguration=" + this.textConfiguration + ", contentDescription=" + this.contentDescription + ", onCheckedChange=" + this.onCheckedChange + ")";
    }

    public /* synthetic */ OrionLightningLaneToggleComposableData(boolean z, OrionLightningLaneToggleTextConfiguration orionLightningLaneToggleTextConfiguration, String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, orionLightningLaneToggleTextConfiguration, (i & 4) != 0 ? "" : str, function1);
    }
}
