package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.e;
import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\u0004*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/newrelic/agent/android/sessionReplay/compose/NewRelicModifiers;", "", "<init>", "()V", "Landroidx/compose/ui/e;", "newRelicMask", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "newRelicUnmask", "", "privacyValue", "newRelicPrivacy", "(Landroidx/compose/ui/e;Ljava/lang/String;)Landroidx/compose/ui/e;", "android-agent_release"}, k = 1, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class NewRelicModifiers {
    public static final int $stable = 0;

    @NotNull
    public static final NewRelicModifiers INSTANCE = new NewRelicModifiers();

    private NewRelicModifiers() {
    }

    @NotNull
    public final e newRelicMask(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return u.f(eVar, false, new Function1<g0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicMask.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull g0 g0Var) {
                Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(g0Var, ComposeSessionReplayConstants.PrivacyTags.MASK);
            }
        }, 1, (Object) null);
    }

    @NotNull
    public final e newRelicPrivacy(@NotNull e eVar, @NotNull final String str) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "privacyValue");
        return u.f(eVar, false, new Function1<g0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicPrivacy.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull g0 g0Var) {
                Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(g0Var, str);
            }
        }, 1, (Object) null);
    }

    @NotNull
    public final e newRelicUnmask(@NotNull e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return u.f(eVar, false, new Function1<g0, Unit>() { // from class: com.newrelic.agent.android.sessionReplay.compose.NewRelicModifiers.newRelicUnmask.1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((g0) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull g0 g0Var) {
                Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                NewRelicSemanticsPropertiesKt.setNewRelicPrivacy(g0Var, ComposeSessionReplayConstants.PrivacyTags.UNMASK);
            }
        }, 1, (Object) null);
    }
}
