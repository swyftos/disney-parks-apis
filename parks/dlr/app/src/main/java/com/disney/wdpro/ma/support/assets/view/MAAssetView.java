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
import androidx.core.content.a;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.R;
import com.disney.wdpro.ma.support.assets.databinding.ViewMaAssetViewBinding;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.assets.view.renderer.MAImageAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MALottieAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.renderer.MAVideoAssetRenderer;
import com.disney.wdpro.ma.support.assets.view.video.MASimpleVideoView;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 02\u00020\u0001:\u0004-./0B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cJ0\u0010\u001d\u001a\u0002H\u001e\"\n\b\u0000\u0010\u001e\u0018\u0001*\u00020\u001f2\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u0002H\u001e0#H\u0082\b¢\u0006\u0002\u0010$J#\u0010%\u001a\u00020\u0017\"\u0004\b\u0000\u0010&2\u0006\u0010'\u001a\u0002H&2\u0006\u0010(\u001a\u00020)H\u0002¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0017H\u0002J\b\u0010,\u001a\u00020\u0017H\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "placeholderAsset", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "binding", "Lcom/disney/wdpro/ma/support/assets/databinding/ViewMaAssetViewBinding;", "imageRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAImageAssetRenderer;", "lottieAssetRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MALottieAssetRenderer;", "videoAssetRenderer", "Lcom/disney/wdpro/ma/support/assets/view/renderer/MAVideoAssetRenderer;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "configure", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "configuration", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", "drawAsset", "assetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "addViewForTagAndPruneOthers", "V", "Landroid/view/View;", "assetViewTag", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$AssetViewTag;", "construction", "Lkotlin/Function0;", "(Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$AssetViewTag;Lkotlin/jvm/functions/Function0;)Landroid/view/View;", "addCommonLayoutParams", "T", "view", "tag", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Ljava/lang/Object;Ljava/lang/String;)V", "prepareForDrawing", "onDetachedFromWindow", "AssetViewTag", "MAAssetViewConfig", "MARendererFactoryNotSetException", "Companion", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAAssetView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAAssetView.kt\ncom/disney/wdpro/ma/support/assets/view/MAAssetView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n153#1,7:213\n160#1,4:224\n165#1,4:229\n153#1,7:233\n160#1,4:244\n165#1,4:249\n153#1,7:254\n160#1,4:265\n165#1,4:270\n3919#2:220\n4434#2,2:221\n3919#2:240\n4434#2,2:241\n3919#2:261\n4434#2,2:262\n3919#2:274\n4434#2,2:275\n1869#3:223\n1870#3:228\n1869#3:243\n1870#3:248\n1869#3:264\n1870#3:269\n1869#3,2:277\n1#4:253\n*S KotlinDebug\n*F\n+ 1 MAAssetView.kt\ncom/disney/wdpro/ma/support/assets/view/MAAssetView\n*L\n108#1:213,7\n108#1:224,4\n108#1:229,4\n124#1:233,7\n124#1:244,4\n124#1:249,4\n134#1:254,7\n134#1:265,4\n134#1:270,4\n108#1:220\n108#1:221,2\n124#1:240\n124#1:241,2\n134#1:261\n134#1:262,2\n159#1:274\n159#1:275,2\n108#1:223\n108#1:228\n124#1:243\n124#1:248\n134#1:264\n134#1:269\n159#1:277,2\n*E\n"})
public final class MAAssetView extends FrameLayout {

    @NotNull
    private static final String IMAGEVIEW_TAG = "MA_ASSETVIEW_IMAGE_TAG";

    @NotNull
    private static final String LOTTIEVIEW_TAG = "MA_ASSETVIEW_LOTTIE_TAG";
    public static final int PLACEHOLDER_NOT_DEFINED = -1;

    @NotNull
    private static final String VIDEOVIEW_TAG = "MA_ASSETVIEW_VIDEO_TAG";

    @NotNull
    private ViewMaAssetViewBinding binding;
    private MAImageAssetRenderer imageRenderer;
    private MALottieAssetRenderer lottieAssetRenderer;

