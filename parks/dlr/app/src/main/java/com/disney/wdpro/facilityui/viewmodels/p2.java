package com.disney.wdpro.facilityui.viewmodels;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 o2\u00020\u0001:\u0001pB)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000e2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b!\u0010\u0010J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u0015\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u001f\u0010,\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J#\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b2\u00103R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00105R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00106R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\f088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020\f0;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001d\u0010D\u001a\b\u0012\u0004\u0012\u00020A0;8\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bE\u0010?R$\u0010G\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020A0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010=R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u0019088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010:R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00190;8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010=\u001a\u0004\bJ\u0010?\"\u0004\bK\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020M0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010CR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020M0;8\u0006¢\u0006\f\n\u0004\bO\u0010=\u001a\u0004\bP\u0010?R$\u0010Q\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020M0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010=R\u001a\u0010S\u001a\b\u0012\u0004\u0012\u00020R0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010CR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020R0;8\u0006¢\u0006\f\n\u0004\bT\u0010=\u001a\u0004\bU\u0010?R$\u0010V\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010=R\u001a\u0010X\u001a\b\u0012\u0004\u0012\u00020W0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010CR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020W0;8\u0006¢\u0006\f\n\u0004\bY\u0010=\u001a\u0004\bZ\u0010?R$\u0010[\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020W0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010=R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\\8\u0006¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020b0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010CR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020b0;8\u0006¢\u0006\f\n\u0004\bd\u0010=\u001a\u0004\be\u0010?R$\u0010g\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020f0F\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010=R\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020h088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010:R\u001d\u0010j\u001a\b\u0012\u0004\u0012\u00020h0;8\u0006¢\u0006\f\n\u0004\bj\u0010=\u001a\u0004\bk\u0010?R\u001e\u0010l\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010:R!\u0010m\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150;8\u0006¢\u0006\f\n\u0004\bm\u0010=\u001a\u0004\bn\u0010?¨\u0006q"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/p2;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/facilityui/manager/n;", "facilityManager", "Lcom/disney/wdpro/facilityui/manager/j0;", "parkHoursManager", "Lcom/disney/wdpro/facilityui/manager/a;", "annualPassBlockoutManager", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/facilityui/manager/n;Lcom/disney/wdpro/facilityui/manager/j0;Lcom/disney/wdpro/facilityui/manager/a;)V", "Lro/q;", "filter", "", "T", "(Lro/q;)V", "", "facilityId", "V", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "U", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "Ljava/util/Calendar;", "calendar", "X", "(Ljava/util/Calendar;)V", "Landroid/os/Bundle;", "bundle", "S", "(Landroid/os/Bundle;)V", "C", "E", "()V", "Ljava/util/Date;", "date", "z", "(Ljava/util/Date;)V", "Lcom/disney/wdpro/facilityui/views/ParkHoursHeader$b;", "selectedAnnualPass", "", "numberOfBlockoutDays", "x", "(Lcom/disney/wdpro/facilityui/views/ParkHoursHeader$b;I)V", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "", "Lcom/disney/wdpro/facility/model/Schedule;", "B", "(Ljava/lang/String;Lcom/disney/wdpro/facilityui/event/g;)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/facilityui/manager/n;", "Lcom/disney/wdpro/facilityui/manager/j0;", "Lcom/disney/wdpro/facilityui/manager/a;", "Landroidx/lifecycle/r0;", "_filterApplied", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "filterApplied", "Landroidx/lifecycle/m0;", "J", "()Landroidx/lifecycle/m0;", "Landroidx/lifecycle/p0;", "Lro/v;", "_finderItem", "Landroidx/lifecycle/p0;", "finderItem", "K", "Lcom/disney/wdpro/commons/t;", "finderItemSource", "_selectedDate", "selectedDate", "N", "setSelectedDate", "(Landroidx/lifecycle/m0;)V", "Lcom/disney/wdpro/facilityui/manager/j0$b;", "_todayCalendarEvent", "todayCalendarEvent", "P", "todayCalendarSource", "Lcom/disney/wdpro/facilityui/manager/j0$a;", "_parkHoursEvent", "parkHoursEvent", "M", "parkHoursSource", "Lcom/disney/wdpro/facilityui/manager/a$a;", "_blockoutInfoEvent", "blockoutInfoEvent", "H", "blockoutInfoSource", "Lcom/disney/wdpro/commons/livedata/b;", "", "triggerOnResume", "Lcom/disney/wdpro/commons/livedata/b;", "R", "()Lcom/disney/wdpro/commons/livedata/b;", "Ljava/lang/Void;", "_todayEvent", "todayEvent", "Q", "Lcom/disney/wdpro/facilityui/model/finderfilter/f;", "todaySource", "", "_calledFromFPFlow", "calledFromFPFlow", "I", "_onNavigate", "onNavigate", "L", "Companion", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParkHoursViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParkHoursViewModel.kt\ncom/disney/wdpro/facilityui/viewmodels/ParkHoursViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,236:1\n1#2:237\n*E\n"})
public final class p2 extends androidx.lifecycle.r1 {

