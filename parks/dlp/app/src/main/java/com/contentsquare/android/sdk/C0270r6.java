package com.contentsquare.android.sdk;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.AppCompatEditText;
import com.contentsquare.android.R;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0270r6 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ C0201k6 a;
    public final /* synthetic */ List<String> b;
    public final /* synthetic */ View c;

    public C0270r6(C0201k6 c0201k6, List<String> list, View view) {
        this.a = c0201k6;
        this.b = list;
        this.c = view;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(@Nullable AdapterView<?> adapterView, @Nullable View view, int i, long j) {
        Y5 y5 = this.a.a;
        Y5 y6 = null;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        String str = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(str, "presets[position]");
        String str2 = str;
        y5.getClass();
        Intrinsics.checkNotNullParameter(str2, "value");
        PreferencesStore preferencesStore = y5.a;
        PreferencesKey preferencesKey = PreferencesKey.DEVELOPER_SESSION_REPLAY_PRESET_URL;
        preferencesStore.putString(preferencesKey, str2);
        boolean z = i == 1;
        C0201k6 c0201k6 = this.a;
        View view2 = this.c;
        String str3 = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(str3, "presets[position]");
        String str4 = str3;
        c0201k6.getClass();
        AppCompatEditText appCompatEditTextFindViewById = view2.findViewById(R.id.contentsquare_session_replay_url_preference);
        appCompatEditTextFindViewById.setEnabled(z);
        if (!z) {
            appCompatEditTextFindViewById.setText(str4);
            Y5 y7 = c0201k6.a;
            if (y7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            } else {
                y6 = y7;
            }
            y6.getClass();
            Intrinsics.checkNotNullParameter(str4, "value");
            y6.a.putString(PreferencesKey.DEVELOPER_SESSION_REPLAY_URL, str4);
            return;
        }
        Y5 y8 = c0201k6.a;
        if (y8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            y6 = y8;
        }
        PreferencesStore preferencesStore2 = y6.a;
        PreferencesKey preferencesKey2 = PreferencesKey.DEVELOPER_SESSION_REPLAY_URL;
        String string = preferencesStore2.getString(preferencesKey, PreferencesStore.DefaultValue.SR_URL_PRESET_FROM_CONFIG);
        Intrinsics.checkNotNull(string);
        String string2 = preferencesStore2.getString(preferencesKey2, string);
        Intrinsics.checkNotNull(string2);
        appCompatEditTextFindViewById.setText(string2);
        Intrinsics.checkNotNullExpressionValue(appCompatEditTextFindViewById, "setupSessionReplayUrl$lambda$11");
        appCompatEditTextFindViewById.addTextChangedListener(new C0300u6(c0201k6));
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(@Nullable AdapterView<?> adapterView) {
    }
}
