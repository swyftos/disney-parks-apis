package o3;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import g3.Placeholder;
import g3.PlatformParagraphStyle;
import g3.PlatformTextStyle;
import g3.TextStyle;
import java.util.List;
import k3.FontWeight;
import k3.y;
import k3.z;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.LineHeightStyle;
import r3.TextIndent;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"", "text", "", "contextFontSize", "Lg3/z2;", "contextTextStyle", "", "Lg3/e$d;", "Lg3/e$a;", "annotations", "Lg3/e0;", "placeholders", "Lu3/d;", "density", "Lkotlin/Function4;", "Lk3/l;", "Lk3/d0;", "Lk3/y;", "Lk3/z;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", "a", "(Ljava/lang/String;FLg3/z2;Ljava/util/List;Ljava/util/List;Lu3/d;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", "b", "(Lg3/z2;)Z", "o3/c$a", "Lo3/c$a;", "NoopSpan", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,145:1\n252#2:146\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n*L\n79#1:146\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final a f20753a = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"o3/c$a", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "p0", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a extends CharacterStyle {
        a() {
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint p6) {
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [androidx.emoji2.text.e] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    public static final CharSequence a(String str, float f6, TextStyle textStyle, List<? extends g3.e.Range<? extends g3.e.a>> list, List<g3.e.Range<Placeholder>> list2, u3.d dVar, Function4<? super k3.l, ? super FontWeight, ? super y, ? super z, ? extends Typeface> function4, boolean z6) throws NoWhenBranchMatchedException {
        String str2;
        CharSequence charSequenceU;
        float f7;
        u3.d dVar2;
        PlatformParagraphStyle paragraphSyle;
        if (z6 && androidx.emoji2.text.e.k()) {
            PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
            g3.j jVarD = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : g3.j.d(paragraphSyle.getEmojiSupportMatch());
            str2 = str;
            charSequenceU = androidx.emoji2.text.e.c().u(str2, 0, str.length(), Integer.MAX_VALUE, jVarD == null ? 0 : g3.j.g(jVarD.getValue(), g3.j.INSTANCE.a()));
            Intrinsics.checkNotNull(charSequenceU);
        } else {
            str2 = str;
            charSequenceU = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && Intrinsics.areEqual(textStyle.E(), TextIndent.INSTANCE.a()) && u3.v.f(textStyle.s()) == 0) {
            return charSequenceU;
        }
        Spannable spannableString = charSequenceU instanceof Spannable ? (Spannable) charSequenceU : new SpannableString(charSequenceU);
        if (Intrinsics.areEqual(textStyle.B(), r3.k.INSTANCE.d())) {
            p3.d.y(spannableString, f20753a, 0, str2.length());
        }
        if (b(textStyle) && textStyle.t() == null) {
            p3.d.v(spannableString, textStyle.s(), f6, dVar);
            f7 = f6;
            dVar2 = dVar;
        } else {
            LineHeightStyle lineHeightStyleT = textStyle.t();
            if (lineHeightStyleT == null) {
                lineHeightStyleT = LineHeightStyle.INSTANCE.a();
            }
            f7 = f6;
            dVar2 = dVar;
            p3.d.u(spannableString, textStyle.s(), f7, dVar2, lineHeightStyleT);
        }
        p3.d.C(spannableString, textStyle.E(), f7, dVar2);
        p3.d.A(spannableString, textStyle, list, dVar2, function4);
        p3.d.m(spannableString, list, f7, dVar2, textStyle.E());
        p3.b.d(spannableString, list2, dVar2);
        return spannableString;
    }

    public static final boolean b(TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        if (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) {
            return false;
        }
        return paragraphSyle.getIncludeFontPadding();
    }
}
