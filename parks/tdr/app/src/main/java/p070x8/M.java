package p070x8;

import A8.AbstractC0276k;
import Ca.e;
import R7.h;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.Entertainment;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityMaster;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.coroutines.jvm.internal.f;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;

/* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lx8/M;", "", "Lp8/q;", "ticketLogic", "<init>", "(Lp8/q;)V", "", "showId", "", "stageId", "areaId", "entryRequestGroupId", "Lw8/b;", "b", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lw8/b;", "", "position", "c", "(I)Lw8/b;", "a", "Lp8/q;", "()Lp8/q;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class M {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestInfoActionCreator$initialize$1", f = "EntryRequestInfoActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ long l;
        final /* synthetic */ String m;
        final /* synthetic */ String n;
        final /* synthetic */ String o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j, String str, String str2, String str3, e<? super a> eVar) {
            super(1, eVar);
            this.l = j;
            this.m = str;
            this.n = str2;
            this.o = str3;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return M.this.new a(this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List listR = M.this.getTicketLogic().R();
            long j = this.l;
            String str = this.m;
            String str2 = this.n;
            String str3 = this.o;
            Iterator it = listR.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                h hVar = (h) next;
                if (hVar.l() == j && C1346t.a(hVar.n(), str) && C1346t.a(hVar.b(), str2) && C1346t.a(hVar.e(), str3)) {
                    break;
                }
            }
            h hVar2 = (h) next;
            if (hVar2 == null) {
                hVar2 = new h(0L, (String) null, (String) null, (String) null, (Entertainment) null, (String) null, (Date) null, (Date) null, (String) null, 0, 0, 0, (String) null, (List) null, (String) null, (String) null, (List) null, (String) null, (EntryRequestFacilityMaster) null, 524287, (C1338k) null);
            }
            return new AbstractC0276k.Initialized(hVar2);
        }
    }

    /* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestInfoActionCreator$updatePosition$1", f = "EntryRequestInfoActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ int k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, e<? super b> eVar) {
            super(1, eVar);
            this.k = i;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.k, eVar);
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
            return new AbstractC0276k.PositionChanged(this.k);
        }
    }

    public M(q ticketLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final q getTicketLogic() {
        return this.ticketLogic;
    }

    public final ActionCreate b(long showId, String stageId, String areaId, String entryRequestGroupId) {
        C1346t.f(stageId, "stageId");
        C1346t.f(areaId, "areaId");
        C1346t.f(entryRequestGroupId, "entryRequestGroupId");
        return new ActionCreate(new a(showId, stageId, areaId, entryRequestGroupId, null));
    }

    public final ActionCreate c(int position) {
        return new ActionCreate(new b(position, null));
    }
}
