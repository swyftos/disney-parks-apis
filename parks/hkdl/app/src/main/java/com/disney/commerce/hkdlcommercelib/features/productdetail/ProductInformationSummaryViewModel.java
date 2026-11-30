package com.disney.commerce.hkdlcommercelib.features.productdetail;

import android.annotation.SuppressLint;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\tR2\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR5\u0010\u000f\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0014\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\rR-\u0010\u0015\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\u000e8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R*\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\rR-\u0010\u0018\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\u000e8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R*\u0010\u001a\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\rR-\u0010\u001b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00130\u000e8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0010\u001a\u0004\b\u001c\u0010\u0012R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\rR#\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u000e8\u0006¢\u0006\f\n\u0004\b \u0010\u0010\u001a\u0004\b!\u0010\u0012¨\u0006#"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel;", "Landroidx/lifecycle/r1;", "<init>", "()V", C4Constants.LogDomain.DEFAULT, "containerDisplayModelJsonString", "displayModelListJsonString", C4Constants.LogDomain.DEFAULT, "initDisplayModelWithJsonString", "(Ljava/lang/String;Ljava/lang/String;)V", "Lln0/d0;", "Lkotlin/Triple;", "_toolbar", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "toolbar", "Lkotlinx/coroutines/flow/StateFlow;", "getToolbar", "()Lkotlinx/coroutines/flow/StateFlow;", "Lkotlin/Pair;", "_title", "title", "getTitle", "_subtitle", "subtitle", "getSubtitle", "_remark", "remark", "getRemark", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryItemDisplayModel;", "_displayModelList", "displayModelList", "getDisplayModelList", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nProductInformationSummaryViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductInformationSummaryViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,84:1\n32#2:85\n69#2,2:86\n*S KotlinDebug\n*F\n+ 1 ProductInformationSummaryViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel\n*L\n22#1:85\n23#1:86,2\n*E\n"})
public final class ProductInformationSummaryViewModel extends r1 {
    private static final u1.c Factory;
    private final ln0.d0<List<ProductInformationSummaryItemDisplayModel>> _displayModelList;
    private final ln0.d0<Pair<String, String>> _remark;
    private final ln0.d0<Pair<String, String>> _subtitle;
    private final ln0.d0<Pair<String, String>> _title;
    private final ln0.d0<Triple<String, String, String>> _toolbar;
    private final StateFlow<List<ProductInformationSummaryItemDisplayModel>> displayModelList;
    private final StateFlow<Pair<String, String>> remark;
    private final StateFlow<Pair<String, String>> subtitle;
    private final StateFlow<Pair<String, String>> title;
    private final StateFlow<Triple<String, String, String>> toolbar;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/productdetail/ProductInformationSummaryViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroidx/lifecycle/u1$c;", "Factory", "Landroidx/lifecycle/u1$c;", "getFactory", "()Landroidx/lifecycle/u1$c;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final u1.c getFactory() {
            return ProductInformationSummaryViewModel.Factory;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryViewModel$initDisplayModelWithJsonString$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryViewModel$initDisplayModelWithJsonString$1", f = "ProductInformationSummaryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $containerDisplayModelJsonString;
        final /* synthetic */ String $displayModelListJsonString;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ ProductInformationSummaryViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, ProductInformationSummaryViewModel productInformationSummaryViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$containerDisplayModelJsonString = str;
            this.$displayModelListJsonString = str2;
            this.this$0 = productInformationSummaryViewModel;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$containerDisplayModelJsonString, this.$displayModelListJsonString, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$containerDisplayModelJsonString;
            String str2 = this.$displayModelListJsonString;
            ProductInformationSummaryViewModel productInformationSummaryViewModel = this.this$0;
            try {
                Result.Companion companion = Result.Companion;
                Object objFromJson = GsonInstrumentation.fromJson(new Gson(), str, new com.google.common.reflect.f<ProductInformationSummaryContainerDisplayModel>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryViewModel$initDisplayModelWithJsonString$1$1$containerDisplayModelType$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                ProductInformationSummaryContainerDisplayModel productInformationSummaryContainerDisplayModel = (ProductInformationSummaryContainerDisplayModel) objFromJson;
                productInformationSummaryViewModel._toolbar.setValue(new Triple(productInformationSummaryContainerDisplayModel.getToolbarLabel(), AutomationID.GENERAL_CON_HEADER_BTN_BACK.getValue(), AutomationID.GENERAL_CON_HEADER_LBL_TITLE.getValue()));
                productInformationSummaryViewModel._title.setValue(new Pair(productInformationSummaryContainerDisplayModel.getTitle(), AutomationID.GENERAL_CON_SHOW_TIME_LBL_TITLE.getValue()));
                productInformationSummaryViewModel._subtitle.setValue(new Pair(productInformationSummaryContainerDisplayModel.getSubtitle(), AutomationID.GENERAL_CON_SHOW_TIME_LBL_DESCR.getValue()));
                productInformationSummaryViewModel._remark.setValue(new Pair(productInformationSummaryContainerDisplayModel.getRemark(), AutomationID.GENERAL_CON_SHOW_TIME_REMARK.getValue()));
                Object objFromJson2 = GsonInstrumentation.fromJson(new Gson(), str2, new com.google.common.reflect.f<List<? extends ProductInformationSummaryItemDisplayModel>>() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.ProductInformationSummaryViewModel$initDisplayModelWithJsonString$1$1$listOfDisplayModelType$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                productInformationSummaryViewModel._displayModelList.setValue((List) objFromJson2);
                Result.constructor-impl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        t5.c cVar = new t5.c();
        cVar.a(Reflection.getOrCreateKotlinClass(ProductInformationSummaryViewModel.class), new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.productdetail.l0
            public final Object invoke(Object obj) {
                return ProductInformationSummaryViewModel.Factory$lambda$0$0((t5.a) obj);
            }
        });
        Factory = cVar.b();
    }

    @Inject
    public ProductInformationSummaryViewModel() {
        ln0.d0<Triple<String, String, String>> d0VarA = s0.a(new Triple((Object) null, (Object) null, (Object) null));
        this._toolbar = d0VarA;
        this.toolbar = d0VarA;
        ln0.d0<Pair<String, String>> d0VarA2 = s0.a(new Pair((Object) null, (Object) null));
        this._title = d0VarA2;
        this.title = d0VarA2;
        ln0.d0<Pair<String, String>> d0VarA3 = s0.a(new Pair((Object) null, (Object) null));
        this._subtitle = d0VarA3;
        this.subtitle = d0VarA3;
        ln0.d0<Pair<String, String>> d0VarA4 = s0.a(new Pair((Object) null, (Object) null));
        this._remark = d0VarA4;
        this.remark = d0VarA4;
        ln0.d0<List<ProductInformationSummaryItemDisplayModel>> d0VarA5 = s0.a(CollectionsKt.emptyList());
        this._displayModelList = d0VarA5;
        this.displayModelList = d0VarA5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProductInformationSummaryViewModel Factory$lambda$0$0(t5.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
        return new ProductInformationSummaryViewModel();
    }

    public final StateFlow<List<ProductInformationSummaryItemDisplayModel>> getDisplayModelList() {
        return this.displayModelList;
    }

    public final StateFlow<Pair<String, String>> getRemark() {
        return this.remark;
    }

    public final StateFlow<Pair<String, String>> getSubtitle() {
        return this.subtitle;
    }

    public final StateFlow<Pair<String, String>> getTitle() {
        return this.title;
    }

    public final StateFlow<Triple<String, String, String>> getToolbar() {
        return this.toolbar;
    }

    @SuppressLint({"VisibleForTests"})
    public final void initDisplayModelWithJsonString(String containerDisplayModelJsonString, String displayModelListJsonString) {
        Intrinsics.checkNotNullParameter(containerDisplayModelJsonString, "containerDisplayModelJsonString");
        Intrinsics.checkNotNullParameter(displayModelListJsonString, "displayModelListJsonString");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(containerDisplayModelJsonString, displayModelListJsonString, this, null), 3, (Object) null);
    }
}
