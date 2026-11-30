package jq0;

import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005\"\u0002H\u0002H\u0000¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"containsAny", "", "T", "", "elements", "", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\ncom/inmobile/sse/utilities/CollectionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,6:1\n12744#2,2:7\n*S KotlinDebug\n*F\n+ 1 Collections.kt\ncom/inmobile/sse/utilities/CollectionsKt\n*L\n4#1:7,2\n*E\n"})
public final class c1 {
    public static int a = 97;
    public static int b = 1;
    public static int c = 2;

    public static final <T> boolean a(@NotNull Collection<? extends T> collection, @NotNull T... tArr) {
        int i = a;
        if ((i * (b() + i)) % d() != 0) {
            a = 35;
        }
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(tArr, "elements");
        for (T t : tArr) {
            if (collection.contains(t)) {
                int i2 = a;
                if ((i2 * (b + i2)) % c == 0) {
                    return true;
                }
                a = c();
                b = 62;
                return true;
            }
        }
        return false;
    }

    public static int b() {
        return 1;
    }

    public static int c() {
        return 59;
    }

    public static int d() {
        return 2;
    }
}
