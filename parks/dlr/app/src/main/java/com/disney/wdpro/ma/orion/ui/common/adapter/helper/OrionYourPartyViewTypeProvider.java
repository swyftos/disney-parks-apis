package com.disney.wdpro.ma.orion.ui.common.adapter.helper;

import android.text.SpannableString;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.accessibility.MAAccessibilityManager;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionYourPartySection;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.common.extensions.MAAssetTypeExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionIneligiblePartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityNotEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.providers.config.OrionGuestViewTypeConfigProvider;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAYourPartyDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.ui.views.party.MAPartyMemberAdapter;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.views.MAWarningView;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u008b\u0001\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u000e2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\"\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0006\u0012\u0004\u0018\u00010(\u0012\u0004\u0012\u00020)0'2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010+\u001a\u00020(¢\u0006\u0004\b-\u0010.JO\u00100\u001a\u00020/2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010\"\u001a\u00020\u00172\u0006\u0010#\u001a\u00020\u00172\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00103R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider;", "", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "configProvider", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "notEligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "accessibilityManager", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;Lcom/disney/wdpro/analytics/o;)V", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "notEligibleGuests", "", "usesAdmissionTypeIcons", "", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "getNotEligibleGuestViewTypes", "(Ljava/util/Set;Z)Ljava/util/List;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "textWithIcon", "Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "getPartySectionWarningConfig", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;)Lcom/disney/wdpro/ma/view_commons/views/MAWarningView$Config;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;", "partySectionScreenContent", "Lcom/disney/wdpro/ma/ui/views/party/MAPartyMemberAdapter$MAPartyGuestModel;", "eligibleGuests", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "ineligibleGuests", "eligibleWarning", "ineligibleWarning", "Lkotlin/Function0;", "", "onChangePartyCtaClicked", "Lkotlin/Function3;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ineligibleMessageHandler", "partyPlaceholder", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "getYourPartyViewTypes", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;ZLjava/lang/String;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;", "getYourPartyViewType", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionYourPartySection;Ljava/util/Set;Ljava/util/Set;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAYourPartyDelegateAdapter$MAYourPartyViewType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/providers/config/OrionGuestViewTypeConfigProvider;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityNotEligibleGuestHelper;", "Lcom/disney/wdpro/ma/accessibility/MAAccessibilityManager;", "Lcom/disney/wdpro/analytics/o;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionYourPartyViewTypeProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionYourPartyViewTypeProvider.kt\ncom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,198:1\n1563#2:199\n1634#2,3:200\n1573#2:203\n1604#2,4:204\n*S KotlinDebug\n*F\n+ 1 OrionYourPartyViewTypeProvider.kt\ncom/disney/wdpro/ma/orion/ui/common/adapter/helper/OrionYourPartyViewTypeProvider\n*L\n105#1:199\n105#1:200,3\n135#1:203\n135#1:204,4\n*E\n"})
public final class OrionYourPartyViewTypeProvider {
    public static final int $stable = 8;

    @NotNull
    private final MAAccessibilityManager accessibilityManager;

    @NotNull
    private final OrionGuestViewTypeConfigProvider configProvider;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final OrionPartyAccessibilityNotEligibleGuestHelper notEligibleAccessibilityHelper;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Inject
    public OrionYourPartyViewTypeProvider(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull OrionGuestViewTypeConfigProvider orionGuestViewTypeConfigProvider, @NotNull OrionPartyAccessibilityNotEligibleGuestHelper orionPartyAccessibilityNotEligibleGuestHelper, @NotNull MAAccessibilityManager mAAccessibilityManager, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        Intrinsics.checkNotNullParameter(orionGuestViewTypeConfigProvider, "configProvider");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityNotEligibleGuestHelper, "notEligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(mAAccessibilityManager, "accessibilityManager");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.configProvider = orionGuestViewTypeConfigProvider;
        this.notEligibleAccessibilityHelper = orionPartyAccessibilityNotEligibleGuestHelper;
        this.accessibilityManager = mAAccessibilityManager;
        this.crashHelper = oVar;
    }

