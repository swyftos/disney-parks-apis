package com.urbanairship.android.layout.environment;

import com.urbanairship.UALog;
import com.urbanairship.android.layout.event.ReportingEvent;
import com.urbanairship.android.layout.info.FormValidationMode;
import com.urbanairship.android.layout.reporting.FormInfo;
import com.urbanairship.android.layout.reporting.LayoutData;
import com.urbanairship.android.layout.reporting.ThomasFormField;
import com.urbanairship.android.layout.reporting.ThomasFormFieldStatus;
import com.urbanairship.util.Clock;
import com.urbanairship.util.TaskSleeper;
import expo.modules.interfaces.permissions.PermissionsResponse;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\u0006\u0010$\u001a\u00020%J'\u0010&\u001a\u0004\u0018\u0001H'\"\f\b\u0000\u0010'*\u0006\u0012\u0002\b\u00030(2\u0006\u0010)\u001a\u00020*H\u0000¢\u0006\u0004\b+\u0010,J\u0014\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010.2\u0006\u0010)\u001a\u00020*J\u001c\u0010/\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u000202\u0018\u000100H\u0086@¢\u0006\u0002\u00103J*\u00104\u001a\u00020%2\n\u00105\u001a\u0006\u0012\u0002\b\u00030(2\u0016\b\u0002\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0018\u000107j\u0004\u0018\u0001`8J\u001e\u00104\u001a\u00020%2\n\u00105\u001a\u0006\u0012\u0002\b\u00030(2\n\b\u0002\u00109\u001a\u0004\u0018\u00010*J#\u0010:\u001a\u00020%2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010<J\u0016\u0010=\u001a\u00020%2\u0006\u0010)\u001a\u00020*2\u0006\u0010>\u001a\u00020\u0013J\u000e\u0010?\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u00103R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\u00020\u00138F¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010 \u001a\u00020!8F¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006@"}, d2 = {"Lcom/urbanairship/android/layout/environment/ThomasForm;", "", "feed", "Lcom/urbanairship/android/layout/environment/SharedState;", "Lcom/urbanairship/android/layout/environment/State$Form;", "pagerState", "Lcom/urbanairship/android/layout/environment/State$Pager;", "clock", "Lcom/urbanairship/util/Clock;", "sleeper", "Lcom/urbanairship/util/TaskSleeper;", "validationDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "(Lcom/urbanairship/android/layout/environment/SharedState;Lcom/urbanairship/android/layout/environment/SharedState;Lcom/urbanairship/util/Clock;Lcom/urbanairship/util/TaskSleeper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "formUpdates", "Lkotlinx/coroutines/flow/StateFlow;", "getFormUpdates", "()Lkotlinx/coroutines/flow/StateFlow;", "isEnabled", "", "isEnabled$annotations", "()V", "()Z", PermissionsResponse.SCOPE_KEY, "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "status", "Lkotlinx/coroutines/flow/Flow;", "Lcom/urbanairship/android/layout/environment/ThomasFormStatus;", "getStatus", "()Lkotlinx/coroutines/flow/Flow;", "validationMode", "Lcom/urbanairship/android/layout/info/FormValidationMode;", "getValidationMode", "()Lcom/urbanairship/android/layout/info/FormValidationMode;", "displayReported", "", "inputData", "T", "Lcom/urbanairship/android/layout/reporting/ThomasFormField;", "identifier", "", "inputData$urbanairship_layout_release", "(Ljava/lang/String;)Lcom/urbanairship/android/layout/reporting/ThomasFormField;", "lastProcessedStatus", "Lcom/urbanairship/android/layout/reporting/ThomasFormFieldStatus;", "prepareSubmit", "Lkotlin/Pair;", "Lcom/urbanairship/android/layout/event/ReportingEvent$FormResult;", "Lcom/urbanairship/android/layout/reporting/FormInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFormInput", "value", "predicate", "Lkotlin/Function0;", "Lcom/urbanairship/android/layout/environment/FormFieldFilterPredicate;", "pageId", "updateStatus", "isSubmitted", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "updateWithDisplayState", "isDisplayed", "validate", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nThomasForm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThomasForm.kt\ncom/urbanairship/android/layout/environment/ThomasForm\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n49#2:205\n51#2:209\n46#3:206\n51#3:208\n105#4:207\n187#5,3:210\n453#6:213\n403#6:214\n1238#7,4:215\n*S KotlinDebug\n*F\n+ 1 ThomasForm.kt\ncom/urbanairship/android/layout/environment/ThomasForm\n*L\n42#1:205\n42#1:209\n42#1:206\n42#1:208\n42#1:207\n75#1:210,3\n77#1:213\n77#1:214\n77#1:215,4\n*E\n"})
public final class ThomasForm {
    private final Clock clock;
    private final SharedState feed;
    private final StateFlow formUpdates;
    private final SharedState pagerState;
    private final CoroutineScope scope;
    private final TaskSleeper sleeper;

