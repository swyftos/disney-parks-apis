package com.go.disney.disneycruise.app;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewDA;
import com.go.disney.disneycruise.common.adapter.MessageWithIconViewRM;
import com.go.disney.disneycruise.common.model.MessageWithIcon;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DclBaseRecyclerViewFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0002J\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001aJ/\u0010\u001b\u001a\u00020\u00142\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\u0002\u0010!J\b\u0010\"\u001a\u0004\u0018\u00010\u001aJ\u001c\u0010#\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030%0$H&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/app/DclBaseRecyclerViewFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "baseAdapter", "Lcom/go/disney/disneycruise/more/adapter/DclBaseAdapter;", "value", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initAdapter", "getAdapter", "setLayoutManager", "layoutManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "setPageError", "icon", "", "message", "marginTop", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getLayoutManager", "getDaMap", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public abstract class DclBaseRecyclerViewFragment extends DclFragment {
    public static final int $stable = 8;
    private DclBaseAdapter baseAdapter;
    private RecyclerView recyclerView;

    public abstract Map<Integer, DelegateAdapter<?, ?>> getDaMap();

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R$layout.fragment_dcl_base_recycler_view, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initAdapter();
    }

    private final void initAdapter() {
        Map mutableMap = MapsKt.toMutableMap(getDaMap());
        mutableMap.put(131, new MessageWithIconViewDA());
        Map map = MapsKt.toMap(mutableMap);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.baseAdapter = new DclBaseAdapter(map, contextRequireContext);
        View view = getView();
        RecyclerView.Adapter adapter = null;
        RecyclerView recyclerView = view != null ? (RecyclerView) view.findViewById(R$id.recycler_view) : null;
        this.recyclerView = recyclerView;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter2 = this.baseAdapter;
            if (adapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("baseAdapter");
            } else {
                adapter = adapter2;
            }
            recyclerView.setAdapter(adapter);
        }
    }

    public final DclBaseAdapter getAdapter() {
        DclBaseAdapter dclBaseAdapter = this.baseAdapter;
        if (dclBaseAdapter != null) {
            return dclBaseAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("baseAdapter");
        return null;
    }

    public final void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(layoutManager);
        }
    }

    public static /* synthetic */ void setPageError$default(DclBaseRecyclerViewFragment dclBaseRecyclerViewFragment, String str, String str2, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPageError");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        dclBaseRecyclerViewFragment.setPageError(str, str2, num);
    }

    public final void setPageError(String icon, String message, Integer marginTop) {
        getAdapter().setItemAndNotify(new MessageWithIconViewRM(new MessageWithIcon(message, icon, null, marginTop, null, null, null, null, null, null, 1012, null)));
    }

    public final RecyclerView.LayoutManager getLayoutManager() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            return recyclerView.getLayoutManager();
        }
        return null;
    }
}
