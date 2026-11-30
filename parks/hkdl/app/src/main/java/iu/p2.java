package iu;

import android.os.Bundle;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.model.finderfilter.FilterState;
import com.disney.wdpro.facilityui.views.ParkHoursHeader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Future;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 o2\u00020\u0001:\u0001pB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000e2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b!\u0010\u0010J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J#\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020A0;8\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bE\u0010?R$\u0010G\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010=R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0019088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010:R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010?\"\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010CR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020M0;8\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010?R$\u0010Q\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010=R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020R0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010CR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020R0;8\u0006¢\u0006\f\n\u0004\bT\u0010=\u001a\u0004\bU\u0010?R$\u0010V\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010=R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010CR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020W0;8\u0006¢\u0006\f\n\u0004\bY\u0010=\u001a\u0004\bZ\u0010?R$\u0010[\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010=R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010CR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020b0;8\u0006¢\u0006\f\n\u0004\bd\u0010=\u001a\u0004\be\u0010?R$\u0010g\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010=R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020h088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010:R\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020h0;8\u0006¢\u0006\f\n\u0004\bj\u0010=\u001a\u0004\bk\u0010?R\u001e\u0010l\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010:R!\u0010m\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150;8\u0006¢\u0006\f\n\u0004\bm\u0010=\u001a\u0004\bn\u0010?¨\u0006q"}, d2 = {"Liu/p2;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/commons/x;", "time", "Lqt/m;", "facilityManager", "Lqt/i0;", "parkHoursManager", "Lqt/a;", "annualPassBlockoutManager", "<init>", "(Lcom/disney/wdpro/commons/x;Lqt/m;Lqt/i0;Lqt/a;)V", "Lau/q;", "filter", "", "f0", "(Lau/q;)V", "", "facilityId", "h0", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "g0", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Ljava/util/Calendar;", "calendar", "j0", "(Ljava/util/Calendar;)V", "Landroid/os/Bundle;", "bundle", "e0", "(Landroid/os/Bundle;)V", "P", "R", "()V", "Ljava/util/Date;", "date", "M", "(Ljava/util/Date;)V", "Lcom/disney/wdpro/facilityui/views/ParkHoursHeader$b;", "selectedAnnualPass", "", "numberOfBlockoutDays", "K", "(Lcom/disney/wdpro/facilityui/views/ParkHoursHeader$b;I)V", "Lws/g;", "schedulesEvent", "", "Lcom/disney/wdpro/facility/model/Schedule;", "O", "(Ljava/lang/String;Lws/g;)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "Lqt/m;", "Lqt/i0;", "Lqt/a;", "Landroidx/lifecycle/r0;", "_filterApplied", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "filterApplied", "Landroidx/lifecycle/m0;", "W", "()Landroidx/lifecycle/m0;", "Landroidx/lifecycle/p0;", "Lau/v;", "_finderItem", "Landroidx/lifecycle/p0;", "finderItem", "X", "Lcom/disney/wdpro/commons/t;", "finderItemSource", "_selectedDate", "selectedDate", "a0", "setSelectedDate", "(Landroidx/lifecycle/m0;)V", "Lqt/i0$b;", "_todayCalendarEvent", "todayCalendarEvent", "b0", "todayCalendarSource", "Lqt/i0$a;", "_parkHoursEvent", "parkHoursEvent", "Z", "parkHoursSource", "Lqt/a$a;", "_blockoutInfoEvent", "blockoutInfoEvent", "U", "blockoutInfoSource", "Lto/b;", "", "triggerOnResume", "Lto/b;", "d0", "()Lto/b;", "Ljava/lang/Void;", "_todayEvent", "todayEvent", "c0", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "todaySource", "", "_calledFromFPFlow", "calledFromFPFlow", "V", "_onNavigate", "onNavigate", "Y", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkHoursViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkHoursViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/ParkHoursViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class p2 extends androidx.lifecycle.r1 {
    private final androidx.lifecycle.p0<qt.a.C0119a> _blockoutInfoEvent;
    private final androidx.lifecycle.r0<Boolean> _calledFromFPFlow;
    private final androidx.lifecycle.r0<au.q> _filterApplied;
    private final androidx.lifecycle.p0<au.v> _finderItem;
    private final androidx.lifecycle.r0<NavigationEntry<?>> _onNavigate;
    private final androidx.lifecycle.p0<qt.i0.a> _parkHoursEvent;
    private final androidx.lifecycle.r0<Calendar> _selectedDate;
    private final androidx.lifecycle.p0<qt.i0.b> _todayCalendarEvent;
    private final androidx.lifecycle.p0<Void> _todayEvent;
    private final qt.a annualPassBlockoutManager;
    private final androidx.lifecycle.m0<qt.a.C0119a> blockoutInfoEvent;
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.a.C0119a>> blockoutInfoSource;
    private final androidx.lifecycle.m0<Boolean> calledFromFPFlow;
    private final qt.m facilityManager;
    private final androidx.lifecycle.m0<au.q> filterApplied;
    private final androidx.lifecycle.m0<au.v> finderItem;
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<au.v>> finderItemSource;
    private final androidx.lifecycle.m0<NavigationEntry<?>> onNavigate;
    private final androidx.lifecycle.m0<qt.i0.a> parkHoursEvent;
    private final qt.i0 parkHoursManager;
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.i0.a>> parkHoursSource;
    private androidx.lifecycle.m0<Calendar> selectedDate;
    private final com.disney.wdpro.commons.x time;
    private final androidx.lifecycle.m0<qt.i0.b> todayCalendarEvent;
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.i0.b>> todayCalendarSource;
    private final androidx.lifecycle.m0<Void> todayEvent;
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> todaySource;
    private final to.b<Object> triggerOnResume;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    @Inject
    public p2(com.disney.wdpro.commons.x xVar, qt.m mVar, qt.i0 i0Var, qt.a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mVar, "facilityManager");
        Intrinsics.checkNotNullParameter(i0Var, "parkHoursManager");
        Intrinsics.checkNotNullParameter(aVar, "annualPassBlockoutManager");
        this.time = xVar;
        this.facilityManager = mVar;
        this.parkHoursManager = i0Var;
        this.annualPassBlockoutManager = aVar;
        androidx.lifecycle.r0<au.q> r0Var = new androidx.lifecycle.r0<>();
        this._filterApplied = r0Var;
        this.filterApplied = r0Var;
        androidx.lifecycle.p0<au.v> p0Var = new androidx.lifecycle.p0<>();
        this._finderItem = p0Var;
        this.finderItem = p0Var;
        androidx.lifecycle.r0<Calendar> r0Var2 = new androidx.lifecycle.r0<>();
        this._selectedDate = r0Var2;
        this.selectedDate = r0Var2;
        androidx.lifecycle.p0<qt.i0.b> p0Var2 = new androidx.lifecycle.p0<>();
        this._todayCalendarEvent = p0Var2;
        this.todayCalendarEvent = p0Var2;
        androidx.lifecycle.p0<qt.i0.a> p0Var3 = new androidx.lifecycle.p0<>();
        this._parkHoursEvent = p0Var3;
        this.parkHoursEvent = p0Var3;
        androidx.lifecycle.p0<qt.a.C0119a> p0Var4 = new androidx.lifecycle.p0<>();
        this._blockoutInfoEvent = p0Var4;
        this.blockoutInfoEvent = p0Var4;
        this.triggerOnResume = new to.b<>();
        androidx.lifecycle.p0<Void> p0Var5 = new androidx.lifecycle.p0<>();
        this._todayEvent = p0Var5;
        this.todayEvent = p0Var5;
        androidx.lifecycle.r0<Boolean> r0Var3 = new androidx.lifecycle.r0<>();
        this._calledFromFPFlow = r0Var3;
        this.calledFromFPFlow = r0Var3;
        androidx.lifecycle.r0<NavigationEntry<?>> r0Var4 = new androidx.lifecycle.r0<>();
        this._onNavigate = r0Var4;
        this.onNavigate = r0Var4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._blockoutInfoEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._parkHoursEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._todayCalendarEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 S(p2 p2Var, CategoryListItem categoryListItem, Object obj) {
        return new to.a(p2Var.facilityManager.h(categoryListItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess() && tVar.getPayload() != null) {
            au.q facilityFilter = ((FilterState) tVar.getPayload()).getFacilityFilter();
            Intrinsics.checkNotNull(facilityFilter);
            p2Var.P(facilityFilter);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._finderItem.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    public final void K(ParkHoursHeader.b selectedAnnualPass, int numberOfBlockoutDays) {
        Future<qt.a.C0119a> futureA = this.annualPassBlockoutManager.a(selectedAnnualPass, numberOfBlockoutDays);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.a.C0119a>> m0Var = this.blockoutInfoSource;
        if (m0Var != null) {
            this._blockoutInfoEvent.removeSource(m0Var);
        }
        to.a aVar = new to.a(futureA);
        this.blockoutInfoSource = aVar;
        androidx.lifecycle.p0<qt.a.C0119a> p0Var = this._blockoutInfoEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: iu.j2
            public final Object invoke(Object obj) {
                return p2.L(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final void M(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Future<qt.i0.a> futureD = this.parkHoursManager.d(date);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.i0.a>> m0Var = this.parkHoursSource;
        if (m0Var != null) {
            this._parkHoursEvent.removeSource(m0Var);
        }
        to.a aVar = new to.a(futureD);
        this.parkHoursSource = aVar;
        androidx.lifecycle.p0<qt.i0.a> p0Var = this._parkHoursEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: iu.n2
            public final Object invoke(Object obj) {
                return p2.N(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final List<Schedule> O(String facilityId, ws.g schedulesEvent) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(schedulesEvent, "schedulesEvent");
        List<Schedule> listC = schedulesEvent.c(facilityId);
        Intrinsics.checkNotNullExpressionValue(listC, "getSchedulesForFacility(...)");
        return listC;
    }

    public final void P(au.q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Future<qt.i0.b> futureB = this.parkHoursManager.b(filter);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<qt.i0.b>> m0Var = this.todayCalendarSource;
        if (m0Var != null) {
            this._todayCalendarEvent.removeSource(m0Var);
        }
        to.a aVar = new to.a(futureB);
        this.todayCalendarSource = aVar;
        androidx.lifecycle.p0<qt.i0.b> p0Var = this._todayCalendarEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: iu.m2
            public final Object invoke(Object obj) {
                return p2.Q(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        f0(filter);
    }

    public final void R() {
        CategoryListItem.Builder builder = new CategoryListItem.Builder();
        com.disney.wdpro.facilityui.model.finderfilter.b bVar = com.disney.wdpro.facilityui.model.finderfilter.b.TODAY;
        final CategoryListItem categoryListItemBuild = builder.id(bVar.getId()).name(bVar.getId()).build();
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> m0VarI = androidx.lifecycle.q1.i(this.triggerOnResume, new Function1() { // from class: iu.k2
            public final Object invoke(Object obj) {
                return p2.S(this.a, categoryListItemBuild, obj);
            }
        });
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> m0Var = this.todaySource;
        if (m0Var != null) {
            this._todayEvent.removeSource(m0Var);
        }
        this.todaySource = m0VarI;
        androidx.lifecycle.p0<Void> p0Var = this._todayEvent;
        Intrinsics.checkNotNull(m0VarI);
        p0Var.addSource(m0VarI, new b(new Function1() { // from class: iu.l2
            public final Object invoke(Object obj) {
                return p2.T(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final androidx.lifecycle.m0<qt.a.C0119a> U() {
        return this.blockoutInfoEvent;
    }

    public final androidx.lifecycle.m0<Boolean> V() {
        return this.calledFromFPFlow;
    }

    public final androidx.lifecycle.m0<au.q> W() {
        return this.filterApplied;
    }

    public final androidx.lifecycle.m0<au.v> X() {
        return this.finderItem;
    }

    public final androidx.lifecycle.m0<NavigationEntry<?>> Y() {
        return this.onNavigate;
    }

    public final androidx.lifecycle.m0<qt.i0.a> Z() {
        return this.parkHoursEvent;
    }

    public final androidx.lifecycle.m0<Calendar> a0() {
        return this.selectedDate;
    }

    public final androidx.lifecycle.m0<qt.i0.b> b0() {
        return this.todayCalendarEvent;
    }

    public final androidx.lifecycle.m0<Void> c0() {
        return this.todayEvent;
    }

    public final to.b<Object> d0() {
        return this.triggerOnResume;
    }

    public final void e0(Bundle bundle) {
        SimpleDateFormat simpleDateFormatQ = this.time.q();
        Calendar calendarH = this.time.h();
        if (bundle != null) {
            if (bundle.containsKey("listDisabled")) {
                this._calledFromFPFlow.setValue(Boolean.valueOf(bundle.getBoolean("listDisabled")));
            }
            if (((Boolean) this._calledFromFPFlow.getValue()) != null && bundle.containsKey("selectedDate")) {
                try {
                    Calendar calendarH2 = this.time.h();
                    String string = bundle.getString("selectedDate");
                    Intrinsics.checkNotNull(string);
                    Date date = simpleDateFormatQ.parse(string);
                    Intrinsics.checkNotNull(date);
                    calendarH2.setTime(date);
                    calendarH = calendarH2;
                } catch (ParseException unused) {
                    bundle.getString("selectedDate");
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(calendarH, "element");
        j0(calendarH);
    }

    public final void f0(au.q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this._filterApplied.setValue(filter);
    }

    public final void g0(NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        this._onNavigate.setValue(navigationEntry);
    }

    public final void h0(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Future<au.v> futureF = this.facilityManager.f(facilityId);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<au.v>> m0Var = this.finderItemSource;
        if (m0Var != null) {
            this._finderItem.removeSource(m0Var);
        }
        to.a aVar = new to.a(futureF);
        this.finderItemSource = aVar;
        androidx.lifecycle.p0<au.v> p0Var = this._finderItem;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: iu.o2
            public final Object invoke(Object obj) {
                return p2.i0(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final void j0(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this._selectedDate.setValue(calendar);
    }
}
