package com.disney.hkdluilib.view.imagecard;

import com.disney.hkdluilib.R;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import j70.c;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\""}, d2 = {"Lcom/disney/hkdluilib/view/imagecard/TextCardDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "text", "", "backgroundColorRes", "", "textWidth", "textHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/CharSequence;III)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getText", "()Ljava/lang/CharSequence;", "getBackgroundColorRes", "()I", "getTextWidth", "getTextHeight", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TextCardDisplayModel {
    public static final int $stable = 8;
    private final int backgroundColorRes;
    private final String contentDescriptionValue;
    private final String id;
    private final CharSequence text;
    private final int textHeight;
    private final int textWidth;

    public TextCardDisplayModel(String str, String str2, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(charSequence, "text");
        this.id = str;
        this.contentDescriptionValue = str2;
        this.text = charSequence;
        this.backgroundColorRes = i;
        this.textWidth = i2;
        this.textHeight = i3;
    }

    public static /* synthetic */ TextCardDisplayModel copy$default(TextCardDisplayModel textCardDisplayModel, String str, String str2, CharSequence charSequence, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = textCardDisplayModel.id;
        }
        if ((i4 & 2) != 0) {
            str2 = textCardDisplayModel.contentDescriptionValue;
        }
        if ((i4 & 4) != 0) {
            charSequence = textCardDisplayModel.text;
        }
        if ((i4 & 8) != 0) {
            i = textCardDisplayModel.backgroundColorRes;
        }
        if ((i4 & 16) != 0) {
            i2 = textCardDisplayModel.textWidth;
        }
        if ((i4 & 32) != 0) {
            i3 = textCardDisplayModel.textHeight;
        }
        int i5 = i2;
        int i6 = i3;
        return textCardDisplayModel.copy(str, str2, charSequence, i, i5, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CharSequence getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getTextWidth() {
        return this.textWidth;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTextHeight() {
        return this.textHeight;
    }

    public final TextCardDisplayModel copy(String id, String contentDescriptionValue, CharSequence text, int backgroundColorRes, int textWidth, int textHeight) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(text, "text");
        return new TextCardDisplayModel(id, contentDescriptionValue, text, backgroundColorRes, textWidth, textHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextCardDisplayModel)) {
            return false;
        }
        TextCardDisplayModel textCardDisplayModel = (TextCardDisplayModel) other;
        return Intrinsics.areEqual(this.id, textCardDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, textCardDisplayModel.contentDescriptionValue) && Intrinsics.areEqual(this.text, textCardDisplayModel.text) && this.backgroundColorRes == textCardDisplayModel.backgroundColorRes && this.textWidth == textCardDisplayModel.textWidth && this.textHeight == textCardDisplayModel.textHeight;
    }

    public final int getBackgroundColorRes() {
        return this.backgroundColorRes;
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final String getId() {
        return this.id;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextHeight() {
        return this.textHeight;
    }

    public final int getTextWidth() {
        return this.textWidth;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        return ((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode()) * 31) + Integer.hashCode(this.backgroundColorRes)) * 31) + Integer.hashCode(this.textWidth)) * 31) + Integer.hashCode(this.textHeight);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.contentDescriptionValue;
        CharSequence charSequence = this.text;
        return "TextCardDisplayModel(id=" + str + ", contentDescriptionValue=" + str2 + ", text=" + ((Object) charSequence) + ", backgroundColorRes=" + this.backgroundColorRes + ", textWidth=" + this.textWidth + ", textHeight=" + this.textHeight + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextCardDisplayModel(String str, String str2, CharSequence charSequence, int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i4 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i4 & 2) != 0 ? null : str2, charSequence, (i4 & 8) != 0 ? c.hyperion_slate_900 : i, (i4 & 16) != 0 ? R.dimen.image_card_default_size : i2, (i4 & 32) != 0 ? R.dimen.image_card_default_size : i3);
    }
}
