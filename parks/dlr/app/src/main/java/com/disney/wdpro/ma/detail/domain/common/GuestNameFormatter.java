package com.disney.wdpro.ma.detail.domain.common;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001JE\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/detail/domain/common/GuestNameFormatter;", "", "formatFullName", "", "firstName", "lastName", "isActiveAccountHolder", "", "isPrimary", "mepSerialNumber", "id", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "isValidMepSerialNumber", "ma-detail-domain_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public interface GuestNameFormatter {

    @Metadata(k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isValidMepSerialNumber(@NotNull GuestNameFormatter guestNameFormatter, @Nullable String str) {
            return GuestNameFormatter.super.isValidMepSerialNumber(str);
        }
    }

    @NotNull
    String formatFullName(@Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, boolean isPrimary, @Nullable String mepSerialNumber, @NotNull String id);

    default boolean isValidMepSerialNumber(@Nullable String mepSerialNumber) {
        if (mepSerialNumber == null) {
            return false;
        }
        try {
            return Integer.parseInt(mepSerialNumber) != 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
