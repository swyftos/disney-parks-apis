package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;", "", "<init>", "()V", "a", "b", "c", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class y {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$a;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;", "<init>", "()V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends y {
        public static final int $stable = 0;

        @NotNull
        public static final a INSTANCE = new a();

        private a() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.y$b, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\f\u0010\u001e\u001a\u0004\b%\u0010 ¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", hy.c.PRODUCT_ID, hy.c.GUEST_ID, "", "isPrimary", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "bandAsset", "launchedFromManageMedia", "isMediaUpdated", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/ma/support/assets/MAAssetType;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "e", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "Ljava/lang/String;", "d", "b", "Z", "g", "()Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "f", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LinkingConfirmation extends y {
        public static final int $stable = 8;

        @Nullable
        private final MAAssetType bandAsset;

        @NotNull
        private final String guestId;
        private final boolean isMediaUpdated;
        private final boolean isPrimary;
        private final boolean launchedFromManageMedia;

        @NotNull
        private final String productId;

        @NotNull
        private final HawkeyeVid vid;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LinkingConfirmation(@NotNull HawkeyeVid hawkeyeVid, @NotNull String str, @NotNull String str2, boolean z, @Nullable MAAssetType mAAssetType, boolean z2, boolean z3) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeVid, "vid");
            Intrinsics.checkNotNullParameter(str, hy.c.PRODUCT_ID);
            Intrinsics.checkNotNullParameter(str2, hy.c.GUEST_ID);
            this.vid = hawkeyeVid;
            this.productId = str;
            this.guestId = str2;
            this.isPrimary = z;
            this.bandAsset = mAAssetType;
            this.launchedFromManageMedia = z2;
            this.isMediaUpdated = z3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getBandAsset() {
            return this.bandAsset;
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
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final HawkeyeVid getVid() {
            return this.vid;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkingConfirmation)) {
                return false;
            }
            LinkingConfirmation linkingConfirmation = (LinkingConfirmation) other;
            return Intrinsics.areEqual(this.vid, linkingConfirmation.vid) && Intrinsics.areEqual(this.productId, linkingConfirmation.productId) && Intrinsics.areEqual(this.guestId, linkingConfirmation.guestId) && this.isPrimary == linkingConfirmation.isPrimary && Intrinsics.areEqual(this.bandAsset, linkingConfirmation.bandAsset) && this.launchedFromManageMedia == linkingConfirmation.launchedFromManageMedia && this.isMediaUpdated == linkingConfirmation.isMediaUpdated;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIsMediaUpdated() {
            return this.isMediaUpdated;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        public int hashCode() {
            int iHashCode = ((((((this.vid.hashCode() * 31) + this.productId.hashCode()) * 31) + this.guestId.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31;
            MAAssetType mAAssetType = this.bandAsset;
            return ((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + Boolean.hashCode(this.launchedFromManageMedia)) * 31) + Boolean.hashCode(this.isMediaUpdated);
        }

        @NotNull
        public String toString() {
            return "LinkingConfirmation(vid=" + this.vid + ", productId=" + this.productId + ", guestId=" + this.guestId + ", isPrimary=" + this.isPrimary + ", bandAsset=" + this.bandAsset + ", launchedFromManageMedia=" + this.launchedFromManageMedia + ", isMediaUpdated=" + this.isMediaUpdated + ")";
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.y$c, reason: from toString */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y$c;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/y;", "Lyq/a;", "deeplink", "<init>", "(Lyq/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lyq/a;", "a", "()Lyq/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ViewTroubleshootingHelp extends y {
        public static final int $stable = 8;

        @Nullable
        private final yq.a deeplink;

        public ViewTroubleshootingHelp(@Nullable yq.a aVar) {
            super(null);
            this.deeplink = aVar;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final yq.a getDeeplink() {
            return this.deeplink;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ViewTroubleshootingHelp) && Intrinsics.areEqual(this.deeplink, ((ViewTroubleshootingHelp) other).deeplink);
        }

        public int hashCode() {
            yq.a aVar = this.deeplink;
            if (aVar == null) {
                return 0;
            }
            return aVar.hashCode();
        }

        @NotNull
        public String toString() {
            return "ViewTroubleshootingHelp(deeplink=" + this.deeplink + ")";
        }
    }

    public /* synthetic */ y(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private y() {
    }
}
