package gw;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0003\b\t\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f¨\u0006\r"}, d2 = {"Lgw/c;", "", "<init>", "()V", "Lgw/k;", "a", "()Lgw/k;", "baseMbpInfo", "c", "b", "Lgw/c$a;", "Lgw/c$b;", "Lgw/c$c;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class c {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: gw.c$a, reason: from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgw/c$a;", "Lgw/c;", "Lgw/k;", "baseMbpInfo", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "connectionLoaderMessage", "<init>", "(Lgw/k;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgw/k;", "a", "()Lgw/k;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DetailsFetched extends c {
        public static final int $stable = 8;

        @NotNull
        private final SelectedMbpBaseInfo baseMbpInfo;

        @Nullable
        private final TextWithAccessibility connectionLoaderMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetailsFetched(@NotNull SelectedMbpBaseInfo selectedMbpBaseInfo, @Nullable TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedMbpBaseInfo, "baseMbpInfo");
            this.baseMbpInfo = selectedMbpBaseInfo;
            this.connectionLoaderMessage = textWithAccessibility;
        }

        @Override // gw.c
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public SelectedMbpBaseInfo getBaseMbpInfo() {
            return this.baseMbpInfo;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getConnectionLoaderMessage() {
            return this.connectionLoaderMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsFetched)) {
                return false;
            }
            DetailsFetched detailsFetched = (DetailsFetched) other;
            return Intrinsics.areEqual(this.baseMbpInfo, detailsFetched.baseMbpInfo) && Intrinsics.areEqual(this.connectionLoaderMessage, detailsFetched.connectionLoaderMessage);
        }

        public int hashCode() {
            int iHashCode = this.baseMbpInfo.hashCode() * 31;
            TextWithAccessibility textWithAccessibility = this.connectionLoaderMessage;
            return iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode());
        }

        @NotNull
        public String toString() {
            return "DetailsFetched(baseMbpInfo=" + this.baseMbpInfo + ", connectionLoaderMessage=" + this.connectionLoaderMessage + ")";
        }
    }

    /* JADX INFO: renamed from: gw.c$b, reason: from toString */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lgw/c$b;", "Lgw/c;", "Lgw/k;", "baseMbpInfo", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "errorIcon", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "errorMessage", "<init>", "(Lgw/k;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgw/k;", "a", "()Lgw/k;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DetailsLoadFailed extends c {
        public static final int $stable = 8;

        @NotNull
        private final SelectedMbpBaseInfo baseMbpInfo;

        @NotNull
        private final MAAssetType errorIcon;

        @NotNull
        private final TextWithAccessibility errorMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DetailsLoadFailed(@NotNull SelectedMbpBaseInfo selectedMbpBaseInfo, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedMbpBaseInfo, "baseMbpInfo");
            Intrinsics.checkNotNullParameter(mAAssetType, "errorIcon");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "errorMessage");
            this.baseMbpInfo = selectedMbpBaseInfo;
            this.errorIcon = mAAssetType;
            this.errorMessage = textWithAccessibility;
        }

        @Override // gw.c
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public SelectedMbpBaseInfo getBaseMbpInfo() {
            return this.baseMbpInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getErrorIcon() {
            return this.errorIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getErrorMessage() {
            return this.errorMessage;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailsLoadFailed)) {
                return false;
            }
            DetailsLoadFailed detailsLoadFailed = (DetailsLoadFailed) other;
            return Intrinsics.areEqual(this.baseMbpInfo, detailsLoadFailed.baseMbpInfo) && Intrinsics.areEqual(this.errorIcon, detailsLoadFailed.errorIcon) && Intrinsics.areEqual(this.errorMessage, detailsLoadFailed.errorMessage);
        }

        public int hashCode() {
            return (((this.baseMbpInfo.hashCode() * 31) + this.errorIcon.hashCode()) * 31) + this.errorMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsLoadFailed(baseMbpInfo=" + this.baseMbpInfo + ", errorIcon=" + this.errorIcon + ", errorMessage=" + this.errorMessage + ")";
        }
    }

    /* JADX INFO: renamed from: gw.c$c, reason: collision with other inner class name and from toString */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lgw/c$c;", "Lgw/c;", "Lgw/k;", "baseMbpInfo", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "loaderCopy", "<init>", "(Lgw/k;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lgw/k;", "a", "()Lgw/k;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class LoadingDetails extends c {
        public static final int $stable = 8;

        @NotNull
        private final SelectedMbpBaseInfo baseMbpInfo;

        @NotNull
        private final TextWithAccessibility loaderCopy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadingDetails(@NotNull SelectedMbpBaseInfo selectedMbpBaseInfo, @NotNull TextWithAccessibility textWithAccessibility) {
            super(null);
            Intrinsics.checkNotNullParameter(selectedMbpBaseInfo, "baseMbpInfo");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderCopy");
            this.baseMbpInfo = selectedMbpBaseInfo;
            this.loaderCopy = textWithAccessibility;
        }

        @Override // gw.c
        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public SelectedMbpBaseInfo getBaseMbpInfo() {
            return this.baseMbpInfo;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final TextWithAccessibility getLoaderCopy() {
            return this.loaderCopy;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadingDetails)) {
                return false;
            }
            LoadingDetails loadingDetails = (LoadingDetails) other;
            return Intrinsics.areEqual(this.baseMbpInfo, loadingDetails.baseMbpInfo) && Intrinsics.areEqual(this.loaderCopy, loadingDetails.loaderCopy);
        }

        public int hashCode() {
            return (this.baseMbpInfo.hashCode() * 31) + this.loaderCopy.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadingDetails(baseMbpInfo=" + this.baseMbpInfo + ", loaderCopy=" + this.loaderCopy + ")";
        }
    }

    public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public abstract SelectedMbpBaseInfo getBaseMbpInfo();

    private c() {
    }
}
