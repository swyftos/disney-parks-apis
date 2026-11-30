package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.UpsellLayoutBinding;
import com.disney.wdpro.myplanrevamp.utlis.ViewUtils;
import com.disney.wdpro.support.util.DensityUtils;
import com.disney.wdpro.support.util.ViewExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J \u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\tR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow;", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "popupView", "Landroid/view/View;", "upsellCardClickListener", "Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow$OnUpsellCardClickListener;", "finalHeight", "", "binding", "Lcom/disney/wdpro/myplanrevamp/databinding/UpsellLayoutBinding;", "initView", "", "setPopupWindow", "show", "rootView", "vertical", "imageUrl", "", "setOnUpsellClickListener", "listener", "Companion", "OnUpsellCardClickListener", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UpsellPopWindow extends PopupWindow {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile UpsellPopWindow instance;
    private UpsellLayoutBinding binding;
    private int finalHeight;
    private View popupView;
    private OnUpsellCardClickListener upsellCardClickListener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow$Companion;", "", "<init>", "()V", "instance", "Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow;", "getInstance", "context", "Landroid/content/Context;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UpsellPopWindow getInstance(Context context) {
            UpsellPopWindow upsellPopWindow;
            Intrinsics.checkNotNullParameter(context, "context");
            UpsellPopWindow upsellPopWindow2 = UpsellPopWindow.instance;
            if (upsellPopWindow2 != null) {
                return upsellPopWindow2;
            }
            synchronized (this) {
                upsellPopWindow = UpsellPopWindow.instance;
                if (upsellPopWindow == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    upsellPopWindow = new UpsellPopWindow(applicationContext);
                    UpsellPopWindow.instance = upsellPopWindow;
                }
            }
            return upsellPopWindow;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/UpsellPopWindow$OnUpsellCardClickListener;", "", "onUpsellClick", "", "onCloseClick", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnUpsellCardClickListener {
        void onCloseClick();

        void onUpsellClick();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsellPopWindow(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
        setPopupWindow(context);
    }

    private final void initView(Context context) {
        UpsellLayoutBinding upsellLayoutBinding = null;
        UpsellLayoutBinding upsellLayoutBindingInflate = UpsellLayoutBinding.inflate(LayoutInflater.from(context), null, false);
        this.binding = upsellLayoutBindingInflate;
        if (upsellLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            upsellLayoutBindingInflate = null;
        }
        ImageView upsellIv = upsellLayoutBindingInflate.upsellIv;
        Intrinsics.checkNotNullExpressionValue(upsellIv, "upsellIv");
        ViewExtensionKt.setDebouncedOnClickListener$default(upsellIv, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return UpsellPopWindow.initView$lambda$0(this.f$0);
            }
        }, 1, null);
        UpsellLayoutBinding upsellLayoutBinding2 = this.binding;
        if (upsellLayoutBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            upsellLayoutBinding2 = null;
        }
        FrameLayout closeButtonFl = upsellLayoutBinding2.closeButtonFl;
        Intrinsics.checkNotNullExpressionValue(closeButtonFl, "closeButtonFl");
        ViewExtensionKt.setDebouncedOnClickListener$default(closeButtonFl, 0L, new Function0() { // from class: com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return UpsellPopWindow.initView$lambda$1(this.f$0);
            }
        }, 1, null);
        UpsellLayoutBinding upsellLayoutBinding3 = this.binding;
        if (upsellLayoutBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            upsellLayoutBinding = upsellLayoutBinding3;
        }
        this.popupView = upsellLayoutBinding.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$0(UpsellPopWindow upsellPopWindow) {
        OnUpsellCardClickListener onUpsellCardClickListener = upsellPopWindow.upsellCardClickListener;
        if (onUpsellCardClickListener != null) {
            onUpsellCardClickListener.onUpsellClick();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initView$lambda$1(UpsellPopWindow upsellPopWindow) {
        OnUpsellCardClickListener onUpsellCardClickListener = upsellPopWindow.upsellCardClickListener;
        if (onUpsellCardClickListener != null) {
            onUpsellCardClickListener.onCloseClick();
        }
        return Unit.INSTANCE;
    }

    private final void setPopupWindow(Context context) {
        setContentView(this.popupView);
        setWidth(DensityUtils.INSTANCE.getScreenRealWidth(context));
        setOutsideTouchable(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(R.style.anim_upsell_pop);
    }

    public final void setOnUpsellClickListener(OnUpsellCardClickListener listener) {
        this.upsellCardClickListener = listener;
    }

    public final void show(final View rootView, final int vertical, String imageUrl) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (imageUrl == null || imageUrl.length() == 0 || !ViewUtils.INSTANCE.isImageTypeUrl(imageUrl)) {
            return;
        }
        if (isShowing()) {
            dismiss();
        }
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final int iDipToPx = densityUtils.dipToPx(context, 126.0f);
        Context context2 = rootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final int iDipToPx2 = densityUtils.dipToPx(context2, 186.0f);
        Glide.with(rootView.getContext()).asBitmap().load(imageUrl).into(new CustomTarget<Bitmap>() { // from class: com.disney.wdpro.myplanrevamp.widget.UpsellPopWindow.show.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Bitmap resource, Transition<? super Bitmap> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                int width = resource.getWidth();
                int height = resource.getHeight();
                DensityUtils densityUtils2 = DensityUtils.INSTANCE;
                Context context3 = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                int screenRealWidth = (densityUtils2.getScreenRealWidth(context3) * height) / width;
                UpsellPopWindow upsellPopWindow = this;
                int i = iDipToPx;
                if (screenRealWidth < i || screenRealWidth > (i = iDipToPx2)) {
                    screenRealWidth = i;
                }
                upsellPopWindow.finalHeight = screenRealWidth;
                UpsellLayoutBinding upsellLayoutBinding = this.binding;
                UpsellLayoutBinding upsellLayoutBinding2 = null;
                if (upsellLayoutBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    upsellLayoutBinding = null;
                }
                ViewGroup.LayoutParams layoutParams = upsellLayoutBinding.upsellIv.getLayoutParams();
                Context context4 = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                layoutParams.width = densityUtils2.getScreenRealWidth(context4);
                layoutParams.height = this.finalHeight;
                UpsellLayoutBinding upsellLayoutBinding3 = this.binding;
                if (upsellLayoutBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    upsellLayoutBinding3 = null;
                }
                upsellLayoutBinding3.upsellIv.setLayoutParams(layoutParams);
                UpsellLayoutBinding upsellLayoutBinding4 = this.binding;
                if (upsellLayoutBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    upsellLayoutBinding2 = upsellLayoutBinding4;
                }
                upsellLayoutBinding2.upsellIv.setImageBitmap(resource);
                this.showAtLocation(rootView, 81, 0, vertical);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }
        });
    }
}
