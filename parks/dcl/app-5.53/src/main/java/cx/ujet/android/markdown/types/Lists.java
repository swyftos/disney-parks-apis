package cx.ujet.android.markdown.types;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Lists.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0006¨\u0006\n"}, d2 = {"Lcx/ujet/android/markdown/types/Lists;", "", "<init>", "()V", "", "adjustListLineBreaks$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "adjustListLineBreaks", "applyCustomListFormat$markdown_release", "applyCustomListFormat", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Lists {
    public static final Lists INSTANCE = new Lists();

    private Lists() {
    }

    public final String adjustListLineBreaks$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return Numbered.INSTANCE.removeLineBreaks$markdown_release(Bullets.INSTANCE.removeLineBreaks$markdown_release(str));
    }

    public final String applyCustomListFormat$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new Regex("(?i)</li>").replace(new Regex("(?i)<li[^>]*>").replace(new Regex("(?i)</ol>").replace(new Regex("(?i)<ol[^>]*>").replace(new Regex("(?i)</ul>").replace(new Regex("(?i)<ul[^>]*>").replace(str, "<unordered>"), "</unordered>"), "<ordered>"), "</ordered>"), "<listitem>"), "</listitem>");
    }
}
