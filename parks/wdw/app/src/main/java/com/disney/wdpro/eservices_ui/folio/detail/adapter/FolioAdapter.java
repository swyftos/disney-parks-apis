package com.disney.wdpro.eservices_ui.folio.detail.adapter;

import android.content.Context;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.b;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutDelegateAdapter;
import com.disney.wdpro.eservices_ui.folio.R;
import com.disney.wdpro.eservices_ui.folio.data.dto.Transaction;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates.DateHeaderAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates.FooterDelegateAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates.SummaryDelegateAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.delegates.TransactionDelegateAdapter;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioAdapterView;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioSection;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.TransactionViewModel;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 O2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001OB\u0019\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010#\u001a\u00020\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b#\u0010$J!\u0010)\u001a\u00020\u00172\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0017¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\u0017¢\u0006\u0004\b-\u0010,J\u0015\u00100\u001a\u00020\u00172\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00172\u0006\u00102\u001a\u00020\u0013¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\u00020\u00172\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010605¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0017¢\u0006\u0004\b:\u0010,J\u0017\u0010=\u001a\u00020\u00172\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u0017\u0010A\u001a\u00020\u00172\u0006\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\u00172\u0006\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0017H\u0016¢\u0006\u0004\bF\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010GR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020?0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006P"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioAdapterView;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter;", "folioAdapterPresenter", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter;)V", "", "type", "Lcom/disney/wdpro/commons/adapter/g;", "getSectionByViewType", "(I)Lcom/disney/wdpro/commons/adapter/g;", "position", "getHeaderType", "(I)I", "", "isHeader", "(I)Z", "viewHolder", "", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "onBindHeaderViewHolder", "holder", "onViewAttachedToWindow", "(Landroidx/recyclerview/widget/RecyclerView$g0;)V", "getNextHeaderOffset", "()I", "", "totalChargeAmount", "totalPaymentAmount", "setSummary", "(Ljava/lang/Double;Ljava/lang/Double;)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "setCheckoutInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)V", "hideCheckoutInfo", "()V", "onPause", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;", "listener", "setListener", "(Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutDelegateAdapter$CheckOutFragmentListener;)V", "withMultipleRooms", "forMultipleRooms", "(Z)V", "", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "transactions", "setTransactions", "(Ljava/util/List;)V", "setEmptyScreen", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "disclaimerListener", "setFooter", "(Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;)V", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioSection;", "section", "addSection", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioSection;)V", "item", "addItem", "(Lcom/disney/wdpro/commons/adapter/g;)V", "showEmptyList", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter;", "", "sections", "Ljava/util/List;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/EmptyPlansContent;", "emptyPlansContent", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/EmptyPlansContent;", "Companion", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FolioAdapter extends b implements l<RecyclerView.g0>, FolioAdapterView {
    public static final int CHECKOUT_VIEW_TYPE = 8000;
    public static final int DATE_VIEW_TYPE = 5000;
    public static final int EMPTY_VIEW_TYPE = 3000;
    public static final int FOOTER_VIEW_TYPE = 7000;
    public static final int SUMMARY_VIEW_TYPE = 4000;
    public static final int TRANSACTION_VIEW_TYPE = 6000;

    @NotNull
    private final Context context;

    @NotNull
    private final EmptyPlansContent emptyPlansContent;

    @NotNull
    private final FolioAdapterPresenter folioAdapterPresenter;

    @NotNull
    private final List<FolioSection> sections;

    @Inject
    public FolioAdapter(@NotNull Context context, @NotNull FolioAdapterPresenter folioAdapterPresenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(folioAdapterPresenter, "folioAdapterPresenter");
        this.context = context;
        this.folioAdapterPresenter = folioAdapterPresenter;
        ArrayList arrayListI = q1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        this.sections = arrayListI;
        EmptyPlansContent emptyPlansContent = new EmptyPlansContent();
        this.emptyPlansContent = emptyPlansContent;
        folioAdapterPresenter.setView(this);
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((e) this).delegateAdapters = m1Var;
        m1Var.k(emptyPlansContent.getViewType(), new f(R.layout.folio_empty));
        ((e) this).delegateAdapters.k(4000, new SummaryDelegateAdapter(context));
        ((e) this).delegateAdapters.k(CHECKOUT_VIEW_TYPE, new CheckoutDelegateAdapter());
        ((e) this).delegateAdapters.k(DATE_VIEW_TYPE, new f(R.layout.folio_transaction_item));
        ((e) this).delegateAdapters.k(TRANSACTION_VIEW_TYPE, new TransactionDelegateAdapter());
        ((e) this).delegateAdapters.k(FOOTER_VIEW_TYPE, new FooterDelegateAdapter());
    }

    private final g getSectionByViewType(int type) {
        return FolioSection.INSTANCE.findSectionByViewType(this.sections, type);
    }

    @Override // com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioAdapterView
    public void addItem(@NotNull g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ((e) this).items.add(item);
    }

    @Override // com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioAdapterView
    public void addSection(@NotNull FolioSection section) {
        Intrinsics.checkNotNullParameter(section, "section");
        ((e) this).delegateAdapters.k(section.getViewType(), new DateHeaderAdapter());
        this.sections.add(section);
        if (section.isEmpty()) {
            return;
        }
        ((e) this).items.add(section);
        ((e) this).items.addAll(section.getItems());
    }

    public final void forMultipleRooms(boolean withMultipleRooms) {
        this.folioAdapterPresenter.forMultipleRooms(withMultipleRooms);
    }

    public int getHeaderType(int position) {
        g gVar = (g) ((e) this).items.get(position);
        if (!(gVar instanceof TransactionViewModel)) {
            if (gVar instanceof FolioSection) {
                return ((g) ((e) this).items.get(position)).getViewType();
            }
            return -1;
        }
        FolioSection folioSectionFindSectionContaining = FolioSection.INSTANCE.findSectionContaining(this.sections, (g) ((e) this).items.get(position));
        if (folioSectionFindSectionContaining != null) {
            return folioSectionFindSectionContaining.getViewType();
        }
        return -1;
    }

    public int getNextHeaderOffset() {
        return this.context.getResources().getDimensionPixelOffset(R.dimen.sticky_shadow_height);
    }

    public final void hideCheckoutInfo() {
        ((e) this).delegateAdapters.m(CHECKOUT_VIEW_TYPE);
    }

    public boolean isHeader(int position) {
        return ((e) this).items.get(position) instanceof FolioSection;
    }

    public void onBindHeaderViewHolder(@Nullable RecyclerView.g0 viewHolder, int type) {
        g sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE);
            ((c) objE).onBindViewHolder(viewHolder, sectionByViewType);
        }
    }

    public void onBindStickyHeaderViewHolder(@Nullable RecyclerView.g0 viewHolder, int type) {
        g sectionByViewType = getSectionByViewType(type);
        if (sectionByViewType != null) {
            Object objE = ((e) this).delegateAdapters.e(sectionByViewType.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((com.disney.wdpro.support.sticky_header.f) objE).onBindStickyHeaderViewHolder(viewHolder, sectionByViewType);
        }
    }

    public final void onPause() {
        Object objE = ((e) this).delegateAdapters.e(CHECKOUT_VIEW_TYPE);
        CheckoutDelegateAdapter checkoutDelegateAdapter = objE instanceof CheckoutDelegateAdapter ? (CheckoutDelegateAdapter) objE : null;
        if (checkoutDelegateAdapter != null) {
            checkoutDelegateAdapter.onPause();
        }
    }

    public void onViewAttachedToWindow(@NotNull RecyclerView.g0 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super/*androidx.recyclerview.widget.RecyclerView.h*/.onViewAttachedToWindow(holder);
        if (holder instanceof CheckoutDelegateAdapter.CheckoutViewHolder) {
            CheckoutDelegateAdapter.CheckoutViewHolder.setCheckoutInfo$default((CheckoutDelegateAdapter.CheckoutViewHolder) holder, (String) null, (Boolean) null, 3, (Object) null);
        }
    }

    public final void setCheckoutInfo(@Nullable ResortItem resortItem, @Nullable String balance) {
        this.folioAdapterPresenter.setCheckoutInfo(resortItem, balance);
    }

    public final void setEmptyScreen() {
        clearItemsAndNotify();
        this.folioAdapterPresenter.setEmptyScreen();
    }

    public final void setFooter(@Nullable DisclaimerListener disclaimerListener) {
        this.folioAdapterPresenter.setFooter(disclaimerListener);
    }

    public final void setListener(@NotNull CheckoutDelegateAdapter.CheckOutFragmentListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objE = ((e) this).delegateAdapters.e(CHECKOUT_VIEW_TYPE);
        CheckoutDelegateAdapter checkoutDelegateAdapter = objE instanceof CheckoutDelegateAdapter ? (CheckoutDelegateAdapter) objE : null;
        if (checkoutDelegateAdapter != null) {
            checkoutDelegateAdapter.setListener(listener);
        }
    }

    public final void setSummary(@Nullable Double totalChargeAmount, @Nullable Double totalPaymentAmount) {
        this.folioAdapterPresenter.setSummary(totalChargeAmount != null ? totalChargeAmount.doubleValue() : 0.0d, totalPaymentAmount != null ? totalPaymentAmount.doubleValue() : 0.0d);
    }

    public final void setTransactions(@NotNull List<? extends Transaction> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        clearItemsAndNotify();
        this.folioAdapterPresenter.setTransactions(transactions);
    }

    @Override // com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioAdapterView
    public void showEmptyList() {
        addItem(this.emptyPlansContent);
    }
}
