package gu;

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

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0016\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nBE\b\u0016\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Lgu/o0;", "Landroidx/lifecycle/p0;", "Lws/i;", "Landroidx/lifecycle/m0;", "Ldp/g;", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTimesInfo", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Landroidx/lifecycle/m0;Lcom/disney/wdpro/commons/x;)V", "Lgu/i0;", "Ljs/m;", "facilityRepository", "Lqt/j;", "facilityTypeContainer", "Lau/q;", "filter", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "types", "(Lgu/i0;Lcom/disney/wdpro/commons/x;Ljs/m;Lqt/j;Lau/q;Ljava/util/List;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class o0 extends p0<ws.i> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class a implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        a(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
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

    public o0(androidx.lifecycle.m0<dp.g<WaitTimeInfo>> m0Var, final com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(m0Var, "waitTimesInfo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        addSource(m0Var, new a(new Function1() { // from class: gu.m0
            public final Object invoke(Object obj) {
                return o0.d(this.a, xVar, (dp.g) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(o0 o0Var, com.disney.wdpro.commons.x xVar, dp.g gVar) {
        o0Var.postValue(new ws.i(gVar, xVar));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(o0 o0Var, com.disney.wdpro.commons.x xVar, js.m mVar, qt.j jVar, au.q qVar, List list, dp.g gVar) {
        if (gVar != null) {
            o0Var.setValue(new ws.i(gVar, xVar, mVar, jVar, qVar, list));
        }
        return Unit.INSTANCE;
    }

    public o0(i0<WaitTimeInfo> i0Var, final com.disney.wdpro.commons.x xVar, final js.m mVar, final qt.j jVar, final au.q qVar, final List<? extends Facility.FacilityDataType> list) {
        Intrinsics.checkNotNullParameter(i0Var, "waitTimesInfo");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(mVar, "facilityRepository");
        Intrinsics.checkNotNullParameter(jVar, "facilityTypeContainer");
        Intrinsics.checkNotNullParameter(qVar, "filter");
        Intrinsics.checkNotNullParameter(list, "types");
        addSource(i0Var, new a(new Function1() { // from class: gu.n0
            public final Object invoke(Object obj) {
                return o0.e(this.a, xVar, mVar, jVar, qVar, list, (dp.g) obj);
            }
        }));
    }
}
