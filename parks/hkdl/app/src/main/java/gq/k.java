package gq;

import android.text.Html;
import android.text.Spanned;
import com.disney.wdpro.facility.model.Facility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001e\u0010\u0002\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0086\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\r\u001a\u00020\f*\u00060\u0007j\u0002`\b2\u0006\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"", "other", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroid/text/Spanned;", "e", "(Ljava/lang/String;)Landroid/text/Spanned;", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "string", "", "withSpacing", "", "b", "(Ljava/lang/StringBuilder;Ljava/lang/String;Z)V", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataType", "a", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;)Ljava/lang/String;", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class k {
    public static final String a(String str, Facility.FacilityDataType facilityDataType) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(facilityDataType, "facilityDataType");
        return str + ";entityType=" + facilityDataType.getType();
    }

    public static final void b(StringBuilder sb, String str, boolean z) {
        Intrinsics.checkNotNullParameter(sb, "<this>");
        Intrinsics.checkNotNullParameter(str, "string");
        if (!StringsKt.isBlank(sb)) {
            sb.append(",");
            if (z) {
                sb.append(" ");
            }
        }
        sb.append(str);
    }

    public static /* synthetic */ void c(StringBuilder sb, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        b(sb, str, z);
    }

    public static final String d(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "other");
        return (str == null || str.length() == 0) ? str2 : str;
    }

    public static final Spanned e(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        return spannedFromHtml;
    }
}
