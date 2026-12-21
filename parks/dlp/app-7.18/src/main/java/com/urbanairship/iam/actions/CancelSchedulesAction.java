package com.urbanairship.iam.actions;

import com.urbanairship.actions.Action;
import com.urbanairship.actions.ActionArguments;
import com.urbanairship.actions.ActionResult;
import com.urbanairship.automation.AutomationSchedule;
import com.urbanairship.automation.InAppAutomation;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0002\f\rB\u0017\b\u0007\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/urbanairship/iam/actions/CancelSchedulesAction;", "Lcom/urbanairship/actions/Action;", "automationGetter", "Lkotlin/Function0;", "Lcom/urbanairship/automation/InAppAutomation;", "(Lkotlin/jvm/functions/Function0;)V", "acceptsArguments", "", "arguments", "Lcom/urbanairship/actions/ActionArguments;", "perform", "Lcom/urbanairship/actions/ActionResult;", "Arguments", "Companion", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CancelSchedulesAction extends Action {
    private final Function0 automationGetter;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final List DEFAULT_NAMES = CollectionsKt.listOf(new String[]{"cancel_scheduled_actions", "^csa"});
    private static final String GROUPS = "groups";
    private static final String IDS = "ids";
    private static final String ALL = "all";

    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public CancelSchedulesAction() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @NotNull
    public static final String getALL() {
        return INSTANCE.getALL();
    }

    @NotNull
    public static final List<String> getDEFAULT_NAMES() {
        return INSTANCE.getDEFAULT_NAMES();
    }

    @NotNull
    public static final String getGROUPS() {
        return INSTANCE.getGROUPS();
    }

    @NotNull
    public static final String getIDS() {
        return INSTANCE.getIDS();
    }

    public /* synthetic */ CancelSchedulesAction(Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Function0() { // from class: com.urbanairship.iam.actions.CancelSchedulesAction.1
            @Override // kotlin.jvm.functions.Function0
            public final InAppAutomation invoke() {
                return InAppAutomation.INSTANCE.shared();
            }
        } : function0);
    }

    @JvmOverloads
    public CancelSchedulesAction(@NotNull Function0<InAppAutomation> automationGetter) {
        Intrinsics.checkNotNullParameter(automationGetter, "automationGetter");
        this.automationGetter = automationGetter;
    }

    public boolean acceptsArguments(@NotNull ActionArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        int situation = arguments.getSituation();
        return situation == 0 || situation == 1 || situation == 3 || situation == 6;
    }

    @NotNull
    public ActionResult perform(@NotNull ActionArguments arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Arguments.Companion companion = Arguments.Companion;
        JsonValue jsonValue = arguments.getValue().toJsonValue();
        Intrinsics.checkNotNullExpressionValue(jsonValue, "toJsonValue(...)");
        BuildersKt.runBlocking$default((CoroutineContext) null, new C06641(companion.fromJson(jsonValue), (InAppAutomation) this.automationGetter.invoke(), null), 1, (Object) null);
        ActionResult actionResultNewEmptyResult = ActionResult.newEmptyResult();
        Intrinsics.checkNotNullExpressionValue(actionResultNewEmptyResult, "newEmptyResult(...)");
        return actionResultNewEmptyResult;
    }

    /* JADX INFO: renamed from: com.urbanairship.iam.actions.CancelSchedulesAction$perform$1, reason: invalid class name and case insensitive filesystem */
    static final class C06641 extends SuspendLambda implements Function2 {
        final /* synthetic */ Arguments $args;
        final /* synthetic */ InAppAutomation $automation;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06641(Arguments arguments, InAppAutomation inAppAutomation, Continuation continuation) {
            super(2, continuation);
            this.$args = arguments;
            this.$automation = inAppAutomation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C06641(this.$args, this.$automation, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C06641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005f  */
        /* JADX WARN: Code duplicated, block: B:35:0x0071 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:37:? A[LOOP:0: B:22:0x0059->B:37:?, LOOP_END, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InAppAutomation inAppAutomation;
            Iterator it;
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                if (i == 2) {
                    it = (Iterator) this.L$1;
                    inAppAutomation = (InAppAutomation) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    while (it.hasNext()) {
                        str = (String) it.next();
                        this.L$0 = inAppAutomation;
                        this.L$1 = it;
                        this.label = 2;
                        if (inAppAutomation.cancelSchedules(str, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.$args.getCancelAll()) {
                InAppAutomation inAppAutomation2 = this.$automation;
                AutomationSchedule.ScheduleType scheduleType = AutomationSchedule.ScheduleType.ACTIONS;
                this.label = 1;
                if (inAppAutomation2.cancelSchedulesWith$urbanairship_automation_release(scheduleType, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            List groups = this.$args.getGroups();
            if (groups != null) {
                inAppAutomation = this.$automation;
                it = groups.iterator();
                while (it.hasNext()) {
                    str = (String) it.next();
                    this.L$0 = inAppAutomation;
                    this.L$1 = it;
                    this.label = 2;
                    if (inAppAutomation.cancelSchedules(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
            List<String> scheduleIDs = this.$args.getScheduleIDs();
            if (scheduleIDs != null) {
                InAppAutomation inAppAutomation3 = this.$automation;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                if (inAppAutomation3.cancelSchedules(scheduleIDs, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0002\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\u0007R\u001c\u0010\u0010\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0002\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/urbanairship/iam/actions/CancelSchedulesAction$Companion;", "", "()V", "ALL", "", "getALL$annotations", "getALL", "()Ljava/lang/String;", "DEFAULT_NAMES", "", "getDEFAULT_NAMES$annotations", "getDEFAULT_NAMES", "()Ljava/util/List;", "GROUPS", "getGROUPS$annotations", "getGROUPS", "IDS", "getIDS$annotations", "getIDS", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static /* synthetic */ void getALL$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getDEFAULT_NAMES$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getGROUPS$annotations() {
        }

        @JvmStatic
        public static /* synthetic */ void getIDS$annotations() {
        }

        private Companion() {
        }

        @NotNull
        public final List<String> getDEFAULT_NAMES() {
            return CancelSchedulesAction.DEFAULT_NAMES;
        }

        @NotNull
        public final String getGROUPS() {
            return CancelSchedulesAction.GROUPS;
        }

        @NotNull
        public final String getIDS() {
            return CancelSchedulesAction.IDS;
        }

        @NotNull
        public final String getALL() {
            return CancelSchedulesAction.ALL;
        }
    }

    private static final class Arguments {
        public static final Companion Companion = new Companion(null);
        private final boolean cancelAll;
        private final List groups;
        private final List scheduleIDs;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Arguments)) {
                return false;
            }
            Arguments arguments = (Arguments) obj;
            return this.cancelAll == arguments.cancelAll && Intrinsics.areEqual(this.scheduleIDs, arguments.scheduleIDs) && Intrinsics.areEqual(this.groups, arguments.groups);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.cancelAll) * 31;
            List list = this.scheduleIDs;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List list2 = this.groups;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            return "Arguments(cancelAll=" + this.cancelAll + ", scheduleIDs=" + this.scheduleIDs + ", groups=" + this.groups + ')';
        }

        public Arguments(boolean z, List list, List list2) {
            this.cancelAll = z;
            this.scheduleIDs = list;
            this.groups = list2;
        }

        public final boolean getCancelAll() {
            return this.cancelAll;
        }

        public final List getScheduleIDs() {
            return this.scheduleIDs;
        }

        public final List getGroups() {
            return this.groups;
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/iam/actions/CancelSchedulesAction$Arguments$Companion;", "", "()V", "fromJson", "Lcom/urbanairship/iam/actions/CancelSchedulesAction$Arguments;", "value", "Lcom/urbanairship/json/JsonValue;", "urbanairship-automation_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nCancelSchedulesAction.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CancelSchedulesAction.kt\ncom/urbanairship/iam/actions/CancelSchedulesAction$Arguments$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,122:1\n1#2:123\n1#2:134\n1603#3,9:124\n1855#3:133\n1856#3:135\n1612#3:136\n*S KotlinDebug\n*F\n+ 1 CancelSchedulesAction.kt\ncom/urbanairship/iam/actions/CancelSchedulesAction$Arguments$Companion\n*L\n101#1:134\n101#1:124,9\n101#1:133\n101#1:135\n101#1:136\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            private static final List fromJson$getSingleOrList(JsonValue jsonValue) {
                if (jsonValue.isString()) {
                    return CollectionsKt.listOf(jsonValue.getString(""));
                }
                JsonList jsonListOptList = jsonValue.optList();
                Intrinsics.checkNotNullExpressionValue(jsonListOptList, "optList(...)");
                ArrayList arrayList = new ArrayList();
                Iterator<JsonValue> it = jsonListOptList.iterator();
                while (it.hasNext()) {
                    String string = it.next().getString();
                    if (string != null) {
                        arrayList.add(string);
                    }
                }
                return arrayList;
            }

            @NotNull
            public final Arguments fromJson(@NotNull JsonValue value) throws IllegalArgumentException {
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(value, "value");
                String string = value.getString();
                if (string != null) {
                    String lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    zAreEqual = Intrinsics.areEqual(lowerCase, CancelSchedulesAction.INSTANCE.getALL());
                } else {
                    zAreEqual = false;
                }
                JsonMap jsonMapOptMap = value.optMap();
                Companion companion = CancelSchedulesAction.INSTANCE;
                JsonValue jsonValue = jsonMapOptMap.get(companion.getIDS());
                List listFromJson$getSingleOrList = jsonValue != null ? fromJson$getSingleOrList(jsonValue) : null;
                JsonValue jsonValue2 = value.optMap().get(companion.getGROUPS());
                List listFromJson$getSingleOrList2 = jsonValue2 != null ? fromJson$getSingleOrList(jsonValue2) : null;
                if (!zAreEqual && listFromJson$getSingleOrList == null && listFromJson$getSingleOrList2 == null) {
                    throw new IllegalArgumentException();
                }
                return new Arguments(zAreEqual, listFromJson$getSingleOrList, listFromJson$getSingleOrList2);
            }
        }
    }
}
