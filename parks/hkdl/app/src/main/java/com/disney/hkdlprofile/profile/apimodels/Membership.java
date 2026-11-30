package com.disney.hkdlprofile.profile.apimodels;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\t\u0010\u001a\u001a\u00020\u000bHÆ\u0003JA\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006 "}, d2 = {"Lcom/disney/hkdlprofile/profile/apimodels/Membership;", "", "cards", "", "Lcom/disney/hkdlprofile/profile/apimodels/Card;", "lastName", "", "firstName", "isPrimary", "", "number", "", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZI)V", "getCards", "()Ljava/util/List;", "getLastName", "()Ljava/lang/String;", "getFirstName", "()Z", "getNumber", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Membership {
    private final List<Card> cards;
    private final String firstName;
    private final boolean isPrimary;
    private final String lastName;
    private final int number;

    public Membership(List<Card> list, String str, String str2, boolean z, int i) {
        Intrinsics.checkNotNullParameter(list, "cards");
        Intrinsics.checkNotNullParameter(str, "lastName");
        Intrinsics.checkNotNullParameter(str2, "firstName");
        this.cards = list;
        this.lastName = str;
        this.firstName = str2;
        this.isPrimary = z;
        this.number = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Membership copy$default(Membership membership, List list, String str, String str2, boolean z, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = membership.cards;
        }
        if ((i2 & 2) != 0) {
            str = membership.lastName;
        }
        if ((i2 & 4) != 0) {
            str2 = membership.firstName;
        }
        if ((i2 & 8) != 0) {
            z = membership.isPrimary;
        }
        if ((i2 & 16) != 0) {
            i = membership.number;
        }
        int i3 = i;
        String str3 = str2;
        return membership.copy(list, str, str3, z, i3);
    }

    public final List<Card> component1() {
        return this.cards;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsPrimary() {
        return this.isPrimary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getNumber() {
        return this.number;
    }

    public final Membership copy(List<Card> cards, String lastName, String firstName, boolean isPrimary, int number) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        return new Membership(cards, lastName, firstName, isPrimary, number);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Membership)) {
            return false;
        }
        Membership membership = (Membership) other;
        return Intrinsics.areEqual(this.cards, membership.cards) && Intrinsics.areEqual(this.lastName, membership.lastName) && Intrinsics.areEqual(this.firstName, membership.firstName) && this.isPrimary == membership.isPrimary && this.number == membership.number;
    }

    public final List<Card> getCards() {
        return this.cards;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final int getNumber() {
        return this.number;
    }

    public int hashCode() {
        return (((((((this.cards.hashCode() * 31) + this.lastName.hashCode()) * 31) + this.firstName.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + Integer.hashCode(this.number);
    }

    public final boolean isPrimary() {
        return this.isPrimary;
    }

    public String toString() {
        return "Membership(cards=" + this.cards + ", lastName=" + this.lastName + ", firstName=" + this.firstName + ", isPrimary=" + this.isPrimary + ", number=" + this.number + ")";
    }
}
