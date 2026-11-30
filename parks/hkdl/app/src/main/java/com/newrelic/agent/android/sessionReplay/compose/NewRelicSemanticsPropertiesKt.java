package com.newrelic.agent.android.sessionReplay.compose;

import d3.e0;
import d3.f0;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\"\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0003\"/\u0010\u000b\u001a\u00020\u0001*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00018F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Ld3/e0;", "", "NewRelicPrivacyKey", "Ld3/e0;", "Ld3/f0;", "<set-?>", "newRelicPrivacy$delegate", "getNewRelicPrivacy", "(Ld3/f0;)Ljava/lang/String;", "setNewRelicPrivacy", "(Ld3/f0;Ljava/lang/String;)V", "newRelicPrivacy", "android-agent_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class NewRelicSemanticsPropertiesKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewRelicSemanticsPropertiesKt.class, "newRelicPrivacy", "getNewRelicPrivacy(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1))};

    @JvmField
    public static final e0<String> NewRelicPrivacyKey;
    private static final e0 newRelicPrivacy$delegate;

    static {
        e0<String> e0Var = new e0<>(ComposeSessionReplayConstants.SemanticsKeys.NEW_RELIC_PRIVACY, (Function2) null, 2, (DefaultConstructorMarker) null);
        NewRelicPrivacyKey = e0Var;
        newRelicPrivacy$delegate = e0Var;
    }

    public static final String getNewRelicPrivacy(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        return (String) newRelicPrivacy$delegate.c(f0Var, $$delegatedProperties[0]);
    }

    public static final void setNewRelicPrivacy(f0 f0Var, String str) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        newRelicPrivacy$delegate.f(f0Var, $$delegatedProperties[0], str);
    }
}
