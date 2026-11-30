package com.disney.wdpro.support.views.loading;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.i;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import bp.m;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.disney.wdpro.support.views.loading.LoadingView;
import com.disney.wdpro.support.widget.SnowballHeader;
import j70.l;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import qm.r;
import r80.LoaderReportModel;
import v80.b0;
import v80.z;
import z80.LoadingViewConfiguration;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 a2\u00020\u0001:\u0002bcB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\nJ7\u0010\u0014\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015Jm\u0010 \u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0014\b\u0002\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001e0\u001dH\u0007¢\u0006\u0004\b \u0010!J7\u0010$\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b$\u0010%Ju\u0010'\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0012¢\u0006\u0004\b)\u0010*J\u0015\u0010,\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u0016¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0012¢\u0006\u0004\b.\u0010*J=\u00105\u001a\u00020\u00122\u0012\u00101\u001a\n\u0012\u0006\b\u0001\u0012\u0002000/\"\u0002002\b\b\u0002\u00103\u001a\u0002022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0016¢\u0006\u0004\b:\u0010-J\u0015\u0010<\u001a\u00020\u00122\u0006\u0010;\u001a\u00020\u0016¢\u0006\u0004\b<\u0010-J\u0015\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0019¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u001b¢\u0006\u0004\bA\u0010BJ!\u0010D\u001a\u00020\u00122\u0012\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020\r2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010J\u001a\u00020\u00122\u0006\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0012H\u0002¢\u0006\u0004\bL\u0010*J\u000f\u0010M\u001a\u00020\u0016H\u0002¢\u0006\u0004\bM\u0010NJ\u001b\u0010P\u001a\u0004\u0018\u00010O2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\bP\u0010QR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010RR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\f\u0010SR\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010TR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR.\u0010I\u001a\u0004\u0018\u00010H2\b\u0010X\u001a\u0004\u0018\u00010H8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010KR\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010]R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010]R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010^R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010_R\"\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010`¨\u0006d"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroidx/lifecycle/e0;", "lifecycleOwner", "Lz80/b;", "viewConfiguration", "", ErrorBannerFragment.WITH_RETRY, "Lkotlin/Function0;", "", "dataLoader", "q", "(Landroidx/lifecycle/e0;Lz80/b;ZLkotlin/jvm/functions/Function0;)V", "", "trackingTag", "trackingClassName", "Lqm/r$c;", "trackingTeamName", "Lqm/r$b;", "trackingSpinnerType", "", "", "trackingAditionalAttributes", "n", "(Landroidx/lifecycle/e0;Lz80/b;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Lqm/r$c;Lqm/r$b;Ljava/util/Map;)V", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "m", "(Landroidx/lifecycle/e0;Lcom/disney/wdpro/commons/config/LiveConfigurations;ZLkotlin/jvm/functions/Function0;)V", "trackingAdditionalAttributes", "k", "(Landroidx/lifecycle/e0;Lcom/disney/wdpro/commons/config/LiveConfigurations;ZLjava/lang/String;Ljava/lang/String;Lqm/r$c;Lqm/r$b;Ljava/util/Map;Lkotlin/jvm/functions/Function0;)V", "A", "()V", "title", "setTitle", "(Ljava/lang/String;)V", "B", "", "Landroid/view/View;", "contentViews", "", "animationDuration", "contentViewDisplayed", "x", "([Landroid/view/View;JLkotlin/jvm/functions/Function0;)V", "E", "(Lz80/b;)V", "tag", "setTrackingTag", "className", "setTrackingClassName", "teamName", "setTrackingTeamName", "(Lqm/r$c;)V", "spinnerType", "setTrackingSpinnerType", "(Lqm/r$b;)V", "additionalAttributes", "setTrackingAdditionalAttributes", "(Ljava/util/Map;)V", "w", "(Lcom/disney/wdpro/commons/config/LiveConfigurations;)Lz80/b;", "Lcom/disney/wdpro/support/views/loading/LoadingView$b;", "contentState", "D", "(Lcom/disney/wdpro/support/views/loading/LoadingView$b;)V", "C", "getCallerClassName", "()Ljava/lang/String;", "Landroid/app/Activity;", "z", "(Landroid/content/Context;)Landroid/app/Activity;", "Lz80/b;", "Landroidx/lifecycle/e0;", "Lkotlin/jvm/functions/Function0;", "Lz70/e;", "binding", "Lz70/e;", Constants.VALUE, "Lcom/disney/wdpro/support/views/loading/LoadingView$b;", "getContentState", "()Lcom/disney/wdpro/support/views/loading/LoadingView$b;", "setContentState", "Ljava/lang/String;", "Lqm/r$c;", "Lqm/r$b;", "Ljava/util/Map;", "Companion", "a", "b", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLoadingView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoadingView.kt\ncom/disney/wdpro/support/views/loading/LoadingView\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,593:1\n1400#2,2:594\n*S KotlinDebug\n*F\n+ 1 LoadingView.kt\ncom/disney/wdpro/support/views/loading/LoadingView\n*L\n558#1:594,2\n*E\n"})
public final class LoadingView extends ConstraintLayout {
    private final z70.e binding;
    private b contentState;
    private Function0<Unit> dataLoader;
    private e0 lifecycleOwner;
    private Map<String, ? extends Object> trackingAdditionalAttributes;
    private String trackingClassName;
    private r.b trackingSpinnerType;
    private String trackingTag;
    private r.c trackingTeamName;
    private LoadingViewConfiguration viewConfiguration;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String CLASS_NAME = LoadingView.class.getSimpleName();

