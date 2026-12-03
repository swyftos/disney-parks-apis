package p070x8;

import A8.AbstractC0272g;
import D8.LocationState;
import O7.N;
import T7.h;
import U7.C1917c;
import U7.C1939o0;
import U7.C1944r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.BbqReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.Greeting;
import jp.tokyodisneyresort.portalapp.domain.data.GreetingReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.HotelReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ProgramReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.data.RestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ServiceSpot;
import jp.tokyodisneyresort.portalapp.domain.data.Shop;
import jp.tokyodisneyresort.portalapp.domain.data.ShowReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.ShowRestaurantReservationV2;
import jp.tokyodisneyresort.portalapp.domain.data.SnapPhoto;
import jp.tokyodisneyresort.portalapp.flux.stores.LocationStoreWrapper;
import jp.tokyodisneyresort.portalapp.ui.common.map.TdrClusterItem;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DetailMapActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJI\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001b\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010 \u001a\u00020\u00172\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\u00172\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u001d2\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0017¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00062"}, d2 = {"Lx8/y;", "", "LT7/f;", "facilityLogic", "Ln8/e;", "reservationLogic", "La8/c;", "clusterItemCreator", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "locationStoreWrapper", "<init>", "(LT7/f;Ln8/e;La8/c;Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;)V", "", "id", "LT7/h;", "type", "", "isSnapPhoto", "LO7/l;", "facilityCategory", "", "premierAccessLat", "premierAccessLong", "Lw8/b;", "e", "(JLT7/h;ZLO7/l;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "Lta/e;", "g", "(Ljava/lang/String;Lta/e;)Lw8/b;", "", "locationCodes", "mapTitle", "h", "(Ljava/util/List;Ljava/lang/String;)Lw8/b;", "sortedFacilityCodes", "f", "Ljp/tokyodisneyresort/portalapp/ui/common/map/m;", "clusterItem", "j", "(Ljp/tokyodisneyresort/portalapp/ui/common/map/m;)Lw8/b;", "i", "()Lw8/b;", "a", "LT7/f;", "b", "Ln8/e;", "c", "La8/c;", "d", "Ljp/tokyodisneyresort/portalapp/flux/stores/LocationStoreWrapper;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1858y {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final n8.e reservationLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final a8.c clusterItemCreator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final LocationStoreWrapper locationStoreWrapper;

    /* JADX INFO: renamed from: x8.y$a */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$loadFacility$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ h k;
        final /* synthetic */ C1858y l;
        final /* synthetic */ long m;
        final /* synthetic */ boolean n;
        final /* synthetic */ O7.l o;
        final /* synthetic */ String p;
        final /* synthetic */ String q;

        /* JADX INFO: renamed from: x8.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DetailMapActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class C0209a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[h.values().length];
                try {
                    iArr[h.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[h.c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[h.d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[h.f.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[h.e.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[h.g.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[h.i.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[h.h.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, C1858y c1858y, long j, boolean z, O7.l lVar, String str, String str2, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.k = hVar;
            this.l = c1858y;
            this.m = j;
            this.n = z;
            this.o = lVar;
            this.p = str;
            this.q = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.k, this.l, this.m, this.n, this.o, this.p, this.q, eVar);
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
            ArrayList arrayList = new ArrayList();
            String title = null;
            switch (C0209a.a[this.k.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    AttractionV2 attractionV2H = this.l.facilityLogic.h(this.m);
                    if (attractionV2H != null) {
                        arrayList.add(C1917c.c(attractionV2H, this.o, this.p, this.q));
                    } else {
                        attractionV2H = null;
                    }
                    if (attractionV2H != null) {
                        title = attractionV2H.getTitle();
                    }
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    Entertainment entertainmentL = this.l.facilityLogic.l(this.m);
                    if (entertainmentL == null) {
                        entertainmentL = null;
                    } else if (C1944r.y(entertainmentL, false, 1, null).isEmpty()) {
                        arrayList.add(entertainmentL);
                    } else {
                        arrayList.addAll(C1944r.y(entertainmentL, false, 1, null));
                    }
                    if (entertainmentL != null) {
                        title = entertainmentL.getTitle();
                    }
                    break;
                case 3:
                    Greeting greetingX = this.l.facilityLogic.x(this.m);
                    if (greetingX != null) {
                        arrayList.add(greetingX);
                    } else {
                        greetingX = null;
                    }
                    if (greetingX != null) {
                        title = greetingX.getTitle();
                    }
                    break;
                case 4:
                    Shop shopI = this.l.facilityLogic.I(this.m);
                    if (shopI != null) {
                        arrayList.add(shopI);
                    } else {
                        shopI = null;
                    }
                    if (shopI != null) {
                        title = shopI.getTitle();
                    }
                    break;
                case 5:
                    Restaurant restaurantB = this.l.facilityLogic.B(this.m);
                    if (restaurantB != null) {
                        arrayList.add(restaurantB);
                    } else {
                        restaurantB = null;
                    }
                    if (restaurantB != null) {
                        title = restaurantB.getTitle();
                    }
                    break;
                case 6:
                case 7:
                    ServiceSpot serviceSpotF = this.l.facilityLogic.F(this.m);
                    if (serviceSpotF != null) {
                        arrayList.add(serviceSpotF);
                    } else {
                        serviceSpotF = null;
                    }
                    if (serviceSpotF != null) {
                        title = serviceSpotF.getTitle();
                    }
                    break;
                case 8:
                    SnapPhoto snapPhotoM = this.l.facilityLogic.M(this.m);
                    if (snapPhotoM != null) {
                        arrayList.add(snapPhotoM);
                    } else {
                        snapPhotoM = null;
                    }
                    if (snapPhotoM != null) {
                        title = snapPhotoM.getTitle();
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            List listF = a8.c.f(this.l.clusterItemCreator, arrayList, ((LocationState) this.l.locationStoreWrapper.getStore().b()).getOpenState(), (N) null, this.n, 4, (Object) null);
            if (title == null) {
                title = "";
            }
            return new AbstractC0272g.FacilityLoaded(listF, title);
        }
    }

    /* JADX INFO: renamed from: x8.y$b */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$loadRecommendFoodsFacilities$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<String> k;
        final /* synthetic */ C1858y l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(List<String> list, C1858y c1858y, String str, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = c1858y;
            this.m = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.k, this.l, this.m, eVar);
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
            List<String> list = this.k;
            C1858y c1858y = this.l;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Restaurant restaurantC = c1858y.facilityLogic.C((String) it.next());
                if (restaurantC != null) {
                    arrayList.add(restaurantC);
                }
            }
            List listF = a8.c.f(this.l.clusterItemCreator, arrayList, ((LocationState) this.l.locationStoreWrapper.getStore().b()).getOpenState(), (N) null, false, 12, (Object) null);
            return new AbstractC0272g.TpsRecommendFoodsFacilitiesLoaded(listF, this.m, !listF.isEmpty() ? (TdrClusterItem) listF.get(0) : null);
        }
    }

    /* JADX INFO: renamed from: x8.y$c */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$loadReservation$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ p058ta.e k;
        final /* synthetic */ C1858y l;
        final /* synthetic */ String m;

        /* JADX INFO: renamed from: x8.y$c$a */
        /* JADX INFO: compiled from: DetailMapActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[p058ta.e.values().length];
                try {
                    iArr[p058ta.e.BBQ.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p058ta.e.GREETING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[p058ta.e.HOTEL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[p058ta.e.PROGRAM.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[p058ta.e.RESTAURANT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[p058ta.e.SHOW.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[p058ta.e.SHOW_RESTAURANT.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(p058ta.e eVar, C1858y c1858y, String str, Ca.e<? super c> eVar2) {
            super(1, eVar2);
            this.k = eVar;
            this.l = c1858y;
            this.m = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.k, this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ArrayList arrayList = new ArrayList();
            String strCn = null;
            switch (a.a[this.k.ordinal()]) {
                case WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY /* 1 */:
                    BbqReservationV2 bbqReservationV2H = this.l.reservationLogic.h(this.m);
                    if (bbqReservationV2H != null) {
                        arrayList.add(bbqReservationV2H);
                    } else {
                        bbqReservationV2H = null;
                    }
                    if (bbqReservationV2H != null) {
                        strCn = bbqReservationV2H.cn();
                    }
                    break;
                case WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK /* 2 */:
                    GreetingReservationV2 greetingReservationV2I = this.l.reservationLogic.i(this.m);
                    if (greetingReservationV2I != null) {
                        arrayList.add(greetingReservationV2I);
                    } else {
                        greetingReservationV2I = null;
                    }
                    if (greetingReservationV2I != null) {
                        strCn = greetingReservationV2I.getTitle();
                    }
                    break;
                case 3:
                    HotelReservationV2 hotelReservationV2J = this.l.reservationLogic.j(this.m);
                    if (hotelReservationV2J != null) {
                        arrayList.add(hotelReservationV2J);
                    } else {
                        hotelReservationV2J = null;
                    }
                    if (hotelReservationV2J != null) {
                        strCn = hotelReservationV2J.getTitle();
                    }
                    break;
                case 4:
                    ProgramReservationV2 programReservationV2L = this.l.reservationLogic.l(this.m);
                    if (programReservationV2L != null) {
                        arrayList.add(programReservationV2L);
                    } else {
                        programReservationV2L = null;
                    }
                    if (programReservationV2L != null) {
                        strCn = programReservationV2L.en();
                    }
                    break;
                case 5:
                    RestaurantReservationV2 restaurantReservationV2P = this.l.reservationLogic.p(this.m);
                    if (restaurantReservationV2P != null) {
                        arrayList.add(restaurantReservationV2P);
                    } else {
                        restaurantReservationV2P = null;
                    }
                    if (restaurantReservationV2P != null) {
                        strCn = restaurantReservationV2P.gn();
                    }
                    break;
                case 6:
                    ShowReservationV2 showReservationV2Q = this.l.reservationLogic.q(this.m);
                    if (showReservationV2Q != null) {
                        Entertainment entertainmentFn = showReservationV2Q.fn();
                        List<P7.c> listX = entertainmentFn != null ? C1944r.x(entertainmentFn, showReservationV2Q.ra()) : null;
                        p032kotlin.coroutines.jvm.internal.b.a((listX == null || listX.isEmpty()) ? arrayList.add(showReservationV2Q) : arrayList.addAll(listX));
                    }
                    if (showReservationV2Q != null) {
                        strCn = showReservationV2Q.getTitle();
                    }
                    break;
                case 7:
                    ShowRestaurantReservationV2 showRestaurantReservationV2R = this.l.reservationLogic.r(this.m);
                    if (showRestaurantReservationV2R != null) {
                        arrayList.add(showRestaurantReservationV2R);
                    } else {
                        showRestaurantReservationV2R = null;
                    }
                    if (showRestaurantReservationV2R != null) {
                        strCn = showRestaurantReservationV2R.gn();
                    }
                    break;
            }
            List listF = a8.c.f(this.l.clusterItemCreator, arrayList, ((LocationState) this.l.locationStoreWrapper.getStore().b()).getOpenState(), (N) null, false, 12, (Object) null);
            if (strCn == null) {
                strCn = "";
            }
            return new AbstractC0272g.FacilityLoaded(listF, strCn);
        }
    }

    /* JADX INFO: renamed from: x8.y$d */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$loadTpsFacilities$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<String> k;
        final /* synthetic */ C1858y l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List<String> list, C1858y c1858y, String str, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.k = list;
            this.l = c1858y;
            this.m = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(this.k, this.l, this.m, eVar);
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
            ArrayList arrayList = new ArrayList();
            List<String> list = this.k;
            C1858y c1858y = this.l;
            ArrayList<Shop> arrayList2 = new ArrayList(C1321q.v(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(c1858y.facilityLogic.K((String) it.next()));
            }
            for (Shop shop : arrayList2) {
                if (shop != null) {
                    arrayList.add(shop);
                }
            }
            List listF = a8.c.f(this.l.clusterItemCreator, C1939o0.K(arrayList), ((LocationState) this.l.locationStoreWrapper.getStore().b()).getOpenState(), (N) null, false, 12, (Object) null);
            TdrClusterItem tdrClusterItem = ((LocationState) this.l.locationStoreWrapper.getStore().b()).getIsInPark() ? (TdrClusterItem) C1939o0.B(listF, ((LocationState) this.l.locationStoreWrapper.getStore().b()).getLatlng()) : null;
            if (!listF.isEmpty() && tdrClusterItem == null) {
                tdrClusterItem = (TdrClusterItem) listF.get(0);
            }
            return new AbstractC0272g.TpsRecommendFoodsFacilitiesLoaded(listF, this.m, tdrClusterItem);
        }
    }

    /* JADX INFO: renamed from: x8.y$e */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$mapReady$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(eVar);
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
            return new AbstractC0272g.MapReadied(true);
        }
    }

    /* JADX INFO: renamed from: x8.y$f */
    /* JADX INFO: compiled from: DetailMapActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.DetailMapActionCreator$selectItem$1", f = "DetailMapActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ TdrClusterItem k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(TdrClusterItem tdrClusterItem, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = tdrClusterItem;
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
            return new AbstractC0272g.ItemSelected(this.k);
        }
    }

    public C1858y(T7.f facilityLogic, n8.e reservationLogic, a8.c clusterItemCreator, LocationStoreWrapper locationStoreWrapper) {
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(reservationLogic, "reservationLogic");
        C1346t.f(clusterItemCreator, "clusterItemCreator");
        C1346t.f(locationStoreWrapper, "locationStoreWrapper");
        this.facilityLogic = facilityLogic;
        this.reservationLogic = reservationLogic;
        this.clusterItemCreator = clusterItemCreator;
        this.locationStoreWrapper = locationStoreWrapper;
    }

    public final ActionCreate e(long id, h type, boolean isSnapPhoto, O7.l facilityCategory, String premierAccessLat, String premierAccessLong) {
        C1346t.f(type, "type");
        return new ActionCreate(new a(type, this, id, isSnapPhoto, facilityCategory, premierAccessLat, premierAccessLong, null));
    }

    public final ActionCreate f(List<String> sortedFacilityCodes, String mapTitle) {
        C1346t.f(sortedFacilityCodes, "sortedFacilityCodes");
        C1346t.f(mapTitle, "mapTitle");
        return new ActionCreate(new b(sortedFacilityCodes, this, mapTitle, null));
    }

    public final ActionCreate g(String id, p058ta.e type) {
        C1346t.f(id, "id");
        C1346t.f(type, "type");
        return new ActionCreate(new c(type, this, id, null));
    }

    public final ActionCreate h(List<String> locationCodes, String mapTitle) {
        C1346t.f(locationCodes, "locationCodes");
        C1346t.f(mapTitle, "mapTitle");
        return new ActionCreate(new d(locationCodes, this, mapTitle, null));
    }

    public final ActionCreate i() {
        return new ActionCreate(new e(null));
    }

    public final ActionCreate j(TdrClusterItem clusterItem) {
        return new ActionCreate(new f(clusterItem, null));
    }
}
