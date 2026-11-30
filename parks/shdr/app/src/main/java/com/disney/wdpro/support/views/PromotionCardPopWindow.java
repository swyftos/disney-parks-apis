package com.disney.wdpro.support.views;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.models.PromotionCard;
import com.disney.wdpro.support.util.AccessibilityUtil;
import com.squareup.picasso.Picasso;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002*+B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0018\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010\u001f\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J6\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\f2\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0007J\u0010\u0010(\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010\u0017R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082D¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/wdpro/support/views/PromotionCardPopWindow;", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "promotion", "Lcom/disney/wdpro/support/models/PromotionCard;", "popWidth", "", "popHeight", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/support/models/PromotionCard;II)V", "promotionView", "Landroid/view/View;", "contentRootView", "Landroidx/cardview/widget/CardView;", "promotionImageView", "Landroid/widget/ImageView;", "promotionTitle", "Landroid/widget/TextView;", "promotionDescription", "promotionLookMore", "promotionCloseIcon", "promotionCardClickListener", "Lcom/disney/wdpro/support/views/PromotionCardPopWindow$OnPromotionCardClickListener;", "debouncedOnClickListener", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "minimumInterval", "", "initView", "", "setData", "setPopupWindow", "show", "animStyle", "backGround", "Landroid/graphics/drawable/Drawable;", "rootView", "gravity", "horizontal", "vertical", "setOnPromotionClickListener", "listener", "OnPromotionCardClickListener", "MyDebouncedOnClickListener", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PromotionCardPopWindow extends PopupWindow {
    private CardView contentRootView;
    private DebouncedOnClickListener debouncedOnClickListener;
    private final long minimumInterval;
    private OnPromotionCardClickListener promotionCardClickListener;
    private ImageView promotionCloseIcon;
    private TextView promotionDescription;
    private ImageView promotionImageView;
    private TextView promotionLookMore;
    private TextView promotionTitle;
    private View promotionView;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/views/PromotionCardPopWindow$MyDebouncedOnClickListener;", "Lcom/disney/wdpro/support/views/DebouncedOnClickListener;", "<init>", "(Lcom/disney/wdpro/support/views/PromotionCardPopWindow;)V", "onDebouncedClick", "", "v", "Landroid/view/View;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class MyDebouncedOnClickListener extends DebouncedOnClickListener {
        public MyDebouncedOnClickListener() {
            super(PromotionCardPopWindow.this.minimumInterval);
        }

        @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
        public void onDebouncedClick(View v) {
            OnPromotionCardClickListener onPromotionCardClickListener;
            if (PromotionCardPopWindow.this.promotionCardClickListener == null || (onPromotionCardClickListener = PromotionCardPopWindow.this.promotionCardClickListener) == null) {
                return;
            }
            onPromotionCardClickListener.setOnPromotionClick(v);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/views/PromotionCardPopWindow$OnPromotionCardClickListener;", "", "setOnPromotionClick", "", "v", "Landroid/view/View;", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface OnPromotionCardClickListener {
        void setOnPromotionClick(View v);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromotionCardPopWindow(Context context, PromotionCard promotion, int i, int i2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.minimumInterval = 1500L;
        initView(context);
        setData(context, promotion);
        setPopupWindow(i, i2);
    }

    private final void initView(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        View viewInflate = layoutInflaterFrom.inflate(R.layout.my_promotion_card, (ViewGroup) null);
        this.promotionView = viewInflate;
        this.contentRootView = viewInflate != null ? (CardView) viewInflate.findViewById(R.id.contentRoot) : null;
        View view = this.promotionView;
        this.promotionImageView = view != null ? (ImageView) view.findViewById(R.id.promotionImageView) : null;
        View view2 = this.promotionView;
        this.promotionTitle = view2 != null ? (TextView) view2.findViewById(R.id.promotionTitle) : null;
        View view3 = this.promotionView;
        this.promotionDescription = view3 != null ? (TextView) view3.findViewById(R.id.promotionDescription) : null;
        View view4 = this.promotionView;
        this.promotionLookMore = view4 != null ? (TextView) view4.findViewById(R.id.promotionLookMore) : null;
        View view5 = this.promotionView;
        this.promotionCloseIcon = view5 != null ? (ImageView) view5.findViewById(R.id.promotionCloseIcon) : null;
        MyDebouncedOnClickListener myDebouncedOnClickListener = new MyDebouncedOnClickListener();
        this.debouncedOnClickListener = myDebouncedOnClickListener;
        ImageView imageView = this.promotionCloseIcon;
        if (imageView != null) {
            imageView.setOnClickListener(myDebouncedOnClickListener);
        }
        CardView cardView = this.contentRootView;
        if (cardView != null) {
            cardView.setOnClickListener(this.debouncedOnClickListener);
        }
        TextView textView = this.promotionLookMore;
        if (textView != null) {
            textView.setOnClickListener(this.debouncedOnClickListener);
        }
        AccessibilityUtil.setAccessibilityDelegate(this.promotionCloseIcon, context.getString(R.string.accessibility_close_content_description), Button.class.getName());
    }

    private final void setData(Context context, PromotionCard promotion) {
        if (!TextUtils.isEmpty(promotion.getBackGroundColor())) {
            int color = context.getResources().getColor(R.color.disney_blue);
            String backGroundColor = promotion.getBackGroundColor();
            if (backGroundColor.length() == 7 && StringsKt.startsWith$default(backGroundColor, "#", false, 2, (Object) null)) {
                CardView cardView = this.contentRootView;
                if (cardView != null) {
                    cardView.setCardBackgroundColor(Color.parseColor(backGroundColor));
                }
            } else {
                CardView cardView2 = this.contentRootView;
                if (cardView2 != null) {
                    cardView2.setCardBackgroundColor(color);
                }
            }
        }
        if (!TextUtils.isEmpty(promotion.getSketchViewUrl())) {
            Picasso.get().load(promotion.getSketchViewUrl()).into(this.promotionImageView);
        }
        TextView textView = this.promotionTitle;
        if (textView != null) {
            textView.setText(promotion.getPromotionTitle());
        }
        TextView textView2 = this.promotionDescription;
        if (textView2 != null) {
            textView2.setText(promotion.getPromotionDes());
        }
        TextView textView3 = this.promotionLookMore;
        if (textView3 != null) {
            textView3.setText(promotion.getPromotionLinkText());
        }
        AccessibilityUtil.setAccessibilityDelegate(this.promotionLookMore, Button.class.getName());
    }

    private final void setPopupWindow(int popWidth, int popHeight) {
        setContentView(this.promotionView);
        setWidth(popWidth);
        setHeight(popHeight);
        setOutsideTouchable(false);
    }

    public final void setOnPromotionClickListener(OnPromotionCardClickListener listener) {
        this.promotionCardClickListener = listener;
    }

    public final void show(int animStyle, Drawable backGround, View rootView, int gravity, int horizontal, int vertical) {
        Intrinsics.checkNotNullParameter(backGround, "backGround");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        setAnimationStyle(animStyle);
        setBackgroundDrawable(backGround);
        showAtLocation(rootView, gravity, horizontal, vertical);
    }
}
