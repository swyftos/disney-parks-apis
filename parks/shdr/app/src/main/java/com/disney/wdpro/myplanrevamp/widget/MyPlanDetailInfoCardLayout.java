package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailInifoCardLayoutBinding;
import com.disney.wdpro.support.exception.ExceptionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011J.\u0010\u0014\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011J\u0012\u0010\u0018\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/MyPlanDetailInfoCardLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailInifoCardLayoutBinding;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "initDateTipLayout", "", "dateText", "", "textColor", "tipBgUrl", "initSubTipLayout", "tipIconUrl", "text", "backgroundColor", "loadListTipBg", "setListCardBgMargin", "isShow", "", "setSubTipLlBackground", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailInfoCardLayout extends FrameLayout {
    private MyplanDetailInifoCardLayoutBinding bindingView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailInfoCardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = MyplanDetailInifoCardLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        setListCardBgMargin(false);
    }

    private final void loadListTipBg(String tipBgUrl) {
        if (tipBgUrl == null || tipBgUrl.length() == 0) {
            return;
        }
        Glide.with(getContext()).load(tipBgUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailInfoCardLayout.loadListTipBg.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                MyPlanDetailInfoCardLayout.this.bindingView.tipBgLl.setBackground(resource);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }
        });
    }

    private final void setListCardBgMargin(boolean isShow) {
        this.bindingView.tipBgLl.setVisibility(isShow ? 0 : 8);
        ViewGroup.LayoutParams layoutParams = this.bindingView.listCardView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = isShow ? getContext().getResources().getDimensionPixelSize(R.dimen.myplan_detail_list_time_tip_height) : getContext().getResources().getDimensionPixelSize(com.disney.wdpro.support.R.dimen.zero_dimen);
    }

    private final void setSubTipLlBackground(String backgroundColor) {
        if (backgroundColor == null || backgroundColor.length() == 0) {
            return;
        }
        float dimension = getResources().getDimension(com.disney.wdpro.support.R.dimen.margin_4);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{dimension, dimension, dimension, dimension, dimension, dimension, dimension, dimension}, null, null));
        try {
            shapeDrawable.getPaint().setColor(Color.parseColor(backgroundColor));
            this.bindingView.subTipLl.setBackground(shapeDrawable);
        } catch (IllegalArgumentException e) {
            ExceptionHandler.normal(e).handleException();
        }
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView recyclerView = this.bindingView.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        return recyclerView;
    }

    public final void initDateTipLayout(String dateText, String textColor, String tipBgUrl) {
        this.bindingView.timeTipTv.setText(dateText != null ? dateText : "");
        if (textColor != null && textColor.length() != 0) {
            this.bindingView.timeTipTv.setTextColor(Color.parseColor(textColor));
        }
        loadListTipBg(tipBgUrl);
        setListCardBgMargin(!(dateText == null || dateText.length() == 0));
    }

    public final void initSubTipLayout(String tipIconUrl, String text, String backgroundColor, String textColor) {
        if (text == null || text.length() == 0) {
            this.bindingView.subTipLl.setVisibility(8);
            return;
        }
        this.bindingView.subTipLl.setVisibility(0);
        setSubTipLlBackground(backgroundColor);
        this.bindingView.tipTitleTv.setText(text);
        if (textColor != null && textColor.length() != 0) {
            this.bindingView.tipTitleTv.setTextColor(Color.parseColor(textColor));
        }
        if (tipIconUrl == null || tipIconUrl.length() == 0) {
            this.bindingView.tipIcon.setVisibility(8);
        } else {
            this.bindingView.tipIcon.setVisibility(0);
            Intrinsics.checkNotNull(Glide.with(getContext()).load(tipIconUrl).into(this.bindingView.tipIcon));
        }
    }
}
