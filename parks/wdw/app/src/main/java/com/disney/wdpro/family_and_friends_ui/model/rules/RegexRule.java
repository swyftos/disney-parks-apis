package com.disney.wdpro.family_and_friends_ui.model.rules;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/RegexRule;", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule;", "regex", "", "messageResId", "", "<init>", "(Ljava/lang/String;I)V", "regexPattern", "Ljava/util/regex/Pattern;", "validate", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RegexRule extends Rule {

    @NotNull
    private final Pattern regexPattern;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegexRule(@NotNull String str, int i) {
        super(i);
        Intrinsics.checkNotNullParameter(str, "regex");
        Pattern patternCompile = Pattern.compile(str);
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this.regexPattern = patternCompile;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.rules.Rule
    public boolean validate(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return this.regexPattern.matcher(text).matches();
    }
}
