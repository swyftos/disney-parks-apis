package p070x8;

import A8.AbstractC0269d;
import U7.y0;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0016J\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lx8/g;", "", "Ld8/b;", "brazeNewsLogic", "LT7/f;", "facilityLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(Ld8/b;LT7/f;Ls8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "newsEntry", "Lw8/b;", "k", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$c;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "j", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$b;)Lw8/b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "i", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$a;)Lw8/b;", "d", "()Lw8/b;", "", "facilityCode", "f", "(Ljava/lang/String;)Lw8/b;", "h", "g", "processValue", "LT7/h;", "type", "e", "(Ljava/lang/String;LT7/h;)Lw8/b;", "a", "Ld8/b;", "b", "LT7/f;", "c", "Ls8/a;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1732g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final d8.b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final T7.f facilityLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final s8.a tpsUrlLogic;

    /* JADX INFO: renamed from: x8.g$a */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$clearBrazeRoutingSaved$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        a(Ca.e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(eVar);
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
            return AbstractC0269d.C0003d.a;
        }
    }

    /* JADX INFO: renamed from: x8.g$b */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getFacilityCode$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ T7.h k;
        final /* synthetic */ C1732g l;
        final /* synthetic */ String m;

        /* JADX INFO: renamed from: x8.g$b$a */
        /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[T7.h.values().length];
                try {
                    iArr[T7.h.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[T7.h.c.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[T7.h.d.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[T7.h.f.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[T7.h.e.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(T7.h hVar, C1732g c1732g, String str, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.k = hVar;
            this.l = c1732g;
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

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            O7.l lVar;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i = a.a[this.k.ordinal()];
            if (i == 1) {
                lVar = O7.l.b;
            } else if (i == 2) {
                lVar = O7.l.c;
            } else if (i == 3) {
                lVar = O7.l.d;
            } else if (i == 4) {
                lVar = O7.l.e;
            } else {
                if (i != 5) {
                    throw new IllegalStateException("Unexpected Calls: " + this.l);
                }
                lVar = O7.l.f;
            }
            P7.a aVarS = this.l.facilityLogic.s(this.m, lVar);
            if (aVarS != null) {
                return new AbstractC0269d.BrazeFacilityGot(aVarS);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: x8.g$c */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getRestaurantMenuUrl$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1732g.this.new c(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            String strGn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Restaurant restaurantC = C1732g.this.facilityLogic.C(this.l);
            if (restaurantC == null || (strGn = restaurantC.gn()) == null) {
                throw new DataNotFoundException();
            }
            return new AbstractC0269d.BrazeRestaurantMenuUrlGot(strGn);
        }
    }

    /* JADX INFO: renamed from: x8.g$d */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getTpsBaseUrl$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String strA = y0.a(O7.y0.j);
            if (strA.length() <= 0) {
                strA = null;
            }
            if (strA != null) {
                return new AbstractC0269d.BrazeTpsBaseUrlGot(strA);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: x8.g$e */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getTpsToken$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1732g.this.new e(eVar);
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
            return new AbstractC0269d.BrazeTpsTokenUrlGot(C1732g.this.tpsUrlLogic.h().a());
        }
    }

    /* JADX INFO: renamed from: x8.g$f */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$handleBrazeBannerContentCard$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard brazeBannerContentCard, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = brazeBannerContentCard;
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
            return new AbstractC0269d.BrazeActionTypeRouting(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$handleBrazeDeeplink$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class C0200g extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0200g(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink brazeDeepLink, Ca.e<? super C0200g> eVar) {
            super(1, eVar);
            this.k = brazeDeepLink;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C0200g(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((C0200g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0269d.BrazeActionTypeRouting(this.k);
        }
    }

    /* JADX INFO: renamed from: x8.g$h */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$saveBrazeNotification$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry k;
        final /* synthetic */ C1732g l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry, C1732g c1732g, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = brazeNewsEntry;
            this.l = c1732g;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, this.l, eVar);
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
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry = this.k;
            if (brazeNewsEntry != null) {
                this.l.brazeNewsLogic.d(brazeNewsEntry);
            }
            return new AbstractC0269d.BrazeActionTypeRouting(this.k);
        }
    }

    @o7.a
    public C1732g(d8.b brazeNewsLogic, T7.f facilityLogic, s8.a tpsUrlLogic) {
        C1346t.f(brazeNewsLogic, "brazeNewsLogic");
        C1346t.f(facilityLogic, "facilityLogic");
        C1346t.f(tpsUrlLogic, "tpsUrlLogic");
        this.brazeNewsLogic = brazeNewsLogic;
        this.facilityLogic = facilityLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    public final ActionCreate d() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate e(String processValue, T7.h type) {
        C1346t.f(processValue, "processValue");
        C1346t.f(type, "type");
        return new ActionCreate(new b(type, this, processValue, null));
    }

    public final ActionCreate f(String facilityCode) {
        C1346t.f(facilityCode, "facilityCode");
        return new ActionCreate(new c(facilityCode, null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate h() {
        return new ActionCreate(new e(null));
    }

    public final ActionCreate i(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard newsEntry) {
        return new ActionCreate(new f(newsEntry, null));
    }

    public final ActionCreate j(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink newsEntry) {
        return new ActionCreate(new C0200g(newsEntry, null));
    }

    public final ActionCreate k(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry newsEntry) {
        return new ActionCreate(new h(newsEntry, this, null));
    }
}
