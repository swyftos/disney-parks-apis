package apptentive.com.android.feedback.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0018\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\u0005J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/model/RandomSampling;", "", "percents", "", "", "", "(Ljava/util/Map;)V", "getPercents", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "getOrPutRandomValue", "id", "debug", "getRandomValue", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RandomSampling {

    @NotNull
    private final Map<String, Double> percents;

    /* JADX WARN: Illegal instructions before constructor call */
    public RandomSampling() {
        Map map = null;
        this(map, 1, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RandomSampling copy$default(RandomSampling randomSampling, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            map = randomSampling.percents;
        }
        return randomSampling.copy(map);
    }

    public static /* synthetic */ double getOrPutRandomValue$default(RandomSampling randomSampling, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return randomSampling.getOrPutRandomValue(str, z);
    }

    @NotNull
    public final Map<String, Double> component1() {
        return this.percents;
    }

    @NotNull
    public final RandomSampling copy(@NotNull Map<String, Double> percents) {
        Intrinsics.checkNotNullParameter(percents, "percents");
        return new RandomSampling(percents);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RandomSampling) && Intrinsics.areEqual(this.percents, ((RandomSampling) other).percents);
    }

    public final double getOrPutRandomValue(@NotNull String id2, boolean debug) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Map<String, Double> map = this.percents;
        Double dValueOf = map.get(id2);
        if (dValueOf == null) {
            dValueOf = Double.valueOf(debug ? 50.0d : Random.Default.nextDouble(99.9d));
            map.put(id2, dValueOf);
        }
        return dValueOf.doubleValue();
    }

    @NotNull
    public final Map<String, Double> getPercents() {
        return this.percents;
    }

    public final double getRandomValue() {
        return Random.Default.nextDouble(99.9d);
    }

    public int hashCode() {
        return this.percents.hashCode();
    }

    @NotNull
    public String toString() {
        return "RandomSampling(percents=" + this.percents + ')';
    }

    public RandomSampling(@NotNull Map<String, Double> map) {
        Intrinsics.checkNotNullParameter(map, "percents");
        this.percents = map;
    }

    public /* synthetic */ RandomSampling(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new LinkedHashMap() : map);
    }
}
