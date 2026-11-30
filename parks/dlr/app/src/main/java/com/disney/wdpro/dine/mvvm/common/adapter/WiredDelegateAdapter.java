package com.disney.wdpro.dine.mvvm.common.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.WiredViewBinder;
import com.disney.wdpro.dine.mvvm.common.view.CacheViewHolder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00010\u0005B\u0017\b\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00028\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredDelegateAdapter;", "Lcom/disney/wdpro/dine/mvvm/common/adapter/WiredViewBinder;", "VB", "Lcom/disney/wdpro/commons/adapter/g;", "VT", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "Lsk0/a;", "lazyViewBinder", "<init>", "(Lsk0/a;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;", "viewHolder", "recyclerModel", "", "onBindViewHolder", "(Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "", "", "payload", "(Lcom/disney/wdpro/dine/mvvm/common/view/CacheViewHolder;Lcom/disney/wdpro/commons/adapter/g;Ljava/util/List;)V", "Lsk0/a;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class WiredDelegateAdapter<VB extends WiredViewBinder<VT>, VT extends g> implements c<CacheViewHolder, VT> {

    @NotNull
    private final sk0.a<VB> lazyViewBinder;

    @Inject
    public WiredDelegateAdapter(@NotNull sk0.a<VB> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "lazyViewBinder");
        this.lazyViewBinder = aVar;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        onBindViewHolder((CacheViewHolder) g0Var, gVar, (List<Object>) list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    public CacheViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CacheViewHolder(parent, ((WiredViewBinder) this.lazyViewBinder.get()).getLayoutResId());
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(@NotNull CacheViewHolder viewHolder, @NotNull VT recyclerModel) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        ((WiredViewBinder) this.lazyViewBinder.get()).bind(viewHolder, recyclerModel);
    }

    public void onBindViewHolder(@NotNull CacheViewHolder viewHolder, @NotNull VT recyclerModel, @NotNull List<Object> payload) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(recyclerModel, "recyclerModel");
        Intrinsics.checkNotNullParameter(payload, "payload");
        ((WiredViewBinder) this.lazyViewBinder.get()).bindPayload(viewHolder, recyclerModel, payload);
    }
}
