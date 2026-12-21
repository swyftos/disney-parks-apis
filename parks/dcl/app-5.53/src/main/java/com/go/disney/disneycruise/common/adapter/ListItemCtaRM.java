package com.go.disney.disneycruise.common.adapter;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListItemCtaRM.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b)\b\u0007\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001c\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b(\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b,\u0010'R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b0\u0010'R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b1\u0010'R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b2\u0010\u001aR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010)\u001a\u0004\b\u0013\u0010+\"\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/ListItemCtaRM;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "icon", "title", "path", "contentDescription", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", OnBoardMetricsAnalyticsConstants.ACTION, "", "iconAppearance", "titleAppearance", "", "withoutTopAndBottomMargins", "marginBetweenIconAndTitle", "markAsAccessibilityHeading", "marginTop", "marginBottom", "theme", "isNotificationIconVisible", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/go/disney/disneycruise/common/model/sdui/Template414;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;)V", "getViewType", "()I", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "getTitle", "getPath", "getPath$annotations", "()V", "getContentDescription", "setContentDescription", "(Ljava/lang/String;)V", "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "getAction", "()Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "Ljava/lang/Integer;", "getIconAppearance", "()Ljava/lang/Integer;", "getTitleAppearance", "Ljava/lang/Boolean;", "getWithoutTopAndBottomMargins", "()Ljava/lang/Boolean;", "getMarginBetweenIconAndTitle", "Z", "getMarkAsAccessibilityHeading", "()Z", "getMarginTop", "getMarginBottom", "getTheme", "setNotificationIconVisible", "(Ljava/lang/Boolean;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ListItemCtaRM implements RecyclerViewType {
    private final Template414 action;
    private String contentDescription;
    private final String icon;
    private final Integer iconAppearance;
    private Boolean isNotificationIconVisible;
    private final Integer marginBetweenIconAndTitle;
    private final Integer marginBottom;
    private final Integer marginTop;
    private final boolean markAsAccessibilityHeading;
    private final String path;
    private final String theme;
    private final String title;
    private final Integer titleAppearance;
    private final Boolean withoutTopAndBottomMargins;

    public int getViewType() {
        return 100;
    }

    public ListItemCtaRM(String str, String str2, String str3, String str4, Template414 template414, Integer num, Integer num2, Boolean bool, Integer num3, boolean z, Integer num4, Integer num5, String str5, Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, "icon");
        Intrinsics.checkNotNullParameter(str2, "title");
        this.icon = str;
        this.title = str2;
        this.path = str3;
        this.contentDescription = str4;
        this.action = template414;
        this.iconAppearance = num;
        this.titleAppearance = num2;
        this.withoutTopAndBottomMargins = bool;
        this.marginBetweenIconAndTitle = num3;
        this.markAsAccessibilityHeading = z;
        this.marginTop = num4;
        this.marginBottom = num5;
        this.theme = str5;
        this.isNotificationIconVisible = bool2;
    }

    public /* synthetic */ ListItemCtaRM(String str, String str2, String str3, String str4, Template414 template414, Integer num, Integer num2, Boolean bool, Integer num3, boolean z, Integer num4, Integer num5, String str5, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : template414, (i & 32) != 0 ? null : num, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : bool, (i & 256) != 0 ? null : num3, (i & 512) != 0 ? false : z, (i & 1024) != 0 ? null : num4, (i & 2048) != 0 ? null : num5, (i & 4096) != 0 ? null : str5, (i & 8192) != 0 ? null : bool2);
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final void setContentDescription(String str) {
        this.contentDescription = str;
    }

    public final Template414 getAction() {
        return this.action;
    }

    public final Integer getIconAppearance() {
        return this.iconAppearance;
    }

    public final Integer getTitleAppearance() {
        return this.titleAppearance;
    }

    public final Boolean getWithoutTopAndBottomMargins() {
        return this.withoutTopAndBottomMargins;
    }

    public final Integer getMarginBetweenIconAndTitle() {
        return this.marginBetweenIconAndTitle;
    }

    public final boolean getMarkAsAccessibilityHeading() {
        return this.markAsAccessibilityHeading;
    }

    public final Integer getMarginTop() {
        return this.marginTop;
    }

    public final Integer getMarginBottom() {
        return this.marginBottom;
    }

    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: isNotificationIconVisible, reason: from getter */
    public final Boolean getIsNotificationIconVisible() {
        return this.isNotificationIconVisible;
    }
}
