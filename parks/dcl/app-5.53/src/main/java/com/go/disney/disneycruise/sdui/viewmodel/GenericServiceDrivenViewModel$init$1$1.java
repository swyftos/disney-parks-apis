package com.go.disney.disneycruise.sdui.viewmodel;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.model.sdui.templates.Template38;
import com.go.disney.disneycruise.common.model.sdui.templates.Template415;
import com.go.disney.disneycruise.sdui.analytics.GenericServiceDrivenAnalytics;
import com.go.disney.disneycruise.sdui.model.GenericSectionsMapper;
import com.go.disney.disneycruise.sdui.view.GenericServiceDrivenScreenState;
import com.google.gson.JsonParseException;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GenericServiceDrivenViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.sdui.viewmodel.GenericServiceDrivenViewModel$init$1$1", f = "GenericServiceDrivenViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nGenericServiceDrivenViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericServiceDrivenViewModel.kt\ncom/go/disney/disneycruise/sdui/viewmodel/GenericServiceDrivenViewModel$init$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,145:1\n1#2:146\n*E\n"})
final class GenericServiceDrivenViewModel$init$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $jsonContent;
    int label;
    final /* synthetic */ GenericServiceDrivenViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GenericServiceDrivenViewModel$init$1$1(GenericServiceDrivenViewModel genericServiceDrivenViewModel, String str, Continuation<? super GenericServiceDrivenViewModel$init$1$1> continuation) {
        super(2, continuation);
        this.this$0 = genericServiceDrivenViewModel;
        this.$jsonContent = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GenericServiceDrivenViewModel$init$1$1(this.this$0, this.$jsonContent, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        String theme;
        Template415 stateAnalytics;
        GenericServiceDrivenAnalytics analytics;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                this.this$0.template38 = GenericSectionsMapper.getPageFromJson(this.$jsonContent);
                Template38 template38 = this.this$0.template38;
                List listMapTemplatesListIntoRmsList$default = GenericSectionsMapper.mapTemplatesListIntoRmsList$default(template38 != null ? template38.getSections() : null, null, 2, null);
                GenericServiceDrivenViewModel genericServiceDrivenViewModel = this.this$0;
                Template38 template39 = genericServiceDrivenViewModel.template38;
                genericServiceDrivenViewModel.findExitVideoAnalytics(template39 != null ? template39.getSections() : null);
                this.this$0._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Success(listMapTemplatesListIntoRmsList$default, null, 2, null));
                Template38 template310 = this.this$0.template38;
                if (template310 != null && (stateAnalytics = template310.getStateAnalytics()) != null && (analytics = this.this$0.getAnalytics()) != null) {
                    analytics.trackAnalytics(stateAnalytics);
                }
                Template38 template311 = this.this$0.template38;
                if (template311 != null && (theme = template311.getTheme()) != null) {
                    this.this$0._theme.setValue(theme);
                }
            } catch (JsonParseException unused) {
                this.this$0._screenStateLiveData.setValue(new GenericServiceDrivenScreenState.Error(null, 1, null));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
