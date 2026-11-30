package p009o0;

import g3.e;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.TransformedText;
import l3.e1;
import l3.i0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Ll3/e1;", "Lg3/e;", "text", "Ll3/c1;", "c", "(Ll3/e1;Lg3/e;)Ll3/c1;", "", "originalLength", "limit", "", "e", "(Ll3/c1;II)V", "originalOffset", "offset", "h", "(III)V", "transformedOffset", "transformedLength", "g", "Ll3/i0;", "a", "Ll3/i0;", "d", "()Ll3/i0;", "ValidatingEmptyOffsetMappingIdentity", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nValidatingOffsetMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidatingOffsetMapping.kt\nandroidx/compose/foundation/text/ValidatingOffsetMappingKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,135:1\n51#2,4:136\n51#2,4:140\n*S KotlinDebug\n*F\n+ 1 ValidatingOffsetMapping.kt\nandroidx/compose/foundation/text/ValidatingOffsetMappingKt\n*L\n117#1:136,4\n129#1:140,4\n*E\n"})
public final class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i0 f19972a = new a6(i0.INSTANCE.a(), 0, 0);

    public static final TransformedText c(e1 e1Var, e eVar) {
        TransformedText transformedTextA = e1Var.a(eVar);
        f(transformedTextA, eVar.length(), 0, 2, null);
        return new TransformedText(transformedTextA.getText(), new a6(transformedTextA.getOffsetMapping(), eVar.length(), transformedTextA.getText().length()));
    }

    public static final i0 d() {
        return f19972a;
    }

    public static final void e(TransformedText transformedText, int i6, int i7) {
        int length = transformedText.getText().length();
        int iMin = Math.min(i6, i7);
        for (int i8 = 0; i8 < iMin; i8++) {
            g(transformedText.getOffsetMapping().b(i8), length, i8);
        }
        g(transformedText.getOffsetMapping().b(i6), length, i6);
        int iMin2 = Math.min(length, i7);
        for (int i9 = 0; i9 < iMin2; i9++) {
            h(transformedText.getOffsetMapping().a(i9), i6, i9);
        }
        h(transformedText.getOffsetMapping().a(length), i6, length);
    }

    public static /* synthetic */ void f(TransformedText transformedText, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i7 = 100;
        }
        e(transformedText, i6, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(int i6, int i7, int i8) {
        boolean z6 = false;
        if (i6 >= 0 && i6 <= i7) {
            z6 = true;
        }
        if (z6) {
            return;
        }
        f0.e.c("OffsetMapping.originalToTransformed returned invalid mapping: " + i8 + " -> " + i6 + " is not in range of transformed text [0, " + i7 + ']');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(int i6, int i7, int i8) {
        boolean z6 = false;
        if (i6 >= 0 && i6 <= i7) {
            z6 = true;
        }
        if (z6) {
            return;
        }
        f0.e.c("OffsetMapping.transformedToOriginal returned invalid mapping: " + i8 + " -> " + i6 + " is not in range of original text [0, " + i7 + ']');
    }
}