    @NotNull
    public static final String KEY_FROM_FP_FLOW = "listDisabled";

    @NotNull
    public static final String KEY_SELECTED_DATE = "selectedDate";

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.a.C0014a> _blockoutInfoEvent;

    @NotNull
    private final androidx.lifecycle.r0<Boolean> _calledFromFPFlow;

    @NotNull
    private final androidx.lifecycle.r0<ro.q> _filterApplied;

    @NotNull
    private final androidx.lifecycle.p0<ro.v> _finderItem;

    @NotNull
    private final androidx.lifecycle.r0<NavigationEntry<?>> _onNavigate;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.a> _parkHoursEvent;

    @NotNull
    private final androidx.lifecycle.r0<Calendar> _selectedDate;

    @NotNull
    private final androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.b> _todayCalendarEvent;

    @NotNull
    private final androidx.lifecycle.p0<Void> _todayEvent;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.a annualPassBlockoutManager;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.a.C0014a> blockoutInfoEvent;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.a.C0014a>> blockoutInfoSource;

    @NotNull
    private final androidx.lifecycle.m0<Boolean> calledFromFPFlow;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.n facilityManager;

    @NotNull
    private final androidx.lifecycle.m0<ro.q> filterApplied;

    @NotNull
    private final androidx.lifecycle.m0<ro.v> finderItem;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<ro.v>> finderItemSource;

    @NotNull
    private final androidx.lifecycle.m0<NavigationEntry<?>> onNavigate;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.j0.a> parkHoursEvent;

    @NotNull
    private final com.disney.wdpro.facilityui.manager.j0 parkHoursManager;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.j0.a>> parkHoursSource;

    @NotNull
    private androidx.lifecycle.m0<Calendar> selectedDate;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    @NotNull
    private final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.j0.b> todayCalendarEvent;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.j0.b>> todayCalendarSource;

    @NotNull
    private final androidx.lifecycle.m0<Void> todayEvent;

