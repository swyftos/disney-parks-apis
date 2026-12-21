package rrdmyaixwdidvtq;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: rrdmyaixwdidvtq.ϕΰϕϕϕΰΰ, reason: contains not printable characters */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a1\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0005\"\u0002H\u0002H\u0000¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"containsAny", "", "T", "", "elements", "", "(Ljava/util/Collection;[Ljava/lang/Object;)Z", "sse_stNormalRelease"}, k = 2, mv = {1, 8, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nCollections.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Collections.kt\ncom/inmobile/sse/utilities/CollectionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,6:1\n12744#2,2:7\n*S KotlinDebug\n*F\n+ 1 Collections.kt\ncom/inmobile/sse/utilities/CollectionsKt\n*L\n4#1:7,2\n*E\n"})
public final class C0449 {

    /* JADX INFO: renamed from: ф0444ффф0444ф, reason: contains not printable characters */
    public static int f184304440444 = 1;

    /* JADX INFO: renamed from: фф044404440444фф, reason: contains not printable characters */
    public static int f1844044404440444 = 97;

    /* JADX INFO: renamed from: фф0444фф0444ф, reason: contains not printable characters */
    public static int f184504440444 = 2;

    /* JADX INFO: renamed from: ЃЃЃЃ0403ЃЃ, reason: contains not printable characters */
    public static final <T> boolean m37690403(Collection<? extends T> collection, T... tArr) {
        int i = f1844044404440444;
        if ((i * (m37700444044404440444() + i)) % m37720444() != 0) {
            f1844044404440444 = 35;
        }
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(tArr, "elements");
        for (T t : tArr) {
            if (collection.contains(t)) {
                int i2 = f1844044404440444;
                if ((i2 * (f184304440444 + i2)) % f184504440444 == 0) {
                    return true;
                }
                f1844044404440444 = m3771044404440444();
                f184304440444 = 62;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ф0444044404440444фф, reason: contains not printable characters */
    public static int m37700444044404440444() {
        return 1;
    }

    /* JADX INFO: renamed from: ф04440444фф0444ф, reason: contains not printable characters */
    public static int m3771044404440444() {
        return 59;
    }

    /* JADX INFO: renamed from: ффффф0444ф, reason: contains not printable characters */
    public static int m37720444() {
        return 2;
    }
}
