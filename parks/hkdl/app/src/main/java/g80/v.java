package g80;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import androidx.activity.o0;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.t0;
import androidx.lifecycle.e0;
import androidx.lifecycle.s0;
import com.disney.wdpro.commons.deeplink.g0;
import com.disney.wdpro.facility.feature.permissions.model.GradientDirection;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.service.business.UserApiClientImpl;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueActivity;
import g80.y;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 k*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002lmB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ9\u0010#\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0010\u0010\"\u001a\f0!R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0004¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010P\u001a\b\u0012\u0004\u0012\u00020%0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR.\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b^\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR.\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\ba\u0010Q\u001a\u0004\bb\u0010S\"\u0004\bc\u0010UR(\u0010d\u001a\b\u0012\u0004\u0012\u00020\f0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010Q\u001a\u0004\be\u0010S\"\u0004\bf\u0010UR\u0014\u0010j\u001a\u00020g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006n"}, d2 = {"Lg80/v;", "Lg80/y;", "T", "Lcp/b;", "Lq80/a;", "Lwo/a;", "Lq80/l;", "Lwo/b;", "Lwo/e;", "Lwo/c;", "<init>", "()V", "", "url", "", "P2", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/widget/TextView;", "button", "Lg80/a;", "action", "", "isComplete", "Lg80/v$a;", "style", "a3", "(Landroid/widget/TextView;Lg80/a;ZLg80/v$a;)V", "Landroid/content/Intent;", "F2", "()Landroid/content/Intent;", "Q2", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Landroid/graphics/drawable/GradientDrawable;", "I2", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;)Landroid/graphics/drawable/GradientDrawable;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "isDeniedPermanently", "G2", "(Lcom/disney/wdpro/support/dashboard/CTA;Z)V", "dismiss", "onResume", "onStop", "getAnalyticsPageName", "()Ljava/lang/String;", "O2", "(Ljava/lang/String;)Z", "Lg80/e;", "ftueActionHelper", "Lg80/e;", "L2", "()Lg80/e;", "setFtueActionHelper", "(Lg80/e;)V", "Lq80/a0;", "permissionsUtil", "Lq80/a0;", "N2", "()Lq80/a0;", "setPermissionsUtil", "(Lq80/a0;)V", "Ln70/g;", "launcherRegistration", "Ln70/g;", "M2", "()Ln70/g;", "setLauncherRegistration", "(Ln70/g;)V", "Lg/b;", "bluetoothServiceLauncher", "Lg/b;", "b2", "()Lg/b;", "d3", "(Lg/b;)V", "", "bluetoothPermissionLauncher", "o1", "c3", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "f3", "locationPermissionLauncher", "getLocationPermissionLauncher", "e3", "permissionLauncher", "d2", "h3", "notificationsPermissionLauncher", "b1", "g3", "Lg80/c0;", "K2", "()Lg80/c0;", "animator", "Companion", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFtueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FtueFragment.kt\ncom/disney/wdpro/support/ftue/FtueFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n1869#2,2:304\n*S KotlinDebug\n*F\n+ 1 FtueFragment.kt\ncom/disney/wdpro/support/ftue/FtueFragment\n*L\n99#1:304,2\n*E\n"})
public abstract class v<T extends y> extends cp.b<T> implements wo.a, wo.a, wo.l, wo.b, wo.e, wo.c {
    public g.b<String[]> bluetoothPermissionLauncher;
    public g.b<Intent> bluetoothServiceLauncher;

    @Inject
    public g80.e ftueActionHelper;

    @Inject
    @Named("launcherRegistration")
    public n70.g launcherRegistration;
    public g.b<String[]> locationPermissionLauncher;
    public g.b<IntentSenderRequest> locationServiceLauncher;
    public g.b<String> notificationsPermissionLauncher;
    public g.b<String[]> permissionLauncher;

