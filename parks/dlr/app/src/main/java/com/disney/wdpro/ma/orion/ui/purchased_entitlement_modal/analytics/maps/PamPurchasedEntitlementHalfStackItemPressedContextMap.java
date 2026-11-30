package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.maps;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/maps/PamPurchasedEntitlementHalfStackItemPressedContextMap;", "", "parkName", "", "<init>", "(Ljava/lang/String;)V", "getParkName", "()Ljava/lang/String;", "build", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPamPurchasedEntitlementHalfStackItemPressedContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PamPurchasedEntitlementHalfStackItemPressedContextMap.kt\ncom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/maps/PamPurchasedEntitlementHalfStackItemPressedContextMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,21:1\n1#2:22\n*E\n"})
public final class PamPurchasedEntitlementHalfStackItemPressedContextMap {
    public static final int $stable = 0;

    @Nullable
    private final String parkName;

    /* JADX WARN: Illegal instructions before constructor call */
    public PamPurchasedEntitlementHalfStackItemPressedContextMap() {
        String str = null;
        this(str, 1, str);
    }

    @NotNull
    public final Map<String, String> build() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "TipBoard")});
        String str = this.parkName;
        if (str == null || str.length() <= 0) {
            str = null;
        }
        if (str != null) {
            mapMutableMapOf.put("location", str);
        }
        return mapMutableMapOf;
    }

    @Nullable
    public final String getParkName() {
        return this.parkName;
    }

    public PamPurchasedEntitlementHalfStackItemPressedContextMap(@Nullable String str) {
        this.parkName = str;
    }

    public /* synthetic */ PamPurchasedEntitlementHalfStackItemPressedContextMap(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str);
    }
}
