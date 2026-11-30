package com.disney.wdpro.opp.dine.data.services.order.moo.model.gating;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"errorTypeList", "", "", "getErrorTypeList", "()Ljava/util/List;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "MenuGatingError")
public final class MenuGatingError {

    @NotNull
    private static final List<String> errorTypeList = CollectionsKt.listOf(new String[]{"EMPTY_MENU_FOR_GUEST_WITHIN_REGULAR_OPERATING_HOURS_CONFIGURED_MEAL_PERIOD", "EMPTY_MENU_FOR_GUEST_WITHIN_REGULAR_OPERATING_HOURS_GENERIC"});

    @NotNull
    public static final List<String> getErrorTypeList() {
        return errorTypeList;
    }
}
