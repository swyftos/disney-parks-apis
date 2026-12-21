package p296w8;

import L7.EnumC1451l;
import L7.y0;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p311xa.Z0;
import p335z8.AbstractC5797d;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\f2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u0016J\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0016J\u001d\u0010 \u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, d2 = {"Lw8/g;", "", "Lc8/b;", "brazeNewsLogic", "LQ7/f;", "facilityLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(Lc8/b;LQ7/f;Ls8/a;)V", "Ljp/tokyodisneyresort/portalapp/ui/news/a$c;", "newsEntry", "Lv8/b;", "k", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$c;)Lv8/b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$b;", "j", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$b;)Lv8/b;", "Ljp/tokyodisneyresort/portalapp/ui/news/a$a;", "i", "(Ljp/tokyodisneyresort/portalapp/ui/news/a$a;)Lv8/b;", "d", "()Lv8/b;", "", "facilityCode", "f", "(Ljava/lang/String;)Lv8/b;", "h", "g", "processValue", "LQ7/h;", "type", "e", "(Ljava/lang/String;LQ7/h;)Lv8/b;", "a", "Lc8/b;", "b", "LQ7/f;", "c", "Ls8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5515g {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p036c8.b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final Q7.f facilityLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p244s8.a tpsUrlLogic;

    /* JADX INFO: renamed from: w8.g$a */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$clearBrazeRoutingSaved$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59244j;

        a(Ca.e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59244j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC5797d.C0599d.f61638a;
        }
    }

    /* JADX INFO: renamed from: w8.g$b */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getFacilityCode$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59245j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Q7.h f59246k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5515g f59247l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59248m;

        /* JADX INFO: renamed from: w8.g$b$a */
        /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f59249a;

            static {
                int[] iArr = new int[Q7.h.values().length];
                try {
                    iArr[Q7.h.ATTRACTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Q7.h.ENTERTAINMENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Q7.h.GREETING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Q7.h.SHOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Q7.h.RESTAURANT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f59249a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Q7.h hVar, C5515g c5515g, String str, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f59246k = hVar;
            this.f59247l = c5515g;
            this.f59248m = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(this.f59246k, this.f59247l, this.f59248m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            EnumC1451l enumC1451l;
            Da.b.f();
            if (this.f59245j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i10 = a.f59249a[this.f59246k.ordinal()];
            if (i10 == 1) {
                enumC1451l = EnumC1451l.ATTRACTION;
            } else if (i10 == 2) {
                enumC1451l = EnumC1451l.ENTERTAINMENT;
            } else if (i10 == 3) {
                enumC1451l = EnumC1451l.GREETING;
            } else if (i10 == 4) {
                enumC1451l = EnumC1451l.SHOP;
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException("Unexpected Calls: " + this.f59247l);
                }
                enumC1451l = EnumC1451l.RESTAURANT;
            }
            M7.a aVarU = this.f59247l.facilityLogic.u(this.f59248m, enumC1451l);
            if (aVarU != null) {
                return new AbstractC5797d.BrazeFacilityGot(aVarU);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.g$c */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getRestaurantMenuUrl$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59250j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59252l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.f59252l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5515g.this.new c(this.f59252l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            String strMn;
            Da.b.f();
            if (this.f59250j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Restaurant restaurantE = C5515g.this.facilityLogic.E(this.f59252l);
            if (restaurantE == null || (strMn = restaurantE.Mn()) == null) {
                throw new DataNotFoundException();
            }
            return new AbstractC5797d.BrazeRestaurantMenuUrlGot(strMn);
        }
    }

    /* JADX INFO: renamed from: w8.g$d */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getTpsBaseUrl$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59253j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            Da.b.f();
            if (this.f59253j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String strA = Z0.a(y0.TPS_BASE);
            if (strA.length() <= 0) {
                strA = null;
            }
            if (strA != null) {
                return new AbstractC5797d.BrazeTpsBaseUrlGot(strA);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.g$e */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$getTpsToken$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59254j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5515g.this.new e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59254j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5797d.BrazeTpsTokenUrlGot(C5515g.this.tpsUrlLogic.h().getToken());
        }
    }

    /* JADX INFO: renamed from: w8.g$f */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$handleBrazeBannerContentCard$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class f extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59256j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard f59257k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeBannerContentCard brazeBannerContentCard, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f59257k = brazeBannerContentCard;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.f59257k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59256j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5797d.BrazeActionTypeRouting(this.f59257k);
        }
    }

    /* JADX INFO: renamed from: w8.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$handleBrazeDeeplink$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class C0556g extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59258j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink f59259k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0556g(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeDeepLink brazeDeepLink, Ca.e<? super C0556g> eVar) {
            super(1, eVar);
            this.f59259k = brazeDeepLink;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new C0556g(this.f59259k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((C0556g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59258j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5797d.BrazeActionTypeRouting(this.f59259k);
        }
    }

    /* JADX INFO: renamed from: w8.g$h */
    /* JADX INFO: compiled from: BrazeRoutingActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.BrazeRoutingActionCreator$saveBrazeNotification$1", f = "BrazeRoutingActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class h extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59260j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry f59261k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ C5515g f59262l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry, C5515g c5515g, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.f59261k = brazeNewsEntry;
            this.f59262l = c5515g;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.f59261k, this.f59262l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59260j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry brazeNewsEntry = this.f59261k;
            if (brazeNewsEntry != null) {
                this.f59262l.brazeNewsLogic.d(brazeNewsEntry);
            }
            return new AbstractC5797d.BrazeActionTypeRouting(this.f59261k);
        }
    }

    @p139k7.a
    public C5515g(p036c8.b brazeNewsLogic, Q7.f facilityLogic, p244s8.a tpsUrlLogic) {
        C4448t.f(brazeNewsLogic, "brazeNewsLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(tpsUrlLogic, "tpsUrlLogic");
        this.brazeNewsLogic = brazeNewsLogic;
        this.facilityLogic = facilityLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    public final ActionCreate d() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate e(String processValue, Q7.h type) {
        C4448t.f(processValue, "processValue");
        C4448t.f(type, "type");
        return new ActionCreate(new b(type, this, processValue, null));
    }

    public final ActionCreate f(String facilityCode) {
        C4448t.f(facilityCode, "facilityCode");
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
        return new ActionCreate(new C0556g(newsEntry, null));
    }

    public final ActionCreate k(jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry newsEntry) {
        return new ActionCreate(new h(newsEntry, this, null));
    }
}
