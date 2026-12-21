package com.disney.wdpro.ma.support.assets.view;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.R$styleable;
import com.disney.wdpro.ma.support.assets.databinding.ViewMaAssetViewBinding;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MAAssetView.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0004/.01B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u001b\u0010\u0012R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010,\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "T", "view", "", "tag", "", "addCommonLayoutParams", "(Ljava/lang/Object;Ljava/lang/String;)V", "prepareForDrawing", "()V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "configuration", "configure", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;)V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "drawAsset", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "onDetachedFromWindow", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "placeholderAsset", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "Lcom/disney/wdpro/ma/support/assets/databinding/ViewMaAssetViewBinding;", "binding", "Lcom/disney/wdpro/ma/support/assets/databinding/ViewMaAssetViewBinding;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "imageRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "lottieAssetRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "videoAssetRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "AssetViewTag", "MAAssetViewConfig", "MARendererFactoryNotSetException", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAssetView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAssetView.kt\ncom/disney/wdpro/ma/support/assets/view/MAAssetView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n153#1,7:213\n160#1,4:224\n165#1,4:229\n153#1,7:233\n160#1,4:244\n165#1,4:249\n153#1,7:254\n160#1,4:265\n165#1,4:270\n3792#2:220\n4307#2,2:221\n3792#2:240\n4307#2,2:241\n3792#2:261\n4307#2,2:262\n3792#2:274\n4307#2,2:275\n1855#3:223\n1856#3:228\n1855#3:243\n1856#3:248\n1855#3:264\n1856#3:269\n1855#3,2:277\n1#4:253\n*S KotlinDebug\n*F\n+ 1 MAAssetView.kt\ncom/disney/wdpro/ma/support/assets/view/MAAssetView\n*L\n108#1:213,7\n108#1:224,4\n108#1:229,4\n124#1:233,7\n124#1:244,4\n124#1:249,4\n134#1:254,7\n134#1:265,4\n134#1:270,4\n108#1:220\n108#1:221,2\n124#1:240\n124#1:241,2\n134#1:261\n134#1:262,2\n159#1:274\n159#1:275,2\n108#1:223\n108#1:228\n124#1:243\n124#1:248\n134#1:264\n134#1:269\n159#1:277,2\n*E\n"})
public final class MAAssetView extends FrameLayout {
    private ViewMaAssetViewBinding binding;
    private MAImageAssetRenderer imageRenderer;
    private MALottieAssetRenderer lottieAssetRenderer;
    private MADrawable placeholderAsset;
    private MAAssetTypeRendererFactory rendererFactory;
    private MAVideoAssetRenderer videoAssetRenderer;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAAssetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ MAAssetView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAAssetView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMaAssetViewBinding viewMaAssetViewBindingInflate = ViewMaAssetViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewMaAssetViewBindingInflate, "inflate(LayoutInflater.from(context), this)");
        this.binding = viewMaAssetViewBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MAAssetView, i, i);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.MAAssetView_placeholderAsset, -1);
            MADrawable.MADrawableRes mADrawableRes = resourceId != -1 ? new MADrawable.MADrawableRes(resourceId) : null;
            typedArrayObtainStyledAttributes.recycle();
            this.placeholderAsset = mADrawableRes;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: compiled from: MAAssetView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$AssetViewTag;", "", "tag", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "IMAGE_VIEW", "LOTTIE_VIEW", "VIDEO_VIEW", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private enum AssetViewTag {
        IMAGE_VIEW("MA_ASSETVIEW_IMAGE_TAG"),
        LOTTIE_VIEW("MA_ASSETVIEW_LOTTIE_TAG"),
        VIDEO_VIEW("MA_ASSETVIEW_VIDEO_TAG");

        private final String tag;

        AssetViewTag(String str) {
            this.tag = str;
        }

        public final String getTag() {
            return this.tag;
        }
    }

    public final void configure(MAAssetViewConfig configuration) {
        Drawable drawableCreate;
        MADrawableFactoryProvider drawableFactoryProvider;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.rendererFactory = configuration.getRendererFactory();
        this.placeholderAsset = configuration.getPlaceholder();
        MADrawable placeholder = configuration.getPlaceholder();
        if (placeholder instanceof MADrawable.MADrawableRes) {
            drawableCreate = ContextCompat.getDrawable(getContext(), ((MADrawable.MADrawableRes) configuration.getPlaceholder()).getResourceId());
        } else {
            drawableCreate = (!(placeholder instanceof MADrawable.MADrawableSpecWrapper) || (drawableFactoryProvider = configuration.getDrawableFactoryProvider()) == null) ? null : drawableFactoryProvider.create(((MADrawable.MADrawableSpecWrapper) configuration.getPlaceholder()).getDrawableSpec());
        }
        if (drawableCreate != null) {
            this.binding.placeholderImageView.setImageDrawable(drawableCreate);
        }
    }

    public final void drawAsset(MAAssetType assetType) throws MARendererFactoryNotSetException {
        Object obj;
        Intrinsics.checkNotNullParameter(assetType, "assetType");
        prepareForDrawing();
        if (this.rendererFactory == null) {
            throw new MARendererFactoryNotSetException();
        }
        MAVideoAssetRenderer mAVideoAssetRenderer = null;
        MALottieAssetRenderer mALottieAssetRenderer = null;
        if (assetType instanceof MAAssetType.MAImageAsset) {
            AssetViewTag assetViewTag = AssetViewTag.IMAGE_VIEW;
            View viewFindViewWithTag = findViewWithTag(assetViewTag.getTag());
            if (viewFindViewWithTag == null) {
                AssetViewTag[] assetViewTagArrValues = AssetViewTag.values();
                ArrayList arrayList = new ArrayList();
                for (AssetViewTag assetViewTag2 : assetViewTagArrValues) {
                    if (Intrinsics.areEqual(assetViewTag2.name(), assetViewTag.name())) {
                        obj = viewFindViewWithTag;
                    } else {
                        obj = viewFindViewWithTag;
                        arrayList.add(assetViewTag2);
                    }
                }
                obj = viewFindViewWithTag;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    removeView(findViewWithTag(((AssetViewTag) it.next()).getTag()));
                }
                ImageView imageView = new ImageView(getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                addCommonLayoutParams(imageView, assetViewTag.getTag());
                addView(imageView);
                obj = imageView;
            }
            obj = viewFindViewWithTag;
            ImageView imageView2 = (ImageView) obj;
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
            if (mAAssetTypeRendererFactory == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
                mAAssetTypeRendererFactory = null;
            }
            MAImageAssetRenderer mAImageAssetRendererCreateImageRenderer = mAAssetTypeRendererFactory.createImageRenderer();
            this.imageRenderer = mAImageAssetRendererCreateImageRenderer;
            if (mAImageAssetRendererCreateImageRenderer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("imageRenderer");
                mAImageAssetRendererCreateImageRenderer = null;
            }
            MADrawable mADrawable = this.placeholderAsset;
            if (mADrawable != null) {
                mAImageAssetRendererCreateImageRenderer.drawImage((MAAssetType.MAImageAsset) assetType, imageView2, mADrawable);
                return;
            } else {
                mAImageAssetRendererCreateImageRenderer.drawImage((MAAssetType.MAImageAsset) assetType, imageView2, null);
                return;
            }
        }
        if (assetType instanceof MAAssetType.MALottieAsset) {
            AssetViewTag assetViewTag3 = AssetViewTag.LOTTIE_VIEW;
            View viewFindViewWithTag2 = findViewWithTag(assetViewTag3.getTag());
            if (viewFindViewWithTag2 == null) {
                AssetViewTag[] assetViewTagArrValues2 = AssetViewTag.values();
                ArrayList arrayList2 = new ArrayList();
                for (AssetViewTag assetViewTag4 : assetViewTagArrValues2) {
                    if (!Intrinsics.areEqual(assetViewTag4.name(), assetViewTag3.name())) {
                        arrayList2.add(assetViewTag4);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    removeView(findViewWithTag(((AssetViewTag) it2.next()).getTag()));
                }
                viewFindViewWithTag2 = new LottieAnimationView(getContext());
                addCommonLayoutParams(viewFindViewWithTag2, assetViewTag3.getTag());
                addView(viewFindViewWithTag2);
            }
            LottieAnimationView lottieAnimationView = (LottieAnimationView) viewFindViewWithTag2;
            MAAssetType.MALottieAsset mALottieAsset = (MAAssetType.MALottieAsset) assetType;
            Animator.AnimatorListener animatorListener = mALottieAsset.getAnimatorListener();
            if (animatorListener != null) {
                lottieAnimationView.addAnimatorListener(animatorListener);
            }
            this.binding.placeholderImageView.setVisibility(0);
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory2 = this.rendererFactory;
            if (mAAssetTypeRendererFactory2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
                mAAssetTypeRendererFactory2 = null;
            }
            MALottieAssetRenderer mALottieAssetRendererCreateLottieRenderer = mAAssetTypeRendererFactory2.createLottieRenderer();
            this.lottieAssetRenderer = mALottieAssetRendererCreateLottieRenderer;
            if (mALottieAssetRendererCreateLottieRenderer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAssetRenderer");
            } else {
                mALottieAssetRenderer = mALottieAssetRendererCreateLottieRenderer;
            }
            ImageView imageView3 = this.binding.placeholderImageView;
            Intrinsics.checkNotNullExpressionValue(imageView3, "binding.placeholderImageView");
            mALottieAssetRenderer.drawAsset(mALottieAsset, lottieAnimationView, imageView3);
            return;
        }
        if (assetType instanceof MAAssetType.MAVideoAsset) {
            AssetViewTag assetViewTag5 = AssetViewTag.VIDEO_VIEW;
            View viewFindViewWithTag3 = findViewWithTag(assetViewTag5.getTag());
            if (viewFindViewWithTag3 == null) {
                AssetViewTag[] assetViewTagArrValues3 = AssetViewTag.values();
                ArrayList arrayList3 = new ArrayList();
                for (AssetViewTag assetViewTag6 : assetViewTagArrValues3) {
                    if (!Intrinsics.areEqual(assetViewTag6.name(), assetViewTag5.name())) {
                        arrayList3.add(assetViewTag6);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    removeView(findViewWithTag(((AssetViewTag) it3.next()).getTag()));
                }
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                MASimpleVideoView mASimpleVideoView = new MASimpleVideoView(context, null, 0, 0, 14, null);
                addCommonLayoutParams(mASimpleVideoView, assetViewTag5.getTag());
                addView(mASimpleVideoView);
                viewFindViewWithTag3 = mASimpleVideoView;
            }
            MASimpleVideoView mASimpleVideoView2 = (MASimpleVideoView) viewFindViewWithTag3;
            this.binding.placeholderImageView.setVisibility(0);
            MAAssetTypeRendererFactory mAAssetTypeRendererFactory3 = this.rendererFactory;
            if (mAAssetTypeRendererFactory3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
                mAAssetTypeRendererFactory3 = null;
            }
            MAVideoAssetRenderer mAVideoAssetRendererCreateVideoRenderer = mAAssetTypeRendererFactory3.createVideoRenderer();
            this.videoAssetRenderer = mAVideoAssetRendererCreateVideoRenderer;
            if (mAVideoAssetRendererCreateVideoRenderer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoAssetRenderer");
            } else {
                mAVideoAssetRenderer = mAVideoAssetRendererCreateVideoRenderer;
            }
            ImageView imageView4 = this.binding.placeholderImageView;
            Intrinsics.checkNotNullExpressionValue(imageView4, "binding.placeholderImageView");
            mAVideoAssetRenderer.drawAsset((MAAssetType.MAVideoAsset) assetType, mASimpleVideoView2, imageView4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final <T> void addCommonLayoutParams(T view, String tag) {
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
        View view2 = (View) view;
        view2.setImportantForAccessibility(2);
        view2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        view2.setVisibility(8);
        view2.setTag(tag);
    }

    private final void prepareForDrawing() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(8);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() throws UninitializedPropertyAccessException {
        super.onDetachedFromWindow();
        MAVideoAssetRenderer mAVideoAssetRenderer = this.videoAssetRenderer;
        MALottieAssetRenderer mALottieAssetRenderer = null;
        if (mAVideoAssetRenderer != null) {
            if (mAVideoAssetRenderer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoAssetRenderer");
                mAVideoAssetRenderer = null;
            }
            mAVideoAssetRenderer.clearState();
        }
        MALottieAssetRenderer mALottieAssetRenderer2 = this.lottieAssetRenderer;
        if (mALottieAssetRenderer2 != null) {
            if (mALottieAssetRenderer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAssetRenderer");
            } else {
                mALottieAssetRenderer = mALottieAssetRenderer2;
            }
            mALottieAssetRenderer.clearState();
        }
    }

    /* JADX INFO: compiled from: MAAssetView.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "placeholder", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "drawableFactoryProvider", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/MADrawable;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "getPlaceholder", "()Lcom/disney/wdpro/ma/support/images/MADrawable;", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "getDrawableFactoryProvider", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class MAAssetViewConfig {
        private final MADrawableFactoryProvider drawableFactoryProvider;
        private final MADrawable placeholder;
        private final MAAssetTypeRendererFactory rendererFactory;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAAssetViewConfig)) {
                return false;
            }
            MAAssetViewConfig mAAssetViewConfig = (MAAssetViewConfig) other;
            return Intrinsics.areEqual(this.rendererFactory, mAAssetViewConfig.rendererFactory) && Intrinsics.areEqual(this.placeholder, mAAssetViewConfig.placeholder) && Intrinsics.areEqual(this.drawableFactoryProvider, mAAssetViewConfig.drawableFactoryProvider);
        }

        public int hashCode() {
            int iHashCode = this.rendererFactory.hashCode() * 31;
            MADrawable mADrawable = this.placeholder;
            int iHashCode2 = (iHashCode + (mADrawable == null ? 0 : mADrawable.hashCode())) * 31;
            MADrawableFactoryProvider mADrawableFactoryProvider = this.drawableFactoryProvider;
            return iHashCode2 + (mADrawableFactoryProvider != null ? mADrawableFactoryProvider.hashCode() : 0);
        }

        public String toString() {
            return "MAAssetViewConfig(rendererFactory=" + this.rendererFactory + ", placeholder=" + this.placeholder + ", drawableFactoryProvider=" + this.drawableFactoryProvider + ")";
        }

        public MAAssetViewConfig(MAAssetTypeRendererFactory rendererFactory, MADrawable mADrawable, MADrawableFactoryProvider mADrawableFactoryProvider) {
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            this.rendererFactory = rendererFactory;
            this.placeholder = mADrawable;
            this.drawableFactoryProvider = mADrawableFactoryProvider;
        }

        public /* synthetic */ MAAssetViewConfig(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADrawable mADrawable, MADrawableFactoryProvider mADrawableFactoryProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetTypeRendererFactory, (i & 2) != 0 ? null : mADrawable, (i & 4) != 0 ? null : mADrawableFactoryProvider);
        }

        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        public final MADrawable getPlaceholder() {
            return this.placeholder;
        }

        public final MADrawableFactoryProvider getDrawableFactoryProvider() {
            return this.drawableFactoryProvider;
        }
    }

    /* JADX INFO: compiled from: MAAssetView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0005¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MARendererFactoryNotSetException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "()V", "ma-assets_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MARendererFactoryNotSetException extends Exception {
        public MARendererFactoryNotSetException() {
            super("Renderer factory be initialized before attempting to draw with this view");
        }
    }
}
