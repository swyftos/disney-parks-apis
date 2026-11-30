package com.disney.wdpro.recommender.ui.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.recommender.cms.database.dto.model.MediaFileData;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.databinding.GeniePlusUpsellBulletItemBinding;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardLocationBinding;
import com.disney.wdpro.recommender.databinding.ItineraryItemCardTimeBinding;
import com.disney.wdpro.recommender.ui.utils.PicassoUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.views.ProgressIndicator;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ6\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012Jr\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u001c\b\u0002\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\u0004\u0018\u0001`\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u001a\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u000bH\u0007¨\u0006$"}, d2 = {"Lcom/disney/wdpro/recommender/ui/viewholder/ViewHolderUtils;", "", "<init>", "()V", "addLocationAttribute", "", "container", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", ServicesConstants.VALUE, "", "addTimeAttribute", "label", "ignoreTextMatch", "", "addProgressBar", "progress", "", "addImageTitleDescriptionLinkBlob", "Lcom/disney/wdpro/recommender/databinding/GeniePlusUpsellBulletItemBinding;", "imageData", "", "Lcom/disney/wdpro/recommender/cms/database/dto/model/MediaFileData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ImageData;", "title", "description", "linkTitle", "picassoUtils", "Lcom/disney/wdpro/recommender/ui/utils/PicassoUtils;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setText", "textView", "Landroid/widget/TextView;", "text", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ViewHolderUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ViewHolderUtils INSTANCE = new ViewHolderUtils();

    private ViewHolderUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GeniePlusUpsellBulletItemBinding addImageTitleDescriptionLinkBlob$default(ViewHolderUtils viewHolderUtils, ViewGroup viewGroup, Context context, Map map, String str, String str2, String str3, PicassoUtils picassoUtils, RecommenderThemer recommenderThemer, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        if ((i & 64) != 0) {
            picassoUtils = null;
        }
        if ((i & 128) != 0) {
            recommenderThemer = null;
        }
        return viewHolderUtils.addImageTitleDescriptionLinkBlob(viewGroup, context, map, str, str2, str3, picassoUtils, recommenderThemer);
    }

    public static /* synthetic */ void addTimeAttribute$default(ViewHolderUtils viewHolderUtils, ViewGroup viewGroup, Context context, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        viewHolderUtils.addTimeAttribute(viewGroup, context, str, str2, z);
    }

    @Nullable
    public final GeniePlusUpsellBulletItemBinding addImageTitleDescriptionLinkBlob(@NotNull ViewGroup container, @NotNull Context context, @Nullable Map<String, MediaFileData> imageData, @Nullable String title, @Nullable String description, @Nullable String linkTitle, @Nullable PicassoUtils picassoUtils, @Nullable RecommenderThemer themer) {
        String imageUrl;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        if ((title == null || title.length() == 0) && (description == null || description.length() == 0)) {
            return null;
        }
        GeniePlusUpsellBulletItemBinding geniePlusUpsellBulletItemBindingInflate = GeniePlusUpsellBulletItemBinding.inflate(LayoutInflater.from(context), container, false);
        Intrinsics.checkNotNullExpressionValue(geniePlusUpsellBulletItemBindingInflate, "inflate(...)");
        LinearLayout root = geniePlusUpsellBulletItemBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ImageView imageView = geniePlusUpsellBulletItemBindingInflate.bulletItemImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "bulletItemImage");
        TextView textView = geniePlusUpsellBulletItemBindingInflate.bulletItemTitle;
        Intrinsics.checkNotNullExpressionValue(textView, "bulletItemTitle");
        TextView textView2 = geniePlusUpsellBulletItemBindingInflate.bulletItemDescription;
        Intrinsics.checkNotNullExpressionValue(textView2, "bulletItemDescription");
        TextView textView3 = geniePlusUpsellBulletItemBindingInflate.bulletItemsLink;
        Intrinsics.checkNotNullExpressionValue(textView3, "bulletItemsLink");
        if (picassoUtils != null && imageData != null && (imageUrl = RecommenderImageUtils.Companion.getImageUrl(imageData, context)) != null) {
            picassoUtils.loadImage(imageUrl, imageView, null);
        }
        if (title != null) {
            textView.setText(title);
            if (themer != null) {
                textView.setContentDescription(themer.getString(MerlinStringType.CommonAccessibilityHeading, MapsKt.mapOf(TuplesKt.to("text", title))));
            }
        }
        textView2.setText(description);
        if (linkTitle != null) {
            textView3.setText(linkTitle);
        }
        if (linkTitle == null || linkTitle.length() == 0) {
            textView3.setVisibility(8);
        }
        ArrayList<View> arrayList = new ArrayList<>();
        container.findViewsWithText(arrayList, title, 1);
        container.findViewsWithText(arrayList, description, 1);
        if (arrayList.isEmpty()) {
            container.addView(root);
        }
        return geniePlusUpsellBulletItemBindingInflate;
    }

    public final void addLocationAttribute(@NotNull ViewGroup container, @Nullable Context context, @Nullable String value) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (y.b(value)) {
            return;
        }
        ItineraryItemCardLocationBinding itineraryItemCardLocationBindingInflate = ItineraryItemCardLocationBinding.inflate(LayoutInflater.from(context), container, false);
        Intrinsics.checkNotNullExpressionValue(itineraryItemCardLocationBindingInflate, "inflate(...)");
        LinearLayout root = itineraryItemCardLocationBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView textView = itineraryItemCardLocationBindingInflate.tvItineraryLocationDetail;
        Intrinsics.checkNotNullExpressionValue(textView, "tvItineraryLocationDetail");
        textView.setText(value);
        ArrayList<View> arrayList = new ArrayList<>();
        container.findViewsWithText(arrayList, value, 1);
        if (arrayList.isEmpty()) {
            container.addView(root);
        }
    }

    public final void addProgressBar(@NotNull ViewGroup container, @NotNull Context context, int progress) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(context, "context");
        ProgressIndicator progressIndicator = new ProgressIndicator(context);
        container.addView(progressIndicator);
        progressIndicator.setProgress(progress);
    }

    public final void addTimeAttribute(@NotNull ViewGroup container, @Nullable Context context, @Nullable String label, @Nullable String value, boolean ignoreTextMatch) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (y.b(value)) {
            return;
        }
        ItineraryItemCardTimeBinding itineraryItemCardTimeBindingInflate = ItineraryItemCardTimeBinding.inflate(LayoutInflater.from(context), container, false);
        Intrinsics.checkNotNullExpressionValue(itineraryItemCardTimeBindingInflate, "inflate(...)");
        LinearLayout root = itineraryItemCardTimeBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        TextView textView = itineraryItemCardTimeBindingInflate.tvItineraryTimeHeader;
        Intrinsics.checkNotNullExpressionValue(textView, "tvItineraryTimeHeader");
        TextView textView2 = itineraryItemCardTimeBindingInflate.tvItineraryTimeDetail;
        Intrinsics.checkNotNullExpressionValue(textView2, "tvItineraryTimeDetail");
        textView.setText(label);
        textView2.setText(value);
        ArrayList<View> arrayList = new ArrayList<>();
        container.findViewsWithText(arrayList, value, 1);
        if (arrayList.isEmpty() || ignoreTextMatch) {
            container.addView(root);
        }
    }

    @Deprecated(message = "\n        We shouldn't be hiding a textView if there is no text for it. Instead, use CrashHelper to report the issue and replace the text with an\n        empty string.\n        ")
    public final void setText(@NotNull TextView textView, @Nullable String text) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (y.b(text)) {
            textView.setVisibility(8);
        } else {
            textView.setText(text);
            textView.setVisibility(0);
        }
    }
}
