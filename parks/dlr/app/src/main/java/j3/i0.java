package j3;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.LineHeightStyle;
import u3.TextIndent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00072\b\u0010\u0002\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001ac\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u001f\u0010#\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b#\u0010$\"\u0014\u0010&\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010%¨\u0006'"}, d2 = {"Lj3/h0;", "start", "stop", "", "fraction", "b", "(Lj3/h0;Lj3/h0;F)Lj3/h0;", "Lj3/l0;", "c", "(Lj3/l0;Lj3/l0;F)Lj3/l0;", "style", "Lx3/t;", "direction", "e", "(Lj3/h0;Lx3/t;)Lj3/h0;", "Lu3/j;", "textAlign", "Lu3/l;", "textDirection", "Lx3/v;", "lineHeight", "Lu3/s;", "textIndent", "platformStyle", "Lu3/h;", "lineHeightStyle", "Lu3/f;", "lineBreak", "Lu3/e;", "hyphens", "Lu3/u;", "textMotion", "a", "(Lj3/h0;IIJLu3/s;Lj3/l0;Lu3/h;IILu3/u;)Lj3/h0;", "other", "d", "(Lj3/h0;Lj3/l0;)Lj3/l0;", "J", "DefaultLineHeight", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nParagraphStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,531:1\n252#2:532\n247#2,6:533\n252#2:539\n*S KotlinDebug\n*F\n+ 1 ParagraphStyle.kt\nandroidx/compose/ui/text/ParagraphStyleKt\n*L\n465#1:532\n492#1:533,6\n507#1:539\n*E\n"})
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f16990a = x3.v.INSTANCE.a();

    @NotNull
    public static final ParagraphStyle a(@NotNull ParagraphStyle paragraphStyle, int i6, int i7, long j6, @Nullable TextIndent textIndent, @Nullable PlatformParagraphStyle platformParagraphStyle, @Nullable LineHeightStyle lineHeightStyle, int i8, int i9, @Nullable u3.u uVar) {
        long j7;
        long j8;
        int textAlign = i6;
        TextIndent textIndent2 = textIndent;
        u3.j.Companion companion = u3.j.INSTANCE;
        if (u3.j.k(textAlign, companion.g()) || u3.j.k(textAlign, paragraphStyle.getTextAlign())) {
            if (x3.v.f(j6) == 0) {
                j7 = 0;
                j8 = j6;
            } else {
                j7 = 0;
                j8 = j6;
                if (x3.v.e(j8, paragraphStyle.getLineHeight())) {
                }
            }
            if ((textIndent2 == null || Intrinsics.areEqual(textIndent2, paragraphStyle.getTextIndent())) && ((u3.l.j(i7, u3.l.INSTANCE.f()) || u3.l.j(i7, paragraphStyle.getTextDirection())) && ((platformParagraphStyle == null || Intrinsics.areEqual(platformParagraphStyle, paragraphStyle.getPlatformStyle())) && ((lineHeightStyle == null || Intrinsics.areEqual(lineHeightStyle, paragraphStyle.getLineHeightStyle())) && ((u3.f.f(i8, u3.f.INSTANCE.b()) || u3.f.f(i8, paragraphStyle.getLineBreak())) && ((u3.e.g(i9, u3.e.INSTANCE.c()) || u3.e.g(i9, paragraphStyle.getHyphens())) && (uVar == null || Intrinsics.areEqual(uVar, paragraphStyle.getTextMotion())))))))) {
                return paragraphStyle;
            }
        } else {
            j7 = 0;
            j8 = j6;
        }
        long lineHeight = x3.v.f(j8) == j7 ? paragraphStyle.getLineHeight() : j8;
        if (textIndent2 == null) {
            textIndent2 = paragraphStyle.getTextIndent();
        }
        TextIndent textIndent3 = textIndent2;
        if (u3.j.k(textAlign, companion.g())) {
            textAlign = paragraphStyle.getTextAlign();
        }
        return new ParagraphStyle(textAlign, !u3.l.j(i7, u3.l.INSTANCE.f()) ? i7 : paragraphStyle.getTextDirection(), lineHeight, textIndent3, d(paragraphStyle, platformParagraphStyle), lineHeightStyle == null ? paragraphStyle.getLineHeightStyle() : lineHeightStyle, !u3.f.f(i8, u3.f.INSTANCE.b()) ? i8 : paragraphStyle.getLineBreak(), !u3.e.g(i9, u3.e.INSTANCE.c()) ? i9 : paragraphStyle.getHyphens(), uVar == null ? paragraphStyle.getTextMotion() : uVar, null);
    }

    @NotNull
    public static final ParagraphStyle b(@NotNull ParagraphStyle paragraphStyle, @NotNull ParagraphStyle paragraphStyle2, float f6) {
        int value = ((u3.j) r2.d(u3.j.h(paragraphStyle.getTextAlign()), u3.j.h(paragraphStyle2.getTextAlign()), f6)).getValue();
        int value2 = ((u3.l) r2.d(u3.l.g(paragraphStyle.getTextDirection()), u3.l.g(paragraphStyle2.getTextDirection()), f6)).getValue();
        long jF = r2.f(paragraphStyle.getLineHeight(), paragraphStyle2.getLineHeight(), f6);
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = paragraphStyle2.getTextIndent();
        if (textIndent2 == null) {
            textIndent2 = TextIndent.INSTANCE.a();
        }
        return new ParagraphStyle(value, value2, jF, u3.t.a(textIndent, textIndent2, f6), c(paragraphStyle.getPlatformStyle(), paragraphStyle2.getPlatformStyle(), f6), (LineHeightStyle) r2.d(paragraphStyle.getLineHeightStyle(), paragraphStyle2.getLineHeightStyle(), f6), ((u3.f) r2.d(u3.f.c(paragraphStyle.getLineBreak()), u3.f.c(paragraphStyle2.getLineBreak()), f6)).getMask(), ((u3.e) r2.d(u3.e.d(paragraphStyle.getHyphens()), u3.e.d(paragraphStyle2.getHyphens()), f6)).getValue(), (u3.u) r2.d(paragraphStyle.getTextMotion(), paragraphStyle2.getTextMotion(), f6), null);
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
    @NotNull
    public static final ParagraphStyle e(@NotNull ParagraphStyle paragraphStyle, @NotNull x3.t tVar) throws NoWhenBranchMatchedException {
        int textAlign = paragraphStyle.getTextAlign();
        u3.j.Companion companion = u3.j.INSTANCE;
        int iF = u3.j.k(textAlign, companion.g()) ? companion.f() : paragraphStyle.getTextAlign();
        int iE = h3.e(tVar, paragraphStyle.getTextDirection());
        long lineHeight = x3.v.f(paragraphStyle.getLineHeight()) == 0 ? f16990a : paragraphStyle.getLineHeight();
        TextIndent textIndent = paragraphStyle.getTextIndent();
        if (textIndent == null) {
            textIndent = TextIndent.INSTANCE.a();
        }
        TextIndent textIndent2 = textIndent;
        PlatformParagraphStyle platformStyle = paragraphStyle.getPlatformStyle();
        LineHeightStyle lineHeightStyle = paragraphStyle.getLineHeightStyle();
        int lineBreak = paragraphStyle.getLineBreak();
        u3.f.Companion companion2 = u3.f.INSTANCE;
        int iA = u3.f.f(lineBreak, companion2.b()) ? companion2.a() : paragraphStyle.getLineBreak();
        int hyphens = paragraphStyle.getHyphens();
        u3.e.Companion companion3 = u3.e.INSTANCE;
        int iB = u3.e.g(hyphens, companion3.c()) ? companion3.b() : paragraphStyle.getHyphens();
        u3.u textMotion = paragraphStyle.getTextMotion();
        if (textMotion == null) {
            textMotion = u3.u.INSTANCE.a();
        }
        return new ParagraphStyle(iF, iE, lineHeight, textIndent2, platformStyle, lineHeightStyle, iA, iB, textMotion, null);
    }
}
