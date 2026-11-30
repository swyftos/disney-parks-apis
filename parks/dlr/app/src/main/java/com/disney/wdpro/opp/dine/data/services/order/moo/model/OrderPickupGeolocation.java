package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.data.services.order.model.VnOrderUserAttributes;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J#\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation;", "", "coordinates", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/MooGeolocationCoordinates;", "distanceMeters", "", "<init>", "(Ljava/util/List;I)V", "getCoordinates", "()Ljava/util/List;", "getDistanceMeters", "()I", "requiresValidation", "", "toValidatorCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderPickupGeolocation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderPickupGeolocation.kt\ncom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,76:1\n1740#2,3:77\n1617#2,9:80\n1869#2:89\n1870#2:91\n1626#2:92\n1#3:90\n*S KotlinDebug\n*F\n+ 1 OrderPickupGeolocation.kt\ncom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation\n*L\n18#1:77,3\n22#1:80,9\n22#1:89\n22#1:91\n22#1:92\n22#1:90\n*E\n"})
public final /* data */ class OrderPickupGeolocation {

    @NotNull
    private final List<MooGeolocationCoordinates> coordinates;
    private final int distanceMeters;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\fH\u0007J)\u0010\r\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation$Companion;", "", "<init>", "()V", "fromMooOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation;", MooPath.PATH_PLACE_ORDER, "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OppMooOrder;", "fromVnUserAttributes", "attributes", "Lcom/disney/wdpro/opp/dine/data/services/order/model/VnOrderUserAttributes;", "fromOppOrder", "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "fromRaw", "rawCoordinates", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/MooGeolocationCoordinates;", "rawDistance", "", "(Ljava/util/List;Ljava/lang/Integer;)Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation;", "normalizeCoordinates", "raw", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nOrderPickupGeolocation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderPickupGeolocation.kt\ncom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,76:1\n774#2:77\n865#2,2:78\n*S KotlinDebug\n*F\n+ 1 OrderPickupGeolocation.kt\ncom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupGeolocation$Companion\n*L\n72#1:77\n72#1:78,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final OrderPickupGeolocation fromRaw(List<MooGeolocationCoordinates> rawCoordinates, Integer rawDistance) {
            List<MooGeolocationCoordinates> listNormalizeCoordinates = normalizeCoordinates(rawCoordinates);
            int iIntValue = rawDistance != null ? rawDistance.intValue() : 0;
            if (!listNormalizeCoordinates.isEmpty() || iIntValue > 0) {
                return new OrderPickupGeolocation(listNormalizeCoordinates, iIntValue);
            }
            return null;
        }

        @JvmStatic
        @Nullable
        public final OrderPickupGeolocation fromMooOrder(@Nullable OppMooOrder order) {
            if (order == null) {
                return null;
            }
            return fromRaw(order.getPickupCoordinates(), order.getPickupDistance());
        }

        @JvmStatic
        @Nullable
        public final OrderPickupGeolocation fromOppOrder(@Nullable OppOrder order) {
            if (order == null) {
                return null;
            }
            return fromRaw(order.getPickupCoordinates(), Integer.valueOf(order.getPickupDistance()));
        }

        @JvmStatic
        @Nullable
        public final OrderPickupGeolocation fromVnUserAttributes(@Nullable VnOrderUserAttributes attributes) {
            if (attributes == null) {
                return null;
            }
            return fromRaw(attributes.getPickupCoordinates(), attributes.getPickupDistance());
        }

        @JvmStatic
        @NotNull
        public final List<MooGeolocationCoordinates> normalizeCoordinates(@Nullable List<MooGeolocationCoordinates> raw) {
            List<MooGeolocationCoordinates> list = raw;
            if (list == null || list.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : raw) {
                MooGeolocationCoordinates mooGeolocationCoordinates = (MooGeolocationCoordinates) obj;
                if (mooGeolocationCoordinates.getLat() != null && mooGeolocationCoordinates.getLong() != null) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    public OrderPickupGeolocation(@NotNull List<MooGeolocationCoordinates> list, int i) {
        Intrinsics.checkNotNullParameter(list, "coordinates");
        this.coordinates = list;
        this.distanceMeters = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderPickupGeolocation copy$default(OrderPickupGeolocation orderPickupGeolocation, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = orderPickupGeolocation.coordinates;
        }
        if ((i2 & 2) != 0) {
            i = orderPickupGeolocation.distanceMeters;
        }
        return orderPickupGeolocation.copy(list, i);
    }

    @JvmStatic
    @Nullable
    public static final OrderPickupGeolocation fromMooOrder(@Nullable OppMooOrder oppMooOrder) {
        return INSTANCE.fromMooOrder(oppMooOrder);
    }

    @JvmStatic
    @Nullable
    public static final OrderPickupGeolocation fromOppOrder(@Nullable OppOrder oppOrder) {
        return INSTANCE.fromOppOrder(oppOrder);
    }

    @JvmStatic
    @Nullable
    public static final OrderPickupGeolocation fromVnUserAttributes(@Nullable VnOrderUserAttributes vnOrderUserAttributes) {
        return INSTANCE.fromVnUserAttributes(vnOrderUserAttributes);
    }

    @JvmStatic
    @NotNull
    public static final List<MooGeolocationCoordinates> normalizeCoordinates(@Nullable List<MooGeolocationCoordinates> list) {
        return INSTANCE.normalizeCoordinates(list);
    }

    @NotNull
    public final List<MooGeolocationCoordinates> component1() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    @NotNull
    public final OrderPickupGeolocation copy(@NotNull List<MooGeolocationCoordinates> coordinates, int distanceMeters) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return new OrderPickupGeolocation(coordinates, distanceMeters);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderPickupGeolocation)) {
            return false;
        }
        OrderPickupGeolocation orderPickupGeolocation = (OrderPickupGeolocation) other;
        return Intrinsics.areEqual(this.coordinates, orderPickupGeolocation.coordinates) && this.distanceMeters == orderPickupGeolocation.distanceMeters;
    }

    @NotNull
    public final List<MooGeolocationCoordinates> getCoordinates() {
        return this.coordinates;
    }

    public final int getDistanceMeters() {
        return this.distanceMeters;
    }

    public int hashCode() {
        return (this.coordinates.hashCode() * 31) + Integer.hashCode(this.distanceMeters);
    }

    public final boolean requiresValidation() {
        if (this.coordinates.isEmpty()) {
            return false;
        }
        List<MooGeolocationCoordinates> list = this.coordinates;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (MooGeolocationCoordinates mooGeolocationCoordinates : list) {
                if (mooGeolocationCoordinates.getLat() == null || mooGeolocationCoordinates.getLong() == null) {
                    return false;
                }
            }
        }
        return this.distanceMeters > 0;
    }

    @NotNull
    public String toString() {
        return "OrderPickupGeolocation(coordinates=" + this.coordinates + ", distanceMeters=" + this.distanceMeters + ")";
    }

    @NotNull
    public final List<Coordinates> toValidatorCoordinates() {
        List<MooGeolocationCoordinates> list = this.coordinates;
        ArrayList arrayList = new ArrayList();
        for (MooGeolocationCoordinates mooGeolocationCoordinates : list) {
            Double lat = mooGeolocationCoordinates.getLat();
            Coordinates coordinates = null;
            if (lat != null) {
                double dDoubleValue = lat.doubleValue();
                Double d = mooGeolocationCoordinates.getLong();
                if (d != null) {
                    coordinates = new Coordinates(dDoubleValue, d.doubleValue());
                }
            }
            if (coordinates != null) {
                arrayList.add(coordinates);
            }
        }
        return arrayList;
    }
}
