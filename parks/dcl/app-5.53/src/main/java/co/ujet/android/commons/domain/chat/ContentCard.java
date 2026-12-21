package co.ujet.android.commons.domain.chat;

import co.ujet.android.commons.libs.uson.SerializedName;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContentCard.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003Ju\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006'"}, d2 = {"Lco/ujet/android/commons/domain/chat/ContentCard;", "Ljava/io/Serializable;", "title", "", "subtitle", "body", "images", "", MessagingConstants.ContentCard.UIKeys.BUTTONS, "Lco/ujet/android/commons/domain/chat/ContentCardButton;", "link", "eventParams", "Ljava/util/HashMap;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/HashMap;)V", "getBody", "()Ljava/lang/String;", "getButtons", "()Ljava/util/List;", "getEventParams", "()Ljava/util/HashMap;", "getImages", "getLink", "getSubtitle", "getTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ContentCard implements Serializable {

    @SerializedName("body")
    private final String body;

    @SerializedName(MessagingConstants.ContentCard.UIKeys.BUTTONS)
    private final List<ContentCardButton> buttons;

    @SerializedName("event_params")
    private final HashMap<String, Object> eventParams;

    @SerializedName("images")
    private final List<String> images;

    @SerializedName("link")
    private final String link;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName("title")
    private final String title;

    public ContentCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentCard copy$default(ContentCard contentCard, String str, String str2, String str3, List list, List list2, String str4, HashMap map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = contentCard.title;
        }
        if ((i & 2) != 0) {
            str2 = contentCard.subtitle;
        }
        if ((i & 4) != 0) {
            str3 = contentCard.body;
        }
        if ((i & 8) != 0) {
            list = contentCard.images;
        }
        if ((i & 16) != 0) {
            list2 = contentCard.buttons;
        }
        if ((i & 32) != 0) {
            str4 = contentCard.link;
        }
        if ((i & 64) != 0) {
            map = contentCard.eventParams;
        }
        String str5 = str4;
        HashMap map2 = map;
        List list3 = list2;
        String str6 = str3;
        return contentCard.copy(str, str2, str6, list, list3, str5, map2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final List<String> component4() {
        return this.images;
    }

    public final List<ContentCardButton> component5() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> component7() {
        return this.eventParams;
    }

    public final ContentCard copy(String title, String subtitle, String body, List<String> images, List<ContentCardButton> buttons, String link, HashMap<String, Object> eventParams) {
        return new ContentCard(title, subtitle, body, images, buttons, link, eventParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentCard)) {
            return false;
        }
        ContentCard contentCard = (ContentCard) other;
        return Intrinsics.areEqual(this.title, contentCard.title) && Intrinsics.areEqual(this.subtitle, contentCard.subtitle) && Intrinsics.areEqual(this.body, contentCard.body) && Intrinsics.areEqual(this.images, contentCard.images) && Intrinsics.areEqual(this.buttons, contentCard.buttons) && Intrinsics.areEqual(this.link, contentCard.link) && Intrinsics.areEqual(this.eventParams, contentCard.eventParams);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.images;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<ContentCardButton> list2 = this.buttons;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.link;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        HashMap<String, Object> map = this.eventParams;
        return iHashCode6 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "ContentCard(title=" + this.title + ", subtitle=" + this.subtitle + ", body=" + this.body + ", images=" + this.images + ", buttons=" + this.buttons + ", link=" + this.link + ", eventParams=" + this.eventParams + ")";
    }

    public ContentCard(String str, String str2, String str3, List<String> list, List<ContentCardButton> list2, String str4, HashMap<String, Object> map) {
        this.title = str;
        this.subtitle = str2;
        this.body = str3;
        this.images = list;
        this.buttons = list2;
        this.link = str4;
        this.eventParams = map;
    }

    public /* synthetic */ ContentCard(String str, String str2, String str3, List list, List list2, String str4, HashMap map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : list2, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : map);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getBody() {
        return this.body;
    }

    public final List<String> getImages() {
        return this.images;
    }

    public final List<ContentCardButton> getButtons() {
        return this.buttons;
    }

    public final String getLink() {
        return this.link;
    }

    public final HashMap<String, Object> getEventParams() {
        return this.eventParams;
    }
}
