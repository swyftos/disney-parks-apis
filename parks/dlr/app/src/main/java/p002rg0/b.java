package p002rg0;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import zo0.a;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lrg0/b;", "", "<init>", "()V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "processEntities", "processEscapes", "", "b", "(Ljava/lang/CharSequence;ZZ)Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;", "REGEX", "c", "REGEX_ESCAPES", "multiplatform-markdown-renderer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b {

    @NotNull
    public static final b a = new b();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private static final Regex REGEX;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private static final Regex REGEX_ESCAPES;
    public static final int d;

    static {
        Regex regex = new Regex("&(?:([a-zA-Z0-9]+)|#([0-9]{1,8})|#[xX]([a-fA-F0-9]{1,8}));|([\"&<>])");
        REGEX = regex;
        REGEX_ESCAPES = new Regex(regex.getPattern() + "|\\\\([!\"#\\$%&'\\(\\)\\*\\+,\\-.\\/:;<=>\\?@\\[\\\\\\]\\^_`{\\|}~])");
        d = 8;
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence c(boolean z, MatchResult matchResult) {
        String string;
        Intrinsics.checkNotNullParameter(matchResult, "match");
        MatchGroupCollection groups = matchResult.getGroups();
        if (groups.size() > 5 && groups.get(5) != null) {
            MatchGroup matchGroup = groups.get(5);
            Intrinsics.checkNotNull(matchGroup);
            return String.valueOf(matchGroup.getValue().charAt(0));
        }
        if (groups.get(4) != null) {
            return matchResult.getValue();
        }
        Integer numValueOf = null;
        if (z) {
            if (groups.get(1) != null) {
                numValueOf = (Integer) a.a.a().get(matchResult.getValue());
            } else if (groups.get(2) != null) {
                MatchGroup matchGroup2 = groups.get(2);
                Intrinsics.checkNotNull(matchGroup2);
                numValueOf = Integer.valueOf(Integer.parseInt(matchGroup2.getValue()));
            } else if (groups.get(3) != null) {
                MatchGroup matchGroup3 = groups.get(3);
                Intrinsics.checkNotNull(matchGroup3);
                numValueOf = Integer.valueOf(Integer.parseInt(matchGroup3.getValue(), CharsKt.checkRadix(16)));
            }
        }
        if (numValueOf != null && (string = Character.valueOf((char) numValueOf.intValue()).toString()) != null) {
            return string;
        }
        String strSubstring = matchResult.getValue().substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return "&" + strSubstring;
    }

    @NotNull
    public final String b(@NotNull CharSequence text, final boolean processEntities, boolean processEscapes) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return (processEscapes ? REGEX_ESCAPES : REGEX).replace(text, new Function1() { // from class: rg0.a
            public final Object invoke(Object obj) {
                return b.c(processEntities, (MatchResult) obj);
            }
        });
    }
}
