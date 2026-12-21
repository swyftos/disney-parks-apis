package com.go.disney.disneycruise.actionsheet.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: compiled from: ActionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00028\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b\"\u0004\b\u000b\u0010\u0005¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;", "T", "Ljava/io/Serializable;", "data", "<init>", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "value", "getValue", "setValue", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ActionItemData<T> implements Serializable {
    private final T data;
    private T value;

    public ActionItemData(T t) {
        this.data = t;
        this.value = t;
    }

    public final T getValue() {
        return this.value;
    }
}
