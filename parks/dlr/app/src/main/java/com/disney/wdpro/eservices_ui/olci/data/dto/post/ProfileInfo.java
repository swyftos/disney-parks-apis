package com.disney.wdpro.eservices_ui.olci.data.dto.post;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/ProfileInfo;", "", "referenceKey", "", "referenceValue", "selectedList", "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/post/SelectedListValue;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getReferenceKey", "()Ljava/lang/String;", "getReferenceValue", "getSelectedList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProfileInfo {
    public static final int $stable = 8;

    @NotNull
    private final String referenceKey;

    @NotNull
    private final String referenceValue;

    @NotNull
    private final List<SelectedListValue> selectedList;

    public ProfileInfo(@NotNull String str, @NotNull String str2, @NotNull List<SelectedListValue> list) {
        Intrinsics.checkNotNullParameter(str, "referenceKey");
        Intrinsics.checkNotNullParameter(str2, "referenceValue");
        Intrinsics.checkNotNullParameter(list, "selectedList");
        this.referenceKey = str;
        this.referenceValue = str2;
        this.selectedList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileInfo copy$default(ProfileInfo profileInfo, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = profileInfo.referenceKey;
        }
        if ((i & 2) != 0) {
            str2 = profileInfo.referenceValue;
        }
        if ((i & 4) != 0) {
            list = profileInfo.selectedList;
        }
        return profileInfo.copy(str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getReferenceKey() {
        return this.referenceKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReferenceValue() {
        return this.referenceValue;
    }

    @NotNull
    public final List<SelectedListValue> component3() {
        return this.selectedList;
    }

    @NotNull
    public final ProfileInfo copy(@NotNull String referenceKey, @NotNull String referenceValue, @NotNull List<SelectedListValue> selectedList) {
        Intrinsics.checkNotNullParameter(referenceKey, "referenceKey");
        Intrinsics.checkNotNullParameter(referenceValue, "referenceValue");
        Intrinsics.checkNotNullParameter(selectedList, "selectedList");
        return new ProfileInfo(referenceKey, referenceValue, selectedList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileInfo)) {
            return false;
        }
        ProfileInfo profileInfo = (ProfileInfo) other;
        return Intrinsics.areEqual(this.referenceKey, profileInfo.referenceKey) && Intrinsics.areEqual(this.referenceValue, profileInfo.referenceValue) && Intrinsics.areEqual(this.selectedList, profileInfo.selectedList);
    }

    @NotNull
    public final String getReferenceKey() {
        return this.referenceKey;
    }

    @NotNull
    public final String getReferenceValue() {
        return this.referenceValue;
    }

    @NotNull
    public final List<SelectedListValue> getSelectedList() {
        return this.selectedList;
    }

    public int hashCode() {
        return (((this.referenceKey.hashCode() * 31) + this.referenceValue.hashCode()) * 31) + this.selectedList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileInfo(referenceKey=" + this.referenceKey + ", referenceValue=" + this.referenceValue + ", selectedList=" + this.selectedList + ")";
    }
}
