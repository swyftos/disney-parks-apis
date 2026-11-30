package apptentive.com.android.feedback.utils;

import android.util.Patterns;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.xdata.FormField;
import org.json.JSONObject;

/* JADX INFO: compiled from: StringUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u001e\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006H\u0000\u001a\u0019\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0000¨\u0006\u000f"}, d2 = {"containsLinks", "", "text", "", "createStringTable", "rows", "", "", "", "parseInt", "", "value", "(Ljava/lang/String;)Ljava/lang/Integer;", "parseJsonField", FormField.ELEMENT, "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StringUtilsKt {
    public static final String createStringTable(List<Object[]> rows) {
        Intrinsics.checkNotNullParameter(rows, "rows");
        List<Object[]> list = rows;
        ArrayList<List> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object[] objArr = (Object[]) it.next();
            ArrayList arrayList2 = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                int length = String.valueOf(obj).length();
                if (length > 8000) {
                    obj = "Skipping printing of large item of size: " + length + " bytes ";
                }
                arrayList2.add(obj);
            }
            arrayList.add(arrayList2);
        }
        int size = ((List) arrayList.get(0)).size();
        int[] iArr = new int[size];
        for (List list2 : arrayList) {
            int size2 = list2.size();
            for (int i = 0; i < size2; i++) {
                iArr[i] = Math.max(iArr[i], String.valueOf(list2.get(i)).length());
            }
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += iArr[i3];
        }
        int i4 = i2 + (!(size == 0) ? (size - 1) * 3 : 0);
        while (true) {
            int i5 = i4 - 1;
            if (i4 <= 0) {
                break;
            }
            sb.append('-');
            i4 = i5;
        }
        StringBuilder sb2 = new StringBuilder(sb);
        for (List list3 : arrayList) {
            sb2.append("\n");
            int size3 = list3.size();
            for (int i6 = 0; i6 < size3; i6++) {
                if (i6 > 0) {
                    sb2.append(" | ");
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(list3.get(i6));
                sb3.append('-');
                sb3.append(iArr[i6]);
                sb3.append('s');
                sb2.append(sb3.toString());
            }
        }
        sb2.append("\n");
        sb2.append((CharSequence) sb);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    public static final Integer parseInt(String str) {
        if (str != null) {
            try {
                return Integer.valueOf(str);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final String parseJsonField(String str, String field) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(field, "field");
        try {
            String strOptString = new JSONObject(str).optString(field);
            Intrinsics.checkNotNullExpressionValue(strOptString, "{\n        val json = JSO…on.optString(field)\n    }");
            return strOptString;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final boolean containsLinks(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (Patterns.WEB_URL.matcher(text).find() || Patterns.EMAIL_ADDRESS.matcher(text).find()) {
            return true;
        }
        return Patterns.PHONE.matcher(text).find();
    }
}
