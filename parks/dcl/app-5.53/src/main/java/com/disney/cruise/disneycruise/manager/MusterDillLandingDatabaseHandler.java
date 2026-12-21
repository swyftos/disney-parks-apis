package com.disney.cruise.disneycruise.manager;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.db.dao.HomeScreenContentDao;
import com.disney.cruise.disneycruise.db.entities.CheckInFlow;
import com.disney.cruise.disneycruise.db.entities.MusterDatabase;
import com.disney.cruise.disneycruise.db.entities.MusterDrillFlow;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillFlowState;
import com.disney.cruise.disneycruise.feature.dmuster.MusterDrillStatus;
import com.disney.cruise.disneycruise.feature.dmuster.ex.MusterDrillExtensions;
import com.disney.cruise.disneycruise.mapper.MusterDrillLandingPageMapper;
import com.disney.cruise.disneycruise.mapper.MusterDrillLearnMoreMapper;
import com.go.disney.disneycruise.common.model.Analytics;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.onboard.model.GenericResponse;
import com.go.disney.disneycruise.onboard.model.MusterDrillLandingPageResponse;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import io.flutter.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MusterDillLandingDatabaseHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u000e\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u000e\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0013H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002H\u0094@¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010!\u001a\u00020 8\u0006X\u0086D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lcom/disney/cruise/disneycruise/manager/MusterDillLandingDatabaseHandler;", "Lcom/disney/cruise/disneycruise/manager/DatabaseHandler;", "", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "landingContent", "<init>", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;)V", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;", "checkInflow", "", "insertMusterDrillFlow", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow;)V", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "toModel", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$CheckInScreen;)Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$CheckInScreen;", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;", "Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$CheckInFlow$ScanSignScreen;)Lcom/disney/cruise/disneycruise/db/entities/CheckInFlow$ScanSign;", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;", "insertLanding", "(Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse$Landing;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/go/disney/disneycruise/onboard/model/GenericResponse;", "learnMoreContent", "insertLearnMore", "(Lcom/go/disney/disneycruise/onboard/model/GenericResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeRealTransaction", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/go/disney/disneycruise/onboard/model/MusterDrillLandingPageResponse;", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "dbRoom", "Lcom/disney/cruise/disneycruise/db/entities/MusterDatabase;", "", "DEFAULT_MUSTER_DRILL_DB_ID", "I", "getDEFAULT_MUSTER_DRILL_DB_ID", "()I", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nMusterDillLandingDatabaseHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MusterDillLandingDatabaseHandler.kt\ncom/disney/cruise/disneycruise/manager/MusterDillLandingDatabaseHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,256:1\n1#2:257\n1557#3:258\n1628#3,2:259\n1557#3:261\n1628#3,3:262\n1557#3:265\n1628#3,3:266\n1630#3:269\n1557#3:270\n1628#3,3:271\n*S KotlinDebug\n*F\n+ 1 MusterDillLandingDatabaseHandler.kt\ncom/disney/cruise/disneycruise/manager/MusterDillLandingDatabaseHandler\n*L\n120#1:258\n120#1:259,2\n123#1:261\n123#1:262,3\n130#1:265\n130#1:266,3\n120#1:269\n167#1:270\n167#1:271,3\n*E\n"})
public final class MusterDillLandingDatabaseHandler extends DatabaseHandler<Boolean> {
    private final int DEFAULT_MUSTER_DRILL_DB_ID;
    private MusterDatabase dbRoom;
    private final MusterDrillLandingPageResponse landingContent;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.manager.MusterDillLandingDatabaseHandler$executeRealTransaction$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusterDillLandingDatabaseHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.manager.MusterDillLandingDatabaseHandler", f = "MusterDillLandingDatabaseHandler.kt", i = {0, 0, 1, 1}, l = {Build.API_LEVELS.API_34, 40}, m = "executeRealTransaction", n = {"this", "success", "this", "success"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MusterDillLandingDatabaseHandler.this.executeRealTransaction(this);
        }
    }

    public MusterDillLandingDatabaseHandler(MusterDrillLandingPageResponse musterDrillLandingPageResponse) {
        super(false, null, 3, null);
        this.landingContent = musterDrillLandingPageResponse;
        this.DEFAULT_MUSTER_DRILL_DB_ID = 1;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.cruise.disneycruise.manager.DatabaseHandler
    protected Object executeRealTransaction(Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        MusterDillLandingDatabaseHandler musterDillLandingDatabaseHandler;
        Ref.BooleanRef booleanRef;
        MusterDillLandingDatabaseHandler musterDillLandingDatabaseHandler2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            MusterDatabase.Companion companion = MusterDatabase.INSTANCE;
            Context applicationContext = DclApplication.getInstance().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.dbRoom = companion.getInstance(applicationContext);
            MusterDrillLandingPageResponse musterDrillLandingPageResponse = this.landingContent;
            MusterDrillLandingPageResponse.Landing musterLanding = musterDrillLandingPageResponse != null ? musterDrillLandingPageResponse.getMusterLanding() : null;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = booleanRef2;
            anonymousClass1.label = 1;
            if (insertLanding(musterLanding, anonymousClass1) != coroutine_suspended) {
                musterDillLandingDatabaseHandler = this;
                booleanRef = booleanRef2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            booleanRef = (Ref.BooleanRef) anonymousClass1.L$1;
            musterDillLandingDatabaseHandler = (MusterDillLandingDatabaseHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            booleanRef = (Ref.BooleanRef) anonymousClass1.L$1;
            musterDillLandingDatabaseHandler2 = (MusterDillLandingDatabaseHandler) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        booleanRef.element = true;
        if (booleanRef.element) {
            booleanRef.element = false;
            MusterDrillLandingPageResponse musterDrillLandingPageResponse2 = musterDillLandingDatabaseHandler2.landingContent;
            musterDillLandingDatabaseHandler2.insertMusterDrillFlow(musterDrillLandingPageResponse2 != null ? musterDrillLandingPageResponse2.getCheckInFlow() : null);
            booleanRef.element = true;
        }
        return Boxing.boxBoolean(booleanRef.element);
        booleanRef.element = true;
        booleanRef.element = false;
        MusterDrillLandingPageResponse musterDrillLandingPageResponse3 = musterDillLandingDatabaseHandler.landingContent;
        GenericResponse musterDrillLearnMore = musterDrillLandingPageResponse3 != null ? musterDrillLandingPageResponse3.getMusterDrillLearnMore() : null;
        anonymousClass1.L$0 = musterDillLandingDatabaseHandler;
        anonymousClass1.L$1 = booleanRef;
        anonymousClass1.label = 2;
        if (musterDillLandingDatabaseHandler.insertLearnMore(musterDrillLearnMore, anonymousClass1) != coroutine_suspended) {
            musterDillLandingDatabaseHandler2 = musterDillLandingDatabaseHandler;
            booleanRef.element = true;
            if (booleanRef.element) {
                booleanRef.element = false;
                MusterDrillLandingPageResponse musterDrillLandingPageResponse4 = musterDillLandingDatabaseHandler2.landingContent;
                musterDillLandingDatabaseHandler2.insertMusterDrillFlow(musterDrillLandingPageResponse4 != null ? musterDrillLandingPageResponse4.getCheckInFlow() : null);
                booleanRef.element = true;
            }
            return Boxing.boxBoolean(booleanRef.element);
        }
        return coroutine_suspended;
    }

    private final void insertMusterDrillFlow(MusterDrillLandingPageResponse.CheckInFlow checkInflow) {
        MusterDatabase musterDatabase;
        MusterDrillStatus musterDrillStatus;
        MusterDrillFlowState musterDrillFlowState;
        CheckInFlow.MapScreen mapScreen;
        String str;
        CheckInFlow.DirectionScreen directionScreen;
        MusterDatabase musterDatabase2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String header;
        String header2;
        CheckInFlow.MapScreen.Buttons buttons;
        String str2 = "dbRoom";
        if (checkInflow == null) {
            MusterDatabase musterDatabase3 = this.dbRoom;
            if (musterDatabase3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
                musterDatabase = null;
            } else {
                musterDatabase = musterDatabase3;
            }
            musterDatabase.musterDrillFlowDao().insertMusterDrillContent(new MusterDrillFlow(this.DEFAULT_MUSTER_DRILL_DB_ID, ""));
            return;
        }
        String status = checkInflow.getStatus();
        if (status == null || (musterDrillStatus = MusterDrillExtensions.getMusterDrillStatus(status)) == null) {
            musterDrillStatus = MusterDrillStatus.INCOMPLETE_DEFAULT;
        }
        MusterDrillStatus musterDrillStatus2 = musterDrillStatus;
        String flowState = checkInflow.getFlowState();
        if (flowState == null || (musterDrillFlowState = MusterDrillExtensions.getMusterDrillFlowState(flowState)) == null) {
            musterDrillFlowState = MusterDrillFlowState.LITE_DEFAULT;
        }
        MusterDrillFlowState musterDrillFlowState2 = musterDrillFlowState;
        MusterDrillLandingPageResponse.CheckInFlow.MapScreen mapScreen2 = checkInflow.getMapScreen();
        if (mapScreen2 != null) {
            MusterDrillLandingPageResponse.CheckInFlow.MapScreen.MapMedia mapMedia = mapScreen2.getMapMedia();
            CheckInFlow.MapScreen.MapMedia mapMedia2 = mapMedia != null ? new CheckInFlow.MapScreen.MapMedia(mapMedia.getType(), mapMedia.getUrl(), mapMedia.getAlt()) : null;
            CheckInFlow.MapScreen.Error error = new CheckInFlow.MapScreen.Error(mapScreen2.getError().getIcon(), mapScreen2.getError().getTitle(), mapScreen2.getError().getAlt());
            MusterDrillLandingPageResponse.CheckInFlow.MapScreen.Content content = mapScreen2.getContent();
            CheckInFlow.MapScreen.Content content2 = content != null ? new CheckInFlow.MapScreen.Content(content.getHeader(), content.getTitle(), content.getSubtitle(), content.getText()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.MapScreen.ContentAccessibility contentAccessibility = mapScreen2.getContentAccessibility();
            CheckInFlow.MapScreen.ContentAccessibility contentAccessibility2 = contentAccessibility != null ? new CheckInFlow.MapScreen.ContentAccessibility(contentAccessibility.getHeader(), contentAccessibility.getTitle(), contentAccessibility.getSubtitle(), contentAccessibility.getText()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.MapScreen.Buttons buttons2 = mapScreen2.getButtons();
            if (buttons2 != null) {
                MusterDrillLandingPageResponse.CheckInFlow.MapScreen.Buttons.Button stepByStepButton = buttons2.getStepByStepButton();
                CheckInFlow.MapScreen.Buttons.Button button = stepByStepButton != null ? new CheckInFlow.MapScreen.Buttons.Button(stepByStepButton.getId(), stepByStepButton.getLabel(), stepByStepButton.getAlt(), stepByStepButton.getMobileAnalytics()) : null;
                MusterDrillLandingPageResponse.CheckInFlow.MapScreen.Buttons.Button continueButton = buttons2.getContinueButton();
                buttons = new CheckInFlow.MapScreen.Buttons(button, continueButton != null ? new CheckInFlow.MapScreen.Buttons.Button(continueButton.getId(), continueButton.getLabel(), continueButton.getAlt(), continueButton.getMobileAnalytics()) : null);
            } else {
                buttons = null;
            }
            mapScreen = new CheckInFlow.MapScreen(mapMedia2, error, content2, contentAccessibility2, buttons, mapScreen2.getStateAnalytics(), mapScreen2.getDismissAnalytics(), mapScreen2.getFunctionalAnalytics().getExpandMapAnalytics(), mapScreen2.getFunctionalAnalytics().getCollapseMapAnalytics(), mapScreen2.getFunctionalAnalytics().getMapErrorAnalytics());
        } else {
            mapScreen = null;
        }
        MusterDrillLandingPageResponse.CheckInFlow.DirectionScreen directionScreen2 = checkInflow.getDirectionScreen();
        if (directionScreen2 != null) {
            MusterDrillLandingPageResponse.CheckInFlow.DirectionScreen.Content content3 = directionScreen2.getContent();
            CheckInFlow.DirectionScreen.Content content4 = (content3 == null || (header2 = content3.getHeader()) == null) ? null : new CheckInFlow.DirectionScreen.Content(header2);
            MusterDrillLandingPageResponse.CheckInFlow.DirectionScreen.Content contentAccessibility3 = directionScreen2.getContentAccessibility();
            CheckInFlow.DirectionScreen.Content content5 = (contentAccessibility3 == null || (header = contentAccessibility3.getHeader()) == null) ? null : new CheckInFlow.DirectionScreen.Content(header);
            List directions = directionScreen2.getDirections();
            if (directions != null) {
                List<MusterDrillLandingPageResponse.CheckInFlow.Section> list = directions;
                int i = 10;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                for (MusterDrillLandingPageResponse.CheckInFlow.Section section : list) {
                    String title = section.getTitle();
                    List steps = section.getSteps();
                    if (steps != null) {
                        List list2 = steps;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, i));
                        for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                            MusterDrillLandingPageResponse.CheckInFlow.Section.Step step = (MusterDrillLandingPageResponse.CheckInFlow.Section.Step) it.next();
                            arrayList2.add(new CheckInFlow.Section.Step(step.getIcon(), step.getTitle(), step.getSubtitle()));
                            str2 = str2;
                        }
                    } else {
                        arrayList2 = null;
                    }
                    String str3 = str2;
                    List stepsAccessibility = section.getStepsAccessibility();
                    if (stepsAccessibility != null) {
                        List list3 = stepsAccessibility;
                        arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        for (Iterator it2 = list3.iterator(); it2.hasNext(); it2 = it2) {
                            MusterDrillLandingPageResponse.CheckInFlow.Section.Step step2 = (MusterDrillLandingPageResponse.CheckInFlow.Section.Step) it2.next();
                            arrayList3.add(new CheckInFlow.Section.Step(step2.getIcon(), step2.getTitle(), step2.getSubtitle()));
                        }
                    } else {
                        arrayList3 = null;
                    }
                    arrayList4.add(new CheckInFlow.Section(title, arrayList2, arrayList3));
                    str2 = str3;
                    i = 10;
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            str = str2;
            directionScreen = new CheckInFlow.DirectionScreen(content4, content5, arrayList, directionScreen2.getStateAnalytics(), directionScreen2.getDismissAnalytics());
        } else {
            str = "dbRoom";
            directionScreen = null;
        }
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen confirmPartyScreen = checkInflow.getConfirmPartyScreen();
        CheckInFlow.CheckInScreen model = confirmPartyScreen != null ? toModel(confirmPartyScreen) : null;
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen drillInstructionsScreen = checkInflow.getDrillInstructionsScreen();
        CheckInFlow.CheckInScreen model2 = drillInstructionsScreen != null ? toModel(drillInstructionsScreen) : null;
        MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen scanSignScreen = checkInflow.getScanSignScreen();
        CheckInFlow checkInFlow = new CheckInFlow(musterDrillStatus2, musterDrillFlowState2, mapScreen, directionScreen, model, model2, scanSignScreen != null ? toModel(scanSignScreen) : null);
        MusterDatabase musterDatabase4 = this.dbRoom;
        if (musterDatabase4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
            musterDatabase2 = null;
        } else {
            musterDatabase2 = musterDatabase4;
        }
        musterDatabase2.musterDrillFlowDao().insertMusterDrillContent(new MusterDrillFlow(this.DEFAULT_MUSTER_DRILL_DB_ID, GsonInstrumentation.toJson(new Gson(), checkInFlow)));
    }

    private final CheckInFlow.CheckInScreen toModel(MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen checkInScreen) {
        ArrayList arrayList;
        CheckInFlow.CheckInScreen.Buttons buttons;
        CheckInFlow.CheckInScreen.Feedback feedback;
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.HeroImage heroImage = checkInScreen.getHeroImage();
        CheckInFlow.CheckInScreen.HeroImage heroImage2 = heroImage != null ? new CheckInFlow.CheckInScreen.HeroImage(heroImage.getId(), heroImage.getUrl(), heroImage.getAlt(), heroImage.getTitle()) : null;
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Content content = checkInScreen.getContent();
        CheckInFlow.CheckInScreen.Content content2 = content != null ? new CheckInFlow.CheckInScreen.Content(content.getTitle(), content.getSubtitle(), content.getText()) : null;
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.ContentAccessibility contentAccessibility = checkInScreen.getContentAccessibility();
        CheckInFlow.CheckInScreen.ContentAccessibility contentAccessibility2 = contentAccessibility != null ? new CheckInFlow.CheckInScreen.ContentAccessibility(contentAccessibility.getTitle(), contentAccessibility.getSubtitle(), contentAccessibility.getText()) : null;
        List instructions = checkInScreen.getInstructions();
        if (instructions != null) {
            List list = instructions;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(new CheckInFlow.CheckInScreen.Instruction(((MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Instruction) it.next()).getText()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons buttons2 = checkInScreen.getButtons();
        if (buttons2 != null) {
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button confirmPartyButton = buttons2.getConfirmPartyButton();
            CheckInFlow.CheckInScreen.Buttons.Button button = confirmPartyButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(confirmPartyButton.getId(), confirmPartyButton.getAlt(), confirmPartyButton.getLabel(), confirmPartyButton.getMobileAnalytics()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button goToSettingsButton = buttons2.getGoToSettingsButton();
            CheckInFlow.CheckInScreen.Buttons.Button button2 = goToSettingsButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(goToSettingsButton.getId(), goToSettingsButton.getAlt(), goToSettingsButton.getLabel(), goToSettingsButton.getMobileAnalytics()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button scanSignButton = buttons2.getScanSignButton();
            CheckInFlow.CheckInScreen.Buttons.Button button3 = scanSignButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(scanSignButton.getId(), scanSignButton.getAlt(), scanSignButton.getLabel(), scanSignButton.getMobileAnalytics()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button signScannedButton = buttons2.getSignScannedButton();
            CheckInFlow.CheckInScreen.Buttons.Button button4 = signScannedButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(signScannedButton.getId(), signScannedButton.getAlt(), signScannedButton.getLabel(), signScannedButton.getMobileAnalytics()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button tryAgainButton = buttons2.getTryAgainButton();
            CheckInFlow.CheckInScreen.Buttons.Button button5 = tryAgainButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(tryAgainButton.getId(), tryAgainButton.getAlt(), tryAgainButton.getLabel(), tryAgainButton.getMobileAnalytics()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Buttons.Button doneButton = buttons2.getDoneButton();
            buttons = new CheckInFlow.CheckInScreen.Buttons(button, button2, button3, button4, button5, doneButton != null ? new CheckInFlow.CheckInScreen.Buttons.Button(doneButton.getId(), doneButton.getAlt(), doneButton.getLabel(), doneButton.getMobileAnalytics()) : null);
        } else {
            buttons = null;
        }
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback feedback2 = checkInScreen.getFeedback();
        if (feedback2 != null) {
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State success = feedback2.getSuccess();
            String icon = success != null ? success.getIcon() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State success2 = feedback2.getSuccess();
            CheckInFlow.CheckInScreen.Feedback.State state = new CheckInFlow.CheckInScreen.Feedback.State(icon, success2 != null ? success2.getTitle() : null, null, null, 12, null);
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error = feedback2.getError();
            String icon2 = error != null ? error.getIcon() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error2 = feedback2.getError();
            String title = error2 != null ? error2.getTitle() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error3 = feedback2.getError();
            CheckInFlow.CheckInScreen.Feedback.State state2 = new CheckInFlow.CheckInScreen.Feedback.State(icon2, title, error3 != null ? error3.getSubtitle() : null, null, 8, null);
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed = feedback2.getErrorDrillClosed();
            String icon3 = errorDrillClosed != null ? errorDrillClosed.getIcon() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed2 = feedback2.getErrorDrillClosed();
            String title2 = errorDrillClosed2 != null ? errorDrillClosed2.getTitle() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed3 = feedback2.getErrorDrillClosed();
            feedback = new CheckInFlow.CheckInScreen.Feedback(state, state2, new CheckInFlow.CheckInScreen.Feedback.State(icon3, title2, errorDrillClosed3 != null ? errorDrillClosed3.getSubtitle() : null, null, 8, null), null, 8, null);
        } else {
            feedback = null;
        }
        return new CheckInFlow.CheckInScreen(heroImage2, content2, contentAccessibility2, arrayList, buttons, feedback, checkInScreen.getStateAnalytics(), checkInScreen.getDismissAnalytics());
    }

    private final CheckInFlow.ScanSign toModel(MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen scanSignScreen) {
        CheckInFlow.CheckInScreen.Feedback feedback;
        CheckInFlow.CheckInScreen.Feedback.State state;
        MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen.ViewFinderImage viewFinderImage = scanSignScreen.getViewFinderImage();
        CheckInFlow.ScanSign.ViewFinderImage viewFinderImage2 = viewFinderImage != null ? new CheckInFlow.ScanSign.ViewFinderImage(viewFinderImage.getId(), viewFinderImage.getUrl(), viewFinderImage.getAlt(), viewFinderImage.getTitle()) : null;
        MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen.Content content = scanSignScreen.getContent();
        CheckInFlow.ScanSign.Content content2 = content != null ? new CheckInFlow.ScanSign.Content(content.getTitle()) : null;
        MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen.Content contentAccessibility = scanSignScreen.getContentAccessibility();
        CheckInFlow.ScanSign.Content content3 = contentAccessibility != null ? new CheckInFlow.ScanSign.Content(contentAccessibility.getTitle()) : null;
        MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback feedback2 = scanSignScreen.getFeedback();
        if (feedback2 != null) {
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State success = feedback2.getSuccess();
            CheckInFlow.CheckInScreen.Feedback.State state2 = success != null ? new CheckInFlow.CheckInScreen.Feedback.State(success.getIcon(), success.getTitle(), success.getSubtitle(), success.getAlt()) : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error = feedback2.getError();
            String icon = error != null ? error.getIcon() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error2 = feedback2.getError();
            String title = error2 != null ? error2.getTitle() : null;
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State error3 = feedback2.getError();
            CheckInFlow.CheckInScreen.Feedback.State state3 = new CheckInFlow.CheckInScreen.Feedback.State(icon, title, error3 != null ? error3.getSubtitle() : null, null, 8, null);
            MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State processing = feedback2.getProcessing();
            CheckInFlow.CheckInScreen.Feedback.State state4 = processing != null ? new CheckInFlow.CheckInScreen.Feedback.State(processing.getIcon(), processing.getTitle(), processing.getSubtitle(), processing.getAlt()) : null;
            if (feedback2.getErrorDrillClosed() != null) {
                MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed = feedback2.getErrorDrillClosed();
                String icon2 = errorDrillClosed != null ? errorDrillClosed.getIcon() : null;
                MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed2 = feedback2.getErrorDrillClosed();
                String title2 = errorDrillClosed2 != null ? errorDrillClosed2.getTitle() : null;
                MusterDrillLandingPageResponse.CheckInFlow.CheckInScreen.Feedback.State errorDrillClosed3 = feedback2.getErrorDrillClosed();
                state = new CheckInFlow.CheckInScreen.Feedback.State(icon2, title2, errorDrillClosed3 != null ? errorDrillClosed3.getSubtitle() : null, null, 8, null);
            } else {
                state = null;
            }
            feedback = new CheckInFlow.CheckInScreen.Feedback(state2, state3, state4, state);
        } else {
            feedback = null;
        }
        Analytics stateAnalytics = scanSignScreen.getStateAnalytics();
        Analytics dismissAnalytics = scanSignScreen.getDismissAnalytics();
        MusterDrillLandingPageResponse.CheckInFlow.ScanSignScreen.FunctionalAnalytics functionalAnalytics = scanSignScreen.getFunctionalAnalytics();
        return new CheckInFlow.ScanSign(viewFinderImage2, content2, content3, feedback, stateAnalytics, dismissAnalytics, functionalAnalytics != null ? functionalAnalytics.getSuccessScanningAnalytics() : null);
    }

    private final Object insertLanding(MusterDrillLandingPageResponse.Landing landing, Continuation<? super Unit> continuation) {
        MusterDatabase musterDatabase = null;
        if (landing != null) {
            MusterDrillLandingPageMapper musterDrillLandingPageMapper = new MusterDrillLandingPageMapper();
            String json = GsonInstrumentation.toJson(new Gson(), landing);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Template template = musterDrillLandingPageMapper.getTemplate(json);
            MusterDatabase musterDatabase2 = this.dbRoom;
            if (musterDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            } else {
                musterDatabase = musterDatabase2;
            }
            Object objInsertTemplate = musterDatabase.homeScreenDao().insertTemplate(template, continuation);
            return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
        }
        MusterDatabase musterDatabase3 = this.dbRoom;
        if (musterDatabase3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
        } else {
            musterDatabase = musterDatabase3;
        }
        HomeScreenContentDao homeScreenContentDaoHomeScreenDao = musterDatabase.homeScreenDao();
        Template template2 = new Template();
        template2.setId(10104);
        template2.setCode("00000038");
        template2.setName("LandingPage");
        template2.setSections(new JsonArray());
        Object objInsertTemplate2 = homeScreenContentDaoHomeScreenDao.insertTemplate(template2, continuation);
        return objInsertTemplate2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate2 : Unit.INSTANCE;
    }

    private final Object insertLearnMore(GenericResponse genericResponse, Continuation<? super Unit> continuation) {
        MusterDatabase musterDatabase = null;
        if (genericResponse != null) {
            MusterDrillLearnMoreMapper musterDrillLearnMoreMapper = new MusterDrillLearnMoreMapper();
            String json = GsonInstrumentation.toJson(new Gson(), genericResponse);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            Template template = musterDrillLearnMoreMapper.getTemplate(json);
            MusterDatabase musterDatabase2 = this.dbRoom;
            if (musterDatabase2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
            } else {
                musterDatabase = musterDatabase2;
            }
            Object objInsertTemplate = musterDatabase.homeScreenDao().insertTemplate(template, continuation);
            return objInsertTemplate == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate : Unit.INSTANCE;
        }
        MusterDatabase musterDatabase3 = this.dbRoom;
        if (musterDatabase3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dbRoom");
        } else {
            musterDatabase = musterDatabase3;
        }
        HomeScreenContentDao homeScreenContentDaoHomeScreenDao = musterDatabase.homeScreenDao();
        Template template2 = new Template();
        template2.setId(10105);
        template2.setCode("00000038");
        template2.setName("MusterDrill.LearMore");
        template2.setSections(new JsonArray());
        Object objInsertTemplate2 = homeScreenContentDaoHomeScreenDao.insertTemplate(template2, continuation);
        return objInsertTemplate2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInsertTemplate2 : Unit.INSTANCE;
    }
}
