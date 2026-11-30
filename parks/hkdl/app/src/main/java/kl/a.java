package kl;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lbl/a;", C4Constants.LogDomain.DEFAULT, "index", C4Constants.LogDomain.DEFAULT, "templateNameId", "a", "(Lbl/a;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "hkdl-fulfillment_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a {
    public static final String a(bl.a aVar, Integer num, String str) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        String value = aVar.getValue();
        if (num != null) {
            value = StringsKt.replace$default(value, "{#}", String.valueOf(num.intValue()), false, 4, (Object) null);
        }
        String str2 = value;
        return str != null ? StringsKt.replace$default(str2, "{template}", str, false, 4, (Object) null) : str2;
    }

    public static /* synthetic */ String b(bl.a aVar, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        return a(aVar, num, str);
    }
}
