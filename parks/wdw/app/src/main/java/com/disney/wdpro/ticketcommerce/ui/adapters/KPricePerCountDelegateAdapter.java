package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.PricePerCountItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.google.common.base.y;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001eB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricePerCountDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricePerCountDelegateAdapter$KPricePerCountViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)V", "Landroid/content/Context;", "context", "item", "Landroid/text/SpannableString;", "getSpannableString", "(Landroid/content/Context;Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;)Landroid/text/SpannableString;", "", "buildPricePerCountText", "(Landroid/content/Context;Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;)Ljava/lang/String;", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricePerCountDelegateAdapter$KPricePerCountViewHolder;", "holder", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricePerCountDelegateAdapter$KPricePerCountViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/model/PricePerCountItem;)V", "onBindViewHolderAccessibility", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "getCouchbaseResourceManager", "()Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "KPricePerCountViewHolder", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KPricePerCountDelegateAdapter implements com.disney.wdpro.commons.adapter.c<KPricePerCountViewHolder, PricePerCountItem>, com.disney.wdpro.commons.adapter.a<KPricePerCountViewHolder, PricePerCountItem> {

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KPricePerCountDelegateAdapter$KPricePerCountViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Landroid/view/ViewGroup;)V", "Landroid/widget/FrameLayout;", "frameLayoutCurrentSelections", "Landroid/widget/FrameLayout;", "getFrameLayoutCurrentSelections", "()Landroid/widget/FrameLayout;", "Landroid/widget/TextView;", "pricePerCountText", "Landroid/widget/TextView;", "getPricePerCountText", "()Landroid/widget/TextView;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class KPricePerCountViewHolder extends RecyclerView.g0 {

        @NotNull
        private final FrameLayout frameLayoutCurrentSelections;

        @NotNull
        private final TextView pricePerCountText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public KPricePerCountViewHolder(@NotNull ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_selectect_ticket_price_per_count, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.frame_layout_current_selections);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.frameLayoutCurrentSelections = (FrameLayout) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.ticket_price_per_count);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.pricePerCountText = (TextView) viewFindViewById2;
        }

        @NotNull
        public final FrameLayout getFrameLayoutCurrentSelections() {
            return this.frameLayoutCurrentSelections;
        }

        @NotNull
        public final TextView getPricePerCountText() {
            return this.pricePerCountText;
        }
    }

    public KPricePerCountDelegateAdapter(@NotNull CouchbaseResourceManager couchbaseResourceManager) {
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    private final String buildPricePerCountText(Context context, PricePerCountItem item) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{item.getPrice()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String ageGroupText = item.getAgeGroupText();
        Intrinsics.checkNotNullExpressionValue(ageGroupText, "getAgeGroupText(...)");
        String strReplace$default = StringsKt.replace$default(ageGroupText, TicketCommerceConstants.PRICE_PER_TICKET, str, false, 4, (Object) null);
        return context.getString(R.string.price_group_count, Integer.valueOf(item.getCount())) + " " + strReplace$default;
    }

    private final SpannableString getSpannableString(Context context, PricePerCountItem item) {
        String strBuildPricePerCountText;
        String string = context.getString(R.string.price_group_count, Integer.valueOf(item.getCount()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (y.b(item.getPricePerCount())) {
            strBuildPricePerCountText = buildPricePerCountText(context, item);
        } else {
            strBuildPricePerCountText = item.getPricePerCount();
            Intrinsics.checkNotNull(strBuildPricePerCountText);
        }
        SpannableString spannableString = new SpannableString(strBuildPricePerCountText);
        spannableString.setSpan(new StyleSpan(1), 0, string.length(), 0);
        return spannableString;
    }

    @NotNull
    public final CouchbaseResourceManager getCouchbaseResourceManager() {
        return this.couchbaseResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(@NotNull KPricePerCountViewHolder holder, @NotNull PricePerCountItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getFrameLayoutCurrentSelections().setContentDescription(item.getContentDescription());
    }

    @NotNull
    public KPricePerCountViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new KPricePerCountViewHolder(parent);
    }

    public void onBindViewHolder(@NotNull KPricePerCountViewHolder holder, @NotNull PricePerCountItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getPricePerCountText().setVisibility(item.getCount() > 0 ? 0 : 8);
        TextView pricePerCountText = holder.getPricePerCountText();
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        pricePerCountText.setText(getSpannableString(context, item));
    }
}
