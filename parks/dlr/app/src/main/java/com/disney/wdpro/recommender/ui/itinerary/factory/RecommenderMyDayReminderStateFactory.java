package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.recommender.cms.commons.validation.RecommenderValidateReminderTypeUseCase;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderDynamicDataKey;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGenieDayDynamicDataValue;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.cms.reminder_cards.RecommenderReminderCardContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.utils.RecommenderImageUtils;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderDayOfGpPurchaseReminderSection;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpPurchaseReminderSectionContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderGpReminderAnalyticsArguments;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPreArrivalGpPurchaseReminderSection;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0093\u0001\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\f*\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u001226\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00130\u00152\u001a\u0010\u001d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00130\u0015H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0081\u0001\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#26\u0010\u001a\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00130\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u001a\u0010\u001d\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u001c\u0010,\u001a\n +*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayReminderStateFactory;", "", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;", "validateReminderTypeUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;Lcom/disney/wdpro/analytics/o;Landroid/content/Context;)V", "", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent$CardState;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;", "reminderType", "Ljava/time/LocalDateTime;", "time", "Lkotlin/Function0;", "", "onRemoveActionTapped", "Lkotlin/Function2;", "Lkotlin/ParameterName;", ServicesConstants.NAME, "", "deeplink", "onGpReminderCardTapped", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent$GpPurchaseReminderCard;", "toCardWithContent", "(Ljava/util/List;Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection$ReminderType;Ljava/time/LocalDateTime;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommenderGenieDay", "Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;", "reminderContentData", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "transformReminderCard", "(Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lcom/disney/wdpro/recommender/cms/reminder_cards/RecommenderReminderCardContent;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderGpPurchaseReminderSectionContent;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/recommender/cms/commons/validation/RecommenderValidateReminderTypeUseCase;", "Lcom/disney/wdpro/analytics/o;", "kotlin.jvm.PlatformType", "appContext", "Landroid/content/Context;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayReminderStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayReminderStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayReminderStateFactory\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n27#2,2:126\n29#2,3:129\n1#3:128\n1563#4:132\n1634#4,3:133\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayReminderStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayReminderStateFactory\n*L\n50#1:126,2\n50#1:129,3\n98#1:132\n98#1:133,3\n*E\n"})
public final class RecommenderMyDayReminderStateFactory {
    public static final int $stable = 8;
    private final Context appContext;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderValidateReminderTypeUseCase validateReminderTypeUseCase;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderGeniePlusPurchaseReminderSection.ReminderType.values().length];
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.DAY_OF.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderGeniePlusPurchaseReminderSection.ReminderType.PRE_ARRIVAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderMyDayReminderStateFactory(@NotNull IDateTimeUtils iDateTimeUtils, @NotNull RecommenderValidateReminderTypeUseCase recommenderValidateReminderTypeUseCase, @NotNull o oVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(recommenderValidateReminderTypeUseCase, "validateReminderTypeUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(context, "context");
        this.dateTimeUtils = iDateTimeUtils;
        this.validateReminderTypeUseCase = recommenderValidateReminderTypeUseCase;
        this.crashHelper = oVar;
        this.appContext = context.getApplicationContext();
    }

    private final List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> toCardWithContent(List<RecommenderReminderCardContent.CardState> list, final RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType, LocalDateTime localDateTime, Function0<Unit> function0, final Function2<? super RecommenderGeniePlusPurchaseReminderSection.ReminderType, ? super String, Unit> function2, Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function3) {
        List<RecommenderReminderCardContent.CardState> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (final RecommenderReminderCardContent.CardState cardState : list2) {
            String imageUrl = RecommenderImageUtils.Companion.getImageUrl(cardState.getCardThumbnail(), this.appContext);
            RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CtaContent ctaContent = null;
            MAAssetType.MAImageAsset mAImageAsset = (imageUrl == null || imageUrl.length() == 0) ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(imageUrl, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
            RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CardTypeContent cardTypeContent = new RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CardTypeContent(cardState.getCardTypeIcon(), cardState.getCardTypeText());
            RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CardMenu cardMenu = new RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CardMenu("", function0);
            TextWithAccessibility cardHeader = cardState.getCardHeader();
            TextWithAccessibility cardTypeText = cardState.getCardTypeText();
            TextWithAccessibility description = cardState.getDescription(localDateTime != null ? this.dateTimeUtils.formatTo12hrTime(localDateTime) : null);
            RecommenderReminderCardContent.ReminderCardCTA cardCTA = cardState.getCardCTA();
            if (cardCTA != null) {
                ctaContent = new RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard.CtaContent(cardCTA.getTextWithAccessibility(), new Function0() { // from class: com.disney.wdpro.recommender.ui.itinerary.factory.a
                    public final Object invoke() {
                        return RecommenderMyDayReminderStateFactory.toCardWithContent$lambda$0$1$0(function2, reminderType, cardState);
                    }
                });
            }
            arrayList.add(new RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard(cardTypeContent, cardTypeText, cardMenu, cardHeader, description, mAImageAsset, ctaContent, function3, new RecommenderGpReminderAnalyticsArguments(cardState.getStatusKey(), localDateTime)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toCardWithContent$lambda$0$1$0(Function2 function2, RecommenderGeniePlusPurchaseReminderSection.ReminderType reminderType, RecommenderReminderCardContent.CardState cardState) {
        RecommenderReminderCardContent.ReminderCardCTA cardCTA = cardState.getCardCTA();
        Intrinsics.checkNotNull(cardCTA);
        function2.invoke(reminderType, cardCTA.getDeeplink());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final RecommenderGpPurchaseReminderSectionContent transformReminderCard(@NotNull RecommenderGenieDay recommenderGenieDay, @NotNull RecommenderReminderCardContent reminderContentData, @NotNull Function2<? super RecommenderGeniePlusPurchaseReminderSection.ReminderType, ? super String, Unit> onGpReminderCardTapped, @NotNull Function0<Unit> onRemoveActionTapped, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction) throws NoWhenBranchMatchedException {
        Result.Success failure;
        String value;
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
        Intrinsics.checkNotNullParameter(reminderContentData, "reminderContentData");
        Intrinsics.checkNotNullParameter(onGpReminderCardTapped, "onGpReminderCardTapped");
        Intrinsics.checkNotNullParameter(onRemoveActionTapped, "onRemoveActionTapped");
        Intrinsics.checkNotNullParameter(analyticsTrackAction, "analyticsTrackAction");
        o oVar = this.crashHelper;
        try {
            RecommenderGeniePlusPurchaseReminderSection geniePlusReminder = recommenderGenieDay.getGeniePlusReminder();
            Object recommenderDayOfGpPurchaseReminderSection = null;
            recommenderDayOfGpPurchaseReminderSection = null;
            recommenderDayOfGpPurchaseReminderSection = null;
            if (geniePlusReminder != null) {
                RecommenderReminderCardContent.HeaderState headerType = reminderContentData.getHeaderType();
                List<RecommenderReminderCardContent.CardState> cardTypes = reminderContentData.getCardTypes();
                RecommenderGenieDayDynamicDataValue recommenderGenieDayDynamicDataValue = (RecommenderGenieDayDynamicDataValue) recommenderGenieDay.getDynamicData().get(RecommenderDynamicDataKey.GENIE_PLUS_SALE_WINDOW_DATE_TIME);
                LocalDateTime localDateTime = (recommenderGenieDayDynamicDataValue == null || (value = recommenderGenieDayDynamicDataValue.getValue()) == null) ? null : LocalDateTime.parse(value);
                String toMonthDay = localDateTime != null ? this.dateTimeUtils.formatToMonthDay(localDateTime) : null;
                String to12hrTime = localDateTime != null ? this.dateTimeUtils.formatTo12hrTime(localDateTime) : null;
                List<RecommenderGpPurchaseReminderSectionContent.GpPurchaseReminderCard> cardWithContent = toCardWithContent(cardTypes, geniePlusReminder.getReminderType(), localDateTime, onRemoveActionTapped, onGpReminderCardTapped, analyticsTrackAction);
                int i = WhenMappings.$EnumSwitchMapping$0[geniePlusReminder.getReminderType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (this.validateReminderTypeUseCase.invoke(geniePlusReminder.getReminderType())) {
                        recommenderDayOfGpPurchaseReminderSection = new RecommenderPreArrivalGpPurchaseReminderSection(headerType != null ? new RecommenderPreArrivalGpPurchaseReminderSection.SectionHeaderContent(headerType.getTitle(to12hrTime, toMonthDay), headerType.getSubtitle(), headerType.getIcon()) : null, cardWithContent);
                    }
                } else if (this.validateReminderTypeUseCase.invoke(geniePlusReminder.getReminderType())) {
                    recommenderDayOfGpPurchaseReminderSection = new RecommenderDayOfGpPurchaseReminderSection(cardWithContent);
                }
            }
            failure = new Result.Success(recommenderDayOfGpPurchaseReminderSection);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            failure = new Result.Failure(e);
        }
        return (RecommenderGpPurchaseReminderSectionContent) ResultKt.getData(failure);
    }
}
