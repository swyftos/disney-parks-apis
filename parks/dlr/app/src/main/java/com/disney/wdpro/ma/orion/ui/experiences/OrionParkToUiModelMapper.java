package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionEligibilityGuestsCacheHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.OrionTipBoardEligibilityGuestsCache;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.AllOrionParkEligibilityGuests;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionPark;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/experiences/OrionParkToUiModelMapper;", "", "maFacilityRepository", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;", "eligibilityGuestsCacheHelper", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepositoryImpl;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/OrionEligibilityGuestsCacheHelper;)V", "invoke", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "parks", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionPark;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionParkToUiModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionParkToUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionParkToUiModelMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1193#2,2:59\n1267#2,4:61\n1617#2,9:65\n1869#2:74\n1870#2:76\n1626#2:77\n1#3:75\n*S KotlinDebug\n*F\n+ 1 OrionParkToUiModelMapper.kt\ncom/disney/wdpro/ma/orion/ui/experiences/OrionParkToUiModelMapper\n*L\n25#1:59,2\n25#1:61,4\n33#1:65,9\n33#1:74\n33#1:76\n33#1:77\n33#1:75\n*E\n"})
public final class OrionParkToUiModelMapper {
    public static final int $stable = 8;

    @NotNull
    private final OrionEligibilityGuestsCacheHelper eligibilityGuestsCacheHelper;

    @NotNull
    private final MAFacilityRepositoryImpl maFacilityRepository;

    @Inject
    public OrionParkToUiModelMapper(@NotNull MAFacilityRepositoryImpl mAFacilityRepositoryImpl, @NotNull OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper) {
        Intrinsics.checkNotNullParameter(mAFacilityRepositoryImpl, "maFacilityRepository");
        Intrinsics.checkNotNullParameter(orionEligibilityGuestsCacheHelper, "eligibilityGuestsCacheHelper");
        this.maFacilityRepository = mAFacilityRepositoryImpl;
        this.eligibilityGuestsCacheHelper = orionEligibilityGuestsCacheHelper;
    }

    @NotNull
    public final List<OrionParkUiModel> invoke(@NotNull List<OrionPark> parks) {
        String parkName;
        OrionParkUiModel orionParkUiModel;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(parks, "parks");
        OrionEligibilityGuestsCacheHelper orionEligibilityGuestsCacheHelper = this.eligibilityGuestsCacheHelper;
        OrionTipBoardEligibilityGuestsCache.Builder builder = new OrionTipBoardEligibilityGuestsCache.Builder((String) null, (AllOrionParkEligibilityGuests) null, 3, (DefaultConstructorMarker) null);
        String string = LocalDateTime.now().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        OrionTipBoardEligibilityGuestsCache.Builder builderLocalDateTime = builder.localDateTime(string);
        List<OrionPark> list = parks;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (OrionPark orionPark : list) {
            Pair pair = TuplesKt.to(orionPark.getParkId(), orionPark.getEligibilityGuests());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        orionEligibilityGuestsCacheHelper.saveEligibilityGuests(builderLocalDateTime.guests(new AllOrionParkEligibilityGuests(linkedHashMap)).build());
        ArrayList arrayList = new ArrayList();
        for (OrionPark orionPark2 : list) {
            OrionParkForTipBoard parkById = OrionParkForTipBoard.INSTANCE.getParkById(orionPark2.getParkId());
            MAFacility.MAThemePark mAThemePark = (MAFacility) ResultKt.getData(this.maFacilityRepository.findWithId((parkById != null ? parkById.getId() : null) + ";entityType=theme-park"));
            if (mAThemePark instanceof MAFacility.MAThemePark) {
                parkName = mAThemePark.getName();
            } else {
                parkName = parkById != null ? parkById.getParkName() : null;
                if (parkName == null) {
                    parkName = "";
                }
            }
            String str = parkName;
            if (parkById == null || !orionPark2.isAvailable()) {
                orionParkUiModel = null;
            } else {
                String id = parkById.getId();
                MAImageAssetType.MAResourceImage mAResourceImage = new MAImageAssetType.MAResourceImage(parkById.getIconResource(), (Float) null, 2, (DefaultConstructorMarker) null);
                boolean zIsSelected = orionPark2.isSelected();
                boolean zIsOnboarded = orionPark2.isOnboarded();
                boolean zIsOnboardedToday = orionPark2.isOnboardedToday();
                OrionPark.OrionOnboardedParty onboardedParty = orionPark2.getOnboardedParty();
                if (onboardedParty == null || (listEmptyList = onboardedParty.getGuestIds()) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                orionParkUiModel = new OrionParkUiModel(id, str, mAResourceImage, zIsSelected, zIsOnboarded, zIsOnboardedToday, listEmptyList, orionPark2.getEligibilityGuests(), orionPark2.getAdditionalEligibilityGuestIds());
            }
            if (orionParkUiModel != null) {
                arrayList.add(orionParkUiModel);
            }
        }
        return arrayList;
    }
}
