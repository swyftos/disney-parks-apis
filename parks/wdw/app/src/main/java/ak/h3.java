package ak;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.deactivationdialog.DeactivationActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.SettingsActivity;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSeekBarPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lak/h3;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public final class h3 extends Fragment implements TraceFieldInterface {
    public o4 a;
    public Trace b;

    public static final class a extends Lambda implements Function1<Intent, Unit> {
        public a() {
            super(1);
        }

        public final Object invoke(Object obj) {
            Intent intent = (Intent) obj;
            Intrinsics.checkNotNullParameter(intent, "intent");
            ActivityCompat.OnRequestPermissionsResultCallback activity = h3.this.getActivity();
            if (activity != null) {
                activity.startActivity(Intent.createChooser(intent, null));
            }
            return Unit.INSTANCE;
        }
    }

    public static final void h0(h3 h3Var, View view) {
        Intrinsics.checkNotNullParameter(h3Var, "this$0");
        h3Var.startActivity(new Intent((Context) h3Var.getActivity(), (Class<?>) DeactivationActivity.class));
    }

    public static final void l0(h3 h3Var, View view) {
        Intrinsics.checkNotNullParameter(h3Var, "this$0");
        h3Var.getParentFragmentManager().r().v(uh.n.container, new ib()).i(null).k();
    }

    public static final void o0(h3 h3Var, View view) {
        String strA;
        oa oaVar;
        Intrinsics.checkNotNullParameter(h3Var, "this$0");
        h3Var.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        o4 o4Var = h3Var.a;
        if (o4Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
            o4Var = null;
        }
        pg pgVar = o4Var.f;
        if (pgVar == null || (oaVar = pgVar.i) == null || (strA = oaVar.a()) == null) {
            strA = "INACTIVE";
        }
        intent.putExtra("android.intent.extra.TEXT", strA);
        intent.setType("text/plain");
        h3Var.startActivity(Intent.createChooser(intent, null));
    }

    public static final void q0(h3 h3Var, View view) {
        Intrinsics.checkNotNullParameter(h3Var, "this$0");
        Context context = h3Var.getContext();
        if (context != null) {
            o4 o4Var = h3Var.a;
            if (o4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var = null;
            }
            o4 o4Var2 = o4Var;
            String absolutePath = context.getFilesDir().getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "safeContext.filesDir.absolutePath");
            a aVar = h3Var.new a();
            o4Var2.getClass();
            Intrinsics.checkNotNullParameter(absolutePath, "appFilesDir");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aVar, "onIntentReady");
            kotlinx.coroutines.i.d(o4Var2.i, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d4(absolutePath, o4Var2, context, aVar, null), 3, (Object) null);
        }
    }

    public static final void s0(h3 h3Var, View view) {
        Intrinsics.checkNotNullParameter(h3Var, "this$0");
        h3Var.getParentFragmentManager().r().v(uh.n.container, new ab()).i(null).k();
    }

    public final void j0(View view) {
        TextView textView = (TextView) view.findViewById(uh.n.contentsquare_disable_in_app_features);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: ak.d3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    h3.h0(this.a, view2);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference] */
    public final void k0(View view, boolean z) {
        ?? r2 = (ContentsquareTextPreference) view.findViewById(uh.n.contentsquare_log_visualizer_identifier);
        if (r2 != 0) {
            if (!z) {
                r2.setVisibility(8);
                return;
            }
            r2.setVisibility(0);
            o4 o4Var = this.a;
            if (o4Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var = null;
            }
            String userId = o4Var.a.getUserId();
            if (userId == null) {
                userId = ResidentOffersDataFactory.EMPTY_STRING;
            }
            if (userId.length() > 6) {
                userId = userId.substring(userId.length() - 6);
                Intrinsics.checkNotNullExpressionValue(userId, "this as java.lang.String).substring(startIndex)");
            }
            r2.setSummaryText(userId);
        }
    }

    public final void m0(View view) {
        Button button = (Button) view.findViewById(uh.n.contentsquare_feature_flags_preferences);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: ak.e3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    h3.l0(this.a, view2);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public final View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        try {
            TraceMachine.enterMethod(this.b, "J6#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "J6#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(uh.o.contentsquare_settings, viewGroup, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareSwitchPreference] */
    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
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
            r0(view);
            ContentsquareSeekBarPreference contentsquareSeekBarPreference = (ContentsquareSeekBarPreference) view.findViewById(uh.n.contentsquare_long_snapshot_scroll_delay_preference);
            o4 o4Var3 = this.a;
            if (o4Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var3 = null;
            }
            contentsquareSeekBarPreference.setCurrentValue(o4Var3.b.d(dj.c.CLIENT_MODE_LONG_SNAPSHOT_SCROLL_DELAY_MILLISECONDS, 0));
            contentsquareSeekBarPreference.setOnSeekBarChangeListener(new h2(this));
            j0(view);
            p0(view);
            o4 o4Var4 = this.a;
            if (o4Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var4 = null;
            }
            boolean zD = o4Var4.e.d("session_recording");
            ?? r4 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_replay_mode_preference);
            if (r4 != 0) {
                if (zD) {
                    o4 o4Var5 = this.a;
                    if (o4Var5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        o4Var5 = null;
                    }
                    r4.setChecked(o4Var5.b.b(dj.c.LOCAL_SESSION_REPLAY_MODE, false));
                    r4.setOnSwitchStateChangeListener(new j1(this));
                } else {
                    r4.setVisibility(8);
                }
            }
            ContentsquareSwitchPreference contentsquareSwitchPreference = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_log_visualizer_preference);
            if (contentsquareSwitchPreference != null) {
                o4 o4Var6 = this.a;
                if (o4Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    o4Var6 = null;
                }
                contentsquareSwitchPreference.setChecked(o4Var6.b.b(dj.c.LOCAL_LOG_VISUALIZER_MODE, false));
                contentsquareSwitchPreference.setOnSwitchStateChangeListener(new u1(this, view));
            }
            o4 o4Var7 = this.a;
            if (o4Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var7 = null;
            }
            k0(view, o4Var7.b.b(dj.c.LOCAL_LOG_VISUALIZER_MODE, false));
            ViewGroup viewGroup = (ViewGroup) view.findViewById(uh.n.contentsquare_developer_category);
            o4 o4Var8 = this.a;
            if (o4Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                o4Var8 = null;
            }
            if (o4Var8.b.b(dj.c.DEVELOPER_MODE_ACTIVATION_STATE, false)) {
                ContentsquareSwitchPreference contentsquareSwitchPreference2 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_screengraph_optimization_preference);
                if (contentsquareSwitchPreference2 != null) {
                    o4 o4Var9 = this.a;
                    if (o4Var9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                        o4Var9 = null;
                    }
                    contentsquareSwitchPreference2.setChecked(o4Var9.b.b(dj.c.CLIENT_MODE_SCREENGRAPH_OPTIMIZATION_MODE, false));
                    contentsquareSwitchPreference2.setOnSwitchStateChangeListener(new q2(this));
                }
                ContentsquareSwitchPreference contentsquareSwitchPreference3 = (ContentsquareSwitchPreference) view.findViewById(uh.n.contentsquare_session_timeout_zero_seconds_preference);
                if (contentsquareSwitchPreference3 != null) {
                    o4 o4Var10 = this.a;
                    if (o4Var10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("settingsViewModel");
                    } else {
                        o4Var2 = o4Var10;
                    }
                    contentsquareSwitchPreference3.setChecked(o4Var2.b.b(dj.c.DEVELOPER_SESSION_TIMEOUT_TO_0, false));
                    contentsquareSwitchPreference3.setOnSwitchStateChangeListener(new t3(this));
                }
                t0(view);
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
            } else if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            m0(view);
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

    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View, com.contentsquare.android.analytics.internal.features.clientmode.ui.settings.components.ContentsquareTextPreference] */
    public final void p0(View view) {
        ?? r2 = (ContentsquareTextPreference) view.findViewById(uh.n.contentsquare_session_replay_link_copy_preference);
        if (r2 != 0) {
            pg.k.getClass();
            if (pg.l == null) {
                r2.setEnabled(false);
                r2.setSummaryVisible(false);
                r2.setTitle(uh.p.contentsquare_settings_replay_link_summary_disabled);
            } else {
                r2.setTitle(uh.p.contentsquare_settings_replay_link_title);
                r2.setSummary(uh.p.contentsquare_settings_replay_link_summary_enabled);
                r2.setSummaryVisible(true);
                r2.setOnClickListener(new View.OnClickListener() { // from class: ak.g3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        h3.o0(this.a, view2);
                    }
                });
            }
        }
    }

    public final void r0(View view) {
        ConstraintLayout constraintLayout = (ContentsquareTextPreference) view.findViewById(uh.n.contentsquare_send_debug_log_button);
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: ak.c3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    h3.q0(this.a, view2);
                }
            });
        }
    }

    public final void t0(View view) {
        Button button = (Button) view.findViewById(uh.n.contentsquare_sr_preferences);
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: ak.f3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    h3.s0(this.a, view2);
                }
            });
        }
    }
}
