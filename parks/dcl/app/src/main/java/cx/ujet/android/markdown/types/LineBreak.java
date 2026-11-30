package cx.ujet.android.markdown.types;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LineBreak.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcx/ujet/android/markdown/types/LineBreak;", "", "<init>", "()V", "", "parseLineBreaks$markdown_release", "(Ljava/lang/String;)Ljava/lang/String;", "parseLineBreaks", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LineBreak {
    public static final LineBreak INSTANCE = new LineBreak();

    private LineBreak() {
    }

    public final String parseLineBreaks$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.replace$default(str, "\n", "<br/>", false, 4, (Object) null);
    }
}
