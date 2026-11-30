package cx.ujet.android.markdown.types;

import cx.ujet.android.markdown.UjetMarkdown;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: Bold.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Lcx/ujet/android/markdown/types/Bold;", "", "<init>", "()V", "", "parseBold$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseBold", "Lkotlin/text/Regex;", "V1_REGEX", "Lkotlin/text/Regex;", "V2_REGEX", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Bold {
    public static final Bold INSTANCE = new Bold();
    private static final Regex V1_REGEX = new Regex("(\\*\\*)(.+?)(\\*\\*)(?!\\*)");
    private static final Regex V2_REGEX = new Regex("(__)(.+?)(__)");

    private Bold() {
    }

    public final String parseBold$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        UjetMarkdown ujetMarkdown = UjetMarkdown.INSTANCE;
        return UjetMarkdown.findAndReplace$markdown_release$default(ujetMarkdown, UjetMarkdown.findAndReplace$markdown_release$default(ujetMarkdown, str, V1_REGEX, "<b>", "</b>", 0, false, null, 56, null), V2_REGEX, "<b>", "</b>", 0, false, null, 56, null);
    }
}
