package com.disney.wdpro.eservices_ui.resort.ui.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.eservices_ui.R;
import com.disney.wdpro.eservices_ui.commons.localization.GlueTextUtilKt;
import com.disney.wdpro.eservices_ui.commons.utils.ConversionUtilsKt;
import com.disney.wdpro.eservices_ui.databinding.DirectToRoomAncillaryLinksItemBinding;
import com.disney.wdpro.eservices_ui.resort.dto.Link;
import com.disney.wdpro.support.util.f0;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0019B-\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u00072\n\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter$DirectToRoomAncillaryLinksAdapterViewHolder;", "", "Lcom/disney/wdpro/eservices_ui/resort/dto/Link;", "links", "Lkotlin/Function1;", "", "onLinkTap", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter$DirectToRoomAncillaryLinksAdapterViewHolder;", "holder", "position", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter$DirectToRoomAncillaryLinksAdapterViewHolder;I)V", "getItemCount", "()I", "Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", "DirectToRoomAncillaryLinksAdapterViewHolder", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DirectToRoomAncillaryLinksAdapter extends RecyclerView.h<DirectToRoomAncillaryLinksAdapterViewHolder> {

    @NotNull
    private final List<Link> links;

    @NotNull
    private final Function1<Link, Unit> onLinkTap;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter$DirectToRoomAncillaryLinksAdapterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomAncillaryLinksItemBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/resort/ui/adapters/DirectToRoomAncillaryLinksAdapter;Lcom/disney/wdpro/eservices_ui/databinding/DirectToRoomAncillaryLinksItemBinding;)V", "", "position", "", "bindItems", "(I)V", "Landroidx/appcompat/widget/AppCompatTextView;", "title", "Landroidx/appcompat/widget/AppCompatTextView;", "linkIcon", "Landroid/view/View;", "miniBar", "Landroid/view/View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "view", "Landroidx/constraintlayout/widget/ConstraintLayout;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DirectToRoomAncillaryLinksAdapterViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView linkIcon;

        @NotNull
        private final View miniBar;
        final /* synthetic */ DirectToRoomAncillaryLinksAdapter this$0;

        @NotNull
        private final AppCompatTextView title;

        @NotNull
        private final ConstraintLayout view;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DirectToRoomAncillaryLinksAdapterViewHolder(@NotNull DirectToRoomAncillaryLinksAdapter directToRoomAncillaryLinksAdapter, DirectToRoomAncillaryLinksItemBinding directToRoomAncillaryLinksItemBinding) {
            super(directToRoomAncillaryLinksItemBinding.getRoot());
            Intrinsics.checkNotNullParameter(directToRoomAncillaryLinksItemBinding, "binding");
            this.this$0 = directToRoomAncillaryLinksAdapter;
            AppCompatTextView appCompatTextView = directToRoomAncillaryLinksItemBinding.ancillaryLinkTitle;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView, "ancillaryLinkTitle");
            this.title = appCompatTextView;
            AppCompatTextView appCompatTextView2 = directToRoomAncillaryLinksItemBinding.ancillaryLinkIcon;
            Intrinsics.checkNotNullExpressionValue(appCompatTextView2, "ancillaryLinkIcon");
            this.linkIcon = appCompatTextView2;
            View view = directToRoomAncillaryLinksItemBinding.miniBar;
            Intrinsics.checkNotNullExpressionValue(view, "miniBar");
            this.miniBar = view;
            ConstraintLayout root = directToRoomAncillaryLinksItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            this.view = root;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bindItems$lambda$1(DirectToRoomAncillaryLinksAdapter directToRoomAncillaryLinksAdapter, Link link, View view) {
            directToRoomAncillaryLinksAdapter.onLinkTap.invoke(link);
        }

        public final void bindItems(int position) {
            final Link link = (Link) this.this$0.links.get(position);
            AppCompatTextView appCompatTextView = this.title;
            appCompatTextView.setText(link.getTitle());
            appCompatTextView.setContentDescription(link.getTitle() + ", Button");
            AppCompatTextView appCompatTextView2 = this.linkIcon;
            String iconCode = link.getIconCode();
            if (iconCode == null) {
                iconCode = "";
            }
            appCompatTextView2.setText(ConversionUtilsKt.iconToHex(iconCode));
            String deepLink = link.getDeepLink();
            if (deepLink != null && StringsKt.contains$default(deepLink, "open_pdf", false, 2, (Object) null)) {
                this.title.setContentDescription(link.getTitle() + ", " + GlueTextUtilKt.asEServicesGlueText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.dtr_pdf_description_accessibility)));
            }
            if (Intrinsics.areEqual(link.getEnable(), Boolean.TRUE)) {
                ConstraintLayout constraintLayout = this.view;
                final DirectToRoomAncillaryLinksAdapter directToRoomAncillaryLinksAdapter = this.this$0;
                constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.resort.ui.adapters.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DirectToRoomAncillaryLinksAdapter.DirectToRoomAncillaryLinksAdapterViewHolder.bindItems$lambda$1(directToRoomAncillaryLinksAdapter, link, view);
                    }
                });
                f0.B(this.title, R.style.TWDCFont_Light_B2_D);
            } else if (Intrinsics.areEqual(link.getDeepLink(), "olci/update")) {
                this.title.setContentDescription(link.getTitle() + ", " + GlueTextUtilKt.asEServicesGlueText(((RecyclerView.g0) this).itemView.getContext().getString(R.string.dtr_olci_disable_description_accessibility)));
            }
            if (this.this$0.links.size() - 1 == this.this$0.links.indexOf(link)) {
                this.miniBar.setVisibility(8);
                this.title.sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Inject
    public DirectToRoomAncillaryLinksAdapter(@NotNull List<? extends Link> list, @NotNull Function1<? super Link, Unit> function1) {
        Intrinsics.checkNotNullParameter(list, "links");
        Intrinsics.checkNotNullParameter(function1, "onLinkTap");
        this.links = list;
        this.onLinkTap = function1;
    }

    public int getItemCount() {
        return this.links.size();
    }

    public void onBindViewHolder(@NotNull DirectToRoomAncillaryLinksAdapterViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindItems(position);
    }

    @NotNull
    public DirectToRoomAncillaryLinksAdapterViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        DirectToRoomAncillaryLinksItemBinding directToRoomAncillaryLinksItemBindingInflate = DirectToRoomAncillaryLinksItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(directToRoomAncillaryLinksItemBindingInflate, "inflate(...)");
        return new DirectToRoomAncillaryLinksAdapterViewHolder(this, directToRoomAncillaryLinksItemBindingInflate);
    }
}