    private final List<MAPartyMemberDelegateAdapter.Model> getNotEligibleGuestViewTypes(Set<? extends OrionPartyUIModel> notEligibleGuests, boolean usesAdmissionTypeIcons) {
        Set<? extends OrionPartyUIModel> set = notEligibleGuests;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        int i = 0;
        for (Object obj : set) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionPartyUIModel orionPartyUIModel = (OrionPartyUIModel) obj;
            arrayList.add(new MAPartyMemberDelegateAdapter.Model(orionPartyUIModel.getGuestId(), MAPartyMemberDelegateAdapter.MAToggledState.Hidden.INSTANCE, MAAssetTypeExtensionsKt.getAvatarConfig(orionPartyUIModel.getImageAssetType(), usesAdmissionTypeIcons), this.configProvider.getDisplayedTextConfig(orionPartyUIModel.getEligibilityState(), usesAdmissionTypeIcons, new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), this.notEligibleAccessibilityHelper.createAccessibilityMessage(orionPartyUIModel.getDisplayedText(), orionPartyUIModel.getEligibilityState(), i2, notEligibleGuests.size()))), this.configProvider.getMessageTextConfig(orionPartyUIModel.getAdmissionType(), orionPartyUIModel.getEligibilityState()), this.accessibilityManager.isScreenReaderOn(), this.configProvider.getGuestContainerConfig(usesAdmissionTypeIcons, orionPartyUIModel.getEligibilityState(), false)));
            i = i2;
        }
        return arrayList;
    }

    private final MAWarningView.Config getPartySectionWarningConfig(OrionTextWithIcon textWithIcon) {
        MAAssetType assetType = textWithIcon.getAssetType();
        int i = R.color.hyperion_violet_900;
        int i2 = R.color.hyperion_violet_200;
        TextWithAccessibility text = textWithIcon.getText();
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        int i3 = R.dimen.margin_normal;
        int i4 = R.dimen.zero_dimen;
        return new MAWarningView.Config(assetType, i, i2, text, mAAssetTypeRendererFactory, new ViewMargins(i3, i4, i4, i3), false, 0, false, (MAWarningView.RetryAction) null, 960, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final MAYourPartyDelegateAdapter.MAYourPartyViewType getYourPartyViewType(@NotNull OrionYourPartySection partySectionScreenContent, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> eligibleGuests, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> ineligibleGuests, @NotNull OrionTextWithIcon eligibleWarning, @NotNull OrionTextWithIcon ineligibleWarning, @NotNull Function0<Unit> onChangePartyCtaClicked) {
        Intrinsics.checkNotNullParameter(partySectionScreenContent, "partySectionScreenContent");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(eligibleWarning, "eligibleWarning");
        Intrinsics.checkNotNullParameter(ineligibleWarning, "ineligibleWarning");
        Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
        String strValueOf = String.valueOf(eligibleGuests.size());
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(StringsKt.replace$default(partySectionScreenContent.getEligiblePartyTitle().getText(), "{party}", strValueOf, false, 4, (Object) null), StringsKt.replace$default(partySectionScreenContent.getEligiblePartyTitle().getAccessibilityText(), "{party}", strValueOf, false, 4, (Object) null));
        TextWithAccessibility changePartyButton = partySectionScreenContent.getChangePartyButton();
        Set set = CollectionsKt.toSet(eligibleGuests);
        MAWarningView.Config partySectionWarningConfig = getPartySectionWarningConfig(eligibleWarning);
        TextWithAccessibility ineligiblePartyTitle = partySectionScreenContent.getIneligiblePartyTitle();
        Set set2 = CollectionsKt.toSet(ineligibleGuests);
        MAWarningView.Config partySectionWarningConfig2 = getPartySectionWarningConfig(ineligibleWarning);
        MAColorType.MAResourceColor mAResourceColor = new MAColorType.MAResourceColor(R.color.orion_select_a_time_line_color);
        MAAccessibleViewType.Header header = MAAccessibleViewType.Header.INSTANCE;
        return new MAYourPartyDelegateAdapter.MAYourPartyViewType(textWithAccessibility, changePartyButton, set, partySectionWarningConfig, ineligiblePartyTitle, set2, partySectionWarningConfig2, mAResourceColor, onChangePartyCtaClicked, header, header);
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> getYourPartyViewTypes(@NotNull OrionYourPartySection partySectionScreenContent, @NotNull Set<MAPartyMemberAdapter.MAPartyGuestModel> eligibleGuests, @NotNull Set<OrionGuestModel> ineligibleGuests, @NotNull OrionTextWithIcon eligibleWarning, @NotNull OrionTextWithIcon ineligibleWarning, @NotNull Function0<Unit> onChangePartyCtaClicked, @NotNull Function3<? super o, ? super String, ? super String, TextWithAccessibility> ineligibleMessageHandler, boolean usesAdmissionTypeIcons, @NotNull String partyPlaceholder) {
        String reason;
        Intrinsics.checkNotNullParameter(partySectionScreenContent, "partySectionScreenContent");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(eligibleWarning, "eligibleWarning");
        Intrinsics.checkNotNullParameter(ineligibleWarning, "ineligibleWarning");
        Intrinsics.checkNotNullParameter(onChangePartyCtaClicked, "onChangePartyCtaClicked");
        Intrinsics.checkNotNullParameter(ineligibleMessageHandler, "ineligibleMessageHandler");
        Intrinsics.checkNotNullParameter(partyPlaceholder, "partyPlaceholder");
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(eligibleGuests.size());
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(StringsKt.replace$default(partySectionScreenContent.getEligiblePartyTitle().getText(), partyPlaceholder, strValueOf, false, 4, (Object) null), StringsKt.replace$default(partySectionScreenContent.getEligiblePartyTitle().getAccessibilityText(), partyPlaceholder, strValueOf, false, 4, (Object) null));
        TextWithAccessibility changePartyButton = partySectionScreenContent.getChangePartyButton();
        Set set = CollectionsKt.toSet(eligibleGuests);
        MAWarningView.Config partySectionWarningConfig = getPartySectionWarningConfig(eligibleWarning);
        TextWithAccessibility ineligiblePartyTitle = partySectionScreenContent.getIneligiblePartyTitle();
        Set setEmptySet = SetsKt.emptySet();
        MAWarningView.Config partySectionWarningConfig2 = getPartySectionWarningConfig(ineligibleWarning);
        MAColorType.MAResourceColor mAResourceColor = new MAColorType.MAResourceColor(R.color.orion_select_a_time_line_color);
        MAAccessibleViewType.Header header = MAAccessibleViewType.Header.INSTANCE;
        arrayList.add(new MAYourPartyDelegateAdapter.MAYourPartyViewType(textWithAccessibility, changePartyButton, set, partySectionWarningConfig, ineligiblePartyTitle, setEmptySet, partySectionWarningConfig2, mAResourceColor, onChangePartyCtaClicked, header, header));
        if (!ineligibleGuests.isEmpty()) {
            MAHorzLineDelegateAdapter.DividerType dividerType = MAHorzLineDelegateAdapter.DividerType.THIN_DIVIDER;
            int i = R.dimen.margin_normal;
            int i2 = R.dimen.zero_dimen;
            arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType(dividerType, new ViewMargins(i, i2, i, i2), Integer.valueOf(R.color.hyperion_color_cool_grey_300), (MADimensionSpec) null, 8, (DefaultConstructorMarker) null));
            String text = partySectionScreenContent.getIneligiblePartyTitle().getText();
            String accessibilityText = partySectionScreenContent.getIneligiblePartyTitle().getAccessibilityText();
            int i3 = R.style.TWDCFont_Heavy_B1_Hyperion900;
            int i4 = R.dimen.margin_normal;
            arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, Float.valueOf(16.0f), i3, 2, new ViewMargins(i4, R.dimen.margin_large, i4, R.dimen.margin_medium), (MADisplayMessageDelegateAdapter.MessageType) null, accessibilityText, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, header, 928, (DefaultConstructorMarker) null));
            Set<OrionGuestModel> set2 = ineligibleGuests;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
            for (OrionGuestModel orionGuestModel : set2) {
                OrionGuestModel.PartyIneligibleReasonInfo ineligibleReason = orionGuestModel.getIneligibleReason();
                String guestId = orionGuestModel.getGuestId();
                boolean zIsAccountHolder = orionGuestModel.isAccountHolder();
                MAAssetType guestImage = orionGuestModel.getGuestImage();
                String displayedText = orionGuestModel.getDisplayedText();
                boolean zIsCastIssuedPass = orionGuestModel.isCastIssuedPass();
                OrionAdmissionType admissionType = orionGuestModel.getAdmissionType();
                TextWithAccessibility textWithAccessibility2 = (TextWithAccessibility) ineligibleMessageHandler.invoke(this.crashHelper, ineligibleReason != null ? ineligibleReason.getReason() : null, ineligibleReason != null ? ineligibleReason.getAdditionalReason() : null);
                if (ineligibleReason == null || (reason = ineligibleReason.getReason()) == null) {
                    reason = "";
                }
                arrayList2.add(new OrionIneligiblePartyUIModel(false, zIsAccountHolder, guestId, guestImage, displayedText, zIsCastIssuedPass, admissionType, new OrionPartyUIModel.OrionEligibilityState.NotEligible(textWithAccessibility2, reason, ineligibleReason != null ? ineligibleReason.getAdditionalReason() : null), null, 256, null));
            }
            arrayList.addAll(getNotEligibleGuestViewTypes(CollectionsKt.toSet(arrayList2), usesAdmissionTypeIcons));
        }
        return arrayList;
    }
}
