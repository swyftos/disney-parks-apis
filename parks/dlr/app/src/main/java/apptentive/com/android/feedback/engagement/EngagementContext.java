package apptentive.com.android.feedback.engagement;

import ab.g;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.d;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.r;
import apptentive.com.android.core.p;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveActivityInfo;
import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.feedback.engagement.criteria.InvocationConverter;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.model.InvocationData;
import apptentive.com.android.feedback.model.payloads.ExtendedData;
import apptentive.com.android.feedback.model.payloads.Payload;
import apptentive.com.android.feedback.payload.PayloadSender;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.textmodal.TextModalViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0085\u0001\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0018\b\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00112\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00112\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u001c\b\u0002\u0010\u0019\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0011¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\u0004\b\u001b\u0010\u001fJ1\u0010#\u001a\u00020\"2\u0018\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00112\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u0004\u0018\u00010\u000f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\"2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0002H\u0007¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010.J\u0019\u00102\u001a\u0002012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00105R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00106R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lapptentive/com/android/feedback/engagement/EngagementContext;", "", "Lapptentive/com/android/feedback/engagement/Engagement;", "engagement", "Lapptentive/com/android/feedback/payload/PayloadSender;", "payloadSender", "Lab/g;", "executors", "<init>", "(Lapptentive/com/android/feedback/engagement/Engagement;Lapptentive/com/android/feedback/payload/PayloadSender;Lab/g;)V", "Landroid/app/Activity;", "getAppActivityInfo", "()Landroid/app/Activity;", "Lapptentive/com/android/feedback/engagement/Event;", TextModalViewModel.CODE_POINT_EVENT, "", "interactionId", "", "data", "customData", "", "Lapptentive/com/android/feedback/model/payloads/ExtendedData;", "extendedData", "", "Lapptentive/com/android/feedback/engagement/interactions/InteractionResponse;", "interactionResponses", "Lapptentive/com/android/feedback/EngagementResult;", "engage", "(Lapptentive/com/android/feedback/engagement/Event;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;)Lapptentive/com/android/feedback/EngagementResult;", "Lapptentive/com/android/feedback/model/InvocationData;", "invocations", "(Ljava/util/List;)Lapptentive/com/android/feedback/EngagementResult;", "", "reset", "", "engageToRecordCurrentAnswer", "(Ljava/util/Map;Z)V", "getNextQuestionSet", "(Ljava/util/List;)Ljava/lang/String;", "Lapptentive/com/android/feedback/model/payloads/Payload;", "payload", "enqueuePayload", "(Lapptentive/com/android/feedback/model/payloads/Payload;)V", "getEngagement", "()Lapptentive/com/android/feedback/engagement/Engagement;", "getPayloadSender", "()Lapptentive/com/android/feedback/payload/PayloadSender;", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "getFragmentManager", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentManager;", "getAppActivity", "Lapptentive/com/android/feedback/engagement/Engagement;", "Lapptentive/com/android/feedback/payload/PayloadSender;", "Lab/g;", "getExecutors", "()Lab/g;", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class EngagementContext {

    @NotNull
    private final Engagement engagement;

    @NotNull
    private final g executors;

    @NotNull
    private final PayloadSender payloadSender;

    public EngagementContext(@NotNull Engagement engagement, @NotNull PayloadSender payloadSender, @NotNull g gVar) {
        Intrinsics.checkNotNullParameter(engagement, "engagement");
        Intrinsics.checkNotNullParameter(payloadSender, "payloadSender");
        Intrinsics.checkNotNullParameter(gVar, "executors");
        this.engagement = engagement;
        this.payloadSender = payloadSender;
        this.executors = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EngagementResult engage$default(EngagementContext engagementContext, Event event, String str, Map map, Map map2, List list, Map map3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: engage");
        }
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        if ((i & 8) != 0) {
            map2 = null;
        }
        if ((i & 16) != 0) {
            list = null;
        }
        if ((i & 32) != 0) {
            map3 = null;
        }
        return engagementContext.engage(event, str, map, map2, list, map3);
    }

    public static /* synthetic */ void engageToRecordCurrentAnswer$default(EngagementContext engagementContext, Map map, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: engageToRecordCurrentAnswer");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        engagementContext.engageToRecordCurrentAnswer(map, z);
    }

    private final Activity getAppActivityInfo() {
        ApptentiveActivityInfo apptentiveActivityCallback = Apptentive.INSTANCE.getApptentiveActivityCallback();
        if (apptentiveActivityCallback != null) {
            return apptentiveActivityCallback.getApptentiveActivityInfo();
        }
        return null;
    }

    public static /* synthetic */ FragmentManager getFragmentManager$default(EngagementContext engagementContext, Context context, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFragmentManager");
        }
        if ((i & 1) != 0) {
            context = engagementContext.getAppActivity();
        }
        return engagementContext.getFragmentManager(context);
    }

    @NotNull
    public final EngagementResult engage(@NotNull Event event, @Nullable String interactionId, @Nullable Map<String, ? extends Object> data, @Nullable Map<String, ? extends Object> customData, @Nullable List<ExtendedData> extendedData, @Nullable Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses) {
        Intrinsics.checkNotNullParameter(event, TextModalViewModel.CODE_POINT_EVENT);
        return this.engagement.engage(this, event, interactionId, data, customData, extendedData, interactionResponses);
    }

    public final void engageToRecordCurrentAnswer(@NotNull Map<String, ? extends Set<? extends InteractionResponse>> interactionResponses, boolean reset) {
        Intrinsics.checkNotNullParameter(interactionResponses, "interactionResponses");
        this.engagement.engageToRecordCurrentAnswer(interactionResponses, reset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void enqueuePayload(@NotNull Payload payload) throws p {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.payloadSender.enqueuePayload(payload, ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider());
    }

    @NotNull
    public final Activity getAppActivity() {
        Activity appActivityInfo = getAppActivityInfo();
        if (appActivityInfo != null) {
            return appActivityInfo;
        }
        throw new IllegalArgumentException("Apptentive Activity Callback not registered. Extend ApptentiveActivityInfo.kt, implement the getApptentiveActivityInfo() function, and call registerApptentiveActivityInfoCallback(this) in your Activity's onResume function.");
    }

    @NotNull
    public final Engagement getEngagement() {
        return this.engagement;
    }

    @NotNull
    public final g getExecutors() {
        return this.executors;
    }

    @NotNull
    public final FragmentManager getFragmentManager(@Nullable Context context) throws Exception {
        if (context instanceof d ? true : context instanceof r) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((r) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "context as FragmentActiv…y).supportFragmentManager");
            return supportFragmentManager;
        }
        if (context instanceof androidx.appcompat.view.d) {
            return getFragmentManager(((androidx.appcompat.view.d) context).getBaseContext());
        }
        if (context == null) {
            throw new Exception("Context is null");
        }
        throw new Exception("Can't retrieve fragment manager. Unknown context type " + context.getPackageName());
    }

    @Nullable
    public final String getNextQuestionSet(@NotNull List<InvocationData> invocations) {
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        Engagement engagement = this.engagement;
        List<InvocationData> list = invocations;
        InvocationConverter invocationConverter = InvocationConverter.INSTANCE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(invocationConverter.convert((InvocationData) it.next()));
        }
        return engagement.getNextQuestionSet(arrayList);
    }

    @NotNull
    public final PayloadSender getPayloadSender() {
        return this.payloadSender;
    }

    @NotNull
    public final EngagementResult engage(@NotNull List<InvocationData> invocations) {
        Intrinsics.checkNotNullParameter(invocations, "invocations");
        Engagement engagement = this.engagement;
        List<InvocationData> list = invocations;
        InvocationConverter invocationConverter = InvocationConverter.INSTANCE;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(invocationConverter.convert((InvocationData) it.next()));
        }
        return engagement.engage(this, arrayList);
    }
}
