package com.adobe.marketing.mobile.aepcomposeui.state;

import com.adobe.marketing.mobile.aepcomposeui.AepUI;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.aepcomposeui.uimodels.InboxTemplate;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InboxUIState.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "", "Error", "Loading", "Success", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Error;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Loading;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface InboxUIState {

    /* JADX INFO: compiled from: InboxUIState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Loading;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "()V", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final class Loading implements InboxUIState {
        public static final int $stable = 0;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
        }
    }

    /* JADX INFO: compiled from: InboxUIState.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0005HÆ\u0003J\u000e\u0010\u0012\u001a\u00020\bHÀ\u0003¢\u0006\u0002\b\u0013J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Success;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", MessagingConstants.ContentCard.UIKeys.TEMPLATE, "Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/InboxTemplate;", "items", "", "Lcom/adobe/marketing/mobile/aepcomposeui/AepUI;", "displayed", "", "(Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/InboxTemplate;Ljava/util/List;Z)V", "getDisplayed$messaging_phoneRelease", "()Z", "getItems", "()Ljava/util/List;", "getTemplate", "()Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/InboxTemplate;", "component1", "component2", "component3", "component3$messaging_phoneRelease", "copy", "equals", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Success implements InboxUIState {
        public static final int $stable = 8;
        private final boolean displayed;
        private final List<AepUI<?, ?>> items;
        private final InboxTemplate template;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, InboxTemplate inboxTemplate, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                inboxTemplate = success.template;
            }
            if ((i & 2) != 0) {
                list = success.items;
            }
            if ((i & 4) != 0) {
                z = success.displayed;
            }
            return success.copy(inboxTemplate, list, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final InboxTemplate getTemplate() {
            return this.template;
        }

        public final List<AepUI<?, ?>> component2() {
            return this.items;
        }

        /* JADX INFO: renamed from: component3$messaging_phoneRelease, reason: from getter */
        public final boolean getDisplayed() {
            return this.displayed;
        }

        public final Success copy(InboxTemplate template, List<? extends AepUI<?, ?>> items, boolean displayed) {
            Intrinsics.checkNotNullParameter(template, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
            Intrinsics.checkNotNullParameter(items, "items");
            return new Success(template, items, displayed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.areEqual(this.template, success.template) && Intrinsics.areEqual(this.items, success.items) && this.displayed == success.displayed;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4 */
        public int hashCode() {
            int iHashCode = ((this.template.hashCode() * 31) + this.items.hashCode()) * 31;
            boolean z = this.displayed;
            ?? r2 = z;
            if (z) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public String toString() {
            return "Success(template=" + this.template + ", items=" + this.items + ", displayed=" + this.displayed + ')';
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Success(InboxTemplate inboxTemplate, List<? extends AepUI<?, ?>> list, boolean z) {
            Intrinsics.checkNotNullParameter(inboxTemplate, MessagingConstants.ContentCard.UIKeys.TEMPLATE);
            Intrinsics.checkNotNullParameter(list, "items");
            this.template = inboxTemplate;
            this.items = list;
            this.displayed = z;
        }

        public /* synthetic */ Success(InboxTemplate inboxTemplate, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(inboxTemplate, list, (i & 4) != 0 ? false : z);
        }

        public final InboxTemplate getTemplate() {
            return this.template;
        }

        public final List<AepUI<?, ?>> getItems() {
            return this.items;
        }

        public final boolean getDisplayed$messaging_phoneRelease() {
            return this.displayed;
        }
    }

    /* JADX INFO: compiled from: InboxUIState.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState$Error;", "Lcom/adobe/marketing/mobile/aepcomposeui/state/InboxUIState;", "error", "", "(Ljava/lang/Throwable;)V", "getError", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "messaging_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Error implements InboxUIState {
        public static final int $stable = 8;
        private final Throwable error;

        public static /* synthetic */ Error copy$default(Error error, Throwable th, int i, Object obj) {
            if ((i & 1) != 0) {
                th = error.error;
            }
            return error.copy(th);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final Error copy(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.areEqual(this.error, ((Error) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Error(error=" + this.error + ')';
        }

        public Error(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "error");
            this.error = th;
        }

        public final Throwable getError() {
            return this.error;
        }
    }
}
