package com.disney.wdpro.glimmer.widget.share;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.glimmer.databinding.ViewShareRewardCardBinding;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShareRewardCardView {
    private final ViewShareRewardCardBinding binding;
    private final Context context;

    public static final class ShareRewardModel {
        private final String cardImage;
        private final String cardName;
        private final String cardType;
        private final String desc;
        private final String profileName;
        private final String title;
        private final String url;

        public ShareRewardModel(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.profileName = str;
            this.title = str2;
            this.desc = str3;
            this.cardType = str4;
            this.cardName = str5;
            this.cardImage = str6;
            this.url = str7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareRewardModel)) {
                return false;
            }
            ShareRewardModel shareRewardModel = (ShareRewardModel) obj;
            return Intrinsics.areEqual(this.profileName, shareRewardModel.profileName) && Intrinsics.areEqual(this.title, shareRewardModel.title) && Intrinsics.areEqual(this.desc, shareRewardModel.desc) && Intrinsics.areEqual(this.cardType, shareRewardModel.cardType) && Intrinsics.areEqual(this.cardName, shareRewardModel.cardName) && Intrinsics.areEqual(this.cardImage, shareRewardModel.cardImage) && Intrinsics.areEqual(this.url, shareRewardModel.url);
        }

        public final String getCardImage() {
            return this.cardImage;
        }

        public final String getCardName() {
            return this.cardName;
        }

        public final String getProfileName() {
            return this.profileName;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.profileName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.desc;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.cardType;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.cardName;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.cardImage;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.url;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        public String toString() {
            return "ShareRewardModel(profileName=" + this.profileName + ", title=" + this.title + ", desc=" + this.desc + ", cardType=" + this.cardType + ", cardName=" + this.cardName + ", cardImage=" + this.cardImage + ", url=" + this.url + ")";
        }
    }

    public ShareRewardCardView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        ViewShareRewardCardBinding viewShareRewardCardBindingInflate = ViewShareRewardCardBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewShareRewardCardBindingInflate, "inflate(...)");
        this.binding = viewShareRewardCardBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCommonTextData(ShareRewardModel shareRewardModel, int i) {
        ViewShareRewardCardBinding viewShareRewardCardBinding = this.binding;
        viewShareRewardCardBinding.cardProfileNameTextView.setText(shareRewardModel.getProfileName());
        viewShareRewardCardBinding.cardTitleTextView.setText(shareRewardModel.getTitle());
        viewShareRewardCardBinding.cardRewardDescription.setText(shareRewardModel.getCardName());
        ViewGroup.LayoutParams layoutParams = viewShareRewardCardBinding.layoutRewardTitle.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = MathKt.roundToInt(i * 0.083f);
            viewShareRewardCardBinding.layoutRewardTitle.setLayoutParams(marginLayoutParams);
        }
    }

    public final ViewShareRewardCardBinding getBinding() {
        return this.binding;
    }

    public final Pair getScreenSize() {
        Object systemService = this.context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return new Pair(Integer.valueOf(point.x), Integer.valueOf(point.y));
    }

    public final void showData(final ShareRewardModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        final ViewShareRewardCardBinding viewShareRewardCardBinding = this.binding;
        final int iIntValue = ((Number) getScreenSize().getFirst()).intValue();
        final int iIntValue2 = ((Number) getScreenSize().getSecond()).intValue();
        Glide.with(this.context).load(model.getUrl()).listener(new RequestListener() { // from class: com.disney.wdpro.glimmer.widget.share.ShareRewardCardView$showData$1$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z) {
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z) {
                this.this$0.setCommonTextData(model, iIntValue2);
                ViewGroup.LayoutParams layoutParams = viewShareRewardCardBinding.rewardCardImageView.getLayoutParams();
                layoutParams.width = (int) (iIntValue * 0.478f);
                layoutParams.height = (int) (iIntValue2 * 0.303f);
                ViewGroup.LayoutParams layoutParams2 = viewShareRewardCardBinding.rewardCardImageView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams != null) {
                    int i = iIntValue2;
                    ViewShareRewardCardBinding viewShareRewardCardBinding2 = viewShareRewardCardBinding;
                    marginLayoutParams.topMargin = MathKt.roundToInt(i * 0.138f);
                    viewShareRewardCardBinding2.rewardCardImageView.setLayoutParams(marginLayoutParams);
                }
                Glide.with(this.this$0.context).load(model.getCardImage()).into(viewShareRewardCardBinding.rewardCardImageView);
                return false;
            }
        }).into(viewShareRewardCardBinding.cardBgImageView);
    }
}
