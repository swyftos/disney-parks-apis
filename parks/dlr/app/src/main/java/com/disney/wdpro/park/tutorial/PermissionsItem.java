package com.disney.wdpro.park.tutorial;

import com.disney.wdpro.support.dashboard.ImageDefinition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.tutorial.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/park/tutorial/g;", "", "", "permissionType", "title", "subtitle", "primaryCTATitle", "secondaryCTATitle", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "backgroundImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPermissionType", "e", "d", "b", "c", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "a", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PermissionsItem {
    public static final int $stable = ImageDefinition.$stable;

    @Nullable
    private final ImageDefinition backgroundImage;

    @NotNull
    private final String permissionType;

    @NotNull
    private final String primaryCTATitle;

    @Nullable
    private final String secondaryCTATitle;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;

    public PermissionsItem(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable String str5, @Nullable ImageDefinition imageDefinition) {
        Intrinsics.checkNotNullParameter(str, "permissionType");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str4, "primaryCTATitle");
        this.permissionType = str;
        this.title = str2;
        this.subtitle = str3;
        this.primaryCTATitle = str4;
        this.secondaryCTATitle = str5;
        this.backgroundImage = imageDefinition;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPrimaryCTATitle() {
        return this.primaryCTATitle;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSecondaryCTATitle() {
        return this.secondaryCTATitle;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionsItem)) {
            return false;
        }
        PermissionsItem permissionsItem = (PermissionsItem) other;
        return Intrinsics.areEqual(this.permissionType, permissionsItem.permissionType) && Intrinsics.areEqual(this.title, permissionsItem.title) && Intrinsics.areEqual(this.subtitle, permissionsItem.subtitle) && Intrinsics.areEqual(this.primaryCTATitle, permissionsItem.primaryCTATitle) && Intrinsics.areEqual(this.secondaryCTATitle, permissionsItem.secondaryCTATitle) && Intrinsics.areEqual(this.backgroundImage, permissionsItem.backgroundImage);
    }

    public int hashCode() {
        int iHashCode = ((((((this.permissionType.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.primaryCTATitle.hashCode()) * 31;
        String str = this.secondaryCTATitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImageDefinition imageDefinition = this.backgroundImage;
        return iHashCode2 + (imageDefinition != null ? imageDefinition.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PermissionsItem(permissionType=" + this.permissionType + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCTATitle=" + this.primaryCTATitle + ", secondaryCTATitle=" + this.secondaryCTATitle + ", backgroundImage=" + this.backgroundImage + ")";
    }
}
