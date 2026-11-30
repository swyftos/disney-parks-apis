package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieListener;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.NoPlanLayoutBinding;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dJ\u001a\u0010\u001e\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001dJ\u0010\u0010!\u001a\u00020\u001b2\b\u0010\"\u001a\u0004\u0018\u00010\u001dJ\u0012\u0010#\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006$"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/NoPlanLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/NoPlanLayoutBinding;", "allPlanIv", "Landroid/widget/ImageView;", "getAllPlanIv", "()Landroid/widget/ImageView;", "positiveBtn", "Landroid/widget/Button;", "getPositiveBtn", "()Landroid/widget/Button;", "neutralTv", "Landroid/widget/TextView;", "getNeutralTv", "()Landroid/widget/TextView;", "onTouchEvent", "", "event", "Landroid/view/MotionEvent;", "loadBackground", "", "bgUrl", "", "loadTopImageOrAnimation", "lottieJsonStr", "topAreaUrl", "loadTitleImage", "titleUrl", "loadTopImage", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoPlanLayout extends FrameLayout {
    private NoPlanLayoutBinding bindingView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoPlanLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = NoPlanLayoutBinding.inflate(LayoutInflater.from(context), this, true);
    }

    private final void loadTopImage(String topAreaUrl) {
        if (topAreaUrl == null || topAreaUrl.length() == 0) {
            return;
        }
        Glide.with(getContext()).load(topAreaUrl).into(this.bindingView.areaIv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadTopImageOrAnimation$lambda$0(NoPlanLayout noPlanLayout, Throwable th) {
        noPlanLayout.bindingView.areaLottieView.setVisibility(8);
        noPlanLayout.bindingView.areaIv.setVisibility(0);
    }

    public final ImageView getAllPlanIv() {
        ImageView allPlanIv = this.bindingView.allPlanIv;
        Intrinsics.checkNotNullExpressionValue(allPlanIv, "allPlanIv");
        return allPlanIv;
    }

    public final TextView getNeutralTv() {
        MaterialTextView neutralTv = this.bindingView.neutralTv;
        Intrinsics.checkNotNullExpressionValue(neutralTv, "neutralTv");
        return neutralTv;
    }

    public final Button getPositiveBtn() {
        Button positiveBtn = this.bindingView.positiveBtn;
        Intrinsics.checkNotNullExpressionValue(positiveBtn, "positiveBtn");
        return positiveBtn;
    }

    public final void loadBackground(String bgUrl) {
        Glide.with(getContext()).load(bgUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.widget.NoPlanLayout.loadBackground.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                NoPlanLayout.this.bindingView.bgView.setBackground(resource);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }
        });
    }

    public final void loadTitleImage(String titleUrl) {
        if (titleUrl == null || titleUrl.length() == 0) {
            return;
        }
        Glide.with(getContext()).load(titleUrl).error(R.drawable.title_no_plan_default_bg).placeholder(R.drawable.title_no_plan_default_bg).into(this.bindingView.titleIv);
    }

    public final void loadTopImageOrAnimation(String lottieJsonStr, String topAreaUrl) {
        this.bindingView.areaLottieView.setVisibility(0);
        this.bindingView.areaIv.setVisibility(8);
        if (lottieJsonStr != null && lottieJsonStr.length() != 0) {
            this.bindingView.areaLottieView.setAnimationFromUrl(lottieJsonStr);
            this.bindingView.areaLottieView.setFailureListener(new LottieListener() { // from class: com.disney.wdpro.myplanrevamp.widget.NoPlanLayout$$ExternalSyntheticLambda0
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    NoPlanLayout.loadTopImageOrAnimation$lambda$0(this.f$0, (Throwable) obj);
                }
            });
            this.bindingView.areaLottieView.playAnimation();
        } else if (topAreaUrl == null || topAreaUrl.length() == 0) {
            this.bindingView.areaLottieView.setAnimation("no_plan_top_area.json");
            this.bindingView.areaLottieView.playAnimation();
        } else {
            this.bindingView.areaLottieView.setVisibility(8);
            this.bindingView.areaIv.setVisibility(0);
            loadTopImage(topAreaUrl);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }
}
