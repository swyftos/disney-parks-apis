package com.go.disney.disneycruise.common.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.Glide;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.GalleryPreviewRM;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GalleryPreviewView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001a\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u000bH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/common/view/GalleryPreviewView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "firstImage", "Lcom/google/android/material/imageview/ShapeableImageView;", "secondImage", "thirdImage", "label", "Landroid/widget/TextView;", "render", "", "model", "Lcom/go/disney/disneycruise/common/adapter/GalleryPreviewRM;", "setPreviewImage", "path", "", "view", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class GalleryPreviewView extends ConstraintLayout {
    private final ShapeableImageView firstImage;
    private final TextView label;
    private final ShapeableImageView secondImage;
    private final ShapeableImageView thirdImage;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public GalleryPreviewView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ GalleryPreviewView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public GalleryPreviewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.view_gallery_preview, (ViewGroup) this, true);
        this.firstImage = findViewById(R$id.firstImage);
        this.secondImage = findViewById(R$id.secondImage);
        this.thirdImage = findViewById(R$id.thirdImage);
        this.label = (TextView) findViewById(R$id.label);
    }

    public final void render(GalleryPreviewRM model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Media primaryMedia = model.getPrimaryMedia();
        setPreviewImage(primaryMedia != null ? primaryMedia.getMediaPath() : null, this.firstImage);
        List<Media> secondaryMedia = model.getSecondaryMedia();
        if (secondaryMedia != null && !secondaryMedia.isEmpty()) {
            setPreviewImage(model.getSecondaryMedia().get(0).getMediaPath(), this.secondImage);
            if (model.getSecondaryMedia().size() == 2) {
                setPreviewImage(model.getSecondaryMedia().get(1).getMediaPath(), this.thirdImage);
            }
        }
        this.label.setText(model.getLabel());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setPreviewImage(String path, ShapeableImageView view) {
        view.setScaleType(ImageView.ScaleType.FIT_CENTER);
        Glide.with(getContext()).load(path).placeholder(R$drawable.placeholder_1_1).into(view);
    }
}
