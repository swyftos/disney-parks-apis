package com.disney.wdpro.ma.orion.ui.party.confirm.v2.factory;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.jetpack.compose.common.MAImageConfig;
import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.party.OrionGeniePlusV2PartySelectionScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieSelectGuestV2RawContent;
import com.disney.wdpro.ma.orion.compose.models.MALabelTextStyleConfiguration;
import com.disney.wdpro.ma.orion.compose.models.party.MACheckboxWithLabelData;
import com.disney.wdpro.ma.orion.compose.models.party.MAEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAGuestType;
import com.disney.wdpro.ma.orion.compose.models.party.MAHeaderAnimationSpec;
import com.disney.wdpro.ma.orion.compose.models.party.MAModifyYourPartyScreen;
import com.disney.wdpro.ma.orion.compose.models.party.MANotEligibleGuestData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyCTAData;
import com.disney.wdpro.ma.orion.compose.models.party.MAPartyLinkTicketDisplayData;
import com.disney.wdpro.ma.orion.compose.models.party.ProductHeaderData;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyCommonTextReplacementHelper;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyScreenConfig;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.orion.ui.party.common.accessibility.OrionPartyAccessibilityEligibleGuestHelper;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.manager.OrionPartyDemographics;
import com.disney.wdpro.ma.orion.ui.party.confirm.v2.navigation.ProductHeaderDataRaw;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.time.DateTimeFormatterPatterns;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001cB1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0089\u0001\u0010+\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020&0%2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020&0(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0(H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00101\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/H\u0002¢\u0006\u0004\b1\u00102J;\u00105\u001a\u0002042\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a2\u0006\u00103\u001a\u00020#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0(H\u0002¢\u0006\u0004\b5\u00106J-\u00108\u001a\u0002072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u00103\u001a\u00020#2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0(H\u0002¢\u0006\u0004\b8\u00109J'\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010*\u001a\b\u0012\u0004\u0012\u00020&0(H\u0002¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020-2\u0006\u0010=\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b>\u0010?JW\u0010I\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a*\b\u0012\u0004\u0012\u00020A0@26\u0010H\u001a2\u0012\u0013\u0012\u00110 ¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(E\u0012\u0013\u0012\u00110F¢\u0006\f\bC\u0012\b\bD\u0012\u0004\b\b(G\u0012\u0004\u0012\u00020&0BH\u0002¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001a*\b\u0012\u0004\u0012\u00020A0@H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010P\u001a\u00020O2\u0006\u0010M\u001a\u00020 2\u0006\u0010N\u001a\u00020 H\u0002¢\u0006\u0004\bP\u0010QJ'\u0010V\u001a\u00020U2\u0006\u0010R\u001a\u00020#2\u0006\u0010S\u001a\u00020F2\u0006\u0010T\u001a\u00020FH\u0002¢\u0006\u0004\bV\u0010WJ'\u0010Z\u001a\u00020F2\u0006\u0010Y\u001a\u00020X2\u0006\u0010S\u001a\u00020F2\u0006\u0010T\u001a\u00020FH\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\\\u0010]R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010^R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010_R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010`R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010aR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010b¨\u0006d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/compose/factory/OrionUIStateFactory;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "textReplacementHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "eligibleAccessibilityHelper", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "screenConfig", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;)V", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$PartySelectionChange;", "input", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "updatePartyScreen", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$PartySelectionChange;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$AllGuestRetrieved;", "getPartyScreen", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$AllGuestRetrieved;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "screenContent", "", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAEligibleGuestData;", "selectedPartyMembers", "notSelectedPartyMembers", "Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;", "notEligiblePartyMembers", "", "hasSelectedGuests", "isAllSelected", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "productHeaderData", "Lkotlin/Function1;", "", "onSelectAllCheckChangeListener", "Lkotlin/Function0;", "ctaOnClickListener", "onPartyTicketCTAClicked", "getPartySelectionScreen", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZLcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$PartySelectionScreen;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "selectedPartySectionTitle", "", "selectedGuestsCount", "getSelectedHeader", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;I)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productHeaderDataRaw", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;", "getAllNotEligibleScreen", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$AllNotEligibleScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;", "getNoTicketAndPassesScreen", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen$NoTicketAndPassesScreen;", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "getLinkAtTicketCTAData", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAPartyLinkTicketDisplayData;", "hasGuestSelected", "getNotSelectedHeader", "(ZLcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isChecked", "", "guestId", "onCheckListener", "toMAEligibleGuestData", "(Ljava/util/Set;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "toMANotEligibleGuestData", "(Ljava/util/Set;)Ljava/util/List;", "isAccountHolder", "isCastIssuedPass", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "getGuestType", "(ZZ)Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "data", "todayCopy", "tomorrowCopy", "Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "getProductHeaderData", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/ma/orion/compose/models/party/ProductHeaderData;", "Ljava/time/LocalDate;", "date", "getProductSelectionFormattedDateLabel", "(Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getUIStateFor", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;)Lcom/disney/wdpro/ma/orion/compose/models/party/MAModifyYourPartyScreen;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyCommonTextReplacementHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/accessibility/OrionPartyAccessibilityEligibleGuestHelper;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyScreenConfig;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "ChangePartyInput", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionConfirmPartyUIStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionConfirmPartyUIStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,370:1\n113#2:371\n113#2:383\n113#2:384\n113#2:385\n1563#3:372\n1634#3,3:373\n774#3:376\n865#3,2:377\n1563#3:379\n1634#3,3:380\n*S KotlinDebug\n*F\n+ 1 OrionConfirmPartyUIStateFactory.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory\n*L\n254#1:371\n317#1:383\n331#1:384\n335#1:385\n267#1:372\n267#1:373,3\n284#1:376\n284#1:377,2\n285#1:379\n285#1:380,3\n*E\n"})
public final class OrionConfirmPartyUIStateFactory implements OrionUIStateFactory<ChangePartyInput, MAModifyYourPartyScreen> {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyAccessibilityEligibleGuestHelper eligibleAccessibilityHelper;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final OrionPartyScreenConfig screenConfig;

    @NotNull
    private final OrionPartyCommonTextReplacementHelper textReplacementHelper;

    @NotNull
    private final x time;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "", "ContentNotYetRetrieved", "Loading", "AllGuestRetrieved", "PartySelectionChange", "GuestRetrievalFailed", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$ContentNotYetRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$GuestRetrievalFailed;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$PartySelectionChange;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ChangePartyInput {

        @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0011\u00126\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0014\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u00107\u001a\u00020\fHÆ\u0003J\t\u00108\u001a\u00020\fHÆ\u0003J\t\u00109\u001a\u00020\u000fHÆ\u0003J\u0015\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0011HÆ\u0003J9\u0010;\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0014HÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bHÆ\u0003JÛ\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u001128\b\u0002\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u00142\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b2\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bHÆ\u0001J\u0013\u0010?\u001a\u00020\f2\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010(R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,RA\u0010\u0013\u001a2\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0014¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001b¢\u0006\b\n\u0000\u001a\u0004\b1\u00100¨\u0006E"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$AllGuestRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "partyDemographic", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "selectedPartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "notSelectedPartyMembers", "notEligiblePartyMembers", "hasSelectedGuests", "", "isAllSelected", "productHeaderData", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "onSelectAllCheckChangeListener", "Lkotlin/Function1;", "", "onGuestCheckChangeListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isChecked", "", "guestId", "ctaOnClickListener", "Lkotlin/Function0;", "onPartyTicketCTAClicked", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZLcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "getPartyDemographic", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/manager/OrionPartyDemographics$OrionPartyDemographic;", "getSelectedPartyMembers", "()Ljava/util/Set;", "getNotSelectedPartyMembers", "getNotEligiblePartyMembers", "getHasSelectedGuests", "()Z", "getProductHeaderData", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "getOnSelectAllCheckChangeListener", "()Lkotlin/jvm/functions/Function1;", "getOnGuestCheckChangeListener", "()Lkotlin/jvm/functions/Function2;", "getCtaOnClickListener", "()Lkotlin/jvm/functions/Function0;", "getOnPartyTicketCTAClicked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AllGuestRetrieved implements ChangePartyInput {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> ctaOnClickListener;
            private final boolean hasSelectedGuests;
            private final boolean isAllSelected;

            @NotNull
            private final Set<OrionPartyUIModel> notEligiblePartyMembers;

            @NotNull
            private final Set<OrionPartyUIModel> notSelectedPartyMembers;

            @NotNull
            private final Function2<Boolean, String, Unit> onGuestCheckChangeListener;

            @NotNull
            private final Function0<Unit> onPartyTicketCTAClicked;

            @NotNull
            private final Function1<Boolean, Unit> onSelectAllCheckChangeListener;

            @NotNull
            private final OrionPartyDemographics.OrionPartyDemographic partyDemographic;

            @NotNull
            private final ProductHeaderDataRaw productHeaderData;

            @NotNull
            private final OrionGeniePlusV2PartySelectionScreenContent screenContent;

            @NotNull
            private final Set<OrionPartyUIModel> selectedPartyMembers;

            /* JADX WARN: Multi-variable type inference failed */
            public AllGuestRetrieved(@NotNull OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, @NotNull OrionPartyDemographics.OrionPartyDemographic orionPartyDemographic, @NotNull Set<? extends OrionPartyUIModel> set, @NotNull Set<? extends OrionPartyUIModel> set2, @NotNull Set<? extends OrionPartyUIModel> set3, boolean z, boolean z2, @NotNull ProductHeaderDataRaw productHeaderDataRaw, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function2<? super Boolean, ? super String, Unit> function2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function3) {
                Intrinsics.checkNotNullParameter(orionGeniePlusV2PartySelectionScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(orionPartyDemographic, "partyDemographic");
                Intrinsics.checkNotNullParameter(set, "selectedPartyMembers");
                Intrinsics.checkNotNullParameter(set2, "notSelectedPartyMembers");
                Intrinsics.checkNotNullParameter(set3, "notEligiblePartyMembers");
                Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderData");
                Intrinsics.checkNotNullParameter(function1, "onSelectAllCheckChangeListener");
                Intrinsics.checkNotNullParameter(function2, "onGuestCheckChangeListener");
                Intrinsics.checkNotNullParameter(function0, "ctaOnClickListener");
                Intrinsics.checkNotNullParameter(function3, "onPartyTicketCTAClicked");
                this.screenContent = orionGeniePlusV2PartySelectionScreenContent;
                this.partyDemographic = orionPartyDemographic;
                this.selectedPartyMembers = set;
                this.notSelectedPartyMembers = set2;
                this.notEligiblePartyMembers = set3;
                this.hasSelectedGuests = z;
                this.isAllSelected = z2;
                this.productHeaderData = productHeaderDataRaw;
                this.onSelectAllCheckChangeListener = function1;
                this.onGuestCheckChangeListener = function2;
                this.ctaOnClickListener = function0;
                this.onPartyTicketCTAClicked = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ AllGuestRetrieved copy$default(AllGuestRetrieved allGuestRetrieved, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, OrionPartyDemographics.OrionPartyDemographic orionPartyDemographic, Set set, Set set2, Set set3, boolean z, boolean z2, ProductHeaderDataRaw productHeaderDataRaw, Function1 function1, Function2 function2, Function0 function0, Function0 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGeniePlusV2PartySelectionScreenContent = allGuestRetrieved.screenContent;
                }
                if ((i & 2) != 0) {
                    orionPartyDemographic = allGuestRetrieved.partyDemographic;
                }
                if ((i & 4) != 0) {
                    set = allGuestRetrieved.selectedPartyMembers;
                }
                if ((i & 8) != 0) {
                    set2 = allGuestRetrieved.notSelectedPartyMembers;
                }
                if ((i & 16) != 0) {
                    set3 = allGuestRetrieved.notEligiblePartyMembers;
                }
                if ((i & 32) != 0) {
                    z = allGuestRetrieved.hasSelectedGuests;
                }
                if ((i & 64) != 0) {
                    z2 = allGuestRetrieved.isAllSelected;
                }
                if ((i & 128) != 0) {
                    productHeaderDataRaw = allGuestRetrieved.productHeaderData;
                }
                if ((i & 256) != 0) {
                    function1 = allGuestRetrieved.onSelectAllCheckChangeListener;
                }
                if ((i & 512) != 0) {
                    function2 = allGuestRetrieved.onGuestCheckChangeListener;
                }
                if ((i & 1024) != 0) {
                    function0 = allGuestRetrieved.ctaOnClickListener;
                }
                if ((i & 2048) != 0) {
                    function3 = allGuestRetrieved.onPartyTicketCTAClicked;
                }
                Function0 function4 = function0;
                Function0 function5 = function3;
                Function1 function6 = function1;
                Function2 function7 = function2;
                boolean z3 = z2;
                ProductHeaderDataRaw productHeaderDataRaw2 = productHeaderDataRaw;
                Set set4 = set3;
                boolean z4 = z;
                return allGuestRetrieved.copy(orionGeniePlusV2PartySelectionScreenContent, orionPartyDemographic, set, set2, set4, z4, z3, productHeaderDataRaw2, function6, function7, function4, function5);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function2<Boolean, String, Unit> component10() {
                return this.onGuestCheckChangeListener;
            }

            @NotNull
            public final Function0<Unit> component11() {
                return this.ctaOnClickListener;
            }

            @NotNull
            public final Function0<Unit> component12() {
                return this.onPartyTicketCTAClicked;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final OrionPartyDemographics.OrionPartyDemographic getPartyDemographic() {
                return this.partyDemographic;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component3() {
                return this.selectedPartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component4() {
                return this.notSelectedPartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component5() {
                return this.notEligiblePartyMembers;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getHasSelectedGuests() {
                return this.hasSelectedGuests;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final boolean getIsAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: component8, reason: from getter */
            public final ProductHeaderDataRaw getProductHeaderData() {
                return this.productHeaderData;
            }

            @NotNull
            public final Function1<Boolean, Unit> component9() {
                return this.onSelectAllCheckChangeListener;
            }

            @NotNull
            public final AllGuestRetrieved copy(@NotNull OrionGeniePlusV2PartySelectionScreenContent screenContent, @NotNull OrionPartyDemographics.OrionPartyDemographic partyDemographic, @NotNull Set<? extends OrionPartyUIModel> selectedPartyMembers, @NotNull Set<? extends OrionPartyUIModel> notSelectedPartyMembers, @NotNull Set<? extends OrionPartyUIModel> notEligiblePartyMembers, boolean hasSelectedGuests, boolean isAllSelected, @NotNull ProductHeaderDataRaw productHeaderData, @NotNull Function1<? super Boolean, Unit> onSelectAllCheckChangeListener, @NotNull Function2<? super Boolean, ? super String, Unit> onGuestCheckChangeListener, @NotNull Function0<Unit> ctaOnClickListener, @NotNull Function0<Unit> onPartyTicketCTAClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(partyDemographic, "partyDemographic");
                Intrinsics.checkNotNullParameter(selectedPartyMembers, "selectedPartyMembers");
                Intrinsics.checkNotNullParameter(notSelectedPartyMembers, "notSelectedPartyMembers");
                Intrinsics.checkNotNullParameter(notEligiblePartyMembers, "notEligiblePartyMembers");
                Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
                Intrinsics.checkNotNullParameter(onSelectAllCheckChangeListener, "onSelectAllCheckChangeListener");
                Intrinsics.checkNotNullParameter(onGuestCheckChangeListener, "onGuestCheckChangeListener");
                Intrinsics.checkNotNullParameter(ctaOnClickListener, "ctaOnClickListener");
                Intrinsics.checkNotNullParameter(onPartyTicketCTAClicked, "onPartyTicketCTAClicked");
                return new AllGuestRetrieved(screenContent, partyDemographic, selectedPartyMembers, notSelectedPartyMembers, notEligiblePartyMembers, hasSelectedGuests, isAllSelected, productHeaderData, onSelectAllCheckChangeListener, onGuestCheckChangeListener, ctaOnClickListener, onPartyTicketCTAClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AllGuestRetrieved)) {
                    return false;
                }
                AllGuestRetrieved allGuestRetrieved = (AllGuestRetrieved) other;
                return Intrinsics.areEqual(this.screenContent, allGuestRetrieved.screenContent) && this.partyDemographic == allGuestRetrieved.partyDemographic && Intrinsics.areEqual(this.selectedPartyMembers, allGuestRetrieved.selectedPartyMembers) && Intrinsics.areEqual(this.notSelectedPartyMembers, allGuestRetrieved.notSelectedPartyMembers) && Intrinsics.areEqual(this.notEligiblePartyMembers, allGuestRetrieved.notEligiblePartyMembers) && this.hasSelectedGuests == allGuestRetrieved.hasSelectedGuests && this.isAllSelected == allGuestRetrieved.isAllSelected && Intrinsics.areEqual(this.productHeaderData, allGuestRetrieved.productHeaderData) && Intrinsics.areEqual(this.onSelectAllCheckChangeListener, allGuestRetrieved.onSelectAllCheckChangeListener) && Intrinsics.areEqual(this.onGuestCheckChangeListener, allGuestRetrieved.onGuestCheckChangeListener) && Intrinsics.areEqual(this.ctaOnClickListener, allGuestRetrieved.ctaOnClickListener) && Intrinsics.areEqual(this.onPartyTicketCTAClicked, allGuestRetrieved.onPartyTicketCTAClicked);
            }

            @NotNull
            public final Function0<Unit> getCtaOnClickListener() {
                return this.ctaOnClickListener;
            }

            public final boolean getHasSelectedGuests() {
                return this.hasSelectedGuests;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getNotEligiblePartyMembers() {
                return this.notEligiblePartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getNotSelectedPartyMembers() {
                return this.notSelectedPartyMembers;
            }

            @NotNull
            public final Function2<Boolean, String, Unit> getOnGuestCheckChangeListener() {
                return this.onGuestCheckChangeListener;
            }

            @NotNull
            public final Function0<Unit> getOnPartyTicketCTAClicked() {
                return this.onPartyTicketCTAClicked;
            }

            @NotNull
            public final Function1<Boolean, Unit> getOnSelectAllCheckChangeListener() {
                return this.onSelectAllCheckChangeListener;
            }

            @NotNull
            public final OrionPartyDemographics.OrionPartyDemographic getPartyDemographic() {
                return this.partyDemographic;
            }

            @NotNull
            public final ProductHeaderDataRaw getProductHeaderData() {
                return this.productHeaderData;
            }

            @NotNull
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getSelectedPartyMembers() {
                return this.selectedPartyMembers;
            }

            public int hashCode() {
                return (((((((((((((((((((((this.screenContent.hashCode() * 31) + this.partyDemographic.hashCode()) * 31) + this.selectedPartyMembers.hashCode()) * 31) + this.notSelectedPartyMembers.hashCode()) * 31) + this.notEligiblePartyMembers.hashCode()) * 31) + Boolean.hashCode(this.hasSelectedGuests)) * 31) + Boolean.hashCode(this.isAllSelected)) * 31) + this.productHeaderData.hashCode()) * 31) + this.onSelectAllCheckChangeListener.hashCode()) * 31) + this.onGuestCheckChangeListener.hashCode()) * 31) + this.ctaOnClickListener.hashCode()) * 31) + this.onPartyTicketCTAClicked.hashCode();
            }

            public final boolean isAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public String toString() {
                return "AllGuestRetrieved(screenContent=" + this.screenContent + ", partyDemographic=" + this.partyDemographic + ", selectedPartyMembers=" + this.selectedPartyMembers + ", notSelectedPartyMembers=" + this.notSelectedPartyMembers + ", notEligiblePartyMembers=" + this.notEligiblePartyMembers + ", hasSelectedGuests=" + this.hasSelectedGuests + ", isAllSelected=" + this.isAllSelected + ", productHeaderData=" + this.productHeaderData + ", onSelectAllCheckChangeListener=" + this.onSelectAllCheckChangeListener + ", onGuestCheckChangeListener=" + this.onGuestCheckChangeListener + ", ctaOnClickListener=" + this.ctaOnClickListener + ", onPartyTicketCTAClicked=" + this.onPartyTicketCTAClicked + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$ContentNotYetRetrieved;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ContentNotYetRetrieved implements ChangePartyInput {
            public static final int $stable = 0;

            @NotNull
            public static final ContentNotYetRetrieved INSTANCE = new ContentNotYetRetrieved();

            private ContentNotYetRetrieved() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$GuestRetrievalFailed;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "<init>", "()V", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class GuestRetrievalFailed implements ChangePartyInput {
            public static final int $stable = 0;

            @NotNull
            public static final GuestRetrievalFailed INSTANCE = new GuestRetrievalFailed();

            private GuestRetrievalFailed() {
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$Loading;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Loading implements ChangePartyInput {
            public static final int $stable = 8;

            @NotNull
            private final OrionGeniePlusV2PartySelectionScreenContent screenContent;

            public Loading(@NotNull OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent) {
                Intrinsics.checkNotNullParameter(orionGeniePlusV2PartySelectionScreenContent, "screenContent");
                this.screenContent = orionGeniePlusV2PartySelectionScreenContent;
            }

            public static /* synthetic */ Loading copy$default(Loading loading, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGeniePlusV2PartySelectionScreenContent = loading.screenContent;
                }
                return loading.copy(orionGeniePlusV2PartySelectionScreenContent);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Loading copy(@NotNull OrionGeniePlusV2PartySelectionScreenContent screenContent) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                return new Loading(screenContent);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Loading) && Intrinsics.areEqual(this.screenContent, ((Loading) other).screenContent);
            }

            @NotNull
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            public int hashCode() {
                return this.screenContent.hashCode();
            }

            @NotNull
            public String toString() {
                return "Loading(screenContent=" + this.screenContent + ")";
            }
        }

        @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B¹\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f\u00126\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0012\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010.\u001a\u00020\u0003HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\rHÆ\u0003J\u0015\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J9\u00106\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0012HÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019HÆ\u0003JÑ\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f28\b\u0002\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u00122\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00192\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019HÆ\u0001J\u0013\u0010:\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010 R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010$R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(RA\u0010\u0011\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0017\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00100\u0019¢\u0006\b\n\u0000\u001a\u0004\b-\u0010,¨\u0006@"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput$PartySelectionChange;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/factory/OrionConfirmPartyUIStateFactory$ChangePartyInput;", "screenContent", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "selectedPartyMembers", "", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "notSelectedPartyMembers", "notEligiblePartyMembers", "hasSelectedGuests", "", "isAllSelected", "productHeaderData", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "onSelectAllCheckChangeListener", "Lkotlin/Function1;", "", "onGuestCheckChangeListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isChecked", "", "guestId", "ctaOnClickListener", "Lkotlin/Function0;", "onPartyTicketCTAClicked", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;ZZLcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/party/OrionGeniePlusV2PartySelectionScreenContent;", "getSelectedPartyMembers", "()Ljava/util/Set;", "getNotSelectedPartyMembers", "getNotEligiblePartyMembers", "getHasSelectedGuests", "()Z", "getProductHeaderData", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v2/navigation/ProductHeaderDataRaw;", "getOnSelectAllCheckChangeListener", "()Lkotlin/jvm/functions/Function1;", "getOnGuestCheckChangeListener", "()Lkotlin/jvm/functions/Function2;", "getCtaOnClickListener", "()Lkotlin/jvm/functions/Function0;", "getOnPartyTicketCTAClicked", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PartySelectionChange implements ChangePartyInput {
            public static final int $stable = 8;

            @NotNull
            private final Function0<Unit> ctaOnClickListener;
            private final boolean hasSelectedGuests;
            private final boolean isAllSelected;

            @NotNull
            private final Set<OrionPartyUIModel> notEligiblePartyMembers;

            @NotNull
            private final Set<OrionPartyUIModel> notSelectedPartyMembers;

            @NotNull
            private final Function2<Boolean, String, Unit> onGuestCheckChangeListener;

            @NotNull
            private final Function0<Unit> onPartyTicketCTAClicked;

            @NotNull
            private final Function1<Boolean, Unit> onSelectAllCheckChangeListener;

            @NotNull
            private final ProductHeaderDataRaw productHeaderData;

            @NotNull
            private final OrionGeniePlusV2PartySelectionScreenContent screenContent;

            @NotNull
            private final Set<OrionPartyUIModel> selectedPartyMembers;

            /* JADX WARN: Multi-variable type inference failed */
            public PartySelectionChange(@NotNull OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, @NotNull Set<? extends OrionPartyUIModel> set, @NotNull Set<? extends OrionPartyUIModel> set2, @NotNull Set<? extends OrionPartyUIModel> set3, boolean z, boolean z2, @NotNull ProductHeaderDataRaw productHeaderDataRaw, @NotNull Function1<? super Boolean, Unit> function1, @NotNull Function2<? super Boolean, ? super String, Unit> function2, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function3) {
                Intrinsics.checkNotNullParameter(orionGeniePlusV2PartySelectionScreenContent, "screenContent");
                Intrinsics.checkNotNullParameter(set, "selectedPartyMembers");
                Intrinsics.checkNotNullParameter(set2, "notSelectedPartyMembers");
                Intrinsics.checkNotNullParameter(set3, "notEligiblePartyMembers");
                Intrinsics.checkNotNullParameter(productHeaderDataRaw, "productHeaderData");
                Intrinsics.checkNotNullParameter(function1, "onSelectAllCheckChangeListener");
                Intrinsics.checkNotNullParameter(function2, "onGuestCheckChangeListener");
                Intrinsics.checkNotNullParameter(function0, "ctaOnClickListener");
                Intrinsics.checkNotNullParameter(function3, "onPartyTicketCTAClicked");
                this.screenContent = orionGeniePlusV2PartySelectionScreenContent;
                this.selectedPartyMembers = set;
                this.notSelectedPartyMembers = set2;
                this.notEligiblePartyMembers = set3;
                this.hasSelectedGuests = z;
                this.isAllSelected = z2;
                this.productHeaderData = productHeaderDataRaw;
                this.onSelectAllCheckChangeListener = function1;
                this.onGuestCheckChangeListener = function2;
                this.ctaOnClickListener = function0;
                this.onPartyTicketCTAClicked = function3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ PartySelectionChange copy$default(PartySelectionChange partySelectionChange, OrionGeniePlusV2PartySelectionScreenContent orionGeniePlusV2PartySelectionScreenContent, Set set, Set set2, Set set3, boolean z, boolean z2, ProductHeaderDataRaw productHeaderDataRaw, Function1 function1, Function2 function2, Function0 function0, Function0 function3, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionGeniePlusV2PartySelectionScreenContent = partySelectionChange.screenContent;
                }
                if ((i & 2) != 0) {
                    set = partySelectionChange.selectedPartyMembers;
                }
                if ((i & 4) != 0) {
                    set2 = partySelectionChange.notSelectedPartyMembers;
                }
                if ((i & 8) != 0) {
                    set3 = partySelectionChange.notEligiblePartyMembers;
                }
                if ((i & 16) != 0) {
                    z = partySelectionChange.hasSelectedGuests;
                }
                if ((i & 32) != 0) {
                    z2 = partySelectionChange.isAllSelected;
                }
                if ((i & 64) != 0) {
                    productHeaderDataRaw = partySelectionChange.productHeaderData;
                }
                if ((i & 128) != 0) {
                    function1 = partySelectionChange.onSelectAllCheckChangeListener;
                }
                if ((i & 256) != 0) {
                    function2 = partySelectionChange.onGuestCheckChangeListener;
                }
                if ((i & 512) != 0) {
                    function0 = partySelectionChange.ctaOnClickListener;
                }
                if ((i & 1024) != 0) {
                    function3 = partySelectionChange.onPartyTicketCTAClicked;
                }
                Function0 function4 = function0;
                Function0 function5 = function3;
                Function1 function6 = function1;
                Function2 function7 = function2;
                boolean z3 = z2;
                ProductHeaderDataRaw productHeaderDataRaw2 = productHeaderDataRaw;
                boolean z4 = z;
                Set set4 = set2;
                return partySelectionChange.copy(orionGeniePlusV2PartySelectionScreenContent, set, set4, set3, z4, z3, productHeaderDataRaw2, function6, function7, function4, function5);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Function0<Unit> component10() {
                return this.ctaOnClickListener;
            }

            @NotNull
            public final Function0<Unit> component11() {
                return this.onPartyTicketCTAClicked;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component2() {
                return this.selectedPartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component3() {
                return this.notSelectedPartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> component4() {
                return this.notEligiblePartyMembers;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final boolean getHasSelectedGuests() {
                return this.hasSelectedGuests;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final boolean getIsAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            /* JADX INFO: renamed from: component7, reason: from getter */
            public final ProductHeaderDataRaw getProductHeaderData() {
                return this.productHeaderData;
            }

            @NotNull
            public final Function1<Boolean, Unit> component8() {
                return this.onSelectAllCheckChangeListener;
            }

            @NotNull
            public final Function2<Boolean, String, Unit> component9() {
                return this.onGuestCheckChangeListener;
            }

            @NotNull
            public final PartySelectionChange copy(@NotNull OrionGeniePlusV2PartySelectionScreenContent screenContent, @NotNull Set<? extends OrionPartyUIModel> selectedPartyMembers, @NotNull Set<? extends OrionPartyUIModel> notSelectedPartyMembers, @NotNull Set<? extends OrionPartyUIModel> notEligiblePartyMembers, boolean hasSelectedGuests, boolean isAllSelected, @NotNull ProductHeaderDataRaw productHeaderData, @NotNull Function1<? super Boolean, Unit> onSelectAllCheckChangeListener, @NotNull Function2<? super Boolean, ? super String, Unit> onGuestCheckChangeListener, @NotNull Function0<Unit> ctaOnClickListener, @NotNull Function0<Unit> onPartyTicketCTAClicked) {
                Intrinsics.checkNotNullParameter(screenContent, "screenContent");
                Intrinsics.checkNotNullParameter(selectedPartyMembers, "selectedPartyMembers");
                Intrinsics.checkNotNullParameter(notSelectedPartyMembers, "notSelectedPartyMembers");
                Intrinsics.checkNotNullParameter(notEligiblePartyMembers, "notEligiblePartyMembers");
                Intrinsics.checkNotNullParameter(productHeaderData, "productHeaderData");
                Intrinsics.checkNotNullParameter(onSelectAllCheckChangeListener, "onSelectAllCheckChangeListener");
                Intrinsics.checkNotNullParameter(onGuestCheckChangeListener, "onGuestCheckChangeListener");
                Intrinsics.checkNotNullParameter(ctaOnClickListener, "ctaOnClickListener");
                Intrinsics.checkNotNullParameter(onPartyTicketCTAClicked, "onPartyTicketCTAClicked");
                return new PartySelectionChange(screenContent, selectedPartyMembers, notSelectedPartyMembers, notEligiblePartyMembers, hasSelectedGuests, isAllSelected, productHeaderData, onSelectAllCheckChangeListener, onGuestCheckChangeListener, ctaOnClickListener, onPartyTicketCTAClicked);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartySelectionChange)) {
                    return false;
                }
                PartySelectionChange partySelectionChange = (PartySelectionChange) other;
                return Intrinsics.areEqual(this.screenContent, partySelectionChange.screenContent) && Intrinsics.areEqual(this.selectedPartyMembers, partySelectionChange.selectedPartyMembers) && Intrinsics.areEqual(this.notSelectedPartyMembers, partySelectionChange.notSelectedPartyMembers) && Intrinsics.areEqual(this.notEligiblePartyMembers, partySelectionChange.notEligiblePartyMembers) && this.hasSelectedGuests == partySelectionChange.hasSelectedGuests && this.isAllSelected == partySelectionChange.isAllSelected && Intrinsics.areEqual(this.productHeaderData, partySelectionChange.productHeaderData) && Intrinsics.areEqual(this.onSelectAllCheckChangeListener, partySelectionChange.onSelectAllCheckChangeListener) && Intrinsics.areEqual(this.onGuestCheckChangeListener, partySelectionChange.onGuestCheckChangeListener) && Intrinsics.areEqual(this.ctaOnClickListener, partySelectionChange.ctaOnClickListener) && Intrinsics.areEqual(this.onPartyTicketCTAClicked, partySelectionChange.onPartyTicketCTAClicked);
            }

            @NotNull
            public final Function0<Unit> getCtaOnClickListener() {
                return this.ctaOnClickListener;
            }

            public final boolean getHasSelectedGuests() {
                return this.hasSelectedGuests;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getNotEligiblePartyMembers() {
                return this.notEligiblePartyMembers;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getNotSelectedPartyMembers() {
                return this.notSelectedPartyMembers;
            }

            @NotNull
            public final Function2<Boolean, String, Unit> getOnGuestCheckChangeListener() {
                return this.onGuestCheckChangeListener;
            }

            @NotNull
            public final Function0<Unit> getOnPartyTicketCTAClicked() {
                return this.onPartyTicketCTAClicked;
            }

            @NotNull
            public final Function1<Boolean, Unit> getOnSelectAllCheckChangeListener() {
                return this.onSelectAllCheckChangeListener;
            }

            @NotNull
            public final ProductHeaderDataRaw getProductHeaderData() {
                return this.productHeaderData;
            }

            @NotNull
            public final OrionGeniePlusV2PartySelectionScreenContent getScreenContent() {
                return this.screenContent;
            }

            @NotNull
            public final Set<OrionPartyUIModel> getSelectedPartyMembers() {
                return this.selectedPartyMembers;
            }

            public int hashCode() {
                return (((((((((((((((((((this.screenContent.hashCode() * 31) + this.selectedPartyMembers.hashCode()) * 31) + this.notSelectedPartyMembers.hashCode()) * 31) + this.notEligiblePartyMembers.hashCode()) * 31) + Boolean.hashCode(this.hasSelectedGuests)) * 31) + Boolean.hashCode(this.isAllSelected)) * 31) + this.productHeaderData.hashCode()) * 31) + this.onSelectAllCheckChangeListener.hashCode()) * 31) + this.onGuestCheckChangeListener.hashCode()) * 31) + this.ctaOnClickListener.hashCode()) * 31) + this.onPartyTicketCTAClicked.hashCode();
            }

            public final boolean isAllSelected() {
                return this.isAllSelected;
            }

            @NotNull
            public String toString() {
                return "PartySelectionChange(screenContent=" + this.screenContent + ", selectedPartyMembers=" + this.selectedPartyMembers + ", notSelectedPartyMembers=" + this.notSelectedPartyMembers + ", notEligiblePartyMembers=" + this.notEligiblePartyMembers + ", hasSelectedGuests=" + this.hasSelectedGuests + ", isAllSelected=" + this.isAllSelected + ", productHeaderData=" + this.productHeaderData + ", onSelectAllCheckChangeListener=" + this.onSelectAllCheckChangeListener + ", onGuestCheckChangeListener=" + this.onGuestCheckChangeListener + ", ctaOnClickListener=" + this.ctaOnClickListener + ", onPartyTicketCTAClicked=" + this.onPartyTicketCTAClicked + ")";
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionPartyDemographics.OrionPartyDemographic.values().length];
            try {
                iArr[OrionPartyDemographics.OrionPartyDemographic.SELECTABLE_PARTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionPartyDemographics.OrionPartyDemographic.ALL_NOT_ELIGIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionPartyDemographics.OrionPartyDemographic.NO_PARTY_MEMBERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionConfirmPartyUIStateFactory(@NotNull OrionPartyCommonTextReplacementHelper orionPartyCommonTextReplacementHelper, @NotNull OrionPartyAccessibilityEligibleGuestHelper orionPartyAccessibilityEligibleGuestHelper, @NotNull OrionPartyScreenConfig orionPartyScreenConfig, @NotNull x xVar, @NotNull MAParkAppConfiguration mAParkAppConfiguration) {
        Intrinsics.checkNotNullParameter(orionPartyCommonTextReplacementHelper, "textReplacementHelper");
        Intrinsics.checkNotNullParameter(orionPartyAccessibilityEligibleGuestHelper, "eligibleAccessibilityHelper");
        Intrinsics.checkNotNullParameter(orionPartyScreenConfig, "screenConfig");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        this.textReplacementHelper = orionPartyCommonTextReplacementHelper;
        this.eligibleAccessibilityHelper = orionPartyAccessibilityEligibleGuestHelper;
        this.screenConfig = orionPartyScreenConfig;
        this.time = xVar;
        this.parkAppConfiguration = mAParkAppConfiguration;
    }

    private final MAModifyYourPartyScreen.AllNotEligibleScreen getAllNotEligibleScreen(OrionGeniePlusV2PartySelectionScreenContent screenContent, List<MANotEligibleGuestData> notEligiblePartyMembers, ProductHeaderDataRaw productHeaderDataRaw, Function0<Unit> onPartyTicketCTAClicked) {
        return new MAModifyYourPartyScreen.AllNotEligibleScreen(screenContent.getScreenTitle(), getProductHeaderData(productHeaderDataRaw, screenContent.getToday(), screenContent.getTomorrow()), screenContent.getIneligibleGuestSectionTitle(), screenContent.getContinueCTA(), notEligiblePartyMembers, getLinkAtTicketCTAData(screenContent, onPartyTicketCTAClicked));
    }

    private final MAGuestType getGuestType(boolean isAccountHolder, boolean isCastIssuedPass) {
        if (isAccountHolder && isCastIssuedPass) {
            return MAGuestType.ACCOUNT_HOLDER_AND_CAST_ISSUED_PASS;
        }
        if (isAccountHolder) {
            return MAGuestType.ACCOUNT_HOLDER;
        }
        return isCastIssuedPass ? MAGuestType.CAST_ISSUED_PASS : MAGuestType.MANAGED_GUEST;
    }

    private final MAPartyLinkTicketDisplayData getLinkAtTicketCTAData(OrionGeniePlusV2PartySelectionScreenContent screenContent, Function0<Unit> onPartyTicketCTAClicked) {
        if (!this.screenConfig.getUsesAdmissionTypeIcons()) {
            return null;
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA linkTicketCTAText = screenContent.getLinkTicketCTAText();
        String text = linkTicketCTAText != null ? linkTicketCTAText.getText() : null;
        OrionGenieSelectGuestV2RawContent.OrionSelectLinkTicketCTA linkTicketCTAText2 = screenContent.getLinkTicketCTAText();
        return new MAPartyLinkTicketDisplayData(companion.toAccessibilityText(text, linkTicketCTAText2 != null ? linkTicketCTAText2.getTextAccessibility() : null), new MAImageConfig(new MAAssetType.MAImageAsset(new MAImageAssetType.MAResourceImage(R.drawable.plus_icon, (Float) null, 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), h.h(20), false, (MAPadding) null, 12, (DefaultConstructorMarker) null), onPartyTicketCTAClicked);
    }

    private final MAModifyYourPartyScreen.NoTicketAndPassesScreen getNoTicketAndPassesScreen(OrionGeniePlusV2PartySelectionScreenContent screenContent, ProductHeaderDataRaw productHeaderDataRaw, Function0<Unit> onPartyTicketCTAClicked) {
        return new MAModifyYourPartyScreen.NoTicketAndPassesScreen(screenContent.getScreenTitle(), getProductHeaderData(productHeaderDataRaw, screenContent.getToday(), screenContent.getTomorrow()), screenContent.getEmptyPartySection().getTitle(), screenContent.getEmptyPartySection().getMessages(), getLinkAtTicketCTAData(screenContent, onPartyTicketCTAClicked), screenContent.getContinueCTA());
    }

    private final TextWithAccessibility getNotSelectedHeader(boolean hasGuestSelected, OrionGeniePlusV2PartySelectionScreenContent screenContent) {
        return hasGuestSelected ? screenContent.getNotSelectedPartyTitle() : screenContent.getEmptySelectablePartyTitle();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MAModifyYourPartyScreen getPartyScreen(ChangePartyInput.AllGuestRetrieved input) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[input.getPartyDemographic().ordinal()];
        if (i == 1) {
            return getPartySelectionScreen(input.getScreenContent(), toMAEligibleGuestData(input.getSelectedPartyMembers(), input.getOnGuestCheckChangeListener()), toMAEligibleGuestData(input.getNotSelectedPartyMembers(), input.getOnGuestCheckChangeListener()), toMANotEligibleGuestData(input.getNotEligiblePartyMembers()), input.getHasSelectedGuests(), input.isAllSelected(), input.getProductHeaderData(), input.getOnSelectAllCheckChangeListener(), input.getCtaOnClickListener(), input.getOnPartyTicketCTAClicked());
        }
        if (i == 2) {
            return getAllNotEligibleScreen(input.getScreenContent(), toMANotEligibleGuestData(input.getNotEligiblePartyMembers()), input.getProductHeaderData(), input.getOnPartyTicketCTAClicked());
        }
        if (i == 3) {
            return getNoTicketAndPassesScreen(input.getScreenContent(), input.getProductHeaderData(), input.getOnPartyTicketCTAClicked());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final MAModifyYourPartyScreen.PartySelectionScreen getPartySelectionScreen(OrionGeniePlusV2PartySelectionScreenContent screenContent, List<MAEligibleGuestData> selectedPartyMembers, List<MAEligibleGuestData> notSelectedPartyMembers, List<MANotEligibleGuestData> notEligiblePartyMembers, boolean hasSelectedGuests, boolean isAllSelected, ProductHeaderDataRaw productHeaderData, Function1<? super Boolean, Unit> onSelectAllCheckChangeListener, Function0<Unit> ctaOnClickListener, Function0<Unit> onPartyTicketCTAClicked) {
        return new MAModifyYourPartyScreen.PartySelectionScreen(screenContent.getScreenTitle(), getProductHeaderData(productHeaderData, screenContent.getToday(), screenContent.getTomorrow()), getSelectedHeader(screenContent.getSelectedPartyTitle(), selectedPartyMembers.size()), getNotSelectedHeader(hasSelectedGuests, screenContent), MAHeaderAnimationSpec.None.INSTANCE, screenContent.getIneligibleGuestSectionTitle(), new MACheckboxWithLabelData(screenContent.getSelectAllMessage(), (MALabelTextStyleConfiguration) null, isAllSelected, onSelectAllCheckChangeListener, 2, (DefaultConstructorMarker) null), new MAPartyCTAData(screenContent.getContinueCTA(), hasSelectedGuests, ctaOnClickListener), selectedPartyMembers, notSelectedPartyMembers, notEligiblePartyMembers, getLinkAtTicketCTAData(screenContent, onPartyTicketCTAClicked));
    }

    private final ProductHeaderData getProductHeaderData(ProductHeaderDataRaw data, String todayCopy, String tomorrowCopy) {
        MAImageConfig mAImageConfig = new MAImageConfig(data.getAsset(), h.h(this.parkAppConfiguration.isDLR() ? 74 : 54), false, (MAPadding) null, 12, (DefaultConstructorMarker) null);
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(data.getTitle(), data.getTitle());
        j.a aVar = j.b;
        int iF = aVar.f();
        MAHyperionTypography.Companion companion = MAHyperionTypography.Companion;
        MAHyperionTypography.HyperionFontWeight hyperionFontWeight = MAHyperionTypography.HyperionFontWeight.HEAVY_700;
        MAHyperionColors mAHyperionColors = MAHyperionColors.INSTANCE;
        return new ProductHeaderData(mAImageConfig, new MATextStyleConfig(accessibilityText, iF, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, hyperionFontWeight, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(0.0f, h.h(5), 0.0f, 0.0f, 13, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), new MATextStyleConfig(new TextWithAccessibility(getProductSelectionFormattedDateLabel(data.getDate(), todayCopy, tomorrowCopy), (String) null, 2, (DefaultConstructorMarker) null), aVar.f(), MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, mAHyperionColors.getSlate().getColor900-0d7_KjU(), (m) null, 24, 8, (Object) null), new MAPadding(h.h(3), 0.0f, 0.0f, 0.0f, 14, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null));
    }

    private final String getProductSelectionFormattedDateLabel(LocalDate date, String todayCopy, String tomorrowCopy) {
        String str;
        LocalDate localDate = TimeExtensionsKt.toLocalDate(this.time);
        if (localDate.isEqual(date)) {
            str = todayCopy + ", ";
        } else if (localDate.plusDays(1L).equals(date)) {
            str = tomorrowCopy + ", ";
        } else {
            str = "";
        }
        return str + date.format(DateTimeFormatterPatterns.INSTANCE.getFullMonthDayPattern());
    }

    private final TextWithAccessibility getSelectedHeader(TextWithAccessibility selectedPartySectionTitle, int selectedGuestsCount) {
        return this.textReplacementHelper.getSelectedGuestsSectionTitle(selectedPartySectionTitle, selectedGuestsCount, this.eligibleAccessibilityHelper);
    }

    private final List<MAEligibleGuestData> toMAEligibleGuestData(Set<? extends OrionPartyUIModel> set, Function2<? super Boolean, ? super String, Unit> function2) {
        Set<? extends OrionPartyUIModel> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set2, 10));
        for (OrionPartyUIModel orionPartyUIModel : set2) {
            String guestId = orionPartyUIModel.getGuestId();
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), (String) null, 2, (DefaultConstructorMarker) null);
            MAAssetType imageAssetType = orionPartyUIModel.getImageAssetType();
            MAGuestType guestType = getGuestType(orionPartyUIModel.isAccountHolder(), orionPartyUIModel.isCastIssuedPass());
            boolean usesAdmissionTypeIcons = this.screenConfig.getUsesAdmissionTypeIcons();
            boolean zIsSelected = orionPartyUIModel.isSelected();
            OrionPartyUIModel.OrionEligibilityState eligibilityState = orionPartyUIModel.getEligibilityState();
            Intrinsics.checkNotNull(eligibilityState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel.OrionEligibilityState.Eligible");
            arrayList.add(new MAEligibleGuestData(guestId, textWithAccessibility, imageAssetType, guestType, usesAdmissionTypeIcons, ((OrionPartyUIModel.OrionEligibilityState.Eligible) eligibilityState).getMessage(), zIsSelected, function2));
        }
        return arrayList;
    }

    private final List<MANotEligibleGuestData> toMANotEligibleGuestData(Set<? extends OrionPartyUIModel> set) {
        ArrayList<OrionPartyUIModel> arrayList = new ArrayList();
        for (Object obj : set) {
            if (((OrionPartyUIModel) obj).getEligibilityState() instanceof OrionPartyUIModel.OrionEligibilityState.NotEligible) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (OrionPartyUIModel orionPartyUIModel : arrayList) {
            String guestId = orionPartyUIModel.getGuestId();
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(orionPartyUIModel.getDisplayedText(), (String) null, 2, (DefaultConstructorMarker) null);
            MAAssetType imageAssetType = orionPartyUIModel.getImageAssetType();
            MAGuestType guestType = getGuestType(orionPartyUIModel.isAccountHolder(), orionPartyUIModel.isCastIssuedPass());
            boolean usesAdmissionTypeIcons = this.screenConfig.getUsesAdmissionTypeIcons();
            OrionPartyUIModel.OrionEligibilityState eligibilityState = orionPartyUIModel.getEligibilityState();
            Intrinsics.checkNotNull(eligibilityState, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel.OrionEligibilityState.NotEligible");
            arrayList2.add(new MANotEligibleGuestData(guestId, textWithAccessibility, imageAssetType, guestType, usesAdmissionTypeIcons, ((OrionPartyUIModel.OrionEligibilityState.NotEligible) eligibilityState).getMessage()));
        }
        return arrayList2;
    }

    private final MAModifyYourPartyScreen.PartySelectionScreen updatePartyScreen(ChangePartyInput.PartySelectionChange input) {
        return getPartySelectionScreen(input.getScreenContent(), toMAEligibleGuestData(input.getSelectedPartyMembers(), input.getOnGuestCheckChangeListener()), toMAEligibleGuestData(input.getNotSelectedPartyMembers(), input.getOnGuestCheckChangeListener()), toMANotEligibleGuestData(input.getNotEligiblePartyMembers()), input.getHasSelectedGuests(), input.isAllSelected(), input.getProductHeaderData(), input.getOnSelectAllCheckChangeListener(), input.getCtaOnClickListener(), input.getOnPartyTicketCTAClicked());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.ma.orion.ui.common.compose.factory.OrionUIStateFactory
    @NotNull
    public MAModifyYourPartyScreen getUIStateFor(@NotNull ChangePartyInput input) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(input, "input");
        if (Intrinsics.areEqual(input, ChangePartyInput.ContentNotYetRetrieved.INSTANCE)) {
            return new MAModifyYourPartyScreen.ContentNotYetRetrievedScreen((TextWithAccessibility) null, 1, (DefaultConstructorMarker) null);
        }
        if (input instanceof ChangePartyInput.Loading) {
            return new MAModifyYourPartyScreen.LoadingScreen((TextWithAccessibility) null, new MAAssetType.MALottieAsset.MALocalLottieAsset(com.disney.wdpro.ma.orion.compose.ui.R.raw.lottie_loader, MAAssetType.MAVideoLoopMode.LOOP), ((ChangePartyInput.Loading) input).getScreenContent().getLoader().getText(), 1, (DefaultConstructorMarker) null);
        }
        if (input instanceof ChangePartyInput.AllGuestRetrieved) {
            return getPartyScreen((ChangePartyInput.AllGuestRetrieved) input);
        }
        if (input instanceof ChangePartyInput.PartySelectionChange) {
            return updatePartyScreen((ChangePartyInput.PartySelectionChange) input);
        }
        if (input instanceof ChangePartyInput.GuestRetrievalFailed) {
            return new MAModifyYourPartyScreen.GuestRetrievalFailedScreen((TextWithAccessibility) null, 1, (DefaultConstructorMarker) null);
        }
        throw new NoWhenBranchMatchedException();
    }
}
