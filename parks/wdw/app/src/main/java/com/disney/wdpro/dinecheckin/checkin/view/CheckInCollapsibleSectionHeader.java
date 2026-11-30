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
import com.disney.wdpro.commons.monitor.KotlinExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.dinecheckin.R;
import com.disney.wdpro.dinecheckin.partymix.QuestionnaireViewModelKt;
import com.disney.wdpro.dinecheckin.partymix.SectionState;
import com.disney.wdpro.eservices_ui.commons.data.dto.CheckoutDetails;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.squareup.picasso.Picasso;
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
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0007\u0018\u0000 B2\u00020\u0001:\u0003@ABB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\b\u0010\"\u001a\u00020\u001dH\u0002J\b\u0010#\u001a\u00020\u001dH\u0002J\b\u0010$\u001a\u00020%H\u0002J*\u0010&\u001a\u00020\u001d2\b\u0010'\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020%H\u0082@¢\u0006\u0002\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u001a2\u0006\u0010-\u001a\u00020(H\u0002J\"\u0010.\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010/\u001a\u00020%2\b\b\u0002\u00100\u001a\u00020%J\b\u00101\u001a\u00020\u001dH\u0002J\b\u00102\u001a\u00020\u001dH\u0002J\b\u00103\u001a\u00020\u001dH\u0002J\b\u00104\u001a\u00020\u001dH\u0002J\u000e\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u00020(J\u0018\u00107\u001a\u00020\u001d2\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\u001aH\u0002J\b\u0010:\u001a\u00020\u001dH\u0002J\b\u0010;\u001a\u00020\u001dH\u0002J\b\u0010<\u001a\u00020\u001dH\u0002J\b\u0010=\u001a\u00020\u001dH\u0002J\u0010\u0010>\u001a\u00020\u001d2\b\u0010?\u001a\u0004\u0018\u00010(R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "styledAttributes", "Landroid/content/res/TypedArray;", "root", "Landroid/view/View;", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "iconImageView", "Landroid/widget/ImageView;", "summaryContainer", "Landroid/widget/LinearLayout;", "titleTextView", "Landroid/widget/TextView;", "subtitleTextView", "editButton", "alphaOverlayMask", "activeIcon", "Landroid/graphics/drawable/Drawable;", "completeIcon", "initialize", "", "model", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "listener", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "enableFocusAndAccessibility", "disableFocusAndAccessibility", "isAndroidAPI24", "", "loadIcons", "activeIconUrl", "", "completeIconUrl", "isComplete", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadIconFromUrl", "url", "transition", "reverse", "sendAccessibilityFocus", "transitionToComplete", "transitionToActive", "transitionFromInactive", "transitionToInactive", "updateSubtitle", "subtitle", "transitionIcon", "from", "to", "transitionTextViewsToComplete", "transitionTextViewsToActive", "transitionEditButtonToInvisible", "transitionEditButtonToVisible", "overrideHeaderTitleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "SummaryModel", "Listener", "Companion", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInCollapsibleSectionHeader extends FrameLayout {
    private static final long ACCESSIBILITY_DELAY_ANDROID_7 = 600;
    private static final long ACCESSIBILITY_DELAY_DEFAULT = 100;
    public static final long EDIT_BUTTON_FADE_DURATION = 200;
    public static final float MASK_ACTIVE_OR_COMPLETE_ALPHA = 0.0f;
    public static final float MASK_INACTIVE_ALPHA = 0.5f;
    public static final long TRANSITION_DURATION = 200;

    @Nullable
    private Drawable activeIcon;

    @NotNull
    private final View alphaOverlayMask;

    @Nullable
    private Drawable completeIcon;

    @NotNull
    private final ConstraintLayout constraintLayout;

    @NotNull
    private final TextView editButton;

    @NotNull
    private final ImageView iconImageView;

    @NotNull
    private final View root;

    @NotNull
    private final TypedArray styledAttributes;

    @NotNull
    private final TextView subtitleTextView;

    @NotNull
    private final LinearLayout summaryContainer;

    @NotNull
    private final TextView titleTextView;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$Listener;", "", "onEditClicked", "", "sectionId", "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onEditClicked(@NotNull String sectionId);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SectionState.values().length];
            try {
                iArr[SectionState.INCOMPLETE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SectionState.INCOMPLETE_ACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SectionState.COMPLETE_ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SectionState.COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$initialize$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$initialize$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ SummaryModel $model;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(SummaryModel summaryModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$model = summaryModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CheckInCollapsibleSectionHeader.this.new AnonymousClass1(this.$model, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader = CheckInCollapsibleSectionHeader.this;
                String activeIconUrl = this.$model.getActiveIconUrl();
                String completeIconUrl = this.$model.getCompleteIconUrl();
                boolean zIsComplete = this.$model.isComplete();
                this.label = 1;
                if (checkInCollapsibleSectionHeader.loadIcons(activeIconUrl, completeIconUrl, zIsComplete, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "activeUrl", "", "completeUrl"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2", f = "CheckInCollapsibleSectionHeader.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {164, 165}, m = "invokeSuspend", n = {"activeUrl", "completeUrl", "deferredActiveDrawable", "deferredCompleteDrawable", "activeUrl", "completeUrl", "deferredActiveDrawable", "deferredCompleteDrawable", "activeDrawable"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function3<String, String, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isComplete;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$loadIcons$2$1", f = "CheckInCollapsibleSectionHeader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isComplete;
            int label;
            final /* synthetic */ CheckInCollapsibleSectionHeader this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, boolean z, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = checkInCollapsibleSectionHeader;
                this.$isComplete = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$isComplete, continuation);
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$isComplete = z;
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
                    kotlinx.coroutines.i.d(x1.a, g1.c(), (r0) null, new AnonymousClass1(CheckInCollapsibleSectionHeader.this, this.$isComplete, null), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (str.length() == 0 || str2.length() == 0) {
                return Unit.INSTANCE;
            }
            x1 x1Var = x1.a;
            w0 w0VarB2 = kotlinx.coroutines.i.b(x1Var, g1.b(), (r0) null, new CheckInCollapsibleSectionHeader$loadIcons$2$deferredActiveDrawable$1(CheckInCollapsibleSectionHeader.this, str, null), 2, (Object) null);
            w0VarB = kotlinx.coroutines.i.b(x1Var, g1.b(), (r0) null, new CheckInCollapsibleSectionHeader$loadIcons$2$deferredCompleteDrawable$1(CheckInCollapsibleSectionHeader.this, str2, null), 2, (Object) null);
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
                    kotlinx.coroutines.i.d(x1.a, g1.c(), (r0) null, new AnonymousClass1(CheckInCollapsibleSectionHeader.this, this.$isComplete, null), 2, (Object) null);
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }

        public final Object invoke(String str, String str2, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = CheckInCollapsibleSectionHeader.this.new AnonymousClass2(this.$isComplete, continuation);
            anonymousClass2.L$0 = str;
            anonymousClass2.L$1 = str2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInCollapsibleSectionHeader(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void disableFocusAndAccessibility() {
        ViewExtKt.disableFocusAndAccessibility(this.summaryContainer);
        ViewExtKt.disableFocusAndAccessibility(this.titleTextView);
    }

    private final void enableFocusAndAccessibility() {
        ViewExtKt.enableFocusAndAccessibility(this.summaryContainer);
        ViewExtKt.enableFocusAndAccessibility(this.titleTextView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initialize$lambda$1$0(Listener listener, SummaryModel summaryModel, View view) {
        listener.onEditClicked(summaryModel.getSectionId());
    }

    private final boolean isAndroidAPI24() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Drawable loadIconFromUrl(String url) {
        try {
            Bitmap bitmap = Picasso.get().load(url).error(R.drawable.questionnaire_dynamic_fallback_icon).get();
            if (bitmap != null) {
                return new BitmapDrawable(getResources(), bitmap);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadIcons(String str, String str2, boolean z, Continuation<? super Unit> continuation) {
        Object objCoAnd = KotlinExtKt.coAnd(str, str2, new AnonymousClass2(z, null), continuation);
        return objCoAnd == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoAnd : Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static /* synthetic */ void transition$default(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, SummaryModel summaryModel, boolean z, boolean z2, int i, Object obj) throws NoWhenBranchMatchedException {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        checkInCollapsibleSectionHeader.transition(summaryModel, z, z2);
    }

    private final void transitionEditButtonToInvisible() {
        final TextView textView = this.editButton;
        textView.animate().alpha(MASK_ACTIVE_OR_COMPLETE_ALPHA).setDuration(200L).withEndAction(new Runnable() { // from class: com.disney.wdpro.dinecheckin.checkin.view.a
            @Override // java.lang.Runnable
            public final void run() {
                ViewExtKt.setAsGone(textView);
            }
        }).start();
    }

    private final void transitionEditButtonToVisible() {
        TextView textView = this.editButton;
        ViewExtKt.setAsVisible(textView);
        textView.animate().alpha(1.0f).setDuration(200L).setStartDelay(200L).setListener(null);
    }

    private final void transitionFromInactive() {
        if (isAndroidAPI24()) {
            enableFocusAndAccessibility();
        }
        this.alphaOverlayMask.animate().setDuration(200L).alpha(MASK_ACTIVE_OR_COMPLETE_ALPHA).start();
    }

    private final void transitionIcon(Drawable from, Drawable to) {
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{from, to});
        transitionDrawable.setCrossFadeEnabled(true);
        this.iconImageView.setImageDrawable(transitionDrawable);
        transitionDrawable.startTransition(200);
    }

    private final void transitionTextViewsToActive() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.constraintLayout);
        cVar.s(R.id.summaryTitleTextView, 3, 0, 3);
        cVar.s(R.id.summaryTitleTextView, 4, 0, 4);
        ConstraintLayout constraintLayout = this.constraintLayout;
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(200L);
        TransitionManager.beginDelayedTransition(constraintLayout, changeBounds);
        cVar.i(this.constraintLayout);
        ViewExtKt.setAsGone(this.subtitleTextView);
    }

    private final void transitionTextViewsToComplete() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.p(this.constraintLayout);
        cVar.s(R.id.summaryTitleTextView, 3, 0, 3);
        cVar.n(R.id.summaryTitleTextView, 4);
        ConstraintLayout constraintLayout = this.constraintLayout;
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.setDuration(200L);
        TransitionManager.beginDelayedTransition(constraintLayout, changeBounds);
        cVar.i(this.constraintLayout);
        TextView textView = this.subtitleTextView;
        textView.setAlpha(MASK_ACTIVE_OR_COMPLETE_ALPHA);
        ViewExtKt.setAsVisible(textView);
        textView.animate().setStartDelay(200L).alpha(1.0f).setDuration(200L).start();
    }

    private final void transitionToActive() {
        KotlinExtKt.and(this.completeIcon, this.activeIcon, new Function2() { // from class: com.disney.wdpro.dinecheckin.checkin.view.b
            public final Object invoke(Object obj, Object obj2) {
                return CheckInCollapsibleSectionHeader.transitionToActive$lambda$0(this.a, (Drawable) obj, (Drawable) obj2);
            }
        });
        transitionTextViewsToActive();
        transitionEditButtonToInvisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transitionToActive$lambda$0(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, Drawable drawable, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(drawable, "complete");
        Intrinsics.checkNotNullParameter(drawable2, CheckoutDetails.ACTIVE);
        checkInCollapsibleSectionHeader.transitionIcon(drawable, drawable2);
        return Unit.INSTANCE;
    }

    private final void transitionToComplete() {
        KotlinExtKt.and(this.activeIcon, this.completeIcon, new Function2() { // from class: com.disney.wdpro.dinecheckin.checkin.view.c
            public final Object invoke(Object obj, Object obj2) {
                return CheckInCollapsibleSectionHeader.transitionToComplete$lambda$0(this.a, (Drawable) obj, (Drawable) obj2);
            }
        });
        transitionTextViewsToComplete();
        transitionEditButtonToVisible();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit transitionToComplete$lambda$0(CheckInCollapsibleSectionHeader checkInCollapsibleSectionHeader, Drawable drawable, Drawable drawable2) {
        Intrinsics.checkNotNullParameter(drawable, CheckoutDetails.ACTIVE);
        Intrinsics.checkNotNullParameter(drawable2, "complete");
        checkInCollapsibleSectionHeader.transitionIcon(drawable, drawable2);
        return Unit.INSTANCE;
    }

    private final void transitionToInactive() {
        this.alphaOverlayMask.animate().setDuration(200L).alpha(0.5f).start();
    }

    public final void initialize(@NotNull final SummaryModel model, @NotNull final Listener listener) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(listener, "listener");
        kotlinx.coroutines.i.d(x1.a, (CoroutineContext) null, (r0) null, new AnonymousClass1(model, null), 3, (Object) null);
        if (isAndroidAPI24()) {
            disableFocusAndAccessibility();
        }
        this.iconImageView.setImageDrawable(model.isComplete() ? this.completeIcon : this.activeIcon);
        this.titleTextView.setText(model.getSummaryTitle());
        TextView textView = this.subtitleTextView;
        textView.setText(model.getSummarySubTitle());
        ViewExtKt.setAsVisibleOrGone(textView, model.isComplete());
        TextView textView2 = this.editButton;
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.dinecheckin.checkin.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CheckInCollapsibleSectionHeader.initialize$lambda$1$0(listener, model, view);
            }
        });
        textView2.setVisibility(model.isComplete() ? 0 : 4);
        textView2.setText(model.getCtaText());
        textView2.setContentDescription(model.getCtaTextDescription());
        if (!model.isComplete()) {
            androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
            cVar.p(this.constraintLayout);
            cVar.s(R.id.summaryTitleTextView, 3, 0, 3);
            cVar.s(R.id.summaryTitleTextView, 4, 0, 4);
            cVar.i(this.constraintLayout);
        }
        this.alphaOverlayMask.setAlpha(model.isInactive() ? 0.5f : MASK_ACTIVE_OR_COMPLETE_ALPHA);
    }

    public final void overrideHeaderTitleAccessibility(@Nullable String description) {
        if (description == null || StringsKt.isBlank(description)) {
            return;
        }
        this.titleTextView.setContentDescription(description);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void transition(@NotNull SummaryModel model, boolean reverse, boolean sendAccessibilityFocus) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(model, "model");
        int i = WhenMappings.$EnumSwitchMapping$0[model.getState().ordinal()];
        if (i == 1) {
            transitionFromInactive();
            model.setState(SectionState.INCOMPLETE_ACTIVE);
            if (sendAccessibilityFocus) {
                ViewExtKt.sendAccessibilityFocusDelayed(this.summaryContainer, isAndroidAPI24() ? 600L : 100L);
                return;
            }
            return;
        }
        if (i == 2) {
            if (reverse) {
                transitionToInactive();
                model.setState(SectionState.INCOMPLETE);
                return;
            } else {
                transitionToComplete();
                model.setState(SectionState.COMPLETE);
                return;
            }
        }
        if (i == 3) {
            transitionToComplete();
            model.setState(SectionState.COMPLETE);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            transitionToActive();
            model.setState(SectionState.COMPLETE_ACTIVE);
            if (sendAccessibilityFocus) {
                ViewExtKt.sendAccessibilityFocus(this.summaryContainer);
            }
        }
    }

    public final void updateSubtitle(@NotNull String subtitle) {
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.subtitleTextView.setText(subtitle);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInCollapsibleSectionHeader(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CheckInCollapsibleSectionHeader(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CheckInCollapsibleSectionHeader, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.styledAttributes = typedArrayObtainStyledAttributes;
        View viewInflate = ViewExtKt.inflate(this, R.layout.dine_check_in_collapsible_section_header, true);
        this.root = viewInflate;
        ConstraintLayout constraintLayoutFindViewById = viewInflate.findViewById(R.id.constraintLayout);
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
        this.constraintLayout = constraintLayoutFindViewById;
        View viewFindViewById = viewInflate.findViewById(R.id.summaryIconImageView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.iconImageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.summaryContainer);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.summaryContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R.id.summaryTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.titleTextView = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.summarySubTitleTextView);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.subtitleTextView = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.editButton);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.editButton = (TextView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(R.id.alphaOverlayMask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.alphaOverlayMask = viewFindViewById6;
        try {
            this.activeIcon = androidx.core.content.a.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.CheckInCollapsibleSectionHeader_activeIcon, R.drawable.questionnaire_dynamic_fallback_icon));
            this.completeIcon = androidx.core.content.a.getDrawable(context, typedArrayObtainStyledAttributes.getResourceId(R.styleable.CheckInCollapsibleSectionHeader_completeIcon, R.drawable.questionnaire_dynamic_fallback_icon));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\f\u0010\u0010J\u0018\u0010 \u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020#H\u0016J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "Landroid/os/Parcelable;", "summaryTitle", "", "summarySubTitle", "ctaText", "ctaTextDescription", "sectionId", "activeIconUrl", "completeIconUrl", "state", "Lcom/disney/wdpro/dinecheckin/partymix/SectionState;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/partymix/SectionState;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "getSummaryTitle", "()Ljava/lang/String;", "setSummaryTitle", "(Ljava/lang/String;)V", "getSummarySubTitle", "setSummarySubTitle", "getCtaText", "getCtaTextDescription", "getSectionId", "getActiveIconUrl", "getCompleteIconUrl", "getState", "()Lcom/disney/wdpro/dinecheckin/partymix/SectionState;", "setState", "(Lcom/disney/wdpro/dinecheckin/partymix/SectionState;)V", "writeToParcel", "", "flags", "", "describeContents", "isComplete", "", "isInactive", "CREATOR", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class SummaryModel implements Parcelable {

        @Nullable
        private final String activeIconUrl;

        @Nullable
        private final String completeIconUrl;

        @NotNull
        private final String ctaText;

        @NotNull
        private final String ctaTextDescription;

        @NotNull
        private final String sectionId;

        @NotNull
        private SectionState state;

        @NotNull
        private String summarySubTitle;

        @NotNull
        private String summaryTitle;

        /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader$SummaryModel$CREATOR, reason: from kotlin metadata */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/dinecheckin/checkin/view/CheckInCollapsibleSectionHeader$SummaryModel;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion implements Parcelable.Creator<SummaryModel> {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public SummaryModel createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new SummaryModel(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public SummaryModel[] newArray(int size) {
                return new SummaryModel[size];
            }
        }

        public SummaryModel(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @NotNull SectionState sectionState) {
            Intrinsics.checkNotNullParameter(str, "summaryTitle");
            Intrinsics.checkNotNullParameter(str2, "summarySubTitle");
            Intrinsics.checkNotNullParameter(str3, "ctaText");
            Intrinsics.checkNotNullParameter(str4, "ctaTextDescription");
            Intrinsics.checkNotNullParameter(str5, "sectionId");
            Intrinsics.checkNotNullParameter(sectionState, "state");
            this.summaryTitle = str;
            this.summarySubTitle = str2;
            this.ctaText = str3;
            this.ctaTextDescription = str4;
            this.sectionId = str5;
            this.activeIconUrl = str6;
            this.completeIconUrl = str7;
            this.state = sectionState;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Nullable
        public final String getActiveIconUrl() {
            return this.activeIconUrl;
        }

        @Nullable
        public final String getCompleteIconUrl() {
            return this.completeIconUrl;
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final String getCtaTextDescription() {
            return this.ctaTextDescription;
        }

        @NotNull
        public final String getSectionId() {
            return this.sectionId;
        }

        @NotNull
        public final SectionState getState() {
            return this.state;
        }

        @NotNull
        public final String getSummarySubTitle() {
            return this.summarySubTitle;
        }

        @NotNull
        public final String getSummaryTitle() {
            return this.summaryTitle;
        }

        public final boolean isComplete() {
            return this.state == SectionState.COMPLETE;
        }

        public final boolean isInactive() {
            return this.state == SectionState.INCOMPLETE;
        }

        public final void setState(@NotNull SectionState sectionState) {
            Intrinsics.checkNotNullParameter(sectionState, "<set-?>");
            this.state = sectionState;
        }

        public final void setSummarySubTitle(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.summarySubTitle = str;
        }

        public final void setSummaryTitle(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.summaryTitle = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.writeString(this.summaryTitle);
            parcel.writeString(this.summarySubTitle);
            parcel.writeString(this.ctaText);
            parcel.writeString(this.ctaTextDescription);
            parcel.writeString(this.sectionId);
            parcel.writeString(this.activeIconUrl);
            parcel.writeString(this.completeIconUrl);
            parcel.writeInt(QuestionnaireViewModelKt.toInt(this.state));
        }

        public /* synthetic */ SummaryModel(String str, String str2, String str3, String str4, String str5, String str6, String str7, SectionState sectionState, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? "" : str2, str3, str4, str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? SectionState.INCOMPLETE : sectionState);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SummaryModel(@NotNull Parcel parcel) {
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
            this(str, str2, str3, str4, string5 == null ? "" : string5, parcel.readString(), parcel.readString(), SectionState.INSTANCE.fromInt(parcel.readInt()));
        }
    }

    public /* synthetic */ CheckInCollapsibleSectionHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
