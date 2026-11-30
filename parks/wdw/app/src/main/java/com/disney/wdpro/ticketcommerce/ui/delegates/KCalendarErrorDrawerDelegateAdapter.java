package com.disney.wdpro.ticketcommerce.ui.delegates;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.ui.managers.CouchbaseResourceManager;
import com.disney.wdpro.ticketcommerce.ui.model.CalendarErrorDrawerItem;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.disney.wdpro.ticketsandpasses.linking.utils.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0016B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0012\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarErrorDrawerDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarErrorDrawerDelegateAdapter$CalendarErrorDrawerViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "couchbaseResourceManager", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarErrorDrawerDelegateAdapter$CalendarErrorDrawerViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarErrorDrawerDelegateAdapter$CalendarErrorDrawerViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/model/CalendarErrorDrawerItem;)V", "onBindViewHolderAccessibility", "Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "getCouchbaseResourceManager", "()Lcom/disney/wdpro/ticketcommerce/ui/managers/CouchbaseResourceManager;", "CalendarErrorDrawerViewHolder", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KCalendarErrorDrawerDelegateAdapter implements com.disney.wdpro.commons.adapter.c<CalendarErrorDrawerViewHolder, CalendarErrorDrawerItem>, com.disney.wdpro.commons.adapter.a<CalendarErrorDrawerViewHolder, CalendarErrorDrawerItem> {

    @NotNull
    private final CouchbaseResourceManager couchbaseResourceManager;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/delegates/KCalendarErrorDrawerDelegateAdapter$CalendarErrorDrawerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "<init>", "(Landroid/view/ViewGroup;I)V", "Landroid/widget/TextView;", "description", "Landroid/widget/TextView;", "getDescription$ticket_commerce_ui_release", "()Landroid/widget/TextView;", "title", "getTitle$ticket_commerce_ui_release", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CalendarErrorDrawerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView description;

        @NotNull
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CalendarErrorDrawerViewHolder(@NotNull ViewGroup viewGroup, int i) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.description = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.textview_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.title = (TextView) viewFindViewById2;
        }

        @NotNull
        /* JADX INFO: renamed from: getDescription$ticket_commerce_ui_release, reason: from getter */
        public final TextView getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: getTitle$ticket_commerce_ui_release, reason: from getter */
        public final TextView getTitle() {
            return this.title;
        }
    }

    public KCalendarErrorDrawerDelegateAdapter(@NotNull CouchbaseResourceManager couchbaseResourceManager) {
        Intrinsics.checkNotNullParameter(couchbaseResourceManager, "couchbaseResourceManager");
        this.couchbaseResourceManager = couchbaseResourceManager;
    }

    @NotNull
    public final CouchbaseResourceManager getCouchbaseResourceManager() {
        return this.couchbaseResourceManager;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(@Nullable CalendarErrorDrawerViewHolder holder, @Nullable CalendarErrorDrawerItem item) {
        View view;
        if (item == null || !item.isRequestAccessibilityFocus()) {
            return;
        }
        com.disney.wdpro.support.util.b.u((holder == null || (view = ((RecyclerView.g0) holder).itemView) == null) ? null : view.getContext()).B(holder != null ? holder.getTitle() : null);
        item.setRequestAccessibilityFocus(false);
    }

    @NotNull
    public CalendarErrorDrawerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new CalendarErrorDrawerViewHolder(parent, R.layout.item_calendar_error_section);
    }

    public void onBindViewHolder(@NotNull CalendarErrorDrawerViewHolder holder, @NotNull CalendarErrorDrawerItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getTitle().setText(this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.INVALID_TITLE));
        TextView description = holder.getDescription();
        String selectDateString = this.couchbaseResourceManager.getSelectDateString(CouchbaseResourceConstants.INVALID_DETAILS);
        String strJoin = TextUtils.join(StringUtils.LABEL_SEPARATOR, item.getUnavailableDates());
        Intrinsics.checkNotNullExpressionValue(strJoin, "join(...)");
        description.setText(StringsKt.replace$default(StringsKt.replace$default(selectDateString, TicketCommerceConstants.DATES_VARIABLE, strJoin, false, 4, (Object) null), "[numDays]", String.valueOf(item.getNumDays()), false, 4, (Object) null));
    }
}
