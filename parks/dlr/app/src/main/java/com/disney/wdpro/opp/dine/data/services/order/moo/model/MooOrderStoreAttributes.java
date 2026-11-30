package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B9\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/MooOrderStoreAttributes;", "Ljava/io/Serializable;", "specialEventHours", "", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour;", "callToActionText", "", "packagingOption", "taxInclusive", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Z)V", "getSpecialEventHours", "()Ljava/util/List;", "getCallToActionText", "()Ljava/lang/String;", "getPackagingOption", "getTaxInclusive", "()Z", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MooOrderStoreAttributes implements Serializable {
    private static final long serialVersionUID = 1;

    @Nullable
    private final String callToActionText;

    @Nullable
    private final String packagingOption;

    @Nullable
    private final List<OrderSpecialEventHour> specialEventHours;
    private final boolean taxInclusive;
    public static final int $stable = 8;

    public MooOrderStoreAttributes(@Nullable List<OrderSpecialEventHour> list, @Nullable String str, @Nullable String str2, boolean z) {
        this.specialEventHours = list;
        this.callToActionText = str;
        this.packagingOption = str2;
        this.taxInclusive = z;
    }

    @Nullable
    public final String getCallToActionText() {
        return this.callToActionText;
    }

    @Nullable
    public final String getPackagingOption() {
        return this.packagingOption;
    }

    @Nullable
    public final List<OrderSpecialEventHour> getSpecialEventHours() {
        return this.specialEventHours;
    }

    public final boolean getTaxInclusive() {
        return this.taxInclusive;
    }

    public /* synthetic */ MooOrderStoreAttributes(List list, String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z);
    }
}
