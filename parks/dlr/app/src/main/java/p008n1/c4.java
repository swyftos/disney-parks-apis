package p008n1;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0016\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\n\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\t\u001a\u001b\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\u0004\u001a\u001b\u0010\f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\u0004\u001a#\u0010\r\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0004\u001a#\u0010\u0010\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u000e\u001aK\u0010\u0017\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001e\u001a\u0004\u0018\u00010\u001a*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010!\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\u00020\u0001*\u0012\u0012\u0004\u0012\u00020\u001a0\u0019j\b\u0012\u0004\u0012\u00020\u001a`\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u0001H\u0002¢\u0006\u0004\b#\u0010\"\u001a\u000f\u0010$\u001a\u00020\u0007H\u0000¢\u0006\u0004\b$\u0010%\"\u0014\u0010)\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"", "", "address", "r", "([II)I", "", "value", "", "x", "([IIZ)V", "v", "m", "t", "y", "([III)V", "o", "w", "key", "isNode", "hasDataKey", "hasData", "parentAnchor", "dataAnchor", "p", "([IIIZZZII)V", "Ljava/util/ArrayList;", "Ln1/b;", "Lkotlin/collections/ArrayList;", "index", "effectiveSize", "n", "(Ljava/util/ArrayList;II)Ln1/b;", "location", "s", "(Ljava/util/ArrayList;II)I", "q", "u", "()V", "", "a", "[J", "EmptyLongArray", "runtime"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4061:1\n3824#1:4063\n3911#1:4064\n3911#1:4065\n3824#1:4066\n3824#1:4067\n3911#1:4086\n3911#1:4087\n3911#1:4088\n1#2:4062\n4807#3:4068\n4802#3,4:4069\n4807#3:4081\n4802#3,4:4082\n82#4,2:4073\n34#4,5:4075\n84#4:4080\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/SlotTableKt\n*L\n3778#1:4063\n3795#1:4064\n3805#1:4065\n3816#1:4066\n3821#1:4067\n3903#1:4086\n3904#1:4087\n3905#1:4088\n3837#1:4068\n3837#1:4069,4\n3860#1:4081\n3860#1:4082,4\n3843#1:4073,2\n3843#1:4075,5\n3843#1:4080\n*E\n"})
public final class c4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final long[] f19472a = new long[0];

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(int[] iArr, int i6) {
        int i7 = i6 * 5;
        return i7 >= iArr.length ? iArr.length : iArr[i7 + 4] + Integer.bitCount(iArr[i7 + 1] >> 29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n(ArrayList<b> arrayList, int i6, int i7) {
        int iS = s(arrayList, i6, i7);
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(int[] iArr, int i6) {
        return iArr[(i6 * 5) + 3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(int[] iArr, int i6, int i7, boolean z5, boolean z6, boolean z7, int i8, int i9) {
        int i10 = i6 * 5;
        iArr[i10] = i7;
        iArr[i10 + 1] = ((z5 ? 1 : 0) << 30) | ((z6 ? 1 : 0) << 29) | ((z7 ? 1 : 0) << 28);
        iArr[i10 + 2] = i8;
        iArr[i10 + 3] = 0;
        iArr[i10 + 4] = i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(ArrayList<b> arrayList, int i6, int i7) {
        int iS = s(arrayList, i6, i7);
        return iS >= 0 ? iS : -(iS + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(int[] iArr, int i6) {
        int i7 = i6 * 5;
        return iArr[i7 + 4] + Integer.bitCount(iArr[i7 + 1] >> 30);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(ArrayList<b> arrayList, int i6, int i7) {
        int size = arrayList.size() - 1;
        int i8 = 0;
        while (i8 <= size) {
            int i9 = (i8 + size) >>> 1;
            int iA = arrayList.get(i9).getLocation();
            if (iA < 0) {
                iA += i7;
            }
            int iCompare = Intrinsics.compare(iA, i6);
            if (iCompare < 0) {
                i8 = i9 + 1;
            } else {
                if (iCompare <= 0) {
                    return i9;
                }
                size = i9 - 1;
            }
        }
        return -(i8 + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int t(int[] iArr, int i6) {
        int i7 = i6 * 5;
        return iArr[i7 + 4] + Integer.bitCount(iArr[i7 + 1] >> 28);
    }

    public static final void u() {
        throw new ConcurrentModificationException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(int[] iArr, int i6, boolean z5) {
        int i7 = (i6 * 5) + 1;
        iArr[i7] = ((z5 ? 1 : 0) << 26) | (iArr[i7] & (-67108865));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(int[] iArr, int i6, int i7) {
        iArr[(i6 * 5) + 3] = i7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(int[] iArr, int i6, boolean z5) {
        int i7 = (i6 * 5) + 1;
        iArr[i7] = ((z5 ? 1 : 0) << 27) | (iArr[i7] & (-134217729));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int[] iArr, int i6, int i7) {
        if (i7 >= 0) {
        }
        int i8 = (i6 * 5) + 1;
        iArr[i8] = i7 | (iArr[i8] & (-67108864));
    }
}