    @Nullable
    private MADrawable placeholderAsset;
    private MAAssetTypeRendererFactory rendererFactory;
    private MAVideoAssetRenderer videoAssetRenderer;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$AssetViewTag;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "tag", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTag", "()Ljava/lang/String;", "IMAGE_VIEW", "LOTTIE_VIEW", "VIDEO_VIEW", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum AssetViewTag {
        IMAGE_VIEW(MAAssetView.IMAGEVIEW_TAG),
        LOTTIE_VIEW(MAAssetView.LOTTIEVIEW_TAG),
        VIDEO_VIEW(MAAssetView.VIDEOVIEW_TAG);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String tag;

        AssetViewTag(String str) {
            this.tag = str;
        }

        @NotNull
        public static EnumEntries<AssetViewTag> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getTag() {
            return this.tag;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MARendererFactoryNotSetException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MARendererFactoryNotSetException extends Exception {
        public MARendererFactoryNotSetException() {
            super("Renderer factory be initialized before attempting to draw with this view");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAAssetView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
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

    private final /* synthetic */ <V extends View> V addViewForTagAndPruneOthers(AssetViewTag assetViewTag, Function0<? extends V> construction) {
        V v = (V) findViewWithTag(assetViewTag.getTag());
        if (v != null) {
            return v;
        }
        AssetViewTag[] assetViewTagArrValues = AssetViewTag.values();
        ArrayList arrayList = new ArrayList();
        for (AssetViewTag assetViewTag2 : assetViewTagArrValues) {
            if (!Intrinsics.areEqual(assetViewTag2.name(), assetViewTag.name())) {
                arrayList.add(assetViewTag2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            removeView(findViewWithTag(((AssetViewTag) it.next()).getTag()));
        }
        V v2 = (V) construction.invoke();
        addCommonLayoutParams(v2, assetViewTag.getTag());
        addView(v2);
        return v2;
    }

    private final void prepareForDrawing() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setVisibility(8);
        }
    }

    public final void configure(@NotNull MAAssetViewConfig configuration) {
        Drawable drawableCreate;
        MADrawableFactoryProvider drawableFactoryProvider;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.rendererFactory = configuration.getRendererFactory();
        this.placeholderAsset = configuration.getPlaceholder();
        MADrawable placeholder = configuration.getPlaceholder();
        if (placeholder instanceof MADrawable.MADrawableRes) {
            drawableCreate = a.getDrawable(getContext(), configuration.getPlaceholder().getResourceId());
        } else {
            drawableCreate = (!(placeholder instanceof MADrawable.MADrawableSpecWrapper) || (drawableFactoryProvider = configuration.getDrawableFactoryProvider()) == null) ? null : drawableFactoryProvider.create(configuration.getPlaceholder().getDrawableSpec());
        }
        if (drawableCreate != null) {
            this.binding.placeholderImageView.setImageDrawable(drawableCreate);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void drawAsset(@NotNull MAAssetType assetType) throws NoWhenBranchMatchedException, MARendererFactoryNotSetException {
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
                lottieAnimationView.i(animatorListener);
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
            Intrinsics.checkNotNullExpressionValue(imageView3, "placeholderImageView");
            mALottieAssetRenderer.drawAsset(mALottieAsset, lottieAnimationView, imageView3);
            return;
        }
        if (!(assetType instanceof MAAssetType.MAVideoAsset)) {
            throw new NoWhenBranchMatchedException();
        }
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
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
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
        Intrinsics.checkNotNullExpressionValue(imageView4, "placeholderImageView");
        mAVideoAssetRenderer.drawAsset((MAAssetType.MAVideoAsset) assetType, mASimpleVideoView2, imageView4);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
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

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAAssetView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public MAAssetView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewMaAssetViewBinding viewMaAssetViewBindingInflate = ViewMaAssetViewBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewMaAssetViewBindingInflate, "inflate(...)");
        this.binding = viewMaAssetViewBindingInflate;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MAAssetView, i, i);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MAAssetView_placeholderAsset, -1);
            MADrawable.MADrawableRes mADrawableRes = resourceId != -1 ? new MADrawable.MADrawableRes(resourceId) : null;
            typedArrayObtainStyledAttributes.recycle();
            this.placeholderAsset = mADrawableRes;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/assets/view/MAAssetView$MAAssetViewConfig;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "placeholder", "Lcom/disney/wdpro/ma/support/images/MADrawable;", "drawableFactoryProvider", "Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/support/images/MADrawable;Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;)V", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getPlaceholder", "()Lcom/disney/wdpro/ma/support/images/MADrawable;", "getDrawableFactoryProvider", "()Lcom/disney/wdpro/ma/support/images/drawable/spec/factory/MADrawableFactoryProvider;", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "ma-assets_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAAssetViewConfig {

        @Nullable
        private final MADrawableFactoryProvider drawableFactoryProvider;

        @Nullable
        private final MADrawable placeholder;

        @NotNull
        private final MAAssetTypeRendererFactory rendererFactory;

        public MAAssetViewConfig(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @Nullable MADrawable mADrawable, @Nullable MADrawableFactoryProvider mADrawableFactoryProvider) {
            Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
            this.rendererFactory = mAAssetTypeRendererFactory;
            this.placeholder = mADrawable;
            this.drawableFactoryProvider = mADrawableFactoryProvider;
        }

        public static /* synthetic */ MAAssetViewConfig copy$default(MAAssetViewConfig mAAssetViewConfig, MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADrawable mADrawable, MADrawableFactoryProvider mADrawableFactoryProvider, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetTypeRendererFactory = mAAssetViewConfig.rendererFactory;
            }
            if ((i & 2) != 0) {
                mADrawable = mAAssetViewConfig.placeholder;
            }
            if ((i & 4) != 0) {
                mADrawableFactoryProvider = mAAssetViewConfig.drawableFactoryProvider;
            }
            return mAAssetViewConfig.copy(mAAssetTypeRendererFactory, mADrawable, mADrawableFactoryProvider);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MADrawable getPlaceholder() {
            return this.placeholder;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MADrawableFactoryProvider getDrawableFactoryProvider() {
            return this.drawableFactoryProvider;
        }

        @NotNull
        public final MAAssetViewConfig copy(@NotNull MAAssetTypeRendererFactory rendererFactory, @Nullable MADrawable placeholder, @Nullable MADrawableFactoryProvider drawableFactoryProvider) {
            Intrinsics.checkNotNullParameter(rendererFactory, "rendererFactory");
            return new MAAssetViewConfig(rendererFactory, placeholder, drawableFactoryProvider);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAAssetViewConfig)) {
                return false;
            }
            MAAssetViewConfig mAAssetViewConfig = (MAAssetViewConfig) other;
            return Intrinsics.areEqual(this.rendererFactory, mAAssetViewConfig.rendererFactory) && Intrinsics.areEqual(this.placeholder, mAAssetViewConfig.placeholder) && Intrinsics.areEqual(this.drawableFactoryProvider, mAAssetViewConfig.drawableFactoryProvider);
        }

        @Nullable
        public final MADrawableFactoryProvider getDrawableFactoryProvider() {
            return this.drawableFactoryProvider;
        }

        @Nullable
        public final MADrawable getPlaceholder() {
            return this.placeholder;
        }

        @NotNull
        public final MAAssetTypeRendererFactory getRendererFactory() {
            return this.rendererFactory;
        }

        public int hashCode() {
            int iHashCode = this.rendererFactory.hashCode() * 31;
            MADrawable mADrawable = this.placeholder;
            int iHashCode2 = (iHashCode + (mADrawable == null ? 0 : mADrawable.hashCode())) * 31;
            MADrawableFactoryProvider mADrawableFactoryProvider = this.drawableFactoryProvider;
            return iHashCode2 + (mADrawableFactoryProvider != null ? mADrawableFactoryProvider.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MAAssetViewConfig(rendererFactory=" + this.rendererFactory + ", placeholder=" + this.placeholder + ", drawableFactoryProvider=" + this.drawableFactoryProvider + ")";
        }

        public /* synthetic */ MAAssetViewConfig(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, MADrawable mADrawable, MADrawableFactoryProvider mADrawableFactoryProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetTypeRendererFactory, (i & 2) != 0 ? null : mADrawable, (i & 4) != 0 ? null : mADrawableFactoryProvider);
        }
    }

    public /* synthetic */ MAAssetView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
