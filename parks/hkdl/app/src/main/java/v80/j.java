package v80;

import com.disney.wdpro.facility.localization.GlueTextDataMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\r\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lv80/j;", "", "<init>", "()V", "", "docType", "Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "a", "(I)Lcom/disney/wdpro/facility/localization/GlueTextDataMap;", "Lbp/l;", "glueTextUtil", "", "key", "b", "(Lbp/l;Ljava/lang/String;I)Ljava/lang/String;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j {
    public static final j INSTANCE = new j();

    private j() {
    }

    @JvmStatic
    public static final GlueTextDataMap a(int docType) {
        if (docType == 0) {
            return yo.b.Companion.c();
        }
        if (docType == 1) {
            return yo.b.Companion.b();
        }
        if (docType != 2) {
            return docType != 3 ? yo.b.Companion.c() : yo.b.Companion.d();
        }
        return yo.b.Companion.a();
    }

    @JvmStatic
    public static final String b(bp.l glueTextUtil, String key, int docType) {
        Intrinsics.checkNotNullParameter(glueTextUtil, "glueTextUtil");
        Intrinsics.checkNotNullParameter(key, "key");
        String strD = glueTextUtil.d(key, a(docType));
        return (strD.length() <= 0 || Intrinsics.areEqual(strD, key)) ? key : strD;
    }
}