    @Inject
    public wo.a0 permissionsUtil;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lg80/v$a;", "", "", "withCheckbox", "<init>", "(Lg80/v;Ljava/lang/Integer;)V", "Landroid/widget/TextView;", "button", "Lg80/a;", "action", "", "isComplete", "", "a", "(Landroid/widget/TextView;Lg80/a;Z)V", "Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a {
        private final Integer withCheckbox;

        public a(Integer num) {
            this.withCheckbox = num;
        }

        public final void a(TextView button, ActionModel action, boolean isComplete) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            if (isComplete) {
                d0.f(button, action.getActionComplete().getText());
                if (this.withCheckbox != null) {
                    button.setEnabled(false);
                    button.setCompoundDrawablesWithIntrinsicBounds(this.withCheckbox.intValue(), 0, 0, 0);
                    button.setCompoundDrawablePadding(v80.b0.d(10.0f, button.getContext()));
                    return;
                }
                return;
            }
            d0.f(button, action.getActionIncomplete().getText());
            if (this.withCheckbox != null) {
                button.setEnabled(true);
                button.getBackground().setColorFilter(null);
                button.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }

        public /* synthetic */ a(v vVar, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientDirection.values().length];
            try {
                iArr[GradientDirection.TOP_TO_BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GradientDirection.LEFT_TO_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"g80/v$d", "Landroidx/activity/o0;", "", "handleOnBackPressed", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends o0 {
        final /* synthetic */ v<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v<T> vVar) {
            super(true);
            this.this$0 = vVar;
        }

        public void handleOnBackPressed() {
            v.E2(this.this$0).onBackPressed();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    public static final /* synthetic */ y E2(v vVar) {
        return (y) vVar.q2();
    }

    public static /* synthetic */ void H2(v vVar, CTA cta, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callAction");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        vVar.G2(cta, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J2(v vVar) {
        androidx.fragment.app.r activity = vVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        androidx.fragment.app.r activity2 = vVar.getActivity();
        if (activity2 != null) {
            activity2.overridePendingTransition(0, 0);
        }
        return Unit.INSTANCE;
    }

    private final void P2(String url) {
        if (Patterns.WEB_URL.matcher(url).matches()) {
            ((com.disney.wdpro.commons.f) this).childNavigator.t(Uri.parse(url)).l().navigate();
            return;
        }
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cVar.t(g0.a(contextRequireContext, url)).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R2(v vVar, Boolean bool) {
        vVar.N2().m();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(v vVar, String str) {
        Intrinsics.checkNotNull(str);
        vVar.P2(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(v vVar, Integer num) {
        androidx.fragment.app.r rVarRequireActivity = vVar.requireActivity();
        Intrinsics.checkNotNull(num);
        rVarRequireActivity.setResult(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(v vVar, Boolean bool) {
        androidx.fragment.app.r activity = vVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V2(v vVar, Boolean bool) {
        vVar.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(v vVar, Boolean bool) {
        vVar.startActivity(vVar.F2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X2(v vVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(vVar.shouldShowRequestPermissionRationale((String) entry.getKey())));
        }
        return ((y) vVar.q2()).U(map, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y2(Function1 function1, boolean z) {
        return ((Boolean) function1.invoke(MapsKt.mapOf(TuplesKt.to(wo.f.NOTIFICATIONS.getPermissionName(), Boolean.valueOf(z))))).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z2(Function1 function1, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        function1.invoke(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b3(v vVar) {
        ((y) vVar.q2()).F();
        return Unit.INSTANCE;
    }

    protected Intent F2() {
        Intent intent = new Intent(getContext(), (Class<?>) FtueActivity.class);
        intent.setAction("ftue_step_by_step");
        intent.putExtra(UserApiClientImpl.PARAM_EPC_FEATURE_KEY, ((y) q2()).J().getId());
        return intent;
    }

    public void G2(CTA cta, boolean isDeniedPermanently) {
        boolean zA;
        Intrinsics.checkNotNullParameter(cta, "cta");
        if (cta.getAction() instanceof Action.DeepLink) {
            if (Intrinsics.areEqual(((y) q2()).M().getValue(), Boolean.TRUE) && O2(((Action.DeepLink) cta.getAction()).getUrl())) {
                startActivity(F2());
                return;
            }
            try {
                zA = L2().a(((Action.DeepLink) cta.getAction()).getUrl(), this, isDeniedPermanently);
            } catch (IllegalStateException unused) {
                startActivity(F2());
                ((Action.DeepLink) cta.getAction()).getUrl();
                zA = true;
            }
            if (!zA) {
                if (((Action.DeepLink) cta.getAction()).getUrl().length() > 0) {
                    P2(((Action.DeepLink) cta.getAction()).getUrl());
                }
            }
        }
        ((y) q2()).Y(cta.getDynamicAnalytics());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    protected final GradientDrawable I2(GradientModel gradient) throws NoWhenBranchMatchedException {
        GradientDrawable.Orientation orientation;
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        GradientDirection direction = gradient.getDirection();
        int i = direction == null ? -1 : c.$EnumSwitchMapping$0[direction.ordinal()];
        if (i == 1) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        }
        return new GradientDrawable(orientation, new int[]{Color.parseColor(gradient.getStartColor()), Color.parseColor(gradient.getEndColor())});
    }

    public abstract c0 K2();

    public final g80.e L2() {
        g80.e eVar = this.ftueActionHelper;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueActionHelper");
        return null;
    }

    public final n70.g M2() {
        n70.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    public final wo.a0 N2() {
        wo.a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public final boolean O2(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String lowerCase = url.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default(lowerCase, "location", false, 2, (Object) null);
    }

    protected void Q2() {
        ((y) q2()).K().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.o
            public final Object invoke(Object obj) {
                return v.R2(this.a, (Boolean) obj);
            }
        }));
        ((y) q2()).N().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.p
            public final Object invoke(Object obj) {
                return v.S2(this.a, (String) obj);
            }
        }));
        ((y) q2()).Q().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.q
            public final Object invoke(Object obj) {
                return v.T2(this.a, (Integer) obj);
            }
        }));
        ((y) q2()).I().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.r
            public final Object invoke(Object obj) {
                return v.U2(this.a, (Boolean) obj);
            }
        }));
        ((y) q2()).L().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.s
            public final Object invoke(Object obj) {
                return v.V2(this.a, (Boolean) obj);
            }
        }));
        ((y) q2()).O().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: g80.t
            public final Object invoke(Object obj) {
                return v.W2(this.a, (Boolean) obj);
            }
        }));
    }

    protected final void a3(TextView button, ActionModel action, boolean isComplete, v<T>.a style) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(style, "style");
        style.a(button, action, isComplete);
        if (isComplete) {
            K2().a(button, new Function0() { // from class: g80.u
                public final Object invoke() {
                    return v.b3(this.a);
                }
            });
        }
    }

