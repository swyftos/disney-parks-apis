package com.disney.wdpro.ticketcommerce.ui.viewitems;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ticketcommerce.ui.model.ProductType;
import com.disney.wdpro.ticketcommerce.ui.util.RecyclerViewConstants;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002:\u0001%B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR$\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R$\u0010\"\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem$Builder;)V", "", "getViewType", "()I", "productType", "compareTo", "(Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType;)I", "", TicketsAndPassesConstants.KEY_PRODUCT_ID, "rank", "(Ljava/lang/String;)I", "productAddOn", "Ljava/lang/String;", "getProductAddOn", "()Ljava/lang/String;", "setProductAddOn", "(Ljava/lang/String;)V", "", "isEligible", "Z", "()Z", "setEligible", "(Z)V", "isSelected", "setSelected", "byTicketText", "getByTicketText", "setByTicketText", "unavailableText", "getUnavailableText", "setUnavailableText", "Builder", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketTypeItem extends ProductType implements g {

    @Nullable
    private String byTicketText;
    private boolean isEligible;
    private boolean isSelected;

    @Nullable
    private String productAddOn;

    @Nullable
    private String unavailableText;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0018\u001a\u00020\u0019H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem$Builder;", "Lcom/disney/wdpro/ticketcommerce/ui/model/ProductType$Builder;", TicketsAndPassesConstants.KEY_ID, "", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "productAddOn", "getProductAddOn", "()Ljava/lang/String;", "setProductAddOn", "(Ljava/lang/String;)V", "byTicketText", "getByTicketText", "setByTicketText", "unavailableText", "getUnavailableText", "setUnavailableText", "eligible", "", "getEligible", "()Z", "setEligible", "(Z)V", "build", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeItem;", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder extends ProductType.Builder {

        @Nullable
        private String byTicketText;
        private boolean eligible;

        @Nullable
        private String productAddOn;

        @Nullable
        private String unavailableText;

        public Builder(@Nullable String str, @Nullable String str2) {
            super(str, str2);
            this.eligible = true;
        }

        @Nullable
        public final String getByTicketText() {
            return this.byTicketText;
        }

        public final boolean getEligible() {
            return this.eligible;
        }

        @Nullable
        public final String getProductAddOn() {
            return this.productAddOn;
        }

        @Nullable
        public final String getUnavailableText() {
            return this.unavailableText;
        }

        /* JADX INFO: renamed from: setByTicketText, reason: collision with other method in class */
        public final void m134setByTicketText(@Nullable String str) {
            this.byTicketText = str;
        }

        /* JADX INFO: renamed from: setEligible, reason: collision with other method in class */
        public final void m135setEligible(boolean z) {
            this.eligible = z;
        }

        /* JADX INFO: renamed from: setProductAddOn, reason: collision with other method in class */
        public final void m136setProductAddOn(@Nullable String str) {
            this.productAddOn = str;
        }

        /* JADX INFO: renamed from: setUnavailableText, reason: collision with other method in class */
        public final void m137setUnavailableText(@Nullable String str) {
            this.unavailableText = str;
        }

        @Override // com.disney.wdpro.ticketcommerce.ui.model.ProductType.Builder
        @NotNull
        public TicketTypeItem build() {
            return new TicketTypeItem(this);
        }

        @NotNull
        public final Builder setByTicketText(@Nullable String byTicketText) {
            this.byTicketText = byTicketText;
            return this;
        }

        @NotNull
        public final Builder setEligible(boolean eligible) {
            this.eligible = eligible;
            return this;
        }

        @NotNull
        public final Builder setProductAddOn(@Nullable String productAddOn) {
            this.productAddOn = productAddOn;
            return this;
        }

        @NotNull
        public final Builder setUnavailableText(@Nullable String unavailableText) {
            this.unavailableText = unavailableText;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TicketTypeItem(@NotNull Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.isEligible = true;
        this.productAddOn = builder.getProductAddOn();
        this.byTicketText = builder.getByTicketText();
        this.unavailableText = builder.getUnavailableText();
        this.isEligible = builder.getEligible();
    }

    @Nullable
    public final String getByTicketText() {
        return this.byTicketText;
    }

    @Nullable
    public final String getProductAddOn() {
        return this.productAddOn;
    }

    @Nullable
    public final String getUnavailableText() {
        return this.unavailableText;
    }

    @Override // com.disney.wdpro.ticketcommerce.ui.model.ProductType
    public int getViewType() {
        return RecyclerViewConstants.TICKET_TYPE_ITEM;
    }

    /* JADX INFO: renamed from: isEligible, reason: from getter */
    public final boolean getIsEligible() {
        return this.isEligible;
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final int rank(@Nullable String productId) {
        if (Intrinsics.areEqual(productId, "WPS")) {
            return 0;
        }
        return Intrinsics.areEqual(productId, "P") ? 1 : 2;
    }

    public final void setByTicketText(@Nullable String str) {
        this.byTicketText = str;
    }

    public final void setEligible(boolean z) {
        this.isEligible = z;
    }

    public final void setProductAddOn(@Nullable String str) {
        this.productAddOn = str;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setUnavailableText(@Nullable String str) {
        this.unavailableText = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.wdpro.ticketcommerce.ui.model.ProductType, java.lang.Comparable
    public int compareTo(@NotNull ProductType productType) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        TicketTypeItem ticketTypeItem = productType instanceof TicketTypeItem ? (TicketTypeItem) productType : null;
        if (ticketTypeItem == null || getAdultPrice() == null || ticketTypeItem.getAdultPrice() == null) {
            return -1;
        }
        int iCompareTo = getAdultPrice().compareTo(ticketTypeItem.getAdultPrice());
        return iCompareTo != 0 ? iCompareTo : Intrinsics.compare(rank(this.productAddOn), rank(ticketTypeItem.productAddOn));
    }
}
