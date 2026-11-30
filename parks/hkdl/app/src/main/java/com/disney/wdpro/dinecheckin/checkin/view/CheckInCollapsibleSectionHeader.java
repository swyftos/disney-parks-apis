package com.disney.wdpro.dinecheckin.checkin.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.a;
import com.disney.hkdlprofile.analytics.AnalyticsConstants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.squareup.picasso.v;
import gq.m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x1;
import nq.k;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 N2\u00020\u0001:\u0003OPQB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001f\u0010 J,\u0010$\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010#\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010&\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u000eH\u0002¢\u0006\u0004\b*\u0010\u001dJ\u000f\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u000f\u0010,\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010\u001dJ\u000f\u0010-\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010\u001dJ\u001f\u00100\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u00020'H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000eH\u0002¢\u0006\u0004\b2\u0010\u001dJ\u000f\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u0010\u001dJ\u000f\u00104\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u0010\u001dJ\u000f\u00105\u001a\u00020\u000eH\u0002¢\u0006\u0004\b5\u0010\u001dR\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010=\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010GR\u0014\u0010I\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010J\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010;R\u0018\u0010K\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010L¨\u0006R"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "listener", "", "n", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;)V", "", "reverse", "sendAccessibilityFocus", "t", "(Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;ZZ)V", "", "subtitle", "H", "(Ljava/lang/String;)V", ResortConfigurationModel.MB_DESC_KEY, "s", "m", "()V", "l", "p", "()Z", "activeIconUrl", "completeIconUrl", "isComplete", "r", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "Landroid/graphics/drawable/Drawable;", "q", "(Ljava/lang/String;)Landroid/graphics/drawable/Drawable;", "E", "C", "y", "G", "from", "to", "z", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "B", "A", UXProxyConstants.DeviceCapabilities.VERSION_KEY, "x", "Landroid/content/res/TypedArray;", "styledAttributes", "Landroid/content/res/TypedArray;", "Landroid/view/View;", "root", "Landroid/view/View;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/ImageView;", "Landroid/widget/LinearLayout;", "summaryContainer", "Landroid/widget/LinearLayout;", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "subtitleTextView", "editButton", "alphaOverlayMask", "activeIcon", "Landroid/graphics/drawable/Drawable;", "completeIcon", "Companion", "SummaryModel", "b", "a", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInCollapsibleSectionHeader extends FrameLayout {
    private Drawable activeIcon;
    private final View alphaOverlayMask;
    private Drawable completeIcon;
    private final ConstraintLayout constraintLayout;
    private final TextView editButton;
    private final ImageView iconImageView;
    private final View root;
    private final TypedArray styledAttributes;
    private final TextView subtitleTextView;
    private final LinearLayout summaryContainer;
    private final TextView titleTextView;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$b;", "", "", "sectionId", "", "u", "(Ljava/lang/String;)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void u(String sectionId);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[com.disney.wdpro.dinecheckin.partymix.c.values().length];
            try {
                iArr[com.disney.wdpro.dinecheckin.partymix.c.INCOMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.disney.wdpro.dinecheckin.partymix.c.INCOMPLETE_ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.disney.wdpro.dinecheckin.partymix.c.COMPLETE_ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.disney.wdpro.dinecheckin.partymix.c.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$initialize$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SummaryModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(SummaryModel summaryModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.$model = summaryModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInCollapsibleSectionHeader.this.new d(this.$model, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = CheckInCollapsibleSectionHeader.this;
                String activeIconUrl = this.$model.getActiveIconUrl();
                String completeIconUrl = this.$model.getCompleteIconUrl();
                boolean zJ = this.$model.j();
                this.label = 1;
                if (checkInCollapsibleSectionHeader.r(activeIconUrl, completeIconUrl, zJ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "activeUrl", "", "completeUrl"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2", f = "CheckInCollapsibleSectionHeader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {164, 165}, m = "invokeSuspend", n = {"activeUrl", "completeUrl", "deferredActiveDrawable", "deferredCompleteDrawable", "activeUrl", "completeUrl", "deferredActiveDrawable", "deferredCompleteDrawable", "activeDrawable"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class e extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isComplete;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isComplete;
            int label;
            final /* synthetic */ CheckInCollapsibleSectionHeader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, boolean z, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = checkInCollapsibleSectionHeader;
                this.$isComplete = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, this.$isComplete, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ImageView imageView = this.this$0.iconImageView;
                boolean z = this.$isComplete;
                CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = this.this$0;
                imageView.setImageDrawable(z ? checkInCollapsibleSectionHeader.completeIcon : checkInCollapsibleSectionHeader.activeIcon);
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/graphics/drawable/Drawable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$deferredActiveDrawable$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Drawable>, Object> {
            final /* synthetic */ String $activeUrl;
            int label;
            final /* synthetic */ CheckInCollapsibleSectionHeader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = checkInCollapsibleSectionHeader;
                this.$activeUrl = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$activeUrl, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.q(this.$activeUrl);
            }

            public final Object invoke(p0 p0Var, Continuation<? super Drawable> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroid/graphics/drawable/Drawable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroid/graphics/drawable/Drawable;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Drawable>, Object> {
            final /* synthetic */ String $completeUrl;
            int label;
            final /* synthetic */ CheckInCollapsibleSectionHeader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, String str, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = checkInCollapsibleSectionHeader;
                this.$completeUrl = str;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, this.$completeUrl, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.this$0.q(this.$completeUrl);
            }

            public final Object invoke(p0 p0Var, Continuation<? super Drawable> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(boolean z, Continuation<? super e> continuation) {
            super(3, continuation);
            this.$isComplete = z;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
            e eVar = CheckInCollapsibleSectionHeader.this.new e(this.$isComplete, continuation);
            eVar.L$0 = str;
            eVar.L$1 = str2;
            return eVar.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            w0 w0VarB;
            w0 w0Var;
            Drawable drawable;
            Drawable drawable2;
            String str = (String) this.L$0;
            String str2 = (String) this.L$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    w0VarB = (w0) this.L$3;
                    w0Var = (w0) this.L$2;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    drawable = (Drawable) this.L$4;
                    ResultKt.throwOnFailure(obj);
                }
                drawable2 = (Drawable) obj;
                if (drawable != null && drawable2 != null) {
                    CheckInCollapsibleSectionHeader.this.activeIcon = drawable;
                    CheckInCollapsibleSectionHeader.this.completeIcon = drawable2;
                    i.d(x1.a, g1.c(), (r0) null, new a(CheckInCollapsibleSectionHeader.this, this.$isComplete, null), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (str.length() == 0 || str2.length() == 0) {
                return Unit.INSTANCE;
            }
            x1 x1Var = x1.a;
            w0 w0VarB2 = i.b(x1Var, g1.b(), (r0) null, new b(CheckInCollapsibleSectionHeader.this, str, null), 2, (Object) null);
            w0VarB = i.b(x1Var, g1.b(), (r0) null, new c(CheckInCollapsibleSectionHeader.this, str2, null), 2, (Object) null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0VarB2);
            this.L$3 = w0VarB;
            this.label = 1;
            Object objAwait = w0VarB2.await(this);
            if (objAwait != coroutine_suspended) {
                w0Var = w0VarB2;
                obj = objAwait;
            }
            return coroutine_suspended;
            Drawable drawable3 = (Drawable) obj;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(w0Var);
            this.L$3 = SpillingKt.nullOutSpilledVariable(w0VarB);
            this.L$4 = drawable3;
            this.label = 2;
            Object objAwait2 = w0VarB.await(this);
            if (objAwait2 != coroutine_suspended) {
                drawable = drawable3;
                obj = objAwait2;
                drawable2 = (Drawable) obj;
                if (drawable != null) {
                    CheckInCollapsibleSectionHeader.this.activeIcon = drawable;
                    CheckInCollapsibleSectionHeader.this.completeIcon = drawable2;
                    i.d(x1.a, g1.c(), (r0) null, new a(CheckInCollapsibleSectionHeader.this, this.$isComplete, null), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInCollapsibleSectionHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
    }

    private final void A() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.constraintLayout);
        cVar.s(op.d.summaryTitleTextView, 3, 0, 3);
        cVar.s(op.d.summaryTitleTextView, 4, 0, 4);
        ConstraintLayout constraintLayout = this.constraintLayout;
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(200L);
        TransitionManager.beginDelayedTransition(constraintLayout, changeBounds);
        cVar.i(this.constraintLayout);
        m.p(this.subtitleTextView);
    }

    private final void B() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.constraintLayout);
        cVar.s(op.d.summaryTitleTextView, 3, 0, 3);
        cVar.n(op.d.summaryTitleTextView, 4);
        ConstraintLayout constraintLayout = this.constraintLayout;
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(200L);
        TransitionManager.beginDelayedTransition(constraintLayout, changeBounds);
        cVar.i(this.constraintLayout);
        TextView textView = this.subtitleTextView;
        textView.setAlpha(0.0f);
        m.r(textView);
        textView.animate().setStartDelay(200L).alpha(1.0f).setDuration(200L).start();
    }

    private final void C() {
        gq.e.a(this.completeIcon, this.activeIcon, new Function2() { // from class: tp.a
            public final Object invoke(Object obj, Object obj2) {
                return CheckInCollapsibleSectionHeader.D(this.a, (Drawable) obj, (Drawable) obj2);
            }
        });
        A();
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, Drawable drawable, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(drawable, AnalyticsConstants.action.COMPLETE);
        Intrinsics.checkNotNullParameter(drawable2, "active");
        checkInCollapsibleSectionHeader.z(drawable, drawable2);
        return Unit.INSTANCE;
    }

    private final void E() {
        gq.e.a(this.activeIcon, this.completeIcon, new Function2() { // from class: tp.b
            public final Object invoke(Object obj, Object obj2) {
                return CheckInCollapsibleSectionHeader.F(this.a, (Drawable) obj, (Drawable) obj2);
            }
        });
        B();
        x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, Drawable drawable, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(drawable, "active");
        Intrinsics.checkNotNullParameter(drawable2, AnalyticsConstants.action.COMPLETE);
        checkInCollapsibleSectionHeader.z(drawable, drawable2);
        return Unit.INSTANCE;
    }

    private final void G() {
        this.alphaOverlayMask.animate().setDuration(200L).alpha(0.5f).start();
    }

    private final void l() {
        m.d(this.summaryContainer);
        m.d(this.titleTextView);
    }

    private final void m() {
        m.h(this.summaryContainer);
        m.h(this.titleTextView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(b bVar, SummaryModel summaryModel, View view) {
        bVar.u(summaryModel.getSectionId());
    }

    private final boolean p() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable q(String url) {
        try {
            Bitmap bitmapG = v.h().l(url).d(op.c.questionnaire_dynamic_fallback_icon).g();
            if (bitmapG != null) {
                return new BitmapDrawable(getResources(), bitmapG);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object r(String str, String str2, boolean z, Continuation<? super Unit> continuation) {
        Object objB = gq.e.b(str, str2, new e(z, null), continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void u(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, SummaryModel summaryModel, boolean z, boolean z2, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        checkInCollapsibleSectionHeader.t(summaryModel, z, z2);
    }

    private final void v() {
        final TextView textView = this.editButton;
        textView.animate().alpha(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: tp.d
            @Override // java.lang.Runnable
            public final void run() {
                CheckInCollapsibleSectionHeader.w(textView);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(TextView textView) {
        m.p(textView);
    }

    private final void x() {
        TextView textView = this.editButton;
        m.r(textView);
        textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(200L).setListener(null);
    }

    private final void y() {
        if (p()) {
            m();
        }
        this.alphaOverlayMask.animate().setDuration(200L).alpha(0.0f).start();
    }

    private final void z(Drawable from, Drawable to2) {
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{from, to2});
        transitionDrawable.setCrossFadeEnabled(true);
        this.iconImageView.setImageDrawable(transitionDrawable);
        transitionDrawable.startTransition(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM);
    }

    public final void H(String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.subtitleTextView.setText(subtitle);
    }

    public final void n(final SummaryModel model, final b listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        i.d(x1.a, (CoroutineContext) null, (r0) null, new d(model, null), 3, (Object) null);
        if (p()) {
            l();
        }
        this.iconImageView.setImageDrawable(model.j() ? this.completeIcon : this.activeIcon);
        this.titleTextView.setText(model.getSummaryTitle());
        TextView textView = this.subtitleTextView;
        textView.setText(model.getSummarySubTitle());
        m.s(textView, model.j());
        TextView textView2 = this.editButton;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: tp.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInCollapsibleSectionHeader.o(listener, model, view);
            }
        });
        textView2.setVisibility(model.j() ? 0 : 4);
        textView2.setText(model.getCtaText());
        textView2.setContentDescription(model.getCtaTextDescription());
        if (!model.j()) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(this.constraintLayout);
            cVar.s(op.d.summaryTitleTextView, 3, 0, 3);
            cVar.s(op.d.summaryTitleTextView, 4, 0, 4);
            cVar.i(this.constraintLayout);
        }
        this.alphaOverlayMask.setAlpha(model.k() ? 0.5f : 0.0f);
    }

    public final void s(String description) {
        if (description == null || StringsKt.isBlank(description)) {
            return;
        }
        this.titleTextView.setContentDescription(description);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void t(SummaryModel model, boolean reverse, boolean sendAccessibilityFocus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        int i = c.$EnumSwitchMapping$0[model.getState().ordinal()];
        if (i == 1) {
            y();
            model.l(com.disney.wdpro.dinecheckin.partymix.c.INCOMPLETE_ACTIVE);
            if (sendAccessibilityFocus) {
                m.l(this.summaryContainer, p() ? 600L : 100L);
                return;
            }
            return;
        }
        if (i == 2) {
            if (reverse) {
                G();
                model.l(com.disney.wdpro.dinecheckin.partymix.c.INCOMPLETE);
                return;
            } else {
                E();
                model.l(com.disney.wdpro.dinecheckin.partymix.c.COMPLETE);
                return;
            }
        }
        if (i == 3) {
            E();
            model.l(com.disney.wdpro.dinecheckin.partymix.c.COMPLETE);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            C();
            model.l(com.disney.wdpro.dinecheckin.partymix.c.COMPLETE_ACTIVE);
            if (sendAccessibilityFocus) {
                m.k(this.summaryContainer);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInCollapsibleSectionHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, op.i.CheckInCollapsibleSectionHeader, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledAttributes = typedArrayObtainStyledAttributes;
        View viewI = m.i(this, op.e.dine_check_in_collapsible_section_header, true);
        this.root = viewI;
        ConstraintLayout constraintLayoutFindViewById = viewI.findViewById(op.d.constraintLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.constraintLayout = constraintLayoutFindViewById;
        View viewFindViewById = viewI.findViewById(op.d.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewI.findViewById(op.d.summaryContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.summaryContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewI.findViewById(op.d.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewI.findViewById(op.d.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewI.findViewById(op.d.editButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.editButton = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewI.findViewById(op.d.alphaOverlayMask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.alphaOverlayMask = viewFindViewById6;
        try {
            this.activeIcon = a.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(op.i.CheckInCollapsibleSectionHeader_activeIcon, op.c.questionnaire_dynamic_fallback_icon));
            this.completeIcon = a.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(op.i.CheckInCollapsibleSectionHeader_completeIcon, op.c.questionnaire_dynamic_fallback_icon));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001&BS\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b'\u0010\u001eR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Landroid/os/Parcelable;", "", "summaryTitle", "summarySubTitle", "ctaText", "ctaTextDescription", "sectionId", "activeIconUrl", "completeIconUrl", "Lcom/disney/wdpro/dinecheckin/partymix/c;", "state", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/partymix/c;)V", "Landroid/os/Parcel;", "parcel", "(Landroid/os/Parcel;)V", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "j", "()Z", "k", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "setSummaryTitle", "(Ljava/lang/String;)V", "h", "m", "c", "d", "e", "a", "b", "Lcom/disney/wdpro/dinecheckin/partymix/c;", "g", "()Lcom/disney/wdpro/dinecheckin/partymix/c;", "l", "(Lcom/disney/wdpro/dinecheckin/partymix/c;)V", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SummaryModel implements Parcelable {
        private final String activeIconUrl;
        private final String completeIconUrl;
        private final String ctaText;
        private final String ctaTextDescription;
        private final String sectionId;
        private com.disney.wdpro.dinecheckin.partymix.c state;
        private String summarySubTitle;
        private String summaryTitle;

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$SummaryModel$a, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel$a;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "<init>", "()V", "Landroid/os/Parcel;", "parcel", "a", "(Landroid/os/Parcel;)Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "", "size", "", "b", "(I)[Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<SummaryModel> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SummaryModel createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SummaryModel(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SummaryModel[] newArray(int size) {
                return new SummaryModel[size];
            }

            private Companion() {
            }
        }

        public SummaryModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, com.disney.wdpro.dinecheckin.partymix.c cVar) {
            Intrinsics.checkNotNullParameter(str, "summaryTitle");
            Intrinsics.checkNotNullParameter(str2, "summarySubTitle");
            Intrinsics.checkNotNullParameter(str3, "ctaText");
            Intrinsics.checkNotNullParameter(str4, "ctaTextDescription");
            Intrinsics.checkNotNullParameter(str5, "sectionId");
            Intrinsics.checkNotNullParameter(cVar, "state");
            this.summaryTitle = str;
            this.summarySubTitle = str2;
            this.ctaText = str3;
            this.ctaTextDescription = str4;
            this.sectionId = str5;
            this.activeIconUrl = str6;
            this.completeIconUrl = str7;
            this.state = cVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getActiveIconUrl() {
            return this.activeIconUrl;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCompleteIconUrl() {
            return this.completeIconUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCtaTextDescription() {
            return this.ctaTextDescription;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSectionId() {
            return this.sectionId;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final com.disney.wdpro.dinecheckin.partymix.c getState() {
            return this.state;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getSummarySubTitle() {
            return this.summarySubTitle;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getSummaryTitle() {
            return this.summaryTitle;
        }

        public final boolean j() {
            return this.state == com.disney.wdpro.dinecheckin.partymix.c.COMPLETE;
        }

        public final boolean k() {
            return this.state == com.disney.wdpro.dinecheckin.partymix.c.INCOMPLETE;
        }

        public final void l(com.disney.wdpro.dinecheckin.partymix.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "<set-?>");
            this.state = cVar;
        }

        public final void m(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.summarySubTitle = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.summaryTitle);
            parcel.writeString(this.summarySubTitle);
            parcel.writeString(this.ctaText);
            parcel.writeString(this.ctaTextDescription);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.activeIconUrl);
            parcel.writeString(this.completeIconUrl);
            parcel.writeInt(k.a(this.state));
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SummaryModel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = string == null ? "" : string;
            String string2 = parcel.readString();
            String str2 = string2 == null ? "" : string2;
            String string3 = parcel.readString();
            String str3 = string3 == null ? "" : string3;
            String string4 = parcel.readString();
            String str4 = string4 == null ? "" : string4;
            String string5 = parcel.readString();
            this(str, str2, str3, str4, string5 == null ? "" : string5, parcel.readString(), parcel.readString(), com.disney.wdpro.dinecheckin.partymix.c.INSTANCE.a(parcel.readInt()));
        }
    }

    public /* synthetic */ CheckInCollapsibleSectionHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
