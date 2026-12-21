package com.go.disney.disneycruise.athome.messaging.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubscriptionList.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0010R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\tR\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "", "builder", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList$Builder;", "<init>", "(Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList$Builder;)V", AnalyticsConstants.EVENT_ID, "", "getId", "()Ljava/lang/String;", "type", "getType", AppMeasurementSdk.ConditionalUserProperty.NAME, "getName", "isEnabled", "", "()Z", "description", "getDescription", "properties", "", "getProperties", "()Ljava/util/Map;", "Builder", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class SubscriptionList {
    public static final int $stable = 8;
    private final String description;
    private final String id;
    private final boolean isEnabled;
    private final String name;
    private final Map<String, String> properties;
    private final String type;

    public /* synthetic */ SubscriptionList(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private SubscriptionList(Builder builder) {
        this.id = builder.getId();
        this.type = builder.getType();
        this.name = builder.getName();
        this.isEnabled = builder.getEnabled();
        this.description = builder.getDescription();
        this.properties = builder.getProperties();
    }

    public final String getId() {
        return this.id;
    }

    public final String getType() {
        return this.type;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Map<String, String> getProperties() {
        return this.properties;
    }

    /* JADX INFO: compiled from: SubscriptionList.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0019\u001a\u00020\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0013@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList$Builder;", "", AnalyticsConstants.EVENT_ID, "", AppMeasurementSdk.ConditionalUserProperty.NAME, "type", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getType", "getDescription", "properties", "", "getProperties", "()Ljava/util/Map;", "value", "", "enabled", "getEnabled", "()Z", "withProperty", "key", "build", "Lcom/go/disney/disneycruise/athome/messaging/model/SubscriptionList;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Builder {
        public static final int $stable = 8;
        private final String description;
        private boolean enabled;
        private final String id;
        private final String name;
        private final Map<String, String> properties;
        private final String type;

        public Builder(String str, String str2, String str3, String str4) {
            this.id = str;
            this.name = str2;
            this.type = str3;
            this.description = str4;
            HashMap mapNewHashMap = Maps.newHashMap();
            Intrinsics.checkNotNullExpressionValue(mapNewHashMap, "newHashMap(...)");
            this.properties = mapNewHashMap;
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getType() {
            return this.type;
        }

        public final String getDescription() {
            return this.description;
        }

        public final Map<String, String> getProperties() {
            return this.properties;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final Builder withProperty(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.properties.put(key, value);
            return this;
        }

        public final Builder enabled(boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        public final SubscriptionList build() {
            return new SubscriptionList(this, null);
        }
    }
}
