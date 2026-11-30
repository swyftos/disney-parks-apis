package com.disney.wdpro.fnb.commons.util;

import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.service.model.Profile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\b\u001a#\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/service/model/Profile;", StringUtils.EMPTY, "d", "(Lcom/disney/wdpro/service/model/Profile;)Z", "Lcom/disney/wdpro/commons/x;", "time", StringUtils.EMPTY, "b", "(Lcom/disney/wdpro/service/model/Profile;Lcom/disney/wdpro/commons/x;)Ljava/lang/String;", "profile", "a", "Ljava/util/Date;", "date", "now", StringUtils.EMPTY, "c", "(Ljava/util/Date;Ljava/util/Date;)J", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProfileExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileExt.kt\ncom/disney/wdpro/fnb/commons/util/ProfileExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,84:1\n1563#2:85\n1634#2,3:86\n774#2:89\n865#2,2:90\n1869#2,2:92\n774#2:94\n865#2,2:95\n1869#2,2:97\n295#2,2:99\n*S KotlinDebug\n*F\n+ 1 ProfileExt.kt\ncom/disney/wdpro/fnb/commons/util/ProfileExtKt\n*L\n14#1:85\n14#1:86,3\n61#1:89\n61#1:90,2\n61#1:92,2\n65#1:94\n65#1:95,2\n65#1:97,2\n76#1:99,2\n*E\n"})
public final class w {
    private static final String a(Profile profile, com.disney.wdpro.commons.x xVar) {
        Object next;
        Date date;
        String str;
        List phones;
        List addresses;
        HashMap map = new HashMap();
        if (profile != null && (addresses = profile.getAddresses()) != null) {
            ArrayList<Address> arrayList = new ArrayList();
            for (Object obj : addresses) {
                if (((Address) obj).getDateLastModified() != null) {
                    arrayList.add(obj);
                }
            }
            for (Address address : arrayList) {
                map.put(address.getDateLastModified(), Long.valueOf(c(address.getDateLastModified(), xVar.w())));
            }
        }
        if (profile != null && (phones = profile.getPhones()) != null) {
            ArrayList<Phone> arrayList2 = new ArrayList();
            for (Object obj2 : phones) {
                if (((Phone) obj2).getDateLastModified() != null) {
                    arrayList2.add(obj2);
                }
            }
            for (Phone phone : arrayList2) {
                map.put(phone.getDateLastModified(), Long.valueOf(c(phone.getDateLastModified(), xVar.w())));
            }
        }
        if (map.isEmpty()) {
            return StringUtils.EMPTY;
        }
        Collection collectionValues = map.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List listSorted = CollectionsKt.sorted(CollectionsKt.toList(collectionValues));
        Iterator it = MapsKt.toList(map).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            long jLongValue = ((Number) ((Pair) next).getSecond()).longValue();
            Long l = (Long) listSorted.get(0);
            if (l != null && jLongValue == l.longValue()) {
                break;
            }
        }
        Pair pair = (Pair) next;
        return (pair == null || (date = (Date) pair.getFirst()) == null || (str = xVar.y().format(date)) == null) ? StringUtils.EMPTY : str;
    }

    @NotNull
    public static final String b(@Nullable Profile profile, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        return a(profile, xVar);
    }

    private static final long c(Date date, Date date2) {
        return (date2 != null ? date2.getTime() : Long.MAX_VALUE) - (date != null ? date.getTime() : Long.MAX_VALUE);
    }

    public static final boolean d(@Nullable Profile profile) {
        Boolean emailVerified;
        if (profile == null || (emailVerified = profile.getEmailVerified()) == null) {
            return false;
        }
        return emailVerified.booleanValue();
    }
}
