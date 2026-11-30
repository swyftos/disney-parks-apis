package com.disney.wdpro.eservices_ui.folio.detail.adapter;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.checkout.ui.CheckoutAdapterViewModel;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.folio.data.dto.Transaction;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioAdapterView;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FolioSection;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.FooterViewModel;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.SummaryViewModel;
import com.disney.wdpro.eservices_ui.folio.detail.adapter.view.TransactionViewModel;
import com.disney.wdpro.eservices_ui.folio.detail.listener.DisclaimerListener;
import com.disney.wdpro.eservices_ui.folio.utils.FolioAccessibilityUtils;
import com.disney.wdpro.service.model.resort.ResortItem;
import com.google.common.collect.a3;
import com.google.common.collect.h3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes37.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B!\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000b0\u00102\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\"\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u00162\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0015\u0010*\u001a\u00020\u00162\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\u00162\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010=¨\u0006>"}, d2 = {"Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "accessibilityUtils", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;)V", "", "Lcom/disney/wdpro/eservices_ui/folio/data/dto/Transaction;", "transactions", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioSection;", "getSectionViewModels", "(Ljava/util/List;)Ljava/util/List;", "Lcom/google/common/collect/a3;", "Ljava/util/Date;", "getTransactionsGroupedByDate", "(Ljava/util/List;)Lcom/google/common/collect/a3;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioAdapterView;", "view", "", "setView", "(Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioAdapterView;)V", "", "totalChargeAmount", "totalPaymentAmount", "setSummary", "(DD)V", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "resortItem", "", "balance", "setCheckoutInfo", "(Lcom/disney/wdpro/service/model/resort/ResortItem;Ljava/lang/String;)V", "Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;", "disclaimerListener", "setFooter", "(Lcom/disney/wdpro/eservices_ui/folio/detail/listener/DisclaimerListener;)V", "", "withMultipleRooms", "forMultipleRooms", "(Z)V", "setTransactions", "(Ljava/util/List;)V", "setEmptyScreen", "()V", "Landroid/content/Context;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Lcom/disney/wdpro/eservices_ui/folio/utils/FolioAccessibilityUtils;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FolioAdapterView;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/SummaryViewModel;", "summaryViewModel", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/SummaryViewModel;", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FooterViewModel;", "footerViewModel", "Lcom/disney/wdpro/eservices_ui/folio/detail/adapter/view/FooterViewModel;", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "checkoutAdapterViewModel", "Lcom/disney/wdpro/eservices_ui/commons/checkout/ui/CheckoutAdapterViewModel;", "Z", "resort-folio_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFolioAdapterPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,150:1\n1#2:151\n1869#3:152\n1869#3,2:153\n1870#3:155\n1869#3,2:156\n*S KotlinDebug\n*F\n+ 1 FolioAdapterPresenter.kt\ncom/disney/wdpro/eservices_ui/folio/detail/adapter/FolioAdapterPresenter\n*L\n112#1:152\n118#1:153,2\n112#1:155\n139#1:156,2\n*E\n"})
public final class FolioAdapterPresenter {

    @NotNull
    private final FolioAccessibilityUtils accessibilityUtils;

    @Nullable
    private CheckoutAdapterViewModel checkoutAdapterViewModel;

    @NotNull
    private final Context context;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @Nullable
    private FooterViewModel footerViewModel;

    @Nullable
    private SummaryViewModel summaryViewModel;

    @Nullable
    private FolioAdapterView view;
    private boolean withMultipleRooms;

    @Inject
    public FolioAdapterPresenter(@NotNull Context context, @NotNull DateTimeUtils dateTimeUtils, @NotNull FolioAccessibilityUtils folioAccessibilityUtils) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(folioAccessibilityUtils, "accessibilityUtils");
        this.context = context;
        this.dateTimeUtils = dateTimeUtils;
        this.accessibilityUtils = folioAccessibilityUtils;
    }

    private final List<FolioSection> getSectionViewModels(List<? extends Transaction> transactions) {
        ArrayList arrayList = new ArrayList();
        a3<Date, Transaction> transactionsGroupedByDate = getTransactionsGroupedByDate(transactions);
        Set<Date> setKeySet = transactionsGroupedByDate.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        int i = FolioAdapter.DATE_VIEW_TYPE;
        int i2 = 0;
        for (Date date : setKeySet) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            Intrinsics.checkNotNull(date);
            FolioSection folioSection = new FolioSection(this.context, i, dateTimeUtils.getHeaderFormattedDate(date), i2);
            SortedSet<Transaction> sortedSet = transactionsGroupedByDate.get(date);
            Intrinsics.checkNotNull(sortedSet);
            int i3 = 0;
            for (Transaction transaction : sortedSet) {
                Context context = this.context;
                DateTimeUtils dateTimeUtils2 = this.dateTimeUtils;
                Intrinsics.checkNotNull(transaction);
                folioSection.addTransaction(new TransactionViewModel(context, dateTimeUtils2, transaction, this.accessibilityUtils.getTransactionAmountContentDescription(transaction.getAmount()), i3, sortedSet.size(), i2, this.withMultipleRooms));
                i3++;
            }
            arrayList.add(folioSection);
            i++;
            i2++;
        }
        return arrayList;
    }

    private final a3<Date, Transaction> getTransactionsGroupedByDate(List<? extends Transaction> transactions) {
        h3 h3VarU = h3.U(Collections.reverseOrder(), Collections.reverseOrder());
        Intrinsics.checkNotNullExpressionValue(h3VarU, "create(...)");
        for (Transaction transaction : transactions) {
            if (transaction != null) {
                h3VarU.put(this.dateTimeUtils.getDateWithZeroHours(transaction.getFulfillmentDate()), transaction);
            }
        }
        return h3VarU;
    }

    public final void forMultipleRooms(boolean withMultipleRooms) {
        this.withMultipleRooms = withMultipleRooms;
    }

    public final void setCheckoutInfo(@Nullable ResortItem resortItem, @Nullable String balance) {
        this.checkoutAdapterViewModel = new CheckoutAdapterViewModel(resortItem, balance, (Integer) null, 4, (DefaultConstructorMarker) null);
    }

    public final void setEmptyScreen() {
        FolioAdapterView folioAdapterView = this.view;
        if (folioAdapterView != null) {
            SummaryViewModel summaryViewModel = this.summaryViewModel;
            if (summaryViewModel != null) {
                folioAdapterView.addItem(summaryViewModel);
            }
            CheckoutAdapterViewModel checkoutAdapterViewModel = this.checkoutAdapterViewModel;
            if (checkoutAdapterViewModel != null) {
                folioAdapterView.addItem(checkoutAdapterViewModel);
            }
            FooterViewModel footerViewModel = this.footerViewModel;
            if (footerViewModel != null) {
                folioAdapterView.addItem(footerViewModel);
            }
            folioAdapterView.showEmptyList();
        }
    }

    public final void setFooter(@Nullable DisclaimerListener disclaimerListener) {
        this.footerViewModel = new FooterViewModel(this.context, disclaimerListener);
    }

    public final void setSummary(double totalChargeAmount, double totalPaymentAmount) {
        this.summaryViewModel = new SummaryViewModel(totalChargeAmount, totalPaymentAmount, this.accessibilityUtils.getTotalChargesContainerContentDescription(totalChargeAmount), this.accessibilityUtils.getTotalPaymentsContainerContentDescription(totalPaymentAmount));
    }

    public final void setTransactions(@NotNull List<? extends Transaction> transactions) {
        Intrinsics.checkNotNullParameter(transactions, "transactions");
        FolioAdapterView folioAdapterView = this.view;
        if (folioAdapterView != null) {
            SummaryViewModel summaryViewModel = this.summaryViewModel;
            if (summaryViewModel != null) {
                folioAdapterView.addItem(summaryViewModel);
            }
            CheckoutAdapterViewModel checkoutAdapterViewModel = this.checkoutAdapterViewModel;
            if (checkoutAdapterViewModel != null) {
                folioAdapterView.addItem(checkoutAdapterViewModel);
            }
            Iterator<FolioSection> it = getSectionViewModels(transactions).iterator();
            while (it.hasNext()) {
                folioAdapterView.addSection(it.next());
            }
            FooterViewModel footerViewModel = this.footerViewModel;
            if (footerViewModel != null) {
                folioAdapterView.addItem(footerViewModel);
            }
        }
    }

    public final void setView(@Nullable FolioAdapterView view) {
        this.view = view;
    }
}
