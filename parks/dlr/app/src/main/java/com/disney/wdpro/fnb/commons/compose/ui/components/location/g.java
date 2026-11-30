package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a=\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", StringUtils.EMPTY, "imageUrl", StringUtils.EMPTY, "imagePlaceHolderRes", "errorImage", "contentDescription", StringUtils.EMPTY, "b", "(Landroidx/compose/ui/e;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final void b(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, final int i, @Nullable Integer num, @NotNull final String str2, @Nullable n1.m mVar, final int i2, final int i3) {
        androidx.compose.ui.e eVar2;
        int i4;
        Integer num2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final Integer num3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Integer num4;
        int iIntValue;
        int i5;
        Intrinsics.checkNotNullParameter(str, "imageUrl");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        n1.m mVarA = mVar.A(596805971);
        int i6 = i3 & 1;
        if (i6 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= mVarA.w(i) ? 256 : 128;
        }
        int i7 = i3 & 8;
        if (i7 == 0) {
            if ((i2 & 3072) == 0) {
                num2 = num;
                i4 |= mVarA.changed(num2) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (mVarA.changed(str2)) {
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
            if (mVarA.e(z, i4 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    num4 = null;
                } else {
                    num4 = num2;
                }
                if (n1.w.P()) {
                    n1.w.Y(596805971, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.CircleShapeAsyncImage (CircleShapeAsyncImage.kt:31)");
                }
                yb.f.a aVarC = new yb.f.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g())).c(str);
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    iIntValue = i;
                }
                eVar3 = eVar4;
                mVar2 = mVarA;
                ib.t.b(yb.g.a(yb.j.d(aVarC, iIntValue), true).a(), str2, f2.e.a(eVar4, o0.h.g()), e3.d.c(i, mVarA, (i4 >> 6) & 14), (l2.d) null, (l2.d) null, (Function1) null, (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVar2, (i4 >> 9) & 112, 6, 31728);
                if (n1.w.P()) {
                    n1.w.X();
                }
                num3 = num4;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                num3 = num2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.f
                    public final Object invoke(Object obj, Object obj2) {
                        return g.c(eVar3, str, i, num3, str2, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        num2 = num;
        if ((i2 & 24576) == 0) {
            if (mVarA.changed(str2)) {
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
        if (mVarA.e(z, i4 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i7 != 0) {
                num4 = null;
            } else {
                num4 = num2;
            }
            if (n1.w.P()) {
                n1.w.Y(596805971, i4, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.CircleShapeAsyncImage (CircleShapeAsyncImage.kt:31)");
            }
            yb.f.a aVarC2 = new yb.f.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g())).c(str);
            if (num4 != null) {
                iIntValue = num4.intValue();
            } else {
                iIntValue = i;
            }
            eVar3 = eVar4;
            mVar2 = mVarA;
            ib.t.b(yb.g.a(yb.j.d(aVarC2, iIntValue), true).a(), str2, f2.e.a(eVar4, o0.h.g()), e3.d.c(i, mVarA, (i4 >> 6) & 14), (l2.d) null, (l2.d) null, (Function1) null, (Function1) null, (Function1) null, (b2.e) null, x2.h.a.a(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVar2, (i4 >> 9) & 112, 6, 31728);
            if (n1.w.P()) {
                n1.w.X();
            }
            num3 = num4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            num3 = num2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.c(eVar3, str, i, num3, str2, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, String str, int i, Integer num, String str2, int i2, int i3, n1.m mVar, int i4) {
        b(eVar, str, i, num, str2, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }
}
