package com.disney.wdpro.service.util;

import com.couchbase.lite.internal.core.C4Constants;
import java.time.LocalDate;
import java.time.Period;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/service/util/ProfileUtils;", "", "<init>", "()V", "", "dateOfBirth", "", "calculateAge", "(Ljava/lang/String;)I", "Ljava/time/LocalDate;", "(Ljava/time/LocalDate;)I", "profile-services_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileUtils {
    public static final ProfileUtils INSTANCE = new ProfileUtils();

    private ProfileUtils() {
    }

    @JvmStatic
    public static final int calculateAge(String dateOfBirth) {
        try {
            ProfileUtils profileUtils = INSTANCE;
            LocalDate localDate = LocalDate.parse(dateOfBirth);
            Intrinsics.checkNotNullExpressionValue(localDate, "parse(dateOfBirth)");
            return profileUtils.calculateAge(localDate);
        } catch (RuntimeException unused) {
            return 0;
        }
    }

    public final int calculateAge(LocalDate dateOfBirth) {
        Intrinsics.checkNotNullParameter(dateOfBirth, "dateOfBirth");
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
