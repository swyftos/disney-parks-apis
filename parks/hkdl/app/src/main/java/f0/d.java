package f0;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.i0;
import g3.SpanStyle;
import k3.FontWeight;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.TextGeometricTransform;
import r3.k;
import u3.v;
import u3.x;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001bJ\u0015\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u00042\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u00042\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u0010\"J\u0015\u0010;\u001a\u00020\u00042\u0006\u0010:\u001a\u000209¢\u0006\u0004\b;\u0010\u0010J\u0015\u0010=\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0006¢\u0006\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010@¨\u0006B"}, d2 = {"Lf0/d;", "", "<init>", "()V", "", "q", "", "p", "()Ljava/lang/String;", "Lg3/j2;", "spanStyle", "e", "(Lg3/j2;)V", "Landroidx/compose/ui/graphics/i0;", "color", "m", "(J)V", "Lu3/v;", "textUnit", "j", "Lk3/d0;", "fontWeight", "g", "(Lk3/d0;)V", "Lk3/y;", "fontStyle", "o", "(I)V", "Lk3/z;", "fontSynthesis", "l", "Lr3/a;", "baselineShift", "k", "(F)V", "Lr3/q;", "textGeometricTransform", "i", "(Lr3/q;)V", "Lr3/k;", "textDecoration", "h", "(Lr3/k;)V", "Landroidx/compose/ui/graphics/v1;", "shadow", "d", "(Landroidx/compose/ui/graphics/v1;)V", "", "byte", "a", "(B)V", "", "int", "c", "", "float", "b", "Lkotlin/ULong;", "uLong", "n", "string", "f", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "Landroid/os/Parcel;", "parcel", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClipboardUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,557:1\n65#2:558\n69#2:561\n60#3:559\n70#3:562\n22#4:560\n22#4:563\n*S KotlinDebug\n*F\n+ 1 ClipboardUtils.android.kt\nandroidx/compose/foundation/internal/EncodeHelper\n*L\n270#1:558\n271#1:561\n270#1:559\n271#1:562\n270#1:560\n271#1:563\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private Parcel parcel = Parcel.obtain();

    public final void a(byte b7) {
        this.parcel.writeByte(b7);
    }

    public final void b(float f6) {
        this.parcel.writeFloat(f6);
    }

    public final void c(int i6) {
        this.parcel.writeInt(i6);
    }

    public final void d(Shadow shadow) {
        m(shadow.getColor());
        b(Float.intBitsToFloat((int) (shadow.getOffset() >> 32)));
        b(Float.intBitsToFloat((int) (shadow.getOffset() & 4294967295L)));
        b(shadow.getBlurRadius());
    }

    public final void e(SpanStyle spanStyle) {
        long jG = spanStyle.g();
        i0.Companion companion = i0.INSTANCE;
        if (!i0.r(jG, companion.i())) {
            a((byte) 1);
            m(spanStyle.g());
        }
        long fontSize = spanStyle.getFontSize();
        v.Companion companion2 = v.INSTANCE;
        if (!v.e(fontSize, companion2.a())) {
            a((byte) 2);
            j(spanStyle.getFontSize());
        }
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight != null) {
            a((byte) 3);
            g(fontWeight);
        }
        y fontStyle = spanStyle.getFontStyle();
        if (fontStyle != null) {
            int value = fontStyle.getValue();
            a((byte) 4);
            o(value);
        }
        z fontSynthesis = spanStyle.getFontSynthesis();
        if (fontSynthesis != null) {
            int value2 = fontSynthesis.getValue();
            a((byte) 5);
            l(value2);
        }
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings != null) {
            a((byte) 6);
            f(fontFeatureSettings);
        }
        if (!v.e(spanStyle.getLetterSpacing(), companion2.a())) {
            a((byte) 7);
            j(spanStyle.getLetterSpacing());
        }
        r3.a baselineShift = spanStyle.getBaselineShift();
        if (baselineShift != null) {
            float multiplier = baselineShift.getMultiplier();
            a((byte) 8);
            k(multiplier);
        }
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform != null) {
            a((byte) 9);
            i(textGeometricTransform);
        }
        if (!i0.r(spanStyle.getBackground(), companion.i())) {
            a((byte) 10);
            m(spanStyle.getBackground());
        }
        k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration != null) {
            a((byte) 11);
            h(textDecoration);
        }
        Shadow shadow = spanStyle.getShadow();
        if (shadow != null) {
            a((byte) 12);
            d(shadow);
        }
    }

    public final void f(String string) {
        this.parcel.writeString(string);
    }

    public final void g(FontWeight fontWeight) {
        c(fontWeight.v());
    }

    public final void h(k textDecoration) {
        c(textDecoration.getMask());
    }

    public final void i(TextGeometricTransform textGeometricTransform) {
        b(textGeometricTransform.getScaleX());
        b(textGeometricTransform.getSkewX());
    }

    public final void j(long textUnit) {
        long jG = v.g(textUnit);
        x.Companion companion = x.INSTANCE;
        byte b7 = 0;
        if (!x.g(jG, companion.c())) {
            if (x.g(jG, companion.b())) {
                b7 = 1;
            } else if (x.g(jG, companion.a())) {
                b7 = 2;
            }
        }
        a(b7);
        if (x.g(v.g(textUnit), companion.c())) {
            return;
        }
        b(v.h(textUnit));
    }

    public final void k(float baselineShift) {
        b(baselineShift);
    }

    public final void l(int fontSynthesis) {
        z.Companion companion = z.INSTANCE;
        byte b7 = 0;
        if (!z.h(fontSynthesis, companion.b())) {
            if (z.h(fontSynthesis, companion.a())) {
                b7 = 1;
            } else if (z.h(fontSynthesis, companion.d())) {
                b7 = 2;
            } else if (z.h(fontSynthesis, companion.c())) {
                b7 = 3;
            }
        }
        a(b7);
    }

    public final void m(long color) {
        n(color);
    }

    public final void n(long uLong) {
        this.parcel.writeLong(uLong);
    }

    public final void o(int fontStyle) {
        y.Companion companion = y.INSTANCE;
        byte b7 = 0;
        if (!y.f(fontStyle, companion.b()) && y.f(fontStyle, companion.a())) {
            b7 = 1;
        }
        a(b7);
    }

    public final String p() {
        return Base64.encodeToString(this.parcel.marshall(), 0);
    }

    public final void q() {
        this.parcel.recycle();
        this.parcel = Parcel.obtain();
    }
}
