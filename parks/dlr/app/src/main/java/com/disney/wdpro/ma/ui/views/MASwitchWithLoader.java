package com.disney.wdpro.ma.ui.views;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.databinding.MaSwitchWithLoaderBinding;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes19.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0002)*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0012\u0010\u001d\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0012H\u0002J\u0012\u0010\u001f\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\"\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#H\u0002J \u0010&\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\b2\u0006\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaSwitchWithLoaderBinding;", "enabledAndCheckedStates", "", "", "[[I", "loaderConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "initialize", "", "colors", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "config", "setSwitchState", "switchState", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "isChecked", "", "showLoader", "setSwitchToLoaderHeight", "setSwitchColors", "getTintList", "Landroid/content/res/ColorStateList;", "enabledCheckedColor", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "enabledNotCheckedColor", "disabledColor", "getColorArray", "enabledColorChecked", "enabledColorNotChecked", "MASwitchState", "MASwitchColors", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MASwitchWithLoader extends ConstraintLayout implements MAViewAccessibilityExtensions {

    @NotNull
    private MaSwitchWithLoaderBinding binding;

    @NotNull
    private final int[][] enabledAndCheckedStates;

    @Nullable
    private MALoaderLayout.Config loaderConfig;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "", "enabledCheckedThumb", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "enabledCheckedTrack", "enabledNotCheckedThumb", "enabledNotCheckedTrack", "disabledThumb", "disabledTrack", "<init>", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "getEnabledCheckedThumb", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getEnabledCheckedTrack", "getEnabledNotCheckedThumb", "getEnabledNotCheckedTrack", "getDisabledThumb", "getDisabledTrack", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MASwitchColors {

        @NotNull
        private final MAColorType disabledThumb;

        @NotNull
        private final MAColorType disabledTrack;

        @NotNull
        private final MAColorType enabledCheckedThumb;

        @NotNull
        private final MAColorType enabledCheckedTrack;

        @NotNull
        private final MAColorType enabledNotCheckedThumb;

        @NotNull
        private final MAColorType enabledNotCheckedTrack;

        public MASwitchColors(@NotNull MAColorType mAColorType, @NotNull MAColorType mAColorType2, @NotNull MAColorType mAColorType3, @NotNull MAColorType mAColorType4, @NotNull MAColorType mAColorType5, @NotNull MAColorType mAColorType6) {
            Intrinsics.checkNotNullParameter(mAColorType, "enabledCheckedThumb");
            Intrinsics.checkNotNullParameter(mAColorType2, "enabledCheckedTrack");
            Intrinsics.checkNotNullParameter(mAColorType3, "enabledNotCheckedThumb");
            Intrinsics.checkNotNullParameter(mAColorType4, "enabledNotCheckedTrack");
            Intrinsics.checkNotNullParameter(mAColorType5, "disabledThumb");
            Intrinsics.checkNotNullParameter(mAColorType6, "disabledTrack");
            this.enabledCheckedThumb = mAColorType;
            this.enabledCheckedTrack = mAColorType2;
            this.enabledNotCheckedThumb = mAColorType3;
            this.enabledNotCheckedTrack = mAColorType4;
            this.disabledThumb = mAColorType5;
            this.disabledTrack = mAColorType6;
        }

        public static /* synthetic */ MASwitchColors copy$default(MASwitchColors mASwitchColors, MAColorType mAColorType, MAColorType mAColorType2, MAColorType mAColorType3, MAColorType mAColorType4, MAColorType mAColorType5, MAColorType mAColorType6, int i, Object obj) {
            if ((i & 1) != 0) {
                mAColorType = mASwitchColors.enabledCheckedThumb;
            }
            if ((i & 2) != 0) {
                mAColorType2 = mASwitchColors.enabledCheckedTrack;
            }
            if ((i & 4) != 0) {
                mAColorType3 = mASwitchColors.enabledNotCheckedThumb;
            }
            if ((i & 8) != 0) {
                mAColorType4 = mASwitchColors.enabledNotCheckedTrack;
            }
            if ((i & 16) != 0) {
                mAColorType5 = mASwitchColors.disabledThumb;
            }
            if ((i & 32) != 0) {
                mAColorType6 = mASwitchColors.disabledTrack;
            }
            MAColorType mAColorType7 = mAColorType5;
            MAColorType mAColorType8 = mAColorType6;
            return mASwitchColors.copy(mAColorType, mAColorType2, mAColorType3, mAColorType4, mAColorType7, mAColorType8);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAColorType getEnabledCheckedThumb() {
            return this.enabledCheckedThumb;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAColorType getEnabledCheckedTrack() {
            return this.enabledCheckedTrack;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAColorType getEnabledNotCheckedThumb() {
            return this.enabledNotCheckedThumb;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MAColorType getEnabledNotCheckedTrack() {
            return this.enabledNotCheckedTrack;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MAColorType getDisabledThumb() {
            return this.disabledThumb;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MAColorType getDisabledTrack() {
            return this.disabledTrack;
        }

        @NotNull
        public final MASwitchColors copy(@NotNull MAColorType enabledCheckedThumb, @NotNull MAColorType enabledCheckedTrack, @NotNull MAColorType enabledNotCheckedThumb, @NotNull MAColorType enabledNotCheckedTrack, @NotNull MAColorType disabledThumb, @NotNull MAColorType disabledTrack) {
            Intrinsics.checkNotNullParameter(enabledCheckedThumb, "enabledCheckedThumb");
            Intrinsics.checkNotNullParameter(enabledCheckedTrack, "enabledCheckedTrack");
            Intrinsics.checkNotNullParameter(enabledNotCheckedThumb, "enabledNotCheckedThumb");
            Intrinsics.checkNotNullParameter(enabledNotCheckedTrack, "enabledNotCheckedTrack");
            Intrinsics.checkNotNullParameter(disabledThumb, "disabledThumb");
            Intrinsics.checkNotNullParameter(disabledTrack, "disabledTrack");
            return new MASwitchColors(enabledCheckedThumb, enabledCheckedTrack, enabledNotCheckedThumb, enabledNotCheckedTrack, disabledThumb, disabledTrack);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASwitchColors)) {
                return false;
            }
            MASwitchColors mASwitchColors = (MASwitchColors) other;
            return Intrinsics.areEqual(this.enabledCheckedThumb, mASwitchColors.enabledCheckedThumb) && Intrinsics.areEqual(this.enabledCheckedTrack, mASwitchColors.enabledCheckedTrack) && Intrinsics.areEqual(this.enabledNotCheckedThumb, mASwitchColors.enabledNotCheckedThumb) && Intrinsics.areEqual(this.enabledNotCheckedTrack, mASwitchColors.enabledNotCheckedTrack) && Intrinsics.areEqual(this.disabledThumb, mASwitchColors.disabledThumb) && Intrinsics.areEqual(this.disabledTrack, mASwitchColors.disabledTrack);
        }

        @NotNull
        public final MAColorType getDisabledThumb() {
            return this.disabledThumb;
        }

        @NotNull
        public final MAColorType getDisabledTrack() {
            return this.disabledTrack;
        }

        @NotNull
        public final MAColorType getEnabledCheckedThumb() {
            return this.enabledCheckedThumb;
        }

        @NotNull
        public final MAColorType getEnabledCheckedTrack() {
            return this.enabledCheckedTrack;
        }

        @NotNull
        public final MAColorType getEnabledNotCheckedThumb() {
            return this.enabledNotCheckedThumb;
        }

        @NotNull
        public final MAColorType getEnabledNotCheckedTrack() {
            return this.enabledNotCheckedTrack;
        }

        public int hashCode() {
            return (((((((((this.enabledCheckedThumb.hashCode() * 31) + this.enabledCheckedTrack.hashCode()) * 31) + this.enabledNotCheckedThumb.hashCode()) * 31) + this.enabledNotCheckedTrack.hashCode()) * 31) + this.disabledThumb.hashCode()) * 31) + this.disabledTrack.hashCode();
        }

        @NotNull
        public String toString() {
            return "MASwitchColors(enabledCheckedThumb=" + this.enabledCheckedThumb + ", enabledCheckedTrack=" + this.enabledCheckedTrack + ", enabledNotCheckedThumb=" + this.enabledNotCheckedThumb + ", enabledNotCheckedTrack=" + this.enabledNotCheckedTrack + ", disabledThumb=" + this.disabledThumb + ", disabledTrack=" + this.disabledTrack + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "", "<init>", "()V", "Enabled", "Disabled", "Hidden", "LoaderShown", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Disabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Enabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Hidden;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$LoaderShown;", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class MASwitchState {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Disabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "isChecked", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Disabled extends MASwitchState {
            private final boolean isChecked;

            public Disabled(boolean z) {
                super(null);
                this.isChecked = z;
            }

            public static /* synthetic */ Disabled copy$default(Disabled disabled, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = disabled.isChecked;
                }
                return disabled.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsChecked() {
                return this.isChecked;
            }

            @NotNull
            public final Disabled copy(boolean isChecked) {
                return new Disabled(isChecked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Disabled) && this.isChecked == ((Disabled) other).isChecked;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isChecked);
            }

            public final boolean isChecked() {
                return this.isChecked;
            }

            @NotNull
            public String toString() {
                return "Disabled(isChecked=" + this.isChecked + ")";
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Enabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "isChecked", "", "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Enabled extends MASwitchState {
            private final boolean isChecked;

            public Enabled(boolean z) {
                super(null);
                this.isChecked = z;
            }

            public static /* synthetic */ Enabled copy$default(Enabled enabled, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = enabled.isChecked;
                }
                return enabled.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsChecked() {
                return this.isChecked;
            }

            @NotNull
            public final Enabled copy(boolean isChecked) {
                return new Enabled(isChecked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Enabled) && this.isChecked == ((Enabled) other).isChecked;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isChecked);
            }

            public final boolean isChecked() {
                return this.isChecked;
            }

            @NotNull
            public String toString() {
                return "Enabled(isChecked=" + this.isChecked + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Hidden;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "<init>", "()V", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Hidden extends MASwitchState {

            @NotNull
            public static final Hidden INSTANCE = new Hidden();

            private Hidden() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$LoaderShown;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "<init>", "()V", "ma-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class LoaderShown extends MASwitchState {

            @NotNull
            public static final LoaderShown INSTANCE = new LoaderShown();

            private LoaderShown() {
                super(null);
            }
        }

        public /* synthetic */ MASwitchState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MASwitchState() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASwitchWithLoader(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int[] getColorArray(int enabledColorChecked, int enabledColorNotChecked, int disabledColor) {
        return new int[]{enabledColorChecked, enabledColorNotChecked, disabledColor, disabledColor};
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ColorStateList getTintList(MAColorType enabledCheckedColor, MAColorType enabledNotCheckedColor, MAColorType disabledColor) {
        Integer num = (Integer) ResultKt.getData(enabledCheckedColor.toColorInt(getContext()));
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) ResultKt.getData(enabledNotCheckedColor.toColorInt(getContext()));
        if (num2 == null) {
            return null;
        }
        int iIntValue2 = num2.intValue();
        Integer num3 = (Integer) ResultKt.getData(disabledColor.toColorInt(getContext()));
        if (num3 == null) {
            return null;
        }
        return new ColorStateList(this.enabledAndCheckedStates, getColorArray(iIntValue, iIntValue2, num3.intValue()));
    }

    private final void setSwitchColors(MASwitchColors colors) {
        if (colors != null) {
            this.binding.maToggleSwitch.setThumbTintList(getTintList(colors.getEnabledCheckedThumb(), colors.getEnabledNotCheckedThumb(), colors.getDisabledThumb()));
            this.binding.maToggleSwitch.setTrackTintList(getTintList(colors.getEnabledCheckedTrack(), colors.getEnabledNotCheckedTrack(), colors.getDisabledTrack()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setSwitchToLoaderHeight(MALoaderLayout.Config config) {
        MADimensionSpecTransformer dimensionTransformer = config.getDimensionTransformer();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int px = ((MADimensionSpec.MADimensionInPx) dimensionTransformer.transform(context, config.getLoaderType().getLoaderSize().getHeight())).getPx();
        this.binding.maToggleSwitch.setHeight(px);
        this.binding.maSwitchWithLoaderContainer.setLayoutParams(new ConstraintLayout.b(this.binding.maToggleSwitch.getWidth(), px));
    }

    private final void showLoader(MALoaderLayout.Config config) {
        if (config == null) {
            this.binding.maToggleLoader.setVisibility(4);
        } else {
            this.binding.maToggleLoader.setConfiguration(config);
            this.binding.maToggleLoader.setVisibility(0);
        }
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public final void initialize(@Nullable MASwitchColors colors, @Nullable MALoaderLayout.Config config) {
        setSwitchColors(colors);
        this.loaderConfig = config;
        if (config != null) {
            setSwitchToLoaderHeight(config);
        } else {
            this.binding.maToggleLoader.setVisibility(4);
        }
    }

    public final boolean isChecked() {
        return this.binding.maToggleSwitch.isChecked();
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setSwitchState(@NotNull MASwitchState switchState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        if (switchState instanceof MASwitchState.Enabled) {
            this.binding.maToggleSwitch.setChecked(((MASwitchState.Enabled) switchState).isChecked());
            this.binding.maToggleSwitch.setEnabled(true);
            this.binding.maToggleSwitch.setClickable(false);
            this.binding.maToggleSwitch.setVisibility(0);
            this.binding.maToggleLoader.setVisibility(4);
            return;
        }
        if (switchState instanceof MASwitchState.Disabled) {
            this.binding.maToggleSwitch.setChecked(((MASwitchState.Disabled) switchState).isChecked());
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(0);
            this.binding.maToggleLoader.setVisibility(4);
            return;
        }
        if (Intrinsics.areEqual(switchState, MASwitchState.Hidden.INSTANCE)) {
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(4);
            this.binding.maToggleLoader.setVisibility(4);
        } else {
            if (!Intrinsics.areEqual(switchState, MASwitchState.LoaderShown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(4);
            showLoader(this.loaderConfig);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASwitchWithLoader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MASwitchWithLoader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaSwitchWithLoaderBinding maSwitchWithLoaderBindingInflate = MaSwitchWithLoaderBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maSwitchWithLoaderBindingInflate, "inflate(...)");
        this.binding = maSwitchWithLoaderBindingInflate;
        this.enabledAndCheckedStates = new int[][]{new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    }

    public /* synthetic */ MASwitchWithLoader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
