package com.go.disney.disneycruise.common.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageWithIconViewState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001B}\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010!\u001a\u0004\b&\u0010#\"\u0004\b'\u0010%R$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010#\"\u0004\b)\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b*\u0010#\"\u0004\b+\u0010%R$\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010!\u001a\u0004\b,\u0010#\"\u0004\b-\u0010%R$\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010!\u001a\u0004\b.\u0010#\"\u0004\b/\u0010%R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010!\u001a\u0004\b0\u0010#\"\u0004\b1\u0010%¨\u00062"}, d2 = {"Lcom/go/disney/disneycruise/common/model/MessageWithIcon;", "Lcom/go/disney/disneycruise/common/model/MessageWithIconViewState;", "", "messageText", "iconText", "messageContentDescription", "", "topMargin", "messageTopMargin", "messageLeftMargin", "messageRightMargin", "iconSize", "iconColor", "backgroundResource", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageText", "setMessageText", "(Ljava/lang/String;)V", "getIconText", "setIconText", "getMessageContentDescription", "setMessageContentDescription", "Ljava/lang/Integer;", "getTopMargin", "()Ljava/lang/Integer;", "setTopMargin", "(Ljava/lang/Integer;)V", "getMessageTopMargin", "setMessageTopMargin", "getMessageLeftMargin", "setMessageLeftMargin", "getMessageRightMargin", "setMessageRightMargin", "getIconSize", "setIconSize", "getIconColor", "setIconColor", "getBackgroundResource", "setBackgroundResource", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MessageWithIcon extends MessageWithIconViewState {
    private Integer backgroundResource;
    private Integer iconColor;
    private Integer iconSize;
    private String iconText;
    private String messageContentDescription;
    private Integer messageLeftMargin;
    private Integer messageRightMargin;
    private String messageText;
    private Integer messageTopMargin;
    private Integer topMargin;

    @JvmOverloads
    public MessageWithIcon(String str, String str2) {
        this(str, str2, null, null, null, null, null, null, null, null, 1020, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageWithIcon)) {
            return false;
        }
        MessageWithIcon messageWithIcon = (MessageWithIcon) other;
        return Intrinsics.areEqual(this.messageText, messageWithIcon.messageText) && Intrinsics.areEqual(this.iconText, messageWithIcon.iconText) && Intrinsics.areEqual(this.messageContentDescription, messageWithIcon.messageContentDescription) && Intrinsics.areEqual(this.topMargin, messageWithIcon.topMargin) && Intrinsics.areEqual(this.messageTopMargin, messageWithIcon.messageTopMargin) && Intrinsics.areEqual(this.messageLeftMargin, messageWithIcon.messageLeftMargin) && Intrinsics.areEqual(this.messageRightMargin, messageWithIcon.messageRightMargin) && Intrinsics.areEqual(this.iconSize, messageWithIcon.iconSize) && Intrinsics.areEqual(this.iconColor, messageWithIcon.iconColor) && Intrinsics.areEqual(this.backgroundResource, messageWithIcon.backgroundResource);
    }

    public int hashCode() {
        String str = this.messageText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.iconText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageContentDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.topMargin;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.messageTopMargin;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.messageLeftMargin;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.messageRightMargin;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.iconSize;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.iconColor;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.backgroundResource;
        return iHashCode9 + (num7 != null ? num7.hashCode() : 0);
    }

    public String toString() {
        return "MessageWithIcon(messageText=" + this.messageText + ", iconText=" + this.iconText + ", messageContentDescription=" + this.messageContentDescription + ", topMargin=" + this.topMargin + ", messageTopMargin=" + this.messageTopMargin + ", messageLeftMargin=" + this.messageLeftMargin + ", messageRightMargin=" + this.messageRightMargin + ", iconSize=" + this.iconSize + ", iconColor=" + this.iconColor + ", backgroundResource=" + this.backgroundResource + ')';
    }

    public /* synthetic */ MessageWithIcon(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : num, (i & 16) != 0 ? null : num2, (i & 32) != 0 ? null : num3, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : num5, (i & 256) != 0 ? null : num6, (i & 512) != 0 ? null : num7);
    }

    public final String getMessageText() {
        return this.messageText;
    }

    public final String getIconText() {
        return this.iconText;
    }

    public final String getMessageContentDescription() {
        return this.messageContentDescription;
    }

    public final Integer getTopMargin() {
        return this.topMargin;
    }

    public final Integer getMessageTopMargin() {
        return this.messageTopMargin;
    }

    public final Integer getMessageLeftMargin() {
        return this.messageLeftMargin;
    }

    public final Integer getMessageRightMargin() {
        return this.messageRightMargin;
    }

    public final Integer getIconSize() {
        return this.iconSize;
    }

    public final Integer getIconColor() {
        return this.iconColor;
    }

    public final Integer getBackgroundResource() {
        return this.backgroundResource;
    }

    @JvmOverloads
    public MessageWithIcon(String str, String str2, String str3, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        super(null);
        this.messageText = str;
        this.iconText = str2;
        this.messageContentDescription = str3;
        this.topMargin = num;
        this.messageTopMargin = num2;
        this.messageLeftMargin = num3;
        this.messageRightMargin = num4;
        this.iconSize = num5;
        this.iconColor = num6;
        this.backgroundResource = num7;
    }
}
