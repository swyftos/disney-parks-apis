package com.disney.wdpro.park.tutorial;

import a30.PermissionsItem;
import a30.d;
import a30.e;
import a30.o;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import bp.x;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.analytics.f;
import com.disney.wdpro.park.tutorial.TutorialActivity;
import com.disney.wdpro.support.activities.k;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import ep.q;
import ep.v;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n70.g;
import q80.a;
import q80.a0;
import q80.l;
import q80.m;
import q80.n;
import q80.p;
import q80.z;
import v80.b0;
import w00.g6;
import w00.h6;
import w00.j6;
import w00.k6;
import w00.m6;
import w00.o6;
import w00.p6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0007\b\u0007\u0018\u0000 Ú\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002Û\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J#\u0010\u0018\u001a\u00020\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J+\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\bJ\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\bJ\u0019\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0014¢\u0006\u0004\b+\u0010\bJ\u000f\u0010,\u001a\u00020 H\u0014¢\u0006\u0004\b,\u0010\"J\u0015\u0010-\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\tH\u0014¢\u0006\u0004\b/\u0010\bR(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001608008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b=\u00103\u001a\u0004\b>\u00105\"\u0004\b?\u00107R.\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001608008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b@\u00103\u001a\u0004\bA\u00105\"\u0004\bB\u00107R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0016008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bC\u00103\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bb\u0010O\u001a\u0004\bc\u0010Q\"\u0004\bd\u0010SR\"\u0010e\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\be\u0010O\u001a\u0004\bf\u0010Q\"\u0004\bg\u0010SR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R!\u0010Ó\u0001\u001a\n\u0012\u0005\u0012\u00030Ò\u00010Ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001¨\u0006Ü\u0001"}, d2 = {"Lcom/disney/wdpro/park/tutorial/TutorialActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lq80/a;", "Lwo/a;", "Lq80/l;", "Lwo/b;", "Lwo/c;", "<init>", "()V", "", "o2", "s2", "S2", "W2", "", "position", "V2", "(I)V", "O2", "k3", "q2", "", "", "analyticsMap", "u2", "(Ljava/util/Map;)V", "o3", "onboardingLinkCategory", "onboardingPageDetailname", "", "p2", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "", "P2", "()Z", "Q2", "R2", "t2", "p3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPostResume", "overlapToolbar", "U2", "onDismiss", "onStop", "Lg/b;", "Landroid/content/Intent;", "bluetoothServiceLauncher", "Lg/b;", "b2", "()Lg/b;", "d3", "(Lg/b;)V", "", "bluetoothPermissionLauncher", "o1", "c3", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "g3", "locationPermissionLauncher", "getLocationPermissionLauncher", "f3", "notificationsPermissionLauncher", "b1", "h3", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/view/ViewGroup;", "y2", "()Landroid/view/ViewGroup;", "e3", "(Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "permissionBody", "Landroid/widget/TextView;", "H2", "()Landroid/widget/TextView;", "i3", "(Landroid/widget/TextView;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "permissionImgVw", "Lcom/airbnb/lottie/LottieAnimationView;", "I2", "()Lcom/airbnb/lottie/LottieAnimationView;", "j3", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "permissionPrimaryBtn", "Lcom/disney/wdpro/support/views/HyperionButton;", "J2", "()Lcom/disney/wdpro/support/views/HyperionButton;", "l3", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "permissionTitle", "K2", "m3", "skipText", "M2", "n3", "Lb20/b;", "finderConfiguration", "Lb20/b;", "A2", "()Lb20/b;", "setFinderConfiguration", "(Lb20/b;)V", "Lcom/disney/wdpro/commons/monitor/d;", "timeTracker", "Lcom/disney/wdpro/commons/monitor/d;", "N2", "()Lcom/disney/wdpro/commons/monitor/d;", "setTimeTracker", "(Lcom/disney/wdpro/commons/monitor/d;)V", "Lb30/v;", "performanceTrackingUtil", "Lb30/v;", "G2", "()Lb30/v;", "setPerformanceTrackingUtil", "(Lb30/v;)V", "La30/o;", "tutorialUtils", "La30/o;", "getTutorialUtils", "()La30/o;", "setTutorialUtils", "(La30/o;)V", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/analytics/f;", "v2", "()Lcom/disney/wdpro/park/analytics/f;", "setAnalyticsUtil", "(Lcom/disney/wdpro/park/analytics/f;)V", "Lq80/b;", "bluetoothSettingsHelper", "Lq80/b;", "x2", "()Lq80/b;", "setBluetoothSettingsHelper", "(Lq80/b;)V", "La30/b;", "bluetoothPermission", "La30/b;", "w2", "()La30/b;", "setBluetoothPermission", "(La30/b;)V", "La30/e;", "notificationsPermission", "La30/e;", "D2", "()La30/e;", "setNotificationsPermission", "(La30/e;)V", "Lq80/n;", "notificationsSettingsHelper", "Lq80/n;", "E2", "()Lq80/n;", "setNotificationsSettingsHelper", "(Lq80/n;)V", "Lq80/a0;", "permissionsUtil", "Lq80/a0;", "L2", "()Lq80/a0;", "setPermissionsUtil", "(Lq80/a0;)V", "Lb30/q;", "parkLibLocalizationUtils", "Lb30/q;", "F2", "()Lb30/q;", "setParkLibLocalizationUtils", "(Lb30/q;)V", "La30/d;", "genericMapPrivacyPermissionHandler", "La30/d;", "B2", "()La30/d;", "setGenericMapPrivacyPermissionHandler", "(La30/d;)V", "Lo80/b;", "mapFeatureToggle", "Lo80/b;", "getMapFeatureToggle", "()Lo80/b;", "setMapFeatureToggle", "(Lo80/b;)V", "Ln70/g;", "launcherRegistration", "Ln70/g;", "C2", "()Ln70/g;", "setLauncherRegistration", "(Ln70/g;)V", "Lq80/m;", "defaultLocationSettings", "Lq80/m;", "z2", "()Lq80/m;", "setDefaultLocationSettings$park_lib_release", "(Lq80/m;)V", "", "La30/f;", "permissionList", "Ljava/util/List;", "", "lottiePlayed", "[Z", "currentPosition", "Ljava/lang/Integer;", "Companion", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class TutorialActivity extends k implements a, wo.a, l, wo.b, wo.c {

    @Inject
    public f analyticsUtil;

    @Inject
    public a30.b bluetoothPermission;
    public g.b<String[]> bluetoothPermissionLauncher;
    public g.b<Intent> bluetoothServiceLauncher;

    @Inject
    public q80.b bluetoothSettingsHelper;
    public ViewGroup contentContainer;
    private Integer currentPosition;

    @Inject
    @Named("locationSettingsDefault")
    public m defaultLocationSettings;

    @Inject
    public b20.b finderConfiguration;

    @Inject
    public d genericMapPrivacyPermissionHandler;

    @Inject
    @Named("")
    public g launcherRegistration;
    public g.b<String[]> locationPermissionLauncher;
    public g.b<IntentSenderRequest> locationServiceLauncher;
    private boolean[] lottiePlayed;

    @Inject
    public o80.b mapFeatureToggle;

    @Inject
    public e notificationsPermission;
    public g.b<String> notificationsPermissionLauncher;

    @Inject
    public n notificationsSettingsHelper;

    @Inject
    public q parkLibLocalizationUtils;

    @Inject
    public v performanceTrackingUtil;
    public TextView permissionBody;
    public LottieAnimationView permissionImgVw;
    private List<PermissionsItem> permissionList;
    public HyperionButton permissionPrimaryBtn;
    public TextView permissionTitle;

    @Inject
    public a0 permissionsUtil;
    public TextView skipText;

    @Inject
    public com.disney.wdpro.commons.monitor.d timeTracker;

    @Inject
    public o tutorialUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.tutorial.TutorialActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000bR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000bR\u0014\u0010 \u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u000bR\u0014\u0010!\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u000bR\u0014\u0010#\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u000bR\u0014\u0010$\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u000bR\u0014\u0010%\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u000bR\u0014\u0010&\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u000bR\u0014\u0010'\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u000bR\u0014\u0010(\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u000bR\u0014\u0010)\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u000bR\u0014\u0010*\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u000bR\u0014\u0010+\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u000bR\u0014\u0010,\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u000bR\u0014\u0010-\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u000bR\u0014\u0010.\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u000bR\u0014\u0010/\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u000bR\u0014\u00100\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u000b¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/tutorial/TutorialActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "BUNDLE_PERMISSION", "Ljava/lang/String;", "BUNDLE_RESULTS", "", "DEFAULT_POSITION", "I", "NOTIFICATIONS_POSITION", "LOCATION_POSITION", "BLUETOOTH_POSITION", "BAIDU_PRIVACY", "", "VIEW_FADE_ANIMATION_TIME", "J", "DEBOUNCE_INTERVAL", "TUTORIAL_ACTION_START", "TUTORIAL_LINK_CATEGORY", "TUTORIAL_PAGE_DETAILNAME_START", "TUTORIAL_START_SCREEN_CONTENT", "TUTORIAL_NOTIFICATIONS_SCREEN_CONTENT", "TUTORIAL_PAGE_DETAILNAME_NOTIFICATIONS", "TUTORIAL_NOTIFICATIONS_ENABLE_ACTION", "TUTORIAL_NOTIFICATIONS_LEGAL_OK_ACTION", "TUTORIAL_NOTIFICATIONS_LEGAL_OK_CONTENT", "TUTORIAL_PAGE_DETAILNAME_LOCATION", "TUTORIAL_LOCATION_SCREEN_CONTENT", "TUTORIAL_LOCATION_ENABLE_ACTION", "TUTORIAL_LOCATION_SKIP_ACTION", "TUTORIAL_LOCATION_LEGAL_OK_CONTENT", "TUTORIAL_LOCATION_LEGAL_OK_ACTION", "TUTORIAL_BLUETOOTH_SCREEN_CONTENT", "TUTORIAL_PAGE_DETAILNAME_BLUETOOTH", "TUTORIAL_BLUETOOTH_ENABLE_ACTION", "TUTORIAL_BLUETOOTH_LEGAL_OK_ACTION", "TUTORIAL_BLUETOOTH_LEGAL_OK_CONTENT", "PERMISSION_TYPE_WELCOME", "PERMISSION_TYPE_NOTIFICATIONS", "PERMISSION_TYPE_LOCATION", "PERMISSION_TYPE_BLUETOOTH", "PERMISSION_TYPE_BAIDU_PRIVACY", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Intent a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) TutorialActivity.class);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.support.views.n {
        final /* synthetic */ int $position;
        final /* synthetic */ TutorialActivity this$0;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$a", "Lq80/q;", "", "b", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class a implements q80.q {
            final /* synthetic */ TutorialActivity this$0;

            a(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                n.a aVarA = this.this$0.E2().a();
                if (aVarA == null) {
                    this.this$0.U2(2);
                    return;
                }
                TutorialActivity tutorialActivity = this.this$0;
                ((com.disney.wdpro.commons.d) tutorialActivity).analyticsHelper.b("NotificationsCustomPromptOK", tutorialActivity.p2("OnboardTutorial", ""));
                tutorialActivity.E2().b(tutorialActivity, aVarA);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.tutorial.TutorialActivity$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$b", "Lq80/q;", "", "b", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class C0026b implements q80.q {
            final /* synthetic */ TutorialActivity this$0;

            C0026b(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("LocationCustomPromptOK", this.this$0.p2("OnboardTutorial", ""));
                this.this$0.z2().m(this.this$0);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$c", "Lq80/q;", "", "b", "()V", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class c implements q80.q {
            final /* synthetic */ TutorialActivity this$0;

            c(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                q80.b.a aVarC = this.this$0.x2().c();
                if (aVarC == null) {
                    this.this$0.t2();
                    return;
                }
                TutorialActivity tutorialActivity = this.this$0;
                ((com.disney.wdpro.commons.d) tutorialActivity).analyticsHelper.b("BluetoothCustomPromptOK", tutorialActivity.p2("OnboardTutorial", ""));
                tutorialActivity.x2().d(tutorialActivity, aVarC);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$d", "Lq80/q;", "", "b", "()V", "c", "a", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class d implements q80.q {
            final /* synthetic */ TutorialActivity this$0;

            d(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public void a() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("No", this.this$0.p2("MapPrivacyService", ""));
                this.this$0.t2();
                this.this$0.B2().a(false);
            }

            public void b() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Yes", this.this$0.p2("MapPrivacyService", ""));
                this.this$0.getMapFeatureToggle().b(true);
                this.this$0.B2().a(this.this$0.getMapFeatureToggle().a());
                x.p(this.this$0.getApplicationContext(), "MAP_PERMISSION_LAST_SHOWN_AT", com.disney.wdpro.commons.x.n().getTime());
                this.this$0.t2();
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            public void c() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("LearnMore", this.this$0.p2("MapPrivacyService", ""));
                this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.this$0.getString(o6.baidu_privacy_url))));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, TutorialActivity tutorialActivity) {
            super(1000L);
            this.$position = i;
            this.this$0 = tutorialActivity;
        }

        public void onDebouncedClick(View v) {
            int i = this.$position;
            if (i == 0) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Get Started", this.this$0.p2("OnboardTutorial", "Start"));
                if (!this.this$0.z2().j(this.this$0)) {
                    this.this$0.s2();
                    return;
                } else {
                    this.this$0.L2().m();
                    this.this$0.onDismiss();
                    return;
                }
            }
            if (i == 1) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Enable Notification", this.this$0.p2("OnboardTutorial", "Notifications"));
                z.p(this.this$0, new p(this.this$0.F2().c(o6.cb_android_permissions_dialogs_notification_title), this.this$0.F2().c(o6.cb_android_permissions_dialogs_notification_description)), o6.dialog_button_ok, new a(this.this$0), 0, 0, 0, 112, (Object) null);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d("tools/onboardtutorial/notificationscustomprompt/allownotifications", b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            if (i == 2) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Enable Location Services", this.this$0.p2("OnboardTutorial", "Location"));
                z.p(this.this$0, new p(this.this$0.F2().c(o6.cb_android_permissions_dialogs_location_title), this.this$0.F2().c(o6.cb_android_permissions_dialogs_location_description)), o6.dialog_button_ok, new C0026b(this.this$0), 0, 0, 0, 112, (Object) null);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d("tools/onboardtutorial/locationcustomprompt", b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                z.n(this.this$0, new p(this.this$0.F2().c(o6.cb_first_experience_map_privacy_title), this.this$0.F2().c(o6.cb_first_experience_map_privacy_sub_title)), o6.dialog_button_yes, new d(this.this$0), o6.dialog_button_no, o6.dialog_button_learn_more, p6.PermissionDialogStyle);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d("tools/onboardtutorial/mapPrivacyPrompt", b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Enable Bluetooth Services", this.this$0.p2("OnboardTutorial", "Bluetooth"));
            z.p(this.this$0, new p(this.this$0.F2().c(o6.cb_android_permissions_dialogs_bluetooth_title), this.this$0.F2().c(o6.cb_android_permissions_dialogs_bluetooth_description)), o6.dialog_button_ok, new c(this.this$0), 0, 0, 0, 112, (Object) null);
            ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d("tools/onboardtutorial/bluetoothcustomprompt/accessbluetooth", b.class.getSimpleName(), MapsKt.emptyMap());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$c", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationStart", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ int $position;

        c(int i) {
            this.$position = i;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TutorialActivity.this.y2().setVisibility(0);
            TutorialActivity.this.q2(this.$position);
            TutorialActivity.this.V2(this.$position);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            TutorialActivity.this.y2().setVisibility(4);
        }
    }

    private final void O2() {
        List<PermissionsItem> list = this.permissionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        int size = list.size();
        boolean[] zArr = new boolean[size];
        for (int i = 0; i < size; i++) {
            zArr[i] = false;
        }
        this.lottiePlayed = zArr;
    }

    private final boolean P2() {
        return w2().a();
    }

    private final boolean Q2() {
        return B2().b();
    }

    private final boolean R2() {
        return D2().a();
    }

    private final void S2() {
        if (Q2()) {
            U2(4);
        } else if (P2()) {
            U2(3);
        } else {
            t2();
        }
    }

    @JvmStatic
    public static final Intent T2(Context context) {
        return INSTANCE.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(int position) {
        if (position != 0) {
            boolean[] zArr = this.lottiePlayed;
            boolean[] zArr2 = null;
            if (zArr == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottiePlayed");
                zArr = null;
            }
            if (zArr[position]) {
                return;
            }
            I2().t();
            boolean[] zArr3 = this.lottiePlayed;
            if (zArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottiePlayed");
            } else {
                zArr2 = zArr3;
            }
            zArr2[position] = true;
        }
    }

    private final void W2() {
        h3(C2().q(this, this, getActivityResultRegistry(), new Function1() { // from class: a30.h
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.X2(this.a, ((Boolean) obj).booleanValue()));
            }
        }));
        d3(C2().i(this, this, getActivityResultRegistry(), new Function1() { // from class: a30.i
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.Y2(this.a, (ActivityResult) obj));
            }
        }));
        c3(C2().g(this, this, getActivityResultRegistry(), new Function1() { // from class: a30.j
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.Z2(this.a, (Map) obj));
            }
        }));
        g3(C2().n(this, this, getActivityResultRegistry(), new Function1() { // from class: a30.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.a3(this.a, (ActivityResult) obj));
            }
        }));
        f3(C2().l(this, this, getActivityResultRegistry(), new Function1() { // from class: a30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.b3(this.a, (Map) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X2(TutorialActivity tutorialActivity, boolean z) {
        if (!z) {
            tutorialActivity.U2(2);
            return false;
        }
        tutorialActivity.p3();
        tutorialActivity.U2(2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y2(TutorialActivity tutorialActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            tutorialActivity.t2();
            return false;
        }
        if (tutorialActivity.x2().c() != null) {
            return true;
        }
        tutorialActivity.p3();
        tutorialActivity.t2();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z2(TutorialActivity tutorialActivity, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        Set setEntrySet = map.entrySet();
        if (!setEntrySet.isEmpty()) {
            if (((Boolean) ((Map.Entry) CollectionsKt.first(setEntrySet)).getValue()).booleanValue()) {
                if (tutorialActivity.x2().c() != null) {
                    return true;
                }
                tutorialActivity.p3();
                tutorialActivity.t2();
                return true;
            }
            tutorialActivity.t2();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a3(TutorialActivity tutorialActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() == -1) {
            return true;
        }
        tutorialActivity.S2();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b3(TutorialActivity tutorialActivity, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry != null && ((Boolean) entry.getValue()).booleanValue()) {
            tutorialActivity.p3();
            tutorialActivity.L2().m();
        }
        tutorialActivity.S2();
        return false;
    }

    private final void k3() {
        ArrayList arrayList = new ArrayList();
        this.permissionList = arrayList;
        String strC = F2().c(o6.cb_first_experience_welcome_title);
        String strC2 = F2().c(o6.cb_first_experience_welcome_subtitle);
        String strC3 = F2().c(o6.cb_first_experience_welcome_primary_cta);
        ImageType imageType = ImageType.ANIMATION;
        arrayList.add(new PermissionsItem("Welcome", strC, strC2, strC3, null, new ImageDefinition("dashboard/tutorialIntro.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list = this.permissionList;
        List<PermissionsItem> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        list.add(new PermissionsItem("Notifications", F2().c(o6.cb_first_experience_notification_title), F2().c(o6.cb_first_experience_notification_subtitle), F2().c(o6.cb_first_experience_notification_primary_cta), F2().c(o6.cb_firstExperience_androidNotificationsSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialNotificationsDlrWdw.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list3 = this.permissionList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list3 = null;
        }
        list3.add(new PermissionsItem("Location", F2().c(o6.cb_first_experience_location_title), F2().c(o6.cb_first_experience_location_subtitle), F2().c(o6.cb_first_experience_location_primary_cta), F2().c(o6.cb_firstExperience_androidLocationSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialLocation.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list4 = this.permissionList;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list4 = null;
        }
        list4.add(new PermissionsItem("Bluetooth", F2().c(o6.cb_first_experience_bluetooth_title), F2().c(o6.cb_first_experience_bluetooth_subtitle), F2().c(o6.cb_first_experience_bluetooth_primary_cta), F2().c(o6.cb_firstExperience_androidBluetoothSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialBluetooth.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        if (Q2()) {
            List<PermissionsItem> list5 = this.permissionList;
            if (list5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            } else {
                list2 = list5;
            }
            list2.add(new PermissionsItem("Baidu Privacy", F2().c(o6.cb_first_experience_map_privacy_title), F2().c(o6.cb_first_experience_map_privacy_sub_title), F2().c(o6.cb_first_experience_map_privacy_primary_cta), F2().c(o6.cb_firstExperience_androidMapPrivacySecondaryCTA), new ImageDefinition("dashboard/tutorialLocation.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        }
    }

    private final void o2() {
        View viewFindViewById = findViewById(k6.content_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        e3((ViewGroup) viewFindViewById);
        View viewFindViewById2 = findViewById(k6.permission_body);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        i3((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(k6.permission_imgVw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        j3((LottieAnimationView) viewFindViewById3);
        View viewFindViewById4 = findViewById(k6.permission_primary_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        l3((HyperionButton) viewFindViewById4);
        View viewFindViewById5 = findViewById(k6.permission_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        m3((TextView) viewFindViewById5);
        View viewFindViewById6 = findViewById(k6.skip_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        n3((TextView) viewFindViewById6);
    }

    private final void o3(Map<String, String> analyticsMap) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b("Skip This Step", analyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> p2(String onboardingLinkCategory, String onboardingPageDetailname) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, onboardingLinkCategory), TuplesKt.to("page.detailname", onboardingPageDetailname)});
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void p3() {
        M2().setEnabled(false);
        M2().setOnClickListener(null);
        M2().setTextColor(getResources().getColor(h6.vq_hyperion_blue_300, getTheme()));
        J2().setText(F2().c(o6.cb_firstExperience_locationPrimaryCompletedCta));
        J2().setEnabled(false);
        J2().setCompoundDrawablesWithIntrinsicBounds(j6.ic_checkmark_white, 0, 0, 0);
        J2().setCompoundDrawablePadding(b0.d(10.0f, J2().getContext()));
        J2().setContentDescription(F2().c(o6.cb_firstExperience_locationPrimaryCompletedCta));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q2(final int position) {
        List<PermissionsItem> list = this.permissionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        PermissionsItem permissionsItem = list.get(position);
        K2().setText(permissionsItem.getTitle());
        H2().setText(permissionsItem.getSubtitle());
        J2().setText(permissionsItem.getPrimaryCTATitle());
        J2().setContentDescription(permissionsItem.getPrimaryCTATitle());
        J2().setEnabled(true);
        J2().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        if (position == 0) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/start", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 1) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/notifications", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 2) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/location", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 3) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/bluetooth", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        }
        if (permissionsItem.getSecondaryCTATitle() != null) {
            M2().setVisibility(0);
            M2().setText(permissionsItem.getSecondaryCTATitle());
            M2().setEnabled(true);
        } else {
            M2().setVisibility(4);
        }
        J2().setOnClickListener(new b(position, this));
        M2().setOnClickListener(new View.OnClickListener() { // from class: a30.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialActivity.r2(position, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(int i, TutorialActivity tutorialActivity, View view) {
        if (i == 1) {
            tutorialActivity.o3(tutorialActivity.p2("OnboardTutorial", "Notifications"));
            tutorialActivity.U2(2);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                tutorialActivity.u2(tutorialActivity.p2("OnboardTutorial", "Bluetooth"));
                return;
            } else if (i != 4) {
                tutorialActivity.u2(tutorialActivity.p2("OnboardTutorial", "Start"));
                return;
            } else {
                tutorialActivity.u2(tutorialActivity.p2("OnboardTutorial", "Baidu Privacy"));
                return;
            }
        }
        Map<String, String> mapP2 = tutorialActivity.p2("OnboardTutorial", "Location");
        if (tutorialActivity.P2()) {
            tutorialActivity.o3(mapP2);
            tutorialActivity.U2(3);
        } else if (tutorialActivity.Q2()) {
            tutorialActivity.U2(4);
        } else {
            tutorialActivity.u2(mapP2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s2() {
        U2(R2() ? 1 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t2() {
        onDismiss();
        f.B(v2(), null, 1, null);
    }

    private final void u2(Map<String, String> analyticsMap) {
        o3(analyticsMap);
        onDismiss();
    }

    public final b20.b A2() {
        b20.b bVar = this.finderConfiguration;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderConfiguration");
        return null;
    }

    public final d B2() {
        d dVar = this.genericMapPrivacyPermissionHandler;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericMapPrivacyPermissionHandler");
        return null;
    }

    public final g C2() {
        g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }

    public final e D2() {
        e eVar = this.notificationsPermission;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermission");
        return null;
    }

    public final n E2() {
        n nVar = this.notificationsSettingsHelper;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsSettingsHelper");
        return null;
    }

    public final q F2() {
        q qVar = this.parkLibLocalizationUtils;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
    }

    public final v G2() {
        v vVar = this.performanceTrackingUtil;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    public final TextView H2() {
        TextView textView = this.permissionBody;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionBody");
        return null;
    }

    public final LottieAnimationView I2() {
        LottieAnimationView lottieAnimationView = this.permissionImgVw;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionImgVw");
        return null;
    }

    public final HyperionButton J2() {
        HyperionButton hyperionButton = this.permissionPrimaryBtn;
        if (hyperionButton != null) {
            return hyperionButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionPrimaryBtn");
        return null;
    }

    public final TextView K2() {
        TextView textView = this.permissionTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionTitle");
        return null;
    }

    public final a0 L2() {
        a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

    public final TextView M2() {
        TextView textView = this.skipText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("skipText");
        return null;
    }

    public final com.disney.wdpro.commons.monitor.d N2() {
        com.disney.wdpro.commons.monitor.d dVar = this.timeTracker;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U2(int position) {
        LottieAnimationView lottieAnimationViewI2 = I2();
        List<PermissionsItem> list = this.permissionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        v80.p.i(this, lottieAnimationViewI2, list.get(position).getBackgroundImage(), (Integer) null, (Drawable) null, (v80.n) null, false, 120, (Object) null);
        this.currentPosition = Integer.valueOf(position);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(400L);
        alphaAnimation.setRepeatMode(1);
        y2().startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new c(position));
    }

    public /* bridge */ Context asContext() {
        return super/*wo.h*/.asContext();
    }

    public g.b<String> b1() {
        g.b<String> bVar = this.notificationsPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermissionLauncher");
        return null;
    }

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

    public void d3(g.b<Intent> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.bluetoothServiceLauncher = bVar;
    }

    public final void e3(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.contentContainer = viewGroup;
    }

    public void f3(g.b<String[]> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationPermissionLauncher = bVar;
    }

    public void g3(g.b<IntentSenderRequest> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.locationServiceLauncher = bVar;
    }

    public g.b<String[]> getLocationPermissionLauncher() {
        g.b<String[]> bVar = this.locationPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationPermissionLauncher");
        return null;
    }

    public g.b<IntentSenderRequest> getLocationServiceLauncher() {
        g.b<IntentSenderRequest> bVar = this.locationServiceLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public final o80.b getMapFeatureToggle() {
        o80.b bVar = this.mapFeatureToggle;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapFeatureToggle");
        return null;
    }

    public void h3(g.b<String> bVar) {
        Intrinsics.checkNotNullParameter(bVar, "<set-?>");
        this.notificationsPermissionLauncher = bVar;
    }

    public final void i3(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.permissionBody = textView;
    }

    public final void j3(LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.permissionImgVw = lottieAnimationView;
    }

    public final void l3(HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.permissionPrimaryBtn = hyperionButton;
    }

    public final void m3(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.permissionTitle = textView;
    }

    public final void n3(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.skipText = textView;
    }

    public g.b<String[]> o1() {
        g.b<String[]> bVar = this.bluetoothPermissionLauncher;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermissionLauncher");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(m6.activity_permissions);
        o2();
        k3();
        O2();
        U2(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, g6.animation_bottom_up);
        FrameLayout frameLayout = (FrameLayout) findViewById(k6.permission_body_container);
        frameLayout.startAnimation(animationLoadAnimation);
        frameLayout.setVisibility(0);
        SnowballHeader snowballHeader = getSnowballHeader();
        if (snowballHeader != null) {
            snowballHeader.setNavigationIconColor(androidx.core.content.a.getColor(this, h6.white));
        }
        hideToolbarBackground();
        hideDismissNavigation();
        SnowballHeader snowballHeader2 = getSnowballHeader();
        if (snowballHeader2 != null) {
            snowballHeader2.setVisibility(8);
        }
        W2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        x.o(this, "lastVersionInstalled", A2().e());
        N2().c();
        super.onDismiss();
    }

    protected void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        G2().w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super/*com.disney.wdpro.commons.d*/.onStop();
        ud.v.m(this);
    }

    protected boolean overlapToolbar() {
        return true;
    }

    public final f v2() {
        f fVar = this.analyticsUtil;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtil");
        return null;
    }

    public final a30.b w2() {
        a30.b bVar = this.bluetoothPermission;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermission");
        return null;
    }

    public final q80.b x2() {
        q80.b bVar = this.bluetoothSettingsHelper;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothSettingsHelper");
        return null;
    }

    public final ViewGroup y2() {
        ViewGroup viewGroup = this.contentContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
        return null;
    }

    public final m z2() {
        m mVar = this.defaultLocationSettings;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultLocationSettings");
        return null;
    }
}
