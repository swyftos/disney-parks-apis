package p070x8;

import A8.EnumC0284p;
import D8.C0305g;
import Ka.a;
import U7.l;
import i8.h;
import io.realm.W;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: x8.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u0019\u0010\u0018J\u0019\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n¢\u0006\u0004\b\u001a\u0010\u0018J'\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013¢\u0006\u0004\b\u001b\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lx8/e0;", "", "LU7/l;", "fastPassLogic", "Li8/h;", "priorityPassLogic", "<init>", "(LU7/l;Li8/h;)V", "", "entitlementId", "Lkotlin/Function0;", "Lw8/h;", "LD8/g;", "p", "(Ljava/lang/String;)LKa/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "ticket", "t", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;)LKa/a;", "", "tickets", "j", "(Ljava/util/List;)LKa/a;", "r", "()LKa/a;", "n", "l", "h", "a", "LU7/l;", "b", "Li8/h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1723e0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l fastPassLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final h priorityPassLogic;

    public C1723e0(l fastPassLogic, h priorityPassLogic) {
        C1346t.f(fastPassLogic, "fastPassLogic");
        C1346t.f(priorityPassLogic, "priorityPassLogic");
        this.fastPassLogic = fastPassLogic;
        this.priorityPassLogic = priorityPassLogic;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h i(C1723e0 c1723e0, List list) {
        c1723e0.priorityPassLogic.e(list);
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FastPassStandardEntitlementV2) it.next()).rl());
        }
        return new p066w8.h(new C0305g(null, null, null, arrayList, null, 23, null), EnumC0284p.CANCEL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h k(C1723e0 c1723e0, List list) {
        c1723e0.fastPassLogic.j(list);
        ArrayList arrayList = new ArrayList(C1321q.v(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((FastPassStandardEntitlementV2) it.next()).rl());
        }
        return new p066w8.h(new C0305g(null, null, null, arrayList, null, 23, null), EnumC0284p.CANCEL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h m() {
        return new p066w8.h(new C0305g(null, null, null, null, null, 31, null), EnumC0284p.CLEAR_ERROR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h o() {
        return new p066w8.h(new C0305g(null, null, null, null, null, 31, null), EnumC0284p.DESELECT_ALL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h q(C1723e0 c1723e0, String str) {
        List listK;
        W wBn;
        FastPassStandardV2 fastPassStandardV2S = c1723e0.fastPassLogic.s(C1321q.e(str));
        if (fastPassStandardV2S == null || (wBn = fastPassStandardV2S.bn()) == null || (listK = C1321q.c1(wBn)) == null) {
            listK = C1321q.k();
        }
        return new p066w8.h(new C0305g(null, listK, null, null, null, 29, null), EnumC0284p.INITIALIZE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h s() {
        return new p066w8.h(new C0305g(null, null, null, null, null, 31, null), EnumC0284p.SELECT_ALL_TICKETS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p066w8.h u(FastPassStandardEntitlementV2 fastPassStandardEntitlementV2) {
        return new p066w8.h(new C0305g(null, null, C1321q.e(fastPassStandardEntitlementV2), null, null, 27, null), EnumC0284p.UPDATE_SELECTED_TICKET);
    }

    public final a<p066w8.h<C0305g>> h(final List<? extends FastPassStandardEntitlementV2> tickets) {
        C1346t.f(tickets, "tickets");
        return new a() { // from class: x8.a0
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.i(this.a, tickets);
            }
        };
    }

    public final a<p066w8.h<C0305g>> j(final List<? extends FastPassStandardEntitlementV2> tickets) {
        C1346t.f(tickets, "tickets");
        return new a() { // from class: x8.b0
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.k(this.a, tickets);
            }
        };
    }

    public final a<p066w8.h<C0305g>> l() {
        return new a() { // from class: x8.d0
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.m();
            }
        };
    }

    public final a<p066w8.h<C0305g>> n() {
        return new a() { // from class: x8.X
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.o();
            }
        };
    }

    public final a<p066w8.h<C0305g>> p(final String entitlementId) {
        C1346t.f(entitlementId, "entitlementId");
        return new a() { // from class: x8.Z
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.q(this.a, entitlementId);
            }
        };
    }

    public final a<p066w8.h<C0305g>> r() {
        return new a() { // from class: x8.Y
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.s();
            }
        };
    }

    public final a<p066w8.h<C0305g>> t(final FastPassStandardEntitlementV2 ticket) {
        C1346t.f(ticket, "ticket");
        return new a() { // from class: x8.c0
            @Override // Ka.a
            public final Object invoke() {
                return C1723e0.u(ticket);
            }
        };
    }
}
