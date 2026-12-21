package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίααααί, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"getNonBlankProperty", "", "Ljava/util/Properties;", "propertyName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class C0143 {

    /* JADX INFO: renamed from: ї04570457ї045704570457, reason: contains not printable characters */
    public static int f51204570457045704570457 = 0;

    /* JADX INFO: renamed from: ї0457ї0457045704570457, reason: contains not printable characters */
    public static int f51304570457045704570457 = 2;

    /* JADX INFO: renamed from: її0457ї045704570457, reason: contains not printable characters */
    public static int f5140457045704570457 = 84;

    /* JADX INFO: renamed from: їїї0457045704570457, reason: contains not printable characters */
    public static int f5150457045704570457 = 1;

    /* JADX INFO: renamed from: її04570457045704570457, reason: contains not printable characters */
    public static int m232904570457045704570457() {
        return 89;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ѯѯ046Fѯѯѯѯ, reason: contains not printable characters */
    public static final String m2331046F(Properties properties, String str) {
        boolean z;
        String property = properties.getProperty(str);
        if (property == null || StringsKt.isBlank(property)) {
            int i = f5140457045704570457;
            if (((f5150457045704570457 + i) * i) % f51304570457045704570457 != f51204570457045704570457) {
                f5140457045704570457 = m232904570457045704570457();
                f51204570457045704570457 = 80;
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNullExpressionValue(property, "value");
            return property;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("A value is required for property \"" + str + "\"");
        int iM232904570457045704570457 = m232904570457045704570457();
        if ((iM232904570457045704570457 * (f5150457045704570457 + iM232904570457045704570457)) % f51304570457045704570457 == 0) {
            throw illegalArgumentException;
        }
        f5140457045704570457 = 6;
        f51204570457045704570457 = m232904570457045704570457();
        throw illegalArgumentException;
    }
}
