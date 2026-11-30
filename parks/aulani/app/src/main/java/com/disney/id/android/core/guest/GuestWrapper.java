package com.disney.id.android.core.guest;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.core.token.Token;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Guest.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/guest/GuestWrapper;", "", "oneIdGuest", "Lcom/disney/id/android/core/guest/Guest;", "<init>", "(Lcom/disney/id/android/core/guest/Guest;)V", "getOneIdGuest", "()Lcom/disney/id/android/core/guest/Guest;", "toGuest", "token", "Lcom/disney/id/android/core/token/Token;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final /* data */ class GuestWrapper {
    public static final int $stable = 8;
    private final Guest oneIdGuest;

    public static /* synthetic */ GuestWrapper copy$default(GuestWrapper guestWrapper, Guest guest, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = guestWrapper.oneIdGuest;
        }
        return guestWrapper.copy(guest);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getOneIdGuest() {
        return this.oneIdGuest;
    }

    public final GuestWrapper copy(Guest oneIdGuest) {
        Intrinsics.checkNotNullParameter(oneIdGuest, "oneIdGuest");
        return new GuestWrapper(oneIdGuest);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuestWrapper) && Intrinsics.areEqual(this.oneIdGuest, ((GuestWrapper) other).oneIdGuest);
    }

    public int hashCode() {
        return this.oneIdGuest.hashCode();
    }

    public String toString() {
        return "GuestWrapper(oneIdGuest=" + this.oneIdGuest + ")";
    }

    public GuestWrapper(Guest guest) {
        Intrinsics.checkNotNullParameter(guest, "oneIdGuest");
        this.oneIdGuest = guest;
    }

    public final Guest getOneIdGuest() {
        return this.oneIdGuest;
    }

    public final Guest toGuest(Token token) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Guest guest = this.oneIdGuest;
        List<LinkedAccount> linkedAccounts = guest.getLinkedAccounts();
        ArrayList arrayList3 = null;
        if (linkedAccounts != null) {
            List<LinkedAccount> list = linkedAccounts;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList4.add(((LinkedAccount) it.next()).copy$IdentitySDK_release());
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        List<Marketing> marketing = this.oneIdGuest.getMarketing();
        if (marketing != null) {
            List<Marketing> list2 = marketing;
            ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList5.add(Marketing.copy$default((Marketing) it2.next(), null, null, null, null, 15, null));
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        List<Entitlement> entitlements = this.oneIdGuest.getEntitlements();
        if (entitlements != null) {
            List<Entitlement> list3 = entitlements;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList6.add(((Entitlement) it3.next()).copy$IdentitySDK_release());
            }
            arrayList3 = arrayList6;
        }
        return Guest.copy$default(guest, null, arrayList, null, null, arrayList2, arrayList3, null, null, null, token, 461, null);
    }
}
