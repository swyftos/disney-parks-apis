package com.go.disney.disneycruise.athome.viewmodel;

import android.net.Uri;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.common.model.ActionEvent;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.common.model.sdui.templates.Template42;
import com.go.disney.disneycruise.common.utils.DeeplinkUtils;
import com.go.disney.disneycruise.contentpage.data.ContentRepository;
import com.go.disney.disneycruise.data.model.Resource;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.Template42PageScreenState;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: AtHomeContentViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0015J\u0010\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ\u0012\u0010\u001b\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010H\u0002J\u0006\u0010\u001d\u001a\u00020\u0015J\u0010\u0010\u001e\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0010\u0010!\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010 J\u0010\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010 R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006&"}, d2 = {"Lcom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModel;", "Landroidx/lifecycle/ViewModel;", "analytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "contentRepository", "Lcom/go/disney/disneycruise/contentpage/data/ContentRepository;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;Lcom/go/disney/disneycruise/contentpage/data/ContentRepository;)V", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/Template42PageScreenState;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "lastContentId", "", "_deepLink", "deepLink", "getDeepLink", "init", "", AnalyticsConstants.EVENT_ID, "reload", "onActionEvent", "actionEvent", "Lcom/go/disney/disneycruise/common/model/ActionEvent;", "navigateToRoute", "path", "resetDeeplink", "onVisibleItemEvent", "presentationAnalytics", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template415;", "trackState", "stateAnalytics", "trackDismissAnalytics", "dismissAnalytics", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nAtHomeContentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AtHomeContentViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModel\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,169:1\n216#2,2:170\n*S KotlinDebug\n*F\n+ 1 AtHomeContentViewModel.kt\ncom/go/disney/disneycruise/athome/viewmodel/AtHomeContentViewModel\n*L\n90#1:170,2\n*E\n"})
public final class AtHomeContentViewModel extends ViewModel {
    public static final String ACTIVITY_TYPE = "activity-type";
    public static final String URL = "url";
    public static final String VIDEO_ANALYTICS_ACTION = "analyticsAction";
    public static final String VIDEO_ANALYTICS_TYPE = "analyticsType";
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<Template42PageScreenState> _screenStateLiveData;
    private final AtHomeAnalytics analytics;
    private final ContentRepository contentRepository;
    private final LiveData<String> deepLink;
    private String lastContentId;
    public static final int $stable = 8;

