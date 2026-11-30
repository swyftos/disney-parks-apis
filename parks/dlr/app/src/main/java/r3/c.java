package r3;

import android.graphics.Typeface;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import j3.Placeholder;
import j3.PlatformParagraphStyle;
import j3.PlatformTextStyle;
import j3.TextStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.FontWeight;
import n3.a0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import u3.LineHeightStyle;
import u3.TextIndent;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000[\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u001c\u001a\u0089\u0001\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00062\u0006\u0010\r\u001a\u00020\f2&\u0010\u0014\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0015*\u00020\u0004H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001d¨\u0006\u001f"}, d2 = {"", "text", "", "contextFontSize", "Lj3/g3;", "contextTextStyle", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "Lj3/j0;", "placeholders", "Lx3/d;", "density", "Lkotlin/Function4;", "Ln3/m;", "Ln3/e0;", "Ln3/z;", "Ln3/a0;", "Landroid/graphics/Typeface;", "resolveTypeface", "", "useEmojiCompat", "", "a", "(Ljava/lang/String;FLj3/g3;Ljava/util/List;Ljava/util/List;Lx3/d;Lkotlin/jvm/functions/Function4;Z)Ljava/lang/CharSequence;", "b", "(Lj3/g3;)Z", "r3/c$a", "Lr3/c$a;", "NoopSpan", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidParagraphHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n+ 2 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n*L\n1#1,145:1\n252#2:146\n*S KotlinDebug\n*F\n+ 1 AndroidParagraphHelper.android.kt\nandroidx/compose/ui/text/platform/AndroidParagraphHelper_androidKt\n*L\n79#1:146\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final a f21448a = new a();

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"r3/c$a", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "p0", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
    @NotNull
    public static final CharSequence a(@NotNull String str, float f6, @NotNull TextStyle textStyle, @NotNull List<? extends j3.e.Range<? extends j3.e.a>> list, @NotNull List<j3.e.Range<Placeholder>> list2, @NotNull x3.d dVar, @NotNull Function4<? super n3.m, ? super FontWeight, ? super z, ? super a0, ? extends Typeface> function4, boolean z5) throws NoWhenBranchMatchedException {
        String str2;
        CharSequence charSequenceU;
        float f7;
        x3.d dVar2;
        PlatformParagraphStyle paragraphSyle;
        if (z5 && androidx.emoji2.text.e.k()) {
            PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
            j3.n nVarD = (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) ? null : j3.n.d(paragraphSyle.getEmojiSupportMatch());
            str2 = str;
            charSequenceU = androidx.emoji2.text.e.c().u(str2, 0, str.length(), Integer.MAX_VALUE, nVarD == null ? 0 : j3.n.g(nVarD.getValue(), j3.n.INSTANCE.a()));
            Intrinsics.checkNotNull(charSequenceU);
        } else {
            str2 = str;
            charSequenceU = str2;
        }
        if (list.isEmpty() && list2.isEmpty() && Intrinsics.areEqual(textStyle.E(), TextIndent.INSTANCE.a()) && x3.v.f(textStyle.s()) == 0) {
            return charSequenceU;
        }
        Spannable spannableString = charSequenceU instanceof Spannable ? (Spannable) charSequenceU : new SpannableString(charSequenceU);
        if (Intrinsics.areEqual(textStyle.B(), u3.k.INSTANCE.d())) {
            s3.d.y(spannableString, f21448a, 0, str2.length());
        }
        if (b(textStyle) && textStyle.t() == null) {
            s3.d.v(spannableString, textStyle.s(), f6, dVar);
            f7 = f6;
            dVar2 = dVar;
        } else {
            LineHeightStyle lineHeightStyleT = textStyle.t();
            if (lineHeightStyleT == null) {
                lineHeightStyleT = LineHeightStyle.INSTANCE.a();
            }
            f7 = f6;
            dVar2 = dVar;
            s3.d.u(spannableString, textStyle.s(), f7, dVar2, lineHeightStyleT);
        }
        s3.d.C(spannableString, textStyle.E(), f7, dVar2);
        s3.d.A(spannableString, textStyle, list, dVar2, function4);
        s3.d.m(spannableString, list, f7, dVar2, textStyle.E());
        s3.b.d(spannableString, list2, dVar2);
        return spannableString;
    }

    public static final boolean b(@NotNull TextStyle textStyle) {
        PlatformParagraphStyle paragraphSyle;
        PlatformTextStyle platformStyle = textStyle.getPlatformStyle();
        if (platformStyle == null || (paragraphSyle = platformStyle.getParagraphSyle()) == null) {
            return false;
        }
        return paragraphSyle.getIncludeFontPadding();
    }
}
