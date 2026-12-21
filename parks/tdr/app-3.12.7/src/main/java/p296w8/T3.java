package p296w8;

import D7.OnlineCheckinKeyStatusResponseV4;
import Y7.e;
import android.content.Context;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.exceptions.PushLoadingActionErrorException;
import p049d8.n;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p283v8.a;
import p335z8.Z;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: PushLoadingScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lw8/T3;", "", "LY7/e;", "loginLogic", "Ld8/n;", "onlineCheckInLogic", "<init>", "(LY7/e;Ld8/n;)V", "Landroid/content/Context;", "context", "", "receiptNo", "hotelCodeValue", "Lv8/b;", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "a", "LY7/e;", "b", "Ld8/n;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class T3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e loginLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: compiled from: PushLoadingScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PushLoadingScreenActionCreator$getSmartKeyPush$1", f = "PushLoadingScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58818j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ String f58820l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58821m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ Context f58822n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, Context context, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.f58820l = str;
            this.f58821m = str2;
            this.f58822n = context;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return T3.this.new b(this.f58820l, this.f58821m, this.f58822n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws PushLoadingActionErrorException, IOException {
            Da.b.f();
            if (this.f58818j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!T3.this.loginLogic.e().f()) {
                throw new PushLoadingActionErrorException();
            }
            OnlineCheckinKeyStatusResponseV4 onlineCheckinKeyStatusResponseV4E0 = T3.this.onlineCheckInLogic.e0();
            if (onlineCheckinKeyStatusResponseV4E0 != null) {
                T3 t10 = T3.this;
                Context context = this.f58822n;
                t10.onlineCheckInLogic.A(context);
                t10.onlineCheckInLogic.k0(context, onlineCheckinKeyStatusResponseV4E0);
            }
            return new Z.SmartKeyDataGot(T3.this.onlineCheckInLogic.N(this.f58820l, this.f58821m));
        }
    }

    public T3(e loginLogic, n onlineCheckInLogic) {
        C4448t.f(loginLogic, "loginLogic");
        C4448t.f(onlineCheckInLogic, "onlineCheckInLogic");
        this.loginLogic = loginLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
    }

    public final ActionCreate c(Context context, String receiptNo, String hotelCodeValue) {
        C4448t.f(context, "context");
        C4448t.f(receiptNo, "receiptNo");
        C4448t.f(hotelCodeValue, "hotelCodeValue");
        return new ActionCreate(new b(receiptNo, hotelCodeValue, context, null));
    }
}
