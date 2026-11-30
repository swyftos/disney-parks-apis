package com.disney.wdpro.support.ftue;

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
import androidx.lifecycle.s0;
import com.disney.wdpro.facility.feature.permissions.model.GradientDirection;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.facility.flex.e0;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.y;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 k*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002lmB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ9\u0010#\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0010\u0010\"\u001a\f0!R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0004¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010P\u001a\b\u0012\u0004\u0012\u00020%0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR.\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b^\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR.\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\ba\u0010Q\u001a\u0004\bb\u0010S\"\u0004\bc\u0010UR(\u0010d\u001a\b\u0012\u0004\u0012\u00020\f0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010Q\u001a\u0004\be\u0010S\"\u0004\bf\u0010UR\u0014\u0010j\u001a\u00020g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006n"}, d2 = {"Lcom/disney/wdpro/support/ftue/v;", "Lcom/disney/wdpro/support/ftue/y;", "T", "Lcom/disney/wdpro/commons/viewmodels/b;", "Lcom/disney/wdpro/support/permissions/a;", "Ljm/a;", "Lcom/disney/wdpro/support/permissions/l;", "Ljm/b;", "Ljm/e;", "Ljm/c;", "<init>", "()V", "", "url", "", "navigateDeepLink", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/widget/TextView;", "button", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "Lcom/disney/wdpro/support/ftue/v$a;", "style", "y0", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/ftue/a;ZLcom/disney/wdpro/support/ftue/v$a;)V", "Landroid/content/Intent;", "g0", "()Landroid/content/Intent;", "observeLiveData", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Landroid/graphics/drawable/GradientDrawable;", "j0", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;)Landroid/graphics/drawable/GradientDrawable;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "isDeniedPermanently", "h0", "(Lcom/disney/wdpro/support/dashboard/CTA;Z)V", "dismiss", "onResume", "onStop", "getAnalyticsPageName", "()Ljava/lang/String;", "o0", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/ftue/e;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/e;", "m0", "()Lcom/disney/wdpro/support/ftue/e;", "setFtueActionHelper", "(Lcom/disney/wdpro/support/ftue/e;)V", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/a0;", "n0", "()Lcom/disney/wdpro/support/permissions/a0;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/a0;)V", "Lk70/g;", "launcherRegistration", "Lk70/g;", "getLauncherRegistration", "()Lk70/g;", "setLauncherRegistration", "(Lk70/g;)V", "Lg/c;", "bluetoothServiceLauncher", "Lg/c;", "L", "()Lg/c;", "B0", "(Lg/c;)V", "", "bluetoothPermissionLauncher", "E", "A0", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "D0", "locationPermissionLauncher", "getLocationPermissionLauncher", "C0", "permissionLauncher", "getPermissionLauncher", "setPermissionLauncher", "notificationsPermissionLauncher", "D", "E0", "Lcom/disney/wdpro/support/ftue/c0;", "l0", "()Lcom/disney/wdpro/support/ftue/c0;", "animator", "Companion", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFtueFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FtueFragment.kt\ncom/disney/wdpro/support/ftue/FtueFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n1869#2,2:304\n*S KotlinDebug\n*F\n+ 1 FtueFragment.kt\ncom/disney/wdpro/support/ftue/FtueFragment\n*L\n99#1:304,2\n*E\n"})
public abstract class v<T extends y> extends com.disney.wdpro.commons.viewmodels.b<T> implements com.disney.wdpro.support.permissions.a, jm.a, com.disney.wdpro.support.permissions.l, jm.b, jm.e, jm.c {

    @NotNull
    public static final String LOCATION_ACTION = "location";
    public g.c<String[]> bluetoothPermissionLauncher;
    public g.c<Intent> bluetoothServiceLauncher;

    @Inject
    public com.disney.wdpro.support.ftue.e ftueActionHelper;

    @Inject
    @Named("launcherRegistration")
    public k70.g launcherRegistration;
    public g.c<String[]> locationPermissionLauncher;
    public g.c<IntentSenderRequest> locationServiceLauncher;
    public g.c<String> notificationsPermissionLauncher;
    public g.c<String[]> permissionLauncher;

