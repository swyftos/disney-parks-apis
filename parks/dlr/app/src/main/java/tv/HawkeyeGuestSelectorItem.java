package tv;

import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: tv.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Ltv/a;", "", "", "id", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", f0.NAME_PROPERTY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "avatar", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuestSelectorItem {
    public static final int $stable = 8;

    @Nullable
    private final MAAssetType avatar;

    @NotNull
    private final String id;

    @NotNull
    private final TextWithAccessibility name;

    public HawkeyeGuestSelectorItem(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(textWithAccessibility, f0.NAME_PROPERTY);
        this.id = str;
        this.name = textWithAccessibility;
        this.avatar = mAAssetType;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getName() {
        return this.name;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuestSelectorItem)) {
            return false;
        }
        HawkeyeGuestSelectorItem hawkeyeGuestSelectorItem = (HawkeyeGuestSelectorItem) other;
        return Intrinsics.areEqual(this.id, hawkeyeGuestSelectorItem.id) && Intrinsics.areEqual(this.name, hawkeyeGuestSelectorItem.name) && Intrinsics.areEqual(this.avatar, hawkeyeGuestSelectorItem.avatar);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        MAAssetType mAAssetType = this.avatar;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuestSelectorItem(id=" + this.id + ", name=" + this.name + ", avatar=" + this.avatar + ")";
    }
}
