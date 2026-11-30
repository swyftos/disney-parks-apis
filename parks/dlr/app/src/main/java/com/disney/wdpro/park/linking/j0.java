package com.disney.wdpro.park.linking;

import com.disney.wdpro.park.activities.hybrid.ContactUsHybridActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0002*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", ContactUsHybridActivity.CONTACT_US_URL_CATEGORY_PARAM, "Ly70/b;", "a", "(Ljava/lang/String;Ljava/lang/String;)Ly70/b;", "park-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class j0 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Nullable
    public static final y70.b a(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        switch (str.hashCode()) {
            case -2052798102:
                if (!str.equals("LEVELN")) {
                    return null;
                }
                break;
            case -1820631284:
                if (!str.equals("TICKET")) {
                    return null;
                }
                break;
            case 83301005:
                if (str.equals("XBAND")) {
                    return Intrinsics.areEqual(str2, "BAND_PLUS") ? y70.b.MAGICBAND_VALIDATOR : y70.b.TICKETS_AND_PASSES_VALIDATOR;
                }
                return null;
            case 1939425571:
                if (str.equals("PHOTOPASS")) {
                    return y70.b.PHOTOPASS_VALIDATOR;
                }
                return null;
            default:
                return null;
        }
        return y70.b.TICKETS_AND_PASSES_VALIDATOR;
    }
}
