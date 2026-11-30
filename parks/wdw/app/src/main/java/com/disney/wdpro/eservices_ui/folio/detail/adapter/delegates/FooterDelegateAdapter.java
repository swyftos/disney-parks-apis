package com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates;

import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.folio.databinding.FolioTransactionFooterBinding;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FooterViewModel;
import com.disney.wdpro.support.views.GlueTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\u00020\f2\n\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter$FooterViewHolder;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FooterViewModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter$FooterViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter$FooterViewHolder;Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FooterViewModel;)V", "FooterViewHolder", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FooterDelegateAdapter implements c<FooterViewHolder, FooterViewModel> {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter$FooterViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionFooterBinding;", "binding", "<init>", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/delegates/FooterDelegateAdapter;Lcom/disney/wdpro/eservices_ui/folio/databinding/FolioTransactionFooterBinding;)V", "Landroidx/appcompat/widget/AppCompatTextView;", "disclaimer", "Landroidx/appcompat/widget/AppCompatTextView;", "getDisclaimer", "()Landroidx/appcompat/widget/AppCompatTextView;", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class FooterViewHolder extends RecyclerView.g0 {

        @NotNull
        private final AppCompatTextView disclaimer;
        final /* synthetic */ FooterDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FooterViewHolder(@NotNull FooterDelegateAdapter footerDelegateAdapter, FolioTransactionFooterBinding folioTransactionFooterBinding) {
            super(folioTransactionFooterBinding.getRoot());
            Intrinsics.checkNotNullParameter(folioTransactionFooterBinding, "binding");
            this.this$0 = footerDelegateAdapter;
            GlueTextView glueTextView = folioTransactionFooterBinding.folioFooterDisclaimer;
            Intrinsics.checkNotNullExpressionValue(glueTextView, "folioFooterDisclaimer");
            this.disclaimer = glueTextView;
        }

        @NotNull
        public final AppCompatTextView getDisclaimer() {
            return this.disclaimer;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public FooterViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        FolioTransactionFooterBinding folioTransactionFooterBindingInflate = FolioTransactionFooterBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(folioTransactionFooterBindingInflate, "inflate(...)");
        return new FooterViewHolder(this, folioTransactionFooterBindingInflate);
    }

    public void onBindViewHolder(@NotNull FooterViewHolder holder, @NotNull FooterViewModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        item.setAccessibilityDelegate(holder.getDisclaimer());
        holder.getDisclaimer().setText(item.getContactUsInfo(), TextView.BufferType.SPANNABLE);
        holder.getDisclaimer().setLinksClickable(true);
        holder.getDisclaimer().setMovementMethod(LinkMovementMethod.getInstance());
    }
}
