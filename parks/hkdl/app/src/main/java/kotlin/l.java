package kotlin;

import androidx.compose.runtime.Composer;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import e2.k;
import i2.d;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.v;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkh0/l;", MMEConstants.EMPTY, MMEConstants.EMPTY, "link", "Lkh0/k;", "a", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Lkh0/k;", "Li2/d;", "painter", "Le2/k;", "c", "(Li2/d;Landroidx/compose/runtime/Composer;I)J", "Lu3/d;", "density", "containerSize", "intrinsicImageSize", "Lkh0/k0;", "b", "(Lu3/d;JJ)Lkh0/k0;", "multiplatform-markdown-renderer_release"}, k = 1, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public interface l {

    @Metadata(k = 3, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageTransformer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageTransformer.kt\ncom/mikepenz/markdown/model/ImageTransformer$DefaultImpls\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,71:1\n153#2:72\n33#2:73\n153#2:77\n33#2:81\n33#2:99\n53#3,3:74\n60#3:79\n53#3,3:82\n60#3:86\n60#3:89\n70#3:92\n70#3:95\n60#3:98\n53#3,3:100\n57#4:78\n57#4:85\n57#4:88\n61#4:91\n61#4:94\n57#4:97\n22#5:80\n22#5:87\n22#5:90\n22#5:93\n22#5:96\n*S KotlinDebug\n*F\n+ 1 ImageTransformer.kt\ncom/mikepenz/markdown/model/ImageTransformer$DefaultImpls\n*L\n37#1:72\n38#1:73\n39#1:77\n40#1:81\n48#1:99\n38#1:74,3\n40#1:79\n40#1:82,3\n42#1:86\n43#1:89\n44#1:92\n46#1:95\n46#1:98\n48#1:100,3\n40#1:78\n42#1:85\n43#1:88\n44#1:91\n46#1:94\n46#1:97\n40#1:80\n42#1:87\n43#1:90\n44#1:93\n46#1:96\n*E\n"})
    public static final class a {
        public static long a(l lVar, d dVar, Composer composer, int i) {
            Intrinsics.checkNotNullParameter(dVar, "painter");
            composer.v(-1760964640);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1760964640, i, -1, "com.mikepenz.markdown.model.ImageTransformer.intrinsicSize (ImageTransformer.kt:27)");
            }
            long jK = dVar.k();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return jK;
        }

        public static PlaceholderConfig b(l lVar, u3.d dVar, long j, long j2) {
            long jD;
            Intrinsics.checkNotNullParameter(dVar, "density");
            if (j == 9205357640488583168L) {
                jD = k.d((((long) Float.floatToRawIntBits(180.0f)) << 32) | (((long) Float.floatToRawIntBits(180.0f)) & 4294967295L));
            } else if (j2 == 9205357640488583168L) {
                jD = k.d((((long) Float.floatToRawIntBits(v.h(dVar.Q(Float.intBitsToFloat((int) (j >> 32)))))) << 32) | (((long) Float.floatToRawIntBits(180.0f)) & 4294967295L));
            } else {
                int i = (int) (j2 >> 32);
                int i2 = (int) (j >> 32);
                float fMin = Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
                float fIntBitsToFloat = Float.intBitsToFloat(i) < Float.intBitsToFloat(i2) ? Float.intBitsToFloat((int) (j2 & 4294967295L)) : (Float.intBitsToFloat((int) (j2 & 4294967295L)) * Float.intBitsToFloat(i2)) / Float.intBitsToFloat(i);
                jD = k.d((((long) Float.floatToRawIntBits(v.h(dVar.Q(fMin)))) << 32) | (((long) Float.floatToRawIntBits(v.h(dVar.Q(fIntBitsToFloat)))) & 4294967295L));
            }
            return new PlaceholderConfig(jD, 0, false, 6, null);
        }
    }

    ImageData a(String str, Composer composer, int i);

    PlaceholderConfig b(u3.d density, long containerSize, long intrinsicImageSize);

    long c(d dVar, Composer composer, int i);
}
