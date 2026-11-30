package com.assaabloy.mobilekeys.api.internal.n;

import com.assaabloy.mobilekeys.api.MobileKeysApiAdditionalErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysApiErrorCode;
import com.assaabloy.mobilekeys.api.MobileKeysException;
import com.assaabloy.seos.access.apdu.StatusWord;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d extends MobileKeysException {

    @NotNull
    public final StatusWord a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str, @NotNull StatusWord statusWord, @NotNull MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        this(str, (Throwable) null, statusWord, mobileKeysApiAdditionalErrorCode);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(statusWord, "");
        Intrinsics.checkNotNullParameter(mobileKeysApiAdditionalErrorCode, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str, @Nullable Throwable th2, @NotNull StatusWord statusWord, @NotNull MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        super(str, MobileKeysApiErrorCode.INTERNAL_ERROR, th2, statusWord, mobileKeysApiAdditionalErrorCode);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(statusWord, "");
        Intrinsics.checkNotNullParameter(mobileKeysApiAdditionalErrorCode, "");
        this.a = statusWord;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull String str, @NotNull MobileKeysException mobileKeysException, @NotNull StatusWord statusWord, @NotNull MobileKeysApiAdditionalErrorCode mobileKeysApiAdditionalErrorCode) {
        super(str, mobileKeysException.getErrorCode(), mobileKeysException, statusWord, mobileKeysApiAdditionalErrorCode);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(mobileKeysException, "");
        Intrinsics.checkNotNullParameter(statusWord, "");
        Intrinsics.checkNotNullParameter(mobileKeysApiAdditionalErrorCode, "");
        this.a = statusWord;
    }
}
