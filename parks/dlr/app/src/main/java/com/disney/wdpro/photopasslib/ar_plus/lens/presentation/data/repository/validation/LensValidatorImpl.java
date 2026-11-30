package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.LensPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.LensValidation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.ValidationModel;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.AffiliationPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.BipaJurisdictionPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.ConsentPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.GatePrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.GeoLocationPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.precondition.UnderAgePrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI;
import com.disney.wdpro.profile_ui.ui.anim.AnimUtils;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u001a\u001a\u00020\u001bH\u0096@¢\u0006\u0002\u0010\u001cJ\"\u0010\u001d\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014H\u0096@¢\u0006\u0002\u0010\u001fJf\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u00152\u001e\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0#2\u001e\u0010&\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u001b0#2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0096@¢\u0006\u0002\u0010)R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R<\u0010\u0012\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u0014`\u0017X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006+"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidatorImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidator;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "underAgePrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/UnderAgePrecondition;", "consentPrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/ConsentPrecondition;", "bipaJurisdictionPrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/BipaJurisdictionPrecondition;", "gatePrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/GatePrecondition;", "geoLocationPrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/GeoLocationPrecondition;", "affiliationPrecondition", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/AffiliationPrecondition;", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/UnderAgePrecondition;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/ConsentPrecondition;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/BipaJurisdictionPrecondition;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/GatePrecondition;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/GeoLocationPrecondition;Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/precondition/AffiliationPrecondition;)V", "validations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "Lkotlin/collections/ArrayList;", "getValidations", "()Ljava/util/ArrayList;", "initializeValidations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addValidation", "validation", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeValidations", "lens", "onValidationFailed", "Lkotlin/Function3;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "", "onValidationPassed", "fromInfo", "fromDeeplink", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLensValidatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LensValidatorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidatorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1056#2:124\n1869#2,2:125\n*S KotlinDebug\n*F\n+ 1 LensValidatorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/LensValidatorImpl\n*L\n107#1:124\n109#1:125,2\n*E\n"})
public final class LensValidatorImpl implements LensValidator {
    public static final boolean VALIDATION_FAILED = true;

    @NotNull
    private final AffiliationPrecondition affiliationPrecondition;

    @NotNull
    private final BipaJurisdictionPrecondition bipaJurisdictionPrecondition;

    @NotNull
    private final ConsentPrecondition consentPrecondition;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final GatePrecondition gatePrecondition;

    @NotNull
    private final GeoLocationPrecondition geoLocationPrecondition;

    @NotNull
    private final UnderAgePrecondition underAgePrecondition;

