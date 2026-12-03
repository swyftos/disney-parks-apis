package p070x8;

import A8.M;
import Ca.e;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lx8/W2;", "", "Lj8/c;", "radioNodeLogic", "<init>", "(Lj8/c;)V", "Lw8/b;", "d", "()Lw8/b;", "b", "", "isEnable", "c", "(Z)Lw8/b;", "e", "a", "Lj8/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class W2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final j8.c radioNodeLogic;

    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$getRadioNodeToken$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return W2.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = W2.this.radioNodeLogic.d();
            if (radioNodeTokenRealmObjectD != null) {
                return new M.RadioNodeTokenGot(radioNodeTokenRealmObjectD);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$requestOptInPreferenceUpdate$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z, e<? super b> eVar) {
            super(1, eVar);
            this.l = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return W2.this.new b(this.l, eVar);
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
            W2.this.radioNodeLogic.j(this.l);
            return new M.OptInPreferenceUpdated(true);
        }
    }

    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$requestRadioNodeToken$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;

        c(e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return W2.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            W2.this.radioNodeLogic.f(W2.this.radioNodeLogic.e());
            RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = W2.this.radioNodeLogic.d();
            if (radioNodeTokenRealmObjectD != null) {
                return new M.RadioNodeTokenGot(radioNodeTokenRealmObjectD);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$updateLocalOptInPreference$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ boolean l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z, e<? super d> eVar) {
            super(1, eVar);
            this.l = z;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return W2.this.new d(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            W2.this.radioNodeLogic.h(this.l);
            return M.a.a;
        }
    }

    @o7.a
    public W2(j8.c radioNodeLogic) {
        C1346t.f(radioNodeLogic, "radioNodeLogic");
        this.radioNodeLogic = radioNodeLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c(boolean isEnable) {
        return new ActionCreate(new b(isEnable, null));
    }

    public final ActionCreate d() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate e(boolean isEnable) {
        return new ActionCreate(new d(isEnable, null));
    }
}
