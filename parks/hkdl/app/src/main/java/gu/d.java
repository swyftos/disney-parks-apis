package gu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0004\u001a'\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "iconHex", "Lgu/x;", "glyphValidator", "", "fallback", "a", "(Ljava/lang/String;Lgu/x;C)Ljava/lang/String;", "facility-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCategoryIconResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CategoryIconResolver.kt\ncom/disney/wdpro/facilityui/util/CategoryIconResolverKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
public final class d {
    public static final String a(String str, x xVar, char c) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(str, "iconHex");
        Intrinsics.checkNotNullParameter(xVar, "glyphValidator");
        Integer intOrNull = StringsKt.toIntOrNull(str, 16);
        if (intOrNull != null && (strValueOf = String.valueOf((char) intOrNull.intValue())) != null) {
            if (!xVar.a(strValueOf)) {
                strValueOf = null;
            }
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        return String.valueOf(c);
    }

    public static /* synthetic */ String b(String str, x xVar, char c, int i, Object obj) {
        if ((i & 4) != 0) {
            c = 57857;
        }
        return a(str, xVar, c);
    }
}
