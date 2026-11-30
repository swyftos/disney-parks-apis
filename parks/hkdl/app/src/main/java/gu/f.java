package gu;

import android.content.Context;
import androidx.lifecycle.p0;
import androidx.lifecycle.s0;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.facility.model.Character;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u0015\u001a\u00020\u00022\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00132\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001e¨\u0006\u001f"}, d2 = {"Lgu/f;", "Landroidx/lifecycle/p0;", "Lws/e;", "Lgu/i0;", "Lcom/disney/wdpro/facility/model/Character;", "characterList", "", "Lau/a0;", "properties", "Lau/w;", "facilityType", "Lcom/disney/wdpro/commons/x;", "time", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lau/q;", "filter", "<init>", "(Lgu/i0;Ljava/util/List;Lau/w;Lcom/disney/wdpro/commons/x;Landroid/content/Context;Lau/q;)V", "Ldp/g;", "characters", "d", "(Ldp/g;Ljava/util/List;Lau/w;Lcom/disney/wdpro/commons/x;Landroid/content/Context;Lau/q;)Lws/e;", "Lgu/i0;", "getCharacterList", "()Lgu/i0;", "Ljava/util/List;", "Lau/w;", "Lcom/disney/wdpro/commons/x;", "Landroid/content/Context;", "Lau/q;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class f extends p0<ws.e> {
    private final i0<Character> characterList;
    private final Context context;
    private final au.w facilityType;
    private final au.q filter;
    private final List<au.a0> properties;
    private final com.disney.wdpro.commons.x time;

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

    /* JADX WARN: Multi-variable type inference failed */
    public f(i0<Character> i0Var, List<? extends au.a0> list, au.w wVar, com.disney.wdpro.commons.x xVar, Context context, au.q qVar) {
        Intrinsics.checkNotNullParameter(i0Var, "characterList");
        Intrinsics.checkNotNullParameter(list, "properties");
        Intrinsics.checkNotNullParameter(wVar, "facilityType");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        this.characterList = i0Var;
        this.properties = list;
        this.facilityType = wVar;
        this.time = xVar;
        this.context = context;
        this.filter = qVar;
        addSource(i0Var, new a(new Function1() { // from class: gu.e
            public final Object invoke(Object obj) {
                return f.c(this.a, (dp.g) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(f fVar, dp.g gVar) {
        if (gVar != null) {
            fVar.setValue(fVar.d(gVar, fVar.properties, fVar.facilityType, fVar.time, fVar.context, fVar.filter));
        }
        return Unit.INSTANCE;
    }

    public ws.e d(dp.g<Character> characters, List<? extends au.a0> properties, au.w facilityType, com.disney.wdpro.commons.x time, Context context, au.q filter) {
        Intrinsics.checkNotNullParameter(characters, "characters");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(facilityType, "facilityType");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        return new ws.e(characters, properties, facilityType, time, context, filter);
    }
}
