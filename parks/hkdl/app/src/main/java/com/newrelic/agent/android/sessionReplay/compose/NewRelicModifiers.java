package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.Modifier;
import d3.f0;
import d3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0004J\u0012\u0010\u0005\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\n\u0010\b\u001a\u00020\u0004*\u00020\u0004¨\u0006\t"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/NewRelicModifiers;", "", "()V", "newRelicMask", "Landroidx/compose/ui/Modifier;", "newRelicPrivacy", "privacyValue", "", "newRelicUnmask", "android-agent_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NewRelicModifiers {
    public static final int $stable = 0;
    public static final NewRelicModifiers INSTANCE = new NewRelicModifiers();

    private NewRelicModifiers() {
    }

    public final Modifier newRelicMask(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return u.f(modifier, false, new Function1<f0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicMask.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(f0 f0Var) {
                Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(f0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
            }
        }, 1, (Object) null);
    }

    public final Modifier newRelicPrivacy(Modifier modifier, final String str) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(str, "privacyValue");
        return u.f(modifier, false, new Function1<f0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicPrivacy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(f0 f0Var) {
                Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(f0Var, str);
            }
        }, 1, (Object) null);
    }

    public final Modifier newRelicUnmask(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return u.f(modifier, false, new Function1<f0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicUnmask.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((f0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(f0 f0Var) {
                Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(f0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
            }
        }, 1, (Object) null);
    }
}
