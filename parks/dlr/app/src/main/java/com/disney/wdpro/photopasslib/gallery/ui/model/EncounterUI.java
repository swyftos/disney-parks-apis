package com.disney.wdpro.photopasslib.gallery.ui.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/EncounterUI;", "", "name", "", "park", "resort", "encounterId", "mediaUIList", "", "Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaItemUI;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getPark", "getResort", "getEncounterId", "getMediaUIList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class EncounterUI {
    public static final int $stable = 8;

    @NotNull
    private final String encounterId;

    @NotNull
    private final List<MediaItemUI> mediaUIList;

    @NotNull
    private final String name;

    @NotNull
    private final String park;

    @NotNull
    private final String resort;

    public EncounterUI(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull List<MediaItemUI> list) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "park");
        Intrinsics.checkNotNullParameter(str3, "resort");
        Intrinsics.checkNotNullParameter(str4, "encounterId");
        Intrinsics.checkNotNullParameter(list, "mediaUIList");
        this.name = str;
        this.park = str2;
        this.resort = str3;
        this.encounterId = str4;
        this.mediaUIList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EncounterUI copy$default(EncounterUI encounterUI, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = encounterUI.name;
        }
        if ((i & 2) != 0) {
            str2 = encounterUI.park;
        }
        if ((i & 4) != 0) {
            str3 = encounterUI.resort;
        }
        if ((i & 8) != 0) {
            str4 = encounterUI.encounterId;
        }
        if ((i & 16) != 0) {
            list = encounterUI.mediaUIList;
        }
        List list2 = list;
        String str5 = str3;
        return encounterUI.copy(str, str2, str5, str4, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPark() {
        return this.park;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResort() {
        return this.resort;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    public final List<MediaItemUI> component5() {
        return this.mediaUIList;
    }

    @NotNull
    public final EncounterUI copy(@NotNull String name, @NotNull String park, @NotNull String resort, @NotNull String encounterId, @NotNull List<MediaItemUI> mediaUIList) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(park, "park");
        Intrinsics.checkNotNullParameter(resort, "resort");
        Intrinsics.checkNotNullParameter(encounterId, "encounterId");
        Intrinsics.checkNotNullParameter(mediaUIList, "mediaUIList");
        return new EncounterUI(name, park, resort, encounterId, mediaUIList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EncounterUI)) {
            return false;
        }
        EncounterUI encounterUI = (EncounterUI) other;
        return Intrinsics.areEqual(this.name, encounterUI.name) && Intrinsics.areEqual(this.park, encounterUI.park) && Intrinsics.areEqual(this.resort, encounterUI.resort) && Intrinsics.areEqual(this.encounterId, encounterUI.encounterId) && Intrinsics.areEqual(this.mediaUIList, encounterUI.mediaUIList);
    }

    @NotNull
    public final String getEncounterId() {
        return this.encounterId;
    }

    @NotNull
    public final List<MediaItemUI> getMediaUIList() {
        return this.mediaUIList;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPark() {
        return this.park;
    }

    @NotNull
    public final String getResort() {
        return this.resort;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.park.hashCode()) * 31) + this.resort.hashCode()) * 31) + this.encounterId.hashCode()) * 31) + this.mediaUIList.hashCode();
    }

    @NotNull
    public String toString() {
        return "EncounterUI(name=" + this.name + ", park=" + this.park + ", resort=" + this.resort + ", encounterId=" + this.encounterId + ", mediaUIList=" + this.mediaUIList + ")";
    }
}
