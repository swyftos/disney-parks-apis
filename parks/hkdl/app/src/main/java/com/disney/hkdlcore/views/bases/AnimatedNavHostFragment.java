package com.disney.hkdlcore.views.bases;

import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.n0;
import androidx.navigation.n2;
import com.couchbase.lite.internal.core.C4Constants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/hkdlcore/views/bases/AnimatedNavHostFragment;", "Landroidx/navigation/fragment/NavHostFragment;", "<init>", "()V", "Landroidx/navigation/n0;", "navController", C4Constants.LogDomain.DEFAULT, "onCreateNavController", "(Landroidx/navigation/n0;)V", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class AnimatedNavHostFragment extends NavHostFragment implements TraceFieldInterface {
    public static final int $stable = 8;
    public Trace _nr_trace;

    protected void onCreateNavController(n0 navController) {
        Intrinsics.checkNotNullParameter(navController, "navController");
        super.onCreateNavController(navController);
        n2 n2VarZ = navController.z();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        n2VarZ.b(new FragmentNavigatorWithDefaultAnimations(contextRequireContext, childFragmentManager, getId()));
    }

    protected void onStart() {
        super/*androidx.fragment.app.Fragment*/.onStart();
    }

    protected void onStop() {
        super/*androidx.fragment.app.Fragment*/.onStop();
    }
}
