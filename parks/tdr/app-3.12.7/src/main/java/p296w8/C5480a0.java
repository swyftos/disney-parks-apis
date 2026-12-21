package p296w8;

import Ca.e;
import Q7.f;
import java.io.IOException;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.exceptions.DataNotFoundException;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p335z8.AbstractC5811o;
import p337za.G;
import p337za.s;

/* JADX INFO: renamed from: w8.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FacilityDetailCommonScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lw8/a0;", "", "LQ7/f;", "facilityLogic", "LG7/d;", "applicationLogic", "<init>", "(LQ7/f;LG7/d;)V", "", "facilityId", "Lv8/b;", "c", "(J)Lv8/b;", "d", "f", "()Lv8/b;", "e", "a", "LQ7/f;", "b", "LG7/d;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5480a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f facilityLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final G7.d applicationLogic;

    /* JADX INFO: renamed from: w8.a0$a */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FacilityDetailCommonScreenActionCreator$getAttraction$1", f = "FacilityDetailCommonScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59054j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f59056l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, e<? super a> eVar) {
            super(1, eVar);
            this.f59056l = j10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5480a0.this.new a(this.f59056l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.f59054j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            AttractionV2 attractionV2J = C5480a0.this.facilityLogic.j(this.f59056l);
            if (attractionV2J != null) {
                return new AbstractC5811o.AttractionGot(attractionV2J);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.a0$b */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FacilityDetailCommonScreenActionCreator$getEntertainment$1", f = "FacilityDetailCommonScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59057j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f59059l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, e<? super b> eVar) {
            super(1, eVar);
            this.f59059l = j10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5480a0.this.new b(this.f59059l, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws DataNotFoundException, IOException {
            Da.b.f();
            if (this.f59057j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            Entertainment entertainmentN = C5480a0.this.facilityLogic.n(this.f59059l);
            if (entertainmentN != null) {
                return new AbstractC5811o.EntertainmentGot(entertainmentN);
            }
            throw new DataNotFoundException();
        }
    }

    /* JADX INFO: renamed from: w8.a0$c */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FacilityDetailCommonScreenActionCreator$getEntryRequestMaster$1", f = "FacilityDetailCommonScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59060j;

        c(e<? super c> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5480a0.this.new c(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59060j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5811o.EntryRequestMasterGot(C5480a0.this.applicationLogic.j());
        }
    }

    /* JADX INFO: renamed from: w8.a0$d */
    /* JADX INFO: compiled from: FacilityDetailCommonScreenActionCreator.kt */
    @p144kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.FacilityDetailCommonScreenActionCreator$getPriorityPassCategory$1", f = "FacilityDetailCommonScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f59062j;

        d(e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return C5480a0.this.new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f59062j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5811o.PriorityPassCategoryGot(C5480a0.this.applicationLogic.l());
        }
    }

    public C5480a0(f facilityLogic, G7.d applicationLogic) {
        C4448t.f(facilityLogic, "facilityLogic");
        C4448t.f(applicationLogic, "applicationLogic");
        this.facilityLogic = facilityLogic;
        this.applicationLogic = applicationLogic;
    }

    public final ActionCreate c(long facilityId) {
        return new ActionCreate(new a(facilityId, null));
    }

    public final ActionCreate d(long facilityId) {
        return new ActionCreate(new b(facilityId, null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new c(null));
    }

    public final ActionCreate f() {
        return new ActionCreate(new d(null));
    }
}
