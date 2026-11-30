package com.disney.wdpro.eservices_ui.commons.utils;

import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0005\u001a\f\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0001\u001a\u0006\u0010\n\u001a\u00020\u0001\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\u00012\u0006\u0010\f\u001a\u00020\u0001\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"getReservationNumberId", "", "MESSAGE_ID_LENGTH", "", "FIRST_RANDOM_BOUND", "RANDOM_BOUND", "FIRST_DIGIT", "CHAR_ZERO", "", "CHAR_ONE", "generateMessageId", "isNullOrEmptyReturn", AccessManager.DEFAULT_STATE, "resort-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class StringktKt {
    private static final char CHAR_ONE = '1';
    private static final char CHAR_ZERO = '0';
    private static final int FIRST_DIGIT = 0;
    private static final int FIRST_RANDOM_BOUND = 9;
    private static final int MESSAGE_ID_LENGTH = 11;
    private static final int RANDOM_BOUND = 10;

    @NotNull
    public static final String generateMessageId() {
        Random random = new Random();
        char[] cArr = new char[11];
        cArr[0] = (char) (random.nextInt(9) + 49);
        for (int i = 1; i < 11; i++) {
            cArr[i] = (char) (random.nextInt(10) + 48);
        }
        return new String(cArr);
    }

    @NotNull
    public static final String getReservationNumberId(@Nullable String str) {
        return str + ";type=RESORT";
    }

    @NotNull
    public static final String isNullOrEmptyReturn(@Nullable String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str2, AccessManager.DEFAULT_STATE);
        return (str == null || str.length() == 0) ? str2 : str;
    }
}
