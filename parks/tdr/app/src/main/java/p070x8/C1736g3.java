package p070x8;

import A8.T;
import O7.N;
import U7.C1939o0;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p018ga.PhotoMapTdrClusterItem;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p042o9.N1;
import p066w8.ActionCreate;
import p079za.G;
import p079za.q;
import p079za.s;

/* JADX INFO: renamed from: x8.g3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010#\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b'\u0010(J#\u0010-\u001a\u00020\u000e2\u0014\u0010,\u001a\u0010\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+\u0018\u00010)¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00103¨\u00064"}, d2 = {"Lx8/g3;", "", "LT7/f;", "facilityLogic", "La8/c;", "clusterItemCreator", "Lg8/f;", "parkLogic", "<init>", "(LT7/f;La8/c;Lg8/f;)V", "LO7/N;", "parkDisplayed", "Lg8/a;", "openState", "Lw8/b;", "f", "(LO7/N;Lg8/a;)Lw8/b;", "Lo9/N1;", "mapMode", "c", "(Lo9/N1;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "g", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)Lw8/b;", "d", "()Lw8/b;", "", "LP7/a;", "allSnapPhotoFacilities", "parkType", "Lta/g;", "sortType", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "e", "(Ljava/util/List;LO7/N;Lta/g;Lcom/google/android/gms/maps/model/LatLng;)Lw8/b;", "h", "(LO7/N;)Lw8/b;", "i", "(Lta/g;)Lw8/b;", "Lza/q;", "", "", "restoreData", "j", "(Lza/q;)Lw8/b;", "a", "LT7/f;", "b", "La8/c;", "Lg8/f;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1736g3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a8.c clusterItemCreator;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final g8.f parkLogic;

    /* JADX INFO: renamed from: x8.g3$a */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$changeMapMode$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ N1 k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(N1 n1, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = n1;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.MapModeChanged(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g3$b */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$getAllSnapPhoto$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1736g3.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.AllSnapPhotoFacilitiesGot(T7.f.R(C1736g3.this.facilityLogic, (N) null, 1, (Object) null));
        }
    }

    /* JADX INFO: renamed from: x8.g3$c */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$getSnapPhotoListData$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<P7.a> k;
        final /* synthetic */ p058ta.g l;
        final /* synthetic */ LatLng m;
        final /* synthetic */ N n;

        /* JADX INFO: renamed from: x8.g3$c$a */
        /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[p058ta.g.values().length];
                try {
                    iArr[p058ta.g.f.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p058ta.g.g.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p058ta.g.h.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p058ta.g.i.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List<? extends P7.a> list, p058ta.g gVar, LatLng latLng, N n, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = gVar;
            this.m = latLng;
            this.n = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            List listQ;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<P7.a> list = this.k;
            N n = this.n;
            List arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((P7.a) obj2).K6() == n) {
                    arrayList.add(obj2);
                }
            }
            int i = a.a[this.l.ordinal()];
            if (i == 1) {
                arrayList = C1939o0.F(arrayList);
            } else if (i == 2) {
                arrayList = C1939o0.X(arrayList, null, 1, null);
            } else if (i == 3) {
                arrayList = C1939o0.T(arrayList);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                LatLng latLng = this.m;
                if (latLng != null && (listQ = C1939o0.Q(arrayList, latLng.a, latLng.b)) != null) {
                    arrayList = listQ;
                }
            }
            return new T.SnapPhotoListDataGot(arrayList);
        }
    }

    /* JADX INFO: renamed from: x8.g3$d */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$getSnapPhotoTdrClusterItems$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ g8.a l;
        final /* synthetic */ N m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(g8.a aVar, N n, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = aVar;
            this.m = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1736g3.this.new d(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List listQ = C1736g3.this.facilityLogic.Q((N) null);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listQ) {
                if (obj2 instanceof P7.c) {
                    arrayList.add(obj2);
                }
            }
            return new T.SnapPhotoTdrClusterItemsGot(new PhotoMapTdrClusterItem(C1736g3.this.clusterItemCreator.e(C1939o0.K(arrayList), this.l, this.m, true), C1736g3.this.facilityLogic.A(), C1736g3.this.facilityLogic.S()));
        }
    }

    /* JADX INFO: renamed from: x8.g3$e */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$selectClusterItem$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ TdrClusterItem k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(TdrClusterItem tdrClusterItem, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = tdrClusterItem;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.ClusterItemSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g3$f */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$selectPark$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ N k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(N n, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.ParkTypeSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g3$g */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$selectSortType$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ p058ta.g k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(p058ta.g gVar, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = gVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.SortTypeSelected(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g3$h */
    /* JADX INFO: compiled from: PhotoMapScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PhotoMapScreenActionCreator$setScrollRestoreData$1", f = "PhotoMapScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ q<Integer, Boolean> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(q<Integer, Boolean> qVar, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = qVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new T.ScrollRestoreSet(this.k);
        }
    }

    public C1736g3(T7.f facilityLogic, a8.c clusterItemCreator, g8.f parkLogic) {
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(clusterItemCreator, "clusterItemCreator");
        C1346t.f(parkLogic, "parkLogic");
        this.facilityLogic = facilityLogic;
        this.clusterItemCreator = clusterItemCreator;
        this.parkLogic = parkLogic;
    }

    public final ActionCreate c(N1 mapMode) {
        C1346t.f(mapMode, "mapMode");
        return new ActionCreate(new a(mapMode, null));
    }

    public final ActionCreate d() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate e(List<? extends P7.a> allSnapPhotoFacilities, N parkType, p058ta.g sortType, LatLng latLng) {
        C1346t.f(allSnapPhotoFacilities, "allSnapPhotoFacilities");
        C1346t.f(parkType, "parkType");
        C1346t.f(sortType, "sortType");
        return new ActionCreate(new c(allSnapPhotoFacilities, sortType, latLng, parkType, null));
    }

    public final ActionCreate f(N parkDisplayed, g8.a openState) {
        C1346t.f(parkDisplayed, "parkDisplayed");
        C1346t.f(openState, "openState");
        return new ActionCreate(new d(openState, parkDisplayed, null));
    }

    public final ActionCreate g(TdrClusterItem clusterItem) {
        return new ActionCreate(new e(clusterItem, null));
    }

    public final ActionCreate h(N parkType) {
        C1346t.f(parkType, "parkType");
        return new ActionCreate(new f(parkType, null));
    }

    public final ActionCreate i(p058ta.g sortType) {
        C1346t.f(sortType, "sortType");
        return new ActionCreate(new g(sortType, null));
    }

    public final ActionCreate j(q<Integer, Boolean> restoreData) {
        return new ActionCreate(new h(restoreData, null));
    }
}
