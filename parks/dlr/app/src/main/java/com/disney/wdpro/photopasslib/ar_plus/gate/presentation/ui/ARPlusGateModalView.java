package com.disney.wdpro.photopasslib.ar_plus.gate.presentation.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.photopasscommons.ext.r;
import com.disney.wdpro.photopasslib.databinding.ArPlusLensGateModalBinding;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0002J\u0006\u0010\u000e\u001a\u00020\rJ\u0016\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/gate/presentation/ui/ARPlusGateModalView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "viewBinding", "Lcom/disney/wdpro/photopasslib/databinding/ArPlusLensGateModalBinding;", "itemsInit", "", "showGateModal", "updateGateModalUI", "lensIconUri", "", "errorMessage", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ARPlusGateModalView extends ConstraintLayout {
    public static final int $stable = 8;

    @NotNull
    private ArPlusLensGateModalBinding viewBinding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusGateModalView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void itemsInit() {
        this.viewBinding.gateLensCloseButton.setOnClickListener(new View.OnClickListener() { // from class: q40.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.d(this.a, false, 0L, 3, null);
            }
        });
        this.viewBinding.gateLensModalBackground.setOnClickListener(new View.OnClickListener() { // from class: q40.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.d(this.a, false, 0L, 3, null);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void showGateModal() {
        r.g(this, false, 0L, 3, (Object) null);
    }

    public final void updateGateModalUI(@NotNull String lensIconUri, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(lensIconUri, "lensIconUri");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        ImageView imageView = this.viewBinding.gateLensIcon;
        Intrinsics.checkNotNullExpressionValue(imageView, "gateLensIcon");
        PhotoPassExtensionsUtils.loadImageMedia$default(imageView, lensIconUri, null, 2, null);
        this.viewBinding.gateLensModalMessage.setText(errorMessage);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ARPlusGateModalView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public ARPlusGateModalView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ArPlusLensGateModalBinding arPlusLensGateModalBindingInflate = ArPlusLensGateModalBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(arPlusLensGateModalBindingInflate, "inflate(...)");
        this.viewBinding = arPlusLensGateModalBindingInflate;
        itemsInit();
    }

    public /* synthetic */ ARPlusGateModalView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
