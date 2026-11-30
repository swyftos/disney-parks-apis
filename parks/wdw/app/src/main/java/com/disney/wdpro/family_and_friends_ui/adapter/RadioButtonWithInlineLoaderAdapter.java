package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonWithInlineLoaderAdapter.RadioButtonWithInlineLoaderViewType;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonWithInlineLoaderHolder;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005:\u0001\u0015B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00028\u0001H\u0016¢\u0006\u0002\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderHolder;", "T", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter;", "context", "Landroid/content/Context;", "optionSelectedListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderHolder;", "onBindViewHolder", "", "holder", "item", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;)V", "RadioButtonWithInlineLoaderViewType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RadioButtonWithInlineLoaderAdapter<VH extends RadioButtonWithInlineLoaderHolder<T>, T extends RadioButtonWithInlineLoaderViewType> extends RadioButtonAdapter<VH, T> {

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonWithInlineLoaderAdapter$RadioButtonWithInlineLoaderViewType;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", AlertDialogFragment.TITLE, "", "firstOptionText", "secondOptionText", "descriptionText", "loadingText", "<init>", "(IIIII)V", "getLoadingText", "()I", "loading", "", "getLoading", "()Z", "setLoading", "(Z)V", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RadioButtonWithInlineLoaderViewType extends RadioButtonAdapter.RadioButtonViewType {
        private boolean loading;
        private final int loadingText;

        public RadioButtonWithInlineLoaderViewType(int i, int i2, int i3, int i4, int i5) {
            super(i, i4, i2, -1, i3);
            this.loadingText = i5;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        public final int getLoadingText() {
            return this.loadingText;
        }

        public final void setLoading(boolean z) {
            this.loading = z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadioButtonWithInlineLoaderAdapter(@NotNull Context context, @Nullable RadioButtonAdapter.OptionSelectedListener<T> optionSelectedListener) {
        super(context, optionSelectedListener);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new RadioButtonWithInlineLoaderHolder(parent, getOptionSelectedListener());
    }

    @Override // com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter
    public void onBindViewHolder(@NotNull VH holder, @NotNull T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBindViewHolder(holder, item);
        boolean z = false;
        holder.getLoader().setVisibility(item.getLoading() ? 0 : 8);
        if (item.getLoading()) {
            holder.getLoader().u();
        } else {
            holder.getLoader().stop();
        }
        holder.getOptionsGroup().setVisibility(item.getLoading() ? 8 : 0);
        if (!item.getLoading() && item.getFade()) {
            z = true;
        }
        holder.changeFade(z);
    }
}
