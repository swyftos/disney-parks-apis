package com.disney.wdpro.commons.deeplink;

import com.disney.wdpro.dine.util.DineCrashHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0016\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commons/deeplink/f0;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "PHOTOPASS", "PHOTO_PASS_GALLERY", "CODE", "SCAN", "GALLERY", "ATTRACTION_PREVIEW_WALL", "ROOT_MEMORY_MAKER", "MEMORY_MAKER", "LINK", "BUY_PHOTOS", "MISSING_PHOTOS", "EXPIRATION_EXTENSION", "LAL", "AR_LENS", "LEAVE_MEMORY", "PURCHASE_MEMORY", "VIEW_MEMORIES", "EXPLORE", "EZPRINTS", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum f0 implements com.disney.wdpro.commons.deeplink.c {
    PHOTOPASS { // from class: com.disney.wdpro.commons.deeplink.f0.n

        @NotNull
        private final String link = "photopass";

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PHOTO_PASS_GALLERY { // from class: com.disney.wdpro.commons.deeplink.f0.o

        @NotNull
        private final String link = "photo_pass/gallery";

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    CODE { // from class: com.disney.wdpro.commons.deeplink.f0.d

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "code");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    SCAN { // from class: com.disney.wdpro.commons.deeplink.f0.r

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "scan");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    GALLERY { // from class: com.disney.wdpro.commons.deeplink.f0.h

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "gallery");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ATTRACTION_PREVIEW_WALL { // from class: com.disney.wdpro.commons.deeplink.f0.b

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "attractionpreviewwall");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    ROOT_MEMORY_MAKER { // from class: com.disney.wdpro.commons.deeplink.f0.q

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "memorymaker");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MEMORY_MAKER { // from class: com.disney.wdpro.commons.deeplink.f0.l

        @NotNull
        private final String link = "memorymaker";

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LINK { // from class: com.disney.wdpro.commons.deeplink.f0.k

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", DineCrashHelper.DINE_ERROR_LINK);

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    BUY_PHOTOS { // from class: com.disney.wdpro.commons.deeplink.f0.c

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "buyphotos");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    MISSING_PHOTOS { // from class: com.disney.wdpro.commons.deeplink.f0.m

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "missing_photos");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EXPIRATION_EXTENSION { // from class: com.disney.wdpro.commons.deeplink.f0.e

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "expirationextension");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LAL { // from class: com.disney.wdpro.commons.deeplink.f0.i

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "mkmemories");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    AR_LENS { // from class: com.disney.wdpro.commons.deeplink.f0.a

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "lenses");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    LEAVE_MEMORY { // from class: com.disney.wdpro.commons.deeplink.f0.j

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "leaveamemory");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    PURCHASE_MEMORY { // from class: com.disney.wdpro.commons.deeplink.f0.p

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "purchasememory");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    VIEW_MEMORIES { // from class: com.disney.wdpro.commons.deeplink.f0.s

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "explorememories");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EXPLORE { // from class: com.disney.wdpro.commons.deeplink.f0.f

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass_camera", "explore");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    },
    EZPRINTS { // from class: com.disney.wdpro.commons.deeplink.f0.g

        @NotNull
        private final String link = com.disney.wdpro.commons.deeplink.g.a("photopass", "ezprints");

        @Override // com.disney.wdpro.commons.deeplink.f0, com.disney.wdpro.commons.deeplink.c
        @NotNull
        public String getLink() {
            return this.link;
        }
    };

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ f0(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<f0> getEntries() {
        return $ENTRIES;
    }

    @Override // com.disney.wdpro.commons.deeplink.c
    @NotNull
    public abstract /* synthetic */ String getLink();
}
