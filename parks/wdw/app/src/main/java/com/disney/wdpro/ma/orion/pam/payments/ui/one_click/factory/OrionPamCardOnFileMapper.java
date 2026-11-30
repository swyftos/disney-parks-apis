package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory;

import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.CardOnFile;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.TextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.payments.models.enums.IssuerNameEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;", "", "<init>", "()V", "map", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/CardOnFile;", "cardOnFileSection", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;", "maskedCardNumber", "", "issuer", "Lcom/disney/wdpro/payments/models/enums/IssuerNameEnum;", "cardProductName", "Companion", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamCardOnFileMapper {
    public static final int $stable = 0;

    @NotNull
    private static final MAAssetType.MAImageAsset placeholderCardIcon = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue106", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);

    @NotNull
    public final CardOnFile map(@NotNull OrionPamOneClickPaymentScreenContent.CardOnFileSection cardOnFileSection, @NotNull String maskedCardNumber, @Nullable IssuerNameEnum issuer, @NotNull String cardProductName) {
        MAAssetType.MAImageAsset icon;
        MAAssetType.MAImageAsset mAImageAsset;
        Intrinsics.checkNotNullParameter(cardOnFileSection, "cardOnFileSection");
        Intrinsics.checkNotNullParameter(maskedCardNumber, "maskedCardNumber");
        Intrinsics.checkNotNullParameter(cardProductName, "cardProductName");
        String strReplace$default = StringsKt.replace$default(maskedCardNumber, Marker.ANY_MARKER, "", false, 4, (Object) null);
        String str = "****" + strReplace$default;
        if (issuer == null) {
            mAImageAsset = placeholderCardIcon;
        } else {
            String strName = (Intrinsics.areEqual(cardProductName, "DISNEY_VISA") && issuer == IssuerNameEnum.VIS) ? "DVIS" : issuer.name();
            OrionPamOneClickPaymentScreenContent.CardOnFileSection.CardType cardType = cardOnFileSection.getCardTypes().get(strName);
            if (cardType == null || (icon = cardType.getIcon()) == null) {
                icon = placeholderCardIcon;
            }
            strReplace$default = cardOnFileSection.getCardOnFileAccessibility(strReplace$default, strName, maskedCardNumber);
            mAImageAsset = icon;
        }
        return new CardOnFile(cardOnFileSection.getHeading(), new TextWithIcon(mAImageAsset, new TextWithAccessibility(str, strReplace$default)), issuer != null ? issuer.name() : null);
    }
}
