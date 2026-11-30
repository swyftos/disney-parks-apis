package com.disney.wdpro.sag.analytics;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import np.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0016\u001a\u00020\f2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/sag/analytics/ScanAndGoAppAnalytics;", "", "Lnp/a;", "appAnalytics", "<init>", "(Lnp/a;)V", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "Lkotlin/Pair;", "", "getFacilityNameAndId", "(Lcom/disney/wdpro/facility/model/Facility;)Lkotlin/Pair;", "", "trackActionDvicSelected", "(Lcom/disney/wdpro/facility/model/Facility;)V", "trackActionCreditCardSelected", "", "saveToProfile", "trackActionSaveToProfile", "(ZLcom/disney/wdpro/facility/model/Facility;)V", "", "context", "trackActionDvicLimitAlert", "(Ljava/util/Map;Lcom/disney/wdpro/facility/model/Facility;)V", "Lnp/a;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoAppAnalytics {
    public static final int $stable = a.$stable;

    @NotNull
    private final a appAnalytics;

    @Inject
    public ScanAndGoAppAnalytics(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "appAnalytics");
        this.appAnalytics = aVar;
    }

    private final Pair<String, String> getFacilityNameAndId(Facility facility) {
        String name;
        String id;
        String str = "";
        if (facility == null || (name = facility.getName()) == null) {
            name = "";
        }
        if (facility != null && (id = facility.getId()) != null) {
            str = id;
        }
        return new Pair<>(name, y.e(str));
    }

    public final void trackActionCreditCardSelected(@Nullable Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        this.appAnalytics.d(new a.c((String) facilityNameAndId.component1(), (String) facilityNameAndId.component2(), a.b.ShopInStore));
    }

    public final void trackActionDvicLimitAlert(@Nullable Map<String, String> context, @Nullable Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        String str = (String) facilityNameAndId.component1();
        String str2 = (String) facilityNameAndId.component2();
        a aVar = this.appAnalytics;
        if (context == null) {
            context = MapsKt.emptyMap();
        }
        aVar.e(new a.d(context, str, str2, a.b.ShopInStore));
    }

    public final void trackActionDvicSelected(@Nullable Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        this.appAnalytics.f(new a.e((String) facilityNameAndId.component1(), (String) facilityNameAndId.component2(), a.b.ShopInStore));
    }

    public final void trackActionSaveToProfile(boolean saveToProfile, @Nullable Facility facility) {
        Pair<String, String> facilityNameAndId = getFacilityNameAndId(facility);
        this.appAnalytics.g(new a.f(saveToProfile, (String) facilityNameAndId.component1(), (String) facilityNameAndId.component2(), a.b.ShopInStore));
    }
}
