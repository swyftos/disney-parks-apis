package Q6;

import android.content.Context;
import android.content.pm.PackageInfo;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ContextExtension.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0010\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "Landroid/content/pm/PackageInfo;", "c", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "", "aString", "", "d", "(Landroid/content/Context;Ljava/lang/String;)I", "e", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "", "value", "resName", "a", "(Landroid/content/Context;Ljava/lang/Boolean;Ljava/lang/String;)Ljava/lang/Boolean;", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "aboutlibraries-core"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class a {
    public static final Boolean a(Context context, Boolean bool, String resName) {
        C4448t.f(context, "<this>");
        C4448t.f(resName, "resName");
        if (bool != null) {
            return bool;
        }
        String strE = e(context, resName);
        if (strE.length() <= 0) {
            return null;
        }
        try {
            return Boolean.valueOf(Boolean.parseBoolean(strE));
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String b(Context context, String str, String resName) {
        C4448t.f(context, "<this>");
        C4448t.f(resName, "resName");
        if (str != null) {
            return str;
        }
        String strE = e(context, resName);
        if (strE.length() > 0) {
            return strE;
        }
        return null;
    }

    public static final PackageInfo c(Context context) {
        C4448t.f(context, "<this>");
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final int d(Context context, String aString) {
        C4448t.f(context, "<this>");
        C4448t.f(aString, "aString");
        return context.getResources().getIdentifier(aString, "raw", context.getPackageName());
    }

    public static final String e(Context context, String aString) {
        C4448t.f(context, "<this>");
        C4448t.f(aString, "aString");
        int identifier = context.getResources().getIdentifier(aString, "string", context.getPackageName());
        if (identifier == 0) {
            return "";
        }
        String string = context.getString(identifier);
        C4448t.e(string, "{\n        getString(resId)\n    }");
        return string;
    }
}
