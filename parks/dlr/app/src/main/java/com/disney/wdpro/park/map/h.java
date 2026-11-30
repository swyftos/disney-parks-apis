package com.disney.wdpro.park.map;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.e0;
import androidx.lifecycle.g0;
import androidx.lifecycle.u;
import com.disney.wdpro.commons.utils.p;
import com.disney.wdpro.commons.utils.q;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.maps.pins.FinderClusterItem;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.google.common.collect.w0;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ro.v;
import ro.w;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002.)B!\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u001f\u0010 J3\u0010)\u001a\u00020(2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00110%H\u0016¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010+R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010,¨\u0006/"}, d2 = {"Lcom/disney/wdpro/park/map/h;", "Lbl/i;", "Ljavax/inject/Provider;", "Lcom/disney/wdpro/facilityui/maps/provider/a;", "mapProviderFactory", "Lro/w;", "facilityType", "<init>", "(Ljavax/inject/Provider;Lro/w;)V", "Landroid/view/ViewGroup;", "mapView", "provider", "", "Lbl/b;", "pins", "", "attempt", "", "m", "(Landroid/view/ViewGroup;Lcom/disney/wdpro/facilityui/maps/provider/a;Ljava/util/List;I)V", "width", "height", "l", "(Lcom/disney/wdpro/facilityui/maps/provider/a;Ljava/util/List;II)V", "Lcom/disney/wdpro/commons/utils/p;", "coords", "Lcom/disney/wdpro/commons/utils/q;", "g", "(Ljava/util/List;)Lcom/disney/wdpro/commons/utils/q;", "Lcom/google/common/collect/w0;", "Lro/x;", "h", "(Ljava/util/List;)Lcom/google/common/collect/w0;", "Landroid/content/Context;", "context", "Lbl/a;", "config", "Lkotlin/Function1;", "", "onPinSelected", "Lbl/h;", "a", "(Landroid/content/Context;Lbl/a;Lkotlin/jvm/functions/Function1;)Lbl/h;", "Ljavax/inject/Provider;", "Lro/w;", "Companion", "b", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkNativeMapViewProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkNativeMapViewProvider.kt\ncom/disney/wdpro/park/map/ParkNativeMapViewProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,174:1\n1563#2:175\n1634#2,3:176\n*S KotlinDebug\n*F\n+ 1 ParkNativeMapViewProvider.kt\ncom/disney/wdpro/park/map/ParkNativeMapViewProvider\n*L\n104#1:175\n104#1:176,3\n*E\n"})
public final class h implements bl.i {
    private static final long CAMERA_RETRY_MS = 100;
    private static final float DEFAULT_ZOOM = 16.0f;
    private static final int MAX_CAMERA_ATTEMPTS = 10;

    @NotNull
    private final w facilityType;

    @NotNull
    private final Provider<com.disney.wdpro.facilityui.maps.provider.a> mapProviderFactory;
    public static final int $stable = 8;

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/park/map/h$b;", "Landroidx/lifecycle/e0;", "<init>", "()V", "Landroidx/lifecycle/u$b;", PaymentsConstants.CARDHOLDER_STATE, "", "a", "(Landroidx/lifecycle/u$b;)V", "Landroidx/lifecycle/g0;", "registry", "Landroidx/lifecycle/g0;", "Landroidx/lifecycle/u;", "getLifecycle", "()Landroidx/lifecycle/u;", "lifecycle", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class b implements e0 {

        @NotNull
        private final g0 registry = new g0(this);

        public final void a(@NotNull u.b state) {
            Intrinsics.checkNotNullParameter(state, PaymentsConstants.CARDHOLDER_STATE);
            this.registry.n(state);
        }

