package com.disney.wdpro.facilityui.util;

import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0016\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBE\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/util/m0;", "Landroidx/lifecycle/p0;", "Lcom/disney/wdpro/facilityui/event/i;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dash/g;", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimesInfo", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroidx/lifecycle/m0;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/facilityui/util/g0;", "Lyn/l;", "facilityRepository", "Lcom/disney/wdpro/facilityui/manager/k;", "facilityTypeContainer", "Lro/q;", "filter", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "types", "(Lcom/disney/wdpro/facilityui/util/g0;Lcom/disney/wdpro/commons/x;Lyn/l;Lcom/disney/wdpro/facilityui/manager/k;Lro/q;Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class m0 extends p0<com.disney.wdpro.facilityui.event.i> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    public m0(@NotNull androidx.lifecycle.m0<com.disney.wdpro.dash.g<WaitTimeInfo>> m0Var, @NotNull final com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(m0Var, "waitTimesInfo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        addSource(m0Var, new a(new Function1() { // from class: com.disney.wdpro.facilityui.util.k0
            public final Object invoke(Object obj) {
                return m0.c(this.a, xVar, (com.disney.wdpro.dash.g) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(m0 m0Var, com.disney.wdpro.commons.x xVar, com.disney.wdpro.dash.g gVar) {
        m0Var.postValue(new com.disney.wdpro.facilityui.event.i(gVar, xVar));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(m0 m0Var, com.disney.wdpro.commons.x xVar, yn.l lVar, com.disney.wdpro.facilityui.manager.k kVar, ro.q qVar, List list, com.disney.wdpro.dash.g gVar) {
        if (gVar != null) {
            m0Var.setValue(new com.disney.wdpro.facilityui.event.i(gVar, xVar, lVar, kVar, qVar, list));
        }
        return Unit.INSTANCE;
    }

    public m0(@NotNull g0<WaitTimeInfo> g0Var, @NotNull final com.disney.wdpro.commons.x xVar, @NotNull final yn.l lVar, @NotNull final com.disney.wdpro.facilityui.manager.k kVar, @NotNull final ro.q qVar, @NotNull final List<? extends Facility.FacilityDataType> list) {
        Intrinsics.checkNotNullParameter(g0Var, "waitTimesInfo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(lVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(kVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(qVar, "filter");
        Intrinsics.checkNotNullParameter(list, "types");
        addSource(g0Var, new a(new Function1() { // from class: com.disney.wdpro.facilityui.util.l0
            public final Object invoke(Object obj) {
                return m0.d(this.a, xVar, lVar, kVar, qVar, list, (com.disney.wdpro.dash.g) obj);
            }
        }));
    }
}
