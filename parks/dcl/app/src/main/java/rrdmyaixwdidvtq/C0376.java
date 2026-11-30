package rrdmyaixwdidvtq;

import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.αίααααί, reason: contains not printable characters */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¨\u0006\u0004"}, d2 = {"getNonBlankProperty", "", "Ljava/util/Properties;", "propertyName", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class C0376 {

    /* JADX INFO: renamed from: ї04570457ї045704570457, reason: contains not printable characters */
    public static int f317504570457045704570457 = 0;

    /* JADX INFO: renamed from: ї0457ї0457045704570457, reason: contains not printable characters */
    public static int f317604570457045704570457 = 2;

    /* JADX INFO: renamed from: її0457ї045704570457, reason: contains not printable characters */
    public static int f31770457045704570457 = 84;

    /* JADX INFO: renamed from: їїї0457045704570457, reason: contains not printable characters */
    public static int f31780457045704570457 = 1;

    /* JADX INFO: renamed from: її04570457045704570457, reason: contains not printable characters */
    public static int m965904570457045704570457() {
        return 89;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ѯѯ046Fѯѯѯѯ, reason: contains not printable characters */
    public static final String m9661046F(Properties properties, String str) {
        boolean z;
        String value = properties.getProperty(str);
        if (value == null || StringsKt.isBlank(value)) {
            int i = f31770457045704570457;
            if (((f31780457045704570457 + i) * i) % f317604570457045704570457 != f317504570457045704570457) {
                f31770457045704570457 = m965904570457045704570457();
                f317504570457045704570457 = 80;
            }
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            Intrinsics.checkNotNullExpressionValue(value, "value");
            return value;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("A value is required for property \"" + str + "\"");
        int iM965904570457045704570457 = m965904570457045704570457();
        if ((iM965904570457045704570457 * (f31780457045704570457 + iM965904570457045704570457)) % f317604570457045704570457 == 0) {
            throw illegalArgumentException;
        }
        f31770457045704570457 = 6;
        f317504570457045704570457 = m965904570457045704570457();
        throw illegalArgumentException;
    }
}
