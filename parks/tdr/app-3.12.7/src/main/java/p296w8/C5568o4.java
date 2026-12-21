package p296w8;

import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.g0;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\rJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u001d\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\rJ%\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lw8/o4;", "", "Ls8/a;", "tpsUrlLogic", "<init>", "(Ls8/a;)V", "", "baseUrl", "Lv8/b;", "h", "(Ljava/lang/String;)Lv8/b;", "keyword", "g", "(Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "barcodeValue", "b", "deepLinkQuery", "d", "e", "tpsToken", "articleUrl", "f", "token", "itemCode", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "a", "Ls8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5568o4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p244s8.a tpsUrlLogic;

    /* JADX INFO: renamed from: w8.o4$a */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createBarcodeSearchUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59491j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59493l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59494m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, String str2, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.f59493l = str;
            this.f59494m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new a(this.f59493l, this.f59494m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59491j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.BarcodeSearchUrlCreated(C5568o4.this.tpsUrlLogic.c(this.f59493l, this.f59494m, C5568o4.this.tpsUrlLogic.h().getToken()));
        }
    }

    /* JADX INFO: renamed from: w8.o4$b */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createBrazeGoodsUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59495j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59497l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59498m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f59499n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, String str3, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f59497l = str;
            this.f59498m = str2;
            this.f59499n = str3;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new b(this.f59497l, this.f59498m, this.f59499n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59495j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.BrazeGoodsUrlCreated(C5568o4.this.tpsUrlLogic.d(this.f59497l, this.f59498m, this.f59499n));
        }
    }

    /* JADX INFO: renamed from: w8.o4$c */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createDeepLinkUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59500j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59502l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59503m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, String str2, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.f59502l = str;
            this.f59503m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new c(this.f59502l, this.f59503m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59500j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.DeepLinkUrlCreated(C5568o4.this.tpsUrlLogic.a(this.f59502l, this.f59503m, C5568o4.this.tpsUrlLogic.h().getToken()));
        }
    }

    /* JADX INFO: renamed from: w8.o4$d */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createPurchaseHistoryUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59504j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59506l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f59506l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new d(this.f59506l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59504j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.PurchaseHistoryUrlCreated(C5568o4.this.tpsUrlLogic.b(this.f59506l, C5568o4.this.tpsUrlLogic.h().getToken()));
        }
    }

    /* JADX INFO: renamed from: w8.o4$e */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createRecommendGoodsUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59507j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59509l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59510m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(String str, String str2, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f59509l = str;
            this.f59510m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new e(this.f59509l, this.f59510m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59507j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.RecommendGoodsUrlCreated(C5568o4.this.tpsUrlLogic.e(this.f59509l, this.f59510m));
        }
    }

    /* JADX INFO: renamed from: w8.o4$f */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createSearchUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class f extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59511j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59513l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f59514m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(String str, String str2, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f59513l = str;
            this.f59514m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new f(this.f59513l, this.f59514m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59511j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.SearchUrlCreated(C5568o4.this.tpsUrlLogic.f(this.f59513l, this.f59514m, C5568o4.this.tpsUrlLogic.h().getToken()));
        }
    }

    /* JADX INFO: renamed from: w8.o4$g */
    /* JADX INFO: compiled from: TpsWebViewActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.TpsWebViewActionCreator$createTopUrl$1", f = "TpsWebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class g extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59515j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f59517l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.f59517l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5568o4.this.new g(this.f59517l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59515j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new g0.TopUrlCreated(C5568o4.this.tpsUrlLogic.g(this.f59517l, C5568o4.this.tpsUrlLogic.h().getToken()));
        }
    }

    public C5568o4(p244s8.a tpsUrlLogic) {
        C4448t.f(tpsUrlLogic, "tpsUrlLogic");
        this.tpsUrlLogic = tpsUrlLogic;
    }

    public final ActionCreate b(String baseUrl, String barcodeValue) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(barcodeValue, "barcodeValue");
        return new ActionCreate(new a(baseUrl, barcodeValue, null));
    }

    public final ActionCreate c(String token, String itemCode, String baseUrl) {
        C4448t.f(token, "token");
        C4448t.f(itemCode, "itemCode");
        C4448t.f(baseUrl, "baseUrl");
        return new ActionCreate(new b(baseUrl, token, itemCode, null));
    }

    public final ActionCreate d(String baseUrl, String deepLinkQuery) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(deepLinkQuery, "deepLinkQuery");
        return new ActionCreate(new c(baseUrl, deepLinkQuery, null));
    }

    public final ActionCreate e(String baseUrl) {
        C4448t.f(baseUrl, "baseUrl");
        return new ActionCreate(new d(baseUrl, null));
    }

    public final ActionCreate f(String tpsToken, String articleUrl) {
        C4448t.f(tpsToken, "tpsToken");
        C4448t.f(articleUrl, "articleUrl");
        return new ActionCreate(new e(articleUrl, tpsToken, null));
    }

    public final ActionCreate g(String baseUrl, String keyword) {
        C4448t.f(baseUrl, "baseUrl");
        C4448t.f(keyword, "keyword");
        return new ActionCreate(new f(baseUrl, keyword, null));
    }

    public final ActionCreate h(String baseUrl) {
        C4448t.f(baseUrl, "baseUrl");
        return new ActionCreate(new g(baseUrl, null));
    }
}
