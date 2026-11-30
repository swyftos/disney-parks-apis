package com.disney.wdpro.ma.orion.cms.dynamicdata.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionCheckBoxContent;", "", "checked", "", "unchecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getChecked", "()Ljava/lang/String;", "getUnchecked", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCheckBoxContent {

    @NotNull
    private final String checked;

    @NotNull
    private final String unchecked;

    public OrionCheckBoxContent(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "checked");
        Intrinsics.checkNotNullParameter(str2, "unchecked");
        this.checked = str;
        this.unchecked = str2;
    }

    public static /* synthetic */ OrionCheckBoxContent copy$default(OrionCheckBoxContent orionCheckBoxContent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionCheckBoxContent.checked;
        }
        if ((i & 2) != 0) {
            str2 = orionCheckBoxContent.unchecked;
        }
        return orionCheckBoxContent.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChecked() {
        return this.checked;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUnchecked() {
        return this.unchecked;
    }

    @NotNull
    public final OrionCheckBoxContent copy(@NotNull String checked, @NotNull String unchecked) {
        Intrinsics.checkNotNullParameter(checked, "checked");
        Intrinsics.checkNotNullParameter(unchecked, "unchecked");
        return new OrionCheckBoxContent(checked, unchecked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCheckBoxContent)) {
            return false;
        }
        OrionCheckBoxContent orionCheckBoxContent = (OrionCheckBoxContent) other;
        return Intrinsics.areEqual(this.checked, orionCheckBoxContent.checked) && Intrinsics.areEqual(this.unchecked, orionCheckBoxContent.unchecked);
    }

    @NotNull
    public final String getChecked() {
        return this.checked;
    }

    @NotNull
    public final String getUnchecked() {
        return this.unchecked;
    }

    public int hashCode() {
        return (this.checked.hashCode() * 31) + this.unchecked.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCheckBoxContent(checked=" + this.checked + ", unchecked=" + this.unchecked + ")";
    }
}
