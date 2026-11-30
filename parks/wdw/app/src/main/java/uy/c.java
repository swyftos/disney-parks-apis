package uy;

import com.disney.wdpro.eservices_ui.resort.self_encode.presentation.detail.SelfEncodeViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u00052\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Luy/c;", "Lcom/disney/wdpro/commons/deeplink/c;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "c", "ASSIGN", "ASSIGN_ADMISSION", "MAGIC_BANDS_AND_MORE", "MANAGE_DETAILS_SCREEN", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum c implements com.disney.wdpro.commons.deeplink.c {
    ASSIGN { // from class: uy.c.a
        @Override // uy.c
        @NotNull
        public String getLink() {
            return SelfEncodeViewModel.LINK_MB_PATH;
        }
    },
    ASSIGN_ADMISSION { // from class: uy.c.b
        @Override // uy.c
        @NotNull
        public String getLink() {
            return "magicaccess/media/assign_admission";
        }
    },
    MAGIC_BANDS_AND_MORE { // from class: uy.c.d
        @Override // uy.c
        @NotNull
        public String getLink() {
            return "magicaccess/media/list";
        }
    },
    MANAGE_DETAILS_SCREEN { // from class: uy.c.e
        @Override // uy.c
        @NotNull
        public String getLink() {
            return "magicaccess/media/manage";
        }
    };


    @NotNull
    public static final String CATEGORY = "category";

    @NotNull
    public static final String DISPLAY_VISUAL_ID = "displayVisualId";

    @NotNull
    public static final String EXTERNAL_NUMBER = "externalNumber";

    @NotNull
    public static final String GUEST_ID = "guestId";

    @NotNull
    public static final String GUEST_IDS = "guestIds";

    @NotNull
    private static final String HAWKEYE_DOMAIN = "magicaccess/media";

    @NotNull
    public static final String MEDIA_TYPE = "mediaType";

    @NotNull
    public static final String PRODUCT_CATEGORY = "productCategory";

    @NotNull
    public static final String PRODUCT_ID = "productId";

    @NotNull
    public static final String PUBLIC_ID = "publicId";

    @NotNull
    public static final String VISUAL_ID = "visualId";
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public static EnumEntries<c> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public abstract /* synthetic */ String getLink();
}
