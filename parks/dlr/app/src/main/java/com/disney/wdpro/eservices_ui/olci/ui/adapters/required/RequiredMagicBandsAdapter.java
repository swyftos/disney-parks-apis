package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.databinding.RequiredMagicBandsBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0017\u0018B\t\b\u0001¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u000e\"\u0004\b\u0001\u0010\u000f2\u0006\u0010\u0010\u001a\u0002H\u000e2\u0006\u0010\u0011\u001a\u0002H\u000fH\u0016¢\u0006\u0002\u0010\u0012J\u0014\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$RequiredMagicBandsViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "<init>", "()V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$MagicBandsOptOutListener;", BuildConfig.FLAVOR, "", "getKey", "()I", "onBindViewHolder", "", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "setListener", "MagicBandsOptOutListener", "RequiredMagicBandsViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredMagicBandsAdapter implements RequiredDelegateAdapter<RequiredMagicBandsViewHolder, RequiredViewModel> {
    public static final int $stable = 8;

    @Nullable
    private MagicBandsOptOutListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$MagicBandsOptOutListener;", "", "onMagicBandsCheckBoxToggled", "", "newState", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface MagicBandsOptOutListener {
        void onMagicBandsCheckBoxToggled(boolean newState);
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter$RequiredMagicBandsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredMagicBandsBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredMagicBandsAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredMagicBandsBinding;)V", "Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredMagicBandsBinding;", "getBinding", "()Lcom/disney/wdpro/eservices_ui/olci/databinding/RequiredMagicBandsBinding;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class RequiredMagicBandsViewHolder extends RecyclerView.g0 {

        @NotNull
        private final RequiredMagicBandsBinding binding;
        final /* synthetic */ RequiredMagicBandsAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequiredMagicBandsViewHolder(@NotNull RequiredMagicBandsAdapter requiredMagicBandsAdapter, RequiredMagicBandsBinding requiredMagicBandsBinding) {
            super(requiredMagicBandsBinding.getRoot());
            Intrinsics.checkNotNullParameter(requiredMagicBandsBinding, "binding");
            this.this$0 = requiredMagicBandsAdapter;
            this.binding = requiredMagicBandsBinding;
        }

        @NotNull
        public final RequiredMagicBandsBinding getBinding() {
            return this.binding;
        }
    }

    @Inject
    public RequiredMagicBandsAdapter() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$1$0(RequiredMagicBandsAdapter requiredMagicBandsAdapter, boolean z) {
        MagicBandsOptOutListener magicBandsOptOutListener = requiredMagicBandsAdapter.listener;
        if (magicBandsOptOutListener != null) {
            magicBandsOptOutListener.onMagicBandsCheckBoxToggled(z);
        }
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredMagicBandsAdapter.RequiredMagicBandsViewHolder");
        RequiredMagicBandsViewHolder requiredMagicBandsViewHolder = (RequiredMagicBandsViewHolder) holder;
        TextView textView = requiredMagicBandsViewHolder.getBinding().magicBandsTitle;
        textView.setText("");
        textView.setContentDescription("");
        MagicBandsOptOutUpdate magicBandsOptOutUpdate = requiredMagicBandsViewHolder.getBinding().requiredMagicBandsCell;
        magicBandsOptOutUpdate.setContent("", "");
        magicBandsOptOutUpdate.setChecked(false);
        magicBandsOptOutUpdate.setOnCheckedChangeListener(new MagicBandsOptOutUpdate.Listener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.c
            @Override // com.disney.wdpro.eservices_ui.olci.ui.views.MagicBandsOptOutUpdate.Listener
            public final void onCheckedChanged(boolean z) {
                RequiredMagicBandsAdapter.onBindViewHolder$lambda$0$1$0(this.a, z);
            }
        });
    }

    public final void setListener(@Nullable MagicBandsOptOutListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public RequiredMagicBandsViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RequiredMagicBandsBinding requiredMagicBandsBindingInflate = RequiredMagicBandsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(requiredMagicBandsBindingInflate, "inflate(...)");
        return new RequiredMagicBandsViewHolder(this, requiredMagicBandsBindingInflate);
    }
}
