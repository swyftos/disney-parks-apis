package com.contentsquare.android.sdk;

import android.view.View;
import android.widget.LinearLayout;
import com.contentsquare.android.R;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class O1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ N1 a;
    public final /* synthetic */ View b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O1(N1 n1, View view) {
        super(1);
        this.a = n1;
        this.b = view;
    }

    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Y5 y5 = this.a.a;
        Y5 y6 = null;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        y5.a.putBoolean(PreferencesKey.DEVELOPER_OVERRIDE_FEATURE_FLAGS_ENABLED, zBooleanValue);
        LinearLayout linearLayout = (LinearLayout) this.b.findViewById(R.id.contentsquare_override_feature_flags_list);
        if (zBooleanValue) {
            N1 n1 = this.a;
            Y5 y7 = n1.a;
            if (y7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y7 = null;
            }
            List<String> list = y7.i;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                String str = (String) obj2;
                Y5 y8 = n1.a;
                if (y8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y8 = null;
                }
                y8.getClass();
                Intrinsics.checkNotNullParameter(str, "name");
                if (y8.d.isFeatureFlagEnabled(str)) {
                    arrayList.add(obj2);
                }
            }
            Set<String> set = CollectionsKt.toSet(arrayList);
            Y5 y9 = n1.a;
            if (y9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                y6 = y9;
            }
            y6.getClass();
            Intrinsics.checkNotNullParameter(set, "value");
            y6.a.putStringSet(PreferencesKey.DEVELOPER_OVERRIDE_FEATURE_FLAGS_STATES, set);
            this.a.a(this.b);
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
        } else if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }
}
