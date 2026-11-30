package com.disney.commerce.hkdlcommercelib.repos.database;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/repos/database/CommerceRoomConverter;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "toDate", "Ljava/util/Date;", "dateLong", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/Long;)Ljava/util/Date;", "fromDate", MethodChannelParams.DATE, "(Ljava/util/Date;)Ljava/lang/Long;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nCommerceRoomConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommerceRoomConverter.kt\ncom/disney/commerce/hkdlcommercelib/repos/database/CommerceRoomConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,18:1\n1#2:19\n*E\n"})
public final class CommerceRoomConverter {
    public static final int $stable = 0;

    public final Long fromDate(Date date) {
        if (date != null) {
            return Long.valueOf(date.getTime());
        }
        return null;
    }

    public final Date toDate(Long dateLong) {
        if (dateLong != null) {
            return new Date(dateLong.longValue());
        }
        return null;
    }
}
