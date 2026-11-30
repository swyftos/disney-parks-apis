package com.disney.wdpro.ma.orion.ui.experiences.dining;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.tipboard.OrionTipBoardScreenContent;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionClosedFacility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperience;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionDiningExperiences;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.OrionClosedExperienceToComposeUiModelMapper;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionGenieNoExperiencesDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionLegalDisclaimerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.OrionTipBoardSectionHeaderDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.analytics.OrionExperienceAnalyticsHelper;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.TimeExtensionsKt;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickyHeaderDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MAStickyHeaderViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.configs.MAContainerConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J@\u0010-\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0086\u0002¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00106¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperiencesToDiffUtilAdapterItemsMapper;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper;", "experienceMapper", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionClosedExperienceToComposeUiModelMapper;", "closedExperienceToModelMapper", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "deepLinkFactory", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "screenNavigationHelper", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "orionExperienceAnalyticsHelper", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "stickyHeaderFactory", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper;Lcom/disney/wdpro/ma/orion/ui/experiences/OrionClosedExperienceToComposeUiModelMapper;Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;Lcom/disney/wdpro/commons/x;)V", "", "parkId", "", "navigateToEditPreferences", "(Ljava/lang/String;)V", "title", "Landroid/graphics/drawable/Drawable;", "background", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "getMAStickySectionTitleViewType", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;)Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MAStickyHeaderDelegateAdapter$MAStickyHeaderViewType;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "park", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;", "orionExperiences", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;", "screenContent", "", "experiencesExist", "", "partySize", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "invoke", "(Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionDiningExperiences;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/tipboard/OrionTipBoardScreenContent;ZLjava/lang/Integer;)Ljava/util/List;", "Landroid/content/Context;", "Lcom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperienceToComposeUiModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/OrionClosedExperienceToComposeUiModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/common/deeplinks/OrionExternalDeepLinkFactory;", "Lcom/disney/wdpro/ma/orion/ui/common/ScreenNavigationHelper;", "Lcom/disney/wdpro/ma/orion/ui/experiences/analytics/OrionExperienceAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MAStickyHeaderViewTypeFactory;", "Lcom/disney/wdpro/commons/x;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiningExperiencesToDiffUtilAdapterItemsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiningExperiencesToDiffUtilAdapterItemsMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperiencesToDiffUtilAdapterItemsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,189:1\n1573#2:190\n1604#2,4:191\n1573#2:195\n1604#2,4:196\n1563#2:200\n1634#2,3:201\n*S KotlinDebug\n*F\n+ 1 OrionDiningExperiencesToDiffUtilAdapterItemsMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/dining/OrionDiningExperiencesToDiffUtilAdapterItemsMapper\n*L\n72#1:190\n72#1:191,4\n129#1:195\n129#1:196,4\n149#1:200\n149#1:201,3\n*E\n"})
public final class OrionDiningExperiencesToDiffUtilAdapterItemsMapper {
    public static final int $stable = 8;

    @NotNull
    private final OrionClosedExperienceToComposeUiModelMapper closedExperienceToModelMapper;

    @NotNull
    private final Context context;

    @NotNull
    private final OrionExternalDeepLinkFactory deepLinkFactory;

    @NotNull
    private final OrionDiningExperienceToComposeUiModelMapper experienceMapper;

    @NotNull
    private final OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper;

    @NotNull
    private final ScreenNavigationHelper screenNavigationHelper;

    @NotNull
    private final MAStickyHeaderViewTypeFactory stickyHeaderFactory;

    @NotNull
    private final x time;

