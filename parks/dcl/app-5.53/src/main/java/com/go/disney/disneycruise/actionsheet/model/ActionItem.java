package com.go.disney.disneycruise.actionsheet.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActionItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \b\u0017\u0018\u00002\u00020\u0001Bs\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0011B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0012BA\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001b\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a\"\u0004\b\u001d\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b#\u0010\u0015\"\u0004\b$\u0010%R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0016\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010%R*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "Ljava/io/Serializable;", "", "title", "", "subTitle", "contentDescription", "lottieIcon", "analyticsText", "Lcom/go/disney/disneycruise/common/model/Analytics;", "analyticsData", "peptasiaIcon", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;", "actionItemData", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;)V", "(Ljava/lang/String;ILjava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/Analytics;Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;)V", "getAccessibilityText", "()Ljava/lang/String;", "Ljava/lang/String;", "getTitle", "Ljava/lang/Integer;", "getSubTitle", "()Ljava/lang/Integer;", "getContentDescription", "getLottieIcon", "setLottieIcon", "(Ljava/lang/Integer;)V", "getAnalyticsText", "Lcom/go/disney/disneycruise/common/model/Analytics;", "getAnalyticsData", "()Lcom/go/disney/disneycruise/common/model/Analytics;", "getPeptasiaIcon", "setPeptasiaIcon", "(Ljava/lang/String;)V", "getAction", "setAction", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;", "getActionItemData", "()Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;", "setActionItemData", "(Lcom/go/disney/disneycruise/actionsheet/model/ActionItemData;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class ActionItem implements Serializable {
    private String action;
    private ActionItemData<String> actionItemData;
    private final Analytics analyticsData;
    private final String analyticsText;
    private final String contentDescription;
    private Integer lottieIcon;
    private String peptasiaIcon;
    private final Integer subTitle;
    private final String title;

    @JvmOverloads
    public ActionItem(String str, Integer num, String str2, Integer num2, String str3, Analytics analytics, String str4, String str5, ActionItemData<String> actionItemData) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str3, "analyticsText");
        this.title = str;
        this.subTitle = num;
        this.contentDescription = str2;
        this.lottieIcon = num2;
        this.analyticsText = str3;
        this.analyticsData = analytics;
        this.peptasiaIcon = str4;
        this.action = str5;
        this.actionItemData = actionItemData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getSubTitle() {
        return this.subTitle;
    }

    public final Integer getLottieIcon() {
        return this.lottieIcon;
    }

    public final String getAnalyticsText() {
        return this.analyticsText;
    }

    public final Analytics getAnalyticsData() {
        return this.analyticsData;
    }

    public final String getPeptasiaIcon() {
        return this.peptasiaIcon;
    }

    public final String getAction() {
        return this.action;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final ActionItemData<String> getActionItemData() {
        return this.actionItemData;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionItem(String str, int i, String str2) {
        this(str, null, null, Integer.valueOf(i), str2, null, null, null, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "analyticsText");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionItem(String str, String str2, String str3, String str4, Analytics analytics) {
        this(str, null, null, 0, str4, analytics, str2, str3, null);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(str3, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
        Intrinsics.checkNotNullParameter(analytics, "analyticsData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionItem(String str, String str2, String str3, String str4, Analytics analytics, ActionItemData<String> actionItemData) {
        this(str, null, null, 0, str4, analytics, str2, str3, actionItemData);
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "peptasiaIcon");
        Intrinsics.checkNotNullParameter(str3, OnBoardMetricsAnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(str4, "analyticsText");
        Intrinsics.checkNotNullParameter(analytics, "analyticsData");
    }

    public final String getAccessibilityText() {
        String str = this.contentDescription;
        return str == null ? this.title : str;
    }
}
