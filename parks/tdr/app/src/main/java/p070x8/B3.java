package p070x8;

import A8.c0;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV8;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lx8/B3;", "", "LJ7/c;", "applicationLogic", "<init>", "(LJ7/c;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lw8/b;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lw8/b;", "b", "()Lw8/b;", "f", "c", "d", "a", "LJ7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class B3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final J7.c applicationLogic;

    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$clearPremierAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        a(Ca.e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return c0.b.a;
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$clearStandByPassAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return c0.d.a;
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getEntryRequestMaster$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return B3.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new c0.EntryRequestMasterGot(B3.this.applicationLogic.e());
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getPremierAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.l = bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return B3.this.new d(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            PremierAccessMasterV3 premierAccessMasterV3Bn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8C = B3.this.applicationLogic.c();
            if (applicationGeneralMasterResponseV8C == null || (premierAccessMasterV3Bn = applicationGeneralMasterResponseV8C.bn()) == null) {
                throw new DataNotFoundException();
            }
            return new c0.PremierAccessNotesDialogDataGot(premierAccessMasterV3Bn, this.l);
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getStandbyPassAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.l = bVar;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return B3.this.new e(this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException */
        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException {
            StandbyPassMaster standbyPassMasterDn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8C = B3.this.applicationLogic.c();
            if (applicationGeneralMasterResponseV8C == null || (standbyPassMasterDn = applicationGeneralMasterResponseV8C.dn()) == null) {
                throw new DataNotFoundException();
            }
            return new c0.StandbyPassNotesDialogDataGot(standbyPassMasterDn, this.l);
        }
    }

    @o7.a
    public B3(J7.c applicationLogic) {
        C1346t.f(applicationLogic, "applicationLogic");
        this.applicationLogic = applicationLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate c() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate d() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate e(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(categoryType, "categoryType");
        return new ActionCreate(new d(categoryType, null));
    }

    public final ActionCreate f(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C1346t.f(categoryType, "categoryType");
        return new ActionCreate(new e(categoryType, null));
    }
}
