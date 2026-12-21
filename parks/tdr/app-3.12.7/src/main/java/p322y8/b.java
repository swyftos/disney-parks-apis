package p322y8;

import Ca.e;
import P8.ContentTimeAvailableEntry;
import P8.ContentTimeRangeEntry;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p283v8.ActionCreate;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Ly8/b;", "", "LP8/c;", "timeRange", "Lv8/b;", "w", "(LP8/c;)Lv8/b;", "LP8/a;", "timeEntry", "m", "(LP8/a;)Lv8/b;", "s", "()Lv8/b;", "e", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: y8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$clearContentOfferSelection$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class C0587a extends l implements Ka.l<e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60961j;

            C0587a(e<? super C0587a> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new C0587a(eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p283v8.a> eVar) {
                return ((C0587a) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60961j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return y8.a.b.f60958a;
            }
        }

        /* JADX INFO: renamed from: y8.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$clearContentTimeAvailableEntryRequestInProcess$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class C0588b extends l implements Ka.l<e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60962j;

            C0588b(e<? super C0588b> eVar) {
                super(1, eVar);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new C0588b(eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p283v8.a> eVar) {
                return ((C0588b) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60962j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return y8.a.d.f60960a;
            }
        }

        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$selectContentOffer$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class c extends l implements Ka.l<e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60963j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ ContentTimeRangeEntry f60964k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(ContentTimeRangeEntry contentTimeRangeEntry, e<? super c> eVar) {
                super(1, eVar);
                this.f60964k = contentTimeRangeEntry;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new c(this.f60964k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p283v8.a> eVar) {
                return ((c) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60963j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p322y8.a.ContentOfferSelected(this.f60964k);
            }
        }

        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$updateContentTimeAvailableEntryRequestInProcess$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
        static final class d extends l implements Ka.l<e<? super p283v8.a>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f60965j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ ContentTimeAvailableEntry f60966k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(ContentTimeAvailableEntry contentTimeAvailableEntry, e<? super d> eVar) {
                super(1, eVar);
                this.f60966k = contentTimeAvailableEntry;
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new d(this.f60966k, eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p283v8.a> eVar) {
                return ((d) create(eVar)).invokeSuspend(G.f62060a);
            }

            @Override // p144kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.f60965j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return new p322y8.a.ContentTimeAvailableEntryRequestInProcess(this.f60966k);
            }
        }

        public static ActionCreate a(b bVar) {
            return new ActionCreate(new C0587a(null));
        }

        public static ActionCreate b(b bVar) {
            return new ActionCreate(new C0588b(null));
        }

        public static ActionCreate c(b bVar, ContentTimeRangeEntry timeRange) {
            C4448t.f(timeRange, "timeRange");
            return new ActionCreate(new c(timeRange, null));
        }

        public static ActionCreate d(b bVar, ContentTimeAvailableEntry timeEntry) {
            C4448t.f(timeEntry, "timeEntry");
            return new ActionCreate(new d(timeEntry, null));
        }
    }

    ActionCreate e();

    ActionCreate m(ContentTimeAvailableEntry timeEntry);

    ActionCreate s();

    ActionCreate w(ContentTimeRangeEntry timeRange);
}
