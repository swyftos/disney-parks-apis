package com.disney.cruise.disneycruise.adapters;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: MinorPermissionsTutorialHeaderRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialHeaderRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "<init>", "()V", "getViewType", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MinorPermissionsTutorialHeaderRM implements RecyclerViewType, Serializable {
    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return MinorPermissionsTutorialAdapter.MinorPermissionsTutorialViewType.MINOR_PERMISSION_TUTORIAL_HEADER.ordinal();
    }
}