    @Inject
    public OrionDiningExperiencesToDiffUtilAdapterItemsMapper(@NotNull Context context, @NotNull OrionDiningExperienceToComposeUiModelMapper orionDiningExperienceToComposeUiModelMapper, @NotNull OrionClosedExperienceToComposeUiModelMapper orionClosedExperienceToComposeUiModelMapper, @NotNull OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull OrionExperienceAnalyticsHelper orionExperienceAnalyticsHelper, @NotNull MAStickyHeaderViewTypeFactory mAStickyHeaderViewTypeFactory, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orionDiningExperienceToComposeUiModelMapper, "experienceMapper");
        Intrinsics.checkNotNullParameter(orionClosedExperienceToComposeUiModelMapper, "closedExperienceToModelMapper");
        Intrinsics.checkNotNullParameter(orionExternalDeepLinkFactory, "deepLinkFactory");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "screenNavigationHelper");
        Intrinsics.checkNotNullParameter(orionExperienceAnalyticsHelper, "orionExperienceAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAStickyHeaderViewTypeFactory, "stickyHeaderFactory");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.context = context;
        this.experienceMapper = orionDiningExperienceToComposeUiModelMapper;
        this.closedExperienceToModelMapper = orionClosedExperienceToComposeUiModelMapper;
        this.deepLinkFactory = orionExternalDeepLinkFactory;
        this.screenNavigationHelper = screenNavigationHelper;
        this.orionExperienceAnalyticsHelper = orionExperienceAnalyticsHelper;
        this.stickyHeaderFactory = mAStickyHeaderViewTypeFactory;
        this.time = xVar;
    }

    private final MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getMAStickySectionTitleViewType(String title, Drawable background, MACtaConfig ctaConfig) {
        return MAStickyHeaderViewTypeFactory.getStickyHeader$default(this.stickyHeaderFactory, title, R.style.OrionDiningExperiencesStyle, true, true, 0, background, ctaConfig, 0, (MAPadding) null, (MAAccessibleViewType) null, 912, (Object) null);
    }

    static /* synthetic */ MAStickyHeaderDelegateAdapter.MAStickyHeaderViewType getMAStickySectionTitleViewType$default(OrionDiningExperiencesToDiffUtilAdapterItemsMapper orionDiningExperiencesToDiffUtilAdapterItemsMapper, String str, Drawable drawable, MACtaConfig mACtaConfig, int i, Object obj) {
        if ((i & 4) != 0) {
            mACtaConfig = null;
        }
        return orionDiningExperiencesToDiffUtilAdapterItemsMapper.getMAStickySectionTitleViewType(str, drawable, mACtaConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(OrionDiningExperiencesToDiffUtilAdapterItemsMapper orionDiningExperiencesToDiffUtilAdapterItemsMapper, OrionParkUiModel orionParkUiModel) {
        orionDiningExperiencesToDiffUtilAdapterItemsMapper.navigateToEditPreferences(orionParkUiModel.getParkId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3(OrionDiningExperiencesToDiffUtilAdapterItemsMapper orionDiningExperiencesToDiffUtilAdapterItemsMapper, OrionParkUiModel orionParkUiModel) {
        orionDiningExperiencesToDiffUtilAdapterItemsMapper.navigateToEditPreferences(orionParkUiModel.getParkId());
        return Unit.INSTANCE;
    }

    private final void navigateToEditPreferences(String parkId) {
        this.orionExperienceAnalyticsHelper.trackStateEditPreferencesPressed();
        com.disney.wdpro.aligator.c navigator = this.screenNavigationHelper.getNavigator();
        if (navigator != null) {
            navigator.o(this.deepLinkFactory.getNavigationEntry(new OrionExternalDeepLinkFactory.OrionDeepLinkConfig.OnboardingPreferences(parkId)));
        }
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> invoke(@NotNull OrionParkUiModel park, @NotNull OrionDiningExperiences orionExperiences, @NotNull OrionTipBoardScreenContent screenContent, boolean experiencesExist, @Nullable Integer partySize) {
        MAColorType sectionHeaderBackgroundColor;
        Result colorInt;
        final OrionParkUiModel orionParkUiModel = park;
        OrionTipBoardScreenContent orionTipBoardScreenContent = screenContent;
        Intrinsics.checkNotNullParameter(orionParkUiModel, "park");
        Intrinsics.checkNotNullParameter(orionExperiences, "orionExperiences");
        Intrinsics.checkNotNullParameter(orionTipBoardScreenContent, "screenContent");
        ArrayList arrayList = new ArrayList();
        OrionTipBoardScreenContent.ParksThemeConfigContent parksThemeConfigContent = (OrionTipBoardScreenContent.ParksThemeConfigContent) orionTipBoardScreenContent.getParksThemeConfig().get(orionParkUiModel.getParkId());
        ColorDrawable colorDrawable = (parksThemeConfigContent == null || (sectionHeaderBackgroundColor = parksThemeConfigContent.getSectionHeaderBackgroundColor()) == null || (colorInt = sectionHeaderBackgroundColor.toColorInt(this.context)) == null) ? null : new ColorDrawable(((Number) ResultKt.successOr(colorInt, -1)).intValue());
        if (!experiencesExist) {
            return CollectionsKt.listOf(new OrionGenieNoExperiencesDelegateAdapter.Model(new MATextStyleConfig(orionTipBoardScreenContent.getNoExperiencesAvailableInfo(), R.style.OrionNoExperiencesAvailableCopy, (Integer) null, 4, (DefaultConstructorMarker) null), 0, null, 6, null));
        }
        List preferredDining = orionExperiences.getPreferredDining();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(preferredDining, 10));
        int i = 0;
        int i2 = 0;
        for (Object obj : preferredDining) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(this.experienceMapper.invoke((OrionDiningExperience) obj, orionTipBoardScreenContent, orionParkUiModel, true, i3, orionTipBoardScreenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText(), partySize));
            orionTipBoardScreenContent = screenContent;
            i2 = i3;
        }
        if (orionParkUiModel.isOnboarded() && experiencesExist) {
            if (arrayList2.isEmpty()) {
                this.orionExperienceAnalyticsHelper.trackActionTopPicksUnavailable(orionParkUiModel.getParkName(), TimeExtensionsKt.toLocalDate(this.time), screenContent.getNoPreferredExperiences().getText());
                arrayList.add(new OrionGenieNoExperiencesDelegateAdapter.Model(new MATextStyleConfig(screenContent.getNoPreferredExperiences(), R.style.OrionNoExperiencesAvailableCopy, 2), this.context.getResources().getDimensionPixelSize(R.dimen.orion_heavy_divider_8dp), new MACtaConfig(screenContent.getEditSelections(), R.style.TWDCFont_Heavy_B3, false, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.h
                    public final Object invoke() {
                        return OrionDiningExperiencesToDiffUtilAdapterItemsMapper.invoke$lambda$3(this.a, orionParkUiModel);
                    }
                }, 4, (DefaultConstructorMarker) null)));
            } else {
                arrayList.add(new OrionTipBoardSectionHeaderDelegateAdapter.Model(new MAContainerConfig(new MADimensionToPixelTransformer(), new MAPadding(new MADimensionSpec.MADimensionInDp(0.0f), new MADimensionSpec.MADimensionInDp(0.0f), new MADimensionSpec.MADimensionInDp(0.0f), new MADimensionSpec.MADimensionInDp(0.0f)), "", 2, true, colorDrawable == null ? new ColorDrawable(-1) : colorDrawable), new com.disney.wdpro.ma.view_commons.MATextStyleConfig(new TextWithAccessibility(screenContent.getEntitlementOfferGroupsContent().getDining().getPreferredSectionHeader().getText(), (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R.style.OrionExperiencesStyle), (com.disney.wdpro.ma.view_commons.MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MACtaConfig(screenContent.getEditSelections(), R.style.TWDCFont_Heavy_B3_HyperionBlue700, false, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.experiences.dining.g
                    public final Object invoke() {
                        return OrionDiningExperiencesToDiffUtilAdapterItemsMapper.invoke$lambda$2(this.a, orionParkUiModel);
                    }
                }, 4, (DefaultConstructorMarker) null), 0, null, 24, null));
                CollectionsKt.addAll(arrayList, arrayList2);
            }
        }
        List availableDining = orionExperiences.getAvailableDining();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(availableDining, 10));
        for (Object obj2 : availableDining) {
            int i4 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList3.add(this.experienceMapper.invoke((OrionDiningExperience) obj2, screenContent, orionParkUiModel, false, arrayList2.size() + 1 + i, screenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText(), partySize));
            orionParkUiModel = park;
            i = i4;
        }
        if (!arrayList3.isEmpty()) {
            if (park.isOnboarded()) {
                arrayList.add(getMAStickySectionTitleViewType(screenContent.getEntitlementOfferGroupsContent().getDining().getMoreSectionHeader().getText(), colorDrawable, null));
            }
            CollectionsKt.addAll(arrayList, arrayList3);
        }
        List closedDining = orionExperiences.getClosedDining();
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(closedDining, 10));
        Iterator it = closedDining.iterator();
        while (it.hasNext()) {
            arrayList4.add(this.closedExperienceToModelMapper.invoke((OrionClosedFacility) it.next(), screenContent));
        }
        if (!arrayList4.isEmpty()) {
            arrayList.add(getMAStickySectionTitleViewType(screenContent.getEntitlementOfferGroupsContent().getDining().getUnavailableSectionHeader().getText(), colorDrawable, null));
            CollectionsKt.addAll(arrayList, arrayList4);
        }
        arrayList.add(new OrionLegalDisclaimerDelegateAdapter.Model(screenContent.getLegalDisclaimer()));
        return arrayList;
    }
}
