package com.disney.wdpro.ma.support.facility.transformer;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.ma.support.facility.FacilityExtensionsKt;
import com.disney.wdpro.ma.support.facility.model.MAFacility;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer;", "", "<init>", "()V", "invoke", "Lcom/disney/wdpro/ma/support/facility/model/MAFacility;", "facility", "Lcom/disney/wdpro/facility/model/Facility;", "ma-facility_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityToMAFacilityTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityToMAFacilityTransformer.kt\ncom/disney/wdpro/ma/support/facility/transformer/FacilityToMAFacilityTransformer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,57:1\n1#2:58\n*E\n"})
public final class FacilityToMAFacilityTransformer {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Facility.FacilityDataType.values().length];
            try {
                iArr[Facility.FacilityDataType.ATTRACTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Facility.FacilityDataType.ENTERTAINMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Facility.FacilityDataType.THEME_PARK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Facility.FacilityDataType.POINT_OF_INTEREST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FacilityToMAFacilityTransformer() {
    }

    @NotNull
    public final MAFacility invoke(@NotNull Facility facility) {
        Intrinsics.checkNotNullParameter(facility, "facility");
        String id = facility.getId();
        String str = (id == null || id.length() <= 0) ? null : id;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String name = facility.getName();
        String str2 = (name == null || name.length() <= 0) ? null : name;
        if (str2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String id2 = facility.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        String str3 = (String) CollectionsKt.first(StringsKt.split$default(id2, new String[]{";"}, false, 0, 6, (Object) null));
        Facility.FacilityDataType type = facility.getType();
        int i = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i == 1) {
            String ancestorThemeParkId = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
            String ancestorThemePark = facility.getAncestorThemePark();
            Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
            return new MAFacility.MAAttraction(str, str2, str3, ancestorThemeParkId, ancestorThemePark, facility.getListImageUrl(), FacilityExtensionsKt.getHeightInInches(facility));
        }
        if (i == 2) {
            String ancestorThemeParkId2 = facility.getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId2, "getAncestorThemeParkId(...)");
            String ancestorThemePark2 = facility.getAncestorThemePark();
            Intrinsics.checkNotNullExpressionValue(ancestorThemePark2, "getAncestorThemePark(...)");
            return new MAFacility.MAEntertainment(str, str2, str3, ancestorThemeParkId2, ancestorThemePark2, facility.getListImageUrl());
        }
        if (i == 3) {
            return new MAFacility.MAThemePark(str, str2, str3);
        }
        if (i == 4) {
            return new MAFacility.MAPointOfInterest(str, str2, str3);
        }
        throw new IllegalStateException("Unrecognized facility type: " + facility.getType());
    }
}
