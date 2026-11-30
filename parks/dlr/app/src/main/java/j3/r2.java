package j3;

import androidx.compose.ui.graphics.Shadow;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q3.LocaleList;
import u3.TextGeometricTransform;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a½\u0001\u0010\u0002\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u000103H\u0000¢\u0006\u0004\b\u0002\u00105\u001a\u001f\u00107\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b7\u00108\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00109\"\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109\"\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?¨\u0006A"}, d2 = {"Lx3/v;", "a", "b", "", "t", "f", "(JJF)J", "T", "fraction", "d", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Lj3/p2;", "start", "stop", "c", "(Lj3/p2;Lj3/p2;F)Lj3/p2;", "Lj3/m0;", "e", "(Lj3/m0;Lj3/m0;F)Lj3/m0;", "style", "h", "(Lj3/p2;)Lj3/p2;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "fontSize", "Ln3/e0;", "fontWeight", "Ln3/z;", "fontStyle", "Ln3/a0;", "fontSynthesis", "Ln3/m;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lu3/a;", "baselineShift", "Lu3/q;", "textGeometricTransform", "Lq3/e;", "localeList", "background", "Lu3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "platformStyle", "Lj2/g;", "drawStyle", "(Lj3/p2;JLandroidx/compose/ui/graphics/a0;FJLn3/e0;Ln3/z;Ln3/a0;Ln3/m;Ljava/lang/String;JLu3/a;Lu3/q;Lq3/e;JLu3/k;Landroidx/compose/ui/graphics/v1;Lj3/m0;Lj2/g;)Lj3/p2;", "other", "g", "(Lj3/p2;Lj3/m0;)Lj3/m0;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Lu3/p;", "Lu3/p;", "DefaultColorForegroundStyle", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpanStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,901:1\n252#2:902\n252#2:903\n252#2:904\n247#2,6:907\n247#2,6:914\n252#2:921\n252#2:922\n646#3:905\n635#3:906\n635#3:913\n635#3:920\n646#3:923\n635#3:924\n*S KotlinDebug\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n*L\n713#1:902\n786#1:903\n793#1:904\n837#1:907,6\n843#1:914,6\n874#1:921\n880#1:922\n801#1:905\n801#1:906\n838#1:913\n854#1:920\n888#1:923\n888#1:924\n*E\n"})
public final class r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f17065a = x3.w.i(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f17066b = x3.w.i(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f17067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f17068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final u3.p f17069e;

    static {
        androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
        f17067c = companion.i();
        long jA = companion.a();
        f17068d = jA;
        f17069e = u3.p.INSTANCE.b(jA);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0183  */
    /* JADX WARN: Code duplicated, block: B:102:0x0187  */
    /* JADX WARN: Code duplicated, block: B:105:0x0193  */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:108:0x019c  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:11:0x003a A[PHI: r11
  0x003a: PHI (r11v7 long) = 
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v1 long)
  (r11v8 long)
 binds: [B:41:0x00ab, B:53:0x00dd, B:50:0x00d1, B:47:0x00c5, B:44:0x00b9, B:39:0x009d, B:34:0x008e, B:28:0x0076, B:25:0x006e, B:22:0x0062, B:19:0x0056, B:9:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x013e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:88:0x015c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0166  */
    /* JADX WARN: Code duplicated, block: B:93:0x016c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0171  */
    /* JADX WARN: Code duplicated, block: B:96:0x0175  */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Code duplicated, block: B:99:0x017e  */
    @NotNull
    public static final SpanStyle b(@NotNull SpanStyle spanStyle, long j6, @Nullable androidx.compose.ui.graphics.a0 a0Var, float f6, long j7, @Nullable FontWeight fontWeight, @Nullable n3.z zVar, @Nullable n3.a0 a0Var2, @Nullable n3.m mVar, @Nullable String str, long j8, @Nullable u3.a aVar, @Nullable TextGeometricTransform textGeometricTransform, @Nullable LocaleList localeList, long j9, @Nullable u3.k kVar, @Nullable Shadow shadow, @Nullable m0 m0Var, @Nullable j2.g gVar) {
        long fontSize;
        TextGeometricTransform textGeometricTransform2;
        long background;
        j2.g gVar2;
        u3.p pVarB;
        n3.m fontFamily;
        FontWeight fontWeight2;
        n3.z fontStyle;
        n3.a0 fontSynthesis;
        long letterSpacing;
        LocaleList localeList2;
        j2.g drawStyle;
        String fontFeatureSettings = str;
        u3.a baselineShift = aVar;
        u3.k textDecoration = kVar;
        Shadow shadow2 = shadow;
        if (!(x3.v.f(j7) == 0)) {
            fontSize = j7;
            if (!x3.v.e(fontSize, spanStyle.getFontSize())) {
                textGeometricTransform2 = textGeometricTransform;
                background = j9;
                gVar2 = gVar;
            }
            if (a0Var != null) {
                pVarB = u3.p.INSTANCE.a(a0Var, f6);
            } else {
                pVarB = u3.p.INSTANCE.b(j6);
            }
            u3.p pVarG = spanStyle.getTextForegroundStyle().g(pVarB);
            if (mVar == null) {
                fontFamily = spanStyle.getFontFamily();
            } else {
                fontFamily = mVar;
            }
            if (x3.v.f(fontSize) == 0) {
                fontSize = spanStyle.getFontSize();
            }
            if (fontWeight == null) {
                fontWeight2 = spanStyle.getFontWeight();
            } else {
                fontWeight2 = fontWeight;
            }
            if (zVar == null) {
                fontStyle = spanStyle.getFontStyle();
            } else {
                fontStyle = zVar;
            }
            if (a0Var2 == null) {
                fontSynthesis = spanStyle.getFontSynthesis();
            } else {
                fontSynthesis = a0Var2;
            }
            if (fontFeatureSettings == null) {
                fontFeatureSettings = spanStyle.getFontFeatureSettings();
            }
            if (x3.v.f(j8) == 0) {
                letterSpacing = spanStyle.getLetterSpacing();
            } else {
                letterSpacing = j8;
            }
            if (baselineShift == null) {
                baselineShift = spanStyle.getBaselineShift();
            }
            if (textGeometricTransform2 == null) {
                textGeometricTransform2 = spanStyle.getTextGeometricTransform();
            }
            if (localeList == null) {
                localeList2 = spanStyle.getLocaleList();
            } else {
                localeList2 = localeList;
            }
            if (background == 16) {
                background = spanStyle.getBackground();
            }
            if (textDecoration == null) {
                textDecoration = spanStyle.getTextDecoration();
            }
            if (shadow2 == null) {
                shadow2 = spanStyle.getShadow();
            }
            Shadow shadow3 = shadow2;
            m0 m0VarG = g(spanStyle, m0Var);
            if (gVar2 == null) {
                drawStyle = spanStyle.getDrawStyle();
            } else {
                drawStyle = gVar2;
            }
            return new SpanStyle(pVarG, fontSize, fontWeight2, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform2, localeList2, background, textDecoration, shadow3, m0VarG, drawStyle, (DefaultConstructorMarker) null);
        }
        fontSize = j7;
        if ((a0Var != null || j6 == 16 || androidx.compose.ui.graphics.i0.s(j6, spanStyle.getTextForegroundStyle().getValue())) && ((zVar == null || Intrinsics.areEqual(zVar, spanStyle.getFontStyle())) && ((fontWeight == null || Intrinsics.areEqual(fontWeight, spanStyle.getFontWeight())) && (mVar == null || mVar == spanStyle.getFontFamily())))) {
            if ((x3.v.f(j8) == 0) || x3.v.e(j8, spanStyle.getLetterSpacing())) {
                if ((textDecoration == null || Intrinsics.areEqual(textDecoration, spanStyle.getTextDecoration())) && Intrinsics.areEqual(a0Var, spanStyle.getTextForegroundStyle().i()) && ((a0Var == null || f6 == spanStyle.getTextForegroundStyle().a()) && ((a0Var2 == null || Intrinsics.areEqual(a0Var2, spanStyle.getFontSynthesis())) && ((fontFeatureSettings == null || Intrinsics.areEqual(fontFeatureSettings, spanStyle.getFontFeatureSettings())) && (baselineShift == null || Intrinsics.areEqual(baselineShift, spanStyle.getBaselineShift())))))) {
                    if (textGeometricTransform != null) {
                        textGeometricTransform2 = textGeometricTransform;
                        if (Intrinsics.areEqual(textGeometricTransform2, spanStyle.getTextGeometricTransform())) {
                        }
                    } else {
                        textGeometricTransform2 = textGeometricTransform;
                    }
                    if (localeList == null || Intrinsics.areEqual(localeList, spanStyle.getLocaleList())) {
                        if (j9 != 16) {
                            background = j9;
                            if (androidx.compose.ui.graphics.i0.s(background, spanStyle.getBackground())) {
                            }
                        } else {
                            background = j9;
                        }
                        if ((shadow2 == null || Intrinsics.areEqual(shadow2, spanStyle.getShadow())) && (m0Var == null || Intrinsics.areEqual(m0Var, spanStyle.getPlatformStyle()))) {
                            gVar2 = gVar;
                            if (gVar2 == null || Intrinsics.areEqual(gVar2, spanStyle.getDrawStyle())) {
                                return spanStyle;
                            }
                        }
                    }
                    gVar2 = gVar;
                } else {
                    textGeometricTransform2 = textGeometricTransform;
                }
                background = j9;
                gVar2 = gVar;
            } else {
                textGeometricTransform2 = textGeometricTransform;
                background = j9;
                gVar2 = gVar;
            }
        } else {
            textGeometricTransform2 = textGeometricTransform;
            background = j9;
            gVar2 = gVar;
        }
        if (a0Var != null) {
            pVarB = u3.p.INSTANCE.a(a0Var, f6);
        } else {
            pVarB = u3.p.INSTANCE.b(j6);
        }
        u3.p pVarG2 = spanStyle.getTextForegroundStyle().g(pVarB);
        if (mVar == null) {
            fontFamily = spanStyle.getFontFamily();
        } else {
            fontFamily = mVar;
        }
        if (x3.v.f(fontSize) == 0) {
            fontSize = spanStyle.getFontSize();
        }
        if (fontWeight == null) {
            fontWeight2 = spanStyle.getFontWeight();
        } else {
            fontWeight2 = fontWeight;
        }
        if (zVar == null) {
            fontStyle = spanStyle.getFontStyle();
        } else {
            fontStyle = zVar;
        }
        if (a0Var2 == null) {
            fontSynthesis = spanStyle.getFontSynthesis();
        } else {
            fontSynthesis = a0Var2;
        }
        if (fontFeatureSettings == null) {
            fontFeatureSettings = spanStyle.getFontFeatureSettings();
        }
        if (x3.v.f(j8) == 0) {
            letterSpacing = spanStyle.getLetterSpacing();
        } else {
            letterSpacing = j8;
        }
        if (baselineShift == null) {
            baselineShift = spanStyle.getBaselineShift();
        }
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = spanStyle.getTextGeometricTransform();
        }
        if (localeList == null) {
            localeList2 = spanStyle.getLocaleList();
        } else {
            localeList2 = localeList;
        }
        if (background == 16) {
            background = spanStyle.getBackground();
        }
        if (textDecoration == null) {
            textDecoration = spanStyle.getTextDecoration();
        }
        if (shadow2 == null) {
            shadow2 = spanStyle.getShadow();
        }
        Shadow shadow4 = shadow2;
        m0 m0VarG2 = g(spanStyle, m0Var);
        if (gVar2 == null) {
            drawStyle = spanStyle.getDrawStyle();
        } else {
            drawStyle = gVar2;
        }
        return new SpanStyle(pVarG2, fontSize, fontWeight2, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform2, localeList2, background, textDecoration, shadow4, m0VarG2, drawStyle, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final SpanStyle c(@NotNull SpanStyle spanStyle, @NotNull SpanStyle spanStyle2, float f6) {
        u3.p pVarB = u3.m.b(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f6);
        n3.m mVar = (n3.m) d(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f6);
        long jF = f(spanStyle.getFontSize(), spanStyle2.getFontSize(), f6);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeightA = n3.h0.a(fontWeight, fontWeight2, f6);
        n3.z zVar = (n3.z) d(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f6);
        n3.a0 a0Var = (n3.a0) d(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f6);
        String str = (String) d(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f6);
        long jF2 = f(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f6);
        u3.a baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : u3.a.e(0.0f);
        u3.a baselineShift2 = spanStyle2.getBaselineShift();
        float fA = u3.b.a(multiplier, baselineShift2 != null ? baselineShift2.getMultiplier() : u3.a.e(0.0f), f6);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransformA = u3.r.a(textGeometricTransform, textGeometricTransform2, f6);
        LocaleList localeList = (LocaleList) d(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f6);
        long jH = androidx.compose.ui.graphics.k0.h(spanStyle.getBackground(), spanStyle2.getBackground(), f6);
        u3.k kVar = (u3.k) d(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f6);
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(pVarB, jF, fontWeightA, zVar, a0Var, mVar, str, jF2, u3.a.d(fA), textGeometricTransformA, localeList, jH, kVar, androidx.compose.ui.graphics.w1.a(shadow, shadow2, f6), e(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f6), (j2.g) d(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f6), (DefaultConstructorMarker) null);
    }

    public static final <T> T d(T t5, T t6, float f6) {
        return ((double) f6) < 0.5d ? t5 : t6;
    }

    private static final m0 e(m0 m0Var, m0 m0Var2, float f6) {
        if (m0Var == null && m0Var2 == null) {
            return null;
        }
        if (m0Var == null) {
            m0Var = m0.INSTANCE.a();
        }
        if (m0Var2 == null) {
            m0Var2 = m0.INSTANCE.a();
        }
        return d.c(m0Var, m0Var2, f6);
    }

    public static final long f(long j6, long j7, float f6) {
        return (x3.v.f(j6) == 0 || x3.v.f(j7) == 0) ? ((x3.v) d(x3.v.b(j6), x3.v.b(j7), f6)).getPackedValue() : x3.w.j(j6, j7, f6);
    }

    private static final m0 g(SpanStyle spanStyle, m0 m0Var) {
        if (spanStyle.getPlatformStyle() == null) {
            return m0Var;
        }
        return m0Var == null ? spanStyle.getPlatformStyle() : spanStyle.getPlatformStyle().b(m0Var);
    }

    @NotNull
    public static final SpanStyle h(@NotNull SpanStyle spanStyle) {
        u3.p pVarE = spanStyle.getTextForegroundStyle().e(new Function0() { // from class: j3.q2
            public final Object invoke() {
                return r2.i();
            }
        });
        long fontSize = x3.v.f(spanStyle.getFontSize()) == 0 ? f17065a : spanStyle.getFontSize();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = fontWeight;
        n3.z fontStyle = spanStyle.getFontStyle();
        n3.z zVarC = n3.z.c(fontStyle != null ? fontStyle.getValue() : n3.z.INSTANCE.b());
        n3.a0 fontSynthesis = spanStyle.getFontSynthesis();
        n3.a0 a0VarE = n3.a0.e(fontSynthesis != null ? fontSynthesis.getValue() : n3.a0.INSTANCE.a());
        n3.m fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = n3.m.INSTANCE.b();
        }
        n3.m mVar = fontFamily;
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long letterSpacing = x3.v.f(spanStyle.getLetterSpacing()) == 0 ? f17066b : spanStyle.getLetterSpacing();
        u3.a baselineShift = spanStyle.getBaselineShift();
        u3.a aVarD = u3.a.d(baselineShift != null ? baselineShift.getMultiplier() : u3.a.INSTANCE.a());
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransform2 = textGeometricTransform;
        LocaleList localeList = spanStyle.getLocaleList();
        if (localeList == null) {
            localeList = LocaleList.INSTANCE.a();
        }
        LocaleList localeList2 = localeList;
        long background = spanStyle.getBackground();
        if (background == 16) {
            background = f17067c;
        }
        long j6 = background;
        u3.k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = u3.k.INSTANCE.c();
        }
        u3.k kVar = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.a();
        }
        Shadow shadow2 = shadow;
        m0 platformStyle = spanStyle.getPlatformStyle();
        j2.g drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = j2.j.f16865a;
        }
        return new SpanStyle(pVarE, fontSize, fontWeight2, zVarC, a0VarE, mVar, str, letterSpacing, aVarD, textGeometricTransform2, localeList2, j6, kVar, shadow2, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u3.p i() {
        return f17069e;
    }
}