    @NotNull
    private final ArrayList<ValidationModel<ARPlusLensInfoDrawerUI, LensPrecondition>> validations;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$addValidation$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$addValidation$2", f = "LensValidatorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ ValidationModel<ARPlusLensInfoDrawerUI, LensPrecondition> $validation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ValidationModel<ARPlusLensInfoDrawerUI, LensPrecondition> validationModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$validation = validationModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LensValidatorImpl.this.new AnonymousClass2(this.$validation, continuation);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(LensValidatorImpl.this.getValidations2().add(this.$validation));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$executeValidations$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl", f = "LensValidatorImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {110}, m = "executeValidations", n = {"lens", "onValidationFailed", "onValidationPassed", "$this$forEach$iv", "element$iv", "it", "fromInfo", "fromDeeplink", "$i$f$forEach", "$i$a$-forEach-LensValidatorImpl$executeValidations$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "Z$0", "Z$1", "I$0", "I$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LensValidatorImpl.this.executeValidations(null, null, null, false, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2", f = "LensValidatorImpl.kt", i = {}, l = {41, 49, 57, 66, 74, 82}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00482 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$1", f = "LensValidatorImpl.kt", i = {0}, l = {AnimUtils.DEGREE_45}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(LensValidatorImpl lensValidatorImpl, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.USER_UNDER_AGE;
                    UnderAgePrecondition underAgePrecondition = this.this$0.underAgePrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = underAgePrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$2", f = "LensValidatorImpl.kt", i = {0}, l = {53}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class C00032 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00032(LensValidatorImpl lensValidatorImpl, Continuation<? super C00032> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00032 c00032 = new C00032(this.this$0, continuation);
                c00032.L$0 = obj;
                return c00032;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.NO_CONSENT_APPROVED;
                    ConsentPrecondition consentPrecondition = this.this$0.consentPrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = consentPrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$3", f = "LensValidatorImpl.kt", i = {0}, l = {61}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass3 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass3(LensValidatorImpl lensValidatorImpl, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, continuation);
                anonymousClass3.L$0 = obj;
                return anonymousClass3;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.BIPA_JURISDICTION;
                    BipaJurisdictionPrecondition bipaJurisdictionPrecondition = this.this$0.bipaJurisdictionPrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = bipaJurisdictionPrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$4", f = "LensValidatorImpl.kt", i = {0}, l = {70}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass4 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(LensValidatorImpl lensValidatorImpl, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
                anonymousClass4.L$0 = obj;
                return anonymousClass4;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.GENIE_PLUS_RESTRICTION;
                    GatePrecondition gatePrecondition = this.this$0.gatePrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = gatePrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$5, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$5", f = "LensValidatorImpl.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass5 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass5(LensValidatorImpl lensValidatorImpl, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.this$0, continuation);
                anonymousClass5.L$0 = obj;
                return anonymousClass5;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.GEO_LOCATION;
                    GeoLocationPrecondition geoLocationPrecondition = this.this$0.geoLocationPrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = geoLocationPrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$6, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/LensPrecondition;", "lens", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusLensInfoDrawerUI;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl$initializeValidations$2$6", f = "LensValidatorImpl.kt", i = {0}, l = {87}, m = "invokeSuspend", n = {"lens"}, s = {"L$0"}, v = 1)
        static final class AnonymousClass6 extends SuspendLambda implements Function2<ARPlusLensInfoDrawerUI, Continuation<? super LensPrecondition>, Object> {
            /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ LensValidatorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass6(LensValidatorImpl lensValidatorImpl, Continuation<? super AnonymousClass6> continuation) {
                super(2, continuation);
                this.this$0 = lensValidatorImpl;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.this$0, continuation);
                anonymousClass6.L$0 = obj;
                return anonymousClass6;
            }

            public final Object invoke(ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI, Continuation<? super LensPrecondition> continuation) {
                return create(aRPlusLensInfoDrawerUI, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                RestrictionType restrictionType;
                ARPlusLensInfoDrawerUI aRPlusLensInfoDrawerUI = (ARPlusLensInfoDrawerUI) this.L$0;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestrictionType restrictionType2 = RestrictionType.NO_AFFILIATION;
                    AffiliationPrecondition affiliationPrecondition = this.this$0.affiliationPrecondition;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(aRPlusLensInfoDrawerUI);
                    this.L$1 = restrictionType2;
                    this.label = 1;
                    Object objValidatePrecondition = affiliationPrecondition.validatePrecondition(aRPlusLensInfoDrawerUI, this);
                    if (objValidatePrecondition == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objValidatePrecondition;
                    restrictionType = restrictionType2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    restrictionType = (RestrictionType) this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                return new LensPrecondition(restrictionType, ((Boolean) obj).booleanValue());
            }
        }

        C00482(Continuation<? super C00482> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LensValidatorImpl.this.new C00482(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0062  */
        /* JADX WARN: Code duplicated, block: B:21:0x007a  */
        /* JADX WARN: Code duplicated, block: B:24:0x0092  */
        /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x00bf, code lost:
        
            if (r8.addValidation(r1, r7) == r0) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            LensValidatorImpl lensValidatorImpl;
            LensValidation lensValidation;
            LensValidatorImpl lensValidatorImpl2;
            LensValidation lensValidation2;
            LensValidatorImpl lensValidatorImpl3;
            LensValidation lensValidation3;
            LensValidatorImpl lensValidatorImpl4;
            LensValidation lensValidation4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    LensValidatorImpl lensValidatorImpl5 = LensValidatorImpl.this;
                    LensValidation lensValidation5 = new LensValidation(0, new AnonymousClass1(LensValidatorImpl.this, null), 1, null);
                    this.label = 1;
                    if (lensValidatorImpl5.addValidation(lensValidation5, this) != coroutine_suspended) {
                        lensValidatorImpl = LensValidatorImpl.this;
                        lensValidation = new LensValidation(0, new C00032(LensValidatorImpl.this, null), 1, null);
                        this.label = 2;
                        if (lensValidatorImpl.addValidation(lensValidation, this) != coroutine_suspended) {
                            lensValidatorImpl2 = LensValidatorImpl.this;
                            lensValidation2 = new LensValidation(0, new AnonymousClass3(LensValidatorImpl.this, null), 1, null);
                            this.label = 3;
                            if (lensValidatorImpl2.addValidation(lensValidation2, this) != coroutine_suspended) {
                                lensValidatorImpl3 = LensValidatorImpl.this;
                                lensValidation3 = new LensValidation(0, new AnonymousClass4(LensValidatorImpl.this, null), 1, null);
                                this.label = 4;
                                if (lensValidatorImpl3.addValidation(lensValidation3, this) != coroutine_suspended) {
                                    lensValidatorImpl4 = LensValidatorImpl.this;
                                    lensValidation4 = new LensValidation(0, new AnonymousClass5(LensValidatorImpl.this, null), 1, null);
                                    this.label = 5;
                                    if (lensValidatorImpl4.addValidation(lensValidation4, this) != coroutine_suspended) {
                                        LensValidatorImpl lensValidatorImpl6 = LensValidatorImpl.this;
                                        LensValidation lensValidation6 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                                        this.label = 6;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 1:
                    ResultKt.throwOnFailure(obj);
                    lensValidatorImpl = LensValidatorImpl.this;
                    lensValidation = new LensValidation(0, new C00032(LensValidatorImpl.this, null), 1, null);
                    this.label = 2;
                    if (lensValidatorImpl.addValidation(lensValidation, this) != coroutine_suspended) {
                        lensValidatorImpl2 = LensValidatorImpl.this;
                        lensValidation2 = new LensValidation(0, new AnonymousClass3(LensValidatorImpl.this, null), 1, null);
                        this.label = 3;
                        if (lensValidatorImpl2.addValidation(lensValidation2, this) != coroutine_suspended) {
                            lensValidatorImpl3 = LensValidatorImpl.this;
                            lensValidation3 = new LensValidation(0, new AnonymousClass4(LensValidatorImpl.this, null), 1, null);
                            this.label = 4;
                            if (lensValidatorImpl3.addValidation(lensValidation3, this) != coroutine_suspended) {
                                lensValidatorImpl4 = LensValidatorImpl.this;
                                lensValidation4 = new LensValidation(0, new AnonymousClass5(LensValidatorImpl.this, null), 1, null);
                                this.label = 5;
                                if (lensValidatorImpl4.addValidation(lensValidation4, this) != coroutine_suspended) {
                                    LensValidatorImpl lensValidatorImpl7 = LensValidatorImpl.this;
                                    LensValidation lensValidation7 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                                    this.label = 6;
                                }
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 2:
                    ResultKt.throwOnFailure(obj);
                    lensValidatorImpl2 = LensValidatorImpl.this;
                    lensValidation2 = new LensValidation(0, new AnonymousClass3(LensValidatorImpl.this, null), 1, null);
                    this.label = 3;
                    if (lensValidatorImpl2.addValidation(lensValidation2, this) != coroutine_suspended) {
                        lensValidatorImpl3 = LensValidatorImpl.this;
                        lensValidation3 = new LensValidation(0, new AnonymousClass4(LensValidatorImpl.this, null), 1, null);
                        this.label = 4;
                        if (lensValidatorImpl3.addValidation(lensValidation3, this) != coroutine_suspended) {
                            lensValidatorImpl4 = LensValidatorImpl.this;
                            lensValidation4 = new LensValidation(0, new AnonymousClass5(LensValidatorImpl.this, null), 1, null);
                            this.label = 5;
                            if (lensValidatorImpl4.addValidation(lensValidation4, this) != coroutine_suspended) {
                                LensValidatorImpl lensValidatorImpl8 = LensValidatorImpl.this;
                                LensValidation lensValidation8 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                                this.label = 6;
                            }
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 3:
                    ResultKt.throwOnFailure(obj);
                    lensValidatorImpl3 = LensValidatorImpl.this;
                    lensValidation3 = new LensValidation(0, new AnonymousClass4(LensValidatorImpl.this, null), 1, null);
                    this.label = 4;
                    if (lensValidatorImpl3.addValidation(lensValidation3, this) != coroutine_suspended) {
                        lensValidatorImpl4 = LensValidatorImpl.this;
                        lensValidation4 = new LensValidation(0, new AnonymousClass5(LensValidatorImpl.this, null), 1, null);
                        this.label = 5;
                        if (lensValidatorImpl4.addValidation(lensValidation4, this) != coroutine_suspended) {
                            LensValidatorImpl lensValidatorImpl9 = LensValidatorImpl.this;
                            LensValidation lensValidation9 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                            this.label = 6;
                        }
                        break;
                    }
                    return coroutine_suspended;
                case 4:
                    ResultKt.throwOnFailure(obj);
                    lensValidatorImpl4 = LensValidatorImpl.this;
                    lensValidation4 = new LensValidation(0, new AnonymousClass5(LensValidatorImpl.this, null), 1, null);
                    this.label = 5;
                    if (lensValidatorImpl4.addValidation(lensValidation4, this) != coroutine_suspended) {
                        LensValidatorImpl lensValidatorImpl10 = LensValidatorImpl.this;
                        LensValidation lensValidation10 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                        this.label = 6;
                        break;
                    }
                    return coroutine_suspended;
                case 5:
                    ResultKt.throwOnFailure(obj);
                    LensValidatorImpl lensValidatorImpl11 = LensValidatorImpl.this;
                    LensValidation lensValidation11 = new LensValidation(1, new AnonymousClass6(LensValidatorImpl.this, null));
                    this.label = 6;
                    break;
                case 6:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public LensValidatorImpl(@NotNull CoroutineContext coroutineContext, @NotNull UnderAgePrecondition underAgePrecondition, @NotNull ConsentPrecondition consentPrecondition, @NotNull BipaJurisdictionPrecondition bipaJurisdictionPrecondition, @NotNull GatePrecondition gatePrecondition, @NotNull GeoLocationPrecondition geoLocationPrecondition, @NotNull AffiliationPrecondition affiliationPrecondition) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(underAgePrecondition, "underAgePrecondition");
        Intrinsics.checkNotNullParameter(consentPrecondition, "consentPrecondition");
        Intrinsics.checkNotNullParameter(bipaJurisdictionPrecondition, "bipaJurisdictionPrecondition");
        Intrinsics.checkNotNullParameter(gatePrecondition, "gatePrecondition");
        Intrinsics.checkNotNullParameter(geoLocationPrecondition, "geoLocationPrecondition");
        Intrinsics.checkNotNullParameter(affiliationPrecondition, "affiliationPrecondition");
        this.coroutineContext = coroutineContext;
        this.underAgePrecondition = underAgePrecondition;
        this.consentPrecondition = consentPrecondition;
        this.bipaJurisdictionPrecondition = bipaJurisdictionPrecondition;
        this.gatePrecondition = gatePrecondition;
        this.geoLocationPrecondition = geoLocationPrecondition;
        this.affiliationPrecondition = affiliationPrecondition;
        this.validations = new ArrayList<>();
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @Nullable
    public Object addValidation(@NotNull ValidationModel<ARPlusLensInfoDrawerUI, LensPrecondition> validationModel, @NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(this.coroutineContext, new AnonymousClass2(validationModel, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008f  */
    /* JADX WARN: Code duplicated, block: B:19:0x00cc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:23:0x00da  */
    /* JADX WARN: Code duplicated, block: B:25:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00cd -> B:21:0x00d2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidator
    @org.jetbrains.annotations.Nullable
    public java.lang.Object executeValidations(@org.jetbrains.annotations.NotNull com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI, ? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType, ? super java.lang.Boolean, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function3<? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI, ? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r20, boolean r21, boolean r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.LensValidatorImpl.executeValidations(com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusLensInfoDrawerUI, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3, boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @Nullable
    public Object initializeValidations(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(this.coroutineContext, new C00482(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @NotNull
    /* JADX INFO: renamed from: getValidations */
    public List<ValidationModel<ARPlusLensInfoDrawerUI, LensPrecondition>> getValidations2() {
        return this.validations;
    }
}