        @NotNull
        public u getLifecycle() {
            return this.registry;
        }
    }

    @JvmOverloads
    public h(@NotNull Provider<com.disney.wdpro.facilityui.maps.provider.a> provider, @NotNull w wVar) {
        Intrinsics.checkNotNullParameter(provider, "mapProviderFactory");
        Intrinsics.checkNotNullParameter(wVar, "facilityType");
        this.mapProviderFactory = provider;
        this.facilityType = wVar;
    }

    private final q g(List<? extends p> coords) {
        double latitude = ((p) CollectionsKt.first(coords)).getLatitude();
        double latitude2 = ((p) CollectionsKt.first(coords)).getLatitude();
        double longitude = ((p) CollectionsKt.first(coords)).getLongitude();
        double longitude2 = ((p) CollectionsKt.first(coords)).getLongitude();
        for (p pVar : coords) {
            if (pVar.getLatitude() < latitude) {
                latitude = pVar.getLatitude();
            }
            if (pVar.getLatitude() > latitude2) {
                latitude2 = pVar.getLatitude();
            }
            if (pVar.getLongitude() < longitude) {
                longitude = pVar.getLongitude();
            }
            if (pVar.getLongitude() > longitude2) {
                longitude2 = pVar.getLongitude();
            }
        }
        return new q(new p(latitude, longitude), new p(latitude2, longitude2));
    }

    private final w0<p, x> h(List<bl.b> pins) {
        w0.a aVarE = w0.E();
        for (bl.b bVar : pins) {
            Facility.Builder builderId = new Facility.Builder().id(bVar.d());
            String strC = bVar.c();
            if (strC == null) {
                strC = "";
            }
            aVarE.f(new p(bVar.a(), bVar.b()), new v(builderId.name(strC).latitude(bVar.a()).longitude(bVar.b()).build(), this.facilityType));
        }
        w0<p, x> w0VarE = aVarE.e();
        Intrinsics.checkNotNullExpressionValue(w0VarE, "build(...)");
        return w0VarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(Ref.ObjectRef objectRef, FinderClusterItem finderClusterItem) {
        objectRef.element = finderClusterItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(Ref.ObjectRef objectRef, Function1 function1, po.d dVar) {
        x facility;
        String id;
        FinderClusterItem finderClusterItem = (FinderClusterItem) objectRef.element;
        if (finderClusterItem == null || (facility = finderClusterItem.getFacility()) == null || (id = facility.getId()) == null) {
            return;
        }
        function1.invoke(id);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(com.disney.wdpro.facilityui.maps.provider.a aVar, b bVar) {
        aVar.onPause();
        aVar.onStop();
        aVar.onDestroy();
        bVar.a(u.b.DESTROYED);
        return Unit.INSTANCE;
    }

    private final void l(com.disney.wdpro.facilityui.maps.provider.a provider, List<bl.b> pins, int width, int height) {
        List<bl.b> list = pins;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (bl.b bVar : list) {
            arrayList.add(new p(bVar.a(), bVar.b()));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            provider.moveCamera((p) CollectionsKt.first(arrayList), DEFAULT_ZOOM);
        } else {
            provider.moveCamera(g(arrayList), width, height);
        }
    }

    private final void m(final ViewGroup mapView, final com.disney.wdpro.facilityui.maps.provider.a provider, final List<bl.b> pins, final int attempt) {
        if (pins.isEmpty()) {
            return;
        }
        mapView.post(new Runnable() { // from class: com.disney.wdpro.park.map.f
            @Override // java.lang.Runnable
            public final void run() {
                h.o(mapView, attempt, this, provider, pins);
            }
        });
    }

    static /* synthetic */ void n(h hVar, ViewGroup viewGroup, com.disney.wdpro.facilityui.maps.provider.a aVar, List list, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        hVar.m(viewGroup, aVar, list, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(final ViewGroup viewGroup, final int i, final h hVar, final com.disney.wdpro.facilityui.maps.provider.a aVar, final List list) {
        if (viewGroup.getWidth() != 0 && viewGroup.getHeight() != 0) {
            hVar.l(aVar, list, viewGroup.getWidth(), viewGroup.getHeight());
        } else if (i < 10) {
            viewGroup.postDelayed(new Runnable() { // from class: com.disney.wdpro.park.map.g
                @Override // java.lang.Runnable
                public final void run() {
                    h.p(this.a, viewGroup, aVar, list, i);
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(h hVar, ViewGroup viewGroup, com.disney.wdpro.facilityui.maps.provider.a aVar, List list, int i) {
        hVar.m(viewGroup, aVar, list, i + 1);
    }

    @NotNull
    public bl.h a(@NotNull Context context, @NotNull bl.a config, @NotNull final Function1<? super String, Unit> onPinSelected) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onPinSelected, "onPinSelected");
        Object obj = this.mapProviderFactory.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        final com.disney.wdpro.facilityui.maps.provider.a aVar = (com.disney.wdpro.facilityui.maps.provider.a) obj;
        final b bVar = new b();
        View viewInflate = LayoutInflater.from(context).inflate(aVar.mapLayoutResourceId(), (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        aVar.onCreate(new Bundle(), viewGroup, bVar);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        aVar.setOnFacilitySelectedListener(new po.e() { // from class: com.disney.wdpro.park.map.c
            public final void C(FinderClusterItem finderClusterItem) {
                h.i(objectRef, finderClusterItem);
            }
        });
        aVar.setOnInfoWindowClickListener(new com.disney.wdpro.facilityui.maps.provider.a.b() { // from class: com.disney.wdpro.park.map.d
            public final void k(po.d dVar) {
                h.j(objectRef, onPinSelected, dVar);
            }
        });
        aVar.setFacilities(h(config.a()));
        aVar.showFacilityPin();
        bVar.a(u.b.RESUMED);
        aVar.onStart();
        aVar.onResume();
        n(this, viewGroup, aVar, config.a(), 0, 8, null);
        return new bl.h(viewGroup, new Function0() { // from class: com.disney.wdpro.park.map.e
            public final Object invoke() {
                return h.k(aVar, bVar);
            }
        });
    }

    public /* synthetic */ h(Provider provider, w wVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(provider, (i & 2) != 0 ? a.INSTANCE : wVar);
    }
}
