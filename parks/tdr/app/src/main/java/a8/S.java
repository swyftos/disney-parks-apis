package A8;

import P9.PhotoDownloadProcess;
import S9.PhotoItem;
import S9.PhotoOrderPaymentInformation;
import S9.Q0;
import S9.R0;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoAddressResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoMasterResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutAuthorizeResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderCheckoutResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderRegistResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.PhotoOrderResponse;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoDeliveryTimeBand;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoOrderHistory;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentConvenienceStore;
import jp.tokyodisneyresort.portalapp.domain.data.PhotoPaymentMethodEnum;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: PhotoListScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:4\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./01234567B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001489:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijk¨\u0006l"}, d2 = {"LA8/S;", "Lw8/a;", "<init>", "()V", "P", "C", "D", "I", "Y", "F", "Q", "R", "B", "X", "U", "V", "W", "H", "E", "K", "J", "n", "m", "l", "A", "d", "e", "z", "k", "y", "j", "L", "Z", "s", "t", "a", "o", "b", "c", "f", "u", "v", "g", "h", "x", "i", "w", "T", "O", "M", "N", "q", "p", "S", "G", "r", "LA8/S$a;", "LA8/S$b;", "LA8/S$c;", "LA8/S$d;", "LA8/S$e;", "LA8/S$f;", "LA8/S$g;", "LA8/S$h;", "LA8/S$i;", "LA8/S$j;", "LA8/S$k;", "LA8/S$l;", "LA8/S$m;", "LA8/S$n;", "LA8/S$o;", "LA8/S$p;", "LA8/S$q;", "LA8/S$r;", "LA8/S$s;", "LA8/S$t;", "LA8/S$u;", "LA8/S$v;", "LA8/S$w;", "LA8/S$x;", "LA8/S$y;", "LA8/S$z;", "LA8/S$A;", "LA8/S$B;", "LA8/S$C;", "LA8/S$D;", "LA8/S$E;", "LA8/S$F;", "LA8/S$G;", "LA8/S$H;", "LA8/S$I;", "LA8/S$J;", "LA8/S$K;", "LA8/S$L;", "LA8/S$M;", "LA8/S$N;", "LA8/S$O;", "LA8/S$P;", "LA8/S$Q;", "LA8/S$R;", "LA8/S$S;", "LA8/S$T;", "LA8/S$U;", "LA8/S$V;", "LA8/S$W;", "LA8/S$X;", "LA8/S$Y;", "LA8/S$Z;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class S implements p066w8.a {

    /* JADX INFO: renamed from: A8.S$A, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$A;", "LA8/S;", "LO7/U;", "photoCategory", "<init>", "(LO7/U;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LO7/U;", "()LO7/U;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoCategoryChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final O7.U photoCategory;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoCategoryChanged(O7.U photoCategory) {
            super(null);
            C1346t.f(photoCategory, "photoCategory");
            this.photoCategory = photoCategory;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final O7.U getPhotoCategory() {
            return this.photoCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoCategoryChanged) && this.photoCategory == ((PhotoCategoryChanged) other).photoCategory;
        }

        public int hashCode() {
            return this.photoCategory.hashCode();
        }

        public String toString() {
            return "PhotoCategoryChanged(photoCategory=" + this.photoCategory + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$B, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/S$B;", "LA8/S;", "", "isChecked", "", "LS9/M;", "photos", "<init>", "(ZLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "()Z", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoCheckStateChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isChecked;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<PhotoItem> photos;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoCheckStateChanged(boolean z, List<PhotoItem> photos) {
            super(null);
            C1346t.f(photos, "photos");
            this.isChecked = z;
            this.photos = photos;
        }

        public final List<PhotoItem> a() {
            return this.photos;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsChecked() {
            return this.isChecked;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhotoCheckStateChanged)) {
                return false;
            }
            PhotoCheckStateChanged photoCheckStateChanged = (PhotoCheckStateChanged) other;
            return this.isChecked == photoCheckStateChanged.isChecked && C1346t.a(this.photos, photoCheckStateChanged.photos);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isChecked) * 31) + this.photos.hashCode();
        }

        public String toString() {
            return "PhotoCheckStateChanged(isChecked=" + this.isChecked + ", photos=" + this.photos + ")";
        }
    }

    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$C;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C extends S {
        public static final C a = new C();

        private C() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$D;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class D extends S {
        public static final D a = new D();

        private D() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$E, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$E;", "LA8/S;", "LP9/h;", "process", "<init>", "(LP9/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP9/h;", "()LP9/h;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoDownloaded extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoDownloadProcess process;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoDownloaded(PhotoDownloadProcess process) {
            super(null);
            C1346t.f(process, "process");
            this.process = process;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoDownloadProcess getProcess() {
            return this.process;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoDownloaded) && C1346t.a(this.process, ((PhotoDownloaded) other).process);
        }

        public int hashCode() {
            return this.process.hashCode();
        }

        public String toString() {
            return "PhotoDownloaded(process=" + this.process + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$F, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$F;", "LA8/S;", "LS9/M;", "photo", "<init>", "(LS9/M;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS9/M;", "()LS9/M;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoFocused extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoItem photo;

        public PhotoFocused(PhotoItem photoItem) {
            super(null);
            this.photo = photoItem;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoItem getPhoto() {
            return this.photo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoFocused) && C1346t.a(this.photo, ((PhotoFocused) other).photo);
        }

        public int hashCode() {
            PhotoItem photoItem = this.photo;
            if (photoItem == null) {
                return 0;
            }
            return photoItem.hashCode();
        }

        public String toString() {
            return "PhotoFocused(photo=" + this.photo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$G, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/S$G;", "LA8/S;", "", "addKeySuccess", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoKeyAdded extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean addKeySuccess;

        public PhotoKeyAdded(boolean z) {
            super(null);
            this.addKeySuccess = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAddKeySuccess() {
            return this.addKeySuccess;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoKeyAdded) && this.addKeySuccess == ((PhotoKeyAdded) other).addKeySuccess;
        }

        public int hashCode() {
            return Boolean.hashCode(this.addKeySuccess);
        }

        public String toString() {
            return "PhotoKeyAdded(addKeySuccess=" + this.addKeySuccess + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$H, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$H;", "LA8/S;", "Lta/d;", "result", "<init>", "(Lta/d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lta/d;", "()Lta/d;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoKeyUpdated extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p058ta.d result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoKeyUpdated(p058ta.d result) {
            super(null);
            C1346t.f(result, "result");
            this.result = result;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final p058ta.d getResult() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoKeyUpdated) && C1346t.a(this.result, ((PhotoKeyUpdated) other).result);
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        public String toString() {
            return "PhotoKeyUpdated(result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$I, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$I;", "LA8/S;", "LS9/R0;", "type", "<init>", "(LS9/R0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS9/R0;", "()LS9/R0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoListTypeChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final R0 type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoListTypeChanged(R0 type) {
            super(null);
            C1346t.f(type, "type");
            this.type = type;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final R0 getType() {
            return this.type;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoListTypeChanged) && this.type == ((PhotoListTypeChanged) other).type;
        }

        public int hashCode() {
            return this.type.hashCode();
        }

        public String toString() {
            return "PhotoListTypeChanged(type=" + this.type + ")";
        }
    }

    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$J;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class J extends S {
        public static final J a = new J();

        private J() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$K, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$K;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "photoMaster", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoMasterResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoMasterRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoMasterResponse photoMaster;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoMasterRequested(PhotoMasterResponse photoMaster) {
            super(null);
            C1346t.f(photoMaster, "photoMaster");
            this.photoMaster = photoMaster;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoMasterResponse getPhotoMaster() {
            return this.photoMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoMasterRequested) && C1346t.a(this.photoMaster, ((PhotoMasterRequested) other).photoMaster);
        }

        public int hashCode() {
            return this.photoMaster.hashCode();
        }

        public String toString() {
            return "PhotoMasterRequested(photoMaster=" + this.photoMaster + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$L, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$L;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "photoOrderRegistResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderRegistResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoOrderRegisterRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderRegistResponse photoOrderRegistResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoOrderRegisterRequested(PhotoOrderRegistResponse photoOrderRegistResponse) {
            super(null);
            C1346t.f(photoOrderRegistResponse, "photoOrderRegistResponse");
            this.photoOrderRegistResponse = photoOrderRegistResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderRegistResponse getPhotoOrderRegistResponse() {
            return this.photoOrderRegistResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoOrderRegisterRequested) && C1346t.a(this.photoOrderRegistResponse, ((PhotoOrderRegisterRequested) other).photoOrderRegistResponse);
        }

        public int hashCode() {
            return this.photoOrderRegistResponse.hashCode();
        }

        public String toString() {
            return "PhotoOrderRegisterRequested(photoOrderRegistResponse=" + this.photoOrderRegistResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$M, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/S$M;", "LA8/S;", "", "orderUniqueId", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoPendingPaymentGot extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String orderUniqueId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoPendingPaymentGot(String orderUniqueId) {
            super(null);
            C1346t.f(orderUniqueId, "orderUniqueId");
            this.orderUniqueId = orderUniqueId;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getOrderUniqueId() {
            return this.orderUniqueId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoPendingPaymentGot) && C1346t.a(this.orderUniqueId, ((PhotoPendingPaymentGot) other).orderUniqueId);
        }

        public int hashCode() {
            return this.orderUniqueId.hashCode();
        }

        public String toString() {
            return "PhotoPendingPaymentGot(orderUniqueId=" + this.orderUniqueId + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$N, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$N;", "LA8/S;", "LG7/v;", "response", "<init>", "(LG7/v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/v;", "()LG7/v;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoPurchaseInfoRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.v response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoPurchaseInfoRequested(G7.v response) {
            super(null);
            C1346t.f(response, "response");
            this.response = response;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.v getResponse() {
            return this.response;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PhotoPurchaseInfoRequested) && C1346t.a(this.response, ((PhotoPurchaseInfoRequested) other).response);
        }

        public int hashCode() {
            return this.response.hashCode();
        }

        public String toString() {
            return "PhotoPurchaseInfoRequested(response=" + this.response + ")";
        }
    }

    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$O;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class O extends S {
        public static final O a = new O();

        private O() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$P, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\b\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u001f\u0010\t\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"LA8/S$P;", "LA8/S;", "", "LS9/M;", "photos", "rideShotPhotos", "Ljava/lang/Exception;", "Lkotlin/Exception;", "requestPhotosException", "requestRideShotConfirmException", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Exception;Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "d", "c", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PhotoRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<PhotoItem> photos;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final List<PhotoItem> rideShotPhotos;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Exception requestPhotosException;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final Exception requestRideShotConfirmException;

        public /* synthetic */ PhotoRequested(List list, List list2, Exception exc, Exception exc2, int i, C1338k c1338k) {
            this(list, list2, (i & 4) != 0 ? null : exc, (i & 8) != 0 ? null : exc2);
        }

        public final List<PhotoItem> a() {
            return this.photos;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Exception getRequestPhotosException() {
            return this.requestPhotosException;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Exception getRequestRideShotConfirmException() {
            return this.requestRideShotConfirmException;
        }

        public final List<PhotoItem> d() {
            return this.rideShotPhotos;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PhotoRequested)) {
                return false;
            }
            PhotoRequested photoRequested = (PhotoRequested) other;
            return C1346t.a(this.photos, photoRequested.photos) && C1346t.a(this.rideShotPhotos, photoRequested.rideShotPhotos) && C1346t.a(this.requestPhotosException, photoRequested.requestPhotosException) && C1346t.a(this.requestRideShotConfirmException, photoRequested.requestRideShotConfirmException);
        }

        public int hashCode() {
            int iHashCode = ((this.photos.hashCode() * 31) + this.rideShotPhotos.hashCode()) * 31;
            Exception exc = this.requestPhotosException;
            int iHashCode2 = (iHashCode + (exc == null ? 0 : exc.hashCode())) * 31;
            Exception exc2 = this.requestRideShotConfirmException;
            return iHashCode2 + (exc2 != null ? exc2.hashCode() : 0);
        }

        public String toString() {
            return "PhotoRequested(photos=" + this.photos + ", rideShotPhotos=" + this.rideShotPhotos + ", requestPhotosException=" + this.requestPhotosException + ", requestRideShotConfirmException=" + this.requestRideShotConfirmException + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PhotoRequested(List<PhotoItem> photos, List<PhotoItem> rideShotPhotos, Exception exc, Exception exc2) {
            super(null);
            C1346t.f(photos, "photos");
            C1346t.f(rideShotPhotos, "rideShotPhotos");
            this.photos = photos;
            this.rideShotPhotos = rideShotPhotos;
            this.requestPhotosException = exc;
            this.requestRideShotConfirmException = exc2;
        }
    }

    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$Q;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Q extends S {
        public static final Q a = new Q();

        private Q() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$R, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/S$R;", "LA8/S;", "", "isRequired", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PurchasedPhotoDownloadRequired extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isRequired;

        public PurchasedPhotoDownloadRequired(boolean z) {
            super(null);
            this.isRequired = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsRequired() {
            return this.isRequired;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PurchasedPhotoDownloadRequired) && this.isRequired == ((PurchasedPhotoDownloadRequired) other).isRequired;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isRequired);
        }

        public String toString() {
            return "PurchasedPhotoDownloadRequired(isRequired=" + this.isRequired + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$S, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/S$S;", "LA8/S;", "Lza/q;", "LG7/t;", "", "determinedQrCodeData", "<init>", "(Lza/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lza/q;", "()Lza/q;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class QrCodeDetermined extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final p079za.q<G7.t, String> determinedQrCodeData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QrCodeDetermined(p079za.q<G7.t, String> determinedQrCodeData) {
            super(null);
            C1346t.f(determinedQrCodeData, "determinedQrCodeData");
            this.determinedQrCodeData = determinedQrCodeData;
        }

        public final p079za.q<G7.t, String> a() {
            return this.determinedQrCodeData;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof QrCodeDetermined) && C1346t.a(this.determinedQrCodeData, ((QrCodeDetermined) other).determinedQrCodeData);
        }

        public int hashCode() {
            return this.determinedQrCodeData.hashCode();
        }

        public String toString() {
            return "QrCodeDetermined(determinedQrCodeData=" + this.determinedQrCodeData + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$T, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/S$T;", "LA8/S;", "", "isReorder", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ReorderConfirmChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean isReorder;

        public ReorderConfirmChanged(boolean z) {
            super(null);
            this.isReorder = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getIsReorder() {
            return this.isReorder;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReorderConfirmChanged) && this.isReorder == ((ReorderConfirmChanged) other).isReorder;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isReorder);
        }

        public String toString() {
            return "ReorderConfirmChanged(isReorder=" + this.isReorder + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$U, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"LA8/S$U;", "LA8/S;", "", "ridePhotoNumber", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RestoreRideShotDecided extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String ridePhotoNumber;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RestoreRideShotDecided(String ridePhotoNumber) {
            super(null);
            C1346t.f(ridePhotoNumber, "ridePhotoNumber");
            this.ridePhotoNumber = ridePhotoNumber;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getRidePhotoNumber() {
            return this.ridePhotoNumber;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RestoreRideShotDecided) && C1346t.a(this.ridePhotoNumber, ((RestoreRideShotDecided) other).ridePhotoNumber);
        }

        public int hashCode() {
            return this.ridePhotoNumber.hashCode();
        }

        public String toString() {
            return "RestoreRideShotDecided(ridePhotoNumber=" + this.ridePhotoNumber + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$V, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$V;", "LA8/S;", "LG7/w;", "photoRideConfirm", "<init>", "(LG7/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/w;", "()LG7/w;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RideShotAutoRestorePhotos extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.w photoRideConfirm;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RideShotAutoRestorePhotos(G7.w photoRideConfirm) {
            super(null);
            C1346t.f(photoRideConfirm, "photoRideConfirm");
            this.photoRideConfirm = photoRideConfirm;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.w getPhotoRideConfirm() {
            return this.photoRideConfirm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RideShotAutoRestorePhotos) && C1346t.a(this.photoRideConfirm, ((RideShotAutoRestorePhotos) other).photoRideConfirm);
        }

        public int hashCode() {
            return this.photoRideConfirm.hashCode();
        }

        public String toString() {
            return "RideShotAutoRestorePhotos(photoRideConfirm=" + this.photoRideConfirm + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$W, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$W;", "LA8/S;", "LG7/w;", "photo", "<init>", "(LG7/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/w;", "()LG7/w;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RideShotConfirmed extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.w photo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RideShotConfirmed(G7.w photo) {
            super(null);
            C1346t.f(photo, "photo");
            this.photo = photo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.w getPhoto() {
            return this.photo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RideShotConfirmed) && C1346t.a(this.photo, ((RideShotConfirmed) other).photo);
        }

        public int hashCode() {
            return this.photo.hashCode();
        }

        public String toString() {
            return "RideShotConfirmed(photo=" + this.photo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$X, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"LA8/S$X;", "LA8/S;", "LS9/M;", "photo", "", "isOk", "LG7/x;", "response", "<init>", "(LS9/M;ZLG7/x;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LS9/M;", "()LS9/M;", "b", "Z", "c", "()Z", "LG7/x;", "()LG7/x;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class RideShotDecided extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoItem photo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean isOk;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final G7.x response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RideShotDecided(PhotoItem photo, boolean z, G7.x response) {
            super(null);
            C1346t.f(photo, "photo");
            C1346t.f(response, "response");
            this.photo = photo;
            this.isOk = z;
            this.response = response;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoItem getPhoto() {
            return this.photo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final G7.x getResponse() {
            return this.response;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIsOk() {
            return this.isOk;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RideShotDecided)) {
                return false;
            }
            RideShotDecided rideShotDecided = (RideShotDecided) other;
            return C1346t.a(this.photo, rideShotDecided.photo) && this.isOk == rideShotDecided.isOk && C1346t.a(this.response, rideShotDecided.response);
        }

        public int hashCode() {
            return (((this.photo.hashCode() * 31) + Boolean.hashCode(this.isOk)) * 31) + this.response.hashCode();
        }

        public String toString() {
            return "RideShotDecided(photo=" + this.photo + ", isOk=" + this.isOk + ", response=" + this.response + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$Y, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$Y;", "LA8/S;", "LS9/Q0;", "thumbnailType", "<init>", "(LS9/Q0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS9/Q0;", "()LS9/Q0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ThumbnailTypeChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final Q0 thumbnailType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThumbnailTypeChanged(Q0 thumbnailType) {
            super(null);
            C1346t.f(thumbnailType, "thumbnailType");
            this.thumbnailType = thumbnailType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Q0 getThumbnailType() {
            return this.thumbnailType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThumbnailTypeChanged) && this.thumbnailType == ((ThumbnailTypeChanged) other).thumbnailType;
        }

        public int hashCode() {
            return this.thumbnailType.hashCode();
        }

        public String toString() {
            return "ThumbnailTypeChanged(thumbnailType=" + this.thumbnailType + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$Z, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/S$Z;", "LA8/S;", "LG7/O;", "userInfo", "Lf8/i;", "addressInfo", "<init>", "(LG7/O;Lf8/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/O;", "b", "()LG7/O;", "Lf8/i;", "()Lf8/i;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class UserInfoRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.O userInfo;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final f8.i addressInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UserInfoRequested(G7.O userInfo, f8.i addressInfo) {
            super(null);
            C1346t.f(userInfo, "userInfo");
            C1346t.f(addressInfo, "addressInfo");
            this.userInfo = userInfo;
            this.addressInfo = addressInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final f8.i getAddressInfo() {
            return this.addressInfo;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final G7.O getUserInfo() {
            return this.userInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfoRequested)) {
                return false;
            }
            UserInfoRequested userInfoRequested = (UserInfoRequested) other;
            return C1346t.a(this.userInfo, userInfoRequested.userInfo) && C1346t.a(this.addressInfo, userInfoRequested.addressInfo);
        }

        public int hashCode() {
            return (this.userInfo.hashCode() * 31) + this.addressInfo.hashCode();
        }

        public String toString() {
            return "UserInfoRequested(userInfo=" + this.userInfo + ", addressInfo=" + this.addressInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$a, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$a;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "addressResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoAddressResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AddressRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoAddressResponse addressResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddressRequested(PhotoAddressResponse addressResponse) {
            super(null);
            C1346t.f(addressResponse, "addressResponse");
            this.addressResponse = addressResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoAddressResponse getAddressResponse() {
            return this.addressResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AddressRequested) && C1346t.a(this.addressResponse, ((AddressRequested) other).addressResponse);
        }

        public int hashCode() {
            return this.addressResponse.hashCode();
        }

        public String toString() {
            return "AddressRequested(addressResponse=" + this.addressResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$b, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$b;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "orderAuthorizeResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderAuthorizeResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class AuthorizeRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderAuthorizeResponse orderAuthorizeResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AuthorizeRequested(PhotoOrderAuthorizeResponse orderAuthorizeResponse) {
            super(null);
            C1346t.f(orderAuthorizeResponse, "orderAuthorizeResponse");
            this.orderAuthorizeResponse = orderAuthorizeResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderAuthorizeResponse getOrderAuthorizeResponse() {
            return this.orderAuthorizeResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AuthorizeRequested) && C1346t.a(this.orderAuthorizeResponse, ((AuthorizeRequested) other).orderAuthorizeResponse);
        }

        public int hashCode() {
            return this.orderAuthorizeResponse.hashCode();
        }

        public String toString() {
            return "AuthorizeRequested(orderAuthorizeResponse=" + this.orderAuthorizeResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$c;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0232c extends S {
        public static final C0232c a = new C0232c();

        private C0232c() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$d, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"LA8/S$d;", "LA8/S;", "", "addValue", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CdProductSetAdded extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int addValue;

        public CdProductSetAdded(int i) {
            super(null);
            this.addValue = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAddValue() {
            return this.addValue;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CdProductSetAdded) && this.addValue == ((CdProductSetAdded) other).addValue;
        }

        public int hashCode() {
            return Integer.hashCode(this.addValue);
        }

        public String toString() {
            return "CdProductSetAdded(addValue=" + this.addValue + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$e, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"LA8/S$e;", "LA8/S;", "", "quantity", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CdProductSetChanged extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final int quantity;

        public CdProductSetChanged(int i) {
            super(null);
            this.quantity = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getQuantity() {
            return this.quantity;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CdProductSetChanged) && this.quantity == ((CdProductSetChanged) other).quantity;
        }

        public int hashCode() {
            return Integer.hashCode(this.quantity);
        }

        public String toString() {
            return "CdProductSetChanged(quantity=" + this.quantity + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$f, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$f;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "orderCheckoutAuthorizeResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutAuthorizeResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CheckoutAuthorizedRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderCheckoutAuthorizeResponse orderCheckoutAuthorizeResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutAuthorizedRequested(PhotoOrderCheckoutAuthorizeResponse orderCheckoutAuthorizeResponse) {
            super(null);
            C1346t.f(orderCheckoutAuthorizeResponse, "orderCheckoutAuthorizeResponse");
            this.orderCheckoutAuthorizeResponse = orderCheckoutAuthorizeResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderCheckoutAuthorizeResponse getOrderCheckoutAuthorizeResponse() {
            return this.orderCheckoutAuthorizeResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckoutAuthorizedRequested) && C1346t.a(this.orderCheckoutAuthorizeResponse, ((CheckoutAuthorizedRequested) other).orderCheckoutAuthorizeResponse);
        }

        public int hashCode() {
            return this.orderCheckoutAuthorizeResponse.hashCode();
        }

        public String toString() {
            return "CheckoutAuthorizedRequested(orderCheckoutAuthorizeResponse=" + this.orderCheckoutAuthorizeResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$g, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$g;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "orderCheckoutResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CheckoutRequestedForCD extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderCheckoutResponse orderCheckoutResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutRequestedForCD(PhotoOrderCheckoutResponse orderCheckoutResponse) {
            super(null);
            C1346t.f(orderCheckoutResponse, "orderCheckoutResponse");
            this.orderCheckoutResponse = orderCheckoutResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderCheckoutResponse getOrderCheckoutResponse() {
            return this.orderCheckoutResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckoutRequestedForCD) && C1346t.a(this.orderCheckoutResponse, ((CheckoutRequestedForCD) other).orderCheckoutResponse);
        }

        public int hashCode() {
            return this.orderCheckoutResponse.hashCode();
        }

        public String toString() {
            return "CheckoutRequestedForCD(orderCheckoutResponse=" + this.orderCheckoutResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$h, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, d2 = {"LA8/S$h;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "orderCheckoutResponse", "", "purchaseToken", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderCheckoutResponse;", "b", "Ljava/lang/String;", "getPurchaseToken", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CheckoutRequestedForDL extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderCheckoutResponse orderCheckoutResponse;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final String purchaseToken;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckoutRequestedForDL(PhotoOrderCheckoutResponse orderCheckoutResponse, String purchaseToken) {
            super(null);
            C1346t.f(orderCheckoutResponse, "orderCheckoutResponse");
            C1346t.f(purchaseToken, "purchaseToken");
            this.orderCheckoutResponse = orderCheckoutResponse;
            this.purchaseToken = purchaseToken;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderCheckoutResponse getOrderCheckoutResponse() {
            return this.orderCheckoutResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckoutRequestedForDL)) {
                return false;
            }
            CheckoutRequestedForDL checkoutRequestedForDL = (CheckoutRequestedForDL) other;
            return C1346t.a(this.orderCheckoutResponse, checkoutRequestedForDL.orderCheckoutResponse) && C1346t.a(this.purchaseToken, checkoutRequestedForDL.purchaseToken);
        }

        public int hashCode() {
            return (this.orderCheckoutResponse.hashCode() * 31) + this.purchaseToken.hashCode();
        }

        public String toString() {
            return "CheckoutRequestedForDL(orderCheckoutResponse=" + this.orderCheckoutResponse + ", purchaseToken=" + this.purchaseToken + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$i;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0238i extends S {
        public static final C0238i a = new C0238i();

        private C0238i() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$j;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0239j extends S {
        public static final C0239j a = new C0239j();

        private C0239j() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$k, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$k;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "convenienceStore", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentConvenienceStore;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class ConvenienceStoreSelected extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoPaymentConvenienceStore convenienceStore;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ConvenienceStoreSelected(PhotoPaymentConvenienceStore convenienceStore) {
            super(null);
            C1346t.f(convenienceStore, "convenienceStore");
            this.convenienceStore = convenienceStore;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoPaymentConvenienceStore getConvenienceStore() {
            return this.convenienceStore;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConvenienceStoreSelected) && C1346t.a(this.convenienceStore, ((ConvenienceStoreSelected) other).convenienceStore);
        }

        public int hashCode() {
            return this.convenienceStore.hashCode();
        }

        public String toString() {
            return "ConvenienceStoreSelected(convenienceStore=" + this.convenienceStore + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$l, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"LA8/S$l;", "LA8/S;", "", "entered", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CreditCardEmailEntered extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final boolean entered;

        public CreditCardEmailEntered(boolean z) {
            super(null);
            this.entered = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEntered() {
            return this.entered;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreditCardEmailEntered) && this.entered == ((CreditCardEmailEntered) other).entered;
        }

        public int hashCode() {
            return Boolean.hashCode(this.entered);
        }

        public String toString() {
            return "CreditCardEmailEntered(entered=" + this.entered + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$m, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$m;", "LA8/S;", "LG7/c;", "getCreditCardEmailResponse", "<init>", "(LG7/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LG7/c;", "()LG7/c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CreditCardEmailRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final G7.c getCreditCardEmailResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreditCardEmailRequested(G7.c getCreditCardEmailResponse) {
            super(null);
            C1346t.f(getCreditCardEmailResponse, "getCreditCardEmailResponse");
            this.getCreditCardEmailResponse = getCreditCardEmailResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final G7.c getGetCreditCardEmailResponse() {
            return this.getCreditCardEmailResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreditCardEmailRequested) && C1346t.a(this.getCreditCardEmailResponse, ((CreditCardEmailRequested) other).getCreditCardEmailResponse);
        }

        public int hashCode() {
            return this.getCreditCardEmailResponse.hashCode();
        }

        public String toString() {
            return "CreditCardEmailRequested(getCreditCardEmailResponse=" + this.getCreditCardEmailResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$n, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$n;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "creditCard", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/CreditCardResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class CreditCardRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final CreditCardResponse creditCard;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CreditCardRequested(CreditCardResponse creditCard) {
            super(null);
            C1346t.f(creditCard, "creditCard");
            this.creditCard = creditCard;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final CreditCardResponse getCreditCard() {
            return this.creditCard;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CreditCardRequested) && C1346t.a(this.creditCard, ((CreditCardRequested) other).creditCard);
        }

        public int hashCode() {
            return this.creditCard.hashCode();
        }

        public String toString() {
            return "CreditCardRequested(creditCard=" + this.creditCard + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$o, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$o;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "deliveryTimeBand", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoDeliveryTimeBand;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class DeliveryTimeBandSelected extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoDeliveryTimeBand deliveryTimeBand;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeliveryTimeBandSelected(PhotoDeliveryTimeBand deliveryTimeBand) {
            super(null);
            C1346t.f(deliveryTimeBand, "deliveryTimeBand");
            this.deliveryTimeBand = deliveryTimeBand;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoDeliveryTimeBand getDeliveryTimeBand() {
            return this.deliveryTimeBand;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DeliveryTimeBandSelected) && C1346t.a(this.deliveryTimeBand, ((DeliveryTimeBandSelected) other).deliveryTimeBand);
        }

        public int hashCode() {
            return this.deliveryTimeBand.hashCode();
        }

        public String toString() {
            return "DeliveryTimeBandSelected(deliveryTimeBand=" + this.deliveryTimeBand + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$p;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0245p extends S {
        public static final C0245p a = new C0245p();

        private C0245p() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$q, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"LA8/S$q;", "LA8/S;", "", "LS9/M;", "downloadPhotoList", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class DownloadPhotoListSet extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final List<PhotoItem> downloadPhotoList;

        public DownloadPhotoListSet(List<PhotoItem> list) {
            super(null);
            this.downloadPhotoList = list;
        }

        public final List<PhotoItem> a() {
            return this.downloadPhotoList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DownloadPhotoListSet) && C1346t.a(this.downloadPhotoList, ((DownloadPhotoListSet) other).downloadPhotoList);
        }

        public int hashCode() {
            List<PhotoItem> list = this.downloadPhotoList;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "DownloadPhotoListSet(downloadPhotoList=" + this.downloadPhotoList + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$r;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0247r extends S {
        public static final C0247r a = new C0247r();

        private C0247r() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$s, reason: from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$s;", "LA8/S;", "Lf8/i;", "addressInfo", "<init>", "(Lf8/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lf8/i;", "()Lf8/i;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class InstantAddressInfoApplied extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final f8.i addressInfo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InstantAddressInfoApplied(f8.i addressInfo) {
            super(null);
            C1346t.f(addressInfo, "addressInfo");
            this.addressInfo = addressInfo;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final f8.i getAddressInfo() {
            return this.addressInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof InstantAddressInfoApplied) && C1346t.a(this.addressInfo, ((InstantAddressInfoApplied) other).addressInfo);
        }

        public int hashCode() {
            return this.addressInfo.hashCode();
        }

        public String toString() {
            return "InstantAddressInfoApplied(addressInfo=" + this.addressInfo + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$t;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0248t extends S {
        public static final C0248t a = new C0248t();

        private C0248t() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$u, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$u;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "photoOrderResponse", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "()Ljp/tokyodisneyresort/portalapp/domain/apis/responses/PhotoOrderResponse;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OrderHistoryRequested extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderResponse photoOrderResponse;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderHistoryRequested(PhotoOrderResponse photoOrderResponse) {
            super(null);
            C1346t.f(photoOrderResponse, "photoOrderResponse");
            this.photoOrderResponse = photoOrderResponse;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderResponse getPhotoOrderResponse() {
            return this.photoOrderResponse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderHistoryRequested) && C1346t.a(this.photoOrderResponse, ((OrderHistoryRequested) other).photoOrderResponse);
        }

        public int hashCode() {
            return this.photoOrderResponse.hashCode();
        }

        public String toString() {
            return "OrderHistoryRequested(photoOrderResponse=" + this.photoOrderResponse + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$v, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$v;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "photoOrderHistory", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoOrderHistory;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OrderHistorySelected extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderHistory photoOrderHistory;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderHistorySelected(PhotoOrderHistory photoOrderHistory) {
            super(null);
            C1346t.f(photoOrderHistory, "photoOrderHistory");
            this.photoOrderHistory = photoOrderHistory;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderHistory getPhotoOrderHistory() {
            return this.photoOrderHistory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderHistorySelected) && C1346t.a(this.photoOrderHistory, ((OrderHistorySelected) other).photoOrderHistory);
        }

        public int hashCode() {
            return this.photoOrderHistory.hashCode();
        }

        public String toString() {
            return "OrderHistorySelected(photoOrderHistory=" + this.photoOrderHistory + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$w, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$w;", "LA8/S;", "LS9/S0;", "orderPaymentInformation", "<init>", "(LS9/S0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS9/S0;", "()LS9/S0;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class OrderPaymentInformationStored extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoOrderPaymentInformation orderPaymentInformation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OrderPaymentInformationStored(PhotoOrderPaymentInformation orderPaymentInformation) {
            super(null);
            C1346t.f(orderPaymentInformation, "orderPaymentInformation");
            this.orderPaymentInformation = orderPaymentInformation;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoOrderPaymentInformation getOrderPaymentInformation() {
            return this.orderPaymentInformation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrderPaymentInformationStored) && C1346t.a(this.orderPaymentInformation, ((OrderPaymentInformationStored) other).orderPaymentInformation);
        }

        public int hashCode() {
            return this.orderPaymentInformation.hashCode();
        }

        public String toString() {
            return "OrderPaymentInformationStored(orderPaymentInformation=" + this.orderPaymentInformation + ")";
        }
    }

    /* JADX INFO: renamed from: A8.S$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$x;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0252x extends S {
        public static final C0252x a = new C0252x();

        private C0252x() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/S$y;", "LA8/S;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0253y extends S {
        public static final C0253y a = new C0253y();

        private C0253y() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.S$z, reason: case insensitive filesystem and from toString */
    /* JADX INFO: compiled from: PhotoListScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/S$z;", "LA8/S;", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "paymentMethod", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PhotoPaymentMethodEnum;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PaymentMethodSelected extends S {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PhotoPaymentMethodEnum paymentMethod;

        public PaymentMethodSelected(PhotoPaymentMethodEnum photoPaymentMethodEnum) {
            super(null);
            this.paymentMethod = photoPaymentMethodEnum;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final PhotoPaymentMethodEnum getPaymentMethod() {
            return this.paymentMethod;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentMethodSelected) && this.paymentMethod == ((PaymentMethodSelected) other).paymentMethod;
        }

        public int hashCode() {
            PhotoPaymentMethodEnum photoPaymentMethodEnum = this.paymentMethod;
            if (photoPaymentMethodEnum == null) {
                return 0;
            }
            return photoPaymentMethodEnum.hashCode();
        }

        public String toString() {
            return "PaymentMethodSelected(paymentMethod=" + this.paymentMethod + ")";
        }
    }

    public /* synthetic */ S(C1338k c1338k) {
        this();
    }

    private S() {
    }
}
