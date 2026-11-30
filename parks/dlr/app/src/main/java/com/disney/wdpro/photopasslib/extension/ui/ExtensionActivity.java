package com.disney.wdpro.photopasslib.extension.ui;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.o0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.f3;
import androidx.lifecycle.f0;
import androidx.lifecycle.u1;
import androidx.lifecycle.v1;
import androidx.lifecycle.z0;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.photopass.services.dto.CBAnalytics;
import com.disney.wdpro.photopass.services.dto.CBLinkedText;
import com.disney.wdpro.photopass.services.model.ExtensionEligibility;
import com.disney.wdpro.photopass.services.model.RedemptionResult;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.analytics.AnalyticsTrackActions;
import com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider;
import com.disney.wdpro.photopasslib.gallery.ui.GalleryActivity;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.PhotoPassEntries;
import com.disney.wdpro.photopasslib.ui.compose.entry.ComposeScreenEntryPointKt;
import com.disney.wdpro.photopasslib.ui.theme.PhotoPassThemeKt;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassBannerHelper;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassExtensionsUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.j4;
import n1.v4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.h0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+¨\u00066²\u0006\u000e\u0010/\u001a\u0004\u0018\u00010.8\nX\u008a\u0084\u0002²\u0006\u0012\u00102\u001a\b\u0012\u0004\u0012\u000201008\nX\u008a\u0084\u0002²\u0006\u0014\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u0001008\nX\u008a\u0084\u0002²\u0006\f\u00105\u001a\u00020\u000f8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionActivity;", "Lcom/disney/wdpro/support/activities/d;", "<init>", "()V", "", "setupBackNavigation", "setUpComposeContent", "observeNavigationEvents", "observeAnalyticsEvents", "observeErrorEvents", "navigateToGallery", "Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;", "linkedText", "navigateFromLinkedText", "(Lcom/disney/wdpro/photopass/services/dto/CBLinkedText;)V", "", "message", "", "isRedemptionError", "showErrorBanner", "(Ljava/lang/String;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroidx/lifecycle/u1$c;", "viewModelFactory", "Landroidx/lifecycle/u1$c;", "getViewModelFactory", "()Landroidx/lifecycle/u1$c;", "setViewModelFactory", "(Landroidx/lifecycle/u1$c;)V", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "bannerHelper", "Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "getBannerHelper", "()Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;", "setBannerHelper", "(Lcom/disney/wdpro/photopasslib/ui/util/PhotoPassBannerHelper;)V", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionViewModel;", "viewModel", "Companion", "Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionScreenUiData;", "uiData", "Lcom/disney/wdpro/photopasscommons/ext/m;", "Lcom/disney/wdpro/photopass/services/model/ExtensionEligibility;", "eligibilityState", "Lcom/disney/wdpro/photopass/services/model/RedemptionResult;", "redemptionState", "toolbarTitle", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtensionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExtensionActivity.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionActivity\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt\n+ 4 AndroidExt.kt\ncom/disney/wdpro/photopasscommons/ext/AndroidExtKt$getViewModel$3\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,207:1\n29#2:208\n41#3,3:209\n44#3:213\n41#4:212\n85#5:214\n85#5:215\n85#5:216\n85#5:217\n1282#6,6:218\n1282#6,6:224\n1282#6,6:230\n1282#6,6:236\n*S KotlinDebug\n*F\n+ 1 ExtensionActivity.kt\ncom/disney/wdpro/photopasslib/extension/ui/ExtensionActivity\n*L\n168#1:208\n53#1:209,3\n53#1:213\n53#1:212\n78#1:214\n79#1:215\n80#1:216\n81#1:217\n90#1:218,6\n91#1:224,6\n92#1:230,6\n93#1:236,6\n*E\n"})
public final class ExtensionActivity extends com.disney.wdpro.support.activities.d {

