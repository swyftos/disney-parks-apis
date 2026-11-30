package com.adobe.marketing.mobile.assurance.internal;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/adobe/marketing/mobile/assurance/internal/i;", "", "<init>", "()V", "", "closeCode", "Lcom/adobe/marketing/mobile/assurance/internal/f;", "a", "(I)Lcom/adobe/marketing/mobile/assurance/internal/f;", "assurance_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class i {

    @NotNull
    public static final i a = new i();

    private i() {
    }

    @JvmStatic
    @Nullable
    public static final f a(int closeCode) {
        if (closeCode == 1006) {
            return f.GENERIC_ERROR;
        }
        if (closeCode == 4400) {
            return f.CLIENT_ERROR;
        }
        switch (closeCode) {
            case 4900:
                return f.ORG_ID_MISMATCH;
            case 4901:
                return f.CONNECTION_LIMIT;
            case 4902:
                return f.EVENT_LIMIT;
            case 4903:
                return f.SESSION_DELETED;
            default:
                return null;
        }
    }
}
