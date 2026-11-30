package com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation;

import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.UserPrecondition;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.UserValidation;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.ValidationModel;
import com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0096@¢\u0006\u0002\u0010\u0013JD\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\t2\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u00172\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000f0\u001aH\u0096@¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R<\u0010\u0006\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u0007j\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b`\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidatorImpl;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidator;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "validations", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "Lkotlin/collections/ArrayList;", "getValidations", "()Ljava/util/ArrayList;", "initializeValidations", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addValidation", "validation", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/ValidationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeValidations", "userRestriction", "onValidationFailed", "Lkotlin/Function2;", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/RestrictionType;", "onValidationPassed", "Lkotlin/Function1;", "(Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUserValidatorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UserValidatorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidatorImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,67:1\n1056#2:68\n1869#2,2:69\n*S KotlinDebug\n*F\n+ 1 UserValidatorImpl.kt\ncom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/repository/validation/UserValidatorImpl\n*L\n55#1:68\n57#1:69,2\n*E\n"})
public final class UserValidatorImpl implements UserValidator {
    public static final int $stable = 8;

    @NotNull
    private final CoroutineContext coroutineContext;

    @NotNull
    private final ArrayList<ValidationModel<ARPlusUserRestriction, UserPrecondition>> validations;

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$addValidation$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$addValidation$2", f = "UserValidatorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ ValidationModel<ARPlusUserRestriction, UserPrecondition> $validation;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ValidationModel<ARPlusUserRestriction, UserPrecondition> validationModel, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$validation = validationModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserValidatorImpl.this.new AnonymousClass2(this.$validation, continuation);
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(UserValidatorImpl.this.getValidations2().add(this.$validation));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$executeValidations$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl", f = "UserValidatorImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {58}, m = "executeValidations", n = {"userRestriction", "onValidationFailed", "onValidationPassed", "$this$forEach$iv", "element$iv", "it", "$i$f$forEach", "$i$a$-forEach-UserValidatorImpl$executeValidations$3"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "I$1"}, v = 1)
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
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UserValidatorImpl.this.executeValidations(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2", f = "UserValidatorImpl.kt", i = {}, l = {24, 32}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class C00502 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "userRestriction", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2$1", f = "UserValidatorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ARPlusUserRestriction, Continuation<? super UserPrecondition>, Object> {
            /* synthetic */ Object L$0;
            int label;

            AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            public final Object invoke(ARPlusUserRestriction aRPlusUserRestriction, Continuation<? super UserPrecondition> continuation) {
                return create(aRPlusUserRestriction, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                ARPlusUserRestriction aRPlusUserRestriction = (ARPlusUserRestriction) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return new UserPrecondition(RestrictionType.USER_UNDER_AGE, aRPlusUserRestriction.isUserUnderAge());
            }
        }

        /* JADX INFO: renamed from: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/data/model/validation/UserPrecondition;", "userRestriction", "Lcom/disney/wdpro/photopasslib/ar_plus/lens/presentation/ui/models/ARPlusUserRestriction;"}, k = 3, mv = {2, 2, 0}, xi = 48)
        @DebugMetadata(c = "com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl$initializeValidations$2$2", f = "UserValidatorImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C00042 extends SuspendLambda implements Function2<ARPlusUserRestriction, Continuation<? super UserPrecondition>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00042(Continuation<? super C00042> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00042 c00042 = new C00042(continuation);
                c00042.L$0 = obj;
                return c00042;
            }

            public final Object invoke(ARPlusUserRestriction aRPlusUserRestriction, Continuation<? super UserPrecondition> continuation) {
                return create(aRPlusUserRestriction, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object obj) {
                ARPlusUserRestriction aRPlusUserRestriction = (ARPlusUserRestriction) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                RestrictionType restrictionType = RestrictionType.NO_CONSENT_APPROVED;
                Boolean boolIsConsentApproved = aRPlusUserRestriction.isConsentApproved();
                return new UserPrecondition(restrictionType, boolIsConsentApproved != null ? Boxing.boxBoolean(!boolIsConsentApproved.booleanValue()) : null);
            }
        }

        C00502(Continuation<? super C00502> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UserValidatorImpl.this.new C00502(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004a, code lost:
        
            if (r8.addValidation(r1, r7) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            UserValidatorImpl userValidatorImpl = UserValidatorImpl.this;
            UserValidation userValidation = new UserValidation(0, new AnonymousClass1(null), 1, null);
            this.label = 1;
            if (userValidatorImpl.addValidation(userValidation, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
            UserValidatorImpl userValidatorImpl2 = UserValidatorImpl.this;
            UserValidation userValidation2 = new UserValidation(0, new C00042(null), 1, null);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public UserValidatorImpl(@NotNull CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.coroutineContext = coroutineContext;
        this.validations = new ArrayList<>();
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @Nullable
    public Object addValidation(@NotNull ValidationModel<ARPlusUserRestriction, UserPrecondition> validationModel, @NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(this.coroutineContext, new AnonymousClass2(validationModel, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0077  */
    /* JADX WARN: Code duplicated, block: B:19:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:23:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00b1 -> B:21:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidator
    @org.jetbrains.annotations.Nullable
    public java.lang.Object executeValidations(@org.jetbrains.annotations.NotNull com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction r11, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.model.validation.RestrictionType, ? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction, kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction, kotlin.Unit> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.UserValidatorImpl.executeValidations(com.disney.wdpro.photopasslib.ar_plus.lens.presentation.ui.models.ARPlusUserRestriction, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @Nullable
    public Object initializeValidations(@NotNull Continuation<? super Unit> continuation) {
        Object objG = i.g(this.coroutineContext, new C00502(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.photopasslib.ar_plus.lens.presentation.data.repository.validation.Validator
    @NotNull
    /* JADX INFO: renamed from: getValidations, reason: merged with bridge method [inline-methods] */
    public List<ValidationModel<ARPlusUserRestriction, UserPrecondition>> getValidations2() {
        return this.validations;
    }
}
