package p009o0;

import e2.e;
import e2.g;
import e2.h;
import e2.k;
import g3.TextLayoutResult;
import g3.TextStyle;
import g3.b0;
import g3.w;
import k3.l;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import r3.v;
import u3.c;
import u3.d;
import u3.r;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lg3/z2;", "style", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "", "text", "", "maxLines", "Lu3/r;", "a", "(Lg3/z2;Lu3/d;Lk3/l$b;Ljava/lang/String;I)J", "Lg3/u2;", "layoutResult", "Lu2/r;", "layoutCoordinates", "focusOffset", "Lkotlin/Function0;", "sizeForDefaultText", "Le2/g;", "c", "(Lg3/u2;Lu2/r;ILkotlin/jvm/functions/Function0;)Le2/g;", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "EmptyTextReplacement", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegateKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,455:1\n30#2:456\n80#3:457\n90#3:459\n53#3,3:461\n60#3:465\n70#3:468\n53#3,3:470\n59#4:458\n30#5:460\n30#5:469\n65#6:464\n69#6:467\n22#7:466\n57#8,6:473\n33#9:479\n*S KotlinDebug\n*F\n+ 1 TextFieldDelegate.kt\nandroidx/compose/foundation/text/TextFieldDelegateKt\n*L\n91#1:456\n91#1:457\n449#1:459\n452#1:461,3\n453#1:465\n453#1:468\n453#1:470,3\n449#1:458\n452#1:460\n453#1:469\n453#1:464\n453#1:467\n453#1:466\n453#1:473,6\n453#1:479\n*E\n"})
public final class t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20460a = StringsKt.repeat("H", 10);

    public static final long a(TextStyle textStyle, d dVar, l.b bVar, String str, int i6) {
        w wVarA = b0.a(str, textStyle, c.b(0, 0, 0, 0, 15, null), dVar, bVar, (64 & 32) != 0 ? CollectionsKt.emptyList() : CollectionsKt.emptyList(), (64 & 64) != 0 ? CollectionsKt.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : i6, (64 & 256) != 0 ? v.INSTANCE.a() : v.INSTANCE.a());
        return r.c((((long) l3.a(wVarA.a())) << 32) | (((long) l3.a(wVarA.getHeight())) & 4294967295L));
    }

    public static /* synthetic */ long b(TextStyle textStyle, d dVar, l.b bVar, String str, int i6, int i7, Object obj) {
        if ((i7 & 8) != 0) {
            str = f20460a;
        }
        if ((i7 & 16) != 0) {
            i6 = 1;
        }
        return a(textStyle, dVar, bVar, str, i6);
    }

    public static final g c(TextLayoutResult textLayoutResult, u2.r rVar, int i6, Function0<r> function0) {
        g gVarD;
        if (i6 < textLayoutResult.getLayoutInput().getText().length()) {
            gVarD = textLayoutResult.d(i6);
        } else {
            gVarD = i6 != 0 ? textLayoutResult.d(i6 - 1) : new g(0.0f, 0.0f, 1.0f, (int) (((r) function0.invoke()).getPackedValue() & 4294967295L));
        }
        long jO = rVar.O(e.e((((long) Float.floatToRawIntBits(gVarD.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarD.getLeft())) << 32)));
        return h.b(e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jO >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jO & 4294967295L)))) & 4294967295L)), k.d((((long) Float.floatToRawIntBits(gVarD.getBottom() - gVarD.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(gVarD.getRight() - gVarD.getLeft())) << 32)));
    }

    public static final String d() {
        return f20460a;
    }
}
