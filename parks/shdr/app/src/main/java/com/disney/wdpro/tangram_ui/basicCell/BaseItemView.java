package com.disney.wdpro.tangram_ui.basicCell;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&J\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0011H&J\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0017J\u0010\u0010\u001a\u001a\u00020\r2\b\b\u0001\u0010\u001b\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010\u0017J\u0010\u0010!\u001a\u00020\r2\b\b\u0001\u0010\"\u001a\u00020\nJ\u000e\u0010#\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/tangram_ui/basicCell/BaseItemView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "initView", "", "getImageView", "Landroid/widget/ImageView;", "getTitleTextView", "Landroid/widget/TextView;", "getSubTitleTextView", "loadImageUrl", "Lcom/bumptech/glide/request/target/Target;", "Landroid/graphics/drawable/Drawable;", "url", "", "setTitleText", "titleText", "setTitleTextColor", "titleTextColor", "setTitleTextSize", "titleTextSize", "", "setSubTitleText", "subTitleText", "setSubTitleTextColor", "subTitleTextColor", "setSubTitleTextSize", "subTitleTextSize", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseItemView extends FrameLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseItemView(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public abstract ImageView getImageView();

    public abstract TextView getSubTitleTextView();

    public abstract TextView getTitleTextView();

    public abstract void initView();

    public final Target<Drawable> loadImageUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ViewTarget<ImageView, Drawable> viewTargetInto = Glide.with(getContext()).load(url).into(getImageView());
        Intrinsics.checkNotNullExpressionValue(viewTargetInto, "into(...)");
        return viewTargetInto;
    }

    public final void setSubTitleText(String subTitleText) {
        getSubTitleTextView().setText(subTitleText);
    }

    public final void setSubTitleTextColor(int subTitleTextColor) {
        getSubTitleTextView().setTextColor(subTitleTextColor);
    }

    public final void setSubTitleTextSize(float subTitleTextSize) {
        getSubTitleTextView().setTextSize(subTitleTextSize);
    }

    public final void setTitleText(String titleText) {
        getTitleTextView().setText(titleText);
    }

    public final void setTitleTextColor(int titleTextColor) {
        getTitleTextView().setTextColor(titleTextColor);
    }

    public final void setTitleTextSize(float titleTextSize) {
        getTitleTextView().setTextSize(titleTextSize);
    }
}
