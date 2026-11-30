package ay;

import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeAssignableGuestsInfo;
import com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig;
import com.disney.wdpro.hawkeye.ui.link.assignAdmission.HawkeyeAssignAdmissionActivity;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lay/b;", "", "Lay/b$a;", "destination", "", "a", "(Lay/b$a;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface b {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lay/b$a;", "", "<init>", "()V", "g", "c", "e", "b", "a", "f", "d", "h", "Lay/b$a$a;", "Lay/b$a$b;", "Lay/b$a$c;", "Lay/b$a$d;", "Lay/b$a$e;", "Lay/b$a$f;", "Lay/b$a$g;", "Lay/b$a$h;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: ay.b$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lay/b$a$a;", "Lay/b$a;", "", "swid", hy.c.PRODUCT_ID, "vid", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "flowType", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "assignableGuests", "currentlyAssignedGuestAdmissionId", "", "shouldSkipToCompletionPage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "d", "g", "Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "c", "()Lcom/disney/wdpro/hawkeye/ui/link/assignAdmission/HawkeyeAssignAdmissionActivity$b;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "a", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "b", "Z", "e", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AssignAdmission extends a {
            public static final int $stable = 8;

            @Nullable
            private final HawkeyeAssignableGuestsInfo assignableGuests;

            @Nullable
            private final String currentlyAssignedGuestAdmissionId;

            @NotNull
            private final HawkeyeAssignAdmissionActivity.b flowType;

            @NotNull
            private final String productId;
            private final boolean shouldSkipToCompletionPage;

            @NotNull
            private final String swid;

            @NotNull
            private final String vid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssignAdmission(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull HawkeyeAssignAdmissionActivity.b bVar, @Nullable HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo, @Nullable String str4, boolean z) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "swid");
                Intrinsics.checkNotNullParameter(str2, hy.c.PRODUCT_ID);
                Intrinsics.checkNotNullParameter(str3, "vid");
                Intrinsics.checkNotNullParameter(bVar, "flowType");
                this.swid = str;
                this.productId = str2;
                this.vid = str3;
                this.flowType = bVar;
                this.assignableGuests = hawkeyeAssignableGuestsInfo;
                this.currentlyAssignedGuestAdmissionId = str4;
                this.shouldSkipToCompletionPage = z;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeAssignableGuestsInfo getAssignableGuests() {
                return this.assignableGuests;
            }

            @Nullable
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getCurrentlyAssignedGuestAdmissionId() {
                return this.currentlyAssignedGuestAdmissionId;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final HawkeyeAssignAdmissionActivity.b getFlowType() {
                return this.flowType;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getShouldSkipToCompletionPage() {
                return this.shouldSkipToCompletionPage;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AssignAdmission)) {
                    return false;
                }
                AssignAdmission assignAdmission = (AssignAdmission) other;
                return Intrinsics.areEqual(this.swid, assignAdmission.swid) && Intrinsics.areEqual(this.productId, assignAdmission.productId) && Intrinsics.areEqual(this.vid, assignAdmission.vid) && this.flowType == assignAdmission.flowType && Intrinsics.areEqual(this.assignableGuests, assignAdmission.assignableGuests) && Intrinsics.areEqual(this.currentlyAssignedGuestAdmissionId, assignAdmission.currentlyAssignedGuestAdmissionId) && this.shouldSkipToCompletionPage == assignAdmission.shouldSkipToCompletionPage;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final String getSwid() {
                return this.swid;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getVid() {
                return this.vid;
            }

            public int hashCode() {
                int iHashCode = ((((((this.swid.hashCode() * 31) + this.productId.hashCode()) * 31) + this.vid.hashCode()) * 31) + this.flowType.hashCode()) * 31;
                HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = this.assignableGuests;
                int iHashCode2 = (iHashCode + (hawkeyeAssignableGuestsInfo == null ? 0 : hawkeyeAssignableGuestsInfo.hashCode())) * 31;
                String str = this.currentlyAssignedGuestAdmissionId;
                return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.shouldSkipToCompletionPage);
            }

            @NotNull
            public String toString() {
                return "AssignAdmission(swid=" + this.swid + ", productId=" + this.productId + ", vid=" + this.vid + ", flowType=" + this.flowType + ", assignableGuests=" + this.assignableGuests + ", currentlyAssignedGuestAdmissionId=" + this.currentlyAssignedGuestAdmissionId + ", shouldSkipToCompletionPage=" + this.shouldSkipToCompletionPage + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$b, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lay/b$a$b;", "Lay/b$a;", "", "swid", "deviceVid", "displayDeviceVid", hy.c.PRODUCT_ID, hy.c.MEDIA_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "a", "b", "c", "getMediaType", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class AssignGuest extends a {
            public static final int $stable = 0;

            @NotNull
            private final String deviceVid;

            @NotNull
            private final String displayDeviceVid;

            @NotNull
            private final String mediaType;

            @NotNull
            private final String productId;

            @NotNull
            private final String swid;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AssignGuest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "swid");
                Intrinsics.checkNotNullParameter(str2, "deviceVid");
                Intrinsics.checkNotNullParameter(str3, "displayDeviceVid");
                Intrinsics.checkNotNullParameter(str4, hy.c.PRODUCT_ID);
                Intrinsics.checkNotNullParameter(str5, hy.c.MEDIA_TYPE);
                this.swid = str;
                this.deviceVid = str2;
                this.displayDeviceVid = str3;
                this.productId = str4;
                this.mediaType = str5;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getDeviceVid() {
                return this.deviceVid;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getDisplayDeviceVid() {
                return this.displayDeviceVid;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getSwid() {
                return this.swid;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AssignGuest)) {
                    return false;
                }
                AssignGuest assignGuest = (AssignGuest) other;
                return Intrinsics.areEqual(this.swid, assignGuest.swid) && Intrinsics.areEqual(this.deviceVid, assignGuest.deviceVid) && Intrinsics.areEqual(this.displayDeviceVid, assignGuest.displayDeviceVid) && Intrinsics.areEqual(this.productId, assignGuest.productId) && Intrinsics.areEqual(this.mediaType, assignGuest.mediaType);
            }

            public int hashCode() {
                return (((((((this.swid.hashCode() * 31) + this.deviceVid.hashCode()) * 31) + this.displayDeviceVid.hashCode()) * 31) + this.productId.hashCode()) * 31) + this.mediaType.hashCode();
            }

            @NotNull
            public String toString() {
                return "AssignGuest(swid=" + this.swid + ", deviceVid=" + this.deviceVid + ", displayDeviceVid=" + this.displayDeviceVid + ", productId=" + this.productId + ", mediaType=" + this.mediaType + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$c, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b$\u0010\u0011R\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b&\u0010\u001e¨\u0006'"}, d2 = {"Lay/b$a$c;", "Lay/b$a;", "", hy.c.GUEST_ID, "mediaId", "", "skippedToCompletion", "skippedPairing", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", "launchedFromManageMedia", hy.c.PRODUCT_ID, "isPrimary", "isMediaUpdated", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/support/assets/MAAssetType;ZLjava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "d", "Z", "g", "()Z", "f", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "e", "i", "h", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Confirmation extends a {
            public static final int $stable = 8;

            @Nullable
            private final MAAssetType asset;

            @NotNull
            private final String guestId;
            private final boolean isMediaUpdated;
            private final boolean isPrimary;
            private final boolean launchedFromManageMedia;

            @NotNull
            private final String mediaId;

            @NotNull
            private final String productId;
            private final boolean skippedPairing;
            private final boolean skippedToCompletion;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Confirmation(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @Nullable MAAssetType mAAssetType, boolean z3, @NotNull String str3, boolean z4, boolean z5) {
                super(null);
                Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
                Intrinsics.checkNotNullParameter(str2, "mediaId");
                Intrinsics.checkNotNullParameter(str3, hy.c.PRODUCT_ID);
                this.guestId = str;
                this.mediaId = str2;
                this.skippedToCompletion = z;
                this.skippedPairing = z2;
                this.asset = mAAssetType;
                this.launchedFromManageMedia = z3;
                this.productId = str3;
                this.isPrimary = z4;
                this.isMediaUpdated = z5;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MAAssetType getAsset() {
                return this.asset;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getGuestId() {
                return this.guestId;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getLaunchedFromManageMedia() {
                return this.launchedFromManageMedia;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getMediaId() {
                return this.mediaId;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Confirmation)) {
                    return false;
                }
                Confirmation confirmation = (Confirmation) other;
                return Intrinsics.areEqual(this.guestId, confirmation.guestId) && Intrinsics.areEqual(this.mediaId, confirmation.mediaId) && this.skippedToCompletion == confirmation.skippedToCompletion && this.skippedPairing == confirmation.skippedPairing && Intrinsics.areEqual(this.asset, confirmation.asset) && this.launchedFromManageMedia == confirmation.launchedFromManageMedia && Intrinsics.areEqual(this.productId, confirmation.productId) && this.isPrimary == confirmation.isPrimary && this.isMediaUpdated == confirmation.isMediaUpdated;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getSkippedPairing() {
                return this.skippedPairing;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final boolean getSkippedToCompletion() {
                return this.skippedToCompletion;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final boolean getIsMediaUpdated() {
                return this.isMediaUpdated;
            }

            public int hashCode() {
                int iHashCode = ((((((this.guestId.hashCode() * 31) + this.mediaId.hashCode()) * 31) + Boolean.hashCode(this.skippedToCompletion)) * 31) + Boolean.hashCode(this.skippedPairing)) * 31;
                MAAssetType mAAssetType = this.asset;
                return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + this.productId.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + Boolean.hashCode(this.isMediaUpdated);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final boolean getIsPrimary() {
                return this.isPrimary;
            }

            @NotNull
            public String toString() {
                return "Confirmation(guestId=" + this.guestId + ", mediaId=" + this.mediaId + ", skippedToCompletion=" + this.skippedToCompletion + ", skippedPairing=" + this.skippedPairing + ", asset=" + this.asset + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", productId=" + this.productId + ", isPrimary=" + this.isPrimary + ", isMediaUpdated=" + this.isMediaUpdated + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$d, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lay/b$a$d;", "Lay/b$a;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "entry", "<init>", "(Lcom/disney/wdpro/aligator/NavigationEntry;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/aligator/NavigationEntry;", "a", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class MagicBandAndOtherMediaLinking extends a {
            public static final int $stable = 8;

            @NotNull
            private final NavigationEntry<?> entry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MagicBandAndOtherMediaLinking(@NotNull NavigationEntry<?> navigationEntry) {
                super(null);
                Intrinsics.checkNotNullParameter(navigationEntry, "entry");
                this.entry = navigationEntry;
            }

            @NotNull
            public final NavigationEntry<?> a() {
                return this.entry;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof MagicBandAndOtherMediaLinking) && Intrinsics.areEqual(this.entry, ((MagicBandAndOtherMediaLinking) other).entry);
            }

            public int hashCode() {
                return this.entry.hashCode();
            }

            @NotNull
            public String toString() {
                return "MagicBandAndOtherMediaLinking(entry=" + this.entry + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$e, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0012"}, d2 = {"Lay/b$a$e;", "Lay/b$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", hy.c.GUEST_ID, "Ljava/lang/String;", "getGuestId", "mediaId", "getMediaId", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ManageMedia extends a {
            public static final int $stable = 0;

            @NotNull
            private final String guestId;

            @NotNull
            private final String mediaId;

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ManageMedia)) {
                    return false;
                }
                ManageMedia manageMedia = (ManageMedia) other;
                return Intrinsics.areEqual(this.guestId, manageMedia.guestId) && Intrinsics.areEqual(this.mediaId, manageMedia.mediaId);
            }

            public int hashCode() {
                return (this.guestId.hashCode() * 31) + this.mediaId.hashCode();
            }

            @NotNull
            public String toString() {
                return "ManageMedia(guestId=" + this.guestId + ", mediaId=" + this.mediaId + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$g, reason: from toString */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\u0011\u0010\u0004¨\u0006\u0012"}, d2 = {"Lay/b$a$g;", "Lay/b$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", hy.c.GUEST_ID, "Ljava/lang/String;", "getGuestId", "deviceAddress", "getDeviceAddress", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Pairing extends a {
            public static final int $stable = 0;

            @NotNull
            private final String deviceAddress;

            @NotNull
            private final String guestId;

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Pairing)) {
                    return false;
                }
                Pairing pairing = (Pairing) other;
                return Intrinsics.areEqual(this.guestId, pairing.guestId) && Intrinsics.areEqual(this.deviceAddress, pairing.deviceAddress);
            }

            public int hashCode() {
                return (this.guestId.hashCode() * 31) + this.deviceAddress.hashCode();
            }

            @NotNull
            public String toString() {
                return "Pairing(guestId=" + this.guestId + ", deviceAddress=" + this.deviceAddress + ")";
            }
        }

        /* JADX INFO: renamed from: ay.b$a$h, reason: from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lay/b$a$h;", "Lay/b$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "updateScreenParams", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class SoftwareUpdate extends a {
            public static final int $stable = 0;

            @NotNull
            private final HawkeyeOtaUpdateScreenConfig updateScreenParams;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SoftwareUpdate(@NotNull HawkeyeOtaUpdateScreenConfig hawkeyeOtaUpdateScreenConfig) {
                super(null);
                Intrinsics.checkNotNullParameter(hawkeyeOtaUpdateScreenConfig, "updateScreenParams");
                this.updateScreenParams = hawkeyeOtaUpdateScreenConfig;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final HawkeyeOtaUpdateScreenConfig getUpdateScreenParams() {
                return this.updateScreenParams;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof SoftwareUpdate) && Intrinsics.areEqual(this.updateScreenParams, ((SoftwareUpdate) other).updateScreenParams);
            }

            public int hashCode() {
                return this.updateScreenParams.hashCode();
            }

            @NotNull
            public String toString() {
                return "SoftwareUpdate(updateScreenParams=" + this.updateScreenParams + ")";
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }

        /* JADX INFO: renamed from: ay.b$a$f, reason: from toString */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b!\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b%\u0010$R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, d2 = {"Lay/b$a$f;", "Lay/b$a;", "", hy.c.GUEST_ID, hy.c.PRODUCT_ID, "deviceVid", "displayDeviceVid", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "asset", hy.c.MEDIA_TYPE, "", "launchedFromManageMedia", "isPrimary", "comingFromAssignAdmission", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "h", "c", "d", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "g", "Z", "f", "()Z", "i", "b", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class PairMbp extends a {
            public static final int $stable = 8;

            @Nullable
            private final MAAssetType asset;
            private final boolean comingFromAssignAdmission;

            @NotNull
            private final String deviceVid;

            @NotNull
            private final String displayDeviceVid;

            @NotNull
            private final String guestId;
            private final boolean isPrimary;
            private final boolean launchedFromManageMedia;

            @NotNull
            private final String mediaType;

            @NotNull
            private final String productId;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PairMbp(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable MAAssetType mAAssetType, @NotNull String str5, boolean z, boolean z2, boolean z3) {
                super(null);
                Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
                Intrinsics.checkNotNullParameter(str2, hy.c.PRODUCT_ID);
                Intrinsics.checkNotNullParameter(str3, "deviceVid");
                Intrinsics.checkNotNullParameter(str4, "displayDeviceVid");
                Intrinsics.checkNotNullParameter(str5, hy.c.MEDIA_TYPE);
                this.guestId = str;
                this.productId = str2;
                this.deviceVid = str3;
                this.displayDeviceVid = str4;
                this.asset = mAAssetType;
                this.mediaType = str5;
                this.launchedFromManageMedia = z;
                this.isPrimary = z2;
                this.comingFromAssignAdmission = z3;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: from getter */
            public final MAAssetType getAsset() {
                return this.asset;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final boolean getComingFromAssignAdmission() {
                return this.comingFromAssignAdmission;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getDeviceVid() {
                return this.deviceVid;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getDisplayDeviceVid() {
                return this.displayDeviceVid;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getGuestId() {
                return this.guestId;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PairMbp)) {
                    return false;
                }
                PairMbp pairMbp = (PairMbp) other;
                return Intrinsics.areEqual(this.guestId, pairMbp.guestId) && Intrinsics.areEqual(this.productId, pairMbp.productId) && Intrinsics.areEqual(this.deviceVid, pairMbp.deviceVid) && Intrinsics.areEqual(this.displayDeviceVid, pairMbp.displayDeviceVid) && Intrinsics.areEqual(this.asset, pairMbp.asset) && Intrinsics.areEqual(this.mediaType, pairMbp.mediaType) && this.launchedFromManageMedia == pairMbp.launchedFromManageMedia && this.isPrimary == pairMbp.isPrimary && this.comingFromAssignAdmission == pairMbp.comingFromAssignAdmission;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final boolean getLaunchedFromManageMedia() {
                return this.launchedFromManageMedia;
            }

            @NotNull
            /* JADX INFO: renamed from: g, reason: from getter */
            public final String getMediaType() {
                return this.mediaType;
            }

            @NotNull
            /* JADX INFO: renamed from: h, reason: from getter */
            public final String getProductId() {
                return this.productId;
            }

            public int hashCode() {
                int iHashCode = ((((((this.guestId.hashCode() * 31) + this.productId.hashCode()) * 31) + this.deviceVid.hashCode()) * 31) + this.displayDeviceVid.hashCode()) * 31;
                MAAssetType mAAssetType = this.asset;
                return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.mediaType.hashCode()) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + Boolean.hashCode(this.comingFromAssignAdmission);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final boolean getIsPrimary() {
                return this.isPrimary;
            }

            @NotNull
            public String toString() {
                return "PairMbp(guestId=" + this.guestId + ", productId=" + this.productId + ", deviceVid=" + this.deviceVid + ", displayDeviceVid=" + this.displayDeviceVid + ", asset=" + this.asset + ", mediaType=" + this.mediaType + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", isPrimary=" + this.isPrimary + ", comingFromAssignAdmission=" + this.comingFromAssignAdmission + ")";
            }

            public /* synthetic */ PairMbp(String str, String str2, String str3, String str4, MAAssetType mAAssetType, String str5, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, str3, str4, mAAssetType, str5, (i & 64) != 0 ? false : z, z2, (i & 256) != 0 ? false : z3);
            }
        }
    }

    void a(@NotNull a destination);
}