    @Inject
    public com.disney.wdpro.support.permissions.a0 permissionsUtil;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/support/ftue/v$a;", "", "", "withCheckbox", "<init>", "(Lcom/disney/wdpro/support/ftue/v;Ljava/lang/Integer;)V", "Landroid/widget/TextView;", "button", "Lcom/disney/wdpro/support/ftue/a;", "action", "", "isComplete", "", "a", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/ftue/a;Z)V", "Ljava/lang/Integer;", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a {

        @Nullable
        private final Integer withCheckbox;

        public a(Integer num) {
            this.withCheckbox = num;
        }

        public final void a(@NotNull TextView button, @NotNull ActionModel action, boolean isComplete) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            if (isComplete) {
                d0.f(button, action.getActionComplete().getText());
                if (this.withCheckbox != null) {
                    button.setEnabled(false);
                    button.setCompoundDrawablesWithIntrinsicBounds(this.withCheckbox.intValue(), 0, 0, 0);
                    button.setCompoundDrawablePadding(e0.d(10.0f, button.getContext()));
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

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/support/ftue/v$d", "Landroidx/activity/o0;", "", "handleOnBackPressed", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends o0 {
        final /* synthetic */ v<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(v<T> vVar) {
            super(true);
            this.this$0 = vVar;
        }

        public void handleOnBackPressed() {
            v.f0(this.this$0).onBackPressed();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class e implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        e(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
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

    public static final /* synthetic */ y f0(v vVar) {
        return (y) vVar.getViewModel();
    }

    public static /* synthetic */ void i0(v vVar, CTA cta, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callAction");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        vVar.h0(cta, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(v vVar) {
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

    private final void navigateDeepLink(String url) {
        if (Patterns.WEB_URL.matcher(url).matches()) {
            ((com.disney.wdpro.commons.f) this).childNavigator.t(Uri.parse(url)).l().navigate();
            return;
        }
        com.disney.wdpro.aligator.c cVar = ((com.disney.wdpro.commons.f) this).childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        cVar.t(com.disney.wdpro.commons.deeplink.o0.a(contextRequireContext, url)).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(v vVar, Boolean bool) {
        vVar.n0().m();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(v vVar, String str) {
        Intrinsics.checkNotNull(str);
        vVar.navigateDeepLink(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(v vVar, Integer num) {
        androidx.fragment.app.r rVarRequireActivity = vVar.requireActivity();
        Intrinsics.checkNotNull(num);
        rVarRequireActivity.setResult(num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(v vVar, Boolean bool) {
        androidx.fragment.app.r activity = vVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(v vVar, Boolean bool) {
        vVar.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(v vVar, Boolean bool) {
        vVar.startActivity(vVar.g0());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v0(v vVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), Boolean.valueOf(vVar.shouldShowRequestPermissionRationale((String) entry.getKey())));
        }
        return ((y) vVar.getViewModel()).G(map, linkedHashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean w0(Function1 function1, boolean z) {
        return ((Boolean) function1.invoke(MapsKt.mapOf(TuplesKt.to(jm.f.NOTIFICATIONS.getPermissionName(), Boolean.valueOf(z))))).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(Function1 function1, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        function1.invoke(map);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(v vVar) {
        ((y) vVar.getViewModel()).s();
        return Unit.INSTANCE;
    }

    public void A0(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothPermissionLauncher = cVar;
    }

    public void B0(@NotNull g.c<Intent> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothServiceLauncher = cVar;
    }

    public void C0(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationPermissionLauncher = cVar;
    }

    @NotNull
    public g.c<String> D() {
        g.c<String> cVar = this.notificationsPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

    public void D0(@NotNull g.c<IntentSenderRequest> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationServiceLauncher = cVar;
    }

    @NotNull
    public g.c<String[]> E() {
        g.c<String[]> cVar = this.bluetoothPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    public void E0(@NotNull g.c<String> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.notificationsPermissionLauncher = cVar;
    }

    @Override // com.disney.wdpro.support.permissions.a
    @NotNull
    public g.c<Intent> L() {
        g.c<Intent> cVar = this.bluetoothServiceLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothServiceLauncher");
        return null;
    }

    @NotNull
    public /* bridge */ Context asContext() {
        return super.asContext();
    }

    protected final void dismiss() {
        View view = getView();
        if (view != null) {
            l0().d(view, new Function0() { // from class: com.disney.wdpro.support.ftue.l
                public final Object invoke() {
                    return v.k0(this.a);
                }
            });
        }
    }

    @NotNull
    protected Intent g0() {
        Intent intent = new Intent(getContext(), (Class<?>) FtueActivity.class);
        intent.setAction(FtueActivity.ACTION_START_STEP_BY_STEP);
        intent.putExtra("feature", ((y) getViewModel()).v().getId());
        return intent;
    }

    @NotNull
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @NotNull
    public final k70.g getLauncherRegistration() {
        k70.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    @NotNull
    public g.c<String[]> getLocationPermissionLauncher() {
        g.c<String[]> cVar = this.locationPermissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    @Override // com.disney.wdpro.support.permissions.l
    @NotNull
    public g.c<IntentSenderRequest> getLocationServiceLauncher() {
        g.c<IntentSenderRequest> cVar = this.locationServiceLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    @NotNull
    public g.c<String[]> getPermissionLauncher() {
        g.c<String[]> cVar = this.permissionLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionLauncher");
        return null;
    }

    public void h0(@NotNull CTA cta, boolean isDeniedPermanently) {
        boolean zA;
        Intrinsics.checkNotNullParameter(cta, "cta");
        if (cta.getAction() instanceof Action.DeepLink) {
            if (Intrinsics.areEqual(((y) getViewModel()).y().getValue(), Boolean.TRUE) && o0(((Action.DeepLink) cta.getAction()).getUrl())) {
                startActivity(g0());
                return;
            }
            try {
                zA = m0().a(((Action.DeepLink) cta.getAction()).getUrl(), this, isDeniedPermanently);
            } catch (IllegalStateException unused) {
                startActivity(g0());
                ((Action.DeepLink) cta.getAction()).getUrl();
                zA = true;
            }
            if (!zA) {
                if (((Action.DeepLink) cta.getAction()).getUrl().length() > 0) {
                    navigateDeepLink(((Action.DeepLink) cta.getAction()).getUrl());
                }
            }
        }
        ((y) getViewModel()).I(cta.getDynamicAnalytics());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    protected final GradientDrawable j0(@NotNull GradientModel gradient) throws NoWhenBranchMatchedException {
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

    @NotNull
    public abstract c0 l0();

    @NotNull
    public final com.disney.wdpro.support.ftue.e m0() {
        com.disney.wdpro.support.ftue.e eVar = this.ftueActionHelper;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueActionHelper");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.a0 n0() {
        com.disney.wdpro.support.permissions.a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public final boolean o0(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String lowerCase = url.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default(lowerCase, "location", false, 2, (Object) null);
    }

    protected void observeLiveData() {
        ((y) getViewModel()).w().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.o
            public final Object invoke(Object obj) {
                return v.p0(this.a, (Boolean) obj);
            }
        }));
        ((y) getViewModel()).z().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.p
            public final Object invoke(Object obj) {
                return v.q0(this.a, (String) obj);
            }
        }));
        ((y) getViewModel()).C().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.q
            public final Object invoke(Object obj) {
                return v.r0(this.a, (Integer) obj);
            }
        }));
        ((y) getViewModel()).u().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.r
            public final Object invoke(Object obj) {
                return v.s0(this.a, (Boolean) obj);
            }
        }));
        ((y) getViewModel()).x().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.s
            public final Object invoke(Object obj) {
                return v.t0(this.a, (Boolean) obj);
            }
        }));
        ((y) getViewModel()).A().observe(getViewLifecycleOwner(), new e(new Function1() { // from class: com.disney.wdpro.support.ftue.t
            public final Object invoke(Object obj) {
                return v.u0(this.a, (Boolean) obj);
            }
        }));
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super/*androidx.fragment.app.Fragment*/.onActivityCreated(savedInstanceState);
        requireActivity().setResult(0);
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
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
        ((y) getViewModel()).onResume();
    }

    public void onStart() {
        super/*com.disney.wdpro.commons.f*/.onStart();
        final Function1<? super Map<String, Boolean>, Boolean> function1 = new Function1() { // from class: com.disney.wdpro.support.ftue.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.v0(this.a, (Map) obj));
            }
        };
        k70.g launcherRegistration = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        B0(k70.g.j(launcherRegistration, this, viewLifecycleOwner, requireActivity().getActivityResultRegistry(), null, 8, null));
        k70.g launcherRegistration2 = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        A0(launcherRegistration2.g(this, viewLifecycleOwner2, requireActivity().getActivityResultRegistry(), function1));
        k70.g launcherRegistration3 = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        D0(k70.g.o(launcherRegistration3, this, viewLifecycleOwner3, requireActivity().getActivityResultRegistry(), null, 8, null));
        k70.g launcherRegistration4 = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C0(launcherRegistration4.l(this, viewLifecycleOwner4, requireActivity().getActivityResultRegistry(), function1));
        k70.g launcherRegistration5 = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        E0(launcherRegistration5.q(this, viewLifecycleOwner5, requireActivity().getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.support.ftue.m
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v.w0(function1, ((Boolean) obj).booleanValue()));
            }
        }));
        k70.g launcherRegistration6 = getLauncherRegistration();
        androidx.lifecycle.e0 viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        setPermissionLauncher(launcherRegistration6.s(viewLifecycleOwner6, requireActivity().getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.support.ftue.n
            public final Object invoke(Object obj) {
                return v.x0(function1, (Map) obj);
            }
        }));
    }

    public void onStop() {
        super/*com.disney.wdpro.commons.f*/.onStop();
        E().c();
        L().c();
        getLocationPermissionLauncher().c();
        getLocationServiceLauncher().c();
        D().c();
        getPermissionLauncher().c();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super/*androidx.fragment.app.Fragment*/.onViewCreated(view, savedInstanceState);
        observeLiveData();
    }

    public void setPermissionLauncher(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.permissionLauncher = cVar;
    }

    protected final void y0(@NotNull TextView button, @NotNull ActionModel action, boolean isComplete, @NotNull v<T>.a style) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(style, "style");
        style.a(button, action, isComplete);
        if (isComplete) {
            l0().a(button, new Function0() { // from class: com.disney.wdpro.support.ftue.u
                public final Object invoke() {
                    return v.z0(this.a);
                }
            });
        }
    }
}
