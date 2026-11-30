package t90;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.disney.wdpro.itinerary_cache.domain.interactor.GetMyPlansTtlInteractorImpl;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Instrumented
public abstract class a<V extends View> {
    private final TimeInterpolator a = new PathInterpolator(0.1f, 0.1f, BitmapDescriptorFactory.HUE_RED, 1.0f);
    protected final V b;
    protected final int c;
    protected final int d;
    protected final int e;
    private androidx.activity.e f;

    public a(V v) {
        this.b = v;
        Context context = v.getContext();
        this.c = h.f(context, i90.c.J, GetMyPlansTtlInteractorImpl.VQ_TTL_VALUE);
        this.d = h.f(context, i90.c.N, 150);
        this.e = h.f(context, i90.c.M, 100);
    }

    public float a(float f) {
        return this.a.getInterpolation(f);
    }

    protected androidx.activity.e b() {
        if (this.f == null) {
            LogInstrumentation.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        androidx.activity.e eVar = this.f;
        this.f = null;
        return eVar;
    }

    public androidx.activity.e c() {
        androidx.activity.e eVar = this.f;
        this.f = null;
        return eVar;
    }

    protected void d(androidx.activity.e eVar) {
        this.f = eVar;
    }

    protected androidx.activity.e e(androidx.activity.e eVar) {
        if (this.f == null) {
            LogInstrumentation.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.activity.e eVar2 = this.f;
        this.f = eVar;
        return eVar2;
    }
}
