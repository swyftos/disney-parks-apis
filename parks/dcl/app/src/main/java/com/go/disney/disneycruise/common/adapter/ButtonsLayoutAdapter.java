package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.GenericBaseRecyclerViewAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$layout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ButtonsLayoutAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ButtonsLayoutAdapter;", "Lcom/disney/wdpro/commons/adapter/GenericBaseRecyclerViewAdapter;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "buttonClickListener", "", "<init>", "(Ljava/lang/Object;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ButtonsLayoutAdapter extends GenericBaseRecyclerViewAdapter<RecyclerViewType> {
    /* JADX WARN: Illegal instructions before constructor call */
    public ButtonsLayoutAdapter() {
        DefaultConstructorMarker defaultConstructorMarker = null;
        this(defaultConstructorMarker, 1, defaultConstructorMarker);
    }

    public ButtonsLayoutAdapter(Object obj) {
        this.delegateAdapters.put(112, new RoundedButtonDA(R$layout.rounded_primary_button_item, obj));
        this.delegateAdapters.put(113, new RoundedButtonDA(R$layout.rounded_secondary_button_item, obj));
    }

    public /* synthetic */ ButtonsLayoutAdapter(Object obj, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj);
    }
}
