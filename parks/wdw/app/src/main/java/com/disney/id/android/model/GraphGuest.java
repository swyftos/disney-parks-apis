package com.disney.id.android.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.guest.Entitlement;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.GuestWrapper;
import com.disney.id.android.core.guest.LinkedAccount;
import com.disney.id.android.core.guest.Marketing;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/model/GraphGuest;", C4Constants.LogDomain.DEFAULT, "oneIDGuest", "Lcom/disney/id/android/core/guest/Guest;", "<init>", "(Lcom/disney/id/android/core/guest/Guest;)V", "getOneIDGuest", "()Lcom/disney/id/android/core/guest/Guest;", "toGuestWrapper", "Lcom/disney/id/android/core/guest/GuestWrapper;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuestResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuestResponse.kt\ncom/disney/id/android/model/GraphGuest\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,39:1\n1563#2:40\n1634#2,3:41\n1563#2:44\n1634#2,3:45\n1563#2:48\n1634#2,3:49\n*S KotlinDebug\n*F\n+ 1 GuestResponse.kt\ncom/disney/id/android/model/GraphGuest\n*L\n32#1:40\n32#1:41,3\n33#1:44\n33#1:45,3\n34#1:48\n34#1:49,3\n*E\n"})
public final /* data */ class GraphGuest {
    public static final int $stable = 8;

    @SerializedName("oneIDGuest")
    @Nullable
    private final Guest oneIDGuest;

    public GraphGuest(@Nullable Guest guest) {
        this.oneIDGuest = guest;
    }

    public static /* synthetic */ GraphGuest copy$default(GraphGuest graphGuest, Guest guest, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = graphGuest.oneIDGuest;
        }
        return graphGuest.copy(guest);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getOneIDGuest() {
        return this.oneIDGuest;
    }

    @NotNull
    public final GraphGuest copy(@Nullable Guest oneIDGuest) {
        return new GraphGuest(oneIDGuest);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GraphGuest) && Intrinsics.areEqual(this.oneIDGuest, ((GraphGuest) other).oneIDGuest);
    }

    @Nullable
    public final Guest getOneIDGuest() {
        return this.oneIDGuest;
    }

    public int hashCode() {
        Guest guest = this.oneIDGuest;
        if (guest == null) {
            return 0;
        }
        return guest.hashCode();
    }

    @Nullable
    public final GuestWrapper toGuestWrapper() {
        ArrayList arrayList;
        ArrayList arrayList2;
        Guest guest = this.oneIDGuest;
        ArrayList arrayList3 = null;
        if (guest == null) {
            return null;
        }
        List<LinkedAccount> linkedAccounts = guest.getLinkedAccounts();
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
        List<Marketing> marketing = guest.getMarketing();
        if (marketing != null) {
            List<Marketing> list2 = marketing;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList4.add(Marketing.copy$default((Marketing) it2.next(), null, null, null, null, 15, null));
            }
            arrayList2 = arrayList4;
        } else {
            arrayList2 = null;
        }
        List<Entitlement> entitlements = guest.getEntitlements();
        if (entitlements != null) {
            List<Entitlement> list3 = entitlements;
            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((Entitlement) it3.next()).copy$IdentitySDK_release());
            }
        }
        return new GuestWrapper(Guest.copy$default(guest, null, arrayList, null, null, arrayList2, arrayList3, null, null, null, null, null, 1997, null));
    }

    @NotNull
    public String toString() {
        return "GraphGuest(oneIDGuest=" + this.oneIDGuest + ")";
    }
}
