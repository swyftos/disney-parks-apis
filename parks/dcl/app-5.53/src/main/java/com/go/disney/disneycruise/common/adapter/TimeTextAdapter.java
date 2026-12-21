package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeTextAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/TimeTextAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;)V", "Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/DiningRotationTimeTextDA$DiningRotationTimeTextDAListener;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class TimeTextAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    private final DiningRotationTimeTextDA.DiningRotationTimeTextDAListener listener;

    public TimeTextAdapter(DiningRotationTimeTextDA.DiningRotationTimeTextDAListener diningRotationTimeTextDAListener) {
        Intrinsics.checkNotNullParameter(diningRotationTimeTextDAListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.listener = diningRotationTimeTextDAListener;
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(114, new OperatingHoursTextDA());
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(118, new BlankSpaceDelegate());
        ((GenericBaseRecyclerViewAdapter) this).delegateAdapters.put(115, new DiningRotationTimeTextDA(diningRotationTimeTextDAListener));
    }
}
