package p296w8;

import Da.b;
import io.realm.W;
import java.util.Iterator;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestAreaInfo;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestOfferOption;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestSeatTypeInfo;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p283v8.a;
import p335z8.AbstractC5805l;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0002\u0016\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lw8/N;", "", "LO7/e;", "entryRequestLogic", "<init>", "(LO7/e;)V", "Lw8/N$b;", "initializeParams", "Lv8/b;", "d", "(Lw8/N$b;)Lv8/b;", "", "additionalSeatNum", "f", "(Ljava/lang/Integer;)Lv8/b;", "c", "()Lv8/b;", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;", "offerOption", "e", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestOfferOption;)Lv8/b;", "a", "LO7/e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final O7.e entryRequestLogic;

    /* JADX INFO: renamed from: w8.N$b, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u0000 \r2\u00020\u0001:\u0001\u0016B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001b\u0010\f¨\u0006\u001c"}, d2 = {"Lw8/N$b;", "", "", "selectedShowId", "", "selectedShowStageId", "selectedShowAreaId", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "b", "()J", "c", "()Ljava/lang/String;", "d", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getSelectedShowId", "Ljava/lang/String;", "getSelectedShowStageId", "getSelectedShowAreaId", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class InitializeParams {

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final InitializeParams f58417e = new InitializeParams(-1, "", "");

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final long selectedShowId;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final String selectedShowStageId;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final String selectedShowAreaId;

        /* JADX INFO: renamed from: w8.N$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lw8/N$b$a;", "", "<init>", "()V", "Lw8/N$b;", "EMPTY", "Lw8/N$b;", "a", "()Lw8/N$b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C4440k c4440k) {
                this();
            }

            public final InitializeParams a() {
                return InitializeParams.f58417e;
            }

            private Companion() {
            }
        }

        public InitializeParams(long j10, String selectedShowStageId, String selectedShowAreaId) {
            C4448t.f(selectedShowStageId, "selectedShowStageId");
            C4448t.f(selectedShowAreaId, "selectedShowAreaId");
            this.selectedShowId = j10;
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
            return this.selectedShowId == initializeParams.selectedShowId && C4448t.a(this.selectedShowStageId, initializeParams.selectedShowStageId) && C4448t.a(this.selectedShowAreaId, initializeParams.selectedShowAreaId);
        }

        public int hashCode() {
            return (((Long.hashCode(this.selectedShowId) * 31) + this.selectedShowStageId.hashCode()) * 31) + this.selectedShowAreaId.hashCode();
        }

        public String toString() {
            return "InitializeParams(selectedShowId=" + this.selectedShowId + ", selectedShowStageId=" + this.selectedShowStageId + ", selectedShowAreaId=" + this.selectedShowAreaId + ")";
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$decreaseAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58421j;

        c(Ca.e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58421j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC5805l.a.f61747a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$increaseAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58422j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58422j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return AbstractC5805l.b.f61748a;
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$initialize$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class e extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58423j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ InitializeParams f58424k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ N f58425l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InitializeParams initializeParams, N n10, Ca.e<? super e> eVar) {
            super(1, eVar);
            this.f58424k = initializeParams;
            this.f58425l = n10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new e(this.f58424k, this.f58425l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            EntryRequestFacilityStage entryRequestFacilityStage;
            EntryRequestAreaInfo entryRequestAreaInfo;
            W<EntryRequestSeatTypeInfo> wRn;
            W<EntryRequestAreaInfo> wHn;
            EntryRequestAreaInfo next;
            W<EntryRequestFacilityStage> wVn;
            EntryRequestFacilityStage next2;
            b.f();
            if (this.f58423j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            InitializeParams initializeParams = this.f58424k;
            long selectedShowId = initializeParams.getSelectedShowId();
            String selectedShowStageId = initializeParams.getSelectedShowStageId();
            String selectedShowAreaId = initializeParams.getSelectedShowAreaId();
            EntryRequestFacilityV2 entryRequestFacilityV2G = this.f58425l.entryRequestLogic.g(selectedShowId);
            EntryRequestSeatTypeInfo entryRequestSeatTypeInfo = null;
            if (entryRequestFacilityV2G == null || (wVn = entryRequestFacilityV2G.Vn()) == null) {
                entryRequestFacilityStage = null;
            } else {
                Iterator<EntryRequestFacilityStage> it = wVn.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!C4448t.a(next2.On(), selectedShowStageId));
                entryRequestFacilityStage = next2;
            }
            if (entryRequestFacilityStage == null || (wHn = entryRequestFacilityStage.Hn()) == null) {
                entryRequestAreaInfo = null;
            } else {
                Iterator<EntryRequestAreaInfo> it2 = wHn.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!C4448t.a(next.getId(), selectedShowAreaId));
                entryRequestAreaInfo = next;
            }
            if (entryRequestFacilityV2G != null && (wRn = entryRequestFacilityV2G.Rn()) != null) {
                for (EntryRequestSeatTypeInfo entryRequestSeatTypeInfo2 : wRn) {
                    if (entryRequestSeatTypeInfo2.Kn() == (entryRequestAreaInfo != null ? entryRequestAreaInfo.Fn() : null)) {
                        entryRequestSeatTypeInfo = entryRequestSeatTypeInfo2;
                        break;
                    }
                }
                EntryRequestSeatTypeInfo entryRequestSeatTypeInfo3 = entryRequestSeatTypeInfo;
                if (entryRequestSeatTypeInfo3 != null) {
                    return new AbstractC5805l.Initialized(entryRequestSeatTypeInfo3);
                }
            }
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$selectOfferOption$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class f extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58426j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ EntryRequestOfferOption f58427k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(EntryRequestOfferOption entryRequestOfferOption, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.f58427k = entryRequestOfferOption;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new f(this.f58427k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58426j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5805l.OfferOptionSelected(this.f58427k);
        }
    }

    /* JADX INFO: compiled from: EntryRequestPreConfirmScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestPreConfirmScreenActionCreator$setAdditionalSeat$1", f = "EntryRequestPreConfirmScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class g extends l implements Ka.l<Ca.e<? super a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58428j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ Integer f58429k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Integer num, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.f58429k = num;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new g(this.f58429k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            b.f();
            if (this.f58428j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5805l.AdditionalSeatSet(this.f58429k);
        }
    }

    @p139k7.a
    public N(O7.e entryRequestLogic) {
        C4448t.f(entryRequestLogic, "entryRequestLogic");
        this.entryRequestLogic = entryRequestLogic;
    }

    public final ActionCreate b() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate c() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate d(InitializeParams initializeParams) {
        C4448t.f(initializeParams, "initializeParams");
        return new ActionCreate(new e(initializeParams, this, null));
    }

    public final ActionCreate e(EntryRequestOfferOption offerOption) {
        C4448t.f(offerOption, "offerOption");
        return new ActionCreate(new f(offerOption, null));
    }

    public final ActionCreate f(Integer additionalSeatNum) {
        return new ActionCreate(new g(additionalSeatNum, null));
    }
}
