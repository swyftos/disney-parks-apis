package p296w8;

import A7.FutureMultiAssignRequest;
import Ca.e;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.AbstractC5818w;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lw8/K0;", "", "LT7/b;", "futureMultiAssignLogic", "<init>", "(LT7/b;)V", "", "ticketNo", "Lv8/b;", "d", "(Ljava/lang/String;)Lv8/b;", "b", "()Lv8/b;", "assignMemberUuid", "c", "(Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "a", "LT7/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class K0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final T7.b futureMultiAssignLogic;

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$getFutureMultiAssignInformation$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58351j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return K0.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f58351j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            FutureMultiAssignResponse futureMultiAssignResponseD = K0.this.futureMultiAssignLogic.d();
            if (futureMultiAssignResponseD == null) {
                futureMultiAssignResponseD = new FutureMultiAssignResponse(null, null, null, null, 15, null);
            }
            return new AbstractC5818w.FutureMultiAssignUpdated(futureMultiAssignResponseD);
        }
    }

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$registerFutureMultiAssign$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58353j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58355l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58356m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, e<? super b> eVar) {
            super(1, eVar);
            this.f58355l = str;
            this.f58356m = str2;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return K0.this.new b(this.f58355l, this.f58356m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58353j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5818w.FutureMultiAssignRegistered(K0.this.futureMultiAssignLogic.f(this.f58355l, new FutureMultiAssignRequest(this.f58356m)));
        }
    }

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$requestFutureMultiAssignInformation$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58357j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58359l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, e<? super c> eVar) {
            super(1, eVar);
            this.f58359l = str;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return K0.this.new c(this.f58359l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws ServerErrorException, IOException {
            Da.b.f();
            if (this.f58357j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            FutureMultiAssignResponse futureMultiAssignResponseE = K0.this.futureMultiAssignLogic.e(this.f58359l);
            K0.this.futureMultiAssignLogic.b(futureMultiAssignResponseE);
            return new AbstractC5818w.FutureMultiAssignUpdated(futureMultiAssignResponseE);
        }
    }

    public K0(T7.b futureMultiAssignLogic) {
        C4448t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        this.futureMultiAssignLogic = futureMultiAssignLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c(String ticketNo, String assignMemberUuid) {
        C4448t.f(ticketNo, "ticketNo");
        return new ActionCreate(new b(ticketNo, assignMemberUuid, null));
    }

    public final ActionCreate d(String ticketNo) {
        C4448t.f(ticketNo, "ticketNo");
        return new ActionCreate(new c(ticketNo, null));
    }
}
