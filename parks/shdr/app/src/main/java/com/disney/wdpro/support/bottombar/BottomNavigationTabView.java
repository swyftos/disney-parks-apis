package com.disney.wdpro.support.bottombar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.Glide;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.disney.wdpro.support.R;
import com.disney.wdpro.support.databinding.ViewBottomNavigationTabBinding;
import com.sensorsdata.sf.ui.view.UIProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000  2\u00020\u0001:\u0002 !B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0007J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016H\u0002J\u0010\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\""}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationTabView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/disney/wdpro/support/databinding/ViewBottomNavigationTabBinding;", "normalColorInt", "getNormalColorInt", "()I", "selectColorInt", "getSelectColorInt", "setTabInfo", "", "request", "Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "text", "", "select", "", "changeViewStatus", "resetItemImageSize", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "isJsonUrl", "url", "changeTextViewStatus", "changeImageViewStatus", "Companion", "ImageModelData", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomNavigationTabView extends LinearLayout {
    private static final int MIDDLE_POSITION = 2;
    private final ViewBottomNavigationTabBinding binding;
    private final int normalColorInt;
    private final int selectColorInt;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/support/bottombar/BottomNavigationTabView$ImageModelData;", "", "request", "Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "isLottieAnimationView", "", "<init>", "(Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;Z)V", "getRequest", "()Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;", "setRequest", "(Lcom/disney/wdpro/support/bottombar/LoadDrawableRequest;)V", "()Z", "setLottieAnimationView", "(Z)V", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ImageModelData {
        private boolean isLottieAnimationView;
        private LoadDrawableRequest request;

        public ImageModelData(LoadDrawableRequest request, boolean z) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.request = request;
            this.isLottieAnimationView = z;
        }

        public static /* synthetic */ ImageModelData copy$default(ImageModelData imageModelData, LoadDrawableRequest loadDrawableRequest, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                loadDrawableRequest = imageModelData.request;
            }
            if ((i & 2) != 0) {
                z = imageModelData.isLottieAnimationView;
            }
            return imageModelData.copy(loadDrawableRequest, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadDrawableRequest getRequest() {
            return this.request;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsLottieAnimationView() {
            return this.isLottieAnimationView;
        }

        public final ImageModelData copy(LoadDrawableRequest request, boolean isLottieAnimationView) {
            Intrinsics.checkNotNullParameter(request, "request");
            return new ImageModelData(request, isLottieAnimationView);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImageModelData)) {
                return false;
            }
            ImageModelData imageModelData = (ImageModelData) other;
            return Intrinsics.areEqual(this.request, imageModelData.request) && this.isLottieAnimationView == imageModelData.isLottieAnimationView;
        }

        public final LoadDrawableRequest getRequest() {
            return this.request;
        }

        public int hashCode() {
            return (this.request.hashCode() * 31) + Boolean.hashCode(this.isLottieAnimationView);
        }

        public final boolean isLottieAnimationView() {
            return this.isLottieAnimationView;
        }

        public final void setLottieAnimationView(boolean z) {
            this.isLottieAnimationView = z;
        }

        public final void setRequest(LoadDrawableRequest loadDrawableRequest) {
            Intrinsics.checkNotNullParameter(loadDrawableRequest, "<set-?>");
            this.request = loadDrawableRequest;
        }

        public String toString() {
            return "ImageModelData(request=" + this.request + ", isLottieAnimationView=" + this.isLottieAnimationView + ")";
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavigationTabView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.normalColorInt = ContextCompat.getColor(context, R.color.bottom_bar_normal_color);
        this.selectColorInt = ContextCompat.getColor(context, R.color.bottom_bar_selected_color);
        setOrientation(1);
        View.inflate(context, R.layout.view_bottom_navigation_tab, this);
        this.binding = ViewBottomNavigationTabBinding.bind(this);
    }

    public /* synthetic */ BottomNavigationTabView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void changeImageViewStatus(boolean select) {
        LottieAnimationView tabImageView = this.binding.tabImageView;
        Intrinsics.checkNotNullExpressionValue(tabImageView, "tabImageView");
        Object tag = tabImageView.getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.disney.wdpro.support.bottombar.BottomNavigationTabView.ImageModelData");
        ImageModelData imageModelData = (ImageModelData) tag;
        if (!imageModelData.isLottieAnimationView()) {
            Intrinsics.checkNotNull(select ? Glide.with(getContext()).load(imageModelData.getRequest().getSelectedUri()).into(tabImageView) : Glide.with(getContext()).load(imageModelData.getRequest().getUri()).into(tabImageView));
        } else if (select) {
            tabImageView.playAnimation();
        } else {
            tabImageView.cancelAnimation();
            tabImageView.setProgress(0.0f);
        }
    }

    private final void changeTextViewStatus(boolean select) {
        this.binding.tabTextView.setTextColor(select ? this.selectColorInt : this.normalColorInt);
    }

    private final boolean isJsonUrl(String url) {
        return (url == null || StringsKt.isBlank(url) || !StringsKt.endsWith(url, ".json", true)) ? false : true;
    }

    public final void changeViewStatus(boolean select) {
        setSelected(select);
        changeTextViewStatus(select);
        changeImageViewStatus(select);
    }

    public final int getNormalColorInt() {
        return this.normalColorInt;
    }

    public final int getSelectColorInt() {
        return this.selectColorInt;
    }

    public final void resetItemImageSize(int position) {
        int dimension = (int) getContext().getResources().getDimension(R.dimen.margin_32);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.margin_middle);
        if (position == 2) {
            dimension = (int) getContext().getResources().getDimension(R.dimen.margin_45);
            layoutParams.topMargin = (int) getContext().getResources().getDimension(R.dimen.margin_8);
            layoutParams.leftMargin = 1;
            dimension2 = 0;
        }
        this.binding.tabTextView.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dimension, dimension);
        layoutParams2.leftMargin = 1;
        this.binding.tabImageView.setLayoutParams(layoutParams2);
        this.binding.tabImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        setPadding(0, dimension2, 0, (int) getContext().getResources().getDimension(R.dimen.margin_middle));
    }

    public final void setTabInfo(LoadDrawableRequest request, String text, boolean select) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(text, "text");
        setSelected(select);
        LottieAnimationView lottieAnimationView = this.binding.tabImageView;
        String uri = request.getUri();
        if (isJsonUrl(uri)) {
            this.binding.tabImageView.setTag(new ImageModelData(request, true));
            lottieAnimationView.setAnimationFromUrl(uri);
        } else {
            this.binding.tabImageView.setTag(new ImageModelData(request, false));
        }
        changeImageViewStatus(select);
        this.binding.tabTextView.setText(text);
        changeTextViewStatus(select);
    }
}
