package com.go.disney.disneycruise.onboard.folio.ui.adapter;

import android.content.res.Resources;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.adapter.ListItemWithOrdinalViewRM;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescriptionWithTheme;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.R;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioTransactionViewState;
import com.go.disney.disneycruise.onboard.folio.data.model.GuestOrderData;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioAlertMessageView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioGuestBalanceView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioGuestHeaderView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioNoActivityMessageView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioPaymentHeaderView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioSummaryView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTotalBalanceView;
import com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView;
import com.go.disney.disneycruise.onboard.folio.utils.FolioConstants;
import com.go.disney.disneycruise.onboard.model.folio.Disclaimer;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.Guest;
import com.go.disney.disneycruise.onboard.model.folio.Overview;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.go.disney.disneycruise.widget.adapter.DividerDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002:\n()*+,-./01B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0014\u001a\u00020\u0012J\u001a\u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J&\u0010\u001a\u001a\u00020\u00122\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001cJ\u0010\u0010 \u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0006\u0010!\u001a\u00020\u0012J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0002J\u0010\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020$H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Lcom/go/disney/disneycruise/widget/adapter/MultiViewTypeAdapter;", "Lcom/go/disney/disneycruise/widget/adapter/stickyheader/StickyHeaders;", "onHyperlinkClickListener", "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "interactionListener", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "isDownloadFolioAvailable", "", "<init>", "(Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;Z)V", "mListener", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;", "getMListener", "()Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;", "setMListener", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioSummaryView$DownloadFolioButtonClickListener;)V", "setSavePdfClickListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "clear", "addSummary", AnalyticsConstants.FOLIO_PRESENCE, "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "folioContent", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "addTransactions", "guestOrderData", "", "Lcom/go/disney/disneycruise/onboard/folio/data/model/GuestOrderData;", "paymentTransactions", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "addDisclaimer", "addNoTransactionMessage", "isNotLastItem", "index", "", "size", "isStickyHeader", "position", "ViewHolder", "TotalBalanceDelegate", "SummaryDelegate", "GuestHeaderDelegate", "FolioTransactionDelegate", "GuestBalanceDelegate", "PaymentHeaderDelegate", "AlertMessageDelegate", "NoActivityMessageDelegate", "ViewType", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAdapter.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1863#2:269\n1864#2:271\n1872#2,3:272\n1#3:270\n*S KotlinDebug\n*F\n+ 1 FolioAdapter.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter\n*L\n185#1:269\n185#1:271\n201#1:272,3\n*E\n"})
public final class FolioAdapter extends MultiViewTypeAdapter implements StickyHeaders {
    private final boolean isDownloadFolioAvailable;
    private FolioSummaryView.DownloadFolioButtonClickListener mListener;

    private final boolean isNotLastItem(int index, int size) {
        return index + 1 < size;
    }

    public FolioAdapter(OnHyperlinkClickListener onHyperlinkClickListener, FolioTransactionView.OnInteractionListener onInteractionListener, boolean z) {
        Intrinsics.checkNotNullParameter(onHyperlinkClickListener, "onHyperlinkClickListener");
        Intrinsics.checkNotNullParameter(onInteractionListener, "interactionListener");
        this.isDownloadFolioAvailable = z;
        putDelegate(0, new TotalBalanceDelegate());
        putDelegate(1, new SummaryDelegate(this, onHyperlinkClickListener));
        putDelegate(2, new GuestHeaderDelegate());
        putDelegate(3, new FolioTransactionDelegate(this, onInteractionListener));
        putDelegate(4, new GuestBalanceDelegate());
        putDelegate(5, new PaymentHeaderDelegate());
        putDelegate(7, new AlertMessageDelegate());
        putDelegate(9, new DividerDelegate());
        putDelegate(8, new NoActivityMessageDelegate());
    }

    public final FolioSummaryView.DownloadFolioButtonClickListener getMListener() {
        return this.mListener;
    }