    /* JADX INFO: renamed from: com.disney.wdpro.support.views.loading.LoadingView$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingView$a;", "", "<init>", "()V", "", "trackingTag", "className", "a", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "DEFAULT_TIMEOUT", "I", "DEFAULT_LOADING_ICON", "Ljava/lang/String;", "", "ERROR_ICON_OPACITY", "F", "DEFAULT_TRACKING_TAG", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final String a(String trackingTag, String className) {
            Intrinsics.checkNotNullParameter(trackingTag, "trackingTag");
            Intrinsics.checkNotNullParameter(className, "className");
            if (!Intrinsics.areEqual(trackingTag, "LoadingView")) {
                return trackingTag;
            }
            return className + "Loader";
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/views/loading/LoadingView$b;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "LOADED", "ERROR", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        LOADING,
        LOADED,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/disney/wdpro/support/views/loading/LoadingView$d", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "", "onAnimationEnd", "(Landroid/animation/Animator;)V", "disney-support-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ Function0<Unit> $contentViewDisplayed;
        final /* synthetic */ LoadingView this$0;

        d(Function0<Unit> function0, LoadingView loadingView) {
            this.$contentViewDisplayed = function0;
            this.this$0 = loadingView;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(animation, "animation");
            Function0<Unit> function0 = this.$contentViewDisplayed;
            if (function0 != null) {
                function0.invoke();
            }
            this.this$0.setVisibility(8);
            this.this$0.binding.spinner.stop();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.support.views.loading.LoadingView$startCountdownForTimeout$1", f = "LoadingView.kt", i = {}, l = {521}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LoadingView.this.new e(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoadingViewConfiguration loadingViewConfiguration = LoadingView.this.viewConfiguration;
                if (loadingViewConfiguration == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
                    loadingViewConfiguration = null;
                }
                long timeout = ((long) loadingViewConfiguration.getTimeout()) * 1000;
                this.label = 1;
                if (z0.b(timeout, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (LoadingView.this.getContentState() == b.LOADING) {
                LoadingView.this.setContentState(b.ERROR);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        z70.e eVarC = z70.e.c(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(eVarC, "inflate(...)");
        this.binding = eVarC;
        this.trackingTag = "LoadingView";
        this.trackingTeamName = r.c.SHIELD;
        this.trackingSpinnerType = r.b.FULL;
        this.trackingAdditionalAttributes = MapsKt.emptyMap();
        eVarC.errorIcon.setAlpha(0.6f);
        i.i(eVarC.message, getResources().getDimensionPixelSize(j70.d.loading_fragment_text_height));
        i.i(eVarC.tryAgainButton, getResources().getDimensionPixelSize(j70.d.loading_fragment_text_height));
        eVarC.tryAgainButton.setVisibility(8);
    }

    private final void C() {
        e0 e0Var = this.lifecycleOwner;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
            e0Var = null;
        }
        kotlinx.coroutines.i.d(f0.a(e0Var), (CoroutineContext) null, (r0) null, new e(null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    private final void D(b contentState) throws NoWhenBranchMatchedException {
        int i = c.$EnumSwitchMapping$0[contentState.ordinal()];
        LoadingViewConfiguration loadingViewConfiguration = null;
        if (i == 1) {
            this.binding.spinner.setVisibility(0);
            this.binding.spinner.B();
            this.binding.errorIcon.setVisibility(8);
            TextView textView = this.binding.message;
            LoadingViewConfiguration loadingViewConfiguration2 = this.viewConfiguration;
            if (loadingViewConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
            } else {
                loadingViewConfiguration = loadingViewConfiguration2;
            }
            String loadingText = loadingViewConfiguration.getLoadingText();
            if (loadingText == null) {
                loadingText = m.a(getContext().getString(l.loading_screen_default_loading_message));
            }
            textView.setText(loadingText);
            this.binding.tryAgainButton.setVisibility(8);
            return;
        }
        if (i != 2) {
            return;
        }
        this.binding.spinner.stop();
        this.binding.spinner.setVisibility(8);
        this.binding.errorIcon.setVisibility(0);
        TextView textView2 = this.binding.message;
        LoadingViewConfiguration loadingViewConfiguration3 = this.viewConfiguration;
        if (loadingViewConfiguration3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
            loadingViewConfiguration3 = null;
        }
        String errorText = loadingViewConfiguration3.getErrorText();
        if (errorText == null) {
            errorText = m.a(getContext().getString(l.loading_screen_default_error_message));
        }
        textView2.setText(errorText);
        TextView textView3 = this.binding.tryAgainButton;
        LoadingViewConfiguration loadingViewConfiguration4 = this.viewConfiguration;
        if (loadingViewConfiguration4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewConfiguration");
        } else {
            loadingViewConfiguration = loadingViewConfiguration4;
        }
        textView3.setVisibility(loadingViewConfiguration.getWithRetry() ? 0 : 8);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b8 A[Catch: all -> 0x000e, TryCatch #0 {all -> 0x000e, blocks: (B:2:0x0000, B:5:0x0009, B:8:0x0011, B:10:0x0015, B:12:0x0019, B:14:0x001e, B:46:0x00ba, B:15:0x0028, B:17:0x002c, B:18:0x0030, B:20:0x0034, B:22:0x0038, B:24:0x003d, B:25:0x0047, B:27:0x0051, B:28:0x005a, B:32:0x006d, B:34:0x0083, B:36:0x0092, B:42:0x00a8, B:45:0x00b8, B:39:0x00a2), top: B:55:0x0000 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private final String getCallerClassName() {
        Object obj;
        StackTraceElement stackTraceElement;
        String strSubstringAfterLast$default;
        try {
            Result.Companion companion = Result.Companion;
            e0 e0Var = this.lifecycleOwner;
            e0 e0Var2 = null;
            if (e0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                e0Var = null;
            }
            if (e0Var instanceof Fragment) {
                e0 e0Var3 = this.lifecycleOwner;
                if (e0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                } else {
                    e0Var2 = e0Var3;
                }
                strSubstringAfterLast$default = e0Var2.getClass().getSimpleName();
            } else {
                e0 e0Var4 = this.lifecycleOwner;
                if (e0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    e0Var4 = null;
                }
                if (e0Var4 instanceof Activity) {
                    e0 e0Var5 = this.lifecycleOwner;
                    if (e0Var5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                    } else {
                        e0Var2 = e0Var5;
                    }
                    strSubstringAfterLast$default = e0Var2.getClass().getSimpleName();
                } else {
                    Activity activityZ = z(getContext());
                    if (activityZ != null) {
                        strSubstringAfterLast$default = activityZ.getClass().getSimpleName();
                    } else {
                        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                        Intrinsics.checkNotNull(stackTrace);
                        int length = stackTrace.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                stackTraceElement = null;
                                break;
                            }
                            stackTraceElement = stackTrace[i];
                            String className = stackTraceElement.getClassName();
                            Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                            String str = CLASS_NAME;
                            Intrinsics.checkNotNullExpressionValue(str, "CLASS_NAME");
                            if (!StringsKt.contains$default(className, str, false, 2, (Object) null)) {
                                String className2 = stackTraceElement.getClassName();
                                Intrinsics.checkNotNullExpressionValue(className2, "getClassName(...)");
                                if (StringsKt.contains$default(className2, "java.lang.Thread", false, 2, (Object) null)) {
                                    continue;
                                } else {
                                    String className3 = stackTraceElement.getClassName();
                                    Intrinsics.checkNotNullExpressionValue(className3, "getClassName(...)");
                                    if (!StringsKt.contains$default(className3, "dalvik.system.VMStack", false, 2, (Object) null)) {
                                        break;
                                    }
                                }
                            }
                            i++;
                        }
                        if (stackTraceElement != null) {
                            String className4 = stackTraceElement.getClassName();
                            Intrinsics.checkNotNullExpressionValue(className4, "getClassName(...)");
                            strSubstringAfterLast$default = StringsKt.substringAfterLast$default(className4, '.', (String) null, 2, (Object) null);
                            if (strSubstringAfterLast$default == null) {
                                strSubstringAfterLast$default = this.trackingTag;
                            }
                        } else {
                            strSubstringAfterLast$default = this.trackingTag;
                        }
                    }
                }
            }
            obj = Result.constructor-impl(strSubstringAfterLast$default);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            obj = this.trackingTag;
        }
        return (String) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void r(LoadingView loadingView, e0 e0Var, LiveConfigurations liveConfigurations, boolean z, String str, String str2, r.c cVar, r.b bVar, Map map, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loadingView.k(e0Var, liveConfigurations, z, (i & 8) != 0 ? "LoadingView" : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? r.c.SHIELD : cVar, (i & 64) != 0 ? r.b.FULL : bVar, (i & 128) != 0 ? MapsKt.emptyMap() : map, function0);
    }

    public static /* synthetic */ void s(LoadingView loadingView, e0 e0Var, LiveConfigurations liveConfigurations, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loadingView.m(e0Var, liveConfigurations, z, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void t(LoadingView loadingView, e0 e0Var, LoadingViewConfiguration loadingViewConfiguration, Function0 function0, String str, String str2, r.c cVar, r.b bVar, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            str = "LoadingView";
        }
        loadingView.n(e0Var, loadingViewConfiguration, function0, str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? r.c.SHIELD : cVar, (i & 64) != 0 ? r.b.FULL : bVar, (i & 128) != 0 ? MapsKt.emptyMap() : map);
    }

    public static /* synthetic */ void u(LoadingView loadingView, e0 e0Var, LoadingViewConfiguration loadingViewConfiguration, boolean z, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        loadingView.q(e0Var, loadingViewConfiguration, z, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void v(LoadingView loadingView, View view) throws NoWhenBranchMatchedException {
        loadingView.B();
    }

    private final LoadingViewConfiguration w(LiveConfigurations liveConfigurations) {
        Integer timeout;
        ExperienceInfo.LoadingScreenModel.LoadingScreenConfig loadingScreenConfig = liveConfigurations.getLoadingScreenConfig();
        ExperienceInfo.LoadingScreenModel.LoadingScreenStrings loadingScreenStrings = liveConfigurations.getLoadingScreenStrings();
        return new LoadingViewConfiguration((loadingScreenConfig == null || (timeout = loadingScreenConfig.getTimeout()) == null) ? 5 : timeout.intValue(), loadingScreenConfig != null ? loadingScreenConfig.getErrorIcon() : null, loadingScreenConfig != null ? loadingScreenConfig.getContentColor() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor1() : null, loadingScreenConfig != null ? loadingScreenConfig.getGradientColor2() : null, loadingScreenStrings != null ? loadingScreenStrings.getLoadingText() : null, "lottie_loader", loadingScreenStrings != null ? loadingScreenStrings.getErrorText() : null, loadingScreenStrings != null ? loadingScreenStrings.getRetryText() : null, false, 512, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void y(LoadingView loadingView, View[] viewArr, long j, Function0 function0, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            j = 500;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        loadingView.x(viewArr, j, function0);
    }

    private final Activity z(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public final void A() {
        this.binding.header.setVisibility(8);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void B() throws NoWhenBranchMatchedException {
        setVisibility(0);
        String strB = this.trackingClassName;
        Function0<Unit> function0 = null;
        if (strB == null) {
            e0 e0Var = this.lifecycleOwner;
            if (e0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lifecycleOwner");
                e0Var = null;
            }
            strB = z.b(e0Var, getContext(), CLASS_NAME, this.trackingTag);
        }
        String str = strB;
        LoaderReportModel loaderReportModel = new LoaderReportModel(INSTANCE.a(this.trackingTag, str), str, this.trackingTeamName, this.trackingSpinnerType, this.trackingAdditionalAttributes);
        VistaRadialLoader vistaRadialLoader = this.binding.spinner;
        Intrinsics.checkNotNullExpressionValue(vistaRadialLoader, "spinner");
        VistaRadialLoader.r(vistaRadialLoader, null, loaderReportModel, 1, null);
        setContentState(b.LOADING);
        Function0<Unit> function1 = this.dataLoader;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataLoader");
        } else {
            function0 = function1;
        }
        function0.invoke();
        C();
    }

    public final void E(LoadingViewConfiguration viewConfiguration) {
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        this.viewConfiguration = viewConfiguration;
    }

    public final b getContentState() {
        return this.contentState;
    }

    public final void k(e0 lifecycleOwner, LiveConfigurations liveConfigurations, boolean withRetry, String trackingTag, String trackingClassName, r.c trackingTeamName, r.b trackingSpinnerType, Map<String, ? extends Object> trackingAdditionalAttributes, Function0<Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(trackingTag, "trackingTag");
        Intrinsics.checkNotNullParameter(trackingTeamName, "trackingTeamName");
        Intrinsics.checkNotNullParameter(trackingSpinnerType, "trackingSpinnerType");
        Intrinsics.checkNotNullParameter(trackingAdditionalAttributes, "trackingAdditionalAttributes");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        n(lifecycleOwner, LoadingViewConfiguration.b(w(liveConfigurations), 0, null, null, null, null, null, null, null, null, withRetry, 511, null), dataLoader, trackingTag, trackingClassName, trackingTeamName, trackingSpinnerType, trackingAdditionalAttributes);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the configure() overload with tracking parameters", replaceWith = @ReplaceWith(expression = "configure(lifecycleOwner, liveConfigurations, withRetry) { dataLoader() }", imports = {}))
    public final void m(e0 lifecycleOwner, LiveConfigurations liveConfigurations, boolean withRetry, Function0<Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        q(lifecycleOwner, w(liveConfigurations), withRetry, dataLoader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the configure() overload with LiveConfigurations. This method will become internal.", replaceWith = @ReplaceWith(expression = "configure(lifecycleOwner, liveConfigurations, withRetry, dataLoader)", imports = {}))
    public final void n(e0 lifecycleOwner, LoadingViewConfiguration viewConfiguration, Function0<Unit> dataLoader, String trackingTag, String trackingClassName, r.c trackingTeamName, r.b trackingSpinnerType, Map<String, ? extends Object> trackingAditionalAttributes) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        Intrinsics.checkNotNullParameter(trackingTag, "trackingTag");
        Intrinsics.checkNotNullParameter(trackingTeamName, "trackingTeamName");
        Intrinsics.checkNotNullParameter(trackingSpinnerType, "trackingSpinnerType");
        Intrinsics.checkNotNullParameter(trackingAditionalAttributes, "trackingAditionalAttributes");
        this.lifecycleOwner = lifecycleOwner;
        this.viewConfiguration = viewConfiguration;
        this.dataLoader = dataLoader;
        this.trackingTag = trackingTag;
        this.trackingClassName = trackingClassName;
        this.trackingTeamName = trackingTeamName;
        this.trackingSpinnerType = trackingSpinnerType;
        this.trackingAdditionalAttributes = trackingAditionalAttributes;
        this.binding.tryAgainButton.setOnClickListener(new View.OnClickListener() { // from class: z80.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws NoWhenBranchMatchedException {
                LoadingView.v(this.a, view);
            }
        });
        int iB = b0.b(getContext(), viewConfiguration.getContentColor(), j70.c.loading_screen_default_content_color);
        this.binding.container.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{b0.b(getContext(), viewConfiguration.getGradientColor1(), j70.c.loading_screen_default_top_gradient_color), b0.b(getContext(), viewConfiguration.getGradientColor2(), j70.c.loading_screen_default_bottom_gradient_color)}));
        this.binding.message.setTextColor(iB);
        this.binding.errorIcon.setText(b0.q(getContext(), viewConfiguration.getErrorIcon(), l.icon_alert));
        this.binding.errorIcon.setTextColor(iB);
        String retryText = viewConfiguration.getRetryText();
        if (retryText == null) {
            retryText = m.a(getContext().getString(l.loading_screen_default_retry_message));
        }
        SpannableString spannableString = new SpannableString(retryText);
        spannableString.setSpan(new UnderlineSpan(), 0, retryText.length(), 0);
        this.binding.tryAgainButton.setText(spannableString);
        this.binding.tryAgainButton.setTextColor(iB);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the configure() overload with LiveConfigurations and tracking parameters")
    public final void q(e0 lifecycleOwner, LoadingViewConfiguration viewConfiguration, boolean withRetry, Function0<Unit> dataLoader) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewConfiguration, "viewConfiguration");
        Intrinsics.checkNotNullParameter(dataLoader, "dataLoader");
        this.viewConfiguration = LoadingViewConfiguration.b(viewConfiguration, 0, null, null, null, null, null, null, null, null, withRetry, 511, null);
        t(this, lifecycleOwner, viewConfiguration, dataLoader, null, null, null, null, null, 248, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void setContentState(b bVar) throws NoWhenBranchMatchedException {
        if (bVar != null) {
            D(bVar);
        }
        this.contentState = bVar;
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        SnowballHeader snowballHeader = this.binding.header;
        snowballHeader.setHeaderTitle(title);
        snowballHeader.setVisibility(0);
    }

    public final void setTrackingAdditionalAttributes(Map<String, ? extends Object> additionalAttributes) {
        Intrinsics.checkNotNullParameter(additionalAttributes, "additionalAttributes");
        this.trackingAdditionalAttributes = additionalAttributes;
    }

    public final void setTrackingClassName(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        this.trackingClassName = className;
    }

    public final void setTrackingSpinnerType(r.b spinnerType) {
        Intrinsics.checkNotNullParameter(spinnerType, "spinnerType");
        this.trackingSpinnerType = spinnerType;
    }

    public final void setTrackingTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.trackingTag = tag;
    }

    public final void setTrackingTeamName(r.c teamName) {
        Intrinsics.checkNotNullParameter(teamName, "teamName");
        this.trackingTeamName = teamName;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void x(View[] contentViews, long animationDuration, Function0<Unit> contentViewDisplayed) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(contentViews, "contentViews");
        if (this.contentState != b.LOADING) {
            return;
        }
        setContentState(b.LOADED);
        ArrayList arrayList = new ArrayList();
        int length = contentViews.length;
        int i = 0;
        while (true) {
            Property property = View.ALPHA;
            if (i >= length) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<LoadingView, Float>) property, getAlpha(), 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(...)");
                arrayList.add(objectAnimatorOfFloat);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(arrayList);
                animatorSet.setDuration(animationDuration);
                animatorSet.addListener(new d(contentViewDisplayed, this));
                animatorSet.start();
                return;
            }
            View view = contentViews[i];
            view.setAlpha(0.0f);
            view.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, view.getAlpha(), 1.0f);
            Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
            arrayList.add(objectAnimatorOfFloat2);
            i++;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
