package com.go.disney.disneycruise.util;

import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewDA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewDAHelper.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/util/ViewDAHelper;", "", "<init>", "()V", "", "code", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "getCommonViewDA", "(Ljava/lang/String;)Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ViewDAHelper {
    public static final ViewDAHelper INSTANCE = new ViewDAHelper();

    private ViewDAHelper() {
    }

    public final DelegateAdapter<?, ?> getCommonViewDA(String code) {
        if (Intrinsics.areEqual(code, "00000030")) {
            return new CommonImageViewDA();
        }
        if (Intrinsics.areEqual(code, "00000211")) {
            return new MoreInfoViewDA();
        }
        return null;
    }
}
