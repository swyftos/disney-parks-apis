package com.disney.wdpro.family_and_friends_ui.model.rules;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/RequiredRule;", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule;", "messageResId", "", "<init>", "(I)V", "validate", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RequiredRule extends Rule {
    public RequiredRule(int i) {
        super(i);
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.rules.Rule
    public boolean validate(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return text.length() > 0;
    }
}
