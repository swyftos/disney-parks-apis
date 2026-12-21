package apptentive.com.android.network;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CacheControl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/network/CacheControl;", "", "", "maxAgeSeconds", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMaxAgeSeconds", "Companion", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CacheControl {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int maxAgeSeconds;

    public CacheControl() {
        this(0, 1, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CacheControl) && this.maxAgeSeconds == ((CacheControl) other).maxAgeSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxAgeSeconds);
    }

    public String toString() {
        return "CacheControl(maxAgeSeconds=" + this.maxAgeSeconds + ')';
    }

    public CacheControl(int i) {
        this.maxAgeSeconds = i;
    }

    public /* synthetic */ CacheControl(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i);
    }

    public final int getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    /* JADX INFO: compiled from: CacheControl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001e\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/network/CacheControl$Companion;", "", "()V", "parse", "Lapptentive/com/android/network/CacheControl;", "value", "", "parseDirective", "Lkotlin/Pair;", "tokenize", "", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CacheControl parse(String value) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<String> it = tokenize(value).iterator();
            do {
                int i = 1;
                if (it.hasNext()) {
                    Pair<String, String> directive = parseDirective(it.next());
                    str = (String) directive.component1();
                    str2 = (String) directive.component2();
                } else {
                    return new CacheControl(0, i, null);
                }
            } while (!StringsKt.equals("max-age", str, true));
            return new CacheControl(str2 != null ? Integer.parseInt(str2) : -1);
        }

        private final List<String> tokenize(String value) {
            String str = value;
            int iIndexOf$default = StringsKt.indexOf$default(str, '[', 0, false, 6, (Object) null);
            int iLastIndexOf$default = StringsKt.lastIndexOf$default(str, ']', 0, false, 6, (Object) null);
            if (iIndexOf$default != -1 || iLastIndexOf$default != -1) {
                String strSubstring = str.substring(iIndexOf$default + 1, iLastIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                str = strSubstring;
            }
            List listSplit$default = StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(StringsKt.trim((String) it.next()).toString());
            }
            return arrayList;
        }

        private final Pair<String, String> parseDirective(String value) {
            int iIndexOf$default = StringsKt.indexOf$default(value, '=', 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                return new Pair<>(value, (Object) null);
            }
            String strSubstring = value.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = StringsKt.trim(strSubstring).toString();
            String strSubstring2 = value.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            return new Pair<>(string, StringsKt.trim(strSubstring2).toString());
        }
    }
}
