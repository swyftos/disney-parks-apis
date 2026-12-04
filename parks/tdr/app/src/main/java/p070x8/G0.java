package p070x8;

import A8.AbstractC0290w;
import Ca.e;
import D7.i;
import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignUser;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignedMember;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lx8/G0;", "", "LW7/b;", "futureMultiAssignLogic", "<init>", "(LW7/b;)V", "", "ticketNo", "Lw8/b;", "d", "(Ljava/lang/String;)Lw8/b;", "b", "()Lw8/b;", "assignMemberUuid", "c", "(Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "a", "LW7/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class G0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final W7.b futureMultiAssignLogic;

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$getFutureMultiAssignInformation$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return G0.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            FutureMultiAssignResponse futureMultiAssignResponseD = G0.this.futureMultiAssignLogic.d();
            if (futureMultiAssignResponseD == null) {
                futureMultiAssignResponseD = new FutureMultiAssignResponse((String) null, (FutureMultiAssignUser) null, (FutureMultiAssignedMember) null, (W) null, 15, (C1338k) null);
            }
            return new AbstractC0290w.FutureMultiAssignUpdated(futureMultiAssignResponseD);
        }
    }

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$registerFutureMultiAssign$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ String m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, e<? super b> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = str2;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return G0.this.new b(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0290w.FutureMultiAssignRegistered(G0.this.futureMultiAssignLogic.f(this.l, new i(this.m)));
        }
    }

    /* JADX INFO: compiled from: FutureMultiAssignScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FutureMultiAssignScreenActionCreator$requestFutureMultiAssignInformation$1", f = "FutureMultiAssignScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, e<? super c> eVar) {
            super(1, eVar);
            this.l = str;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return G0.this.new c(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            FutureMultiAssignResponse futureMultiAssignResponseE = G0.this.futureMultiAssignLogic.e(this.l);
            G0.this.futureMultiAssignLogic.b(futureMultiAssignResponseE);
            return new AbstractC0290w.FutureMultiAssignUpdated(futureMultiAssignResponseE);
        }
    }

    public G0(W7.b futureMultiAssignLogic) {
        C1346t.f(futureMultiAssignLogic, "futureMultiAssignLogic");
        this.futureMultiAssignLogic = futureMultiAssignLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c(String ticketNo, String assignMemberUuid) {
        C1346t.f(ticketNo, "ticketNo");
        return new ActionCreate(new b(ticketNo, assignMemberUuid, null));
    }

    public final ActionCreate d(String ticketNo) {
        C1346t.f(ticketNo, "ticketNo");
        return new ActionCreate(new c(ticketNo, null));
    }
}
