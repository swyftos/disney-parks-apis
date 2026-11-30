package com.disney.wdpro.ma.orion.services.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003JS\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011¨\u0006#"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/models/Guest;", "", "id", "", "name", "castIssuedPass", "", "primary", "selectedCharacterId", "admissionType", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getName", "getCastIssuedPass", "()Z", "getPrimary", "getSelectedCharacterId", "getAdmissionType", "getSelected", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "orion-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Guest {

    @Nullable
    private final String admissionType;
    private final boolean castIssuedPass;

    @NotNull
    private final String id;

    @NotNull
    private final String name;
    private final boolean primary;
    private final boolean selected;

    @Nullable
    private final String selectedCharacterId;

    public Guest(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @Nullable String str3, @Nullable String str4, boolean z3) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.id = str;
        this.name = str2;
        this.castIssuedPass = z;
        this.primary = z2;
        this.selectedCharacterId = str3;
        this.admissionType = str4;
        this.selected = z3;
    }

    public static /* synthetic */ Guest copy$default(Guest guest, String str, String str2, boolean z, boolean z2, String str3, String str4, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = guest.id;
        }
        if ((i & 2) != 0) {
            str2 = guest.name;
        }
        if ((i & 4) != 0) {
            z = guest.castIssuedPass;
        }
        if ((i & 8) != 0) {
            z2 = guest.primary;
        }
        if ((i & 16) != 0) {
            str3 = guest.selectedCharacterId;
        }
        if ((i & 32) != 0) {
            str4 = guest.admissionType;
        }
        if ((i & 64) != 0) {
            z3 = guest.selected;
        }
        String str5 = str4;
        boolean z4 = z3;
        String str6 = str3;
        boolean z5 = z;
        return guest.copy(str, str2, z5, z2, str6, str5, z4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCastIssuedPass() {
        return this.castIssuedPass;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getPrimary() {
        return this.primary;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectedCharacterId() {
        return this.selectedCharacterId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAdmissionType() {
        return this.admissionType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final Guest copy(@NotNull String id, @NotNull String name, boolean castIssuedPass, boolean primary, @Nullable String selectedCharacterId, @Nullable String admissionType, boolean selected) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        return new Guest(id, name, castIssuedPass, primary, selectedCharacterId, admissionType, selected);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Guest)) {
            return false;
        }
        Guest guest = (Guest) other;
        return Intrinsics.areEqual(this.id, guest.id) && Intrinsics.areEqual(this.name, guest.name) && this.castIssuedPass == guest.castIssuedPass && this.primary == guest.primary && Intrinsics.areEqual(this.selectedCharacterId, guest.selectedCharacterId) && Intrinsics.areEqual(this.admissionType, guest.admissionType) && this.selected == guest.selected;
    }

    @Nullable
    public final String getAdmissionType() {
        return this.admissionType;
    }

    public final boolean getCastIssuedPass() {
        return this.castIssuedPass;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getPrimary() {
        return this.primary;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @Nullable
    public final String getSelectedCharacterId() {
        return this.selectedCharacterId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.castIssuedPass)) * 31) + Boolean.hashCode(this.primary)) * 31;
        String str = this.selectedCharacterId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.admissionType;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.selected);
    }

    @NotNull
    public String toString() {
        return "Guest(id=" + this.id + ", name=" + this.name + ", castIssuedPass=" + this.castIssuedPass + ", primary=" + this.primary + ", selectedCharacterId=" + this.selectedCharacterId + ", admissionType=" + this.admissionType + ", selected=" + this.selected + ")";
    }
}
