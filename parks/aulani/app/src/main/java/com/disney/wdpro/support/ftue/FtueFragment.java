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
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.deeplink.DeepLinkUtils;
import com.disney.wdpro.commons.permissions.BluetoothPermissionLauncher;
import com.disney.wdpro.commons.permissions.LocationPermissionLauncher;
import com.disney.wdpro.commons.permissions.NotificationsPermissionLauncher;
import com.disney.wdpro.commons.permissions.PermissionLauncher;
import com.disney.wdpro.commons.permissions.Permissions;
import com.disney.wdpro.commons.viewmodels.ViewModelFragment;
import com.disney.wdpro.facility.feature.permissions.model.GradientDirection;
import com.disney.wdpro.facility.feature.permissions.model.GradientModel;
import com.disney.wdpro.support.SupportConstantsKt;
import com.disney.wdpro.support.activityresult.ActivityResultLauncherRegistration;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.ftue.FtueViewModel;
import com.disney.wdpro.support.permissions.BluetoothServiceLauncher;
import com.disney.wdpro.support.permissions.LocationServiceLauncher;
import com.disney.wdpro.support.permissions.PermissionsUtil;
import com.disney.wdpro.support.util.AnalyticsConstants;
import com.disney.wdpro.support.util.ViewUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ImagesContract;
import com.tekartik.sqflite.Constant;
import java.util.Iterator;
import java.util.LinkedHashMap;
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

