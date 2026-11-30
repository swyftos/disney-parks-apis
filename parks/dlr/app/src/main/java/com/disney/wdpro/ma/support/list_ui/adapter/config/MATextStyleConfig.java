package com.disney.wdpro.ma.support.list_ui.adapter.config;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes18.dex */
@Deprecated(message = "Use the one in ma-view-commons instead", replaceWith = @ReplaceWith(expression = "MATextStyleConfig()", imports = {"com.disney.wdpro.ma.view_commons.MATextStyleConfig"}))
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "", "textMessage", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "textStyle", "", "textAlignment", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILjava/lang/Integer;)V", "getTextMessage", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getTextStyle", "()I", "getTextAlignment", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ILjava/lang/Integer;)Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "equals", "", "other", "hashCode", "toString", "", "ma-list-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MATextStyleConfig {

    @Nullable
    private final Integer textAlignment;

    @NotNull
    private final TextWithAccessibility textMessage;
    private final int textStyle;

    public MATextStyleConfig(@NotNull TextWithAccessibility textWithAccessibility, int i, @Nullable Integer num) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "textMessage");
        this.textMessage = textWithAccessibility;
        this.textStyle = i;
        this.textAlignment = num;
    }

    public static /* synthetic */ MATextStyleConfig copy$default(MATextStyleConfig mATextStyleConfig, TextWithAccessibility textWithAccessibility, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textWithAccessibility = mATextStyleConfig.textMessage;
        }
        if ((i2 & 2) != 0) {
            i = mATextStyleConfig.textStyle;
        }
        if ((i2 & 4) != 0) {
            num = mATextStyleConfig.textAlignment;
        }
        return mATextStyleConfig.copy(textWithAccessibility, i, num);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getTextMessage() {
        return this.textMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTextStyle() {
        return this.textStyle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTextAlignment() {
        return this.textAlignment;
    }

    @NotNull
    public final MATextStyleConfig copy(@NotNull TextWithAccessibility textMessage, int textStyle, @Nullable Integer textAlignment) {
        Intrinsics.checkNotNullParameter(textMessage, "textMessage");
        return new MATextStyleConfig(textMessage, textStyle, textAlignment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MATextStyleConfig)) {
            return false;
        }
        MATextStyleConfig mATextStyleConfig = (MATextStyleConfig) other;
        return Intrinsics.areEqual(this.textMessage, mATextStyleConfig.textMessage) && this.textStyle == mATextStyleConfig.textStyle && Intrinsics.areEqual(this.textAlignment, mATextStyleConfig.textAlignment);
    }

    @Nullable
    public final Integer getTextAlignment() {
        return this.textAlignment;
    }

    @NotNull
    public final TextWithAccessibility getTextMessage() {
        return this.textMessage;
    }

    public final int getTextStyle() {
        return this.textStyle;
    }

    public int hashCode() {
        int iHashCode = ((this.textMessage.hashCode() * 31) + Integer.hashCode(this.textStyle)) * 31;
        Integer num = this.textAlignment;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "MATextStyleConfig(textMessage=" + this.textMessage + ", textStyle=" + this.textStyle + ", textAlignment=" + this.textAlignment + ")";
    }

    public /* synthetic */ MATextStyleConfig(TextWithAccessibility textWithAccessibility, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(textWithAccessibility, i, (i2 & 4) != 0 ? null : num);
    }
}
