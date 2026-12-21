package com.disney.cruise.disneycruise.feature.dmuster;

import androidx.collection.SparseArrayCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.ActionEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterLandingAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001bB\u0013\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t0\b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;", "listener", "<init>", "(Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;)V", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "delegatesMap", "", "registerDelegates", "(Landroidx/collection/SparseArrayCompat;)V", "", "sections", "setData", "(Ljava/util/List;)V", "", "actionEventId", "", "action", "onClickEvent", "(ILjava/lang/Object;)V", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;", "getListener", "()Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;", "DelegateListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterLandingAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> implements DelegateClickEventListener {
    private final DelegateListener listener;

    /* JADX INFO: compiled from: MusterLandingAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingAdapter$DelegateListener;", "", "onMusterStationCardEvent", "", "action", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onPreviewVideoEvent", "onButtonEvent", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface DelegateListener {
        void onButtonEvent(ActionEvent action);

        void onMusterStationCardEvent(ActionEvent action);

        void onPreviewVideoEvent(ActionEvent action);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MusterLandingAdapter() {
        DelegateListener delegateListener = null;
        this(delegateListener, 1, delegateListener);
    }

    public MusterLandingAdapter(DelegateListener delegateListener) {
        this.listener = delegateListener;
    }

    public /* synthetic */ MusterLandingAdapter(DelegateListener delegateListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : delegateListener);
    }

    public final void registerDelegates(SparseArrayCompat<DelegateAdapter<?, ?>> delegatesMap) {
        Intrinsics.checkNotNullParameter(delegatesMap, "delegatesMap");
        this.delegateAdapters.putAll(delegatesMap);
    }

    public final void setData(List<? extends RecyclerViewType> sections) {
        if (sections != null) {
            setItemsAndNotify(sections);
        }
    }

    public void onClickEvent(int actionEventId, Object action) {
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
        ActionEvent actionEvent = (ActionEvent) action;
        switch (actionEventId) {
            case 1101:
                DelegateListener delegateListener = this.listener;
                if (delegateListener != null) {
                    delegateListener.onMusterStationCardEvent(actionEvent);
                }
                break;
            case 1102:
                DelegateListener delegateListener2 = this.listener;
                if (delegateListener2 != null) {
                    delegateListener2.onPreviewVideoEvent(actionEvent);
                }
                break;
            case 1103:
                DelegateListener delegateListener3 = this.listener;
                if (delegateListener3 != null) {
                    delegateListener3.onButtonEvent(actionEvent);
                }
                break;
        }
    }
}
