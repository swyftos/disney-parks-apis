package com.disney.wdpro.service.model;

import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.google.common.base.Predicate;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserIdentification.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\u0018H\u0002J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\b8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0006¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/service/model/UserIdentification;", "Ljava/io/Serializable;", "()V", "formattedXid", "", "getFormattedXid", "()Ljava/lang/String;", "guestIdentifiers", "", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "guid", "getGuid", "isMep", "", "()Z", "pernrs", "getPernrs", "()Ljava/util/List;", "swid", "getSwid", "xid", "getXid", C4Replicator.REPLICATOR_OPTION_FILTER, "guestIdentifierPredicate", "Lcom/google/common/base/Predicate;", "getGuestIdentifier", "type", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nUserIdentification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserIdentification.kt\ncom/disney/wdpro/service/model/UserIdentification\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,47:1\n288#2,2:48\n766#2:61\n857#2,2:62\n483#3,11:50\n*S KotlinDebug\n*F\n+ 1 UserIdentification.kt\ncom/disney/wdpro/service/model/UserIdentification\n*L\n30#1:48,2\n46#1:61\n46#1:62,2\n36#1:50,11\n*E\n"})
public final class UserIdentification implements Serializable {
    private final List<GuestIdentifier> guestIdentifiers;

    public final String getGuid() {
        return getGuestIdentifier("guid");
    }

    public final String getSwid() {
        return getGuestIdentifier("swid");
    }

    public final String getXid() {
        return getGuestIdentifier("xid");
    }

    public final boolean isMep() {
        return getGuestIdentifier("pernr") != null;
    }

    private final String getGuestIdentifier(String type) {
        Object next;
        List<GuestIdentifier> list = this.guestIdentifiers;
        if (list != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals(((GuestIdentifier) next).getType(), type, true));
            GuestIdentifier guestIdentifier = (GuestIdentifier) next;
            if (guestIdentifier != null) {
                return guestIdentifier.getValue();
            }
        }
        return null;
    }

    public final String getFormattedXid() throws IOException {
        String xid = getXid();
        if (xid == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < xid.length(); i++) {
            char cCharAt = xid.charAt(i);
            if (cCharAt != '-') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "filterNotTo(StringBuilder(), predicate).toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_pernrs_$lambda$2(GuestIdentifier guestIdentifier) {
        Intrinsics.checkNotNull(guestIdentifier);
        return Intrinsics.areEqual(guestIdentifier.getType(), "pernr");
    }

    public final List<GuestIdentifier> getPernrs() {
        return filter(new Predicate() { // from class: com.disney.wdpro.service.model.UserIdentification$$ExternalSyntheticLambda0
            public final boolean apply(Object obj) {
                return UserIdentification._get_pernrs_$lambda$2((GuestIdentifier) obj);
            }
        });
    }

    private final List<GuestIdentifier> filter(Predicate<GuestIdentifier> guestIdentifierPredicate) {
        List<GuestIdentifier> list = this.guestIdentifiers;
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (guestIdentifierPredicate.apply((GuestIdentifier) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
