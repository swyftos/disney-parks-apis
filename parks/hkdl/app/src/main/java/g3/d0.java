package g3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.LineHeightStyle;
import r3.TextIndent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%¨\u0006'"}, d2 = {"Lg3/c0;", "start", "stop", "", "fraction", "b", "(Lg3/c0;Lg3/c0;F)Lg3/c0;", "Lg3/g0;", "c", "(Lg3/g0;Lg3/g0;F)Lg3/g0;", "style", "Lu3/t;", "direction", "e", "(Lg3/c0;Lu3/t;)Lg3/c0;", "Lr3/j;", "textAlign", "Lr3/l;", "textDirection", "Lu3/v;", "lineHeight", "Lr3/s;", "textIndent", "platformStyle", "Lr3/h;", "lineHeightStyle", "Lr3/f;", "lineBreak", "Lr3/e;", "hyphens", "Lr3/u;", "textMotion", "a", "(Lg3/c0;IIJLr3/s;Lg3/g0;Lr3/h;IILr3/u;)Lg3/c0;", "other", "d", "(Lg3/c0;Lg3/g0;)Lg3/g0;", "J", "DefaultLineHeight", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,531:1\n252#2:532\n247#2,6:533\n252#2:539\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n*L\n465#1:532\n492#1:533,6\n507#1:539\n*E\n"})
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f15719a = u3.v.INSTANCE.a();

    public static final ParagraphStyle a(ParagraphStyle paragraphStyle, int i6, int i7, long j6, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i8, int i9, r3.u uVar) {
        long j7;
        long j8;
        int textAlign = i6;
        TextIndent textIndent2 = textIndent;
        r3.j.Companion companion = r3.j.INSTANCE;
        if (r3.j.k(textAlign, companion.g()) || r3.j.k(textAlign, paragraphStyle.getTextAlign())) {
            if (u3.v.f(j6) == 0) {
                j7 = 0;
                j8 = j6;
            } else {
                j7 = 0;
                j8 = j6;
                if (u3.v.e(j8, paragraphStyle.getLineHeight())) {
                }
            }
            if ((textIndent2 == null || Intrinsics.areEqual(textIndent2, paragraphStyle.getTextIndent())) && ((r3.l.j(i7, r3.l.INSTANCE.f()) || r3.l.j(i7, paragraphStyle.getTextDirection())) && ((platformParagraphStyle == null || Intrinsics.areEqual(platformParagraphStyle, paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || Intrinsics.areEqual(lineHeightStyle, paragraphStyle.getLineHeightStyle())) && ((r3.f.f(i8, r3.f.INSTANCE.b()) || r3.f.f(i8, paragraphStyle.getLineBreak())) && ((r3.e.g(i9, r3.e.INSTANCE.c()) || r3.e.g(i9, paragraphStyle.getHyphens())) && (uVar == null || Intrinsics.areEqual(uVar, paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j7 = 0;
            j8 = j6;
        }
        long lineHeight = u3.v.f(j8) == j7 ? paragraphStyle.getLineHeight() : j8;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (r3.j.k(textAlign, companion.g())) {
            textAlign = paragraphStyle.getTextAlign();
        }
        return new ParagraphStyle(textAlign, !r3.l.j(i7, r3.l.INSTANCE.f()) ? i7 : paragraphStyle.getTextDirection(), lineHeight, textIndent3, d(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !r3.f.f(i8, r3.f.INSTANCE.b()) ? i8 : paragraphStyle.getLineBreak(), !r3.e.g(i9, r3.e.INSTANCE.c()) ? i9 : paragraphStyle.getHyphens(), uVar == null ? paragraphStyle.getTextMotion() : uVar, null);
    }

    public static final ParagraphStyle b(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f6) {
        int value = ((r3.j) l2.d(r3.j.h(paragraphStyle.getTextAlign()), r3.j.h(paragraphStyle2.getTextAlign()), f6)).getValue();
        int value2 = ((r3.l) l2.d(r3.l.g(paragraphStyle.getTextDirection()), r3.l.g(paragraphStyle2.getTextDirection()), f6)).getValue();
        long jF = l2.f(paragraphStyle.getLineHeight(), paragraphStyle2.getLineHeight(), f6);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.INSTANCE.a();
        }
        return new ParagraphStyle(value, value2, jF, r3.t.a(textIndent, textIndent2, f6), c(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f6), (LineHeightStyle) l2.d(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f6), ((r3.f) l2.d(r3.f.c(paragraphStyle.getLineBreak()), r3.f.c(paragraphStyle2.getLineBreak()), f6)).getMask(), ((r3.e) l2.d(r3.e.d(paragraphStyle.getHyphens()), r3.e.d(paragraphStyle2.getHyphens()), f6)).getValue(), (r3.u) l2.d(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f6), null);
    }

    private static final PlatformParagraphStyle c(PlatformParagraphStyle platformParagraphStyle, PlatformParagraphStyle platformParagraphStyle2, float f6) {
        if (platformParagraphStyle == null && platformParagraphStyle2 == null) {
            return null;
        }
        if (platformParagraphStyle == null) {
            platformParagraphStyle = PlatformParagraphStyle.INSTANCE.a();
        }
        if (platformParagraphStyle2 == null) {
            platformParagraphStyle2 = PlatformParagraphStyle.INSTANCE.a();
        }
        return d.b(platformParagraphStyle, platformParagraphStyle2, f6);
    }

    private static final PlatformParagraphStyle d(ParagraphStyle paragraphStyle, PlatformParagraphStyle platformParagraphStyle) {
        if (paragraphStyle.getPlatformStyle() == null) {
            return platformParagraphStyle;
        }
        return platformParagraphStyle == null ? paragraphStyle.getPlatformStyle() : paragraphStyle.getPlatformStyle().d(platformParagraphStyle);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ParagraphStyle e(ParagraphStyle paragraphStyle, u3.t tVar) throws NoWhenBranchMatchedException {
        int textAlign = paragraphStyle.getTextAlign();
        r3.j.Companion companion = r3.j.INSTANCE;
        int iF = r3.j.k(textAlign, companion.g()) ? companion.f() : paragraphStyle.getTextAlign();
        int iE = a3.e(tVar, paragraphStyle.getTextDirection());
        long lineHeight = u3.v.f(paragraphStyle.getLineHeight()) == 0 ? f15719a : paragraphStyle.getLineHeight();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int lineBreak = paragraphStyle.getLineBreak();
        r3.f.Companion companion2 = r3.f.INSTANCE;
        int iA = r3.f.f(lineBreak, companion2.b()) ? companion2.a() : paragraphStyle.getLineBreak();
        int hyphens = paragraphStyle.getHyphens();
        r3.e.Companion companion3 = r3.e.INSTANCE;
        int iB = r3.e.g(hyphens, companion3.c()) ? companion3.b() : paragraphStyle.getHyphens();
        r3.u textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = r3.u.INSTANCE.a();
        }
        return new ParagraphStyle(iF, iE, lineHeight, textIndent2, platformStyle, lineHeightStyle, iA, iB, textMotion, null);
    }
}
