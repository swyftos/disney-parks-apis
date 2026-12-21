package cx.ujet.android.markdown.types;

import com.couchbase.lite.internal.core.C4Constants;
import cx.ujet.android.markdown.UjetMarkdown;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Bullets.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcx/ujet/android/markdown/types/Bullets;", "", "<init>", "()V", "", "parseBullets$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseBullets", "addWrappingBulletListHtml$markdown_release", "addWrappingBulletListHtml", "input", "removeLineBreaks$markdown_release", "removeLineBreaks", "Lkotlin/text/Regex;", "BULLET_LIST_REGEX_V1", "Lkotlin/text/Regex;", "BULLET_LIST_REGEX_V2", "NESTED_LIST_VERIFICATION_REGEX_V1", "NESTED_LIST_VERIFICATION_REGEX_V2", "HTML_INTERNAL_REGEX", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Bullets {
    public static final Bullets INSTANCE = new Bullets();
    private static final Regex BULLET_LIST_REGEX_V1 = new Regex("((\n|\\s+|^)\\* )(.*)");
    private static final Regex BULLET_LIST_REGEX_V2 = new Regex("((\n|\\s+|^)\\- )(.*)");
    private static final Regex NESTED_LIST_VERIFICATION_REGEX_V1 = new Regex("((\n|^)\\* )(.*)");
    private static final Regex NESTED_LIST_VERIFICATION_REGEX_V2 = new Regex("((\n|^)- )(.*)");
    private static final Regex HTML_INTERNAL_REGEX = new Regex("<unordered>.*?</unordered>");

    private Bullets() {
    }

    public final String parseBullets$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UjetMarkdown ujetMarkdown = UjetMarkdown.INSTANCE;
        return ujetMarkdown.findAndReplace$markdown_release(ujetMarkdown.findAndReplace$markdown_release(str, BULLET_LIST_REGEX_V1, "<unordered>", "</unordered>", 3, true, NESTED_LIST_VERIFICATION_REGEX_V1), BULLET_LIST_REGEX_V2, "<unordered>", "</unordered>", 3, true, NESTED_LIST_VERIFICATION_REGEX_V2);
    }

    public final String addWrappingBulletListHtml$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(StringsKt.replace$default(UjetMarkdown.findAndReplace$markdown_release$default(UjetMarkdown.INSTANCE, str, HTML_INTERNAL_REGEX, "<ul>", "</ul>", 0, false, null, 48, null), "<unordered>", "<li>", false, 4, (Object) null), "</unordered>", "</li>", false, 4, (Object) null);
    }

    public final String removeLineBreaks$markdown_release(String input) {
        Intrinsics.checkNotNullParameter(input, "input");
        return StringsKt.replace$default(input, "</unordered><br/><unordered>", "</unordered><unordered>", false, 4, (Object) null);
    }
}
