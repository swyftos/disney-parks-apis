package com.disney.wdpro.eservices_ui.olci.ui.adapters.required;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.key.BuildConfig;
import com.disney.wdpro.eservices_ui.olci.R;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.InformationSection;
import com.disney.wdpro.eservices_ui.olci.databinding.CheckinExpandableTextBinding;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.accessibility.ExpandedCollapsedAccessibilityDelegate;
import com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel;
import com.disney.wdpro.eservices_ui.olci.ui.views.NorgieBodyTextView;
import com.disney.wdpro.support.widget.ExpandableView;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001b\u001cB\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0014\u0010\u0012\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J)\u0010\u0015\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\u00172\u0006\u0010\u0018\u001a\u0002H\u00162\u0006\u0010\u0019\u001a\u0002H\u0017H\u0016¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredDelegateAdapter;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$SkipFrontDeskViewHolder;", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/model/RequiredViewModel;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "listener", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$RequiredIntroListener;", "expandedCollapsedAccessibilityDelegate", "Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/accessibility/ExpandedCollapsedAccessibilityDelegate;", BuildConfig.FLAVOR, "", "getKey", "()I", "setListener", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "VH", "T", "holder", "item", "(Ljava/lang/Object;Ljava/lang/Object;)V", "RequiredIntroListener", "SkipFrontDeskViewHolder", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredIntroAdapter implements RequiredDelegateAdapter<SkipFrontDeskViewHolder, RequiredViewModel> {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ExpandedCollapsedAccessibilityDelegate expandedCollapsedAccessibilityDelegate;

    @Nullable
    private RequiredIntroListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$RequiredIntroListener;", "", "onSkipFrontDeskToggleChange", "", "isExpanded", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface RequiredIntroListener {
        void onSkipFrontDeskToggleChange(boolean isExpanded);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter$SkipFrontDeskViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/olci/databinding/CheckinExpandableTextBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/ui/adapters/required/RequiredIntroAdapter;Lcom/disney/wdpro/eservices_ui/olci/databinding/CheckinExpandableTextBinding;)V", "Lcom/disney/wdpro/support/widget/ExpandableView;", "expandableView", "Lcom/disney/wdpro/support/widget/ExpandableView;", "getExpandableView", "()Lcom/disney/wdpro/support/widget/ExpandableView;", "Landroid/widget/TextView;", "contentView", "Landroid/widget/TextView;", "getContentView", "()Landroid/widget/TextView;", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class SkipFrontDeskViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView contentView;

        @NotNull
        private final ExpandableView expandableView;
        final /* synthetic */ RequiredIntroAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkipFrontDeskViewHolder(@NotNull RequiredIntroAdapter requiredIntroAdapter, CheckinExpandableTextBinding checkinExpandableTextBinding) {
            super(checkinExpandableTextBinding.getRoot());
            Intrinsics.checkNotNullParameter(checkinExpandableTextBinding, "binding");
            this.this$0 = requiredIntroAdapter;
            ExpandableView expandableView = checkinExpandableTextBinding.skipFrontDeskExpandableView;
            Intrinsics.checkNotNullExpressionValue(expandableView, "skipFrontDeskExpandableView");
            this.expandableView = expandableView;
            AppCompatTextView norgieBodyTextView = new NorgieBodyTextView(((RecyclerView.g0) this).itemView.getContext());
            this.contentView = norgieBodyTextView;
            norgieBodyTextView.setId(R.id.skip_front_desk_expanded_view);
        }

        @NotNull
        public final TextView getContentView() {
            return this.contentView;
        }

        @NotNull
        public final ExpandableView getExpandableView() {
            return this.expandableView;
        }
    }

    @Inject
    public RequiredIntroAdapter(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.expandedCollapsedAccessibilityDelegate = new ExpandedCollapsedAccessibilityDelegate(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0$0(RequiredIntroAdapter requiredIntroAdapter, ExpandableView expandableView, boolean z) {
        requiredIntroAdapter.expandedCollapsedAccessibilityDelegate.setExpanded(!z);
        RequiredIntroListener requiredIntroListener = requiredIntroAdapter.listener;
        if (requiredIntroListener == null || requiredIntroListener == null) {
            return;
        }
        requiredIntroListener.onSkipFrontDeskToggleChange(z);
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public int getKey() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    public <VH, T> void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.model.RequiredViewModel");
        InformationSection informationSection = ((RequiredViewModel) item).getInformationSection();
        this.expandedCollapsedAccessibilityDelegate.setTitleTv(informationSection != null ? informationSection.getTitleAccessibility() : null);
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredIntroAdapter.SkipFrontDeskViewHolder");
        SkipFrontDeskViewHolder skipFrontDeskViewHolder = (SkipFrontDeskViewHolder) holder;
        skipFrontDeskViewHolder.getExpandableView().p(informationSection != null ? informationSection.getTitle() : null, R.drawable.ic_det_arrow_down_blue, R.drawable.ic_det_arrow_up_blue, androidx.core.content.a.getColor(this.context, R.color.disney_blue), skipFrontDeskViewHolder.getContentView(), this.expandedCollapsedAccessibilityDelegate);
        skipFrontDeskViewHolder.getContentView().setText(informationSection != null ? informationSection.getDetail() : null);
        skipFrontDeskViewHolder.getExpandableView().setOnExpandableViewToggleListener(new ExpandableView.b() { // from class: com.disney.wdpro.eservices_ui.olci.ui.adapters.required.b
            public final void a(ExpandableView expandableView, boolean z) {
                RequiredIntroAdapter.onBindViewHolder$lambda$0$0(this.a, expandableView, z);
            }
        });
    }

    public final void setListener(@Nullable RequiredIntroListener listener) {
        this.listener = listener;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.ui.adapters.required.RequiredDelegateAdapter
    @NotNull
    public SkipFrontDeskViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CheckinExpandableTextBinding checkinExpandableTextBindingInflate = CheckinExpandableTextBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(checkinExpandableTextBindingInflate, "inflate(...)");
        return new SkipFrontDeskViewHolder(this, checkinExpandableTextBindingInflate);
    }
}
