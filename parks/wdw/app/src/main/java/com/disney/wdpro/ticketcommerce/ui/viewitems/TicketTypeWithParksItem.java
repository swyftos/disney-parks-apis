package com.disney.wdpro.ticketcommerce.ui.viewitems;

import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010%R\"\u0010&\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010\u0010\"\u0004\b(\u0010\u0014¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ticketcommerce/ui/viewitems/TicketTypeWithParksItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "viewType", "", "title", "description", "", "Lcom/disney/wdpro/ticketcommerce/ui/viewitems/ParkItem;", "parkItemList", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getViewType", "()I", "", "isEligible", "()Z", "eligible", "", "setEligible", "(Z)V", "getEligible", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDescription", "setDescription", "Ljava/util/List;", "getParkItemList", "()Ljava/util/List;", "setParkItemList", "(Ljava/util/List;)V", "Ljava/lang/Boolean;", "isSelected", "Z", "setSelected", "ticket-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TicketTypeWithParksItem implements g {

    @Nullable
    private String description;

    @Nullable
    private Boolean eligible;
    private boolean isSelected;

    @NotNull
    private List<? extends ParkItem> parkItemList;

    @NotNull
    private String title;
    private final int viewType;

    public TicketTypeWithParksItem(int i, @NotNull String str, @Nullable String str2, @NotNull List<? extends ParkItem> list) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(list, "parkItemList");
        this.viewType = i;
        this.title = str;
        this.description = str2;
        this.parkItemList = list;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final Boolean getEligible() {
        return this.eligible;
    }

    @NotNull
    public final List<ParkItem> getParkItemList() {
        return this.parkItemList;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int getViewType() {
        return this.viewType;
    }

    public final boolean isEligible() {
        Boolean bool = this.eligible;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: isSelected, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public final void setDescription(@Nullable String str) {
        this.description = str;
    }

    public final void setEligible(boolean eligible) {
        this.eligible = Boolean.valueOf(eligible);
    }

    public final void setParkItemList(@NotNull List<? extends ParkItem> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.parkItemList = list;
    }

    public final void setSelected(boolean z) {
        this.isSelected = z;
    }

    public final void setTitle(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final void setEligible(@Nullable Boolean eligible) {
        this.eligible = eligible;
    }
}
