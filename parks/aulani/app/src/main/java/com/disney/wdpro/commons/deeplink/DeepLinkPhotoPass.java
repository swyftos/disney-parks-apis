package com.disney.wdpro.commons.deeplink;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DeepLinkConstants.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/DeepLinkPhotoPass;", "", "Lcom/disney/wdpro/commons/deeplink/DeepLink;", "(Ljava/lang/String;I)V", "PHOTOPASS", "PHOTO_PASS_GALLERY", "CODE", "SCAN", "GALLERY", "ATTRACTION_PREVIEW_WALL", "ROOT_MEMORY_MAKER", "MEMORY_MAKER", "LINK", "BUY_PHOTOS", "MISSING_PHOTOS", "LAL", "AR_LENS", "LEAVE_MEMORY", "PURCHASE_MEMORY", "VIEW_MEMORIES", "STORYBOOK", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public enum DeepLinkPhotoPass implements DeepLink {
    PHOTOPASS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.PHOTOPASS
        private final String link = DeepLinkPhotoPass.ROOT;

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PHOTO_PASS_GALLERY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.PHOTO_PASS_GALLERY
        private final String link = "photo_pass/gallery";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    CODE { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.CODE
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "code");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    SCAN { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.SCAN
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "scan");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    GALLERY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.GALLERY
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "gallery");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ATTRACTION_PREVIEW_WALL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.ATTRACTION_PREVIEW_WALL
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "attractionpreviewwall");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MEMORY_MAKER { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.ROOT_MEMORY_MAKER
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "memorymaker");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MEMORY_MAKER { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.MEMORY_MAKER
        private final String link = "memorymaker";

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LINK { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.LINK
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "link");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    BUY_PHOTOS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.BUY_PHOTOS
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "buyphotos");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    MISSING_PHOTOS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.MISSING_PHOTOS
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.ROOT, "missing_photos");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LAL { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.LAL
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.AR_ROOT, "mkmemories");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    AR_LENS { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.AR_LENS
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.AR_ROOT, "lenses");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    LEAVE_MEMORY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.LEAVE_MEMORY
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.AR_ROOT, "leaveamemory");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    PURCHASE_MEMORY { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.PURCHASE_MEMORY
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.AR_ROOT, "purchasememory");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    VIEW_MEMORIES { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.VIEW_MEMORIES
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.AR_ROOT, "explorememories");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    },
    STORYBOOK { // from class: com.disney.wdpro.commons.deeplink.DeepLinkPhotoPass.STORYBOOK
        private final String link = DeepLinkConstantsKt.child(DeepLinkPhotoPass.STORY_ROOT, "infoscreen");

        @Override // com.disney.wdpro.commons.deeplink.DeepLink
        public String getLink() {
            return this.link;
        }
    };

    private static final String AR_ROOT = "photopass_camera";
    public static final String PARAM_AUTOMATED = "automated";
    public static final String PARAM_DRAFTS = "drafts";
    public static final String PARAM_LENS = "lensId";
    public static final String PARAM_MEMORY_SHARE_ID = "shareId";
    public static final String PARAM_TEMPLATE_ID = "templateId";
    private static final String ROOT = "photopass";
    private static final String STORY_ROOT = "photopass_story";

    /* synthetic */ DeepLinkPhotoPass(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
