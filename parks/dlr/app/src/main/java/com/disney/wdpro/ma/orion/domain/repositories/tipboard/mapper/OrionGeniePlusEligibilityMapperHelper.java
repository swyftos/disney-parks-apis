package com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GenieFlexEligibilityTime;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GenieFlexEligibilityWindow;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.GeniePlusEligibility;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExperiencesKt;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.FlexEligibilityTime;
import com.disney.wdpro.ma.orion.services.tipboard.models.response.FlexEligibilityWindow;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bJ\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\nH\u0002¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper;", "", "<init>", "()V", "mapGeniePlusPurchaseEligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GeniePlusEligibility;", "eligibilityServiceResponse", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/GeniePlusEligibility;", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/GeniePlusEligibilityServiceResponse;", "mapFlexEligibilityBuckets", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/GenieFlexEligibilityWindow;", "windows", "Lcom/disney/wdpro/ma/orion/services/tipboard/models/response/FlexEligibilityWindow;", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusEligibilityMapperHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusEligibilityMapperHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n1563#2:53\n1634#2,3:54\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusEligibilityMapperHelper.kt\ncom/disney/wdpro/ma/orion/domain/repositories/tipboard/mapper/OrionGeniePlusEligibilityMapperHelper\n*L\n36#1:53\n36#1:54,3\n*E\n"})
public final class OrionGeniePlusEligibilityMapperHelper {
    @Inject
    public OrionGeniePlusEligibilityMapperHelper() {
    }

    private final List<GenieFlexEligibilityWindow> mapFlexEligibilityBuckets(List<FlexEligibilityWindow> windows) {
        GenieFlexEligibilityTime genieFlexEligibilityTime;
        GenieFlexEligibilityTime.TimeStatus domain;
        if (windows == null) {
            return CollectionsKt.emptyList();
        }
        List<FlexEligibilityWindow> list = windows;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (FlexEligibilityWindow flexEligibilityWindow : list) {
            FlexEligibilityTime time = flexEligibilityWindow.getTime();
            if (time != null) {
                String timeDisplayString = time.getTimeDisplayString();
                if (timeDisplayString == null) {
                    timeDisplayString = "";
                }
                LocalTime time2 = time.getTime();
                if (time2 == null) {
                    time2 = LocalTime.now();
                }
                Intrinsics.checkNotNull(time2);
                FlexEligibilityTime.TimeStatus timeStatus = time.getTimeStatus();
                if (timeStatus == null || (domain = OrionExperiencesKt.toDomain(timeStatus)) == null) {
                    domain = GenieFlexEligibilityTime.TimeStatus.NOW;
                }
                genieFlexEligibilityTime = new GenieFlexEligibilityTime(timeDisplayString, time2, domain);
            } else {
                genieFlexEligibilityTime = null;
            }
            List guestIds = flexEligibilityWindow.getGuestIds();
            if (guestIds == null) {
                guestIds = CollectionsKt.emptyList();
            }
            arrayList.add(new GenieFlexEligibilityWindow(genieFlexEligibilityTime, guestIds));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    @Nullable
    public final GeniePlusEligibility mapGeniePlusPurchaseEligibility(@Nullable com.disney.wdpro.ma.orion.services.tipboard.models.response.GeniePlusEligibility eligibilityServiceResponse) {
        GeniePlusEligibility.CurrentParkGeniePlusPurchase notPurchasedForPark;
        if (eligibilityServiceResponse == null) {
            return null;
        }
        List guestsWithGeniePlus = eligibilityServiceResponse.getGuestsWithGeniePlus();
        if (guestsWithGeniePlus == null) {
            guestsWithGeniePlus = CollectionsKt.emptyList();
        }
        List<GenieFlexEligibilityWindow> listMapFlexEligibilityBuckets = mapFlexEligibilityBuckets(eligibilityServiceResponse.getFlexEligibilityWindows());
        Boolean boolIsGeniePlusAvailableForPurchase = eligibilityServiceResponse.isGeniePlusAvailableForPurchase();
        Boolean bool = Boolean.TRUE;
        boolean zAreEqual = Intrinsics.areEqual(boolIsGeniePlusAvailableForPurchase, bool);
        List combinedGeniePlusParkIds = eligibilityServiceResponse.getCombinedGeniePlusParkIds();
        if (combinedGeniePlusParkIds == null) {
            notPurchasedForPark = GeniePlusEligibility.Unknown.INSTANCE;
        } else {
            notPurchasedForPark = Intrinsics.areEqual(eligibilityServiceResponse.getHasGeniePlusForDifferentPark(), bool) ? new GeniePlusEligibility.NotPurchasedForPark(combinedGeniePlusParkIds) : GeniePlusEligibility.ProductPurchased.INSTANCE;
            if (notPurchasedForPark == null) {
                notPurchasedForPark = GeniePlusEligibility.Unknown.INSTANCE;
            }
        }
        return new GeniePlusEligibility(guestsWithGeniePlus, listMapFlexEligibilityBuckets, zAreEqual, notPurchasedForPark);
    }
}
