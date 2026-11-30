package com.disney.wdpro.fnb.commons.geolocation;

import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.monitor.m;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.squareup.otto.Subscribe;
import dv.d;
import dv.f;
import fv.j;
import h.g;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import mv.i;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000Ç\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001y\b\u0007\u0018\u0000 \u0083\u00012\u00020\u0001:\u0002\u0084\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ#\u0010!\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001bJ\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b+\u0010\u001bJ\u0017\u0010,\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010\u001bJ7\u00102\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b5\u00106J#\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u0002042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010>\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J+\u0010F\u001a\u00020.2\u0006\u0010A\u001a\u00020@2\b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0003J\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020DH\u0016¢\u0006\u0004\bL\u0010IJ\u0019\u0010M\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010IJ\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0003J\u0019\u0010O\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bO\u0010IJ\u0017\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020TH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020WH\u0007¢\u0006\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u0018\u0010b\u001a\u0004\u0018\u00010a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010e\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020g8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010iR\u0016\u0010j\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0016\u0010l\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010n\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u0016\u0010o\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010mR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010mR.\u0010w\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004 v*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010u0u0t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u0014\u0010z\u001a\u00020y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R+\u0010}\u001a\b\u0012\u0004\u0012\u00020d0|8\u0006@\u0006X\u0087.¢\u0006\u0015\n\u0004\b}\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0006\b\u0081\u0001\u0010\u0082\u0001¨\u0006\u0085\u0001"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/a;", "Lpu/a;", "<init>", "()V", "", "header", "", "g3", "(Ljava/lang/String;)V", "R2", "initViewModel", "b3", "", "dispatchPreciseLocationOnly", "H2", "(Z)V", "T2", "Lcom/disney/wdpro/fnb/commons/geolocation/b$a;", "event", "J2", "(Lcom/disney/wdpro/fnb/commons/geolocation/b$a;)V", "f3", "S2", "A2", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "E2", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "k3", "M2", "K2", "", "distanceToCoordinates", "N2", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;Ljava/lang/Float;)V", "contentModel", "a3", "l3", "Y2", "c3", "X2", "B2", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "P2", "Z2", "contentDescription", "Landroid/view/View;", "accessibilityView", "containerView", "cta", "d3", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "Lgv/b;", "C2", "(Lcom/disney/wdpro/fnb/commons/geolocation/b$a;)Lgv/b;", UXProxyConstants.Telemetry.RESULT_KEY, "i3", "(Lgv/b;Ljava/lang/Float;)V", "Landroid/location/Location;", "location", "", "throwable", "W2", "(Landroid/location/Location;Ljava/lang/Throwable;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "onViewStateRestored", "onDestroyView", "onActivityCreated", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/commons/monitor/m$d;", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "Lcom/disney/wdpro/commons/monitor/m$c;", "onLocationUnchanged", "(Lcom/disney/wdpro/commons/monitor/m$c;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", UXProxyConstants.FlowControl.PARAMS_KEY, "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Lcom/disney/wdpro/fnb/commons/geolocation/b;", "viewModel", "Lcom/disney/wdpro/fnb/commons/geolocation/b;", "Ldv/f;", "binding", "Ldv/f;", "locationResult", "Lgv/b;", "settingsAppOpened", "Z", "displayHeader", "loadingInvisible", "Lfv/j;", LightboxActivity.PAGE_EXTRA, "Lfv/j;", "permissionRequestForPreciseLocation", "Lg/b;", "", "kotlin.jvm.PlatformType", "locationPermissionRequest", "Lg/b;", "com/disney/wdpro/fnb/commons/geolocation/a$b", "locationUpdatesTimeout", "Lcom/disney/wdpro/fnb/commons/geolocation/a$b;", "Lpu/i;", "viewModelFactory", "Lpu/i;", "D2", "()Lpu/i;", "setViewModelFactory", "(Lpu/i;)V", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends pu.a {
    private f binding;
    private boolean displayHeader;
    private boolean loadingInvisible;

    @Inject
    public l locationMonitor;
    private final g.b<String[]> locationPermissionRequest;
    private final b locationUpdatesTimeout;
    private LocationValidatorParams params;
    private boolean permissionRequestForPreciseLocation;
    private boolean settingsAppOpened;
    private com.disney.wdpro.fnb.commons.geolocation.b viewModel;
    public static final int $stable = 8;
    private static final String[] LOCATION_PERMISSIONS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    private static final String[] LOCATION_PERMISSIONS_BACKGROUND_ACCESS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};
    private gv.b locationResult = gv.b.Dismiss;
    private j page = j.UNKNOWN;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/fnb/commons/geolocation/a$b", "Landroid/os/CountDownTimer;", "", "tick", "", "onTick", "(J)V", "onFinish", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends CountDownTimer {
        b() {
            super(5000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            com.disney.wdpro.fnb.commons.geolocation.b bVar = a.this.viewModel;
            com.disney.wdpro.fnb.commons.geolocation.b bVar2 = null;
            if (bVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            }
            bVar.P(new Throwable());
            Location locationB = a.this.getLocationMonitor().b(true);
            if (locationB != null) {
                com.disney.wdpro.fnb.commons.geolocation.b bVar3 = a.this.viewModel;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    bVar3 = null;
                }
                bVar3.N(new Throwable());
                com.disney.wdpro.fnb.commons.geolocation.b bVar4 = a.this.viewModel;
                if (bVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bVar2 = bVar4;
                }
                bVar2.K(locationB);
                return;
            }
            com.disney.wdpro.fnb.commons.geolocation.b bVar5 = a.this.viewModel;
            if (bVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar5 = null;
            }
            bVar5.S(new Throwable());
            com.disney.wdpro.fnb.commons.geolocation.b bVar6 = a.this.viewModel;
            if (bVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                bVar2 = bVar6;
            }
            bVar2.E();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long tick) {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class c implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        c(Function1 function1) {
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

    public a() {
        g.b<String[]> bVarRegisterForActivityResult = registerForActivityResult(new g(), new g.a() { // from class: fv.b
            public final void a(Object obj) {
                com.disney.wdpro.fnb.commons.geolocation.a.V2(this.a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(bVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationPermissionRequest = bVarRegisterForActivityResult;
        this.locationUpdatesTimeout = new b();
    }

    private final void A2(com.disney.wdpro.fnb.commons.geolocation.b.a event) {
        if (!this.loadingInvisible || (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.f) || (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.h)) {
            return;
        }
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        fVar.locationValidatorFragmentContainer.setBackgroundColor(-1);
    }

    private final ContentModel B2() {
        String string;
        String string2;
        String string3;
        Context context = getContext();
        String str = (context == null || (string3 = context.getString(pu.f.android_fnb_commons_location_open_settings)) == null) ? "" : string3;
        Context context2 = getContext();
        String str2 = (context2 == null || (string2 = context2.getString(pu.f.android_fnb_commons_location_positive_button)) == null) ? "" : string2;
        Context context3 = getContext();
        return new ContentModel(null, "", str, str2, (context3 == null || (string = context3.getString(pu.f.android_fnb_commons_location_negative_button)) == null) ? "" : string, gv.a.APP_SETTINGS_DIALOG, 1, null);
    }

    private final gv.b C2(com.disney.wdpro.fnb.commons.geolocation.b.a event) {
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.e) {
            return gv.b.InRange;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.m) {
            return gv.b.TooFar;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.l) {
            return gv.b.PreciseLocationEnabled;
        }
        if (!(event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.g) && !(event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.C0053b)) {
            return event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.c ? gv.b.LocationPermissionEnabled : gv.b.Dismiss;
        }
        return gv.b.LocationPermissionDisabled;
    }

    private final void E2(ContentModel overrideContent) {
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        ViewExtKt.g(fVar.locationServicesDisabledLayout.locationServicesDisableContainer);
        if (overrideContent == null) {
            overrideContent = B2();
        }
        i.INSTANCE.e(getContext(), overrideContent.getHeader(), overrideContent.getSubHeader(), overrideContent.getPrimaryButton(), new Function0() { // from class: fv.d
            public final Object invoke() {
                return com.disney.wdpro.fnb.commons.geolocation.a.F2(this.a);
            }
        }, overrideContent.getSecondaryButton(), new Function0() { // from class: fv.e
            public final Object invoke() {
                return com.disney.wdpro.fnb.commons.geolocation.a.G2(this.a);
            }
        }, true, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F2(a aVar) {
        aVar.k3();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(a aVar) {
        LocationValidatorParams locationValidatorParams = aVar.params;
        if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == gv.c.LOCATION_SERVICES) {
            gv.b bVar = gv.b.LocationPermissionDisabled;
            aVar.locationResult = bVar;
            j3(aVar, bVar, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    private final void H2(boolean dispatchPreciseLocationOnly) {
        com.disney.wdpro.fnb.commons.geolocation.b bVar;
        if (getContext() != null) {
            LocationValidatorParams locationValidatorParams = this.params;
            com.disney.wdpro.fnb.commons.geolocation.b bVar2 = null;
            if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == gv.c.PRECISE_LOCATION) {
                com.disney.wdpro.fnb.commons.geolocation.b bVar3 = this.viewModel;
                if (bVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    bVar2 = bVar3;
                }
                bVar2.V(Build.VERSION.SDK_INT >= 31, mv.c.c(getContext(), "android.permission.ACCESS_COARSE_LOCATION"), mv.c.e(getContext()), this.params);
                return;
            }
            com.disney.wdpro.fnb.commons.geolocation.b bVar4 = this.viewModel;
            if (bVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                bVar = null;
            } else {
                bVar = bVar4;
            }
            com.disney.wdpro.fnb.commons.geolocation.b.U(bVar, mv.c.a(getContext()), mv.c.d(getContext()), this.params, false, dispatchPreciseLocationOnly, 8, null);
        }
    }

    static /* synthetic */ void I2(a aVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        aVar.H2(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void J2(com.disney.wdpro.fnb.commons.geolocation.b.a event) throws NoWhenBranchMatchedException {
        this.locationResult = C2(event);
        S2();
        A2(event);
        f3(event);
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.e) {
            j3(this, gv.b.InRange, null, 2, null);
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.g) {
            K2(((com.disney.wdpro.fnb.commons.geolocation.b.a.g) event).a());
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.m) {
            com.disney.wdpro.fnb.commons.geolocation.b.a.m mVar = (com.disney.wdpro.fnb.commons.geolocation.b.a.m) event;
            N2(mVar.b(), mVar.a());
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.h) {
            M2();
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.d) {
            j3(this, gv.b.Dismiss, null, 2, null);
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.f) {
            l3();
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.C0052a) {
            E2(((com.disney.wdpro.fnb.commons.geolocation.b.a.C0052a) event).getOverrideContent());
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.j) {
            P2(((com.disney.wdpro.fnb.commons.geolocation.b.a.j) event).a());
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.l) {
            j3(this, gv.b.PreciseLocationEnabled, null, 2, null);
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.i) {
            j3(this, gv.b.LocationPermissionDisabled, null, 2, null);
            return;
        }
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.k) {
            j3(this, gv.b.Dismiss, null, 2, null);
        } else if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.C0053b) {
            j3(this, gv.b.LocationPermissionDisabled, null, 2, null);
        } else {
            if (!(event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            j3(this, gv.b.LocationPermissionEnabled, null, 2, null);
        }
    }

    private final void K2(ContentModel overrideContent) {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        f fVar = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.d0();
        if (overrideContent != null) {
            Y2(overrideContent);
        }
        f fVar2 = this.binding;
        if (fVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar = fVar2;
        }
        dv.b bVar2 = fVar.locationServicesDisabledLayout;
        ViewExtKt.g(bVar2.locationServicesDisableContainer);
        bVar2.locationDisabledButton.setOnClickListener(new View.OnClickListener() { // from class: fv.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.fnb.commons.geolocation.a.L2(this.a, view);
            }
        });
        d3(((Object) bVar2.locationDisabledHeader.getText()) + " " + ((Object) bVar2.locationDisabledSubHeader.getText()), bVar2.locationDisabledContentA11yView, bVar2.locationServicesDisableContainer, bVar2.locationDisabledButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(a aVar, View view) {
        aVar.permissionRequestForPreciseLocation = false;
        aVar.c3();
    }

    private final void M2() {
        S2();
        if (getContext() != null) {
            I2(this, false, 1, null);
        }
    }

    private final void N2(ContentModel overrideContent, final Float distanceToCoordinates) {
        String string;
        if (overrideContent != null) {
            a3(overrideContent);
        }
        f fVar = this.binding;
        com.disney.wdpro.fnb.commons.geolocation.b bVar = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        dv.c cVar = fVar.locationTooFarAwayLayout;
        ViewExtKt.g(cVar.locationTooFarContainer);
        cVar.locationTooFarButton.setOnClickListener(new View.OnClickListener() { // from class: fv.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.fnb.commons.geolocation.a.O2(this.a, distanceToCoordinates, view);
            }
        });
        d3(((Object) cVar.locationTooFarHeader.getText()) + " " + ((Object) cVar.locationTooFarSubHeader.getText()), cVar.locationTooFarContentA11yView, cVar.locationTooFarContainer, cVar.locationTooFarButton);
        com.disney.wdpro.fnb.commons.geolocation.b bVar2 = this.viewModel;
        if (bVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bVar = bVar2;
        }
        if (overrideContent == null || (string = overrideContent.getSubHeader()) == null) {
            string = getString(pu.f.android_fnb_commons_location_too_far_away_sub_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        bVar.e0(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O2(a aVar, Float f, View view) {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = aVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.Y();
        aVar.i3(gv.b.TooFar, f);
    }

    private final void P2(ContentModel overrideContent) {
        if (overrideContent != null) {
            Z2(overrideContent);
        }
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        d dVar = fVar.preciseLocationDisabledLayout;
        ViewExtKt.g(dVar.preciseLocationDisableContainer);
        dVar.preciseLocationDisabledButton.setOnClickListener(new View.OnClickListener() { // from class: fv.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.disney.wdpro.fnb.commons.geolocation.a.Q2(this.a, view);
            }
        });
        d3(((Object) dVar.preciseLocationDisabledHeader.getText()) + " " + ((Object) dVar.preciseLocationDisabledSubHeader.getText()), dVar.preciseLocationContentA11yView, dVar.preciseLocationDisableContainer, dVar.preciseLocationDisabledButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(a aVar, View view) {
        if (!aVar.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) {
            aVar.X2();
        } else {
            aVar.permissionRequestForPreciseLocation = true;
            aVar.c3();
        }
    }

    private final void R2() {
        f fVar = this.binding;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        fVar.locationValidatorHeader.k();
    }

    private final void S2() {
        f fVar = this.binding;
        f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        ViewExtKt.f(fVar.locationServicesDisabledLayout.locationServicesDisableContainer);
        f fVar3 = this.binding;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar3 = null;
        }
        ViewExtKt.f(fVar3.locationTooFarAwayLayout.locationTooFarContainer);
        f fVar4 = this.binding;
        if (fVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar4 = null;
        }
        ViewExtKt.f(fVar4.preciseLocationDisabledLayout.preciseLocationDisableContainer);
        f fVar5 = this.binding;
        if (fVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar2 = fVar5;
        }
        ViewExtKt.f(fVar2.locationLoadingLayout.loaderContainer);
    }

    private final void T2() {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.G().removeObservers(getViewLifecycleOwner());
        bVar.G().observe(getViewLifecycleOwner(), new c(new Function1() { // from class: fv.a
            public final Object invoke(Object obj) {
                return com.disney.wdpro.fnb.commons.geolocation.a.U2(this.a, (com.disney.wdpro.fnb.commons.geolocation.b.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit U2(a aVar, com.disney.wdpro.fnb.commons.geolocation.b.a aVar2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar2);
        aVar.J2(aVar2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(a aVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        com.disney.wdpro.fnb.commons.geolocation.b bVar = aVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.L(map, Build.VERSION.SDK_INT >= 31, mv.c.b(aVar.getContext()), mv.c.f(aVar.getContext()), aVar.permissionRequestForPreciseLocation);
    }

    private final void W2(Location location, Throwable throwable) {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        com.disney.wdpro.fnb.commons.geolocation.b bVar2 = null;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.O(throwable);
        com.disney.wdpro.fnb.commons.geolocation.b bVar3 = this.viewModel;
        if (bVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar3 = null;
        }
        bVar3.R(throwable);
        this.locationUpdatesTimeout.cancel();
        com.disney.wdpro.fnb.commons.geolocation.b bVar4 = this.viewModel;
        if (bVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            bVar2 = bVar4;
        }
        bVar2.K(location);
    }

    private final void X2() {
        this.settingsAppOpened = true;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r activity = getActivity();
        intent.setData(Uri.fromParts("package", activity != null ? activity.getPackageName() : null, null));
        intent.setFlags(268435456);
        startActivity(intent);
    }

    private final void Y2(ContentModel contentModel) {
        f fVar = this.binding;
        String snowBallHeaderText = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        dv.b bVar = fVar.locationServicesDisabledLayout;
        bVar.locationDisabledHeader.setText(contentModel.getHeader());
        bVar.locationDisabledSubHeader.setText(contentModel.getSubHeader());
        bVar.locationDisabledButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        g3(snowBallHeaderText);
    }

    private final void Z2(ContentModel contentModel) {
        f fVar = this.binding;
        String snowBallHeaderText = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        d dVar = fVar.preciseLocationDisabledLayout;
        dVar.preciseLocationDisabledHeader.setText(contentModel.getHeader());
        dVar.preciseLocationDisabledSubHeader.setText(contentModel.getSubHeader());
        dVar.preciseLocationDisabledButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        g3(snowBallHeaderText);
    }

    private final void a3(ContentModel contentModel) {
        f fVar = this.binding;
        String snowBallHeaderText = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        dv.c cVar = fVar.locationTooFarAwayLayout;
        cVar.locationTooFarHeader.setText(contentModel.getHeader());
        cVar.locationTooFarSubHeader.setText(contentModel.getSubHeader());
        cVar.locationTooFarButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        g3(snowBallHeaderText);
    }

    private final void b3() {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.Q(new Throwable());
        this.locationUpdatesTimeout.start();
        getLocationMonitor().a(false);
    }

    private final void c3() {
        this.locationPermissionRequest.a(Build.VERSION.SDK_INT == 29 ? LOCATION_PERMISSIONS_BACKGROUND_ACCESS : LOCATION_PERMISSIONS);
    }

    private final void d3(String contentDescription, View accessibilityView, final View containerView, View cta) {
        if (accessibilityView != null) {
            accessibilityView.setContentDescription(contentDescription);
        }
        if (this.displayHeader) {
            if (containerView != null) {
                containerView.setImportantForAccessibility(4);
            }
            if (containerView != null) {
                containerView.postDelayed(new Runnable() { // from class: fv.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.disney.wdpro.fnb.commons.geolocation.a.e3(containerView);
                    }
                }, 1000L);
                return;
            }
            return;
        }
        if (cta != null) {
            cta.setFocusable(0);
        }
        if (accessibilityView != null) {
            ViewExtKt.b(accessibilityView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e3(View view) {
        view.setImportantForAccessibility(1);
    }

    private final void f3(com.disney.wdpro.fnb.commons.geolocation.b.a event) {
        j jVar;
        if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.g) {
            jVar = j.LOCATION_SERVICES_DISABLED;
        } else if (event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.j) {
            jVar = j.PRECISE_LOCATION_DISABLED;
        } else {
            jVar = event instanceof com.disney.wdpro.fnb.commons.geolocation.b.a.m ? j.TOO_FAR_AWAY : j.UNKNOWN;
        }
        this.page = jVar;
    }

    private final void g3(String header) {
        boolean z = header == null || header.length() == 0;
        this.displayHeader = !z;
        f fVar = null;
        if (z) {
            f fVar2 = this.binding;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fVar = fVar2;
            }
            fVar.locationValidatorHeader.k();
            return;
        }
        f fVar3 = this.binding;
        if (fVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar = fVar3;
        }
        SnowballHeader snowballHeader = fVar.locationValidatorHeader;
        snowballHeader.setHeaderTitle(header);
        snowballHeader.setScreenTitleContentDescriptionWithoutHeading(getString(pu.f.android_fnb_commons_a11y_header, new Object[]{header}));
        LocationValidatorParams locationValidatorParams = this.params;
        if (locationValidatorParams != null && locationValidatorParams.getShowDismissIcon()) {
            snowballHeader.setNavigationIcon(pu.b.ic_close);
            snowballHeader.getToolbar().setNavigationContentDescription(getString(pu.f.android_fnb_commons_dismiss_button));
            snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: fv.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.disney.wdpro.fnb.commons.geolocation.a.h3(this.a, view);
                }
            });
        }
        snowballHeader.p();
        Intrinsics.checkNotNull(snowballHeader);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h3(a aVar, View view) {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = aVar.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.a0(aVar.page);
        r activity = aVar.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void i3(gv.b result, Float distanceToCoordinates) {
        Objects.toString(result);
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.M(new Throwable(), result);
        r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra("LOCATION_VALIDATION_RESULT", result.ordinal());
            LocationValidatorParams locationValidatorParams = this.params;
            intent.putExtra("LOCATION_VALIDATOR_REQUEST_CODE", locationValidatorParams != null ? locationValidatorParams.getRequestCode() : -1);
            if (result == gv.b.TooFar && distanceToCoordinates != null) {
                intent.putExtra("LOCATION_VALIDATION_DISTANCE_TO_COORDINATES", distanceToCoordinates.floatValue());
            }
            intent.putExtra("LOCATION_VALIDATOR_PAGE", this.page.ordinal());
            Unit unit = Unit.INSTANCE;
            activity.setResult(-1, intent);
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final void initViewModel() {
        D2();
        this.viewModel = (com.disney.wdpro.fnb.commons.geolocation.b) new u1(this, (u1.c) null).a(com.disney.wdpro.fnb.commons.geolocation.b.class);
    }

    static /* synthetic */ void j3(a aVar, gv.b bVar, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        aVar.i3(bVar, f);
    }

    private final void k3() {
        com.disney.wdpro.fnb.commons.geolocation.b bVar = this.viewModel;
        if (bVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            bVar = null;
        }
        bVar.c0();
        X2();
    }

    private final void l3() {
        b3();
        R2();
        f fVar = this.binding;
        f fVar2 = null;
        if (fVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fVar = null;
        }
        ViewExtKt.g(fVar.locationLoadingLayout.loaderContainer);
        if (this.loadingInvisible) {
            f fVar3 = this.binding;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fVar2 = fVar3;
            }
            fVar2.locationValidatorFragmentContainer.setBackgroundColor(0);
        }
    }

    public final pu.i<com.disney.wdpro.fnb.commons.geolocation.b> D2() {
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final l getLocationMonitor() {
        l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        T2();
        I2(this, false, 1, null);
    }

    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.di.FnbCommonsComponentProvider");
        ((ev.b) applicationContext).a();
        throw null;
    }

    @Override // pu.a
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initViewModel();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("LOCATION_VALIDATOR_PARAMS")) {
            return;
        }
        this.params = (LocationValidatorParams) arguments.getParcelable("LOCATION_VALIDATOR_PARAMS");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        f fVarC = f.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fVarC, "inflate(...)");
        this.binding = fVarC;
        LocationValidatorParams locationValidatorParams = this.params;
        if (locationValidatorParams != null) {
            z = locationValidatorParams.getLoadingInvisible();
        }
        this.loadingInvisible = z;
        f fVar = null;
        if (z) {
            f fVar2 = this.binding;
            if (fVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fVar2 = null;
            }
            fVar2.locationLoadingLayout.loaderContainer.setAlpha(0.0f);
            f fVar3 = this.binding;
            if (fVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fVar3 = null;
            }
            fVar3.locationValidatorFragmentContainer.setBackgroundColor(0);
        }
        LocationValidatorParams locationValidatorParams2 = this.params;
        g3(locationValidatorParams2 != null ? locationValidatorParams2.getSnowBallHeaderText() : null);
        f fVar4 = this.binding;
        if (fVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fVar = fVar4;
        }
        ConstraintLayout root = fVar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.settingsAppOpened) {
            return;
        }
        j3(this, this.locationResult, null, 2, null);
    }

    @Subscribe
    public final void onLocationUnchanged(m.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Location locationA = event.a();
        Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
        W2(locationA, new Throwable());
    }

    @Subscribe
    public final void onLocationUpdate(m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Location locationA = event.a();
        Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
        W2(locationA, new Throwable());
    }

    @Override // pu.a
    public void onResume() {
        super.onResume();
        if (!this.settingsAppOpened || getContext() == null) {
            return;
        }
        this.settingsAppOpened = false;
        H2(true);
    }

    @Override // pu.a
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("SETTINGS_APP_OPENED_KEY", this.settingsAppOpened);
        outState.putInt("LOCATION_RESULT_ORDINAL", this.locationResult.ordinal());
    }

    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.settingsAppOpened = savedInstanceState.getBoolean("SETTINGS_APP_OPENED_KEY");
            this.locationResult = gv.b.values()[savedInstanceState.getInt("LOCATION_RESULT_ORDINAL")];
        }
    }
}
