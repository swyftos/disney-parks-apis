package m2;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0018\b\u0002\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"Lm2/j;", "", "<init>", "()V", "", "pathData", "Ljava/util/ArrayList;", "Lm2/h;", "Lkotlin/collections/ArrayList;", "nodes", "a", "(Ljava/lang/String;Ljava/util/ArrayList;)Ljava/util/ArrayList;", "", "[F", "nodeData", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathParser.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParser\n+ 2 FastFloatParser.kt\nandroidx/compose/ui/graphics/vector/FastFloatParserKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,546:1\n152#1,6:550\n41#2:547\n43#2:548\n22#3:549\n*S KotlinDebug\n*F\n+ 1 PathParser.kt\nandroidx/compose/ui/graphics/vector/PathParser\n*L\n135#1:550,6\n129#1:547\n130#1:548\n130#1:549\n*E\n"})
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private float[] nodeData = new float[64];

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ArrayList b(j jVar, String str, ArrayList arrayList, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            arrayList = new ArrayList();
        }
        return jVar.a(str, arrayList);
    }

    @NotNull
    public final ArrayList<h> a(@NotNull String pathData, @NotNull ArrayList<h> nodes) {
        int i6;
        char cCharAt;
        int i7;
        int length = pathData.length();
        int i8 = 0;
        while (i8 < length && Intrinsics.compare(pathData.charAt(i8), 32) <= 0) {
            i8++;
        }
        while (length > i8 && Intrinsics.compare(pathData.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i9 = 0;
        while (i8 < length) {
            while (true) {
                i6 = i8 + 1;
                cCharAt = pathData.charAt(i8);
                int i10 = cCharAt | ' ';
                if ((i10 - 97) * (i10 - 122) <= 0 && i10 != 101) {
                    break;
                }
                if (i6 >= length) {
                    cCharAt = 0;
                    break;
                }
                i8 = i6;
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i9 = 0;
                    while (true) {
                        if (i6 >= length || Intrinsics.compare(pathData.charAt(i6), 32) > 0) {
                            long jA = b.a(pathData, i6, length);
                            i7 = (int) (jA >>> 32);
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (jA & 4294967295L));
                            if (!Float.isNaN(fIntBitsToFloat)) {
                                float[] fArr = this.nodeData;
                                int i11 = i9 + 1;
                                fArr[i9] = fIntBitsToFloat;
                                if (i11 >= fArr.length) {
                                    float[] fArr2 = new float[i11 * 2];
                                    this.nodeData = fArr2;
                                    ArraysKt.copyInto(fArr, fArr2, 0, 0, fArr.length);
                                }
                                i9 = i11;
                            }
                            while (i7 < length && pathData.charAt(i7) == ',') {
                                i7++;
                            }
                            if (i7 >= length || Float.isNaN(fIntBitsToFloat)) {
                                break;
                            }
                            i6 = i7;
                        } else {
                            i6++;
                        }
                    }
                    i6 = i7;
                }
                i.a(cCharAt, nodes, this.nodeData, i9);
            }
            i8 = i6;
        }
        return nodes;
    }
}
