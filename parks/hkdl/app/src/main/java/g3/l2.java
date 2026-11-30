package g3;

import androidx.compose.ui.graphics.Shadow;
import k3.FontWeight;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.LocaleList;
import r3.TextGeometricTransform;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\f\u001a\u0004\u0018\u00010\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00102\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a½\u0001\u0010\u0002\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010-\u001a\u00020\u00162\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u00010\u00102\b\u00104\u001a\u0004\u0018\u000103H\u0000¢\u0006\u0004\b\u0002\u00105\u001a\u001f\u00107\u001a\u0004\u0018\u00010\u0010*\u00020\u000b2\b\u00106\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b7\u00108\"\u0014\u0010:\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u00109\"\u0014\u0010;\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u00109\"\u0014\u0010<\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109\"\u0014\u0010=\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00109\"\u0014\u0010@\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?¨\u0006A"}, d2 = {"Lu3/v;", "a", "b", "", "t", "f", "(JJF)J", "T", "fraction", "d", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Lg3/j2;", "start", "stop", "c", "(Lg3/j2;Lg3/j2;F)Lg3/j2;", "Lg3/h0;", "e", "(Lg3/h0;Lg3/h0;F)Lg3/h0;", "style", "h", "(Lg3/j2;)Lg3/j2;", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/a0;", "brush", "alpha", "fontSize", "Lk3/d0;", "fontWeight", "Lk3/y;", "fontStyle", "Lk3/z;", "fontSynthesis", "Lk3/l;", "fontFamily", "", "fontFeatureSettings", "letterSpacing", "Lr3/a;", "baselineShift", "Lr3/q;", "textGeometricTransform", "Ln3/e;", "localeList", "background", "Lr3/k;", "textDecoration", "Landroidx/compose/ui/graphics/v1;", "shadow", "platformStyle", "Lg2/g;", "drawStyle", "(Lg3/j2;JLandroidx/compose/ui/graphics/a0;FJLk3/d0;Lk3/y;Lk3/z;Lk3/l;Ljava/lang/String;JLr3/a;Lr3/q;Ln3/e;JLr3/k;Landroidx/compose/ui/graphics/v1;Lg3/h0;Lg2/g;)Lg3/j2;", "other", "g", "(Lg3/j2;Lg3/h0;)Lg3/h0;", "J", "DefaultFontSize", "DefaultLetterSpacing", "DefaultBackgroundColor", "DefaultColor", "Lr3/p;", "Lr3/p;", "DefaultColorForegroundStyle", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpanStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 3 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,901:1\n252#2:902\n252#2:903\n252#2:904\n247#2,6:907\n247#2,6:914\n252#2:921\n252#2:922\n646#3:905\n635#3:906\n635#3:913\n635#3:920\n646#3:923\n635#3:924\n*S KotlinDebug\n*F\n+ 1 SpanStyle.kt\nandroidx/compose/ui/text/SpanStyleKt\n*L\n713#1:902\n786#1:903\n793#1:904\n837#1:907,6\n843#1:914,6\n874#1:921\n880#1:922\n801#1:905\n801#1:906\n838#1:913\n854#1:920\n888#1:923\n888#1:924\n*E\n"})
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f15792a = u3.w.f(14);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f15793b = u3.w.f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f15794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f15795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r3.p f15796e;

    static {
        androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
        f15794c = companion.h();
        long jA = companion.a();
        f15795d = jA;
        f15796e = r3.p.INSTANCE.b(jA);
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
    public static final SpanStyle b(SpanStyle spanStyle, long j6, androidx.compose.ui.graphics.a0 a0Var, float f6, long j7, FontWeight fontWeight, k3.y yVar, k3.z zVar, k3.l lVar, String str, long j8, r3.a aVar, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j9, r3.k kVar, Shadow shadow, h0 h0Var, g2.g gVar) {
        long fontSize;
        TextGeometricTransform textGeometricTransform2;
        long background;
        g2.g gVar2;
        r3.p pVarB;
        k3.l fontFamily;
        FontWeight fontWeight2;
        k3.y fontStyle;
        k3.z fontSynthesis;
        long letterSpacing;
        LocaleList localeList2;
        g2.g drawStyle;
        String fontFeatureSettings = str;
        r3.a baselineShift = aVar;
        r3.k textDecoration = kVar;
        Shadow shadow2 = shadow;
        if (!(u3.v.f(j7) == 0)) {
            fontSize = j7;
            if (!u3.v.e(fontSize, spanStyle.getFontSize())) {
                textGeometricTransform2 = textGeometricTransform;
                background = j9;
                gVar2 = gVar;
            }
            if (a0Var != null) {
                pVarB = r3.p.INSTANCE.a(a0Var, f6);
            } else {
                pVarB = r3.p.INSTANCE.b(j6);
            }
            r3.p pVarE = spanStyle.getTextForegroundStyle().e(pVarB);
            if (lVar == null) {
                fontFamily = spanStyle.getFontFamily();
            } else {
                fontFamily = lVar;
            }
            if (u3.v.f(fontSize) == 0) {
                fontSize = spanStyle.getFontSize();
            }
            if (fontWeight == null) {
                fontWeight2 = spanStyle.getFontWeight();
            } else {
                fontWeight2 = fontWeight;
            }
            if (yVar == null) {
                fontStyle = spanStyle.getFontStyle();
            } else {
                fontStyle = yVar;
            }
            if (zVar == null) {
                fontSynthesis = spanStyle.getFontSynthesis();
            } else {
                fontSynthesis = zVar;
            }
            if (fontFeatureSettings == null) {
                fontFeatureSettings = spanStyle.getFontFeatureSettings();
            }
            if (u3.v.f(j8) == 0) {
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
            h0 h0VarG = g(spanStyle, h0Var);
            if (gVar2 == null) {
                drawStyle = spanStyle.getDrawStyle();
            } else {
                drawStyle = gVar2;
            }
            return new SpanStyle(pVarE, fontSize, fontWeight2, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform2, localeList2, background, textDecoration, shadow3, h0VarG, drawStyle, (DefaultConstructorMarker) null);
        }
        fontSize = j7;
        if ((a0Var != null || j6 == 16 || androidx.compose.ui.graphics.i0.r(j6, spanStyle.getTextForegroundStyle().getValue())) && ((yVar == null || Intrinsics.areEqual(yVar, spanStyle.getFontStyle())) && ((fontWeight == null || Intrinsics.areEqual(fontWeight, spanStyle.getFontWeight())) && (lVar == null || lVar == spanStyle.getFontFamily())))) {
            if ((u3.v.f(j8) == 0) || u3.v.e(j8, spanStyle.getLetterSpacing())) {
                if ((textDecoration == null || Intrinsics.areEqual(textDecoration, spanStyle.getTextDecoration())) && Intrinsics.areEqual(a0Var, spanStyle.getTextForegroundStyle().i()) && ((a0Var == null || f6 == spanStyle.getTextForegroundStyle().a()) && ((zVar == null || Intrinsics.areEqual(zVar, spanStyle.getFontSynthesis())) && ((fontFeatureSettings == null || Intrinsics.areEqual(fontFeatureSettings, spanStyle.getFontFeatureSettings())) && (baselineShift == null || Intrinsics.areEqual(baselineShift, spanStyle.getBaselineShift())))))) {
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
                            if (androidx.compose.ui.graphics.i0.r(background, spanStyle.getBackground())) {
                            }
                        } else {
                            background = j9;
                        }
                        if ((shadow2 == null || Intrinsics.areEqual(shadow2, spanStyle.getShadow())) && (h0Var == null || Intrinsics.areEqual(h0Var, spanStyle.getPlatformStyle()))) {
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
            pVarB = r3.p.INSTANCE.a(a0Var, f6);
        } else {
            pVarB = r3.p.INSTANCE.b(j6);
        }
        r3.p pVarE2 = spanStyle.getTextForegroundStyle().e(pVarB);
        if (lVar == null) {
            fontFamily = spanStyle.getFontFamily();
        } else {
            fontFamily = lVar;
        }
        if (u3.v.f(fontSize) == 0) {
            fontSize = spanStyle.getFontSize();
        }
        if (fontWeight == null) {
            fontWeight2 = spanStyle.getFontWeight();
        } else {
            fontWeight2 = fontWeight;
        }
        if (yVar == null) {
            fontStyle = spanStyle.getFontStyle();
        } else {
            fontStyle = yVar;
        }
        if (zVar == null) {
            fontSynthesis = spanStyle.getFontSynthesis();
        } else {
            fontSynthesis = zVar;
        }
        if (fontFeatureSettings == null) {
            fontFeatureSettings = spanStyle.getFontFeatureSettings();
        }
        if (u3.v.f(j8) == 0) {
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
        h0 h0VarG2 = g(spanStyle, h0Var);
        if (gVar2 == null) {
            drawStyle = spanStyle.getDrawStyle();
        } else {
            drawStyle = gVar2;
        }
        return new SpanStyle(pVarE2, fontSize, fontWeight2, fontStyle, fontSynthesis, fontFamily, fontFeatureSettings, letterSpacing, baselineShift, textGeometricTransform2, localeList2, background, textDecoration, shadow4, h0VarG2, drawStyle, (DefaultConstructorMarker) null);
    }

    public static final SpanStyle c(SpanStyle spanStyle, SpanStyle spanStyle2, float f6) {
        r3.p pVarB = r3.m.b(spanStyle.getTextForegroundStyle(), spanStyle2.getTextForegroundStyle(), f6);
        k3.l lVar = (k3.l) d(spanStyle.getFontFamily(), spanStyle2.getFontFamily(), f6);
        long jF = f(spanStyle.getFontSize(), spanStyle2.getFontSize(), f6);
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = spanStyle2.getFontWeight();
        if (fontWeight2 == null) {
            fontWeight2 = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeightA = k3.g0.a(fontWeight, fontWeight2, f6);
        k3.y yVar = (k3.y) d(spanStyle.getFontStyle(), spanStyle2.getFontStyle(), f6);
        k3.z zVar = (k3.z) d(spanStyle.getFontSynthesis(), spanStyle2.getFontSynthesis(), f6);
        String str = (String) d(spanStyle.getFontFeatureSettings(), spanStyle2.getFontFeatureSettings(), f6);
        long jF2 = f(spanStyle.getLetterSpacing(), spanStyle2.getLetterSpacing(), f6);
        r3.a baselineShift = spanStyle.getBaselineShift();
        float multiplier = baselineShift != null ? baselineShift.getMultiplier() : r3.a.c(0.0f);
        r3.a baselineShift2 = spanStyle2.getBaselineShift();
        float fA = r3.b.a(multiplier, baselineShift2 != null ? baselineShift2.getMultiplier() : r3.a.c(0.0f), f6);
        TextGeometricTransform textGeometricTransform = spanStyle.getTextGeometricTransform();
        if (textGeometricTransform == null) {
            textGeometricTransform = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransform2 = spanStyle2.getTextGeometricTransform();
        if (textGeometricTransform2 == null) {
            textGeometricTransform2 = TextGeometricTransform.INSTANCE.a();
        }
        TextGeometricTransform textGeometricTransformA = r3.r.a(textGeometricTransform, textGeometricTransform2, f6);
        LocaleList localeList = (LocaleList) d(spanStyle.getLocaleList(), spanStyle2.getLocaleList(), f6);
        long jI = androidx.compose.ui.graphics.k0.i(spanStyle.getBackground(), spanStyle2.getBackground(), f6);
        r3.k kVar = (r3.k) d(spanStyle.getTextDecoration(), spanStyle2.getTextDecoration(), f6);
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadow2 = spanStyle2.getShadow();
        if (shadow2 == null) {
            shadow2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        return new SpanStyle(pVarB, jF, fontWeightA, yVar, zVar, lVar, str, jF2, r3.a.b(fA), textGeometricTransformA, localeList, jI, kVar, androidx.compose.ui.graphics.w1.a(shadow, shadow2, f6), e(spanStyle.getPlatformStyle(), spanStyle2.getPlatformStyle(), f6), (g2.g) d(spanStyle.getDrawStyle(), spanStyle2.getDrawStyle(), f6), (DefaultConstructorMarker) null);
    }

    public static final <T> T d(T t6, T t7, float f6) {
        return ((double) f6) < 0.5d ? t6 : t7;
    }

    private static final h0 e(h0 h0Var, h0 h0Var2, float f6) {
        if (h0Var == null && h0Var2 == null) {
            return null;
        }
        if (h0Var == null) {
            h0Var = h0.INSTANCE.a();
        }
        if (h0Var2 == null) {
            h0Var2 = h0.INSTANCE.a();
        }
        return d.c(h0Var, h0Var2, f6);
    }

    public static final long f(long j6, long j7, float f6) {
        return (u3.v.f(j6) == 0 || u3.v.f(j7) == 0) ? ((u3.v) d(u3.v.b(j6), u3.v.b(j7), f6)).getPackedValue() : u3.w.g(j6, j7, f6);
    }

    private static final h0 g(SpanStyle spanStyle, h0 h0Var) {
        if (spanStyle.getPlatformStyle() == null) {
            return h0Var;
        }
        return h0Var == null ? spanStyle.getPlatformStyle() : spanStyle.getPlatformStyle().b(h0Var);
    }

    public static final SpanStyle h(SpanStyle spanStyle) {
        r3.p pVarC = spanStyle.getTextForegroundStyle().c(new Function0() { // from class: g3.k2
            public final Object invoke() {
                return l2.i();
            }
        });
        long fontSize = u3.v.f(spanStyle.getFontSize()) == 0 ? f15792a : spanStyle.getFontSize();
        FontWeight fontWeight = spanStyle.getFontWeight();
        if (fontWeight == null) {
            fontWeight = FontWeight.INSTANCE.f();
        }
        FontWeight fontWeight2 = fontWeight;
        k3.y fontStyle = spanStyle.getFontStyle();
        k3.y yVarC = k3.y.c(fontStyle != null ? fontStyle.getValue() : k3.y.INSTANCE.b());
        k3.z fontSynthesis = spanStyle.getFontSynthesis();
        k3.z zVarE = k3.z.e(fontSynthesis != null ? fontSynthesis.getValue() : k3.z.INSTANCE.a());
        k3.l fontFamily = spanStyle.getFontFamily();
        if (fontFamily == null) {
            fontFamily = k3.l.INSTANCE.b();
        }
        k3.l lVar = fontFamily;
        String fontFeatureSettings = spanStyle.getFontFeatureSettings();
        if (fontFeatureSettings == null) {
            fontFeatureSettings = "";
        }
        String str = fontFeatureSettings;
        long letterSpacing = u3.v.f(spanStyle.getLetterSpacing()) == 0 ? f15793b : spanStyle.getLetterSpacing();
        r3.a baselineShift = spanStyle.getBaselineShift();
        r3.a aVarB = r3.a.b(baselineShift != null ? baselineShift.getMultiplier() : r3.a.INSTANCE.a());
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
            background = f15794c;
        }
        long j6 = background;
        r3.k textDecoration = spanStyle.getTextDecoration();
        if (textDecoration == null) {
            textDecoration = r3.k.INSTANCE.c();
        }
        r3.k kVar = textDecoration;
        Shadow shadow = spanStyle.getShadow();
        if (shadow == null) {
            shadow = Shadow.INSTANCE.a();
        }
        Shadow shadow2 = shadow;
        h0 platformStyle = spanStyle.getPlatformStyle();
        g2.g drawStyle = spanStyle.getDrawStyle();
        if (drawStyle == null) {
            drawStyle = g2.j.f15662a;
        }
        return new SpanStyle(pVarC, fontSize, fontWeight2, yVarC, zVarE, lVar, str, letterSpacing, aVarB, textGeometricTransform2, localeList2, j6, kVar, shadow2, platformStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r3.p i() {
        return f15796e;
    }
}
