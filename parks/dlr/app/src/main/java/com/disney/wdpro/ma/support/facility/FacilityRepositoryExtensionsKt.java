package com.disney.wdpro.ma.support.facility;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.ma.support.core.extensions.StringExtensionsKt;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.l;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a)\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\u0001*\u00020\u00072\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\r\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u0005\u001a-\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u0010*\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lyn/l;", "", "id", "Lcom/disney/wdpro/facility/model/Facility;", "exhaustiveSearchAttractionsAndEntertainmentForId", "(Lyn/l;Ljava/lang/String;)Lcom/disney/wdpro/facility/model/Facility;", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataType", "exhaustiveFindWithIdForDataTypes", "(Lyn/l;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/facility/model/Facility;", "getDatabaseId", "(Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;Ljava/lang/String;)Ljava/lang/String;", "it", "getParkFacility", "facilityId", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "getFacetsMapById", "(Lyn/l;Ljava/lang/String;)Ljava/util/Map;", "ENTITY_TYPE", "Ljava/lang/String;", "ma-facility_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityRepositoryExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityRepositoryExtensions.kt\ncom/disney/wdpro/ma/support/facility/FacilityRepositoryExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class FacilityRepositoryExtensionsKt {

    @NotNull
    private static final String ENTITY_TYPE = ";entityType=%s";

    @Nullable
    public static final Facility exhaustiveFindWithIdForDataTypes(@NotNull final l lVar, @NotNull final String str, @NotNull List<? extends Facility.FacilityDataType> list) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(list, "facilityDataType");
        if (str.length() != 0) {
            return (Facility) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(list), new Function1() { // from class: com.disney.wdpro.ma.support.facility.a
                public final Object invoke(Object obj) {
                    return FacilityRepositoryExtensionsKt.exhaustiveFindWithIdForDataTypes$lambda$0(lVar, str, (Facility.FacilityDataType) obj);
                }
            }));
        }
        throw new IllegalArgumentException("Facility ID cannot be empty");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Facility exhaustiveFindWithIdForDataTypes$lambda$0(l lVar, String str, Facility.FacilityDataType facilityDataType) {
        Intrinsics.checkNotNullParameter(facilityDataType, "it");
        return lVar.findWithId(getDatabaseId(facilityDataType, str));
    }

    @Nullable
    public static final Facility exhaustiveSearchAttractionsAndEntertainmentForId(@NotNull l lVar, @NotNull String str) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        return exhaustiveFindWithIdForDataTypes(lVar, str, CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.ENTERTAINMENT}));
    }

    @NotNull
    public static final String getDatabaseId(@NotNull Facility.FacilityDataType facilityDataType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(facilityDataType, "<this>");
        Intrinsics.checkNotNullParameter(str, "id");
        if (StringsKt.contains$default(str, ENTITY_TYPE, false, 2, (Object) null)) {
            return str;
        }
        String str2 = String.format(ENTITY_TYPE, Arrays.copyOf(new Object[]{facilityDataType.getType()}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return StringExtensionsKt.appendIfNotPresent(str, str2);
    }

    @NotNull
    public static final Map<String, List<FacilityFacet>> getFacetsMapById(@NotNull l lVar, @Nullable String str) {
        Map<String, List<FacilityFacet>> mapK;
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        return (str == null || (mapK = lVar.k(str)) == null) ? MapsKt.emptyMap() : mapK;
    }

    @Nullable
    public static final Facility getParkFacility(@NotNull l lVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(lVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "it");
        return lVar.findWithId(getDatabaseId(Facility.FacilityDataType.THEME_PARK, str));
    }
}
