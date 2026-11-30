package androidx.collection;

import androidx.core.app.NotificationCompat;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0013\b\u0007\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B#\b\u0016\u0012\u0018\u0010\b\u001a\u0014\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u0001\u0018\u00010\u0000¢\u0006\u0004\b\u0006\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u0007J\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0001¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u001a\u0010\u0018\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00028\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001a\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u001fJ\u001f\u0010!\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b#\u0010$J!\u0010%\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b%\u0010\u001cJ'\u0010&\u001a\u00020\n2\u0016\u0010\b\u001a\u0012\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0006\b\u0001\u0012\u00028\u00010\u0000H\u0016¢\u0006\u0004\b&\u0010\tJ!\u0010'\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b'\u0010\u001cJ\u0019\u0010(\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010\u0019J\u001f\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010\u001fJ!\u0010+\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010\u001cJ'\u0010+\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u0010,\u001a\u00028\u00012\u0006\u0010-\u001a\u00028\u0001H\u0016¢\u0006\u0004\b+\u0010.J\u000f\u0010/\u001a\u00020\u0004H\u0016¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u00010\u0003H\u0096\u0002¢\u0006\u0004\b2\u0010\u0012J\u000f\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b3\u00100J\u000f\u00105\u001a\u000204H\u0016¢\u0006\u0004\b5\u00106J\u001f\u00108\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00028\u00002\u0006\u00107\u001a\u00020\u0004H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0002¢\u0006\u0004\b:\u00100R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010@R\u0016\u0010/\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010B¨\u0006C"}, d2 = {"Landroidx/collection/l1;", "K", "V", "", "", "capacity", "<init>", "(I)V", "map", "(Landroidx/collection/l1;)V", "", "clear", "()V", "minimumCapacity", "c", "key", "", "containsKey", "(Ljava/lang/Object;)Z", "e", "(Ljava/lang/Object;)I", "value", "b", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "defaultValue", "getOrDefault", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "index", "i", "(I)Ljava/lang/Object;", "m", "l", "(ILjava/lang/Object;)Ljava/lang/Object;", "isEmpty", "()Z", "put", "j", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "k", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "()I", "other", "equals", "hashCode", "", "toString", "()Ljava/lang/String;", "hash", "d", "(Ljava/lang/Object;I)I", "h", "", "a", "[I", "hashes", "", "[Ljava/lang/Object;", "array", "I", "collection"}, k = 1, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSimpleArrayMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,761:1\n299#1,5:762\n299#1,5:767\n59#2,5:772\n59#2,5:777\n59#2,5:782\n59#2,5:788\n1#3:787\n*S KotlinDebug\n*F\n+ 1 SimpleArrayMap.kt\nandroidx/collection/SimpleArrayMap\n*L\n278#1:762,5\n294#1:767,5\n315#1:772,5\n330#1:777,5\n346#1:782,5\n512#1:788,5\n*E\n"})
public class l1<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private int[] hashes;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Object[] array;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int size;

    @JvmOverloads
    public l1() {
        this(0, 1, null);
    }

    private final int d(K key, int hash) {
        int i6 = this.size;
        if (i6 == 0) {
            return -1;
        }
        int iA = y.a.a(this.hashes, i6, hash);
        if (iA < 0 || Intrinsics.areEqual(key, this.array[iA << 1])) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.hashes[i7] == hash) {
            if (Intrinsics.areEqual(key, this.array[i7 << 1])) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.hashes[i8] == hash; i8--) {
            if (Intrinsics.areEqual(key, this.array[i8 << 1])) {
                return i8;
            }
        }
        return ~i7;
    }

    private final int h() {
        int i6 = this.size;
        if (i6 == 0) {
            return -1;
        }
        int iA = y.a.a(this.hashes, i6, 0);
        if (iA < 0 || this.array[iA << 1] == null) {
            return iA;
        }
        int i7 = iA + 1;
        while (i7 < i6 && this.hashes[i7] == 0) {
            if (this.array[i7 << 1] == null) {
                return i7;
            }
            i7++;
        }
        for (int i8 = iA - 1; i8 >= 0 && this.hashes[i8] == 0; i8--) {
            if (this.array[i8 << 1] == null) {
                return i8;
            }
        }
        return ~i7;
    }

    @JvmName(name = "__restricted$indexOfValue")
    public final int b(V value) {
        int i6 = this.size * 2;
        Object[] objArr = this.array;
        if (value == null) {
            for (int i7 = 1; i7 < i6; i7 += 2) {
                if (objArr[i7] == null) {
                    return i7 >> 1;
                }
            }
            return -1;
        }
        for (int i8 = 1; i8 < i6; i8 += 2) {
            if (Intrinsics.areEqual(value, objArr[i8])) {
                return i8 >> 1;
            }
        }
        return -1;
    }

    public void c(int minimumCapacity) {
        int i6 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < minimumCapacity) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, minimumCapacity);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, minimumCapacity * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
        }
        if (this.size != i6) {
            throw new ConcurrentModificationException();
        }
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = y.a.f22847a;
            this.array = y.a.f22849c;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(K key) {
        return e(key) >= 0;
    }

    public boolean containsValue(V value) {
        return b(value) >= 0;
    }

    public int e(K key) {
        return key == null ? h() : d(key, key.hashCode());
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        try {
            if (other instanceof l1) {
                if (getSize() != ((l1) other).getSize()) {
                    return false;
                }
                l1 l1Var = (l1) other;
                int i6 = this.size;
                for (int i7 = 0; i7 < i6; i7++) {
                    K kI = i(i7);
                    V vM = m(i7);
                    Object obj = l1Var.get(kI);
                    if (vM == null) {
                        if (obj != null || !l1Var.containsKey(kI)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(vM, obj)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(other instanceof Map) || getSize() != ((Map) other).size()) {
                return false;
            }
            int i8 = this.size;
            for (int i9 = 0; i9 < i8; i9++) {
                K kI2 = i(i9);
                V vM2 = m(i9);
                Object obj2 = ((Map) other).get(kI2);
                if (vM2 == null) {
                    if (obj2 != null || !((Map) other).containsKey(kI2)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(vM2, obj2)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    @Nullable
    public V get(K key) {
        int iE = e(key);
        if (iE >= 0) {
            return (V) this.array[(iE << 1) + 1];
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public V getOrDefault(@Nullable Object key, V defaultValue) {
        int iE = e(key);
        return iE >= 0 ? (V) this.array[(iE << 1) + 1] : defaultValue;
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i6 = this.size;
        int i7 = 1;
        int i8 = 0;
        int iHashCode = 0;
        while (i8 < i6) {
            Object obj = objArr[i7];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i8];
            i8++;
            i7 += 2;
        }
        return iHashCode;
    }

    public K i(int index) {
        boolean z5 = false;
        if (index >= 0 && index < this.size) {
            z5 = true;
        }
        if (!z5) {
            y.d.a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (K) this.array[index << 1];
    }

    public boolean isEmpty() {
        return this.size <= 0;
    }

    public void j(@NotNull l1<? extends K, ? extends V> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        int i6 = map.size;
        c(this.size + i6);
        if (this.size != 0) {
            for (int i7 = 0; i7 < i6; i7++) {
                put(map.i(i7), map.m(i7));
            }
        } else if (i6 > 0) {
            ArraysKt.copyInto(map.hashes, this.hashes, 0, 0, i6);
            ArraysKt.copyInto(map.array, this.array, 0, 0, i6 << 1);
            this.size = i6;
        }
    }

    public V k(int index) {
        if (!(index >= 0 && index < this.size)) {
            y.d.a("Expected index to be within 0..size()-1, but was " + index);
        }
        Object[] objArr = this.array;
        int i6 = index << 1;
        V v5 = (V) objArr[i6 + 1];
        int i7 = this.size;
        if (i7 <= 1) {
            clear();
            return v5;
        }
        int i8 = i7 - 1;
        int[] iArr = this.hashes;
        if (iArr.length <= 8 || i7 >= iArr.length / 3) {
            if (index < i8) {
                int i9 = index + 1;
                ArraysKt.copyInto(iArr, iArr, index, i9, i7);
                Object[] objArr2 = this.array;
                ArraysKt.copyInto(objArr2, objArr2, i6, i9 << 1, i7 << 1);
            }
            Object[] objArr3 = this.array;
            int i10 = i8 << 1;
            objArr3[i10] = null;
            objArr3[i10 + 1] = null;
        } else {
            int i11 = i7 > 8 ? i7 + (i7 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i11);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i11 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
            if (i7 != this.size) {
                throw new ConcurrentModificationException();
            }
            if (index > 0) {
                ArraysKt.copyInto(iArr, this.hashes, 0, 0, index);
                ArraysKt.copyInto(objArr, this.array, 0, 0, i6);
            }
            if (index < i8) {
                int i12 = index + 1;
                ArraysKt.copyInto(iArr, this.hashes, index, i12, i7);
                ArraysKt.copyInto(objArr, this.array, i6, i12 << 1, i7 << 1);
            }
        }
        if (i7 != this.size) {
            throw new ConcurrentModificationException();
        }
        this.size = i8;
        return v5;
    }

    public V l(int index, V value) {
        boolean z5 = false;
        if (index >= 0 && index < this.size) {
            z5 = true;
        }
        if (!z5) {
            y.d.a("Expected index to be within 0..size()-1, but was " + index);
        }
        int i6 = (index << 1) + 1;
        Object[] objArr = this.array;
        V v5 = (V) objArr[i6];
        objArr[i6] = value;
        return v5;
    }

    public V m(int index) {
        boolean z5 = false;
        if (index >= 0 && index < this.size) {
            z5 = true;
        }
        if (!z5) {
            y.d.a("Expected index to be within 0..size()-1, but was " + index);
        }
        return (V) this.array[(index << 1) + 1];
    }

    @Nullable
    public V put(K key, V value) {
        int i6 = this.size;
        int iHashCode = key != null ? key.hashCode() : 0;
        int iD = key != null ? d(key, iHashCode) : h();
        if (iD >= 0) {
            int i7 = (iD << 1) + 1;
            Object[] objArr = this.array;
            V v5 = (V) objArr[i7];
            objArr[i7] = value;
            return v5;
        }
        int i8 = ~iD;
        int[] iArr = this.hashes;
        if (i6 >= iArr.length) {
            int i9 = 8;
            if (i6 >= 8) {
                i9 = (i6 >> 1) + i6;
            } else if (i6 < 4) {
                i9 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i9);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
            this.hashes = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.array, i9 << 1);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
            this.array = objArrCopyOf;
            if (i6 != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i8 < i6) {
            int[] iArr2 = this.hashes;
            int i10 = i8 + 1;
            ArraysKt.copyInto(iArr2, iArr2, i10, i8, i6);
            Object[] objArr2 = this.array;
            ArraysKt.copyInto(objArr2, objArr2, i10 << 1, i8 << 1, this.size << 1);
        }
        int i11 = this.size;
        if (i6 == i11) {
            int[] iArr3 = this.hashes;
            if (i8 < iArr3.length) {
                iArr3[i8] = iHashCode;
                Object[] objArr3 = this.array;
                int i12 = i8 << 1;
                objArr3[i12] = key;
                objArr3[i12 + 1] = value;
                this.size = i11 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Nullable
    public V putIfAbsent(K key, V value) {
        V v5 = get(key);
        return v5 == null ? put(key, value) : v5;
    }

    @Nullable
    public V remove(K key) {
        int iE = e(key);
        if (iE >= 0) {
            return k(iE);
        }
        return null;
    }

    @Nullable
    public V replace(K key, V value) {
        int iE = e(key);
        if (iE >= 0) {
            return l(iE, value);
        }
        return null;
    }

    /* JADX INFO: renamed from: size, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @NotNull
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i6 = this.size;
        for (int i7 = 0; i7 < i6; i7++) {
            if (i7 > 0) {
                sb.append(", ");
            }
            K kI = i(i7);
            if (kI != sb) {
                sb.append(kI);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vM = m(i7);
            if (vM != sb) {
                sb.append(vM);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmOverloads
    public l1(int i6) {
        this.hashes = i6 == 0 ? y.a.f22847a : new int[i6];
        this.array = i6 == 0 ? y.a.f22849c : new Object[i6 << 1];
    }

    public boolean remove(K key, V value) {
        int iE = e(key);
        if (iE < 0 || !Intrinsics.areEqual(value, m(iE))) {
            return false;
        }
        k(iE);
        return true;
    }

    public boolean replace(K key, V oldValue, V newValue) {
        int iE = e(key);
        if (iE < 0 || !Intrinsics.areEqual(oldValue, m(iE))) {
            return false;
        }
        l(iE, newValue);
        return true;
    }

    public /* synthetic */ l1(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i6);
    }

    public l1(@Nullable l1<? extends K, ? extends V> l1Var) {
        this(0, 1, null);
        if (l1Var != null) {
            j(l1Var);
        }
    }
}
