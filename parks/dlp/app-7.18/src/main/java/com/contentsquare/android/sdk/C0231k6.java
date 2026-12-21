package com.contentsquare.android.sdk;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.fragment.app.Fragment;
import com.appdynamics.eumagent.runtime.InstrumentationCallbacks;
import com.contentsquare.android.R;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference;
import com.contentsquare.android.core.features.config.model.QualityLevel;
import com.contentsquare.android.core.features.preferences.PreferencesKey;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/contentsquare/android/sdk/k6;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nSrSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrSettingsFragment.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SrSettingsFragment\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,248:1\n49#2:249\n65#2,16:250\n93#2,3:266\n13579#3,2:269\n*S KotlinDebug\n*F\n+ 1 SrSettingsFragment.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SrSettingsFragment\n*L\n172#1:249\n172#1:250,16\n172#1:266,3\n200#1:269,2\n*E\n"})
public final class C0231k6 extends Fragment {
    public Y5 a;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k6$a */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[F5.b.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k6$b */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            Y5 y5 = C0231k6.this.a;
            if (y5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            }
            y5.a.putInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_FPS_VALUE, iIntValue);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.k6$c */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        public c() {
            super(1);
        }

        public final Object invoke(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            Y5 y5 = C0231k6.this.a;
            if (y5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            }
            y5.a.putInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, iIntValue);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference] */
    public final void a(View view) {
        ?? r6 = (ContentsquareSeekBarPreference) view.findViewById(R.id.contentsquare_session_replay_force_fps_preference);
        Y5 y5 = this.a;
        Y5 y6 = null;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        if (!y5.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false)) {
            if (r6 == 0) {
                return;
            }
            r6.setVisibility(8);
            return;
        }
        Y5 y7 = this.a;
        if (y7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            y6 = y7;
        }
        r6.setCurrentValue(y6.a.getInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_FPS_VALUE, QualityLevel.INSTANCE.valueOfIgnoreCase(y6.a()).getFPS()));
        r6.setOnSeekBarChangeListener(new b());
        r6.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference] */
    public final void b(View view) {
        ?? r6 = (ContentsquareSeekBarPreference) view.findViewById(R.id.contentsquare_session_replay_image_quality_preference);
        Y5 y5 = this.a;
        Y5 y6 = null;
        if (y5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            y5 = null;
        }
        if (!y5.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false)) {
            if (r6 == 0) {
                return;
            }
            r6.setVisibility(8);
            return;
        }
        Y5 y7 = this.a;
        if (y7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            y6 = y7;
        }
        r6.setCurrentValue(y6.a.getInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, QualityLevel.INSTANCE.valueOfIgnoreCase(y6.a()).ordinal()));
        r6.setOnSeekBarChangeListener(new c());
        r6.setVisibility(0);
    }

    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.contentsquare_sr_settings, viewGroup, false);
    }

    protected void onPause() {
        InstrumentationCallbacks.onPauseCalled(this);
        super.onPause();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference] */
    public final void onResume() throws NoWhenBranchMatchedException {
        Y5 y5;
        boolean zContains;
        InstrumentationCallbacks.onResumeCalled(this);
        super.onResume();
        View view = getView();
        if (view != null) {
            SettingsActivity settingsActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(settingsActivityRequireActivity, "null cannot be cast to non-null type com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity");
            Y5 y6 = settingsActivityRequireActivity.d;
            if (y6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y6 = null;
            }
            this.a = y6;
            ContentsquareSwitchPreference contentsquareSwitchPreference = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_force_start_preference);
            if (contentsquareSwitchPreference != null) {
                Y5 y7 = this.a;
                if (y7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y7 = null;
                }
                contentsquareSwitchPreference.setChecked(y7.a.getBoolean(PreferencesKey.SESSION_REPLAY_FORCE_START, false));
                contentsquareSwitchPreference.setOnSwitchStateChangeListener(new C0261n6(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference2 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_default_masking_preference);
            if (contentsquareSwitchPreference2 != null) {
                Y5 y8 = this.a;
                if (y8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y8 = null;
                }
                contentsquareSwitchPreference2.setChecked(y8.a.getBoolean(PreferencesKey.SESSION_REPLAY_DEFAULT_MASKING, false));
                contentsquareSwitchPreference2.setOnSwitchStateChangeListener(new C0251m6(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference3 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_animation_detection_preference);
            if (contentsquareSwitchPreference3 != null) {
                Y5 y9 = this.a;
                if (y9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y9 = null;
                }
                contentsquareSwitchPreference3.setChecked(y9.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false));
                contentsquareSwitchPreference3.setOnSwitchStateChangeListener(new C0241l6(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference4 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_force_quality_preference);
            if (contentsquareSwitchPreference4 != null) {
                Y5 y10 = this.a;
                if (y10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y10 = null;
                }
                contentsquareSwitchPreference4.setChecked(y10.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false));
                contentsquareSwitchPreference4.setOnSwitchStateChangeListener(new C0271o6(this, view));
            }
            AppCompatSpinner appCompatSpinnerFindViewById = view.findViewById(R.id.contentsquare_session_replay_preset_url_preference);
            ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(appCompatSpinnerFindViewById.getContext(), R.array.contentsquare_developer_session_replay_preset_url_types, android.R.layout.simple_spinner_item);
            arrayAdapterCreateFromResource.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            appCompatSpinnerFindViewById.setAdapter(arrayAdapterCreateFromResource);
            String[] stringArray = appCompatSpinnerFindViewById.getContext().getResources().getStringArray(R.array.contentsquare_developer_session_replay_preset_url_values);
            Intrinsics.checkNotNullExpressionValue(stringArray, "context.resources\n      …replay_preset_url_values)");
            List list = ArraysKt.toList(stringArray);
            Y5 y11 = this.a;
            if (y11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y11 = null;
            }
            String string = y11.a.getString(PreferencesKey.DEVELOPER_SESSION_REPLAY_PRESET_URL, PreferencesStore.DefaultValue.SR_URL_PRESET_FROM_CONFIG);
            Intrinsics.checkNotNull(string);
            appCompatSpinnerFindViewById.setSelection(list.indexOf(string));
            appCompatSpinnerFindViewById.setOnItemSelectedListener(new C0300r6(this, list, view));
            a(view);
            b(view);
            ContentsquareSeekBarPreference contentsquareSeekBarPreference = (ContentsquareSeekBarPreference) view.findViewById(R.id.contentsquare_session_replay_ui_thread_usage_preference);
            Y5 y12 = this.a;
            if (y12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y12 = null;
            }
            contentsquareSeekBarPreference.setCurrentValue(y12.a.getInt(PreferencesKey.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, 40));
            contentsquareSeekBarPreference.setOnSeekBarChangeListener(new C0291q6(this));
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.contentsquare_session_replay_profiler_switches);
            ContentsquareSwitchPreference contentsquareSwitchPreference5 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_profiler_enabled);
            Y5 y13 = this.a;
            if (y13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y13 = null;
            }
            contentsquareSwitchPreference5.setChecked(y13.g.b);
            contentsquareSwitchPreference5.setOnSwitchStateChangeListener(new C0310s6(this, linearLayout));
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.contentsquare_session_replay_profiler_switches);
            if (linearLayout2 != 0) {
                for (F5.b bVar : F5.b.values()) {
                    if (a.a[bVar.ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Pair pair = TuplesKt.to(Integer.valueOf(R.string.contentsquare_session_replay_profiler_key_android_view_to_view_light_process_title), Integer.valueOf(R.string.contentsquare_session_replay_profiler_key_android_view_to_view_light_process_summary));
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    Context context = linearLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "container.context");
                    ?? contentsquareSwitchPreference6 = new ContentsquareSwitchPreference(context, null, 0, 6, null);
                    Y5 y14 = this.a;
                    if (y14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        y14 = null;
                    }
                    F5 f5 = y14.g;
                    synchronized (f5) {
                        zContains = f5.a.contains(bVar);
                    }
                    contentsquareSwitchPreference6.setChecked(zContains);
                    contentsquareSwitchPreference6.setTitle(iIntValue);
                    contentsquareSwitchPreference6.setSummary(iIntValue2);
                    contentsquareSwitchPreference6.setOnSwitchStateChangeListener(new C0320t6(this, bVar));
                    contentsquareSwitchPreference6.setPadding(0, 0, 0, contentsquareSwitchPreference6.getResources().getDimensionPixelSize(R.dimen.contentsquare_value_24dp));
                    contentsquareSwitchPreference6.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    linearLayout2.addView(contentsquareSwitchPreference6);
                }
                Y5 y15 = this.a;
                if (y15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    y15 = null;
                }
                if (y15.g.b) {
                    linearLayout2.setVisibility(0);
                } else {
                    linearLayout2.setVisibility(8);
                }
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference7 = (ContentsquareSwitchPreference) view.findViewById(R.id.contentsquare_session_replay_logs_tree);
            Y5 y16 = this.a;
            if (y16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                y5 = null;
            } else {
                y5 = y16;
            }
            contentsquareSwitchPreference7.setChecked(y5.a.getBoolean(PreferencesKey.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false));
            contentsquareSwitchPreference7.setOnSwitchStateChangeListener(new C0281p6(this));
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
}
