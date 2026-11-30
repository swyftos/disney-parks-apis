package com.disney.wdpro.park.actionsheet.model;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.park.model.DynamicActionItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/model/DynamicActionSheetItemUiModel;", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "title", "subtitle", "accessibilityText", "stringIcon", "lottieIcon", "lottieURL", "Lcom/disney/wdpro/aligator/NavigationEntry;", "navigationEntry", "analyticsText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/aligator/NavigationEntry;Ljava/lang/String;)V", "", "getViewType", "()I", "getIconResource", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DynamicActionSheetItemUiModel extends DynamicActionItem implements g {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicActionSheetItemUiModel(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable NavigationEntry<?> navigationEntry, @NotNull String str7) {
        super(str, str2, str3, str4, str5, str6, navigationEntry, str7);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str7, "analyticsText");
    }

    public final int getIconResource() {
        return getIcon();
    }

    public int getViewType() {
        return 0;
    }
}