    /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$prepareSubmit$1, reason: invalid class name and case insensitive filesystem */
    static final class C04531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C04531(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ThomasForm.this.prepareSubmit(this);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$validate$1, reason: invalid class name and case insensitive filesystem */
    static final class C04571 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C04571(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return ThomasForm.this.validate(this);
        }
    }

    public static /* synthetic */ void isEnabled$annotations() {
    }

    public ThomasForm(@NotNull SharedState<State.Form> feed, @Nullable SharedState<State.Pager> sharedState, @NotNull Clock clock, @NotNull TaskSleeper sleeper, @NotNull CoroutineDispatcher validationDispatcher) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        Intrinsics.checkNotNullParameter(clock, "clock");
        Intrinsics.checkNotNullParameter(sleeper, "sleeper");
        Intrinsics.checkNotNullParameter(validationDispatcher, "validationDispatcher");
        this.feed = feed;
        this.pagerState = sharedState;
        this.clock = clock;
        this.sleeper = sleeper;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(validationDispatcher.plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.scope = CoroutineScope;
        this.formUpdates = feed.getChanges();
        if (getValidationMode() == FormValidationMode.IMMEDIATE) {
            BuildersKt.launch$default(CoroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ThomasForm(SharedState sharedState, SharedState sharedState2, Clock DEFAULT_CLOCK, TaskSleeper taskSleeper, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SharedState sharedState3 = (i & 2) != 0 ? null : sharedState2;
        if ((i & 4) != 0) {
            DEFAULT_CLOCK = Clock.DEFAULT_CLOCK;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_CLOCK, "DEFAULT_CLOCK");
        }
        this(sharedState, sharedState3, DEFAULT_CLOCK, (i & 8) != 0 ? TaskSleeper.INSTANCE.getDefault() : taskSleeper, (i & 16) != 0 ? Dispatchers.getMain() : coroutineDispatcher);
    }

    @NotNull
    public final CoroutineScope getScope() {
        return this.scope;
    }

    @NotNull
    public final FormValidationMode getValidationMode() {
        return ((State.Form) this.feed.getChanges().getValue()).getValidationMode();
    }

    @NotNull
    public final Flow<ThomasFormStatus> getStatus() {
        final StateFlow changes = this.feed.getChanges();
        return FlowKt.distinctUntilChanged(new Flow<ThomasFormStatus>() { // from class: com.urbanairship.android.layout.environment.ThomasForm$special$$inlined$map$1

            /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$special$$inlined$map$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 ThomasForm.kt\ncom/urbanairship/android/layout/environment/ThomasForm\n*L\n1#1,218:1\n50#2:219\n42#3:220\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.urbanairship.android.layout.environment.ThomasForm$special$$inlined$map$1$2", f = "ThomasForm.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,218:1\n*E\n"})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= IntCompanionObject.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Nullable
                public final Object emit(Object obj, @NotNull Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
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
                    Object obj2 = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = anonymousClass1.label;
                    if (i2 == 0) {
                        ResultKt.throwOnFailure(obj2);
                        FlowCollector flowCollector = this.$this_unsafeFlow;
                        ThomasFormStatus status = ((State.Form) obj).getStatus();
                        anonymousClass1.label = 1;
                        if (flowCollector.emit(status, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj2);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Nullable
            public Object collect(@NotNull FlowCollector flowCollector, @NotNull Continuation continuation) {
                Object objCollect = changes.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        });
    }

    @NotNull
    public final StateFlow<State.Form> getFormUpdates() {
        return this.formUpdates;
    }

    public final boolean isEnabled() {
        return ((State.Form) this.feed.getValue()).isEnabled();
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ThomasForm.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<ThomasFormStatus> status = ThomasForm.this.getStatus();
                final ThomasForm thomasForm = ThomasForm.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.environment.ThomasForm.1.1

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$1$1$WhenMappings */
                    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                    public /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[ThomasFormStatus.values().length];
                            try {
                                iArr[ThomasFormStatus.ERROR.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[ThomasFormStatus.PENDING_VALIDATION.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    public final Object emit(ThomasFormStatus thomasFormStatus, Continuation continuation) {
                        int i2 = WhenMappings.$EnumSwitchMapping$0[thomasFormStatus.ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            Object objValidate = thomasForm.validate(continuation);
                            return objValidate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objValidate : Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (status.collect(flowCollector, this) == coroutine_suspended) {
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
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:41:0x0124  */
    /* JADX WARN: Code duplicated, block: B:43:0x0128  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0128 -> B:44:0x0129). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object validate(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) {
        /*
            Method dump skipped, instruction units count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.android.layout.environment.ThomasForm.validate(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Nullable
    public final ThomasFormFieldStatus<?> lastProcessedStatus(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return ((State.Form) this.feed.getChanges().getValue()).lastProcessedStatus(identifier);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object prepareSubmit(@NotNull Continuation<? super Pair<ReportingEvent.FormResult, ? extends FormInfo>> continuation) {
        C04531 c04531;
        if (continuation instanceof C04531) {
            c04531 = (C04531) continuation;
            int i = c04531.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c04531.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c04531 = new C04531(continuation);
            }
        } else {
            c04531 = new C04531(continuation);
        }
        Object objValidate = c04531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c04531.label;
        if (i2 != 0) {
            if (i2 == 1) {
                this = (ThomasForm) c04531.L$0;
                ResultKt.throwOnFailure(objValidate);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objValidate);
            }
            return (Pair) objValidate;
        }
        ResultKt.throwOnFailure(objValidate);
        c04531.L$0 = this;
        c04531.label = 1;
        objValidate = validate(c04531);
        if (objValidate == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (!((Boolean) objValidate).booleanValue()) {
            return null;
        }
        c04531.L$0 = this;
        c04531.label = 2;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(c04531));
        this.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm$prepareSubmit$result$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final State.Form invoke(State.Form it) {
                Intrinsics.checkNotNullParameter(it, "it");
                State.Form formCopy$default = State.Form.copy$default(it, null, null, null, null, ThomasFormStatus.SUBMITTED, null, false, false, false, null, 1007, null);
                ReportingEvent.FormResultData formResultDataFormResult = formCopy$default.formResult();
                LayoutData layoutDataEmpty = LayoutData.empty();
                Intrinsics.checkNotNullExpressionValue(layoutDataEmpty, "empty(...)");
                ReportingEvent.FormResult formResult = new ReportingEvent.FormResult(formResultDataFormResult, layoutDataEmpty, formCopy$default.attributes$urbanairship_layout_release(), formCopy$default.channels$urbanairship_layout_release());
                Continuation continuation2 = safeContinuation;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m337constructorimpl(new Pair(formResult, formCopy$default.reportingContext())));
                return formCopy$default;
            }
        });
        objValidate = safeContinuation.getOrThrow();
        if (objValidate == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c04531);
        }
        if (objValidate == coroutine_suspended) {
            return coroutine_suspended;
        }
        return (Pair) objValidate;
    }

    @Nullable
    public final <T extends ThomasFormField<?>> T inputData$urbanairship_layout_release(@NotNull String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return (T) ((State.Form) this.feed.getValue()).inputData$urbanairship_layout_release(identifier);
    }

    public static /* synthetic */ void updateFormInput$default(ThomasForm thomasForm, ThomasFormField thomasFormField, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        thomasForm.updateFormInput((ThomasFormField<?>) thomasFormField, str);
    }

    public final void updateFormInput(@NotNull ThomasFormField<?> value, @Nullable final String pageId) {
        Intrinsics.checkNotNullParameter(value, "value");
        updateFormInput(value, new Function0() { // from class: com.urbanairship.android.layout.environment.ThomasForm$updateFormInput$predicate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                State.Pager pager;
                String str = pageId;
                if (str == null) {
                    return Boolean.TRUE;
                }
                SharedState sharedState = this.pagerState;
                if (sharedState == null || (pager = (State.Pager) sharedState.getValue()) == null) {
                    return Boolean.TRUE;
                }
                String currentPageId = pager.getCurrentPageId();
                if (currentPageId == null) {
                    return Boolean.TRUE;
                }
                int iIndexOf = pager.getPageIds().indexOf(currentPageId);
                int iIndexOf2 = pager.getPageIds().indexOf(str);
                return Boolean.valueOf(iIndexOf >= 0 && iIndexOf2 >= 0 && iIndexOf2 <= iIndexOf);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateFormInput$default(ThomasForm thomasForm, ThomasFormField thomasFormField, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        thomasForm.updateFormInput((ThomasFormField<?>) thomasFormField, (Function0<Boolean>) function0);
    }

    public final void updateFormInput(@NotNull final ThomasFormField<?> value, @Nullable final Function0<Boolean> predicate) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (((State.Form) this.feed.getChanges().getValue()).getIsSubmitted()) {
            return;
        }
        UALog.v("Updating field " + value, new Object[0]);
        this.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm.updateFormInput.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final State.Form invoke(State.Form it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copyWithFormInput(value, predicate);
            }
        });
        ThomasFormField.FieldType<?> fieldType$urbanairship_layout_release = value.getFieldType$urbanairship_layout_release();
        if (fieldType$urbanairship_layout_release instanceof ThomasFormField.FieldType.Async) {
            BuildersKt.launch$default(this.scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(fieldType$urbanairship_layout_release, this, null), 3, (Object) null);
        } else {
            boolean z = fieldType$urbanairship_layout_release instanceof ThomasFormField.FieldType.Instant;
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.environment.ThomasForm$updateFormInput$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ThomasFormField.FieldType $method;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ThomasForm this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ThomasFormField.FieldType fieldType, ThomasForm thomasForm, Continuation continuation) {
            super(2, continuation);
            this.$method = fieldType;
            this.this$0 = thomasForm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$method, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    ThomasFormField.AsyncValueFetcher fetcher = ((ThomasFormField.FieldType.Async) this.$method).getFetcher();
                    this.label = 1;
                    if (fetcher.fetch(coroutineScope, true, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this.this$0.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm.updateFormInput.2.1
                    @Override // kotlin.jvm.functions.Function1
                    public final State.Form invoke(State.Form it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return State.Form.copy$default(it, null, null, null, null, null, null, false, false, false, null, 1023, null);
                    }
                });
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void updateWithDisplayState(@NotNull final String identifier, final boolean isDisplayed) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm.updateWithDisplayState.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final State.Form invoke(State.Form it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.copyWithDisplayState(identifier, isDisplayed);
            }
        });
    }

    public final void displayReported() {
        this.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm.displayReported.1
            @Override // kotlin.jvm.functions.Function1
            public final State.Form invoke(State.Form it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return State.Form.copy$default(it, null, null, null, null, null, null, false, false, true, null, 767, null);
            }
        });
    }

    public static /* synthetic */ void updateStatus$default(ThomasForm thomasForm, Boolean bool, Boolean bool2, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        thomasForm.updateStatus(bool, bool2);
    }

    public final void updateStatus(@Nullable final Boolean isSubmitted, @Nullable final Boolean isEnabled) {
        this.feed.update(new Function1() { // from class: com.urbanairship.android.layout.environment.ThomasForm.updateStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final State.Form invoke(State.Form it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ThomasFormStatus status = Intrinsics.areEqual(isSubmitted, Boolean.TRUE) ? ThomasFormStatus.SUBMITTED : it.getStatus();
                Boolean bool = isEnabled;
                return State.Form.copy$default(it, null, null, null, null, status, null, false, bool != null ? bool.booleanValue() : it.isEnabled(), false, null, 879, null);
            }
        });
    }
}
