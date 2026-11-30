package com.disney.wdpro.ma.support.hyperion.group.selection_rules;

import com.disney.wdpro.ma.support.hyperion.button.MAHyperionRadioIconButton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "", "<init>", "()V", "SelectFirstAvailable", "SelectRadioButton", "SelectNone", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectFirstAvailable;", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectNone;", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectRadioButton;", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MADefaultRadioButtonSelectionRules {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectFirstAvailable;", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectFirstAvailable extends MADefaultRadioButtonSelectionRules {

        @NotNull
        public static final SelectFirstAvailable INSTANCE = new SelectFirstAvailable();

        private SelectFirstAvailable() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectNone;", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "<init>", "()V", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SelectNone extends MADefaultRadioButtonSelectionRules {

        @NotNull
        public static final SelectNone INSTANCE = new SelectNone();

        private SelectNone() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules$SelectRadioButton;", "Lcom/disney/wdpro/ma/support/hyperion/group/selection_rules/MADefaultRadioButtonSelectionRules;", "radioButton", "Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "<init>", "(Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;)V", "getRadioButton", "()Lcom/disney/wdpro/ma/support/hyperion/button/MAHyperionRadioIconButton;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "ma-hyperion_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SelectRadioButton extends MADefaultRadioButtonSelectionRules {

        @NotNull
        private final MAHyperionRadioIconButton radioButton;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SelectRadioButton(@NotNull MAHyperionRadioIconButton mAHyperionRadioIconButton) {
            super(null);
            Intrinsics.checkNotNullParameter(mAHyperionRadioIconButton, "radioButton");
            this.radioButton = mAHyperionRadioIconButton;
        }

        public static /* synthetic */ SelectRadioButton copy$default(SelectRadioButton selectRadioButton, MAHyperionRadioIconButton mAHyperionRadioIconButton, int i, Object obj) {
            if ((i & 1) != 0) {
                mAHyperionRadioIconButton = selectRadioButton.radioButton;
            }
            return selectRadioButton.copy(mAHyperionRadioIconButton);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAHyperionRadioIconButton getRadioButton() {
            return this.radioButton;
        }

        @NotNull
        public final SelectRadioButton copy(@NotNull MAHyperionRadioIconButton radioButton) {
            Intrinsics.checkNotNullParameter(radioButton, "radioButton");
            return new SelectRadioButton(radioButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SelectRadioButton) && Intrinsics.areEqual(this.radioButton, ((SelectRadioButton) other).radioButton);
        }

        @NotNull
        public final MAHyperionRadioIconButton getRadioButton() {
            return this.radioButton;
        }

        public int hashCode() {
            return this.radioButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectRadioButton(radioButton=" + this.radioButton + ")";
        }
    }

    public /* synthetic */ MADefaultRadioButtonSelectionRules(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MADefaultRadioButtonSelectionRules() {
    }
}
