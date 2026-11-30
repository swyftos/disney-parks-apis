package com.disney.commerce.hkdlcommercelib.features.mypurchase;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.s1;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt;
import com.disney.commerce.hkdlcommercelib.models.responses.BaseServiceListResponse;
import com.disney.commerce.hkdlcommercelib.models.responses.MyPurchaseResponse;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.data.model.OnePlatformImportantDetail;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.StandardRemoteAssetsUseCase;
import com.disney.hkdlcore.models.bases.APIResponse;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0003&'(B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\f\u001a\u00020\u0003*\u00020\u0002H\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017R(\u0010\u001a\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR+\u0010\u001d\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\u00048TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel;", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$ViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "output", "consume", "(Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$ViewModel;Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output;)Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$ViewModel;", "reduce", "(Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/model/OnePlatformImportantDetail;", "getImportDetails", "()Ljava/util/Map;", "tncUrl", "cancelPolicyUrl", C4Constants.LogDomain.DEFAULT, "getTncAndCancelPolicyFromUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "Lln0/d0;", "Lkotlin/Pair;", "_tncAndCancelPolicy", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "tncAndCancelPolicy", "Lkotlinx/coroutines/flow/StateFlow;", "getTncAndCancelPolicy", "()Lkotlinx/coroutines/flow/StateFlow;", "defaultViewModel$delegate", "Lkotlin/Lazy;", "getDefaultViewModel", "()Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$ViewModel;", "defaultViewModel", "Input", "Output", "ViewModel", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Deprecated(message = "My purchase is currently using webview")
@SourceDebugExtension({"SMAP\nMyPurchaseViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyPurchaseViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1563#2:109\n1634#2,2:110\n230#2,2:112\n1636#2:114\n*S KotlinDebug\n*F\n+ 1 MyPurchaseViewModel.kt\ncom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel\n*L\n62#1:109\n62#1:110,2\n62#1:112,2\n62#1:114\n*E\n"})
public final class MyPurchaseViewModel extends HKDLBaseViewModel<Input, Output, ViewModel> {
    public static final int $stable = 8;
    private final d0<Pair<String, String>> _tncAndCancelPolicy;

    /* JADX INFO: renamed from: defaultViewModel$delegate, reason: from kotlin metadata */
    private final Lazy defaultViewModel;
    private final StateFlow<Pair<String, String>> tncAndCancelPolicy;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Fetch", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input$Fetch;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class Input {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input$Fetch;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Input;", "<init>", "()V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final class Fetch extends Input {
            public static final int $stable = 0;
            public static final Fetch INSTANCE = new Fetch();

