package apptentive.com.android.feedback.textmodal;

import android.graphics.Bitmap;
import android.text.Spanned;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.concurrent.Executors;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.LiveEvent;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.EngagementResult;
import apptentive.com.android.feedback.PrefetchManager;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.engagement.Event;
import apptentive.com.android.feedback.engagement.interactions.InteractionResponse;
import apptentive.com.android.feedback.utils.HtmlWrapper;
import apptentive.com.android.platform.AndroidSharedPrefDataStore;
import apptentive.com.android.serialization.json.JsonConverter;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TextModalViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 O2\u00020\u0001:\u0002NOB\u0005¢\u0006\u0002\u0010\u0002J\"\u00102\u001a\f\u0012\u0004\u0012\u00020\u00100&j\u0002`'2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u0018H\u0002J6\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\t2\u0018\b\u0002\u00108\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010:\u0018\u0001092\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\tH\u0002J\u0006\u0010<\u001a\u00020\u0018J\u0010\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>H\u0002J\u0006\u0010@\u001a\u00020AJ\u0016\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u0018J\u0016\u0010G\u001a\u00020\u00182\u0006\u0010H\u001a\u00020\u00182\u0006\u0010I\u001a\u00020\u0018J\u000e\u0010J\u001a\u00020\u00182\u0006\u0010K\u001a\u00020>J\u000e\u0010L\u001a\u00020>2\u0006\u0010?\u001a\u00020>J\u0006\u0010M\u001a\u00020\u0010R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 ¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0018\u00010&j\u0004\u0018\u0001`'X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0012\u0010,\u001a\u0004\u0018\u00010\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010-R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u00100\u001a\u0004\u0018\u00010\u001c¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001e¨\u0006P"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "actions", "", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "getActions", "()Ljava/util/List;", "alternateText", "", "getAlternateText", "()Ljava/lang/String;", "context", "Lapptentive/com/android/feedback/engagement/EngagementContext;", "dismissInteraction", "Lapptentive/com/android/core/LiveEvent;", "", "getDismissInteraction", "()Lapptentive/com/android/core/LiveEvent;", TextModalViewModel.CODE_POINT_INTERACTION, "Lapptentive/com/android/feedback/textmodal/TextModalModel;", "isWiderImage", "", "maxHeight", "", "getMaxHeight", "()I", "message", "Landroid/text/Spanned;", "getMessage", "()Landroid/text/Spanned;", "noteHeaderBitmapStream", "Landroidx/lifecycle/LiveData;", "Landroid/graphics/Bitmap;", "getNoteHeaderBitmapStream", "()Landroidx/lifecycle/LiveData;", "noteHeaderEvent", "onDismiss", "Lkotlin/Function0;", "Lapptentive/com/android/core/Callback;", "getOnDismiss", "()Lkotlin/jvm/functions/Function0;", "setOnDismiss", "(Lkotlin/jvm/functions/Function0;)V", "scale", "Ljava/lang/Integer;", "scaleType", "Lapptentive/com/android/feedback/textmodal/LayoutOptions;", "title", "getTitle", "createActionCallback", "action", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "index", "engageCodePoint", "codePoint", "data", "", "", PushTemplateConstants.TrackingKeys.ACTION_ID, "getAlternateTextGravity", "getDeviceDensity", "", "deviceDensity", "getImageScaleType", "Landroid/widget/ImageView$ScaleType;", "getLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "currentLayoutParams", "Landroid/widget/LinearLayout$LayoutParams;", "imageHeight", "getModalHeight", "maxModalHeight", "defaultModalHeight", "getPadding", "paddingFromDimen", "getScalingFactor", "onCancel", "ActionModel", "Companion", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TextModalViewModel extends ViewModel {
    public static final String CODE_POINT_CANCEL = "cancel";
    public static final String CODE_POINT_DISMISS = "dismiss";
    public static final String CODE_POINT_EVENT = "event";
    public static final String CODE_POINT_INTERACTION = "interaction";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DATA_ACTION_ID = "action_id";
    private static final String DATA_ACTION_INTERACTION_ID = "invoked_interaction_id";
    private static final String DATA_ACTION_LABEL = "label";
    private static final String DATA_ACTION_POSITION = "position";
    public static final int MAX_IMAGE_WIDTH = 1000;
    private final List<ActionModel> actions;
    private final String alternateText;
    private final EngagementContext context;
    private final LiveEvent<Unit> dismissInteraction = new LiveEvent<>();
    private final TextModalModel interaction;
    private boolean isWiderImage;
    private final int maxHeight;
    private final Spanned message;
    private final LiveData<Bitmap> noteHeaderBitmapStream;
    private final LiveEvent<Bitmap> noteHeaderEvent;
    private Function0<Unit> onDismiss;
    private final Integer scale;
    private final LayoutOptions scaleType;
    private final Spanned title;

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public TextModalViewModel() throws Exception {
        EngagementContext engagementContext;
        TextModalModel textModalModel;
        Executors executors;
        Executor state;
        try {
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            engagementContext = ((EngagementContextFactory) obj).engagementContext();
            this.context = engagementContext;
            try {
                Provider provider2 = (Provider) DependencyProvider.INSTANCE.getLookup().get(TextModalModelFactory.class);
                if (provider2 == null) {
                    throw new MissingProviderException("Provider is not registered: " + TextModalModelFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                }
                Object obj2 = provider2.get();
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.textmodal.TextModalModelFactory");
                }
                textModalModel = ((TextModalModelFactory) obj2).getTextModalModel();
                this.interaction = textModalModel;
                this.maxHeight = textModalModel.getMaxHeight();
                RichContent richContent = textModalModel.getRichContent();
                this.scaleType = richContent != null ? richContent.getLayout() : null;
                RichContent richContent2 = textModalModel.getRichContent();
                this.scale = richContent2 != null ? Integer.valueOf(richContent2.getScale()) : null;
                HtmlWrapper htmlWrapper = HtmlWrapper.INSTANCE;
                this.title = htmlWrapper.linkifiedHTMLString(textModalModel.getTitle());
                this.message = htmlWrapper.linkifiedHTMLString(textModalModel.getBody());
                RichContent richContent3 = textModalModel.getRichContent();
                this.alternateText = richContent3 != null ? richContent3.getAlternateText() : null;
                List<TextModalModel.Action> actions = textModalModel.getActions();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions, 10));
                final int i = 0;
                for (Object obj3 : actions) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final TextModalModel.Action action = (TextModalModel.Action) obj3;
                    arrayList.add(action instanceof TextModalModel.Action.Dismiss ? new ActionModel.DismissActionModel(action.getLabel(), new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel$actions$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m205invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m205invoke() {
                            Executors executors2;
                            Executor state2;
                            EngagementContext engagementContext2 = this.this$0.context;
                            if (engagementContext2 != null && (executors2 = engagementContext2.getExecutors()) != null && (state2 = executors2.getState()) != null) {
                                state2.execute(this.this$0.createActionCallback(action, i));
                            }
                            Function0<Unit> onDismiss = this.this$0.getOnDismiss();
                            if (onDismiss != null) {
                                onDismiss.invoke();
                            }
                        }
                    }) : new ActionModel.OtherActionModel(action.getLabel(), new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel$actions$1$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m206invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m206invoke() {
                            Executors executors2;
                            Executor state2;
                            EngagementContext engagementContext2 = this.this$0.context;
                            if (engagementContext2 != null && (executors2 = engagementContext2.getExecutors()) != null && (state2 = executors2.getState()) != null) {
                                state2.execute(this.this$0.createActionCallback(action, i));
                            }
                            Function0<Unit> onDismiss = this.this$0.getOnDismiss();
                            if (onDismiss != null) {
                                onDismiss.invoke();
                            }
                        }
                    }));
                    i = i2;
                }
                this.actions = arrayList;
                LiveEvent<Bitmap> liveEvent = new LiveEvent<>();
                this.noteHeaderEvent = liveEvent;
                this.noteHeaderBitmapStream = liveEvent;
                EngagementContext engagementContext2 = this.context;
                if (engagementContext2 == null || (executors = engagementContext2.getExecutors()) == null || (state = executors.getState()) == null) {
                    return;
                }
                state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m204invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m204invoke() {
                        String url;
                        RichContent richContent4 = TextModalViewModel.this.interaction.getRichContent();
                        if (richContent4 == null || (url = richContent4.getUrl()) == null) {
                            return;
                        }
                        TextModalViewModel textModalViewModel = TextModalViewModel.this;
                        Bitmap image = PrefetchManager.INSTANCE.getImage(url);
                        if (image != null) {
                            textModalViewModel.isWiderImage = image.getWidth() > 1000;
                            textModalViewModel.noteHeaderEvent.postValue(image);
                        }
                    }
                });
            } catch (Exception unused) {
                Log.w(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Attempting backup.");
                try {
                    Provider provider3 = (Provider) DependencyProvider.INSTANCE.getLookup().get(AndroidSharedPrefDataStore.class);
                    if (provider3 == null) {
                        throw new MissingProviderException("Provider is not registered: " + AndroidSharedPrefDataStore.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
                    }
                    Object obj4 = provider3.get();
                    if (obj4 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.platform.AndroidSharedPrefDataStore");
                    }
                    Object objFromJson = JsonConverter.INSTANCE.fromJson(((AndroidSharedPrefDataStore) obj4).getString("APPTENTIVE", "interaction_backup", ""), TextModalInteraction.class);
                    if (objFromJson == null) {
                        throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.textmodal.TextModalInteraction");
                    }
                    TextModalInteraction textModalInteraction = (TextModalInteraction) objFromJson;
                    String id = textModalInteraction.getId();
                    String title = textModalInteraction.getTitle();
                    String body = textModalInteraction.getBody();
                    RichContent richContent4 = textModalInteraction.getRichContent();
                    List<Map<String, Object>> actions2 = textModalInteraction.getActions();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(actions2, 10));
                    Iterator<T> it = actions2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new DefaultTextModalActionConverter().convert((Map) it.next()));
                    }
                    textModalModel = new TextModalModel(id, title, body, 0, richContent4, arrayList2, 8, null);
                } catch (Exception e) {
                    Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Error creating ViewModel. Backup failed.", e);
                    throw e;
                }
            }
        } catch (Exception e2) {
            Log.e(LogTags.INSTANCE.getINTERACTIONS(), "Provider is not registered, could not create engagement context", e2);
            this.dismissInteraction.postValue(Unit.INSTANCE);
            engagementContext = null;
        }
    }

    public final LiveEvent<Unit> getDismissInteraction() {
        return this.dismissInteraction;
    }

    public final int getMaxHeight() {
        return this.maxHeight;
    }

    public final Spanned getTitle() {
        return this.title;
    }

    public final Spanned getMessage() {
        return this.message;
    }

    public final String getAlternateText() {
        return this.alternateText;
    }

    public final List<ActionModel> getActions() {
        return this.actions;
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final void setOnDismiss(Function0<Unit> function0) {
        this.onDismiss = function0;
    }

    public final LiveData<Bitmap> getNoteHeaderBitmapStream() {
        return this.noteHeaderBitmapStream;
    }

    public final void onCancel() {
        Executors executors;
        Executor state;
        EngagementContext engagementContext = this.context;
        if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (state = executors.getState()) == null) {
            return;
        }
        state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.onCancel.1
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m213invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m213invoke() {
                TextModalViewModel.engageCodePoint$default(TextModalViewModel.this, "cancel", null, null, 6, null);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void engageCodePoint$default(TextModalViewModel textModalViewModel, String str, Map map, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        textModalViewModel.engageCodePoint(str, map, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void engageCodePoint(String codePoint, Map<String, ? extends Object> data, String actionId) {
        EngagementContext engagementContext = this.context;
        if (engagementContext != null) {
            EngagementContext.engage$default(engagementContext, Event.INSTANCE.internal(codePoint, "TextModal"), this.interaction.getId(), data, null, null, actionId != null ? MapsKt.mapOf(TuplesKt.to(this.interaction.getId(), SetsKt.setOf(new InteractionResponse.IdResponse(actionId)))) : null, 24, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Function0<Unit> createActionCallback(final TextModalModel.Action action, final int index) throws NoWhenBranchMatchedException {
        if (action instanceof TextModalModel.Action.Dismiss) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m207invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m207invoke() {
                    Executors executors;
                    Executor state;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (state = executors.getState()) == null) {
                        return;
                    }
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m208invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m208invoke() {
                            Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Note dismissed");
                            textModalViewModel.engageCodePoint("dismiss", Companion.createEventData$default(TextModalViewModel.INSTANCE, action2, i, null, 4, null), action2.getId());
                        }
                    });
                }
            };
        }
        if (action instanceof TextModalModel.Action.Invoke) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m209invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m209invoke() {
                    Executors executors;
                    Executor state;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (state = executors.getState()) == null) {
                        return;
                    }
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m210invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m210invoke() {
                            Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Note action invoked");
                            textModalViewModel.engageCodePoint(TextModalViewModel.CODE_POINT_INTERACTION, TextModalViewModel.INSTANCE.createEventData(action2, i, textModalViewModel.context.engage(((TextModalModel.Action.Invoke) action2).getInvocations())), action2.getId());
                        }
                    });
                }
            };
        }
        if (action instanceof TextModalModel.Action.Event) {
            return new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m211invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m211invoke() {
                    Executors executors;
                    Executor state;
                    EngagementContext engagementContext = TextModalViewModel.this.context;
                    if (engagementContext == null || (executors = engagementContext.getExecutors()) == null || (state = executors.getState()) == null) {
                        return;
                    }
                    final TextModalViewModel textModalViewModel = TextModalViewModel.this;
                    final TextModalModel.Action action2 = action;
                    final int i = index;
                    state.execute(new Function0<Unit>() { // from class: apptentive.com.android.feedback.textmodal.TextModalViewModel.createActionCallback.3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m212invoke();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m212invoke() {
                            Log.i(LogTags.INSTANCE.getINTERACTIONS(), "Note event engaged");
                            textModalViewModel.engageCodePoint(TextModalViewModel.CODE_POINT_EVENT, TextModalViewModel.INSTANCE.createEventData(action2, i, EngagementContext.engage$default(textModalViewModel.context, ((TextModalModel.Action.Event) action2).getEvent(), textModalViewModel.interaction.getId(), null, null, null, null, 60, null)), action2.getId());
                        }
                    });
                }
            };
        }
        throw new NoWhenBranchMatchedException();
    }

    public final ImageView.ScaleType getImageScaleType() {
        boolean z = this.isWiderImage;
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getImageScaleTypeFromConfig(z, layoutOptions);
    }

    public final ViewGroup.LayoutParams getLayoutParams(LinearLayout.LayoutParams currentLayoutParams, int imageHeight) {
        Intrinsics.checkNotNullParameter(currentLayoutParams, "currentLayoutParams");
        boolean z = this.isWiderImage;
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getLayoutParamsForTheImagePositioning(z, currentLayoutParams, imageHeight, layoutOptions);
    }

    public final int getPadding(float paddingFromDimen) {
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getPaddingForTheImagePositioning(paddingFromDimen, layoutOptions);
    }

    public final int getModalHeight(int maxModalHeight, int defaultModalHeight) {
        return RichPromptsHelperKt.getAdjustedModalHeight(maxModalHeight, defaultModalHeight, this.maxHeight);
    }

    public final float getScalingFactor(float deviceDensity) {
        Integer num = this.scale;
        if (num == null) {
            return 1.0f;
        }
        if (num != null && num.intValue() == 0) {
            return 1.0f;
        }
        return this.scale.intValue() / getDeviceDensity(deviceDensity);
    }

    private final float getDeviceDensity(float deviceDensity) {
        return RichPromptsHelperKt.getAdjustedDeviceDensity(deviceDensity);
    }

    public final int getAlternateTextGravity() {
        LayoutOptions layoutOptions = this.scaleType;
        if (layoutOptions == null) {
            layoutOptions = LayoutOptions.FULL_WIDTH;
        }
        return RichPromptsHelperKt.getAlternateTextGravity(layoutOptions);
    }

    /* JADX INFO: compiled from: TextModalViewModel.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bR\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "", "title", "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "DismissActionModel", "OtherActionModel", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$DismissActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$OtherActionModel;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static abstract class ActionModel {
        private final Function0<Unit> callback;
        private final String title;

        public /* synthetic */ ActionModel(String str, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, function0);
        }

        /* JADX INFO: compiled from: TextModalViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u0086\u0002J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$OtherActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "title", "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "invoke", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class OtherActionModel extends ActionModel {
            private final Function0<Unit> callback;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ OtherActionModel copy$default(OtherActionModel otherActionModel, String str, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = otherActionModel.getTitle();
                }
                if ((i & 2) != 0) {
                    function0 = otherActionModel.getCallback();
                }
                return otherActionModel.copy(str, function0);
            }

            public final String component1() {
                return getTitle();
            }

            public final Function0<Unit> component2() {
                return getCallback();
            }

            public final OtherActionModel copy(String title, Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return new OtherActionModel(title, callback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OtherActionModel)) {
                    return false;
                }
                OtherActionModel otherActionModel = (OtherActionModel) other;
                return Intrinsics.areEqual(getTitle(), otherActionModel.getTitle()) && Intrinsics.areEqual(getCallback(), otherActionModel.getCallback());
            }

            public int hashCode() {
                return (getTitle().hashCode() * 31) + getCallback().hashCode();
            }

            public String toString() {
                return "OtherActionModel(title=" + getTitle() + ", callback=" + getCallback() + ')';
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            public Function0<Unit> getCallback() {
                return this.callback;
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            public String getTitle() {
                return this.title;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OtherActionModel(String str, Function0<Unit> function0) {
                super(str, function0, null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(function0, "callback");
                this.title = str;
                this.callback = function0;
            }

            public final void invoke() {
                getCallback().invoke();
            }
        }

        private ActionModel(String str, Function0<Unit> function0) {
            this.title = str;
            this.callback = function0;
        }

        public Function0<Unit> getCallback() {
            return this.callback;
        }

        public String getTitle() {
            return this.title;
        }

        /* JADX INFO: compiled from: TextModalViewModel.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006H\u0086\u0002J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\f\u0012\u0004\u0012\u00020\u00060\u0005j\u0002`\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel$DismissActionModel;", "Lapptentive/com/android/feedback/textmodal/TextModalViewModel$ActionModel;", "title", "", "callback", "Lkotlin/Function0;", "", "Lapptentive/com/android/core/Callback;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getCallback", "()Lkotlin/jvm/functions/Function0;", "getTitle", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "invoke", "toString", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final /* data */ class DismissActionModel extends ActionModel {
            private final Function0<Unit> callback;
            private final String title;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ DismissActionModel copy$default(DismissActionModel dismissActionModel, String str, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = dismissActionModel.getTitle();
                }
                if ((i & 2) != 0) {
                    function0 = dismissActionModel.getCallback();
                }
                return dismissActionModel.copy(str, function0);
            }

            public final String component1() {
                return getTitle();
            }

            public final Function0<Unit> component2() {
                return getCallback();
            }

            public final DismissActionModel copy(String title, Function0<Unit> callback) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(callback, "callback");
                return new DismissActionModel(title, callback);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof DismissActionModel)) {
                    return false;
                }
                DismissActionModel dismissActionModel = (DismissActionModel) other;
                return Intrinsics.areEqual(getTitle(), dismissActionModel.getTitle()) && Intrinsics.areEqual(getCallback(), dismissActionModel.getCallback());
            }

            public int hashCode() {
                return (getTitle().hashCode() * 31) + getCallback().hashCode();
            }

            public String toString() {
                return "DismissActionModel(title=" + getTitle() + ", callback=" + getCallback() + ')';
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            public Function0<Unit> getCallback() {
                return this.callback;
            }

            @Override // apptentive.com.android.feedback.textmodal.TextModalViewModel.ActionModel
            public String getTitle() {
                return this.title;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public DismissActionModel(String str, Function0<Unit> function0) {
                super(str, function0, null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(function0, "callback");
                this.title = str;
                this.callback = function0;
            }

            public final void invoke() {
                getCallback().invoke();
            }
        }
    }

    /* JADX INFO: compiled from: TextModalViewModel.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J2\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lapptentive/com/android/feedback/textmodal/TextModalViewModel$Companion;", "", "()V", "CODE_POINT_CANCEL", "", "CODE_POINT_DISMISS", "CODE_POINT_EVENT", "CODE_POINT_INTERACTION", "DATA_ACTION_ID", "DATA_ACTION_INTERACTION_ID", "DATA_ACTION_LABEL", "DATA_ACTION_POSITION", "MAX_IMAGE_WIDTH", "", "createEventData", "", "action", "Lapptentive/com/android/feedback/textmodal/TextModalModel$Action;", "actionPosition", "engagementResult", "Lapptentive/com/android/feedback/EngagementResult;", "apptentive-notes_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        static /* synthetic */ Map createEventData$default(Companion companion, TextModalModel.Action action, int i, EngagementResult engagementResult, int i2, Object obj) {
            if ((i2 & 4) != 0) {
                engagementResult = null;
            }
            return companion.createEventData(action, i, engagementResult);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, Object> createEventData(TextModalModel.Action action, int actionPosition, EngagementResult engagementResult) {
            if (engagementResult != null) {
                EngagementResult.InteractionShown interactionShown = engagementResult instanceof EngagementResult.InteractionShown ? (EngagementResult.InteractionShown) engagementResult : null;
                return MapsKt.mapOf(new Pair[]{TuplesKt.to(TextModalViewModel.DATA_ACTION_ID, action.getId()), TuplesKt.to("label", action.getLabel()), TuplesKt.to(TextModalViewModel.DATA_ACTION_POSITION, Integer.valueOf(actionPosition)), TuplesKt.to(TextModalViewModel.DATA_ACTION_INTERACTION_ID, interactionShown != null ? interactionShown.getInteractionId() : null)});
            }
            return MapsKt.mapOf(new Pair[]{TuplesKt.to(TextModalViewModel.DATA_ACTION_ID, action.getId()), TuplesKt.to("label", action.getLabel()), TuplesKt.to(TextModalViewModel.DATA_ACTION_POSITION, Integer.valueOf(actionPosition))});
        }
    }
}
