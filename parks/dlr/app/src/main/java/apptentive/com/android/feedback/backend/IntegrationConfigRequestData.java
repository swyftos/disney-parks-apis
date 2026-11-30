package apptentive.com.android.feedback.backend;

import androidx.annotation.Keep;
import apptentive.com.android.feedback.model.IntegrationConfig;
import apptentive.com.android.feedback.model.IntegrationConfigItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0083\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019Bm\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u0019\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003J\u0019\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0003Jq\u0010\u0012\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0004HÖ\u0001R!\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData;", "", "apptentive", "", "", "amazonAwsSns", "urbanAirship", "parse", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getAmazonAwsSns", "()Ljava/util/Map;", "getApptentive", "getParse", "getUrbanAirship", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final /* data */ class IntegrationConfigRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final Map<String, Object> amazonAwsSns;

    @Nullable
    private final Map<String, Object> apptentive;

    @Nullable
    private final Map<String, Object> parse;

    @Nullable
    private final Map<String, Object> urbanAirship;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData$Companion;", "", "()V", "from", "Lapptentive/com/android/feedback/backend/IntegrationConfigRequestData;", "config", "Lapptentive/com/android/feedback/model/IntegrationConfig;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntegrationConfigRequestData from(@NotNull IntegrationConfig config) {
            Intrinsics.checkNotNullParameter(config, "config");
            IntegrationConfigItem apptentive2 = config.getApptentive();
            Map<String, Object> contents = apptentive2 != null ? apptentive2.getContents() : null;
            IntegrationConfigItem amazonAwsSns = config.getAmazonAwsSns();
            Map<String, Object> contents2 = amazonAwsSns != null ? amazonAwsSns.getContents() : null;
            IntegrationConfigItem urbanAirship = config.getUrbanAirship();
            Map<String, Object> contents3 = urbanAirship != null ? urbanAirship.getContents() : null;
            IntegrationConfigItem parse = config.getParse();
            return new IntegrationConfigRequestData(contents, contents2, contents3, parse != null ? parse.getContents() : null);
        }

        private Companion() {
        }
    }

    public IntegrationConfigRequestData() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IntegrationConfigRequestData copy$default(IntegrationConfigRequestData integrationConfigRequestData, Map map, Map map2, Map map3, Map map4, int i, Object obj) {
        if ((i & 1) != 0) {
            map = integrationConfigRequestData.apptentive;
        }
        if ((i & 2) != 0) {
            map2 = integrationConfigRequestData.amazonAwsSns;
        }
        if ((i & 4) != 0) {
            map3 = integrationConfigRequestData.urbanAirship;
        }
        if ((i & 8) != 0) {
            map4 = integrationConfigRequestData.parse;
        }
        return integrationConfigRequestData.copy(map, map2, map3, map4);
    }

    @Nullable
    public final Map<String, Object> component1() {
        return this.apptentive;
    }

    @Nullable
    public final Map<String, Object> component2() {
        return this.amazonAwsSns;
    }

    @Nullable
    public final Map<String, Object> component3() {
        return this.urbanAirship;
    }

    @Nullable
    public final Map<String, Object> component4() {
        return this.parse;
    }

    @NotNull
    public final IntegrationConfigRequestData copy(@Nullable Map<String, ? extends Object> apptentive2, @Nullable Map<String, ? extends Object> amazonAwsSns, @Nullable Map<String, ? extends Object> urbanAirship, @Nullable Map<String, ? extends Object> parse) {
        return new IntegrationConfigRequestData(apptentive2, amazonAwsSns, urbanAirship, parse);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrationConfigRequestData)) {
            return false;
        }
        IntegrationConfigRequestData integrationConfigRequestData = (IntegrationConfigRequestData) other;
        return Intrinsics.areEqual(this.apptentive, integrationConfigRequestData.apptentive) && Intrinsics.areEqual(this.amazonAwsSns, integrationConfigRequestData.amazonAwsSns) && Intrinsics.areEqual(this.urbanAirship, integrationConfigRequestData.urbanAirship) && Intrinsics.areEqual(this.parse, integrationConfigRequestData.parse);
    }

    @Nullable
    public final Map<String, Object> getAmazonAwsSns() {
        return this.amazonAwsSns;
    }

    @Nullable
    public final Map<String, Object> getApptentive() {
        return this.apptentive;
    }

    @Nullable
    public final Map<String, Object> getParse() {
        return this.parse;
    }

    @Nullable
    public final Map<String, Object> getUrbanAirship() {
        return this.urbanAirship;
    }

    public int hashCode() {
        Map<String, Object> map = this.apptentive;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, Object> map2 = this.amazonAwsSns;
        int iHashCode2 = (iHashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, Object> map3 = this.urbanAirship;
        int iHashCode3 = (iHashCode2 + (map3 == null ? 0 : map3.hashCode())) * 31;
        Map<String, Object> map4 = this.parse;
        return iHashCode3 + (map4 != null ? map4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IntegrationConfigRequestData(apptentive=" + this.apptentive + ", amazonAwsSns=" + this.amazonAwsSns + ", urbanAirship=" + this.urbanAirship + ", parse=" + this.parse + ')';
    }

    public IntegrationConfigRequestData(@Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2, @Nullable Map<String, ? extends Object> map3, @Nullable Map<String, ? extends Object> map4) {
        this.apptentive = map;
        this.amazonAwsSns = map2;
        this.urbanAirship = map3;
        this.parse = map4;
    }

    public /* synthetic */ IntegrationConfigRequestData(Map map, Map map2, Map map3, Map map4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : map, (i & 2) != 0 ? null : map2, (i & 4) != 0 ? null : map3, (i & 8) != 0 ? null : map4);
    }
}
