package p296w8;

import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ApplicationGeneralMasterResponseV9;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.c0;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.b4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lw8/b4;", "", "LG7/d;", "applicationLogic", "<init>", "(LG7/d;)V", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "Lv8/b;", "e", "(Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)Lv8/b;", "b", "()Lv8/b;", "f", "c", "d", "a", "LG7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5490b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final G7.d applicationLogic;

    /* JADX INFO: renamed from: w8.b4$a */
    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$clearPremierAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59123j;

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
            if (this.f59123j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return c0.b.f61629a;
        }
    }

    /* JADX INFO: renamed from: w8.b4$b */
    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$clearStandByPassAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59124j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59124j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return c0.d.f61632a;
        }
    }

    /* JADX INFO: renamed from: w8.b4$c */
    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getEntryRequestMaster$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59125j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5490b4.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59125j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new c0.EntryRequestMasterGot(C5490b4.this.applicationLogic.j());
        }
    }

    /* JADX INFO: renamed from: w8.b4$d */
    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getPremierAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59127j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f59129l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, Ca.e<? super d> eVar) {
            super(1, eVar);
            this.f59129l = bVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5490b4.this.new d(this.f59129l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            PremierAccessMasterV3 premierAccessMasterV3Kn;
            Da.b.f();
            if (this.f59127j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9I = C5490b4.this.applicationLogic.i();
            if (applicationGeneralMasterResponseV9I == null || (premierAccessMasterV3Kn = applicationGeneralMasterResponseV9I.Kn()) == null) {
                throw new DataNotFoundException();
            }
            return new c0.PremierAccessNotesDialogDataGot(premierAccessMasterV3Kn, this.f59129l);
        }
    }

    /* JADX INFO: renamed from: w8.b4$e */
    /* JADX INFO: compiled from: SpotLightDetailScreenActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.SpotLightDetailScreenActionCreator$getStandbyPassAccessNotesDialogData$1", f = "SpotLightDetailScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59130j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b f59132l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b bVar, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f59132l = bVar;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return C5490b4.this.new e(this.f59132l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p283v8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            StandbyPassMasterV2 standbyPassMasterV2Mn;
            Da.b.f();
            if (this.f59130j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9I = C5490b4.this.applicationLogic.i();
            if (applicationGeneralMasterResponseV9I == null || (standbyPassMasterV2Mn = applicationGeneralMasterResponseV9I.Mn()) == null) {
                throw new DataNotFoundException();
            }
            return new c0.StandbyPassNotesDialogDataGot(standbyPassMasterV2Mn, this.f59132l);
        }
    }

    @p139k7.a
    public C5490b4(G7.d applicationLogic) {
        C4448t.f(applicationLogic, "applicationLogic");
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
        C4448t.f(categoryType, "categoryType");
        return new ActionCreate(new d(categoryType, null));
    }

    public final ActionCreate f(jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
        C4448t.f(categoryType, "categoryType");
        return new ActionCreate(new e(categoryType, null));
    }
}
