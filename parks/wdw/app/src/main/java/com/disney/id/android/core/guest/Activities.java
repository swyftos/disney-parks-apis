package com.disney.id.android.core.guest;

import com.couchbase.lite.internal.core.C4Constants;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\nJ\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\t\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/id/android/core/guest/Activities;", C4Constants.LogDomain.DEFAULT, "activities", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/guest/ActivityItem;", "<init>", "(Ljava/util/List;)V", "getActivities", "()Ljava/util/List;", "copy", "copy$IdentitySDK_release", "component1", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nGuest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/Activities\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,443:1\n1563#2:444\n1634#2,3:445\n*S KotlinDebug\n*F\n+ 1 Guest.kt\ncom/disney/id/android/core/guest/Activities\n*L\n403#1:444\n403#1:445,3\n*E\n"})
public final /* data */ class Activities {
    public static final int $stable = 8;

    @SerializedName("activities")
    @Nullable
    private final List<ActivityItem> activities;

    public Activities(@Nullable List<ActivityItem> list) {
        this.activities = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Activities copy$default(Activities activities, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = activities.activities;
        }
        return activities.copy(list);
    }

    @Nullable
    public final List<ActivityItem> component1() {
        return this.activities;
    }

    @NotNull
    public final Activities copy(@Nullable List<ActivityItem> activities) {
        return new Activities(activities);
    }

    @NotNull
    public final Activities copy$IdentitySDK_release() {
        ArrayList arrayList;
        List<ActivityItem> list = this.activities;
        if (list != null) {
            List<ActivityItem> list2 = list;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ActivityItem) it.next()).copy$IdentitySDK_release());
            }
        } else {
            arrayList = null;
        }
        return new Activities(arrayList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Activities) && Intrinsics.areEqual(this.activities, ((Activities) other).activities);
    }

    @Nullable
    public final List<ActivityItem> getActivities() {
        return this.activities;
    }

    public int hashCode() {
        List<ActivityItem> list = this.activities;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "Activities(activities=" + this.activities + ")";
    }
}
