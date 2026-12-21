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
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.ma_loader.MALoaderLayout;
import com.disney.wdpro.ma.ui.databinding.MaSwitchWithLoaderBinding;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MASwitchWithLoader.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0002/0B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001e0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "config", "", "showLoader", "(Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;)V", "setSwitchToLoaderHeight", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "colors", "setSwitchColors", "(Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;)V", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "enabledCheckedColor", "enabledNotCheckedColor", "disabledColor", "Landroid/content/res/ColorStateList;", "getTintList", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)Landroid/content/res/ColorStateList;", "enabledColorChecked", "enabledColorNotChecked", "", "getColorArray", "(III)[I", "initialize", "(Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;)V", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "switchState", "setSwitchState", "(Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;)V", "Lcom/disney/wdpro/ma/ui/databinding/MaSwitchWithLoaderBinding;", "binding", "Lcom/disney/wdpro/ma/ui/databinding/MaSwitchWithLoaderBinding;", "", "enabledAndCheckedStates", "[[I", "loaderConfig", "Lcom/disney/wdpro/ma/support/ma_loader/MALoaderLayout$Config;", "MASwitchColors", "MASwitchState", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MASwitchWithLoader extends ConstraintLayout implements MAViewAccessibilityExtensions {
    private MaSwitchWithLoaderBinding binding;
    private final int[][] enabledAndCheckedStates;
    private MALoaderLayout.Config loaderConfig;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MASwitchWithLoader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MASwitchWithLoader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @Override // com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions
    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public MASwitchWithLoader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        MaSwitchWithLoaderBinding maSwitchWithLoaderBindingInflate = MaSwitchWithLoaderBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(maSwitchWithLoaderBindingInflate, "inflate(LayoutInflater.from(context), this, true)");
        this.binding = maSwitchWithLoaderBindingInflate;
        this.enabledAndCheckedStates = new int[][]{new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    }

    /* JADX INFO: compiled from: MASwitchWithLoader.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "", "()V", "Disabled", "Enabled", "Hidden", "LoaderShown", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Disabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Enabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Hidden;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$LoaderShown;", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class MASwitchState {
        public /* synthetic */ MASwitchState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: MASwitchWithLoader.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Enabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "", "isChecked", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "()Z", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Enabled extends MASwitchState {
            private final boolean isChecked;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Enabled) && this.isChecked == ((Enabled) other).isChecked;
            }

            public int hashCode() {
                boolean z = this.isChecked;
                if (z) {
                    return 1;
                }
                return z ? 1 : 0;
            }

            public String toString() {
                return "Enabled(isChecked=" + this.isChecked + ")";
            }

            public Enabled(boolean z) {
                super(null);
                this.isChecked = z;
            }

            /* JADX INFO: renamed from: isChecked, reason: from getter */
            public final boolean getIsChecked() {
                return this.isChecked;
            }
        }

        private MASwitchState() {
        }

        /* JADX INFO: compiled from: MASwitchWithLoader.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Disabled;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "isChecked", "Z", "()Z", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final /* data */ class Disabled extends MASwitchState {
            private final boolean isChecked;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Disabled) && this.isChecked == ((Disabled) other).isChecked;
            }

            public int hashCode() {
                boolean z = this.isChecked;
                if (z) {
                    return 1;
                }
                return z ? 1 : 0;
            }

            public String toString() {
                return "Disabled(isChecked=" + this.isChecked + ")";
            }

            /* JADX INFO: renamed from: isChecked, reason: from getter */
            public final boolean getIsChecked() {
                return this.isChecked;
            }
        }

        /* JADX INFO: compiled from: MASwitchWithLoader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$Hidden;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "()V", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class Hidden extends MASwitchState {
            public static final Hidden INSTANCE = new Hidden();

            private Hidden() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: MASwitchWithLoader.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState$LoaderShown;", "Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchState;", "()V", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class LoaderShown extends MASwitchState {
            public static final LoaderShown INSTANCE = new LoaderShown();

            private LoaderShown() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: MASwitchWithLoader.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/ui/views/MASwitchWithLoader$MASwitchColors;", "", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "enabledCheckedThumb", "enabledCheckedTrack", "enabledNotCheckedThumb", "enabledNotCheckedTrack", "disabledThumb", "disabledTrack", "<init>", "(Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getEnabledCheckedThumb", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getEnabledCheckedTrack", "getEnabledNotCheckedThumb", "getEnabledNotCheckedTrack", "getDisabledThumb", "getDisabledTrack", "ma-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MASwitchColors {
        private final MAColorType disabledThumb;
        private final MAColorType disabledTrack;
        private final MAColorType enabledCheckedThumb;
        private final MAColorType enabledCheckedTrack;
        private final MAColorType enabledNotCheckedThumb;
        private final MAColorType enabledNotCheckedTrack;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MASwitchColors)) {
                return false;
            }
            MASwitchColors mASwitchColors = (MASwitchColors) other;
            return Intrinsics.areEqual(this.enabledCheckedThumb, mASwitchColors.enabledCheckedThumb) && Intrinsics.areEqual(this.enabledCheckedTrack, mASwitchColors.enabledCheckedTrack) && Intrinsics.areEqual(this.enabledNotCheckedThumb, mASwitchColors.enabledNotCheckedThumb) && Intrinsics.areEqual(this.enabledNotCheckedTrack, mASwitchColors.enabledNotCheckedTrack) && Intrinsics.areEqual(this.disabledThumb, mASwitchColors.disabledThumb) && Intrinsics.areEqual(this.disabledTrack, mASwitchColors.disabledTrack);
        }

        public int hashCode() {
            return (((((((((this.enabledCheckedThumb.hashCode() * 31) + this.enabledCheckedTrack.hashCode()) * 31) + this.enabledNotCheckedThumb.hashCode()) * 31) + this.enabledNotCheckedTrack.hashCode()) * 31) + this.disabledThumb.hashCode()) * 31) + this.disabledTrack.hashCode();
        }

        public String toString() {
            return "MASwitchColors(enabledCheckedThumb=" + this.enabledCheckedThumb + ", enabledCheckedTrack=" + this.enabledCheckedTrack + ", enabledNotCheckedThumb=" + this.enabledNotCheckedThumb + ", enabledNotCheckedTrack=" + this.enabledNotCheckedTrack + ", disabledThumb=" + this.disabledThumb + ", disabledTrack=" + this.disabledTrack + ")";
        }

        public MASwitchColors(MAColorType enabledCheckedThumb, MAColorType enabledCheckedTrack, MAColorType enabledNotCheckedThumb, MAColorType enabledNotCheckedTrack, MAColorType disabledThumb, MAColorType disabledTrack) {
            Intrinsics.checkNotNullParameter(enabledCheckedThumb, "enabledCheckedThumb");
            Intrinsics.checkNotNullParameter(enabledCheckedTrack, "enabledCheckedTrack");
            Intrinsics.checkNotNullParameter(enabledNotCheckedThumb, "enabledNotCheckedThumb");
            Intrinsics.checkNotNullParameter(enabledNotCheckedTrack, "enabledNotCheckedTrack");
            Intrinsics.checkNotNullParameter(disabledThumb, "disabledThumb");
            Intrinsics.checkNotNullParameter(disabledTrack, "disabledTrack");
            this.enabledCheckedThumb = enabledCheckedThumb;
            this.enabledCheckedTrack = enabledCheckedTrack;
            this.enabledNotCheckedThumb = enabledNotCheckedThumb;
            this.enabledNotCheckedTrack = enabledNotCheckedTrack;
            this.disabledThumb = disabledThumb;
            this.disabledTrack = disabledTrack;
        }

        public final MAColorType getEnabledCheckedThumb() {
            return this.enabledCheckedThumb;
        }

        public final MAColorType getEnabledCheckedTrack() {
            return this.enabledCheckedTrack;
        }

        public final MAColorType getEnabledNotCheckedThumb() {
            return this.enabledNotCheckedThumb;
        }

        public final MAColorType getEnabledNotCheckedTrack() {
            return this.enabledNotCheckedTrack;
        }

        public final MAColorType getDisabledThumb() {
            return this.disabledThumb;
        }

        public final MAColorType getDisabledTrack() {
            return this.disabledTrack;
        }
    }

    public final void initialize(MASwitchColors colors, MALoaderLayout.Config config) {
        setSwitchColors(colors);
        this.loaderConfig = config;
        if (config != null) {
            setSwitchToLoaderHeight(config);
        } else {
            this.binding.maToggleLoader.setVisibility(4);
        }
    }

    public final void setSwitchState(MASwitchState switchState) throws MAAssetView.MARendererFactoryNotSetException {
        Intrinsics.checkNotNullParameter(switchState, "switchState");
        if (switchState instanceof MASwitchState.Enabled) {
            this.binding.maToggleSwitch.setChecked(((MASwitchState.Enabled) switchState).getIsChecked());
            this.binding.maToggleSwitch.setEnabled(true);
            this.binding.maToggleSwitch.setClickable(false);
            this.binding.maToggleSwitch.setVisibility(0);
            this.binding.maToggleLoader.setVisibility(4);
            return;
        }
        if (switchState instanceof MASwitchState.Disabled) {
            this.binding.maToggleSwitch.setChecked(((MASwitchState.Disabled) switchState).getIsChecked());
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(0);
            this.binding.maToggleLoader.setVisibility(4);
            return;
        }
        if (Intrinsics.areEqual(switchState, MASwitchState.Hidden.INSTANCE)) {
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(4);
            this.binding.maToggleLoader.setVisibility(4);
        } else if (Intrinsics.areEqual(switchState, MASwitchState.LoaderShown.INSTANCE)) {
            this.binding.maToggleSwitch.setEnabled(false);
            this.binding.maToggleSwitch.setVisibility(4);
            showLoader(this.loaderConfig);
        }
    }

    private final void showLoader(MALoaderLayout.Config config) throws MAAssetView.MARendererFactoryNotSetException {
        if (config != null) {
            this.binding.maToggleLoader.setConfiguration(config);
            this.binding.maToggleLoader.setVisibility(0);
        } else {
            this.binding.maToggleLoader.setVisibility(4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setSwitchToLoaderHeight(MALoaderLayout.Config config) {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> dimensionTransformer = config.getDimensionTransformer();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int px = dimensionTransformer.transform(context, config.getLoaderType().getLoaderSize().getHeight()).getPx();
        this.binding.maToggleSwitch.setHeight(px);
        this.binding.maSwitchWithLoaderContainer.setLayoutParams(new ConstraintLayout.LayoutParams(this.binding.maToggleSwitch.getWidth(), px));
    }

    private final void setSwitchColors(MASwitchColors colors) {
        if (colors != null) {
            this.binding.maToggleSwitch.setThumbTintList(getTintList(colors.getEnabledCheckedThumb(), colors.getEnabledNotCheckedThumb(), colors.getDisabledThumb()));
            this.binding.maToggleSwitch.setTrackTintList(getTintList(colors.getEnabledCheckedTrack(), colors.getEnabledNotCheckedTrack(), colors.getDisabledTrack()));
        }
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

    private final int[] getColorArray(int enabledColorChecked, int enabledColorNotChecked, int disabledColor) {
        return new int[]{enabledColorChecked, enabledColorNotChecked, disabledColor, disabledColor};
    }
}
