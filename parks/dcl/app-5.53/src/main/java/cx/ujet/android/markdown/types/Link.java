package cx.ujet.android.markdown.types;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Link.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0004*\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\u0007R\u001a\u0010\n\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcx/ujet/android/markdown/types/Link;", "", "<init>", "()V", "", "input", "escapeSpecialChars", "(Ljava/lang/String;)Ljava/lang/String;", "parseLinks$markdown_release", "parseLinks", "URL_REGEX", "Ljava/lang/String;", "getURL_REGEX", "()Ljava/lang/String;", "Lkotlin/text/Regex;", "LINK_REGEX", "Lkotlin/text/Regex;", "markdown_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class Link {
    public static final Link INSTANCE = new Link();
    private static final String URL_REGEX = "(http|https)?:\\/\\/(www\\.)?[-a-zA-Z0-9@:%._+~#=]{1,256}\\.[a-zA-Z0-9()]{1,6}\\b([-a-zA-Z0-9()@:%_+.~#?&\\/=]*)";
    private static final Regex LINK_REGEX = new Regex("\\[(.+?)]\\((.+?)\\)");

    private Link() {
    }

    public final String parseLinks$markdown_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        final ArrayList arrayList = new ArrayList();
        return new Regex(URL_REGEX).replace(LINK_REGEX.replace(str, new Function1<MatchResult, CharSequence>() { // from class: cx.ujet.android.markdown.types.Link$parseLinks$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final CharSequence invoke(MatchResult matchResult) {
                Intrinsics.checkNotNullParameter(matchResult, "it");
                MatchGroup matchGroup = matchResult.getGroups().get(1);
                String value = matchGroup != null ? matchGroup.getValue() : null;
                MatchGroup matchGroup2 = matchResult.getGroups().get(2);
                String value2 = matchGroup2 != null ? matchGroup2.getValue() : null;
                arrayList.add(value2);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("<a href=\"%s\">%s</a>", Arrays.copyOf(new Object[]{value2, value}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                return str2;
            }
        }), new Function1<MatchResult, CharSequence>() { // from class: cx.ujet.android.markdown.types.Link$parseLinks$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final CharSequence invoke(MatchResult matchResult) {
                Intrinsics.checkNotNullParameter(matchResult, "it");
                String value = matchResult.getValue();
                if (arrayList.contains(value)) {
                    return value;
                }
                String strEscapeSpecialChars = Link.INSTANCE.escapeSpecialChars(value);
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str2 = String.format("<a href=\"%s\">%s</a>", Arrays.copyOf(new Object[]{strEscapeSpecialChars, strEscapeSpecialChars}, 2));
                Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                return str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String escapeSpecialChars(String input) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(input, "_", "&#95;", false, 4, (Object) null), "*", "&#42;", false, 4, (Object) null), "-", "&#45;", false, 4, (Object) null);
    }
}
