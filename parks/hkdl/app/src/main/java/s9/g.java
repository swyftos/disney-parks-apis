package s9;

import android.content.Intent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qm.n;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Ly40/g;", "", "<init>", "()V", "Lqm/n;", "crashHelper", "", "screenName", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "extraAttributes", "", "b", "(Lqm/n;Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/Map;)V", "experienceName", "", "startTime", "", "batteryStart", "Landroid/content/Intent;", "intent", "a", "(Lqm/n;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Float;Landroid/content/Intent;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g {
    public static final g INSTANCE = new g();

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"y40/g$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "", "onGlobalLayout", "()V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ n $crashHelper;
        final /* synthetic */ Map<String, Object> $extraAttributes;
        final /* synthetic */ RecyclerView $recyclerView;
        final /* synthetic */ String $screenName;
        final /* synthetic */ long $startLoadTime;

        a(RecyclerView recyclerView, long j, String str, Map<String, ? extends Object> map, n nVar) {
            this.$recyclerView = recyclerView;
            this.$startLoadTime = j;
            this.$screenName = str;
            this.$extraAttributes = map;
            this.$crashHelper = nVar;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (this.$recyclerView.getMeasuredWidth() <= 0 || this.$recyclerView.getMeasuredHeight() <= 0) {
                return;
            }
            long jNanoTime = System.nanoTime();
            this.$recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            double d = (jNanoTime - this.$startLoadTime) / ((double) 1000000000);
            linkedHashMap.put("screenName", this.$screenName);
            linkedHashMap.put("loadTime", Double.valueOf(d));
            Map<String, Object> map = this.$extraAttributes;
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            this.$crashHelper.recordCustomEvent("RecommenderPerformanceTracking", "RecommenderLoadTime", linkedHashMap);
        }
    }

    private g() {
    }

    public final void a(n crashHelper, String experienceName, Long startTime, Float batteryStart, Intent intent) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(intent, "intent");
        long jNanoTime = System.nanoTime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (startTime != null) {
            double dLongValue = (jNanoTime - startTime.longValue()) / ((double) 1000000000);
            linkedHashMap.put("totalTime", Double.valueOf(dLongValue));
            if (dLongValue >= 90.0d && batteryStart != null) {
                float fFloatValue = batteryStart.floatValue();
                float intExtra = intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1);
                linkedHashMap.put("batteryStart", Float.valueOf(fFloatValue));
                linkedHashMap.put("batteryEnd", Float.valueOf(intExtra));
            }
            crashHelper.recordCustomEvent("RecommenderPerformanceTracking", experienceName, linkedHashMap);
        }
    }

    public final void b(n crashHelper, String screenName, RecyclerView recyclerView, Map<String, ? extends Object> extraAttributes) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new a(recyclerView, System.nanoTime(), screenName, extraAttributes, crashHelper));
    }
}
