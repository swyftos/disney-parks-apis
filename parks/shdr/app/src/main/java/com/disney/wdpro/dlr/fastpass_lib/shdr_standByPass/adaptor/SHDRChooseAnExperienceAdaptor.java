package com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.adaptor;

import android.view.ViewGroup;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dlr.fastpass_lib.shdr_standByPass.model.SHDRChooseAnExperienceItem;
import com.disney.wdpro.park.fragments.MyFavoriteFragment;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0016J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0016¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceAdaptor;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/model/SHDRChooseAnExperienceItem;", "Lcom/disney/wdpro/dlr/fastpass_lib/shdr_standByPass/adaptor/SHDRChooseAnExperienceViewHolder;", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", MyFavoriteFragment.MY_FAVORITE_FRAGMENT_POSITION, "getItemViewType", "dlr-fastpass-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SHDRChooseAnExperienceAdaptor extends ListAdapter {
    public SHDRChooseAnExperienceAdaptor() {
        super(ChooseAnExperienceDiffCallback.INSTANCE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        Object obj = getCurrentList().get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return SHDRChooseAnExperienceAdaptorKt.getViewTypeWrapper((SHDRChooseAnExperienceItem) obj).getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i);
        onBindViewHolder((SHDRChooseAnExperienceViewHolder) viewHolder, i);
    }

    public void onBindViewHolder(SHDRChooseAnExperienceViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object obj = getCurrentList().get(position);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        holder.bind((SHDRChooseAnExperienceItem) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public SHDRChooseAnExperienceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return SHDRChooseAnExperienceViewHolder.INSTANCE.from(SHDRChooseAnExperienceAdaptorKt.toChooseAnExperienceViewTypeWrapper(viewType), parent);
    }
}
