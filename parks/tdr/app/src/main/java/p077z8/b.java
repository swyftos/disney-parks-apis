package p077z8;

import Ca.e;
import Q8.ContentTimeAvailableEntry;
import Q8.ContentTimeRangeEntry;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;

/* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lz8/b;", "", "LQ8/c;", "timeRange", "Lw8/b;", "p", "(LQ8/c;)Lw8/b;", "LQ8/a;", "timeEntry", "u", "(LQ8/a;)Lw8/b;", "v", "()Lw8/b;", "f", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: z8.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$clearContentOfferSelection$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class C0226a extends l implements Ka.l<e<? super p066w8.a>, Object> {
            int j;

            C0226a(e<? super C0226a> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new C0226a(eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p066w8.a> eVar) {
                return ((C0226a) create(eVar)).invokeSuspend(G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return z8.a.b.a;
            }
        }

        /* JADX INFO: renamed from: z8.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$clearContentTimeAvailableEntryRequestInProcess$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class C0227b extends l implements Ka.l<e<? super p066w8.a>, Object> {
            int j;

            C0227b(e<? super C0227b> eVar) {
                super(1, eVar);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new C0227b(eVar);
            }

            @Override // Ka.l
            public final Object invoke(e<? super p066w8.a> eVar) {
                return ((C0227b) create(eVar)).invokeSuspend(G.a);
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Da.b.f();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                return z8.a.d.a;
            }
        }

        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$selectContentOffer$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class c extends l implements Ka.l<e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ ContentTimeRangeEntry k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(ContentTimeRangeEntry contentTimeRangeEntry, e<? super c> eVar) {
                super(1, eVar);
                this.k = contentTimeRangeEntry;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new c(this.k, eVar);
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
                return new p077z8.a.ContentOfferSelected(this.k);
            }
        }

        /* JADX INFO: compiled from: ContentTimeSelectScreenCreator.kt */
        @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.timeselect.ContentTimeSelectScreenCreator$updateContentTimeAvailableEntryRequestInProcess$1", f = "ContentTimeSelectScreenCreator.kt", l = {}, m = "invokeSuspend")
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
        static final class d extends l implements Ka.l<e<? super p066w8.a>, Object> {
            int j;
            final /* synthetic */ ContentTimeAvailableEntry k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(ContentTimeAvailableEntry contentTimeAvailableEntry, e<? super d> eVar) {
                super(1, eVar);
                this.k = contentTimeAvailableEntry;
            }

            @Override // p032kotlin.coroutines.jvm.internal.a
            public final e<G> create(e<?> eVar) {
                return new d(this.k, eVar);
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
                return new p077z8.a.ContentTimeAvailableEntryRequestInProcess(this.k);
            }
        }

        public static ActionCreate a(b bVar) {
            return new ActionCreate(new C0226a(null));
        }

        public static ActionCreate b(b bVar) {
            return new ActionCreate(new C0227b(null));
        }

        public static ActionCreate c(b bVar, ContentTimeRangeEntry timeRange) {
            C1346t.f(timeRange, "timeRange");
            return new ActionCreate(new c(timeRange, null));
        }

        public static ActionCreate d(b bVar, ContentTimeAvailableEntry timeEntry) {
            C1346t.f(timeEntry, "timeEntry");
            return new ActionCreate(new d(timeEntry, null));
        }
    }

    ActionCreate f();

    ActionCreate p(ContentTimeRangeEntry timeRange);

    ActionCreate u(ContentTimeAvailableEntry timeEntry);

    ActionCreate v();
}
