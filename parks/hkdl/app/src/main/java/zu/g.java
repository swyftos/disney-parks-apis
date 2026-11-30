package zu;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.gms.vision.barcode.Barcode;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "imageUrl", "", "imagePlaceHolderRes", "errorImage", "contentDescription", "", "b", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCircleShapeAsyncImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircleShapeAsyncImage.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/CircleShapeAsyncImageKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,54:1\n75#2:55\n*S KotlinDebug\n*F\n+ 1 CircleShapeAsyncImage.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/CircleShapeAsyncImageKt\n*L\n34#1:55\n*E\n"})
public final class g {
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x0120  */
    /* JADX WARN: Code duplicated, block: B:68:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void b(Modifier modifier, final String str, final int i, Integer num, final String str2, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        Integer num2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Integer num3;
        d3 d3VarF;
        Modifier modifier4;
        Integer num4;
        int iIntValue;
        int i5;
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        Composer composerD = composer.D(596805971);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerD.z(i) ? 256 : Barcode.ITF;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i4 |= composerD.changed(num2) ? Barcode.PDF417 : Barcode.UPC_E;
            }
            if ((i2 & 24576) == 0) {
                if (composerD.changed(str2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i4 |= i5;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(596805971, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.CircleShapeAsyncImage (CircleShapeAsyncImage.kt:31)");
                }
                rb.f.a aVarC = new rb.f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(str);
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = i;
                }
                modifier3 = modifier4;
                composer2 = composerD;
                bb.t.b(rb.g.a(rb.k.e(aVarC, iIntValue), true).a(), str2, c2.e.a(modifier4, n0.h.g()), b3.d.c(i, composerD, (i4 >> 6) & 14), (i2.d) null, (i2.d) null, (Function1) null, (Function1) null, (Function1) null, (y1.e) null, u2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, composer2, (i4 >> 9) & 112, 6, 31728);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                num3 = num4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                num3 = num2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: zu.f
                    public final Object invoke(Object obj, Object obj2) {
                        return g.c(modifier3, str, i, num3, str2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        num2 = num;
        if ((i2 & 24576) == 0) {
            if (composerD.changed(str2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i4 |= i5;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i7 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(596805971, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.CircleShapeAsyncImage (CircleShapeAsyncImage.kt:31)");
            }
            rb.f.a aVarC2 = new rb.f.a((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).c(str);
            if (num4 != null) {
                iIntValue = num4.intValue();
            } else {
                iIntValue = i;
            }
            modifier3 = modifier4;
            composer2 = composerD;
            bb.t.b(rb.g.a(rb.k.e(aVarC2, iIntValue), true).a(), str2, c2.e.a(modifier4, n0.h.g()), b3.d.c(i, composerD, (i4 >> 6) & 14), (i2.d) null, (i2.d) null, (Function1) null, (Function1) null, (Function1) null, (y1.e) null, u2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, composer2, (i4 >> 9) & 112, 6, 31728);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            num3 = num4;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            num3 = num2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: zu.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.c(modifier3, str, i, num3, str2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, String str, int i, Integer num, String str2, int i2, int i3, Composer composer, int i4) {
        b(modifier, str, i, num, str2, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
