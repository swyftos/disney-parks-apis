package com.disney.wdpro.qr_core.display.ui;

import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.s0;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import androidx.lifecycle.x1;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.qr_core.display.data.Avatar;
import com.disney.wdpro.qr_core.display.data.QRCodeData;
import com.disney.wdpro.qr_core.display.data.QRStatus;
import com.disney.wdpro.qr_core.display.rest.AgeBand;
import com.disney.wdpro.qr_core.ui.ExpandableTextView;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0081\u00012\u00020\u0001:\u0002\u0082\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\fJ!\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\u00042\u0006\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020 H\u0002¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020\u00042\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020 2\u000e\b\u0002\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u000200H\u0002¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u001eH\u0016¢\u0006\u0004\b5\u00106J-\u0010:\u001a\u0004\u0018\u0001092\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010\u0003R\"\u0010B\u001a\u00020A8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010I\u001a\u00020H8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u0016\u0010V\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010Y\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010eR\u0016\u0010g\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010_R\u0016\u0010i\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010k\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bk\u0010_R\u0016\u0010m\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010o\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010_R\u0016\u0010p\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bp\u0010nR\u0016\u0010q\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010nR\u0016\u0010r\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010nR\u0016\u0010t\u001a\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0016\u0010v\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bv\u0010nR\u0018\u0010w\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010nR\u0018\u0010x\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010_R\u0018\u0010y\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010nR\u0018\u0010z\u001a\u0004\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010nR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b|\u0010}R\u0015\u0010\u0080\u0001\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007f¨\u0006\u0083\u0001"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/q;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "b1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroidx/constraintlayout/widget/ConstraintLayout;", "x0", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroidx/constraintlayout/widget/ConstraintLayout;", "w0", "v0", "U0", "W0", "Y0", "z0", "C0", "", "initializing", "g1", "(Z)V", "", "Q0", "(Z)I", "O0", "i1", "D0", "Landroid/content/Context;", "ctx", "", "M0", "(Landroid/content/Context;)Ljava/lang/String;", "actionName", "categoryValue", "j1", "(Ljava/lang/String;Ljava/lang/String;)V", "stateName", "trackState", "(Ljava/lang/String;)V", "title", "message", "Lkotlin/Function0;", "action", "c1", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lcom/disney/wdpro/qr_core/display/data/Avatar;", "avatar", "B0", "(Lcom/disney/wdpro/qr_core/display/data/Avatar;)V", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "A0", "(Landroid/view/ViewGroup;)V", "onActivityCreated", "(Landroid/os/Bundle;)V", "onResume", "Ls50/j;", "viewModelFactory", "Ls50/j;", "R0", "()Ls50/j;", "setViewModelFactory$profile_qr_core_release", "(Ls50/j;)V", "Lq50/a;", "analytics", "Lq50/a;", "L0", "()Lq50/a;", "setAnalytics$profile_qr_core_release", "(Lq50/a;)V", "Lcom/disney/wdpro/qr_core/display/ui/u;", "qrShowViewModel$delegate", "Lkotlin/Lazy;", "P0", "()Lcom/disney/wdpro/qr_core/display/ui/u;", "qrShowViewModel", "Lcom/disney/wdpro/qr_core/display/ui/s;", "fragmentState", "Lcom/disney/wdpro/qr_core/display/ui/s;", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "ageBand", "Lcom/disney/wdpro/qr_core/display/rest/AgeBand;", "Lp50/e;", "style", "Lp50/e;", "qrLoaderContainer", "Landroid/view/View;", "Landroid/widget/FrameLayout;", "qrCodeLayout", "Landroid/widget/FrameLayout;", "Landroid/widget/Button;", "qrStatusButton", "Landroid/widget/Button;", "qrContinueButton", "qrCodeView", "Landroid/widget/ImageView;", "qrCodeImage", "Landroid/widget/ImageView;", "qrConfirmationIcon", "Landroid/widget/TextView;", "qrConfirmationText", "Landroid/widget/TextView;", "qrManualCodeSection", "qrManualCode", "qrManualCodeLabel", "qrCodeExpiry", "Lcom/disney/wdpro/qr_core/ui/ExpandableTextView;", "qrManuelCodeHowTo", "Lcom/disney/wdpro/qr_core/ui/ExpandableTextView;", "qrTitle", "qrNameLabel", "qrLinkingReservationView", "qrLinkingReservationLink", "qrAreYouAPlanner", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "qrLoader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "S0", "()Z", "isChild", "Companion", "a", "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nQRShowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRShowFragment.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowFragment\n+ 2 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n106#2,15:479\n29#3:494\n1#4:495\n*S KotlinDebug\n*F\n+ 1 QRShowFragment.kt\ncom/disney/wdpro/qr_core/display/ui/QRShowFragment\n*L\n68#1:479,15\n440#1:494\n*E\n"})
public final class q extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String CONSENT_DIALOG_TAG = "CONSENT_DIALOG_TAG";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String FRAGMENT_STATE = "FRAGMENT_STATE";

    @NotNull
    private static final String FRAGMENT_STYLE = "FRAGMENT_STYLE";
    public Trace _nr_trace;

    @NotNull
    private AgeBand ageBand;

    @Inject
    public q50.a analytics;

    @NotNull
    private s fragmentState;

    @Nullable
    private TextView qrAreYouAPlanner;
    private TextView qrCodeExpiry;
    private ImageView qrCodeImage;
    private FrameLayout qrCodeLayout;
    private View qrCodeView;
    private View qrConfirmationIcon;
    private TextView qrConfirmationText;
    private Button qrContinueButton;

    @Nullable
    private TextView qrLinkingReservationLink;

    @Nullable
    private View qrLinkingReservationView;
    private VistaRadialLoader qrLoader;
    private View qrLoaderContainer;
    private TextView qrManualCode;
    private TextView qrManualCodeLabel;
    private View qrManualCodeSection;
    private ExpandableTextView qrManuelCodeHowTo;

    @Nullable
    private TextView qrNameLabel;

    /* JADX INFO: renamed from: qrShowViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy qrShowViewModel;
    private Button qrStatusButton;
    private TextView qrTitle;

    @NotNull
    private p50.e style;

    @Inject
    public s50.j viewModelFactory;

    /* JADX INFO: renamed from: com.disney.wdpro.qr_core.display.ui.q$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/qr_core/display/ui/q$a;", "", "<init>", "()V", "Lcom/disney/wdpro/qr_core/display/ui/s;", "state", "Lp50/e;", "style", "Lcom/disney/wdpro/qr_core/display/ui/q;", "a", "(Lcom/disney/wdpro/qr_core/display/ui/s;Lp50/e;)Lcom/disney/wdpro/qr_core/display/ui/q;", "", q.FRAGMENT_STATE, "Ljava/lang/String;", q.FRAGMENT_STYLE, q.CONSENT_DIALOG_TAG, "profile-qr-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final q a(@NotNull s state, @NotNull p50.e style) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(style, "style");
            q qVar = new q();
            Bundle bundle = new Bundle();
            bundle.putSerializable(q.FRAGMENT_STATE, state);
            bundle.putSerializable(q.FRAGMENT_STYLE, style);
            qVar.setArguments(bundle);
            return qVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[p50.e.values().length];
            try {
                iArr[p50.e.STARWARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p50.e.FAB_50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p50.e.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[s.values().length];
            try {
                iArr2[s.SHOW_QRCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[s.SHOW_STATUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AgeBand.values().length];
            try {
                iArr3[AgeBand.CHILD.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[AgeBand.ADULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[AgeBand.TEEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[p50.b.values().length];
            try {
                iArr4[p50.b.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$5\n*L\n1#1,222:1\n*E\n"})
    public static final class c extends Lambda implements Function0<Fragment> {
        final /* synthetic */ Fragment $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.$this_viewModels = fragment;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Fragment m564invoke() {
            return this.$this_viewModels;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/x1;", "invoke", "()Landroidx/lifecycle/x1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$owner$4\n*L\n1#1,222:1\n*E\n"})
    public static final class d extends Lambda implements Function0<x1> {
        final /* synthetic */ Function0 $ownerProducer;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0) {
            super(0);
            this.$ownerProducer = function0;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final x1 m565invoke() {
            return (x1) this.$ownerProducer.invoke();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Landroidx/lifecycle/w1;", "invoke", "()Landroidx/lifecycle/w1;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$6\n*L\n1#1,222:1\n*E\n"})
    public static final class e extends Lambda implements Function0<w1> {
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Lazy lazy) {
            super(0);
            this.$owner$delegate = lazy;
        }

        @NotNull
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final w1 m566invoke() {
            return s0.a(this.$owner$delegate).getViewModelStore();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/r1;", "VM", "Lz5/a;", "invoke", "()Lz5/a;", "<anonymous>"}, k = 3, mv = {2, 2, 0})
    @SourceDebugExtension({"SMAP\nFragmentViewModelLazy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewModelLazy.kt\nandroidx/fragment/app/FragmentViewModelLazyKt$viewModels$7\n*L\n1#1,222:1\n*E\n"})
    public static final class f extends Lambda implements Function0<z5.a> {
        final /* synthetic */ Function0 $extrasProducer;
        final /* synthetic */ Lazy $owner$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Function0 function0, Lazy lazy) {
            super(0);
            this.$extrasProducer = function0;
            this.$owner$delegate = lazy;
        }

        @NotNull
        public final z5.a invoke() {
            z5.a aVar;
            Function0 function0 = this.$extrasProducer;
            if (function0 != null && (aVar = (z5.a) function0.invoke()) != null) {
                return aVar;
            }
            androidx.lifecycle.s sVarA = s0.a(this.$owner$delegate);
            androidx.lifecycle.s sVar = sVarA instanceof androidx.lifecycle.s ? sVarA : null;
            return sVar != null ? sVar.getDefaultViewModelCreationExtras() : z5.a.b.c;
        }
    }

    public q() {
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.qr_core.display.ui.h
            public final Object invoke() {
                return q.a1(this.a);
            }
        };
        Lazy lazy = LazyKt.lazy(LazyThreadSafetyMode.NONE, new d(new c(this)));
        this.qrShowViewModel = s0.b(this, Reflection.getOrCreateKotlinClass(u.class), new e(lazy), new f(null, lazy), function0);
        this.fragmentState = s.SHOW_STATUS;
        this.ageBand = AgeBand.CHILD;
        this.style = p50.e.DEFAULT;
    }

    private final void B0(Avatar avatar) {
        com.disney.wdpro.qr_core.display.ui.d.Companion aVar = com.disney.wdpro.qr_core.display.ui.d.INSTANCE;
        String avatarMobileSquare = avatar.getMedia().getAvatarMobileSquare();
        aVar.a(avatarMobileSquare != null ? Uri.parse(avatarMobileSquare) : null).show(getParentFragmentManager(), CONSENT_DIALOG_TAG);
    }

    private final void C0() {
        P0().y(this.ageBand);
    }

    private final void D0() {
        P0().A().observe(getViewLifecycleOwner(), new r(new Function1() { // from class: com.disney.wdpro.qr_core.display.ui.j
            public final Object invoke(Object obj) {
                return q.E0(this.a, (Result) obj);
            }
        }));
        P0().z().observe(getViewLifecycleOwner(), new r(new Function1() { // from class: com.disney.wdpro.qr_core.display.ui.k
            public final Object invoke(Object obj) {
                return q.F0(this.a, (Result) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(q qVar, Result result) {
        Intrinsics.checkNotNull(result);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            Bitmap bitmap = (Bitmap) obj;
            ImageView imageView = qVar.qrCodeImage;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeImage");
                imageView = null;
            }
            imageView.setImageBitmap(bitmap);
        }
        Result.exceptionOrNull-impl(obj);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(final q qVar, Result result) {
        String strG;
        Context context = qVar.getContext();
        if (context == null) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(result);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            QRCodeData qRCodeData = (QRCodeData) obj;
            qVar.ageBand = qRCodeData.getAgeBand();
            qVar.g1(false);
            TextView textView = qVar.qrNameLabel;
            if (textView != null) {
                textView.setText(qRCodeData.getName());
            }
            TextView textView2 = qVar.qrManualCode;
            TextView textView3 = null;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrManualCode");
                textView2 = null;
            }
            textView2.setText(qRCodeData.getOtp());
            View view = qVar.qrManualCodeSection;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrManualCodeSection");
                view = null;
            }
            view.setVisibility(0);
            TextView textView4 = qVar.qrCodeExpiry;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeExpiry");
            } else {
                textView3 = textView4;
            }
            try {
                int minutes = (int) TimeUnit.SECONDS.toMinutes(Long.parseLong(qRCodeData.getExpiresInSec()));
                strG = v50.b.e(context.getResources(), p50.h.qr_code_expiry_plurals, minutes, String.valueOf(minutes));
            } catch (NumberFormatException unused) {
                strG = v50.b.g(context, p50.h.qr_code_expiry, new String[0]);
            }
            textView3.setText(strG);
            if (qVar.ageBand != AgeBand.CHILD) {
                qVar.B0(qRCodeData.getGuestAvatar());
            }
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            Intrinsics.checkNotNull(th, "null cannot be cast to non-null type com.disney.wdpro.qr_core.QRCodeException");
            if (b.$EnumSwitchMapping$3[((p50.c) th).getErrorCode().ordinal()] == 1) {
                qVar.c1(v50.b.g(context, p50.h.qr_network_error_title, new String[0]), v50.b.g(context, p50.h.qr_network_error_message, new String[0]), new Function0() { // from class: com.disney.wdpro.qr_core.display.ui.p
                    public final Object invoke() {
                        return q.G0(this.a);
                    }
                });
            } else {
                qVar.c1(v50.b.g(context, p50.h.qr_generate_qr_error_title, new String[0]), v50.b.g(context, p50.h.qr_generate_qr_error_message, new String[0]), new Function0() { // from class: com.disney.wdpro.qr_core.display.ui.f
                    public final Object invoke() {
                        return q.K0(this.a);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(q qVar) {
        androidx.fragment.app.r activity = qVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(q qVar) {
        androidx.fragment.app.r activity = qVar.getActivity();
        if (activity != null) {
            activity.finish();
        }
        return Unit.INSTANCE;
    }

    private final String M0(Context ctx) {
        if (this.style == p50.e.STARWARS && !S0()) {
            return v50.b.g(ctx, p50.h.qr_text_confirmation_message_adult_starwars, new String[0]);
        }
        if (this.style == p50.e.FAB_50) {
            return v50.b.g(ctx, p50.h.qr_text_confirmation_message_child_fab50, new String[0]);
        }
        return S0() ? v50.b.g(ctx, p50.h.qr_text_confirmation_message_child, new String[0]) : v50.b.g(ctx, p50.h.qr_text_confirmation_message_adult, new String[0]);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int O0(boolean initializing) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[this.style.ordinal()];
        if (i == 1) {
            return (initializing || S0()) ? 8 : 0;
        }
        if (i == 2) {
            return initializing ? 8 : 0;
        }
        if (i == 3) {
            return 8;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final u P0() {
        return (u) this.qrShowViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final int Q0(boolean initializing) throws NoWhenBranchMatchedException {
        int i = b.$EnumSwitchMapping$0[this.style.ordinal()];
        if (i == 1) {
            return (initializing || !S0()) ? 8 : 0;
        }
        if (i == 2 || i == 3) {
            return 8;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean S0() {
        return this.ageBand == AgeBand.CHILD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T0(q qVar, Boolean bool) {
        View view = qVar.qrLoaderContainer;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLoaderContainer");
            view = null;
        }
        view.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    private final void U0() {
        Button button = this.qrStatusButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrStatusButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.display.ui.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.V0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(q qVar, View view) {
        qVar.j1("CheckStatus", qVar.S0() ? "ChildAccountLinking" : "AdultAccountLinking");
        qVar.z0();
    }

    private final void W0() {
        Button button = this.qrContinueButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrContinueButton");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.display.ui.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.X0(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X0(q qVar, View view) {
        qVar.j1(AnalyticsTrackActions.TRACK_VPW_DIALOG_CANCEL, qVar.S0() ? "ChildAccountLinking" : "AdultAccountLinking");
        androidx.fragment.app.r activity = qVar.getActivity();
        if (activity != null) {
            activity.setResult(-1);
        }
        androidx.fragment.app.r activity2 = qVar.getActivity();
        if (activity2 != null) {
            activity2.finish();
        }
    }

    private final void Y0() {
        P0().B().observe(getViewLifecycleOwner(), new r(new Function1() { // from class: com.disney.wdpro.qr_core.display.ui.l
            public final Object invoke(Object obj) {
                return q.Z0(this.a, (Result) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Z0(q qVar, Result result) throws NoWhenBranchMatchedException {
        Context context = qVar.getContext();
        if (context == null) {
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNull(result);
        Object obj = result.unbox-impl();
        if (Result.isSuccess-impl(obj)) {
            if (((QRStatus) obj) == QRStatus.LINKED) {
                qVar.trackState(qVar.S0() ? "content/childaccount/linksuccessfull" : "content/adultaccount/linksuccessfull");
                qVar.i1();
            } else {
                d1(qVar, v50.b.g(context, p50.h.qr_not_linked_title, new String[0]), v50.b.g(context, p50.h.qr_not_linked_message, new String[0]), null, 4, null);
            }
        }
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th != null) {
            Intrinsics.checkNotNull(th, "null cannot be cast to non-null type com.disney.wdpro.qr_core.QRCodeException");
            if (b.$EnumSwitchMapping$3[((p50.c) th).getErrorCode().ordinal()] == 1) {
                d1(qVar, v50.b.g(context, p50.h.qr_network_error_title, new String[0]), v50.b.g(context, p50.h.qr_network_error_message, new String[0]), null, 4, null);
            } else {
                d1(qVar, v50.b.g(context, p50.h.qr_check_status_error_title, new String[0]), v50.b.g(context, p50.h.qr_check_status_error_message, new String[0]), null, 4, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c a1(q qVar) {
        return qVar.R0();
    }

    private final void b1() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        TextView textView = this.qrTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTitle");
            textView = null;
        }
        textView.setText(v50.b.g(context, p50.h.qr_code_screen_title, new String[0]));
        Button button = this.qrStatusButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrStatusButton");
            button = null;
        }
        button.setText(v50.b.g(context, p50.h.qr_button_status, new String[0]));
        Button button2 = this.qrContinueButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrContinueButton");
            button2 = null;
        }
        button2.setText(v50.b.g(context, p50.h.qr_button_continue, new String[0]));
        TextView textView3 = this.qrLinkingReservationLink;
        if (textView3 != null) {
            textView3.setText(v50.b.g(context, p50.h.qr_linking_reservation, new String[0]));
        }
        TextView textView4 = this.qrAreYouAPlanner;
        if (textView4 != null) {
            textView4.setText(v50.b.g(context, p50.h.qr_are_you_a_planner, new String[0]));
        }
        ExpandableTextView expandableTextView = this.qrManuelCodeHowTo;
        if (expandableTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrManuelCodeHowTo");
            expandableTextView = null;
        }
        expandableTextView.k(v50.b.g(context, p50.h.qr_manual_code_howto_label, new String[0]), this.style == p50.e.STARWARS ? v50.b.g(context, p50.h.qr_manual_code_howto_instructions_starwars, new String[0]) : v50.b.g(context, p50.h.qr_manual_code_howto_instructions_default, new String[0]));
        TextView textView5 = this.qrManualCodeLabel;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrManualCodeLabel");
        } else {
            textView2 = textView5;
        }
        textView2.setText(v50.b.g(context, p50.h.qr_manual_code_label, new String[0]));
    }

    private final void c1(String title, String message, final Function0<Unit> action) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        com.disney.wdpro.qr_core.ui.g.c(context, null, false, false, title, message, new Function2() { // from class: com.disney.wdpro.qr_core.display.ui.g
            public final Object invoke(Object obj, Object obj2) {
                return q.f1(action, (Dialog) obj, (View) obj2);
            }
        }, 2, null).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void d1(q qVar, String str, String str2, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.disney.wdpro.qr_core.display.ui.o
                public final Object invoke() {
                    return q.e1();
                }
            };
        }
        qVar.c1(str, str2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e1() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f1(Function0 function0, Dialog dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$this$bottomMessageDialog");
        Intrinsics.checkNotNullParameter(view, "it");
        dialog.dismiss();
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void g1(boolean initializing) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.fragmentState = s.SHOW_QRCODE;
        TextView textView = this.qrTitle;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrTitle");
            textView = null;
        }
        textView.setText(v50.b.g(context, p50.h.qr_code_screen_title, new String[0]));
        Button button = this.qrStatusButton;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrStatusButton");
            button = null;
        }
        button.setVisibility(Q0(initializing));
        Button button2 = this.qrContinueButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrContinueButton");
            button2 = null;
        }
        button2.setVisibility(O0(initializing));
        View view = this.qrCodeView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeView");
            view = null;
        }
        view.setVisibility(0);
        ImageView imageView = this.qrCodeImage;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeImage");
            imageView = null;
        }
        imageView.setVisibility(0);
        View view2 = this.qrConfirmationIcon;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrConfirmationIcon");
            view2 = null;
        }
        view2.setVisibility(8);
        TextView textView3 = this.qrConfirmationText;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrConfirmationText");
        } else {
            textView2 = textView3;
        }
        textView2.setText(M0(context));
        View view3 = this.qrLinkingReservationView;
        if (view3 != null) {
            view3.setVisibility((initializing || S0()) ? 8 : 0);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void i1() throws NoWhenBranchMatchedException {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.fragmentState = s.SHOW_STATUS;
        Button button = this.qrStatusButton;
        FrameLayout frameLayout = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrStatusButton");
            button = null;
        }
        button.setVisibility(8);
        Button button2 = this.qrContinueButton;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrContinueButton");
            button2 = null;
        }
        button2.setVisibility(0);
        View view = this.qrCodeView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeView");
            view = null;
        }
        view.setVisibility(8);
        ImageView imageView = this.qrCodeImage;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeImage");
            imageView = null;
        }
        imageView.setVisibility(8);
        View view2 = this.qrConfirmationIcon;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrConfirmationIcon");
            view2 = null;
        }
        view2.setVisibility(0);
        TextView textView = this.qrConfirmationText;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrConfirmationText");
            textView = null;
        }
        textView.setText(v50.b.g(context, p50.h.qr_text_scan_complete, new String[0]));
        View view3 = this.qrManualCodeSection;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrManualCodeSection");
            view3 = null;
        }
        view3.setVisibility(8);
        ExpandableTextView expandableTextView = this.qrManuelCodeHowTo;
        if (expandableTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrManuelCodeHowTo");
            expandableTextView = null;
        }
        expandableTextView.setVisibility(8);
        View view4 = this.qrLinkingReservationView;
        if (view4 != null) {
            view4.setVisibility(8);
        }
        int i = b.$EnumSwitchMapping$0[this.style.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        FrameLayout frameLayout2 = this.qrCodeLayout;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrCodeLayout");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.setBackgroundResource(p50.j.qr_code_success_bg);
        View view5 = this.qrLinkingReservationView;
        if (view5 != null) {
            view5.setVisibility(8);
        }
    }

    private final void j1(String actionName, String categoryValue) {
        L0().b(actionName, MapsKt.mapOf(TuplesKt.to("link.category", categoryValue)));
    }

    private final void trackState(String stateName) {
        q50.a aVarL0 = L0();
        String simpleName = q.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        aVarL0.a(stateName, simpleName, MapsKt.emptyMap());
    }

    private final ConstraintLayout v0(LayoutInflater inflater, ViewGroup container) {
        r50.e eVarC = r50.e.c(inflater, container, false);
        FrameLayout frameLayout = eVarC.qrLoaderContainer;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "qrLoaderContainer");
        this.qrLoaderContainer = frameLayout;
        FrameLayout frameLayout2 = eVarC.frameLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "frameLayout");
        this.qrCodeLayout = frameLayout2;
        Button button = eVarC.qrStatusButton;
        Intrinsics.checkNotNullExpressionValue(button, "qrStatusButton");
        this.qrStatusButton = button;
        Button button2 = eVarC.qrContinueButton;
        Intrinsics.checkNotNullExpressionValue(button2, "qrContinueButton");
        this.qrContinueButton = button2;
        ConstraintLayout constraintLayout = eVarC.qrCodeView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "qrCodeView");
        this.qrCodeView = constraintLayout;
        ImageView imageView = eVarC.qrCodeImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "qrCodeImage");
        this.qrCodeImage = imageView;
        TextView textView = eVarC.qrConfirmationIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "qrConfirmationIcon");
        this.qrConfirmationIcon = textView;
        TextView textView2 = eVarC.qrConfirmationText;
        Intrinsics.checkNotNullExpressionValue(textView2, "qrConfirmationText");
        this.qrConfirmationText = textView2;
        LinearLayout linearLayout = eVarC.qrManualCodeSection;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "qrManualCodeSection");
        this.qrManualCodeSection = linearLayout;
        TextView textView3 = eVarC.qrManualCode;
        Intrinsics.checkNotNullExpressionValue(textView3, "qrManualCode");
        this.qrManualCode = textView3;
        TextView textView4 = eVarC.qrManualCodeLabel;
        Intrinsics.checkNotNullExpressionValue(textView4, "qrManualCodeLabel");
        this.qrManualCodeLabel = textView4;
        TextView textView5 = eVarC.qrCodeExpiry;
        Intrinsics.checkNotNullExpressionValue(textView5, "qrCodeExpiry");
        this.qrCodeExpiry = textView5;
        ExpandableTextView expandableTextView = eVarC.qrManualCodeHowto;
        Intrinsics.checkNotNullExpressionValue(expandableTextView, "qrManualCodeHowto");
        this.qrManuelCodeHowTo = expandableTextView;
        TextView textView6 = eVarC.qrTitle;
        Intrinsics.checkNotNullExpressionValue(textView6, "qrTitle");
        this.qrTitle = textView6;
        this.qrNameLabel = eVarC.qrNameLabel;
        this.qrLinkingReservationView = null;
        this.qrLinkingReservationLink = null;
        this.qrAreYouAPlanner = null;
        VistaRadialLoader vistaRadialLoader = eVarC.qrLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "qrLoader");
        this.qrLoader = vistaRadialLoader;
        ConstraintLayout constraintLayoutB = eVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
        return constraintLayoutB;
    }

    private final ConstraintLayout w0(LayoutInflater inflater, ViewGroup container) {
        r50.f fVarC = r50.f.c(inflater, container, false);
        FrameLayout frameLayout = fVarC.qrLoaderContainer;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "qrLoaderContainer");
        this.qrLoaderContainer = frameLayout;
        FrameLayout frameLayout2 = fVarC.frameLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "frameLayout");
        this.qrCodeLayout = frameLayout2;
        Button button = fVarC.qrStatusButton;
        Intrinsics.checkNotNullExpressionValue(button, "qrStatusButton");
        this.qrStatusButton = button;
        Button button2 = fVarC.qrContinueButton;
        Intrinsics.checkNotNullExpressionValue(button2, "qrContinueButton");
        this.qrContinueButton = button2;
        ConstraintLayout constraintLayout = fVarC.qrCodeView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "qrCodeView");
        this.qrCodeView = constraintLayout;
        ImageView imageView = fVarC.qrCodeImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "qrCodeImage");
        this.qrCodeImage = imageView;
        TextView textView = fVarC.qrConfirmationIcon;
        Intrinsics.checkNotNullExpressionValue(textView, "qrConfirmationIcon");
        this.qrConfirmationIcon = textView;
        TextView textView2 = fVarC.qrConfirmationText;
        Intrinsics.checkNotNullExpressionValue(textView2, "qrConfirmationText");
        this.qrConfirmationText = textView2;
        LinearLayout linearLayout = fVarC.qrManualCodeSection;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "qrManualCodeSection");
        this.qrManualCodeSection = linearLayout;
        TextView textView3 = fVarC.qrManualCode;
        Intrinsics.checkNotNullExpressionValue(textView3, "qrManualCode");
        this.qrManualCode = textView3;
        TextView textView4 = fVarC.qrManualCodeLabel;
        Intrinsics.checkNotNullExpressionValue(textView4, "qrManualCodeLabel");
        this.qrManualCodeLabel = textView4;
        TextView textView5 = fVarC.qrCodeExpiry;
        Intrinsics.checkNotNullExpressionValue(textView5, "qrCodeExpiry");
        this.qrCodeExpiry = textView5;
        ExpandableTextView expandableTextView = fVarC.qrManualCodeHowto;
        Intrinsics.checkNotNullExpressionValue(expandableTextView, "qrManualCodeHowto");
        this.qrManuelCodeHowTo = expandableTextView;
        TextView textView6 = fVarC.qrTitle;
        Intrinsics.checkNotNullExpressionValue(textView6, "qrTitle");
        this.qrTitle = textView6;
        this.qrLinkingReservationView = null;
        this.qrLinkingReservationLink = null;
        this.qrAreYouAPlanner = null;
        this.qrNameLabel = null;
        VistaRadialLoader vistaRadialLoader = fVarC.qrLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "qrLoader");
        this.qrLoader = vistaRadialLoader;
        ConstraintLayout constraintLayoutB = fVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
        return constraintLayoutB;
    }

    private final ConstraintLayout x0(LayoutInflater inflater, ViewGroup container) {
        r50.g gVarC = r50.g.c(inflater, container, false);
        FrameLayout frameLayout = gVarC.qrLoaderContainer;
        Intrinsics.checkNotNullExpressionValue(frameLayout, "qrLoaderContainer");
        this.qrLoaderContainer = frameLayout;
        FrameLayout frameLayout2 = gVarC.frameLayout;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "frameLayout");
        this.qrCodeLayout = frameLayout2;
        Button button = gVarC.qrStatusButton;
        Intrinsics.checkNotNullExpressionValue(button, "qrStatusButton");
        this.qrStatusButton = button;
        Button button2 = gVarC.qrContinueButton;
        Intrinsics.checkNotNullExpressionValue(button2, "qrContinueButton");
        this.qrContinueButton = button2;
        ConstraintLayout constraintLayout = gVarC.qrCodeView;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "qrCodeView");
        this.qrCodeView = constraintLayout;
        ImageView imageView = gVarC.qrCodeImage;
        Intrinsics.checkNotNullExpressionValue(imageView, "qrCodeImage");
        this.qrCodeImage = imageView;
        LottieAnimationView lottieAnimationView = gVarC.qrConfirmationIcon;
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "qrConfirmationIcon");
        this.qrConfirmationIcon = lottieAnimationView;
        TextView textView = gVarC.qrConfirmationText;
        Intrinsics.checkNotNullExpressionValue(textView, "qrConfirmationText");
        this.qrConfirmationText = textView;
        LinearLayout linearLayout = gVarC.qrManualCodeSection;
        Intrinsics.checkNotNullExpressionValue(linearLayout, "qrManualCodeSection");
        this.qrManualCodeSection = linearLayout;
        TextView textView2 = gVarC.qrManualCode;
        Intrinsics.checkNotNullExpressionValue(textView2, "qrManualCode");
        this.qrManualCode = textView2;
        TextView textView3 = gVarC.qrManualCodeLabel;
        Intrinsics.checkNotNullExpressionValue(textView3, "qrManualCodeLabel");
        this.qrManualCodeLabel = textView3;
        TextView textView4 = gVarC.qrCodeExpiry;
        Intrinsics.checkNotNullExpressionValue(textView4, "qrCodeExpiry");
        this.qrCodeExpiry = textView4;
        ExpandableTextView expandableTextView = gVarC.qrManualCodeHowto;
        Intrinsics.checkNotNullExpressionValue(expandableTextView, "qrManualCodeHowto");
        this.qrManuelCodeHowTo = expandableTextView;
        TextView textView5 = gVarC.qrTitle;
        Intrinsics.checkNotNullExpressionValue(textView5, "qrTitle");
        this.qrTitle = textView5;
        this.qrLinkingReservationView = gVarC.qrLinkingReservationView;
        this.qrLinkingReservationLink = gVarC.qrLinkingReservationLink;
        this.qrAreYouAPlanner = gVarC.qrAreYouAPlanner;
        this.qrNameLabel = null;
        VistaRadialLoader vistaRadialLoader = gVarC.qrLoader;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "qrLoader");
        this.qrLoader = vistaRadialLoader;
        TextView textView6 = this.qrLinkingReservationLink;
        if (textView6 != null) {
            textView6.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.qr_core.display.ui.i
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q.y0(this.a, view);
                }
            });
        }
        ConstraintLayout constraintLayoutB = gVarC.getRoot();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutB, "getRoot(...)");
        return constraintLayoutB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y0(q qVar, View view) {
        qVar.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(qVar.getString(p50.m.qr_linking_reservation_deeplink))));
    }

    private final void z0() {
        P0().x(this.ageBand);
    }

    public final void A0(@Nullable ViewGroup container) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        String strG = v50.b.g(context, p50.h.qr_loading, new String[0]);
        com.disney.wdpro.support.radial_spinner.g gVar = new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new com.disney.wdpro.support.radial_spinner.i(strG, strG, Integer.valueOf(context.getColor(p50.i.black))), com.disney.wdpro.support.radial_spinner.h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null);
        com.disney.wdpro.support.radial_spinner.a aVar = new com.disney.wdpro.support.radial_spinner.a("MyLinkingCodeLoader", q.class.getSimpleName(), com.disney.wdpro.analytics.t.c.PROFILE, com.disney.wdpro.analytics.t.b.FULL, MapsKt.emptyMap());
        VistaRadialLoader vistaRadialLoader = this.qrLoader;
        if (vistaRadialLoader == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qrLoader");
            vistaRadialLoader = null;
        }
        vistaRadialLoader.i(gVar, aVar);
        vistaRadialLoader.u();
    }

    @NotNull
    public final q50.a L0() {
        q50.a aVar = this.analytics;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    @NotNull
    public final s50.j R0() {
        s50.j jVar = this.viewModelFactory;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onActivityCreated(@Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super.onActivityCreated(savedInstanceState);
        P0().C().observe(getViewLifecycleOwner(), new r(new Function1() { // from class: com.disney.wdpro.qr_core.display.ui.e
            public final Object invoke(Object obj) {
                return q.T0(this.a, (Boolean) obj);
            }
        }));
        D0();
        Y0();
        U0();
        W0();
        if (savedInstanceState == null) {
            int i = b.$EnumSwitchMapping$1[this.fragmentState.ordinal()];
            if (i == 1) {
                g1(true);
                C0();
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i1();
                z0();
            }
        }
    }

    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.qr_core.di.QRCodeLibComponentProvider");
        ((s50.b) application).t().a(this);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        ConstraintLayout constraintLayoutX0;
        try {
            TraceMachine.enterMethod(this._nr_trace, "QRShowFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "QRShowFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Object obj = requireArguments().get(FRAGMENT_STATE);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.qr_core.display.ui.QRShowFragmentState");
        this.fragmentState = (s) obj;
        Object obj2 = requireArguments().get(FRAGMENT_STYLE);
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.disney.wdpro.qr_core.QRStyle");
        p50.e eVar = (p50.e) obj2;
        this.style = eVar;
        int i = b.$EnumSwitchMapping$0[eVar.ordinal()];
        if (i == 1) {
            constraintLayoutX0 = x0(inflater, container);
        } else if (i == 2) {
            constraintLayoutX0 = w0(inflater, container);
        } else {
            if (i != 3) {
                NoWhenBranchMatchedException noWhenBranchMatchedException = new NoWhenBranchMatchedException();
                TraceMachine.exitMethod();
                throw noWhenBranchMatchedException;
            }
            constraintLayoutX0 = v0(inflater, container);
        }
        b1();
        A0(container);
        TraceMachine.exitMethod();
        return constraintLayoutX0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onResume() throws NoWhenBranchMatchedException {
        super.onResume();
        int i = b.$EnumSwitchMapping$2[this.ageBand.ordinal()];
        if (i == 1) {
            trackState("content/childaccount/qrcode");
        } else {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            trackState("content/adultaccount/qrcode");
        }
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
