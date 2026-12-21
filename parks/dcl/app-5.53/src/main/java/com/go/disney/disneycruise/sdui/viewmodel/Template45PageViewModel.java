package com.go.disney.disneycruise.sdui.viewmodel;

import android.content.SharedPreferences;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.viewmodel.AtHomeExploreHomeViewModel;
import com.go.disney.disneycruise.common.model.sdui.Template414;
import com.go.disney.disneycruise.common.model.sdui.templates.Template;
import com.go.disney.disneycruise.common.model.sdui.templates.Template45;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.Template45PageScreenState;
import com.google.gson.JsonParseException;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: Template45PageViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u000eJ\u0006\u0010\u0016\u001a\u00020\u0014J\u0010\u0010\u0017\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0012\u0010\u001a\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0002J\u0006\u0010\u001c\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/sdui/viewmodel/Template45PageViewModel;", "Landroidx/lifecycle/ViewModel;", "preferences", "Landroid/content/SharedPreferences;", "<init>", "(Landroid/content/SharedPreferences;)V", "_screenStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/sdui/view/Template45PageScreenState;", "screenStateLiveData", "Landroidx/lifecycle/LiveData;", "getScreenStateLiveData", "()Landroidx/lifecycle/LiveData;", "_deepLink", "", "deepLink", "getDeepLink", "template45", "Lcom/go/disney/disneycruise/common/model/sdui/templates/Template45;", "init", "", "getJsonContentFromPreferences", "onBackPressed", "handleAction", OnBoardMetricsAnalyticsConstants.ACTION, "Lcom/go/disney/disneycruise/common/model/sdui/Template414;", "navigateToRoute", "path", "resetDeeplink", "Companion", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public class Template45PageViewModel extends ViewModel {
    private MutableLiveData<String> _deepLink;
    private MutableLiveData<Template45PageScreenState> _screenStateLiveData;
    private final LiveData<String> deepLink;
    private final SharedPreferences preferences;
    private final LiveData<Template45PageScreenState> screenStateLiveData;
    private Template45 template45;
    public static final int $stable = 8;

    public final void onBackPressed() {
    }

    @Inject
    public Template45PageViewModel(@Named(AtHomeExploreHomeViewModel.PREF_NAV_ITEMS) SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "preferences");
        this.preferences = sharedPreferences;
        MutableLiveData<Template45PageScreenState> mutableLiveData = new MutableLiveData<>();
        this._screenStateLiveData = mutableLiveData;
        this.screenStateLiveData = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._deepLink = mutableLiveData2;
        this.deepLink = mutableLiveData2;
        this._screenStateLiveData.setValue(new Template45PageScreenState.Loading(null, 1, null));
    }

    public final LiveData<Template45PageScreenState> getScreenStateLiveData() {
        return this.screenStateLiveData;
    }

    public final LiveData<String> getDeepLink() {
        return this.deepLink;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: Template45PageViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.sdui.viewmodel.Template45PageViewModel$init$1", f = "Template45PageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTemplate45PageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Template45PageViewModel.kt\ncom/go/disney/disneycruise/sdui/viewmodel/Template45PageViewModel$init$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,90:1\n1#2:91\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $jsonContent;
        int label;
        final /* synthetic */ Template45PageViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Template45PageViewModel template45PageViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$jsonContent = str;
            this.this$0 = template45PageViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$jsonContent, this.this$0, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonParseException */
        public final Object invokeSuspend(Object obj) throws JsonParseException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                Template templateFromJson = GenericSectionsMapper.getTemplateFromJson(this.$jsonContent);
                if (templateFromJson != null) {
                    if (!(templateFromJson instanceof Template45)) {
                        templateFromJson = null;
                    }
                    if (templateFromJson != null) {
                        this.this$0.template45 = (Template45) templateFromJson;
                    }
                }
                Template45 template45 = this.this$0.template45;
                List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template45 != null ? template45.getSections() : null, null, 2, null);
                Template45 template46 = this.this$0.template45;
                String title = template46 != null ? template46.getTitle() : null;
                Template45 template47 = this.this$0.template45;
                this.this$0._screenStateLiveData.setValue(new Template45PageScreenState.Success(listMapTemplatesListIntoRmsList$default, title, template47 != null ? template47.getTheme() : null));
            } catch (Exception unused) {
                this.this$0._screenStateLiveData.setValue(new Template45PageScreenState.Error(null, 1, null));
            }
            return Unit.INSTANCE;
        }
    }

    public final void init() {
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(getJsonContentFromPreferences(), this, null), 3, (Object) null);
    }

    public final String getJsonContentFromPreferences() {
        String string = this.preferences.getString(AtHomeExploreHomeViewModel.NAV_ITEMS, "");
        return string == null ? "" : string;
    }

    public final void handleAction(Template414 action) {
        if (Intrinsics.areEqual(action != null ? action.getType() : null, OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK)) {
            navigateToRoute(action.getValue());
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
}
