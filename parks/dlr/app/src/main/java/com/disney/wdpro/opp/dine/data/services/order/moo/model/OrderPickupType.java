package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0012\u0010\n\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderPickupType;", "", "<init>", "()V", "VENDING", "", "STANDARD", "isVending", "", "raw", "isStandard", "normalize", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderPickupType {
    public static final int $stable = 0;

    @NotNull
    public static final OrderPickupType INSTANCE = new OrderPickupType();

    @NotNull
    public static final String STANDARD = "standard";

    @NotNull
    public static final String VENDING = "vending";

    private OrderPickupType() {
    }

    @JvmStatic
    public static final boolean isStandard(@Nullable String raw) {
        return (raw == null || StringsKt.isBlank(raw) || !StringsKt.equals(STANDARD, StringsKt.trim(raw).toString(), true)) ? false : true;
    }

    @JvmStatic
    public static final boolean isVending(@Nullable String raw) {
        return (raw == null || StringsKt.isBlank(raw) || !StringsKt.equals(VENDING, StringsKt.trim(raw).toString(), true)) ? false : true;
    }

    @JvmStatic
    @Nullable
    public static final String normalize(@Nullable String raw) {
        if (isVending(raw)) {
            return VENDING;
        }
        if (isStandard(raw)) {
            return STANDARD;
        }
        if (raw == null) {
            return null;
        }
        StringsKt.isBlank(raw);
        return null;
    }
}
