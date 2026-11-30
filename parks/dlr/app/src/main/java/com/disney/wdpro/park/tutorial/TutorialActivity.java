package com.disney.wdpro.park.tutorial;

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
import be.v;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.utils.x;
import com.disney.wdpro.dash.couchbase.t;
import com.disney.wdpro.park.a7;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import com.disney.wdpro.park.b7;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.t6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.permissions.a0;
import com.disney.wdpro.support.permissions.z;
import com.disney.wdpro.support.util.e0;
import com.disney.wdpro.support.util.r;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\b\u0007\b\u0007\u0018\u0000 Ú\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002Û\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\bJ\u000f\u0010\u000b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\bJ\u000f\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0011J#\u0010\u0018\u001a\u00020\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001a\u001a\u00020\t2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J+\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001d2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010\"J\u000f\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b%\u0010\bJ\u000f\u0010&\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010\bJ\u0019\u0010)\u001a\u00020\t2\b\u0010(\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\tH\u0014¢\u0006\u0004\b+\u0010\bJ\u000f\u0010,\u001a\u00020 H\u0014¢\u0006\u0004\b,\u0010\"J\u0015\u0010-\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b-\u0010\u0011J\u000f\u0010.\u001a\u00020\tH\u0014¢\u0006\u0004\b.\u0010\bJ\u000f\u0010/\u001a\u00020\tH\u0014¢\u0006\u0004\b/\u0010\bR(\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R.\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001608008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b9\u00103\u001a\u0004\b:\u00105\"\u0004\b;\u00107R(\u0010=\u001a\b\u0012\u0004\u0012\u00020<008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b=\u00103\u001a\u0004\b>\u00105\"\u0004\b?\u00107R.\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001608008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\b@\u00103\u001a\u0004\bA\u00105\"\u0004\bB\u00107R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u0016008\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bC\u00103\u001a\u0004\bD\u00105\"\u0004\bE\u00107R\"\u0010G\u001a\u00020F8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\"\u0010\\\u001a\u00020[8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bb\u0010O\u001a\u0004\bc\u0010Q\"\u0004\bd\u0010SR\"\u0010e\u001a\u00020M8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\be\u0010O\u001a\u0004\bf\u0010Q\"\u0004\bg\u0010SR\"\u0010i\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010p\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010w\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u0093\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010\u009a\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¡\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¨\u0001\u001a\u00030§\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¨\u0001\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0006\b¬\u0001\u0010\u00ad\u0001R*\u0010¯\u0001\u001a\u00030®\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R*\u0010¶\u0001\u001a\u00030µ\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R*\u0010½\u0001\u001a\u00030¼\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ä\u0001\u001a\u00030Ã\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÄ\u0001\u0010Å\u0001\u001a\u0006\bÆ\u0001\u0010Ç\u0001\"\u0006\bÈ\u0001\u0010É\u0001R*\u0010Ë\u0001\u001a\u00030Ê\u00018\u0000@\u0000X\u0081.¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R!\u0010Ó\u0001\u001a\n\u0012\u0005\u0012\u00030Ò\u00010Ñ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u001a\u0010Ö\u0001\u001a\u00030Õ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u001b\u0010Ø\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001¨\u0006Ü\u0001"}, d2 = {"Lcom/disney/wdpro/park/tutorial/TutorialActivity;", "Lcom/disney/wdpro/support/activities/k;", "Lcom/disney/wdpro/support/permissions/a;", "Ljm/a;", "Lcom/disney/wdpro/support/permissions/l;", "Ljm/b;", "Ljm/c;", "<init>", "()V", "", "l0", "p0", "R0", "V0", "", "position", "U0", "(I)V", "N0", "j1", "n0", "", "", "analyticsMap", "r0", "(Ljava/util/Map;)V", "n1", "onboardingLinkCategory", "onboardingPageDetailname", "", "m0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "", "O0", "()Z", "P0", "Q0", "q0", "o1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onPostResume", "overlapToolbar", "T0", "onDismiss", "onStop", "Lg/c;", "Landroid/content/Intent;", "bluetoothServiceLauncher", "Lg/c;", "L", "()Lg/c;", "c1", "(Lg/c;)V", "", "bluetoothPermissionLauncher", "E", "b1", "Landroidx/activity/result/IntentSenderRequest;", "locationServiceLauncher", "getLocationServiceLauncher", "f1", "locationPermissionLauncher", "getLocationPermissionLauncher", "e1", "notificationsPermissionLauncher", "D", "g1", "Landroid/view/ViewGroup;", "contentContainer", "Landroid/view/ViewGroup;", "v0", "()Landroid/view/ViewGroup;", "d1", "(Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "permissionBody", "Landroid/widget/TextView;", "F0", "()Landroid/widget/TextView;", "h1", "(Landroid/widget/TextView;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "permissionImgVw", "Lcom/airbnb/lottie/LottieAnimationView;", "G0", "()Lcom/airbnb/lottie/LottieAnimationView;", "i1", "(Lcom/airbnb/lottie/LottieAnimationView;)V", "Lcom/disney/wdpro/support/views/HyperionButton;", "permissionPrimaryBtn", "Lcom/disney/wdpro/support/views/HyperionButton;", "H0", "()Lcom/disney/wdpro/support/views/HyperionButton;", "k1", "(Lcom/disney/wdpro/support/views/HyperionButton;)V", "permissionTitle", "J0", "l1", "skipText", "L0", "m1", "Lcom/disney/wdpro/park/finder/b;", "finderConfiguration", "Lcom/disney/wdpro/park/finder/b;", "x0", "()Lcom/disney/wdpro/park/finder/b;", "setFinderConfiguration", "(Lcom/disney/wdpro/park/finder/b;)V", "Lcom/disney/wdpro/commons/monitor/d;", "timeTracker", "Lcom/disney/wdpro/commons/monitor/d;", "M0", "()Lcom/disney/wdpro/commons/monitor/d;", "setTimeTracker", "(Lcom/disney/wdpro/commons/monitor/d;)V", "Lcom/disney/wdpro/park/util/t;", "performanceTrackingUtil", "Lcom/disney/wdpro/park/util/t;", "E0", "()Lcom/disney/wdpro/park/util/t;", "setPerformanceTrackingUtil", "(Lcom/disney/wdpro/park/util/t;)V", "Lcom/disney/wdpro/park/tutorial/p;", "tutorialUtils", "Lcom/disney/wdpro/park/tutorial/p;", "getTutorialUtils", "()Lcom/disney/wdpro/park/tutorial/p;", "setTutorialUtils", "(Lcom/disney/wdpro/park/tutorial/p;)V", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/analytics/f;", "s0", "()Lcom/disney/wdpro/park/analytics/f;", "setAnalyticsUtil", "(Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/support/permissions/b;", "bluetoothSettingsHelper", "Lcom/disney/wdpro/support/permissions/b;", "u0", "()Lcom/disney/wdpro/support/permissions/b;", "setBluetoothSettingsHelper", "(Lcom/disney/wdpro/support/permissions/b;)V", "Lcom/disney/wdpro/park/tutorial/b;", "bluetoothPermission", "Lcom/disney/wdpro/park/tutorial/b;", "t0", "()Lcom/disney/wdpro/park/tutorial/b;", "setBluetoothPermission", "(Lcom/disney/wdpro/park/tutorial/b;)V", "Lcom/disney/wdpro/park/tutorial/f;", "notificationsPermission", "Lcom/disney/wdpro/park/tutorial/f;", "B0", "()Lcom/disney/wdpro/park/tutorial/f;", "setNotificationsPermission", "(Lcom/disney/wdpro/park/tutorial/f;)V", "Lcom/disney/wdpro/support/permissions/n;", "notificationsSettingsHelper", "Lcom/disney/wdpro/support/permissions/n;", "C0", "()Lcom/disney/wdpro/support/permissions/n;", "setNotificationsSettingsHelper", "(Lcom/disney/wdpro/support/permissions/n;)V", "Lcom/disney/wdpro/support/permissions/a0;", "permissionsUtil", "Lcom/disney/wdpro/support/permissions/a0;", "K0", "()Lcom/disney/wdpro/support/permissions/a0;", "setPermissionsUtil", "(Lcom/disney/wdpro/support/permissions/a0;)V", "Lcom/disney/wdpro/park/util/o;", "parkLibLocalizationUtils", "Lcom/disney/wdpro/park/util/o;", "D0", "()Lcom/disney/wdpro/park/util/o;", "setParkLibLocalizationUtils", "(Lcom/disney/wdpro/park/util/o;)V", "Lcom/disney/wdpro/park/tutorial/e;", "genericMapPrivacyPermissionHandler", "Lcom/disney/wdpro/park/tutorial/e;", "y0", "()Lcom/disney/wdpro/park/tutorial/e;", "setGenericMapPrivacyPermissionHandler", "(Lcom/disney/wdpro/park/tutorial/e;)V", "Lz70/b;", "mapFeatureToggle", "Lz70/b;", "A0", "()Lz70/b;", "setMapFeatureToggle", "(Lz70/b;)V", "Lk70/g;", "launcherRegistration", "Lk70/g;", "z0", "()Lk70/g;", "setLauncherRegistration", "(Lk70/g;)V", "Lcom/disney/wdpro/support/permissions/m;", "defaultLocationSettings", "Lcom/disney/wdpro/support/permissions/m;", "w0", "()Lcom/disney/wdpro/support/permissions/m;", "setDefaultLocationSettings$park_lib_release", "(Lcom/disney/wdpro/support/permissions/m;)V", "", "Lcom/disney/wdpro/park/tutorial/g;", "permissionList", "Ljava/util/List;", "", "lottiePlayed", "[Z", "currentPosition", "Ljava/lang/Integer;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TutorialActivity extends com.disney.wdpro.support.activities.k implements com.disney.wdpro.support.permissions.a, jm.a, com.disney.wdpro.support.permissions.l, jm.b, jm.c {
    private static final int BAIDU_PRIVACY = 4;
    private static final int BLUETOOTH_POSITION = 3;

    @NotNull
    public static final String BUNDLE_PERMISSION = "PERMISSIONS";

    @NotNull
    public static final String BUNDLE_RESULTS = "GRANT_RESULTS";
    private static final long DEBOUNCE_INTERVAL = 1000;
    private static final int DEFAULT_POSITION = 0;
    private static final int LOCATION_POSITION = 2;
    private static final int NOTIFICATIONS_POSITION = 1;

    @NotNull
    public static final String PERMISSION_TYPE_BAIDU_PRIVACY = "Baidu Privacy";

    @NotNull
    public static final String PERMISSION_TYPE_BLUETOOTH = "Bluetooth";

    @NotNull
    public static final String PERMISSION_TYPE_LOCATION = "Location";

    @NotNull
    public static final String PERMISSION_TYPE_NOTIFICATIONS = "Notifications";

    @NotNull
    public static final String PERMISSION_TYPE_WELCOME = "Welcome";

    @NotNull
    public static final String TUTORIAL_ACTION_START = "Get Started";

    @NotNull
    public static final String TUTORIAL_BLUETOOTH_ENABLE_ACTION = "Enable Bluetooth Services";

    @NotNull
    public static final String TUTORIAL_BLUETOOTH_LEGAL_OK_ACTION = "BluetoothCustomPromptOK";

    @NotNull
    public static final String TUTORIAL_BLUETOOTH_LEGAL_OK_CONTENT = "tools/onboardtutorial/bluetoothcustomprompt/accessbluetooth";

    @NotNull
    public static final String TUTORIAL_BLUETOOTH_SCREEN_CONTENT = "tools/onboardtutorial/bluetooth";

    @NotNull
    public static final String TUTORIAL_LINK_CATEGORY = "OnboardTutorial";

    @NotNull
    public static final String TUTORIAL_LOCATION_ENABLE_ACTION = "Enable Location Services";

    @NotNull
    public static final String TUTORIAL_LOCATION_LEGAL_OK_ACTION = "LocationCustomPromptOK";

    @NotNull
    public static final String TUTORIAL_LOCATION_LEGAL_OK_CONTENT = "tools/onboardtutorial/locationcustomprompt";

    @NotNull
    public static final String TUTORIAL_LOCATION_SCREEN_CONTENT = "tools/onboardtutorial/location";

    @NotNull
    public static final String TUTORIAL_LOCATION_SKIP_ACTION = "Skip This Step";

    @NotNull
    public static final String TUTORIAL_NOTIFICATIONS_ENABLE_ACTION = "Enable Notification";

    @NotNull
    public static final String TUTORIAL_NOTIFICATIONS_LEGAL_OK_ACTION = "NotificationsCustomPromptOK";

    @NotNull
    public static final String TUTORIAL_NOTIFICATIONS_LEGAL_OK_CONTENT = "tools/onboardtutorial/notificationscustomprompt/allownotifications";

    @NotNull
    public static final String TUTORIAL_NOTIFICATIONS_SCREEN_CONTENT = "tools/onboardtutorial/notifications";

    @NotNull
    public static final String TUTORIAL_PAGE_DETAILNAME_BLUETOOTH = "Bluetooth";

    @NotNull
    public static final String TUTORIAL_PAGE_DETAILNAME_LOCATION = "Location";

    @NotNull
    public static final String TUTORIAL_PAGE_DETAILNAME_NOTIFICATIONS = "Notifications";

    @NotNull
    public static final String TUTORIAL_PAGE_DETAILNAME_START = "Start";

    @NotNull
    public static final String TUTORIAL_START_SCREEN_CONTENT = "tools/onboardtutorial/start";
    private static final long VIEW_FADE_ANIMATION_TIME = 400;

    @Inject
    public com.disney.wdpro.park.analytics.f analyticsUtil;

    @Inject
    public com.disney.wdpro.park.tutorial.b bluetoothPermission;
    public g.c<String[]> bluetoothPermissionLauncher;
    public g.c<Intent> bluetoothServiceLauncher;

    @Inject
    public com.disney.wdpro.support.permissions.b bluetoothSettingsHelper;
    public ViewGroup contentContainer;

    @Nullable
    private Integer currentPosition;

    @Inject
    @Named("locationSettingsDefault")
    public com.disney.wdpro.support.permissions.m defaultLocationSettings;

    @Inject
    public com.disney.wdpro.park.finder.b finderConfiguration;

    @Inject
    public e genericMapPrivacyPermissionHandler;

    @Inject
    @Named("")
    public k70.g launcherRegistration;
    public g.c<String[]> locationPermissionLauncher;
    public g.c<IntentSenderRequest> locationServiceLauncher;
    private boolean[] lottiePlayed;

    @Inject
    public z70.b mapFeatureToggle;

    @Inject
    public f notificationsPermission;
    public g.c<String> notificationsPermissionLauncher;

    @Inject
    public com.disney.wdpro.support.permissions.n notificationsSettingsHelper;

    @Inject
    public com.disney.wdpro.dash.couchbase.o parkLibLocalizationUtils;

    @Inject
    public t performanceTrackingUtil;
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
    public p tutorialUtils;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.park.tutorial.TutorialActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000bR\u0014\u0010\u001d\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\u000bR\u0014\u0010\u001e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\u000bR\u0014\u0010\u001f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\u000bR\u0014\u0010 \u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b \u0010\u000bR\u0014\u0010!\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b!\u0010\u000bR\u0014\u0010\"\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\"\u0010\u000bR\u0014\u0010#\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b#\u0010\u000bR\u0014\u0010$\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b$\u0010\u000bR\u0014\u0010%\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b%\u0010\u000bR\u0014\u0010&\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b&\u0010\u000bR\u0014\u0010'\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b'\u0010\u000bR\u0014\u0010(\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b(\u0010\u000bR\u0014\u0010)\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b)\u0010\u000bR\u0014\u0010*\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b*\u0010\u000bR\u0014\u0010+\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b+\u0010\u000bR\u0014\u0010,\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b,\u0010\u000bR\u0014\u0010-\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b-\u0010\u000bR\u0014\u0010.\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b.\u0010\u000bR\u0014\u0010/\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b/\u0010\u000bR\u0014\u00100\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b0\u0010\u000b¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/tutorial/TutorialActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "", "BUNDLE_PERMISSION", "Ljava/lang/String;", "BUNDLE_RESULTS", "", "DEFAULT_POSITION", "I", "NOTIFICATIONS_POSITION", "LOCATION_POSITION", "BLUETOOTH_POSITION", "BAIDU_PRIVACY", "", "VIEW_FADE_ANIMATION_TIME", "J", "DEBOUNCE_INTERVAL", "TUTORIAL_ACTION_START", "TUTORIAL_LINK_CATEGORY", "TUTORIAL_PAGE_DETAILNAME_START", "TUTORIAL_START_SCREEN_CONTENT", "TUTORIAL_NOTIFICATIONS_SCREEN_CONTENT", "TUTORIAL_PAGE_DETAILNAME_NOTIFICATIONS", "TUTORIAL_NOTIFICATIONS_ENABLE_ACTION", "TUTORIAL_NOTIFICATIONS_LEGAL_OK_ACTION", "TUTORIAL_NOTIFICATIONS_LEGAL_OK_CONTENT", "TUTORIAL_PAGE_DETAILNAME_LOCATION", "TUTORIAL_LOCATION_SCREEN_CONTENT", "TUTORIAL_LOCATION_ENABLE_ACTION", "TUTORIAL_LOCATION_SKIP_ACTION", "TUTORIAL_LOCATION_LEGAL_OK_CONTENT", "TUTORIAL_LOCATION_LEGAL_OK_ACTION", "TUTORIAL_BLUETOOTH_SCREEN_CONTENT", "TUTORIAL_PAGE_DETAILNAME_BLUETOOTH", "TUTORIAL_BLUETOOTH_ENABLE_ACTION", "TUTORIAL_BLUETOOTH_LEGAL_OK_ACTION", "TUTORIAL_BLUETOOTH_LEGAL_OK_CONTENT", "PERMISSION_TYPE_WELCOME", "PERMISSION_TYPE_NOTIFICATIONS", "PERMISSION_TYPE_LOCATION", "PERMISSION_TYPE_BLUETOOTH", "PERMISSION_TYPE_BAIDU_PRIVACY", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent a(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new Intent(context, (Class<?>) TutorialActivity.class);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b", "Lcom/disney/wdpro/support/views/n;", "Landroid/view/View;", "v", "", "onDebouncedClick", "(Landroid/view/View;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends com.disney.wdpro.support.views.n {
        final /* synthetic */ int $position;
        final /* synthetic */ TutorialActivity this$0;

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$a", "Lcom/disney/wdpro/support/permissions/q;", "", "b", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a implements com.disney.wdpro.support.permissions.q {
            final /* synthetic */ TutorialActivity this$0;

            a(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                com.disney.wdpro.support.permissions.n.a aVarA = this.this$0.C0().a();
                if (aVarA == null) {
                    this.this$0.T0(2);
                    return;
                }
                TutorialActivity tutorialActivity = this.this$0;
                ((com.disney.wdpro.commons.d) tutorialActivity).analyticsHelper.b(TutorialActivity.TUTORIAL_NOTIFICATIONS_LEGAL_OK_ACTION, tutorialActivity.m0("OnboardTutorial", ""));
                tutorialActivity.C0().b(tutorialActivity, aVarA);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.park.tutorial.TutorialActivity$b$b, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$b", "Lcom/disney/wdpro/support/permissions/q;", "", "b", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0032b implements com.disney.wdpro.support.permissions.q {
            final /* synthetic */ TutorialActivity this$0;

            C0032b(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("LocationCustomPromptOK", this.this$0.m0("OnboardTutorial", ""));
                this.this$0.w0().m(this.this$0);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$c", "Lcom/disney/wdpro/support/permissions/q;", "", "b", "()V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class c implements com.disney.wdpro.support.permissions.q {
            final /* synthetic */ TutorialActivity this$0;

            c(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public /* bridge */ void a() {
                super.a();
            }

            public void b() {
                com.disney.wdpro.support.permissions.b.a aVarC = this.this$0.u0().c();
                if (aVarC == null) {
                    this.this$0.q0();
                    return;
                }
                TutorialActivity tutorialActivity = this.this$0;
                ((com.disney.wdpro.commons.d) tutorialActivity).analyticsHelper.b("BluetoothCustomPromptOK", tutorialActivity.m0("OnboardTutorial", ""));
                tutorialActivity.u0().d(tutorialActivity, aVarC);
            }

            public /* bridge */ void c() {
                super.c();
            }
        }

        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$b$d", "Lcom/disney/wdpro/support/permissions/q;", "", "b", "()V", "c", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class d implements com.disney.wdpro.support.permissions.q {
            final /* synthetic */ TutorialActivity this$0;

            d(TutorialActivity tutorialActivity) {
                this.this$0 = tutorialActivity;
            }

            public void a() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b(com.disney.wdpro.park.analytics.a.ONBOARDING_BAIDU_CUSTOM_PROMPT_NO_ACTION, this.this$0.m0(com.disney.wdpro.park.analytics.a.MAP_PRIVACY_LINK_CATEGORY, ""));
                this.this$0.q0();
                this.this$0.y0().a(false);
            }

            public void b() {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b(com.disney.wdpro.park.analytics.a.ONBOARDING_BAIDU_CUSTOM_PROMPT_YES_ACTION, this.this$0.m0(com.disney.wdpro.park.analytics.a.MAP_PRIVACY_LINK_CATEGORY, ""));
                this.this$0.A0().b(true);
                this.this$0.y0().a(this.this$0.A0().a());
                x.p(this.this$0.getApplicationContext(), "MAP_PERMISSION_LAST_SHOWN_AT", com.disney.wdpro.commons.x.v().getTime());
                this.this$0.q0();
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
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b(com.disney.wdpro.park.analytics.a.ONBOARDING_BAIDU_CUSTOM_PROMPT_LEARN_MORE_ACTION, this.this$0.m0(com.disney.wdpro.park.analytics.a.MAP_PRIVACY_LINK_CATEGORY, ""));
                this.this$0.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.this$0.getString(a7.baidu_privacy_url))));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i, TutorialActivity tutorialActivity) {
            super(TutorialActivity.DEBOUNCE_INTERVAL);
            this.$position = i;
            this.this$0 = tutorialActivity;
        }

        public void onDebouncedClick(View v) {
            int i = this.$position;
            if (i == 0) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Get Started", this.this$0.m0("OnboardTutorial", "Start"));
                if (!this.this$0.w0().j(this.this$0)) {
                    this.this$0.p0();
                    return;
                } else {
                    this.this$0.K0().m();
                    this.this$0.onDismiss();
                    return;
                }
            }
            if (i == 1) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b(TutorialActivity.TUTORIAL_NOTIFICATIONS_ENABLE_ACTION, this.this$0.m0("OnboardTutorial", "Notifications"));
                z.q(this.this$0, new com.disney.wdpro.support.permissions.p(this.this$0.D0().c(a7.cb_android_permissions_dialogs_notification_title), this.this$0.D0().c(a7.cb_android_permissions_dialogs_notification_description)), a7.dialog_button_ok, new a(this.this$0), 0, 0, 0, 112, (Object) null);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d(TutorialActivity.TUTORIAL_NOTIFICATIONS_LEGAL_OK_CONTENT, b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            if (i == 2) {
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Enable Location Services", this.this$0.m0("OnboardTutorial", "Location"));
                z.q(this.this$0, new com.disney.wdpro.support.permissions.p(this.this$0.D0().c(a7.cb_android_permissions_dialogs_location_title), this.this$0.D0().c(a7.cb_android_permissions_dialogs_location_description)), a7.dialog_button_ok, new C0032b(this.this$0), 0, 0, 0, 112, (Object) null);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d("tools/onboardtutorial/locationcustomprompt", b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            if (i != 3) {
                if (i != 4) {
                    return;
                }
                z.o(this.this$0, new com.disney.wdpro.support.permissions.p(this.this$0.D0().c(a7.cb_first_experience_map_privacy_title), this.this$0.D0().c(a7.cb_first_experience_map_privacy_sub_title)), a7.dialog_button_yes, new d(this.this$0), a7.dialog_button_no, a7.dialog_button_learn_more, b7.PermissionDialogStyle);
                ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d(com.disney.wdpro.park.analytics.a.ONBOARDING_BAIDU_SCREEN_CONTENT, b.class.getSimpleName(), MapsKt.emptyMap());
                return;
            }
            ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.b("Enable Bluetooth Services", this.this$0.m0("OnboardTutorial", "Bluetooth"));
            z.q(this.this$0, new com.disney.wdpro.support.permissions.p(this.this$0.D0().c(a7.cb_android_permissions_dialogs_bluetooth_title), this.this$0.D0().c(a7.cb_android_permissions_dialogs_bluetooth_description)), a7.dialog_button_ok, new c(this.this$0), 0, 0, 0, 112, (Object) null);
            ((com.disney.wdpro.commons.d) this.this$0).analyticsHelper.d(TutorialActivity.TUTORIAL_BLUETOOTH_LEGAL_OK_CONTENT, b.class.getSimpleName(), MapsKt.emptyMap());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"com/disney/wdpro/park/tutorial/TutorialActivity$c", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationStart", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Animation.AnimationListener {
        final /* synthetic */ int $position;

        c(int i) {
            this.$position = i;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TutorialActivity.this.v0().setVisibility(0);
            TutorialActivity.this.n0(this.$position);
            TutorialActivity.this.U0(this.$position);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            TutorialActivity.this.v0().setVisibility(4);
        }
    }

    private final void N0() {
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

    private final boolean O0() {
        return t0().a();
    }

    private final boolean P0() {
        return y0().b();
    }

    private final boolean Q0() {
        return B0().a();
    }

    private final void R0() {
        if (P0()) {
            T0(4);
        } else if (O0()) {
            T0(3);
        } else {
            q0();
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent S0(@NotNull Context context) {
        return INSTANCE.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(int position) {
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
            G0().u();
            boolean[] zArr3 = this.lottiePlayed;
            if (zArr3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottiePlayed");
            } else {
                zArr2 = zArr3;
            }
            zArr2[position] = true;
        }
    }

    private final void V0() {
        g1(z0().q(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.tutorial.i
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.W0(this.a, ((Boolean) obj).booleanValue()));
            }
        }));
        c1(z0().i(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.tutorial.j
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.X0(this.a, (ActivityResult) obj));
            }
        }));
        b1(z0().g(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.tutorial.k
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.Y0(this.a, (Map) obj));
            }
        }));
        f1(z0().n(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.tutorial.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.Z0(this.a, (ActivityResult) obj));
            }
        }));
        e1(z0().l(this, this, getActivityResultRegistry(), new Function1() { // from class: com.disney.wdpro.park.tutorial.m
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TutorialActivity.a1(this.a, (Map) obj));
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W0(TutorialActivity tutorialActivity, boolean z) {
        if (!z) {
            tutorialActivity.T0(2);
            return false;
        }
        tutorialActivity.o1();
        tutorialActivity.T0(2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X0(TutorialActivity tutorialActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() != -1) {
            tutorialActivity.q0();
            return false;
        }
        if (tutorialActivity.u0().c() != null) {
            return true;
        }
        tutorialActivity.o1();
        tutorialActivity.q0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Y0(TutorialActivity tutorialActivity, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        Set setEntrySet = map.entrySet();
        if (!setEntrySet.isEmpty()) {
            if (((Boolean) ((Map.Entry) CollectionsKt.first(setEntrySet)).getValue()).booleanValue()) {
                if (tutorialActivity.u0().c() != null) {
                    return true;
                }
                tutorialActivity.o1();
                tutorialActivity.q0();
                return true;
            }
            tutorialActivity.q0();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean Z0(TutorialActivity tutorialActivity, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(activityResult, "activityResult");
        if (activityResult.b() == -1) {
            return true;
        }
        tutorialActivity.R0();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean a1(TutorialActivity tutorialActivity, Map map) {
        Intrinsics.checkNotNullParameter(map, "isGranted");
        Map.Entry entry = (Map.Entry) CollectionsKt.firstOrNull(map.entrySet());
        if (entry != null && ((Boolean) entry.getValue()).booleanValue()) {
            tutorialActivity.o1();
            tutorialActivity.K0().m();
        }
        tutorialActivity.R0();
        return false;
    }

    private final void j1() {
        ArrayList arrayList = new ArrayList();
        this.permissionList = arrayList;
        String strC = D0().c(a7.cb_first_experience_welcome_title);
        String strC2 = D0().c(a7.cb_first_experience_welcome_subtitle);
        String strC3 = D0().c(a7.cb_first_experience_welcome_primary_cta);
        ImageType imageType = ImageType.ANIMATION;
        arrayList.add(new PermissionsItem(PERMISSION_TYPE_WELCOME, strC, strC2, strC3, null, new ImageDefinition("dashboard/tutorialIntro.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list = this.permissionList;
        List<PermissionsItem> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        list.add(new PermissionsItem("Notifications", D0().c(a7.cb_first_experience_notification_title), D0().c(a7.cb_first_experience_notification_subtitle), D0().c(a7.cb_first_experience_notification_primary_cta), D0().c(a7.cb_firstExperience_androidNotificationsSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialNotificationsDlrWdw.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list3 = this.permissionList;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list3 = null;
        }
        list3.add(new PermissionsItem("Location", D0().c(a7.cb_first_experience_location_title), D0().c(a7.cb_first_experience_location_subtitle), D0().c(a7.cb_first_experience_location_primary_cta), D0().c(a7.cb_firstExperience_androidLocationSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialLocation.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        List<PermissionsItem> list4 = this.permissionList;
        if (list4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list4 = null;
        }
        list4.add(new PermissionsItem("Bluetooth", D0().c(a7.cb_first_experience_bluetooth_title), D0().c(a7.cb_first_experience_bluetooth_subtitle), D0().c(a7.cb_first_experience_bluetooth_primary_cta), D0().c(a7.cb_firstExperience_androidBluetoothSecondaryCtaTitle), new ImageDefinition("dashboard/tutorialBluetooth.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        if (P0()) {
            List<PermissionsItem> list5 = this.permissionList;
            if (list5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            } else {
                list2 = list5;
            }
            list2.add(new PermissionsItem("Baidu Privacy", D0().c(a7.cb_first_experience_map_privacy_title), D0().c(a7.cb_first_experience_map_privacy_sub_title), D0().c(a7.cb_first_experience_map_privacy_primary_cta), D0().c(a7.cb_firstExperience_androidMapPrivacySecondaryCTA), new ImageDefinition("dashboard/tutorialLocation.json", imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null)));
        }
    }

    private final void l0() {
        View viewFindViewById = findViewById(w6.content_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        d1((ViewGroup) viewFindViewById);
        View viewFindViewById2 = findViewById(w6.permission_body);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        h1((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(w6.permission_imgVw);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        i1((LottieAnimationView) viewFindViewById3);
        View viewFindViewById4 = findViewById(w6.permission_primary_btn);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        k1((HyperionButton) viewFindViewById4);
        View viewFindViewById5 = findViewById(w6.permission_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        l1((TextView) viewFindViewById5);
        View viewFindViewById6 = findViewById(w6.skip_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        m1((TextView) viewFindViewById6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, String> m0(String onboardingLinkCategory, String onboardingPageDetailname) {
        return MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", onboardingLinkCategory), TuplesKt.to(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME, onboardingPageDetailname)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n0(final int position) {
        List<PermissionsItem> list = this.permissionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        PermissionsItem permissionsItem = list.get(position);
        J0().setText(permissionsItem.getTitle());
        F0().setText(permissionsItem.getSubtitle());
        H0().setText(permissionsItem.getPrimaryCTATitle());
        H0().setContentDescription(permissionsItem.getPrimaryCTATitle());
        H0().setEnabled(true);
        H0().setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        if (position == 0) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/start", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 1) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d(TUTORIAL_NOTIFICATIONS_SCREEN_CONTENT, TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 2) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/location", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        } else if (position == 3) {
            ((com.disney.wdpro.commons.d) this).analyticsHelper.d("tools/onboardtutorial/bluetooth", TutorialActivity.class.getSimpleName(), MapsKt.emptyMap());
        }
        if (permissionsItem.getSecondaryCTATitle() != null) {
            L0().setVisibility(0);
            L0().setText(permissionsItem.getSecondaryCTATitle());
            L0().setEnabled(true);
        } else {
            L0().setVisibility(4);
        }
        H0().setOnClickListener(new b(position, this));
        L0().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.tutorial.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TutorialActivity.o0(position, this, view);
            }
        });
    }

    private final void n1(Map<String, String> analyticsMap) {
        ((com.disney.wdpro.commons.d) this).analyticsHelper.b("Skip This Step", analyticsMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(int i, TutorialActivity tutorialActivity, View view) {
        if (i == 1) {
            tutorialActivity.n1(tutorialActivity.m0("OnboardTutorial", "Notifications"));
            tutorialActivity.T0(2);
            return;
        }
        if (i != 2) {
            if (i == 3) {
                tutorialActivity.r0(tutorialActivity.m0("OnboardTutorial", "Bluetooth"));
                return;
            } else if (i != 4) {
                tutorialActivity.r0(tutorialActivity.m0("OnboardTutorial", "Start"));
                return;
            } else {
                tutorialActivity.r0(tutorialActivity.m0("OnboardTutorial", "Baidu Privacy"));
                return;
            }
        }
        Map<String, String> mapM0 = tutorialActivity.m0("OnboardTutorial", "Location");
        if (tutorialActivity.O0()) {
            tutorialActivity.n1(mapM0);
            tutorialActivity.T0(3);
        } else if (tutorialActivity.P0()) {
            tutorialActivity.T0(4);
        } else {
            tutorialActivity.r0(mapM0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void o1() {
        L0().setEnabled(false);
        L0().setOnClickListener(null);
        L0().setTextColor(getResources().getColor(t6.vq_hyperion_blue_300, getTheme()));
        H0().setText(D0().c(a7.cb_firstExperience_locationPrimaryCompletedCta));
        H0().setEnabled(false);
        H0().setCompoundDrawablesWithIntrinsicBounds(v6.ic_checkmark_white, 0, 0, 0);
        H0().setCompoundDrawablePadding(e0.d(10.0f, H0().getContext()));
        H0().setContentDescription(D0().c(a7.cb_firstExperience_locationPrimaryCompletedCta));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0() {
        T0(Q0() ? 1 : 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0() {
        onDismiss();
        com.disney.wdpro.park.analytics.f.z(s0(), null, 1, null);
    }

    private final void r0(Map<String, String> analyticsMap) {
        n1(analyticsMap);
        onDismiss();
    }

    @NotNull
    public final z70.b A0() {
        z70.b bVar = this.mapFeatureToggle;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mapFeatureToggle");
        return null;
    }

    @NotNull
    public final f B0() {
        f fVar = this.notificationsPermission;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsPermission");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.n C0() {
        com.disney.wdpro.support.permissions.n nVar = this.notificationsSettingsHelper;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("notificationsSettingsHelper");
        return null;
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

    @NotNull
    public final com.disney.wdpro.dash.couchbase.o D0() {
        com.disney.wdpro.dash.couchbase.o oVar = this.parkLibLocalizationUtils;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parkLibLocalizationUtils");
        return null;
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

    @NotNull
    public final t E0() {
        t tVar = this.performanceTrackingUtil;
        if (tVar != null) {
            return tVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("performanceTrackingUtil");
        return null;
    }

    @NotNull
    public final TextView F0() {
        TextView textView = this.permissionBody;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionBody");
        return null;
    }

    @NotNull
    public final LottieAnimationView G0() {
        LottieAnimationView lottieAnimationView = this.permissionImgVw;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionImgVw");
        return null;
    }

    @NotNull
    public final HyperionButton H0() {
        HyperionButton hyperionButton = this.permissionPrimaryBtn;
        if (hyperionButton != null) {
            return hyperionButton;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionPrimaryBtn");
        return null;
    }

    @NotNull
    public final TextView J0() {
        TextView textView = this.permissionTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionTitle");
        return null;
    }

    @NotNull
    public final a0 K0() {
        a0 a0Var = this.permissionsUtil;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtil");
        return null;
    }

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
    public final TextView L0() {
        TextView textView = this.skipText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("skipText");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.commons.monitor.d M0() {
        com.disney.wdpro.commons.monitor.d dVar = this.timeTracker;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("timeTracker");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void T0(int position) {
        LottieAnimationView lottieAnimationViewG0 = G0();
        List<PermissionsItem> list = this.permissionList;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permissionList");
            list = null;
        }
        r.j(this, lottieAnimationViewG0, list.get(position).getBackgroundImage(), (Integer) null, (Drawable) null, (com.disney.wdpro.support.util.p) null, false, 120, (Object) null);
        this.currentPosition = Integer.valueOf(position);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, ActionSheetAnimator.FINAL_POSITION_ZERO);
        alphaAnimation.setDuration(VIEW_FADE_ANIMATION_TIME);
        alphaAnimation.setRepeatMode(1);
        v0().startAnimation(alphaAnimation);
        alphaAnimation.setAnimationListener(new c(position));
    }

    @NotNull
    public /* bridge */ Context asContext() {
        return super/*jm.h*/.asContext();
    }

    public void b1(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothPermissionLauncher = cVar;
    }

    public void c1(@NotNull g.c<Intent> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.bluetoothServiceLauncher = cVar;
    }

    public final void d1(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.contentContainer = viewGroup;
    }

    public void e1(@NotNull g.c<String[]> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationPermissionLauncher = cVar;
    }

    public void f1(@NotNull g.c<IntentSenderRequest> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.locationServiceLauncher = cVar;
    }

    public void g1(@NotNull g.c<String> cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.notificationsPermissionLauncher = cVar;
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

    @NotNull
    public g.c<IntentSenderRequest> getLocationServiceLauncher() {
        g.c<IntentSenderRequest> cVar = this.locationServiceLauncher;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationServiceLauncher");
        return null;
    }

    public final void h1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.permissionBody = textView;
    }

    public final void i1(@NotNull LottieAnimationView lottieAnimationView) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<set-?>");
        this.permissionImgVw = lottieAnimationView;
    }

    public final void k1(@NotNull HyperionButton hyperionButton) {
        Intrinsics.checkNotNullParameter(hyperionButton, "<set-?>");
        this.permissionPrimaryBtn = hyperionButton;
    }

    public final void l1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.permissionTitle = textView;
    }

    public final void m1(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.skipText = textView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(y6.activity_permissions);
        l0();
        j1();
        N0();
        T0(0);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, s6.animation_bottom_up);
        FrameLayout frameLayout = (FrameLayout) findViewById(w6.permission_body_container);
        frameLayout.startAnimation(animationLoadAnimation);
        frameLayout.setVisibility(0);
        SnowballHeader snowballHeader = getSnowballHeader();
        if (snowballHeader != null) {
            snowballHeader.setNavigationIconColor(androidx.core.content.a.getColor(this, t6.white));
        }
        hideToolbarBackground();
        hideDismissNavigation();
        SnowballHeader snowballHeader2 = getSnowballHeader();
        if (snowballHeader2 != null) {
            snowballHeader2.setVisibility(8);
        }
        V0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDismiss() {
        x.o(this, p.KEY_LAST_TUTORIAL_VERSION_INSTALLED, x0().e());
        M0().c();
        super.onDismiss();
    }

    protected void onPostResume() {
        super/*androidx.appcompat.app.d*/.onPostResume();
        E0().w();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStop() {
        super/*com.disney.wdpro.commons.d*/.onStop();
        v.m(this);
    }

    protected boolean overlapToolbar() {
        return true;
    }

    @NotNull
    public final com.disney.wdpro.park.analytics.f s0() {
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsUtil");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.tutorial.b t0() {
        com.disney.wdpro.park.tutorial.b bVar = this.bluetoothPermission;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothPermission");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.b u0() {
        com.disney.wdpro.support.permissions.b bVar = this.bluetoothSettingsHelper;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bluetoothSettingsHelper");
        return null;
    }

    @NotNull
    public final ViewGroup v0() {
        ViewGroup viewGroup = this.contentContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.support.permissions.m w0() {
        com.disney.wdpro.support.permissions.m mVar = this.defaultLocationSettings;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("defaultLocationSettings");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.park.finder.b x0() {
        com.disney.wdpro.park.finder.b bVar = this.finderConfiguration;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("finderConfiguration");
        return null;
    }

    @NotNull
    public final e y0() {
        e eVar = this.genericMapPrivacyPermissionHandler;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("genericMapPrivacyPermissionHandler");
        return null;
    }

    @NotNull
    public final k70.g z0() {
        k70.g gVar = this.launcherRegistration;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherRegistration");
        return null;
    }
}
