package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import co.MapPinModel;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.common.collect.d3;
import com.google.common.collect.v0;
import com.google.common.collect.w0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.metadata.OfficeOpenXMLExtended;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\u00020\u00022\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00192\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ#\u0010!\u001a\u00020\u001c2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0004\b!\u0010\"J#\u0010&\u001a\u00020\u001c2\u0014\u0010%\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120$\u0018\u00010#¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\b(\u0010\u001eJ\r\u0010)\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010-R$\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R$\u00100\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120$\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00102\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00104\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0013\u00108\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0006\u001a\u0004\b6\u00107¨\u00069"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/pins/google/f;", "Ldc0/c;", "Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Landroid/content/Context;", "context", "Lcom/google/android/gms/maps/GoogleMap;", oo.c.GOOGLE_MAPS_DISABLED_LOB_ID, "Lcom/disney/wdpro/facilityui/maps/r;", "mapConfiguration", "<init>", "(Lcom/disney/wdpro/analytics/k;Landroid/content/Context;Lcom/google/android/gms/maps/GoogleMap;Lcom/disney/wdpro/facilityui/maps/r;)V", "staleItem", "u", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;)Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Lcom/google/common/collect/w0;", "Lcom/google/android/gms/maps/model/LatLng;", "Lco/o;", "item", "position", "s", "(Lcom/google/common/collect/w0;Lcom/google/android/gms/maps/model/LatLng;)Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "", "mapPinModelList", "", OfficeOpenXMLExtended.WORD_PROCESSING_PREFIX, "(Ljava/util/List;)Z", "", "A", "()V", "x", "items", "y", "(Lcom/google/common/collect/w0;)V", "Lcom/disney/wdpro/facilityui/activities/k;", "Lpo/c;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "z", "(Lcom/disney/wdpro/facilityui/activities/k;)V", "onCameraIdle", "t", "()Z", "Lcom/disney/wdpro/analytics/k;", "Lcom/google/android/gms/maps/GoogleMap;", "Lcom/disney/wdpro/facilityui/maps/r;", "mapPinItems", "Lcom/google/common/collect/w0;", "mOnFinderClusterItemSelectedListener", "Lcom/disney/wdpro/facilityui/activities/k;", "mLastSelectedItem", "Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "forceNextRender", "Z", "v", "()Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "lastSelectedItem", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericGoogleClusterManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericGoogleClusterManager.kt\ncom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleClusterManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n296#2,2:180\n1915#2:182\n1916#2:184\n1#3:183\n*S KotlinDebug\n*F\n+ 1 GenericGoogleClusterManager.kt\ncom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleClusterManager\n*L\n56#1:180,2\n70#1:182\n70#1:184\n*E\n"})
public final class f extends dc0.c<GenericGoogleMapClusterItem> {

    @NotNull
    private final k analyticsHelper;
    private boolean forceNextRender;

    @NotNull
    private final GoogleMap googleMap;

    @Nullable
    private GenericGoogleMapClusterItem mLastSelectedItem;

    @Nullable
    private com.disney.wdpro.facilityui.activities.k<po.c<MapPinModel>> mOnFinderClusterItemSelectedListener;

    @NotNull
    private final r mapConfiguration;

