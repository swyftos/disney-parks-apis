package com.urbanairship.inputvalidation;

import com.urbanairship.UALog;
import com.urbanairship.channel.SmsValidationHandler;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestResult;
import com.urbanairship.util.Attributes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.YieldKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001%B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ0\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u0018J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016J\u0016\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010!J\u001e\u0010\u001b\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010$R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/urbanairship/inputvalidation/DefaultInputValidator;", "Lcom/urbanairship/inputvalidation/AirshipInputValidation$Validator;", "config", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "(Lcom/urbanairship/config/AirshipRuntimeConfig;)V", "apiClient", "Lcom/urbanairship/inputvalidation/SmsValidatorApiInterface;", "overrides", "Lcom/urbanairship/inputvalidation/AirshipValidationOverride;", "(Lcom/urbanairship/inputvalidation/SmsValidatorApiInterface;Lcom/urbanairship/inputvalidation/AirshipValidationOverride;)V", "_smsDelegate", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/urbanairship/channel/SmsValidationHandler;", "legacySmsDelegate", "Lkotlinx/coroutines/flow/StateFlow;", "getLegacySmsDelegate", "()Lkotlinx/coroutines/flow/StateFlow;", "legacySmsValidation", "Lcom/urbanairship/inputvalidation/AirshipInputValidation$Result;", "address", "", "senderId", "prefix", "delegate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/urbanairship/channel/SmsValidationHandler;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLegacySmsDelegate", "", "validate", "request", "Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request;", "(Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", Attributes.EMAIL, "Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request$Email;", "(Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request$Email;Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sms", "Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request$Sms;", "(Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request$Sms;Lcom/urbanairship/inputvalidation/AirshipInputValidation$Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultInputValidator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultInputValidator.kt\ncom/urbanairship/inputvalidation/DefaultInputValidator\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,218:1\n230#2,5:219\n*S KotlinDebug\n*F\n+ 1 DefaultInputValidator.kt\ncom/urbanairship/inputvalidation/DefaultInputValidator\n*L\n39#1:219,5\n*E\n"})
public final class DefaultInputValidator implements AirshipInputValidation.Validator {
    private static final Regex EMAIL_REGEX = new Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s.]+$");
    private final MutableStateFlow _smsDelegate;
    private final SmsValidatorApiInterface apiClient;
    private final AirshipValidationOverride overrides;

    /* JADX INFO: renamed from: com.urbanairship.inputvalidation.DefaultInputValidator$legacySmsValidation$1, reason: invalid class name */
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DefaultInputValidator.this.legacySmsValidation(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.inputvalidation.DefaultInputValidator$validate$1, reason: invalid class name and case insensitive filesystem */
    static final class C06821 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C06821(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DefaultInputValidator.this.validate(null, this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.inputvalidation.DefaultInputValidator$validate$6, reason: invalid class name */
    static final class AnonymousClass6 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass6(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return DefaultInputValidator.this.validate((AirshipInputValidation.Request.Sms) null, (AirshipInputValidation.Request) null, this);
        }
    }

    public DefaultInputValidator(@NotNull SmsValidatorApiInterface apiClient, @Nullable AirshipValidationOverride airshipValidationOverride) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        this.apiClient = apiClient;
        this.overrides = airshipValidationOverride;
        this._smsDelegate = StateFlowKt.MutableStateFlow((Object) null);
    }

    public /* synthetic */ DefaultInputValidator(SmsValidatorApiInterface smsValidatorApiInterface, AirshipValidationOverride airshipValidationOverride, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(smsValidatorApiInterface, (i & 2) != 0 ? null : airshipValidationOverride);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultInputValidator(@NotNull AirshipRuntimeConfig config) {
        this(new CachingSmsValidatorApiClient(new SmsValidatorApiClient(config, null, 2, null), 0, 2, null), config.getConfigOptions().validationOverride);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.urbanairship.inputvalidation.AirshipInputValidation.Validator
    @NotNull
    public StateFlow<SmsValidationHandler> getLegacySmsDelegate() {
        return FlowKt.asStateFlow(this._smsDelegate);
    }

    @Override // com.urbanairship.inputvalidation.AirshipInputValidation.Validator
    public void setLegacySmsDelegate(@Nullable SmsValidationHandler delegate) {
        Object value;
        MutableStateFlow mutableStateFlow = this._smsDelegate;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, delegate));
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.urbanairship.inputvalidation.AirshipInputValidation.Validator
    @Nullable
    public Object validate(@NotNull final AirshipInputValidation.Request request, @NotNull Continuation<? super AirshipInputValidation.Result> continuation) throws IllegalArgumentException {
        C06821 c06821;
        DefaultInputValidator defaultInputValidator;
        final AirshipInputValidation.Request request2;
        final AirshipInputValidation.Override override;
        final AirshipInputValidation.Result result;
        if (continuation instanceof C06821) {
            c06821 = (C06821) continuation;
            int i = c06821.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c06821.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c06821 = new C06821(continuation);
            }
        } else {
            c06821 = new C06821(continuation);
        }
        Object suspending = c06821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c06821.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(suspending);
            c06821.L$0 = this;
            c06821.L$1 = request;
            c06821.label = 1;
            if (YieldKt.yield(c06821) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    request2 = (AirshipInputValidation.Request) c06821.L$1;
                    defaultInputValidator = (DefaultInputValidator) c06821.L$0;
                    ResultKt.throwOnFailure(suspending);
                    override = (AirshipInputValidation.Override) suspending;
                    if (override instanceof AirshipInputValidation.Override.Replace) {
                        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator$validate$3$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Overrides result " + ((AirshipInputValidation.Override.Replace) override).getResult() + " for request " + request2;
                            }
                        }, 1, (Object) null);
                        return ((AirshipInputValidation.Override.Replace) override).getResult();
                    }
                    c06821.L$0 = defaultInputValidator;
                    c06821.L$1 = request2;
                    c06821.label = 3;
                    if (YieldKt.yield(c06821) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!(request2 instanceof AirshipInputValidation.Request.ValidateEmail)) {
                        if (!(request2 instanceof AirshipInputValidation.Request.ValidateSms)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        AirshipInputValidation.Request.Sms sms = ((AirshipInputValidation.Request.ValidateSms) request2).getSms();
                        c06821.L$0 = request2;
                        c06821.L$1 = null;
                        c06821.label = 5;
                        suspending = defaultInputValidator.validate(sms, request2, c06821);
                        if (suspending == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        result = (AirshipInputValidation.Result) suspending;
                        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Result " + result + " for request " + request2;
                            }
                        }, 1, (Object) null);
                        return result;
                    }
                    AirshipInputValidation.Request.Email email = ((AirshipInputValidation.Request.ValidateEmail) request2).getEmail();
                    c06821.L$0 = request2;
                    c06821.L$1 = null;
                    c06821.label = 4;
                    suspending = defaultInputValidator.validate(email, request2, c06821);
                    if (suspending == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (AirshipInputValidation.Result) suspending;
                    UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Result " + result + " for request " + request2;
                        }
                    }, 1, (Object) null);
                    return result;
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        request2 = (AirshipInputValidation.Request) c06821.L$0;
                        ResultKt.throwOnFailure(suspending);
                        result = (AirshipInputValidation.Result) suspending;
                        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final String invoke() {
                                return "Result " + result + " for request " + request2;
                            }
                        }, 1, (Object) null);
                        return result;
                    }
                    if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    request2 = (AirshipInputValidation.Request) c06821.L$0;
                    ResultKt.throwOnFailure(suspending);
                    result = (AirshipInputValidation.Result) suspending;
                    UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Result " + result + " for request " + request2;
                        }
                    }, 1, (Object) null);
                    return result;
                }
                request2 = (AirshipInputValidation.Request) c06821.L$1;
                defaultInputValidator = (DefaultInputValidator) c06821.L$0;
                ResultKt.throwOnFailure(suspending);
                if (!(request2 instanceof AirshipInputValidation.Request.ValidateEmail)) {
                    if (!(request2 instanceof AirshipInputValidation.Request.ValidateSms)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    AirshipInputValidation.Request.Sms sms2 = ((AirshipInputValidation.Request.ValidateSms) request2).getSms();
                    c06821.L$0 = request2;
                    c06821.L$1 = null;
                    c06821.label = 5;
                    suspending = defaultInputValidator.validate(sms2, request2, c06821);
                    if (suspending == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    result = (AirshipInputValidation.Result) suspending;
                    UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Result " + result + " for request " + request2;
                        }
                    }, 1, (Object) null);
                    return result;
                }
                AirshipInputValidation.Request.Email email2 = ((AirshipInputValidation.Request.ValidateEmail) request2).getEmail();
                c06821.L$0 = request2;
                c06821.L$1 = null;
                c06821.label = 4;
                suspending = defaultInputValidator.validate(email2, request2, c06821);
                if (suspending == coroutine_suspended) {
                    return coroutine_suspended;
                }
                result = (AirshipInputValidation.Result) suspending;
                UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Result " + result + " for request " + request2;
                    }
                }, 1, (Object) null);
                return result;
            }
            request = (AirshipInputValidation.Request) c06821.L$1;
            this = (DefaultInputValidator) c06821.L$0;
            ResultKt.throwOnFailure(suspending);
        }
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Validating input request " + request;
            }
        }, 1, (Object) null);
        AirshipValidationOverride airshipValidationOverride = this.overrides;
        if (airshipValidationOverride != null) {
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator$validate$3$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Attempting to use overrides for request " + request;
                }
            }, 1, (Object) null);
            c06821.L$0 = this;
            c06821.L$1 = request;
            c06821.label = 2;
            suspending = DefaultInputValidatorKt.getSuspending(airshipValidationOverride, request, c06821);
            if (suspending == coroutine_suspended) {
                return coroutine_suspended;
            }
            AirshipInputValidation.Request request3 = request;
            defaultInputValidator = this;
            request2 = request3;
            override = (AirshipInputValidation.Override) suspending;
            if (override instanceof AirshipInputValidation.Override.Replace) {
                UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator$validate$3$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "Overrides result " + ((AirshipInputValidation.Override.Replace) override).getResult() + " for request " + request2;
                    }
                }, 1, (Object) null);
                return ((AirshipInputValidation.Override.Replace) override).getResult();
            }
        } else {
            AirshipInputValidation.Request request4 = request;
            defaultInputValidator = this;
            request2 = request4;
        }
        c06821.L$0 = defaultInputValidator;
        c06821.L$1 = request2;
        c06821.label = 3;
        if (YieldKt.yield(c06821) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!(request2 instanceof AirshipInputValidation.Request.ValidateEmail)) {
            if (!(request2 instanceof AirshipInputValidation.Request.ValidateSms)) {
                throw new NoWhenBranchMatchedException();
            }
            AirshipInputValidation.Request.Sms sms3 = ((AirshipInputValidation.Request.ValidateSms) request2).getSms();
            c06821.L$0 = request2;
            c06821.L$1 = null;
            c06821.label = 5;
            suspending = defaultInputValidator.validate(sms3, request2, c06821);
            if (suspending == coroutine_suspended) {
                return coroutine_suspended;
            }
            result = (AirshipInputValidation.Result) suspending;
            UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "Result " + result + " for request " + request2;
                }
            }, 1, (Object) null);
            return result;
        }
        AirshipInputValidation.Request.Email email3 = ((AirshipInputValidation.Request.ValidateEmail) request2).getEmail();
        c06821.L$0 = request2;
        c06821.L$1 = null;
        c06821.label = 4;
        suspending = defaultInputValidator.validate(email3, request2, c06821);
        if (suspending == coroutine_suspended) {
            return coroutine_suspended;
        }
        result = (AirshipInputValidation.Result) suspending;
        UALog.d$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator.validate.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "Result " + result + " for request " + request2;
            }
        }, 1, (Object) null);
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object validate(AirshipInputValidation.Request.Email email, AirshipInputValidation.Request request, Continuation continuation) {
        String strTrimSpaceAndNewLine = DefaultInputValidatorKt.trimSpaceAndNewLine(email.getRawInput());
        if (EMAIL_REGEX.containsMatchIn(strTrimSpaceAndNewLine)) {
            return new AirshipInputValidation.Result.Valid(strTrimSpaceAndNewLine);
        }
        return AirshipInputValidation.Result.Invalid.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object validate(AirshipInputValidation.Request.Sms sms, final AirshipInputValidation.Request request, Continuation continuation) {
        AnonymousClass6 anonymousClass6;
        RequestResult requestResult;
        if (continuation instanceof AnonymousClass6) {
            anonymousClass6 = (AnonymousClass6) continuation;
            int i = anonymousClass6.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass6.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass6 = new AnonymousClass6(continuation);
            }
        } else {
            anonymousClass6 = new AnonymousClass6(continuation);
        }
        AnonymousClass6 anonymousClass7 = anonymousClass6;
        Object objValidateSmsWithPrefix = anonymousClass7.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass7.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objValidateSmsWithPrefix);
            AirshipInputValidation.Request.Sms.ValidationHints validationHints = sms.getValidationHints();
            if (validationHints != null && !DefaultInputValidatorKt.matches(validationHints, sms.getRawInput())) {
                return AirshipInputValidation.Result.Invalid.INSTANCE;
            }
            AirshipInputValidation.Request.Sms.ValidationOptions validationOptions = sms.getValidationOptions();
            if (validationOptions instanceof AirshipInputValidation.Request.Sms.ValidationOptions.Sender) {
                SmsValidationHandler smsValidationHandler = (SmsValidationHandler) this._smsDelegate.getValue();
                if (smsValidationHandler != null) {
                    UALog.v$default((Throwable) null, new Function0() { // from class: com.urbanairship.inputvalidation.DefaultInputValidator$validate$response$1$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final String invoke() {
                            return "Using deprecated SmsValidatorDelegate for " + request;
                        }
                    }, 1, (Object) null);
                    String rawInput = sms.getRawInput();
                    AirshipInputValidation.Request.Sms.ValidationOptions.Sender sender = (AirshipInputValidation.Request.Sms.ValidationOptions.Sender) validationOptions;
                    String senderId = sender.getSenderId();
                    String prefix = sender.getPrefix();
                    anonymousClass7.label = 1;
                    objValidateSmsWithPrefix = legacySmsValidation(rawInput, senderId, prefix, smsValidationHandler, anonymousClass7);
                    return objValidateSmsWithPrefix == coroutine_suspended ? coroutine_suspended : objValidateSmsWithPrefix;
                }
                SmsValidatorApiInterface smsValidatorApiInterface = this.apiClient;
                String rawInput2 = sms.getRawInput();
                String senderId2 = ((AirshipInputValidation.Request.Sms.ValidationOptions.Sender) validationOptions).getSenderId();
                anonymousClass7.L$0 = request;
                anonymousClass7.label = 2;
                objValidateSmsWithPrefix = smsValidatorApiInterface.validateSmsWithSender(rawInput2, senderId2, anonymousClass7);
                if (objValidateSmsWithPrefix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                requestResult = (RequestResult) objValidateSmsWithPrefix;
            } else if (validationOptions instanceof AirshipInputValidation.Request.Sms.ValidationOptions.Prefix) {
                SmsValidatorApiInterface smsValidatorApiInterface2 = this.apiClient;
                String rawInput3 = sms.getRawInput();
                String prefix2 = ((AirshipInputValidation.Request.Sms.ValidationOptions.Prefix) validationOptions).getPrefix();
                anonymousClass7.L$0 = request;
                anonymousClass7.label = 3;
                objValidateSmsWithPrefix = smsValidatorApiInterface2.validateSmsWithPrefix(rawInput3, prefix2, anonymousClass7);
                if (objValidateSmsWithPrefix == coroutine_suspended) {
                    return coroutine_suspended;
                }
                requestResult = (RequestResult) objValidateSmsWithPrefix;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objValidateSmsWithPrefix);
            }
            if (i2 == 2) {
                request = (AirshipInputValidation.Request) anonymousClass7.L$0;
                ResultKt.throwOnFailure(objValidateSmsWithPrefix);
                requestResult = (RequestResult) objValidateSmsWithPrefix;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                request = (AirshipInputValidation.Request) anonymousClass7.L$0;
                ResultKt.throwOnFailure(objValidateSmsWithPrefix);
                requestResult = (RequestResult) objValidateSmsWithPrefix;
            }
        }
        if (requestResult.isClientError()) {
            return AirshipInputValidation.Result.Invalid.INSTANCE;
        }
        SmsValidatorApiClient.Result result = (SmsValidatorApiClient.Result) requestResult.getValue();
        if (!requestResult.isSuccessful() || result == null) {
            throw new IllegalArgumentException("Failed to validate SMS " + request);
        }
        if (Intrinsics.areEqual(result, SmsValidatorApiClient.Result.Invalid.INSTANCE)) {
            return AirshipInputValidation.Result.Invalid.INSTANCE;
        }
        if (result instanceof SmsValidatorApiClient.Result.Valid) {
            return new AirshipInputValidation.Result.Valid(((SmsValidatorApiClient.Result.Valid) result).getAddress());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object legacySmsValidation(String str, String str2, String str3, SmsValidationHandler smsValidationHandler, Continuation continuation) {
        AnonymousClass1 anonymousClass1;
        String str4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objValidateSms = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objValidateSms);
            String strReplace = new Regex("[^0-9]").replace(DefaultInputValidatorKt.trimSpaceAndNewLine(str), "");
            if (str3 != null) {
                String strReplace2 = new Regex("[^0-9]").replace(str3, "");
                if (!StringsKt.startsWith$default(strReplace, strReplace2, false, 2, (Object) null)) {
                    strReplace = strReplace2 + strReplace;
                }
            }
            str4 = strReplace;
            anonymousClass1.L$0 = str4;
            anonymousClass1.label = 1;
            objValidateSms = smsValidationHandler.validateSms(str4, str2, anonymousClass1);
            if (objValidateSms == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str4 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objValidateSms);
        }
        if (((Boolean) objValidateSms).booleanValue()) {
            return new AirshipInputValidation.Result.Valid(str4);
        }
        return AirshipInputValidation.Result.Invalid.INSTANCE;
    }
}
