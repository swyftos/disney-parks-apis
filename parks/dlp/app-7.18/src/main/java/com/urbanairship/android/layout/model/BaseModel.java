package com.urbanairship.android.layout.model;

import android.content.Context;
import android.view.View;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.Provider;
import com.urbanairship.UAirship;
import com.urbanairship.android.layout.environment.LayoutEvent;
import com.urbanairship.android.layout.environment.LayoutEventHandler;
import com.urbanairship.android.layout.environment.LayoutState;
import com.urbanairship.android.layout.environment.ModelEnvironment;
import com.urbanairship.android.layout.environment.SharedState;
import com.urbanairship.android.layout.environment.State;
import com.urbanairship.android.layout.environment.ThomasForm;
import com.urbanairship.android.layout.environment.ThomasFormStatus;
import com.urbanairship.android.layout.environment.ThomasState;
import com.urbanairship.android.layout.environment.ThomasStateTrigger;
import com.urbanairship.android.layout.environment.ViewEnvironment;
import com.urbanairship.android.layout.event.ReportingEvent;
import com.urbanairship.android.layout.info.Accessible;
import com.urbanairship.android.layout.info.CommonViewOverrides;
import com.urbanairship.android.layout.info.FormValidationMode;
import com.urbanairship.android.layout.info.ThomasChannelRegistration;
import com.urbanairship.android.layout.info.Validatable;
import com.urbanairship.android.layout.info.ValidationAction;
import com.urbanairship.android.layout.info.View;
import com.urbanairship.android.layout.info.VisibilityInfo;
import com.urbanairship.android.layout.model.BaseModel.Listener;
import com.urbanairship.android.layout.property.Border;
import com.urbanairship.android.layout.property.Color;
import com.urbanairship.android.layout.property.EnableBehaviorType;
import com.urbanairship.android.layout.property.EventHandler;
import com.urbanairship.android.layout.property.EventHandlerKt;
import com.urbanairship.android.layout.property.StateAction;
import com.urbanairship.android.layout.reporting.AttributeName;
import com.urbanairship.android.layout.reporting.LayoutData;
import com.urbanairship.android.layout.reporting.ThomasFormFieldStatus;
import com.urbanairship.android.layout.util.ContextExtensionsKt;
import com.urbanairship.android.layout.util.ViewExtensionsKt;
import com.urbanairship.android.layout.widget.CheckableView;
import com.urbanairship.android.layout.widget.TappableView;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonPredicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.preferencecenter.data.PreferenceCenterPayload;
import com.urbanairship.util.PlatformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b \u0018\u0000 \u0080\u0001*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u0004*\b\b\u0002\u0010\u0005*\u00020\u00062\u00020\u0007:\u0006\u0080\u0001\u0081\u0001\u0082\u0001B-\u0012\u0006\u0010\b\u001a\u00028\u0001\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010J\u0010\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0004J\u0012\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<H\u0016J%\u0010=\u001a\u00028\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010A¢\u0006\u0002\u0010BJ\u001a\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020F2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0007J\u001c\u0010H\u001a\u00020\u00162\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J'\u0010M\u001a\u00028\u00002\u0006\u0010;\u001a\u00020<2\u0006\u0010>\u001a\u00020?2\b\u0010@\u001a\u0004\u0018\u00010AH$¢\u0006\u0002\u0010BJ@\u0010N\u001a\u00020D21\u0010O\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0016¢\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(S\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0T\u0012\u0006\u0012\u0004\u0018\u00010\u00070PH\u0004¢\u0006\u0002\u0010UJ\u0017\u0010V\u001a\u00020D2\u0006\u0010W\u001a\u00028\u0000H\u0011¢\u0006\u0004\bX\u0010YJ\u0015\u0010Z\u001a\u00020D2\u0006\u0010W\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010YJ\u0017\u0010[\u001a\u00020D2\u0006\u0010W\u001a\u00028\u0000H\u0011¢\u0006\u0004\b\\\u0010YJ\u0016\u0010]\u001a\u00020D2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_H\u0004J\u0010\u0010a\u001a\u00020D2\u0006\u00107\u001a\u00020bH\u0004J(\u0010c\u001a\u00020D2\u0014\u0010d\u001a\u0010\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020f\u0018\u00010e2\b\b\u0002\u0010g\u001a\u00020hH\u0004J\"\u0010i\u001a\u00020D2\u000e\u0010d\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010_2\n\b\u0002\u0010k\u001a\u0004\u0018\u00010\u0007J\b\u0010l\u001a\u00020DH\u0002J\u0015\u0010m\u001a\u00020D2\u0006\u0010W\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010YJ \u0010n\u001a\u00020D2\u0016\u0010o\u001a\u0012\u0012\u0004\u0012\u00020p\u0012\b\u0012\u00060fj\u0002`q0eH\u0004J\u0014\u0010r\u001a\u00020D2\n\b\u0002\u0010g\u001a\u0004\u0018\u00010sH\u0002J\u0010\u0010t\u001a\u00020D2\u0006\u0010g\u001a\u00020uH\u0002JC\u0010v\u001a\u00020D\"\u0004\b\u0003\u0010\u00012\u0006\u0010w\u001a\u00020:2\u0006\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u0001H\u00012\f\u0010{\u001a\b\u0012\u0004\u0012\u0002H\u00010|2\u0006\u0010}\u001a\u00020~H\u0004¢\u0006\u0002\u0010\u007fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0090\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u001cX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u0004\u0018\u00018\u0002X\u0090\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020&X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010+\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\b\u001a\u00028\u0001¢\u0006\n\n\u0002\u00100\u001a\u0004\b.\u0010/R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00103\u001a\u00020&X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(¨\u0006\u0083\u0001"}, d2 = {"Lcom/urbanairship/android/layout/model/BaseModel;", "T", "Landroid/view/View;", "I", "Lcom/urbanairship/android/layout/info/View;", "L", "Lcom/urbanairship/android/layout/model/BaseModel$Listener;", "", "viewInfo", "environment", "Lcom/urbanairship/android/layout/environment/ModelEnvironment;", "properties", "Lcom/urbanairship/android/layout/model/ModelProperties;", "platformProvider", "Lcom/urbanairship/Provider;", "", "(Lcom/urbanairship/android/layout/info/View;Lcom/urbanairship/android/layout/environment/ModelEnvironment;Lcom/urbanairship/android/layout/model/ModelProperties;Lcom/urbanairship/Provider;)V", "background", "Lcom/urbanairship/android/layout/model/Background;", "getEnvironment", "()Lcom/urbanairship/android/layout/environment/ModelEnvironment;", "isShrinkable", "", "isShrinkable$urbanairship_layout_release", "()Z", "setShrinkable$urbanairship_layout_release", "(Z)V", "layoutState", "Lcom/urbanairship/android/layout/environment/LayoutState;", "getLayoutState", "()Lcom/urbanairship/android/layout/environment/LayoutState;", "listener", "getListener$urbanairship_layout_release", "()Lcom/urbanairship/android/layout/model/BaseModel$Listener;", "setListener$urbanairship_layout_release", "(Lcom/urbanairship/android/layout/model/BaseModel$Listener;)V", "Lcom/urbanairship/android/layout/model/BaseModel$Listener;", "modelScope", "Lkotlinx/coroutines/CoroutineScope;", "getModelScope", "()Lkotlinx/coroutines/CoroutineScope;", "getProperties", "()Lcom/urbanairship/android/layout/model/ModelProperties;", "viewId", "getViewId", "()I", "getViewInfo", "()Lcom/urbanairship/android/layout/info/View;", "Lcom/urbanairship/android/layout/info/View;", "viewJob", "Lkotlinx/coroutines/CompletableJob;", "viewScope", "getViewScope$urbanairship_layout_release", "broadcast", "Lkotlinx/coroutines/Job;", "event", "Lcom/urbanairship/android/layout/environment/LayoutEvent;", "contentDescription", "", "context", "Landroid/content/Context;", "createView", "viewEnvironment", "Lcom/urbanairship/android/layout/environment/ViewEnvironment;", "itemProperties", "Lcom/urbanairship/android/layout/model/ItemProperties;", "(Landroid/content/Context;Lcom/urbanairship/android/layout/environment/ViewEnvironment;Lcom/urbanairship/android/layout/model/ItemProperties;)Landroid/view/View;", "handleViewEvent", "", ThomasState.TYPE, "Lcom/urbanairship/android/layout/property/EventHandler$Type;", "value", "mapEnableBehavior", PreferenceCenterPayload.KEY_FORM, "Lcom/urbanairship/android/layout/environment/State$Form;", "pager", "Lcom/urbanairship/android/layout/environment/State$Pager;", "onCreateView", "onFormInputDisplayed", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isDisplayed", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;)V", "onViewAttached", "view", "onViewAttached$urbanairship_layout_release", "(Landroid/view/View;)V", "onViewCreated", "onViewDetached", "onViewDetached$urbanairship_layout_release", "registerChannels", "channels", "", "Lcom/urbanairship/android/layout/info/ThomasChannelRegistration;", "report", "Lcom/urbanairship/android/layout/event/ReportingEvent;", "runActions", "actions", "", "Lcom/urbanairship/json/JsonValue;", "state", "Lcom/urbanairship/android/layout/reporting/LayoutData;", "runStateActions", "Lcom/urbanairship/android/layout/property/StateAction;", "formValue", "setupStateListeners", "setupViewListeners", "updateAttributes", "attributes", "Lcom/urbanairship/android/layout/reporting/AttributeName;", "Lcom/urbanairship/android/layout/property/AttributeValue;", "updateBackground", "Lcom/urbanairship/android/layout/environment/ThomasState;", "updateVisibility", "Lcom/urbanairship/json/JsonSerializable;", "wireValidationActions", "identifier", "thomasForm", "Lcom/urbanairship/android/layout/environment/ThomasForm;", "initialValue", "valueUpdates", "Lkotlinx/coroutines/flow/Flow;", "validatable", "Lcom/urbanairship/android/layout/info/Validatable;", "(Ljava/lang/String;Lcom/urbanairship/android/layout/environment/ThomasForm;Ljava/lang/Object;Lkotlinx/coroutines/flow/Flow;Lcom/urbanairship/android/layout/info/Validatable;)V", "Companion", "Listener", "ValidationAction", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseModel.kt\ncom/urbanairship/android/layout/model/BaseModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,425:1\n1855#2,2:426\n1549#2:428\n1620#2,3:429\n1726#2,3:432\n*S KotlinDebug\n*F\n+ 1 BaseModel.kt\ncom/urbanairship/android/layout/model/BaseModel\n*L\n238#1:426,2\n292#1:428\n292#1:429,3\n344#1:432,3\n*E\n"})
public abstract class BaseModel<T extends View, I extends com.urbanairship.android.layout.info.View, L extends Listener> {
    private static final Companion Companion = new Companion(null);
    private Background background;
    private final ModelEnvironment environment;
    private boolean isShrinkable;
    private final LayoutState layoutState;
    private Listener listener;
    private final CoroutineScope modelScope;
    private final Provider platformProvider;
    private final ModelProperties properties;
    private final int viewId;
    private final com.urbanairship.android.layout.info.View viewInfo;
    private final CompletableJob viewJob;
    private final CoroutineScope viewScope;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/android/layout/model/BaseModel$ValidationAction;", "", "(Ljava/lang/String;I)V", "EDIT", "VALID", "ERROR", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum ValidationAction {
        EDIT,
        VALID,
        ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ValidationAction> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ThomasFormStatus.values().length];
            try {
                iArr[ThomasFormStatus.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThomasFormStatus.VALID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThomasFormStatus.PENDING_VALIDATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ThomasFormStatus.VALIDATING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ThomasFormStatus.INVALID.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ThomasFormStatus.SUBMITTED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FormValidationMode.values().length];
            try {
                iArr2[FormValidationMode.ON_DEMAND.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[FormValidationMode.IMMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[EnableBehaviorType.values().length];
            try {
                iArr3[EnableBehaviorType.FORM_VALIDATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[EnableBehaviorType.FORM_SUBMISSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[EnableBehaviorType.PAGER_NEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[EnableBehaviorType.PAGER_PREVIOUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    @NotNull
    protected abstract T onCreateView(@NotNull Context context, @NotNull ViewEnvironment viewEnvironment, @Nullable ItemProperties itemProperties);

    @VisibleForTesting(otherwise = 4)
    public void onViewAttached$urbanairship_layout_release(@NotNull T view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    protected void onViewCreated(@NotNull T view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @VisibleForTesting(otherwise = 4)
    public void onViewDetached$urbanairship_layout_release(@NotNull T view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public BaseModel(@NotNull I viewInfo, @NotNull ModelEnvironment environment, @NotNull ModelProperties properties, @NotNull Provider<Integer> platformProvider) {
        Intrinsics.checkNotNullParameter(viewInfo, "viewInfo");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        this.viewInfo = viewInfo;
        this.environment = environment;
        this.properties = properties;
        this.platformProvider = platformProvider;
        this.viewId = android.view.View.generateViewId();
        this.modelScope = environment.getModelScope();
        CoroutineContext coroutineContextSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        this.viewJob = coroutineContextSupervisorJob$default;
        this.viewScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(coroutineContextSupervisorJob$default));
        this.layoutState = environment.getLayoutState();
    }

    @NotNull
    public final I getViewInfo() {
        return (I) this.viewInfo;
    }

    @NotNull
    protected final ModelEnvironment getEnvironment() {
        return this.environment;
    }

    @NotNull
    protected final ModelProperties getProperties() {
        return this.properties;
    }

    public /* synthetic */ BaseModel(com.urbanairship.android.layout.info.View view, ModelEnvironment modelEnvironment, ModelProperties modelProperties, Provider provider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, modelEnvironment, modelProperties, (i & 8) != 0 ? new Provider() { // from class: com.urbanairship.android.layout.model.BaseModel$$ExternalSyntheticLambda0
            public final Object get() {
                return Integer.valueOf(BaseModel._init_$lambda$0());
            }
        } : provider);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$0() {
        return UAirship.shared().getPlatformType();
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u001a\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\fH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/urbanairship/android/layout/model/BaseModel$Listener;", "", "onStateUpdated", "", "state", "Lcom/urbanairship/android/layout/environment/ThomasState;", "setBackground", "old", "Lcom/urbanairship/android/layout/model/Background;", "new", "setEnabled", "enabled", "", "setVisibility", "visible", "urbanairship-layout_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface Listener {
        default void onStateUpdated(@NotNull ThomasState state) {
            Intrinsics.checkNotNullParameter(state, "state");
        }

        void setBackground(@Nullable Background old, @NotNull Background background);

        void setEnabled(boolean enabled);

        void setVisibility(boolean visible);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            @Deprecated
            public static void onStateUpdated(@NotNull Listener listener, @NotNull ThomasState state) {
                Intrinsics.checkNotNullParameter(state, "state");
                Listener.super.onStateUpdated(state);
            }
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getListener$urbanairship_layout_release */
    public L getListener() {
        return (L) this.listener;
    }

    public void setListener$urbanairship_layout_release(@Nullable L l) {
        this.listener = l;
    }

    public final int getViewId() {
        return this.viewId;
    }

    /* JADX INFO: renamed from: isShrinkable$urbanairship_layout_release, reason: from getter */
    public boolean getIsShrinkable() {
        return this.isShrinkable;
    }

    public void setShrinkable$urbanairship_layout_release(boolean z) {
        this.isShrinkable = z;
    }

    @NotNull
    public final T createView(@NotNull Context context, @NotNull ViewEnvironment viewEnvironment, @Nullable ItemProperties itemProperties) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewEnvironment, "viewEnvironment");
        this.background = null;
        final T t = (T) onCreateView(context, viewEnvironment, itemProperties);
        onViewCreated(t);
        updateBackground$default(this, null, 1, null);
        t.addOnAttachStateChangeListener(new android.view.View.OnAttachStateChangeListener() { // from class: com.urbanairship.android.layout.model.BaseModel.createView.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@NotNull android.view.View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseModel.this.setupViewListeners(t);
                BaseModel.this.onViewAttached$urbanairship_layout_release(t);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@NotNull android.view.View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                BaseModel.this.onViewDetached$urbanairship_layout_release(t);
                JobKt.cancelChildren$default(BaseModel.this.viewJob, (CancellationException) null, 1, (Object) null);
            }
        });
        List<EnableBehaviorType> enableBehaviors = this.viewInfo.getEnableBehaviors();
        if (enableBehaviors != null && (!enableBehaviors.isEmpty())) {
            BuildersKt.launch$default(this.modelScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        }
        if (this.viewInfo.getStateTriggers() != null) {
            setupStateListeners();
        }
        return t;
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$createView$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<State.Pager> stateFlowFlowOf;
            StateFlow<State.Form> stateFlowFlowOf2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedState<State.Pager> pager = BaseModel.this.getLayoutState().getPager();
                if (pager == null || (stateFlowFlowOf = pager.getChanges()) == null) {
                    stateFlowFlowOf = FlowKt.flowOf((Object) null);
                }
                ThomasForm thomasForm = BaseModel.this.getLayoutState().getThomasForm();
                if (thomasForm == null || (stateFlowFlowOf2 = thomasForm.getFormUpdates()) == null) {
                    stateFlowFlowOf2 = FlowKt.flowOf((Object) null);
                }
                Flow flowCombine = FlowKt.combine(stateFlowFlowOf, stateFlowFlowOf2, new AnonymousClass1(BaseModel.this, null));
                final BaseModel baseModel = BaseModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.createView.2.2
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Boolean) obj2).booleanValue(), continuation);
                    }

                    public final Object emit(boolean z, Continuation continuation) {
                        Listener listener$urbanairship_layout_release = baseModel.getListener();
                        if (listener$urbanairship_layout_release != null) {
                            listener$urbanairship_layout_release.setEnabled(z);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowCombine.collect(flowCollector, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$createView$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;
            final /* synthetic */ BaseModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(BaseModel baseModel, Continuation continuation) {
                super(3, continuation);
                this.this$0 = baseModel;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(State.Pager pager, State.Form form, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = pager;
                anonymousClass1.L$1 = form;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    State.Pager pager = (State.Pager) this.L$0;
                    return Boxing.boxBoolean(this.this$0.mapEnableBehavior((State.Form) this.L$1, pager));
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    protected final void onFormInputDisplayed(@NotNull Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.viewInfo.getType().isFormInput()) {
            BuildersKt.launch$default(this.modelScope, (CoroutineContext) null, (CoroutineStart) null, new C04621(block, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$onFormInputDisplayed$1, reason: invalid class name and case insensitive filesystem */
    static final class C04621 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function2 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04621(Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$block = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04621(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow<State.Pager> changes;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    throw new KotlinNothingValueException();
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            SharedState<State.Pager> pager = BaseModel.this.getLayoutState().getPager();
            if (pager == null || (changes = pager.getChanges()) == null) {
                Function2 function2 = this.$block;
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.label = 2;
                if (function2.invoke(boolBoxBoolean, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            final BaseModel baseModel = BaseModel.this;
            final Function2 function3 = this.$block;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.onFormInputDisplayed.1.1
                public final Object emit(State.Pager pager2, Continuation continuation) {
                    String str = pager2.getPageIds().get(pager2.getPageIndex());
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    boolean z = booleanRef2.element;
                    booleanRef2.element = Intrinsics.areEqual(str, baseModel.getProperties().getPagerPageId());
                    boolean z2 = booleanRef.element;
                    if (z != z2) {
                        Object objInvoke = function3.invoke(Boxing.boxBoolean(z2), continuation);
                        return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (changes.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$setupViewListeners$1, reason: invalid class name and case insensitive filesystem */
    static final class C04641 extends SuspendLambda implements Function2 {
        final /* synthetic */ android.view.View $view;
        int label;
        final /* synthetic */ BaseModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04641(android.view.View view, BaseModel baseModel, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.this$0 = baseModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04641(this.$view, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDebouncedClicks$default = ViewExtensionsKt.debouncedClicks$default(this.$view, 0L, 1, null);
                final BaseModel baseModel = this.this$0;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.setupViewListeners.1.1
                    public final Object emit(Unit unit, Continuation continuation) {
                        BaseModel.handleViewEvent$default(baseModel, EventHandler.Type.TAP, null, 2, null);
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDebouncedClicks$default.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupViewListeners(android.view.View view) {
        if (EventHandlerKt.hasTapHandler(this.viewInfo.getEventHandlers()) && !(view instanceof TappableView) && !(view instanceof CheckableView)) {
            BuildersKt.launch$default(this.viewScope, (CoroutineContext) null, (CoroutineStart) null, new C04641(view, this, null), 3, (Object) null);
        }
        BuildersKt.launch$default(this.viewScope, (CoroutineContext) null, (CoroutineStart) null, new C04652(null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$setupViewListeners$2, reason: invalid class name and case insensitive filesystem */
    static final class C04652 extends SuspendLambda implements Function2 {
        int label;

        C04652(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04652(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04652) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ThomasState> thomasState = BaseModel.this.getLayoutState().getThomasState();
                final BaseModel baseModel = BaseModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.setupViewListeners.2.1
                    public final Object emit(ThomasState thomasState2, Continuation continuation) {
                        baseModel.updateBackground(thomasState2);
                        baseModel.updateVisibility(thomasState2);
                        Listener listener$urbanairship_layout_release = baseModel.getListener();
                        if (listener$urbanairship_layout_release != null) {
                            listener$urbanairship_layout_release.onStateUpdated(thomasState2);
                        }
                        baseModel.broadcast(new LayoutEvent.StateUpdate(thomasState2));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (thomasState.collect(flowCollector, this) == coroutine_suspended) {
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
    }

    private final void setupStateListeners() {
        List<ThomasStateTrigger> stateTriggers = this.viewInfo.getStateTriggers();
        if (stateTriggers == null || stateTriggers.isEmpty()) {
            return;
        }
        BuildersKt.launch$default(this.modelScope, (CoroutineContext) null, (CoroutineStart) null, new C04631(stateTriggers, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$setupStateListeners$1, reason: invalid class name and case insensitive filesystem */
    static final class C04631 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $triggers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04631(List list, Continuation continuation) {
            super(2, continuation);
            this.$triggers = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04631(this.$triggers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final LinkedHashSet linkedHashSet = new LinkedHashSet();
                StateFlow<ThomasState> thomasState = BaseModel.this.getLayoutState().getThomasState();
                final List list = this.$triggers;
                final BaseModel baseModel = BaseModel.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.setupStateListeners.1.1
                    public final Object emit(ThomasState thomasState2, Continuation continuation) {
                        JsonPredicate resetWhenStateMatches;
                        List<ThomasStateTrigger> list2 = list;
                        Set set = linkedHashSet;
                        BaseModel baseModel2 = baseModel;
                        for (ThomasStateTrigger thomasStateTrigger : list2) {
                            if (set.contains(thomasStateTrigger.getId()) && (resetWhenStateMatches = thomasStateTrigger.getResetWhenStateMatches()) != null && resetWhenStateMatches.apply((JsonSerializable) thomasState2)) {
                                set.remove(thomasStateTrigger.getId());
                            }
                            if (!set.contains(thomasStateTrigger.getId()) && thomasStateTrigger.getTriggerWhenStateMatches().apply((JsonSerializable) thomasState2)) {
                                set.add(thomasStateTrigger.getId());
                                BaseModel.runStateActions$default(baseModel2, thomasStateTrigger.getOnTrigger().getStateActions(), null, 2, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (thomasState.collect(flowCollector, this) == coroutine_suspended) {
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
    }

    @Nullable
    public String contentDescription(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        com.urbanairship.android.layout.info.View view = this.viewInfo;
        if (view instanceof Accessible) {
            return ContextExtensionsKt.resolveContentDescription(context, ((Accessible) view).getContentDescription(), ((Accessible) this.viewInfo).getLocalizedContentDescription());
        }
        return null;
    }

    @NotNull
    protected final CoroutineScope getModelScope() {
        return this.modelScope;
    }

    @NotNull
    /* JADX INFO: renamed from: getViewScope$urbanairship_layout_release, reason: from getter */
    public final CoroutineScope getViewScope() {
        return this.viewScope;
    }

    @NotNull
    protected final LayoutState getLayoutState() {
        return this.layoutState;
    }

    protected final void report(@NotNull ReportingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.environment.getReporter().report(event);
    }

    public static /* synthetic */ void runActions$default(BaseModel baseModel, Map map, LayoutData layoutData, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runActions");
        }
        if ((i & 2) != 0) {
            layoutData = LayoutState.reportingContext$default(baseModel.layoutState, null, null, null, 7, null);
        }
        baseModel.runActions(map, layoutData);
    }

    protected final void runActions(@Nullable Map<String, ? extends JsonValue> actions, @NotNull LayoutData state) {
        JsonMap map;
        JsonValue jsonValue;
        JsonMap map2;
        Intrinsics.checkNotNullParameter(state, "state");
        String strAsString = PlatformUtils.asString(((Number) this.platformProvider.get()).intValue());
        Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
        if (actions == null) {
            actions = MapsKt.emptyMap();
        }
        Map<String, ? extends JsonValue> mutableMap = MapsKt.toMutableMap(actions);
        JsonValue jsonValue2 = (JsonValue) mutableMap.remove("platform_action_overrides");
        if (jsonValue2 != null && (map = jsonValue2.getMap()) != null && (jsonValue = map.get(strAsString)) != null && (map2 = jsonValue.getMap()) != null) {
            for (Map.Entry<String, JsonValue> entry : map2) {
                String key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                JsonValue value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                mutableMap.put(key, value);
            }
        }
        this.environment.getActionsRunner().run(mutableMap, state);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$broadcast$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LayoutEvent $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(LayoutEvent layoutEvent, Continuation continuation) {
            super(2, continuation);
            this.$event = layoutEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$event, continuation);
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
                LayoutEventHandler eventHandler = BaseModel.this.getEnvironment().getEventHandler();
                LayoutEvent layoutEvent = this.$event;
                this.label = 1;
                if (eventHandler.broadcast(layoutEvent, this) == coroutine_suspended) {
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

    @NotNull
    protected final Job broadcast(@NotNull LayoutEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return BuildersKt.launch$default(this.modelScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(event, null), 3, (Object) null);
    }

    protected final void registerChannels(@NotNull List<? extends ThomasChannelRegistration> channels) {
        Intrinsics.checkNotNullParameter(channels, "channels");
        this.environment.getChannelRegistrar().register(channels);
    }

    protected final void updateAttributes(@NotNull Map<AttributeName, ? extends JsonValue> attributes) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.environment.getAttributeHandler().update(attributes);
    }

    static /* synthetic */ void updateBackground$default(BaseModel baseModel, ThomasState thomasState, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateBackground");
        }
        if ((i & 1) != 0) {
            thomasState = null;
        }
        baseModel.updateBackground(thomasState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBackground(ThomasState state) {
        Background background;
        if (state != null) {
            CommonViewOverrides commonViewOverrides = this.viewInfo.getCommonViewOverrides();
            Color color = (Color) state.resolveOptional(commonViewOverrides != null ? commonViewOverrides.getBackgroundColor() : null, this.viewInfo.getBackgroundColor());
            CommonViewOverrides commonViewOverrides2 = this.viewInfo.getCommonViewOverrides();
            background = new Background(color, (Border) state.resolveOptional(commonViewOverrides2 != null ? commonViewOverrides2.getBorder() : null, this.viewInfo.getBorder()));
        } else {
            background = new Background(this.viewInfo.getBackgroundColor(), this.viewInfo.getBorder());
        }
        if (Intrinsics.areEqual(background, this.background)) {
            return;
        }
        Listener listener$urbanairship_layout_release = getListener();
        if (listener$urbanairship_layout_release != null) {
            listener$urbanairship_layout_release.setBackground(this.background, background);
        }
        this.background = background;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateVisibility(JsonSerializable state) {
        boolean z;
        VisibilityInfo visibility = this.viewInfo.getVisibility();
        if (visibility == null) {
            return;
        }
        if (visibility.getInvertWhenStateMatcher().apply(state)) {
            z = !visibility.getDefault();
        } else {
            z = visibility.getDefault();
        }
        Listener listener$urbanairship_layout_release = getListener();
        if (listener$urbanairship_layout_release != null) {
            listener$urbanairship_layout_release.setVisibility(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean mapEnableBehavior(State.Form form, State.Pager pager) {
        List<EnableBehaviorType> enableBehaviors = this.viewInfo.getEnableBehaviors();
        boolean hasNext = true;
        if (enableBehaviors == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enableBehaviors, 10));
        Iterator<T> it = enableBehaviors.iterator();
        while (true) {
            hasNext = false;
            if (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$2[((EnableBehaviorType) it.next()).ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                throw new NoWhenBranchMatchedException();
                            }
                            if ((pager == null || !pager.isScrollDisabled()) && pager != null) {
                                hasNext = pager.getHasPrevious();
                            }
                        } else if ((pager == null || !pager.isScrollDisabled()) && pager != null) {
                            hasNext = pager.getHasNext();
                        }
                    } else if (form != null && !form.getStatus().isSubmitted()) {
                    }
                } else if (form == null) {
                    continue;
                } else {
                    int i2 = WhenMappings.$EnumSwitchMapping$1[form.getValidationMode().ordinal()];
                    if (i2 == 1) {
                        switch (WhenMappings.$EnumSwitchMapping$0[form.getStatus().ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                                break;
                            case 4:
                            case 5:
                            case 6:
                                continue;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[form.getStatus().ordinal()]) {
                            case 1:
                            case 2:
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                continue;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                    }
                }
                arrayList.add(Boolean.valueOf(hasNext));
            } else {
                if (arrayList.isEmpty()) {
                    return true;
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!((Boolean) it2.next()).booleanValue()) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static /* synthetic */ void handleViewEvent$default(BaseModel baseModel, EventHandler.Type type, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleViewEvent");
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        baseModel.handleViewEvent(type, obj);
    }

    public final void handleViewEvent(@NotNull EventHandler.Type type, @Nullable Object value) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<EventHandler> eventHandlers = this.viewInfo.getEventHandlers();
        if (eventHandlers == null) {
            eventHandlers = CollectionsKt.emptyList();
        }
        for (EventHandler eventHandler : eventHandlers) {
            if (eventHandler.getType() == type) {
                runStateActions(eventHandler.getActions(), value);
            }
        }
    }

    public static /* synthetic */ void runStateActions$default(BaseModel baseModel, List list, Object obj, int i, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: runStateActions");
        }
        if ((i & 2) != 0) {
            obj = null;
        }
        baseModel.runStateActions(list, obj);
    }

    public final void runStateActions(@Nullable List<? extends StateAction> actions, @Nullable Object formValue) {
        this.layoutState.processStateActions(actions, formValue);
    }

    protected final <T> void wireValidationActions(@NotNull String identifier, @NotNull ThomasForm thomasForm, @Nullable T initialValue, @NotNull Flow<? extends T> valueUpdates, @NotNull Validatable validatable) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        Intrinsics.checkNotNullParameter(thomasForm, "thomasForm");
        Intrinsics.checkNotNullParameter(valueUpdates, "valueUpdates");
        Intrinsics.checkNotNullParameter(validatable, "validatable");
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        BuildersKt.launch$default(this.modelScope, (CoroutineContext) null, (CoroutineStart) null, new C04661(thomasForm, valueUpdates, StateFlowKt.MutableStateFlow(initialValue), MutableStateFlow, identifier, validatable, this, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1, reason: invalid class name and case insensitive filesystem */
    static final class C04661 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $identifier;
        final /* synthetic */ MutableStateFlow $isInitialValue;
        final /* synthetic */ MutableStateFlow $lastSelected;
        final /* synthetic */ ThomasForm $thomasForm;
        final /* synthetic */ Validatable $validatable;
        final /* synthetic */ Flow $valueUpdates;
        int label;
        final /* synthetic */ BaseModel this$0;

        /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$WhenMappings */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ValidationAction.values().length];
                try {
                    iArr[ValidationAction.EDIT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ValidationAction.VALID.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ValidationAction.ERROR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04661(ThomasForm thomasForm, Flow flow, MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, String str, Validatable validatable, BaseModel baseModel, Continuation continuation) {
            super(2, continuation);
            this.$thomasForm = thomasForm;
            this.$valueUpdates = flow;
            this.$lastSelected = mutableStateFlow;
            this.$isInitialValue = mutableStateFlow2;
            this.$identifier = str;
            this.$validatable = validatable;
            this.this$0 = baseModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C04661(this.$thomasForm, this.$valueUpdates, this.$lastSelected, this.$isInitialValue, this.$identifier, this.$validatable, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$1, reason: invalid class name and collision with other inner class name */
        static final class C00081 extends SuspendLambda implements Function3 {
            final /* synthetic */ String $identifier;
            final /* synthetic */ MutableStateFlow $isInitialValue;
            final /* synthetic */ MutableStateFlow $lastSelected;
            final /* synthetic */ ThomasForm $thomasForm;
            /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            int label;

            /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$1$WhenMappings */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[ThomasFormStatus.values().length];
                    try {
                        iArr[ThomasFormStatus.VALID.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[ThomasFormStatus.INVALID.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[ThomasFormStatus.ERROR.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00081(MutableStateFlow mutableStateFlow, MutableStateFlow mutableStateFlow2, ThomasForm thomasForm, String str, Continuation continuation) {
                super(3, continuation);
                this.$lastSelected = mutableStateFlow;
                this.$isInitialValue = mutableStateFlow2;
                this.$thomasForm = thomasForm;
                this.$identifier = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(ThomasFormStatus thomasFormStatus, Object obj, Continuation continuation) {
                C00081 c00081 = new C00081(this.$lastSelected, this.$isInitialValue, this.$thomasForm, this.$identifier, continuation);
                c00081.L$0 = thomasFormStatus;
                c00081.L$1 = obj;
                return c00081.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object value;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ThomasFormStatus thomasFormStatus = (ThomasFormStatus) this.L$0;
                Object obj2 = this.L$1;
                boolean z = false;
                if (!Intrinsics.areEqual(this.$lastSelected.getValue(), obj2)) {
                    MutableStateFlow mutableStateFlow = this.$lastSelected;
                    while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), obj2)) {
                    }
                    MutableStateFlow mutableStateFlow2 = this.$isInitialValue;
                    do {
                        value = mutableStateFlow2.getValue();
                        ((Boolean) value).booleanValue();
                    } while (!mutableStateFlow2.compareAndSet(value, Boxing.boxBoolean(false)));
                    z = true;
                }
                int i = WhenMappings.$EnumSwitchMapping$0[thomasFormStatus.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    if (z) {
                        return ValidationAction.EDIT;
                    }
                    return null;
                }
                ThomasFormFieldStatus<?> thomasFormFieldStatusLastProcessedStatus = this.$thomasForm.lastProcessedStatus(this.$identifier);
                if (thomasFormFieldStatusLastProcessedStatus instanceof ThomasFormFieldStatus.Invalid) {
                    if (this.$thomasForm.getValidationMode() == FormValidationMode.ON_DEMAND || !((Boolean) this.$isInitialValue.getValue()).booleanValue()) {
                        return ValidationAction.ERROR;
                    }
                    return null;
                }
                if (thomasFormFieldStatusLastProcessedStatus instanceof ThomasFormFieldStatus.Valid) {
                    return ValidationAction.VALID;
                }
                if (thomasFormFieldStatusLastProcessedStatus instanceof ThomasFormFieldStatus.Pending) {
                    return ValidationAction.EDIT;
                }
                return null;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(this.$thomasForm.getStatus(), this.$valueUpdates, new C00081(this.$lastSelected, this.$isInitialValue, this.$thomasForm, this.$identifier, null)));
                final Validatable validatable = this.$validatable;
                Flow<com.urbanairship.android.layout.info.ValidationAction> flow = new Flow<com.urbanairship.android.layout.info.ValidationAction>() { // from class: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$invokeSuspend$$inlined$mapNotNull$1

                    /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$mapNotNull$$inlined$unsafeTransform$1$2"}, k = 3, mv = {1, 9, 0}, xi = 48)
                    @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BaseModel.kt\ncom/urbanairship/android/layout/model/BaseModel$wireValidationActions$1\n*L\n1#1,218:1\n57#2:219\n58#2:225\n404#3,5:220\n*E\n"})
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;
                        final /* synthetic */ Validatable $validatable$inlined;

                        /* JADX INFO: renamed from: com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                        @DebugMetadata(c = "com.urbanairship.android.layout.model.BaseModel$wireValidationActions$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "BaseModel.kt", i = {}, l = {225}, m = "emit", n = {}, s = {})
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

                        public AnonymousClass2(FlowCollector flowCollector, Validatable validatable) {
                            this.$this_unsafeFlow = flowCollector;
                            this.$validatable$inlined = validatable;
                        }

                        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                        @Nullable
                        public final Object emit(Object obj, @NotNull Continuation continuation) {
                            AnonymousClass1 anonymousClass1;
                            ValidationAction onEdit;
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
                                BaseModel.ValidationAction validationAction = (BaseModel.ValidationAction) obj;
                                int i3 = validationAction == null ? -1 : BaseModel.C04661.WhenMappings.$EnumSwitchMapping$0[validationAction.ordinal()];
                                if (i3 == -1) {
                                    onEdit = null;
                                } else if (i3 == 1) {
                                    onEdit = this.$validatable$inlined.getOnEdit();
                                } else if (i3 == 2) {
                                    onEdit = this.$validatable$inlined.getOnValid();
                                } else if (i3 == 3) {
                                    onEdit = this.$validatable$inlined.getOnError();
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (onEdit != null) {
                                    anonymousClass1.label = 1;
                                    if (flowCollector.emit(onEdit, anonymousClass1) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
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
                        Object objCollect = flowDistinctUntilChanged.collect(new AnonymousClass2(flowCollector, validatable), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                final BaseModel baseModel = this.this$0;
                final MutableStateFlow mutableStateFlow = this.$lastSelected;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.urbanairship.android.layout.model.BaseModel.wireValidationActions.1.3
                    public final Object emit(com.urbanairship.android.layout.info.ValidationAction validationAction, Continuation continuation) {
                        baseModel.runStateActions(validationAction.getActions(), mutableStateFlow.getValue());
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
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

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
