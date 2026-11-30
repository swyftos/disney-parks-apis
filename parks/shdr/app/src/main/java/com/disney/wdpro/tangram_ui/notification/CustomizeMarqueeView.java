package com.disney.wdpro.tangram_ui.notification;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.ViewFlipper;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.disney.wdpro.support.util.AccessibilityUtil;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000bH\u0014J\b\u0010\u0017\u001a\u00020\u000fH\u0014J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\u0010\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u001b\u001a\u00020\u000bJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\u001d\u001a\u00020\u000f2\b\b\u0001\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010!\u001a\u00020\u000f2\b\b\u0001\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020 J\b\u0010\"\u001a\u00020\u000fH\u0002J\u0018\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/disney/wdpro/tangram_ui/notification/CustomizeMarqueeView;", "Landroid/widget/ViewFlipper;", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewBaseAdapter$OnDataChangedListener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "itemShowCount", "", "marqueeViewBaseAdapter", "Lcom/disney/wdpro/tangram_ui/notification/MarqueeViewAdapter;", "onChanged", "", "resetFlipper", "startFlipping", "stopFlipping", "onVisibilityChanged", "changedView", "Landroid/view/View;", "visibility", "onAttachedToWindow", "onDetachedFromWindow", "setAdapter", "adapter", "getItemCount", "setItemShowCount", "setInAnimation", "id", "durationMillis", "", "setOutAnimation", "updateItemViewAndDataBinding", "getRealPosition", MapBundleKey.MapObjKey.OBJ_SL_INDEX, "currentIndex", "tangram-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomizeMarqueeView extends ViewFlipper implements MarqueeViewBaseAdapter.OnDataChangedListener {
    private int itemShowCount;
    private MarqueeViewAdapter marqueeViewBaseAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizeMarqueeView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemShowCount = 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomizeMarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itemShowCount = 1;
    }

    private final int getRealPosition(int index, int currentIndex) {
        if ((index == 0 && currentIndex == 0) || currentIndex == getItemCount() - 1) {
            return 0;
        }
        return currentIndex + 1;
    }

    private final void updateItemViewAndDataBinding() {
        MarqueeViewAdapter marqueeViewAdapter;
        MarqueeViewAdapter marqueeViewAdapter2;
        removeAllViews();
        int itemCount = getItemCount() % this.itemShowCount == 0 ? getItemCount() / this.itemShowCount : (getItemCount() / this.itemShowCount) + 1;
        int realPosition = 0;
        for (int i = 0; i < itemCount; i++) {
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            linearLayout.removeAllViews();
            int i2 = this.itemShowCount;
            if (i2 > 1) {
                for (int i3 = 0; i3 < i2; i3++) {
                    MarqueeViewAdapter marqueeViewAdapter3 = this.marqueeViewBaseAdapter;
                    View viewOnCreateView = marqueeViewAdapter3 != null ? marqueeViewAdapter3.onCreateView(this) : null;
                    linearLayout.addView(viewOnCreateView);
                    realPosition = getRealPosition(i3, realPosition);
                    if (realPosition < getItemCount() && (marqueeViewAdapter2 = this.marqueeViewBaseAdapter) != null) {
                        marqueeViewAdapter2.onBindView(viewOnCreateView, realPosition);
                    }
                }
            } else {
                MarqueeViewAdapter marqueeViewAdapter4 = this.marqueeViewBaseAdapter;
                View viewOnCreateView2 = marqueeViewAdapter4 != null ? marqueeViewAdapter4.onCreateView(this) : null;
                linearLayout.addView(viewOnCreateView2);
                if (realPosition < getItemCount() && (marqueeViewAdapter = this.marqueeViewBaseAdapter) != null) {
                    marqueeViewAdapter.onBindView(viewOnCreateView2, realPosition);
                }
                realPosition++;
            }
            addView(linearLayout);
        }
    }

    public final int getItemCount() {
        MarqueeViewAdapter marqueeViewAdapter = this.marqueeViewBaseAdapter;
        if (marqueeViewAdapter != null) {
            return marqueeViewAdapter.getItemCount();
        }
        return 0;
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (AccessibilityUtil.getInstance(getContext()).isAccessibilityService()) {
            return;
        }
        startFlipping();
    }

    @Override // com.disney.wdpro.tangram_ui.notification.MarqueeViewBaseAdapter.OnDataChangedListener
    public void onChanged() {
        updateItemViewAndDataBinding();
    }

    @Override // android.widget.ViewFlipper, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (AccessibilityUtil.getInstance(getContext()).isAccessibilityService()) {
            return;
        }
        stopFlipping();
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (AccessibilityUtil.getInstance(getContext()).isAccessibilityService()) {
            return;
        }
        if (visibility == 0) {
            startFlipping();
        } else if (8 == visibility || 4 == visibility) {
            stopFlipping();
        }
    }

    public void resetFlipper() {
        stopFlipping();
        setInAnimation(null);
        setOutAnimation(null);
    }

    public final void setAdapter(MarqueeViewAdapter adapter) {
        this.marqueeViewBaseAdapter = adapter;
        if (adapter != null) {
            adapter.setOnDataChangedListener(this);
        }
    }

    public final void setInAnimation(int id, long durationMillis) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), id);
        animationLoadAnimation.setDuration(durationMillis);
        setInAnimation(animationLoadAnimation);
    }

    public final void setItemShowCount(int itemShowCount) {
        this.itemShowCount = itemShowCount;
    }

    public final void setOutAnimation(int id, long durationMillis) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), id);
        animationLoadAnimation.setDuration(durationMillis);
        setOutAnimation(animationLoadAnimation);
    }

    @Override // android.widget.ViewFlipper
    public void startFlipping() {
        if (getItemCount() <= 1) {
            return;
        }
        super.startFlipping();
    }

    @Override // android.widget.ViewFlipper
    public void stopFlipping() {
        if (getItemCount() <= 1) {
            return;
        }
        super.stopFlipping();
    }
}
