package com.newrelic.agent.android.sessionReplay.compose;

import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.media3.container.NalUnitUtil;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: NewRelicSemanticsProperties.kt */
/* JADX INFO: loaded from: aulani-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\"\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"/\u0010\u0004\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"NewRelicPrivacyKey", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "", "<set-?>", "newRelicPrivacy", "Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "getNewRelicPrivacy", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", "setNewRelicPrivacy", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;Ljava/lang/String;)V", "newRelicPrivacy$delegate", "Landroidx/compose/ui/semantics/SemanticsPropertyKey;", "android-agent_release"}, k = 2, mv = {1, 7, 1}, xi = NalUnitUtil.H265_NAL_UNIT_TYPE_UNSPECIFIED)
public final class NewRelicSemanticsPropertiesKt {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {(KProperty) Reflection.mutableProperty1(new MutablePropertyReference1Impl(NewRelicSemanticsPropertiesKt.class, "newRelicPrivacy", "getNewRelicPrivacy(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;", 1))};
    public static final SemanticsPropertyKey<String> NewRelicPrivacyKey;
    private static final SemanticsPropertyKey newRelicPrivacy$delegate;

    static {
        SemanticsPropertyKey<String> semanticsPropertyKey = new SemanticsPropertyKey<>(ComposeSessionReplayConstants.SemanticsKeys.NEW_RELIC_PRIVACY, (Function2) null, 2, (DefaultConstructorMarker) null);
        NewRelicPrivacyKey = semanticsPropertyKey;
        newRelicPrivacy$delegate = semanticsPropertyKey;
    }

    public static final String getNewRelicPrivacy(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "<this>");
        return (String) newRelicPrivacy$delegate.getValue(semanticsPropertyReceiver, $$delegatedProperties[0]);
    }

    public static final void setNewRelicPrivacy(SemanticsPropertyReceiver semanticsPropertyReceiver, String str) {
        Intrinsics.checkNotNullParameter(semanticsPropertyReceiver, "<this>");
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        newRelicPrivacy$delegate.setValue(semanticsPropertyReceiver, $$delegatedProperties[0], str);
    }
}
