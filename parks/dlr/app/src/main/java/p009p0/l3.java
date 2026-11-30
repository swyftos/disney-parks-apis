package p009p0;

import j3.Placeholder;
import j3.TextStyle;
import j3.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.m;
import org.jetbrains.annotations.NotNull;
import u3.v;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001as\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "", "a", "(F)I", "Lp0/k3;", "current", "Lj3/e;", "text", "Lj3/g3;", "style", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "", "softWrap", "Lu3/v;", "overflow", "maxLines", "minLines", "", "Lj3/e$d;", "Lj3/j0;", "placeholders", "b", "(Lp0/k3;Lj3/e;Lj3/g3;Lx3/d;Ln3/m$b;ZIIILjava/util/List;)Lp0/k3;", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,356:1\n26#2:357\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n*L\n310#1:357\n*E\n"})
public final class l3 {
    public static final int a(float f6) {
        return Math.round((float) Math.ceil(f6));
    }

    @NotNull
    public static final k3 b(@NotNull k3 k3Var, @NotNull e eVar, @NotNull TextStyle textStyle, @NotNull d dVar, @NotNull m.b bVar, boolean z5, int i6, int i7, int i8, @NotNull List<e.Range<Placeholder>> list) {
        boolean z6;
        int i9;
        int i10;
        int i11;
        List<e.Range<Placeholder>> list2;
        if (Intrinsics.areEqual(k3Var.getText(), eVar) && Intrinsics.areEqual(k3Var.getStyle(), textStyle)) {
            z6 = z5;
            if (k3Var.getSoftWrap() == z6) {
                i9 = i6;
                if (v.g(k3Var.getOverflow(), i9)) {
                    i10 = i7;
                    if (k3Var.getMaxLines() == i10) {
                        i11 = i8;
                        if (k3Var.getMinLines() == i11 && Intrinsics.areEqual(k3Var.getDensity(), dVar)) {
                            list2 = list;
                            if (Intrinsics.areEqual(k3Var.h(), list2)) {
                                bVar = bVar;
                                if (k3Var.getFontFamilyResolver() == bVar) {
                                    return k3Var;
                                }
                            } else {
                                bVar = bVar;
                            }
                        } else {
                            bVar = bVar;
                            list2 = list;
                        }
                    } else {
                        bVar = bVar;
                        i11 = i8;
                        list2 = list;
                    }
                } else {
                    bVar = bVar;
                    i10 = i7;
                    i11 = i8;
                    list2 = list;
                }
            }
            return new k3(eVar, textStyle, i10, i11, z6, i9, dVar, bVar, list2, null);
        }
        z6 = z5;
        i9 = i6;
        i10 = i7;
        i11 = i8;
        list2 = list;
        return new k3(eVar, textStyle, i10, i11, z6, i9, dVar, bVar, list2, null);
    }

    public static /* synthetic */ k3 c(k3 k3Var, e eVar, TextStyle textStyle, d dVar, m.b bVar, boolean z5, int i6, int i7, int i8, List list, int i9, Object obj) {
        if ((i9 & 32) != 0) {
            z5 = true;
        }
        if ((i9 & 64) != 0) {
            i6 = v.INSTANCE.a();
        }
        if ((i9 & 128) != 0) {
            i7 = Integer.MAX_VALUE;
        }
        if ((i9 & 256) != 0) {
            i8 = 1;
        }
        return b(k3Var, eVar, textStyle, dVar, bVar, z5, i6, i7, i8, list);
    }
}
