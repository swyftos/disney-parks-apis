package co.ujet.android.commons.domain.chat;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCardButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003JV\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR$\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006!"}, d2 = {"Lco/ujet/android/commons/domain/chat/ContentCardButton;", "Ljava/io/Serializable;", "title", "", MessagingConstants.ContentCard.UIKeys.STYLE, "autoReply", "", "link", "eventParams", "Ljava/util/HashMap;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/HashMap;)V", "getAutoReply", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEventParams", "()Ljava/util/HashMap;", "getLink", "()Ljava/lang/String;", "getStyle", "getTitle", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/HashMap;)Lco/ujet/android/commons/domain/chat/ContentCardButton;", "equals", "other", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ContentCardButton implements Serializable {

    @SerializedName("auto_reply")
    private final Boolean autoReply;

    @SerializedName("event_params")
    private final HashMap<String, Object> eventParams;

    @SerializedName("link")
    private final String link;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.STYLE)
    private final String style;

    @SerializedName("title")
    private final String title;

    public ContentCardButton() {
        this(null, null, null, null, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentCardButton copy$default(ContentCardButton contentCardButton, String str, String str2, Boolean bool, String str3, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contentCardButton.title;
        }
        if ((i & 2) != 0) {
            str2 = contentCardButton.style;
        }
        if ((i & 4) != 0) {
            bool = contentCardButton.autoReply;
        }
        if ((i & 8) != 0) {
            str3 = contentCardButton.link;
        }
        if ((i & 16) != 0) {
            map = contentCardButton.eventParams;
        }
        HashMap map2 = map;
        Boolean bool2 = bool;
        return contentCardButton.copy(str, str2, bool2, str3, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getAutoReply() {
        return this.autoReply;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> component5() {
        return this.eventParams;
    }

    public final ContentCardButton copy(String title, String style, Boolean autoReply, String link, HashMap<String, Object> eventParams) {
        return new ContentCardButton(title, style, autoReply, link, eventParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentCardButton)) {
            return false;
        }
        ContentCardButton contentCardButton = (ContentCardButton) other;
        return Intrinsics.areEqual(this.title, contentCardButton.title) && Intrinsics.areEqual(this.style, contentCardButton.style) && Intrinsics.areEqual(this.autoReply, contentCardButton.autoReply) && Intrinsics.areEqual(this.link, contentCardButton.link) && Intrinsics.areEqual(this.eventParams, contentCardButton.eventParams);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.style;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.autoReply;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.link;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        HashMap<String, Object> map = this.eventParams;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ContentCardButton(title=" + this.title + ", style=" + this.style + ", autoReply=" + this.autoReply + ", link=" + this.link + ", eventParams=" + this.eventParams + ")";
    }

    public ContentCardButton(String str, String str2, Boolean bool, String str3, HashMap<String, Object> map) {
        this.title = str;
        this.style = str2;
        this.autoReply = bool;
        this.link = str3;
        this.eventParams = map;
    }

    public /* synthetic */ ContentCardButton(String str, String str2, Boolean bool, String str3, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : map);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getStyle() {
        return this.style;
    }

    public final Boolean getAutoReply() {
        return this.autoReply;
    }

    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> getEventParams() {
        return this.eventParams;
    }
}
