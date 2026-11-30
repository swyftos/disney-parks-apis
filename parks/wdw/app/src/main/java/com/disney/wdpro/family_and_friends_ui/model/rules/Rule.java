package com.disney.wdpro.family_and_friends_ui.model.rules;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\b&\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule;", "", "messageResId", "", "<init>", "(I)V", "getMessageResId", "()I", "validate", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class Rule {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int messageResId;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/model/rules/Rule$Companion;", "", "<init>", "()V", "required", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/RequiredRule;", "messageResId", "", "regex", "Lcom/disney/wdpro/family_and_friends_ui/model/rules/RegexRule;", "pattern", "", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final RegexRule regex(@NotNull String pattern, int messageResId) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            return new RegexRule(pattern, messageResId);
        }

        @JvmStatic
        @NotNull
        public final RequiredRule required(int messageResId) {
            return new RequiredRule(messageResId);
        }

        private Companion() {
        }
    }

    public Rule(int i) {
        this.messageResId = i;
    }

    @JvmStatic
    @NotNull
    public static final RegexRule regex(@NotNull String str, int i) {
        return INSTANCE.regex(str, i);
    }

    @JvmStatic
    @NotNull
    public static final RequiredRule required(int i) {
        return INSTANCE.required(i);
    }

    public final int getMessageResId() {
        return this.messageResId;
    }

    public abstract boolean validate(@NotNull CharSequence text);
}