/* JADX INFO: compiled from: FtueFragment.kt */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t:\u0001_B\u0005¢\u0006\u0002\u0010\nJ\b\u0010<\u001a\u00020\u0018H\u0014J\u001a\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\b\b\u0002\u0010A\u001a\u00020;H\u0016J\u0010\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EH\u0004J\b\u0010F\u001a\u00020>H\u0004J\b\u0010G\u001a\u00020\u0012H\u0016J\u0015\u0010H\u001a\u00028\u00002\u0006\u0010I\u001a\u00020JH&¢\u0006\u0002\u0010KJ\u0010\u0010L\u001a\u00020>2\u0006\u0010M\u001a\u00020\u0012H\u0002J\b\u0010N\u001a\u00020>H\u0014J\u0012\u0010O\u001a\u00020>2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\u0012\u0010R\u001a\u00020>2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J\b\u0010S\u001a\u00020>H\u0016J\u001a\u0010T\u001a\u00020>2\u0006\u0010U\u001a\u00020V2\b\u0010P\u001a\u0004\u0018\u00010QH\u0016J2\u0010W\u001a\u00020>2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[2\u0006\u0010\\\u001a\u00020;2\u0010\u0010]\u001a\f0^R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004R\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR&\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010!\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R&\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R \u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0014\"\u0004\b-\u0010\u0016R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00120\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0014\"\u0004\b0\u0010\u0016R&\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0096.¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0014\"\u0004\b3\u0010\u0016R\u001e\u00104\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueFragment;", "T", "Lcom/disney/wdpro/support/ftue/FtueViewModel;", "Lcom/disney/wdpro/commons/viewmodels/ViewModelFragment;", "Lcom/disney/wdpro/support/permissions/BluetoothServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/BluetoothPermissionLauncher;", "Lcom/disney/wdpro/support/permissions/LocationServiceLauncher;", "Lcom/disney/wdpro/commons/permissions/LocationPermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/PermissionLauncher;", "Lcom/disney/wdpro/commons/permissions/NotificationsPermissionLauncher;", "()V", "animator", "Lcom/disney/wdpro/support/ftue/ViewAnimator;", "getAnimator", "()Lcom/disney/wdpro/support/ftue/ViewAnimator;", "bluetoothPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "getBluetoothPermissionLauncher", "()Landroidx/activity/result/ActivityResultLauncher;", "setBluetoothPermissionLauncher", "(Landroidx/activity/result/ActivityResultLauncher;)V", "bluetoothServiceLauncher", "Landroid/content/Intent;", "getBluetoothServiceLauncher", "setBluetoothServiceLauncher", "ftueActionHelper", "Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "getFtueActionHelper", "()Lcom/disney/wdpro/support/ftue/FtueActionHelper;", "setFtueActionHelper", "(Lcom/disney/wdpro/support/ftue/FtueActionHelper;)V", SupportConstantsKt.LAUNCHER_REGISTRATION, "Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "getLauncherRegistration", "()Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;", "setLauncherRegistration", "(Lcom/disney/wdpro/support/activityresult/ActivityResultLauncherRegistration;)V", "locationPermissionLauncher", "getLocationPermissionLauncher", "setLocationPermissionLauncher", "locationServiceLauncher", "Landroidx/activity/result/IntentSenderRequest;", "getLocationServiceLauncher", "setLocationServiceLauncher", "notificationsPermissionLauncher", "getNotificationsPermissionLauncher", "setNotificationsPermissionLauncher", "permissionLauncher", "getPermissionLauncher", "setPermissionLauncher", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "getPermissionsUtil", "()Lcom/disney/wdpro/support/permissions/PermissionsUtil;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/PermissionsUtil;)V", Constant.PARAM_RESULT, "", "buildStepByStepIntent", "callAction", "", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "isDeniedPermanently", "createGradientDrawable", "Landroid/graphics/drawable/GradientDrawable;", "gradient", "Lcom/disney/wdpro/facility/feature/permissions/model/GradientModel;", "dismiss", "getAnalyticsPageName", "getOrCreateViewModel", "factory", "Landroidx/lifecycle/ViewModelProvider$Factory;", "(Landroidx/lifecycle/ViewModelProvider$Factory;)Lcom/disney/wdpro/support/ftue/FtueViewModel;", "navigateDeepLink", ImagesContract.URL, "observeLiveData", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onResume", "onViewCreated", "view", "Landroid/view/View;", "setActionButtonContent", "button", "Landroid/widget/TextView;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", TtmlNode.TAG_STYLE, "Lcom/disney/wdpro/support/ftue/FtueFragment$ButtonStyle;", "ButtonStyle", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class FtueFragment<T extends FtueViewModel> extends ViewModelFragment<T> implements BluetoothServiceLauncher, BluetoothPermissionLauncher, LocationServiceLauncher, LocationPermissionLauncher, PermissionLauncher, NotificationsPermissionLauncher {
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public ActivityResultLauncher<String[]> bluetoothPermissionLauncher;
    public ActivityResultLauncher<Intent> bluetoothServiceLauncher;

    @Inject
    public FtueActionHelper ftueActionHelper;

    @Inject
    @Named(SupportConstantsKt.LAUNCHER_REGISTRATION)
    public ActivityResultLauncherRegistration launcherRegistration;
    public ActivityResultLauncher<String[]> locationPermissionLauncher;
    public ActivityResultLauncher<IntentSenderRequest> locationServiceLauncher;
    public ActivityResultLauncher<String> notificationsPermissionLauncher;
    public ActivityResultLauncher<String[]> permissionLauncher;

    @Inject
    public PermissionsUtil permissionsUtil;
    private boolean result;

    /* JADX INFO: compiled from: FtueFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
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

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    public View _$_findCachedViewById(int i) {
        View viewFindViewById;
        Map<Integer, View> map = this._$_findViewCache;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    public abstract ViewAnimator getAnimator();

    /* JADX INFO: renamed from: getOrCreateViewModel */
    public abstract T m105getOrCreateViewModel(ViewModelProvider.Factory factory);

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public static final /* synthetic */ FtueViewModel access$getViewModel(FtueFragment ftueFragment) {
        return (FtueViewModel) ftueFragment.getViewModel();
    }

    public Context asContext() {
        return BluetoothServiceLauncher.DefaultImpls.asContext(this);
    }

    public final FtueActionHelper getFtueActionHelper() {
        FtueActionHelper ftueActionHelper = this.ftueActionHelper;
        if (ftueActionHelper != null) {
            return ftueActionHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("ftueActionHelper");
        return null;
    }

    public final void setFtueActionHelper(FtueActionHelper ftueActionHelper) {
        Intrinsics.checkNotNullParameter(ftueActionHelper, "<set-?>");
        this.ftueActionHelper = ftueActionHelper;
    }

    public final PermissionsUtil getPermissionsUtil() {
        PermissionsUtil permissionsUtil = this.permissionsUtil;
        if (permissionsUtil != null) {
            return permissionsUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public final void setPermissionsUtil(PermissionsUtil permissionsUtil) {
        Intrinsics.checkNotNullParameter(permissionsUtil, "<set-?>");
        this.permissionsUtil = permissionsUtil;
    }

    public final ActivityResultLauncherRegistration getLauncherRegistration() {
        ActivityResultLauncherRegistration activityResultLauncherRegistration = this.launcherRegistration;
        if (activityResultLauncherRegistration != null) {
            return activityResultLauncherRegistration;
        }
        Intrinsics.throwUninitializedPropertyAccessException(SupportConstantsKt.LAUNCHER_REGISTRATION);
        return null;
    }

    public final void setLauncherRegistration(ActivityResultLauncherRegistration activityResultLauncherRegistration) {
        Intrinsics.checkNotNullParameter(activityResultLauncherRegistration, "<set-?>");
        this.launcherRegistration = activityResultLauncherRegistration;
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

    public void onCreate(Bundle savedInstanceState) {
        OnBackPressedDispatcher onBackPressedDispatcher;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity == null || (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.addCallback((LifecycleOwner) this, new OnBackPressedCallback(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.onCreate.1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
                this.this$0 = this;
            }

            public void handleOnBackPressed() {
                FtueFragment.access$getViewModel(this.this$0).onBackPressed();
            }
        });
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        requireActivity().setResult(0);
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        observeLiveData();
        final Function1<Map<String, ? extends Boolean>, Boolean> function1 = new Function1<Map<String, ? extends Boolean>, Boolean>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment$onViewCreated$permissionResultChecker$1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public final Boolean invoke(Map<String, Boolean> map) {
                Intrinsics.checkNotNullParameter(map, "isGranted");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Set<Map.Entry<String, Boolean>> setEntrySet = map.entrySet();
                FtueFragment<T> ftueFragment = this.this$0;
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    linkedHashMap.put(entry.getKey(), Boolean.valueOf(ftueFragment.shouldShowRequestPermissionRationale((String) entry.getKey())));
                }
                return Boolean.valueOf(FtueFragment.access$getViewModel(this.this$0).onRequestPermissionsResult(map, linkedHashMap));
            }
        };
        ActivityResultLauncherRegistration launcherRegistration = getLauncherRegistration();
        FtueFragment<T> ftueFragment = this;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry, "requireActivity().activityResultRegistry");
        setBluetoothServiceLauncher(ActivityResultLauncherRegistration.createBluetoothServiceLauncher$default(launcherRegistration, ftueFragment, viewLifecycleOwner, activityResultRegistry, null, 8, null));
        ActivityResultLauncherRegistration launcherRegistration2 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry2 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry2, "requireActivity().activityResultRegistry");
        setBluetoothPermissionLauncher(launcherRegistration2.createBluetoothPermissionLauncher(ftueFragment, viewLifecycleOwner2, activityResultRegistry2, function1));
        ActivityResultLauncherRegistration launcherRegistration3 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry3 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry3, "requireActivity().activityResultRegistry");
        setLocationServiceLauncher(ActivityResultLauncherRegistration.createLocationServiceLauncher$default(launcherRegistration3, ftueFragment, viewLifecycleOwner3, activityResultRegistry3, null, 8, null));
        ActivityResultLauncherRegistration launcherRegistration4 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry4 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry4, "requireActivity().activityResultRegistry");
        setLocationPermissionLauncher(launcherRegistration4.createLocationPermissionLauncher(ftueFragment, viewLifecycleOwner4, activityResultRegistry4, function1));
        ActivityResultLauncherRegistration launcherRegistration5 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry5 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry5, "requireActivity().activityResultRegistry");
        setNotificationsPermissionLauncher(launcherRegistration5.createNotificationsPermissionLauncher(ftueFragment, viewLifecycleOwner5, activityResultRegistry5, new Function1<Boolean, Boolean>() { // from class: com.disney.wdpro.support.ftue.FtueFragment.onViewCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Boolean) obj).booleanValue());
            }

            public final Boolean invoke(boolean z) {
                return (Boolean) function1.invoke(MapsKt.mapOf(TuplesKt.to(Permissions.NOTIFICATIONS.getPermissionName(), Boolean.valueOf(z))));
            }
        }));
        ActivityResultLauncherRegistration launcherRegistration6 = getLauncherRegistration();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "viewLifecycleOwner");
        ActivityResultRegistry activityResultRegistry6 = requireActivity().getActivityResultRegistry();
        Intrinsics.checkNotNullExpressionValue(activityResultRegistry6, "requireActivity().activityResultRegistry");
        setPermissionLauncher(launcherRegistration6.createPermissionLauncher(viewLifecycleOwner6, activityResultRegistry6, new Function1<Map<String, ? extends Boolean>, Unit>() { // from class: com.disney.wdpro.support.ftue.FtueFragment.onViewCreated.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Map<String, Boolean>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Map<String, Boolean> map) {
                Intrinsics.checkNotNullParameter(map, "isGranted");
                function1.invoke(map);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setActionButtonContent(TextView button, ActionModel action, boolean isComplete, FtueFragment<T>.ButtonStyle style) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
        Intrinsics.checkNotNullParameter(style, TtmlNode.TAG_STYLE);
        style.apply(button, action, isComplete);
        if (isComplete) {
            getAnimator().animateViewChange(button, new Function0<Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.setActionButtonContent.1
                final /* synthetic */ FtueFragment<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m89invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m89invoke() {
                    FtueFragment.access$getViewModel(this.this$0).completedAnimationFinished();
                }
            });
        }
    }

    protected Intent buildStepByStepIntent() {
        Intent intent = new Intent(getContext(), (Class<?>) FtueActivity.class);
        intent.setAction(FtueActivity.ACTION_START_STEP_BY_STEP);
        intent.putExtra(FtueActivity.EXTRA_LOB_ID, ((FtueViewModel) getViewModel()).getFtueLob().getId());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateDeepLink(String url) {
        if (Patterns.WEB_URL.matcher(url).matches()) {
            ((BaseFragment) this).childNavigator.to(Uri.parse(url)).launchWithImplicitIntent().navigate();
            return;
        }
        Navigator navigator = ((BaseFragment) this).childNavigator;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        navigator.to(DeepLinkUtils.addDeepLinkSchema(contextRequireContext, url)).navigate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$0(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    protected void observeLiveData() {
        LiveData<Boolean> hasLocation = ((FtueViewModel) getViewModel()).getHasLocation();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.1
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                this.this$0.getPermissionsUtil().notifyHasLocation();
            }
        };
        hasLocation.observe(viewLifecycleOwner, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda0
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$0(function1, obj);
            }
        });
        LiveData<String> onSuccess = ((FtueViewModel) getViewModel()).getOnSuccess();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        final Function1<String, Unit> function2 = new Function1<String, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.2
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                FtueFragment<T> ftueFragment = this.this$0;
                Intrinsics.checkNotNullExpressionValue(str, "it");
                ftueFragment.navigateDeepLink(str);
            }
        };
        onSuccess.observe(viewLifecycleOwner2, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$1(function2, obj);
            }
        });
        LiveData<Boolean> result = ((FtueViewModel) getViewModel()).getResult();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function3 = new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.3
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                FtueFragment<T> ftueFragment = this.this$0;
                Intrinsics.checkNotNullExpressionValue(bool, "it");
                ((FtueFragment) ftueFragment).result = bool.booleanValue();
                if (((FtueFragment) this.this$0).result) {
                    this.this$0.requireActivity().setResult(-1);
                }
            }
        };
        result.observe(viewLifecycleOwner3, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda2
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$2(function3, obj);
            }
        });
        LiveData<Boolean> finish = ((FtueViewModel) getViewModel()).getFinish();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function4 = new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.4
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        finish.observe(viewLifecycleOwner4, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$3(function4, obj);
            }
        });
        LiveData<Boolean> isDismissed = ((FtueViewModel) getViewModel()).getIsDismissed();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function5 = new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.5
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                this.this$0.dismiss();
            }
        };
        isDismissed.observe(viewLifecycleOwner5, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$4(function5, obj);
            }
        });
        LiveData<Boolean> permanentlyDenied = ((FtueViewModel) getViewModel()).getPermanentlyDenied();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        final Function1<Boolean, Unit> function6 = new Function1<Boolean, Unit>(this) { // from class: com.disney.wdpro.support.ftue.FtueFragment.observeLiveData.6
            final /* synthetic */ FtueFragment<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Boolean) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Boolean bool) {
                FtueFragment<T> ftueFragment = this.this$0;
                ftueFragment.startActivity(ftueFragment.buildStepByStepIntent());
            }
        };
        permanentlyDenied.observe(viewLifecycleOwner6, new Observer() { // from class: com.disney.wdpro.support.ftue.FtueFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                FtueFragment.observeLiveData$lambda$5(function6, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$1(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$2(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$3(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$4(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observeLiveData$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final GradientDrawable createGradientDrawable(GradientModel gradient) throws NoWhenBranchMatchedException {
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
        if ((cta.getAction() instanceof Action.DeepLink) && !getFtueActionHelper().callActionUrl(((Action.DeepLink) cta.getAction()).getUrl(), this, isDeniedPermanently) && ((Action.DeepLink) cta.getAction()).getUrl().length() > 0) {
            navigateDeepLink(((Action.DeepLink) cta.getAction()).getUrl());
        }
        ((FtueViewModel) getViewModel()).trackAction(cta.getDynamicAnalytics());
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

                public /* bridge */ /* synthetic */ Object invoke() {
                    m88invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m88invoke() {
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
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/support/ftue/FtueFragment$ButtonStyle;", "", "withCheckbox", "", "(Lcom/disney/wdpro/support/ftue/FtueFragment;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "apply", "", "button", "Landroid/widget/TextView;", AnalyticsConstants.ACTION, "Lcom/disney/wdpro/support/ftue/ActionModel;", "isComplete", "", "disney-support-lib_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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
            Intrinsics.checkNotNullParameter(action, AnalyticsConstants.ACTION);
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

    public void onResume() {
        super.onResume();
        ((FtueViewModel) getViewModel()).onResume();
    }

    public String getAnalyticsPageName() {
        return "ignore";
    }
}
