package p296w8;

import Ca.e;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.exceptions.ServerErrorException;
import jp.tokyodisneyresort.portalapp.domain.realm.RadioNodeTokenRealmObject;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.M;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.w3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lw8/w3;", "", "Li8/c;", "radioNodeLogic", "<init>", "(Li8/c;)V", "Lv8/b;", "d", "()Lv8/b;", "b", "", "isEnable", "c", "(Z)Lv8/b;", "e", "a", "Li8/c;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5612w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final p114i8.c radioNodeLogic;

    /* JADX INFO: renamed from: w8.w3$a */
    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$getRadioNodeToken$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59670j;

        a(e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5612w3.this.new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.f59670j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = C5612w3.this.radioNodeLogic.d();
            if (radioNodeTokenRealmObjectD != null) {
                return new M.RadioNodeTokenGot(radioNodeTokenRealmObjectD);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.w3$b */
    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$requestOptInPreferenceUpdate$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59672j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f59674l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z10, e<? super b> eVar) {
            super(1, eVar);
            this.f59674l = z10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5612w3.this.new b(this.f59674l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59672j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5612w3.this.radioNodeLogic.j(this.f59674l);
            return new M.OptInPreferenceUpdated(true);
        }
    }

    /* JADX INFO: renamed from: w8.w3$c */
    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$requestRadioNodeToken$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59675j;

        c(e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5612w3.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, ServerErrorException, IOException {
            Da.b.f();
            if (this.f59675j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5612w3.this.radioNodeLogic.f(C5612w3.this.radioNodeLogic.e());
            RadioNodeTokenRealmObject radioNodeTokenRealmObjectD = C5612w3.this.radioNodeLogic.d();
            if (radioNodeTokenRealmObjectD != null) {
                return new M.RadioNodeTokenGot(radioNodeTokenRealmObjectD);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.w3$d */
    /* JADX INFO: compiled from: NotificationSettingsScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.NotificationSettingsScreenActionCreator$updateLocalOptInPreference$1", f = "NotificationSettingsScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59677j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f59679l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, e<? super d> eVar) {
            super(1, eVar);
            this.f59679l = z10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5612w3.this.new d(this.f59679l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Da.b.f();
            if (this.f59677j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            C5612w3.this.radioNodeLogic.h(this.f59679l);
            return M.a.f61441a;
        }
    }

    @p139k7.a
    public C5612w3(p114i8.c radioNodeLogic) {
        C4448t.f(radioNodeLogic, "radioNodeLogic");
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
