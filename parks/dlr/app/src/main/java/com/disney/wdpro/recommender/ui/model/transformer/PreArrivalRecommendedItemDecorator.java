package com.disney.wdpro.recommender.ui.model.transformer;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.cms.database.dto.model.MustDosGroupTypeData;
import com.disney.wdpro.recommender.core.model.UIRecommenderItem;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.utils.RecommenderItineraryUtils;
import com.disney.wdpro.recommender.core.viewmodels.OldOnboardingViewModel;
import com.disney.wdpro.recommender.ui.itinerary.ItineraryAdapter;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/model/transformer/PreArrivalRecommendedItemDecorator;", "Lcom/disney/wdpro/recommender/ui/model/transformer/UIRecommenderItemDecorator;", "itineraryAdapter", "Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;", "<init>", "(Lcom/disney/wdpro/recommender/ui/itinerary/ItineraryAdapter;)V", "transformerUtils", "Lcom/disney/wdpro/recommender/ui/model/transformer/UIRecommenderItemTransformerUtils;", "decorate", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/core/model/UIRecommenderItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUIRecommenderItemTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UIRecommenderItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/PreArrivalRecommendedItemDecorator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n827#2:202\n855#2,2:203\n*S KotlinDebug\n*F\n+ 1 UIRecommenderItemTransformer.kt\ncom/disney/wdpro/recommender/ui/model/transformer/PreArrivalRecommendedItemDecorator\n*L\n108#1:202\n108#1:203,2\n*E\n"})
public final class PreArrivalRecommendedItemDecorator implements UIRecommenderItemDecorator {
    public static final int $stable = 8;

    @NotNull
    private final ItineraryAdapter itineraryAdapter;

    @NotNull
    private final UIRecommenderItemTransformerUtils transformerUtils;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MustDosGroupTypeData.GroupTypeID.values().length];
            try {
                iArr[MustDosGroupTypeData.GroupTypeID.TSR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MustDosGroupTypeData.GroupTypeID.EEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PreArrivalRecommendedItemDecorator(@NotNull ItineraryAdapter itineraryAdapter) {
        Intrinsics.checkNotNullParameter(itineraryAdapter, "itineraryAdapter");
        this.itineraryAdapter = itineraryAdapter;
        this.transformerUtils = new UIRecommenderItemTransformerUtils(itineraryAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit decorate$lambda$0$0(PreArrivalRecommendedItemDecorator preArrivalRecommendedItemDecorator, UIRecommenderItem uIRecommenderItem) {
        OldOnboardingViewModel onboardingViewModel = preArrivalRecommendedItemDecorator.itineraryAdapter.getOnboardingViewModel();
        String facilityId = uIRecommenderItem.getFacilityId();
        String id = uIRecommenderItem.getId();
        Facility facility = uIRecommenderItem.getFacility();
        onboardingViewModel.addMustDo$recommender_lib_release(facilityId, id, facility != null ? facility.getAncestorThemeParkId() : null);
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.recommender.ui.model.transformer.UIRecommenderItemDecorator
    public void decorate(@NotNull final UIRecommenderItem item) {
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        ItineraryAdapter itineraryAdapter = this.itineraryAdapter;
        MustDosGroupTypeData mustDosGroupTypeData = RecommenderItineraryUtils.Companion.getMustDosGroupTypeData(item, itineraryAdapter.getRecommenderThemer());
        ArrayList arrayList = null;
        MustDosGroupTypeData.GroupTypeID id = mustDosGroupTypeData != null ? mustDosGroupTypeData.getId() : null;
        int i = id == null ? -1 : WhenMappings.$EnumSwitchMapping$0[id.ordinal()];
        if (i != 1) {
            if (i != 2) {
                this.transformerUtils.setAddToMustDoCTA(item);
            }
        } else if (this.transformerUtils.canCheckAvailabilityTSR()) {
            this.transformerUtils.setTSRCheckAvailabilityCTA(item);
        } else {
            item.setPrimaryCTALabel(itineraryAdapter.getRecommenderThemer().getString(MerlinStringType.ItineraryAddToMustDoCta));
            item.setPrimaryCTAAction(new Action.MethodCall(new Function0() { // from class: com.disney.wdpro.recommender.ui.model.transformer.b
                public final Object invoke() {
                    return PreArrivalRecommendedItemDecorator.decorate$lambda$0$0(this.a, item);
                }
            }));
        }
        List submenuTypes = item.getSubmenuTypes();
        if (submenuTypes != null) {
            arrayList = new ArrayList();
            for (Object obj : submenuTypes) {
                if (((SubMenuType) obj) != SubMenuType.CHANGE_RECOMMENDATION) {
                    arrayList.add(obj);
                }
            }
        }
        item.updateSubmenuTypes(arrayList);
    }
}
