package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.MagicBand;
import com.go.disney.disneycruise.athome.model.reservation.NotPurchasedCard;
import com.go.disney.disneycruise.athome.model.reservation.NotPurchasedCardKt;
import com.go.disney.disneycruise.athome.model.reservation.PurchasedCard;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.common.model.sdui.Media;
import com.go.disney.disneycruise.common.model.sdui.templates.Template203;
import com.go.disney.disneycruise.common.model.sdui.templates.Template453;
import com.go.disney.disneycruise.common.model.sdui.templates.Template454;
import com.go.disney.disneycruise.common.utils.TemplateUtilsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/MagicBandHelper;", "", "<init>", "()V", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MagicBandHelper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    public static final Template453 getTemplate453(MagicBand magicBand, Context context) {
        return INSTANCE.getTemplate453(magicBand, context);
    }

    @JvmStatic
    public static final Template454 getTemplate454(MagicBand magicBand, Context context) {
        return INSTANCE.getTemplate454(magicBand, context);
    }

    /* JADX INFO: compiled from: MagicBandHelper.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/MagicBandHelper$Companion;", "", "<init>", "()V", "getTemplate453", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template453;", "magicBand", "Lcom/go/disney/disneycruise/athome/model/reservation/MagicBand;", "context", "Landroid/content/Context;", "getTemplate454", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template454;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final Template453 getTemplate453(MagicBand magicBand, Context context) {
            NotPurchasedCard notPurchasedCard;
            Integer daysLeftForGuestToPurchase;
            String str;
            String str2;
            AssemblyButtonModel assemblyButtonModel;
            AssemblyButtonModel assemblyButtonModel2;
            Intrinsics.checkNotNullParameter(context, "context");
            Template203 template203 = null;
            if (magicBand == null || (notPurchasedCard = magicBand.getNotPurchasedCard()) == null) {
                return null;
            }
            String state = notPurchasedCard.getState();
            if (Intrinsics.areEqual(state, NotPurchasedCardKt.PRE_PURCHASE_WINDOW)) {
                daysLeftForGuestToPurchase = notPurchasedCard.getDaysUntilGuestCanPurchase();
                str2 = "blueLabel";
                str = null;
            } else if (Intrinsics.areEqual(state, NotPurchasedCardKt.IN_PURCHASE_WINDOW)) {
                daysLeftForGuestToPurchase = notPurchasedCard.getDaysLeftForGuestToPurchase();
                str2 = "greenLabel";
                str = "Only";
            } else {
                daysLeftForGuestToPurchase = null;
                str = null;
                str2 = null;
            }
            String quantityString = daysLeftForGuestToPurchase != null ? context.getResources().getQuantityString(R.plurals.days_number, daysLeftForGuestToPurchase.intValue(), daysLeftForGuestToPurchase) : null;
            MediaModel headerImage = notPurchasedCard.getHeaderImage();
            String bannerLabel = notPurchasedCard.getBannerLabel();
            String accessibilityBannerLabel = notPurchasedCard.getAccessibilityBannerLabel();
            Media media = new Media(headerImage != null ? headerImage.getAlt() : null, null, headerImage != null ? headerImage.getUrl() : null, headerImage != null ? headerImage.getType() : null, headerImage != null ? headerImage.getTitle() : null, 2, null);
            String title = notPurchasedCard.getTitle();
            String accessibilityTitle = notPurchasedCard.getAccessibilityTitle();
            String subtitle = notPurchasedCard.getSubtitle();
            Map<String, AssemblyButtonModel> buttons = notPurchasedCard.getButtons();
            Template203 template204 = (buttons == null || (assemblyButtonModel2 = buttons.get("primaryButton")) == null) ? null : TemplateUtilsKt.getTemplate203(assemblyButtonModel2, RoundedButtonTheme.SQUARED_PRIMARY.getServiceValue());
            Map<String, AssemblyButtonModel> buttons2 = notPurchasedCard.getButtons();
            if (buttons2 != null && (assemblyButtonModel = buttons2.get("secondaryButton")) != null) {
                template203 = TemplateUtilsKt.getTemplate203(assemblyButtonModel, RoundedButtonTheme.SQUARE_SECONDARY.getServiceValue());
            }
            return new Template453(null, str, accessibilityBannerLabel, quantityString, accessibilityTitle, null, subtitle, media, template204, template203, str, bannerLabel, quantityString, title, str2, state, 33, null);
        }

        @JvmStatic
        public final Template454 getTemplate454(MagicBand magicBand, Context context) {
            PurchasedCard purchasedCard;
            AssemblyButtonModel assemblyButtonModel;
            AssemblyButtonModel assemblyButtonModel2;
            Intrinsics.checkNotNullParameter(context, "context");
            Template203 template203 = null;
            if (magicBand == null || (purchasedCard = magicBand.getPurchasedCard()) == null) {
                return null;
            }
            String linkText = purchasedCard.getLinkText();
            String linkTextAccessibility = purchasedCard.getLinkTextAccessibility();
            String title = purchasedCard.getTitle();
            String accessibilityTitle = purchasedCard.getAccessibilityTitle();
            MediaModel headerImage = purchasedCard.getHeaderImage();
            MediaModel sideImage = purchasedCard.getSideImage();
            Media media = new Media(headerImage != null ? headerImage.getAlt() : null, null, headerImage != null ? headerImage.getUrl() : null, headerImage != null ? headerImage.getType() : null, headerImage != null ? headerImage.getTitle() : null, 2, null);
            Media media2 = new Media(sideImage != null ? sideImage.getAlt() : null, null, sideImage != null ? sideImage.getUrl() : null, sideImage != null ? sideImage.getType() : null, sideImage != null ? sideImage.getTitle() : null, 2, null);
            Map<String, AssemblyButtonModel> buttons = purchasedCard.getButtons();
            Template203 template204 = (buttons == null || (assemblyButtonModel2 = buttons.get("primaryButton")) == null) ? null : TemplateUtilsKt.getTemplate203(assemblyButtonModel2, RoundedButtonTheme.SQUARE_PRIMARY.getServiceValue());
            Map<String, AssemblyButtonModel> buttons2 = purchasedCard.getButtons();
            if (buttons2 != null && (assemblyButtonModel = buttons2.get("secondaryButton")) != null) {
                template203 = TemplateUtilsKt.getTemplate203(assemblyButtonModel, RoundedButtonTheme.SQUARE_SECONDARY.getServiceValue());
            }
            return new Template454(media, title, linkText, media2, accessibilityTitle, linkTextAccessibility, null, template204, template203, 64, null);
        }
    }
}