    @Inject
    public PhotoPassBannerHelper bannerHelper;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.g
        public final Object invoke() {
            return ExtensionActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public u1.c viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/extension/ui/ExtensionActivity$Companion;", "", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Intent createIntent(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ExtensionActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeAnalyticsEvents$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeAnalyticsEvents$1", f = "ExtensionActivity.kt", i = {}, l = {117}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeAnalyticsEvents$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeAnalyticsEvents$1$1", f = "ExtensionActivity.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ExtensionActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00131(ExtensionActivity extensionActivity, Continuation<? super C00131> continuation) {
                super(2, continuation);
                this.this$0 = extensionActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00131(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0<CBAnalytics> analyticsEvent = this.this$0.getViewModel().getAnalyticsEvent();
                    final ExtensionActivity extensionActivity = this.this$0;
                    zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.observeAnalyticsEvents.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((CBAnalytics) obj2, (Continuation<? super Unit>) continuation);
                        }

                        public final Object emit(CBAnalytics cBAnalytics, Continuation<? super Unit> continuation) {
                            com.disney.wdpro.analytics.m mVarD = new com.disney.wdpro.analytics.m.a(cBAnalytics.getAction()).a(cBAnalytics.getData()).d();
                            ((com.disney.wdpro.commons.d) extensionActivity).analyticsHelper.l(mVarD);
                            ExtensionActivity extensionActivity2 = extensionActivity;
                            ((com.disney.wdpro.commons.d) extensionActivity2).analyticsHelper.d(AnalyticsTrackActions.TRACK_STATE_EXPIRATION_EXTENSION, extensionActivity2.getClass().getSimpleName(), mVarD.b());
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (analyticsEvent.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExtensionActivity.this.new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExtensionActivity extensionActivity = ExtensionActivity.this;
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                C00131 c00131 = new C00131(extensionActivity, null);
                this.label = 1;
                if (z0.b(extensionActivity, bVar, c00131, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeErrorEvents$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeErrorEvents$1", f = "ExtensionActivity.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00661 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeErrorEvents$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeErrorEvents$1$1", f = "ExtensionActivity.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00151 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ExtensionActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00151(ExtensionActivity extensionActivity, Continuation<? super C00151> continuation) {
                super(2, continuation);
                this.this$0 = extensionActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00151(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0<ExtensionErrorEvent> errorEvent = this.this$0.getViewModel().getErrorEvent();
                    final ExtensionActivity extensionActivity = this.this$0;
                    zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.observeErrorEvents.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ExtensionErrorEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        /* JADX WARN: Type inference failed for: r0v6, types: [android.content.Context, com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity] */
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
                        public final Object emit(ExtensionErrorEvent extensionErrorEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            String strAsPhotoPassGlueText;
                            if (extensionErrorEvent instanceof ExtensionErrorEvent.EligibilityError) {
                                ?? r0 = extensionActivity;
                                r0.showErrorBanner(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(r0.getString(R.string.extension_eligibility_error)), false);
                            } else {
                                if (!(extensionErrorEvent instanceof ExtensionErrorEvent.RedemptionError)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                ExtensionActivity extensionActivity2 = extensionActivity;
                                ExtensionScreenUiData extensionScreenUiData = (ExtensionScreenUiData) extensionActivity2.getViewModel().getExtensionScreenUiData().getValue();
                                if (extensionScreenUiData == null || (strAsPhotoPassGlueText = extensionScreenUiData.getErrorMessage()) == null) {
                                    strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(extensionActivity.getString(R.string.extension_error_message));
                                }
                                extensionActivity2.showErrorBanner(strAsPhotoPassGlueText, true);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (errorEvent.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C00661(Continuation<? super C00661> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExtensionActivity.this.new C00661(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExtensionActivity extensionActivity = ExtensionActivity.this;
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                C00151 c00151 = new C00151(extensionActivity, null);
                this.label = 1;
                if (z0.b(extensionActivity, bVar, c00151, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeNavigationEvents$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeNavigationEvents$1", f = "ExtensionActivity.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00671 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeNavigationEvents$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity$observeNavigationEvents$1$1", f = "ExtensionActivity.kt", i = {}, l = {105}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00171 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ ExtensionActivity this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00171(ExtensionActivity extensionActivity, Continuation<? super C00171> continuation) {
                super(2, continuation);
                this.this$0 = extensionActivity;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00171(this.this$0, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
            public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    h0<ExtensionNavigationEvent> navigationEvent = this.this$0.getViewModel().getNavigationEvent();
                    final ExtensionActivity extensionActivity = this.this$0;
                    zm0.j jVar = new zm0.j() { // from class: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.observeNavigationEvents.1.1.1
                        public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                            return emit((ExtensionNavigationEvent) obj2, (Continuation<? super Unit>) continuation);
                        }

                        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                        public final Object emit(ExtensionNavigationEvent extensionNavigationEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                            if (extensionNavigationEvent instanceof ExtensionNavigationEvent.NavigateToGallery) {
                                extensionActivity.navigateToGallery();
                            } else {
                                if (!(extensionNavigationEvent instanceof ExtensionNavigationEvent.NavigateFromLinkedText)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                extensionActivity.navigateFromLinkedText(((ExtensionNavigationEvent.NavigateFromLinkedText) extensionNavigationEvent).getLinkedText());
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (navigationEvent.collect(jVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        C00671(Continuation<? super C00671> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExtensionActivity.this.new C00671(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ExtensionActivity extensionActivity = ExtensionActivity.this;
                androidx.lifecycle.u.b bVar = androidx.lifecycle.u.b.STARTED;
                C00171 c00171 = new C00171(extensionActivity, null);
                this.label = 1;
                if (z0.b(extensionActivity, bVar, c00171, this) == coroutine_suspended) {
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

    @JvmStatic
    @NotNull
    public static final Intent createIntent(@NotNull Context context) {
        return INSTANCE.createIntent(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ExtensionViewModel getViewModel() {
        return (ExtensionViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateFromLinkedText(CBLinkedText linkedText) {
        Uri uri;
        String str;
        String navigateTo = linkedText.getNavigateTo();
        if (navigateTo == null || (uri = Uri.parse(navigateTo)) == null) {
            return;
        }
        String type = linkedText.getType();
        if (Intrinsics.areEqual(type, ExtensionLinkedTextType.URL.getValue())) {
            str = "android.intent.action.VIEW";
        } else if (!Intrinsics.areEqual(type, ExtensionLinkedTextType.PHONE_NUMBER.getValue())) {
            return;
        } else {
            str = "android.intent.action.DIAL";
        }
        startActivity(new Intent(str, uri));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void navigateToGallery() {
        Intent intentCreateIntent = GalleryActivity.INSTANCE.createIntent(this);
        intentCreateIntent.putExtra(PhotoPassExtensionsUtils.PHOTO_PASS_FLOW, PhotoPassEntries.EXTENSION_SCREEN);
        ExtensionScreenUiData extensionScreenUiData = (ExtensionScreenUiData) getViewModel().getExtensionScreenUiData().getValue();
        intentCreateIntent.putExtra(PhotoPassExtensionsUtils.EXTENSION_SUCCESS_MESSAGE, extensionScreenUiData != null ? extensionScreenUiData.getSuccessMessage() : null);
        ((com.disney.wdpro.commons.d) this).navigator.o(new IntentNavigationEntry.b(intentCreateIntent).withAnimations(new com.disney.wdpro.support.anim.d()).q().o().m());
        finish();
    }

    private final void observeAnalyticsEvents() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(null), 3, (Object) null);
    }

    private final void observeErrorEvents() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new C00661(null), 3, (Object) null);
    }

    private final void observeNavigationEvents() {
        kotlinx.coroutines.i.d(f0.a(this), (CoroutineContext) null, (r0) null, new C00671(null), 3, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setUpComposeContent() {
        View composeView = new ComposeView(this, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        composeView.setViewCompositionStrategy(f3.d.b);
        composeView.setContent(v1.v.c(-1068565928, true, new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.h
            public final Object invoke(Object obj, Object obj2) {
                return ExtensionActivity.setUpComposeContent$lambda$0$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        ((FrameLayout) findViewById(R.id.fragment_container)).addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0(final ExtensionActivity extensionActivity, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1068565928, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.setUpComposeContent.<anonymous>.<anonymous> (ExtensionActivity.kt:77)");
            }
            final v4 v4VarA = j4.a(extensionActivity.getViewModel().getExtensionScreenUiData(), (CoroutineContext) null, mVar, 0, 1);
            final v4 v4VarA2 = j4.a(extensionActivity.getViewModel().getExtensionEligibility(), (CoroutineContext) null, mVar, 0, 1);
            final v4 v4VarA3 = j4.a(extensionActivity.getViewModel().getRedemptionResult(), (CoroutineContext) null, mVar, 0, 1);
            final v4 v4VarA4 = j4.a(extensionActivity.getViewModel().getToolbarTitle(), (CoroutineContext) null, mVar, 0, 1);
            ComposeScreenEntryPointKt.ComposeEntryPoint(v1.v.e(1020851421, true, new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.m
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionActivity.setUpComposeContent$lambda$0$0$4(this.a, v4VarA, v4VarA2, v4VarA3, v4VarA4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final ExtensionScreenUiData setUpComposeContent$lambda$0$0$0(v4<ExtensionScreenUiData> v4Var) {
        return (ExtensionScreenUiData) v4Var.getValue();
    }

    private static final com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility> setUpComposeContent$lambda$0$0$1(v4<? extends com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility>> v4Var) {
        return (com.disney.wdpro.photopasscommons.ext.m) v4Var.getValue();
    }

    private static final com.disney.wdpro.photopasscommons.ext.m<RedemptionResult> setUpComposeContent$lambda$0$0$2(v4<? extends com.disney.wdpro.photopasscommons.ext.m<? extends RedemptionResult>> v4Var) {
        return (com.disney.wdpro.photopasscommons.ext.m) v4Var.getValue();
    }

    private static final String setUpComposeContent$lambda$0$0$3(v4<String> v4Var) {
        return (String) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0$4(final ExtensionActivity extensionActivity, final v4 v4Var, final v4 v4Var2, final v4 v4Var3, final v4 v4Var4, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1020851421, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.setUpComposeContent.<anonymous>.<anonymous>.<anonymous> (ExtensionActivity.kt:83)");
            }
            PhotoPassThemeKt.PhotoPassTheme(null, null, v1.v.e(-427352120, true, new Function2() { // from class: com.disney.wdpro.photopasslib.extension.ui.n
                public final Object invoke(Object obj, Object obj2) {
                    return ExtensionActivity.setUpComposeContent$lambda$0$0$4$0(this.a, v4Var, v4Var2, v4Var3, v4Var4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 384, 3);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit setUpComposeContent$lambda$0$0$4$0(final ExtensionActivity extensionActivity, v4 v4Var, v4 v4Var2, v4 v4Var3, v4 v4Var4, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-427352120, i, -1, "com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.setUpComposeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ExtensionActivity.kt:84)");
            }
            ExtensionScreenUiData upComposeContent$lambda$0$0$0 = setUpComposeContent$lambda$0$0$0(v4Var);
            com.disney.wdpro.photopasscommons.ext.m<ExtensionEligibility> upComposeContent$lambda$0$0$1 = setUpComposeContent$lambda$0$0$1(v4Var2);
            com.disney.wdpro.photopasscommons.ext.m<RedemptionResult> upComposeContent$lambda$0$0$2 = setUpComposeContent$lambda$0$0$2(v4Var3);
            String upComposeContent$lambda$0$0$3 = setUpComposeContent$lambda$0$0$3(v4Var4);
            boolean zP = mVar.P(extensionActivity);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.extension.ui.i
                    public final Object invoke() {
                        return ExtensionActivity.setUpComposeContent$lambda$0$0$4$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            boolean zP2 = mVar.P(extensionActivity);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.j
                    public final Object invoke(Object obj) {
                        return ExtensionActivity.setUpComposeContent$lambda$0$0$4$0$1$0(this.a, (CBAnalytics) obj);
                    }
                };
                mVar.G(objN2);
            }
            Function1 function1 = (Function1) objN2;
            boolean zP3 = mVar.P(extensionActivity);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.k
                    public final Object invoke(Object obj) {
                        return ExtensionActivity.setUpComposeContent$lambda$0$0$4$0$2$0(this.a, (CBLinkedText) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            boolean zP4 = mVar.P(extensionActivity);
            Object objN4 = mVar.N();
            if (zP4 || objN4 == n1.m.a.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.extension.ui.l
                    public final Object invoke(Object obj) {
                        return ExtensionActivity.setUpComposeContent$lambda$0$0$4$0$3$0(this.a, (ExtensionEligibility) obj);
                    }
                };
                mVar.G(objN4);
            }
            ExtensionScreenKt.ExtensionScreen(upComposeContent$lambda$0$0$0, upComposeContent$lambda$0$0$1, upComposeContent$lambda$0$0$2, upComposeContent$lambda$0$0$3, function0, function1, function2, (Function1) objN4, null, mVar, 0, 256);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0$4$0$0$0(ExtensionActivity extensionActivity) {
        extensionActivity.getOnBackPressedDispatcher().l();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0$4$0$1$0(ExtensionActivity extensionActivity, CBAnalytics cBAnalytics) {
        extensionActivity.getViewModel().activateExtensionEntitlement(cBAnalytics);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpComposeContent$lambda$0$0$4$0$2$0(ExtensionActivity extensionActivity, CBLinkedText cBLinkedText) {
        Intrinsics.checkNotNullParameter(cBLinkedText, "linkedText");
        extensionActivity.getViewModel().navigateFromLinkedText(cBLinkedText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair setUpComposeContent$lambda$0$0$4$0$3$0(ExtensionActivity extensionActivity, ExtensionEligibility extensionEligibility) {
        Intrinsics.checkNotNullParameter(extensionEligibility, "eligibility");
        return extensionActivity.getViewModel().resolveCondition(extensionEligibility);
    }

    private final void setupBackNavigation() {
        getOnBackPressedDispatcher().g(this, new o0() { // from class: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.setupBackNavigation.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                ExtensionActivity.this.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showErrorBanner(String message, final boolean isRedemptionError) {
        getBannerHelper().showErrorBannerListener(message, new ErrorBannerFragment.d() { // from class: com.disney.wdpro.photopasslib.extension.ui.ExtensionActivity.showErrorBanner.1
            public void onErrorBannerDismiss(String tag) {
                this.finish();
            }

            public void onErrorBannerRetry(String tag) {
                if (isRedemptionError) {
                    this.getViewModel().onRedemptionErrorRetry();
                } else {
                    this.getViewModel().fetchExtensionEligibility();
                }
            }
        }, this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtensionViewModel viewModel_delegate$lambda$0(ExtensionActivity extensionActivity) {
        return (ExtensionViewModel) v1.f(extensionActivity, extensionActivity.getViewModelFactory()).a(ExtensionViewModel.class);
    }

    @NotNull
    public final PhotoPassBannerHelper getBannerHelper() {
        PhotoPassBannerHelper photoPassBannerHelper = this.bannerHelper;
        if (photoPassBannerHelper != null) {
            return photoPassBannerHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerHelper");
        return null;
    }

    @NotNull
    public final u1.c getViewModelFactory() {
        u1.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.photopasslib.di.PhotoPassComponentProvider");
        ((PhotoPassComponentProvider) application).getPhotoPassComponent().inject(this);
        setupBackNavigation();
        setUpComposeContent();
        observeNavigationEvents();
        observeAnalyticsEvents();
        observeErrorEvents();
        getViewModel().fetchExtensionEligibility();
    }

    public final void setBannerHelper(@NotNull PhotoPassBannerHelper photoPassBannerHelper) {
        Intrinsics.checkNotNullParameter(photoPassBannerHelper, "<set-?>");
        this.bannerHelper = photoPassBannerHelper;
    }

    public final void setViewModelFactory(@NotNull u1.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.viewModelFactory = cVar;
    }
}
