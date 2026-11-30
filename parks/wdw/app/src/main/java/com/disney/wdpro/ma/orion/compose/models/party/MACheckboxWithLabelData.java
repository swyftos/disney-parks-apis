package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.orion.compose.models.MALabelTextStyleConfiguration;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MACheckboxWithLabelData;", "", AnnotatedPrivateKey.LABEL, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "labelTextStyleConfiguration", "Lcom/disney/wdpro/ma/orion/compose/models/MALabelTextStyleConfiguration;", "checked", "", "onCheckedChange", "Lkotlin/Function1;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/compose/models/MALabelTextStyleConfiguration;ZLkotlin/jvm/functions/Function1;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLabelTextStyleConfiguration", "()Lcom/disney/wdpro/ma/orion/compose/models/MALabelTextStyleConfiguration;", "getChecked", "()Z", "getOnCheckedChange", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MACheckboxWithLabelData {
    public static final int $stable = 8;
    private final boolean checked;

    @NotNull
    private final TextWithAccessibility label;

    @NotNull
    private final MALabelTextStyleConfiguration labelTextStyleConfiguration;

    @NotNull
    private final Function1<Boolean, Unit> onCheckedChange;

    /* JADX WARN: Multi-variable type inference failed */
    public MACheckboxWithLabelData(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MALabelTextStyleConfiguration mALabelTextStyleConfiguration, boolean z, @NotNull Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(mALabelTextStyleConfiguration, "labelTextStyleConfiguration");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        this.label = textWithAccessibility;
        this.labelTextStyleConfiguration = mALabelTextStyleConfiguration;
        this.checked = z;
        this.onCheckedChange = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MACheckboxWithLabelData copy$default(MACheckboxWithLabelData mACheckboxWithLabelData, TextWithAccessibility textWithAccessibility, MALabelTextStyleConfiguration mALabelTextStyleConfiguration, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            textWithAccessibility = mACheckboxWithLabelData.label;
        }
        if ((i & 2) != 0) {
            mALabelTextStyleConfiguration = mACheckboxWithLabelData.labelTextStyleConfiguration;
        }
        if ((i & 4) != 0) {
            z = mACheckboxWithLabelData.checked;
        }
        if ((i & 8) != 0) {
            function1 = mACheckboxWithLabelData.onCheckedChange;
        }
        return mACheckboxWithLabelData.copy(textWithAccessibility, mALabelTextStyleConfiguration, z, function1);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getLabel() {
        return this.label;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MALabelTextStyleConfiguration getLabelTextStyleConfiguration() {
        return this.labelTextStyleConfiguration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    public final Function1<Boolean, Unit> component4() {
        return this.onCheckedChange;
    }

    @NotNull
    public final MACheckboxWithLabelData copy(@NotNull TextWithAccessibility label, @NotNull MALabelTextStyleConfiguration labelTextStyleConfiguration, boolean checked, @NotNull Function1<? super Boolean, Unit> onCheckedChange) {
        Intrinsics.checkNotNullParameter(label, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(labelTextStyleConfiguration, "labelTextStyleConfiguration");
        Intrinsics.checkNotNullParameter(onCheckedChange, "onCheckedChange");
        return new MACheckboxWithLabelData(label, labelTextStyleConfiguration, checked, onCheckedChange);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MACheckboxWithLabelData)) {
            return false;
        }
        MACheckboxWithLabelData mACheckboxWithLabelData = (MACheckboxWithLabelData) other;
        return Intrinsics.areEqual(this.label, mACheckboxWithLabelData.label) && Intrinsics.areEqual(this.labelTextStyleConfiguration, mACheckboxWithLabelData.labelTextStyleConfiguration) && this.checked == mACheckboxWithLabelData.checked && Intrinsics.areEqual(this.onCheckedChange, mACheckboxWithLabelData.onCheckedChange);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    @NotNull
    public final TextWithAccessibility getLabel() {
        return this.label;
    }

    @NotNull
    public final MALabelTextStyleConfiguration getLabelTextStyleConfiguration() {
        return this.labelTextStyleConfiguration;
    }

    @NotNull
    public final Function1<Boolean, Unit> getOnCheckedChange() {
        return this.onCheckedChange;
    }

    public int hashCode() {
        return (((((this.label.hashCode() * 31) + this.labelTextStyleConfiguration.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + this.onCheckedChange.hashCode();
    }

    @NotNull
    public String toString() {
        return "MACheckboxWithLabelData(label=" + this.label + ", labelTextStyleConfiguration=" + this.labelTextStyleConfiguration + ", checked=" + this.checked + ", onCheckedChange=" + this.onCheckedChange + ")";
    }

    public /* synthetic */ MACheckboxWithLabelData(TextWithAccessibility textWithAccessibility, MALabelTextStyleConfiguration mALabelTextStyleConfiguration, boolean z, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, (i & 2) != 0 ? MACheckboxWithLabelDefaults.INSTANCE.getDefaultLabelTextStyleConfiguration() : mALabelTextStyleConfiguration, z, function1);
    }
}
