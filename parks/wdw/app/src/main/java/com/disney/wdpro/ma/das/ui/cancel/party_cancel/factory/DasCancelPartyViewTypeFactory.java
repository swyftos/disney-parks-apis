package com.disney.wdpro.ma.das.ui.cancel.party_cancel.factory;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.das.cms.dynamicdata.cancel_party.DasCancelPartyScreenContent;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.accessibility.DasCancelPartyAccessibilityMessageHelper;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.config.DasCancelPartyScreenConfig;
import com.disney.wdpro.ma.das.ui.cancel.party_cancel.model.DasCancelPartyUIModel;
import com.disney.wdpro.ma.das.ui.common.config.DasUIComponentConfigProvider;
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
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAImageWithMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickySectionTitleViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfigFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dJ\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020#H\u0002J,\u0010$\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0018\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u0013H\u0002J$\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00162\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J$\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00162\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0010\u0010-\u001a\u00020.2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory;", _UrlKt.FRAGMENT_ENCODE_SET, "context", "Landroid/content/Context;", "screenConfig", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;", "stickyTitleFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;", "displayMessageFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "containerConfigFactory", "Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;", "accessibilityMessageHelper", "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityMessageHelper;", "uiComponentConfigProvider", "Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/config/DasCancelPartyScreenConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickySectionTitleViewTypeFactory;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;Lcom/disney/wdpro/ma/view_commons/configs/MAContainerConfigFactory;Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/accessibility/DasCancelPartyAccessibilityMessageHelper;Lcom/disney/wdpro/ma/das/ui/common/config/DasUIComponentConfigProvider;)V", "padding12Dp", _UrlKt.FRAGMENT_ENCODE_SET, "padding16Dp", "getViewTypes", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenContent", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/cancel_party/DasCancelPartyScreenContent;", "attractionName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectedGuests", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/model/DasCancelPartyUIModel;", "unSelectedGuests", "getAttractionNameViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "getHorzLineViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAHorzLineDelegateAdapter$MAHorzLineViewType;", "getSelectAllViewType", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MASelectAllDelegateAdapter$MASelectAllViewType;", "getGuestsTitle", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickySectionTitleDelegateAdapter$MAStickySectionTitleViewType;", "textWithAccessibility", "partySize", "getSelectedViewTypes", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getUnSelectedViewTypes", "getDisclaimerViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAImageWithMessageDelegateAdapter$Model;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasCancelPartyViewTypeFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasCancelPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1761#2,3:223\n1761#2,3:226\n1573#2:229\n1604#2,4:230\n1573#2:234\n1604#2,4:235\n*S KotlinDebug\n*F\n+ 1 DasCancelPartyViewTypeFactory.kt\ncom/disney/wdpro/ma/das/ui/cancel/party_cancel/factory/DasCancelPartyViewTypeFactory\n*L\n62#1:223,3\n123#1:226,3\n125#1:229\n125#1:230,4\n171#1:234\n171#1:235,4\n*E\n"})
public final class DasCancelPartyViewTypeFactory {
    public static final int $stable = 8;

    @NotNull
    private final DasCancelPartyAccessibilityMessageHelper accessibilityMessageHelper;

    @NotNull
    private final MAContainerConfigFactory containerConfigFactory;

    @NotNull
    private final MADisplayMessageViewTypeFactory displayMessageFactory;
    private final int padding12Dp;
    private final int padding16Dp;

    @NotNull
    private final DasCancelPartyScreenConfig screenConfig;

    @NotNull
    private final MAStickySectionTitleViewTypeFactory stickyTitleFactory;

    @NotNull
    private final DasUIComponentConfigProvider uiComponentConfigProvider;

