package t30;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a%\u0010\n\u001a\u00020\u0002*\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\n\u0010\t\u001a/\u0010\r\u001a\u00020\u0002*\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u00020\u0002*\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a-\u0010\u0014\u001a\u00020\u0002*\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a-\u0010\u0016\u001a\u00020\u0002*\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u0002*\u00020\u00172\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a-\u0010\u001a\u001a\u00020\u0002*\u00020\u00172\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a-\u0010\u001c\u001a\u00020\u0002*\u00020\u00172\u0006\u0010\f\u001a\u00020\u00022\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006\"\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"", "v", "", "c", "(Ljava/lang/Object;)Ljava/lang/String;", "template", "", "formatArgs", "b", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "a", "Lf30/b;", "resName", "h", "(Lf30/b;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "Landroid/content/Context;", "d", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "i", "(Ljava/lang/String;)Ljava/lang/String;", "e", "(Landroid/content/Context;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "j", "Landroidx/fragment/app/Fragment;", "f", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;)Ljava/lang/String;", "g", "(Landroidx/fragment/app/Fragment;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "k", "Lkotlin/text/Regex;", "TEMPLATE_ARG", "Lkotlin/text/Regex;", "dpay-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class f0 {
    private static final Regex TEMPLATE_ARG = new Regex("\\{\\{arg\\}\\}", RegexOption.IGNORE_CASE);

    public static final String a(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return b(str, Arrays.copyOf(objArr, objArr.length));
    }

    private static final String b(String str, Object... objArr) {
        MatchResult matchResultFind$default;
        if (objArr.length == 0) {
            return str;
        }
        for (int i = 0; i < objArr.length && (matchResultFind$default = Regex.find$default(TEMPLATE_ARG, str, 0, 2, (Object) null)) != null; i++) {
            str = StringsKt.replaceRange(str, matchResultFind$default.getRange(), c(objArr[i])).toString();
        }
        return str;
    }

    private static final String c(Object obj) {
        if ((obj instanceof Double) || (obj instanceof Float)) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            Locale locale = Locale.US;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
            String str = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(((Number) obj).doubleValue())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof Byte)) {
            return obj.toString();
        }
        return obj instanceof String ? (String) obj : obj.toString();
    }

    public static final String d(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        return h(e.INSTANCE.p(), str, new Object[0]);
    }

    public static final String e(Context context, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return h(e.INSTANCE.p(), str, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String f(Fragment fragment, String str) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return d(contextRequireContext, str);
    }

    public static final String g(Fragment fragment, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return e(contextRequireContext, str, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String h(f30.b bVar, String str, Object... objArr) {
        List<String> listA;
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        if (!StringsKt.startsWith$default(str, "payment_", false, 2, (Object) null) || (listA = e0.INSTANCE.a(str)) == null || listA.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = listA.iterator();
        if (it.hasNext()) {
            StringsKt.startsWith$default(it.next(), "content.copy.", false, 2, (Object) null);
            return "";
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return b(string, Arrays.copyOf(objArr, objArr.length));
    }

    public static final String i(String str) {
        Intrinsics.checkNotNullParameter(str, "resName");
        return h(e.INSTANCE.p(), str, new Object[0]);
    }

    public static final String j(Context context, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        return r4.b.a(e(context, str, Arrays.copyOf(objArr, objArr.length)), 0).toString();
    }

    public static final String k(Fragment fragment, String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(str, "resName");
        Intrinsics.checkNotNullParameter(objArr, "formatArgs");
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return j(contextRequireContext, str, Arrays.copyOf(objArr, objArr.length));
    }
}
