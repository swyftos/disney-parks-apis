package com.disney.wdpro.glimmer.widget.share;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.disney.wdpro.glimmer.R$string;
import com.disney.wdpro.glimmer.databinding.ViewShareIndexCardBinding;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class ShareIndexCardView {
    private final ViewShareIndexCardBinding binding;
    private final Context context;

    public static final class ShareIndexModel {
        private final String description1;
        private final String description2;
        private final String profileName;
        private final String starName;
        private final String url;

        public ShareIndexModel(String str, String str2, String str3, String str4, String str5) {
            this.profileName = str;
            this.starName = str2;
            this.description1 = str3;
            this.description2 = str4;
            this.url = str5;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareIndexModel)) {
                return false;
            }
            ShareIndexModel shareIndexModel = (ShareIndexModel) obj;
            return Intrinsics.areEqual(this.profileName, shareIndexModel.profileName) && Intrinsics.areEqual(this.starName, shareIndexModel.starName) && Intrinsics.areEqual(this.description1, shareIndexModel.description1) && Intrinsics.areEqual(this.description2, shareIndexModel.description2) && Intrinsics.areEqual(this.url, shareIndexModel.url);
        }

        public final String getDescription1() {
            return this.description1;
        }

        public final String getDescription2() {
            return this.description2;
        }

        public final String getProfileName() {
            return this.profileName;
        }

        public final String getStarName() {
            return this.starName;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            String str = this.profileName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.starName;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.description1;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.description2;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.url;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "ShareIndexModel(profileName=" + this.profileName + ", starName=" + this.starName + ", description1=" + this.description1 + ", description2=" + this.description2 + ", url=" + this.url + ")";
        }
    }

    public ShareIndexCardView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        ViewShareIndexCardBinding viewShareIndexCardBindingInflate = ViewShareIndexCardBinding.inflate(LayoutInflater.from(context));
        Intrinsics.checkNotNullExpressionValue(viewShareIndexCardBindingInflate, "inflate(...)");
        this.binding = viewShareIndexCardBindingInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCommonData(ShareIndexModel shareIndexModel) {
        setViewLayout();
        ViewShareIndexCardBinding viewShareIndexCardBinding = this.binding;
        viewShareIndexCardBinding.cardNameTextView.setText(shareIndexModel.getProfileName());
        viewShareIndexCardBinding.cardDescTextView.setText(shareIndexModel.getDescription1() + " " + shareIndexModel.getStarName());
        viewShareIndexCardBinding.cardDesc2TextView.setText(shareIndexModel.getDescription2());
        viewShareIndexCardBinding.cardTimeTextView.setText(new SimpleDateFormat(this.context.getString(R$string.glimmer_valid_date_format), Locale.getDefault(Locale.Category.FORMAT)).format(new Date()));
    }

    private final void setViewLayout() {
        final ViewShareIndexCardBinding viewShareIndexCardBinding = this.binding;
        viewShareIndexCardBinding.cardBgImageView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.glimmer.widget.share.ShareIndexCardView$setViewLayout$1$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int height = viewShareIndexCardBinding.cardBgImageView.getHeight();
                ViewGroup.LayoutParams layoutParams = viewShareIndexCardBinding.cardNameTextView.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    ViewShareIndexCardBinding viewShareIndexCardBinding2 = viewShareIndexCardBinding;
                    marginLayoutParams.topMargin = MathKt.roundToInt(height * 0.149f);
                    viewShareIndexCardBinding2.cardNameTextView.setLayoutParams(marginLayoutParams);
                }
                this.getBinding().cardBgImageView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    public final ViewShareIndexCardBinding getBinding() {
        return this.binding;
    }

    public final void showData(final ShareIndexModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        Glide.with(this.context).load(model.getUrl()).listener(new RequestListener() { // from class: com.disney.wdpro.glimmer.widget.share.ShareIndexCardView$showData$1$1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z) {
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable drawable, Object obj, Target target, DataSource dataSource, boolean z) {
                this.this$0.setCommonData(model);
                return false;
            }
        }).into(this.binding.cardBgImageView);
    }
}
