package com.go.disney.disneycruise.common.adapter;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningRotationTimeTextRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextRM;", "Lcom/go/disney/disneycruise/common/adapter/TimeTextRM;", "label", "", "startTime", "importantForAccessibility", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getLabel", "()Ljava/lang/String;", "getImportantForAccessibility", "()Z", "getViewType", "", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DiningRotationTimeTextRM extends TimeTextRM {
    private final boolean importantForAccessibility;
    private final String label;

    public int getViewType() {
        return 115;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiningRotationTimeTextRM(String str, String str2, boolean z) {
        super(str2);
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "startTime");
        this.label = str;
        this.importantForAccessibility = z;
    }

    public /* synthetic */ DiningRotationTimeTextRM(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z);
    }

    public final boolean getImportantForAccessibility() {
        return this.importantForAccessibility;
    }

    public final String getLabel() {
        return this.label;
    }
}
