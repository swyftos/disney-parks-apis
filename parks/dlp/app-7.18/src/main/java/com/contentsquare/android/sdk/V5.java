package com.contentsquare.android.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.internal.AssetHelper;
import ch.qos.logback.core.CoreConstants;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.R;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/sdk/V5;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0})
public final class V5 extends Fragment {
    public Y5 a;

    public static final class a extends Lambda implements Function1<Intent, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Intent intent = (Intent) obj;
            Intrinsics.checkNotNullParameter(intent, "intent");
            FragmentActivity activity = V5.this.getActivity();
            if (activity != null) {
                activity.startActivity(Intent.createChooser(intent, null));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference] */
    public final void a(View view, boolean z) {
        ?? r2 = (ContentsquareTextPreference) view.findViewById(R.id.contentsquare_log_visualizer_identifier);
        if (r2 != 0) {
            if (!z) {
                r2.setVisibility(8);
                return;
            }
            r2.setVisibility(0);
            Y5 y5 = this.a;
            if (y5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            }
            String strA = new L7(y5.a).a();
            if (strA.length() > 6) {
                strA = strA.substring(strA.length() - 6);
                Intrinsics.checkNotNullExpressionValue(strA, "this as java.lang.String).substring(startIndex)");
            }
            r2.setSummaryText(strA);
        }
    }

    public final void b(View view) {
        Button button = (Button) view.findViewById(R.id.contentsquare_feature_flags_preferences);
        if (button != null) {
            InstrumentationCallbacks.setOnClickListenerCalled(button, new View.OnClickListener() { // from class: com.contentsquare.android.sdk.V5$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    V5.b(this.f$0, view2);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference] */
    public final void c(View view) {
        ?? r2 = (ContentsquareTextPreference) view.findViewById(R.id.contentsquare_session_replay_link_copy_preference);
        if (r2 != 0) {
            if (C5.k == null) {
                r2.setEnabled(false);
                r2.setSummaryVisible(false);
                r2.setTitle(R.string.contentsquare_settings_replay_link_summary_disabled);
            } else {
                r2.setTitle(R.string.contentsquare_settings_replay_link_title);
                r2.setSummary(R.string.contentsquare_settings_replay_link_summary_enabled);
                r2.setSummaryVisible(true);
                InstrumentationCallbacks.setOnClickListenerCalled(r2, new View.OnClickListener() { // from class: com.contentsquare.android.sdk.V5$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        V5.c(this.f$0, view2);
                    }
                });
            }
        }
    }

    public final void d(View view) {
        ConstraintLayout constraintLayout = (ContentsquareTextPreference) view.findViewById(R.id.contentsquare_send_debug_log_button);
        if (constraintLayout != null) {
            InstrumentationCallbacks.setOnClickListenerCalled(constraintLayout, new View.OnClickListener() { // from class: com.contentsquare.android.sdk.V5$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    V5.d(this.f$0, view2);
                }
            });
        }
    }

    public final void e(View view) {
        Button button = (Button) view.findViewById(R.id.contentsquare_sr_preferences);
        if (button != null) {
            InstrumentationCallbacks.setOnClickListenerCalled(button, new View.OnClickListener() { // from class: com.contentsquare.android.sdk.V5$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    V5.e(this.f$0, view2);
                }
            });
        }
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.contentsquare_settings, viewGroup, false);
    }

