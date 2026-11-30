package com.disney.wdpro.family_and_friends_ui.model.rules;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/MaxLengthRule;", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule;", "mLen", "", "messageResId", "<init>", "(II)V", "validate", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MaxLengthRule extends Rule {
    private final int mLen;

    public MaxLengthRule(int i, int i2) {
        super(i2);
        this.mLen = i;
    }

    @Override // com.disney.wdpro.family_and_friends_ui.model.rules.Rule
    public boolean validate(@NotNull CharSequence text) {
        Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
        return text.length() <= this.mLen;
    }
}
