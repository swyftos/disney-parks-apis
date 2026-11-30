package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailOrderCardLayoutBinding;
import com.disney.wdpro.myplanrevamp.model.EntitlementType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/MyPlanDetailOrderCardLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailOrderCardLayoutBinding;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "loadOrderIcon", "", "bgUrl", "", "setCardBackgroundType", "entitlementType", "Lcom/disney/wdpro/myplanrevamp/model/EntitlementType;", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailOrderCardLayout extends FrameLayout {
    private MyplanDetailOrderCardLayoutBinding bindingView;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EntitlementType.values().length];
            try {
                iArr[EntitlementType.VIP_TOUR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_EPEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EntitlementType.DREAM_DAY_WITHOUT_EPEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailOrderCardLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.bindingView = MyplanDetailOrderCardLayoutBinding.inflate(LayoutInflater.from(context), this, true);
    }

    public final RecyclerView getRecyclerView() {
        RecyclerView orderRecyclerView = this.bindingView.orderRecyclerView;
        Intrinsics.checkNotNullExpressionValue(orderRecyclerView, "orderRecyclerView");
        return orderRecyclerView;
    }

    public final void loadOrderIcon(String bgUrl) {
        if (bgUrl == null || bgUrl.length() == 0) {
            return;
        }
        Glide.with(getContext()).load(bgUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailOrderCardLayout.loadOrderIcon.1
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(Drawable placeholder) {
            }

            public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource, "resource");
                MyPlanDetailOrderCardLayout.this.bindingView.orderIconLl.setBackground(resource);
                MyPlanDetailOrderCardLayout.this.bindingView.orderIconLl.setVisibility(0);
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }
        });
    }

    public final void setCardBackgroundType(EntitlementType entitlementType) {
        Intrinsics.checkNotNullParameter(entitlementType, "entitlementType");
        int i = WhenMappings.$EnumSwitchMapping$0[entitlementType.ordinal()];
        if (i == 1) {
            this.bindingView.gradientView.setVisibility(0);
            this.bindingView.strokeView.setVisibility(0);
            this.bindingView.strokeView.setBackgroundResource(R.drawable.viptour_item_solid_bg);
            this.bindingView.gradientView.setBackgroundResource(R.drawable.myplan_detail_order_card_vip_tour_bg);
            return;
        }
        if (i != 2 && i != 3) {
            this.bindingView.gradientView.setVisibility(8);
            this.bindingView.strokeView.setVisibility(8);
        } else {
            this.bindingView.gradientView.setVisibility(0);
            this.bindingView.strokeView.setVisibility(0);
            this.bindingView.strokeView.setBackgroundResource(R.drawable.myplan_detail_order_card_withe_bg);
            this.bindingView.gradientView.setBackgroundResource(R.drawable.myplan_detail_order_card_dreamday_bg);
        }
    }
}
