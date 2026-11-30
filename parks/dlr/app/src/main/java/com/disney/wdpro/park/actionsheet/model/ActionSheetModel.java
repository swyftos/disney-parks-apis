package com.disney.wdpro.park.actionsheet.model;

import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.park.model.DynamicActionItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/model/ActionSheetModel;", "", "closeCta", "Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "items", "", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "<init>", "(Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;Ljava/util/List;)V", "getCloseCta", "()Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "getItems", "()Ljava/util/List;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActionSheetModel {
    public static final int $stable = 8;

    @Nullable
    private final CtaDTO closeCta;

    @NotNull
    private final List<DynamicActionItem> items;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionSheetModel(@Nullable CtaDTO ctaDTO, @NotNull List<? extends DynamicActionItem> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        this.closeCta = ctaDTO;
        this.items = list;
    }

    @Nullable
    public final CtaDTO getCloseCta() {
        return this.closeCta;
    }

    @NotNull
    public final List<DynamicActionItem> getItems() {
        return this.items;
    }
}
