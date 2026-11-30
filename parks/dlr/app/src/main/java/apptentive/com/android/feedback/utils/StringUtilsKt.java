package apptentive.com.android.feedback.utils;

import android.util.Patterns;
import apptentive.com.android.core.w;
import apptentive.com.android.feedback.ApptentiveConfiguration;
import apptentive.com.android.feedback.ApptentiveRegion;
import apptentive.com.android.feedback.Constants;
import com.apptentive.android.sdk.Version;
import fb.d;
import fb.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import x4.f;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u001e\u0010\u0004\u001a\u00020\u00032\u0014\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00070\u0006H\u0000\u001a\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0003H\u0007\u001a\u0012\u0010\u0010\u001a\u00020\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u0007\u001a\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0002\u0010\u0015\u001a\u0018\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\rH\u0007\u001a\u0010\u0010\u0019\u001a\u00020\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u001a\u0014\u0010\u001b\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0000¨\u0006\u001d"}, d2 = {"containsLinks", "", "text", "", "createStringTable", "rows", "", "", "", "getBaseUrl", "configuration", "Lapptentive/com/android/feedback/ApptentiveConfiguration;", "getTimeAsDouble", "", "stringTime", "hasItBeenAnHour", "isVersionLessThan610", Version.TYPE, "parseInt", "", "value", "(Ljava/lang/String;)Ljava/lang/Integer;", "shouldRefreshManifest", "lastRecordedManifestFetchTime", "lastUpdatedTimeStamp", "validateEmail", "email", "parseJsonField", "field", "apptentive-feedback_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StringUtilsKt {
    public static final boolean containsLinks(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        if (Patterns.WEB_URL.matcher(str).find() || Patterns.EMAIL_ADDRESS.matcher(str).find()) {
            return true;
        }
        return Patterns.PHONE.matcher(str).find();
    }

    @NotNull
    public static final String createStringTable(@NotNull List<Object[]> list) {
        Intrinsics.checkNotNullParameter(list, "rows");
        List<Object[]> list2 = list;
        ArrayList<List> arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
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
        for (List list3 : arrayList) {
            int size2 = list3.size();
            for (int i = 0; i < size2; i++) {
                iArr[i] = Math.max(iArr[i], String.valueOf(list3.get(i)).length());
            }
        }
        StringBuilder sb2 = new StringBuilder();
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
            sb2.append('-');
            i4 = i5;
        }
        StringBuilder sb3 = new StringBuilder(sb2);
        for (List list4 : arrayList) {
            sb3.append("\n");
            int size3 = list4.size();
            for (int i6 = 0; i6 < size3; i6++) {
                if (i6 > 0) {
                    sb3.append(" | ");
                }
                StringBuilder sb4 = new StringBuilder();
                sb4.append(list4.get(i6));
                sb4.append('-');
                sb4.append(iArr[i6]);
                sb4.append('s');
                sb3.append(sb4.toString());
            }
        }
        sb3.append("\n");
        sb3.append((CharSequence) sb2);
        String string = sb3.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    @NotNull
    public static final String getBaseUrl(@NotNull ApptentiveConfiguration apptentiveConfiguration) {
        Intrinsics.checkNotNullParameter(apptentiveConfiguration, "configuration");
        ApptentiveRegion region = apptentiveConfiguration.getRegion();
        if (Intrinsics.areEqual(region, ApptentiveRegion.UNKNOWN.INSTANCE)) {
            return Constants.SERVER_URL;
        }
        if (region instanceof ApptentiveRegion.Custom) {
            return apptentiveConfiguration.getRegion().getValue();
        }
        return "https://" + apptentiveConfiguration.getApptentiveKey() + ".api.digital." + apptentiveConfiguration.getRegion().getValue() + ".alchemer.com";
    }

    public static final double getTimeAsDouble(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "stringTime");
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            d.d(g.a.c(), "Error parsing time " + str);
            return 0.0d;
        }
    }

    public static final boolean hasItBeenAnHour(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "stringTime");
        try {
            if (str.length() == 0) {
                return true;
            }
            return w.c() - Double.parseDouble(str) > 3600.0d;
        } catch (NumberFormatException unused) {
            d.d(g.a.c(), "Error parsing time string: " + str);
            return false;
        }
    }

    public static final boolean isVersionLessThan610(@Nullable String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return true;
        }
        List listListOf = CollectionsKt.listOf(new Integer[]{6, 10, 0});
        List listSplit$default = StringsKt.split$default(str, new String[]{"."}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
            if (intOrNull != null) {
                arrayList.add(intOrNull);
            }
        }
        int iMax = Math.max(0, 3 - arrayList.size());
        ArrayList arrayList2 = new ArrayList(iMax);
        for (int i = 0; i < iMax; i++) {
            arrayList2.add(0);
        }
        List listPlus = CollectionsKt.plus(arrayList, arrayList2);
        for (int i2 = 0; i2 < 3; i2++) {
            if (((Number) listPlus.get(i2)).intValue() < ((Number) listListOf.get(i2)).intValue()) {
                return true;
            }
            if (((Number) listPlus.get(i2)).intValue() > ((Number) listListOf.get(i2)).intValue()) {
                return false;
            }
        }
        return false;
    }

    @Nullable
    public static final Integer parseInt(@Nullable String str) {
        if (str != null) {
            try {
                return Integer.valueOf(str);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @NotNull
    public static final String parseJsonField(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str2, "field");
        try {
            String strOptString = new JSONObject(str).optString(str2);
            Intrinsics.checkNotNullExpressionValue(strOptString, "{\n        val json = JSO…on.optString(field)\n    }");
            return strOptString;
        } catch (Exception unused) {
            return "";
        }
    }

    public static final boolean shouldRefreshManifest(@NotNull String str, double d) {
        Intrinsics.checkNotNullParameter(str, "lastRecordedManifestFetchTime");
        if (d == 0.0d) {
            return false;
        }
        if (str.length() == 0) {
            return true;
        }
        return getTimeAsDouble(str) != d && getTimeAsDouble(str) < d;
    }

    public static final boolean validateEmail(@Nullable String str) {
        return str != null && f.j.matcher(str.toString()).matches() && StringsKt.substringAfterLast$default(str, ".", (String) null, 2, (Object) null).length() >= 2;
    }
}