    @Inject
    public DasCancelPartyViewTypeFactory(@NotNull Context context, @NotNull DasCancelPartyScreenConfig dasCancelPartyScreenConfig, @NotNull MAStickySectionTitleViewTypeFactory mAStickySectionTitleViewTypeFactory, @NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory, @NotNull MAContainerConfigFactory mAContainerConfigFactory, @NotNull DasCancelPartyAccessibilityMessageHelper dasCancelPartyAccessibilityMessageHelper, @NotNull DasUIComponentConfigProvider dasUIComponentConfigProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dasCancelPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(mAStickySectionTitleViewTypeFactory, "stickyTitleFactory");
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        Intrinsics.checkNotNullParameter(mAContainerConfigFactory, "containerConfigFactory");
        Intrinsics.checkNotNullParameter(dasCancelPartyAccessibilityMessageHelper, "accessibilityMessageHelper");
        Intrinsics.checkNotNullParameter(dasUIComponentConfigProvider, "uiComponentConfigProvider");
        this.screenConfig = dasCancelPartyScreenConfig;
        this.stickyTitleFactory = mAStickySectionTitleViewTypeFactory;
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
        this.containerConfigFactory = mAContainerConfigFactory;
        this.accessibilityMessageHelper = dasCancelPartyAccessibilityMessageHelper;
        this.uiComponentConfigProvider = dasUIComponentConfigProvider;
        this.padding12Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_padding_12);
        this.padding16Dp = DpPxHelperExtensionsKt.getDimensionPixelSize(context, R.dimen.ma_padding_16);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getAttractionNameViewType(TextWithAccessibility attractionName) {
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(this.displayMessageFactory, attractionName, 18.0f, R.style.DasPartyAttraction, (ViewMargins) null, 0, 24, (Object) null);
    }

    private final MAImageWithMessageDelegateAdapter.Model getDisclaimerViewType(DasCancelPartyScreenContent screenContent) {
        return new MAImageWithMessageDelegateAdapter.Model(new MAImageConfig(screenContent.getSelectedPartyDisclaimerAsset(), R.dimen.ma_das_party_selection_information_icon_size, 0, 4, (DefaultConstructorMarker) null), new MATextStyleConfig(screenContent.getSelectedPartyDisclaimer(), Integer.valueOf(R.style.DasPartyGuestServicesInfo), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), MAContainerConfigFactory.create$default(this.containerConfigFactory, screenContent.getSelectedPartyDisclaimer(), (MAPadding) null, 0, false, (Drawable) null, 30, (Object) null));
    }

    private final MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType getGuestsTitle(TextWithAccessibility textWithAccessibility, int partySize) {
        return MAStickySectionTitleViewTypeFactory.getStickySectionTitle$default(this.stickyTitleFactory, new TextWithAccessibility(StringsKt.replace$default(textWithAccessibility.getText(), "{party}", String.valueOf(partySize), false, 4, (Object) null), this.accessibilityMessageHelper.createTitleMessage(textWithAccessibility.getAccessibilityText(), partySize)), 0.0f, 0, false, false, 0, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 1022, (Object) null);
    }

