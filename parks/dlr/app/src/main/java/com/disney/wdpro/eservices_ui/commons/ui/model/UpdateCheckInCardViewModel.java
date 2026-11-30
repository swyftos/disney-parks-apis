package com.disney.wdpro.eservices_ui.commons.ui.model;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardInfo;
import com.disney.wdpro.eservices_ui.commons.domain.ResortCardManager;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DeepLinkUriParserUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0016J\u0014\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/ui/model/UpdateCheckInCardViewModel;", "Lcom/disney/wdpro/eservices_ui/commons/ui/model/ResortCardViewModel;", "context", "Landroid/content/Context;", "commonAnalyticsUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortCardInfo", "Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/CommonAnalyticsUtils;Lcom/disney/wdpro/service/model/resort/ResortItem;Lcom/disney/wdpro/eservices_ui/commons/domain/ResortCardInfo;)V", "isMainCtaAvailable", "", "getMainCtaText", "", "getMainCtaAccessibilityText", "getMainCtaDeeplink", "needsExplanatoryTextCheckmark", "getMainCtaAnalyticsAction", "getMainCtaAnalyticsContext", "", "getExplanatoryText", "getExplanatoryAccessibilityText", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateCheckInCardViewModel implements ResortCardViewModel {

    @NotNull
    private final CommonAnalyticsUtils commonAnalyticsUtils;

    @NotNull
    private final Context context;

    @Nullable
    private final ResortCardInfo resortCardInfo;

    @NotNull
    private final ResortItem resortItem;

    public UpdateCheckInCardViewModel(@NotNull Context context, @NotNull CommonAnalyticsUtils commonAnalyticsUtils, @NotNull ResortItem resortItem, @Nullable ResortCardInfo resortCardInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commonAnalyticsUtils, "commonAnalyticsUtils");
        Intrinsics.checkNotNullParameter(resortItem, "resortItem");
        this.context = context;
        this.commonAnalyticsUtils = commonAnalyticsUtils;
        this.resortItem = resortItem;
        this.resortCardInfo = resortCardInfo;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getExplanatoryAccessibilityText() {
        return getExplanatoryText();
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getExplanatoryText() {
        String explanatoryText;
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        return (resortCardInfo == null || (explanatoryText = resortCardInfo.getExplanatoryText()) == null) ? GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.dtr_checkin_modify_check_in_headline)) : explanatoryText;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getMainCtaAccessibilityText() {
        String mainCtaText;
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        return (resortCardInfo == null || (mainCtaText = resortCardInfo.getMainCtaText()) == null) ? GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.update_check_in_accessibility)) : mainCtaText;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getMainCtaAnalyticsAction() {
        String mainCtaAnalyticsAction;
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        return (resortCardInfo == null || (mainCtaAnalyticsAction = resortCardInfo.getMainCtaAnalyticsAction()) == null) ? CommonAnalyticsUtils.UPDATE_CHECK_IN_ACTION : mainCtaAnalyticsAction;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public Map<String, String> getMainCtaAnalyticsContext() {
        return this.commonAnalyticsUtils.createOlciCTAAnalyticsContext(this.resortItem, ResortCardManager.PAGE_MY_PLANS, getMainCtaAnalyticsAction());
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getMainCtaDeeplink() {
        String mainCtaDeepLink;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.getDefault();
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        if (resortCardInfo == null || (mainCtaDeepLink = resortCardInfo.getMainCtaDeepLink()) == null) {
            mainCtaDeepLink = DeepLinkUriParserUtils.UPDATE_CHECK_IN_DEEP_LINK_PATH;
        }
        String str = String.format(locale, DeepLinkUriParserUtils.RESORT_CARD_DEEP_LINK_FORMAT, Arrays.copyOf(new Object[]{mainCtaDeepLink, this.resortItem.getReservationNumber()}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    @NotNull
    public String getMainCtaText() {
        String mainCtaText;
        ResortCardInfo resortCardInfo = this.resortCardInfo;
        return (resortCardInfo == null || (mainCtaText = resortCardInfo.getMainCtaText()) == null) ? GlueTextUtilKt.asEServicesGlueText(this.context.getString(R.string.update_check_in)) : mainCtaText;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    public boolean isMainCtaAvailable() {
        return true;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.ui.model.ResortCardViewModel
    public boolean needsExplanatoryTextCheckmark() {
        return true;
    }
}
