package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {223}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ARPlusLensInfoDrawerUI $it;
    int label;
    final /* synthetic */ ARPlusLensViewModel this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1$1", f = "ARPlusLensViewModel.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ARPlusLensInfoDrawerUI $it;
        int label;
        final /* synthetic */ ARPlusLensViewModel this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class C00091 extends FunctionReferenceImpl implements Function3<ARPlusLensInfoDrawerUI, RestrictionType, Boolean, Unit> {
            C00091(Object obj) {
                super(3, obj, ARPlusLensViewModel.class, "onLensValidationFailed", "onLensValidationFailed(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;Z)V", 0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws NoWhenBranchMatchedException {
                invoke((ARPlusLensInfoDrawerUI) obj, (RestrictionType) obj2, ((Boolean) obj3).booleanValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, RestrictionType restrictionType, boolean z) throws NoWhenBranchMatchedException {
                Intrinsics.checkNotNullParameter(aRPlusLensInfoDrawerUI, "p0");
                Intrinsics.checkNotNullParameter(restrictionType, "p1");
                ((ARPlusLensViewModel) ((CallableReference) this).receiver).onLensValidationFailed(aRPlusLensInfoDrawerUI, restrictionType, z);
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.viewmodel.ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1$1$2, reason: invalid class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function3<ARPlusLensInfoDrawerUI, Boolean, Boolean, Unit> {
            AnonymousClass2(Object obj) {
                super(3, obj, ARPlusLensViewModel.class, "onLensValidationsPassed", "onLensValidationsPassed(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;ZZZ)V", 0);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((ARPlusLensInfoDrawerUI) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(aRPlusLensInfoDrawerUI, "p0");
                ARPlusLensViewModel.onLensValidationsPassed$default((ARPlusLensViewModel) ((AdaptedFunctionReference) this).receiver, aRPlusLensInfoDrawerUI, z, z2, false, 8, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ARPlusLensViewModel aRPlusLensViewModel, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super AnonymousClass1> continuation) {
            super(1, continuation);
            this.this$0 = aRPlusLensViewModel;
            this.$it = aRPlusLensInfoDrawerUI;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$it, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LensValidator lensValidator = this.this$0.lensValidator;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = this.$it;
                C00091 c00091 = new C00091(this.this$0);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
                boolean carouselAlreadyUpdated = this.this$0.getCarouselAlreadyUpdated();
                this.label = 1;
                if (LensValidator.executeValidations$default(lensValidator, aRPlusLensInfoDrawerUI, c00091, anonymousClass2, false, carouselAlreadyUpdated, this, 8, null) == coroutine_suspended) {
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

        public final Object invoke(Continuation<? super Unit> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1(ARPlusLensViewModel aRPlusLensViewModel, ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1> continuation) {
        super(2, continuation);
        this.this$0 = aRPlusLensViewModel;
        this.$it = aRPlusLensInfoDrawerUI;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ARPlusLensViewModel$updateBipaConsentAndInitializeCamera$1$1(this.this$0, this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ARPlusLensViewModel aRPlusLensViewModel = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(aRPlusLensViewModel, this.$it, null);
            this.label = 1;
            if (aRPlusLensViewModel.executeValidationAndHandleErrors(anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.hideLoaderView();
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
