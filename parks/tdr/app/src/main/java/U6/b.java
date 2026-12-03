package U6;

import Ua.s;
import android.content.Context;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: GenericsUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "Ljava/lang/reflect/Field;", "", "c", "([Ljava/lang/reflect/Field;)[Ljava/lang/String;", "Landroid/content/Context;", "a", "(Landroid/content/Context;)[Ljava/lang/String;", "pn", "Ljava/lang/Class;", "b", "(Ljava/lang/String;)Ljava/lang/Class;", "aboutlibraries-core"}, k = 2, mv = {1, 5, 1}, xi = 48)
public final class b {
    public static final String[] a(Context context) {
        t.f(context, "<this>");
        String packageName = context.getPackageName();
        t.e(packageName, "packageName");
        Class<?> clsB = b(packageName);
        Field[] fields = clsB == null ? null : clsB.getFields();
        return fields == null ? new String[0] : c(fields);
    }

    public static final Class<?> b(String str) {
        String strSubstring;
        t.f(str, "pn");
        String str2 = str;
        do {
            try {
                return Class.forName(t.n(str2, ".R$string"));
            } catch (ClassNotFoundException unused) {
                if (s.T(str2, ".", false, 2, (Object) null)) {
                    int iL0 = s.l0(str2, '.', 0, false, 6, (Object) null);
                    if (str2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    strSubstring = str2.substring(0, iL0);
                    t.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                } else {
                    strSubstring = "";
                }
                str2 = strSubstring;
            }
        } while (str2.length() > 0);
        return null;
    }

    public static final String[] c(Field[] fieldArr) {
        t.f(fieldArr, "<this>");
        ArrayList arrayList = new ArrayList(fieldArr.length);
        for (Field field : fieldArr) {
            arrayList.add(field.getName());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str = (String) obj;
            t.e(str, "it");
            if (s.T(str, "define_", false, 2, (Object) null)) {
                arrayList2.add(obj);
            }
        }
        Object[] array = arrayList2.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
