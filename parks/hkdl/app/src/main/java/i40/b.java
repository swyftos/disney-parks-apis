package i40;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import b40.h;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseFragment;
import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import com.disney.wdpro.service.business.DestinationCode;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import p40.u1;
import x40.e;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 L2\u00020\u0001:\u0001MB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00062\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0015H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003J\u0019\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R \u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00150;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\"\u0010?\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006N"}, d2 = {"Li40/b;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "action", "q2", "(Lkotlin/jvm/functions/Function0;)V", "", "getAnalyticsPageName", "()Ljava/lang/String;", "Lm40/b;", "provider", "x2", "(Lm40/b;)V", "w2", "Lz40/a;", "viewModel", "Lm40/c;", "t2", "(Lz40/a;)Lm40/c;", "Lcom/disney/wdpro/service/business/DestinationCode;", NewRelicUtils.ATTRIBUTE_DESTINATION_CODE, "Lcom/disney/wdpro/service/business/DestinationCode;", "s2", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Lr40/a;", "activityActions", "Lr40/a;", "getActivityActions", "()Lr40/a;", "setActivityActions", "(Lr40/a;)V", "Lp40/u1;", "prePlanningFragment", "Lp40/u1;", "u2", "()Lp40/u1;", "z2", "(Lp40/u1;)V", "Landroidx/lifecycle/r0;", "secureBinding", "Landroidx/lifecycle/r0;", "Lx40/e;", "recommenderThemer", "Lx40/e;", "v2", "()Lx40/e;", "setRecommenderThemer", "(Lx40/e;)V", "Lj40/a;", "analyticsUtils", "Lj40/a;", "r2", "()Lj40/a;", "setAnalyticsUtils", "(Lj40/a;)V", "Companion", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b extends DaggerOptionalBaseFragment {
    private r40.a activityActions;

    @Inject
    public DestinationCode destinationCode;
    private u1 prePlanningFragment;
    private final r0<Function0<Unit>> secureBinding = new r0<>();
    public static final int $stable = 8;

    /* JADX INFO: renamed from: i40.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class C0029b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        C0029b(Function1 function1) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (getActivity() instanceof r40.a) {
            r40.a activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.interfaces.ActivityActions");
            this.activityActions = activity;
        }
        Object applicationContext = requireContext().getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        x2((m40.b) applicationContext);
        super/*com.disney.wdpro.commons.f*/.onAttach(context);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(h.fragment_base, container, false);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        this.secureBinding.observe(getViewLifecycleOwner(), new C0029b(new Function1() { // from class: i40.a
            public final Object invoke(Object obj) {
                return b.y2((Function0) obj);
            }
        }));
    }

    protected final void q2(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.secureBinding.postValue(action);
    }

    public final j40.a r2() {
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtils");
        return null;
    }

    public final DestinationCode s2() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException(NewRelicUtils.ATTRIBUTE_DESTINATION_CODE);
        return null;
    }

    public m40.c t2(z40.a viewModel) {
        String string;
        r0<m40.c> r0VarL1;
        m40.c cVar;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("entryPoint")) == null) {
            string = (viewModel == null || (r0VarL1 = viewModel.l1()) == null || (cVar = (m40.c) r0VarL1.getValue()) == null) ? null : cVar.toString();
        }
        if (string == null) {
            string = m40.c.Onboarding_DayOf_NotOnboarded.toString();
        }
        return m40.c.valueOf(string);
    }

    /* JADX INFO: renamed from: u2, reason: from getter */
    public final u1 getPrePlanningFragment() {
        return this.prePlanningFragment;
    }

    public final e v2() {
        Intrinsics.throwUninitializedPropertyAccessException("recommenderThemer");
        return null;
    }

    public void w2() {
    }

    protected void x2(m40.b provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        provider.a();
        throw null;
    }

    public final void z2(u1 u1Var) {
        this.prePlanningFragment = u1Var;
    }
}
