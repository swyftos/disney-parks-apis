package androidx.collection;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\u0015\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u00002\u0006\u0010\u0014\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0018\u0010\u0006J\u000f\u0010\u0019\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u001c\u0010\u0006R\u0016\u0010\u001e\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/collection/o0;", "K", "Landroidx/collection/w0;", "", "initialCapacity", "<init>", "(I)V", "", "k", "capacity", "j", "i", "()V", "key", "h", "(Ljava/lang/Object;)I", "hash1", "g", "(I)I", "", "value", "n", "(Ljava/lang/Object;F)V", "index", "l", "e", "f", "newCapacity", "m", "I", "growthLimit", "collection"}, k = 1, mv = {1, NotificationCompat.Action.SEMANTIC_ACTION_THUMBS_DOWN, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nObjectFloatMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 ObjectFloatMap.kt\nandroidx/collection/ObjectFloatMap\n+ 6 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,1051:1\n59#2,5:1052\n1#3:1057\n1254#4,6:1058\n1399#4:1074\n1270#4:1078\n1399#4:1095\n1270#4:1099\n1399#4:1119\n1270#4:1123\n1230#4:1134\n1254#4,6:1135\n1242#4:1141\n1241#4,4:1142\n1254#4,6:1146\n1165#4,3:1152\n1175#4:1155\n1179#4:1156\n1372#4,3:1157\n1386#4,3:1160\n1312#4:1163\n1303#4:1164\n1297#4:1165\n1309#4:1166\n1393#4:1167\n1265#4:1168\n1220#4:1169\n1262#4:1170\n1220#4:1171\n1230#4:1172\n1254#4,6:1173\n1242#4:1179\n1241#4,4:1180\n1372#4,3:1184\n1399#4:1187\n1297#4:1188\n1144#4,14:1189\n1220#4:1203\n1165#4,3:1204\n1175#4:1207\n1179#4:1208\n1254#4,6:1209\n1220#4:1215\n1179#4:1216\n1254#4,6:1217\n1254#4,6:1223\n1179#4:1229\n1254#4,6:1230\n1268#4:1236\n1220#4:1237\n1165#4,3:1238\n1175#4:1241\n1179#4:1242\n1230#4:1243\n1254#4,6:1244\n1242#4:1250\n1241#4,4:1251\n395#5,4:1064\n367#5,6:1068\n377#5,3:1075\n380#5,9:1079\n399#5:1088\n367#5,6:1089\n377#5,3:1096\n380#5,9:1100\n231#6,3:1109\n200#6,7:1112\n211#6,3:1120\n214#6,9:1124\n234#6:1133\n*S KotlinDebug\n*F\n+ 1 ObjectFloatMap.kt\nandroidx/collection/MutableObjectFloatMap\n*L\n647#1:1052,5\n675#1:1058,6\n744#1:1074\n744#1:1078\n775#1:1095\n775#1:1099\n811#1:1119\n811#1:1123\n820#1:1134\n820#1:1135,6\n820#1:1141\n820#1:1142,4\n829#1:1146,6\n842#1:1152,3\n843#1:1155\n844#1:1156\n851#1:1157,3\n852#1:1160,3\n853#1:1163\n854#1:1164\n854#1:1165\n858#1:1166\n861#1:1167\n870#1:1168\n870#1:1169\n876#1:1170\n876#1:1171\n877#1:1172\n877#1:1173,6\n877#1:1179\n877#1:1180,4\n892#1:1184,3\n893#1:1187\n895#1:1188\n941#1:1189,14\n947#1:1203\n961#1:1204,3\n962#1:1207\n973#1:1208\n974#1:1209,6\n984#1:1215\n987#1:1216\n988#1:1217,6\n989#1:1223,6\n999#1:1229\n1000#1:1230,6\n1039#1:1236\n1039#1:1237\n1041#1:1238,3\n1042#1:1241\n1044#1:1242\n1044#1:1243\n1044#1:1244,6\n1044#1:1250\n1044#1:1251,4\n744#1:1064,4\n744#1:1068,6\n744#1:1075,3\n744#1:1079,9\n744#1:1088\n775#1:1089,6\n775#1:1096,3\n775#1:1100,9\n811#1:1109,3\n811#1:1112,7\n811#1:1120,3\n811#1:1124,9\n811#1:1133\n*E\n"})
public final class o0<K> extends w0<K> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int growthLimit;

    public o0() {
        this(0, 1, null);
    }

    private final int g(int hash1) {
        int i6 = this._capacity;
        int i7 = hash1 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j6 = ((jArr[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr[i9] >>> i10);
            long j7 = j6 & ((~j6) << 7) & (-9187201950435737472L);
            if (j7 != 0) {
                return (i7 + (Long.numberOfTrailingZeros(j7) >> 3)) & i6;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
        }
    }

    private final int h(K key) {
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this._capacity;
        int i10 = i7 & i9;
        int i11 = 0;
        while (true) {
            long[] jArr = this.metadata;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j6 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j7 = i8;
            int i14 = i8;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j9) >> 3)) & i9;
                if (Intrinsics.areEqual(this.keys[iNumberOfTrailingZeros], key)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j6) << 6) & j6 & (-9187201950435737472L)) != 0) {
                int iG = g(i7);
                if (this.growthLimit == 0 && ((this.metadata[iG >> 3] >> ((iG & 7) << 3)) & 255) != 254) {
                    e();
                    iG = g(i7);
                }
                this._size++;
                int i15 = this.growthLimit;
                long[] jArr2 = this.metadata;
                int i16 = iG >> 3;
                long j10 = jArr2[i16];
                int i17 = (iG & 7) << 3;
                this.growthLimit = i15 - (((j10 >> i17) & 255) == 128 ? 1 : 0);
                int i18 = this._capacity;
                long j11 = ((~(255 << i17)) & j10) | (j7 << i17);
                jArr2[i16] = j11;
                jArr2[(((iG - 7) & i18) + (i18 & 7)) >> 3] = j11;
                return ~iG;
            }
            i11 += 8;
            i10 = (i10 + i11) & i9;
            i8 = i14;
        }
    }

    private final void i() {
        this.growthLimit = g1.b(get_capacity()) - this._size;
    }

    private final void j(int capacity) {
        long[] jArr;
        if (capacity == 0) {
            jArr = g1.f2577a;
        } else {
            long[] jArr2 = new long[((capacity + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr2, -9187201950435737472L, 0, 0, 6, (Object) null);
            jArr = jArr2;
        }
        this.metadata = jArr;
        int i6 = capacity >> 3;
        long j6 = 255 << ((capacity & 7) << 3);
        jArr[i6] = (jArr[i6] & (~j6)) | j6;
        i();
    }

    private final void k(int initialCapacity) {
        int iMax = initialCapacity > 0 ? Math.max(7, g1.e(initialCapacity)) : 0;
        this._capacity = iMax;
        j(iMax);
        this.keys = new Object[iMax];
        this.values = new float[iMax];
    }

    public final void e() {
        if (this._capacity <= 8 || Long.compareUnsigned(ULong.constructor-impl(ULong.constructor-impl(this._size) * 32), ULong.constructor-impl(ULong.constructor-impl(this._capacity) * 25)) > 0) {
            m(g1.d(this._capacity));
        } else {
            f();
        }
    }

    public final void f() {
        long[] jArr = this.metadata;
        int i6 = this._capacity;
        Object[] objArr = this.keys;
        float[] fArr = this.values;
        int i7 = (i6 + 7) >> 3;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            long j6 = jArr[i9] & (-9187201950435737472L);
            jArr[i9] = (-72340172838076674L) & ((~j6) + (j6 >>> 7));
        }
        int lastIndex = ArraysKt.getLastIndex(jArr);
        int i10 = lastIndex - 1;
        long j7 = 72057594037927935L;
        jArr[i10] = (jArr[i10] & 72057594037927935L) | (-72057594037927936L);
        jArr[lastIndex] = jArr[0];
        int i11 = 0;
        while (i11 != i6) {
            int i12 = i11 >> 3;
            int i13 = (i11 & 7) << 3;
            long j8 = (jArr[i12] >> i13) & 255;
            if (j8 != 128 && j8 == 254) {
                Object obj = objArr[i11];
                int iHashCode = (obj != null ? obj.hashCode() : i8) * (-862048943);
                int i14 = iHashCode ^ (iHashCode << 16);
                int i15 = i14 >>> 7;
                int iG = g(i15);
                int i16 = i15 & i6;
                int i17 = i8;
                if (((iG - i16) & i6) / 8 == ((i11 - i16) & i6) / 8) {
                    jArr[i12] = (((long) (i14 & 127)) << i13) | ((~(255 << i13)) & jArr[i12]);
                    jArr[ArraysKt.getLastIndex(jArr)] = (jArr[i17] & j7) | Long.MIN_VALUE;
                    i11++;
                    i8 = i17;
                } else {
                    int i18 = iG >> 3;
                    long j9 = jArr[i18];
                    int i19 = (iG & 7) << 3;
                    if (((j9 >> i19) & 255) == 128) {
                        jArr[i18] = (((long) (i14 & 127)) << i19) | (j9 & (~(255 << i19)));
                        jArr[i12] = (jArr[i12] & (~(255 << i13))) | (128 << i13);
                        objArr[iG] = objArr[i11];
                        objArr[i11] = null;
                        fArr[iG] = fArr[i11];
                        fArr[i11] = 0.0f;
                    } else {
                        jArr[i18] = (((long) (i14 & 127)) << i19) | (j9 & (~(255 << i19)));
                        Object obj2 = objArr[iG];
                        objArr[iG] = objArr[i11];
                        objArr[i11] = obj2;
                        float f6 = fArr[iG];
                        fArr[iG] = fArr[i11];
                        fArr[i11] = f6;
                        i11--;
                    }
                    jArr[ArraysKt.getLastIndex(jArr)] = (jArr[i17] & j7) | Long.MIN_VALUE;
                    i11++;
                    i8 = i17;
                    j7 = j7;
                }
            } else {
                i11++;
            }
        }
        i();
    }

    @PublishedApi
    public final void l(int index) {
        this._size--;
        long[] jArr = this.metadata;
        int i6 = this._capacity;
        int i7 = index >> 3;
        int i8 = (index & 7) << 3;
        long j6 = (jArr[i7] & (~(255 << i8))) | (254 << i8);
        jArr[i7] = j6;
        jArr[(((index - 7) & i6) + (i6 & 7)) >> 3] = j6;
        this.keys[index] = null;
    }

    public final void m(int newCapacity) {
        int i6;
        long[] jArr = this.metadata;
        Object[] objArr = this.keys;
        float[] fArr = this.values;
        int i7 = this._capacity;
        k(newCapacity);
        long[] jArr2 = this.metadata;
        Object[] objArr2 = this.keys;
        float[] fArr2 = this.values;
        int i8 = this._capacity;
        int i9 = 0;
        while (i9 < i7) {
            if (((jArr[i9 >> 3] >> ((i9 & 7) << 3)) & 255) < 128) {
                Object obj = objArr[i9];
                int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                int i10 = iHashCode ^ (iHashCode << 16);
                int iG = g(i10 >>> 7);
                i6 = i9;
                long j6 = i10 & 127;
                int i11 = iG >> 3;
                int i12 = (iG & 7) << 3;
                long j7 = (j6 << i12) | (jArr2[i11] & (~(255 << i12)));
                jArr2[i11] = j7;
                jArr2[(((iG - 7) & i8) + (i8 & 7)) >> 3] = j7;
                objArr2[iG] = obj;
                fArr2[iG] = fArr[i6];
            } else {
                i6 = i9;
            }
            i9 = i6 + 1;
        }
    }

    public final void n(K key, float value) {
        int iH = h(key);
        if (iH < 0) {
            iH = ~iH;
        }
        this.keys[iH] = key;
        this.values[iH] = value;
    }

    public /* synthetic */ o0(int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 6 : i6);
    }

    public o0(int i6) {
        super(null);
        if (!(i6 >= 0)) {
            y.d.a("Capacity must be a positive value.");
        }
        k(g1.f(i6));
    }
}