    @Nullable
    private androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> todaySource;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Object> triggerOnResume;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements androidx.lifecycle.s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof androidx.lifecycle.s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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
    public p2(@NotNull com.disney.wdpro.commons.x xVar, @NotNull com.disney.wdpro.facilityui.manager.n nVar, @NotNull com.disney.wdpro.facilityui.manager.j0 j0Var, @NotNull com.disney.wdpro.facilityui.manager.a aVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(nVar, "facilityManager");
        Intrinsics.checkNotNullParameter(j0Var, "parkHoursManager");
        Intrinsics.checkNotNullParameter(aVar, "annualPassBlockoutManager");
        this.time = xVar;
        this.facilityManager = nVar;
        this.parkHoursManager = j0Var;
        this.annualPassBlockoutManager = aVar;
        androidx.lifecycle.r0<ro.q> r0Var = new androidx.lifecycle.r0<>();
        this._filterApplied = r0Var;
        this.filterApplied = r0Var;
        androidx.lifecycle.p0<ro.v> p0Var = new androidx.lifecycle.p0<>();
        this._finderItem = p0Var;
        this.finderItem = p0Var;
        androidx.lifecycle.r0<Calendar> r0Var2 = new androidx.lifecycle.r0<>();
        this._selectedDate = r0Var2;
        this.selectedDate = r0Var2;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.b> p0Var2 = new androidx.lifecycle.p0<>();
        this._todayCalendarEvent = p0Var2;
        this.todayCalendarEvent = p0Var2;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.a> p0Var3 = new androidx.lifecycle.p0<>();
        this._parkHoursEvent = p0Var3;
        this.parkHoursEvent = p0Var3;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.a.C0014a> p0Var4 = new androidx.lifecycle.p0<>();
        this._blockoutInfoEvent = p0Var4;
        this.blockoutInfoEvent = p0Var4;
        this.triggerOnResume = new com.disney.wdpro.commons.livedata.b<>();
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
    public static final Unit A(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._parkHoursEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._todayCalendarEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.m0 F(p2 p2Var, CategoryListItem categoryListItem, Object obj) {
        return new com.disney.wdpro.commons.livedata.a(p2Var.facilityManager.h(categoryListItem));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess() && tVar.getPayload() != null) {
            ro.q qVarC = ((FilterState) tVar.getPayload()).getFacilityFilter();
            Intrinsics.checkNotNull(qVarC);
            p2Var.C(qVarC);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._finderItem.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(p2 p2Var, com.disney.wdpro.commons.t tVar) {
        if (tVar.isSuccess()) {
            p2Var._blockoutInfoEvent.setValue(tVar.getPayload());
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final List<Schedule> B(@NotNull String facilityId, @NotNull com.disney.wdpro.facilityui.event.g schedulesEvent) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Intrinsics.checkNotNullParameter(schedulesEvent, "schedulesEvent");
        List<Schedule> listC = schedulesEvent.c(facilityId);
        Intrinsics.checkNotNullExpressionValue(listC, "getSchedulesForFacility(...)");
        return listC;
    }

    public final void C(@NotNull ro.q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Future<com.disney.wdpro.facilityui.manager.j0.b> futureA = this.parkHoursManager.a(filter);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.j0.b>> m0Var = this.todayCalendarSource;
        if (m0Var != null) {
            this._todayCalendarEvent.removeSource(m0Var);
        }
        com.disney.wdpro.commons.livedata.a aVar = new com.disney.wdpro.commons.livedata.a(futureA);
        this.todayCalendarSource = aVar;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.b> p0Var = this._todayCalendarEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.n2
            public final Object invoke(Object obj) {
                return p2.D(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
        T(filter);
    }

    public final void E() {
        CategoryListItem.Builder builder = new CategoryListItem.Builder();
        com.disney.wdpro.facilityui.model.finderfilter.b bVar = com.disney.wdpro.facilityui.model.finderfilter.b.TODAY;
        final CategoryListItem categoryListItemBuild = builder.id(bVar.getId()).name(bVar.getId()).build();
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> m0VarI = androidx.lifecycle.q1.i(this.triggerOnResume, new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.k2
            public final Object invoke(Object obj) {
                return p2.F(this.a, categoryListItemBuild, obj);
            }
        });
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<FilterState>> m0Var = this.todaySource;
        if (m0Var != null) {
            this._todayEvent.removeSource(m0Var);
        }
        this.todaySource = m0VarI;
        androidx.lifecycle.p0<Void> p0Var = this._todayEvent;
        Intrinsics.checkNotNull(m0VarI);
        p0Var.addSource(m0VarI, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.l2
            public final Object invoke(Object obj) {
                return p2.G(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.a.C0014a> H() {
        return this.blockoutInfoEvent;
    }

    @NotNull
    public final androidx.lifecycle.m0<Boolean> I() {
        return this.calledFromFPFlow;
    }

    @NotNull
    public final androidx.lifecycle.m0<ro.q> J() {
        return this.filterApplied;
    }

    @NotNull
    public final androidx.lifecycle.m0<ro.v> K() {
        return this.finderItem;
    }

    @NotNull
    public final androidx.lifecycle.m0<NavigationEntry<?>> L() {
        return this.onNavigate;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.j0.a> M() {
        return this.parkHoursEvent;
    }

    @NotNull
    public final androidx.lifecycle.m0<Calendar> N() {
        return this.selectedDate;
    }

    @NotNull
    public final androidx.lifecycle.m0<com.disney.wdpro.facilityui.manager.j0.b> P() {
        return this.todayCalendarEvent;
    }

    @NotNull
    public final androidx.lifecycle.m0<Void> Q() {
        return this.todayEvent;
    }

    @NotNull
    public final com.disney.wdpro.commons.livedata.b<Object> R() {
        return this.triggerOnResume;
    }

    public final void S(@Nullable Bundle bundle) {
        SimpleDateFormat simpleDateFormatY = this.time.y();
        Calendar calendarI = this.time.i();
        if (bundle != null) {
            if (bundle.containsKey("listDisabled")) {
                this._calledFromFPFlow.setValue(Boolean.valueOf(bundle.getBoolean("listDisabled")));
            }
            if (((Boolean) this._calledFromFPFlow.getValue()) != null && bundle.containsKey("selectedDate")) {
                try {
                    Calendar calendarI2 = this.time.i();
                    String string = bundle.getString("selectedDate");
                    Intrinsics.checkNotNull(string);
                    Date date = simpleDateFormatY.parse(string);
                    Intrinsics.checkNotNull(date);
                    calendarI2.setTime(date);
                    calendarI = calendarI2;
                } catch (ParseException unused) {
                    bundle.getString("selectedDate");
                }
            }
        }
        Intrinsics.checkNotNullExpressionValue(calendarI, "element");
        X(calendarI);
    }

    public final void T(@NotNull ro.q filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this._filterApplied.setValue(filter);
    }

    public final void U(@NotNull NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(navigationEntry, "navigationEntry");
        this._onNavigate.setValue(navigationEntry);
    }

    public final void V(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        Future<ro.v> futureG = this.facilityManager.g(facilityId);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<ro.v>> m0Var = this.finderItemSource;
        if (m0Var != null) {
            this._finderItem.removeSource(m0Var);
        }
        com.disney.wdpro.commons.livedata.a aVar = new com.disney.wdpro.commons.livedata.a(futureG);
        this.finderItemSource = aVar;
        androidx.lifecycle.p0<ro.v> p0Var = this._finderItem;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.o2
            public final Object invoke(Object obj) {
                return p2.W(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final void X(@NotNull Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this._selectedDate.setValue(calendar);
    }

    public final void x(@Nullable ParkHoursHeader.b selectedAnnualPass, int numberOfBlockoutDays) {
        Future<com.disney.wdpro.facilityui.manager.a.C0014a> futureA = this.annualPassBlockoutManager.a(selectedAnnualPass, numberOfBlockoutDays);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.a.C0014a>> m0Var = this.blockoutInfoSource;
        if (m0Var != null) {
            this._blockoutInfoEvent.removeSource(m0Var);
        }
        com.disney.wdpro.commons.livedata.a aVar = new com.disney.wdpro.commons.livedata.a(futureA);
        this.blockoutInfoSource = aVar;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.a.C0014a> p0Var = this._blockoutInfoEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.j2
            public final Object invoke(Object obj) {
                return p2.y(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }

    public final void z(@NotNull Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        Future<com.disney.wdpro.facilityui.manager.j0.a> futureD = this.parkHoursManager.d(date);
        androidx.lifecycle.m0<com.disney.wdpro.commons.t<com.disney.wdpro.facilityui.manager.j0.a>> m0Var = this.parkHoursSource;
        if (m0Var != null) {
            this._parkHoursEvent.removeSource(m0Var);
        }
        com.disney.wdpro.commons.livedata.a aVar = new com.disney.wdpro.commons.livedata.a(futureD);
        this.parkHoursSource = aVar;
        androidx.lifecycle.p0<com.disney.wdpro.facilityui.manager.j0.a> p0Var = this._parkHoursEvent;
        Intrinsics.checkNotNull(aVar);
        p0Var.addSource(aVar, new b(new Function1() { // from class: com.disney.wdpro.facilityui.viewmodels.m2
            public final Object invoke(Object obj) {
                return p2.A(this.a, (com.disney.wdpro.commons.t) obj);
            }
        }));
    }
}
