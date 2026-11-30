package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.token.Token;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nJ\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/disney/id/android/core/guest/GuestWrapper;", C4Constants.LogDomain.DEFAULT, "oneIdGuest", "Lcom/disney/id/android/core/guest/Guest;", "<init>", "(Lcom/disney/id/android/core/guest/Guest;)V", "getOneIdGuest", "()Lcom/disney/id/android/core/guest/Guest;", "toGuest", "token", "Lcom/disney/id/android/core/token/Token;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/GuestWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,443:1\n1563#2:444\n1634#2,3:445\n1563#2:448\n1634#2,3:449\n1563#2:452\n1634#2,3:453\n*S KotlinDebug\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/GuestWrapper\n*L\n70#1:444\n70#1:445,3\n71#1:448\n71#1:449,3\n72#1:452\n72#1:453,3\n*E\n"})
public final /* data */ class GuestWrapper {
    public static final int $stable = 8;

    @SerializedName("oneIdGuest")
    @NotNull
    private final Guest oneIdGuest;

    public GuestWrapper(@NotNull Guest guest) {
        Intrinsics.checkNotNullParameter(guest, "oneIdGuest");
        this.oneIdGuest = guest;
    }

    public static /* synthetic */ GuestWrapper copy$default(GuestWrapper guestWrapper, Guest guest, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = guestWrapper.oneIdGuest;
        }
        return guestWrapper.copy(guest);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getOneIdGuest() {
        return this.oneIdGuest;
    }

    @NotNull
    public final GuestWrapper copy(@NotNull Guest oneIdGuest) {
        Intrinsics.checkNotNullParameter(oneIdGuest, "oneIdGuest");
        return new GuestWrapper(oneIdGuest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GuestWrapper) && Intrinsics.areEqual(this.oneIdGuest, ((GuestWrapper) other).oneIdGuest);
    }

    @NotNull
    public final Guest getOneIdGuest() {
        return this.oneIdGuest;
    }

    public int hashCode() {
        return this.oneIdGuest.hashCode();
    }

    @NotNull
    public final Guest toGuest(@Nullable Token token) {
        ArrayList arrayList;
        ArrayList arrayList2;
        Guest guest = this.oneIdGuest;
        List<LinkedAccount> linkedAccounts = guest.getLinkedAccounts();
        ArrayList arrayList3 = null;
        if (linkedAccounts != null) {
            List<LinkedAccount> list = linkedAccounts;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((LinkedAccount) it.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList = null;
        }
        List<Marketing> marketing = this.oneIdGuest.getMarketing();
        if (marketing != null) {
            List<Marketing> list2 = marketing;
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Marketing.copy$default((Marketing) it2.next(), null, null, null, null, 15, null));
            }
        } else {
            arrayList2 = null;
        }
        List<Entitlement> entitlements = this.oneIdGuest.getEntitlements();
        if (entitlements != null) {
            List<Entitlement> list3 = entitlements;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((Entitlement) it3.next()).copy$IdentitySDK_release());
            }
        }
        return Guest.copy$default(guest, null, arrayList, null, null, arrayList2, arrayList3, null, null, null, token, null, 1485, null);
    }

    @NotNull
    public String toString() {
        return "GuestWrapper(oneIdGuest=" + this.oneIdGuest + ")";
    }
}