    public final void setMListener(FolioSummaryView.DownloadFolioButtonClickListener downloadFolioButtonClickListener) {
        this.mListener = downloadFolioButtonClickListener;
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;Landroid/view/View;)V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class ViewHolder extends RecyclerView.ViewHolder {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNull(view);
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$TotalBalanceDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", AnalyticsConstants.FOLIO_PRESENCE, "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nFolioAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAdapter.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$TotalBalanceDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
    private final class TotalBalanceDelegate implements Delegate<ViewHolder, Folio> {
        public TotalBalanceDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioTotalBalanceView(parent.getContext(), null, 0, 6, null));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Folio folio) {
            View view = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTotalBalanceView");
            FolioTotalBalanceView folioTotalBalanceView = (FolioTotalBalanceView) view;
            if (folio != null) {
                folioTotalBalanceView.bind(folio);
            }
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002&\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00040\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0014\u0010\u000b\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J0\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0018\u00010\u0002R\u00020\u00032\u0018\u0010\u0011\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0004H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$SummaryDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Landroid/util/Pair;", "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;Lcom/go/disney/disneycruise/widget/OnHyperlinkClickListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "pair", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nFolioAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAdapter.kt\ncom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$SummaryDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,268:1\n1#2:269\n*E\n"})
    private final class SummaryDelegate implements Delegate<ViewHolder, Pair<Folio, FolioContent>> {
        private final OnHyperlinkClickListener listener;
        final /* synthetic */ FolioAdapter this$0;

        public SummaryDelegate(FolioAdapter folioAdapter, OnHyperlinkClickListener onHyperlinkClickListener) {
            Intrinsics.checkNotNullParameter(onHyperlinkClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.this$0 = folioAdapter;
            this.listener = onHyperlinkClickListener;
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            FolioSummaryView folioSummaryView = new FolioSummaryView(parent.getContext(), null, 0);
            folioSummaryView.setOnHyperlinkClickListener(this.listener);
            return this.this$0.new ViewHolder(folioSummaryView);
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Pair<Folio, FolioContent> pair) {
            Pair<Folio, FolioContent> pair2 = null;
            View view = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioSummaryView");
            FolioSummaryView folioSummaryView = (FolioSummaryView) view;
            if (pair != null) {
                Object obj = pair.first;
                if (obj != null && pair.second != null) {
                    pair2 = pair;
                }
                if (pair2 != null) {
                    FolioAdapter folioAdapter = this.this$0;
                    Intrinsics.checkNotNull(obj);
                    Object obj2 = pair.second;
                    Intrinsics.checkNotNull(obj2);
                    folioSummaryView.bind((Folio) obj, (FolioContent) obj2, folioAdapter.getMListener(), folioAdapter.isDownloadFolioAvailable);
                }
            }
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$GuestHeaderDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Lcom/go/disney/disneycruise/onboard/model/folio/Guest;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "guest", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class GuestHeaderDelegate implements Delegate<ViewHolder, Guest> {
        public GuestHeaderDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioGuestHeaderView(parent.getContext(), null, 0, 6, null));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Guest guest) {
            View view = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioGuestHeaderView");
            FolioGuestHeaderView folioGuestHeaderView = (FolioGuestHeaderView) view;
            folioGuestHeaderView.bind(guest);
            Resources resources = ((RecyclerView.ViewHolder) holder).itemView.getContext().getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            String string = resources.getString(R.string.accessibility_folio_overview_guest_header_content_description, guest != null ? guest.getFullName() : null);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            folioGuestHeaderView.setContentDescription(string);
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0014\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\r\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001e\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0018\u00010\u0002R\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0004H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$FolioTransactionDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioTransactionViewState;", "interactionListener", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;)V", "getInteractionListener", "()Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;", "setInteractionListener", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/delegate/FolioTransactionView$OnInteractionListener;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "transactionViewState", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class FolioTransactionDelegate implements Delegate<ViewHolder, FolioTransactionViewState> {
        private FolioTransactionView.OnInteractionListener interactionListener;
        final /* synthetic */ FolioAdapter this$0;

        public FolioTransactionDelegate(FolioAdapter folioAdapter, FolioTransactionView.OnInteractionListener onInteractionListener) {
            Intrinsics.checkNotNullParameter(onInteractionListener, "interactionListener");
            this.this$0 = folioAdapter;
            this.interactionListener = onInteractionListener;
        }

        public final FolioTransactionView.OnInteractionListener getInteractionListener() {
            return this.interactionListener;
        }

        public final void setInteractionListener(FolioTransactionView.OnInteractionListener onInteractionListener) {
            Intrinsics.checkNotNullParameter(onInteractionListener, "<set-?>");
            this.interactionListener = onInteractionListener;
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return this.this$0.new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.folio_transaction_view_layout, parent, false));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, FolioTransactionViewState transactionViewState) {
            Intrinsics.checkNotNullParameter(transactionViewState, "transactionViewState");
            Object obj = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioTransactionView");
            FolioTransactionView folioTransactionView = (FolioTransactionView) obj;
            folioTransactionView.bind(transactionViewState);
            folioTransactionView.setInteractionListener(this.interactionListener);
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J%\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$GuestBalanceDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "balanceAmount", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;Ljava/lang/Double;)V", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class GuestBalanceDelegate implements Delegate<ViewHolder, Double> {
        public GuestBalanceDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioGuestBalanceView(parent.getContext(), null, 0, 6, null));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, Double balanceAmount) {
            View view = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioGuestBalanceView");
            ((FolioGuestBalanceView) view).bind(balanceAmount != null ? balanceAmount.doubleValue() : FolioConstants.AMOUNT_ZERO);
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$PaymentHeaderDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/model/folio/Folio;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", AnalyticsConstants.FOLIO_PRESENCE, "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class PaymentHeaderDelegate implements Delegate<RecyclerView.ViewHolder, Folio> {
        public PaymentHeaderDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioPaymentHeaderView(parent.getContext(), null, 0, 6, null));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(RecyclerView.ViewHolder holder, Folio folio) {
            View view = holder != null ? holder.itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioPaymentHeaderView");
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0016\u0012\n\u0012\b\u0018\u00010\u0002R\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\u0007\u001a\u00060\u0002R\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$AlertMessageDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;", "Lcom/go/disney/disneycruise/common/adapter/CommonPleaseNoteRM;", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "commonPleaseNoteRM", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class AlertMessageDelegate implements Delegate<ViewHolder, CommonPleaseNoteRM> {
        public AlertMessageDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioAlertMessageView(parent.getContext(), null, 0, 6, null));
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(ViewHolder holder, CommonPleaseNoteRM commonPleaseNoteRM) {
            View view = holder != null ? ((RecyclerView.ViewHolder) holder).itemView : null;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.folio.ui.adapter.delegate.FolioAlertMessageView");
            ((FolioAlertMessageView) view).bind(commonPleaseNoteRM != null ? commonPleaseNoteRM.getCommonPleaseNoteViewState() : null);
        }
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$NoActivityMessageDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "", "<init>", "(Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "data", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private final class NoActivityMessageDelegate implements Delegate<RecyclerView.ViewHolder, Object> {
        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public void onBindViewHolder(RecyclerView.ViewHolder holder, Object data) {
        }

        public NoActivityMessageDelegate() {
        }

        @Override // com.go.disney.disneycruise.widget.adapter.Delegate
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            return FolioAdapter.this.new ViewHolder(new FolioNoActivityMessageView(parent.getContext(), null, 0, 6, null));
        }
    }

