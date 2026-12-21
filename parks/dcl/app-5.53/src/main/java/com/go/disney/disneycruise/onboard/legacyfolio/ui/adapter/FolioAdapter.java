package com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter;

import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Buyer;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.Folio;
import com.go.disney.disneycruise.onboard.legacyfolio.data.model.MonetaryTransaction;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioAlertMessageView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioGuestBalanceView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioGuestHeaderView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioNoActivityMessageView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioPaymentHeaderView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioSummaryView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioTotalBalanceView;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.adapter.delegate.FolioTransactionView;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FolioAdapter extends MultiViewTypeAdapter implements StickyHeaders {
    private Folio folio;
    FolioSummaryView.DownloadFolioButtonClickListener mListener;

    public FolioAdapter() {
        putDelegate(0, new TotalBalanceDelegate());
        putDelegate(1, new SummaryDelegate());
        putDelegate(2, new GuestHeaderDelegate());
        putDelegate(3, new GuestTransactionDelegate());
        putDelegate(4, new GuestBalanceDelegate());
        putDelegate(5, new PaymentHeaderDelegate());
        putDelegate(6, new PaymentTransactionDelegate());
        putDelegate(7, new AlertMessageDelegate());
        putDelegate(8, new NoActivityMessageDelegate());
    }

    public void setSavePdfClickListener(FolioSummaryView.DownloadFolioButtonClickListener listener) {
        this.mListener = listener;
    }

    public void setFolio(Folio folio) {
        this.folio = folio;
        clearItemList();
        addItem(1, folio);
        if (!folio.hasBuyers() && !folio.hasPayments()) {
            addItem(8, null);
            return;
        }
        if (folio.hasBuyers()) {
            for (Buyer buyer : folio.getBuyers()) {
                if (buyer.hasTransactions()) {
                    addItem(2, buyer);
                    Iterator<MonetaryTransaction> it = buyer.getTransactions().iterator();
                    while (it.hasNext()) {
                        addItem(3, new Pair(it.next(), buyer));
                    }
                    addItem(4, buyer);
                }
            }
        }
        if (folio.hasPayments()) {
            addItem(5, null);
            addItems(6, folio.getPayments());
        }
        addItem(7, folio);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders
    public boolean isStickyHeader(int position) {
        return getViewType(position) == 2;
    }

    private static final class ViewType {
        static final int ALERT_MESSAGE = 7;
        static final int FOLIO_SUMMARY = 1;
        static final int GUEST_BALANCE = 4;
        static final int GUEST_HEADER = 2;
        static final int GUEST_TRANSACTION = 3;
        static final int NO_ACTIVITY_MESSAGE = 8;
        static final int PAYMENT_HEADER = 5;
        static final int PAYMENT_TRANSACTION = 6;
        static final int TOTAL_BALANCE = 0;

        private ViewType() {
        }
    }

    protected class ViewHolder extends RecyclerView.ViewHolder {
        public ViewHolder(View itemView) {
            super(itemView);
        }
    }

    private class TotalBalanceDelegate implements Delegate<ViewHolder, Folio> {
        private TotalBalanceDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioTotalBalanceView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Folio folio) {
            ((FolioTotalBalanceView) ((RecyclerView.ViewHolder) holder).itemView).bind(folio);
        }
    }

    private class SummaryDelegate implements Delegate<ViewHolder, Folio> {
        private SummaryDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioSummaryView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Folio folio) {
            ((FolioSummaryView) ((RecyclerView.ViewHolder) holder).itemView).bind(folio, FolioAdapter.this.mListener);
        }
    }

    private class GuestHeaderDelegate implements Delegate<ViewHolder, Buyer> {
        private GuestHeaderDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioGuestHeaderView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Buyer buyer) {
            ((FolioGuestHeaderView) ((RecyclerView.ViewHolder) holder).itemView).bind(buyer);
        }
    }

    private class GuestTransactionDelegate implements Delegate<ViewHolder, Pair<MonetaryTransaction, Buyer>> {
        private GuestTransactionDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.legacy_guest_transaction_view_layout, parent, false));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Pair<MonetaryTransaction, Buyer> pair) {
            FolioTransactionView folioTransactionView = (FolioTransactionView) ((RecyclerView.ViewHolder) holder).itemView;
            folioTransactionView.setTypeShown(true);
            MonetaryTransaction monetaryTransaction = (MonetaryTransaction) pair.first;
            Buyer buyer = (Buyer) pair.second;
            folioTransactionView.bind(monetaryTransaction, FolioAdapter.this.folio.hasCreditCardOnFile(), Arrays.asList(buyer.getTransactions()).indexOf(monetaryTransaction) + 1, buyer.getTransactions().size());
        }
    }

    private class GuestBalanceDelegate implements Delegate<ViewHolder, Buyer> {
        private GuestBalanceDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioGuestBalanceView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Buyer buyer) {
            ((FolioGuestBalanceView) ((RecyclerView.ViewHolder) holder).itemView).bind(buyer);
        }
    }

    private class PaymentHeaderDelegate implements Delegate {
        private PaymentHeaderDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioPaymentHeaderView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(RecyclerView.ViewHolder holder, Object data) {
            ((FolioPaymentHeaderView) holder.itemView).bind(FolioAdapter.this.folio.getPayments().size());
        }
    }

    private class PaymentTransactionDelegate implements Delegate<ViewHolder, MonetaryTransaction> {
        private PaymentTransactionDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioTransactionView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, MonetaryTransaction transaction) {
            FolioTransactionView folioTransactionView = (FolioTransactionView) ((RecyclerView.ViewHolder) holder).itemView;
            folioTransactionView.setTypeShown(false);
            int iIndexOf = FolioAdapter.this.folio.getPayments().indexOf(transaction);
            folioTransactionView.bind(transaction, FolioAdapter.this.folio.hasCreditCardOnFile(), iIndexOf + 1, FolioAdapter.this.folio.getPayments().size());
        }
    }

    private class AlertMessageDelegate implements Delegate<ViewHolder, Folio> {
        private AlertMessageDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioAlertMessageView(parent.getContext()));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Folio folio) {
            ((FolioAlertMessageView) ((RecyclerView.ViewHolder) holder).itemView).bind(folio);
        }
    }

    private class NoActivityMessageDelegate implements Delegate {
        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(RecyclerView.ViewHolder holder, Object data) {
        }

        private NoActivityMessageDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
            return FolioAdapter.this.new ViewHolder(new FolioNoActivityMessageView(parent.getContext()));
        }
    }
}
