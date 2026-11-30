package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.mods.flex.modify_experience.OrionFlexModsModifyExperienceScreenContent;
import com.disney.wdpro.ma.orion.compose.OrionExperienceDetailsContentConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.OrionExperienceFlexContentConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.OrionExperienceStandByContentConfiguration;
import com.disney.wdpro.ma.orion.compose.ui.OrionModifyExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionClosedExperienceDataConfig;
import com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusActionItemComposableDefaults;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperiencesKt;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.Showtimes;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.OrionFlexModificationType;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.OrionFlexModsModifyExperienceAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.OrionFlexModsModifyExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.config.OrionFlexModsModifyExperienceNavData;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_details.config.OrionFlexModsReviewDetailsNavData;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import j3.g3;
import j3.p2;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001:\u0002ghB9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJS\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0017H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H\u0002¢\u0006\u0004\b'\u0010(J\u001f\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020/2\u0006\u0010)\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u00101Jy\u0010>\u001a\u00020=2\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010*2\u0006\u00109\u001a\u00020\u001b2\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170;2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b>\u0010?JK\u0010B\u001a\u00020A2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010@\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\bB\u0010CJ)\u0010G\u001a\u00020F2\u0006\u00105\u001a\u0002042\u0006\u0010)\u001a\u00020\u00102\b\u0010E\u001a\u0004\u0018\u00010DH\u0002¢\u0006\u0004\bG\u0010HJ7\u0010I\u001a\u00020F2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010E\u001a\u00020D2\u0006\u00105\u001a\u0002042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\bI\u0010JJ[\u0010M\u001a\u00020F2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010K\u001a\u00020\u00172\u0006\u0010E\u001a\u00020D2\u0006\u00105\u001a\u0002042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010L\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bM\u0010NJM\u0010T\u001a\u00020S2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170;¢\u0006\u0004\bT\u0010UR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010WR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010XR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010YR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010[R\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010`\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u001c\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00100b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u001c\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00100b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010dR\u001c\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00100b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010dR\u001c\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00170;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010d¨\u0006i"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/mini_tipboard/navigation/OrionFlexModsModifyExperienceNavOutputs;", "navOutputs", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "standbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "assetColorHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/mini_tipboard/navigation/OrionFlexModsModifyExperienceNavOutputs;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "modificationExperience", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;", "navData", "currentExperience", "", "originalPlanId", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;", "modificationType", "", "currentItemPosition", "totalItems", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "getFlexContentConfiguration", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;II)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceFlexContentConfiguration;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;", "bookedTime", "todayLabel", "getValidDateWithTodayText", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;Ljava/lang/String;)Ljava/lang/String;", "height", "getAccessibilityTextForHeight", "(Ljava/lang/String;)Ljava/lang/String;", "experience", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;", "showtimesContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getSecondaryHeader", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;", "getClosedExperienceDataConfig", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;)Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionClosedExperienceDataConfig;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "standByWait", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;", "standByContent", "nextShowOfferContent", "currentOptionPosition", "totalOptions", "", OrionDeepLinkConstants.GUEST_IDS_KEY, "Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "getStandByContentConfig", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$StandByOfferStatesWithTitleContent;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent$OrionModsNextShowOfferContent;IILcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionExperienceStandByContentConfiguration;", "temporaryUnavailableMessage", "Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "getExperienceDataConfig", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/orion/compose/ui/OrionModifyExperienceCardDataConfig;", "Ljava/time/LocalTime;", "timeSelected", "", "onExperienceCardClicked", "(Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Ljava/time/LocalTime;)V", "onViewDetailsCtaSelected", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;)V", "selectedExperienceId", "currentExperienceImageUrl", "onNewExperienceSelected", "(Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/lang/String;Ljava/time/LocalTime;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/OrionFlexModificationType;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;)V", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "themePark", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;", "modificationExperiences", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "getComposeUiModel", "(Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperiences;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$PlanBookedTime;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/mods/flex/modify_experience/OrionFlexModsModifyExperienceScreenContent;Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/config/OrionFlexModsModifyExperienceNavData;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceFragmentViewModel$UiState;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/mini_tipboard/navigation/OrionFlexModsModifyExperienceNavOutputs;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/CustomAssetColorHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/analytics/OrionFlexModsModifyExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility$MAThemePark;", "Ljava/time/LocalDateTime;", "startDateTime", "Ljava/time/LocalDateTime;", "suborder", "Ljava/lang/Integer;", "", "modificationExperiencesList", "Ljava/util/List;", "preferredExperiencesList", "otherExperiencesList", "StandbyButton", "OrionModsExperienceOptions", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionFlexModsModifyExperienceComposeUIModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionFlexModsModifyExperienceComposeUIModelFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,833:1\n1#2:834\n1563#3:835\n1634#3,3:836\n1563#3:839\n1634#3,3:840\n1563#3:843\n1634#3,3:844\n1574#4:847\n1394#4,6:848\n1574#4:854\n1394#4,6:855\n1574#4:861\n1394#4,6:862\n1394#4,6:868\n1574#4:874\n1394#4,6:875\n1574#4:881\n1394#4,6:882\n1574#4:888\n1394#4,6:889\n1574#4:895\n1394#4,6:896\n*S KotlinDebug\n*F\n+ 1 OrionFlexModsModifyExperienceComposeUIModelFactory.kt\ncom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory\n*L\n168#1:835\n168#1:836,3\n178#1:839\n178#1:840,3\n202#1:843\n202#1:844,3\n266#1:847\n267#1:848,6\n288#1:854\n289#1:855,6\n486#1:861\n487#1:862,6\n493#1:868,6\n500#1:874\n502#1:875,6\n511#1:881\n512#1:882,6\n551#1:888\n552#1:889,6\n573#1:895\n575#1:896,6\n*E\n"})
public final class OrionFlexModsModifyExperienceComposeUIModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexModsModifyExperienceAnalyticsHelper analyticsHelper;

    @NotNull
    private final CustomAssetColorHelper assetColorHelper;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private List<String> guestIds;
    private List<OrionModificationExperience> modificationExperiencesList;

    @NotNull
    private final OrionFlexModsModifyExperienceNavOutputs navOutputs;

    @NotNull
    private List<OrionModificationExperience> otherExperiencesList;

    @NotNull
    private List<OrionModificationExperience> preferredExperiencesList;

    @NotNull
    private final OrionStandbyTypeResolver standbyTypeResolver;

    @Nullable
    private LocalDateTime startDateTime;

    @Nullable
    private Integer suborder;

    @Nullable
    private MAFacility.MAThemePark themePark;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory$OrionModsExperienceOptions;", "", "<init>", "(Ljava/lang/String;I)V", "STANDBY", "FLEX", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private enum OrionModsExperienceOptions {
        STANDBY,
        FLEX;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<OrionModsExperienceOptions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/mods/flex/modify_experience/OrionFlexModsModifyExperienceComposeUIModelFactory$StandbyButton;", "", "productIcon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "timeText", "", "heading", "btnText", "stateText", "actionItemAccessibilityPlaceholder", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getTimeText", "()Ljava/lang/String;", "getHeading", "getBtnText", "getStateText", "getActionItemAccessibilityPlaceholder", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class StandbyButton {

        @NotNull
        private final String actionItemAccessibilityPlaceholder;

        @NotNull
        private final String btnText;

        @NotNull
        private final String heading;

        @Nullable
        private final MAAssetType productIcon;

        @NotNull
        private final String stateText;

        @NotNull
        private final String timeText;

        public StandbyButton(@Nullable MAAssetType mAAssetType, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
            Intrinsics.checkNotNullParameter(str, "timeText");
            Intrinsics.checkNotNullParameter(str2, "heading");
            Intrinsics.checkNotNullParameter(str3, "btnText");
            Intrinsics.checkNotNullParameter(str4, "stateText");
            Intrinsics.checkNotNullParameter(str5, "actionItemAccessibilityPlaceholder");
            this.productIcon = mAAssetType;
            this.timeText = str;
            this.heading = str2;
            this.btnText = str3;
            this.stateText = str4;
            this.actionItemAccessibilityPlaceholder = str5;
        }

        public static /* synthetic */ StandbyButton copy$default(StandbyButton standbyButton, MAAssetType mAAssetType, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = standbyButton.productIcon;
            }
            if ((i & 2) != 0) {
                str = standbyButton.timeText;
            }
            if ((i & 4) != 0) {
                str2 = standbyButton.heading;
            }
            if ((i & 8) != 0) {
                str3 = standbyButton.btnText;
            }
            if ((i & 16) != 0) {
                str4 = standbyButton.stateText;
            }
            if ((i & 32) != 0) {
                str5 = standbyButton.actionItemAccessibilityPlaceholder;
            }
            String str6 = str4;
            String str7 = str5;
            return standbyButton.copy(mAAssetType, str, str2, str3, str6, str7);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTimeText() {
            return this.timeText;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBtnText() {
            return this.btnText;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getActionItemAccessibilityPlaceholder() {
            return this.actionItemAccessibilityPlaceholder;
        }

        @NotNull
        public final StandbyButton copy(@Nullable MAAssetType productIcon, @NotNull String timeText, @NotNull String heading, @NotNull String btnText, @NotNull String stateText, @NotNull String actionItemAccessibilityPlaceholder) {
            Intrinsics.checkNotNullParameter(timeText, "timeText");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(btnText, "btnText");
            Intrinsics.checkNotNullParameter(stateText, "stateText");
            Intrinsics.checkNotNullParameter(actionItemAccessibilityPlaceholder, "actionItemAccessibilityPlaceholder");
            return new StandbyButton(productIcon, timeText, heading, btnText, stateText, actionItemAccessibilityPlaceholder);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyButton)) {
                return false;
            }
            StandbyButton standbyButton = (StandbyButton) other;
            return Intrinsics.areEqual(this.productIcon, standbyButton.productIcon) && Intrinsics.areEqual(this.timeText, standbyButton.timeText) && Intrinsics.areEqual(this.heading, standbyButton.heading) && Intrinsics.areEqual(this.btnText, standbyButton.btnText) && Intrinsics.areEqual(this.stateText, standbyButton.stateText) && Intrinsics.areEqual(this.actionItemAccessibilityPlaceholder, standbyButton.actionItemAccessibilityPlaceholder);
        }

        @NotNull
        public final String getActionItemAccessibilityPlaceholder() {
            return this.actionItemAccessibilityPlaceholder;
        }

        @NotNull
        public final String getBtnText() {
            return this.btnText;
        }

        @NotNull
        public final String getHeading() {
            return this.heading;
        }

        @Nullable
        public final MAAssetType getProductIcon() {
            return this.productIcon;
        }

        @NotNull
        public final String getStateText() {
            return this.stateText;
        }

        @NotNull
        public final String getTimeText() {
            return this.timeText;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.productIcon;
            return ((((((((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.timeText.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.btnText.hashCode()) * 31) + this.stateText.hashCode()) * 31) + this.actionItemAccessibilityPlaceholder.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandbyButton(productIcon=" + this.productIcon + ", timeText=" + this.timeText + ", heading=" + this.heading + ", btnText=" + this.btnText + ", stateText=" + this.stateText + ", actionItemAccessibilityPlaceholder=" + this.actionItemAccessibilityPlaceholder + ")";
        }
    }

    @Inject
    public OrionFlexModsModifyExperienceComposeUIModelFactory(@NotNull OrionFlexModsModifyExperienceNavOutputs orionFlexModsModifyExperienceNavOutputs, @NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull com.disney.wdpro.commons.x xVar, @NotNull CustomAssetColorHelper customAssetColorHelper, @NotNull OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceNavOutputs, "navOutputs");
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "standbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(customAssetColorHelper, "assetColorHelper");
        Intrinsics.checkNotNullParameter(orionFlexModsModifyExperienceAnalyticsHelper, "analyticsHelper");
        this.navOutputs = orionFlexModsModifyExperienceNavOutputs;
        this.standbyTypeResolver = orionStandbyTypeResolver;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.time = xVar;
        this.assetColorHelper = customAssetColorHelper;
        this.analyticsHelper = orionFlexModsModifyExperienceAnalyticsHelper;
        this.preferredExperiencesList = new ArrayList();
        this.otherExperiencesList = new ArrayList();
        this.guestIds = new ArrayList();
    }

    private final String getAccessibilityTextForHeight(String height) {
        if (height.length() <= 0) {
            return "";
        }
        return (Intrinsics.areEqual(height, "Any Height") ? "Guest can be" : "Guest must be") + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + height;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002f  */
    private final OrionClosedExperienceDataConfig getClosedExperienceDataConfig(final OrionModificationExperience experience, OrionFlexModsModifyExperienceScreenContent screenContent) {
        OrionTextWithIcon orionTextWithIcon;
        String strName;
        OrionModificationUnavailableReason reason = experience.getReason();
        if (reason == null || (strName = reason.name()) == null) {
            orionTextWithIcon = new OrionTextWithIcon(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#FF5E1977")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.empty());
        } else {
            orionTextWithIcon = screenContent.getClosedExperienceStates().containsKey(strName) ? (OrionTextWithIcon) screenContent.getClosedExperienceStates().get(strName) : (OrionTextWithIcon) screenContent.getClosedExperienceStates().get("CLOSED");
            if (orionTextWithIcon == null) {
                orionTextWithIcon = new OrionTextWithIcon(new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#FF5E1977")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), TextWithAccessibility.Companion.empty());
            }
        }
        return new OrionClosedExperienceDataConfig(new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAImageUrl(experience.getImageUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), experience.getName(), new TextWithAccessibility(experience.getHeight(), getAccessibilityTextForHeight(experience.getHeight())), (g3) null, (g3) null, 24, (DefaultConstructorMarker) null), new OrionClosedExperienceDataConfig.OrionClosedExperienceAssetInfo(0L, orionTextWithIcon.getAssetType(), 1, (DefaultConstructorMarker) null), orionTextWithIcon.getText(), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.i
            public final Object invoke() {
                return OrionFlexModsModifyExperienceComposeUIModelFactory.getClosedExperienceDataConfig$lambda$1(this.a, experience);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getClosedExperienceDataConfig$lambda$1(OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, OrionModificationExperience orionModificationExperience) {
        orionFlexModsModifyExperienceComposeUIModelFactory.navOutputs.navigateToDetails(orionFlexModsModifyExperienceComposeUIModelFactory.deepLinkFactory, new OrionFacilityInfo(orionModificationExperience.getId(), orionModificationExperience.getType(), null, 4, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getComposeUiModel$lambda$1(OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, OrionModificationExperience orionModificationExperience) throws NoWhenBranchMatchedException {
        LocalTime nextAvailableTime;
        orionFlexModsModifyExperienceComposeUIModelFactory.suborder = 1;
        OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
        if (flexProduct != null && (nextAvailableTime = flexProduct.getNextAvailableTime()) != null) {
            orionFlexModsModifyExperienceComposeUIModelFactory.onExperienceCardClicked(new OrionFacilityInfo(orionModificationExperience.getId(), orionModificationExperience.getType(), null, 4, null), orionModificationExperience, nextAvailableTime);
        }
        return Unit.INSTANCE;
    }

    private final OrionModifyExperienceCardDataConfig getExperienceDataConfig(final OrionModificationExperience modificationExperience, OrionFlexModsModifyExperienceScreenContent screenContent, OrionFlexModsModifyExperienceNavData navData, OrionModificationExperience currentExperience, String originalPlanId, OrionFlexModificationType modificationType, TextWithAccessibility temporaryUnavailableMessage) {
        ArrayList arrayList = new ArrayList();
        if (modificationExperience.getStandbyWait() != null) {
            arrayList.add(OrionModsExperienceOptions.STANDBY);
        }
        if (modificationExperience.getFlexProduct() != null) {
            arrayList.add(OrionModsExperienceOptions.FLEX);
        }
        int size = arrayList.size();
        int iIndexOf = arrayList.indexOf(OrionModsExperienceOptions.STANDBY) + 1;
        final int iIndexOf2 = arrayList.indexOf(OrionModsExperienceOptions.FLEX) + 1;
        OrionExperienceDetailsContentConfiguration orionExperienceDetailsContentConfiguration = new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAImageUrl(modificationExperience.getImageUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), modificationExperience.getName(), getSecondaryHeader(modificationExperience, screenContent.getNextShowOffer()), (g3) null, (g3) null, 24, (DefaultConstructorMarker) null);
        OrionStandbyWait standbyWait = modificationExperience.getStandbyWait();
        return new OrionModifyExperienceCardDataConfig(orionExperienceDetailsContentConfiguration, new OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo(k0.d(4294498815L), new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\ue240", 18.0f, new MAColorType.MAHexColor("#FF5E1977")), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null), (DefaultConstructorMarker) null), temporaryUnavailableMessage, (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetWithText) null, standbyWait != null ? getStandByContentConfig(standbyWait, new OrionFacilityInfo(modificationExperience.getId(), modificationExperience.getType(), null, 4, null), screenContent, screenContent.getStandByOfferWithTitleContent(), screenContent.getNextShowOffer(), iIndexOf, size, modificationExperience, navData, navData.getGuestIds(), currentExperience, modificationType) : null, getFlexContentConfiguration(modificationExperience, screenContent, navData, currentExperience, originalPlanId, modificationType, iIndexOf2, size), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.f
            public final Object invoke() {
                return OrionFlexModsModifyExperienceComposeUIModelFactory.getExperienceDataConfig$lambda$1(this.a, iIndexOf2, modificationExperience);
            }
        }, 8, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ OrionModifyExperienceCardDataConfig getExperienceDataConfig$default(OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, OrionModificationExperience orionModificationExperience, OrionFlexModsModifyExperienceScreenContent orionFlexModsModifyExperienceScreenContent, OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, OrionModificationExperience orionModificationExperience2, String str, OrionFlexModificationType orionFlexModificationType, TextWithAccessibility textWithAccessibility, int i, Object obj) {
        return orionFlexModsModifyExperienceComposeUIModelFactory.getExperienceDataConfig(orionModificationExperience, orionFlexModsModifyExperienceScreenContent, orionFlexModsModifyExperienceNavData, orionModificationExperience2, str, orionFlexModificationType, (i & 64) != 0 ? null : textWithAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit getExperienceDataConfig$lambda$1(OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, int i, OrionModificationExperience orionModificationExperience) throws NoWhenBranchMatchedException {
        orionFlexModsModifyExperienceComposeUIModelFactory.suborder = Integer.valueOf(i - 1);
        OrionFacilityInfo orionFacilityInfo = new OrionFacilityInfo(orionModificationExperience.getId(), orionModificationExperience.getType(), null, 4, null);
        OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
        orionFlexModsModifyExperienceComposeUIModelFactory.onExperienceCardClicked(orionFacilityInfo, orionModificationExperience, flexProduct != null ? flexProduct.getNextAvailableTime() : null);
        return Unit.INSTANCE;
    }

    private final OrionExperienceFlexContentConfiguration getFlexContentConfiguration(final OrionModificationExperience modificationExperience, OrionFlexModsModifyExperienceScreenContent screenContent, final OrionFlexModsModifyExperienceNavData navData, final OrionModificationExperience currentExperience, final String originalPlanId, final OrionFlexModificationType modificationType, final int currentItemPosition, int totalItems) {
        String peptasiaText;
        OrionExperienceFlexContentConfiguration.Enabled disabled;
        Triple triple;
        final OrionFlex flexProduct = modificationExperience.getFlexProduct();
        if (flexProduct == null) {
            return null;
        }
        Boolean preexistingPlan = flexProduct.getPreexistingPlan();
        boolean zBooleanValue = preexistingPlan != null ? preexistingPlan.booleanValue() : false;
        String title = screenContent.getFlexOfferWithTitleContent().getTitle();
        MAAssetType.MAImageAsset llSmallIcon = screenContent.getLlSmallIcon();
        MAAssetType.MAImageAsset mAImageAsset = llSmallIcon instanceof MAAssetType.MAImageAsset ? llSmallIcon : null;
        MAImageAssetType imageType = mAImageAsset != null ? mAImageAsset.getImageType() : null;
        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = imageType instanceof MAImageAssetType.MAPeptasiaIcon ? (MAImageAssetType.MAPeptasiaIcon) imageType : null;
        if (mAPeptasiaIcon == null || (peptasiaText = mAPeptasiaIcon.getPeptasiaText()) == null) {
            peptasiaText = "\ue566";
        }
        String str = peptasiaText;
        if (Intrinsics.areEqual(flexProduct.getAvailable(), Boolean.TRUE)) {
            if (Intrinsics.areEqual(flexProduct.getStatusInfo().getStatus(), "AVAILABLE_ROPE_DROPPED")) {
                triple = new Triple(screenContent.getFlexOfferWithTitleContent().getStates().getAvailableRopeDropped(), OrionGPlusActionItemComposableDefaults.INSTANCE.getNormalSpanStyle(), screenContent.getFlexOfferWithTitleContent().getStates().getAvailableRopeDropped().getStateText());
            } else {
                OrionFlexModsModifyExperienceScreenContent.OfferStateContent available = screenContent.getFlexOfferWithTitleContent().getStates().getAvailable();
                p2 boldSpanStyle = OrionGPlusActionItemComposableDefaults.INSTANCE.getBoldSpanStyle();
                String displayNextAvailableTime = flexProduct.getDisplayNextAvailableTime();
                if (displayNextAvailableTime == null) {
                    displayNextAvailableTime = "";
                }
                triple = new Triple(available, boldSpanStyle, displayNextAvailableTime);
            }
            OrionFlexModsModifyExperienceScreenContent.OfferStateContent offerStateContent = (OrionFlexModsModifyExperienceScreenContent.OfferStateContent) triple.component1();
            p2 p2Var = (p2) triple.component2();
            String str2 = (String) triple.component3();
            String linkText = offerStateContent.getLinkText();
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(p2Var);
            try {
                bVar.n(str2);
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                disabled = new OrionExperienceFlexContentConfiguration.Enabled(title, str, bVar.x(), zBooleanValue, offerStateContent.getAccessibilityText(currentItemPosition, totalItems, title, str2, linkText), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.e
                    public final Object invoke() {
                        return OrionFlexModsModifyExperienceComposeUIModelFactory.getFlexContentConfiguration$lambda$0$1(modificationExperience, this, currentItemPosition, flexProduct, currentExperience, navData, modificationType, originalPlanId);
                    }
                }, linkText);
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            boolean z = zBooleanValue;
            OrionFlexModsModifyExperienceScreenContent.OfferStateContent unavailable = screenContent.getFlexOfferWithTitleContent().getStates().getUnavailable();
            j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW2 = bVar2.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getHeavySpanStyle());
            try {
                bVar2.n(unavailable.getStateText());
                Unit unit2 = Unit.INSTANCE;
                bVar2.s(iW2);
                disabled = new OrionExperienceFlexContentConfiguration.Disabled(title, str, bVar2.x(), z, unavailable.getAccessibilityText(currentItemPosition, totalItems, title, unavailable.getStateText(), unavailable.getLinkText()));
            } catch (Throwable th2) {
                bVar2.s(iW2);
                throw th2;
            }
        }
        return disabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFlexContentConfiguration$lambda$0$1(OrionModificationExperience orionModificationExperience, OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, int i, OrionFlex orionFlex, OrionModificationExperience orionModificationExperience2, OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, OrionFlexModificationType orionFlexModificationType, String str) {
        String id = orionModificationExperience.getId();
        String type = orionModificationExperience.getType();
        orionFlexModsModifyExperienceComposeUIModelFactory.suborder = Integer.valueOf(i + 1);
        LocalTime nextAvailableTime = orionFlex.getNextAvailableTime();
        if (nextAvailableTime != null) {
            orionFlexModsModifyExperienceComposeUIModelFactory.onNewExperienceSelected(orionFlexModsModifyExperienceNavData, id, nextAvailableTime, new OrionFacilityInfo(id, type, null, 4, null), orionFlexModificationType, str, orionModificationExperience2 != null ? orionModificationExperience2.getImageUrl() : null, orionModificationExperience, orionModificationExperience2);
        }
        return Unit.INSTANCE;
    }

    private final TextWithAccessibility getSecondaryHeader(OrionModificationExperience experience, OrionFlexModsModifyExperienceScreenContent.OrionModsNextShowOfferContent showtimesContent) {
        List additionalShowtimes;
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        OrionStandbyTypeResolver.OrionStandbyType standbyState = standbyWait != null ? this.standbyTypeResolver.getStandbyState(standbyWait) : null;
        if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) && (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
            if (OrionModificationExperiencesKt.isAvailable(experience) && experience.getShowtimes() != null) {
                Showtimes showtimes = experience.getShowtimes();
                Integer numValueOf = (showtimes == null || (additionalShowtimes = showtimes.getAdditionalShowtimes()) == null) ? null : Integer.valueOf(additionalShowtimes.size());
                if (numValueOf != null && numValueOf.intValue() != 0) {
                    String str = ((LocalTime) showtimes.getAdditionalShowtimes().get(0)).format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT));
                    return new TextWithAccessibility(showtimesContent.getSecondaryHeader() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + str, (String) null, 2, (DefaultConstructorMarker) null);
                }
                return new TextWithAccessibility(showtimesContent.getSecondaryHeaderNegative(), (String) null, 2, (DefaultConstructorMarker) null);
            }
            return new TextWithAccessibility(showtimesContent.getSecondaryHeaderNegative(), (String) null, 2, (DefaultConstructorMarker) null);
        }
        return new TextWithAccessibility(experience.getHeight(), getAccessibilityTextForHeight(experience.getHeight()));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final OrionExperienceStandByContentConfiguration getStandByContentConfig(final OrionStandbyWait standByWait, final OrionFacilityInfo facilityInfo, OrionFlexModsModifyExperienceScreenContent screenContent, OrionFlexModsModifyExperienceScreenContent.StandByOfferStatesWithTitleContent standByContent, OrionFlexModsModifyExperienceScreenContent.OrionModsNextShowOfferContent nextShowOfferContent, final int currentOptionPosition, int totalOptions, final OrionModificationExperience modificationExperience, final OrionFlexModsModifyExperienceNavData navData, List<String> guestIds, OrionModificationExperience currentExperience, OrionFlexModificationType modificationType) throws NoWhenBranchMatchedException {
        StandbyButton standbyButton;
        String accessibility;
        String stateText;
        String linkText;
        Map states;
        String title;
        String stateText2;
        String title2;
        Map states2;
        OrionFlexModsModifyExperienceScreenContent.ModsOfferButtonStateContent modsOfferButtonStateContent;
        j3.e eVarX;
        OrionStandbyTypeResolver.OrionStandbyType standbyState = this.standbyTypeResolver.getStandbyState(standByWait);
        boolean z = standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime;
        String str = "";
        if (z) {
            String title3 = standByContent.getTitle();
            OrionFlexModsModifyExperienceScreenContent.OfferStateContent available = standByWait.getWaitTime() != null ? standByContent.getStates().getAvailable() : standByContent.getStates().getAvailableWaitTimeSuppressed();
            String waitTime = standByWait.getWaitTime();
            if (waitTime == null) {
                waitTime = available.getStateText();
            }
            standbyButton = new StandbyButton(null, waitTime, title3, available.getLinkText(), available.getStateText(), available.getAccessibility());
        } else {
            if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                throw new NoWhenBranchMatchedException();
            }
            String str2 = (nextShowOfferContent == null || (title = nextShowOfferContent.getTitle()) == null) ? "" : title;
            OrionFlexModsModifyExperienceScreenContent.ModsOfferButtonStateContent modsOfferButtonStateContent2 = (nextShowOfferContent == null || (states = nextShowOfferContent.getStates()) == null) ? null : (OrionFlexModsModifyExperienceScreenContent.ModsOfferButtonStateContent) states.get("AVAILABLE");
            String displayNextShowTime = standByWait.getDisplayNextShowTime();
            standbyButton = new StandbyButton(null, displayNextShowTime == null ? "" : displayNextShowTime, str2, (modsOfferButtonStateContent2 == null || (linkText = modsOfferButtonStateContent2.getLinkText()) == null) ? "" : linkText, (modsOfferButtonStateContent2 == null || (stateText = modsOfferButtonStateContent2.getStateText()) == null) ? "" : stateText, (modsOfferButtonStateContent2 == null || (accessibility = modsOfferButtonStateContent2.getAccessibility()) == null) ? "" : accessibility);
        }
        if (!standByWait.isAvailable() || (standByWait.getUnavailableReason() != OrionStandbyUnavailableReason.UNKNOWN && standByWait.getUnavailableReason() != null)) {
            if (z) {
                String stateText3 = standByContent.getStates().getUnavailable().getStateText();
                j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                int iW = bVar.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getHeavySpanStyle());
                try {
                    bVar.n(stateText3);
                    Unit unit = Unit.INSTANCE;
                    j3.e eVarX2 = bVar.x();
                    return new OrionExperienceStandByContentConfiguration.Disabled(standByContent.getTitle(), eVarX2, screenContent.getStandByNextShowOfferUnavailableStateAccessibilityText(standbyButton.getActionItemAccessibilityPlaceholder(), currentOptionPosition, totalOptions, standByContent.getTitle(), eVarX2.l()));
                } finally {
                    bVar.s(iW);
                }
            }
            if (nextShowOfferContent == null || (states2 = nextShowOfferContent.getStates()) == null || (modsOfferButtonStateContent = (OrionFlexModsModifyExperienceScreenContent.ModsOfferButtonStateContent) states2.get("UNAVAILABLE")) == null || (stateText2 = modsOfferButtonStateContent.getStateText()) == null) {
                stateText2 = "";
            }
            if (nextShowOfferContent != null && (title2 = nextShowOfferContent.getTitle()) != null) {
                str = title2;
            }
            j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW2 = bVar2.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getHeavySpanStyle());
            try {
                bVar2.n(stateText2);
                Unit unit2 = Unit.INSTANCE;
                j3.e eVarX3 = bVar2.x();
                return new OrionExperienceStandByContentConfiguration.Disabled(str, eVarX3, screenContent.getStandByNextShowOfferUnavailableStateAccessibilityText(standbyButton.getActionItemAccessibilityPlaceholder(), currentOptionPosition, totalOptions, str, eVarX3.l()));
            } finally {
                bVar2.s(iW2);
            }
        }
        if (z) {
            if (standByWait.getWaitTime() != null) {
                j3.e.b bVar3 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                OrionGPlusActionItemComposableDefaults orionGPlusActionItemComposableDefaults = OrionGPlusActionItemComposableDefaults.INSTANCE;
                int iW3 = bVar3.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
                try {
                    bVar3.n(standbyButton.getTimeText());
                    Unit unit3 = Unit.INSTANCE;
                    bVar3.s(iW3);
                    bVar3.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                    int iW4 = bVar3.w(orionGPlusActionItemComposableDefaults.getNormalSpanStyle());
                    try {
                        bVar3.n(standbyButton.getStateText());
                        bVar3.s(iW4);
                        eVarX = bVar3.x();
                    } catch (Throwable th) {
                        bVar3.s(iW4);
                        throw th;
                    }
                } catch (Throwable th2) {
                    bVar3.s(iW3);
                    throw th2;
                }
            } else {
                j3.e.b bVar4 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                int iW5 = bVar4.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getNormalSpanStyle());
                try {
                    bVar4.n(standbyButton.getStateText());
                    Unit unit4 = Unit.INSTANCE;
                    bVar4.s(iW5);
                    eVarX = bVar4.x();
                } catch (Throwable th3) {
                    bVar4.s(iW5);
                    throw th3;
                }
            }
        } else {
            if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
                throw new NoWhenBranchMatchedException();
            }
            j3.e.b bVar5 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW6 = bVar5.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getBoldSpanStyle());
            try {
                bVar5.n(standbyButton.getTimeText());
                bVar5.n(OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE);
                bVar5.n(standbyButton.getStateText());
                Unit unit5 = Unit.INSTANCE;
                bVar5.s(iW6);
                eVarX = bVar5.x();
            } catch (Throwable th4) {
                bVar5.s(iW6);
                throw th4;
            }
        }
        j3.e eVar = eVarX;
        return new OrionExperienceStandByContentConfiguration.Enabled(standbyButton.getHeading(), eVar, screenContent.getStandByNextShowOfferAvailableStateAccessibilityText(standbyButton.getActionItemAccessibilityPlaceholder(), currentOptionPosition, totalOptions, standbyButton.getHeading(), eVar.l(), standbyButton.getBtnText()), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.h
            public final Object invoke() {
                return OrionFlexModsModifyExperienceComposeUIModelFactory.getStandByContentConfig$lambda$3(this.a, currentOptionPosition, modificationExperience, navData, facilityInfo, standByWait);
            }
        }, standbyButton.getBtnText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStandByContentConfig$lambda$3(OrionFlexModsModifyExperienceComposeUIModelFactory orionFlexModsModifyExperienceComposeUIModelFactory, int i, OrionModificationExperience orionModificationExperience, OrionFlexModsModifyExperienceNavData orionFlexModsModifyExperienceNavData, OrionFacilityInfo orionFacilityInfo, OrionStandbyWait orionStandbyWait) {
        LocalTime nextAvailableTime;
        orionFlexModsModifyExperienceComposeUIModelFactory.suborder = Integer.valueOf(i + 1);
        OrionFlex flexProduct = orionModificationExperience.getFlexProduct();
        if (flexProduct != null && (nextAvailableTime = flexProduct.getNextAvailableTime()) != null) {
            orionFlexModsModifyExperienceComposeUIModelFactory.onViewDetailsCtaSelected(orionFlexModsModifyExperienceNavData, nextAvailableTime, orionFacilityInfo, orionModificationExperience, orionStandbyWait);
        }
        return Unit.INSTANCE;
    }

    private final String getValidDateWithTodayText(OrionFlexModsModifyExperienceFragmentViewModel.PlanBookedTime bookedTime, String todayLabel) {
        LocalDate localDate;
        String str;
        LocalDateTime startDateTime = bookedTime.getStartDateTime();
        if (startDateTime == null || (localDate = startDateTime.toLocalDate()) == null) {
            LocalDateTime endDateTime = bookedTime.getEndDateTime();
            localDate = endDateTime != null ? endDateTime.toLocalDate() : null;
        }
        if (localDate == null) {
            return "";
        }
        if (Intrinsics.areEqual(TimeExtensionsKt.toLocalDate(this.time), localDate)) {
            str = todayLabel + ", " + localDate.format(DateTimeFormatter.ofPattern("MMM dd"));
        } else {
            str = localDate.format(DateTimeFormatter.ofPattern("MMM dd"));
        }
        return str == null ? "" : str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onExperienceCardClicked(OrionFacilityInfo facilityInfo, OrionModificationExperience experience, LocalTime timeSelected) throws NoWhenBranchMatchedException {
        String str;
        String str2;
        String str3;
        boolean z;
        String name;
        List<OrionModificationExperience> list = this.modificationExperiencesList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
            list = null;
        }
        int iIndexOf = list.indexOf(experience) + 1;
        String str4 = "N";
        if (this.preferredExperiencesList.contains(experience)) {
            str2 = OrionFlexModsModifyExperienceAnalyticsConstants.MY_TOP_PICKS;
            z = true;
            str3 = "N";
        } else {
            if (this.otherExperiencesList.contains(experience)) {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.MORE_EXPERIENCES;
            } else {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.SELECT_A_NEW_TIME;
                str4 = "Y";
            }
            str2 = str;
            str3 = str4;
            z = false;
        }
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (standbyWait != null) {
            OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper = this.analyticsHelper;
            Integer num = this.suborder;
            int iIntValue = num != null ? num.intValue() : 0;
            int size = this.guestIds.size();
            MAFacility.MAThemePark mAThemePark = this.themePark;
            if (mAThemePark == null || (name = mAThemePark.getName()) == null) {
                name = "";
            }
            orionFlexModsModifyExperienceAnalyticsHelper.trackActionExperienceHeaderClicked(experience, size, facilityInfo, standbyWait, name, timeSelected, iIndexOf, iIntValue, str2, str3, z);
        }
        this.suborder = 0;
        this.navOutputs.navigateToDetails(this.deepLinkFactory, facilityInfo);
    }

    private final void onNewExperienceSelected(OrionFlexModsModifyExperienceNavData navData, String selectedExperienceId, LocalTime timeSelected, OrionFacilityInfo facilityInfo, OrionFlexModificationType modificationType, String originalPlanId, String currentExperienceImageUrl, OrionModificationExperience modificationExperience, OrionModificationExperience currentExperience) {
        String str;
        String str2;
        String str3;
        boolean z;
        String name;
        List<OrionModificationExperience> list = this.modificationExperiencesList;
        List<OrionModificationExperience> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
            list = null;
        }
        int iIndexOf = list.indexOf(modificationExperience) + 1;
        String str4 = "N";
        if (this.preferredExperiencesList.contains(modificationExperience)) {
            str2 = OrionFlexModsModifyExperienceAnalyticsConstants.MY_TOP_PICKS;
            z = true;
            str3 = "N";
        } else {
            if (this.otherExperiencesList.contains(modificationExperience)) {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.MORE_EXPERIENCES;
            } else {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.SELECT_A_NEW_TIME;
                str4 = "Y";
            }
            str2 = str;
            str3 = str4;
            z = false;
        }
        List<OrionModificationExperience> list3 = this.modificationExperiencesList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
        } else {
            list2 = list3;
        }
        list2.clear();
        this.preferredExperiencesList.clear();
        this.otherExperiencesList.clear();
        OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper = this.analyticsHelper;
        Integer num = this.suborder;
        int iIntValue = num != null ? num.intValue() : 0;
        MAFacility.MAThemePark mAThemePark = this.themePark;
        if (mAThemePark == null || (name = mAThemePark.getName()) == null) {
            name = "";
        }
        orionFlexModsModifyExperienceAnalyticsHelper.trackActionModFlexNewExperienceCtaClick(currentExperience, modificationExperience, navData, modificationType, name, timeSelected, this.guestIds.size(), iIndexOf, iIntValue, str2, this.startDateTime, str3, z);
        this.suborder = 0;
        OrionFlex flexProduct = modificationExperience.getFlexProduct();
        if (flexProduct != null) {
            this.navOutputs.newExperienceSelected(selectedExperienceId, navData.getGuestIds(), timeSelected, modificationType, facilityInfo, new OrionFlexModsReviewDetailsNavData.OrionFlexOriginalPlanData(originalPlanId, navData.getFacilityInfo().getDbId(), currentExperienceImageUrl), flexProduct, navData.getShowCloseIcon());
        }
    }

    private final void onViewDetailsCtaSelected(OrionFlexModsModifyExperienceNavData navData, LocalTime timeSelected, OrionFacilityInfo facilityInfo, OrionModificationExperience modificationExperience, OrionStandbyWait standByWait) {
        String str;
        String str2;
        String str3;
        boolean z;
        String name;
        List<OrionModificationExperience> list = this.modificationExperiencesList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
            list = null;
        }
        int iIndexOf = list.indexOf(modificationExperience) + 1;
        String str4 = "N";
        if (this.preferredExperiencesList.contains(modificationExperience)) {
            str2 = OrionFlexModsModifyExperienceAnalyticsConstants.MY_TOP_PICKS;
            z = true;
            str3 = "N";
        } else {
            if (this.otherExperiencesList.contains(modificationExperience)) {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.MORE_EXPERIENCES;
            } else {
                str = OrionFlexModsModifyExperienceAnalyticsConstants.SELECT_A_NEW_TIME;
                str4 = "Y";
            }
            str2 = str;
            str3 = str4;
            z = false;
        }
        OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper = this.analyticsHelper;
        Integer num = this.suborder;
        int iIntValue = num != null ? num.intValue() : 0;
        MAFacility.MAThemePark mAThemePark = this.themePark;
        if (mAThemePark == null || (name = mAThemePark.getName()) == null) {
            name = "";
        }
        orionFlexModsModifyExperienceAnalyticsHelper.trackActionModFlexViewDetailsCtaClick(standByWait, modificationExperience, navData, name, timeSelected, this.guestIds.size(), iIndexOf, iIntValue, str2, this.startDateTime, str3, z);
        this.suborder = 0;
        this.navOutputs.navigateToStandByDetails(this.deepLinkFactory, standByWait, facilityInfo);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x01e5  */
    @NotNull
    public final OrionFlexModsModifyExperienceFragmentViewModel.UiState getComposeUiModel(@Nullable MAFacility.MAThemePark themePark, @NotNull OrionModificationExperiences modificationExperiences, @NotNull OrionFlexModsModifyExperienceFragmentViewModel.PlanBookedTime bookedTime, @NotNull OrionFlexModsModifyExperienceScreenContent screenContent, @NotNull OrionFlexModsModifyExperienceNavData navData, @NotNull String originalPlanId, @NotNull List<String> guestIds) {
        String text;
        OrionTextWithIcon orionTextWithIcon;
        TextWithAccessibility text2;
        Intrinsics.checkNotNullParameter(modificationExperiences, "modificationExperiences");
        Intrinsics.checkNotNullParameter(bookedTime, "bookedTime");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(navData, "navData");
        Intrinsics.checkNotNullParameter(originalPlanId, "originalPlanId");
        Intrinsics.checkNotNullParameter(guestIds, OrionDeepLinkConstants.GUEST_IDS_KEY);
        this.modificationExperiencesList = new ArrayList();
        List preferredExperiences = modificationExperiences.getPreferredExperiences();
        Intrinsics.checkNotNull(preferredExperiences, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience>");
        this.preferredExperiencesList = TypeIntrinsics.asMutableList(preferredExperiences);
        List experiences = modificationExperiences.getExperiences();
        Intrinsics.checkNotNull(experiences, "null cannot be cast to non-null type kotlin.collections.MutableList<com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionModificationExperience>");
        this.otherExperiencesList = TypeIntrinsics.asMutableList(experiences);
        OrionModificationExperience currentExperience = modificationExperiences.getCurrentExperience();
        if (currentExperience != null) {
            List<OrionModificationExperience> list = this.modificationExperiencesList;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
                list = null;
            }
            list.add(currentExperience);
        }
        List<OrionModificationExperience> list2 = this.modificationExperiencesList;
        if (list2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
            list2 = null;
        }
        list2.addAll(this.preferredExperiencesList);
        List<OrionModificationExperience> list3 = this.modificationExperiencesList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("modificationExperiencesList");
            list3 = null;
        }
        list3.addAll(this.otherExperiencesList);
        OrionModificationExperience currentExperience2 = modificationExperiences.getCurrentExperience();
        if (currentExperience2 == null) {
            return new OrionFlexModsModifyExperienceFragmentViewModel.UiState.Error(OrionErrors.UnableToDisplay.INSTANCE, null, 2, null);
        }
        this.themePark = themePark;
        this.startDateTime = bookedTime.getStartDateTime();
        this.guestIds = guestIds;
        OrionFlexModsModifyExperienceScreenContent.FlexEntitlementOfferGroupContent experiences2 = screenContent.getEntitlementOfferGroupsContent().getExperiences();
        OrionModifyExperienceHeaders orionModifyExperienceHeaders = new OrionModifyExperienceHeaders(screenContent.getModifyTimeSectionHeader(), screenContent.getModifyExperienceSectionHeader(), experiences2.getUnavailableSectionHeader());
        OrionModifyExperienceSubHeaders orionModifyExperienceSubHeaders = new OrionModifyExperienceSubHeaders(experiences2.getPreferredSectionHeader(), experiences2.getMoreSectionHeader());
        final OrionModificationExperience orionModificationExperience = currentExperience2;
        OrionModifyExperienceCardDataConfig orionModifyExperienceCardDataConfig = new OrionModifyExperienceCardDataConfig(new OrionExperienceDetailsContentConfiguration(new MAImageAssetType.MAImageUrl(currentExperience2.getImageUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), currentExperience2.getName(), new TextWithAccessibility(getValidDateWithTodayText(bookedTime, screenContent.getOperationalDateToday()), (String) null, 2, (DefaultConstructorMarker) null), (g3) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 8, (DefaultConstructorMarker) null), (OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetInfo) null, (TextWithAccessibility) null, new OrionModifyExperienceCardDataConfig.OrionBookedTimeAssetWithText(this.assetColorHelper.getPeptasiaIconWithColor(screenContent.getExistingEntitlementContent().getAssetType(), R.color.orion_booked_experience_checkmark_icon_color), screenContent.getExistingEntitlementText(bookedTime.getStartDateTime(), bookedTime.getEndDateTime())), (OrionExperienceStandByContentConfiguration) null, getFlexContentConfiguration(orionModificationExperience, screenContent, navData, currentExperience2, originalPlanId, OrionFlexModificationType.TIME, 1, 1), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.g
            public final Object invoke() {
                return OrionFlexModsModifyExperienceComposeUIModelFactory.getComposeUiModel$lambda$1(this.a, orionModificationExperience);
            }
        }, 6, (DefaultConstructorMarker) null);
        List preferredExperiences2 = modificationExperiences.getPreferredExperiences();
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredExperiences2, 10));
        Iterator it = preferredExperiences2.iterator();
        while (it.hasNext()) {
            OrionModificationExperience orionModificationExperience2 = orionModificationExperience;
            arrayList.add(getExperienceDataConfig$default(this, (OrionModificationExperience) it.next(), screenContent, navData, orionModificationExperience2, originalPlanId, OrionFlexModificationType.EXPERIENCE, null, 64, null));
            orionModificationExperience = orionModificationExperience2;
            i = i;
        }
        OrionModificationExperience orionModificationExperience3 = orionModificationExperience;
        int i2 = i;
        List<OrionModificationExperience> experiences3 = modificationExperiences.getExperiences();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(experiences3, i2));
        for (OrionModificationExperience orionModificationExperience4 : experiences3) {
            OrionStandbyWait standbyWait = orionModificationExperience4.getStandbyWait();
            if (standbyWait != null) {
                OrionStandbyTypeResolver.OrionStandbyType standbyState = this.standbyTypeResolver.getStandbyState(standbyWait);
                if (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) {
                    OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime standbyWaitTime = (OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) standbyState;
                    if (standbyWaitTime.getUnavailableReason() != OrionStandbyUnavailableReason.TEMPORARILY_DOWN || (orionTextWithIcon = (OrionTextWithIcon) screenContent.getClosedExperienceStates().get(standbyWaitTime.getUnavailableReason().name())) == null || (text2 = orionTextWithIcon.getText()) == null) {
                        text = null;
                    } else {
                        text = text2.getText();
                    }
                } else {
                    text = null;
                }
            } else {
                text = null;
            }
            arrayList2.add(getExperienceDataConfig(orionModificationExperience4, screenContent, navData, orionModificationExperience3, originalPlanId, OrionFlexModificationType.EXPERIENCE, text != null ? new TextWithAccessibility(text, (String) null, 2, (DefaultConstructorMarker) null) : null));
        }
        boolean z = !navData.getOnboardedGuestIds().isEmpty();
        List closedExperiences = modificationExperiences.getClosedExperiences();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(closedExperiences, i2));
        Iterator it2 = closedExperiences.iterator();
        while (it2.hasNext()) {
            arrayList3.add(getClosedExperienceDataConfig((OrionModificationExperience) it2.next(), screenContent));
        }
        return new OrionFlexModsModifyExperienceFragmentViewModel.UiState.ExperiencesRetrieved(orionModifyExperienceHeaders, orionModifyExperienceSubHeaders, orionModifyExperienceCardDataConfig, arrayList, arrayList2, arrayList3, z, screenContent.getLegalDisclaimer(), false, 256, null);
    }
}
