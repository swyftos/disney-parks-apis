package apptentive.com.android.feedback.engagement;

import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.feedback.engagement.criteria.Invocation;
import apptentive.com.android.feedback.engagement.interactions.Interaction;
import apptentive.com.android.feedback.engagement.interactions.InteractionData;
import apptentive.com.android.feedback.engagement.interactions.InteractionDataConverter;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.model.EventNotification;
import apptentive.com.android.feedback.model.payloads.ExtendedData;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import apptentive.com.android.feedback.utils.ThrottleUtils;
import fb.d;
import fb.g;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BÅ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012¤\u0001\u0010\b\u001a\u009f\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\tj\u0002`\u0018\u0012%\u0010\u0019\u001a!\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`\u001d\u0012(\u0010\u001e\u001a$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`!\u0012.\u0010\"\u001a*\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00170#j\u0002`%¢\u0006\u0002\u0010&J\t\u0010'\u001a\u00020\u0003HÂ\u0003J\t\u0010(\u001a\u00020\u0005HÂ\u0003J\t\u0010)\u001a\u00020\u0007HÂ\u0003J§\u0001\u0010*\u001a\u009f\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\tj\u0002`\u0018HÂ\u0003J(\u0010+\u001a!\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`\u001dHÂ\u0003J+\u0010,\u001a$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`!HÂ\u0003J1\u0010-\u001a*\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00170#j\u0002`%HÂ\u0003J×\u0002\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072¦\u0001\b\u0002\u0010\b\u001a\u009f\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\tj\u0002`\u00182'\b\u0002\u0010\u0019\u001a!\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`\u001d2*\b\u0002\u0010\u001e\u001a$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`!20\b\u0002\u0010\"\u001a*\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00170#j\u0002`%HÆ\u0001J~\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u001a\u00103\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f\u0018\u00010\u0010H\u0017J\u0018\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u0010\u001c\u001a\u00020\u001bH\u0002J\u001e\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0014H\u0016J*\u00106\u001a\u00020\u00172\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00102\u0006\u00107\u001a\u00020$H\u0016J\u0013\u00108\u001a\u00020$2\b\u00109\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\u0018\u0010:\u001a\u0004\u0018\u00010\u000e2\f\u00104\u001a\b\u0012\u0004\u0012\u0002050\u0014H\u0016J\t\u0010;\u001a\u00020<HÖ\u0001J\t\u0010=\u001a\u00020\u000eHÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R6\u0010\"\u001a*\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00170#j\u0002`%X\u0082\u0004¢\u0006\u0002\n\u0000R¬\u0001\u0010\b\u001a\u009f\u0001\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0012\u0012#\u0012!\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u0010¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0013\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00170\tj\u0002`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010\u0019\u001a!\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u001e\u001a$\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u0010\u0012\u0004\u0012\u00020\u00170\u001aj\u0002`!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lapptentive/com/android/feedback/engagement/DefaultEngagement;", "Lapptentive/com/android/feedback/engagement/Engagement;", "interactionDataProvider", "Lapptentive/com/android/feedback/engagement/InteractionDataProvider;", "interactionConverter", "Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;", "interactionEngagement", "Lapptentive/com/android/feedback/engagement/InteractionEngagement;", "recordEvent", "Lkotlin/Function5;", "Lapptentive/com/android/feedback/engagement/Event;", "Lkotlin/ParameterName;", "name", TextModalViewModel.CODE_POINT_EVENT, "", "interactionId", "", "", "data", "customData", "", "Lapptentive/com/android/feedback/model/payloads/ExtendedData;", "extendedData", "", "Lapptentive/com/android/feedback/engagement/RecordEventCallback;", "recordInteraction", "Lkotlin/Function1;", "Lapptentive/com/android/feedback/engagement/interactions/Interaction;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/engagement/RecordInteractionCallback;", "recordInteractionResponses", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "Lapptentive/com/android/feedback/engagement/RecordInteractionResponsesCallback;", "recordCurrentAnswer", "Lkotlin/Function2;", "", "Lapptentive/com/android/feedback/engagement/RecordCurrentAnswerCallback;", "(Lapptentive/com/android/feedback/engagement/InteractionDataProvider;Lapptentive/com/android/feedback/engagement/interactions/InteractionDataConverter;Lapptentive/com/android/feedback/engagement/InteractionEngagement;Lkotlin/jvm/functions/Function5;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "engage", "Lapptentive/com/android/feedback/EngagementResult;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "interactionResponses", "invocations", "Lapptentive/com/android/feedback/engagement/criteria/Invocation;", "engageToRecordCurrentAnswer", "reset", "equals", "other", "getNextQuestionSet", "hashCode", "", "toString", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DefaultEngagement implements Engagement {

    @NotNull
    private final InteractionDataConverter interactionConverter;

    @NotNull
    private final InteractionDataProvider interactionDataProvider;

    @NotNull
    private final InteractionEngagement interactionEngagement;

    @NotNull
    private final Function2<Map<String, ? extends Set<? extends InteractionResponse>>, Boolean, Unit> recordCurrentAnswer;

    @NotNull
    private final Function5<Event, String, Map<String, ? extends Object>, Map<String, ? extends Object>, List<ExtendedData>, Unit> recordEvent;

    @NotNull
    private final Function1<Interaction, Unit> recordInteraction;

    @NotNull
    private final Function1<Map<String, ? extends Set<? extends InteractionResponse>>, Unit> recordInteractionResponses;

    /* JADX WARN: Multi-variable type inference failed */
    public DefaultEngagement(@NotNull InteractionDataProvider interactionDataProvider, @NotNull InteractionDataConverter interactionDataConverter, @NotNull InteractionEngagement interactionEngagement, @NotNull Function5<? super Event, ? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, ? super List<ExtendedData>, Unit> function5, @NotNull Function1<? super Interaction, Unit> function1, @NotNull Function1<? super Map<String, ? extends Set<? extends InteractionResponse>>, Unit> function2, @NotNull Function2<? super Map<String, ? extends Set<? extends InteractionResponse>>, ? super Boolean, Unit> function3) {
        Intrinsics.checkNotNullParameter(interactionDataProvider, "interactionDataProvider");
        Intrinsics.checkNotNullParameter(interactionDataConverter, "interactionConverter");
        Intrinsics.checkNotNullParameter(interactionEngagement, "interactionEngagement");
        Intrinsics.checkNotNullParameter(function5, "recordEvent");
        Intrinsics.checkNotNullParameter(function1, "recordInteraction");
        Intrinsics.checkNotNullParameter(function2, "recordInteractionResponses");
        Intrinsics.checkNotNullParameter(function3, "recordCurrentAnswer");
        this.interactionDataProvider = interactionDataProvider;
        this.interactionConverter = interactionDataConverter;
        this.interactionEngagement = interactionEngagement;
        this.recordEvent = function5;
        this.recordInteraction = function1;
        this.recordInteractionResponses = function2;
        this.recordCurrentAnswer = function3;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final InteractionDataProvider getInteractionDataProvider() {
        return this.interactionDataProvider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final InteractionDataConverter getInteractionConverter() {
        return this.interactionConverter;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final InteractionEngagement getInteractionEngagement() {
        return this.interactionEngagement;
    }

    private final Function5<Event, String, Map<String, ? extends Object>, Map<String, ? extends Object>, List<ExtendedData>, Unit> component4() {
        return this.recordEvent;
    }

    private final Function1<Interaction, Unit> component5() {
        return this.recordInteraction;
    }

    private final Function1<Map<String, ? extends Set<? extends InteractionResponse>>, Unit> component6() {
        return this.recordInteractionResponses;
    }

    private final Function2<Map<String, ? extends Set<? extends InteractionResponse>>, Boolean, Unit> component7() {
        return this.recordCurrentAnswer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DefaultEngagement copy$default(DefaultEngagement defaultEngagement, InteractionDataProvider interactionDataProvider, InteractionDataConverter interactionDataConverter, InteractionEngagement interactionEngagement, Function5 function5, Function1 function1, Function1 function2, Function2 function3, int i, Object obj) {
        if ((i & 1) != 0) {
            interactionDataProvider = defaultEngagement.interactionDataProvider;
        }
        if ((i & 2) != 0) {
            interactionDataConverter = defaultEngagement.interactionConverter;
        }
        if ((i & 4) != 0) {
            interactionEngagement = defaultEngagement.interactionEngagement;
        }
        if ((i & 8) != 0) {
            function5 = defaultEngagement.recordEvent;
        }
        if ((i & 16) != 0) {
            function1 = defaultEngagement.recordInteraction;
        }
        if ((i & 32) != 0) {
            function2 = defaultEngagement.recordInteractionResponses;
        }
        if ((i & 64) != 0) {
            function3 = defaultEngagement.recordCurrentAnswer;
        }
        Function1 function4 = function2;
        Function2 function6 = function3;
        Function1 function7 = function1;
        InteractionEngagement interactionEngagement2 = interactionEngagement;
        return defaultEngagement.copy(interactionDataProvider, interactionDataConverter, interactionEngagement2, function5, function7, function4, function6);
    }

    @NotNull
    public final DefaultEngagement copy(@NotNull InteractionDataProvider interactionDataProvider, @NotNull InteractionDataConverter interactionConverter, @NotNull InteractionEngagement interactionEngagement, @NotNull Function5<? super Event, ? super String, ? super Map<String, ? extends Object>, ? super Map<String, ? extends Object>, ? super List<ExtendedData>, Unit> recordEvent, @NotNull Function1<? super Interaction, Unit> recordInteraction, @NotNull Function1<? super Map<String, ? extends Set<? extends InteractionResponse>>, Unit> recordInteractionResponses, @NotNull Function2<? super Map<String, ? extends Set<? extends InteractionResponse>>, ? super Boolean, Unit> recordCurrentAnswer) {
        Intrinsics.checkNotNullParameter(interactionDataProvider, "interactionDataProvider");
        Intrinsics.checkNotNullParameter(interactionConverter, "interactionConverter");
        Intrinsics.checkNotNullParameter(interactionEngagement, "interactionEngagement");
        Intrinsics.checkNotNullParameter(recordEvent, "recordEvent");
        Intrinsics.checkNotNullParameter(recordInteraction, "recordInteraction");
        Intrinsics.checkNotNullParameter(recordInteractionResponses, "recordInteractionResponses");
        Intrinsics.checkNotNullParameter(recordCurrentAnswer, "recordCurrentAnswer");
        return new DefaultEngagement(interactionDataProvider, interactionConverter, interactionEngagement, recordEvent, recordInteraction, recordInteractionResponses, recordCurrentAnswer);
    }

    @Override // apptentive.com.android.feedback.engagement.Engagement
    @NotNull
    public EngagementResult engage(@NotNull EngagementContext context, @NotNull Event event, @Nullable String interactionId, @Nullable Map<String, ? extends Object> data, @Nullable Map<String, ? extends Object> customData, @Nullable List<ExtendedData> extendedData, @Nullable Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        g gVar = g.a;
        d.h(gVar.j(), "Engaged event: " + event);
        d.b(gVar.j(), "Engaged event interaction ID: " + interactionId);
        Apptentive.INSTANCE.getEventNotificationSubject$apptentive_feedback_release().setValue(new EventNotification(event.getName(), event.getVendor(), event.getInteraction(), interactionId));
        this.recordEvent.invoke(event, interactionId, data, customData, extendedData);
        if (interactionResponses != null) {
            this.recordInteractionResponses.invoke(interactionResponses);
        }
        InteractionData interactionData = this.interactionDataProvider.getInteractionData(event);
        if (interactionData == null) {
            return new EngagementResult.InteractionNotShown("No invocations found or criteria evaluated false for event: '" + event.getName() + '\'');
        }
        Interaction interactionConvert = this.interactionConverter.convert(interactionData);
        if (interactionConvert == null) {
            return new EngagementResult.Error("Cannot find '" + interactionData.getType() + "' module to handle event '" + event.getName() + '\'');
        }
        if (!ThrottleUtils.INSTANCE.shouldThrottleInteraction(event.getName(), interactionConvert)) {
            return engage(context, interactionConvert);
        }
        d.b(gVar.j(), "Event '" + event.getName() + "' throttled");
        return new EngagementResult.InteractionNotShown("Event '" + event.getName() + "', '" + interactionConvert.getType().getName() + "' throttled");
    }

    @Override // apptentive.com.android.feedback.engagement.Engagement
    public void engageToRecordCurrentAnswer(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        this.recordCurrentAnswer.invoke(interactionResponses, Boolean.valueOf(reset));
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DefaultEngagement)) {
            return false;
        }
        DefaultEngagement defaultEngagement = (DefaultEngagement) other;
        return Intrinsics.areEqual(this.interactionDataProvider, defaultEngagement.interactionDataProvider) && Intrinsics.areEqual(this.interactionConverter, defaultEngagement.interactionConverter) && Intrinsics.areEqual(this.interactionEngagement, defaultEngagement.interactionEngagement) && Intrinsics.areEqual(this.recordEvent, defaultEngagement.recordEvent) && Intrinsics.areEqual(this.recordInteraction, defaultEngagement.recordInteraction) && Intrinsics.areEqual(this.recordInteractionResponses, defaultEngagement.recordInteractionResponses) && Intrinsics.areEqual(this.recordCurrentAnswer, defaultEngagement.recordCurrentAnswer);
    }

    @Override // apptentive.com.android.feedback.engagement.Engagement
    @Nullable
    public String getNextQuestionSet(@NotNull List<Invocation> invocations) {
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        return this.interactionDataProvider.getQuestionId(invocations);
    }

    public int hashCode() {
        return (((((((((((this.interactionDataProvider.hashCode() * 31) + this.interactionConverter.hashCode()) * 31) + this.interactionEngagement.hashCode()) * 31) + this.recordEvent.hashCode()) * 31) + this.recordInteraction.hashCode()) * 31) + this.recordInteractionResponses.hashCode()) * 31) + this.recordCurrentAnswer.hashCode();
    }

    @NotNull
    public String toString() {
        return "DefaultEngagement(interactionDataProvider=" + this.interactionDataProvider + ", interactionConverter=" + this.interactionConverter + ", interactionEngagement=" + this.interactionEngagement + ", recordEvent=" + this.recordEvent + ", recordInteraction=" + this.recordInteraction + ", recordInteractionResponses=" + this.recordInteractionResponses + ", recordCurrentAnswer=" + this.recordCurrentAnswer + ')';
    }

    @Override // apptentive.com.android.feedback.engagement.Engagement
    @NotNull
    public EngagementResult engage(@NotNull EngagementContext context, @NotNull List<Invocation> invocations) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        InteractionData interactionData = this.interactionDataProvider.getInteractionData(invocations);
        if (interactionData == null) {
            return new EngagementResult.Error("Interaction to handle " + invocations + " NOT found");
        }
        Interaction interactionConvert = this.interactionConverter.convert(interactionData);
        if (interactionConvert == null) {
            return new EngagementResult.Error("Cannot find module to handle '" + interactionData + '\'');
        }
        return engage(context, interactionConvert);
    }

    private final EngagementResult engage(EngagementContext context, Interaction interaction) {
        EngagementResult engagementResultEngage = this.interactionEngagement.engage(context, interaction);
        if (engagementResultEngage instanceof EngagementResult.InteractionShown) {
            this.recordInteraction.invoke(interaction);
        }
        return engagementResultEngage;
    }
}
