package n2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.z1;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l4.l;
import m2.d;
import m2.j;
import m2.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0016\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\b*\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a9\u0010$\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a9\u0010%\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006("}, d2 = {"", "id", "Landroidx/compose/ui/graphics/z1;", "defValue", "b", "(II)I", "Landroidx/compose/ui/graphics/a2;", "c", "Lorg/xmlpull/v1/XmlPullParser;", "", "d", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "Ln2/a;", "Landroid/content/res/Resources;", "res", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "Lm2/d$a;", "builder", "nestedGroups", "g", "(Ln2/a;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;Lm2/d$a;I)I", "j", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", "a", "(Ln2/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)Lm2/d$a;", "", "i", "(Ln2/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;Lm2/d$a;)V", "Ll4/d;", "complexColor", "Landroidx/compose/ui/graphics/a0;", "e", "(Ll4/d;)Landroidx/compose/ui/graphics/a0;", "f", "h", "I", "FILL_TYPE_WINDING", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nXmlVectorParser.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,693:1\n1#2:694\n123#3:695\n123#3:696\n*S KotlinDebug\n*F\n+ 1 XmlVectorParser.android.kt\nandroidx/compose/ui/graphics/vector/compat/XmlVectorParser_androidKt\n*L\n234#1:695\n235#1:696\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f19911a = 0;

    @NotNull
    public static final d.a a(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @Nullable Resources.Theme theme, @NotNull AttributeSet attributeSet) throws XmlPullParserException {
        long j6;
        int iZ;
        ColorStateList colorStateListF;
        b bVar = b.f19885a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.F());
        boolean zE = androidVectorParser.e(typedArrayL, "autoMirrored", bVar.a(), false);
        float fH = androidVectorParser.h(typedArrayL, "viewportWidth", bVar.H(), 0.0f);
        float fH2 = androidVectorParser.h(typedArrayL, "viewportHeight", bVar.G(), 0.0f);
        if (fH <= 0.0f) {
            throw new XmlPullParserException(typedArrayL.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fH2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayL.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float fB = androidVectorParser.b(typedArrayL, bVar.I(), 0.0f);
        float fB2 = androidVectorParser.b(typedArrayL, bVar.n(), 0.0f);
        if (typedArrayL.hasValue(bVar.D())) {
            TypedValue typedValue = new TypedValue();
            typedArrayL.getValue(bVar.D(), typedValue);
            j6 = (typedValue.type == 2 || (colorStateListF = androidVectorParser.f(typedArrayL, theme, "tint", bVar.D())) == null) ? i0.INSTANCE.j() : k0.b(colorStateListF.getDefaultColor());
        } else {
            j6 = i0.INSTANCE.j();
        }
        long j7 = j6;
        int iD = androidVectorParser.d(typedArrayL, bVar.E(), -1);
        if (iD == -1) {
            iZ = x.INSTANCE.z();
        } else if (iD == 3) {
            iZ = x.INSTANCE.B();
        } else if (iD == 5) {
            iZ = x.INSTANCE.z();
        } else if (iD != 9) {
            switch (iD) {
                case 14:
                    iZ = x.INSTANCE.q();
                    break;
                case 15:
                    iZ = x.INSTANCE.v();
                    break;
                case 16:
                    iZ = x.INSTANCE.t();
                    break;
                default:
                    iZ = x.INSTANCE.z();
                    break;
            }
        } else {
            iZ = x.INSTANCE.y();
        }
        int i6 = iZ;
        float fH3 = h.h(fB / resources.getDisplayMetrics().density);
        float fH4 = h.h(fB2 / resources.getDisplayMetrics().density);
        typedArrayL.recycle();
        return new d.a(null, fH3, fH4, fH, fH2, j7, i6, zE, 1, null);
    }

    private static final int b(int i6, int i7) {
        if (i6 == 0) {
            return z1.INSTANCE.a();
        }
        if (i6 != 1) {
            return i6 != 2 ? i7 : z1.INSTANCE.c();
        }
        return z1.INSTANCE.b();
    }

    private static final int c(int i6, int i7) {
        if (i6 == 0) {
            return a2.INSTANCE.b();
        }
        if (i6 != 1) {
            return i6 != 2 ? i7 : a2.INSTANCE.a();
        }
        return a2.INSTANCE.c();
    }

    public static final boolean d(@NotNull XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1 || (xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3);
    }

    private static final a0 e(l4.d dVar) {
        if (!dVar.l()) {
            return null;
        }
        Shader shaderF = dVar.f();
        return shaderF != null ? b0.a(shaderF) : new SolidColor(k0.b(dVar.e()), null);
    }

    public static final void f(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @Nullable Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull d.a aVar) {
        b bVar = b.f19885a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.b());
        String strJ = androidVectorParser.j(typedArrayL, bVar.c());
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        String strJ2 = androidVectorParser.j(typedArrayL, bVar.d());
        List listD = strJ2 == null ? o.d() : j.b(androidVectorParser.pathParser, strJ2, null, 2, null);
        typedArrayL.recycle();
        d.a.b(aVar, str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, listD, 254, null);
    }

    public static final int g(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @NotNull AttributeSet attributeSet, @Nullable Resources.Theme theme, @NotNull d.a aVar, int i6) throws XmlPullParserException {
        int eventType = androidVectorParser.getXmlParser().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !Intrinsics.areEqual("group", androidVectorParser.getXmlParser().getName())) {
                return i6;
            }
            int i7 = i6 + 1;
            for (int i8 = 0; i8 < i7; i8++) {
                aVar.g();
            }
            return 0;
        }
        String name = androidVectorParser.getXmlParser().getName();
        if (name == null) {
            return i6;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i6;
            }
            f(androidVectorParser, resources, theme, attributeSet, aVar);
            return i6 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i6;
            }
            i(androidVectorParser, resources, theme, attributeSet, aVar);
            return i6;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i6;
        }
        h(androidVectorParser, resources, theme, attributeSet, aVar);
        return i6;
    }

    public static final void h(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @Nullable Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull d.a aVar) {
        b bVar = b.f19885a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.e());
        float fH = androidVectorParser.h(typedArrayL, "rotation", bVar.i(), 0.0f);
        float fC = androidVectorParser.c(typedArrayL, bVar.g(), 0.0f);
        float fC2 = androidVectorParser.c(typedArrayL, bVar.h(), 0.0f);
        float fH2 = androidVectorParser.h(typedArrayL, "scaleX", bVar.j(), 1.0f);
        float fH3 = androidVectorParser.h(typedArrayL, "scaleY", bVar.k(), 1.0f);
        float fH4 = androidVectorParser.h(typedArrayL, "translateX", bVar.l(), 0.0f);
        float fH5 = androidVectorParser.h(typedArrayL, "translateY", bVar.m(), 0.0f);
        String strJ = androidVectorParser.j(typedArrayL, bVar.f());
        if (strJ == null) {
            strJ = "";
        }
        typedArrayL.recycle();
        aVar.a(strJ, fH, fC, fC2, fH2, fH3, fH4, fH5, o.d());
    }

    public static final void i(@NotNull AndroidVectorParser androidVectorParser, @NotNull Resources resources, @Nullable Resources.Theme theme, @NotNull AttributeSet attributeSet, @NotNull d.a aVar) throws IllegalArgumentException {
        b bVar = b.f19885a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.o());
        if (!l.p(androidVectorParser.getXmlParser(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strJ = androidVectorParser.j(typedArrayL, bVar.r());
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        String strJ2 = androidVectorParser.j(typedArrayL, bVar.s());
        List<? extends m2.h> listD = strJ2 == null ? o.d() : j.b(androidVectorParser.pathParser, strJ2, null, 2, null);
        l4.d dVarG = androidVectorParser.g(typedArrayL, theme, "fillColor", bVar.q(), 0);
        float fH = androidVectorParser.h(typedArrayL, "fillAlpha", bVar.p(), 1.0f);
        int iB = b(androidVectorParser.i(typedArrayL, "strokeLineCap", bVar.v(), -1), z1.INSTANCE.a());
        int iC = c(androidVectorParser.i(typedArrayL, "strokeLineJoin", bVar.w(), -1), a2.INSTANCE.a());
        float fH2 = androidVectorParser.h(typedArrayL, "strokeMiterLimit", bVar.x(), 1.0f);
        l4.d dVarG2 = androidVectorParser.g(typedArrayL, theme, "strokeColor", bVar.u(), 0);
        float fH3 = androidVectorParser.h(typedArrayL, "strokeAlpha", bVar.t(), 1.0f);
        float fH4 = androidVectorParser.h(typedArrayL, "strokeWidth", bVar.y(), 1.0f);
        float fH5 = androidVectorParser.h(typedArrayL, "trimPathEnd", bVar.z(), 1.0f);
        float fH6 = androidVectorParser.h(typedArrayL, "trimPathOffset", bVar.B(), 0.0f);
        float fH7 = androidVectorParser.h(typedArrayL, "trimPathStart", bVar.C(), 0.0f);
        int i6 = androidVectorParser.i(typedArrayL, "fillType", bVar.A(), f19911a);
        typedArrayL.recycle();
        aVar.c(listD, i6 == 0 ? m1.INSTANCE.b() : m1.INSTANCE.a(), str, e(dVarG), fH, e(dVarG2), fH3, fH4, iB, iC, fH2, fH7, fH5, fH6);
    }

    @NotNull
    public static final XmlPullParser j(@NotNull XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
