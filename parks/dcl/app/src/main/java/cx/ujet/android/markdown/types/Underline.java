package cx.ujet.android.markdown.types;

import cx.ujet.android.markdown.UjetMarkdown;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Underline.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcx/ujet/android/markdown/types/Underline;", "", "<init>", "()V", "", "parseUnderlines$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseUnderlines", "Lkotlin/text/Regex;", "UNDERLINE_REGEX", "Lkotlin/text/Regex;", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Underline {
    public static final Underline INSTANCE = new Underline();
    private static final Regex UNDERLINE_REGEX = new Regex("(--)(.+?)(--)");

    private Underline() {
    }

    public final String parseUnderlines$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return UjetMarkdown.findAndReplace$markdown_release$default(UjetMarkdown.INSTANCE, str, UNDERLINE_REGEX, "<u>", "</u>", 0, false, null, 56, null);
    }
}
