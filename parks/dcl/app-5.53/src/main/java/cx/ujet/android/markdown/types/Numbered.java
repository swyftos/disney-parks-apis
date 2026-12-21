package cx.ujet.android.markdown.types;

import com.couchbase.lite.internal.core.C4Constants;
import cx.ujet.android.markdown.UjetMarkdown;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Numbered.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcx/ujet/android/markdown/types/Numbered;", "", "<init>", "()V", "", "parseNumberedLists$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseNumberedLists", "addWrappingNumberedListHtml$markdown_release", "addWrappingNumberedListHtml", "input", "removeLineBreaks$markdown_release", "removeLineBreaks", "Lkotlin/text/Regex;", "NESTED_LIST_VERIFICATION_REGEX_V1", "Lkotlin/text/Regex;", "NUMBERED_LIST_REGEX_V1", "HTML_INTERNAL_REGEX", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Numbered {
    public static final Numbered INSTANCE = new Numbered();
    private static final Regex NESTED_LIST_VERIFICATION_REGEX_V1 = new Regex("((\n|^)[0-9]+.\\s+)(.*)");
    private static final Regex NUMBERED_LIST_REGEX_V1 = new Regex("((\n|\\s+|^)[0-9]+\\.\\s+)(.*)");
    private static final Regex HTML_INTERNAL_REGEX = new Regex("<ordered>.*?</ordered>");

    private Numbered() {
    }

    public final String parseNumberedLists$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return UjetMarkdown.INSTANCE.findAndReplace$markdown_release(str, NUMBERED_LIST_REGEX_V1, "<ordered>", "</ordered>", 3, true, NESTED_LIST_VERIFICATION_REGEX_V1);
    }

    public final String addWrappingNumberedListHtml$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(StringsKt.replace$default(UjetMarkdown.findAndReplace$markdown_release$default(UjetMarkdown.INSTANCE, str, HTML_INTERNAL_REGEX, "<ol>", "</ol>", 0, false, null, 48, null), "<ordered>", "<li>", false, 4, (Object) null), "</ordered>", "</li>", false, 4, (Object) null);
    }

    public final String removeLineBreaks$markdown_release(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return StringsKt.replace$default(input, "</ordered><br/><ordered>", "</ordered><ordered>", false, 4, (Object) null);
    }
}
