package com.disney.hkdluilib.view.optionpickerdialog;

import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/hkdluilib/view/optionpickerdialog/OptionItemDisplayModel;", "", NotificationCenterActivity.NOTIFICATION_ID, "", "contentDescriptionValue", "index", "", "title", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/CharSequence;)V", "getId", "()Ljava/lang/String;", "getContentDescriptionValue", "getIndex", "()I", "getTitle", "()Ljava/lang/CharSequence;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "hkdl-ui-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OptionItemDisplayModel {
    public static final int $stable = 8;
    private final String contentDescriptionValue;
    private final String id;
    private final int index;
    private final CharSequence title;

    public OptionItemDisplayModel(String str, String str2, int i, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(str, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(charSequence, "title");
        this.id = str;
        this.contentDescriptionValue = str2;
        this.index = i;
        this.title = charSequence;
    }

    public static /* synthetic */ OptionItemDisplayModel copy$default(OptionItemDisplayModel optionItemDisplayModel, String str, String str2, int i, CharSequence charSequence, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = optionItemDisplayModel.id;
        }
        if ((i2 & 2) != 0) {
            str2 = optionItemDisplayModel.contentDescriptionValue;
        }
        if ((i2 & 4) != 0) {
            i = optionItemDisplayModel.index;
        }
        if ((i2 & 8) != 0) {
            charSequence = optionItemDisplayModel.title;
        }
        return optionItemDisplayModel.copy(str, str2, i, charSequence);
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
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CharSequence getTitle() {
        return this.title;
    }

    public final OptionItemDisplayModel copy(String id, String contentDescriptionValue, int index, CharSequence title) {
        Intrinsics.checkNotNullParameter(id, NotificationCenterActivity.NOTIFICATION_ID);
        Intrinsics.checkNotNullParameter(title, "title");
        return new OptionItemDisplayModel(id, contentDescriptionValue, index, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OptionItemDisplayModel)) {
            return false;
        }
        OptionItemDisplayModel optionItemDisplayModel = (OptionItemDisplayModel) other;
        return Intrinsics.areEqual(this.id, optionItemDisplayModel.id) && Intrinsics.areEqual(this.contentDescriptionValue, optionItemDisplayModel.contentDescriptionValue) && this.index == optionItemDisplayModel.index && Intrinsics.areEqual(this.title, optionItemDisplayModel.title);
    }

    public final String getContentDescriptionValue() {
        return this.contentDescriptionValue;
    }

    public final String getId() {
        return this.id;
    }

    public final int getIndex() {
        return this.index;
    }

    public final CharSequence getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.contentDescriptionValue;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.index)) * 31) + this.title.hashCode();
    }

    public String toString() {
        return "OptionItemDisplayModel(id=" + this.id + ", contentDescriptionValue=" + this.contentDescriptionValue + ", index=" + this.index + ", title=" + ((Object) this.title) + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionItemDisplayModel(String str, String str2, int i, CharSequence charSequence, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this(str, (i2 & 2) != 0 ? null : str2, i, charSequence);
    }
}
