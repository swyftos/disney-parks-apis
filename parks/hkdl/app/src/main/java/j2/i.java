package j2;

import com.baidu.location.BDLocation;
import com.baidu.location.LocationConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\u001a;\u0010\n\u001a\u00020\t*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\r\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u000f\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"", "Ljava/util/ArrayList;", "Lj2/h;", "Lkotlin/collections/ArrayList;", "nodes", "", "args", "", "count", "", "a", "(CLjava/util/ArrayList;[FI)V", "", "b", "(Ljava/util/List;[FI)V", "c", "ui-graphics_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n1#1,352:1\n277#1,7:353\n277#1,7:360\n277#1,7:367\n277#1,7:374\n277#1,7:381\n277#1,7:388\n277#1,7:395\n277#1,7:402\n277#1,7:409\n277#1,7:416\n277#1,7:423\n277#1,7:430\n277#1,7:437\n277#1,7:444\n277#1,7:451\n277#1,7:458\n*S KotlinDebug\n*F\n+ 1 PathNode.kt\nandroidx/compose/ui/graphics/vector/PathNodeKt\n*L\n153#1:353,7\n157#1:360,7\n161#1:367,7\n165#1:374,7\n169#1:381,7\n173#1:388,7\n177#1:395,7\n188#1:402,7\n199#1:409,7\n208#1:416,7\n217#1:423,7\n226#1:430,7\n235#1:437,7\n239#1:444,7\n243#1:451,7\n255#1:458,7\n*E\n"})
public final class i {
    public static final void a(char c7, ArrayList<h> arrayList, float[] fArr, int i6) {
        int i7 = 0;
        switch (c7) {
            case BDLocation.TypeCacheLocation /* 65 */:
                int i8 = i6 - 7;
                for (int i9 = 0; i9 <= i8; i9 += 7) {
                    arrayList.add(new h.ArcTo(fArr[i9], fArr[i9 + 1], fArr[i9 + 2], Float.compare(fArr[i9 + 3], 0.0f) != 0, Float.compare(fArr[i9 + 4], 0.0f) != 0, fArr[i9 + 5], fArr[i9 + 6]));
                }
                return;
            case BDLocation.TypeOffLineLocationFail /* 67 */:
                int i10 = i6 - 6;
                while (i7 <= i10) {
                    arrayList.add(new h.CurveTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3], fArr[i7 + 4], fArr[i7 + 5]));
                    i7 += 6;
                }
                return;
            case 'H':
                int i11 = i6 - 1;
                while (i7 <= i11) {
                    arrayList.add(new h.HorizontalTo(fArr[i7]));
                    i7++;
                }
                return;
            case 'L':
                int i12 = i6 - 2;
                while (i7 <= i12) {
                    arrayList.add(new h.LineTo(fArr[i7], fArr[i7 + 1]));
                    i7 += 2;
                }
                return;
            case 'M':
                b(arrayList, fArr, i6);
                return;
            case 'Q':
                int i13 = i6 - 4;
                while (i7 <= i13) {
                    arrayList.add(new h.QuadTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3]));
                    i7 += 4;
                }
                return;
            case 'S':
                int i14 = i6 - 4;
                while (i7 <= i14) {
                    arrayList.add(new h.ReflectiveCurveTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3]));
                    i7 += 4;
                }
                return;
            case 'T':
                int i15 = i6 - 2;
                while (i7 <= i15) {
                    arrayList.add(new h.ReflectiveQuadTo(fArr[i7], fArr[i7 + 1]));
                    i7 += 2;
                }
                return;
            case 'V':
                int i16 = i6 - 1;
                while (i7 <= i16) {
                    arrayList.add(new h.VerticalTo(fArr[i7]));
                    i7++;
                }
                return;
            case 'Z':
            case 'z':
                arrayList.add(h.b.f18543c);
                return;
            case 'a':
                int i17 = i6 - 7;
                for (int i18 = 0; i18 <= i17; i18 += 7) {
                    arrayList.add(new h.RelativeArcTo(fArr[i18], fArr[i18 + 1], fArr[i18 + 2], Float.compare(fArr[i18 + 3], 0.0f) != 0, Float.compare(fArr[i18 + 4], 0.0f) != 0, fArr[i18 + 5], fArr[i18 + 6]));
                }
                return;
            case 'c':
                int i19 = i6 - 6;
                while (i7 <= i19) {
                    arrayList.add(new h.RelativeCurveTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3], fArr[i7 + 4], fArr[i7 + 5]));
                    i7 += 6;
                }
                return;
            case 'h':
                int i20 = i6 - 1;
                while (i7 <= i20) {
                    arrayList.add(new h.RelativeHorizontalTo(fArr[i7]));
                    i7++;
                }
                return;
            case 'l':
                int i21 = i6 - 2;
                while (i7 <= i21) {
                    arrayList.add(new h.RelativeLineTo(fArr[i7], fArr[i7 + 1]));
                    i7 += 2;
                }
                return;
            case 'm':
                c(arrayList, fArr, i6);
                return;
            case LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED /* 113 */:
                int i22 = i6 - 4;
                while (i7 <= i22) {
                    arrayList.add(new h.RelativeQuadTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3]));
                    i7 += 4;
                }
                return;
            case 's':
                int i23 = i6 - 4;
                while (i7 <= i23) {
                    arrayList.add(new h.RelativeReflectiveCurveTo(fArr[i7], fArr[i7 + 1], fArr[i7 + 2], fArr[i7 + 3]));
                    i7 += 4;
                }
                return;
            case 't':
                int i24 = i6 - 2;
                while (i7 <= i24) {
                    arrayList.add(new h.RelativeReflectiveQuadTo(fArr[i7], fArr[i7 + 1]));
                    i7 += 2;
                }
                return;
            case 'v':
                int i25 = i6 - 1;
                while (i7 <= i25) {
                    arrayList.add(new h.RelativeVerticalTo(fArr[i7]));
                    i7++;
                }
                return;
            default:
                throw new IllegalArgumentException("Unknown command for: " + c7);
        }
    }

    private static final void b(List<h> list, float[] fArr, int i6) {
        int i7 = i6 - 2;
        if (i7 >= 0) {
            list.add(new h.MoveTo(fArr[0], fArr[1]));
            for (int i8 = 2; i8 <= i7; i8 += 2) {
                list.add(new h.LineTo(fArr[i8], fArr[i8 + 1]));
            }
        }
    }

    private static final void c(List<h> list, float[] fArr, int i6) {
        int i7 = i6 - 2;
        if (i7 >= 0) {
            list.add(new h.RelativeMoveTo(fArr[0], fArr[1]));
            for (int i8 = 2; i8 <= i7; i8 += 2) {
                list.add(new h.RelativeLineTo(fArr[i8], fArr[i8 + 1]));
            }
        }
    }
}
