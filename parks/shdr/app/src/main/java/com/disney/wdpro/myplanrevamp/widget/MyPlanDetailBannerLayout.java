package com.disney.wdpro.myplanrevamp.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.disney.wdpro.myplanrevamp.R;
import com.disney.wdpro.myplanrevamp.databinding.MyplanDetailBannerLayoutBinding;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.util.DensityUtils;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u000fJ\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000fH\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u000fH\u0002J\u0010\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020!H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/disney/wdpro/myplanrevamp/widget/MyPlanDetailBannerLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bindingView", "Lcom/disney/wdpro/myplanrevamp/databinding/MyplanDetailBannerLayoutBinding;", "viewPage2", "Landroidx/viewpager2/widget/ViewPager2;", "getViewPage2", "()Landroidx/viewpager2/widget/ViewPager2;", "normalImage", "", "checkedImage", "indicatorCount", "currentSelectedIndex", "loadBackground", "", "bgUrl", "", "initIndicatorView", "count", "updateSelectedIndicator", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "initLeftRightArrowView", "isShow", "", "setArrowIcons", "dip2px", "dpValue", "", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MyPlanDetailBannerLayout extends FrameLayout {
    private MyplanDetailBannerLayoutBinding bindingView;
    private int checkedImage;
    private int currentSelectedIndex;
    private int indicatorCount;
    private int normalImage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPlanDetailBannerLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.normalImage = R.drawable.preview_banenr_dot_normal;
        this.checkedImage = R.drawable.preview_banenr_dot_selected;
        MyplanDetailBannerLayoutBinding myplanDetailBannerLayoutBindingInflate = MyplanDetailBannerLayoutBinding.inflate(LayoutInflater.from(context), this, true);
        this.bindingView = myplanDetailBannerLayoutBindingInflate;
        myplanDetailBannerLayoutBindingInflate.leftArrowIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailBannerLayout._init_$lambda$0(this.f$0, view);
            }
        });
        this.bindingView.rightArrowIv.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MyPlanDetailBannerLayout._init_$lambda$1(this.f$0, view);
            }
        });
        getViewPage2().registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout.3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                MyPlanDetailBannerLayout.this.currentSelectedIndex = position;
                MyPlanDetailBannerLayout myPlanDetailBannerLayout = MyPlanDetailBannerLayout.this;
                myPlanDetailBannerLayout.setArrowIcons(myPlanDetailBannerLayout.currentSelectedIndex);
                MyPlanDetailBannerLayout myPlanDetailBannerLayout2 = MyPlanDetailBannerLayout.this;
                myPlanDetailBannerLayout2.updateSelectedIndicator(myPlanDetailBannerLayout2.currentSelectedIndex);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$0(MyPlanDetailBannerLayout myPlanDetailBannerLayout, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        ViewPager2 viewPage2 = myPlanDetailBannerLayout.getViewPage2();
        int i = myPlanDetailBannerLayout.currentSelectedIndex;
        viewPage2.setCurrentItem(i > 0 ? i - 1 : 0, true);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SensorsDataInstrumented
    public static final void _init_$lambda$1(MyPlanDetailBannerLayout myPlanDetailBannerLayout, View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int i = myPlanDetailBannerLayout.currentSelectedIndex;
        RecyclerView.Adapter adapter = myPlanDetailBannerLayout.getViewPage2().getAdapter();
        if (i < (adapter != null ? adapter.getItemCount() : 0) - 1) {
            myPlanDetailBannerLayout.getViewPage2().setCurrentItem(myPlanDetailBannerLayout.currentSelectedIndex + 1, true);
        }
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
        NBSActionInstrumentation.onClickEventExit();
    }

    private final int dip2px(float dpValue) {
        DensityUtils densityUtils = DensityUtils.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return densityUtils.dipToPx(context, dpValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initIndicatorView$lambda$2(MyPlanDetailBannerLayout myPlanDetailBannerLayout) {
        myPlanDetailBannerLayout.getViewPage2().setCurrentItem(0, true);
    }

    private final void initLeftRightArrowView(boolean isShow) {
        this.bindingView.indicatorLl.setVisibility(isShow ? 0 : 8);
        this.bindingView.leftArrowIv.setVisibility(isShow ? 0 : 8);
        this.bindingView.rightArrowIv.setVisibility(isShow ? 0 : 8);
        this.bindingView.leftArrowIv.setBackgroundResource(R.drawable.detail_banner_left_arrow_white_icon);
        this.bindingView.rightArrowIv.setBackgroundResource(R.drawable.detail_banner_right_arrow_dark_icon);
        setArrowIcons(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setArrowIcons(int position) {
        if (position == 0) {
            this.bindingView.leftArrowIv.setBackgroundResource(R.drawable.detail_banner_left_arrow_white_icon);
            this.bindingView.rightArrowIv.setBackgroundResource(R.drawable.detail_banner_right_arrow_dark_icon);
        } else if (position == this.indicatorCount - 1) {
            this.bindingView.leftArrowIv.setBackgroundResource(R.drawable.detail_banner_left_arrow_dark_icon);
            this.bindingView.rightArrowIv.setBackgroundResource(R.drawable.detail_banner_right_arrow_white_icon);
        } else {
            this.bindingView.leftArrowIv.setBackgroundResource(R.drawable.detail_banner_left_arrow_dark_icon);
            this.bindingView.rightArrowIv.setBackgroundResource(R.drawable.detail_banner_right_arrow_dark_icon);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateSelectedIndicator(int position) {
        int i;
        if (this.bindingView.indicatorLl.getVisibility() != 0 || (i = this.indicatorCount) <= 1) {
            return;
        }
        View childAt = this.bindingView.indicatorLl.getChildAt(position % i);
        LinearLayout indicatorLl = this.bindingView.indicatorLl;
        Intrinsics.checkNotNullExpressionValue(indicatorLl, "indicatorLl");
        for (View view : ViewGroupKt.getChildren(indicatorLl)) {
            if (Intrinsics.areEqual(view, childAt)) {
                view.setBackgroundResource(this.checkedImage);
            } else {
                view.setBackgroundResource(this.normalImage);
            }
        }
    }

    public final ViewPager2 getViewPage2() {
        ViewPager2 viewPage2 = this.bindingView.viewPage2;
        Intrinsics.checkNotNullExpressionValue(viewPage2, "viewPage2");
        return viewPage2;
    }

    public final void initIndicatorView(int count) {
        this.indicatorCount = count;
        initLeftRightArrowView(count > 1);
        if (this.indicatorCount == 0) {
            return;
        }
        this.bindingView.indicatorLl.removeAllViews();
        int i = this.indicatorCount;
        int i2 = 0;
        while (i2 < i) {
            View imageView = new ImageView(getContext());
            imageView.setBackgroundResource(i2 == 0 ? this.checkedImage : this.normalImage);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(dip2px(3.0f), 0, dip2px(3.0f), 0);
            imageView.setLayoutParams(layoutParams);
            this.bindingView.indicatorLl.addView(imageView);
            i2++;
        }
        getViewPage2().post(new Runnable() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                MyPlanDetailBannerLayout.initIndicatorView$lambda$2(this.f$0);
            }
        });
    }

    public final void loadBackground(String bgUrl) {
        if (bgUrl == null || bgUrl.length() == 0) {
            this.bindingView.bannerBgView.setBackgroundResource(R.drawable.myplan_detail_default_banner_bg);
        } else {
            Glide.with(getContext()).load(bgUrl).into(new CustomTarget<Drawable>() { // from class: com.disney.wdpro.myplanrevamp.widget.MyPlanDetailBannerLayout.loadBackground.1
                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable placeholder) {
                    MyPlanDetailBannerLayout.this.bindingView.bannerBgView.setBackgroundResource(R.drawable.myplan_detail_default_banner_bg);
                }

                public void onResourceReady(Drawable resource, Transition<? super Drawable> transition) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    MyPlanDetailBannerLayout.this.bindingView.bannerBgView.setBackground(resource);
                }

                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }
            });
        }
    }
}
