package p296w8;

import L7.EnumC1451l;
import L7.y0;
import Q7.f;
import Q7.h;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.Restaurant;
import jp.tokyodisneyresort.portalapp.domain.realm.PushNotificationNewsRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p311xa.Z0;
import p335z8.E;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000eJ\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001f¨\u0006 "}, d2 = {"Lw8/U1;", "", "Lc8/b;", "brazeNewsLogic", "LQ7/f;", "facilityLogic", "Ls8/a;", "tpsUrlLogic", "<init>", "(Lc8/b;LQ7/f;Ls8/a;)V", "", "id", "Lv8/b;", "e", "(Ljava/lang/String;)Lv8/b;", "facilityCode", "f", "h", "()Lv8/b;", "g", "processValue", "LQ7/h;", "type", "d", "(Ljava/lang/String;LQ7/h;)Lv8/b;", "a", "Lc8/b;", "c", "()Lc8/b;", "b", "LQ7/f;", "Ls8/a;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class U1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p036c8.b brazeNewsLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final p244s8.a tpsUrlLogic;

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getFacilityCode$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58880j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ h f58881k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ U1 f58882l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58883m;

        /* JADX INFO: renamed from: w8.U1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0550a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f58884a;

            static {
                int[] iArr = new int[h.values().length];
                try {
                    iArr[h.ATTRACTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[h.ENTERTAINMENT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[h.GREETING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[h.SHOP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[h.RESTAURANT.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f58884a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, U1 u10, String str, Ca.e<? super a> eVar) {
            super(1, eVar);
            this.f58881k = hVar;
            this.f58882l = u10;
            this.f58883m = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(this.f58881k, this.f58882l, this.f58883m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            EnumC1451l enumC1451l;
            Da.b.f();
            if (this.f58880j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int i10 = C0550a.f58884a[this.f58881k.ordinal()];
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
                    throw new IllegalStateException("Unexpected Calls: " + this.f58882l);
                }
                enumC1451l = EnumC1451l.RESTAURANT;
            }
            M7.a aVarU = this.f58882l.facilityLogic.u(this.f58883m, enumC1451l);
            if (aVarU != null) {
                return new E.MessageDetailFacilityGot(aVarU);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getNews$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58885j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58887l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f58887l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U1.this.new b(this.f58887l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f58885j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            PushNotificationNewsRealmObject pushNotificationNewsRealmObjectB = U1.this.getBrazeNewsLogic().b(this.f58887l);
            return new E.MessageGot(pushNotificationNewsRealmObjectB != null ? new jp.tokyodisneyresort.portalapp.ui.news.a.BrazeNewsEntry(pushNotificationNewsRealmObjectB) : null);
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getRestaurantMenuUrl$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58888j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58890l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.f58890l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U1.this.new c(this.f58890l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            String strMn;
            Da.b.f();
            if (this.f58888j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Restaurant restaurantE = U1.this.facilityLogic.E(this.f58890l);
            if (restaurantE == null || (strMn = restaurantE.Mn()) == null) {
                throw new DataNotFoundException();
            }
            return new E.MessageDetailRestaurantMenuUrlGot(strMn);
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getTpsBaseUrl$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58891j;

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
            if (this.f58891j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String strA = Z0.a(y0.TPS_BASE);
            if (strA.length() <= 0) {
                strA = null;
            }
            if (strA != null) {
                return new E.MessageDetailTpsBaseUrlGot(strA);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: MessageDetailScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.MessageDetailScreenActionCreator$getTpsToken$1", f = "MessageDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58892j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return U1.this.new e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58892j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new E.MessageDetailTpsTokenGot(U1.this.tpsUrlLogic.h().getToken());
        }
    }

    @p139k7.a
    public U1(p036c8.b brazeNewsLogic, f facilityLogic, p244s8.a tpsUrlLogic) {
        C4448t.f(brazeNewsLogic, "brazeNewsLogic");
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(tpsUrlLogic, "tpsUrlLogic");
        this.brazeNewsLogic = brazeNewsLogic;
        this.facilityLogic = facilityLogic;
        this.tpsUrlLogic = tpsUrlLogic;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final p036c8.b getBrazeNewsLogic() {
        return this.brazeNewsLogic;
    }

    public final ActionCreate d(String processValue, h type) {
        C4448t.f(processValue, "processValue");
        C4448t.f(type, "type");
        return new ActionCreate(new a(type, this, processValue, null));
    }

    public final ActionCreate e(String id) {
        C4448t.f(id, "id");
        return new ActionCreate(new b(id, null));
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
}
