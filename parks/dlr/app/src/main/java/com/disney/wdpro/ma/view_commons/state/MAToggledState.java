package com.disney.wdpro.ma.view_commons.state;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "", "<init>", "()V", "Hidden", "Disabled", "Enabled", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Disabled;", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Enabled;", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Hidden;", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class MAToggledState {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Disabled;", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "isSelected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Disabled extends MAToggledState {
        private final boolean isSelected;

        public Disabled(boolean z) {
            super(null);
            this.isSelected = z;
        }

        public static /* synthetic */ Disabled copy$default(Disabled disabled, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = disabled.isSelected;
            }
            return disabled.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final Disabled copy(boolean isSelected) {
            return new Disabled(isSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disabled) && this.isSelected == ((Disabled) other).isSelected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSelected);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "Disabled(isSelected=" + this.isSelected + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Enabled;", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "isSelected", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Enabled extends MAToggledState {
        private final boolean isSelected;

        public Enabled(boolean z) {
            super(null);
            this.isSelected = z;
        }

        public static /* synthetic */ Enabled copy$default(Enabled enabled, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = enabled.isSelected;
            }
            return enabled.copy(z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        public final Enabled copy(boolean isSelected) {
            return new Enabled(isSelected);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Enabled) && this.isSelected == ((Enabled) other).isSelected;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isSelected);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "Enabled(isSelected=" + this.isSelected + ")";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/view_commons/state/MAToggledState$Hidden;", "Lcom/disney/wdpro/ma/view_commons/state/MAToggledState;", "<init>", "()V", "ma-view-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Hidden extends MAToggledState {

        @NotNull
        public static final Hidden INSTANCE = new Hidden();

        private Hidden() {
            super(null);
        }
    }

    public /* synthetic */ MAToggledState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private MAToggledState() {
    }
}
