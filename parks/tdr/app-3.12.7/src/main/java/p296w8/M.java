package p296w8;

import Ca.e;
import O7.WinningEntryRequest;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.l;
import p144kotlin.jvm.internal.C4448t;
import p205p8.C;
import p283v8.ActionCreate;
import p335z8.AbstractC5804k;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, d2 = {"Lw8/M;", "", "Lp8/C;", "ticketLogic", "<init>", "(Lp8/C;)V", "", "showId", "", "stageId", "areaId", "entryRequestGroupId", "Lv8/b;", "b", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lv8/b;", "", "position", "c", "(I)Lv8/b;", "a", "Lp8/C;", "()Lp8/C;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C ticketLogic;

    /* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestInfoActionCreator$initialize$1", f = "EntryRequestInfoActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class a extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58397j;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ long f58399l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ String f58400m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f58401n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f58402o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, String str, String str2, String str3, e<? super a> eVar) {
            super(1, eVar);
            this.f58399l = j10;
            this.f58400m = str;
            this.f58401n = str2;
            this.f58402o = str3;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return M.this.new a(this.f58399l, this.f58400m, this.f58401n, this.f58402o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws IOException {
            Object next;
            Da.b.f();
            if (this.f58397j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            List<WinningEntryRequest> listY = M.this.getTicketLogic().Y();
            long j10 = this.f58399l;
            String str = this.f58400m;
            String str2 = this.f58401n;
            String str3 = this.f58402o;
            Iterator<T> it = listY.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                WinningEntryRequest winningEntryRequest = (WinningEntryRequest) next;
                if (winningEntryRequest.getShowId() == j10 && C4448t.a(winningEntryRequest.getStageId(), str) && C4448t.a(winningEntryRequest.getAreaId(), str2) && C4448t.a(winningEntryRequest.getEntryGroupId(), str3)) {
                    break;
                }
            }
            WinningEntryRequest winningEntryRequest2 = (WinningEntryRequest) next;
            if (winningEntryRequest2 == null) {
                winningEntryRequest2 = new WinningEntryRequest(0L, null, null, null, null, null, null, null, null, 0, 0, 0, null, null, null, null, null, null, null, 524287, null);
            }
            return new AbstractC5804k.Initialized(winningEntryRequest2);
        }
    }

    /* JADX INFO: compiled from: EntryRequestInfoActionCreator.kt */
    @f(c = "jp.tokyodisneyresort.portalapp.flux.actions.EntryRequestInfoActionCreator$updatePosition$1", f = "EntryRequestInfoActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lv8/a;", "<anonymous>", "()Lv8/a;"}, k = 3, mv = {2, 1, 0})
    static final class b extends l implements Ka.l<e<? super p283v8.a>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f58403j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ int f58404k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i10, e<? super b> eVar) {
            super(1, eVar);
            this.f58404k = i10;
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final e<G> create(e<?> eVar) {
            return new b(this.f58404k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(e<? super p283v8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.f58403j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new AbstractC5804k.PositionChanged(this.f58404k);
        }
    }

    public M(C ticketLogic) {
        C4448t.f(ticketLogic, "ticketLogic");
        this.ticketLogic = ticketLogic;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C getTicketLogic() {
        return this.ticketLogic;
    }

    public final ActionCreate b(long showId, String stageId, String areaId, String entryRequestGroupId) {
        C4448t.f(stageId, "stageId");
        C4448t.f(areaId, "areaId");
        C4448t.f(entryRequestGroupId, "entryRequestGroupId");
        return new ActionCreate(new a(showId, stageId, areaId, entryRequestGroupId, null));
    }

    public final ActionCreate c(int position) {
        return new ActionCreate(new b(position, null));
    }
}
