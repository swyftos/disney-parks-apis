package vw;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ww.HawkeyeDateAddedUIModel;
import ww.c;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\u000f\f\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\nR\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0001\u0003\u001c\u001d\u001e¨\u0006\u001f"}, d2 = {"Lvw/a;", "", "<init>", "()V", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaName", "b", "id", "Lww/a;", "a", "()Lww/a;", "addedDate", "e", "mediaPosition", "", "g", "()Z", "isMediaLinkable", "", "f", "()Ljava/lang/String;", "mediaTabAccessibility", "Lvw/a$a;", "Lvw/a$b;", "Lvw/a$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class a {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: vw.a$a, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lvw/a$a;", "Lvw/a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaName", "id", "Lww/a;", "addedDate", "mediaPosition", "", "isMediaLinkable", "", "mediaTabAccessibility", "Lww/c;", "reportLost", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lww/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLjava/lang/String;Lww/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lww/a;", "a", "()Lww/a;", "e", "Z", "g", "()Z", "Ljava/lang/String;", "f", "Lww/c;", "h", "()Lww/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeSimpleMediaActive extends a {
        public static final int $stable = 8;

        @Nullable
        private final HawkeyeDateAddedUIModel addedDate;

        @NotNull
        private final TextWithAccessibility id;

        @Nullable
        private final MAAssetType image;
        private final boolean isMediaLinkable;

        @NotNull
        private final TextWithAccessibility mediaName;

        @NotNull
        private final TextWithAccessibility mediaPosition;

        @NotNull
        private final String mediaTabAccessibility;

        @Nullable
        private final c reportLost;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeSimpleMediaActive(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel, @NotNull TextWithAccessibility textWithAccessibility3, boolean z, @NotNull String str, @Nullable c cVar) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "mediaName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "id");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mediaPosition");
            Intrinsics.checkNotNullParameter(str, "mediaTabAccessibility");
            this.image = mAAssetType;
            this.mediaName = textWithAccessibility;
            this.id = textWithAccessibility2;
            this.addedDate = hawkeyeDateAddedUIModel;
            this.mediaPosition = textWithAccessibility3;
            this.isMediaLinkable = z;
            this.mediaTabAccessibility = str;
            this.reportLost = cVar;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeDateAddedUIModel getAddedDate() {
            return this.addedDate;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getId() {
            return this.id;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public MAAssetType getImage() {
            return this.image;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public TextWithAccessibility getMediaName() {
            return this.mediaName;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public TextWithAccessibility getMediaPosition() {
            return this.mediaPosition;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeSimpleMediaActive)) {
                return false;
            }
            HawkeyeSimpleMediaActive hawkeyeSimpleMediaActive = (HawkeyeSimpleMediaActive) other;
            return Intrinsics.areEqual(this.image, hawkeyeSimpleMediaActive.image) && Intrinsics.areEqual(this.mediaName, hawkeyeSimpleMediaActive.mediaName) && Intrinsics.areEqual(this.id, hawkeyeSimpleMediaActive.id) && Intrinsics.areEqual(this.addedDate, hawkeyeSimpleMediaActive.addedDate) && Intrinsics.areEqual(this.mediaPosition, hawkeyeSimpleMediaActive.mediaPosition) && this.isMediaLinkable == hawkeyeSimpleMediaActive.isMediaLinkable && Intrinsics.areEqual(this.mediaTabAccessibility, hawkeyeSimpleMediaActive.mediaTabAccessibility) && Intrinsics.areEqual(this.reportLost, hawkeyeSimpleMediaActive.reportLost);
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public String getMediaTabAccessibility() {
            return this.mediaTabAccessibility;
        }

        @Override // vw.a
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getIsMediaLinkable() {
            return this.isMediaLinkable;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getReportLost() {
            return this.reportLost;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.image;
            int iHashCode = (((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.mediaName.hashCode()) * 31) + this.id.hashCode()) * 31;
            HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel = this.addedDate;
            int iHashCode2 = (((((((iHashCode + (hawkeyeDateAddedUIModel == null ? 0 : hawkeyeDateAddedUIModel.hashCode())) * 31) + this.mediaPosition.hashCode()) * 31) + Boolean.hashCode(this.isMediaLinkable)) * 31) + this.mediaTabAccessibility.hashCode()) * 31;
            c cVar = this.reportLost;
            return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeSimpleMediaActive(image=" + this.image + ", mediaName=" + this.mediaName + ", id=" + this.id + ", addedDate=" + this.addedDate + ", mediaPosition=" + this.mediaPosition + ", isMediaLinkable=" + this.isMediaLinkable + ", mediaTabAccessibility=" + this.mediaTabAccessibility + ", reportLost=" + this.reportLost + ")";
        }
    }

    /* JADX INFO: renamed from: vw.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lvw/a$b;", "Lvw/a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaName", "id", "Lww/a;", "addedDate", "mediaPosition", "", "isMediaLinkable", "", "mediaTabAccessibility", "Lww/c;", "activateBand", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lww/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLjava/lang/String;Lww/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lww/a;", "a", "()Lww/a;", "e", "Z", "g", "()Z", "Ljava/lang/String;", "f", "Lww/c;", "h", "()Lww/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeSimpleMediaInactive extends a {
        public static final int $stable = 8;

        @Nullable
        private final c activateBand;

        @Nullable
        private final HawkeyeDateAddedUIModel addedDate;

        @NotNull
        private final TextWithAccessibility id;

        @Nullable
        private final MAAssetType image;
        private final boolean isMediaLinkable;

        @NotNull
        private final TextWithAccessibility mediaName;

        @NotNull
        private final TextWithAccessibility mediaPosition;

        @NotNull
        private final String mediaTabAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeSimpleMediaInactive(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel, @NotNull TextWithAccessibility textWithAccessibility3, boolean z, @NotNull String str, @Nullable c cVar) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "mediaName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "id");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mediaPosition");
            Intrinsics.checkNotNullParameter(str, "mediaTabAccessibility");
            this.image = mAAssetType;
            this.mediaName = textWithAccessibility;
            this.id = textWithAccessibility2;
            this.addedDate = hawkeyeDateAddedUIModel;
            this.mediaPosition = textWithAccessibility3;
            this.isMediaLinkable = z;
            this.mediaTabAccessibility = str;
            this.activateBand = cVar;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeDateAddedUIModel getAddedDate() {
            return this.addedDate;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getId() {
            return this.id;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public MAAssetType getImage() {
            return this.image;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public TextWithAccessibility getMediaName() {
            return this.mediaName;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public TextWithAccessibility getMediaPosition() {
            return this.mediaPosition;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeSimpleMediaInactive)) {
                return false;
            }
            HawkeyeSimpleMediaInactive hawkeyeSimpleMediaInactive = (HawkeyeSimpleMediaInactive) other;
            return Intrinsics.areEqual(this.image, hawkeyeSimpleMediaInactive.image) && Intrinsics.areEqual(this.mediaName, hawkeyeSimpleMediaInactive.mediaName) && Intrinsics.areEqual(this.id, hawkeyeSimpleMediaInactive.id) && Intrinsics.areEqual(this.addedDate, hawkeyeSimpleMediaInactive.addedDate) && Intrinsics.areEqual(this.mediaPosition, hawkeyeSimpleMediaInactive.mediaPosition) && this.isMediaLinkable == hawkeyeSimpleMediaInactive.isMediaLinkable && Intrinsics.areEqual(this.mediaTabAccessibility, hawkeyeSimpleMediaInactive.mediaTabAccessibility) && Intrinsics.areEqual(this.activateBand, hawkeyeSimpleMediaInactive.activateBand);
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public String getMediaTabAccessibility() {
            return this.mediaTabAccessibility;
        }

        @Override // vw.a
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getIsMediaLinkable() {
            return this.isMediaLinkable;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getActivateBand() {
            return this.activateBand;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.image;
            int iHashCode = (((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.mediaName.hashCode()) * 31) + this.id.hashCode()) * 31;
            HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel = this.addedDate;
            int iHashCode2 = (((((((iHashCode + (hawkeyeDateAddedUIModel == null ? 0 : hawkeyeDateAddedUIModel.hashCode())) * 31) + this.mediaPosition.hashCode()) * 31) + Boolean.hashCode(this.isMediaLinkable)) * 31) + this.mediaTabAccessibility.hashCode()) * 31;
            c cVar = this.activateBand;
            return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeSimpleMediaInactive(image=" + this.image + ", mediaName=" + this.mediaName + ", id=" + this.id + ", addedDate=" + this.addedDate + ", mediaPosition=" + this.mediaPosition + ", isMediaLinkable=" + this.isMediaLinkable + ", mediaTabAccessibility=" + this.mediaTabAccessibility + ", activateBand=" + this.activateBand + ")";
        }
    }

    /* JADX INFO: renamed from: vw.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b!\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\t\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010)\u001a\u0004\b*\u0010\u0013R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-¨\u0006."}, d2 = {"Lvw/a$c;", "Lvw/a;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "mediaName", "id", "Lww/a;", "addedDate", "mediaPosition", "", "isMediaLinkable", "", "mediaTabAccessibility", "Lww/c;", "activateBand", "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lww/a;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLjava/lang/String;Lww/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "Lww/a;", "a", "()Lww/a;", "e", "Z", "g", "()Z", "Ljava/lang/String;", "f", "Lww/c;", "h", "()Lww/c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeSimpleMediaLost extends a {
        public static final int $stable = 8;

        @Nullable
        private final c activateBand;

        @Nullable
        private final HawkeyeDateAddedUIModel addedDate;

        @NotNull
        private final TextWithAccessibility id;

        @Nullable
        private final MAAssetType image;
        private final boolean isMediaLinkable;

        @NotNull
        private final TextWithAccessibility mediaName;

        @NotNull
        private final TextWithAccessibility mediaPosition;

        @NotNull
        private final String mediaTabAccessibility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HawkeyeSimpleMediaLost(@Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel, @NotNull TextWithAccessibility textWithAccessibility3, boolean z, @NotNull String str, @Nullable c cVar) {
            super(null);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "mediaName");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "id");
            Intrinsics.checkNotNullParameter(textWithAccessibility3, "mediaPosition");
            Intrinsics.checkNotNullParameter(str, "mediaTabAccessibility");
            this.image = mAAssetType;
            this.mediaName = textWithAccessibility;
            this.id = textWithAccessibility2;
            this.addedDate = hawkeyeDateAddedUIModel;
            this.mediaPosition = textWithAccessibility3;
            this.isMediaLinkable = z;
            this.mediaTabAccessibility = str;
            this.activateBand = cVar;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public HawkeyeDateAddedUIModel getAddedDate() {
            return this.addedDate;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public TextWithAccessibility getId() {
            return this.id;
        }

        @Override // vw.a
        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public MAAssetType getImage() {
            return this.image;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public TextWithAccessibility getMediaName() {
            return this.mediaName;
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public TextWithAccessibility getMediaPosition() {
            return this.mediaPosition;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeSimpleMediaLost)) {
                return false;
            }
            HawkeyeSimpleMediaLost hawkeyeSimpleMediaLost = (HawkeyeSimpleMediaLost) other;
            return Intrinsics.areEqual(this.image, hawkeyeSimpleMediaLost.image) && Intrinsics.areEqual(this.mediaName, hawkeyeSimpleMediaLost.mediaName) && Intrinsics.areEqual(this.id, hawkeyeSimpleMediaLost.id) && Intrinsics.areEqual(this.addedDate, hawkeyeSimpleMediaLost.addedDate) && Intrinsics.areEqual(this.mediaPosition, hawkeyeSimpleMediaLost.mediaPosition) && this.isMediaLinkable == hawkeyeSimpleMediaLost.isMediaLinkable && Intrinsics.areEqual(this.mediaTabAccessibility, hawkeyeSimpleMediaLost.mediaTabAccessibility) && Intrinsics.areEqual(this.activateBand, hawkeyeSimpleMediaLost.activateBand);
        }

        @Override // vw.a
        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public String getMediaTabAccessibility() {
            return this.mediaTabAccessibility;
        }

        @Override // vw.a
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getIsMediaLinkable() {
            return this.isMediaLinkable;
        }

        @Nullable
        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getActivateBand() {
            return this.activateBand;
        }

        public int hashCode() {
            MAAssetType mAAssetType = this.image;
            int iHashCode = (((((mAAssetType == null ? 0 : mAAssetType.hashCode()) * 31) + this.mediaName.hashCode()) * 31) + this.id.hashCode()) * 31;
            HawkeyeDateAddedUIModel hawkeyeDateAddedUIModel = this.addedDate;
            int iHashCode2 = (((((((iHashCode + (hawkeyeDateAddedUIModel == null ? 0 : hawkeyeDateAddedUIModel.hashCode())) * 31) + this.mediaPosition.hashCode()) * 31) + Boolean.hashCode(this.isMediaLinkable)) * 31) + this.mediaTabAccessibility.hashCode()) * 31;
            c cVar = this.activateBand;
            return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeSimpleMediaLost(image=" + this.image + ", mediaName=" + this.mediaName + ", id=" + this.id + ", addedDate=" + this.addedDate + ", mediaPosition=" + this.mediaPosition + ", isMediaLinkable=" + this.isMediaLinkable + ", mediaTabAccessibility=" + this.mediaTabAccessibility + ", activateBand=" + this.activateBand + ")";
        }
    }

    public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public abstract HawkeyeDateAddedUIModel getAddedDate();

    @NotNull
    /* JADX INFO: renamed from: b */
    public abstract TextWithAccessibility getId();

    @Nullable
    /* JADX INFO: renamed from: c */
    public abstract MAAssetType getImage();

    @NotNull
    /* JADX INFO: renamed from: d */
    public abstract TextWithAccessibility getMediaName();

    @NotNull
    /* JADX INFO: renamed from: e */
    public abstract TextWithAccessibility getMediaPosition();

    @NotNull
    /* JADX INFO: renamed from: f */
    public abstract String getMediaTabAccessibility();

    /* JADX INFO: renamed from: g */
    public abstract boolean getIsMediaLinkable();

    private a() {
    }
}
