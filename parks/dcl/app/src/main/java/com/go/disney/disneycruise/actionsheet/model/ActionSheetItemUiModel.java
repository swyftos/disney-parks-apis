package com.go.disney.disneycruise.actionsheet.model;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.common.model.Analytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionSheetItemUiModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u0006H\u0016J\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0002\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016¨\u0006\u0018"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/model/ActionSheetItemUiModel;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "title", "", "subtitle", "", "accessibilityText", "lottieIcon", "analyticsText", "analyticsData", "Lcom/go/disney/disneycruise/common/model/Analytics;", "peptasiaIcon", "action", "actionItemData", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;)V", "getViewType", "getIconResource", "()Ljava/lang/Integer;", "isPeptasia", "", "isLottie", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ActionSheetItemUiModel extends ActionItem implements RecyclerViewType {
    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionSheetItemUiModel(String title, Integer num, String accessibilityText, Integer num2, String analyticsText, Analytics analytics, String str, String str2, ActionItemData<String> actionItemData) {
        super(title, num, accessibilityText, num2, analyticsText, analytics, str, str2, actionItemData);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        Intrinsics.checkNotNullParameter(analyticsText, "analyticsText");
    }

    public final Integer getIconResource() {
        return getLottieIcon();
    }

    public final boolean isPeptasia() {
        return getPeptasiaIcon() != null;
    }

    public final boolean isLottie() {
        if (getLottieIcon() == null) {
            return false;
        }
        Integer lottieIcon = getLottieIcon();
        return lottieIcon == null || lottieIcon.intValue() != 0;
    }
}
