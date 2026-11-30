package com.disney.wdpro.recommender.services.model;

import android.content.Intent;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/PerformanceUtils;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "", RecommenderConstants.RECOMMENDER_PERFORMANCE_LOAD_TIME_SCREEN_NAME, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "extraAttributes", "", "logLoadTime", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView;Ljava/util/Map;)V", "experienceName", "", "startTime", "", RecommenderConstants.RECOMMENDER_PERFORMANCE_BATTERY_START_PROPERTY, "Landroid/content/Intent;", "intent", "logExperienceTime", "(Lcom/disney/wdpro/analytics/o;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Float;Landroid/content/Intent;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PerformanceUtils {
    public static final int $stable = 0;

    @NotNull
    public static final PerformanceUtils INSTANCE = new PerformanceUtils();

    private PerformanceUtils() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logLoadTime$default(PerformanceUtils performanceUtils, o oVar, String str, RecyclerView recyclerView, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        performanceUtils.logLoadTime(oVar, str, recyclerView, map);
    }

    public final void logExperienceTime(@NotNull o crashHelper, @NotNull String experienceName, @Nullable Long startTime, @Nullable Float batteryStart, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(experienceName, "experienceName");
        Intrinsics.checkNotNullParameter(intent, "intent");
        long jNanoTime = System.nanoTime();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (startTime != null) {
            double dLongValue = (jNanoTime - startTime.longValue()) / ((double) 1000000000);
            linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_TOTAL_TIME_PROPERTY, Double.valueOf(dLongValue));
            if (dLongValue >= 90.0d && batteryStart != null) {
                float fFloatValue = batteryStart.floatValue();
                float intExtra = intent.getIntExtra("level", -1) / intent.getIntExtra("scale", -1);
                linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_BATTERY_START_PROPERTY, Float.valueOf(fFloatValue));
                linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_BATTERY_END_PROPERTY, Float.valueOf(intExtra));
            }
            crashHelper.recordCustomEvent(RecommenderConstants.RECOMMENDER_PERFORMANCE_TRACKING, experienceName, linkedHashMap);
        }
    }

    public final void logLoadTime(@NotNull final o crashHelper, @NotNull final String screenName, @NotNull final RecyclerView recyclerView, @Nullable final Map<String, ? extends Object> extraAttributes) {
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(screenName, RecommenderConstants.RECOMMENDER_PERFORMANCE_LOAD_TIME_SCREEN_NAME);
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final long jNanoTime = System.nanoTime();
        recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.disney.wdpro.recommender.core.utils.PerformanceUtils.logLoadTime.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (recyclerView.getMeasuredWidth() <= 0 || recyclerView.getMeasuredHeight() <= 0) {
                    return;
                }
                long jNanoTime2 = System.nanoTime();
                recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                double d = (jNanoTime2 - jNanoTime) / ((double) 1000000000);
                linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_LOAD_TIME_SCREEN_NAME, screenName);
                linkedHashMap.put(RecommenderConstants.RECOMMENDER_PERFORMANCE_LOAD_TIME_PROPERTY, Double.valueOf(d));
                Map<String, Object> map = extraAttributes;
                if (map != null) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                crashHelper.recordCustomEvent(RecommenderConstants.RECOMMENDER_PERFORMANCE_TRACKING, RecommenderConstants.RECOMMENDER_PERFORMANCE_LOAD_TIME, linkedHashMap);
            }
        });
    }
}
