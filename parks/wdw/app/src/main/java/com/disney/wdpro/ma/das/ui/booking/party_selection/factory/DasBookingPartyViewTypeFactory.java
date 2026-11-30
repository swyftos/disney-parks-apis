package com.disney.wdpro.ma.das.ui.booking.party_selection.factory;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.das.cms.dynamicdata.party_selection.booking.DasBookingPartyScreenContent;
import com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter;
import com.disney.wdpro.ma.das.domain.common.DasGuestQualifierContent;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.accessibility.DasBookingPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.DasFootertInfoAdapter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.delegate.DasPartyPrimaryGuestDelegateAdapter;
import com.disney.wdpro.ma.das.ui.booking.party_selection.config.DasBookingPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.booking.party_selection.model.DasPartySelectUiModel;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
import com.disney.wdpro.ma.das.ui.common.destination.DasDestination;
import com.disney.wdpro.ma.support.choose_party.accessibility.helper.MAAccessibilityPartyMessageHelper;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MASelectAllDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.DpPxHelperExtensionsKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JJ\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0%2\b\u0010'\u001a\u0004\u0018\u00010(J\u0010\u0010)\u001a\u00020*2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010+\u001a\u00020,2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010-\u001a\u00020.H\u0002J\"\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020#2\b\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J,\u00101\u001a\u0002022\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0%H\u0002J\u0018\u00103\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00105\u001a\u00020\u0017H\u0002J$\u00106\u001a\b\u0012\u0004\u0012\u0002070\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%H\u0002J\u0010\u00108\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J$\u00109\u001a\b\u0012\u0004\u0012\u0002070\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020#0%H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory;", _UrlKt.FRAGMENT_ENCODE_SET, "context", "Landroid/content/Context;", "stickyTitleFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "containerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;", "guestNameFormatter", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "dasDestination", "Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/config/DasBookingPartyScreenConfig;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/accessibility/DasBookingPartyAccessibilityMessageHelper;Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;Lcom/disney/wdpro/ma/das/ui/common/destination/DasDestination;)V", "padding12Dp", _UrlKt.FRAGMENT_ENCODE_SET, "padding16Dp", "hideLoggedInUserQualifier", _UrlKt.FRAGMENT_ENCODE_SET, "getViewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/party_selection/booking/DasBookingPartyScreenContent;", "attractionName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "primaryGuest", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "selectedGuests", _UrlKt.FRAGMENT_ENCODE_SET, "unSelectedGuests", "onChangePrimaryCTAConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getFooterInformationViewType", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/DasFootertInfoAdapter$Model;", "getAttractionNameViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "getHorizontalLineViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getPrimaryGuestViewType", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;", "getSelectAllViewType", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getSelectedGuestsTitleViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "selectedGuestsCount", "getSelectedGuestsViewTypes", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getUnSelectedGuestsTitle", "getUnSelectedGuestsViewTypes", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasBookingPartyViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasBookingPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,295:1\n1573#2:296\n1604#2,4:297\n1573#2:301\n1604#2,4:302\n*S KotlinDebug\n*F\n+ 1 DasBookingPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/booking/party_selection/factory/DasBookingPartyViewTypeFactory\n*L\n202#1:296\n202#1:297,4\n253#1:301\n253#1:302,4\n*E\n"})
public final class DasBookingPartyViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final DasBookingPartyAccessibilityMessageHelper accessibilityMessageHelper;

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @NotNull
    private final MADisplayMessageViewTypeFactory displayMessageFactory;

    @NotNull
    private final DasGuestDisplayedTextFormatter guestNameFormatter;
    private final boolean hideLoggedInUserQualifier;
    private final int padding12Dp;
    private final int padding16Dp;

    @NotNull
    private final DasBookingPartyScreenConfig screenConfig;

    @NotNull
    private final MAStickySectionTitleViewTypeFactory stickyTitleFactory;

    @NotNull
    private final DasUIComponentConfigProvider uiComponentConfigProvider;

    @Inject
    public DasBookingPartyViewTypeFactory(@NotNull Context context, @NotNull MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, @NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull MAContainerConfigFactory mAContainerConfigFactory, @NotNull DasBookingPartyScreenConfig dasBookingPartyScreenConfig, @NotNull DasBookingPartyAccessibilityMessageHelper dasBookingPartyAccessibilityMessageHelper, @NotNull DasGuestDisplayedTextFormatter dasGuestDisplayedTextFormatter, @NotNull DasUIComponentConfigProvider dasUIComponentConfigProvider, @NotNull DasDestination dasDestination) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mAStickySectionTitleViewTypeFactory, "stickyTitleFactory");
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(dasBookingPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(dasBookingPartyAccessibilityMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(dasGuestDisplayedTextFormatter, "guestNameFormatter");
        Intrinsics.checkNotNullParameter(dasUIComponentConfigProvider, "uiComponentConfigProvider");
        Intrinsics.checkNotNullParameter(dasDestination, "dasDestination");
        this.stickyTitleFactory = mAStickySectionTitleViewTypeFactory;
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
        this.containerConfigFactory = mAContainerConfigFactory;
        this.screenConfig = dasBookingPartyScreenConfig;
        this.accessibilityMessageHelper = dasBookingPartyAccessibilityMessageHelper;
        this.guestNameFormatter = dasGuestDisplayedTextFormatter;
        this.uiComponentConfigProvider = dasUIComponentConfigProvider;
        this.padding12Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_padding_12);
        this.padding16Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_padding_16);
        this.hideLoggedInUserQualifier = dasDestination == DasDestination.DLR || dasDestination == DasDestination.HKDL;
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getAttractionNameViewType(TextWithAccessibility attractionName) {
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(this.displayMessageFactory, attractionName, 18.0f, R.style.DasPartyAttraction, (ViewMargins) null, 0, 24, (Object) null);
    }

    private final DasFootertInfoAdapter.Model getFooterInformationViewType(DasBookingPartyScreenContent screenContent) {
        return new DasFootertInfoAdapter.Model(new MATextStyleConfig(screenContent.getGuestServicesInfo(), Integer.valueOf(R.style.DasPartyGuestServicesInfo), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MAImageConfig(screenContent.getGuestServicesIcon(), R.dimen.ma_das_party_selection_information_icon_size, 0, 4, (DefaultConstructorMarker) null));
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorizontalLineViewType() {
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.no_margin;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.das_horizontal_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null);
    }

    private final DasPartyPrimaryGuestDelegateAdapter.Model getPrimaryGuestViewType(DasPartySelectUiModel primaryGuest, MACtaConfig onChangePrimaryCTAConfig, DasBookingPartyScreenContent screenContent) {
        return new DasPartyPrimaryGuestDelegateAdapter.Model(primaryGuest.getId(), MAImageConfigKt.getMAImageConfig(primaryGuest.getAvatar(), this.screenConfig.getUsesAdmissionTypeIcons()), new MATextStyleConfig(screenContent.getPrimaryGuestTitle(), Integer.valueOf(R.style.DasPartyTitle), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(this.guestNameFormatter.formatDisplayedText(new DasGuestQualifierContent(screenContent.getRequiredGuestQualifier(), screenContent.getCurrentUserSuffix()), primaryGuest.getDisplayedName(), Boolean.valueOf(primaryGuest.isAccountHolder()), Boolean.valueOf(primaryGuest.isDasPrimary()), this.hideLoggedInUserQualifier), (String) null, 2, (DefaultConstructorMarker) null), R.style.DasPartyGuestName, primaryGuest.getAdmissionType()), this.uiComponentConfigProvider.getMessageTextConfig(primaryGuest.getAdmissionType(), screenContent.getDlrAdmissionTypes()), onChangePrimaryCTAConfig, null, this.accessibilityMessageHelper.createPrimaryGuestMessage(screenContent.getDisabledSelectGuestAccessibility(), screenContent.getPrimaryGuestTitle(), primaryGuest.getDisplayedName()), 64, null);
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAllViewType(DasBookingPartyScreenContent screenContent, Set<DasPartySelectUiModel> selectedGuests, Set<DasPartySelectUiModel> unSelectedGuests) {
        boolean z = unSelectedGuests.isEmpty() && !selectedGuests.isEmpty();
        return new MASelectAllDelegateAdapter.MASelectAllViewType(z, new TextWithAccessibility(screenContent.getSelectAllCta().getText(), this.accessibilityMessageHelper.createSelectAllMessage(screenContent.getSelectAllCta().getText(), screenContent.getSelectAllCta().getAccessibilityText(), z)), Integer.valueOf(R.color.das_select_all_text_color), (Integer) null, 8, (DefaultConstructorMarker) null);
    }

    private final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getSelectedGuestsTitleViewType(DasBookingPartyScreenContent screenContent, int selectedGuestsCount) {
        return MAStickySectionTitleViewTypeFactory.getStickySectionTitle$default(this.stickyTitleFactory, new TextWithAccessibility(StringsKt.replace$default(screenContent.getSelectedPartySectionTitle().getText(), "{party}", String.valueOf(selectedGuestsCount), false, 4, (Object) null), this.accessibilityMessageHelper.createMessageFromTemplateWithCount(screenContent.getSelectedPartySectionTitle().getAccessibilityText(), selectedGuestsCount)), 0.0f, 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 1022, (Object) null);
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getSelectedGuestsViewTypes(DasBookingPartyScreenContent screenContent, Set<DasPartySelectUiModel> selectedGuests) {
        Set<DasPartySelectUiModel> set = selectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) next;
            String displayedText = this.guestNameFormatter.formatDisplayedText(new DasGuestQualifierContent(screenContent.getRequiredGuestQualifier(), screenContent.getCurrentUserSuffix()), dasPartySelectUiModel.getDisplayedName(), Boolean.valueOf(dasPartySelectUiModel.isAccountHolder()), Boolean.valueOf(dasPartySelectUiModel.isDasPrimary()), this.hideLoggedInUserQualifier);
            String id = dasPartySelectUiModel.getId();
            MAPartyMemberDelegateAdapter.MAToggledState.Enabled enabled = new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(dasPartySelectUiModel.isSelected());
            MAImageConfig mAImageConfig = MAImageConfigKt.getMAImageConfig(dasPartySelectUiModel.getAvatar(), this.screenConfig.getUsesAdmissionTypeIcons());
            Iterator it2 = it;
            MATextStyleConfig displayedTextConfig = this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(displayedText, this.accessibilityMessageHelper.createMessageFromTemplate(screenContent.getSelectGuestAccessibility(), MAAccessibilityPartyMessageHelper.MACheckBoxState.CHECKED, dasPartySelectUiModel.getDisplayedName(), i2, selectedGuests.size())), R.style.DasPartyGuestName, dasPartySelectUiModel.getAdmissionType());
            MATextStyleConfig messageTextConfig = this.uiComponentConfigProvider.getMessageTextConfig(dasPartySelectUiModel.getAdmissionType(), screenContent.getDlrAdmissionTypes());
            int i3 = this.padding16Dp;
            int i4 = this.padding12Dp;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(id, enabled, mAImageConfig, displayedTextConfig, messageTextConfig, false, new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i4, i3)), 32, (DefaultConstructorMarker) null));
            i = i2;
            it = it2;
        }
        return arrayList;
    }

    private final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getUnSelectedGuestsTitle(DasBookingPartyScreenContent screenContent) {
        return MAStickySectionTitleViewTypeFactory.getStickySectionTitle$default(this.stickyTitleFactory, screenContent.getUnSelectedPartySectionTitle(), 0.0f, 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 1022, (Object) null);
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getUnSelectedGuestsViewTypes(DasBookingPartyScreenContent screenContent, Set<DasPartySelectUiModel> unSelectedGuests) {
        Set<DasPartySelectUiModel> set = unSelectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) next;
            String displayedText = this.guestNameFormatter.formatDisplayedText(new DasGuestQualifierContent(screenContent.getRequiredGuestQualifier(), screenContent.getCurrentUserSuffix()), dasPartySelectUiModel.getDisplayedName(), Boolean.valueOf(dasPartySelectUiModel.isAccountHolder()), Boolean.valueOf(dasPartySelectUiModel.isDasPrimary()), this.hideLoggedInUserQualifier);
            String id = dasPartySelectUiModel.getId();
            MAPartyMemberDelegateAdapter.MAToggledState.Enabled enabled = new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(dasPartySelectUiModel.isSelected());
            MAImageConfig mAImageConfig = MAImageConfigKt.getMAImageConfig(dasPartySelectUiModel.getAvatar(), this.screenConfig.getUsesAdmissionTypeIcons());
            Iterator it2 = it;
            MATextStyleConfig displayedTextConfig = this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(displayedText, this.accessibilityMessageHelper.createMessageFromTemplate(screenContent.getSelectGuestAccessibility(), MAAccessibilityPartyMessageHelper.MACheckBoxState.NOT_CHECKED, dasPartySelectUiModel.getDisplayedName(), i2, unSelectedGuests.size())), R.style.DasPartyGuestName, dasPartySelectUiModel.getAdmissionType());
            MATextStyleConfig messageTextConfig = this.uiComponentConfigProvider.getMessageTextConfig(dasPartySelectUiModel.getAdmissionType(), screenContent.getDlrAdmissionTypes());
            int i3 = this.padding16Dp;
            int i4 = this.padding12Dp;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(id, enabled, mAImageConfig, displayedTextConfig, messageTextConfig, false, new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i4, i3)), 32, (DefaultConstructorMarker) null));
            i = i2;
            it = it2;
        }
        return arrayList;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull DasBookingPartyScreenContent screenContent, @NotNull TextWithAccessibility attractionName, @NotNull DasPartySelectUiModel primaryGuest, @NotNull Set<DasPartySelectUiModel> selectedGuests, @NotNull Set<DasPartySelectUiModel> unSelectedGuests, @Nullable MACtaConfig onChangePrimaryCTAConfig) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(unSelectedGuests, "unSelectedGuests");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getAttractionNameViewType(attractionName));
        arrayList.add(getHorizontalLineViewType());
        arrayList.add(getPrimaryGuestViewType(primaryGuest, onChangePrimaryCTAConfig, screenContent));
        arrayList.add(getHorizontalLineViewType());
        if (!SetsKt.plus(unSelectedGuests, selectedGuests).isEmpty()) {
            arrayList.add(getSelectAllViewType(screenContent, selectedGuests, unSelectedGuests));
            arrayList.add(getHorizontalLineViewType());
        }
        List<MAPartyMemberDelegateAdapter.Model> selectedGuestsViewTypes = getSelectedGuestsViewTypes(screenContent, selectedGuests);
        if (!selectedGuestsViewTypes.isEmpty()) {
            arrayList.add(getSelectedGuestsTitleViewType(screenContent, selectedGuests.size()));
            arrayList.addAll(selectedGuestsViewTypes);
            arrayList.add(getHorizontalLineViewType());
        }
        List<MAPartyMemberDelegateAdapter.Model> unSelectedGuestsViewTypes = getUnSelectedGuestsViewTypes(screenContent, unSelectedGuests);
        if (!unSelectedGuestsViewTypes.isEmpty()) {
            arrayList.add(getUnSelectedGuestsTitle(screenContent));
            arrayList.addAll(unSelectedGuestsViewTypes);
        }
        arrayList.add(getHorizontalLineViewType());
        arrayList.add(getFooterInformationViewType(screenContent));
        return arrayList;
    }
}
