package ak;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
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

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lak/ab;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSrSettingsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SrSettingsFragment.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SrSettingsFragment\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,259:1\n49#2:260\n65#2,16:261\n93#2,3:277\n13579#3,2:280\n*S KotlinDebug\n*F\n+ 1 SrSettingsFragment.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/settings/SrSettingsFragment\n*L\n173#1:260\n173#1:261,16\n173#1:277,3\n201#1:280,2\n*E\n"})
public final class ab extends Fragment implements TraceFieldInterface {
    public o4 a;
    public Trace b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.contentsquare.android.internal.features.sessionreplay.a.b.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public b() {
            super(1);
        }

        public final Object invoke(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            o4 o4Var = ab.this.a;
            if (o4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var = null;
            }
            o4Var.b.j(dj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE, iIntValue);
            return Unit.INSTANCE;
        }
    }

    public static final class c extends Lambda implements Function1<Integer, Unit> {
        public c() {
            super(1);
        }

        public final Object invoke(Object obj) {
            int iIntValue = ((Number) obj).intValue();
            o4 o4Var = ab.this.a;
            if (o4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var = null;
            }
            o4Var.b.j(dj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, iIntValue);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference] */
    public final void h0(View view) {
        ?? r10 = (ContentsquareSeekBarPreference) view.findViewById(uh.n.contentsquare_session_replay_force_fps_preference);
        o4 o4Var = this.a;
        o4 o4Var2 = null;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        if (!o4Var.b.b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false)) {
            if (r10 == 0) {
                return;
            }
            r10.setVisibility(8);
            return;
        }
        o4 o4Var3 = this.a;
        if (o4Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            o4Var2 = o4Var3;
        }
        r10.setCurrentValue(o4Var2.b.d(dj.c.DEVELOPER_SESSION_REPLAY_FPS_VALUE, com.contentsquare.android.core.features.config.model.a.INSTANCE.b(o4Var2.b()).getFPS()));
        r10.setOnSeekBarChangeListener(new b());
        r10.setVisibility(0);
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference] */
    public final void j0(View view) {
        ?? r10 = (ContentsquareSeekBarPreference) view.findViewById(uh.n.contentsquare_session_replay_image_quality_preference);
        o4 o4Var = this.a;
        o4 o4Var2 = null;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        if (!o4Var.b.b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false)) {
            if (r10 == 0) {
                return;
            }
            r10.setVisibility(8);
            return;
        }
        o4 o4Var3 = this.a;
        if (o4Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
        } else {
            o4Var2 = o4Var3;
        }
        r10.setCurrentValue(o4Var2.b.d(dj.c.DEVELOPER_SESSION_REPLAY_IMAGE_QUALITY_VALUE, com.contentsquare.android.core.features.config.model.a.INSTANCE.b(o4Var2.b()).ordinal()));
        r10.setOnSeekBarChangeListener(new c());
        r10.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.b, "a7#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "a7#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(uh.o.contentsquare_sr_settings, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference] */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoWhenBranchMatchedException {
        boolean zContains;
        super.onResume();
        View view = getView();
        if (view != null) {
            ActivityCompat.OnRequestPermissionsResultCallback onRequestPermissionsResultCallbackRequireActivity = requireActivity();
            Intrinsics.checkNotNull(onRequestPermissionsResultCallbackRequireActivity, "null cannot be cast to non-null type com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity");
            o4 o4Var = ((SettingsActivity) onRequestPermissionsResultCallbackRequireActivity).d;
            o4 o4Var2 = null;
            if (o4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var = null;
            }
            this.a = o4Var;
            ContentsquareSwitchPreference contentsquareSwitchPreference = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_force_start_preference);
            if (contentsquareSwitchPreference != null) {
                o4 o4Var3 = this.a;
                if (o4Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var3 = null;
                }
                contentsquareSwitchPreference.setChecked(o4Var3.b.b(dj.c.SESSION_REPLAY_FORCE_START, false));
                contentsquareSwitchPreference.setOnSwitchStateChangeListener(new mc(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference2 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_default_masking_preference);
            if (contentsquareSwitchPreference2 != null) {
                o4 o4Var4 = this.a;
                if (o4Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var4 = null;
                }
                contentsquareSwitchPreference2.setChecked(o4Var4.b.b(dj.c.SESSION_REPLAY_DEFAULT_MASKING, false));
                contentsquareSwitchPreference2.setOnSwitchStateChangeListener(new zb(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference3 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_animation_detection_preference);
            if (contentsquareSwitchPreference3 != null) {
                o4 o4Var5 = this.a;
                if (o4Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var5 = null;
                }
                contentsquareSwitchPreference3.setChecked(o4Var5.b.b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_ANIMATION_DETECTION, false));
                contentsquareSwitchPreference3.setOnSwitchStateChangeListener(new nb(this));
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference4 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_force_quality_preference);
            if (contentsquareSwitchPreference4 != null) {
                o4 o4Var6 = this.a;
                if (o4Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var6 = null;
                }
                contentsquareSwitchPreference4.setChecked(o4Var6.b.b(dj.c.DEVELOPER_SESSION_REPLAY_FORCE_QUALITY_LEVEL, false));
                contentsquareSwitchPreference4.setOnSwitchStateChangeListener(new cd(this, view));
            }
            AppCompatSpinner appCompatSpinnerFindViewById = view.findViewById(uh.n.contentsquare_session_replay_preset_url_preference);
            ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(appCompatSpinnerFindViewById.getContext(), uh.k.contentsquare_developer_session_replay_preset_url_types, R.layout.simple_spinner_item);
            arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
            appCompatSpinnerFindViewById.setAdapter(arrayAdapterCreateFromResource);
            String[] stringArray = appCompatSpinnerFindViewById.getContext().getResources().getStringArray(uh.k.contentsquare_developer_session_replay_preset_url_values);
            Intrinsics.checkNotNullExpressionValue(stringArray, "context.resources\n      …replay_preset_url_values)");
            List list = ArraysKt.toList(stringArray);
            o4 o4Var7 = this.a;
            if (o4Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var7 = null;
            }
            String strF = o4Var7.b.f(dj.c.DEVELOPER_SESSION_REPLAY_PRESET_URL, "from_configuration");
            Intrinsics.checkNotNull(strF);
            appCompatSpinnerFindViewById.setSelection(list.indexOf(strF));
            appCompatSpinnerFindViewById.setOnItemSelectedListener(new cf(this, list, view));
            h0(view);
            j0(view);
            ContentsquareSeekBarPreference contentsquareSeekBarPreference = (ContentsquareSeekBarPreference) view.findViewById(uh.n.contentsquare_session_replay_ui_thread_usage_preference);
            o4 o4Var8 = this.a;
            if (o4Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var8 = null;
            }
            contentsquareSeekBarPreference.setCurrentValue(o4Var8.b.d(dj.c.DEVELOPER_SESSION_REPLAY_MAXIMUM_USAGE_ON_UI_THREAD_IN_MILLI_SEC, 40));
            contentsquareSeekBarPreference.setOnSeekBarChangeListener(new pe(this));
            LinearLayout linearLayout = (LinearLayout) view.findViewById(uh.n.contentsquare_session_replay_profiler_switches);
            ContentsquareSwitchPreference contentsquareSwitchPreference5 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_profiler_enabled);
            o4 o4Var9 = this.a;
            if (o4Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var9 = null;
            }
            contentsquareSwitchPreference5.setChecked(o4Var9.h.e);
            contentsquareSwitchPreference5.setOnSwitchStateChangeListener(new qf(this, linearLayout));
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(uh.n.contentsquare_session_replay_profiler_switches);
            if (linearLayout2 != 0) {
                for (com.contentsquare.android.internal.features.sessionreplay.a.b bVar : com.contentsquare.android.internal.features.sessionreplay.a.b.values()) {
                    if (a.a[bVar.ordinal()] != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Pair pair = TuplesKt.to(Integer.valueOf(uh.p.contentsquare_session_replay_profiler_key_android_view_to_view_light_process_title), Integer.valueOf(uh.p.contentsquare_session_replay_profiler_key_android_view_to_view_light_process_summary));
                    int iIntValue = ((Number) pair.component1()).intValue();
                    int iIntValue2 = ((Number) pair.component2()).intValue();
                    Context context = linearLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "container.context");
                    ?? contentsquareSwitchPreference6 = new ContentsquareSwitchPreference(context, null, 0, 6, null);
                    o4 o4Var10 = this.a;
                    if (o4Var10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        o4Var10 = null;
                    }
                    com.contentsquare.android.internal.features.sessionreplay.a aVar = o4Var10.h;
                    synchronized (aVar) {
                        zContains = aVar.d.contains(bVar);
                    }
                    contentsquareSwitchPreference6.setChecked(zContains);
                    contentsquareSwitchPreference6.setTitle(iIntValue);
                    contentsquareSwitchPreference6.setSummary(iIntValue2);
                    contentsquareSwitchPreference6.setOnSwitchStateChangeListener(new eg(this, bVar));
                    contentsquareSwitchPreference6.setPadding(0, 0, 0, contentsquareSwitchPreference6.getResources().getDimensionPixelSize(uh.l.contentsquare_value_24dp));
                    contentsquareSwitchPreference6.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    linearLayout2.addView(contentsquareSwitchPreference6);
                }
                o4 o4Var11 = this.a;
                if (o4Var11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var11 = null;
                }
                if (o4Var11.h.e) {
                    linearLayout2.setVisibility(0);
                } else {
                    linearLayout2.setVisibility(8);
                }
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference7 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_logs_tree);
            o4 o4Var12 = this.a;
            if (o4Var12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var12 = null;
            }
            contentsquareSwitchPreference7.setChecked(o4Var12.b.b(dj.c.DEVELOPER_SESSION_REPLAY_LOG_VIEWLIGHT_TREE, false));
            contentsquareSwitchPreference7.setOnSwitchStateChangeListener(new od(this));
            ContentsquareSwitchPreference contentsquareSwitchPreference8 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_masking_indicator_preference);
            if (contentsquareSwitchPreference8 != null) {
                o4 o4Var13 = this.a;
                if (o4Var13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                } else {
                    o4Var2 = o4Var13;
                }
                contentsquareSwitchPreference8.setChecked(o4Var2.b.b(dj.c.SESSION_REPLAY_SHOW_MASKING_INDICATOR, false));
                contentsquareSwitchPreference8.setOnSwitchStateChangeListener(new ae(this));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
