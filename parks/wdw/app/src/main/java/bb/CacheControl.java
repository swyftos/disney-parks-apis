package bb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: bb.b, reason: from toString */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\n¨\u0006\u0012"}, d2 = {"Lbb/b;", "", "", "maxAgeSeconds", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CacheControl {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final int maxAgeSeconds;

    /* JADX INFO: renamed from: bb.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lbb/b$a;", "", "<init>", "()V", "", "value", "", "c", "(Ljava/lang/String;)Ljava/util/List;", "Lkotlin/Pair;", "b", "(Ljava/lang/String;)Lkotlin/Pair;", "Lbb/b;", "a", "(Ljava/lang/String;)Lbb/b;", "apptentive-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pair<String, String> b(String value) {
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

        private final List<String> c(String value) {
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

        @NotNull
        public final CacheControl a(@NotNull String value) {
            String str;
            String str2;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<String> it = c(value).iterator();
            do {
                int i = 1;
                if (!it.hasNext()) {
                    return new CacheControl(0, i, null);
                }
                Pair<String, String> pairB = b(it.next());
                str = (String) pairB.component1();
                str2 = (String) pairB.component2();
            } while (!StringsKt.equals("max-age", str, true));
            return new CacheControl(str2 != null ? Integer.parseInt(str2) : -1);
        }

        private Companion() {
        }
    }

    public CacheControl(int i) {
        this.maxAgeSeconds = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getMaxAgeSeconds() {
        return this.maxAgeSeconds;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CacheControl) && this.maxAgeSeconds == ((CacheControl) other).maxAgeSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxAgeSeconds);
    }

    @NotNull
    public String toString() {
        return "CacheControl(maxAgeSeconds=" + this.maxAgeSeconds + ')';
    }

    public /* synthetic */ CacheControl(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i);
    }
}
