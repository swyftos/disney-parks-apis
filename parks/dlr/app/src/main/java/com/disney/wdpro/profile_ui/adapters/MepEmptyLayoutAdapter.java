package com.disney.wdpro.profile_ui.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.MEPConfig;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;", "Lcom/disney/wdpro/commons/adapter/g;", "", "layoutId", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "mepConfig", "<init>", "(ILcom/disney/wdpro/profile_ui/MEPConfig;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;Lcom/disney/wdpro/commons/adapter/g;)V", "I", "Lcom/disney/wdpro/profile_ui/MEPConfig;", "MepEmptyLayoutViewHolder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MepEmptyLayoutAdapter implements com.disney.wdpro.commons.adapter.c<MepEmptyLayoutViewHolder, g> {
    private final int layoutId;

    @NotNull
    private final MEPConfig mepConfig;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter$MepEmptyLayoutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/profile_ui/adapters/MepEmptyLayoutAdapter;Landroid/view/ViewGroup;)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class MepEmptyLayoutViewHolder extends RecyclerView.g0 {
        final /* synthetic */ MepEmptyLayoutAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MepEmptyLayoutViewHolder(@NotNull MepEmptyLayoutAdapter mepEmptyLayoutAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(mepEmptyLayoutAdapter.layoutId, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = mepEmptyLayoutAdapter;
            TextView textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.mep_empty_section_text);
            if (textView != null) {
                textView.setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(((RecyclerView.g0) this).itemView.getContext(), mepEmptyLayoutAdapter.mepConfig.getMepEmptySectionText(), new String[0]));
            }
        }
    }

    public MepEmptyLayoutAdapter(int i, @NotNull MEPConfig mEPConfig) {
        Intrinsics.checkNotNullParameter(mEPConfig, "mepConfig");
        this.layoutId = i;
        this.mepConfig = mEPConfig;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolder(@NotNull MepEmptyLayoutViewHolder holder, @NotNull g item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
    }

    @NotNull
    public MepEmptyLayoutViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MepEmptyLayoutViewHolder(this, parent);
    }
}
