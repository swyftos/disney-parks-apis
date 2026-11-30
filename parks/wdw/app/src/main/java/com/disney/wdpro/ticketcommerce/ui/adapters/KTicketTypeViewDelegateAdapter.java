package com.disney.wdpro.ticketcommerce.ui.adapters;

import android.content.Context;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.model.GeneralDynamicDescription;
import com.disney.wdpro.commercecheckout.ui.views.RichTextView;
import com.disney.wdpro.ticketcommerce.R;
import com.disney.wdpro.ticketcommerce.couchbase.CouchbaseResourceConstants;
import com.disney.wdpro.ticketcommerce.ui.delegates.KButtonItemAccesibilityDelegate;
import com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener;
import com.disney.wdpro.ticketcommerce.ui.viewitems.TicketTypeItem;
import com.disney.wdpro.ticketcommerce.util.DescriptionUtil;
import com.disney.wdpro.ticketcommerce.util.TicketCommerceConstants;
import com.google.common.base.y;
import com.squareup.picasso.Picasso;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0004:\u0002\u001c\u001dB\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\u00020\u000b2\n\u0010\t\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\rJ'\u0010\u0014\u001a\u00020\u000b2\f\u0010\t\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeViewHolder;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "Lcom/disney/wdpro/commons/adapter/a;", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeDelegateListener;", "listener", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeDelegateListener;)V", "holder", "item", "", "handleDescription", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeViewHolder;Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;)V", "addSpannableListener", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeViewHolder;", "onBindViewHolder", "onBindViewHolderAccessibility", "Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeDelegateListener;", "Lcom/disney/wdpro/ticketcommerce/ui/listeners/DescriptionSpannableListener;", "clickableSpanListener", "Lcom/disney/wdpro/ticketcommerce/ui/listeners/DescriptionSpannableListener;", "", "learnMoreClicked", "Z", "TicketTypeViewHolder", "TicketTypeDelegateListener", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class KTicketTypeViewDelegateAdapter implements com.disney.wdpro.commons.adapter.c<TicketTypeViewHolder, TicketTypeItem>, com.disney.wdpro.commons.adapter.a<TicketTypeViewHolder, TicketTypeItem> {

    @Nullable
    private DescriptionSpannableListener clickableSpanListener;
    private boolean learnMoreClicked;

    @NotNull
    private final TicketTypeDelegateListener listener;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeDelegateListener;", "", "onTicketTypeSelected", "", "position", "", "isSelected", "", "onLearnMoreClicked", "generalDynamicDescription", "Lcom/disney/wdpro/commercecheckout/ui/mvp/model/GeneralDynamicDescription;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface TicketTypeDelegateListener {
        void onLearnMoreClicked(@NotNull GeneralDynamicDescription generalDynamicDescription);

        void onTicketTypeSelected(int position, boolean isSelected);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R$\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000fR$\u0010\u001d\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\r\"\u0004\b\u001f\u0010\u000fR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter$TicketTypeViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "viewGroup", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/adapters/KTicketTypeViewDelegateAdapter;Landroid/view/ViewGroup;)V", "", "bind", "()V", "Landroid/widget/TextView;", CouchbaseResourceConstants.TICKET_TYPE_TITLE, "Landroid/widget/TextView;", "getTicketTypeTitle", "()Landroid/widget/TextView;", "setTicketTypeTitle", "(Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "ticketTypeImage", "Landroid/widget/ImageView;", "getTicketTypeImage", "()Landroid/widget/ImageView;", "setTicketTypeImage", "(Landroid/widget/ImageView;)V", "unavailableOverlay", "getUnavailableOverlay", "setUnavailableOverlay", "ticketTypePrice", "getTicketTypePrice", "setTicketTypePrice", "ticketByTicketText", "getTicketByTicketText", "setTicketByTicketText", "Lcom/disney/wdpro/commercecheckout/ui/views/RichTextView;", "ticketTypeDescription", "Lcom/disney/wdpro/commercecheckout/ui/views/RichTextView;", "getTicketTypeDescription", "()Lcom/disney/wdpro/commercecheckout/ui/views/RichTextView;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class TicketTypeViewHolder extends RecyclerView.g0 {
        final /* synthetic */ KTicketTypeViewDelegateAdapter this$0;

        @Nullable
        private TextView ticketByTicketText;

        @Nullable
        private final RichTextView ticketTypeDescription;

        @Nullable
        private ImageView ticketTypeImage;

        @Nullable
        private TextView ticketTypePrice;

        @Nullable
        private TextView ticketTypeTitle;

        @Nullable
        private ImageView unavailableOverlay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TicketTypeViewHolder(@NotNull KTicketTypeViewDelegateAdapter kTicketTypeViewDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_ticket_type, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
            this.this$0 = kTicketTypeViewDelegateAdapter;
            this.ticketTypeDescription = ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_description_text);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(KTicketTypeViewDelegateAdapter kTicketTypeViewDelegateAdapter, TicketTypeViewHolder ticketTypeViewHolder, View view) {
            kTicketTypeViewDelegateAdapter.listener.onTicketTypeSelected(ticketTypeViewHolder.getAdapterPosition(), ((RecyclerView.g0) ticketTypeViewHolder).itemView.isSelected());
        }

        public final void bind() {
            this.ticketTypeTitle = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_title_text);
            this.ticketTypeImage = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_image);
            this.unavailableOverlay = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_image_overlay);
            this.ticketTypePrice = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_price_text);
            this.ticketByTicketText = (TextView) ((RecyclerView.g0) this).itemView.findViewById(R.id.item_ticket_type_price_by_ticket_text);
            RichTextView richTextView = this.ticketTypeDescription;
            if (richTextView != null) {
                richTextView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            View view = ((RecyclerView.g0) this).itemView;
            final KTicketTypeViewDelegateAdapter kTicketTypeViewDelegateAdapter = this.this$0;
            view.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    KTicketTypeViewDelegateAdapter.TicketTypeViewHolder.bind$lambda$0(kTicketTypeViewDelegateAdapter, this, view2);
                }
            });
        }

        @Nullable
        public final TextView getTicketByTicketText() {
            return this.ticketByTicketText;
        }

        @Nullable
        public final RichTextView getTicketTypeDescription() {
            return this.ticketTypeDescription;
        }

        @Nullable
        public final ImageView getTicketTypeImage() {
            return this.ticketTypeImage;
        }

        @Nullable
        public final TextView getTicketTypePrice() {
            return this.ticketTypePrice;
        }

        @Nullable
        public final TextView getTicketTypeTitle() {
            return this.ticketTypeTitle;
        }

        @Nullable
        public final ImageView getUnavailableOverlay() {
            return this.unavailableOverlay;
        }

        public final void setTicketByTicketText(@Nullable TextView textView) {
            this.ticketByTicketText = textView;
        }

        public final void setTicketTypeImage(@Nullable ImageView imageView) {
            this.ticketTypeImage = imageView;
        }

        public final void setTicketTypePrice(@Nullable TextView textView) {
            this.ticketTypePrice = textView;
        }

        public final void setTicketTypeTitle(@Nullable TextView textView) {
            this.ticketTypeTitle = textView;
        }

        public final void setUnavailableOverlay(@Nullable ImageView imageView) {
            this.unavailableOverlay = imageView;
        }
    }

    public KTicketTypeViewDelegateAdapter(@NotNull TicketTypeDelegateListener ticketTypeDelegateListener) {
        Intrinsics.checkNotNullParameter(ticketTypeDelegateListener, "listener");
        this.listener = ticketTypeDelegateListener;
    }

    private final void addSpannableListener(TicketTypeViewHolder holder, final TicketTypeItem item) {
        final Context context = ((RecyclerView.g0) holder).itemView.getContext();
        this.clickableSpanListener = new DescriptionSpannableListener(((RecyclerView.g0) holder).itemView.getContext()) { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.KTicketTypeViewDelegateAdapter.addSpannableListener.1
            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener
            protected void onClickDescriptionLink() {
                TicketTypeItem ticketTypeItem;
                if (KTicketTypeViewDelegateAdapter.this.listener == null || (ticketTypeItem = item) == null || !ticketTypeItem.getIsEligible()) {
                    return;
                }
                KTicketTypeViewDelegateAdapter.this.learnMoreClicked = true;
                TicketTypeDelegateListener ticketTypeDelegateListener = KTicketTypeViewDelegateAdapter.this.listener;
                GeneralDynamicDescription generalDynamicDescription = item.getGeneralDynamicDescription();
                Intrinsics.checkNotNullExpressionValue(generalDynamicDescription, "getGeneralDynamicDescription(...)");
                ticketTypeDelegateListener.onLearnMoreClicked(generalDynamicDescription);
            }

            @Override // com.disney.wdpro.ticketcommerce.ui.listeners.DescriptionSpannableListener, android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                Intrinsics.checkNotNullParameter(textPaint, "textPaint");
                super.updateDrawState(textPaint);
                TicketTypeItem ticketTypeItem = item;
                if (ticketTypeItem == null || ticketTypeItem.getIsEligible()) {
                    return;
                }
                textPaint.setColor(context.getResources().getColor(R.color.hyperion_cool_gray_400));
            }
        };
    }

    private final void handleDescription(final TicketTypeViewHolder holder, TicketTypeItem item) {
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        if (y.b(item != null ? item.getDescription() : null)) {
            RichTextView ticketTypeDescription = holder.getTicketTypeDescription();
            if (ticketTypeDescription != null) {
                ticketTypeDescription.setVisibility(8);
                return;
            }
            return;
        }
        RichTextView ticketTypeDescription2 = holder.getTicketTypeDescription();
        if (ticketTypeDescription2 != null) {
            ticketTypeDescription2.setVisibility(0);
        }
        if (item == null || !item.getIsEligible()) {
            RichTextView ticketTypeDescription3 = holder.getTicketTypeDescription();
            if (ticketTypeDescription3 != null) {
                ticketTypeDescription3.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            }
        } else {
            RichTextView ticketTypeDescription4 = holder.getTicketTypeDescription();
            if (ticketTypeDescription4 != null) {
                ticketTypeDescription4.setTextColor(context.getColor(R.color.hyperion_slate_900));
            }
        }
        addSpannableListener(holder, item);
        if ((item != null ? item.getGeneralDynamicDescription() : null) == null || y.b(item.getGeneralDynamicDescription().getDescription())) {
            RichTextView ticketTypeDescription5 = holder.getTicketTypeDescription();
            if (ticketTypeDescription5 != null) {
                ticketTypeDescription5.setText(item != null ? item.getDescription() : null);
            }
        } else {
            DescriptionUtil.addEndBoundaryToLink(item.getGeneralDynamicDescription());
            RichTextView ticketTypeDescription6 = holder.getTicketTypeDescription();
            if (ticketTypeDescription6 != null) {
                ticketTypeDescription6.setText(DescriptionUtil.createSpannableString(item.getGeneralDynamicDescription(), this.clickableSpanListener));
            }
            RichTextView ticketTypeDescription7 = holder.getTicketTypeDescription();
            if (ticketTypeDescription7 != null) {
                ticketTypeDescription7.setSelected(false);
            }
        }
        RichTextView ticketTypeDescription8 = holder.getTicketTypeDescription();
        if (ticketTypeDescription8 != null) {
            ticketTypeDescription8.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ticketcommerce.ui.adapters.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KTicketTypeViewDelegateAdapter.handleDescription$lambda$0(this.a, holder, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDescription$lambda$0(KTicketTypeViewDelegateAdapter kTicketTypeViewDelegateAdapter, TicketTypeViewHolder ticketTypeViewHolder, View view) {
        if (!kTicketTypeViewDelegateAdapter.learnMoreClicked) {
            kTicketTypeViewDelegateAdapter.listener.onTicketTypeSelected(ticketTypeViewHolder.getAdapterPosition(), ((RecyclerView.g0) ticketTypeViewHolder).itemView.isSelected());
        }
        kTicketTypeViewDelegateAdapter.learnMoreClicked = false;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public void onBindViewHolderAccessibility(@Nullable TicketTypeViewHolder holder, @Nullable TicketTypeItem item) {
        String string;
        View view;
        String string2 = null;
        Context context = (holder == null || (view = ((RecyclerView.g0) holder).itemView) == null) ? null : view.getContext();
        if (holder != null) {
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(context);
            ((RecyclerView.g0) holder).itemView.setAccessibilityDelegate(new KButtonItemAccesibilityDelegate());
            if (item != null && !item.getIsEligible()) {
                dVar.m(context != null ? context.getString(R.string.ticket_sales_unavailable_ticket_type_accessibility, item.getTitle()) : null);
                TextView ticketTypePrice = holder.getTicketTypePrice();
                if (ticketTypePrice != null) {
                    ticketTypePrice.setImportantForAccessibility(2);
                    return;
                }
                return;
            }
            if (item == null || !item.getIsSelected()) {
                if (context != null) {
                    string = context.getString(R.string.ticket_sales_unselected_ticket_type_accessibility, item != null ? item.getTitle() : null);
                } else {
                    string = null;
                }
                dVar.m(string);
            } else {
                dVar.m(item.getTitle());
            }
            if (context != null) {
                string2 = context.getString(R.string.ticket_sales_ticket_type_price_format_accessibility, String.valueOf(item != null ? item.getAdultPrice() : null));
            }
            dVar.m(string2);
            ((RecyclerView.g0) holder).itemView.setContentDescription(dVar.toString());
            TextView ticketTypePrice2 = holder.getTicketTypePrice();
            if (ticketTypePrice2 != null) {
                ticketTypePrice2.setImportantForAccessibility(1);
            }
            TextView ticketByTicketText = holder.getTicketByTicketText();
            if (ticketByTicketText != null) {
                ticketByTicketText.setImportantForAccessibility(2);
            }
        }
    }

    @NotNull
    public TicketTypeViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new TicketTypeViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull TicketTypeViewHolder holder, @NotNull TicketTypeItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Context context = ((RecyclerView.g0) holder).itemView.getContext();
        holder.bind();
        ((RecyclerView.g0) holder).itemView.setSelected(item.getIsSelected());
        TextView ticketTypeTitle = holder.getTicketTypeTitle();
        if (ticketTypeTitle != null) {
            ticketTypeTitle.setText(item.getTitle());
        }
        RichTextView ticketTypeDescription = holder.getTicketTypeDescription();
        if (ticketTypeDescription != null) {
            String description = item.getDescription();
            ticketTypeDescription.setText(description != null ? description.toString() : null);
        }
        if (holder.getTicketTypeImage() != null) {
            Picasso.get().load(item.getImage()).into(holder.getTicketTypeImage());
        }
        if (!item.getIsEligible()) {
            ImageView unavailableOverlay = holder.getUnavailableOverlay();
            if (unavailableOverlay != null) {
                unavailableOverlay.setVisibility(0);
            }
            TextView ticketTypeTitle2 = holder.getTicketTypeTitle();
            if (ticketTypeTitle2 != null) {
                ticketTypeTitle2.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            }
            TextView ticketTypePrice = holder.getTicketTypePrice();
            if (ticketTypePrice != null) {
                ticketTypePrice.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            }
            TextView ticketByTicketText = holder.getTicketByTicketText();
            if (ticketByTicketText != null) {
                ticketByTicketText.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            }
            RichTextView ticketTypeDescription2 = holder.getTicketTypeDescription();
            if (ticketTypeDescription2 != null) {
                ticketTypeDescription2.setTextColor(context.getColor(R.color.hyperion_cool_gray_400));
            }
            TextView ticketTypePrice2 = holder.getTicketTypePrice();
            if (ticketTypePrice2 != null) {
                ticketTypePrice2.setText(item.getUnavailableText());
            }
            TextView ticketByTicketText2 = holder.getTicketByTicketText();
            if (ticketByTicketText2 != null) {
                ticketByTicketText2.setText("");
            }
            TextView ticketByTicketText3 = holder.getTicketByTicketText();
            if (ticketByTicketText3 != null) {
                ticketByTicketText3.setVisibility(4);
            }
        } else {
            ImageView unavailableOverlay2 = holder.getUnavailableOverlay();
            if (unavailableOverlay2 != null) {
                unavailableOverlay2.setVisibility(8);
            }
            TextView ticketTypeTitle3 = holder.getTicketTypeTitle();
            if (ticketTypeTitle3 != null) {
                ticketTypeTitle3.setTextColor(context.getColor(R.color.select_ticket_type_title_color));
            }
            TextView ticketTypePrice3 = holder.getTicketTypePrice();
            if (ticketTypePrice3 != null) {
                ticketTypePrice3.setTextColor(context.getColor(R.color.select_ticket_type_title_color));
            }
            TextView ticketByTicketText4 = holder.getTicketByTicketText();
            if (ticketByTicketText4 != null) {
                ticketByTicketText4.setTextColor(context.getColor(R.color.select_ticket_type_title_color));
            }
            RichTextView ticketTypeDescription3 = holder.getTicketTypeDescription();
            if (ticketTypeDescription3 != null) {
                ticketTypeDescription3.setTextColor(context.getColor(R.color.select_ticket_type_title_color));
            }
            BigDecimal adultPrice = item.getAdultPrice();
            if (adultPrice != null) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(TicketCommerceConstants.TWO_DECIMALS, Arrays.copyOf(new Object[]{adultPrice}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                String str2 = TicketCommerceConstants.DOLLAR_SIGN + str + " ";
                TextView ticketTypePrice4 = holder.getTicketTypePrice();
                if (ticketTypePrice4 != null) {
                    ticketTypePrice4.setText(str2);
                }
            }
            TextView ticketByTicketText5 = holder.getTicketByTicketText();
            if (ticketByTicketText5 != null) {
                ticketByTicketText5.setText(item.getByTicketText());
            }
            TextView ticketByTicketText6 = holder.getTicketByTicketText();
            if (ticketByTicketText6 != null) {
                ticketByTicketText6.setVisibility(0);
            }
        }
        handleDescription(holder, item);
    }
}
