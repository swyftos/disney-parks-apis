package defpackage;

import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.sag.data.service.model.StoreSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/sag/data/service/model/StoreSettings$Coordinate;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "a", "(Lcom/disney/wdpro/sag/data/service/model/StoreSettings$Coordinate;)Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "b", "(Ljava/util/List;)Ljava/util/List;", "scan-and-go-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocationExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationExt.kt\nLocationExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,21:1\n1563#2:22\n1634#2,3:23\n*S KotlinDebug\n*F\n+ 1 LocationExt.kt\nLocationExtKt\n*L\n20#1:22\n20#1:23,3\n*E\n"})
public final class b {
    @NotNull
    public static final Coordinates a(@NotNull StoreSettings.Coordinate coordinate) {
        Intrinsics.checkNotNullParameter(coordinate, "<this>");
        return new Coordinates(coordinate.getLat(), coordinate.getLon());
    }

    @NotNull
    public static final List<Coordinates> b(@NotNull List<StoreSettings.Coordinate> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<StoreSettings.Coordinate> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(a((StoreSettings.Coordinate) it.next()));
        }
        return arrayList;
    }
}
