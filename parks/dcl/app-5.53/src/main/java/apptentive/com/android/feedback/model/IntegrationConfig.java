package apptentive.com.android.feedback.model;

import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* JADX INFO: compiled from: IntegrationConfig.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0016\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001dJ\t\u0010\u001f\u001a\u00020\u001eHÖ\u0001J\u001a\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d*\u00020\u0003H\u0002R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006!"}, d2 = {"Lapptentive/com/android/feedback/model/IntegrationConfig;", "", "apptentive", "Lapptentive/com/android/feedback/model/IntegrationConfigItem;", "amazonAwsSns", "urbanAirship", IntegrationConfig.INTEGRATION_PARSE, "(Lapptentive/com/android/feedback/model/IntegrationConfigItem;Lapptentive/com/android/feedback/model/IntegrationConfigItem;Lapptentive/com/android/feedback/model/IntegrationConfigItem;Lapptentive/com/android/feedback/model/IntegrationConfigItem;)V", "getAmazonAwsSns", "()Lapptentive/com/android/feedback/model/IntegrationConfigItem;", "setAmazonAwsSns", "(Lapptentive/com/android/feedback/model/IntegrationConfigItem;)V", "getApptentive", "setApptentive", "getParse", "setParse", "getUrbanAirship", "setUrbanAirship", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toPayload", "", "", "toString", "Companion", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IntegrationConfig {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String INTEGRATION_APPTENTIVE_PUSH = "apptentive_push";

    @Deprecated
    private static final String INTEGRATION_AWS_SNS = "aws_sns";

    @Deprecated
    private static final String INTEGRATION_PARSE = "parse";

    @Deprecated
    private static final String INTEGRATION_URBAN_AIRSHIP = "urban_airship";
    private IntegrationConfigItem amazonAwsSns;
    private IntegrationConfigItem apptentive;
    private IntegrationConfigItem parse;
    private IntegrationConfigItem urbanAirship;

    public IntegrationConfig() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ IntegrationConfig copy$default(IntegrationConfig integrationConfig, IntegrationConfigItem integrationConfigItem, IntegrationConfigItem integrationConfigItem2, IntegrationConfigItem integrationConfigItem3, IntegrationConfigItem integrationConfigItem4, int i, Object obj) {
        if ((i & 1) != 0) {
            integrationConfigItem = integrationConfig.apptentive;
        }
        if ((i & 2) != 0) {
            integrationConfigItem2 = integrationConfig.amazonAwsSns;
        }
        if ((i & 4) != 0) {
            integrationConfigItem3 = integrationConfig.urbanAirship;
        }
        if ((i & 8) != 0) {
            integrationConfigItem4 = integrationConfig.parse;
        }
        return integrationConfig.copy(integrationConfigItem, integrationConfigItem2, integrationConfigItem3, integrationConfigItem4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IntegrationConfigItem getApptentive() {
        return this.apptentive;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IntegrationConfigItem getAmazonAwsSns() {
        return this.amazonAwsSns;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IntegrationConfigItem getUrbanAirship() {
        return this.urbanAirship;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final IntegrationConfigItem getParse() {
        return this.parse;
    }

    public final IntegrationConfig copy(IntegrationConfigItem apptentive2, IntegrationConfigItem amazonAwsSns, IntegrationConfigItem urbanAirship, IntegrationConfigItem parse) {
        return new IntegrationConfig(apptentive2, amazonAwsSns, urbanAirship, parse);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntegrationConfig)) {
            return false;
        }
        IntegrationConfig integrationConfig = (IntegrationConfig) other;
        return Intrinsics.areEqual(this.apptentive, integrationConfig.apptentive) && Intrinsics.areEqual(this.amazonAwsSns, integrationConfig.amazonAwsSns) && Intrinsics.areEqual(this.urbanAirship, integrationConfig.urbanAirship) && Intrinsics.areEqual(this.parse, integrationConfig.parse);
    }

    public int hashCode() {
        IntegrationConfigItem integrationConfigItem = this.apptentive;
        int iHashCode = (integrationConfigItem == null ? 0 : integrationConfigItem.hashCode()) * 31;
        IntegrationConfigItem integrationConfigItem2 = this.amazonAwsSns;
        int iHashCode2 = (iHashCode + (integrationConfigItem2 == null ? 0 : integrationConfigItem2.hashCode())) * 31;
        IntegrationConfigItem integrationConfigItem3 = this.urbanAirship;
        int iHashCode3 = (iHashCode2 + (integrationConfigItem3 == null ? 0 : integrationConfigItem3.hashCode())) * 31;
        IntegrationConfigItem integrationConfigItem4 = this.parse;
        return iHashCode3 + (integrationConfigItem4 != null ? integrationConfigItem4.hashCode() : 0);
    }

    public String toString() {
        return "IntegrationConfig(apptentive=" + this.apptentive + ", amazonAwsSns=" + this.amazonAwsSns + ", urbanAirship=" + this.urbanAirship + ", parse=" + this.parse + ')';
    }

    public IntegrationConfig(IntegrationConfigItem integrationConfigItem, IntegrationConfigItem integrationConfigItem2, IntegrationConfigItem integrationConfigItem3, IntegrationConfigItem integrationConfigItem4) {
        this.apptentive = integrationConfigItem;
        this.amazonAwsSns = integrationConfigItem2;
        this.urbanAirship = integrationConfigItem3;
        this.parse = integrationConfigItem4;
    }

    public /* synthetic */ IntegrationConfig(IntegrationConfigItem integrationConfigItem, IntegrationConfigItem integrationConfigItem2, IntegrationConfigItem integrationConfigItem3, IntegrationConfigItem integrationConfigItem4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : integrationConfigItem, (i & 2) != 0 ? null : integrationConfigItem2, (i & 4) != 0 ? null : integrationConfigItem3, (i & 8) != 0 ? null : integrationConfigItem4);
    }

    public final IntegrationConfigItem getApptentive() {
        return this.apptentive;
    }

    public final void setApptentive(IntegrationConfigItem integrationConfigItem) {
        this.apptentive = integrationConfigItem;
    }

    public final IntegrationConfigItem getAmazonAwsSns() {
        return this.amazonAwsSns;
    }

    public final void setAmazonAwsSns(IntegrationConfigItem integrationConfigItem) {
        this.amazonAwsSns = integrationConfigItem;
    }

    public final IntegrationConfigItem getUrbanAirship() {
        return this.urbanAirship;
    }

    public final void setUrbanAirship(IntegrationConfigItem integrationConfigItem) {
        this.urbanAirship = integrationConfigItem;
    }

    public final IntegrationConfigItem getParse() {
        return this.parse;
    }

    public final void setParse(IntegrationConfigItem integrationConfigItem) {
        this.parse = integrationConfigItem;
    }

    public final Map<String, Object> toPayload() {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IntegrationConfigItem integrationConfigItem = this.apptentive;
            if (integrationConfigItem != null) {
                linkedHashMap.put(INTEGRATION_APPTENTIVE_PUSH, integrationConfigItem != null ? toPayload(integrationConfigItem) : null);
            }
            IntegrationConfigItem integrationConfigItem2 = this.amazonAwsSns;
            if (integrationConfigItem2 != null) {
                linkedHashMap.put(INTEGRATION_AWS_SNS, integrationConfigItem2 != null ? toPayload(integrationConfigItem2) : null);
            }
            IntegrationConfigItem integrationConfigItem3 = this.urbanAirship;
            if (integrationConfigItem3 != null) {
                linkedHashMap.put(INTEGRATION_URBAN_AIRSHIP, integrationConfigItem3 != null ? toPayload(integrationConfigItem3) : null);
            }
            IntegrationConfigItem integrationConfigItem4 = this.parse;
            if (integrationConfigItem4 != null) {
                linkedHashMap.put(INTEGRATION_PARSE, integrationConfigItem4 != null ? toPayload(integrationConfigItem4) : null);
            }
            return linkedHashMap;
        } catch (JSONException e) {
            Log.e(LogTags.INSTANCE.getPUSH_NOTIFICATION(), "Exception when converting Integration Config", e);
            return null;
        }
    }

    private final Map<String, Object> toPayload(IntegrationConfigItem integrationConfigItem) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : integrationConfigItem.getContents().keySet()) {
            linkedHashMap.put(str, integrationConfigItem.getContents().get(str));
        }
        return linkedHashMap;
    }

    /* JADX INFO: compiled from: IntegrationConfig.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lapptentive/com/android/feedback/model/IntegrationConfig$Companion;", "", "()V", "INTEGRATION_APPTENTIVE_PUSH", "", "INTEGRATION_AWS_SNS", "INTEGRATION_PARSE", "INTEGRATION_URBAN_AIRSHIP", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
