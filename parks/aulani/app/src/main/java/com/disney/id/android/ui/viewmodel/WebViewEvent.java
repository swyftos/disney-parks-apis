package com.disney.id.android.ui.viewmodel;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IdentityViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "", "<init>", "()V", "SetCloseBehavior", "OpenUrl", "PageReady", "Complete", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent$Complete;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent$OpenUrl;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent$PageReady;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent$SetCloseBehavior;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public abstract class WebViewEvent {
    public static final int $stable = 0;

    public /* synthetic */ WebViewEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/WebViewEvent$SetCloseBehavior;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "showClose", "", "preventBack", "<init>", "(ZZ)V", "getShowClose", "()Z", "getPreventBack", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class SetCloseBehavior extends WebViewEvent {
        public static final int $stable = 0;
        private final boolean preventBack;
        private final boolean showClose;

        public static /* synthetic */ SetCloseBehavior copy$default(SetCloseBehavior setCloseBehavior, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                z = setCloseBehavior.showClose;
            }
            if ((i & 2) != 0) {
                z2 = setCloseBehavior.preventBack;
            }
            return setCloseBehavior.copy(z, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getShowClose() {
            return this.showClose;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPreventBack() {
            return this.preventBack;
        }

        public final SetCloseBehavior copy(boolean showClose, boolean preventBack) {
            return new SetCloseBehavior(showClose, preventBack);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SetCloseBehavior)) {
                return false;
            }
            SetCloseBehavior setCloseBehavior = (SetCloseBehavior) other;
            return this.showClose == setCloseBehavior.showClose && this.preventBack == setCloseBehavior.preventBack;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.showClose) * 31) + Boolean.hashCode(this.preventBack);
        }

        public String toString() {
            return "SetCloseBehavior(showClose=" + this.showClose + ", preventBack=" + this.preventBack + ")";
        }

        public SetCloseBehavior(boolean z, boolean z2) {
            super(null);
            this.showClose = z;
            this.preventBack = z2;
        }

        public final boolean getPreventBack() {
            return this.preventBack;
        }

        public final boolean getShowClose() {
            return this.showClose;
        }
    }

    private WebViewEvent() {
    }

    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/WebViewEvent$OpenUrl;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class OpenUrl extends WebViewEvent {
        public static final int $stable = 0;
        private final String url;

        public static /* synthetic */ OpenUrl copy$default(OpenUrl openUrl, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = openUrl.url;
            }
            return openUrl.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final OpenUrl copy(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new OpenUrl(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OpenUrl) && Intrinsics.areEqual(this.url, ((OpenUrl) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "OpenUrl(url=" + this.url + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenUrl(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "url");
            this.url = str;
        }

        public final String getUrl() {
            return this.url;
        }
    }

    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/WebViewEvent$PageReady;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class PageReady extends WebViewEvent {
        public static final int $stable = 0;
        public static final PageReady INSTANCE = new PageReady();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageReady)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1790406618;
        }

        public String toString() {
            return "PageReady";
        }

        private PageReady() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: IdentityViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/disney/id/android/ui/viewmodel/WebViewEvent$Complete;", "Lcom/disney/id/android/ui/viewmodel/WebViewEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static final /* data */ class Complete extends WebViewEvent {
        public static final int $stable = 0;
        public static final Complete INSTANCE = new Complete();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Complete)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1808541479;
        }

        public String toString() {
            return "Complete";
        }

        private Complete() {
            super(null);
        }
    }
}
