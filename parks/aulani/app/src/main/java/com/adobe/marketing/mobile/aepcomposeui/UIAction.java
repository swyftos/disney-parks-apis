package com.adobe.marketing.mobile.aepcomposeui;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UIAction.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIAction;", "", "()V", "Click", "Lcom/adobe/marketing/mobile/aepcomposeui/UIAction$Click;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class UIAction {
    public static final int $stable = 0;

    public /* synthetic */ UIAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private UIAction() {
    }

    /* JADX INFO: compiled from: UIAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/UIAction$Click;", "Lcom/adobe/marketing/mobile/aepcomposeui/UIAction;", "id", "", MessagingConstants.ContentCard.UIKeys.ACTION_URL, "(Ljava/lang/String;Ljava/lang/String;)V", "getActionUrl", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Click extends UIAction {
        public static final int $stable = 0;
        private final String actionUrl;
        private final String id;

        public static /* synthetic */ Click copy$default(Click click, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = click.id;
            }
            if ((i & 2) != 0) {
                str2 = click.actionUrl;
            }
            return click.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getActionUrl() {
            return this.actionUrl;
        }

        public final Click copy(String id, String actionUrl) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Click(id, actionUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Click)) {
                return false;
            }
            Click click = (Click) other;
            return Intrinsics.areEqual(this.id, click.id) && Intrinsics.areEqual(this.actionUrl, click.actionUrl);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.actionUrl;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "Click(id=" + this.id + ", actionUrl=" + this.actionUrl + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Click(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "id");
            this.id = str;
            this.actionUrl = str2;
        }

        public final String getActionUrl() {
            return this.actionUrl;
        }

        public final String getId() {
            return this.id;
        }
    }
}
