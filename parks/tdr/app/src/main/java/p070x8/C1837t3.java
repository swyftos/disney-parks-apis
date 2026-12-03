package p070x8;

import A8.Z;
import G7.m;
import Z7.e;
import android.content.Context;
import e8.n;
import jp.tokyodisneyresort.portalapp.exceptions.PushLoadingActionErrorException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;

/* JADX INFO: renamed from: x8.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PushLoadingScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lx8/t3;", "", "LZ7/e;", "loginLogic", "Le8/n;", "onlineCheckInLogic", "<init>", "(LZ7/e;Le8/n;)V", "Landroid/content/Context;", "context", "", "receiptNo", "hotelCodeValue", "Lw8/b;", "c", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "a", "LZ7/e;", "b", "Le8/n;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1837t3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e loginLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final n onlineCheckInLogic;

    /* JADX INFO: renamed from: x8.t3$b */
    /* JADX INFO: compiled from: PushLoadingScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.PushLoadingScreenActionCreator$getSmartKeyPush$1", f = "PushLoadingScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;
        final /* synthetic */ Context n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, Context context, Ca.e<? super b> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
            this.n = context;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C1837t3.this.new b(this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.PushLoadingActionErrorException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws PushLoadingActionErrorException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (!C1837t3.this.loginLogic.e().f()) {
                throw new PushLoadingActionErrorException();
            }
            m mVarE0 = C1837t3.this.onlineCheckInLogic.e0();
            if (mVarE0 != null) {
                C1837t3 c1837t3 = C1837t3.this;
                Context context = this.n;
                c1837t3.onlineCheckInLogic.A(context);
                c1837t3.onlineCheckInLogic.k0(context, mVarE0);
            }
            return new Z.SmartKeyDataGot(C1837t3.this.onlineCheckInLogic.N(this.l, this.m));
        }
    }

    public C1837t3(e loginLogic, n onlineCheckInLogic) {
        C1346t.f(loginLogic, "loginLogic");
        C1346t.f(onlineCheckInLogic, "onlineCheckInLogic");
        this.loginLogic = loginLogic;
        this.onlineCheckInLogic = onlineCheckInLogic;
    }

    public final ActionCreate c(Context context, String receiptNo, String hotelCodeValue) {
        C1346t.f(context, "context");
        C1346t.f(receiptNo, "receiptNo");
        C1346t.f(hotelCodeValue, "hotelCodeValue");
        return new ActionCreate(new b(receiptNo, hotelCodeValue, context, null));
    }
}
