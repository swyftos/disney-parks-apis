package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.compose.ui.R;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionActionItemConfigurationModel;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionExperienceHeaderDetailsContentConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.OrionTipBoardExperienceCardDataConfig;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiencesKt;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyUnavailableReason;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionStandbyWait;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.Showtimes;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.analytics.helpers.OrionGlobalCtaAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardExperienceComposeDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelEAActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelFlexActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelStandbyActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.vq.OrionExperienceToComposeUIModelVQActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.NavigateToExperienceDetailsData;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import j3.g3;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\"\u001a\u00020!2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b\"\u0010#J=\u0010*\u001a\b\u0012\u0004\u0012\u00020$0)2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010&\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010$2\b\u0010(\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020!2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105JZ\u0010=\u001a\u0012\u0012\u0004\u0012\u00020;0:j\b\u0012\u0004\u0012\u00020;`<2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00107\u001a\u0002062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\b\u00109\u001a\u0004\u0018\u000108H\u0086\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010AR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010BR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010DR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010FR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010G¨\u0006H"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceToComposeUiModelMapper;", "", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "standbyTypeResolver", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper;", "standbyActionViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionExperienceToComposeUIModelVQActionViewHelper;", "vqActionViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper;", "eaActionViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper;", "flexActionViewHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "orionExperiencesNavOutputs", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "brcTitleMapper", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "facilityConsumableDataSource", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionExperienceToComposeUIModelVQActionViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;)V", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;", "experience", "", "currentExperienceIndex", "", "section", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "facilityInfo", "moduleTitle", "", "detailClick", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Ljava/lang/String;)V", "Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;", "standByActionView", "virtualQueueActionView", "expeditedAccess", "flex", "", "getActionItemsList", "(Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;Lcom/disney/wdpro/ma/orion/compose/ui/tipboard/OrionActionItemConfigurationModel;)Ljava/util/List;", "getActionItemsCount", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;)I", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "vq", "navigateToVirtualQueue", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;)V", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;", "showtimesContent", "getSecondaryHeader", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent$OrionNextShowOfferContent;)Ljava/lang/String;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;", "flexSelectionNavigation", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/OrionTipBoardExperienceComposeDelegateAdapter$OrionTipBoardExperienceComposeDelegateAdapterModel;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperience;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;ILjava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExperiences$FlexSelectionNavigationState;)Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionStandbyTypeResolver;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelStandbyActionViewHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/vq/OrionExperienceToComposeUIModelVQActionViewHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelEAActionViewHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/helper/OrionExperienceToComposeUIModelFlexActionViewHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/navigation/OrionExperiencesNavOutputs;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionFlexExperienceToBrcTitleMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/OrionFacilityConsumableDataSource;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionExperienceToComposeUiModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionExperienceToComposeUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceToComposeUiModelMapper\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 5 Result.kt\ncom/disney/wdpro/ma/support/core/result/ResultKt\n*L\n1#1,346:1\n463#2:347\n413#2:348\n1252#3,4:349\n27#4,5:353\n62#5,2:358\n71#5,2:360\n*S KotlinDebug\n*F\n+ 1 OrionExperienceToComposeUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionExperienceToComposeUiModelMapper\n*L\n72#1:347\n72#1:348\n72#1:349,4\n116#1:353,5\n136#1:358,2\n139#1:360,2\n*E\n"})
public final class OrionExperienceToComposeUiModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final OrionFlexExperienceToBrcTitleMapper brcTitleMapper;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final OrionExperienceToComposeUIModelEAActionViewHelper eaActionViewHelper;

    @NotNull
    private final OrionFacilityConsumableDataSource facilityConsumableDataSource;

    @NotNull
    private final OrionExperienceToComposeUIModelFlexActionViewHelper flexActionViewHelper;

    @NotNull
    private final OrionExperiencesNavOutputs orionExperiencesNavOutputs;

    @NotNull
    private final OrionExperienceToComposeUIModelStandbyActionViewHelper standbyActionViewHelper;

    @NotNull
    private final OrionStandbyTypeResolver standbyTypeResolver;

    @NotNull
    private final OrionExperienceToComposeUIModelVQActionViewHelper vqActionViewHelper;

    @Inject
    public OrionExperienceToComposeUiModelMapper(@NotNull OrionStandbyTypeResolver orionStandbyTypeResolver, @NotNull OrionExperienceToComposeUIModelStandbyActionViewHelper orionExperienceToComposeUIModelStandbyActionViewHelper, @NotNull OrionExperienceToComposeUIModelVQActionViewHelper orionExperienceToComposeUIModelVQActionViewHelper, @NotNull OrionExperienceToComposeUIModelEAActionViewHelper orionExperienceToComposeUIModelEAActionViewHelper, @NotNull OrionExperienceToComposeUIModelFlexActionViewHelper orionExperienceToComposeUIModelFlexActionViewHelper, @NotNull OrionExperiencesNavOutputs orionExperiencesNavOutputs, @NotNull com.disney.wdpro.analytics.o oVar, @NotNull OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper, @NotNull OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        Intrinsics.checkNotNullParameter(orionStandbyTypeResolver, "standbyTypeResolver");
        Intrinsics.checkNotNullParameter(orionExperienceToComposeUIModelStandbyActionViewHelper, "standbyActionViewHelper");
        Intrinsics.checkNotNullParameter(orionExperienceToComposeUIModelVQActionViewHelper, "vqActionViewHelper");
        Intrinsics.checkNotNullParameter(orionExperienceToComposeUIModelEAActionViewHelper, "eaActionViewHelper");
        Intrinsics.checkNotNullParameter(orionExperienceToComposeUIModelFlexActionViewHelper, "flexActionViewHelper");
        Intrinsics.checkNotNullParameter(orionExperiencesNavOutputs, "orionExperiencesNavOutputs");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(orionFlexExperienceToBrcTitleMapper, "brcTitleMapper");
        Intrinsics.checkNotNullParameter(orionFacilityConsumableDataSource, "facilityConsumableDataSource");
        this.standbyTypeResolver = orionStandbyTypeResolver;
        this.standbyActionViewHelper = orionExperienceToComposeUIModelStandbyActionViewHelper;
        this.vqActionViewHelper = orionExperienceToComposeUIModelVQActionViewHelper;
        this.eaActionViewHelper = orionExperienceToComposeUIModelEAActionViewHelper;
        this.flexActionViewHelper = orionExperienceToComposeUIModelFlexActionViewHelper;
        this.orionExperiencesNavOutputs = orionExperiencesNavOutputs;
        this.crashHelper = oVar;
        this.brcTitleMapper = orionFlexExperienceToBrcTitleMapper;
        this.facilityConsumableDataSource = orionFacilityConsumableDataSource;
    }

    private final void detailClick(OrionExperience experience, int currentExperienceIndex, String section, OrionParkUiModel park, OrionFacilityInfo facilityInfo, String moduleTitle) {
        this.facilityConsumableDataSource.put(facilityInfo);
        this.orionExperiencesNavOutputs.navigateToExperienceDetails(new NavigateToExperienceDetailsData(experience, currentExperienceIndex, section, park, facilityInfo, false, moduleTitle));
    }

    private final int getActionItemsCount(OrionExperience experience) {
        int i = experience.getStandbyWait() != null ? 1 : 0;
        if (experience.getVirtualQueue() != null) {
            i++;
        }
        if (experience.getExpeditedAccess() != null) {
            i++;
        }
        return experience.getFlexProduct() != null ? i + 1 : i;
    }

    private final List<OrionActionItemConfigurationModel> getActionItemsList(OrionActionItemConfigurationModel standByActionView, OrionActionItemConfigurationModel virtualQueueActionView, OrionActionItemConfigurationModel expeditedAccess, OrionActionItemConfigurationModel flex) {
        ArrayList arrayList = new ArrayList();
        if (standByActionView != null) {
            arrayList.add(standByActionView);
        }
        if (virtualQueueActionView != null) {
            arrayList.add(virtualQueueActionView);
        }
        if (expeditedAccess != null) {
            arrayList.add(expeditedAccess);
        }
        if (flex != null) {
            arrayList.add(flex);
        }
        return arrayList;
    }

    private final String getSecondaryHeader(OrionExperience experience, OrionTipBoardScreenContent.OrionNextShowOfferContent showtimesContent) {
        List additionalShowtimes;
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        Integer numValueOf = null;
        OrionStandbyTypeResolver.OrionStandbyType standbyState = standbyWait != null ? this.standbyTypeResolver.getStandbyState(standbyWait) : null;
        if (!(standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) && (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.NextShow)) {
            if (OrionExperiencesKt.isAvailable(experience) && experience.getShowtimes() != null) {
                Showtimes showtimes = experience.getShowtimes();
                if (showtimes != null && (additionalShowtimes = showtimes.getAdditionalShowtimes()) != null) {
                    numValueOf = Integer.valueOf(additionalShowtimes.size());
                }
                if (numValueOf != null && numValueOf.intValue() != 0) {
                    String str = ((LocalTime) showtimes.getAdditionalShowtimes().get(0)).format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT));
                    String str2 = showtimesContent.getSecondaryHeader() + OrionGlobalCtaAnalyticsHelper.EMPTY_SPACE + str;
                    if (showtimes.getAdditionalShowtimes().size() <= 1) {
                        return str2;
                    }
                    return ((Object) str2) + "…";
                }
                return showtimesContent.getSecondaryHeaderNegative();
            }
            return showtimesContent.getSecondaryHeaderNegative();
        }
        return experience.getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$8(OrionExperienceToComposeUiModelMapper orionExperienceToComposeUiModelMapper, OrionExperience orionExperience, int i, String str, OrionParkUiModel orionParkUiModel, OrionFacilityInfo orionFacilityInfo, String str2) {
        orionExperienceToComposeUiModelMapper.detailClick(orionExperience, i, str, orionParkUiModel, orionFacilityInfo, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToVirtualQueue(OrionVirtualQueue vq) {
        this.orionExperiencesNavOutputs.navigateToVirtualQueue(vq);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:25:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0149  */
    /* JADX WARN: Code duplicated, block: B:54:0x015c  */
    /* JADX WARN: Code duplicated, block: B:56:0x016d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0173  */
    /* JADX WARN: Code duplicated, block: B:59:0x0188  */
    /* JADX WARN: Code duplicated, block: B:61:0x018b  */
    /* JADX WARN: Code duplicated, block: B:64:0x0196  */
    /* JADX WARN: Code duplicated, block: B:66:0x019f  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x0210  */
    /* JADX WARN: Code duplicated, block: B:78:0x0255 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0257  */
    /* JADX WARN: Code duplicated, block: B:81:0x025a  */
    @NotNull
    public final Result<OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel> invoke(@NotNull final OrionExperience experience, @NotNull final OrionFacilityInfo facilityInfo, @NotNull OrionTipBoardScreenContent screenContent, @NotNull final OrionParkUiModel park, final int currentExperienceIndex, @NotNull final String section, @Nullable OrionExperiences.FlexSelectionNavigationState flexSelectionNavigation) throws NoWhenBranchMatchedException {
        String map;
        TextWithAccessibility textWithAccessibility;
        int i;
        OrionActionItemConfigurationModel orionActionItemConfigurationModel;
        OrionTipBoardScreenContent.OrionNextShowOfferContent orionNextShowOfferContent;
        com.disney.wdpro.analytics.o oVar;
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureVirtualQueueActionView;
        Exception e;
        Result.Success failure;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        OrionExpeditedAccess expeditedAccess;
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureEAActionView;
        int i4;
        OrionFlex flexProduct;
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureFlexActionView;
        String secondaryHeader;
        MAImageAssetType mAImageUrl;
        OrionFlex.OrionFlexPreexistingPlanData preexistingPlanData;
        LocalDateTime startDateTime;
        TextWithAccessibility text;
        OrionTextWithIcon orionTextWithIcon;
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        Intrinsics.checkNotNullParameter(screenContent, "screenContent");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(section, "section");
        OrionTipBoardScreenContent.OrionStandByOfferContent standByOffer = screenContent.getStandByOffer();
        OrionTipBoardScreenContent.OrionNextShowOfferContent nextShowOffer = screenContent.getNextShowOffer();
        int actionItemsCount = getActionItemsCount(experience);
        OrionStandbyWait standbyWait = experience.getStandbyWait();
        if (screenContent.isBRCBrandingDisplayed()) {
            OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper = this.brcTitleMapper;
            OrionFlex flexProduct2 = experience.getFlexProduct();
            Map tipBoardBrcContent = screenContent.getTipBoardBrcContent();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(tipBoardBrcContent.size()));
            for (Map.Entry entry : tipBoardBrcContent.entrySet()) {
                linkedHashMap.put(entry.getKey(), ((OrionTipBoardScreenContent.TipBoardBrcCommonContent) entry.getValue()).getTitle().getText());
            }
            map = orionFlexExperienceToBrcTitleMapper.map(flexProduct2, linkedHashMap);
        } else {
            map = "";
        }
        final String str = map;
        int i5 = 2;
        OrionActionItemConfigurationModel orionActionItemConfigurationModelConfigureStandByActionView = standbyWait != null ? this.standbyActionViewHelper.configureStandByActionView(standbyWait, facilityInfo, standByOffer, nextShowOffer, park.getParkName(), park.getOnboardedGuests().size(), 2, actionItemsCount, currentExperienceIndex, section, experience.getName(), 1, str) : null;
        OrionStandbyWait standbyWait2 = experience.getStandbyWait();
        if (standbyWait2 != null) {
            OrionStandbyTypeResolver.OrionStandbyType standbyState = this.standbyTypeResolver.getStandbyState(standbyWait2);
            if (standbyState instanceof OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) {
                OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime standbyWaitTime = (OrionStandbyTypeResolver.OrionStandbyType.StandbyWaitTime) standbyState;
                if (standbyWaitTime.getUnavailableReason() != OrionStandbyUnavailableReason.TEMPORARILY_DOWN || (orionTextWithIcon = (OrionTextWithIcon) screenContent.getClosedExperienceStates().get(standbyWaitTime.getUnavailableReason().name())) == null) {
                    text = null;
                } else {
                    text = orionTextWithIcon.getText();
                }
            } else {
                text = null;
            }
            textWithAccessibility = text;
        } else {
            textWithAccessibility = null;
        }
        if (orionActionItemConfigurationModelConfigureStandByActionView != null) {
            i5 = 3;
            i = 2;
        } else {
            i = 1;
        }
        int i6 = i5;
        OrionVirtualQueue virtualQueue = experience.getVirtualQueue();
        com.disney.wdpro.analytics.o oVar2 = this.crashHelper;
        if (virtualQueue != null) {
            try {
                orionActionItemConfigurationModel = orionActionItemConfigurationModelConfigureStandByActionView;
                orionNextShowOfferContent = nextShowOffer;
                oVar = oVar2;
                try {
                    orionActionItemConfigurationModelConfigureVirtualQueueActionView = this.vqActionViewHelper.configureVirtualQueueActionView(experience, virtualQueue, facilityInfo, screenContent, park, park.getOnboardedGuests().size(), currentExperienceIndex, i6, actionItemsCount, section, i, new OrionExperienceToComposeUiModelMapper$invoke$virtualQueueComposeActionViewResult$1$1$1(this));
                    actionItemsCount = actionItemsCount;
                } catch (Exception e2) {
                    e = e2;
                    actionItemsCount = actionItemsCount;
                    oVar.recordHandledException(e);
                    failure = new Result.Failure(e);
                    z = failure instanceof Result.Success;
                    if (z) {
                        i6++;
                        i++;
                    }
                    i2 = i6;
                    i3 = i;
                    z2 = failure instanceof Result.Failure;
                    if (z2) {
                        return new Result.Failure(new Exception(((Result.Failure) failure).getException()));
                    }
                    expeditedAccess = experience.getExpeditedAccess();
                    if (expeditedAccess != null) {
                        orionActionItemConfigurationModelConfigureEAActionView = this.eaActionViewHelper.configureEAActionView(expeditedAccess, facilityInfo, screenContent, park, i2, actionItemsCount, currentExperienceIndex, section, i3, experience, flexSelectionNavigation);
                    } else {
                        orionActionItemConfigurationModelConfigureEAActionView = null;
                    }
                    if (orionActionItemConfigurationModelConfigureEAActionView != null) {
                        i2++;
                        i3++;
                    }
                    i4 = i3;
                    flexProduct = experience.getFlexProduct();
                    if (flexProduct != null) {
                        OrionExperienceToComposeUIModelFlexActionViewHelper orionExperienceToComposeUIModelFlexActionViewHelper = this.flexActionViewHelper;
                        preexistingPlanData = flexProduct.getPreexistingPlanData();
                        if (preexistingPlanData != null) {
                            startDateTime = preexistingPlanData.getStartDateTime();
                        } else {
                            startDateTime = null;
                        }
                        orionActionItemConfigurationModelConfigureFlexActionView = orionExperienceToComposeUIModelFlexActionViewHelper.configureFlexActionView(flexProduct, facilityInfo, experience, screenContent, park, i2, currentExperienceIndex, actionItemsCount, section, i4, startDateTime, flexSelectionNavigation);
                    } else {
                        failure = failure;
                        z2 = z2;
                        orionActionItemConfigurationModelConfigureFlexActionView = null;
                    }
                    secondaryHeader = getSecondaryHeader(experience, orionNextShowOfferContent);
                    if (experience.getImageUrl().length() == 0) {
                        mAImageUrl = new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null);
                    } else {
                        mAImageUrl = new MAImageAssetType.MAImageUrl(experience.getImageUrl(), Integer.valueOf(R.drawable.ic_avatar_default_square), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
                    }
                    if (z) {
                        return new Result.Success(new OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel(new OrionTipBoardExperienceCardDataConfig(new OrionExperienceHeaderDetailsContentConfig(mAImageUrl, experience.getName(), secondaryHeader, textWithAccessibility, (g3) null, (g3) null, 48, (DefaultConstructorMarker) null), getActionItemsList(orionActionItemConfigurationModel, (OrionActionItemConfigurationModel) failure.getData(), orionActionItemConfigurationModelConfigureEAActionView, orionActionItemConfigurationModelConfigureFlexActionView), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.n
                            public final Object invoke() {
                                return OrionExperienceToComposeUiModelMapper.invoke$lambda$8(this.a, experience, currentExperienceIndex, section, park, facilityInfo, str);
                            }
                        }), facilityInfo));
                    }
                    if (z2) {
                        return failure;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            } catch (Exception e3) {
                e = e3;
                orionActionItemConfigurationModel = orionActionItemConfigurationModelConfigureStandByActionView;
                orionNextShowOfferContent = nextShowOffer;
                oVar = oVar2;
            }
        } else {
            orionActionItemConfigurationModel = orionActionItemConfigurationModelConfigureStandByActionView;
            orionNextShowOfferContent = nextShowOffer;
            oVar = oVar2;
            orionActionItemConfigurationModelConfigureVirtualQueueActionView = null;
        }
        try {
            failure = new Result.Success(orionActionItemConfigurationModelConfigureVirtualQueueActionView);
        } catch (Exception e4) {
            e = e4;
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        z = failure instanceof Result.Success;
        if (z) {
            i6++;
            i++;
        }
        i2 = i6;
        i3 = i;
        z2 = failure instanceof Result.Failure;
        if (z2) {
            return new Result.Failure(new Exception(((Result.Failure) failure).getException()));
        }
        expeditedAccess = experience.getExpeditedAccess();
        if (expeditedAccess != null) {
            orionActionItemConfigurationModelConfigureEAActionView = this.eaActionViewHelper.configureEAActionView(expeditedAccess, facilityInfo, screenContent, park, i2, actionItemsCount, currentExperienceIndex, section, i3, experience, flexSelectionNavigation);
        } else {
            orionActionItemConfigurationModelConfigureEAActionView = null;
        }
        if (orionActionItemConfigurationModelConfigureEAActionView != null) {
            i2++;
            i3++;
        }
        i4 = i3;
        flexProduct = experience.getFlexProduct();
        if (flexProduct != null) {
            OrionExperienceToComposeUIModelFlexActionViewHelper orionExperienceToComposeUIModelFlexActionViewHelper2 = this.flexActionViewHelper;
            preexistingPlanData = flexProduct.getPreexistingPlanData();
            if (preexistingPlanData != null) {
                startDateTime = preexistingPlanData.getStartDateTime();
            } else {
                startDateTime = null;
            }
            orionActionItemConfigurationModelConfigureFlexActionView = orionExperienceToComposeUIModelFlexActionViewHelper2.configureFlexActionView(flexProduct, facilityInfo, experience, screenContent, park, i2, currentExperienceIndex, actionItemsCount, section, i4, startDateTime, flexSelectionNavigation);
        } else {
            failure = failure;
            z2 = z2;
            orionActionItemConfigurationModelConfigureFlexActionView = null;
        }
        secondaryHeader = getSecondaryHeader(experience, orionNextShowOfferContent);
        if (experience.getImageUrl().length() == 0) {
            mAImageUrl = new MAImageAssetType.MAResourceImage(R.drawable.ic_avatar_default_square, (Float) null, 2, (DefaultConstructorMarker) null);
        } else {
            mAImageUrl = new MAImageAssetType.MAImageUrl(experience.getImageUrl(), Integer.valueOf(R.drawable.ic_avatar_default_square), (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null);
        }
        if (z) {
            return new Result.Success(new OrionTipBoardExperienceComposeDelegateAdapter.OrionTipBoardExperienceComposeDelegateAdapterModel(new OrionTipBoardExperienceCardDataConfig(new OrionExperienceHeaderDetailsContentConfig(mAImageUrl, experience.getName(), secondaryHeader, textWithAccessibility, (g3) null, (g3) null, 48, (DefaultConstructorMarker) null), getActionItemsList(orionActionItemConfigurationModel, (OrionActionItemConfigurationModel) failure.getData(), orionActionItemConfigurationModelConfigureEAActionView, orionActionItemConfigurationModelConfigureFlexActionView), new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.n
                public final Object invoke() {
                    return OrionExperienceToComposeUiModelMapper.invoke$lambda$8(this.a, experience, currentExperienceIndex, section, park, facilityInfo, str);
                }
            }), facilityInfo));
        }
        if (z2) {
            return failure;
        }
        throw new NoWhenBranchMatchedException();
    }
}