    @Nullable
    private w0<LatLng, MapPinModel> mapPinItems;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(@NotNull k kVar, @Nullable Context context, @NotNull GoogleMap googleMap, @NotNull r rVar) {
        super(context, googleMap, new fc0.b(googleMap));
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(googleMap, oo.c.GOOGLE_MAPS_DISABLED_LOB_ID);
        Intrinsics.checkNotNullParameter(rVar, "mapConfiguration");
        this.analyticsHelper = kVar;
        this.googleMap = googleMap;
        this.mapConfiguration = rVar;
        n(new dc0.c.e() { // from class: com.disney.wdpro.facilityui.maps.pins.google.e
            public final boolean a(dc0.b bVar) {
                return f.r(this.a, (GenericGoogleMapClusterItem) bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean r(f fVar, GenericGoogleMapClusterItem genericGoogleMapClusterItem) {
        if (fVar.mOnFinderClusterItemSelectedListener == null || genericGoogleMapClusterItem == null) {
            return false;
        }
        GenericGoogleMapClusterItem genericGoogleMapClusterItemU = fVar.u(genericGoogleMapClusterItem);
        if (genericGoogleMapClusterItemU != null) {
            genericGoogleMapClusterItem = genericGoogleMapClusterItemU;
        }
        MapPinModel item = genericGoogleMapClusterItem.getItem();
        Map<String, String> mapA = item != null ? item.a() : null;
        if (mapA != null) {
            mapA.put("view.type", AnalyticsConstants.FINDER_VIEW_TYPE_MAP);
        }
        if (genericGoogleMapClusterItem.a()) {
            fVar.x();
        } else {
            fVar.mLastSelectedItem = genericGoogleMapClusterItem;
        }
        com.disney.wdpro.facilityui.activities.k<po.c<MapPinModel>> kVar = fVar.mOnFinderClusterItemSelectedListener;
        if (kVar == null) {
            return false;
        }
        kVar.a(genericGoogleMapClusterItem);
        return false;
    }

    private final GenericGoogleMapClusterItem s(w0<LatLng, MapPinModel> item, LatLng position) {
        v0 v0VarI = item.I(position);
        Intrinsics.checkNotNullExpressionValue(v0VarI, "get(...)");
        MapPinModel mapPinModel = (MapPinModel) CollectionsKt.firstOrNull(v0VarI);
        String iconColor = mapPinModel != null ? mapPinModel.getIconColor() : null;
        String pinBackgroundGradientStart = mapPinModel != null ? mapPinModel.getPinBackgroundGradientStart() : null;
        String pinBackgroundGradientEnd = mapPinModel != null ? mapPinModel.getPinBackgroundGradientEnd() : null;
        v0 v0VarI2 = item.I(position);
        Intrinsics.checkNotNullExpressionValue(v0VarI2, "get(...)");
        return new GenericGoogleMapClusterItem(mapPinModel, iconColor, pinBackgroundGradientStart, pinBackgroundGradientEnd, w(v0VarI2));
    }

    private final GenericGoogleMapClusterItem u(GenericGoogleMapClusterItem staleItem) {
        String uniqueId;
        MapPinModel item;
        MapPinModel item2 = staleItem.getItem();
        Object obj = null;
        if (item2 == null || (uniqueId = item2.getUniqueId()) == null) {
            return null;
        }
        Collection items = f().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        for (Object obj2 : items) {
            GenericGoogleMapClusterItem genericGoogleMapClusterItem = (GenericGoogleMapClusterItem) obj2;
            if (Intrinsics.areEqual((genericGoogleMapClusterItem == null || (item = genericGoogleMapClusterItem.getItem()) == null) ? null : item.getUniqueId(), uniqueId)) {
                obj = obj2;
                break;
            }
        }
        return (GenericGoogleMapClusterItem) obj;
    }

    private final boolean w(List<MapPinModel> mapPinModelList) {
        int size = mapPinModelList.size();
        for (int i = 1; i < size; i++) {
            if (!Intrinsics.areEqual(((MapPinModel) CollectionsKt.first(mapPinModelList)).getIconId(), mapPinModelList.get(i).getIconId())) {
                return true;
            }
        }
        return false;
    }

    public final synchronized void A() {
        String uniqueId;
        MapPinModel item;
        String uniqueId2;
        GenericGoogleMapClusterItem genericGoogleMapClusterItem = null;
        if (this.mapPinItems == null) {
            c();
            this.mLastSelectedItem = null;
            this.forceNextRender = true;
            d();
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Collection<GenericGoogleMapClusterItem> items = f().getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        for (GenericGoogleMapClusterItem genericGoogleMapClusterItem2 : items) {
            MapPinModel item2 = genericGoogleMapClusterItem2.getItem();
            if (item2 != null && (uniqueId2 = item2.getUniqueId()) != null) {
                linkedHashMap.put(uniqueId2, genericGoogleMapClusterItem2);
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        GenericGoogleMapClusterItem genericGoogleMapClusterItem3 = this.mLastSelectedItem;
        String uniqueId3 = (genericGoogleMapClusterItem3 == null || (item = genericGoogleMapClusterItem3.getItem()) == null) ? null : item.getUniqueId();
        w0<LatLng, MapPinModel> w0Var = this.mapPinItems;
        if (w0Var != null) {
            d3 d3VarJ = w0Var.z().j();
            Intrinsics.checkNotNullExpressionValue(d3VarJ, "iterator(...)");
            while (d3VarJ.hasNext()) {
                LatLng latLng = (LatLng) d3VarJ.next();
                Intrinsics.checkNotNull(latLng);
                GenericGoogleMapClusterItem genericGoogleMapClusterItemS = s(w0Var, latLng);
                MapPinModel item3 = genericGoogleMapClusterItemS.getItem();
                if (item3 != null && (uniqueId = item3.getUniqueId()) != null) {
                    GenericGoogleMapClusterItem genericGoogleMapClusterItem4 = (GenericGoogleMapClusterItem) linkedHashMap.remove(uniqueId);
                    if (genericGoogleMapClusterItem4 == null) {
                        arrayList.add(genericGoogleMapClusterItemS);
                    } else if (Intrinsics.areEqual(genericGoogleMapClusterItem4.getPosition(), genericGoogleMapClusterItemS.getPosition())) {
                        arrayList3.add(genericGoogleMapClusterItemS);
                    } else {
                        arrayList2.add(genericGoogleMapClusterItem4);
                        arrayList.add(genericGoogleMapClusterItemS);
                    }
                    if (Intrinsics.areEqual(uniqueId, uniqueId3)) {
                        genericGoogleMapClusterItem = genericGoogleMapClusterItemS;
                    }
                }
            }
        }
        arrayList2.addAll(linkedHashMap.values());
        e(arrayList, arrayList2, arrayList3);
        this.mLastSelectedItem = genericGoogleMapClusterItem;
        this.forceNextRender = true;
        d();
    }

    public void onCameraIdle() {
        CameraPosition cameraPosition = this.googleMap.getCameraPosition();
        Intrinsics.checkNotNullExpressionValue(cameraPosition, "getCameraPosition(...)");
        if (cameraPosition.zoom > this.mapConfiguration.getMaxZoom()) {
            this.googleMap.moveCamera(CameraUpdateFactory.zoomTo(this.mapConfiguration.getMaxZoom()));
        } else if (cameraPosition.zoom < this.mapConfiguration.getMinZoom()) {
            this.googleMap.moveCamera(CameraUpdateFactory.zoomTo(this.mapConfiguration.getMinZoom()));
        }
        d();
    }

    public final boolean t() {
        boolean z = this.forceNextRender;
        this.forceNextRender = false;
        return z;
    }

    @Nullable
    /* JADX INFO: renamed from: v, reason: from getter */
    public final GenericGoogleMapClusterItem getMLastSelectedItem() {
        return this.mLastSelectedItem;
    }

    public final void x() {
        this.mLastSelectedItem = null;
    }

    public final void y(@Nullable w0<LatLng, MapPinModel> items) {
        if (items == null || !Intrinsics.areEqual(items, this.mapPinItems)) {
            this.mapPinItems = items;
            A();
        }
    }

    public final void z(@Nullable com.disney.wdpro.facilityui.activities.k<po.c<MapPinModel>> listener) {
        this.mOnFinderClusterItemSelectedListener = listener;
    }
}
