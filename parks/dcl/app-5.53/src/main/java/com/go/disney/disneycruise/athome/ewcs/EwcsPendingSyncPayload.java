package com.go.disney.disneycruise.athome.ewcs;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EwcsPendingSyncPayload.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsPendingSyncPayload;", "", AnalyticsConstants.KEY_SWID, "", "countryCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSwid", "()Ljava/lang/String;", "getCountryCode", "toJson", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final /* data */ class EwcsPendingSyncPayload {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("countryCode")
    private final String countryCode;

    @SerializedName(AnalyticsConstants.KEY_SWID)
    private final String swid;

    public static /* synthetic */ EwcsPendingSyncPayload copy$default(EwcsPendingSyncPayload ewcsPendingSyncPayload, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ewcsPendingSyncPayload.swid;
        }
        if ((i & 2) != 0) {
            str2 = ewcsPendingSyncPayload.countryCode;
        }
        return ewcsPendingSyncPayload.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSwid() {
        return this.swid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCountryCode() {
        return this.countryCode;
    }

    public final EwcsPendingSyncPayload copy(String swid, String countryCode) {
        Intrinsics.checkNotNullParameter(swid, AnalyticsConstants.KEY_SWID);
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        return new EwcsPendingSyncPayload(swid, countryCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EwcsPendingSyncPayload)) {
            return false;
        }
        EwcsPendingSyncPayload ewcsPendingSyncPayload = (EwcsPendingSyncPayload) other;
        return Intrinsics.areEqual(this.swid, ewcsPendingSyncPayload.swid) && Intrinsics.areEqual(this.countryCode, ewcsPendingSyncPayload.countryCode);
    }

    public int hashCode() {
        return (this.swid.hashCode() * 31) + this.countryCode.hashCode();
    }

    public String toString() {
        return "EwcsPendingSyncPayload(swid=" + this.swid + ", countryCode=" + this.countryCode + ")";
    }

    public EwcsPendingSyncPayload(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsConstants.KEY_SWID);
        Intrinsics.checkNotNullParameter(str2, "countryCode");
        this.swid = str;
        this.countryCode = str2;
    }

    public final String getSwid() {
        return this.swid;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String toJson() {
        String json = GsonInstrumentation.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    /* JADX INFO: compiled from: EwcsPendingSyncPayload.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/athome/ewcs/EwcsPendingSyncPayload$Companion;", "", "<init>", "()V", "fromJson", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsPendingSyncPayload;", "json", "", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @Instrumented
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EwcsPendingSyncPayload fromJson(String json) {
            if (json != null && !StringsKt.isBlank(json)) {
                try {
                    return (EwcsPendingSyncPayload) GsonInstrumentation.fromJson(new Gson(), json, EwcsPendingSyncPayload.class);
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }
}