    public /* bridge */ Context asContext() {
        return super.asContext();
    }

    public g.b<String> b1() {
        g.b<String> bVar = this.notificationsPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

    @Override // wo.a
    public g.b<Intent> b2() {
        g.b<Intent> bVar = this.bluetoothServiceLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothServiceLauncher");
        return null;
    }

    public void c3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.bluetoothPermissionLauncher = bVar;
    }

    public g.b<String[]> d2() {
        g.b<String[]> bVar = this.permissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionLauncher");
        return null;
    }

    public void d3(g.b<Intent> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.bluetoothServiceLauncher = bVar;
    }

    protected final void dismiss() {
        View view = getView();
        if (view != null) {
            K2().d(view, new Function0() { // from class: g80.l
                public final Object invoke() {
                    return v.J2(this.a);
                }
            });
        }
    }

    public void e3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationPermissionLauncher = bVar;
    }

    public void f3(g.b<IntentSenderRequest> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationServiceLauncher = bVar;
    }

    public void g3(g.b<String> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.notificationsPermissionLauncher = bVar;
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }

    public g.b<String[]> getLocationPermissionLauncher() {
        g.b<String[]> bVar = this.locationPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    @Override // wo.l
    public g.b<IntentSenderRequest> getLocationServiceLauncher() {
        g.b<IntentSenderRequest> bVar = this.locationServiceLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public void h3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.permissionLauncher = bVar;
    }

    public g.b<String[]> o1() {
        g.b<String[]> bVar = this.bluetoothPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        requireActivity().setResult(0);
    }

    public void onCreate(Bundle savedInstanceState) {
        t0 onBackPressedDispatcher;
        super/*com.disney.wdpro.commons.f*/.onCreate(savedInstanceState);
        androidx.fragment.app.r activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.g(this, new d(this));
    }

    public void onResume() {
        super/*com.disney.wdpro.commons.f*/.onResume();
        ((y) q2()).V();
    }

    public void onStart() {
        super/*com.disney.wdpro.commons.f*/.onStart();
        final Function1<? super Map<String, Boolean>, Boolean> function1 = new Function1() { // from class: g80.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.X2(this.a, (Map) obj));
            }
        };
        n70.g gVarM2 = M2();
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        d3(n70.g.j(gVarM2, this, viewLifecycleOwner, requireActivity().getActivityResultRegistry(), null, 8, null));
        n70.g gVarM3 = M2();
        e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        c3(gVarM3.g(this, viewLifecycleOwner2, requireActivity().getActivityResultRegistry(), function1));
        n70.g gVarM4 = M2();
        e0 viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        f3(n70.g.o(gVarM4, this, viewLifecycleOwner3, requireActivity().getActivityResultRegistry(), null, 8, null));
        n70.g gVarM5 = M2();
        e0 viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        e3(gVarM5.l(this, viewLifecycleOwner4, requireActivity().getActivityResultRegistry(), function1));
        n70.g gVarM6 = M2();
        e0 viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        g3(gVarM6.q(this, viewLifecycleOwner5, requireActivity().getActivityResultRegistry(), new Function1() { // from class: g80.m
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.Y2(function1, ((Boolean) obj).booleanValue()));
            }
        }));
        n70.g gVarM7 = M2();
        e0 viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        h3(gVarM7.s(viewLifecycleOwner6, requireActivity().getActivityResultRegistry(), new Function1() { // from class: g80.n
            public final Object invoke(Object obj) {
                return v.Z2(function1, (Map) obj);
            }
        }));
    }

    public void onStop() {
        super/*com.disney.wdpro.commons.f*/.onStop();
        o1().c();
        b2().c();
        getLocationPermissionLauncher().c();
        getLocationServiceLauncher().c();
        b1().c();
        d2().c();
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        Q2();
    }
}
