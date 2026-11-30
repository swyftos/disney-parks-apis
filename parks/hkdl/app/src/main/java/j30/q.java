package j30;

import android.graphics.Rect;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Instrumented
public abstract class q {
    private static final String TAG = "q";

    class a implements Comparator<i30.k> {
        final /* synthetic */ i30.k val$desired;

        a(i30.k kVar) {
            this.val$desired = kVar;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(i30.k kVar, i30.k kVar2) {
            return Float.compare(q.this.c(kVar2, this.val$desired), q.this.c(kVar, this.val$desired));
        }
    }

    public List<i30.k> a(List<i30.k> list, i30.k kVar) {
        if (kVar == null) {
            return list;
        }
        Collections.sort(list, new a(kVar));
        return list;
    }

    public i30.k b(List<i30.k> list, i30.k kVar) {
        List<i30.k> listA = a(list, kVar);
        String str = TAG;
        LogInstrumentation.i(str, "Viewfinder size: " + kVar);
        LogInstrumentation.i(str, "Preview in order of preference: " + listA);
        return listA.get(0);
    }

    protected abstract float c(i30.k kVar, i30.k kVar2);

    public abstract Rect d(i30.k kVar, i30.k kVar2);
}
