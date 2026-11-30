package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/custom/ARPlusLensHeaderTools;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "closeIcon", "Landroid/widget/ImageView;", "getCloseIcon", "()Landroid/widget/ImageView;", "setCloseIcon", "(Landroid/widget/ImageView;)V", "switchCameraIcon", "getSwitchCameraIcon", "setSwitchCameraIcon", "flashIcon", "getFlashIcon", "setFlashIcon", "gridIcon", "getGridIcon", "setGridIcon", "helpIcon", "getHelpIcon", "setHelpIcon", "flipFlashIcon", "", "flashMode", "", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusLensHeaderTools extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private ImageView closeIcon;

    @NotNull
    private ImageView flashIcon;

    @NotNull
    private ImageView gridIcon;

    @NotNull
    private ImageView helpIcon;

    @NotNull
    private ImageView switchCameraIcon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ARPlusLensHeaderTools(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.section_camera_header_tools, (ViewGroup) this, false);
        View viewFindViewById = viewInflate.findViewById(R.id.ar_plus_flash_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.flashIcon = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.ar_plus_close_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.closeIcon = (ImageView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.ar_plus_camera_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.switchCameraIcon = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.ar_plus_grid_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.gridIcon = (ImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ar_plus_help_icon);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.helpIcon = (ImageView) viewFindViewById5;
        addView(viewInflate);
        r.e(this.closeIcon, context.obtainStyledAttributes(attributeSet, R.styleable.ARPlusHeaderTool).getBoolean(R.styleable.ARPlusHeaderTool_showCloseIcon, false));
    }

    public final void flipFlashIcon(int flashMode) {
        this.flashIcon.setImageResource(flashMode == 1 ? R.drawable.ic_flash_component_enable : R.drawable.ic_flash_component_disable);
    }

    @NotNull
    public final ImageView getCloseIcon() {
        return this.closeIcon;
    }

    @NotNull
    public final ImageView getFlashIcon() {
        return this.flashIcon;
    }

    @NotNull
    public final ImageView getGridIcon() {
        return this.gridIcon;
    }

    @NotNull
    public final ImageView getHelpIcon() {
        return this.helpIcon;
    }

    @NotNull
    public final ImageView getSwitchCameraIcon() {
        return this.switchCameraIcon;
    }

    public final void setCloseIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.closeIcon = imageView;
    }

    public final void setFlashIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.flashIcon = imageView;
    }

    public final void setGridIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.gridIcon = imageView;
    }

    public final void setHelpIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.helpIcon = imageView;
    }

    public final void setSwitchCameraIcon(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<set-?>");
        this.switchCameraIcon = imageView;
    }
}
