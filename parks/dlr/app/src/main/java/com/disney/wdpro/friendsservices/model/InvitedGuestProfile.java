package com.disney.wdpro.friendsservices.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/friendsservices/model/InvitedGuestProfile;", StringUtils.EMPTY, "name", "Lcom/disney/wdpro/friendsservices/model/InvitedGuestName;", "age", StringUtils.EMPTY, "<init>", "(Lcom/disney/wdpro/friendsservices/model/InvitedGuestName;S)V", "getName", "()Lcom/disney/wdpro/friendsservices/model/InvitedGuestName;", "setName", "(Lcom/disney/wdpro/friendsservices/model/InvitedGuestName;)V", "getAge", "()S", "setAge", "(S)V", "component1", "component2", "copy", "equals", StringUtils.EMPTY, "other", "hashCode", StringUtils.EMPTY, "toString", StringUtils.EMPTY, "friends-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class InvitedGuestProfile {
    private short age;

    @Nullable
    private InvitedGuestName name;

    /* JADX WARN: Illegal instructions before constructor call */
    public InvitedGuestProfile() {
        InvitedGuestName invitedGuestName = null;
        this(invitedGuestName, (short) 0, 3, invitedGuestName);
    }

    public static /* synthetic */ InvitedGuestProfile copy$default(InvitedGuestProfile invitedGuestProfile, InvitedGuestName invitedGuestName, short s, int i, Object obj) {
        if ((i & 1) != 0) {
            invitedGuestName = invitedGuestProfile.name;
        }
        if ((i & 2) != 0) {
            s = invitedGuestProfile.age;
        }
        return invitedGuestProfile.copy(invitedGuestName, s);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final InvitedGuestName getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final short getAge() {
        return this.age;
    }

    @NotNull
    public final InvitedGuestProfile copy(@Nullable InvitedGuestName name, short age) {
        return new InvitedGuestProfile(name, age);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvitedGuestProfile)) {
            return false;
        }
        InvitedGuestProfile invitedGuestProfile = (InvitedGuestProfile) other;
        return Intrinsics.areEqual(this.name, invitedGuestProfile.name) && this.age == invitedGuestProfile.age;
    }

    public final short getAge() {
        return this.age;
    }

    @Nullable
    public final InvitedGuestName getName() {
        return this.name;
    }

    public int hashCode() {
        InvitedGuestName invitedGuestName = this.name;
        return ((invitedGuestName == null ? 0 : invitedGuestName.hashCode()) * 31) + Short.hashCode(this.age);
    }

    public final void setAge(short s) {
        this.age = s;
    }

    public final void setName(@Nullable InvitedGuestName invitedGuestName) {
        this.name = invitedGuestName;
    }

    @NotNull
    public String toString() {
        return "InvitedGuestProfile(name=" + this.name + ", age=" + ((int) this.age) + ")";
    }

    public InvitedGuestProfile(@Nullable InvitedGuestName invitedGuestName, short s) {
        this.name = invitedGuestName;
        this.age = s;
    }

    public /* synthetic */ InvitedGuestProfile(InvitedGuestName invitedGuestName, short s, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : invitedGuestName, (i & 2) != 0 ? (short) 0 : s);
    }
}
