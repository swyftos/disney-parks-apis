package p296w8;

import C8.C0748g;
import Ka.a;
import R7.l;
import io.realm.W;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import p101h8.h;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p283v8.i;
import p335z8.EnumC5812p;

/* JADX INFO: renamed from: w8.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0004\b\u001b\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lw8/i0;", "", "LR7/l;", "fastPassLogic", "Lh8/h;", "priorityPassLogic", "<init>", "(LR7/l;Lh8/h;)V", "", "entitlementId", "Lkotlin/Function0;", "Lv8/i;", "LC8/g;", "p", "(Ljava/lang/String;)LKa/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "ticket", "t", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;)LKa/a;", "", "tickets", "j", "(Ljava/util/List;)LKa/a;", "r", "()LKa/a;", "n", "l", "h", "a", "LR7/l;", "b", "Lh8/h;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C5528i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final h priorityPassLogic;

    public C5528i0(l fastPassLogic, h priorityPassLogic) {
        C4448t.f(fastPassLogic, "fastPassLogic");
        C4448t.f(priorityPassLogic, "priorityPassLogic");
        this.fastPassLogic = fastPassLogic;
        this.priorityPassLogic = priorityPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i i(C5528i0 c5528i0, List list) throws IOException {
        c5528i0.priorityPassLogic.e(list);
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
        }
        return new i(new C0748g(null, null, null, arrayList, null, 23, null), EnumC5812p.CANCEL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i k(C5528i0 c5528i0, List list) throws IOException {
        c5528i0.fastPassLogic.j(list);
        ArrayList arrayList = new ArrayList(C4423q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FastPassStandardEntitlementV2) it.next()).getEntitlementId());
        }
        return new i(new C0748g(null, null, null, arrayList, null, 23, null), EnumC5812p.CANCEL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i m() {
        return new i(new C0748g(null, null, null, null, null, 31, null), EnumC5812p.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i o() {
        return new i(new C0748g(null, null, null, null, null, 31, null), EnumC5812p.DESELECT_ALL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i q(C5528i0 c5528i0, String str) throws IOException {
        List listK;
        W<FastPassStandardEntitlementV2> wHn;
        FastPassStandardV2 fastPassStandardV2S = c5528i0.fastPassLogic.s(C4423q.e(str));
        if (fastPassStandardV2S == null || (wHn = fastPassStandardV2S.Hn()) == null || (listK = C4423q.c1(wHn)) == null) {
            listK = C4423q.k();
        }
        return new i(new C0748g(null, listK, null, null, null, 29, null), EnumC5812p.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i s() {
        return new i(new C0748g(null, null, null, null, null, 31, null), EnumC5812p.SELECT_ALL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i u(FastPassStandardEntitlementV2 fastPassStandardEntitlementV2) {
        return new i(new C0748g(null, null, C4423q.e(fastPassStandardEntitlementV2), null, null, 27, null), EnumC5812p.UPDATE_SELECTED_TICKET);
    }

    public final a<i<C0748g>> h(final List<? extends FastPassStandardEntitlementV2> tickets) {
        C4448t.f(tickets, "tickets");
        return new a() { // from class: w8.e0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.i(this.f59202a, tickets);
            }
        };
    }

    public final a<i<C0748g>> j(final List<? extends FastPassStandardEntitlementV2> tickets) {
        C4448t.f(tickets, "tickets");
        return new a() { // from class: w8.f0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.k(this.f59234a, tickets);
            }
        };
    }

    public final a<i<C0748g>> l() {
        return new a() { // from class: w8.h0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.m();
            }
        };
    }

    public final a<i<C0748g>> n() {
        return new a() { // from class: w8.b0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.o();
            }
        };
    }

    public final a<i<C0748g>> p(final String entitlementId) {
        C4448t.f(entitlementId, "entitlementId");
        return new a() { // from class: w8.d0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.q(this.f59150a, entitlementId);
            }
        };
    }

    public final a<i<C0748g>> r() {
        return new a() { // from class: w8.c0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.s();
            }
        };
    }

    public final a<i<C0748g>> t(final FastPassStandardEntitlementV2 ticket) {
        C4448t.f(ticket, "ticket");
        return new a() { // from class: w8.g0
            @Override // Ka.a
            public final Object invoke() {
                return C5528i0.u(ticket);
            }
        };
    }
}
