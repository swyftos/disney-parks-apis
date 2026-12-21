package com.disney.wdpro.photopassdownloads.ui.snackbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SnackBarContainer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\n\u001a\u00020\u000bJ\u0015\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarContainer;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "addSnackBar", "Lcom/disney/wdpro/photopassdownloads/ui/snackbar/SnackBarCard;", "inflateSnackBar", "Landroid/view/View;", "layoutRes", "inflateSnackBar$photopass_downloads_release", "photopass-downloads_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SnackBarContainer extends LinearLayout {
    public /* synthetic */ SnackBarContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public SnackBarContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final SnackBarCard addSnackBar() {
        return new SnackBarCard(this);
    }

    public final View inflateSnackBar$photopass_downloads_release(int layoutRes) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(layoutRes, (ViewGroup) this, false);
        viewInflate.setAlpha(0.0f);
        viewInflate.setTranslationY(viewInflate.getResources().getDisplayMetrics().density * 80.0f);
        addView(viewInflate);
        viewInflate.animate().alpha(1.0f).translationY(0.0f).setDuration(250L).start();
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }
}
