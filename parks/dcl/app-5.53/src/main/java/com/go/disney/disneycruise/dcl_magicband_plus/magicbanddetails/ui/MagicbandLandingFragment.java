package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.aligator.ScreenType;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.banner.MABannerAction;
import com.disney.wdpro.ma.support.banner.MABannerConfig;
import com.disney.wdpro.ma.support.banner.default.MADefaultBannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.MACoreCollectionExtensions;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.ui.views.MAIconWithTextCompoundView;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionToPixelTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MAPadding;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.extensions.MATextViewExtensions;
import com.disney.wdpro.ma.view_commons.extensions.MAViewPagerExtensions;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.support.dialog.Banner;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.DclViewModelFactory;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.dcl_magicband_plus.R$color;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.R$string;
import com.go.disney.disneycruise.dcl_magicband_plus.R$style;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.analytics.ManagementOptionsAnalytics;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.common.HawkeyeScaledPageTransformerFactory;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusBatteryInformation;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMagicBandPlusUiModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.HawkeyeMediaType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.adapter.HawkeyeMagicBandPlusAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.commons.LinkMoreBtnConfigurationKt;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.HawkeyeSharedManageScreenViewModel;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.HawkeyeManageDetailsSectionView;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.management_options.settings.HawkeyeSettingsModalActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeUpdateScreenParams;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pager.HawkeyePageTransformerConfiguration;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.pairing.HawkeyePairingFlowActivity;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.util.AlertDialog;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.location.GpsConnectionHelper;
import com.go.disney.disneycruise.navigation.OnBoardDclRouter;
import com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionToggleViewModel;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandConfiguration;
import com.go.disney.disneycruise.onboard.data.magicband.model.MagicBandDetails;
import com.go.disney.disneycruise.onboard.model.MagicBandLandingPageResponse;
import com.go.disney.disneycruise.widget.HeaderView;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MagicbandLandingFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000ð\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0088\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0002\u0088\u0002B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0007J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\u000f\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0007J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0007J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0007J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0007J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0007J\u0013\u0010+\u001a\u00020**\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.J\u0019\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J%\u00107\u001a\u00020\b2\u0006\u00103\u001a\u00020*2\f\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\b2\u0006\u0010\u001e\u001a\u000209H\u0002¢\u0006\u0004\b:\u0010;J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020\u001dH\u0003¢\u0006\u0004\b=\u0010 J\u0013\u0010>\u001a\u00020\u001a*\u00020\u001dH\u0003¢\u0006\u0004\b>\u0010?J2\u0010G\u001a\u00020\b2!\u0010F\u001a\u001d\u0012\u0013\u0012\u00110A¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0004\u0012\u00020E0@H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\bI\u0010\rJ\u0017\u0010J\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\bJ\u0010\rJ\u0017\u0010M\u001a\u00020\b2\u0006\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\b2\u0006\u0010L\u001a\u00020KH\u0003¢\u0006\u0004\bO\u0010NJ\u000f\u0010P\u001a\u00020\bH\u0002¢\u0006\u0004\bP\u0010\u0007J\u000f\u0010Q\u001a\u00020\bH\u0002¢\u0006\u0004\bQ\u0010\u0007J\u000f\u0010R\u001a\u00020\bH\u0002¢\u0006\u0004\bR\u0010\u0007J\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020*H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010\u0007J\u000f\u0010W\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010\u0007J\u000f\u0010X\u001a\u00020\bH\u0002¢\u0006\u0004\bX\u0010\u0007J\u0017\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020*H\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\nH\u0002¢\u0006\u0004\b\\\u0010.J\u000f\u0010]\u001a\u00020\nH\u0003¢\u0006\u0004\b]\u0010.J\u000f\u0010^\u001a\u00020\nH\u0002¢\u0006\u0004\b^\u0010.J\u000f\u0010_\u001a\u00020\nH\u0002¢\u0006\u0004\b_\u0010.J\u000f\u0010`\u001a\u00020\nH\u0002¢\u0006\u0004\b`\u0010.J\u000f\u0010a\u001a\u00020\nH\u0002¢\u0006\u0004\ba\u0010.J\u0017\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020bH\u0002¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\u001aH\u0002¢\u0006\u0004\bf\u0010\u001cJ\u0019\u0010i\u001a\u00020\b2\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bi\u0010jJ!\u0010k\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bk\u0010lJ-\u0010q\u001a\u0004\u0018\u00010\u00102\u0006\u0010n\u001a\u00020m2\b\u0010p\u001a\u0004\u0018\u00010o2\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bq\u0010rJ\u000f\u0010s\u001a\u00020\bH\u0016¢\u0006\u0004\bs\u0010\u0007J\u000f\u0010t\u001a\u00020\bH\u0016¢\u0006\u0004\bt\u0010\u0007J/\u0010x\u001a\u00020\b2\u0006\u0010u\u001a\u00020A2\u000e\u0010w\u001a\n\u0012\u0006\b\u0001\u0012\u00020*0v2\u0006\u0010L\u001a\u00020KH\u0017¢\u0006\u0004\bx\u0010yJ)\u0010}\u001a\u00020\b2\u0006\u0010u\u001a\u00020A2\u0006\u0010z\u001a\u00020A2\b\u0010|\u001a\u0004\u0018\u00010{H\u0017¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\b2\u0006\u0010c\u001a\u00020bH\u0007¢\u0006\u0004\b\u007f\u0010eR*\u0010\u0081\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u0088\u0001\u001a\u00030\u0087\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u0096\u0001\u001a\u00030\u0095\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010\u009d\u0001\u001a\u00030\u009c\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u009e\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b¡\u0001\u0010¢\u0001R*\u0010¤\u0001\u001a\u00030£\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R*\u0010«\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b«\u0001\u0010¬\u0001\u001a\u0006\b\u00ad\u0001\u0010®\u0001\"\u0006\b¯\u0001\u0010°\u0001R\u0019\u0010±\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0017\u0010^\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010²\u0001R\u0019\u0010³\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010²\u0001R1\u0010¶\u0001\u001a\n\u0012\u0005\u0012\u00030µ\u00010´\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R!\u0010À\u0001\u001a\u00030µ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R!\u0010Å\u0001\u001a\u00030Á\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÂ\u0001\u0010½\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Æ\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010²\u0001R\u0019\u0010Ç\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010²\u0001R'\u0010Ê\u0001\u001a\u0012\u0012\r\u0012\u000b É\u0001*\u0004\u0018\u00010{0{0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010Ë\u0001R'\u0010Ì\u0001\u001a\u0012\u0012\r\u0012\u000b É\u0001*\u0004\u0018\u00010{0{0È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010Ë\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Í\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001c\u0010Ñ\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\u001b\u0010Ó\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001c\u0010Ö\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001c\u0010Ù\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u001c\u0010Ü\u0001\u001a\u0005\u0018\u00010Û\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001c\u0010ß\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001c\u0010á\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010à\u0001R\u001c\u0010â\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bâ\u0001\u0010à\u0001R\u001c\u0010ä\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u001c\u0010æ\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010å\u0001R\u001c\u0010ç\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010å\u0001R\u001c\u0010è\u0001\u001a\u0005\u0018\u00010ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010å\u0001R\u001c\u0010é\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010à\u0001R\u001c\u0010ë\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010ì\u0001R\u001b\u0010í\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010Ô\u0001R\u001b\u0010î\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010Ô\u0001R\u001b\u0010ï\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010Ô\u0001R\u001c\u0010ñ\u0001\u001a\u0005\u0018\u00010ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u001c\u0010ó\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010à\u0001R\u001c\u0010õ\u0001\u001a\u0005\u0018\u00010ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u001b\u0010÷\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010Ô\u0001R\u001c\u0010ø\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bø\u0001\u0010×\u0001R\u001c\u0010ù\u0001\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bù\u0001\u0010×\u0001R\u001c\u0010ú\u0001\u001a\u0005\u0018\u00010ê\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010ì\u0001R\u001c\u0010û\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010à\u0001R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bü\u0001\u0010à\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bý\u0001\u0010Ô\u0001R\u001c\u0010þ\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bþ\u0001\u0010à\u0001R\u001b\u0010ÿ\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010Ô\u0001R\u001c\u0010\u0080\u0002\u001a\u0005\u0018\u00010Õ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0002\u0010×\u0001R\u001d\u0010\u0081\u0002\u001a\b\u0012\u0004\u0012\u00020*0v8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0002\u0010\u0082\u0002R\u001d\u0010\u0083\u0002\u001a\b\u0012\u0004\u0012\u00020*0v8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0082\u0002R\u0018\u0010\u0085\u0002\u001a\u00030\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0002\u0010\u0086\u0002R\u0018\u0010\u0087\u0002\u001a\u00030\u0084\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0002\u0010\u0086\u0002¨\u0006\u0089\u0002"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicbandLandingFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/disney/wdpro/ma/view_commons/extensions/MATextViewExtensions;", "Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewPagerExtensions;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "<init>", "()V", "", "initViewModel", "", "isAskForPermission", "handleBluetoothPermissionNavigation", "(Z)V", "handleLocationPermissionNavigation", "initDependencyInjection", "Landroid/view/View;", "view", "setupViews", "(Landroid/view/View;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;", "batteryInfo", "setBatteryInformation", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusBatteryInformation;)V", "initViews", "initCloseButton", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "setUpdateUpToDate", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;", "state", "handleUpdateState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;", "updateScreenParams", "launchFirmwareUpdate", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/mbp_update/HawkeyeUpdateScreenParams;)V", "onPairingFailed", "disableSettings", "updateActivationStatus", "onConnecting", "onNotConnected", "", "removeDoubleQuotes", "(Ljava/lang/String;)Ljava/lang/String;", "isButtonEnabled", "()Z", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;", "activated", "setupActivatedState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMediaType$HawkeyeMediaTypeStatus;)V", "selectedGuestId", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "guestList", "initGuestSelectorFragment", "(Ljava/lang/String;Ljava/util/List;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;", "handleViewState", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandsPlusViewState;)V", "bandModel", "handleSelectedMagicBand", "getBluetoothSection", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/HawkeyeMagicBandPlusUiModel;)Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView$ManageDetailsSectionUIModel;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", AppMeasurementSdk.ConditionalUserProperty.NAME, "currentPosition", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "positionLambda", "configureViewPager", "(Lkotlin/jvm/functions/Function1;)V", "checkLocationPermission", "checkBluetoothPermission", "", "grantResults", "handleLocationPermissionResult", "([I)V", "handleBlePermissionResult", "checkForLocationProviderEnable", "askToTurnLocationOnAlert", "checkIfBluetoothEnable", "message", "showPermissionsRationale", "(Ljava/lang/String;)V", "positiveButtonClick", "negativeButtonClick", "navigateToApplicationSettings", "permission", "isPermissionGranted", "(Ljava/lang/String;)Z", "isLocationPermissionGranted", "isBluetoothPermissionGranted", "allPermissionsGranted", "allRequiredSettingsEnabled", "checkIfLocationProviderEnable", "checkIfBluetoothIsEnable", "Landroidx/fragment/app/Fragment;", "fragment", "getRuntimeLocationPermissions", "(Landroidx/fragment/app/Fragment;)V", "getEnabledBluetoothSection", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onPause", "onResume", "requestCode", "", "permissions", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "getRuntimeBluetoothPermissions", "Lcom/go/disney/disneycruise/location/GpsConnectionHelper;", "gpsConnectionHelper", "Lcom/go/disney/disneycruise/location/GpsConnectionHelper;", "getGpsConnectionHelper", "()Lcom/go/disney/disneycruise/location/GpsConnectionHelper;", "setGpsConnectionHelper", "(Lcom/go/disney/disneycruise/location/GpsConnectionHelper;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;", "pageTransformerFactory", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;", "getPageTransformerFactory$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;", "setPageTransformerFactory$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/common/HawkeyeScaledPageTransformerFactory;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;", "adapter", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;", "getAdapter$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;", "setAdapter$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/adapter/HawkeyeMagicBandPlusAdapter;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "analytics", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "getAnalytics$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;", "setAnalytics$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/analytics/ManagementOptionsAnalytics;)V", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "dclRouter", "Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "getDclRouter$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;", "setDclRouter$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/navigation/OnBoardDclRouter;)V", "Lcom/disney/wdpro/aligator/Navigator;", ChildPermissionToggleViewModel.KEY_APP_NAME, "Lcom/disney/wdpro/aligator/Navigator;", "getNavigator", "()Lcom/disney/wdpro/aligator/Navigator;", "setNavigator", "(Lcom/disney/wdpro/aligator/Navigator;)V", "reloadPermissions", "Z", "isFromSettingsModal", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel;", "viewModelFactory", "Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/common/DclViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/common/DclViewModelFactory;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicBandLandingViewModel;", "viewModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/HawkeyeSharedManageScreenViewModel;", "sharedViewModel$delegate", "getSharedViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/HawkeyeSharedManageScreenViewModel;", "sharedViewModel", "secondReconnection", "isFromResult", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "getResult", "Landroidx/activity/result/ActivityResultLauncher;", "getUpdateResult", "Landroid/widget/FrameLayout;", "guestSelectorFragment", "Landroid/widget/FrameLayout;", "Landroidx/viewpager2/widget/ViewPager2;", "magicBandsViewPager", "Landroidx/viewpager2/widget/ViewPager2;", "divider1", "Landroid/view/View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayoutWithAllManagmentOption", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/go/disney/disneycruise/widget/HeaderView;", "my_plan_header_view", "Lcom/go/disney/disneycruise/widget/HeaderView;", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "batteryStatusView", "Lcom/disney/wdpro/ma/ui/views/MAIconWithTextCompoundView;", "Landroid/widget/TextView;", "magicBandIdTv", "Landroid/widget/TextView;", "magicBandName", "disneyBackButton", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView;", "bandUpdateSection", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/management_options/HawkeyeManageDetailsSectionView;", "bluetoothSection", "activationStatusSection", "settingsSection", "reconnectMessageTv", "Lcom/airbnb/lottie/LottieAnimationView;", "mickey_loader_reconnect", "Lcom/airbnb/lottie/LottieAnimationView;", "divider2", "divider3", "divider4", "Landroid/widget/ScrollView;", "scrollingView", "Landroid/widget/ScrollView;", "noMagicBandDescription", "Landroid/widget/ImageView;", "noMagicBandDescriptionImage", "Landroid/widget/ImageView;", "noBandListBackground", "magicBandLayout", "guestLoadingLayout", "mickey_loader_get_guest_details", "bandLoadingMessageGuest", "itemPositionIndicatorTv", "bandListBackground", "errorDescription", "errorIconImageView", "constraintLayoutWithStates", "locationPermissions", "[Ljava/lang/String;", "bluetoothPermissions", "Landroid/content/BroadcastReceiver;", "btStateReceiver", "Landroid/content/BroadcastReceiver;", "gpsStateReceiver", "Companion", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nMagicbandLandingFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MagicbandLandingFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicbandLandingFragment\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 5 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,1373:1\n3829#2:1374\n4344#2,2:1375\n3829#2:1381\n4344#2,2:1382\n37#3:1377\n36#3,3:1378\n37#3:1384\n36#3,3:1385\n11#4,3:1388\n14#4:1392\n11#5:1391\n*S KotlinDebug\n*F\n+ 1 MagicbandLandingFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicbandLandingFragment\n*L\n1277#1:1374\n1277#1:1375,2\n1291#1:1381\n1291#1:1382,2\n1283#1:1377\n1283#1:1378,3\n1297#1:1384\n1297#1:1385,3\n130#1:1388,3\n130#1:1392\n130#1:1391\n*E\n"})
public final class MagicbandLandingFragment extends DclFragment implements MATextViewExtensions, MACoreCollectionExtensions, MAViewPagerExtensions, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HawkeyeManageDetailsSectionView activationStatusSection;

    @Inject
    public HawkeyeMagicBandPlusAdapter adapter;
    private boolean allPermissionsGranted;

    @Inject
    public ManagementOptionsAnalytics analytics;
    private View bandListBackground;
    private TextView bandLoadingMessageGuest;
    private HawkeyeManageDetailsSectionView bandUpdateSection;
    private MAIconWithTextCompoundView batteryStatusView;
    private final String[] bluetoothPermissions;
    private HawkeyeManageDetailsSectionView bluetoothSection;
    private final BroadcastReceiver btStateReceiver;
    private ConstraintLayout constraintLayoutWithAllManagmentOption;
    private ConstraintLayout constraintLayoutWithStates;

    @Inject
    public OnBoardDclRouter dclRouter;
    private TextView disneyBackButton;
    private View divider1;
    private View divider2;
    private View divider3;
    private View divider4;
    private TextView errorDescription;
    private View errorIconImageView;
    private final ActivityResultLauncher<Intent> getResult;
    private final ActivityResultLauncher<Intent> getUpdateResult;

    @Inject
    public GpsConnectionHelper gpsConnectionHelper;
    private final BroadcastReceiver gpsStateReceiver;
    private ConstraintLayout guestLoadingLayout;
    private FrameLayout guestSelectorFragment;
    private boolean isFromResult;
    private boolean isFromSettingsModal;
    private TextView itemPositionIndicatorTv;
    private final String[] locationPermissions;
    private TextView magicBandIdTv;
    private ConstraintLayout magicBandLayout;
    private TextView magicBandName;
    private ViewPager2 magicBandsViewPager;
    private LottieAnimationView mickey_loader_get_guest_details;
    private LottieAnimationView mickey_loader_reconnect;
    private HeaderView my_plan_header_view;
    public Navigator navigator;
    private View noBandListBackground;
    private TextView noMagicBandDescription;
    private ImageView noMagicBandDescriptionImage;

    @Inject
    public HawkeyeScaledPageTransformerFactory pageTransformerFactory;
    private TextView reconnectMessageTv;
    private boolean reloadPermissions;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    private ScrollView scrollingView;
    private boolean secondReconnection;
    private HawkeyeManageDetailsSectionView settingsSection;

    @Inject
    public DclViewModelFactory<MagicBandLandingViewModel> viewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = KotlinExtensionsKt.lazySingleThread(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda6
        public final Object invoke() {
            return MagicbandLandingFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda7
        public final Object invoke() {
            return MagicbandLandingFragment.sharedViewModel_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: compiled from: MagicbandLandingFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HawkeyeMediaType.HawkeyeMediaTypeStatus.values().length];
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.ACTIVATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.NOT_ACTIVE_ONBOARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.DEACTIVATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HawkeyeMediaType.HawkeyeMediaTypeStatus.LOST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeMagicBandPlusUiModel handleSelectedMagicBand$lambda$22(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel, HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel2) {
        return hawkeyeMagicBandPlusUiModel;
    }

    public AccessibilityManager getAccessibilityManager(View view) {
        return MAViewAccessibilityExtensions.DefaultImpls.getAccessibilityManager(this, view);
    }

    public void receiveFakeDragsFrom(ViewPager2 viewPager2, View view) {
        MAViewPagerExtensions.DefaultImpls.receiveFakeDragsFrom(this, viewPager2, view);
    }

    public void setTextAndContentDescription(TextView textView, TextWithAccessibility textWithAccessibility) {
        MATextViewExtensions.DefaultImpls.setTextAndContentDescription(this, textView, textWithAccessibility);
    }

    public <T> List<T> update(List<? extends T> list, Function1<? super T, Boolean> function1, Function1<? super T, ? extends T> function2) {
        return MACoreCollectionExtensions.DefaultImpls.update(this, list, function1, function2);
    }

    public MagicbandLandingFragment() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda8
            public final void onActivityResult(Object obj) {
                MagicbandLandingFragment.getResult$lambda$2(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.getResult = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda9
            public final void onActivityResult(Object obj) {
                MagicbandLandingFragment.getUpdateResult$lambda$3(this.f$0, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.getUpdateResult = activityResultLauncherRegisterForActivityResult2;
        this.locationPermissions = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        this.bluetoothPermissions = new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"};
        this.btStateReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$btStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.bluetooth.adapter.action.STATE_CHANGED", intent.getAction())) {
                    MagicBandLandingViewModel.checkShouldDisplayPermissions$default(this.this$0.getViewModel(), false, false, 3, null);
                }
            }
        };
        this.gpsStateReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$gpsStateReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual("android.location.PROVIDERS_CHANGED", intent.getAction())) {
                    MagicBandLandingViewModel.checkShouldDisplayPermissions$default(this.this$0.getViewModel(), false, false, 3, null);
                }
            }
        };
    }

    public final GpsConnectionHelper getGpsConnectionHelper() {
        GpsConnectionHelper gpsConnectionHelper = this.gpsConnectionHelper;
        if (gpsConnectionHelper != null) {
            return gpsConnectionHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gpsConnectionHelper");
        return null;
    }

    public final MAAssetTypeRendererFactory getRendererFactory$dcl_magicband_plus_release() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    public final HawkeyeScaledPageTransformerFactory getPageTransformerFactory$dcl_magicband_plus_release() {
        HawkeyeScaledPageTransformerFactory hawkeyeScaledPageTransformerFactory = this.pageTransformerFactory;
        if (hawkeyeScaledPageTransformerFactory != null) {
            return hawkeyeScaledPageTransformerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pageTransformerFactory");
        return null;
    }

    public final HawkeyeMagicBandPlusAdapter getAdapter$dcl_magicband_plus_release() {
        HawkeyeMagicBandPlusAdapter hawkeyeMagicBandPlusAdapter = this.adapter;
        if (hawkeyeMagicBandPlusAdapter != null) {
            return hawkeyeMagicBandPlusAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final ManagementOptionsAnalytics getAnalytics$dcl_magicband_plus_release() {
        ManagementOptionsAnalytics managementOptionsAnalytics = this.analytics;
        if (managementOptionsAnalytics != null) {
            return managementOptionsAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final Navigator getNavigator() {
        Navigator navigator = this.navigator;
        if (navigator != null) {
            return navigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException(ChildPermissionToggleViewModel.KEY_APP_NAME);
        return null;
    }

    public final void setNavigator(Navigator navigator) {
        Intrinsics.checkNotNullParameter(navigator, "<set-?>");
        this.navigator = navigator;
    }

    public final DclViewModelFactory<MagicBandLandingViewModel> getViewModelFactory() {
        DclViewModelFactory<MagicBandLandingViewModel> dclViewModelFactory = this.viewModelFactory;
        if (dclViewModelFactory != null) {
            return dclViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MagicBandLandingViewModel getViewModel() {
        return (MagicBandLandingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MagicBandLandingViewModel viewModel_delegate$lambda$0(MagicbandLandingFragment magicbandLandingFragment) {
        return (MagicBandLandingViewModel) ViewModelProviders.of(magicbandLandingFragment, magicbandLandingFragment.getViewModelFactory()).get(MagicBandLandingViewModel.class);
    }

    private final HawkeyeSharedManageScreenViewModel getSharedViewModel() {
        return (HawkeyeSharedManageScreenViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeSharedManageScreenViewModel sharedViewModel_delegate$lambda$1(MagicbandLandingFragment magicbandLandingFragment) {
        return (HawkeyeSharedManageScreenViewModel) ViewModelProviders.of(magicbandLandingFragment.requireActivity()).get(HawkeyeSharedManageScreenViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getResult$lambda$2(MagicbandLandingFragment magicbandLandingFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            magicbandLandingFragment.isFromResult = true;
        }
        magicbandLandingFragment.getViewModel().onPairingFlowResult(activityResult.getResultCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getUpdateResult$lambda$3(MagicbandLandingFragment magicbandLandingFragment, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "it");
        magicbandLandingFragment.getViewModel().onUpdateResult(activityResult.getResultCode());
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        setNavigator(new Navigator(this, savedInstanceState, R$id.fragment_container, ((DclCommonsComponentProvider) application).getDclCommonsComponent().provideNavigationListener()));
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initDependencyInjection();
        initViews();
        initViewModel();
    }

    private final void initViewModel() {
        getViewModel().navigateToLocationSettingScreen();
        getSharedViewModel().getGuestSelectionLiveData().observe(getViewLifecycleOwner(), new MagicbandLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.initViewModel$lambda$4(this.f$0, (HawkeyeHubGuest) obj);
            }
        }));
        MagicBandLandingViewModel viewModel = getViewModel();
        viewModel.getNavigateToLocationSettingScreen().observe(getViewLifecycleOwner(), new MagicbandLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.initViewModel$lambda$9$lambda$5(this.f$0, (Boolean) obj);
            }
        }));
        viewModel.getNavigateToBluetoothSettingScreen().observe(getViewLifecycleOwner(), new MagicbandLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.initViewModel$lambda$9$lambda$6(this.f$0, (Boolean) obj);
            }
        }));
        viewModel.m1009getGuestList().observe(getViewLifecycleOwner(), new MagicbandLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda4
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.initViewModel$lambda$9$lambda$7(this.f$0, (List) obj);
            }
        }));
        viewModel.getViewStateLiveData().observe(getViewLifecycleOwner(), new MagicbandLandingFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.initViewModel$lambda$9$lambda$8(this.f$0, (MagicBandsPlusViewState) obj);
            }
        }));
        HeaderView headerView = this.my_plan_header_view;
        if (headerView != null) {
            headerView.setTextContentDescription(getString(R$string.accessibility_management_header, new Object[]{getString(R$string.magicband_titlebar)}));
        }
        getAnalytics$dcl_magicband_plus_release().trackYourMagicBandState();
        getAnalytics$dcl_magicband_plus_release().trackUpdateMagicBandState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$4(MagicbandLandingFragment magicbandLandingFragment, HawkeyeHubGuest hawkeyeHubGuest) {
        FrameLayout frameLayout = magicbandLandingFragment.guestSelectorFragment;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
        MAIconWithTextCompoundView mAIconWithTextCompoundView = magicbandLandingFragment.batteryStatusView;
        if (mAIconWithTextCompoundView != null) {
            mAIconWithTextCompoundView.setVisibility(8);
        }
        TextView textView = magicbandLandingFragment.magicBandIdTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = magicbandLandingFragment.magicBandName;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        MagicBandLandingViewModel viewModel = magicbandLandingFragment.getViewModel();
        Intrinsics.checkNotNull(hawkeyeHubGuest);
        viewModel.initialize(hawkeyeHubGuest);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$9$lambda$5(MagicbandLandingFragment magicbandLandingFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        magicbandLandingFragment.handleLocationPermissionNavigation(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$9$lambda$6(MagicbandLandingFragment magicbandLandingFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        magicbandLandingFragment.handleBluetoothPermissionNavigation(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$9$lambda$7(MagicbandLandingFragment magicbandLandingFragment, List list) {
        Intrinsics.checkNotNull(list);
        magicbandLandingFragment.initGuestSelectorFragment(((HawkeyeHubGuest) CollectionsKt.first(list)).getSimpleGuest().getId(), list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit initViewModel$lambda$9$lambda$8(MagicbandLandingFragment magicbandLandingFragment, MagicBandsPlusViewState magicBandsPlusViewState) throws NoWhenBranchMatchedException {
        LogInstrumentation.d("MBLF", "Handling state: " + magicBandsPlusViewState);
        Intrinsics.checkNotNull(magicBandsPlusViewState);
        magicbandLandingFragment.handleViewState(magicBandsPlusViewState);
        return Unit.INSTANCE;
    }

    private final void handleBluetoothPermissionNavigation(boolean isAskForPermission) {
        checkBluetoothPermission(isAskForPermission);
    }

    private final void handleLocationPermissionNavigation(boolean isAskForPermission) {
        checkLocationPermission(isAskForPermission);
    }

    private final void initDependencyInjection() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.management_options.ManagementOptionComponentProvider");
        ((ManagementOptionComponentProvider) application).getManagementOptionComponent().inject(this);
    }

    private final void setupViews(View view) {
        this.guestSelectorFragment = (FrameLayout) view.findViewById(R$id.guestSelectorFragment);
        this.magicBandsViewPager = view.findViewById(R$id.magicBandsViewPager);
        this.divider1 = view.findViewById(R$id.divider1);
        this.divider2 = view.findViewById(R$id.divider2);
        this.divider3 = view.findViewById(R$id.divider3);
        this.divider4 = view.findViewById(R$id.divider4);
        this.constraintLayoutWithAllManagmentOption = view.findViewById(R$id.constraintLayoutWithAllManagmentOption);
        this.my_plan_header_view = (HeaderView) view.findViewById(R$id.my_plan_header_view);
        this.batteryStatusView = view.findViewById(R$id.batteryStatusView);
        this.magicBandIdTv = (TextView) view.findViewById(R$id.magicBandIdTv);
        this.magicBandName = (TextView) view.findViewById(R$id.magicBandName);
        this.bandUpdateSection = (HawkeyeManageDetailsSectionView) view.findViewById(R$id.bandUpdateSection);
        this.bluetoothSection = (HawkeyeManageDetailsSectionView) view.findViewById(R$id.bluetoothSection);
        this.disneyBackButton = (TextView) view.findViewById(R$id.disneyBackButton);
        this.activationStatusSection = (HawkeyeManageDetailsSectionView) view.findViewById(R$id.activationStatusSection);
        this.settingsSection = (HawkeyeManageDetailsSectionView) view.findViewById(R$id.settingsSection);
        this.reconnectMessageTv = (TextView) view.findViewById(R$id.reconnectMessageTv);
        this.mickey_loader_reconnect = view.findViewById(R$id.mickey_loader_reconnect);
        this.scrollingView = (ScrollView) view.findViewById(R$id.scrollingView);
        this.noMagicBandDescription = (TextView) view.findViewById(R$id.noMagicBandDescription);
        this.noMagicBandDescriptionImage = (ImageView) view.findViewById(R$id.noMagicBandDescriptionImage);
        this.noBandListBackground = view.findViewById(R$id.noBandListBackground);
        this.magicBandLayout = view.findViewById(R$id.magicBandLayout);
        this.guestLoadingLayout = view.findViewById(R$id.guestLoadingLayout);
        this.mickey_loader_get_guest_details = view.findViewById(R$id.mickey_loader_get_guest_details);
        this.bandLoadingMessageGuest = (TextView) view.findViewById(R$id.bandLoadingMessageGuest);
        this.itemPositionIndicatorTv = (TextView) view.findViewById(R$id.itemPositionIndicatorTv);
        this.bandListBackground = view.findViewById(R$id.bandListBackground);
        this.errorDescription = (TextView) view.findViewById(R$id.errorDescription);
        this.errorIconImageView = view.findViewById(R$id.errorIconImageView);
        this.constraintLayoutWithStates = view.findViewById(R$id.constraintLayoutWithStates);
    }

    private final void setBatteryInformation(HawkeyeMagicBandPlusBatteryInformation batteryInfo) {
        MAIconWithTextCompoundView mAIconWithTextCompoundView = this.batteryStatusView;
        if (mAIconWithTextCompoundView != null) {
            mAIconWithTextCompoundView.setVisibility(0);
        }
        MADimensionSpec.MADimensionInDp mADimensionInDp = new MADimensionSpec.MADimensionInDp(14.0f);
        MAIconWithTextCompoundView mAIconWithTextCompoundView2 = this.batteryStatusView;
        if (mAIconWithTextCompoundView2 != null) {
            mAIconWithTextCompoundView2.configure(new MAIconWithTextCompoundView.Config(new MATextStyleConfig(batteryInfo.getStatus(), Integer.valueOf(R$style.TWDCFont_Light_B2_HawkeyeSlate900), (MATextStyleConfig.PaddingConfig) null, 4, (DefaultConstructorMarker) null), new MAAssetTypeConfig(getRendererFactory$dcl_magicband_plus_release(), new MADimensionToPixelTransformer(), new MASize(mADimensionInDp, mADimensionInDp), batteryInfo.getBatteryIcon())));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.magicband_landing_fragment, container, false);
        Intrinsics.checkNotNull(viewInflate);
        setupViews(viewInflate);
        initCloseButton(viewInflate);
        return viewInflate;
    }

    private final void initViews() {
        ViewPager2 viewPager2 = this.magicBandsViewPager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(getAdapter$dcl_magicband_plus_release());
        }
        ViewPager2 viewPager3 = this.magicBandsViewPager;
        if (viewPager3 != null) {
            viewPager3.setClipChildren(false);
        }
        ViewPager2 viewPager4 = this.magicBandsViewPager;
        if (viewPager4 != null) {
            viewPager4.setClipToPadding(false);
        }
        FrameLayout frameLayout = this.guestSelectorFragment;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        ViewPager2 viewPager5 = this.magicBandsViewPager;
        if (viewPager5 != null) {
            viewPager5.setVisibility(8);
        }
        View view = this.divider1;
        if (view != null) {
            view.setVisibility(8);
        }
        ConstraintLayout constraintLayout = this.constraintLayoutWithAllManagmentOption;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
    }

    private final void initCloseButton(View view) {
        TextView textView = this.disneyBackButton;
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    MagicbandLandingFragment.initCloseButton$lambda$10(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initCloseButton$lambda$10(MagicbandLandingFragment magicbandLandingFragment, View view) {
        FragmentActivity activity = magicbandLandingFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @SuppressLint({"ResourceType"})
    private final HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel setUpdateUpToDate() {
        String string = getString(R$string.magicband_firmware_status_uptodate);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R.style.TWDCFont_Light_B3_Gray), new MATextStyleConfig.PaddingConfig(new MADimensionToPixelTransformer(), new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null)));
        MAAssetTypeRendererFactory rendererFactory$dcl_magicband_plus_release = getRendererFactory$dcl_magicband_plus_release();
        MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
        MASize mASize = new MASize(new MADimensionSpec.MADimensionInDp(14.0f), new MADimensionSpec.MADimensionInDp(14.0f));
        String string2 = getString(R$string.magicband_green_checked_icon);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R$color.magicband_green_checked_icon_color);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        MAIconWithTextCompoundView.Config config = new MAIconWithTextCompoundView.Config(mATextStyleConfig, new MAAssetTypeConfig(rendererFactory$dcl_magicband_plus_release, mADimensionToPixelTransformer, mASize, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(string2, 0.0f, new MAColorType.MAHexColor(string3), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null)));
        String string4 = getString(R$string.magicband_updates_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleAndStatus(config, new TextWithAccessibility(string4, (String) null, 2, (DefaultConstructorMarker) null), null, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"ResourceType"})
    private final void handleUpdateState(HawkeyeMagicBandPlusUiModel state) throws NoWhenBranchMatchedException {
        if (state.getNeedsUpdate()) {
            HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.bandUpdateSection;
            if (hawkeyeManageDetailsSectionView != null) {
                String string = getString(R$string.magicband_updates_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
                String string2 = getString(R$string.magicband_updates_subtitle);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
                String string3 = getString(R$string.magicband_firmware_update_button_title);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null)), true, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda18
                    public final Object invoke() {
                        return MagicbandLandingFragment.handleUpdateState$lambda$11(this.f$0);
                    }
                }), textWithAccessibility));
                return;
            }
            return;
        }
        if (!state.getIsPaired() || !state.getIsConnected()) {
            HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2 = this.bandUpdateSection;
            if (hawkeyeManageDetailsSectionView2 != null) {
                String string4 = getString(R$string.magicband_updates_title);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(string4, (String) null, 2, (DefaultConstructorMarker) null);
                String string5 = getString(R$string.magicband_updates_subtitle);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(string5, (String) null, 2, (DefaultConstructorMarker) null);
                String string6 = getString(R$string.magicband_firmware_update_button_title);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                hawkeyeManageDetailsSectionView2.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility4, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string6, (String) null, 2, (DefaultConstructorMarker) null)), false, null, 4, null), textWithAccessibility3));
                return;
            }
            return;
        }
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView3 = this.bandUpdateSection;
        if (hawkeyeManageDetailsSectionView3 != null) {
            hawkeyeManageDetailsSectionView3.setUpView(setUpdateUpToDate());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleUpdateState$lambda$11(MagicbandLandingFragment magicbandLandingFragment) {
        magicbandLandingFragment.getViewModel().startFirmwareUpdate();
        return Unit.INSTANCE;
    }

    private final void launchFirmwareUpdate(HawkeyeUpdateScreenParams updateScreenParams) {
        Intent intentAddFlags = HawkeyeMagicBandPlusUpdateActivity.INSTANCE.createIntent(getContext(), updateScreenParams).putExtra("aligator_extra_activity_type", (Serializable) ScreenType.STACK).addFlags(67108864).addFlags(536870912);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        this.getUpdateResult.launch(intentAddFlags);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onPairingFailed() throws NoWhenBranchMatchedException {
        disableSettings();
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.bluetoothSection;
        if (hawkeyeManageDetailsSectionView != null) {
            hawkeyeManageDetailsSectionView.setUpView(getEnabledBluetoothSection());
        }
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2 = this.bandUpdateSection;
        if (hawkeyeManageDetailsSectionView2 != null) {
            hawkeyeManageDetailsSectionView2.setUpView(setUpdateUpToDate());
        }
        updateActivationStatus();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void disableSettings() throws NoWhenBranchMatchedException {
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.settingsSection;
        if (hawkeyeManageDetailsSectionView != null) {
            String string = getString(R$string.magicband_setting_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
            String string2 = getString(R$string.magicband_setting_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
            String string3 = getString(R$string.magicband_setting_button_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null)), false, null, 4, null), textWithAccessibility));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void updateActivationStatus() throws NoWhenBranchMatchedException {
        String string;
        String string2;
        String strRemoveDoubleQuotes;
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.activationStatusSection;
        if (hawkeyeManageDetailsSectionView != null) {
            HawkeyeMediaType.HawkeyeMediaTypeStatus magicBandPlusActivate = getViewModel().getMagicBandPlusActivate();
            int i = magicBandPlusActivate == null ? -1 : WhenMappings.$EnumSwitchMapping$0[magicBandPlusActivate.ordinal()];
            if (i == 1) {
                string = getString(R$string.magicband_band_status_activated);
            } else if (i == 2) {
                string = getString(R$string.magicband_band_status_no_activate_on_board);
            } else if (i == 3) {
                string = getString(R$string.magicband_band_status_deactivated);
            } else if (i == 4) {
                string = getString(R$string.magicband_band_status_lost_band);
            } else {
                string = getString(R$string.magicband_band_status_activated);
            }
            Intrinsics.checkNotNull(string);
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
            HawkeyeMediaType.HawkeyeMediaTypeStatus magicBandPlusActivate2 = getViewModel().getMagicBandPlusActivate();
            int i2 = magicBandPlusActivate2 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[magicBandPlusActivate2.ordinal()];
            if (i2 == 1) {
                string2 = getString(R$string.magicband_band_status_activated_description);
            } else if (i2 == 2) {
                string2 = getString(R$string.magicband_band_status_no_activate_on_board_description);
            } else if (i2 == 3) {
                string2 = getString(R$string.magicband_band_status_deactivated_description);
            } else if (i2 == 4) {
                string2 = getString(R$string.magicband_band_status_lost_band_description);
            } else {
                string2 = getString(R$string.magicband_band_status_activated);
            }
            Intrinsics.checkNotNull(string2);
            HawkeyeMediaType.HawkeyeMediaTypeStatus magicBandPlusActivate3 = getViewModel().getMagicBandPlusActivate();
            int i3 = magicBandPlusActivate3 != null ? WhenMappings.$EnumSwitchMapping$0[magicBandPlusActivate3.ordinal()] : -1;
            if (i3 == 1) {
                String string3 = getString(R$string.magicband_band_status_activated_description);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                strRemoveDoubleQuotes = removeDoubleQuotes(string3);
            } else if (i3 == 2) {
                String string4 = getString(R$string.magicband_band_status_no_activate_on_board_description);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                strRemoveDoubleQuotes = removeDoubleQuotes(string4);
            } else if (i3 == 3) {
                String string5 = getString(R$string.magicband_band_status_deactivated_description);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                strRemoveDoubleQuotes = removeDoubleQuotes(string5);
            } else if (i3 == 4) {
                String string6 = getString(R$string.magicband_band_status_lost_band_description);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                strRemoveDoubleQuotes = removeDoubleQuotes(string6);
            } else {
                strRemoveDoubleQuotes = getString(R$string.magicband_band_status_activated);
                Intrinsics.checkNotNullExpressionValue(strRemoveDoubleQuotes, "getString(...)");
            }
            hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescWithoutCta(new TextWithAccessibility(string2, strRemoveDoubleQuotes), textWithAccessibility));
        }
        setupActivatedState(getViewModel().getMagicBandPlusActivate());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onConnecting() throws NoWhenBranchMatchedException {
        disableSettings();
        TextView textView = this.reconnectMessageTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = this.mickey_loader_reconnect;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        Banner.dismissCurrentBanner();
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.bluetoothSection;
        if (hawkeyeManageDetailsSectionView != null) {
            String string = getString(R$string.magicband_bluetooth_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
            String string2 = getString(R$string.magicband_bluetooth_status_not_paired);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
            String string3 = getString(R$string.magicband_bluetooth_button_reconnecting);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null)), false, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return MagicbandLandingFragment.onConnecting$lambda$12(this.f$0);
                }
            }), textWithAccessibility));
        }
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2 = this.bandUpdateSection;
        if (hawkeyeManageDetailsSectionView2 != null) {
            hawkeyeManageDetailsSectionView2.setUpView(setUpdateUpToDate());
        }
        updateActivationStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onConnecting$lambda$12(MagicbandLandingFragment magicbandLandingFragment) {
        TextView textView = magicbandLandingFragment.reconnectMessageTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = magicbandLandingFragment.mickey_loader_reconnect;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onNotConnected() throws NoWhenBranchMatchedException {
        TextView textView = this.reconnectMessageTv;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.mickey_loader_reconnect;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        if (this.secondReconnection) {
            this.secondReconnection = false;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            MADefaultBannerFactory mADefaultBannerFactory = new MADefaultBannerFactory(fragmentActivityRequireActivity, lifecycle);
            String string = getString(R$string.magicband_reconnection_failed_desc);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            mADefaultBannerFactory.showBanner(new MABannerConfig(string, getString(R$string.magicband_reconnection_failed_title), (MABannerConfig.CtaConfig) null, (Throwable) null, 12, (DefaultConstructorMarker) null));
            HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.bluetoothSection;
            if (hawkeyeManageDetailsSectionView != null) {
                String string2 = getString(R$string.magicband_bluetooth_title);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
                String string3 = getString(R$string.magicband_bluetooth_status_pair_again);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null);
                String string4 = getString(R$string.magicband_bluetooth_button_pair);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string4, (String) null, 2, (DefaultConstructorMarker) null)), isButtonEnabled(), new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda19
                    public final Object invoke() {
                        return MagicbandLandingFragment.onNotConnected$lambda$13(this.f$0);
                    }
                }), textWithAccessibility));
            }
        } else {
            HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2 = this.bluetoothSection;
            if (hawkeyeManageDetailsSectionView2 != null) {
                String string5 = getString(R$string.magicband_bluetooth_title);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(string5, (String) null, 2, (DefaultConstructorMarker) null);
                String string6 = getString(R$string.magicband_bluetooth_status_not_paired);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(string6, (String) null, 2, (DefaultConstructorMarker) null);
                String string7 = getString(R$string.magicband_bluetooth_button_reconnect);
                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                hawkeyeManageDetailsSectionView2.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility4, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string7, (String) null, 2, (DefaultConstructorMarker) null)), isButtonEnabled(), new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda20
                    public final Object invoke() {
                        return MagicbandLandingFragment.onNotConnected$lambda$14(this.f$0);
                    }
                }), textWithAccessibility3));
            }
        }
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView3 = this.bandUpdateSection;
        if (hawkeyeManageDetailsSectionView3 != null) {
            hawkeyeManageDetailsSectionView3.setUpView(setUpdateUpToDate());
        }
        updateActivationStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNotConnected$lambda$13(MagicbandLandingFragment magicbandLandingFragment) {
        MagicBandDetails magicBandDetails;
        MagicBandDetails magicBandDetails2;
        magicbandLandingFragment.getAnalytics$dcl_magicband_plus_release().trackRepairMagicBandMagicBandAction();
        Intent intent = new Intent(magicbandLandingFragment.getContext(), (Class<?>) HawkeyePairingFlowActivity.class);
        intent.putExtra("PAIRING_DATA_KEY", magicbandLandingFragment.getViewModel().getMagicBandFromService());
        intent.putExtra("PAIRING_CELEBRATION_FLAG", false);
        MagicBandLandingPageResponse viewContent = magicbandLandingFragment.getViewModel().getViewContent();
        MagicBandConfiguration magicBandConfiguration = null;
        intent.putExtra("PAIRING_MEDIA_KEY", (viewContent == null || (magicBandDetails2 = viewContent.getMagicBandDetails()) == null) ? null : magicBandDetails2.getMagicBandManageBandContent());
        MagicBandLandingPageResponse viewContent2 = magicbandLandingFragment.getViewModel().getViewContent();
        if (viewContent2 != null && (magicBandDetails = viewContent2.getMagicBandDetails()) != null) {
            magicBandConfiguration = magicBandDetails.getMagicBandConfiguration();
        }
        intent.putExtra("PAIRING_CONFIG_KEY", magicBandConfiguration);
        intent.putExtra("MAGICBAND_VERSION", magicbandLandingFragment.getViewModel().getFirmwareUpdateData());
        magicbandLandingFragment.getResult.launch(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onNotConnected$lambda$14(MagicbandLandingFragment magicbandLandingFragment) {
        magicbandLandingFragment.secondReconnection = true;
        TextView textView = magicbandLandingFragment.reconnectMessageTv;
        if (textView != null) {
            textView.setVisibility(0);
        }
        LottieAnimationView lottieAnimationView = magicbandLandingFragment.mickey_loader_reconnect;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
        }
        magicbandLandingFragment.getViewModel().onReconnectMagicBand();
        return Unit.INSTANCE;
    }

    private final String removeDoubleQuotes(String str) {
        return StringsKt.replace$default(str, "”", "", false, 4, (Object) null);
    }

    private final boolean isButtonEnabled() {
        return allPermissionsGranted() && allRequiredSettingsEnabled() && getViewModel().getMagicBandPlusActivate() == HawkeyeMediaType.HawkeyeMediaTypeStatus.ACTIVATED;
    }

    private final void setupActivatedState(HawkeyeMediaType.HawkeyeMediaTypeStatus activated) {
        int i = activated == null ? -1 : WhenMappings.$EnumSwitchMapping$0[activated.ordinal()];
        if (i == 1) {
            ConstraintLayout constraintLayout = this.bluetoothSection;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.settingsSection;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            ConstraintLayout constraintLayout3 = this.bandUpdateSection;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(0);
            }
            View view = this.divider2;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.divider3;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.divider4;
            if (view3 != null) {
                view3.setVisibility(0);
                return;
            }
            return;
        }
        if (i == 2) {
            ConstraintLayout constraintLayout4 = this.bluetoothSection;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(0);
            }
            ConstraintLayout constraintLayout5 = this.settingsSection;
            if (constraintLayout5 != null) {
                constraintLayout5.setVisibility(0);
            }
            ConstraintLayout constraintLayout6 = this.bandUpdateSection;
            if (constraintLayout6 != null) {
                constraintLayout6.setVisibility(0);
            }
            View view4 = this.divider2;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            View view5 = this.divider3;
            if (view5 != null) {
                view5.setVisibility(0);
            }
            View view6 = this.divider4;
            if (view6 != null) {
                view6.setVisibility(0);
                return;
            }
            return;
        }
        if (i == 3) {
            ConstraintLayout constraintLayout7 = this.bluetoothSection;
            if (constraintLayout7 != null) {
                constraintLayout7.setVisibility(8);
            }
            ConstraintLayout constraintLayout8 = this.settingsSection;
            if (constraintLayout8 != null) {
                constraintLayout8.setVisibility(8);
            }
            ConstraintLayout constraintLayout9 = this.bandUpdateSection;
            if (constraintLayout9 != null) {
                constraintLayout9.setVisibility(8);
            }
            View view7 = this.divider2;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            View view8 = this.divider3;
            if (view8 != null) {
                view8.setVisibility(8);
            }
            View view9 = this.divider4;
            if (view9 != null) {
                view9.setVisibility(8);
                return;
            }
            return;
        }
        if (i == 4) {
            ConstraintLayout constraintLayout10 = this.bluetoothSection;
            if (constraintLayout10 != null) {
                constraintLayout10.setVisibility(8);
            }
            ConstraintLayout constraintLayout11 = this.settingsSection;
            if (constraintLayout11 != null) {
                constraintLayout11.setVisibility(8);
            }
            ConstraintLayout constraintLayout12 = this.bandUpdateSection;
            if (constraintLayout12 != null) {
                constraintLayout12.setVisibility(8);
            }
            View view10 = this.divider2;
            if (view10 != null) {
                view10.setVisibility(8);
            }
            View view11 = this.divider3;
            if (view11 != null) {
                view11.setVisibility(8);
            }
            View view12 = this.divider4;
            if (view12 != null) {
                view12.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout13 = this.bluetoothSection;
        if (constraintLayout13 != null) {
            constraintLayout13.setVisibility(0);
        }
        ConstraintLayout constraintLayout14 = this.settingsSection;
        if (constraintLayout14 != null) {
            constraintLayout14.setVisibility(0);
        }
        ConstraintLayout constraintLayout15 = this.bandUpdateSection;
        if (constraintLayout15 != null) {
            constraintLayout15.setVisibility(0);
        }
        View view13 = this.divider2;
        if (view13 != null) {
            view13.setVisibility(0);
        }
        View view14 = this.divider3;
        if (view14 != null) {
            view14.setVisibility(0);
        }
        View view15 = this.divider4;
        if (view15 != null) {
            view15.setVisibility(0);
        }
    }

    private final void initGuestSelectorFragment(String selectedGuestId, List<HawkeyeHubGuest> guestList) {
        getChildFragmentManager().beginTransaction().add(R$id.guestSelectorFragment, SelectorPagerFragment.INSTANCE.newInstance(new SelectorPagerFragment.NavigationArgs(selectedGuestId, guestList)), "guest_selector_fragment").commit();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleViewState(final MagicBandsPlusViewState state) throws NoWhenBranchMatchedException {
        if (state instanceof MagicBandsPlusViewState.SelectedMagicBandChanged) {
            ConstraintLayout constraintLayout = this.guestLoadingLayout;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
            }
            ViewPager2 viewPager2 = this.magicBandsViewPager;
            if (viewPager2 != null) {
                viewPager2.setVisibility(0);
            }
            ConstraintLayout constraintLayout2 = this.magicBandLayout;
            if (constraintLayout2 != null) {
                constraintLayout2.setVisibility(0);
            }
            ConstraintLayout constraintLayout3 = this.activationStatusSection;
            if (constraintLayout3 != null) {
                constraintLayout3.setVisibility(0);
            }
            ConstraintLayout constraintLayout4 = this.constraintLayoutWithAllManagmentOption;
            if (constraintLayout4 != null) {
                constraintLayout4.setVisibility(0);
            }
            handleSelectedMagicBand(((MagicBandsPlusViewState.SelectedMagicBandChanged) state).getMagicBand());
            return;
        }
        if (state instanceof MagicBandsPlusViewState.HasMagicBandsState) {
            ScrollView scrollView = this.scrollingView;
            if (scrollView != null) {
                scrollView.setVisibility(0);
            }
            MagicBandsPlusViewState.HasMagicBandsState hasMagicBandsState = (MagicBandsPlusViewState.HasMagicBandsState) state;
            getAdapter$dcl_magicband_plus_release().submitList(hasMagicBandsState.getMagicBands(), new Runnable() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda15
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                @Override // java.lang.Runnable
                public final void run() throws NoWhenBranchMatchedException {
                    MagicbandLandingFragment.handleViewState$lambda$19(this.f$0, state);
                }
            });
            configureViewPager(hasMagicBandsState.getBandCount());
            return;
        }
        if (state instanceof MagicBandsPlusViewState.ShowBandDetails) {
            ConstraintLayout constraintLayout5 = this.guestLoadingLayout;
            if (constraintLayout5 != null) {
                constraintLayout5.setVisibility(8);
            }
            ViewPager2 viewPager3 = this.magicBandsViewPager;
            if (viewPager3 != null) {
                viewPager3.setVisibility(0);
            }
            ConstraintLayout constraintLayout6 = this.magicBandLayout;
            if (constraintLayout6 != null) {
                constraintLayout6.setVisibility(0);
            }
            ConstraintLayout constraintLayout7 = this.activationStatusSection;
            if (constraintLayout7 != null) {
                constraintLayout7.setVisibility(0);
            }
            ConstraintLayout constraintLayout8 = this.constraintLayoutWithAllManagmentOption;
            if (constraintLayout8 != null) {
                constraintLayout8.setVisibility(0);
            }
            handleSelectedMagicBand(((MagicBandsPlusViewState.ShowBandDetails) state).getMagicBand());
            return;
        }
        if (state instanceof MagicBandsPlusViewState.NoMagicBands) {
            ScrollView scrollView2 = this.scrollingView;
            if (scrollView2 != null) {
                scrollView2.setVisibility(0);
            }
            ConstraintLayout constraintLayout9 = this.guestLoadingLayout;
            if (constraintLayout9 != null) {
                constraintLayout9.setVisibility(8);
            }
            ScrollView scrollView3 = this.scrollingView;
            if (scrollView3 != null) {
                scrollView3.setBackgroundColor(ContextCompat.getColor(requireContext(), R$color.management_screen_background_color));
            }
            ConstraintLayout constraintLayout10 = this.constraintLayoutWithStates;
            if (constraintLayout10 != null) {
                constraintLayout10.setState(R$id.empty, 0, 0);
            }
            TextView textView = this.noMagicBandDescription;
            if (textView != null) {
                textView.setText(HtmlCompat.fromHtml(((MagicBandsPlusViewState.NoMagicBands) state).getEmptyMessage().getText(), 63));
            }
            TextView textView2 = this.noMagicBandDescription;
            if (textView2 != null) {
                textView2.setContentDescription(StringsKt.replace$default(((MagicBandsPlusViewState.NoMagicBands) state).getEmptyMessage().getAccessibilityText(), "\"", "", false, 4, (Object) null));
            }
            TextView textView3 = this.noMagicBandDescription;
            if (textView3 != null) {
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
            TextView textView4 = this.noMagicBandDescription;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            ImageView imageView = this.noMagicBandDescriptionImage;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view = this.noBandListBackground;
            if (view != null) {
                view.setVisibility(0);
            }
            ConstraintLayout constraintLayout11 = this.magicBandLayout;
            if (constraintLayout11 != null) {
                constraintLayout11.setVisibility(8);
                return;
            }
            return;
        }
        if (state instanceof MagicBandsPlusViewState.LoadingReconnectingDetails) {
            ScrollView scrollView4 = this.scrollingView;
            if (scrollView4 != null) {
                scrollView4.setVisibility(0);
            }
            TextView textView5 = this.reconnectMessageTv;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = this.mickey_loader_reconnect;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(0);
            }
            TextView textView6 = this.errorDescription;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
            View view2 = this.errorIconImageView;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (state instanceof MagicBandsPlusViewState.LoadingBandDetails) {
            ScrollView scrollView5 = this.scrollingView;
            if (scrollView5 != null) {
                scrollView5.setVisibility(0);
            }
            TextView textView7 = this.noMagicBandDescription;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            ImageView imageView2 = this.noMagicBandDescriptionImage;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            View view3 = this.noBandListBackground;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            ConstraintLayout constraintLayout12 = this.magicBandLayout;
            if (constraintLayout12 != null) {
                constraintLayout12.setVisibility(8);
            }
            ConstraintLayout constraintLayout13 = this.guestLoadingLayout;
            if (constraintLayout13 != null) {
                constraintLayout13.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView2 = this.mickey_loader_get_guest_details;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
            }
            TextView textView8 = this.bandLoadingMessageGuest;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
            ConstraintLayout constraintLayout14 = this.constraintLayoutWithAllManagmentOption;
            if (constraintLayout14 != null) {
                constraintLayout14.setVisibility(8);
            }
            TextView textView9 = this.errorDescription;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            View view4 = this.errorIconImageView;
            if (view4 != null) {
                view4.setVisibility(8);
                return;
            }
            return;
        }
        if (state instanceof MagicBandsPlusViewState.GeneralError) {
            ScrollView scrollView6 = this.scrollingView;
            if (scrollView6 != null) {
                scrollView6.setVisibility(8);
            }
            TextView textView10 = this.noMagicBandDescription;
            if (textView10 != null) {
                textView10.setVisibility(8);
            }
            ImageView imageView3 = this.noMagicBandDescriptionImage;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            View view5 = this.noBandListBackground;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            ConstraintLayout constraintLayout15 = this.guestLoadingLayout;
            if (constraintLayout15 != null) {
                constraintLayout15.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView3 = this.mickey_loader_get_guest_details;
            if (lottieAnimationView3 != null) {
                lottieAnimationView3.setVisibility(8);
            }
            TextView textView11 = this.bandLoadingMessageGuest;
            if (textView11 != null) {
                textView11.setVisibility(8);
            }
            TextView textView12 = this.errorDescription;
            if (textView12 != null) {
                textView12.setVisibility(0);
            }
            View view6 = this.errorIconImageView;
            if (view6 != null) {
                view6.setVisibility(0);
            }
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            MADefaultBannerFactory mADefaultBannerFactory = new MADefaultBannerFactory(fragmentActivityRequireActivity, lifecycle);
            String string = getString(R$string.magicband_band_error_popup_title);
            String string2 = getString(R$string.magicband_band_error_popup_desc);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            mADefaultBannerFactory.showBanner(new MABannerConfig(string2, string, new MABannerConfig.CtaConfig(true, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda16
                public final Object invoke(Object obj) {
                    return MagicbandLandingFragment.handleViewState$lambda$20(this.f$0, (MABannerAction) obj);
                }
            }), (Throwable) null, 8, (DefaultConstructorMarker) null));
            return;
        }
        if (state instanceof MagicBandsPlusViewState.InitialNetworkLoadingCall) {
            ConstraintLayout constraintLayout16 = this.guestLoadingLayout;
            if (constraintLayout16 != null) {
                constraintLayout16.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView4 = this.mickey_loader_get_guest_details;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setVisibility(0);
            }
            TextView textView13 = this.bandLoadingMessageGuest;
            if (textView13 != null) {
                textView13.setVisibility(0);
            }
            TextView textView14 = this.errorDescription;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
            View view7 = this.errorIconImageView;
            if (view7 != null) {
                view7.setVisibility(8);
            }
            ScrollView scrollView7 = this.scrollingView;
            if (scrollView7 != null) {
                scrollView7.setVisibility(8);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(state, MagicBandsPlusViewState.ViewContentError.INSTANCE)) {
            LogInstrumentation.d("MagicBandLandingFragment", "ViewContentError: " + state);
            return;
        }
        if (Intrinsics.areEqual(state, MagicBandsPlusViewState.Connecting.INSTANCE)) {
            onConnecting();
            return;
        }
        if (state instanceof MagicBandsPlusViewState.FirmwareUpdateReady) {
            launchFirmwareUpdate(((MagicBandsPlusViewState.FirmwareUpdateReady) state).getUpdateScreenParams());
            return;
        }
        if (state instanceof MagicBandsPlusViewState.FirmwareUpdateFailed) {
            handleUpdateState(((MagicBandsPlusViewState.FirmwareUpdateFailed) state).getMagicBand());
            return;
        }
        if (state instanceof MagicBandsPlusViewState.FirmwareUpdateSucceeded) {
            handleUpdateState(((MagicBandsPlusViewState.FirmwareUpdateSucceeded) state).getMagicBand());
            return;
        }
        if (Intrinsics.areEqual(state, MagicBandsPlusViewState.NotConnected.INSTANCE)) {
            onNotConnected();
        } else if (Intrinsics.areEqual(state, MagicBandsPlusViewState.PairingFailed.INSTANCE)) {
            onPairingFailed();
        } else {
            if (!(state instanceof MagicBandsPlusViewState.UpdateBatteryStatus)) {
                throw new NoWhenBranchMatchedException();
            }
            setBatteryInformation(((MagicBandsPlusViewState.UpdateBatteryStatus) state).getBatteryInformation());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void handleViewState$lambda$19(MagicbandLandingFragment magicbandLandingFragment, MagicBandsPlusViewState magicBandsPlusViewState) throws NoWhenBranchMatchedException {
        magicbandLandingFragment.handleSelectedMagicBand(((MagicBandsPlusViewState.HasMagicBandsState) magicBandsPlusViewState).getSelectedMagicBand());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleViewState$lambda$20(MagicbandLandingFragment magicbandLandingFragment, MABannerAction mABannerAction) {
        Intrinsics.checkNotNullParameter(mABannerAction, "bannerAction");
        if (mABannerAction instanceof MABannerAction.Retry) {
            TextView textView = magicbandLandingFragment.errorDescription;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view = magicbandLandingFragment.errorIconImageView;
            if (view != null) {
                view.setVisibility(8);
            }
            magicbandLandingFragment.getViewModel().fetchNetworkData();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @SuppressLint({"ResourceType"})
    private final void handleSelectedMagicBand(final HawkeyeMagicBandPlusUiModel bandModel) throws NoWhenBranchMatchedException {
        TextView textView = this.magicBandName;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.magicBandIdTv;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        HeaderView headerView = this.my_plan_header_view;
        if (headerView != null) {
            headerView.setText(R$string.magicband_titlebar);
        }
        TextView textView3 = this.magicBandName;
        if (textView3 != null) {
            setTextAndContentDescription(textView3, bandModel.getProductName());
        }
        TextView textView4 = this.magicBandIdTv;
        if (textView4 != null) {
            setTextAndContentDescription(textView4, bandModel.getVid());
        }
        View view = this.divider1;
        if (view != null) {
            view.setVisibility(0);
        }
        ConstraintLayout constraintLayout = this.constraintLayoutWithAllManagmentOption;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        List currentList = getAdapter$dcl_magicband_plus_release().getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        getAdapter$dcl_magicband_plus_release().submitList(update(currentList, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda21
            public final Object invoke(Object obj) {
                return Boolean.valueOf(MagicbandLandingFragment.handleSelectedMagicBand$lambda$21(bandModel, (HawkeyeMagicBandPlusUiModel) obj));
            }
        }, new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda22
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.handleSelectedMagicBand$lambda$22(bandModel, (HawkeyeMagicBandPlusUiModel) obj);
            }
        }));
        View view2 = this.divider4;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        ConstraintLayout constraintLayout2 = this.settingsSection;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        View view3 = this.divider2;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        ConstraintLayout constraintLayout3 = this.bluetoothSection;
        if (constraintLayout3 != null) {
            constraintLayout3.setVisibility(0);
        }
        View view4 = this.divider3;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        ConstraintLayout constraintLayout4 = this.bandUpdateSection;
        if (constraintLayout4 != null) {
            constraintLayout4.setVisibility(0);
        }
        handleUpdateState(bandModel);
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView = this.settingsSection;
        if (hawkeyeManageDetailsSectionView != null) {
            String string = getString(R$string.magicband_setting_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
            String string2 = getString(R$string.magicband_setting_subtitle);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
            String string3 = getString(R$string.magicband_setting_button_title);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            hawkeyeManageDetailsSectionView.setUpView(new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null)), bandModel.getIsConnected(), new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda23
                public final Object invoke() {
                    return MagicbandLandingFragment.handleSelectedMagicBand$lambda$24(this.f$0);
                }
            }), textWithAccessibility));
        }
        TextView textView5 = this.reconnectMessageTv;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView = this.mickey_loader_reconnect;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
        }
        HawkeyeManageDetailsSectionView hawkeyeManageDetailsSectionView2 = this.bluetoothSection;
        if (hawkeyeManageDetailsSectionView2 != null) {
            hawkeyeManageDetailsSectionView2.setUpView(getBluetoothSection(bandModel));
        }
        updateActivationStatus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean handleSelectedMagicBand$lambda$21(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel, HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel2) {
        return Intrinsics.areEqual(hawkeyeMagicBandPlusUiModel2.getVid(), hawkeyeMagicBandPlusUiModel.getVid());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSelectedMagicBand$lambda$24(MagicbandLandingFragment magicbandLandingFragment) {
        IntentNavigationEntry navigationEntry;
        magicbandLandingFragment.getAnalytics$dcl_magicband_plus_release().trackChangeSettingsAction();
        magicbandLandingFragment.isFromSettingsModal = true;
        Navigator navigator = magicbandLandingFragment.getNavigator();
        HawkeyeSettingsModalActivity.HawkeyeSettingsData hawkeyeSettingsDataCreateSettingData = magicbandLandingFragment.getViewModel().createSettingData();
        if (hawkeyeSettingsDataCreateSettingData != null) {
            HawkeyeSettingsModalActivity.Companion companion = HawkeyeSettingsModalActivity.INSTANCE;
            Context contextRequireContext = magicbandLandingFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            navigationEntry = companion.getNavigationEntry(contextRequireContext, hawkeyeSettingsDataCreateSettingData);
        } else {
            navigationEntry = null;
        }
        navigator.navigateTo(navigationEntry);
        return Unit.INSTANCE;
    }

    @SuppressLint({"ResourceType"})
    private final HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel getBluetoothSection(HawkeyeMagicBandPlusUiModel hawkeyeMagicBandPlusUiModel) {
        if (hawkeyeMagicBandPlusUiModel.getIsPaired() && hawkeyeMagicBandPlusUiModel.getIsConnected()) {
            String string = getString(R$string.magicband_bluetooth_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
            String string2 = getString(R$string.magicband_bluetooth_paired_sub_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
            String string3 = getString(R$string.magicband_bluetooth_status_paired);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            MATextStyleConfig mATextStyleConfig = new MATextStyleConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null), Integer.valueOf(R$style.TWDCFont_Light_B2_HawkeyeSlate900), new MATextStyleConfig.PaddingConfig(new MADimensionToPixelTransformer(), new MAPadding((MADimensionSpec) null, (MADimensionSpec) null, new MADimensionSpec.MADimensionInDp(6.0f), (MADimensionSpec) null, 11, (DefaultConstructorMarker) null)));
            MAAssetTypeRendererFactory rendererFactory$dcl_magicband_plus_release = getRendererFactory$dcl_magicband_plus_release();
            MADimensionToPixelTransformer mADimensionToPixelTransformer = new MADimensionToPixelTransformer();
            MASize mASize = new MASize(new MADimensionSpec.MADimensionInDp(14.0f), new MADimensionSpec.MADimensionInDp(14.0f));
            String string4 = getString(R$string.magicband_green_checked_icon);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String string5 = getString(R$color.magicband_green_checked_icon_color);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleAndStatus(new MAIconWithTextCompoundView.Config(mATextStyleConfig, new MAAssetTypeConfig(rendererFactory$dcl_magicband_plus_release, mADimensionToPixelTransformer, mASize, new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon(string4, 0.0f, new MAColorType.MAHexColor(string5), 2, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null))), textWithAccessibility, textWithAccessibility2);
        }
        return getEnabledBluetoothSection();
    }

    private final void configureViewPager(final Function1<? super Integer, TextWithAccessibility> positionLambda) {
        View childAt;
        ViewPager2 viewPager2 = this.magicBandsViewPager;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment.configureViewPager.1
                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    Banner.dismissCurrentBanner();
                    TextView textView = MagicbandLandingFragment.this.itemPositionIndicatorTv;
                    if (textView != null) {
                        MagicbandLandingFragment.this.setTextAndContentDescription(textView, (TextWithAccessibility) positionLambda.invoke(Integer.valueOf(position + 1)));
                    }
                    MagicbandLandingFragment.this.getViewModel().onNewMagicBandSelected(position);
                }
            });
        }
        ViewPager2 viewPager3 = this.magicBandsViewPager;
        if (viewPager3 != null) {
            viewPager3.setOffscreenPageLimit(2);
        }
        ViewPager2 viewPager4 = this.magicBandsViewPager;
        if (viewPager4 != null && (childAt = viewPager4.getChildAt(0)) != null) {
            childAt.setOverScrollMode(2);
        }
        ViewPager2 viewPager5 = this.magicBandsViewPager;
        if (viewPager5 != null) {
            viewPager5.setPageTransformer(getPageTransformerFactory$dcl_magicband_plus_release().getPageTransformer(new HawkeyePageTransformerConfiguration(0, 0.76328695f, null, 4, null)));
        }
        ViewPager2 viewPager6 = this.magicBandsViewPager;
        if (viewPager6 != null) {
            View view = this.bandListBackground;
            Intrinsics.checkNotNull(view);
            receiveFakeDragsFrom(viewPager6, view);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        this.reloadPermissions = true;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.unregisterReceiver(this.btStateReceiver);
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.unregisterReceiver(this.gpsStateReceiver);
        }
        super.onPause();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        LogInstrumentation.e("MagicbandLandingFragment", "onResume");
        if (this.reloadPermissions && getContext() != null) {
            getViewModel().refreshPairingPermissions(this.allPermissionsGranted);
        }
        getViewModel().checkShouldDisplayPermissions(this.isFromSettingsModal, this.isFromResult);
        this.isFromSettingsModal = false;
        this.isFromResult = false;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.registerReceiver(this.btStateReceiver, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.registerReceiver(this.gpsStateReceiver, new IntentFilter("android.location.PROVIDERS_CHANGED"));
        }
    }

    private final void checkLocationPermission(boolean isAskForPermission) {
        if (getContext() != null) {
            if (isLocationPermissionGranted()) {
                getViewModel().navigateToBluetoothSettingScreen();
            } else {
                if (isAskForPermission) {
                    getRuntimeLocationPermissions(this);
                    return;
                }
                String string = getString(R$string.location_permission_message);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                showPermissionsRationale(string);
            }
        }
    }

    private final void checkBluetoothPermission(boolean isAskForPermission) {
        requireContext();
        if (isBluetoothPermissionGranted()) {
            checkForLocationProviderEnable();
        } else {
            if (isAskForPermission) {
                getRuntimeBluetoothPermissions(this);
                return;
            }
            String string = getString(R$string.bluetooth_permission_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            showPermissionsRationale(string);
        }
    }

    private final void handleLocationPermissionResult(int[] grantResults) {
        if (!(grantResults.length == 0) && grantResults[0] == 0) {
            getViewModel().logBTPermissionAccepted();
            getViewModel().navigateToBluetoothSettingScreen();
        } else {
            getViewModel().logBTPermissionRejected();
            getViewModel().updatePairingLocationPermissions(shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"));
            this.allPermissionsGranted = false;
        }
    }

    private final void handleBlePermissionResult(int[] grantResults) {
        if (!(grantResults.length == 0) && grantResults[0] == 0) {
            getViewModel().logBTPermissionAccepted();
            checkForLocationProviderEnable();
        } else {
            getViewModel().logBTPermissionRejected();
            getViewModel().updatePairingBluetoothPermissions(shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_CONNECT") && shouldShowRequestPermissionRationale("android.permission.BLUETOOTH_SCAN"));
            this.allPermissionsGranted = false;
        }
    }

    private final void checkForLocationProviderEnable() {
        if (checkIfLocationProviderEnable()) {
            checkIfBluetoothEnable();
        } else {
            askToTurnLocationOnAlert();
        }
    }

    private final void askToTurnLocationOnAlert() {
        LocationRequest locationRequest = new LocationRequest();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        locationRequest.setInterval(timeUnit.toMillis(60L));
        locationRequest.setFastestInterval(timeUnit.toMillis(30L));
        locationRequest.setPriority(104);
        LocationSettingsRequest locationSettingsRequestBuild = new LocationSettingsRequest.Builder().addLocationRequest(locationRequest).build();
        Intrinsics.checkNotNullExpressionValue(locationSettingsRequestBuild, "build(...)");
        SettingsClient settingsClient = LocationServices.getSettingsClient((Activity) requireActivity());
        Intrinsics.checkNotNullExpressionValue(settingsClient, "getSettingsClient(...)");
        Task<LocationSettingsResponse> taskCheckLocationSettings = settingsClient.checkLocationSettings(locationSettingsRequestBuild);
        Intrinsics.checkNotNullExpressionValue(taskCheckLocationSettings, "checkLocationSettings(...)");
        taskCheckLocationSettings.addOnFailureListener((Activity) requireActivity(), new OnFailureListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda10
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                MagicbandLandingFragment.askToTurnLocationOnAlert$lambda$28(this.f$0, exc);
            }
        });
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        final Function1 function1 = new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda11
            public final Object invoke(Object obj) {
                return MagicbandLandingFragment.askToTurnLocationOnAlert$lambda$29(this.f$0, (LocationSettingsResponse) obj);
            }
        };
        taskCheckLocationSettings.addOnSuccessListener((Activity) fragmentActivityRequireActivity, new OnSuccessListener() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda12
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                function1.invoke(obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void askToTurnLocationOnAlert$lambda$28(MagicbandLandingFragment magicbandLandingFragment, Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "e");
        int statusCode = ((ApiException) exc).getStatusCode();
        if (statusCode == 6) {
            try {
                magicbandLandingFragment.startIntentSenderForResult(((ResolvableApiException) exc).getResolution().getIntentSender(), 5, (Intent) null, 0, 0, 0, (Bundle) null);
            } catch (IntentSender.SendIntentException unused) {
            }
        } else {
            if (statusCode != 8502) {
                return;
            }
            magicbandLandingFragment.allPermissionsGranted = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit askToTurnLocationOnAlert$lambda$29(MagicbandLandingFragment magicbandLandingFragment, LocationSettingsResponse locationSettingsResponse) {
        magicbandLandingFragment.checkIfBluetoothEnable();
        return Unit.INSTANCE;
    }

    private final void checkIfBluetoothEnable() {
        if (checkIfBluetoothIsEnable()) {
            this.allPermissionsGranted = true;
        } else {
            startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 3);
        }
    }

    private final void showPermissionsRationale(String message) {
        AlertDialog alertDialog = AlertDialog.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        alertDialog.showPermissionAlert(contextRequireContext, message, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda13
            public final Object invoke() {
                return MagicbandLandingFragment.showPermissionsRationale$lambda$31(this.f$0);
            }
        }, new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda14
            public final Object invoke() {
                return MagicbandLandingFragment.showPermissionsRationale$lambda$32(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPermissionsRationale$lambda$31(MagicbandLandingFragment magicbandLandingFragment) {
        magicbandLandingFragment.negativeButtonClick();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showPermissionsRationale$lambda$32(MagicbandLandingFragment magicbandLandingFragment) {
        magicbandLandingFragment.positiveButtonClick();
        return Unit.INSTANCE;
    }

    private final void positiveButtonClick() {
        navigateToApplicationSettings();
    }

    private final void negativeButtonClick() {
        this.allPermissionsGranted = false;
    }

    private final void navigateToApplicationSettings() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Uri uriFromParts = Uri.fromParts("package", requireActivity().getPackageName(), null);
        Intrinsics.checkNotNullExpressionValue(uriFromParts, "fromParts(...)");
        intent.setData(uriFromParts);
        startActivityForResult(intent, 8);
    }

    @Deprecated(message = "Deprecated in Java")
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        if (getContext() != null) {
            if (allPermissionsGranted() && allRequiredSettingsEnabled()) {
                getViewModel().logBTPermissionAccepted();
                this.allPermissionsGranted = true;
            } else if (requestCode == 1) {
                handleLocationPermissionResult(grantResults);
                return;
            } else if (requestCode == 2) {
                handleBlePermissionResult(grantResults);
            }
        }
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (getContext() != null) {
            if (requestCode == 3) {
                this.allPermissionsGranted = -1 == resultCode;
                return;
            }
            if (requestCode == 5) {
                if (-1 == resultCode) {
                    checkIfBluetoothEnable();
                    return;
                } else {
                    this.allPermissionsGranted = false;
                    return;
                }
            }
            if (requestCode != 8) {
                return;
            }
            if (isLocationPermissionGranted()) {
                if (isBluetoothPermissionGranted()) {
                    checkForLocationProviderEnable();
                    return;
                } else {
                    this.allPermissionsGranted = false;
                    return;
                }
            }
            this.allPermissionsGranted = false;
        }
    }

    private final boolean isPermissionGranted(String permission) {
        return ContextCompat.checkSelfPermission(requireActivity(), permission) == 0;
    }

    private final boolean isLocationPermissionGranted() {
        return ContextCompat.checkSelfPermission(requireActivity(), "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private final boolean isBluetoothPermissionGranted() {
        return ContextCompat.checkSelfPermission(requireActivity(), "android.permission.BLUETOOTH_SCAN") == 0 && ContextCompat.checkSelfPermission(requireActivity(), "android.permission.BLUETOOTH_CONNECT") == 0;
    }

    private final boolean allPermissionsGranted() {
        return isLocationPermissionGranted() && isBluetoothPermissionGranted();
    }

    private final boolean allRequiredSettingsEnabled() {
        return checkIfLocationProviderEnable() && checkIfBluetoothIsEnable();
    }

    private final boolean checkIfLocationProviderEnable() {
        return getGpsConnectionHelper().isGpsEnable();
    }

    private final boolean checkIfBluetoothIsEnable() {
        Object systemService = requireActivity().getSystemService(BluetoothManager.class);
        Intrinsics.checkNotNullExpressionValue(systemService, "getSystemService(...)");
        BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
        Intrinsics.checkNotNullExpressionValue(adapter, "getAdapter(...)");
        return adapter.isEnabled();
    }

    private final void getRuntimeLocationPermissions(Fragment fragment) {
        String[] strArr = this.locationPermissions;
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!isPermissionGranted(str)) {
                arrayList.add(str);
            }
        }
        List list = CollectionsKt.toList(arrayList);
        if (list.isEmpty()) {
            return;
        }
        fragment.requestPermissions((String[]) list.toArray(new String[0]), 1);
    }

    public final void getRuntimeBluetoothPermissions(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String[] strArr = this.bluetoothPermissions;
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!isPermissionGranted(str)) {
                arrayList.add(str);
            }
        }
        List list = CollectionsKt.toList(arrayList);
        if (list.isEmpty()) {
            return;
        }
        fragment.requestPermissions((String[]) list.toArray(new String[0]), 2);
    }

    private final HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel getEnabledBluetoothSection() {
        String string = getString(R$string.magicband_bluetooth_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(string, (String) null, 2, (DefaultConstructorMarker) null);
        String string2 = getString(R$string.magicband_bluetooth_status_not_paired);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(string2, (String) null, 2, (DefaultConstructorMarker) null);
        String string3 = getString(R$string.magicband_bluetooth_button_pair);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return new HawkeyeManageDetailsSectionView.ManageDetailsSectionUIModel.SectionWithTitleDescCta(textWithAccessibility2, new HawkeyeManageDetailsSectionView.ManageDetailsSectionCtaConfiguration(LinkMoreBtnConfigurationKt.getSecondaryStyleBtnConfig(new TextWithAccessibility(string3, (String) null, 2, (DefaultConstructorMarker) null)), isButtonEnabled(), new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.MagicbandLandingFragment$$ExternalSyntheticLambda24
            public final Object invoke() {
                return MagicbandLandingFragment.getEnabledBluetoothSection$lambda$37(this.f$0);
            }
        }), textWithAccessibility);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getEnabledBluetoothSection$lambda$37(MagicbandLandingFragment magicbandLandingFragment) {
        MagicBandDetails magicBandDetails;
        MagicBandDetails magicBandDetails2;
        magicbandLandingFragment.getAnalytics$dcl_magicband_plus_release().trackPairMagicBandMagicBandAction();
        Intent intent = new Intent(magicbandLandingFragment.getContext(), (Class<?>) HawkeyePairingFlowActivity.class);
        intent.putExtra("PAIRING_DATA_KEY", magicbandLandingFragment.getViewModel().getMagicBandFromService());
        MagicBandLandingPageResponse viewContent = magicbandLandingFragment.getViewModel().getViewContent();
        MagicBandConfiguration magicBandConfiguration = null;
        intent.putExtra("PAIRING_MEDIA_KEY", (viewContent == null || (magicBandDetails2 = viewContent.getMagicBandDetails()) == null) ? null : magicBandDetails2.getMagicBandManageBandContent());
        MagicBandLandingPageResponse viewContent2 = magicbandLandingFragment.getViewModel().getViewContent();
        if (viewContent2 != null && (magicBandDetails = viewContent2.getMagicBandDetails()) != null) {
            magicBandConfiguration = magicBandDetails.getMagicBandConfiguration();
        }
        intent.putExtra("PAIRING_CONFIG_KEY", magicBandConfiguration);
        intent.putExtra("MAGICBAND_VERSION", magicbandLandingFragment.getViewModel().getFirmwareUpdateData());
        magicbandLandingFragment.getResult.launch(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: MagicbandLandingFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/MagicbandLandingFragment$Companion;", "", "<init>", "()V", "PERMISSION_REQUEST_LOCATION", "", "PERMISSION_REQUEST_BLUETOOTH", "BLUETOOTH_REQ_CODE", "REQUEST_CODE_CHECK_SETTINGS", "ACTION_APPLICATION_DETAILS_SETTINGS", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(new MagicbandLandingFragment()).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
