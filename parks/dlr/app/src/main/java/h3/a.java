package h3;

import androidx.core.app.FrameMetricsAggregator;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JS\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b!\u0010\"J5\u0010#\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b#\u0010 J\u0015\u0010$\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J;\u0010\u0013\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00042$\u0010'\u001a \u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0&¢\u0006\u0004\b\u0013\u0010(J/\u0010*\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0)¢\u0006\u0004\b*\u0010+J\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0003J\r\u0010,\u001a\u00020\t¢\u0006\u0004\b,\u0010\u0003R\u0016\u0010.\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020\u00078\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010-R\u0016\u00102\u001a\u00020\u00048\u0000@\u0000X\u0081\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0011\u00104\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b0\u00103¨\u00065"}, d2 = {"Lh3/a;", "", "<init>", "()V", "", "actualSize", "currentSize", "", "currentItems", "", "h", "(II[J)V", "", "stackMeta", "deltaX", "deltaY", "k", "(JII)V", "value", "l", "t", "r", "b", "parentId", "", "focusable", "gesturable", "d", "(IIIIIIZZ)V", "g", "(I)Z", "i", "(IIIII)Z", "j", "(IZZ)Z", "f", "e", "(I)V", "Lkotlin/Function4;", "block", "(ILkotlin/jvm/functions/Function4;)Z", "Lkotlin/Function2;", "m", "(ILkotlin/jvm/functions/Function2;)Z", "a", "[J", "items", "stack", "c", "I", "itemsSize", "()I", "size", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectList\n+ 2 RectList.kt\nandroidx/compose/ui/spatial/RectListKt\n+ 3 RectManager.kt\nandroidx/compose/ui/spatial/RectManagerKt\n*L\n1#1,1033:1\n102#1,8:1034\n838#2:1042\n838#2:1043\n854#2:1044\n935#2:1045\n855#2:1046\n935#2:1047\n856#2:1048\n935#2:1049\n857#2,3:1050\n861#2:1053\n893#2,2:1054\n861#2:1056\n861#2:1057\n838#2:1058\n838#2:1059\n878#2:1060\n861#2:1061\n883#2,2:1062\n885#2:1065\n861#2:1066\n838#2:1067\n838#2:1068\n878#2:1069\n902#2:1070\n904#2:1071\n873#2:1072\n854#2:1073\n935#2:1074\n855#2:1075\n935#2:1076\n856#2:1077\n935#2:1078\n857#2,3:1079\n861#2:1082\n863#2:1083\n870#2:1084\n863#2:1085\n902#2,3:1086\n838#2:1089\n902#2,3:1090\n838#2:1093\n878#2:1094\n870#2:1095\n873#2:1096\n861#2:1097\n878#2:1098\n861#2:1099\n902#2:1100\n904#2:1101\n902#2:1102\n904#2:1103\n861#2:1104\n861#2:1105\n861#2:1106\n861#2:1107\n838#2:1108\n838#2:1109\n925#2,2:1110\n861#2:1112\n838#2:1113\n838#2:1114\n898#2:1115\n925#2,2:1116\n861#2:1118\n861#2:1119\n902#2:1120\n904#2:1121\n902#2:1122\n904#2:1123\n838#2:1124\n925#2,2:1125\n861#2:1127\n925#2,2:1128\n902#2:1130\n904#2:1131\n902#2:1132\n904#2:1133\n861#2:1134\n902#2:1135\n904#2:1136\n902#2:1137\n904#2:1138\n861#2:1139\n902#2:1140\n904#2:1141\n902#2:1142\n904#2:1143\n902#2:1144\n904#2:1145\n902#2:1146\n904#2:1147\n861#2:1148\n880#2:1149\n900#2:1150\n861#2:1151\n861#2:1152\n863#2:1153\n902#2:1154\n904#2:1155\n902#2:1156\n904#2:1157\n545#3:1064\n*S KotlinDebug\n*F\n+ 1 RectList.kt\nandroidx/compose/ui/spatial/RectList\n*L\n148#1:1034,8\n151#1:1042\n152#1:1043\n154#1:1044\n154#1:1045\n154#1:1046\n154#1:1047\n154#1:1048\n154#1:1049\n154#1:1050,3\n176#1:1053\n183#1:1054,2\n205#1:1056\n234#1:1057\n235#1:1058\n236#1:1059\n237#1:1060\n260#1:1061\n261#1:1062,2\n261#1:1065\n284#1:1066\n286#1:1067\n287#1:1068\n288#1:1069\n289#1:1070\n290#1:1071\n292#1:1072\n305#1:1073\n305#1:1074\n305#1:1075\n305#1:1076\n305#1:1077\n305#1:1078\n305#1:1079,3\n344#1:1082\n345#1:1083\n346#1:1084\n352#1:1085\n355#1:1086,3\n355#1:1089\n357#1:1090,3\n357#1:1093\n358#1:1094\n359#1:1095\n363#1:1096\n379#1:1097\n380#1:1098\n396#1:1099\n400#1:1100\n401#1:1101\n402#1:1102\n403#1:1103\n421#1:1104\n440#1:1105\n462#1:1106\n479#1:1107\n492#1:1108\n493#1:1109\n501#1:1110,2\n505#1:1112\n517#1:1113\n518#1:1114\n525#1:1115\n529#1:1116,2\n533#1:1118\n550#1:1119\n551#1:1120\n552#1:1121\n553#1:1122\n554#1:1123\n566#1:1124\n574#1:1125,2\n576#1:1127\n605#1:1128,2\n607#1:1130\n608#1:1131\n609#1:1132\n610#1:1133\n611#1:1134\n643#1:1135\n644#1:1136\n645#1:1137\n646#1:1138\n688#1:1139\n689#1:1140\n690#1:1141\n691#1:1142\n692#1:1143\n723#1:1144\n724#1:1145\n725#1:1146\n726#1:1147\n736#1:1148\n773#1:1149\n785#1:1150\n788#1:1151\n803#1:1152\n804#1:1153\n805#1:1154\n806#1:1155\n807#1:1156\n808#1:1157\n261#1:1064\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @JvmField
    @NotNull
    public long[] items = new long[192];

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @JvmField
    @NotNull
    public long[] stack = new long[192];

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @JvmField
    public int itemsSize;

    private final void h(int actualSize, int currentSize, long[] currentItems) {
        int iMax = Math.max(actualSize * 2, currentSize + 3);
        long[] jArrCopyOf = Arrays.copyOf(currentItems, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(...)");
        this.items = jArrCopyOf;
        long[] jArrCopyOf2 = Arrays.copyOf(this.stack, iMax);
        Intrinsics.checkNotNullExpressionValue(jArrCopyOf2, "copyOf(...)");
        this.stack = jArrCopyOf2;
    }

    private final void k(long stackMeta, int deltaX, int deltaY) {
        int i6;
        char c6;
        char c7;
        long[] jArr = this.items;
        long[] jArr2 = this.stack;
        c();
        jArr2[0] = stackMeta;
        int i7 = 1;
        while (i7 > 0) {
            i7--;
            long j6 = jArr2[i7];
            int i8 = 67108863;
            int i9 = ((int) j6) & 67108863;
            char c8 = 26;
            int i10 = ((int) (j6 >> 26)) & 67108863;
            char c9 = '4';
            int i11 = ((int) (j6 >> 52)) & FrameMetricsAggregator.EVERY_DURATION;
            int length = i11 == 511 ? jArr.length : i11 + i10;
            if (i10 < 0) {
                return;
            }
            while (i10 < jArr.length - 2 && i10 < length) {
                int i12 = i10 + 2;
                long j7 = jArr[i12];
                if ((((int) (j7 >> c8)) & i8) == i9) {
                    long j8 = jArr[i10];
                    int i13 = i10 + 1;
                    i6 = i8;
                    c6 = c8;
                    long j9 = jArr[i13];
                    c7 = c9;
                    jArr[i10] = (((long) (((int) j8) + deltaY)) & 4294967295L) | (((long) (((int) (j8 >> 32)) + deltaX)) << 32);
                    jArr[i13] = (((long) (((int) j9) + deltaY)) & 4294967295L) | (((long) (((int) (j9 >> 32)) + deltaX)) << 32);
                    jArr[i12] = 2305843009213693952L | j7;
                    if ((((int) (j7 >> c7)) & FrameMetricsAggregator.EVERY_DURATION) > 0) {
                        jArr2[i7] = ((-4503599560261633L) & j7) | (((long) ((i10 + 3) & i6)) << c6);
                        i7++;
                    }
                } else {
                    i6 = i8;
                    c6 = c8;
                    c7 = c9;
                }
                i10 += 3;
                i8 = i6;
                c8 = c6;
                c9 = c7;
            }
        }
    }

    public final void a() {
        long[] jArr = this.items;
        int i6 = this.itemsSize;
        for (int i7 = 0; i7 < jArr.length - 2 && i7 < i6; i7 += 3) {
            int i8 = i7 + 2;
            jArr[i8] = jArr[i8] & (-2305843009213693953L);
        }
    }

    public final void b() {
        long[] jArr = this.items;
        int i6 = this.itemsSize;
        long[] jArr2 = this.stack;
        int i7 = 0;
        for (int i8 = 0; i8 < jArr.length - 2 && i7 < jArr2.length - 2 && i8 < i6; i8 += 3) {
            int i9 = i8 + 2;
            if (jArr[i9] != 2305843009213693951L) {
                jArr2[i7] = jArr[i8];
                jArr2[i7 + 1] = jArr[i8 + 1];
                jArr2[i7 + 2] = jArr[i9];
                i7 += 3;
            }
        }
        this.itemsSize = i7;
        this.items = jArr2;
        this.stack = jArr;
    }

    public final int c() {
        return this.itemsSize / 3;
    }

    public final void d(int value, int l6, int t5, int r6, int b6, int parentId, boolean focusable, boolean gesturable) {
        long[] jArr = this.items;
        int i6 = this.itemsSize;
        int i7 = i6 + 3;
        this.itemsSize = i7;
        int length = jArr.length;
        if (length <= i7) {
            h(length, i6, jArr);
        }
        long[] jArr2 = this.items;
        jArr2[i6] = (((long) l6) << 32) | (((long) t5) & 4294967295L);
        jArr2[i6 + 1] = (((long) r6) << 32) | (((long) b6) & 4294967295L);
        int i8 = parentId & 67108863;
        jArr2[i6 + 2] = ((gesturable ? 1L : 0L) << 63) | ((focusable ? 1L : 0L) << 62) | (((long) 1) << 61) | (((long) Math.min(0, FrameMetricsAggregator.EVERY_DURATION)) << 52) | (((long) i8) << 26) | ((long) (value & 67108863));
        if (parentId < 0) {
            return;
        }
        for (int i9 = i6 - 3; i9 >= 0; i9 -= 3) {
            int i10 = i9 + 2;
            long j6 = jArr2[i10];
            if ((((int) j6) & 67108863) == i8) {
                jArr2[i10] = (((long) Math.min(i6 - i9, FrameMetricsAggregator.EVERY_DURATION)) << 52) | (j6 & (-2301339409586323457L));
                return;
            }
        }
    }

    public final void e(int value) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j6 = jArr[i9];
            if ((((int) j6) & 67108863) == i6) {
                jArr[i9] = 2305843009213693952L | j6;
                return;
            }
        }
    }

    public final boolean f(int value, int l6, int t5, int r6, int b6) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j6 = jArr[i9];
            if ((((int) j6) & 67108863) == i6) {
                long j7 = jArr[i8];
                jArr[i8] = (((long) t5) & 4294967295L) | (((long) l6) << 32);
                int i10 = i8;
                jArr[i8 + 1] = (((long) b6) & 4294967295L) | (((long) r6) << 32);
                jArr[i9] = 2305843009213693952L | j6;
                int i11 = l6 - ((int) (j7 >> 32));
                int i12 = t5 - ((int) j7);
                if ((i11 != 0) | (i12 != 0)) {
                    k(((-4503599560261633L) & j6) | (((long) ((i10 + 3) & 67108863)) << 26), i11, i12);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean g(int value) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            if ((((int) jArr[i9]) & 67108863) == i6) {
                jArr[i8] = -1;
                jArr[i8 + 1] = -1;
                jArr[i9] = 2305843009213693951L;
                return true;
            }
        }
        return false;
    }

    public final boolean i(int value, int l6, int t5, int r6, int b6) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j6 = jArr[i9];
            if ((((int) j6) & 67108863) == i6) {
                jArr[i8] = (((long) l6) << 32) | (((long) t5) & 4294967295L);
                jArr[i8 + 1] = (((long) r6) << 32) | (4294967295L & ((long) b6));
                jArr[i9] = 2305843009213693952L | j6;
                return true;
            }
        }
        return false;
    }

    public final boolean j(int value, boolean focusable, boolean gesturable) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            int i9 = i8 + 2;
            long j6 = jArr[i9];
            if ((((int) j6) & 67108863) == i6) {
                jArr[i9] = (4611686018427387903L & j6) | ((focusable ? 1L : 0L) * 4611686018427387904L) | ((gesturable ? 1L : 0L) * Long.MIN_VALUE);
                return true;
            }
        }
        return false;
    }

    public final boolean l(int value, @NotNull Function4<? super Integer, ? super Integer, ? super Integer, ? super Integer, Unit> block) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            if ((((int) jArr[i8 + 2]) & 67108863) == i6) {
                long j6 = jArr[i8];
                long j7 = jArr[i8 + 1];
                block.invoke(Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) j6), Integer.valueOf((int) (j7 >> 32)), Integer.valueOf((int) j7));
                return true;
            }
        }
        return false;
    }

    public final boolean m(int value, @NotNull Function2<? super Long, ? super Long, Unit> block) {
        int i6 = value & 67108863;
        long[] jArr = this.items;
        int i7 = this.itemsSize;
        for (int i8 = 0; i8 < jArr.length - 2 && i8 < i7; i8 += 3) {
            if ((((int) jArr[i8 + 2]) & 67108863) == i6) {
                block.invoke(Long.valueOf(jArr[i8]), Long.valueOf(jArr[i8 + 1]));
                return true;
            }
        }
        return false;
    }
}
