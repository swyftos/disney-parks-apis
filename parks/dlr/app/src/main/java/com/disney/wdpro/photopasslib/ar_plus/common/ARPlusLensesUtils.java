package com.disney.wdpro.photopasslib.ar_plus.common;

import com.disney.wdpro.photopass.services.dto.CBAffiliation;
import com.disney.wdpro.photopass.services.dto.CBLens;
import com.disney.wdpro.photopass.services.dto.CBRanking;
import com.disney.wdpro.photopass.services.dto.CBRegion;
import com.disney.wdpro.photopass.services.model.ARAffilliation;
import com.disney.wdpro.photopasslib.ar_plus.common.ARPlusLensesUtils;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.GateRestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.ARPlusLensActivity;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.snap.camerakit.lenses.LensesComponent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yk.a;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e¢\u0006\u0004\b\u0017\u0010\u0015J1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ1\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000e2\u0006\u0010\u001f\u001a\u00020\u0007¢\u0006\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/common/ARPlusLensesUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/photopass/services/dto/CBLens;", "lens", "", "", "locations", "", "isLensInGuestLocation", "(Lcom/disney/wdpro/photopass/services/dto/CBLens;Ljava/util/Set;)Z", "isLensGeolocated", "(Lcom/disney/wdpro/photopass/services/dto/CBLens;)Z", "", "Lcom/disney/wdpro/photopass/services/model/ARAffilliation;", AnalyticsConstants.AFFILIATIONS, "lensMatchesGuestAffiliation", "(Lcom/disney/wdpro/photopass/services/dto/CBLens;Ljava/util/List;)Z", "lenses", "filterOutGateUnder18Lenses", "(Ljava/util/List;)Ljava/util/List;", "filterOutBiometricLenses", "orderByIsForced", "guestsLocation", "orderByGeolocation", "(Ljava/util/List;Ljava/util/Set;)Ljava/util/List;", "guestAffiliations", "filterLensesByGuestAffiliations", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lyk/a;", ARPlusLensActivity.LENS_ID, "isLensInCarousel", "(Ljava/util/List;Ljava/lang/String;)Z", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nARPlusLensesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ARPlusLensesUtils.kt\ncom/disney/wdpro/photopasslib/ar_plus/common/ARPlusLensesUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n774#2:137\n865#2,2:138\n774#2:140\n865#2,2:141\n774#2:143\n865#2,2:144\n1056#2:146\n1869#2,2:147\n774#2:149\n865#2,2:150\n827#2:152\n855#2,2:153\n774#2:155\n865#2,2:156\n827#2:158\n855#2,2:159\n1761#2,3:162\n774#2:165\n865#2,2:166\n774#2:168\n865#2,2:169\n774#2:171\n865#2,2:172\n1761#2,3:174\n295#2,2:177\n1#3:161\n*S KotlinDebug\n*F\n+ 1 ARPlusLensesUtils.kt\ncom/disney/wdpro/photopasslib/ar_plus/common/ARPlusLensesUtils\n*L\n17#1:137\n17#1:138,2\n22#1:140\n22#1:141,2\n36#1:143\n36#1:144,2\n40#1:146\n40#1:147,2\n67#1:149\n67#1:150,2\n70#1:152\n70#1:153,2\n74#1:155\n74#1:156,2\n75#1:158\n75#1:159,2\n88#1:162,3\n115#1:165\n115#1:166,2\n117#1:168\n117#1:169,2\n120#1:171\n120#1:172,2\n129#1:174,3\n133#1:177,2\n*E\n"})
public final class ARPlusLensesUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ARPlusLensesUtils INSTANCE = new ARPlusLensesUtils();

    private ARPlusLensesUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List filterLensesByGuestAffiliations$default(ARPlusLensesUtils aRPlusLensesUtils, List list, List list2, int i, Object obj) {
        if ((i & 2) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return aRPlusLensesUtils.filterLensesByGuestAffiliations(list, list2);
    }

    private final boolean isLensGeolocated(CBLens lens) {
        List regions;
        List regions2;
        CBRegion cBRegion;
        String id;
        return (!Intrinsics.areEqual(lens.isGeolocated(), Boolean.TRUE) || (regions = lens.getRegions()) == null || !(regions.isEmpty() ^ true) || (regions2 = lens.getRegions()) == null || (cBRegion = (CBRegion) CollectionsKt.first(regions2)) == null || (id = cBRegion.getId()) == null || id.length() <= 0) ? false : true;
    }

    private final boolean isLensInGuestLocation(CBLens lens, Set<String> locations) {
        List regions;
        if (!Intrinsics.areEqual(lens.isGeolocated(), Boolean.TRUE) || (regions = lens.getRegions()) == null) {
            return false;
        }
        List list = regions;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (CollectionsKt.contains(locations, ((CBRegion) it.next()).getId())) {
                return true;
            }
        }
        return false;
    }

    private final boolean lensMatchesGuestAffiliation(CBLens lens, List<ARAffilliation> affiliations) {
        List affiliations2 = lens.getAffiliations();
        if (affiliations2 != null) {
            List<CBAffiliation> list = affiliations2;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (CBAffiliation cBAffiliation : list) {
                    List<ARAffilliation> list2 = affiliations;
                    if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(((ARAffilliation) it.next()).getAffiliationId(), cBAffiliation.getId())) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean orderByIsForced$lambda$1(CBLens cBLens) {
        Intrinsics.checkNotNullParameter(cBLens, "it");
        CBRanking ranking = cBLens.getRanking();
        if (ranking != null) {
            return Intrinsics.areEqual(ranking.isForced(), Boolean.TRUE);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean orderByIsForced$lambda$2(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @NotNull
    public final List<CBLens> filterLensesByGuestAffiliations(@NotNull List<CBLens> lenses, @NotNull List<ARAffilliation> guestAffiliations) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : guestAffiliations) {
            if (Intrinsics.areEqual(((ARAffilliation) obj).getOwn(), Boolean.TRUE)) {
                arrayList2.add(obj);
            }
        }
        List<CBLens> list = lenses;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (INSTANCE.lensMatchesGuestAffiliation((CBLens) obj2, arrayList2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : list) {
            List affiliations = ((CBLens) obj3).getAffiliations();
            if (affiliations == null || affiliations.isEmpty()) {
                arrayList4.add(obj3);
            }
        }
        arrayList.addAll(arrayList3);
        arrayList.addAll(arrayList4);
        return arrayList;
    }

    @NotNull
    public final List<CBLens> filterOutBiometricLenses(@NotNull List<CBLens> lenses) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        ArrayList arrayList = new ArrayList();
        for (Object obj : lenses) {
            if (Intrinsics.areEqual(((CBLens) obj).getUseBiometricData(), Boolean.FALSE)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<CBLens> filterOutGateUnder18Lenses(@NotNull List<CBLens> lenses) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        ArrayList arrayList = new ArrayList();
        for (Object obj : lenses) {
            List gates = ((CBLens) obj).getGates();
            if (gates != null && !gates.contains(GateRestrictionType.UNDER_18.getTypeName())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0033 A[RETURN] */
    public final boolean isLensInCarousel(@NotNull List<a> lenses, @NotNull String lensId) {
        Object obj;
        Object next;
        LensesComponent.Lens lensC;
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        Intrinsics.checkNotNullParameter(lensId, ARPlusLensActivity.LENS_ID);
        Iterator<T> it = lenses.iterator();
        do {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                lensC = ((a) next).c();
            }
            if (obj != null) {
                return true;
            }
            return false;
        } while (!Intrinsics.areEqual(lensC != null ? lensC.getId() : null, lensId));
        obj = next;
        if (obj != null) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CBLens> orderByGeolocation(@NotNull List<CBLens> lenses, @Nullable Set<String> guestsLocation) {
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        ArrayList arrayList = new ArrayList();
        if (guestsLocation != null) {
            List<CBLens> list = lenses;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (INSTANCE.isLensInGuestLocation((CBLens) obj, guestsLocation)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (!INSTANCE.isLensGeolocated((CBLens) obj2)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : list) {
                if (INSTANCE.isLensGeolocated((CBLens) obj3)) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayList4) {
                if (!INSTANCE.isLensInGuestLocation((CBLens) obj4, guestsLocation)) {
                    arrayList5.add(obj4);
                }
            }
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
            arrayList.addAll(arrayList5);
        }
        if (!arrayList.isEmpty()) {
            lenses = arrayList;
        }
        return lenses;
    }

    @NotNull
    public final List<CBLens> orderByIsForced(@NotNull List<CBLens> lenses) {
        Integer position;
        Intrinsics.checkNotNullParameter(lenses, "lenses");
        List<CBLens> mutableList = CollectionsKt.toMutableList(lenses);
        ArrayList arrayList = new ArrayList();
        for (Object obj : lenses) {
            CBRanking ranking = ((CBLens) obj).getRanking();
            if (ranking != null ? Intrinsics.areEqual(ranking.isForced(), Boolean.TRUE) : false) {
                arrayList.add(obj);
            }
        }
        final Function1 function1 = new Function1() { // from class: p40.a
            public final Object invoke(Object obj2) {
                return Boolean.valueOf(ARPlusLensesUtils.orderByIsForced$lambda$1((CBLens) obj2));
            }
        };
        mutableList.removeIf(new Predicate() { // from class: p40.b
            @Override // java.util.function.Predicate
            public final boolean test(Object obj2) {
                return ARPlusLensesUtils.orderByIsForced$lambda$2(function1, obj2);
            }
        });
        for (CBLens cBLens : CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.photopasslib.ar_plus.common.ARPlusLensesUtils$orderByIsForced$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                CBRanking ranking2 = ((CBLens) t).getRanking();
                Integer position2 = ranking2 != null ? ranking2.getPosition() : null;
                CBRanking ranking3 = ((CBLens) t2).getRanking();
                return ComparisonsKt.compareValues(position2, ranking3 != null ? ranking3.getPosition() : null);
            }
        })) {
            CBRanking ranking2 = cBLens.getRanking();
            if (ranking2 != null && (position = ranking2.getPosition()) != null) {
                int iIntValue = position.intValue();
                if (iIntValue > lenses.size()) {
                    mutableList.add(cBLens);
                } else if (iIntValue > 0) {
                    mutableList.add(iIntValue - 1, cBLens);
                }
            }
        }
        return mutableList;
    }
}
