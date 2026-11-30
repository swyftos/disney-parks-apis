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
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.p001activity.OnBackPressedCallback;
import androidx.p001activity.OnBackPressedDispatcher;
import androidx.p001activity.result.ActivityResultLauncher;
import androidx.p001activity.result.ActivityResultRegistry;
import androidx.p001activity.result.IntentSenderRequest;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.deeplink.DeepLinkUtils;
import com.disney.wdpro.commons.permissions.BluetoothPermissionLauncher;
import com.disney.wdpro.commons.permissions.LocationPermissionLauncher;
import com.disney.wdpro.commons.permissions.NotificationsPermissionLauncher;
import com.disney.wdpro.commons.permissions.PermissionLauncher;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.viewmodels.ViewModelFragment;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.facility.feature.permissions.model.GradientDirection;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.permissions.BluetoothServiceLauncher;
import com.disney.wdpro.support.permissions.LocationServiceLauncher;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import com.disney.wdpro.support.util.ViewUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FtueFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 k*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0002lkB\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u000bJ9\u0010#\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0010\u0010\"\u001a\f0!R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0014¢\u0006\u0004\b(\u0010\u000bJ\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0004¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u000eH\u0004¢\u0006\u0004\b3\u0010\u000bJ\u000f\u00104\u001a\u00020\u000eH\u0016¢\u0006\u0004\b4\u0010\u000bJ\u000f\u00105\u001a\u00020\u000eH\u0016¢\u0006\u0004\b5\u0010\u000bJ\u000f\u00106\u001a\u00020\fH\u0016¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b8\u00109R\"\u0010;\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010B\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR(\u0010P\u001a\b\u0012\u0004\u0012\u00020%0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR.\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010S\"\u0004\bY\u0010UR(\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b[\u0010Q\u001a\u0004\b\\\u0010S\"\u0004\b]\u0010UR.\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b^\u0010Q\u001a\u0004\b_\u0010S\"\u0004\b`\u0010UR.\u0010a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0V0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\ba\u0010Q\u001a\u0004\bb\u0010S\"\u0004\bc\u0010UR(\u0010d\u001a\b\u0012\u0004\u0012\u00020\f0O8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bd\u0010Q\u001a\u0004\be\u0010S\"\u0004\bf\u0010UR\u0014\u0010j\u001a\u00020g8&X¦\u0004¢\u0006\u0006\u001a\u0004\bh\u0010i¨\u0006m"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueFragment;", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "T", "Lcom/disney/wdpro/commons/viewmodels/ViewModelFragment;", "Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/BluetoothPermissionLauncher;", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/LocationPermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/PermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/NotificationsPermissionLauncher;", "<init>", "()V", "", "url", "", "navigateDeepLink", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onActivityCreated", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "Landroid/widget/TextView;", "button", "Lcom/disney/wdpro/support/ftue/ActionModel;", "action", "", "isComplete", "Lcom/disney/wdpro/support/ftue/FtueFragment$ButtonStyle;", "style", "setActionButtonContent", "(Landroid/widget/TextView;Lcom/disney/wdpro/support/ftue/ActionModel;ZLcom/disney/wdpro/support/ftue/FtueFragment$ButtonStyle;)V", "Landroid/content/Intent;", "buildStepByStepIntent", "()Landroid/content/Intent;", "observeLiveData", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "gradient", "Landroid/graphics/drawable/GradientDrawable;", "createGradientDrawable", "(Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;)Landroid/graphics/drawable/GradientDrawable;", "Lcom/disney/wdpro/support/dashboard/CTA;", "cta", "isDeniedPermanently", "callAction", "(Lcom/disney/wdpro/support/dashboard/CTA;Z)V", "dismiss", "onResume", "onStop", "getAnalyticsPageName", "()Ljava/lang/String;", "isLocationCheckBox", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "getFtueActionHelper", "()Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "setFtueActionHelper", "(Lcom/disney/wdpro/support/ftue/FtueActionHelper;)V", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "getPermissionsUtil", "()Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/PermissionsUtil;)V", "Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "launcherRegistration", "Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "getLauncherRegistration", "()Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "setLauncherRegistration", "(Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;)V", "Landroidx/activity/result/ActivityResultLauncher;", "bluetoothServiceLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "getBluetoothServiceLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "setBluetoothServiceLauncher", "(Landroidx/activity/result/ActivityResultLauncher;)V", "", "bluetoothPermissionLauncher", "getBluetoothPermissionLauncher", "setBluetoothPermissionLauncher", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "setLocationServiceLauncher", "locationPermissionLauncher", "getLocationPermissionLauncher", "setLocationPermissionLauncher", "permissionLauncher", "getPermissionLauncher", "setPermissionLauncher", "notificationsPermissionLauncher", "getNotificationsPermissionLauncher", "setNotificationsPermissionLauncher", "Lcom/disney/wdpro/support/ftue/ViewAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/ViewAnimator;", "animator", "Companion", "ButtonStyle", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class FtueFragment<T extends FtueViewModel> extends ViewModelFragment<T> implements BluetoothServiceLauncher, BluetoothPermissionLauncher, LocationServiceLauncher, LocationPermissionLauncher, PermissionLauncher, NotificationsPermissionLauncher {
    public ActivityResultLauncher<String[]> bluetoothPermissionLauncher;
    public ActivityResultLauncher<Intent> bluetoothServiceLauncher;

    @Inject
    public FtueActionHelper ftueActionHelper;

    @Inject
    @Named("launcherRegistration")
    public ActivityResultLauncherRegistration launcherRegistration;
    public ActivityResultLauncher<String[]> locationPermissionLauncher;
    public ActivityResultLauncher<IntentSenderRequest> locationServiceLauncher;
    public ActivityResultLauncher<String> notificationsPermissionLauncher;
    public ActivityResultLauncher<String[]> permissionLauncher;

    @Inject
    public PermissionsUtil permissionsUtil;

    /* JADX INFO: compiled from: FtueFragment.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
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

    public abstract ViewAnimator getAnimator();

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ FtueViewModel access$getViewModel(FtueFragment ftueFragment) {
        return (FtueViewModel) ftueFragment.getViewModel();
    }

    @Override // com.disney.wdpro.commons.permissions.ResultLauncher
    public Context asContext() {
        return BluetoothServiceLauncher.DefaultImpls.asContext(this);
    }

    public final FtueActionHelper getFtueActionHelper() {
        Intrinsics.throwUninitializedPropertyAccessException("ftueActionHelper");
        return null;
    }

    public final PermissionsUtil getPermissionsUtil() {
        PermissionsUtil permissionsUtil = this.permissionsUtil;
        if (permissionsUtil != null) {
            return permissionsUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public final ActivityResultLauncherRegistration getLauncherRegistration() {
        ActivityResultLauncherRegistration activityResultLauncherRegistration = this.launcherRegistration;
        if (activityResultLauncherRegistration != null) {
            return activityResultLauncherRegistration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    @Override // com.disney.wdpro.support.permissions.BluetoothServiceLauncher
    public ActivityResultLauncher<Intent> getBluetoothServiceLauncher() {
        ActivityResultLauncher<Intent> activityResultLauncher = this.bluetoothServiceLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothServiceLauncher");
        return null;
    }

    public void setBluetoothServiceLauncher(ActivityResultLauncher<Intent> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.bluetoothServiceLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.commons.permissions.BluetoothPermissionLauncher
    public ActivityResultLauncher<String[]> getBluetoothPermissionLauncher() {
        ActivityResultLauncher<String[]> activityResultLauncher = this.bluetoothPermissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    public void setBluetoothPermissionLauncher(ActivityResultLauncher<String[]> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.bluetoothPermissionLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.support.permissions.LocationServiceLauncher
    public ActivityResultLauncher<IntentSenderRequest> getLocationServiceLauncher() {
        ActivityResultLauncher<IntentSenderRequest> activityResultLauncher = this.locationServiceLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public void setLocationServiceLauncher(ActivityResultLauncher<IntentSenderRequest> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.locationServiceLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.commons.permissions.LocationPermissionLauncher
    public ActivityResultLauncher<String[]> getLocationPermissionLauncher() {
        ActivityResultLauncher<String[]> activityResultLauncher = this.locationPermissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    public void setLocationPermissionLauncher(ActivityResultLauncher<String[]> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.locationPermissionLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.commons.permissions.PermissionLauncher
    public ActivityResultLauncher<String[]> getPermissionLauncher() {
        ActivityResultLauncher<String[]> activityResultLauncher = this.permissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionLauncher");
        return null;
    }

    public void setPermissionLauncher(ActivityResultLauncher<String[]> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.permissionLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.commons.permissions.NotificationsPermissionLauncher
    public ActivityResultLauncher<String> getNotificationsPermissionLauncher() {
        ActivityResultLauncher<String> activityResultLauncher = this.notificationsPermissionLauncher;
        if (activityResultLauncher != null) {
            return activityResultLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

    public void setNotificationsPermissionLauncher(ActivityResultLauncher<String> activityResultLauncher) {
        Intrinsics.checkNotNullParameter(activityResultLauncher, "<set-?>");
        this.notificationsPermissionLauncher = activityResultLauncher;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        OnBackPressedDispatcher dispatcher;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity == null || (dispatcher = activity.getDispatcher()) == null) {
            return;
        }
        dispatcher.addCallback(this, new OnBackPressedCallback(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.onCreate.1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                this.this$0 = this;
            }

            @Override // androidx.p001activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                FtueFragment.access$getViewModel(this.this$0).onBackPressed();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        requireActivity().setResult(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeLiveData();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        final Function1<Map<String, ? extends Boolean>, Boolean> function1 = new Function1<Map<String, ? extends Boolean>, Boolean>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment$onStart$permissionResultChecker$1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Map<String, ? extends Boolean> map) {
                return invoke2((Map<String, Boolean>) map);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Boolean invoke2(Map<String, Boolean> isGranted) {
                Intrinsics.checkNotNullParameter(isGranted, "isGranted");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<Map.Entry<String, Boolean>> setEntrySet = isGranted.entrySet();
                BaseFragment baseFragment = this.this$0;
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), Boolean.valueOf(baseFragment.shouldShowRequestPermissionRationale((String) entry.getKey())));
                }
                return Boolean.valueOf(FtueFragment.access$getViewModel(this.this$0).onRequestPermissionsResult(isGranted, linkedHashMap));
            }
        };
        ActivityResultLauncherRegistration launcherRegistration = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "requireActivity().activityResultRegistry");
        setBluetoothServiceLauncher(ActivityResultLauncherRegistration.createBluetoothServiceLauncher$default(launcherRegistration, this, viewLifecycleOwner, activityResultRegistry, null, 8, null));
        ActivityResultLauncherRegistration launcherRegistration2 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry2 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry2, "requireActivity().activityResultRegistry");
        setBluetoothPermissionLauncher(launcherRegistration2.createBluetoothPermissionLauncher(this, viewLifecycleOwner2, activityResultRegistry2, function1));
        ActivityResultLauncherRegistration launcherRegistration3 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry3 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry3, "requireActivity().activityResultRegistry");
        setLocationServiceLauncher(ActivityResultLauncherRegistration.createLocationServiceLauncher$default(launcherRegistration3, this, viewLifecycleOwner3, activityResultRegistry3, null, 8, null));
        ActivityResultLauncherRegistration launcherRegistration4 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry4 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry4, "requireActivity().activityResultRegistry");
        setLocationPermissionLauncher(launcherRegistration4.createLocationPermissionLauncher(this, viewLifecycleOwner4, activityResultRegistry4, function1));
        ActivityResultLauncherRegistration launcherRegistration5 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry5 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry5, "requireActivity().activityResultRegistry");
        setNotificationsPermissionLauncher(launcherRegistration5.createNotificationsPermissionLauncher(this, viewLifecycleOwner5, activityResultRegistry5, new Function1<Boolean, Boolean>() { // from class: com.disney.wdpro.support.ftue.FtueFragment.onStart.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Boolean bool) {
                return invoke(bool.booleanValue());
            }

            public final Boolean invoke(boolean z) {
                return function1.invoke(MapsKt.mapOf(TuplesKt.to(Permissions.NOTIFICATIONS.getPermissionName(), Boolean.valueOf(z))));
            }
        }));
        ActivityResultLauncherRegistration launcherRegistration6 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry6 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry6, "requireActivity().activityResultRegistry");
        setPermissionLauncher(launcherRegistration6.createPermissionLauncher(viewLifecycleOwner6, activityResultRegistry6, new Function1<Map<String, ? extends Boolean>, Unit>() { // from class: com.disney.wdpro.support.ftue.FtueFragment.onStart.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
                invoke2((Map<String, Boolean>) map);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Map<String, Boolean> isGranted) {
                Intrinsics.checkNotNullParameter(isGranted, "isGranted");
                function1.invoke(isGranted);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setActionButtonContent(TextView button, ActionModel action, boolean isComplete, FtueFragment<T>.ButtonStyle style) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(style, "style");
        style.apply(button, action, isComplete);
        if (isComplete) {
            getAnimator().animateViewChange(button, new Function0<Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.setActionButtonContent.1
                final /* synthetic */ FtueFragment<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FtueFragment.access$getViewModel(this.this$0).completedAnimationFinished();
                }
            });
        }
    }

    protected Intent buildStepByStepIntent() {
        Intent intent = new Intent(getContext(), (Class<?>) FtueActivity.class);
        intent.setAction("ftue_step_by_step");
        intent.putExtra("feature", getViewModel().getFtueLob().getId());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateDeepLink(String url) {
        if (Patterns.WEB_URL.matcher(url).matches()) {
            this.childNavigator.to(Uri.parse(url)).launchWithImplicitIntent().navigate();
            return;
        }
        Navigator navigator = this.childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        navigator.to(DeepLinkUtils.addDeepLinkSchema(contextRequireContext, url)).navigate();
    }

    protected void observeLiveData() {
        getViewModel().getHasLocation().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.getPermissionsUtil().notifyHasLocation();
            }
        }));
        getViewModel().getOnSuccess().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.2
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                FtueFragment<T> ftueFragment = this.this$0;
                Intrinsics.checkNotNullExpressionValue(it, "it");
                ftueFragment.navigateDeepLink(it);
            }
        }));
        getViewModel().getResult().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<Integer, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.3
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer it) {
                FragmentActivity fragmentActivityRequireActivity = this.this$0.requireActivity();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                fragmentActivityRequireActivity.setResult(it.intValue());
            }
        }));
        getViewModel().getFinish().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.4
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }));
        getViewModel().getIsDismissed().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.5
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.dismiss();
            }
        }));
        getViewModel().getPermanentlyDenied().observe(getViewLifecycleOwner(), new FtueFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.6
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                FtueFragment<T> ftueFragment = this.this$0;
                ftueFragment.startActivity(ftueFragment.buildStepByStepIntent());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final GradientDrawable createGradientDrawable(GradientModel gradient) {
        GradientDrawable.Orientation orientation;
        Intrinsics.checkNotNullParameter(gradient, "gradient");
        GradientDirection direction = gradient.getDirection();
        int i = direction == null ? -1 : WhenMappings.$EnumSwitchMapping$0[direction.ordinal()];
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

    public static /* synthetic */ void callAction$default(FtueFragment ftueFragment, CTA cta, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: callAction");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        ftueFragment.callAction(cta, z);
    }

    public void callAction(CTA cta, boolean isDeniedPermanently) {
        Intrinsics.checkNotNullParameter(cta, "cta");
        if (cta.getAction() instanceof Action.DeepLink) {
            if (Intrinsics.areEqual(getViewModel().getLocationRequested().getValue(), Boolean.TRUE) && isLocationCheckBox(((Action.DeepLink) cta.getAction()).getUrl())) {
                startActivity(buildStepByStepIntent());
                return;
            }
            try {
                getFtueActionHelper();
                ((Action.DeepLink) cta.getAction()).getUrl();
                throw null;
            } catch (IllegalStateException e) {
                startActivity(buildStepByStepIntent());
                DLog.e(1, e, "We are not able to request permissions + " + ((Action.DeepLink) cta.getAction()).getUrl(), new Object[0]);
            }
        }
        getViewModel().trackAction(cta.getDynamicAnalytics());
    }

    protected final void dismiss() {
        View view = getView();
        if (view != null) {
            getAnimator().exit(view, new Function0<Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment$dismiss$1$1
                final /* synthetic */ FtueFragment<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    FragmentActivity activity = this.this$0.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                    FragmentActivity activity2 = this.this$0.getActivity();
                    if (activity2 != null) {
                        activity2.overridePendingTransition(0, 0);
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: FtueFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueFragment$ButtonStyle;", "", "withCheckbox", "", "(Lcom/disney/wdpro/support/ftue/FtueFragment;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "apply", "", "button", "Landroid/widget/TextView;", "action", "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "disney-support-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ButtonStyle {
        private final Integer withCheckbox;

        public ButtonStyle(Integer num) {
            this.withCheckbox = num;
        }

        public /* synthetic */ ButtonStyle(FtueFragment ftueFragment, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num);
        }

        public final void apply(TextView button, ActionModel action, boolean isComplete) {
            Intrinsics.checkNotNullParameter(button, "button");
            Intrinsics.checkNotNullParameter(action, "action");
            if (isComplete) {
                ViewUtilKt.setTextView(button, action.getActionComplete().getText());
                if (this.withCheckbox != null) {
                    button.setEnabled(false);
                    button.setCompoundDrawablesWithIntrinsicBounds(this.withCheckbox.intValue(), 0, 0, 0);
                    button.setCompoundDrawablePadding(ViewUtil.convertDpToPixel(10.0f, button.getContext()));
                    return;
                }
                return;
            }
            ViewUtilKt.setTextView(button, action.getActionIncomplete().getText());
            if (this.withCheckbox != null) {
                button.setEnabled(true);
                button.getBackground().setColorFilter(null);
                button.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            }
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().onResume();
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        getBluetoothPermissionLauncher().unregister();
        getBluetoothServiceLauncher().unregister();
        getLocationPermissionLauncher().unregister();
        getLocationServiceLauncher().unregister();
        getNotificationsPermissionLauncher().unregister();
        getPermissionLauncher().unregister();
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final boolean isLocationCheckBox(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String lowerCase = url.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "location", false, 2, (Object) null);
    }
}