    public final void setSavePdfClickListener(FolioSummaryView.DownloadFolioButtonClickListener listener) {
        this.mListener = listener;
    }

    public final void clear() {
        clearItemList();
    }

    public final void addSummary(Folio folio, FolioContent folioContent) {
        addItem(1, new Pair(folio, folioContent));
    }

    public final void addTransactions(List<GuestOrderData> guestOrderData, List<FolioTransactionViewState> paymentTransactions) {
        if (guestOrderData != null) {
            for (GuestOrderData guestOrderData2 : guestOrderData) {
                Guest guest = guestOrderData2.getGuest();
                if (guest != null) {
                    addItem(2, guest);
                }
                List<FolioTransactionViewState> transactions = guestOrderData2.getTransactions();
                if (transactions != null) {
                    addItems(3, transactions);
                }
                Double balanceAmount = guestOrderData2.getBalanceAmount();
                if (balanceAmount != null) {
                    addItem(4, Double.valueOf(balanceAmount.doubleValue()));
                }
            }
        }
        List<FolioTransactionViewState> list = paymentTransactions;
        if (list == null || list.isEmpty()) {
            return;
        }
        addItem(5, null);
        addItems(3, paymentTransactions);
    }

    public final void addDisclaimer(FolioContent folioContent) {
        Overview overview;
        List<Disclaimer> disclaimer;
        List<Disclaimer> disclaimer2;
        addItem(9, DividerDelegate.Type.FULL);
        ArrayList arrayList = new ArrayList();
        if (folioContent != null && (overview = folioContent.getOverview()) != null && (disclaimer = overview.getDisclaimer()) != null) {
            int i = 0;
            for (Object obj : disclaimer) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                String text = ((Disclaimer) obj).getText();
                int i3 = R$style.TextAvenir_C_2_S;
                int i4 = com.disney.wdpro.profile_ui.R.dimen.no_margin;
                arrayList.add(new ListItemWithOrdinalViewRM(new ListItemOrdinalDescriptionWithTheme(null, text, null, Integer.valueOf(i3), null, Integer.valueOf(i4), Integer.valueOf(i4), null, Integer.valueOf(i4), 149, null)));
                Overview overview2 = folioContent.getOverview();
                Integer numValueOf = (overview2 == null || (disclaimer2 = overview2.getDisclaimer()) == null) ? null : Integer.valueOf(disclaimer2.size());
                Intrinsics.checkNotNull(numValueOf);
                if (isNotLastItem(i, numValueOf.intValue())) {
                    arrayList.add(new ListItemDividerRM(true, null, Integer.valueOf(com.disney.wdpro.profile_ui.R.dimen.margin_normal), Integer.valueOf(com.disney.wdpro.profile_ui.R.dimen.margin_normal), null, 18, null));
                }
                i = i2;
            }
        }
        Unit unit = Unit.INSTANCE;
        addItem(7, new CommonPleaseNoteRM(new CommonPleaseNote(null, arrayList, null, null, Boolean.FALSE, null, null, Integer.valueOf(com.disney.wdpro.R.dimen.margin_normal), 109, null), false, 2, null));
    }

    public final void addNoTransactionMessage() {
        addItem(8, null);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.stickyheader.StickyHeaders
    public boolean isStickyHeader(int position) {
        return getViewType(position) == 2;
    }

    /* JADX INFO: compiled from: FolioAdapter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/ui/adapter/FolioAdapter$ViewType;", "", "<init>", "()V", "TOTAL_BALANCE", "", "FOLIO_SUMMARY", "GUEST_HEADER", "FOLIO_TRANSACTION", "GUEST_BALANCE", "PAYMENT_HEADER", "ALERT_MESSAGE", "NO_ACTIVITY_MESSAGE", "LIST_DIVIDER", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    private static final class ViewType {
        public static final int ALERT_MESSAGE = 7;
        public static final int FOLIO_SUMMARY = 1;
        public static final int FOLIO_TRANSACTION = 3;
        public static final int GUEST_BALANCE = 4;
        public static final int GUEST_HEADER = 2;
        public static final ViewType INSTANCE = new ViewType();
        public static final int LIST_DIVIDER = 9;
        public static final int NO_ACTIVITY_MESSAGE = 8;
        public static final int PAYMENT_HEADER = 5;
        public static final int TOTAL_BALANCE = 0;

        private ViewType() {
        }
    }
}
