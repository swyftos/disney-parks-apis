package uy;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.google.common.base.p;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import h.i;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rx.e;
import rx.j;
import ux.f;
import wu.n;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 K2\u00020\u00012\u00020\u0002:\u0002LMB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J;\u0010\u000e\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJC\u0010 \u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u001c\u001a\u00020\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001d2\u0010\b\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00072\b\b\u0002\u0010&\u001a\u00020\u0006¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0007H\u0016¢\u0006\u0004\b+\u0010\u0004J\r\u0010,\u001a\u00020\u0007¢\u0006\u0004\b,\u0010\u0004J\r\u0010-\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u0004J\u001d\u0010/\u001a\u00020\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00070\u001dH\u0004¢\u0006\u0004\b/\u00100J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0004J\u000f\u00101\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00106\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001e\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\"\u0010?\u001a\u0010\u0012\f\u0012\n >*\u0004\u0018\u00010=0=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001d\u0010F\u001a\u0004\u0018\u00010A8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0013\u0010J\u001a\u0004\u0018\u00010G8F¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006N"}, d2 = {"Luy/d;", "Landroidx/fragment/app/Fragment;", "Lux/b;", "<init>", "()V", "Lkotlin/Function1;", "", "", "callback", "", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "contentOverride", "", "header", "I2", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "D2", "(Landroid/graphics/drawable/Drawable;)V", "", "iconString", "E2", "(I)V", "Lwu/n;", "filter", "z2", "(Lwu/n;)Z", "locationValidatorHeader", "Lkotlin/Function0;", "onContinue", "onRollback", "u2", "(Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "showBackIcon", "F2", "(Z)V", "onPause", "onResume", "A2", "x2", "H2", "onBackPressed", "C2", "(Lkotlin/jvm/functions/Function0;)V", "f2", "()Z", "Luy/d$b;", "listener", "Luy/d$b;", "wasPaused", "Z", "locationValidatorCallback", "Lkotlin/jvm/functions/Function1;", "onBackPressedEvent", "Lkotlin/jvm/functions/Function0;", "Lg/b;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "locationValidatorResult", "Lg/b;", "Lux/f;", "oppActions$delegate", "Lkotlin/Lazy;", "t2", "()Lux/f;", "oppActions", "Lcom/disney/wdpro/aligator/c;", "s2", "()Lcom/disney/wdpro/aligator/c;", "navigator", "Companion", "b", "a", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
public abstract class d extends Fragment implements ux.b, TraceFieldInterface {
    public Trace _nr_trace;
    private b listener;
    private Function1<? super Boolean, Unit> locationValidatorCallback;
    private final g.b<Intent> locationValidatorResult;
    private Function0<Unit> onBackPressedEvent;

    /* JADX INFO: renamed from: oppActions$delegate, reason: from kotlin metadata */
    private final Lazy oppActions;
    private boolean wasPaused;
    private static final a Companion = new a(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Luy/d$a;", "", "<init>", "()V", "", "LOCATION_VALIDATOR_INVALID_RESULT", "I", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0005À\u0006\u0001"}, d2 = {"Luy/d$b;", "", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "opp-dine-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public interface b {
        com.disney.wdpro.aligator.c getNavigator();
    }

    public d() {
        g.b<Intent> bVarRegisterForActivityResult = registerForActivityResult(new i(), new g.a() { // from class: uy.a
            public final void a(Object obj) {
                d.y2(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationValidatorResult = bVarRegisterForActivityResult;
        this.oppActions = LazyKt.lazy(new Function0() { // from class: uy.b
            public final Object invoke() {
                return d.B2(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f B2(d dVar) {
        com.disney.wdpro.opp.dine.common.a.InterfaceC0011a activity = dVar.getActivity();
        com.disney.wdpro.opp.dine.common.a.InterfaceC0011a interfaceC0011a = activity instanceof com.disney.wdpro.opp.dine.common.a.InterfaceC0011a ? activity : null;
        if (interfaceC0011a != null) {
            return interfaceC0011a.F0();
        }
        return null;
    }

    private final void D2(Drawable drawable) {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.setNavigationDrawable(drawable);
        }
    }

    private final void E2(int iconString) {
        Context context = getContext();
        if (context != null) {
            D2(new c80.a(context, e.peptasia, iconString, 18.0f, (Integer) null, 16, (DefaultConstructorMarker) null));
        }
    }

    public static /* synthetic */ void G2(d dVar, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showDismissNavigation");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        dVar.F2(z);
    }

    private final void I2(Function1<? super Boolean, Unit> callback, List<ContentModel> contentOverride, String header) {
        this.locationValidatorCallback = callback;
        Context context = getContext();
        if (context != null) {
            this.locationValidatorResult.a(LocationValidatorActivity.Companion.a(context, new LocationValidatorParams((Coordinates) null, (List) null, contentOverride, 0, header, true, gv.c.LOCATION_SERVICES, (List) null, 0, false, false, 1931, (DefaultConstructorMarker) null)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v2(d dVar, List list, String str, Function0 function0, Function0 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleNearbyFilterSelected");
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        dVar.u2(list, str, function0, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w2(Function0 function0, Function0 function1, boolean z) {
        if (z) {
            function0.invoke();
        } else if (function1 != null) {
            function1.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public static final void y2(d dVar, ActivityResult activityResult) {
        gv.b bVar;
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            if (intentA == null) {
                bVar = gv.b.Dismiss;
            } else {
                int intExtra = intentA.getIntExtra("LOCATION_VALIDATION_RESULT", -1);
                bVar = intExtra != -1 ? gv.b.values()[intExtra] : gv.b.Dismiss;
                if (bVar == null) {
                    bVar = gv.b.Dismiss;
                }
            }
            Function1<? super Boolean, Unit> function1 = dVar.locationValidatorCallback;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(bVar == gv.b.LocationPermissionEnabled));
            }
        }
    }

    public void A2() {
    }

    protected final void C2(Function0<Unit> onBackPressed) {
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        this.onBackPressedEvent = onBackPressed;
    }

    public final void F2(boolean showBackIcon) {
        SnowballHeader snowballHeader;
        Toolbar toolbar;
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.showDismissNavigation();
        }
        int i = showBackIcon ? j.icon_previous : j.icon_close;
        int i2 = showBackIcon ? j.mobile_order_home_back : j.close_button;
        E2(i);
        f fVarT2 = t2();
        if (fVarT2 == null || (snowballHeader = fVarT2.getSnowballHeader()) == null || (toolbar = snowballHeader.getToolbar()) == null) {
            return;
        }
        toolbar.setNavigationContentDescription(i2);
    }

    public final void H2() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            k.showHeaderNoAnimation$default(kVar, false, 1, (Object) null);
        }
    }

    public void _nr_setTrace(Trace trace) {
        try {
            this._nr_trace = trace;
        } catch (Exception unused) {
        }
    }

    @Override // ux.b
    public boolean f2() {
        return this.onBackPressedEvent != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        p.F(context instanceof b, "activity must implement " + b.class.getName(), new Object[0]);
        this.listener = (b) context;
    }

    @Override // ux.b
    public void onBackPressed() {
        Function0<Unit> function0 = this.onBackPressedEvent;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public void onPause() {
        super.onPause();
        this.wasPaused = true;
    }

    public void onResume() {
        super.onResume();
        if (this.wasPaused) {
            A2();
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final com.disney.wdpro.aligator.c s2() {
        b bVar = this.listener;
        if (bVar != null) {
            return bVar.getNavigator();
        }
        return null;
    }

    public final f t2() {
        return (f) this.oppActions.getValue();
    }

    public final void u2(List<ContentModel> contentOverride, String locationValidatorHeader, final Function0<Unit> onContinue, final Function0<Unit> onRollback) {
        Intrinsics.checkNotNullParameter(contentOverride, "contentOverride");
        Intrinsics.checkNotNullParameter(locationValidatorHeader, "locationValidatorHeader");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        I2(new Function1() { // from class: uy.c
            public final Object invoke(Object obj) {
                return d.w2(onContinue, onRollback, ((Boolean) obj).booleanValue());
            }
        }, contentOverride, locationValidatorHeader);
    }

    public final void x2() {
        k activity = getActivity();
        k kVar = activity instanceof k ? activity : null;
        if (kVar != null) {
            kVar.hideHeaderNoAnimation();
        }
    }

    public final boolean z2(n filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return mv.c.e(getContext()) && Intrinsics.areEqual(filter.d(), az.a.NEAR_BY.getId()) && !filter.c();
    }
}
