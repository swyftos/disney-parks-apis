package com.disney.cruise.disneycruise.hybrid.plugin;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlertMessage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u001a\u0010\u0013\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/disney/cruise/disneycruise/hybrid/plugin/AlertMessage;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "titleKey", "Ljava/lang/String;", "getTitleKey", "subtitleKey", "getSubtitleKey", "primaryButtonKey", "getPrimaryButtonKey", "secondaryButtonKey", "getSecondaryButtonKey", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AlertMessage {

    @SerializedName("primaryButton")
    private final String primaryButtonKey;

    @SerializedName("secondaryButton")
    private final String secondaryButtonKey;

    @SerializedName("subtitle")
    private final String subtitleKey;

    @SerializedName("title")
    private final String titleKey;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlertMessage)) {
            return false;
        }
        AlertMessage alertMessage = (AlertMessage) other;
        return Intrinsics.areEqual(this.titleKey, alertMessage.titleKey) && Intrinsics.areEqual(this.subtitleKey, alertMessage.subtitleKey) && Intrinsics.areEqual(this.primaryButtonKey, alertMessage.primaryButtonKey) && Intrinsics.areEqual(this.secondaryButtonKey, alertMessage.secondaryButtonKey);
    }

    public int hashCode() {
        return (((((this.titleKey.hashCode() * 31) + this.subtitleKey.hashCode()) * 31) + this.primaryButtonKey.hashCode()) * 31) + this.secondaryButtonKey.hashCode();
    }

    public String toString() {
        return "AlertMessage(titleKey=" + this.titleKey + ", subtitleKey=" + this.subtitleKey + ", primaryButtonKey=" + this.primaryButtonKey + ", secondaryButtonKey=" + this.secondaryButtonKey + ")";
    }

    public final String getTitleKey() {
        return this.titleKey;
    }

    public final String getSubtitleKey() {
        return this.subtitleKey;
    }

    public final String getPrimaryButtonKey() {
        return this.primaryButtonKey;
    }

    public final String getSecondaryButtonKey() {
        return this.secondaryButtonKey;
    }
}
