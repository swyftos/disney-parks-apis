package com.disney.cruise.disneycruise.feature.magicband;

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

/* JADX INFO: compiled from: Template415Adapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0015B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\t2\u0014\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f0\u000bJ\u0016\u0010\r\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000fJ\u001a\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "listener", "Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter$DelegateListener;", "<init>", "(Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter$DelegateListener;)V", "registerDelegates", "", "delegatesMap", "Landroidx/collection/SparseArrayCompat;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "setData", "sections", "", "onClickEvent", "actionEventId", "", "action", "", "DelegateListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Template415Adapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> implements DelegateClickEventListener {
    private final DelegateListener listener;

    /* JADX INFO: compiled from: Template415Adapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/magicband/Template415Adapter$DelegateListener;", "", "onListItemEvent", "", "action", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "onPreviewVideoEvent", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface DelegateListener {
        void onListItemEvent(ActionEvent action);

        void onPreviewVideoEvent(ActionEvent action);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Template415Adapter() {
        DelegateListener delegateListener = null;
        this(delegateListener, 1, delegateListener);
    }

    public Template415Adapter(DelegateListener delegateListener) {
        this.listener = delegateListener;
    }

    public /* synthetic */ Template415Adapter(DelegateListener delegateListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
        DelegateListener delegateListener;
        Intrinsics.checkNotNull(action, "null cannot be cast to non-null type com.go.disney.disneycruise.common.model.ActionEvent");
        ActionEvent actionEvent = (ActionEvent) action;
        if (actionEventId != 1102) {
            if (actionEventId == 1104 && (delegateListener = this.listener) != null) {
                delegateListener.onListItemEvent(actionEvent);
                return;
            }
            return;
        }
        DelegateListener delegateListener2 = this.listener;
        if (delegateListener2 != null) {
            delegateListener2.onPreviewVideoEvent(actionEvent);
        }
    }
}
