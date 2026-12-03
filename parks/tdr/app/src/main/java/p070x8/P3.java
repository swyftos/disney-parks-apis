package p070x8;

import A8.i0;
import D7.j;
import O7.I0;
import O7.J;
import U7.C1940p;
import U7.e1;
import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.HolidayMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupTicketV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketGroupV3;
import jp.tokyodisneyresort.portalapp.domain.data.TicketInfoV7;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.NoWhenBranchMatchedException;
import p032kotlin.collections.C1321q;
import p032kotlin.coroutines.jvm.internal.l;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p061ua.EnumC1605c;
import p061ua.UseDateSelectTicketInfo;
import p066w8.ActionCreate;
import p079za.G;
import p079za.s;
import p8.q;

/* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\f¢\u0006\u0004\b \u0010\u001cJ'\u0010#\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\f¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00020\f¢\u0006\u0004\b&\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lx8/P3;", "", "Lp8/q;", "ticketLogic", "Ln8/e;", "reservationLogic", "LJ7/c;", "applicationLogic", "<init>", "(Lp8/q;Ln8/e;LJ7/c;)V", "Ljava/util/Date;", "selectedUseDate", "Lw8/b;", "k", "(Ljava/util/Date;)Lw8/b;", "selectedDate", "", "", "encryptTicketNos", "LO7/I0;", "ownershipType", "LO7/J;", "openTicketParkType", "", "isLoggedIn", "i", "(Ljava/util/Date;Ljava/util/List;LO7/I0;LO7/J;Z)Lw8/b;", "d", "()Lw8/b;", "encryptTicketNo", "j", "(Ljava/lang/String;LO7/J;)Lw8/b;", "e", "Lua/C;", "useDateSelectTicketInfo", "f", "(Ljava/lang/String;LO7/I0;Lua/C;)Lw8/b;", "g", "h", "a", "Lp8/q;", "b", "Ln8/e;", "c", "LJ7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class P3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final q ticketLogic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final n8.e reservationLogic;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final J7.c applicationLogic;

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$clearError$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class a extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        a(Ca.e<? super a> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new a(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((a) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.a.a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$clearOpenTicketsInventory$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class b extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        b(Ca.e<? super b> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new b(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((b) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return i0.d.a;
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$getTicketInfo$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class c extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ UseDateSelectTicketInfo k;
        final /* synthetic */ P3 l;
        final /* synthetic */ String m;
        final /* synthetic */ I0 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(UseDateSelectTicketInfo useDateSelectTicketInfo, P3 p3, String str, I0 i0, Ca.e<? super c> eVar) {
            super(1, eVar);
            this.k = useDateSelectTicketInfo;
            this.l = p3;
            this.m = str;
            this.n = i0;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new c(this.k, this.l, this.m, this.n, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((c) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            TicketInfoV7 ticketInfoV7Bn;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            UseDateSelectTicketInfo useDateSelectTicketInfo = this.k;
            if (useDateSelectTicketInfo != null) {
                return new i0.TicketInfoGot(useDateSelectTicketInfo);
            }
            TicketGroupTicketV3 ticketGroupTicketV3J = this.l.ticketLogic.J(this.m, this.n);
            return (ticketGroupTicketV3J == null || (ticketInfoV7Bn = ticketGroupTicketV3J.bn()) == null) ? new i0.TicketInfoGot(null, 1, null) : new i0.TicketInfoGot(new UseDateSelectTicketInfo(ticketInfoV7Bn));
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$getUseDateList$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class d extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        d(Ca.e<? super d> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P3.this.new d(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((d) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new i0.UseDateGot(C1321q.J0(q.N(P3.this.ticketLogic, false, 1, (Object) null), P3.this.reservationLogic.m()));
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$requestHolidays$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class e extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;

        e(Ca.e<? super e> eVar) {
            super(1, eVar);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P3.this.new e(eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((e) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            W wK;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            HolidayMasterResponse holidayMasterResponseJ = P3.this.applicationLogic.j();
            if (holidayMasterResponseJ != null) {
                P3.this.applicationLogic.l(holidayMasterResponseJ);
            }
            HolidayMasterResponse holidayMasterResponseF = P3.this.applicationLogic.f();
            if (holidayMasterResponseF == null || (wK = holidayMasterResponseF.Zm()) == null) {
                wK = C1321q.k();
            }
            return new i0.HolidayDateGot(wK);
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$requestOpenTicketsInventoryOrder$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class f extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ List<String> l;
        final /* synthetic */ Date m;
        final /* synthetic */ J n;
        final /* synthetic */ I0 o;

        /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
        @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[I0.values().length];
                try {
                    iArr[I0.b.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[I0.d.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[I0.c.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(List<String> list, Date date, J j, I0 i0, Ca.e<? super f> eVar) {
            super(1, eVar);
            this.l = list;
            this.m = date;
            this.n = j;
            this.o = i0;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P3.this.new f(this.l, this.m, this.n, this.o, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((f) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            j jVar;
            W wA;
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            try {
                P3.this.ticketLogic.h0((String) C1321q.l0(this.l), this.m, this.n);
                try {
                    P3.this.ticketLogic.y();
                    List listL = P3.this.ticketLogic.L();
                    Date date = this.m;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : listL) {
                        if (C1940p.l(((TicketGroupV3) obj2).Zm(), date)) {
                            arrayList.add(obj2);
                        }
                    }
                    List<String> list = this.l;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (e1.q((TicketGroupV3) it.next(), (String) C1321q.l0(list))) {
                                try {
                                    I0 i0 = this.o;
                                    int[] iArr = a.a;
                                    int i = iArr[i0.ordinal()];
                                    if (i == 1) {
                                        jVar = new j(this.l, (List) null, 2, (C1338k) null);
                                    } else if (i == 2) {
                                        jVar = new j((List) null, this.l, 1, (C1338k) null);
                                    } else {
                                        if (i != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        jVar = new j((List) null, (List) null, 3, (C1338k) null);
                                    }
                                    G7.g gVar = (this.l.isEmpty() || this.o == I0.c) ? new G7.g((List) null, (List) null, 3, (C1338k) null) : P3.this.ticketLogic.k0(jVar);
                                    int i2 = iArr[this.o.ordinal()];
                                    if (i2 == 1) {
                                        wA = gVar.a();
                                    } else if (i2 == 2) {
                                        wA = gVar.b();
                                    } else {
                                        if (i2 != 3) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        wA = new W();
                                    }
                                    P3.this.ticketLogic.r0(wA);
                                    return new i0.OpenTicketOrdered(EnumC1605c.SUCCESS, null);
                                } catch (Exception e) {
                                    return new i0.OpenTicketOrdered(EnumC1605c.TICKET_INFO_UPDATE_FAILED, e);
                                }
                            }
                        }
                    }
                    return new i0.OpenTicketOrdered(EnumC1605c.NOT_FOUND_TICKET_IN_GROUP, null, 2, null);
                } catch (Exception e2) {
                    return new i0.OpenTicketOrdered(EnumC1605c.TICKET_GROUP_UPDATE_FAILED, e2);
                }
            } catch (Exception e3) {
                return new i0.OpenTicketOrdered(EnumC1605c.INVENTORY_ORDER_FAILED, e3);
            }
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$requestOpenTicketsInventorySearch$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class g extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ String l;
        final /* synthetic */ J m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, J j, Ca.e<? super g> eVar) {
            super(1, eVar);
            this.l = str;
            this.m = j;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return P3.this.new g(this.l, this.m, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((g) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new i0.OpenTicketInventoryGot(P3.this.ticketLogic.i0(this.l, this.m));
        }
    }

    /* JADX INFO: compiled from: UseDateSelectScreenActionCreator.kt */
    @p032kotlin.coroutines.jvm.internal.f(c = "jp.tokyodisneyresort.portalapp.flux.actions.UseDateSelectScreenActionCreator$selectUseDate$1", f = "UseDateSelectScreenActionCreator.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lw8/a;", "<anonymous>", "()Lw8/a;"}, k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY})
    static final class h extends l implements Ka.l<Ca.e<? super p066w8.a>, Object> {
        int j;
        final /* synthetic */ Date k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(Date date, Ca.e<? super h> eVar) {
            super(1, eVar);
            this.k = date;
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Ca.e<?> eVar) {
            return new h(this.k, eVar);
        }

        @Override // Ka.l
        public final Object invoke(Ca.e<? super p066w8.a> eVar) {
            return ((h) create(eVar)).invokeSuspend(G.a);
        }

        @Override // p032kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Da.b.f();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return new i0.UseDateSelected(this.k);
        }
    }

    public P3(q ticketLogic, n8.e reservationLogic, J7.c applicationLogic) {
        C1346t.f(ticketLogic, "ticketLogic");
        C1346t.f(reservationLogic, "reservationLogic");
        C1346t.f(applicationLogic, "applicationLogic");
        this.ticketLogic = ticketLogic;
        this.reservationLogic = reservationLogic;
        this.applicationLogic = applicationLogic;
    }

    public final ActionCreate d() {
        return new ActionCreate(new a(null));
    }

    public final ActionCreate e() {
        return new ActionCreate(new b(null));
    }

    public final ActionCreate f(String encryptTicketNo, I0 ownershipType, UseDateSelectTicketInfo useDateSelectTicketInfo) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        C1346t.f(ownershipType, "ownershipType");
        return new ActionCreate(new c(useDateSelectTicketInfo, this, encryptTicketNo, ownershipType, null));
    }

    public final ActionCreate g() {
        return new ActionCreate(new d(null));
    }

    public final ActionCreate h() {
        return new ActionCreate(new e(null));
    }

    public final ActionCreate i(Date selectedDate, List<String> encryptTicketNos, I0 ownershipType, J openTicketParkType, boolean isLoggedIn) {
        C1346t.f(selectedDate, "selectedDate");
        C1346t.f(encryptTicketNos, "encryptTicketNos");
        C1346t.f(ownershipType, "ownershipType");
        C1346t.f(openTicketParkType, "openTicketParkType");
        return new ActionCreate(new f(encryptTicketNos, selectedDate, openTicketParkType, ownershipType, null));
    }

    public final ActionCreate j(String encryptTicketNo, J openTicketParkType) {
        C1346t.f(encryptTicketNo, "encryptTicketNo");
        C1346t.f(openTicketParkType, "openTicketParkType");
        return new ActionCreate(new g(encryptTicketNo, openTicketParkType, null));
    }

    public final ActionCreate k(Date selectedUseDate) {
        return new ActionCreate(new h(selectedUseDate, null));
    }
}