    private final MAHorzLineDelegateAdapter.MAHorzLineViewType getHorzLineViewType() {
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.no_margin;
        return new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.das_horizontal_line_color), (MADimensionSpec) null, 9, (DefaultConstructorMarker) null);
    }

    private final MASelectAllDelegateAdapter.MASelectAllViewType getSelectAllViewType(DasCancelPartyScreenContent screenContent, Set<DasCancelPartyUIModel> selectedGuests, Set<DasCancelPartyUIModel> unSelectedGuests) {
        boolean z = unSelectedGuests.isEmpty() && !selectedGuests.isEmpty();
        return new MASelectAllDelegateAdapter.MASelectAllViewType(z, new TextWithAccessibility(screenContent.getSelectAllMessage().getText(), this.accessibilityMessageHelper.createSelectAllMessage(screenContent.getSelectAllMessage().getText(), screenContent.getSelectAllMessage().getAccessibilityText(), z)), Integer.valueOf(R.color.das_select_all_text_color), (Integer) null, 8, (DefaultConstructorMarker) null);
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getSelectedViewTypes(DasCancelPartyScreenContent screenContent, Set<DasCancelPartyUIModel> selectedGuests) {
        boolean z;
        Set<DasCancelPartyUIModel> set = selectedGuests;
        boolean z2 = true;
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) it.next();
                if (dasCancelPartyUIModel.isDasPrimary() && dasCancelPartyUIModel.isSelected()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DasCancelPartyUIModel dasCancelPartyUIModel2 = (DasCancelPartyUIModel) next;
            MAPartyMemberDelegateAdapter.MAToggledState.Disabled enabled = (!z || dasCancelPartyUIModel2.isDasPrimary()) ? new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(dasCancelPartyUIModel2.isSelected()) : new MAPartyMemberDelegateAdapter.MAToggledState.Disabled(z2);
            String id = dasCancelPartyUIModel2.getId();
            MAImageConfig mAImageConfig = MAImageConfigKt.getMAImageConfig(dasCancelPartyUIModel2.getAvatar(), this.screenConfig.getUsesAdmissionTypeIcons());
            MATextStyleConfig displayedTextConfig = this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(dasCancelPartyUIModel2.getDisplayedName(), this.accessibilityMessageHelper.createGuestMessage(screenContent, dasCancelPartyUIModel2.getDisplayedName(), enabled, dasCancelPartyUIModel2.isDasPrimary(), i2, selectedGuests.size())), R.style.DasPartyGuestName, dasCancelPartyUIModel2.getAdmissionType());
            MATextStyleConfig messageTextConfig = this.uiComponentConfigProvider.getMessageTextConfig(dasCancelPartyUIModel2.getAdmissionType(), screenContent.getDlrAdmissionTypes());
            int i3 = this.padding16Dp;
            int i4 = this.padding12Dp;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(id, enabled, mAImageConfig, displayedTextConfig, messageTextConfig, false, new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i4, i3)), 32, (DefaultConstructorMarker) null));
            i = i2;
            it2 = it2;
            z2 = true;
        }
        return arrayList;
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getUnSelectedViewTypes(DasCancelPartyScreenContent screenContent, Set<DasCancelPartyUIModel> unSelectedGuests) {
        Set<DasCancelPartyUIModel> set = unSelectedGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        boolean z = false;
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) next;
            String id = dasCancelPartyUIModel.getId();
            MAPartyMemberDelegateAdapter.MAToggledState.Enabled enabled = new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(dasCancelPartyUIModel.isSelected());
            MAImageConfig mAImageConfig = MAImageConfigKt.getMAImageConfig(dasCancelPartyUIModel.getAvatar(), this.screenConfig.getUsesAdmissionTypeIcons());
            Iterator it2 = it;
            MATextStyleConfig displayedTextConfig = this.uiComponentConfigProvider.getDisplayedTextConfig(new TextWithAccessibility(dasCancelPartyUIModel.getDisplayedName(), this.accessibilityMessageHelper.createGuestMessage(screenContent, dasCancelPartyUIModel.getDisplayedName(), new MAPartyMemberDelegateAdapter.MAToggledState.Enabled(z), dasCancelPartyUIModel.isDasPrimary(), i2, unSelectedGuests.size())), R.style.DasPartyGuestName, dasCancelPartyUIModel.getAdmissionType());
            MATextStyleConfig messageTextConfig = this.uiComponentConfigProvider.getMessageTextConfig(dasCancelPartyUIModel.getAdmissionType(), screenContent.getDlrAdmissionTypes());
            int i3 = this.padding16Dp;
            int i4 = this.padding12Dp;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(id, enabled, mAImageConfig, displayedTextConfig, messageTextConfig, false, new MAContainerConfig(new MAContainerConfig.Padding(i3, i4, i4, i3)), 32, (DefaultConstructorMarker) null));
            i = i2;
            it = it2;
            z = false;
        }
        return arrayList;
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getViewTypes(@NotNull DasCancelPartyScreenContent screenContent, @NotNull TextWithAccessibility attractionName, @NotNull Set<DasCancelPartyUIModel> selectedGuests, @NotNull Set<DasCancelPartyUIModel> unSelectedGuests) {
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(attractionName, "attractionName");
        Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
        Intrinsics.checkNotNullParameter(unSelectedGuests, "unSelectedGuests");
        ArrayList arrayList = new ArrayList();
        arrayList.add(getAttractionNameViewType(attractionName));
        arrayList.add(getHorzLineViewType());
        arrayList.add(getSelectAllViewType(screenContent, selectedGuests, unSelectedGuests));
        arrayList.add(getHorzLineViewType());
        List<MAPartyMemberDelegateAdapter.Model> selectedViewTypes = getSelectedViewTypes(screenContent, selectedGuests);
        if (!selectedViewTypes.isEmpty()) {
            arrayList.add(getGuestsTitle(screenContent.getSelectedPartyTitle(), selectedGuests.size()));
            Set<DasCancelPartyUIModel> set = selectedGuests;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (DasCancelPartyUIModel dasCancelPartyUIModel : set) {
                    if (dasCancelPartyUIModel.isDasPrimary() && dasCancelPartyUIModel.isSelected()) {
                        arrayList.add(getDisclaimerViewType(screenContent));
                        break;
                    }
                }
            }
            arrayList.addAll(selectedViewTypes);
            arrayList.add(getHorzLineViewType());
        }
        List<MAPartyMemberDelegateAdapter.Model> unSelectedViewTypes = getUnSelectedViewTypes(screenContent, unSelectedGuests);
        if (!unSelectedViewTypes.isEmpty()) {
            arrayList.add(getGuestsTitle(screenContent.getNonSelectedPartyTitle(), unSelectedGuests.size()));
            arrayList.addAll(unSelectedViewTypes);
        }
        return arrayList;
    }
}
