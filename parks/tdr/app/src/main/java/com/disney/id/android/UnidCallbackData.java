package com.disney.id.android;

import androidx.annotation.Keep;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: UnidCallbackData.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@Keep
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J@\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR'\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/disney/id/android/UnidCallbackData;", "Lcom/disney/id/android/v;", "", "success", "Lcom/disney/id/android/OneIDError;", "error", "", "", "result", "<init>", "(ZLcom/disney/id/android/OneIDError;Ljava/util/Map;)V", "component1", "()Z", "component2", "()Lcom/disney/id/android/OneIDError;", "component3", "()Ljava/util/Map;", "copy", "(ZLcom/disney/id/android/OneIDError;Ljava/util/Map;)Lcom/disney/id/android/UnidCallbackData;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getSuccess", "Lcom/disney/id/android/OneIDError;", "getError", "Ljava/util/Map;", "getResult", "OneID_release"}, k = 1, mv = {1, p123z0.e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final /* data */ class UnidCallbackData extends C1141v {
    private final OneIDError error;
    private final Map<String, String> result;
    private final boolean success;

    public /* synthetic */ UnidCallbackData(boolean z4, OneIDError oneIDError, Map map, int i5, kotlin.jvm.internal.k kVar) {
        this(z4, (i5 & 2) != 0 ? null : oneIDError, (i5 & 4) != 0 ? null : map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UnidCallbackData copy$default(UnidCallbackData unidCallbackData, boolean z4, OneIDError oneIDError, Map map, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z4 = unidCallbackData.getSuccess();
        }
        if ((i5 & 2) != 0) {
            oneIDError = unidCallbackData.getError();
        }
        if ((i5 & 4) != 0) {
            map = unidCallbackData.result;
        }
        return unidCallbackData.copy(z4, oneIDError, map);
    }

    public final boolean component1() {
        return getSuccess();
    }

    public final OneIDError component2() {
        return getError();
    }

    public final Map<String, String> component3() {
        return this.result;
    }

    public final UnidCallbackData copy(boolean success, OneIDError error, Map<String, String> result) {
        return new UnidCallbackData(success, error, result);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnidCallbackData)) {
            return false;
        }
        UnidCallbackData unidCallbackData = (UnidCallbackData) other;
        return getSuccess() == unidCallbackData.getSuccess() && kotlin.jvm.internal.t.a(getError(), unidCallbackData.getError()) && kotlin.jvm.internal.t.a(this.result, unidCallbackData.result);
    }

    @Override // com.disney.id.android.C1141v
    public OneIDError getError() {
        return this.error;
    }

    public final Map<String, String> getResult() {
        return this.result;
    }

    @Override // com.disney.id.android.C1141v
    public boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        boolean success = getSuccess();
        int i5 = success;
        if (success) {
            i5 = 1;
        }
        int iHashCode = ((i5 * 31) + (getError() == null ? 0 : getError().hashCode())) * 31;
        Map<String, String> map = this.result;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "UnidCallbackData(success=" + getSuccess() + ", error=" + getError() + ", result=" + this.result + ")";
    }

    public UnidCallbackData(boolean z4, OneIDError oneIDError, Map<String, String> map) {
        super(z4, oneIDError);
        this.success = z4;
        this.error = oneIDError;
        this.result = map;
    }
}