            private Fetch() {
                super(null);
            }
        }

        public /* synthetic */ Input(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Input() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Response", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output$Response;", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class Output {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output$Response;", "Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$Output;", MethodChannelParams.DATA, C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "<init>", "(Ljava/util/List;)V", "getData", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Response extends Output {
            public static final int $stable = 8;
            private final List<MyPurchaseResponse> data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Response(List<MyPurchaseResponse> list) {
                super(null);
                Intrinsics.checkNotNullParameter(list, MethodChannelParams.DATA);
                this.data = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Response copy$default(Response response, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = response.data;
                }
                return response.copy(list);
            }

            public final List<MyPurchaseResponse> component1() {
                return this.data;
            }

            public final Response copy(List<MyPurchaseResponse> data) {
                Intrinsics.checkNotNullParameter(data, MethodChannelParams.DATA);
                return new Response(data);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Response) && Intrinsics.areEqual(this.data, ((Response) other).data);
            }

            public final List<MyPurchaseResponse> getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            public String toString() {
                return "Response(data=" + this.data + ")";
            }
        }

        public /* synthetic */ Output(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Output() {
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel$getTncAndCancelPolicyFromUrl$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel$getTncAndCancelPolicyFromUrl$1", f = "MyPurchaseViewModel.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {99, 102}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-MyPurchaseViewModel$getTncAndCancelPolicyFromUrl$1$1", "$this$launch", "$this$invokeSuspend_u24lambda_u240", "tnc", "$i$a$-runCatching-MyPurchaseViewModel$getTncAndCancelPolicyFromUrl$1$1"}, s = {"L$0", "L$3", "I$0", "L$0", "L$2", "L$3", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $cancelPolicyUrl;
        final /* synthetic */ String $tncUrl;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$tncUrl = str;
            this.$cancelPolicyUrl = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MyPurchaseViewModel.this.new AnonymousClass1(this.$tncUrl, this.$cancelPolicyUrl, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            MyPurchaseViewModel myPurchaseViewModel;
            String str;
            int i;
            Object textFromUrl;
            p0 p0Var;
            MyPurchaseViewModel myPurchaseViewModel2;
            String str2;
            p0 p0Var2 = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        int i3 = this.I$0;
                        p0Var = (p0) this.L$3;
                        str = (String) this.L$2;
                        MyPurchaseViewModel myPurchaseViewModel3 = (MyPurchaseViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        i = i3;
                        textFromUrl = obj;
                        myPurchaseViewModel = myPurchaseViewModel3;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str2 = (String) this.L$3;
                        myPurchaseViewModel2 = (MyPurchaseViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                    }
                    myPurchaseViewModel2._tncAndCancelPolicy.setValue(new Pair(str2, (String) obj));
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                if (MyPurchaseViewModel.this._tncAndCancelPolicy.getValue() != null) {
                    return Unit.INSTANCE;
                }
                myPurchaseViewModel = MyPurchaseViewModel.this;
                String str3 = this.$tncUrl;
                str = this.$cancelPolicyUrl;
                Result.Companion companion = Result.Companion;
                StandardRemoteAssetsUseCase standardRemoteAssetsUseCase = CommerceXKt.commerceResourceManager(myPurchaseViewModel).getStandardRemoteAssetsUseCase();
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = myPurchaseViewModel;
                this.L$2 = str;
                this.L$3 = SpillingKt.nullOutSpilledVariable(p0Var2);
                i = 0;
                this.I$0 = 0;
                this.label = 1;
                textFromUrl = standardRemoteAssetsUseCase.getTextFromUrl(str3, this);
                if (textFromUrl != coroutine_suspended) {
                    p0Var = p0Var2;
                }
                return coroutine_suspended;
                String str4 = (String) textFromUrl;
                StandardRemoteAssetsUseCase standardRemoteAssetsUseCase2 = CommerceXKt.commerceResourceManager(myPurchaseViewModel).getStandardRemoteAssetsUseCase();
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var2);
                this.L$1 = myPurchaseViewModel;
                this.L$2 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$3 = str4;
                this.I$0 = i;
                this.label = 2;
                Object textFromUrl2 = standardRemoteAssetsUseCase2.getTextFromUrl(str, this);
                if (textFromUrl2 != coroutine_suspended) {
                    MyPurchaseViewModel myPurchaseViewModel4 = myPurchaseViewModel;
                    obj = textFromUrl2;
                    myPurchaseViewModel2 = myPurchaseViewModel4;
                    str2 = str4;
                    myPurchaseViewModel2._tncAndCancelPolicy.setValue(new Pair(str2, (String) obj));
                    Result.constructor-impl(Unit.INSTANCE);
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel$reduce$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseViewModel", f = "MyPurchaseViewModel.kt", i = {0, 0}, l = {76}, m = "reduce", n = {"$this$reduce", C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$1"}, v = 1)
    static final class C02491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C02491(Continuation<? super C02491> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyPurchaseViewModel.this.reduce((Input) null, (Continuation<? super Output>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPurchaseViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        d0<Pair<String, String>> d0VarA = s0.a((Object) null);
        this._tncAndCancelPolicy = d0VarA;
        this.tncAndCancelPolicy = d0VarA;
        this.defaultViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.mypurchase.a
            public final Object invoke() {
                return MyPurchaseViewModel.defaultViewModel_delegate$lambda$0(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ViewModel defaultViewModel_delegate$lambda$0(MyPurchaseViewModel myPurchaseViewModel) {
        return new ViewModel(null, null, CommerceXKt.commonResourceManager(myPurchaseViewModel), 3, null);
    }

    public final Map<String, OnePlatformImportantDetail> getImportDetails() {
        return CommerceXKt.getOnePlatformListingsFromJson(CommerceXKt.commerceResourceManager(this)).getImportantDetails();
    }

    public final StateFlow<Pair<String, String>> getTncAndCancelPolicy() {
        return this.tncAndCancelPolicy;
    }

    public final void getTncAndCancelPolicyFromUrl(String tncUrl, String cancelPolicyUrl) {
        Intrinsics.checkNotNullParameter(tncUrl, "tncUrl");
        Intrinsics.checkNotNullParameter(cancelPolicyUrl, "cancelPolicyUrl");
        i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(tncUrl, cancelPolicyUrl, null), 3, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.hkdlcore.viewmodels.HKDLBaseViewModel
    public ViewModel consume(ViewModel viewModel, Output output) throws NoWhenBranchMatchedException {
        HKDLProductCatalog hKDLProductCatalog;
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(output, "output");
        if (!(output instanceof Output.Response)) {
            throw new NoWhenBranchMatchedException();
        }
        List<HKDLProductCatalog> productListFromJson = CommerceXKt.getProductListFromJson(CommerceXKt.commerceResourceManager(this));
        viewModel.setMyPurchase(((Output.Response) output).getData());
        List<MyPurchaseResponse> myPurchase = viewModel.getMyPurchase();
        if (myPurchase != null) {
            List<MyPurchaseResponse> list = myPurchase;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (MyPurchaseResponse myPurchaseResponse : list) {
                Iterator<T> it = productListFromJson.iterator();
                do {
                    if (!it.hasNext()) {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    hKDLProductCatalog = (HKDLProductCatalog) it.next();
                } while (!Intrinsics.areEqual(hKDLProductCatalog.getProductId(), myPurchaseResponse.getProductId()));
                arrayList.add(hKDLProductCatalog);
            }
            viewModel.setMyPurchaseProducts(arrayList);
        }
        return viewModel;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.disney.hkdlcore.viewmodels.HKDLBaseViewModel
    public ViewModel getDefaultViewModel() {
        return (ViewModel) this.defaultViewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.hkdlcore.viewmodels.HKDLBaseViewModel
    public Object reduce(Input input, Continuation<? super Output> continuation) throws NoWhenBranchMatchedException {
        C02491 c02491;
        APIResponse aPIResponse;
        List listEmptyList;
        BaseServiceListResponse baseServiceListResponse;
        if (continuation instanceof C02491) {
            c02491 = (C02491) continuation;
            int i = c02491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02491.label = i - Integer.MIN_VALUE;
            } else {
                c02491 = new C02491(continuation);
            }
        } else {
            c02491 = new C02491(continuation);
        }
        Object objDpaSafeApiCall = c02491.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02491.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDpaSafeApiCall);
            if (!(input instanceof Input.Fetch)) {
                throw new NoWhenBranchMatchedException();
            }
            LocalLoginTokenDataSource.Companion companion = LocalLoginTokenDataSource.Companion;
            Context applicationContext = getApplication().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            String profileA2SAccessToken = companion.getProfileA2SAccessToken(applicationContext);
            aPIResponse = null;
            if (profileA2SAccessToken != null) {
                HKDLBaseFragment<?> fragment = getFragment();
                MyPurchaseViewModel$reduce$response$1 myPurchaseViewModel$reduce$response$1 = new MyPurchaseViewModel$reduce$response$1(this, profileA2SAccessToken, null);
                c02491.L$0 = SpillingKt.nullOutSpilledVariable(input);
                c02491.L$1 = SpillingKt.nullOutSpilledVariable(profileA2SAccessToken);
                c02491.label = 1;
                objDpaSafeApiCall = CommerceXKt.dpaSafeApiCall(fragment, myPurchaseViewModel$reduce$response$1, c02491);
                if (objDpaSafeApiCall == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (aPIResponse != null || (baseServiceListResponse = (BaseServiceListResponse) CommerceXKt.asSuccessOrThrow(aPIResponse)) == null || (listEmptyList = baseServiceListResponse.getData()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new Output.Response(listEmptyList);
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(objDpaSafeApiCall);
        aPIResponse = (APIResponse) objDpaSafeApiCall;
        if (aPIResponse != null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new Output.Response(listEmptyList);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/mypurchase/MyPurchaseViewModel$ViewModel;", C4Constants.LogDomain.DEFAULT, "myPurchase", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/responses/MyPurchaseResponse;", "myPurchaseProducts", "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "manager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "getMyPurchase", "()Ljava/util/List;", "setMyPurchase", "(Ljava/util/List;)V", "getMyPurchaseProducts", "setMyPurchaseProducts", "getManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "setManager", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;)V", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class ViewModel {
        public static final int $stable = 8;
        private HKDLCommonResourceManager manager;
        private List<MyPurchaseResponse> myPurchase;
        private List<HKDLProductCatalog> myPurchaseProducts;

        public ViewModel(List<MyPurchaseResponse> list, List<HKDLProductCatalog> list2, HKDLCommonResourceManager hKDLCommonResourceManager) {
            Intrinsics.checkNotNullParameter(list2, "myPurchaseProducts");
            Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "manager");
            this.myPurchase = list;
            this.myPurchaseProducts = list2;
            this.manager = hKDLCommonResourceManager;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewModel copy$default(ViewModel viewModel, List list, List list2, HKDLCommonResourceManager hKDLCommonResourceManager, int i, Object obj) {
            if ((i & 1) != 0) {
                list = viewModel.myPurchase;
            }
            if ((i & 2) != 0) {
                list2 = viewModel.myPurchaseProducts;
            }
            if ((i & 4) != 0) {
                hKDLCommonResourceManager = viewModel.manager;
            }
            return viewModel.copy(list, list2, hKDLCommonResourceManager);
        }

        public final List<MyPurchaseResponse> component1() {
            return this.myPurchase;
        }

        public final List<HKDLProductCatalog> component2() {
            return this.myPurchaseProducts;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final HKDLCommonResourceManager getManager() {
            return this.manager;
        }

        public final ViewModel copy(List<MyPurchaseResponse> myPurchase, List<HKDLProductCatalog> myPurchaseProducts, HKDLCommonResourceManager manager) {
            Intrinsics.checkNotNullParameter(myPurchaseProducts, "myPurchaseProducts");
            Intrinsics.checkNotNullParameter(manager, "manager");
            return new ViewModel(myPurchase, myPurchaseProducts, manager);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ViewModel)) {
                return false;
            }
            ViewModel viewModel = (ViewModel) other;
            return Intrinsics.areEqual(this.myPurchase, viewModel.myPurchase) && Intrinsics.areEqual(this.myPurchaseProducts, viewModel.myPurchaseProducts) && Intrinsics.areEqual(this.manager, viewModel.manager);
        }

        public final HKDLCommonResourceManager getManager() {
            return this.manager;
        }

        public final List<MyPurchaseResponse> getMyPurchase() {
            return this.myPurchase;
        }

        public final List<HKDLProductCatalog> getMyPurchaseProducts() {
            return this.myPurchaseProducts;
        }

        public int hashCode() {
            List<MyPurchaseResponse> list = this.myPurchase;
            return ((((list == null ? 0 : list.hashCode()) * 31) + this.myPurchaseProducts.hashCode()) * 31) + this.manager.hashCode();
        }

        public final void setManager(HKDLCommonResourceManager hKDLCommonResourceManager) {
            Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "<set-?>");
            this.manager = hKDLCommonResourceManager;
        }

        public final void setMyPurchase(List<MyPurchaseResponse> list) {
            this.myPurchase = list;
        }

        public final void setMyPurchaseProducts(List<HKDLProductCatalog> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.myPurchaseProducts = list;
        }

        public String toString() {
            return "ViewModel(myPurchase=" + this.myPurchase + ", myPurchaseProducts=" + this.myPurchaseProducts + ", manager=" + this.manager + ")";
        }

        public /* synthetic */ ViewModel(List list, List list2, HKDLCommonResourceManager hKDLCommonResourceManager, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, hKDLCommonResourceManager);
        }
    }
}
