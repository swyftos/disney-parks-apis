package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R$id;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MepEmptyLayoutAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0010B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016J\u0014\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "layoutId", "", "mepConfig", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "(ILcom/disney/wdpro/profile_ui/MEPConfig;)V", "onBindViewHolder", "", "holder", "item", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "MepEmptyLayoutViewHolder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MepEmptyLayoutAdapter implements DelegateAdapter<MepEmptyLayoutViewHolder, RecyclerViewType> {
    private final int layoutId;
    private final MEPConfig mepConfig;

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(MepEmptyLayoutViewHolder holder, RecyclerViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public MepEmptyLayoutAdapter(int i, MEPConfig mEPConfig) {
        Intrinsics.checkNotNullParameter(mEPConfig, "mepConfig");
        this.layoutId = i;
        this.mepConfig = mEPConfig;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public MepEmptyLayoutViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MepEmptyLayoutViewHolder(this, parent);
    }

    /* JADX INFO: compiled from: MepEmptyLayoutAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "(Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter;Landroid/view/ViewGroup;)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class MepEmptyLayoutViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ MepEmptyLayoutAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MepEmptyLayoutViewHolder(MepEmptyLayoutAdapter mepEmptyLayoutAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(mepEmptyLayoutAdapter.layoutId, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = mepEmptyLayoutAdapter;
            TextView textView = (TextView) ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.mep_empty_section_text);
            if (textView != null) {
                textView.setText(mepEmptyLayoutAdapter.mepConfig.getMepEmptySectionText());
            }
        }
    }
}
