package com.disney.wdpro.glimmer.widget.share;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.databinding.ViewShareStarCardBinding;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShareStarCardView {
    private final ViewShareStarCardBinding binding;
    private final Context context;

    public static final class ShareStarModel {
        private final Integer brightStarCount;
        private final String desc;
        private final String profileName;
        private final String title;
        private final String url;

        public ShareStarModel(String str, String str2, String str3, String str4, Integer num) {
            this.profileName = str;
            this.title = str2;
            this.desc = str3;
            this.url = str4;
            this.brightStarCount = num;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareStarModel)) {
                return false;
            }
            ShareStarModel shareStarModel = (ShareStarModel) obj;
            return Intrinsics.areEqual(this.profileName, shareStarModel.profileName) && Intrinsics.areEqual(this.title, shareStarModel.title) && Intrinsics.areEqual(this.desc, shareStarModel.desc) && Intrinsics.areEqual(this.url, shareStarModel.url) && Intrinsics.areEqual(this.brightStarCount, shareStarModel.brightStarCount);
        }

        public final Integer getBrightStarCount() {
            return this.brightStarCount;
        }

        public final String getProfileName() {
            return this.profileName;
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
            String str4 = this.url;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            Integer num = this.brightStarCount;
            return iHashCode4 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "ShareStarModel(profileName=" + this.profileName + ", title=" + this.title + ", desc=" + this.desc + ", url=" + this.url + ", brightStarCount=" + this.brightStarCount + ")";
        }
    }

    public ShareStarCardView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        ViewShareStarCardBinding viewShareStarCardBindingInflate = ViewShareStarCardBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewShareStarCardBindingInflate, "inflate(...)");
        this.binding = viewShareStarCardBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCommonData(ShareStarModel shareStarModel) {
        setViewLayout();
        ViewShareStarCardBinding viewShareStarCardBinding = this.binding;
        viewShareStarCardBinding.cardProfileNameTextView.setText(shareStarModel.getProfileName());
        viewShareStarCardBinding.cardNumberTextView.setText(String.valueOf(shareStarModel.getBrightStarCount()));
        viewShareStarCardBinding.cardNumberKeyTextView.setText(this.context.getString(R$string.card_number_key));
    }

    private final void setViewLayout() {
        final ViewShareStarCardBinding viewShareStarCardBinding = this.binding;
        viewShareStarCardBinding.cardBgImageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.glimmer.widget.share.ShareStarCardView$setViewLayout$1$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int height = viewShareStarCardBinding.cardBgImageView.getHeight();
                ViewGroup.LayoutParams layoutParams = viewShareStarCardBinding.cardProfileNameTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    ViewShareStarCardBinding viewShareStarCardBinding2 = viewShareStarCardBinding;
                    marginLayoutParams.topMargin = MathKt.roundToInt(height * 0.206f);
                    viewShareStarCardBinding2.cardProfileNameTextView.setLayoutParams(marginLayoutParams);
                }
                ViewGroup.LayoutParams layoutParams2 = viewShareStarCardBinding.layoutCardNumber.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    ViewShareStarCardBinding viewShareStarCardBinding3 = viewShareStarCardBinding;
                    marginLayoutParams2.topMargin = MathKt.roundToInt(height * 0.16f);
                    viewShareStarCardBinding3.layoutCardNumber.setLayoutParams(marginLayoutParams2);
                }
                this.getBinding().cardBgImageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public final ViewShareStarCardBinding getBinding() {
        return this.binding;
    }

    public final ViewTarget showData(final ShareStarModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ViewTarget<ImageView, Drawable> viewTargetInto = Glide.with(this.context).load(model.getUrl()).listener(new RequestListener() { // from class: com.disney.wdpro.glimmer.widget.share.ShareStarCardView$showData$1$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z) {
                this.this$0.setCommonData(model);
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z) {
                this.this$0.setCommonData(model);
                return false;
            }
        }).into(this.binding.cardBgImageView);
        Intrinsics.checkNotNullExpressionValue(viewTargetInto, "with(...)");
        return viewTargetInto;
    }
}
