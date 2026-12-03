package p070x8;

import A8.AbstractC0277l;
import Da.b;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p066w8.a;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0016\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lx8/N;", "", "LR7/e;", "entryRequestLogic", "<init>", "(LR7/e;)V", "Lx8/N$b;", "initializeParams", "Lw8/b;", "d", "(Lx8/N$b;)Lw8/b;", "", "additionalSeatNum", "f", "(Ljava/lang/Integer;)Lw8/b;", "c", "()Lw8/b;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "offerOption", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;)Lw8/b;", "a", "LR7/e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class N {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final R7.e entryRequestLogic;

    /* JADX INFO: renamed from: x8.N$b, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \r2\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lx8/N$b;", "", "", "selectedShowId", "", "selectedShowStageId", "selectedShowAreaId", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "b", "()J", "c", "()Ljava/lang/String;", "d", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getSelectedShowId", "Ljava/lang/String;", "getSelectedShowStageId", "getSelectedShowAreaId", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class InitializeParams {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InitializeParams e = new InitializeParams(-1, "", "");

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final long selectedShowId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String selectedShowStageId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final String selectedShowAreaId;

        /* JADX INFO: renamed from: x8.N$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lx8/N$b$a;", "", "<init>", "()V", "Lx8/N$b;", "EMPTY", "Lx8/N$b;", "a", "()Lx8/N$b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C1338k c1338k) {
                this();
            }

            public final InitializeParams a() {
                return InitializeParams.e;
            }

            private Companion() {
            }
        }

        public InitializeParams(long j, String selectedShowStageId, String selectedShowAreaId) {
            C1346t.f(selectedShowStageId, "selectedShowStageId");
            C1346t.f(selectedShowAreaId, "selectedShowAreaId");
            this.selectedShowId = j;
            this.selectedShowStageId = selectedShowStageId;
            this.selectedShowAreaId = selectedShowAreaId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getSelectedShowId() {
            return this.selectedShowId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getSelectedShowStageId() {
            return this.selectedShowStageId;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSelectedShowAreaId() {
            return this.selectedShowAreaId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitializeParams)) {
                return false;
            }
            InitializeParams initializeParams = (InitializeParams) other;
            return this.selectedShowId == initializeParams.selectedShowId && C1346t.a(this.selectedShowStageId, initializeParams.selectedShowStageId) && C1346t.a(this.selectedShowAreaId, initializeParams.selectedShowAreaId);
        }

        public int hashCode() {
            return (((Long.hashCode(this.selectedShowId) * 31) + this.selectedShowStageId.hashCode()) * 31) + this.selectedShowAreaId.hashCode();
        }

        public String toString() {
            return "InitializeParams(selectedShowId=" + this.selectedShowId + ", selectedShowStageId=" + this.selectedShowStageId + ", selectedShowAreaId=" + this.selectedShowAreaId + ")";
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$decreaseAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC0277l.a.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$increaseAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC0277l.b.a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$initialize$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ InitializeParams k;
        final /* synthetic */ N l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InitializeParams initializeParams, N n, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.k = initializeParams;
            this.l = n;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.k, this.l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            EntryRequestFacilityStage entryRequestFacilityStage;
            EntryRequestAreaInfo entryRequestAreaInfo;
            W wLn;
            W wBn;
            Object next;
            W wPn;
            Object next2;
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            InitializeParams initializeParams = this.k;
            long selectedShowId = initializeParams.getSelectedShowId();
            String selectedShowStageId = initializeParams.getSelectedShowStageId();
            String selectedShowAreaId = initializeParams.getSelectedShowAreaId();
            EntryRequestFacilityV2 entryRequestFacilityV2G = this.l.entryRequestLogic.g(selectedShowId);
            Object obj2 = null;
            if (entryRequestFacilityV2G == null || (wPn = entryRequestFacilityV2G.pn()) == null) {
                entryRequestFacilityStage = null;
            } else {
                Iterator it = wPn.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!C1346t.a(((EntryRequestFacilityStage) next2).in(), selectedShowStageId));
                entryRequestFacilityStage = (EntryRequestFacilityStage) next2;
            }
            if (entryRequestFacilityStage == null || (wBn = entryRequestFacilityStage.bn()) == null) {
                entryRequestAreaInfo = null;
            } else {
                Iterator it2 = wBn.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!C1346t.a(((EntryRequestAreaInfo) next).getId(), selectedShowAreaId));
                entryRequestAreaInfo = (EntryRequestAreaInfo) next;
            }
            if (entryRequestFacilityV2G != null && (wLn = entryRequestFacilityV2G.ln()) != null) {
                for (Object obj3 : wLn) {
                    if (((EntryRequestSeatTypeInfo) obj3).en() == (entryRequestAreaInfo != null ? entryRequestAreaInfo.Zm() : null)) {
                        obj2 = obj3;
                        break;
                    }
                }
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = (EntryRequestSeatTypeInfo) obj2;
                if (entryRequestSeatTypeInfo != null) {
                    return new AbstractC0277l.Initialized(entryRequestSeatTypeInfo);
                }
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$selectOfferOption$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ EntryRequestOfferOption k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(EntryRequestOfferOption entryRequestOfferOption, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.k = entryRequestOfferOption;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0277l.OfferOptionSelected(this.k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$setAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends l implements Ka.l<Ca.e<? super a>, Object> {
        int j;
        final /* synthetic */ Integer k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Integer num, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.k = num;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC0277l.AdditionalSeatSet(this.k);
        }
    }

    @o7.a
    public N(R7.e entryRequestLogic) {
        C1346t.f(entryRequestLogic, "entryRequestLogic");
        this.entryRequestLogic = entryRequestLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate c() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate d(InitializeParams initializeParams) {
        C1346t.f(initializeParams, "initializeParams");
        return new ActionCreate(new e(initializeParams, this, null));
    }

    public final ActionCreate e(EntryRequestOfferOption offerOption) {
        C1346t.f(offerOption, "offerOption");
        return new ActionCreate(new f(offerOption, null));
    }

    public final ActionCreate f(Integer additionalSeatNum) {
        return new ActionCreate(new g(additionalSeatNum, null));
    }
}
