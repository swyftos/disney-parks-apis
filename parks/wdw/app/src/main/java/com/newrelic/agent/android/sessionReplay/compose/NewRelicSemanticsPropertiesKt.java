package com.newrelic.agent.android.sessionReplay.compose;

import com.newrelic.agent.android.sessionReplay.models.IncrementalEvent.RRWebMouseInteractionType;
import g3.f0;
import g3.g0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"/\u0010\u000b\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lg3/f0;", "", "NewRelicPrivacyKey", "Lg3/f0;", "Lg3/g0;", "<set-?>", "newRelicPrivacy$delegate", "getNewRelicPrivacy", "(Lg3/g0;)Ljava/lang/String;", "setNewRelicPrivacy", "(Lg3/g0;Ljava/lang/String;)V", "newRelicPrivacy", "android-agent_release"}, k = 2, mv = {1, RRWebMouseInteractionType.TOUCH_START, 1}, xi = 48)
public final class NewRelicSemanticsPropertiesKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewRelicSemanticsPropertiesKt.class, "newRelicPrivacy", "getNewRelicPrivacy(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1))};

    @JvmField
    @NotNull
    public static final f0<String> NewRelicPrivacyKey;

    @NotNull
    private static final f0 newRelicPrivacy$delegate;

    static {
        f0<String> f0Var = new f0<>(ComposeSessionReplayConstants.SemanticsKeys.NEW_RELIC_PRIVACY, (Function2) null, 2, (DefaultConstructorMarker) null);
        NewRelicPrivacyKey = f0Var;
        newRelicPrivacy$delegate = f0Var;
    }

    @NotNull
    public static final String getNewRelicPrivacy(@NotNull g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        return (String) newRelicPrivacy$delegate.c(g0Var, $$delegatedProperties[0]);
    }

    public static final void setNewRelicPrivacy(@NotNull g0 g0Var, @NotNull String str) {
        Intrinsics.checkNotNullParameter(g0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        newRelicPrivacy$delegate.f(g0Var, $$delegatedProperties[0], str);
    }
}