    protected void onPause() {
        InstrumentationCallbacks.onPauseCalled(this);
        super.onPause();
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference] */
    public final void onResume() {
        InstrumentationCallbacks.onResumeCalled(this);
        super.onResume();
        View view = getView();
        if (view != null) {
            SettingsActivity settingsActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(settingsActivityRequireActivity, "null cannot be cast to non-null type com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity");
            Y5 y5 = settingsActivityRequireActivity.d;
            Y5 y6 = null;
            if (y5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            }
            this.a = y5;
            d(view);
            ContentsquareSeekBarPreference contentsquareSeekBarPreference = (ContentsquareSeekBarPreference) view.findViewById(R.id.contentsquare_long_snapshot_scroll_delay_preference);
            Y5 y7 = this.a;
            if (y7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y7 = null;
            }
            contentsquareSeekBarPreference.setCurrentValue(y7.a.getInt(PreferencesKey.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0));
            contentsquareSeekBarPreference.setOnSeekBarChangeListener(new T5(this));
            a(view);
            c(view);
            Y5 y8 = this.a;
            if (y8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y8 = null;
            }
            boolean zIsFeatureFlagEnabled = y8.d.isFeatureFlagEnabled(JsonConfigFeatureFlagNames.SESSION_RECORDING_ENABLED);
            ?? r4 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_mode_preference);
            if (r4 != 0) {
                if (zIsFeatureFlagEnabled) {
                    Y5 y9 = this.a;
                    if (y9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        y9 = null;
                    }
                    r4.setChecked(y9.a.getBoolean(PreferencesKey.LOCAL_SESSION_REPLAY_MODE, false));
                    r4.setOnSwitchStateChangeListener(new R5(this));
                } else {
                    r4.setVisibility(8);
                }
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_log_visualizer_preference);
            if (contentsquareSwitchPreference != null) {
                Y5 y10 = this.a;
                if (y10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y10 = null;
                }
                contentsquareSwitchPreference.setChecked(y10.a.getBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, false));
                contentsquareSwitchPreference.setOnSwitchStateChangeListener(new S5(this, view));
            }
            Y5 y11 = this.a;
            if (y11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y11 = null;
            }
            a(view, y11.a.getBoolean(PreferencesKey.LOCAL_LOG_VISUALIZER_MODE, false));
            ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.contentsquare_developer_category);
            Y5 y12 = this.a;
            if (y12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y12 = null;
            }
            if (y12.a.getBoolean(PreferencesKey.DEVELOPER_MODE_ACTIVATION_STATE, false)) {
                ContentsquareSwitchPreference contentsquareSwitchPreference2 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_screengraph_optimization_preference);
                if (contentsquareSwitchPreference2 != null) {
                    Y5 y13 = this.a;
                    if (y13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        y13 = null;
                    }
                    contentsquareSwitchPreference2.setChecked(y13.a.getBoolean(PreferencesKey.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false));
                    contentsquareSwitchPreference2.setOnSwitchStateChangeListener(new U5(this));
                }
                ContentsquareSwitchPreference contentsquareSwitchPreference3 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_timeout_zero_seconds_preference);
                if (contentsquareSwitchPreference3 != null) {
                    Y5 y14 = this.a;
                    if (y14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    } else {
                        y6 = y14;
                    }
                    contentsquareSwitchPreference3.setChecked(y6.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_TIMEOUT_TO_0, false));
                    contentsquareSwitchPreference3.setOnSwitchStateChangeListener(new W5(this));
                }
                e(view);
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            } else if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            b(view);
        }
    }

    protected void onStart() {
        InstrumentationCallbacks.onStartCalled(this);
        super.onStart();
    }

    protected void onStop() {
        InstrumentationCallbacks.onStopCalled(this);
        super.onStop();
    }

    public static final void b(V5 v5, View view) {
        Intrinsics.checkNotNullParameter(v5, "this$0");
        v5.getParentFragmentManager().beginTransaction().replace(R.id.container, new N1()).addToBackStack((String) null).commit();
    }

    public static final void d(V5 v5, View view) {
        Intrinsics.checkNotNullParameter(v5, "this$0");
        Context context = v5.getContext();
        if (context != null) {
            Y5 y5 = v5.a;
            if (y5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            }
            Y5 y6 = y5;
            String absolutePath = context.getFilesDir().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "safeContext.filesDir.absolutePath");
            a aVar = v5.new a();
            y6.getClass();
            Intrinsics.checkNotNullParameter(absolutePath, "appFilesDir");
            Intrinsics.checkNotNullParameter(context, CoreConstants.CONTEXT_SCOPE_VALUE);
            Intrinsics.checkNotNullParameter(aVar, "onIntentReady");
            BuildersKt.launch$default(y6.h, (CoroutineContext) null, (CoroutineStart) null, new X5(absolutePath, y6, context, aVar, null), 3, (Object) null);
        }
    }

    public static final void e(V5 v5, View view) {
        Intrinsics.checkNotNullParameter(v5, "this$0");
        v5.getParentFragmentManager().beginTransaction().replace(R.id.container, new C0231k6()).addToBackStack((String) null).commit();
    }

    public static final void c(V5 v5, View view) {
        String strA;
        C0221j6 c0221j6;
        Intrinsics.checkNotNullParameter(v5, "this$0");
        v5.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        Y5 y5 = v5.a;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        C5 c5 = y5.e;
        if (c5 == null || (c0221j6 = c5.i) == null || (strA = c0221j6.a()) == null) {
            strA = "INACTIVE";
        }
        intent.putExtra("android.intent.extra.TEXT", strA);
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        v5.startActivity(Intent.createChooser(intent, null));
    }

    public final void a(View view) {
        TextView textView = (TextView) view.findViewById(R.id.contentsquare_disable_in_app_features);
        if (textView != null) {
            InstrumentationCallbacks.setOnClickListenerCalled(textView, new View.OnClickListener() { // from class: com.contentsquare.android.sdk.V5$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    V5.a(this.f$0, view2);
                }
            });
        }
    }

    public static final void a(V5 v5, View view) {
        Intrinsics.checkNotNullParameter(v5, "this$0");
        v5.startActivity(new Intent((Context) v5.getActivity(), (Class<?>) DeactivationActivity.class));
    }
}
