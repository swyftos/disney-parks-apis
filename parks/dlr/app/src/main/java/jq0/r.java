package jq0;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"getNonBlankProperty", "", "Ljava/util/Properties;", "propertyName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class r {
    public static int a = 84;
    public static int b = 0;
    public static int c = 1;
    public static int d = 2;

    public static int a() {
        return 89;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(Properties properties, String str) {
        boolean z;
        String property = properties.getProperty(str);
        if (property == null || StringsKt.isBlank(property)) {
            int i = a;
            if (((c + i) * i) % d != b) {
                a = a();
                b = 80;
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNullExpressionValue(property, ServicesConstants.VALUE);
            return property;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("A value is required for property \"" + str + "\"");
        int iA = a();
        if ((iA * (c + iA)) % d == 0) {
            throw illegalArgumentException;
        }
        a = 6;
        b = a();
        throw illegalArgumentException;
    }
}
