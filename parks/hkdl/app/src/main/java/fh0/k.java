package fh0;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.URLSpan;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import java.util.Comparator;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import s4.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a+\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t²\u0006\u000e\u0010\b\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, d2 = {"", "content", "b", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "Lkotlin/Function1;", "preProcessor", "d", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "processedContent", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownPreProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownPreProcessor.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownPreProcessorKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SpannableString.kt\nandroidx/core/text/SpannableStringKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,55:1\n1282#2,6:56\n1282#2,6:62\n29#3:68\n6680#4:69\n1869#5,2:70\n85#6:72\n117#6,2:73\n*S KotlinDebug\n*F\n+ 1 MarkdownPreProcessor.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownPreProcessorKt\n*L\n15#1:56,6\n50#1:62,6\n16#1:68\n21#1:69\n24#1:70,2\n50#1:72\n50#1:73,2\n*E\n"})
public final class k {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MarkdownPreProcessor.kt\ncom/salesforce/android/smi/ui/internal/common/markdown/MarkdownPreProcessorKt\n*L\n1#1,328:1\n21#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        final /* synthetic */ Spannable a;

        public a(Spannable spannable) {
            this.a = spannable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(this.a.getSpanStart((URLSpan) t2)), Integer.valueOf(this.a.getSpanStart((URLSpan) t)));
        }
    }

    public static final String b(final String str, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(str, "content");
        if (d.P()) {
            d.Y(-1129390226, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.rememberLinkifyPreProcessedMarkdown (MarkdownPreProcessor.kt:14)");
        }
        int i2 = i & 14;
        boolean z = ((i2 ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4;
        Object objO = composer.O();
        if (z || objO == Composer.a.a()) {
            objO = new Function1() { // from class: sj0.j
                public final Object invoke(Object obj) {
                    return k.c(str, (String) obj);
                }
            };
            composer.I(objO);
        }
        String strD = d(str, (Function1) objO, composer, i2);
        if (d.P()) {
            d.X();
        }
        return strD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "it");
        SpannableString spannableStringValueOf = SpannableString.valueOf(str);
        b.b(spannableStringValueOf, 6);
        URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringValueOf.getSpans(0, spannableStringValueOf.length(), URLSpan.class);
        Intrinsics.checkNotNull(uRLSpanArr);
        String string = str;
        for (URLSpan uRLSpan : ArraysKt.sortedWith(uRLSpanArr, new a(spannableStringValueOf))) {
            int spanStart = spannableStringValueOf.getSpanStart(uRLSpan);
            int spanEnd = spannableStringValueOf.getSpanEnd(uRLSpan);
            Character orNull = StringsKt.getOrNull(spannableStringValueOf, spanStart - 1);
            Character orNull2 = StringsKt.getOrNull(spannableStringValueOf, spanEnd);
            String strSubstring = str.substring(spanStart, spanEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            boolean zIsWhitespace = orNull != null ? CharsKt.isWhitespace(orNull.charValue()) : true;
            boolean zIsWhitespace2 = orNull2 != null ? CharsKt.isWhitespace(orNull2.charValue()) : true;
            if (zIsWhitespace && zIsWhitespace2) {
                string = StringsKt.replaceRange(string, spanStart, spanEnd, "[" + strSubstring + "](" + uRLSpan.getURL() + ")").toString();
            }
        }
        return string;
    }

    public static final String d(String str, Function1<? super String, String> function1, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(function1, "preProcessor");
        if (d.P()) {
            d.Y(-1196734861, i, -1, "com.salesforce.android.smi.ui.internal.common.markdown.rememberPreProcessedText (MarkdownPreProcessor.kt:48)");
        }
        boolean z = (((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4;
        Object objO = composer.O();
        if (z || objO == Composer.a.a()) {
            objO = d0.i(function1.invoke(str), (l3) null, 2, (Object) null);
            composer.I(objO);
        }
        String strE = e((o1) objO);
        if (d.P()) {
            d.X();
        }
        return strE;
    }

    private static final String e(o1<String> o1Var) {
        return (String) o1Var.getValue();
    }
}
