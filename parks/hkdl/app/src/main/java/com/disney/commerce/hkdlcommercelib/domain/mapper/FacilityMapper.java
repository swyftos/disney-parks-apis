package com.disney.commerce.hkdlcommercelib.domain.mapper;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.membership.data.RemoteProfileRoleBenefitsDataSource;
import com.disney.commerce.hkdlcommercelib.models.ui.Item;
import com.disney.commerce.hkdlcommercelib.models.ui.POIInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/mapper/FacilityMapper;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FacilityMapper {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u0005¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/mapper/FacilityMapper$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "findFacilityIdByPoiCode", C4Constants.LogDomain.DEFAULT, "items", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/Item;", RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nFacilityMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/FacilityMapper$Companion\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,19:1\n183#2,2:20\n1#3:22\n*S KotlinDebug\n*F\n+ 1 FacilityMapper.kt\ncom/disney/commerce/hkdlcommercelib/domain/mapper/FacilityMapper$Companion\n*L\n14#1:20,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Sequence findFacilityIdByPoiCode$lambda$0(Item item) {
            Intrinsics.checkNotNullParameter(item, "it");
            return CollectionsKt.asSequence(item.getItemDetail().getPoiList());
        }

        public final String findFacilityIdByPoiCode(List<Item> items, String poiCode) {
            Object next;
            String facilityId;
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(poiCode, RemoteProfileRoleBenefitsDataSource.REQUEST_PARAM_POI_CODE);
            Iterator it = SequencesKt.flatMap(CollectionsKt.asSequence(items), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.domain.mapper.g
                public final Object invoke(Object obj) {
                    return FacilityMapper.Companion.findFacilityIdByPoiCode$lambda$0((Item) obj);
                }
            }).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((POIInfo) next).getPoiCode(), poiCode));
            POIInfo pOIInfo = (POIInfo) next;
            if (pOIInfo == null || (facilityId = pOIInfo.getFacilityId()) == null || StringsKt.isBlank(facilityId)) {
                return null;
            }
            return facilityId;
        }

        private Companion() {
        }
    }
}
