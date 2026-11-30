package hv;

import android.location.Location;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\f\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u00002\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000f\u001a\u00020\u0000*\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a;\u0010\u001c\u001a\u001a\u0012\u0004\u0012\u00020\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001a0\u001b0\u0019*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "coordinatesToValidate", "", "distanceInMeters", "", "e", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Ljava/lang/Integer;)Z", "", "b", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;)F", "", "listOfCoordinates", "c", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Ljava/util/List;)Ljava/lang/Float;", "Landroid/location/Location;", "f", "(Landroid/location/Location;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "Lgv/a;", UXProxyConstants.FlowControl.TYPE_KEY, "d", "(Ljava/util/List;Lgv/a;)Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "Lsu/a;", "stateOrAction", "Lkotlin/Pair;", "", "", "a", "(Ljava/util/List;Lsu/a;)Lkotlin/Pair;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationValidatorExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationValidatorExt.kt\ncom/disney/wdpro/fnb/commons/geolocation/util/LocationValidatorExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1#2:92\n295#3,2:93\n295#3,2:95\n*S KotlinDebug\n*F\n+ 1 LocationValidatorExt.kt\ncom/disney/wdpro/fnb/commons/geolocation/util/LocationValidatorExtKt\n*L\n67#1:93,2\n79#1:95,2\n*E\n"})
public final class a {
    public static final Pair<String, Map<String, String>> a(List<FnbCommonsAnalyticsModel> list, su.a aVar) {
        Object next;
        Intrinsics.checkNotNullParameter(aVar, "stateOrAction");
        List<FnbCommonsAnalyticsModel> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return new Pair<>("", MapsKt.emptyMap());
        }
        Iterator it = CollectionsKt.filterNotNull(list).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((FnbCommonsAnalyticsModel) next).getStateOrAction() != aVar);
        FnbCommonsAnalyticsModel fnbCommonsAnalyticsModel = (FnbCommonsAnalyticsModel) next;
        if (fnbCommonsAnalyticsModel == null) {
            return new Pair<>("", MapsKt.emptyMap());
        }
        Map<String, Map<String, String>> mapA = fnbCommonsAnalyticsModel.a();
        if (mapA == null) {
            mapA = MapsKt.emptyMap();
        }
        List list3 = CollectionsKt.toList(mapA.keySet());
        List list4 = list3;
        if (list4 == null || list4.isEmpty()) {
            return new Pair<>("", MapsKt.emptyMap());
        }
        String str = (String) list3.get(0);
        Map<String, String> mapEmptyMap = mapA.get(str);
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new Pair<>(str, mapEmptyMap);
    }

    public static final float b(Coordinates coordinates, Coordinates coordinates2) {
        if (coordinates == null || coordinates2 == null) {
            return -1.0f;
        }
        float[] fArr = new float[3];
        Location.distanceBetween(coordinates.getLat(), coordinates.getLong(), coordinates2.getLat(), coordinates2.getLong(), fArr);
        return fArr[0];
    }

    public static final Float c(Coordinates coordinates, List<Coordinates> list) {
        List<Coordinates> list2;
        if (coordinates == null || (list2 = list) == null || list2.isEmpty()) {
            return null;
        }
        Iterator<T> it = list.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fB = b(coordinates, (Coordinates) it.next());
        while (it.hasNext()) {
            fB = Math.min(fB, b(coordinates, (Coordinates) it.next()));
        }
        return Float.valueOf(fB);
    }

    public static final ContentModel d(List<ContentModel> list, gv.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, UXProxyConstants.FlowControl.TYPE_KEY);
        List<ContentModel> list2 = list;
        Object obj = null;
        if (list2 == null || list2.isEmpty()) {
            return null;
        }
        for (Object obj2 : CollectionsKt.filterNotNull(list)) {
            if (((ContentModel) obj2).getModelType() == aVar) {
                obj = obj2;
                break;
            }
        }
        return (ContentModel) obj;
    }

    public static final boolean e(Coordinates coordinates, Coordinates coordinates2, Integer num) {
        Intrinsics.checkNotNullParameter(coordinates2, "coordinatesToValidate");
        if (coordinates != null && num != null) {
            float[] fArr = new float[3];
            Location.distanceBetween(coordinates.getLat(), coordinates.getLong(), coordinates2.getLat(), coordinates2.getLong(), fArr);
            if (fArr[0] <= num.intValue()) {
                return true;
            }
        }
        return false;
    }

    public static final Coordinates f(Location location) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        return new Coordinates(location.getLatitude(), location.getLongitude());
    }
}
