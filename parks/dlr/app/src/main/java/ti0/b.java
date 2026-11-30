package ti0;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0007*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000e\u001a\u0004\u0018\u00010\t*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lti0/b;", "", "<init>", "()V", "Ljava/util/Locale;", "a", "()Ljava/util/Locale;", "T", "", "", "Ljava/util/TreeMap;", "f", "(Ljava/util/Map;)Ljava/util/TreeMap;", "currentLocale", "b", "(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/String;", "defaultValue", "d", "remote_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLocaleUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocaleUtil.kt\ncom/salesforce/android/smi/remote/internal/util/LocaleUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public final class b {

    @NotNull
    public static final b a = new b();

    private b() {
    }

    private final Locale a() {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return locale;
    }

    public static /* synthetic */ String c(b bVar, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bVar.a().toLanguageTag();
            Intrinsics.checkNotNullExpressionValue(str, "toLanguageTag(...)");
        }
        return bVar.b(map, str);
    }

    public static /* synthetic */ String e(b bVar, Map map, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bVar.a().toLanguageTag();
            Intrinsics.checkNotNullExpressionValue(str, "toLanguageTag(...)");
        }
        return bVar.d(map, str);
    }

    private final <T> TreeMap<String, T> f(Map<String, ? extends T> map) {
        TreeMap<String, T> treeMap = new TreeMap<>((Comparator<? super String>) StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        treeMap.putAll(map);
        return treeMap;
    }

    @Nullable
    public final String b(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "currentLocale");
        TreeMap treeMapF = f(map);
        Object obj = treeMapF.get("default");
        if (obj == null) {
            obj = null;
        }
        Object obj2 = (String) obj;
        Object obj3 = treeMapF.get(str);
        if (obj3 != null) {
            obj2 = obj3;
        }
        return (String) obj2;
    }

    @NotNull
    public final String d(@NotNull Map<String, String> map, @NotNull String str) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(str, "defaultValue");
        String strC = c(this, map, null, 1, null);
        return strC == null ? str : strC;
    }
}
