package com.disney.wdpro.facilityui.maps.pins.google;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.collection.d0;
import com.disney.wdpro.facilityui.maps.provider.google.x0;
import com.disney.wdpro.facilityui.n2;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import java.util.Collection;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010 \u001a\u00020\u001f2\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u001c2\u0012\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00120\u001cH\u0014¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\u00020\u001f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0014¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b'\u0010(J\u001f\u0010+\u001a\u00020&2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b+\u0010,J%\u0010-\u001a\u00020&2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0014¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\u00020&2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020&2\u0006\u00101\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0014¢\u0006\u0004\b2\u0010,J\u001f\u00105\u001a\u00020&2\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020&H\u0016¢\u0006\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00109R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000f0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/facilityui/maps/pins/google/g;", "Lec0/h;", "Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;", "Lcom/disney/wdpro/facilityui/maps/provider/google/a;", "Landroid/content/Context;", "mContext", "Lcom/google/android/gms/maps/GoogleMap;", "map", "Ldc0/c;", "mClusterManager", "Lpo/a;", "clusterRendererHelper", "<init>", "(Landroid/content/Context;Lcom/google/android/gms/maps/GoogleMap;Ldc0/c;Lpo/a;)V", "item", "Lcom/google/android/gms/maps/model/BitmapDescriptor;", "h0", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;)Lcom/google/android/gms/maps/model/BitmapDescriptor;", "Ldc0/a;", "cluster", "g0", "(Ldc0/a;)Lcom/google/android/gms/maps/model/BitmapDescriptor;", "Ljc0/b;", "iconGenerator", "", ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR, "j0", "(Ljc0/b;Ljava/lang/String;)Lcom/google/android/gms/maps/model/BitmapDescriptor;", "", "oldClusters", "newClusters", "", "e0", "(Ljava/util/Set;Ljava/util/Set;)Z", "f0", "(Ldc0/a;)Z", "Lcom/google/android/gms/maps/model/MarkerOptions;", "markerOptions", "", "k0", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;Lcom/google/android/gms/maps/model/MarkerOptions;)V", "Lcom/google/android/gms/maps/model/Marker;", "marker", "m0", "(Lcom/disney/wdpro/facilityui/maps/pins/google/GenericGoogleMapClusterItem;Lcom/google/android/gms/maps/model/Marker;)V", "Z", "(Ldc0/a;Lcom/google/android/gms/maps/model/MarkerOptions;)V", "d0", "(Ldc0/a;Lcom/google/android/gms/maps/model/Marker;)V", "clusterItem", "l0", "Lcom/disney/wdpro/facilityui/maps/provider/google/x0;", "onClusterCompletedListener", "b", "(Lcom/disney/wdpro/facilityui/maps/provider/google/x0;)V", "i0", "()V", "Landroid/content/Context;", "Ldc0/c;", "Lpo/a;", "mIconGenerator", "Ljc0/b;", "Landroidx/collection/d0;", "cache", "Landroidx/collection/d0;", "Lcom/disney/wdpro/facilityui/maps/provider/google/x0;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g extends ec0.h<GenericGoogleMapClusterItem> implements com.disney.wdpro.facilityui.maps.provider.google.a<GenericGoogleMapClusterItem> {

    @NotNull
    private final d0<String, BitmapDescriptor> cache;

    @NotNull
    private final po.a clusterRendererHelper;

    @Nullable
    private final dc0.c<GenericGoogleMapClusterItem> mClusterManager;

    @NotNull
    private final Context mContext;

    @NotNull
    private final jc0.b mIconGenerator;

    @Nullable
    private x0<GenericGoogleMapClusterItem> onClusterCompletedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull Context context, @Nullable GoogleMap googleMap, @Nullable dc0.c<GenericGoogleMapClusterItem> cVar, @NotNull po.a aVar) {
        super(context, googleMap, cVar);
        Intrinsics.checkNotNullParameter(context, "mContext");
        Intrinsics.checkNotNullParameter(aVar, "clusterRendererHelper");
        this.mContext = context;
        this.mClusterManager = cVar;
        this.clusterRendererHelper = aVar;
        jc0.b bVar = new jc0.b(context);
        this.mIconGenerator = bVar;
        bVar.e((Drawable) null);
        this.cache = new d0<>(50);
    }

    private final BitmapDescriptor g0(dc0.a<GenericGoogleMapClusterItem> cluster) {
        po.a aVar = this.clusterRendererHelper;
        int size = cluster.getSize();
        Collection items = cluster.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        GenericGoogleMapClusterItem genericGoogleMapClusterItem = (GenericGoogleMapClusterItem) CollectionsKt.firstOrNull(items);
        String pinGradientColorStart = genericGoogleMapClusterItem != null ? genericGoogleMapClusterItem.getPinGradientColorStart() : null;
        Collection items2 = cluster.getItems();
        Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
        GenericGoogleMapClusterItem genericGoogleMapClusterItem2 = (GenericGoogleMapClusterItem) CollectionsKt.firstOrNull(items2);
        String pinGradientColorEnd = genericGoogleMapClusterItem2 != null ? genericGoogleMapClusterItem2.getPinGradientColorEnd() : null;
        Collection items3 = cluster.getItems();
        Intrinsics.checkNotNullExpressionValue(items3, "getItems(...)");
        GenericGoogleMapClusterItem genericGoogleMapClusterItem3 = (GenericGoogleMapClusterItem) CollectionsKt.firstOrNull(items3);
        Pair<View, String> pairF = aVar.f(size, pinGradientColorStart, pinGradientColorEnd, genericGoogleMapClusterItem3 != null ? genericGoogleMapClusterItem3.getPinIconColor() : null);
        this.mIconGenerator.g((View) pairF.getFirst());
        return j0(this.mIconGenerator, (String) pairF.getSecond());
    }

    private final BitmapDescriptor h0(GenericGoogleMapClusterItem item) {
        Pair<View, String> pairE = this.clusterRendererHelper.e(item);
        this.mIconGenerator.g((View) pairE.getFirst());
        return j0(this.mIconGenerator, (String) pairE.getSecond());
    }

    private final BitmapDescriptor j0(jc0.b iconGenerator, String key) {
        BitmapDescriptor bitmapDescriptor = (BitmapDescriptor) this.cache.get(key);
        if (bitmapDescriptor != null) {
            return bitmapDescriptor;
        }
        BitmapDescriptor bitmapDescriptorFromBitmap = BitmapDescriptorFactory.fromBitmap(iconGenerator.c());
        this.cache.put(key, bitmapDescriptorFromBitmap);
        return bitmapDescriptorFromBitmap;
    }

    protected void Z(@NotNull dc0.a<GenericGoogleMapClusterItem> cluster, @NotNull MarkerOptions markerOptions) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Intrinsics.checkNotNullParameter(markerOptions, "markerOptions");
        markerOptions.icon(g0(cluster)).infoWindowAnchor(0.5f, 1.0f);
    }

    @Override // com.disney.wdpro.facilityui.maps.provider.google.a
    public void b(@Nullable x0<GenericGoogleMapClusterItem> onClusterCompletedListener) {
        this.onClusterCompletedListener = onClusterCompletedListener;
    }

    protected void d0(@NotNull dc0.a<GenericGoogleMapClusterItem> cluster, @NotNull Marker marker) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Intrinsics.checkNotNullParameter(marker, "marker");
        marker.setIcon(g0(cluster));
    }

    protected boolean e0(@NotNull Set<? extends dc0.a<GenericGoogleMapClusterItem>> oldClusters, @NotNull Set<? extends dc0.a<GenericGoogleMapClusterItem>> newClusters) {
        Intrinsics.checkNotNullParameter(oldClusters, "oldClusters");
        Intrinsics.checkNotNullParameter(newClusters, "newClusters");
        dc0.c<GenericGoogleMapClusterItem> cVar = this.mClusterManager;
        f fVar = cVar instanceof f ? (f) cVar : null;
        return (fVar != null && fVar.t()) || super.e0(oldClusters, newClusters);
    }

    protected boolean f0(@NotNull dc0.a<GenericGoogleMapClusterItem> cluster) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        return cluster.getSize() > 2;
    }

    public void i0() {
        this.cache.evictAll();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public void Y(@NotNull GenericGoogleMapClusterItem item, @NotNull MarkerOptions markerOptions) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(markerOptions, "markerOptions");
        markerOptions.snippet(this.mContext.getString(n2.facility_pin_name));
        markerOptions.icon(h0(item)).infoWindowAnchor(0.5f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public void a0(@NotNull GenericGoogleMapClusterItem clusterItem, @NotNull Marker marker) {
        Intrinsics.checkNotNullParameter(clusterItem, "clusterItem");
        Intrinsics.checkNotNullParameter(marker, "marker");
        super.a0(clusterItem, marker);
        x0<GenericGoogleMapClusterItem> x0Var = this.onClusterCompletedListener;
        if (x0Var == null || x0Var == null) {
            return;
        }
        x0Var.b(clusterItem, marker);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void b0(@NotNull GenericGoogleMapClusterItem item, @NotNull Marker marker) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(marker, "marker");
        marker.setIcon(h0(item));
    }
}
