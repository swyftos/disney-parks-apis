package com.disney.wdpro.ma.das.ui.booking.jam.analytics.extensions;

import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamConflictType;
import com.disney.wdpro.ma.das.ui.booking.jam.model.DasJamGuestModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0012\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016J\u0012\u0010\u0002\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016J\u0012\u0010\u0006\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions;", "", "countEligible", "", "", "Lcom/disney/wdpro/ma/das/ui/booking/jam/model/DasJamGuestModel;", "countIneligible", "", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasJamGuestModelExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasJamGuestModelExtensions.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,18:1\n1788#2,4:19\n1788#2,4:23\n*S KotlinDebug\n*F\n+ 1 DasJamGuestModelExtensions.kt\ncom/disney/wdpro/ma/das/ui/booking/jam/analytics/extensions/DasJamGuestModelExtensions\n*L\n9#1:19,4\n11#1:23,4\n*E\n"})
public interface DasJamGuestModelExtensions {

    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int countEligible(@NotNull DasJamGuestModelExtensions dasJamGuestModelExtensions, @NotNull Set<DasJamGuestModel> set) {
            Intrinsics.checkNotNullParameter(set, "$receiver");
            return DasJamGuestModelExtensions.super.countEligible(set);
        }

        @Deprecated
        public static int countIneligible(@NotNull DasJamGuestModelExtensions dasJamGuestModelExtensions, @NotNull Set<DasJamGuestModel> set) {
            Intrinsics.checkNotNullParameter(set, "$receiver");
            return DasJamGuestModelExtensions.super.countIneligible(set);
        }

        @Deprecated
        public static int countEligible(@NotNull DasJamGuestModelExtensions dasJamGuestModelExtensions, @NotNull List<DasJamGuestModel> list) {
            Intrinsics.checkNotNullParameter(list, "$receiver");
            return DasJamGuestModelExtensions.super.countEligible(list);
        }

        @Deprecated
        public static int countIneligible(@NotNull DasJamGuestModelExtensions dasJamGuestModelExtensions, @NotNull List<DasJamGuestModel> list) {
            Intrinsics.checkNotNullParameter(list, "$receiver");
            return DasJamGuestModelExtensions.super.countIneligible(list);
        }
    }

    default int countEligible(@NotNull Set<DasJamGuestModel> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Set<DasJamGuestModel> set2 = set;
        int i = 0;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return 0;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            if (((DasJamGuestModel) it.next()).getConflictType() == DasJamConflictType.ELIGIBLE && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    default int countIneligible(@NotNull Set<DasJamGuestModel> set) {
        Intrinsics.checkNotNullParameter(set, "<this>");
        Set<DasJamGuestModel> set2 = set;
        int i = 0;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return 0;
        }
        Iterator<T> it = set2.iterator();
        while (it.hasNext()) {
            if (((DasJamGuestModel) it.next()).getConflictType() != DasJamConflictType.ELIGIBLE && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    default int countEligible(@NotNull List<DasJamGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return countEligible(CollectionsKt.toSet(list));
    }

    default int countIneligible(@NotNull List<DasJamGuestModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return countIneligible(CollectionsKt.toSet(list));
    }
}
