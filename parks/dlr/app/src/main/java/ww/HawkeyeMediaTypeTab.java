package ww;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ww.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lww/e;", "", "Lpu/b;", "id", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "tabIconLottie", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "tabTitle", "", "available", "<init>", "(Lpu/b;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lpu/b;", "b", "()Lpu/b;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MALottieAsset;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Z", "a", "()Z", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMediaTypeTab {
    public static final int $stable = 8;
    private final boolean available;

    @NotNull
    private final pu.b id;

    @Nullable
    private final MAAssetType.MALottieAsset tabIconLottie;

    @NotNull
    private final TextWithAccessibility tabTitle;

    public HawkeyeMediaTypeTab(@NotNull pu.b bVar, @Nullable MAAssetType.MALottieAsset mALottieAsset, @NotNull TextWithAccessibility textWithAccessibility, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "id");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "tabTitle");
        this.id = bVar;
        this.tabIconLottie = mALottieAsset;
        this.tabTitle = textWithAccessibility;
        this.available = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAvailable() {
        return this.available;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final pu.b getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MAAssetType.MALottieAsset getTabIconLottie() {
        return this.tabIconLottie;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getTabTitle() {
        return this.tabTitle;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMediaTypeTab)) {
            return false;
        }
        HawkeyeMediaTypeTab hawkeyeMediaTypeTab = (HawkeyeMediaTypeTab) other;
        return this.id == hawkeyeMediaTypeTab.id && Intrinsics.areEqual(this.tabIconLottie, hawkeyeMediaTypeTab.tabIconLottie) && Intrinsics.areEqual(this.tabTitle, hawkeyeMediaTypeTab.tabTitle) && this.available == hawkeyeMediaTypeTab.available;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        MAAssetType.MALottieAsset mALottieAsset = this.tabIconLottie;
        return ((((iHashCode + (mALottieAsset == null ? 0 : mALottieAsset.hashCode())) * 31) + this.tabTitle.hashCode()) * 31) + Boolean.hashCode(this.available);
    }

    @NotNull
    public String toString() {
        return "HawkeyeMediaTypeTab(id=" + this.id + ", tabIconLottie=" + this.tabIconLottie + ", tabTitle=" + this.tabTitle + ", available=" + this.available + ")";
    }
}
