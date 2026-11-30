package com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.ui.link.HawkeyeLinkingFlowPassThroughInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "Landroid/os/Parcelable;", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", "getGuestId", "()Ljava/lang/String;", hy.c.GUEST_ID, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "updateType", "PairingFlowType", "ManageFlowType", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig$ManageFlowType;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig$PairingFlowType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class HawkeyeOtaUpdateScreenConfig implements Parcelable {
    public static final int $stable = 0;

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig$ManageFlowType;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", hy.c.GUEST_ID, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "updateType", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "Ljava/lang/String;", "getGuestId", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ManageFlowType extends HawkeyeOtaUpdateScreenConfig {

        @NotNull
        private final String guestId;

        @NotNull
        private final HawkeyeUpdateType updateType;

        @NotNull
        private final HawkeyeVid vid;

        @NotNull
        public static final Parcelable.Creator<ManageFlowType> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<ManageFlowType> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ManageFlowType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ManageFlowType(parcel.readParcelable(ManageFlowType.class.getClassLoader()), parcel.readString(), (HawkeyeUpdateType) parcel.readParcelable(ManageFlowType.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ManageFlowType[] newArray(int i) {
                return new ManageFlowType[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManageFlowType(@NotNull HawkeyeVid hawkeyeVid, @NotNull String str, @NotNull HawkeyeUpdateType hawkeyeUpdateType) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeVid, "vid");
            Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
            Intrinsics.checkNotNullParameter(hawkeyeUpdateType, "updateType");
            this.vid = hawkeyeVid;
            this.guestId = str;
            this.updateType = hawkeyeUpdateType;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeUpdateType getUpdateType() {
            return this.updateType;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public HawkeyeVid getVid() {
            return this.vid;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManageFlowType)) {
                return false;
            }
            ManageFlowType manageFlowType = (ManageFlowType) other;
            return Intrinsics.areEqual(this.vid, manageFlowType.vid) && Intrinsics.areEqual(this.guestId, manageFlowType.guestId) && Intrinsics.areEqual(this.updateType, manageFlowType.updateType);
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        public String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            return (((this.vid.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.updateType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManageFlowType(vid=" + this.vid + ", guestId=" + this.guestId + ", updateType=" + this.updateType + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.vid, flags);
            dest.writeString(this.guestId);
            dest.writeParcelable(this.updateType, flags);
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig$PairingFlowType;", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeOtaUpdateScreenConfig;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "", hy.c.GUEST_ID, "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "updateType", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "linkingFlowPassThroughInformation", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "b", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "Ljava/lang/String;", "getGuestId", "Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/manage/mbp_update/HawkeyeUpdateType;", "Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "c", "()Lcom/disney/wdpro/hawkeye/ui/link/HawkeyeLinkingFlowPassThroughInformation;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairingFlowType extends HawkeyeOtaUpdateScreenConfig {

        @NotNull
        private final String guestId;

        @NotNull
        private final HawkeyeLinkingFlowPassThroughInformation linkingFlowPassThroughInformation;

        @NotNull
        private final HawkeyeUpdateType updateType;

        @NotNull
        private final HawkeyeVid vid;

        @NotNull
        public static final Parcelable.Creator<PairingFlowType> CREATOR = new a();
        public static final int $stable = 8;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<PairingFlowType> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PairingFlowType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new PairingFlowType(parcel.readParcelable(PairingFlowType.class.getClassLoader()), parcel.readString(), (HawkeyeUpdateType) parcel.readParcelable(PairingFlowType.class.getClassLoader()), HawkeyeLinkingFlowPassThroughInformation.CREATOR.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PairingFlowType[] newArray(int i) {
                return new PairingFlowType[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PairingFlowType(@NotNull HawkeyeVid hawkeyeVid, @NotNull String str, @NotNull HawkeyeUpdateType hawkeyeUpdateType, @NotNull HawkeyeLinkingFlowPassThroughInformation hawkeyeLinkingFlowPassThroughInformation) {
            super(null);
            Intrinsics.checkNotNullParameter(hawkeyeVid, "vid");
            Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
            Intrinsics.checkNotNullParameter(hawkeyeUpdateType, "updateType");
            Intrinsics.checkNotNullParameter(hawkeyeLinkingFlowPassThroughInformation, "linkingFlowPassThroughInformation");
            this.vid = hawkeyeVid;
            this.guestId = str;
            this.updateType = hawkeyeUpdateType;
            this.linkingFlowPassThroughInformation = hawkeyeLinkingFlowPassThroughInformation;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeUpdateType getUpdateType() {
            return this.updateType;
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public HawkeyeVid getVid() {
            return this.vid;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeLinkingFlowPassThroughInformation getLinkingFlowPassThroughInformation() {
            return this.linkingFlowPassThroughInformation;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairingFlowType)) {
                return false;
            }
            PairingFlowType pairingFlowType = (PairingFlowType) other;
            return Intrinsics.areEqual(this.vid, pairingFlowType.vid) && Intrinsics.areEqual(this.guestId, pairingFlowType.guestId) && Intrinsics.areEqual(this.updateType, pairingFlowType.updateType) && Intrinsics.areEqual(this.linkingFlowPassThroughInformation, pairingFlowType.linkingFlowPassThroughInformation);
        }

        @Override // com.disney.wdpro.hawkeye.ui.hub.manage.mbp_update.HawkeyeOtaUpdateScreenConfig
        @NotNull
        public String getGuestId() {
            return this.guestId;
        }

        public int hashCode() {
            return (((((this.vid.hashCode() * 31) + this.guestId.hashCode()) * 31) + this.updateType.hashCode()) * 31) + this.linkingFlowPassThroughInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "PairingFlowType(vid=" + this.vid + ", guestId=" + this.guestId + ", updateType=" + this.updateType + ", linkingFlowPassThroughInformation=" + this.linkingFlowPassThroughInformation + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeParcelable(this.vid, flags);
            dest.writeString(this.guestId);
            dest.writeParcelable(this.updateType, flags);
            this.linkingFlowPassThroughInformation.writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ HawkeyeOtaUpdateScreenConfig(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract HawkeyeUpdateType getUpdateType();

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract HawkeyeVid getVid();

    @NotNull
    public abstract String getGuestId();

    private HawkeyeOtaUpdateScreenConfig() {
    }
}
