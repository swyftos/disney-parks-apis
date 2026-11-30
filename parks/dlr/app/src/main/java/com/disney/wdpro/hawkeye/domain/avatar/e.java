package com.disney.wdpro.hawkeye.domain.avatar;

import fu.Guest;
import fu.GuestResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/avatar/e;", StringUtils.EMPTY, "Lfu/q;", StringUtils.EMPTY, StringUtils.EMPTY, "c", "(Lfu/q;)Ljava/util/List;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAvatarExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAvatarExtensions.kt\ncom/disney/wdpro/hawkeye/domain/avatar/HawkeyeGuestResponseExt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,29:1\n1563#2:30\n1634#2,3:31\n1563#2:34\n1634#2,3:35\n*S KotlinDebug\n*F\n+ 1 HawkeyeAvatarExtensions.kt\ncom/disney/wdpro/hawkeye/domain/avatar/HawkeyeGuestResponseExt\n*L\n24#1:30\n24#1:31,3\n25#1:34\n25#1:35,3\n*E\n"})
public interface e {
    @NotNull
    default List<String> c(@NotNull GuestResponse guestResponse) {
        Collection collectionEmptyList;
        Collection collectionEmptyList2;
        Intrinsics.checkNotNullParameter(guestResponse, "<this>");
        Guest activeGuest = guestResponse.getActiveGuest();
        List listListOf = CollectionsKt.listOf(activeGuest != null ? activeGuest.getFavoriteCharacterId() : null);
        List<Guest> listC = guestResponse.c();
        if (listC != null) {
            List<Guest> list = listC;
            collectionEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                collectionEmptyList.add(((Guest) it.next()).getFavoriteCharacterId());
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        List<Guest> listB = guestResponse.b();
        if (listB != null) {
            List<Guest> list2 = listB;
            collectionEmptyList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                collectionEmptyList2.add(((Guest) it2.next()).getFavoriteCharacterId());
            }
        } else {
            collectionEmptyList2 = CollectionsKt.emptyList();
        }
        return CollectionsKt.filterNotNull(CollectionsKt.plus(CollectionsKt.plus(listListOf, collectionEmptyList), collectionEmptyList2));
    }
}
