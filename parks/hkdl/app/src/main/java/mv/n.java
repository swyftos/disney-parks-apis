package mv;

import android.text.Html;
import android.text.Spanned;
import com.disney.id.android.OneIDSCALPController;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/text/Spanned;", "b", "(Ljava/lang/String;)Landroid/text/Spanned;", OneIDSCALPController.USE_VERSION_DEFAULT, "", "c", "(Ljava/lang/String;Ljava/lang/String;)I", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "StringUtils")
@SourceDebugExtension({"SMAP\nStringExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExt.kt\ncom/disney/wdpro/fnb/commons/util/StringUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class n {
    public static final String a(String str) {
        List listSplit$default;
        String str2 = (str == null || (listSplit$default = StringsKt.split$default(str, new String[]{";"}, false, 0, 6, (Object) null)) == null) ? null : (String) CollectionsKt.firstOrNull(listSplit$default);
        return str2 == null ? "" : str2;
    }

    public static final Spanned b(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Spanned spannedFromHtml = Html.fromHtml(str, 0);
        Intrinsics.checkNotNullExpressionValue(spannedFromHtml, "fromHtml(...)");
        CharSequence charSequenceTrim = StringsKt.trim(spannedFromHtml);
        Intrinsics.checkNotNull(charSequenceTrim, "null cannot be cast to non-null type android.text.Spanned");
        return (Spanned) charSequenceTrim;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final int c(String str, String str2) {
        long j;
        Intrinsics.checkNotNullParameter(str2, OneIDSCALPController.USE_VERSION_DEFAULT);
        if (str != null) {
            try {
                try {
                    if (str.length() == 0) {
                        str = str2;
                    }
                    j = Long.parseLong(str, 16);
                } catch (Exception unused) {
                    j = 0;
                }
            } catch (Exception unused2) {
                j = Long.parseLong(str2, 16);
            }
        } else {
            str = str2;
            j = Long.parseLong(str, 16);
        }
        return (int) j;
    }
}
