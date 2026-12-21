package co.ujet.android.api.request;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0005R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/api/request/EscalationRequest;", "", "", "deflectionChannel", "Ljava/lang/String;", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final /* data */ class EscalationRequest {
    public static final EscalationRequest a = new EscalationRequest(0);

    @SerializedName("deflection_channel")
    private final String deflectionChannel = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/api/request/EscalationRequest$Companion;", "", "Lco/ujet/android/api/request/EscalationRequest;", "VIRTUAL_AGENT", "Lco/ujet/android/api/request/EscalationRequest;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    public EscalationRequest() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EscalationRequest) && Intrinsics.areEqual(this.deflectionChannel, ((EscalationRequest) obj).deflectionChannel);
    }

    public final int hashCode() {
        String str = this.deflectionChannel;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return "EscalationRequest(deflectionChannel=" + this.deflectionChannel + ")";
    }

    public EscalationRequest(int i) {
    }
}
