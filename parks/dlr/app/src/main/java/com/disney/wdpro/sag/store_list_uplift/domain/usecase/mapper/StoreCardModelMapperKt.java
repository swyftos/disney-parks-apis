package com.disney.wdpro.sag.store_list_uplift.domain.usecase.mapper;

import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.MMCStore;
import com.disney.wdpro.sag.store_list_uplift.domain.repository.model.OperatingHourEntry;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardModel;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"toStoreCardModel", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreCardModel;", "Lcom/disney/wdpro/sag/store_list_uplift/domain/repository/model/MMCStore;", "copyProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "buttonLabel", "", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreCardModelMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreCardModelMapper.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/mapper/StoreCardModelMapperKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,29:1\n1617#2,9:30\n1869#2:39\n1870#2:41\n1626#2:42\n1#3:40\n*S KotlinDebug\n*F\n+ 1 StoreCardModelMapper.kt\ncom/disney/wdpro/sag/store_list_uplift/domain/usecase/mapper/StoreCardModelMapperKt\n*L\n23#1:30,9\n23#1:39\n23#1:41\n23#1:42\n23#1:40\n*E\n"})
public final class StoreCardModelMapperKt {
    @NotNull
    public static final StoreCardModel toStoreCardModel(@NotNull MMCStore mMCStore, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @Nullable String str) {
        Intrinsics.checkNotNullParameter(mMCStore, "<this>");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        String facilityId = mMCStore.getFacilityId();
        String facilityName = mMCStore.getFacilityName();
        String parkName = mMCStore.getParkName();
        String imageUrl = mMCStore.getImageUrl();
        List<OperatingHourEntry> scheduledHours = mMCStore.getScheduledHours();
        ArrayList arrayList = new ArrayList();
        for (OperatingHourEntry operatingHourEntry : scheduledHours) {
            String strStoreListUpLiftStoreCardOperatingHourLine = scanAndGoCopyProvider.storeListUpLiftStoreCardOperatingHourLine(scanAndGoCopyProvider.getStoreListUpLiftStoreCardOperatingHourLabel(operatingHourEntry.getType()), operatingHourEntry.getStartTime(), operatingHourEntry.getEndTime());
            if (strStoreListUpLiftStoreCardOperatingHourLine != null) {
                arrayList.add(strStoreListUpLiftStoreCardOperatingHourLine);
            }
        }
        return new StoreCardModel(facilityId, facilityName, parkName, arrayList, imageUrl, str);
    }

    public static /* synthetic */ StoreCardModel toStoreCardModel$default(MMCStore mMCStore, ScanAndGoCopyProvider scanAndGoCopyProvider, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        return toStoreCardModel(mMCStore, scanAndGoCopyProvider, str);
    }
}
