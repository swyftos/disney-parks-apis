package rj;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "a", "(Ljava/lang/String;)I", "error-analysis_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class d {
    public static final int a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = 1;
            if (cCharAt < 128) {
                i++;
            } else if (cCharAt < 2048) {
                i++;
                i3 = 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i++;
                i3 = 3;
            } else {
                int i4 = i + 1;
                char cCharAt2 = i4 < str.length() ? str.charAt(i4) : (char) 0;
                if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                    i = i4;
                } else {
                    i += 2;
                    i3 = 4;
                }
            }
            i2 += i3;
        }
        return i2;
    }
}
