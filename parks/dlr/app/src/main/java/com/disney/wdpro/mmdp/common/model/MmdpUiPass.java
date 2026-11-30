package com.disney.wdpro.mmdp.common.model;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.data.model.themes.MmdpPassTheme;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "", "id", "", "owner", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "theme", "Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "isActive", "", "shouldBeProvisioned", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;ZZ)V", "getId", "()Ljava/lang/String;", "getOwner", "()Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "getTheme", "()Lcom/disney/wdpro/mmdp/data/model/themes/MmdpPassTheme;", "()Z", "getShouldBeProvisioned", "component1", "component2", "component3", "component4", "component5", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "other", "hashCode", "", "toString", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpUiPass {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String id;
    private final boolean isActive;

    @NotNull
    private final MmdpGuest owner;
    private final boolean shouldBeProvisioned;

    @NotNull
    private final MmdpPassTheme theme;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass$Companion;", "", "<init>", "()V", "getGuestsNameComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/mmdp/common/model/MmdpUiPass;", "Lkotlin/Comparator;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Comparator<MmdpUiPass> getGuestsNameComparator() {
            final Comparator comparator = new Comparator() { // from class: com.disney.wdpro.mmdp.common.model.MmdpUiPass$Companion$getGuestsNameComparator$$inlined$compareBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(((MmdpUiPass) t).getOwner().getFirstName(), ((MmdpUiPass) t2).getOwner().getFirstName());
                }
            };
            return new Comparator() { // from class: com.disney.wdpro.mmdp.common.model.MmdpUiPass$Companion$getGuestsNameComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(((MmdpUiPass) t).getOwner().getLastName(), ((MmdpUiPass) t2).getOwner().getLastName());
                }
            };
        }

        private Companion() {
        }
    }

    public MmdpUiPass(@NotNull String str, @NotNull MmdpGuest mmdpGuest, @NotNull MmdpPassTheme mmdpPassTheme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(mmdpGuest, "owner");
        Intrinsics.checkNotNullParameter(mmdpPassTheme, "theme");
        this.id = str;
        this.owner = mmdpGuest;
        this.theme = mmdpPassTheme;
        this.isActive = z;
        this.shouldBeProvisioned = z2;
    }

    public static /* synthetic */ MmdpUiPass copy$default(MmdpUiPass mmdpUiPass, String str, MmdpGuest mmdpGuest, MmdpPassTheme mmdpPassTheme, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mmdpUiPass.id;
        }
        if ((i & 2) != 0) {
            mmdpGuest = mmdpUiPass.owner;
        }
        if ((i & 4) != 0) {
            mmdpPassTheme = mmdpUiPass.theme;
        }
        if ((i & 8) != 0) {
            z = mmdpUiPass.isActive;
        }
        if ((i & 16) != 0) {
            z2 = mmdpUiPass.shouldBeProvisioned;
        }
        boolean z3 = z2;
        MmdpPassTheme mmdpPassTheme2 = mmdpPassTheme;
        return mmdpUiPass.copy(str, mmdpGuest, mmdpPassTheme2, z, z3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpGuest getOwner() {
        return this.owner;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MmdpPassTheme getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getShouldBeProvisioned() {
        return this.shouldBeProvisioned;
    }

    @NotNull
    public final MmdpUiPass copy(@NotNull String id, @NotNull MmdpGuest owner, @NotNull MmdpPassTheme theme, boolean isActive, boolean shouldBeProvisioned) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(theme, "theme");
        return new MmdpUiPass(id, owner, theme, isActive, shouldBeProvisioned);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpUiPass)) {
            return false;
        }
        MmdpUiPass mmdpUiPass = (MmdpUiPass) other;
        return Intrinsics.areEqual(this.id, mmdpUiPass.id) && Intrinsics.areEqual(this.owner, mmdpUiPass.owner) && Intrinsics.areEqual(this.theme, mmdpUiPass.theme) && this.isActive == mmdpUiPass.isActive && this.shouldBeProvisioned == mmdpUiPass.shouldBeProvisioned;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final MmdpGuest getOwner() {
        return this.owner;
    }

    public final boolean getShouldBeProvisioned() {
        return this.shouldBeProvisioned;
    }

    @NotNull
    public final MmdpPassTheme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        return (((((((this.id.hashCode() * 31) + this.owner.hashCode()) * 31) + this.theme.hashCode()) * 31) + Boolean.hashCode(this.isActive)) * 31) + Boolean.hashCode(this.shouldBeProvisioned);
    }

    public final boolean isActive() {
        return this.isActive;
    }

    @NotNull
    public String toString() {
        return "MmdpUiPass(id=" + this.id + ", owner=" + this.owner + ", theme=" + this.theme + ", isActive=" + this.isActive + ", shouldBeProvisioned=" + this.shouldBeProvisioned + ")";
    }

    public /* synthetic */ MmdpUiPass(String str, MmdpGuest mmdpGuest, MmdpPassTheme mmdpPassTheme, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mmdpGuest, mmdpPassTheme, z, (i & 16) != 0 ? false : z2);
    }
}
