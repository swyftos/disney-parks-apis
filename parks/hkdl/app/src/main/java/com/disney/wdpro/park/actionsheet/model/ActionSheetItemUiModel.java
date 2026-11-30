package com.disney.wdpro.park.actionsheet.model;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.model.ActionItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/model/ActionSheetItemUiModel;", "Lcom/disney/wdpro/park/model/ActionItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "title", "subtitle", "accessibilityText", "", "icon", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "analyticsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;)V", "getViewType", "()I", "getIconResource", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ActionSheetItemUiModel extends ActionItem implements g {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionSheetItemUiModel(String str, String str2, String str3, int i, NavigationEntry<?> navigationEntry, String str4) {
        super(str, str2, str3, i, null, navigationEntry, str4, 0, false, null, null, 1936, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str3, "accessibilityText");
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
    }

    public final int getIconResource() {
        return getIcon();
    }

    public int getViewType() {
        return 0;
    }
}
