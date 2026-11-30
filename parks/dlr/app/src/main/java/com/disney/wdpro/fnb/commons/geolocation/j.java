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
import androidx.activity.o0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.r;
import androidx.lifecycle.s0;
import androidx.lifecycle.u1;
import com.disney.wdpro.fnb.commons.geolocation.model.ContentModel;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.disney.wdpro.fnb.commons.views.ViewExtKt;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.squareup.otto.Subscribe;
import fp.Breadcrumb;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\b\u0006*\u0002\u0087\u0001\b\u0007\u0018\u0000 \u008a\u00012\u00020\u0001:\u0002\u008b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0019\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ#\u0010!\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b&\u0010\u001bJ\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0018H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0002¢\u0006\u0004\b+\u0010\u001bJ\u0017\u0010,\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0018H\u0002¢\u0006\u0004\b,\u0010\u001bJ7\u00102\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010\u00042\b\u0010/\u001a\u0004\u0018\u00010.2\b\u00100\u001a\u0004\u0018\u00010.2\b\u00101\u001a\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0002042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b5\u00106J#\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u0002042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010>\u001a\u00020\u00062\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J+\u0010F\u001a\u00020.2\u0006\u0010A\u001a\u00020@2\b\u0010C\u001a\u0004\u0018\u00010B2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bF\u0010GJ\u0019\u0010H\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0003J\u0017\u0010L\u001a\u00020\u00062\u0006\u0010K\u001a\u00020DH\u0016¢\u0006\u0004\bL\u0010IJ\u0019\u0010M\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bM\u0010IJ\u000f\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0003J\u0019\u0010O\u001a\u00020\u00062\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bO\u0010IJ\u0017\u0010R\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020PH\u0016¢\u0006\u0004\bR\u0010SJ\u0017\u0010U\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020TH\u0007¢\u0006\u0004\bU\u0010VJ\u0017\u0010X\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020WH\u0007¢\u0006\u0004\bX\u0010YR\"\u0010[\u001a\u00020Z8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010b\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR(\u0010j\u001a\b\u0012\u0004\u0012\u00020i0h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u0018\u0010q\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0016\u0010s\u001a\u00020i8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010v\u001a\u00020u8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010wR\u0016\u0010x\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010{R\u0016\u0010|\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010{R\u0016\u0010}\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010{R\u0017\u0010\u007f\u001a\u00020~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0018\u0010\u0081\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010{R5\u0010\u0085\u0001\u001a \u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0004 \u0084\u0001*\u000b\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0083\u00010\u0083\u00010\u0082\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008c\u0001"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/j;", "Lcom/disney/wdpro/fnb/commons/a;", "<init>", "()V", StringUtils.EMPTY, "header", StringUtils.EMPTY, "setHeader", "(Ljava/lang/String;)V", "hideHeader", "initViewModel", "registerForLocationUpdates", StringUtils.EMPTY, "dispatchPreciseLocationOnly", "m0", "(Z)V", "initObservers", "Lcom/disney/wdpro/fnb/commons/geolocation/p$a;", "event", "o0", "(Lcom/disney/wdpro/fnb/commons/geolocation/p$a;)V", "H0", "w0", "f0", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "overrideContent", "j0", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;)V", "O0", "r0", "p0", StringUtils.EMPTY, "distanceToCoordinates", "s0", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;Ljava/lang/Float;)V", "contentModel", "E0", "showLoadingScreen", "C0", "requestLocationPermission", "B0", "g0", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "u0", "D0", "contentDescription", "Landroid/view/View;", "accessibilityView", "containerView", "cta", "F0", "(Ljava/lang/String;Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "Lcq/b;", "h0", "(Lcom/disney/wdpro/fnb/commons/geolocation/p$a;)Lcq/b;", "result", "M0", "(Lcq/b;Ljava/lang/Float;)V", "Landroid/location/Location;", "location", StringUtils.EMPTY, "throwable", "A0", "(Landroid/location/Location;Ljava/lang/Throwable;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "outState", "onSaveInstanceState", "onViewStateRestored", "onDestroyView", "onActivityCreated", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Lcom/disney/wdpro/commons/monitor/m$d;", "onLocationUpdate", "(Lcom/disney/wdpro/commons/monitor/m$d;)V", "Lcom/disney/wdpro/commons/monitor/m$c;", "z0", "(Lcom/disney/wdpro/commons/monitor/m$c;)V", "Laq/d;", "locationValidatorSubComponent", "Laq/d;", "i0", "()Laq/d;", "L0", "(Laq/d;)V", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/commons/monitor/l;", "getLocationMonitor", "()Lcom/disney/wdpro/commons/monitor/l;", "setLocationMonitor", "(Lcom/disney/wdpro/commons/monitor/l;)V", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/fnb/commons/geolocation/p;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "params", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "viewModel", "Lcom/disney/wdpro/fnb/commons/geolocation/p;", "Lzp/h;", "binding", "Lzp/h;", "locationResult", "Lcq/b;", "settingsAppOpened", "Z", "displayHeader", "loadingInvisible", "Lcom/disney/wdpro/fnb/commons/geolocation/o;", "page", "Lcom/disney/wdpro/fnb/commons/geolocation/o;", "permissionRequestForPreciseLocation", "Lg/c;", StringUtils.EMPTY, "kotlin.jvm.PlatformType", "locationPermissionRequest", "Lg/c;", "com/disney/wdpro/fnb/commons/geolocation/j$b", "locationUpdatesTimeout", "Lcom/disney/wdpro/fnb/commons/geolocation/j$b;", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class j extends com.disney.wdpro.fnb.commons.a {
    private static final long ACCESSIBILITY_DELAY = 1000;

    @NotNull
    private static final String LOCATION_RESULT_ORDINAL = "LOCATION_RESULT_ORDINAL";
    private static final long LOCATION_UPDATE_TIMEOUT = 5000;
    private static final long LOCATION_UPDATE_TIMEOUT_INTERVAL = 1000;

    @NotNull
    public static final String LOCATION_VALIDATION_DISTANCE_TO_COORDINATES = "LOCATION_VALIDATION_DISTANCE_TO_COORDINATES";

    @NotNull
    public static final String LOCATION_VALIDATION_RESULT = "LOCATION_VALIDATION_RESULT";

    @NotNull
    public static final String LOCATION_VALIDATOR_PAGE = "LOCATION_VALIDATOR_PAGE";

    @NotNull
    public static final String LOCATION_VALIDATOR_PARAMS = "LOCATION_VALIDATOR_PARAMS";

    @NotNull
    public static final String LOCATION_VALIDATOR_REQUEST_CODE = "LOCATION_VALIDATOR_REQUEST_CODE";

    @NotNull
    private static final String SETTINGS_APP_OPENED_KEY = "SETTINGS_APP_OPENED_KEY";
    private zp.h binding;
    private boolean displayHeader;
    private boolean loadingInvisible;

    @Inject
    public com.disney.wdpro.commons.monitor.l locationMonitor;

    @NotNull
    private final g.c<String[]> locationPermissionRequest;

    @NotNull
    private final b locationUpdatesTimeout;
    public aq.d locationValidatorSubComponent;

    @Nullable
    private LocationValidatorParams params;
    private boolean permissionRequestForPreciseLocation;
    private boolean settingsAppOpened;
    private p viewModel;

    @Inject
    public com.disney.wdpro.fnb.commons.k<p> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String[] LOCATION_PERMISSIONS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};

    @NotNull
    private static final String[] LOCATION_PERMISSIONS_BACKGROUND_ACCESS = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"};

    @NotNull
    private cq.b locationResult = cq.b.Dismiss;

    @NotNull
    private o page = o.UNKNOWN;

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.j$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/j$a;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "params", "Lcom/disney/wdpro/fnb/commons/geolocation/j;", "a", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)Lcom/disney/wdpro/fnb/commons/geolocation/j;", StringUtils.EMPTY, "LOCATION_UPDATE_TIMEOUT", "J", "LOCATION_UPDATE_TIMEOUT_INTERVAL", "ACCESSIBILITY_DELAY", StringUtils.EMPTY, j.LOCATION_VALIDATOR_PARAMS, "Ljava/lang/String;", j.LOCATION_VALIDATION_RESULT, j.LOCATION_VALIDATOR_REQUEST_CODE, j.LOCATION_VALIDATOR_PAGE, j.LOCATION_VALIDATION_DISTANCE_TO_COORDINATES, j.SETTINGS_APP_OPENED_KEY, j.LOCATION_RESULT_ORDINAL, StringUtils.EMPTY, "LOCATION_PERMISSIONS", "[Ljava/lang/String;", "LOCATION_PERMISSIONS_BACKGROUND_ACCESS", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final j a(@NotNull LocationValidatorParams params) {
            Intrinsics.checkNotNullParameter(params, "params");
            j jVar = new j();
            Bundle bundle = new Bundle();
            bundle.putParcelable(j.LOCATION_VALIDATOR_PARAMS, params);
            jVar.setArguments(bundle);
            return jVar;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/disney/wdpro/fnb/commons/geolocation/j$b", "Landroid/os/CountDownTimer;", StringUtils.EMPTY, "tick", StringUtils.EMPTY, "onTick", "(J)V", "onFinish", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends CountDownTimer {
        b() {
            super(j.LOCATION_UPDATE_TIMEOUT, 1000L);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            p pVar = j.this.viewModel;
            p pVar2 = null;
            if (pVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                pVar = null;
            }
            pVar.E(new Throwable());
            Location locationC = j.this.getLocationMonitor().c(true);
            if (locationC != null) {
                p pVar3 = j.this.viewModel;
                if (pVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    pVar3 = null;
                }
                pVar3.C(new Throwable());
                p pVar4 = j.this.viewModel;
                if (pVar4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    pVar2 = pVar4;
                }
                pVar2.z(locationC);
                return;
            }
            p pVar5 = j.this.viewModel;
            if (pVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                pVar5 = null;
            }
            pVar5.H(new Throwable());
            p pVar6 = j.this.viewModel;
            if (pVar6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                pVar2 = pVar6;
            }
            pVar2.r();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long tick) {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/fnb/commons/geolocation/j$c", "Landroidx/activity/o0;", StringUtils.EMPTY, "handleOnBackPressed", "()V", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends o0 {
        c() {
            super(true);
        }

        public void handleOnBackPressed() {
            j jVar = j.this;
            j.N0(jVar, jVar.locationResult, null, 2, null);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class d implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        d(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, Breadcrumb.FUNCTION_KEY);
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

    public j() {
        g.c<String[]> cVarRegisterForActivityResult = registerForActivityResult(new h.g(), new g.a() { // from class: com.disney.wdpro.fnb.commons.geolocation.b
            public final void a(Object obj) {
                j.y0(this.a, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.locationPermissionRequest = cVarRegisterForActivityResult;
        this.locationUpdatesTimeout = new b();
    }

    private final void A0(Location location, Throwable throwable) {
        p pVar = this.viewModel;
        p pVar2 = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.D(throwable);
        p pVar3 = this.viewModel;
        if (pVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar3 = null;
        }
        pVar3.G(throwable);
        this.locationUpdatesTimeout.cancel();
        p pVar4 = this.viewModel;
        if (pVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            pVar2 = pVar4;
        }
        pVar2.z(location);
    }

    private final void B0() {
        this.settingsAppOpened = true;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        r activity = getActivity();
        intent.setData(Uri.fromParts("package", activity != null ? activity.getPackageName() : null, null));
        intent.setFlags(268435456);
        startActivity(intent);
    }

    private final void C0(ContentModel contentModel) {
        zp.h hVar = this.binding;
        String snowBallHeaderText = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        zp.c cVar = hVar.locationServicesDisabledLayout;
        cVar.locationDisabledHeader.setText(contentModel.getHeader());
        cVar.locationDisabledSubHeader.setText(contentModel.getSubHeader());
        cVar.locationDisabledButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        setHeader(snowBallHeaderText);
    }

    private final void D0(ContentModel contentModel) {
        zp.h hVar = this.binding;
        String snowBallHeaderText = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        zp.e eVar = hVar.preciseLocationDisabledLayout;
        eVar.preciseLocationDisabledHeader.setText(contentModel.getHeader());
        eVar.preciseLocationDisabledSubHeader.setText(contentModel.getSubHeader());
        eVar.preciseLocationDisabledButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        setHeader(snowBallHeaderText);
    }

    private final void E0(ContentModel contentModel) {
        zp.h hVar = this.binding;
        String snowBallHeaderText = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        zp.d dVar = hVar.locationTooFarAwayLayout;
        dVar.locationTooFarHeader.setText(contentModel.getHeader());
        dVar.locationTooFarSubHeader.setText(contentModel.getSubHeader());
        dVar.locationTooFarButton.setText(contentModel.getPrimaryButton());
        String titlePage = contentModel.getTitlePage();
        if (titlePage == null) {
            LocationValidatorParams locationValidatorParams = this.params;
            if (locationValidatorParams != null) {
                snowBallHeaderText = locationValidatorParams.getSnowBallHeaderText();
            }
        } else {
            snowBallHeaderText = titlePage;
        }
        setHeader(snowBallHeaderText);
    }

    private final void F0(String contentDescription, View accessibilityView, final View containerView, View cta) {
        if (accessibilityView != null) {
            accessibilityView.setContentDescription(contentDescription);
        }
        if (this.displayHeader) {
            if (containerView != null) {
                containerView.setImportantForAccessibility(4);
            }
            if (containerView != null) {
                containerView.postDelayed(new Runnable() { // from class: com.disney.wdpro.fnb.commons.geolocation.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.G0(containerView);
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
            ViewExtKt.e(accessibilityView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(View view) {
        view.setImportantForAccessibility(1);
    }

    private final void H0(p.a event) {
        o oVar;
        if (event instanceof p.a.g) {
            oVar = o.LOCATION_SERVICES_DISABLED;
        } else if (event instanceof p.a.j) {
            oVar = o.PRECISE_LOCATION_DISABLED;
        } else {
            oVar = event instanceof p.a.m ? o.TOO_FAR_AWAY : o.UNKNOWN;
        }
        this.page = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(j jVar, View view) {
        p pVar = jVar.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.Q(jVar.page);
        r activity = jVar.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    private final void M0(cq.b result, Float distanceToCoordinates) {
        Objects.toString(result);
        p pVar = this.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.B(new Throwable(), result);
        r activity = getActivity();
        if (activity != null) {
            Intent intent = new Intent();
            intent.putExtra(LOCATION_VALIDATION_RESULT, result.ordinal());
            LocationValidatorParams locationValidatorParams = this.params;
            intent.putExtra(LOCATION_VALIDATOR_REQUEST_CODE, locationValidatorParams != null ? locationValidatorParams.getRequestCode() : -1);
            if (result == cq.b.TooFar && distanceToCoordinates != null) {
                intent.putExtra(LOCATION_VALIDATION_DISTANCE_TO_COORDINATES, distanceToCoordinates.floatValue());
            }
            intent.putExtra(LOCATION_VALIDATOR_PAGE, this.page.ordinal());
            Unit unit = Unit.INSTANCE;
            activity.setResult(-1, intent);
        }
        r activity2 = getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    static /* synthetic */ void N0(j jVar, cq.b bVar, Float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = null;
        }
        jVar.M0(bVar, f);
    }

    private final void O0() {
        p pVar = this.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.S();
        B0();
    }

    private final void f0(p.a event) {
        if (!this.loadingInvisible || (event instanceof p.a.f) || (event instanceof p.a.h)) {
            return;
        }
        zp.h hVar = this.binding;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        hVar.locationValidatorFragmentContainer.setBackgroundColor(-1);
    }

    private final ContentModel g0() {
        String string;
        String string2;
        String string3;
        Context context = getContext();
        String str = (context == null || (string3 = context.getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_location_open_settings)) == null) ? StringUtils.EMPTY : string3;
        Context context2 = getContext();
        String str2 = (context2 == null || (string2 = context2.getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_location_positive_button)) == null) ? StringUtils.EMPTY : string2;
        Context context3 = getContext();
        return new ContentModel(null, StringUtils.EMPTY, str, str2, (context3 == null || (string = context3.getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_location_negative_button)) == null) ? StringUtils.EMPTY : string, cq.a.APP_SETTINGS_DIALOG, 1, null);
    }

    private final cq.b h0(p.a event) {
        if (event instanceof p.a.e) {
            return cq.b.InRange;
        }
        if (event instanceof p.a.m) {
            return cq.b.TooFar;
        }
        if (event instanceof p.a.l) {
            return cq.b.PreciseLocationEnabled;
        }
        if (!(event instanceof p.a.g) && !(event instanceof p.a.b)) {
            return event instanceof p.a.c ? cq.b.LocationPermissionEnabled : cq.b.Dismiss;
        }
        return cq.b.LocationPermissionDisabled;
    }

    private final void hideHeader() {
        zp.h hVar = this.binding;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        hVar.locationValidatorHeader.hide();
    }

    private final void initObservers() {
        p pVar = this.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.t().removeObservers(getViewLifecycleOwner());
        pVar.t().observe(getViewLifecycleOwner(), new d(new Function1() { // from class: com.disney.wdpro.fnb.commons.geolocation.a
            public final Object invoke(Object obj) {
                return j.x0(this.a, (p.a) obj);
            }
        }));
    }

    private final void initViewModel() {
        this.viewModel = (p) new u1(this, getViewModelFactory()).a(p.class);
    }

    private final void j0(ContentModel overrideContent) {
        zp.h hVar = this.binding;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        ViewExtKt.j(hVar.locationServicesDisabledLayout.locationServicesDisableContainer);
        if (overrideContent == null) {
            overrideContent = g0();
        }
        com.disney.wdpro.fnb.commons.util.n.INSTANCE.e(getContext(), overrideContent.getHeader(), overrideContent.getSubHeader(), overrideContent.getPrimaryButton(), new Function0() { // from class: com.disney.wdpro.fnb.commons.geolocation.d
            public final Object invoke() {
                return j.k0(this.a);
            }
        }, overrideContent.getSecondaryButton(), new Function0() { // from class: com.disney.wdpro.fnb.commons.geolocation.e
            public final Object invoke() {
                return j.l0(this.a);
            }
        }, true, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(j jVar) {
        jVar.O0();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(j jVar) {
        LocationValidatorParams locationValidatorParams = jVar.params;
        if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.LOCATION_SERVICES) {
            cq.b bVar = cq.b.LocationPermissionDisabled;
            jVar.locationResult = bVar;
            N0(jVar, bVar, null, 2, null);
        }
        return Unit.INSTANCE;
    }

    private final void m0(boolean dispatchPreciseLocationOnly) {
        p pVar;
        if (getContext() != null) {
            LocationValidatorParams locationValidatorParams = this.params;
            p pVar2 = null;
            if ((locationValidatorParams != null ? locationValidatorParams.getLaunchType() : null) == cq.c.PRECISE_LOCATION) {
                p pVar3 = this.viewModel;
                if (pVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    pVar2 = pVar3;
                }
                pVar2.K(Build.VERSION.SDK_INT >= 31, com.disney.wdpro.fnb.commons.util.h.c(getContext(), "android.permission.ACCESS_COARSE_LOCATION"), com.disney.wdpro.fnb.commons.util.h.h(getContext()), this.params);
                return;
            }
            p pVar4 = this.viewModel;
            if (pVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                pVar = null;
            } else {
                pVar = pVar4;
            }
            p.J(pVar, com.disney.wdpro.fnb.commons.util.h.a(getContext()), com.disney.wdpro.fnb.commons.util.h.g(getContext()), this.params, false, dispatchPreciseLocationOnly, 8, null);
        }
    }

    static /* synthetic */ void n0(j jVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        jVar.m0(z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void o0(p.a event) throws NoWhenBranchMatchedException {
        this.locationResult = h0(event);
        w0();
        f0(event);
        H0(event);
        if (event instanceof p.a.e) {
            N0(this, cq.b.InRange, null, 2, null);
            return;
        }
        if (event instanceof p.a.g) {
            p0(((p.a.g) event).getOverrideContent());
            return;
        }
        if (event instanceof p.a.m) {
            p.a.m mVar = (p.a.m) event;
            s0(mVar.getOverrideContent(), mVar.getDistanceToCoordinates());
            return;
        }
        if (event instanceof p.a.h) {
            r0();
            return;
        }
        if (event instanceof p.a.d) {
            N0(this, cq.b.Dismiss, null, 2, null);
            return;
        }
        if (event instanceof p.a.f) {
            showLoadingScreen();
            return;
        }
        if (event instanceof p.a.C0010a) {
            j0(((p.a.C0010a) event).getOverrideContent());
            return;
        }
        if (event instanceof p.a.j) {
            u0(((p.a.j) event).getOverrideContent());
            return;
        }
        if (event instanceof p.a.l) {
            N0(this, cq.b.PreciseLocationEnabled, null, 2, null);
            return;
        }
        if (event instanceof p.a.i) {
            N0(this, cq.b.LocationPermissionDisabled, null, 2, null);
            return;
        }
        if (event instanceof p.a.k) {
            N0(this, cq.b.Dismiss, null, 2, null);
        } else if (event instanceof p.a.b) {
            N0(this, cq.b.LocationPermissionDisabled, null, 2, null);
        } else {
            if (!(event instanceof p.a.c)) {
                throw new NoWhenBranchMatchedException();
            }
            N0(this, cq.b.LocationPermissionEnabled, null, 2, null);
        }
    }

    private final void p0(ContentModel overrideContent) {
        p pVar = this.viewModel;
        zp.h hVar = null;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.T();
        if (overrideContent != null) {
            C0(overrideContent);
        }
        zp.h hVar2 = this.binding;
        if (hVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hVar = hVar2;
        }
        zp.c cVar = hVar.locationServicesDisabledLayout;
        ViewExtKt.j(cVar.locationServicesDisableContainer);
        cVar.locationDisabledButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.geolocation.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.q0(this.a, view);
            }
        });
        F0(((Object) cVar.locationDisabledHeader.getText()) + StringUtils.SPACE + ((Object) cVar.locationDisabledSubHeader.getText()), cVar.locationDisabledContentA11yView, cVar.locationServicesDisableContainer, cVar.locationDisabledButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(j jVar, View view) {
        jVar.permissionRequestForPreciseLocation = false;
        jVar.requestLocationPermission();
    }

    private final void r0() {
        w0();
        if (getContext() != null) {
            n0(this, false, 1, null);
        }
    }

    private final void registerForLocationUpdates() {
        p pVar = this.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.F(new Throwable());
        this.locationUpdatesTimeout.start();
        getLocationMonitor().b(false);
    }

    private final void requestLocationPermission() {
        this.locationPermissionRequest.a(Build.VERSION.SDK_INT == 29 ? LOCATION_PERMISSIONS_BACKGROUND_ACCESS : LOCATION_PERMISSIONS);
    }

    private final void s0(ContentModel overrideContent, final Float distanceToCoordinates) {
        String string;
        if (overrideContent != null) {
            E0(overrideContent);
        }
        zp.h hVar = this.binding;
        p pVar = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        zp.d dVar = hVar.locationTooFarAwayLayout;
        ViewExtKt.j(dVar.locationTooFarContainer);
        dVar.locationTooFarButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.geolocation.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.t0(this.a, distanceToCoordinates, view);
            }
        });
        F0(((Object) dVar.locationTooFarHeader.getText()) + StringUtils.SPACE + ((Object) dVar.locationTooFarSubHeader.getText()), dVar.locationTooFarContentA11yView, dVar.locationTooFarContainer, dVar.locationTooFarButton);
        p pVar2 = this.viewModel;
        if (pVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            pVar = pVar2;
        }
        if (overrideContent == null || (string = overrideContent.getSubHeader()) == null) {
            string = getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_location_too_far_away_sub_header);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        pVar.U(string);
    }

    private final void setHeader(String header) {
        boolean z = header == null || header.length() == 0;
        this.displayHeader = !z;
        zp.h hVar = null;
        if (z) {
            zp.h hVar2 = this.binding;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hVar = hVar2;
            }
            hVar.locationValidatorHeader.hide();
            return;
        }
        zp.h hVar3 = this.binding;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hVar = hVar3;
        }
        SnowballHeader snowballHeader = hVar.locationValidatorHeader;
        snowballHeader.setHeaderTitle(header);
        snowballHeader.setScreenTitleContentDescriptionWithoutHeading(getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_a11y_header, new Object[]{header}));
        LocationValidatorParams locationValidatorParams = this.params;
        if (locationValidatorParams != null && locationValidatorParams.getShowDismissIcon()) {
            snowballHeader.setNavigationIcon(com.disney.wdpro.fnb.commons.d.ic_close);
            snowballHeader.getToolbar().setNavigationContentDescription(getString(com.disney.wdpro.fnb.commons.h.android_fnb_commons_dismiss_button));
            snowballHeader.getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.geolocation.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.J0(this.a, view);
                }
            });
        }
        snowballHeader.show();
        Intrinsics.checkNotNull(snowballHeader);
    }

    private final void showLoadingScreen() {
        registerForLocationUpdates();
        hideHeader();
        zp.h hVar = this.binding;
        zp.h hVar2 = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        ViewExtKt.j(hVar.locationLoadingLayout.loaderContainer);
        if (this.loadingInvisible) {
            zp.h hVar3 = this.binding;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                hVar2 = hVar3;
            }
            hVar2.locationValidatorFragmentContainer.setBackgroundColor(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(j jVar, Float f, View view) {
        p pVar = jVar.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.N();
        jVar.M0(cq.b.TooFar, f);
    }

    private final void u0(ContentModel overrideContent) {
        if (overrideContent != null) {
            D0(overrideContent);
        }
        zp.h hVar = this.binding;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        zp.e eVar = hVar.preciseLocationDisabledLayout;
        ViewExtKt.j(eVar.preciseLocationDisableContainer);
        eVar.preciseLocationDisabledButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.fnb.commons.geolocation.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                j.v0(this.a, view);
            }
        });
        F0(((Object) eVar.preciseLocationDisabledHeader.getText()) + StringUtils.SPACE + ((Object) eVar.preciseLocationDisabledSubHeader.getText()), eVar.preciseLocationContentA11yView, eVar.preciseLocationDisableContainer, eVar.preciseLocationDisabledButton);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(j jVar, View view) {
        if (!jVar.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION")) {
            jVar.B0();
        } else {
            jVar.permissionRequestForPreciseLocation = true;
            jVar.requestLocationPermission();
        }
    }

    private final void w0() {
        zp.h hVar = this.binding;
        zp.h hVar2 = null;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar = null;
        }
        ViewExtKt.i(hVar.locationServicesDisabledLayout.locationServicesDisableContainer);
        zp.h hVar3 = this.binding;
        if (hVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar3 = null;
        }
        ViewExtKt.i(hVar3.locationTooFarAwayLayout.locationTooFarContainer);
        zp.h hVar4 = this.binding;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            hVar4 = null;
        }
        ViewExtKt.i(hVar4.preciseLocationDisabledLayout.preciseLocationDisableContainer);
        zp.h hVar5 = this.binding;
        if (hVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hVar2 = hVar5;
        }
        ViewExtKt.i(hVar2.locationLoadingLayout.loaderContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit x0(j jVar, p.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        jVar.o0(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(j jVar, Map map) {
        Intrinsics.checkNotNullParameter(map, "it");
        p pVar = jVar.viewModel;
        if (pVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            pVar = null;
        }
        pVar.A(map, Build.VERSION.SDK_INT >= 31, com.disney.wdpro.fnb.commons.util.h.b(jVar.getContext()), com.disney.wdpro.fnb.commons.util.h.i(jVar.getContext()), jVar.permissionRequestForPreciseLocation);
    }

    public final void L0(@NotNull aq.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.locationValidatorSubComponent = dVar;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.l getLocationMonitor() {
        com.disney.wdpro.commons.monitor.l lVar = this.locationMonitor;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationMonitor");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<p> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<p> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final aq.d i0() {
        aq.d dVar = this.locationValidatorSubComponent;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationValidatorSubComponent");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        initObservers();
        n0(this, false, 1, null);
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.di.FnbCommonsComponentProvider");
        L0(((aq.c) applicationContext).i().b());
        i0().b(this);
        requireActivity().getOnBackPressedDispatcher().g(this, new c());
    }

    @Override // com.disney.wdpro.fnb.commons.a
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initViewModel();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(LOCATION_VALIDATOR_PARAMS)) {
            return;
        }
        this.params = (LocationValidatorParams) arguments.getParcelable(LOCATION_VALIDATOR_PARAMS);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        boolean z;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        zp.h hVarC = zp.h.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(hVarC, "inflate(...)");
        this.binding = hVarC;
        LocationValidatorParams locationValidatorParams = this.params;
        if (locationValidatorParams != null) {
            z = locationValidatorParams.getLoadingInvisible();
        }
        this.loadingInvisible = z;
        zp.h hVar = null;
        if (z) {
            zp.h hVar2 = this.binding;
            if (hVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hVar2 = null;
            }
            hVar2.locationLoadingLayout.loaderContainer.setAlpha(0.0f);
            zp.h hVar3 = this.binding;
            if (hVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                hVar3 = null;
            }
            hVar3.locationValidatorFragmentContainer.setBackgroundColor(0);
        }
        LocationValidatorParams locationValidatorParams2 = this.params;
        setHeader(locationValidatorParams2 != null ? locationValidatorParams2.getSnowBallHeaderText() : null);
        zp.h hVar4 = this.binding;
        if (hVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            hVar = hVar4;
        }
        ConstraintLayout root = hVar.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (this.settingsAppOpened) {
            return;
        }
        N0(this, this.locationResult, null, 2, null);
    }

    @Subscribe
    public final void onLocationUpdate(@NotNull com.disney.wdpro.commons.monitor.m.d event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Location locationA = event.a();
        Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
        A0(locationA, new Throwable());
    }

    @Override // com.disney.wdpro.fnb.commons.a
    public void onResume() {
        super.onResume();
        if (!this.settingsAppOpened || getContext() == null) {
            return;
        }
        this.settingsAppOpened = false;
        m0(true);
    }

    @Override // com.disney.wdpro.fnb.commons.a
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean(SETTINGS_APP_OPENED_KEY, this.settingsAppOpened);
        outState.putInt(LOCATION_RESULT_ORDINAL, this.locationResult.ordinal());
    }

    public void onViewStateRestored(@Nullable Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        if (savedInstanceState != null) {
            this.settingsAppOpened = savedInstanceState.getBoolean(SETTINGS_APP_OPENED_KEY);
            this.locationResult = cq.b.values()[savedInstanceState.getInt(LOCATION_RESULT_ORDINAL)];
        }
    }

    @Subscribe
    public final void z0(@NotNull com.disney.wdpro.commons.monitor.m.c event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Location locationA = event.a();
        Intrinsics.checkNotNullExpressionValue(locationA, "getLocation(...)");
        A0(locationA, new Throwable());
    }
}