    @Inject
    public AtHomeContentViewModel(AtHomeAnalytics atHomeAnalytics, ContentRepository contentRepository) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "analytics");
        Intrinsics.checkNotNullParameter(contentRepository, "contentRepository");
        this.analytics = atHomeAnalytics;
        this.contentRepository = contentRepository;
        this._screenStateLiveData = new MutableLiveData<>();
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this._deepLink = mutableLiveData;
        this.deepLink = mutableLiveData;
        this._screenStateLiveData.setValue(new Template42PageScreenState.Loading(null, 1, null));
    }

    public final LiveData<Template42PageScreenState> getScreenStateLiveData() {
        return this._screenStateLiveData;
    }

    public final LiveData<String> getDeepLink() {
        return this.deepLink;
    }

    public final void init(String id) {
        Intrinsics.checkNotNullParameter(id, AnalyticsConstants.EVENT_ID);
        this.lastContentId = id;
        this._screenStateLiveData.setValue(new Template42PageScreenState.Loading(null, 1, null));
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(id, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: AtHomeContentViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel$init$1", f = "AtHomeContentViewModel.kt", i = {}, l = {DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL, DelegateType.UPCOMING_VOYAGE_STATEROOM_DETAIL}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AtHomeContentViewModel.this.new AnonymousClass1(this.$id, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
        
            if (((kotlinx.coroutines.flow.Flow) r5).collect(r1, r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ContentRepository contentRepository = AtHomeContentViewModel.this.contentRepository;
                String str = this.$id;
                this.label = 1;
                obj = contentRepository.getContentPage(str, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            final AtHomeContentViewModel atHomeContentViewModel = AtHomeContentViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.go.disney.disneycruise.athome.viewmodel.AtHomeContentViewModel.init.1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Resource<Template42>) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Resource<Template42> resource, Continuation<? super Unit> continuation) {
                    Template42 data = resource.getData();
                    if (data == null) {
                        atHomeContentViewModel._screenStateLiveData.setValue(new Template42PageScreenState.Error(null, 1, null));
                        return Unit.INSTANCE;
                    }
                    try {
                        atHomeContentViewModel._screenStateLiveData.setValue(new Template42PageScreenState.Success(GenericSectionsMapper.mapTemplatesListIntoRmsList$default(data.getSections(), null, 2, null), data.getHeader(), data.getTheme(), data.getStateAnalytics(), data.getDismissAnalytics()));
                    } catch (Exception unused) {
                        atHomeContentViewModel._screenStateLiveData.setValue(new Template42PageScreenState.Error(null, 1, null));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 2;
        }
    }

    public final void reload() {
        String str = this.lastContentId;
        if (str != null) {
            init(str);
        }
    }

    public final void onActionEvent(ActionEvent actionEvent) {
        if (actionEvent != null) {
            if (ActionEvent.ActionType.DEEPLINK == actionEvent.getActionType()) {
                HashMap map = new HashMap();
                if (StringsKt.contains$default(actionEvent.getDeepLink(), "nativeVideoPlayer", false, 2, (Object) null)) {
                    map.put("url", Uri.parse(actionEvent.getDeepLink()).getQueryParameter("url"));
                    map.put(VIDEO_ANALYTICS_ACTION, actionEvent.getAnalyticsAction());
                    map.put(VIDEO_ANALYTICS_TYPE, actionEvent.getAnalyticsType());
                    Map<String, String> analyticsParams = actionEvent.getAnalyticsParams();
                    if (analyticsParams != null) {
                        for (Map.Entry<String, String> entry : analyticsParams.entrySet()) {
                            map.put(entry.getKey(), entry.getValue());
                        }
                    }
                    navigateToRoute(DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map));
                } else if (StringsKt.contains$default(actionEvent.getDeepLink(), "athome/hybridflow/bookables", false, 2, (Object) null)) {
                    String deepLink = actionEvent.getDeepLink();
                    String str = File.separator;
                    List listSplit$default = StringsKt.split$default(deepLink, new String[]{str}, false, 0, 6, (Object) null);
                    List list = listSplit$default;
                    if (list != null && !list.isEmpty()) {
                        map.put("activity-type", CollectionsKt.last(listSplit$default));
                        StringsKt.replace$default(actionEvent.getDeepLink(), str + CollectionsKt.last(listSplit$default), "", false, 4, (Object) null);
                    }
                    Intrinsics.checkNotNullExpressionValue(str, "separator");
                    navigateToRoute(DeeplinkUtils.buildDeepLink(StringsKt.replace$default(CollectionsKt.joinToString$default(listSplit$default, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), str + CollectionsKt.last(listSplit$default), "", false, 4, (Object) null), map));
                } else if (StringsKt.contains$default(actionEvent.getDeepLink(), "athome/hybridflow", false, 2, (Object) null)) {
                    map.put("url", Uri.parse(actionEvent.getDeepLink()).getQueryParameter("url"));
                    navigateToRoute(DeeplinkUtils.buildDeepLink(actionEvent.getDeepLink(), map));
                } else {
                    navigateToRoute(actionEvent.getDeepLink());
                }
            }
            if (actionEvent.getAnalyticsParams() != null) {
                AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(actionEvent.getAnalyticsParams());
                String analyticsAction = actionEvent.getAnalyticsAction();
                if (analyticsAction == null) {
                    analyticsAction = "";
                }
                analyticsBuilderAddContextData.trackAction(analyticsAction);
            }
        }
    }

    private final void navigateToRoute(String path) {
        if (path != null) {
            this._deepLink.setValue(path);
        }
    }

    public final void resetDeeplink() {
        this._deepLink.setValue((Object) null);
    }

    public final void onVisibleItemEvent(Template415 presentationAnalytics) {
        if (presentationAnalytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderCreateBasicAnalytics = this.analytics.createBasicAnalytics();
            Map<String, String> data = presentationAnalytics.getData();
            if (data == null) {
                data = MapsKt.emptyMap();
            }
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = analyticsBuilderCreateBasicAnalytics.addContextData(data);
            String value = presentationAnalytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackAction(value);
        }
    }

    public final void trackState(Template415 stateAnalytics) {
        if (stateAnalytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(stateAnalytics.getData());
            String value = stateAnalytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackState(value);
        }
    }

    public final void trackDismissAnalytics(Template415 dismissAnalytics) {
        if (dismissAnalytics != null) {
            AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = this.analytics.createBasicAnalytics().addContextData(dismissAnalytics.getData());
            String value = dismissAnalytics.getValue();
            if (value == null) {
                value = "";
            }
            analyticsBuilderAddContextData.trackAction(value);
        }
    }
}
