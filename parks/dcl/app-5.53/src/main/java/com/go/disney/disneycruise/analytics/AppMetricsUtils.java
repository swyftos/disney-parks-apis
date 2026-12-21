package com.go.disney.disneycruise.analytics;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppMetricsUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/analytics/AppMetricsUtils;", "", "<init>", "()V", "", "value", "", "isValidSizeAttributeValue", "(Ljava/lang/String;)Z", "getValidSizeAttributeValue", "(Ljava/lang/String;)Ljava/lang/String;", "getValueOrNa", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class AppMetricsUtils {
    public static final AppMetricsUtils INSTANCE = new AppMetricsUtils();

    private AppMetricsUtils() {
    }

    public final String getValidSizeAttributeValue(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (isValidSizeAttributeValue(value)) {
            return value;
        }
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return StringsKt.decodeToString$default(bytes, 0, 4095, false, 4, (Object) null);
    }

    public final String getValueOrNa(String value) {
        return (value == null || value.length() == 0 || Intrinsics.areEqual("\"\"", value)) ? "N/A" : value;
    }

    private final boolean isValidSizeAttributeValue(String value) {
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes.length < 4096;
    }
}
