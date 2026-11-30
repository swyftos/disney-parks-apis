package com.disney.wdpro.service.model;

import com.disney.wdpro.service.utils.Constants;
import com.google.common.base.t;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0018\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/service/model/UserIdentification;", "Ljava/io/Serializable;", "<init>", "()V", "", "type", "getGuestIdentifier", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/google/common/base/t;", "Lcom/disney/wdpro/service/model/GuestIdentifier;", "guestIdentifierPredicate", "", "filter", "(Lcom/google/common/base/t;)Ljava/util/List;", "guestIdentifiers", "Ljava/util/List;", "getGuid", "()Ljava/lang/String;", Constants.GUID, "getSwid", "swid", "getXid", "xid", "", "isMep", "()Z", "getFormattedXid", "formattedXid", "getPernrs", "()Ljava/util/List;", "pernrs", "profile-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserIdentification.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserIdentification.kt\ncom/disney/wdpro/service/model/UserIdentification\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,47:1\n295#2,2:48\n774#2:61\n865#2,2:62\n488#3,11:50\n*S KotlinDebug\n*F\n+ 1 UserIdentification.kt\ncom/disney/wdpro/service/model/UserIdentification\n*L\n30#1:48,2\n46#1:61\n46#1:62,2\n36#1:50,11\n*E\n"})
public final class UserIdentification implements Serializable {

    @Nullable
    private final List<GuestIdentifier> guestIdentifiers;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _get_pernrs_$lambda$0(GuestIdentifier guestIdentifier) {
        Intrinsics.checkNotNull(guestIdentifier);
        return Intrinsics.areEqual(guestIdentifier.getType(), "pernr");
    }

    private final List<GuestIdentifier> filter(t<GuestIdentifier> guestIdentifierPredicate) {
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

    @Nullable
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
        return sb.toString();
    }

    @Nullable
    public final String getGuid() {
        return getGuestIdentifier(Constants.GUID);
    }

    @NotNull
    public final List<GuestIdentifier> getPernrs() {
        return filter(new t() { // from class: com.disney.wdpro.service.model.h
            public final boolean apply(Object obj) {
                return UserIdentification._get_pernrs_$lambda$0((GuestIdentifier) obj);
            }
        });
    }

    @Nullable
    public final String getSwid() {
        return getGuestIdentifier("swid");
    }

    @Nullable
    public final String getXid() {
        return getGuestIdentifier("xid");
    }

    public final boolean isMep() {
        return getGuestIdentifier("pernr") != null;
    }
}
