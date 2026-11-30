package com.disney.wdpro.ma.support.jam;

import android.os.Parcelable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/jam/MAJamConflictType;", "Landroid/os/Parcelable;", "hasNoConflict", "", "hasConflict", "ma-jam_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MAJamConflictType extends Parcelable {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean hasNoConflict(@NotNull MAJamConflictType mAJamConflictType) {
            return MAJamConflictType.super.hasNoConflict();
        }
    }

    boolean hasConflict();

    default boolean hasNoConflict() {
        return !hasConflict();
    }
}
