package com.adobe.marketing.mobile.services.ui;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentationListener.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ\u001e\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\u0014\u0010\b\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0014\u0010\t\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&J\u0014\u0010\n\u001a\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H&¨\u0006\f"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/PresentationListener;", "", "onContentLoaded", "", "presentable", "Lcom/adobe/marketing/mobile/services/ui/Presentable;", "presentationContent", "Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent;", "onDismiss", "onHide", "onShow", "PresentationContent", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public interface PresentationListener {
    void onContentLoaded(Presentable<?> presentable, PresentationContent presentationContent);

    void onDismiss(Presentable<?> presentable);

    void onHide(Presentable<?> presentable);

    void onShow(Presentable<?> presentable);

    /* JADX INFO: compiled from: PresentationListener.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent;", "", "()V", "UrlContent", "Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent$UrlContent;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    public static abstract class PresentationContent {
        public static final int $stable = 0;

        public /* synthetic */ PresentationContent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PresentationContent() {
        }

        /* JADX INFO: compiled from: PresentationListener.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent$UrlContent;", "Lcom/adobe/marketing/mobile/services/ui/PresentationListener$PresentationContent;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "core_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
        public static final class UrlContent extends PresentationContent {
            public static final int $stable = 0;
            private final String url;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UrlContent(String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "url");
                this.url = str;
            }

            public final String getUrl() {
                return this.url;
            }
        }
    }
}
