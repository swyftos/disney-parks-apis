package p296w8;

import Y7.e;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.h0;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.p4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Tvc2WebViewActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lw8/p4;", "", "LY7/e;", "loginLogic", "<init>", "(LY7/e;)V", "Lv8/b;", "c", "()Lv8/b;", "b", "a", "LY7/e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5574p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e loginLogic;

    /* JADX INFO: renamed from: w8.p4$a */
    /* JADX INFO: compiled from: Tvc2WebViewActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.Tvc2WebViewActionCreator$clearLoginSession$1", f = "Tvc2WebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59543j;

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
            if (this.f59543j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return h0.a.f61699a;
        }
    }

    /* JADX INFO: renamed from: w8.p4$b */
    /* JADX INFO: compiled from: Tvc2WebViewActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.Tvc2WebViewActionCreator$getLoginSession$1", f = "Tvc2WebViewActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59544j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5574p4.this.new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59544j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new h0.LoginSessionGot(C5574p4.this.loginLogic.e());
        }
    }

    public C5574p4(e loginLogic) {
        C4448t.f(loginLogic, "loginLogic");
        this.loginLogic = loginLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c() {
        return new ActionCreate(new b(null));
    }
}
