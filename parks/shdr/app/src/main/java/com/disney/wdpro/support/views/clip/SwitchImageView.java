package com.disney.wdpro.support.views.clip;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.target.ImageViewTarget;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.databinding.ViewSwitchImageMergeBinding;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
import jp.wasabeef.glide.transformations.BlurTransformation;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00010B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010&\u001a\u00020'H\u0002J\u001a\u0010(\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010*J(\u0010,\u001a\u00020'2\b\u0010)\u001a\u0004\u0018\u00010*2\u0014\b\u0002\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cH\u0007J(\u0010-\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010*2\u0014\b\u0002\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cH\u0007J\u000e\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020\u0007R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R&\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R&\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"¨\u00061"}, d2 = {"Lcom/disney/wdpro/support/views/clip/SwitchImageView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "viewBinding", "Lcom/disney/wdpro/support/databinding/ViewSwitchImageMergeBinding;", "frontClipDrawable", "Ljava/lang/ref/WeakReference;", "Landroid/graphics/drawable/ClipDrawable;", "clipGravity", "getClipGravity", "()I", "setClipGravity", "(I)V", "clipOrientation", "getClipOrientation", "setClipOrientation", UIProperty.action_value, "currentLevel", "getCurrentLevel", "frontTransformation", "", "Lcom/bumptech/glide/load/Transformation;", "Landroid/graphics/Bitmap;", "getFrontTransformation", "()Ljava/util/List;", "setFrontTransformation", "(Ljava/util/List;)V", "backTransformation", "getBackTransformation", "setBackTransformation", "initView", "", "setImages", "frontUri", "", "backUri", "updateFrontImage", "updateBackImage", "setLevel", "level", "ClipImageViewTarget", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SwitchImageView extends FrameLayout {
    private List<Transformation<Bitmap>> backTransformation;
    private int clipGravity;
    private int clipOrientation;
    private int currentLevel;
    private WeakReference<ClipDrawable> frontClipDrawable;
    private List<Transformation<Bitmap>> frontTransformation;
    private ViewSwitchImageMergeBinding viewBinding;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/views/clip/SwitchImageView$ClipImageViewTarget;", "Lcom/bumptech/glide/request/target/ImageViewTarget;", "Landroid/graphics/drawable/Drawable;", "imageview", "Landroid/widget/ImageView;", "<init>", "(Lcom/disney/wdpro/support/views/clip/SwitchImageView;Landroid/widget/ImageView;)V", "setResource", "", "resource", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class ClipImageViewTarget extends ImageViewTarget<Drawable> {
        final /* synthetic */ SwitchImageView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ClipImageViewTarget(SwitchImageView switchImageView, ImageView imageview) {
            super(imageview);
            Intrinsics.checkNotNullParameter(imageview, "imageview");
            this.this$0 = switchImageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bumptech.glide.request.target.ImageViewTarget
        public void setResource(Drawable resource) {
            if (resource == null) {
                ((ImageView) this.view).setForeground(resource);
                return;
            }
            ClipDrawable clipDrawable = new ClipDrawable(resource, this.this$0.getClipGravity(), this.this$0.getClipOrientation());
            this.this$0.frontClipDrawable = new WeakReference(clipDrawable);
            ((ImageView) this.view).setForeground(clipDrawable);
            clipDrawable.setLevel(this.this$0.getCurrentLevel());
            GifDrawable gifDrawable = resource instanceof GifDrawable ? (GifDrawable) resource : null;
            if (gifDrawable != null) {
                gifDrawable.start();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchImageView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SwitchImageView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchImageView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        this.frontClipDrawable = new WeakReference<>(null);
        this.clipGravity = 80;
        this.clipOrientation = 2;
        this.frontTransformation = CollectionsKt.mutableListOf(new CenterCrop(), new BlurTransformation(10, 3));
        this.backTransformation = CollectionsKt.mutableListOf(new CenterCrop());
        this.viewBinding = ViewSwitchImageMergeBinding.bind(LayoutInflater.from(context).inflate(R.layout.view_switch_image_merge, (ViewGroup) this, true));
        initView();
    }

    public /* synthetic */ SwitchImageView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? -1 : i, (i3 & 8) != 0 ? -1 : i2);
    }

    private final void initView() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateBackImage$default(SwitchImageView switchImageView, Object obj, List list, int i, Object obj2) {
        if ((i & 2) != 0) {
            list = switchImageView.backTransformation;
        }
        switchImageView.updateBackImage(obj, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateFrontImage$default(SwitchImageView switchImageView, Object obj, List list, int i, Object obj2) {
        if ((i & 2) != 0) {
            list = switchImageView.frontTransformation;
        }
        switchImageView.updateFrontImage(obj, list);
    }

    public final List<Transformation<Bitmap>> getBackTransformation() {
        return this.backTransformation;
    }

    public final int getClipGravity() {
        return this.clipGravity;
    }

    public final int getClipOrientation() {
        return this.clipOrientation;
    }

    public final int getCurrentLevel() {
        return this.currentLevel;
    }

    public final List<Transformation<Bitmap>> getFrontTransformation() {
        return this.frontTransformation;
    }

    public final void setBackTransformation(List<Transformation<Bitmap>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.backTransformation = list;
    }

    public final void setClipGravity(int i) {
        this.clipGravity = i;
    }

    public final void setClipOrientation(int i) {
        this.clipOrientation = i;
    }

    public final void setFrontTransformation(List<Transformation<Bitmap>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.frontTransformation = list;
    }

    public final void setImages(Object frontUri, Object backUri) {
        updateBackImage$default(this, backUri, null, 2, null);
        updateFrontImage$default(this, frontUri, null, 2, null);
    }

    public final void setLevel(int level) {
        if (level < 0 || level >= 10001) {
            return;
        }
        this.currentLevel = level;
        ClipDrawable clipDrawable = this.frontClipDrawable.get();
        if (clipDrawable != null) {
            clipDrawable.setLevel(this.currentLevel);
        }
    }

    public final void updateBackImage(Object obj) {
        updateBackImage$default(this, obj, null, 2, null);
    }

    public final void updateBackImage(Object backUri, List<Transformation<Bitmap>> backTransformation) {
        Intrinsics.checkNotNullParameter(backTransformation, "backTransformation");
        this.backTransformation = backTransformation;
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this).load(backUri);
        Transformation[] transformationArr = (Transformation[]) backTransformation.toArray(new Transformation[0]);
        RequestBuilder requestBuilderTransform = requestBuilderLoad.transform((Transformation<Bitmap>[]) Arrays.copyOf(transformationArr, transformationArr.length));
        ViewSwitchImageMergeBinding viewSwitchImageMergeBinding = this.viewBinding;
        if (viewSwitchImageMergeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewSwitchImageMergeBinding = null;
        }
        requestBuilderTransform.into(viewSwitchImageMergeBinding.backImage);
    }

    public final void updateFrontImage(Object obj) {
        updateFrontImage$default(this, obj, null, 2, null);
    }

    public final void updateFrontImage(Object frontUri, List<Transformation<Bitmap>> frontTransformation) {
        Intrinsics.checkNotNullParameter(frontTransformation, "frontTransformation");
        this.frontTransformation = frontTransformation;
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(this).load(frontUri);
        Transformation[] transformationArr = (Transformation[]) frontTransformation.toArray(new Transformation[0]);
        RequestBuilder requestBuilderTransform = requestBuilderLoad.transform((Transformation<Bitmap>[]) Arrays.copyOf(transformationArr, transformationArr.length));
        ViewSwitchImageMergeBinding viewSwitchImageMergeBinding = this.viewBinding;
        if (viewSwitchImageMergeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            viewSwitchImageMergeBinding = null;
        }
        AppCompatImageView frontImage = viewSwitchImageMergeBinding.frontImage;
        Intrinsics.checkNotNullExpressionValue(frontImage, "frontImage");
        requestBuilderTransform.into(new ClipImageViewTarget(this, frontImage));
    }
}
