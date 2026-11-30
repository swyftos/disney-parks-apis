package com.disney.commerce.hkdlcommercelib.extensions;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponent;
import com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider;
import com.disney.commerce.hkdlcommercelib.di.manager.HKDLCommerceResourceManager;
import com.disney.commerce.hkdlcommercelib.models.ui.HKDLProductCatalog;
import com.disney.commerce.hkdlcommercelib.repos.services.CommerceService;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.model.OnePlatformUiConfig;
import com.disney.hkdlcore.di.managers.CommonResourceStatus;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.models.bases.APIResponse;
import com.disney.hkdlcore.models.bases.APIResponseKt;
import com.disney.hkdlcore.models.bases.UDSErrorResponse;
import com.disney.hkdlcore.viewmodels.HKDLBaseViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseFragment;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import retrofit2.Response;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0003\u001a\u00020\u0004*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u001a\u0016\u0010\u0006\u001a\u00020\u0007*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u001a\u0016\u0010\b\u001a\u00020\t*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u001a\u0016\u0010\n\u001a\u00020\u000b*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u001a\u0018\u0010\f\u001a\u0004\u0018\u00010\r*\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0005\u001a\u001b\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u0002H\u000f0\u0010¢\u0006\u0002\u0010\u0011\u001a\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\t\u001a\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\t\u001a\n\u0010\u0016\u001a\u00020\u0017*\u00020\t\u001a\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0019\u001a\u00020\u001a\u001aL\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u0010\"\u0004\b\u0000\u0010\u000f2\f\u0010\u001c\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001d2\"\u0010\u001e\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000f0!0 \u0012\u0006\u0012\u0004\u0018\u00010\"0\u001fH\u0086@¢\u0006\u0002\u0010#¨\u0006$"}, d2 = {"asCommerceComponent", "Lcom/disney/commerce/hkdlcommercelib/di/HKDLCommerceComponent;", "Landroid/content/Context;", "commerceService", "Lcom/disney/commerce/hkdlcommercelib/repos/services/CommerceService;", "Lcom/disney/hkdlcore/viewmodels/HKDLBaseViewModel;", "commonResourceManager", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commerceResourceManager", "Lcom/disney/commerce/hkdlcommercelib/di/manager/HKDLCommerceResourceManager;", "isDPAReady", C4Constants.LogDomain.DEFAULT, "getDPAReadyStatus", "Lcom/disney/hkdlcore/di/managers/CommonResourceStatus;", "asSuccessOrThrow", "T", "Lcom/disney/hkdlcore/models/bases/APIResponse;", "(Lcom/disney/hkdlcore/models/bases/APIResponse;)Ljava/lang/Object;", "getProductListFromJson", C4Constants.LogDomain.DEFAULT, "Lcom/disney/commerce/hkdlcommercelib/models/ui/HKDLProductCatalog;", "getProductListFromJsonWithException", "getOnePlatformListingsFromJson", "Lcom/disney/hkdlcore/data/model/OnePlatformUiConfig;", "getProductWithId", MethodChannelParams.ID, C4Constants.LogDomain.DEFAULT, "dpaSafeApiCall", "fragment", "Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lretrofit2/Response;", C4Constants.LogDomain.DEFAULT, "(Lcom/disney/hkdlcore/views/bases/HKDLBaseFragment;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nCommerceX.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommerceX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/CommerceXKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,128:1\n774#2:129\n865#2,2:130\n*S KotlinDebug\n*F\n+ 1 CommerceX.kt\ncom/disney/commerce/hkdlcommercelib/extensions/CommerceXKt\n*L\n96#1:129\n96#1:130,2\n*E\n"})
public final class CommerceXKt {

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt$dpaSafeApiCall$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt", f = "CommerceX.kt", i = {0, 0}, l = {103}, m = "dpaSafeApiCall", n = {"fragment", "block"}, s = {"L$0", "L$1"}, v = 1)
    static final class AnonymousClass1<T> extends ContinuationImpl {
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
            return CommerceXKt.dpaSafeApiCall(null, null, this);
        }
    }

    public static final HKDLCommerceComponent asCommerceComponent(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Object applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.commerce.hkdlcommercelib.di.HKDLCommerceComponentProvider");
        return ((HKDLCommerceComponentProvider) applicationContext).getHKDLCommerceComponent();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final <T> T asSuccessOrThrow(APIResponse<? extends T> aPIResponse) throws Throwable {
        Intrinsics.checkNotNullParameter(aPIResponse, "<this>");
        if (aPIResponse instanceof APIResponse.Success) {
            return (T) ((APIResponse.Success) aPIResponse).getData();
        }
        if (aPIResponse instanceof APIResponse.Error) {
            throw ((APIResponse.Error) aPIResponse).getError();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final HKDLCommerceResourceManager commerceResourceManager(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        return asCommerceComponent(hKDLBaseViewModel.getApplication()).getCommerceResourceManager();
    }

    public static final CommerceService commerceService(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        return asCommerceComponent(hKDLBaseViewModel.getApplication()).getCommerceService();
    }

    public static final HKDLCommonResourceManager commonResourceManager(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        return asCommerceComponent(hKDLBaseViewModel.getApplication()).getCommonResourceManager();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object dpaSafeApiCall(HKDLBaseFragment<?> hKDLBaseFragment, Function1<? super Continuation<? super Response<T>>, ? extends Object> function1, Continuation<? super APIResponse<? extends T>> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objSafeAPICall = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objSafeAPICall);
            CommerceXKt$dpaSafeApiCall$response$1 commerceXKt$dpaSafeApiCall$response$1 = new CommerceXKt$dpaSafeApiCall$response$1(function1, null);
            anonymousClass1.L$0 = hKDLBaseFragment;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(function1);
            anonymousClass1.label = 1;
            objSafeAPICall = APIResponseKt.safeAPICall(commerceXKt$dpaSafeApiCall$response$1, anonymousClass1);
            if (objSafeAPICall == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hKDLBaseFragment = (HKDLBaseFragment) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objSafeAPICall);
        }
        APIResponse aPIResponse = (APIResponse) objSafeAPICall;
        if (aPIResponse instanceof APIResponse.Error) {
            try {
                UDSErrorResponse uDSErrorResponse = (UDSErrorResponse) GsonInstrumentation.fromJson(new Gson(), ((APIResponse.Error) aPIResponse).getError().getLocalizedMessage(), UDSErrorResponse.class);
                Integer httpCode = uDSErrorResponse.getHttpCode();
                if (httpCode != null && httpCode.intValue() == 401 && Intrinsics.areEqual(uDSErrorResponse.getErrorCode(), NetworkConstant.ERROR_DOWNSTREAM_AUTHENTICATION_FAILED) && hKDLBaseFragment != null) {
                    CoreXKt.launchIOJob(new CommerceXKt$dpaSafeApiCall$2$1(hKDLBaseFragment, null));
                    return aPIResponse;
                }
            } catch (Exception e) {
                e.getLocalizedMessage();
            }
        }
        return aPIResponse;
    }

    public static final CommonResourceStatus getDPAReadyStatus(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        return (CommonResourceStatus) asCommerceComponent(hKDLBaseViewModel.getApplication()).getCommonResourceManager().isResourceUpdated().getValue();
    }

    public static final OnePlatformUiConfig getOnePlatformListingsFromJson(HKDLCommerceResourceManager hKDLCommerceResourceManager) throws Exception {
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "<this>");
        String onePlatformConfigJsonFromFileStorage = hKDLCommerceResourceManager.getOnePlatformConfigJsonFromFileStorage();
        if (StringsKt.isBlank(onePlatformConfigJsonFromFileStorage)) {
            throw new IllegalArgumentException("Empty JSON");
        }
        try {
            Type type = new TypeToken<OnePlatformUiConfig>() { // from class: com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt$getOnePlatformListingsFromJson$productMapType$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(onePlatformConfigJsonFromFileStorage, type) : GsonInstrumentation.fromJson(gsonCreate, onePlatformConfigJsonFromFileStorage, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (OnePlatformUiConfig) objFromJson;
        } catch (Exception e) {
            e.printStackTrace();
            Objects.toString(Unit.INSTANCE);
            throw e;
        }
    }

    public static final List<HKDLProductCatalog> getProductListFromJson(HKDLCommerceResourceManager hKDLCommerceResourceManager) {
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "<this>");
        try {
            return getProductListFromJsonWithException(hKDLCommerceResourceManager);
        } catch (Exception unused) {
            return CollectionsKt.emptyList();
        }
    }

    public static final List<HKDLProductCatalog> getProductListFromJsonWithException(HKDLCommerceResourceManager hKDLCommerceResourceManager) throws Exception {
        Intrinsics.checkNotNullParameter(hKDLCommerceResourceManager, "<this>");
        String productJsonFromFileStorage = hKDLCommerceResourceManager.getProductJsonFromFileStorage();
        if (StringsKt.isBlank(productJsonFromFileStorage)) {
            throw new IllegalArgumentException("Empty JSON");
        }
        try {
            Type type = new TypeToken<List<? extends HKDLProductCatalog>>() { // from class: com.disney.commerce.hkdlcommercelib.extensions.CommerceXKt$getProductListFromJsonWithException$listType$1
            }.getType();
            Gson gsonCreate = new GsonBuilder().create();
            Object objFromJson = gsonCreate == null ? gsonCreate.fromJson(productJsonFromFileStorage, type) : GsonInstrumentation.fromJson(gsonCreate, productJsonFromFileStorage, type);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (List) objFromJson;
        } catch (Exception e) {
            e.printStackTrace();
            Objects.toString(Unit.INSTANCE);
            throw e;
        }
    }

    public static final List<HKDLProductCatalog> getProductWithId(List<HKDLProductCatalog> list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(str, MethodChannelParams.ID);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((HKDLProductCatalog) obj).getProductId(), str)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final boolean isDPAReady(HKDLBaseViewModel<?, ?, ?> hKDLBaseViewModel) {
        Intrinsics.checkNotNullParameter(hKDLBaseViewModel, "<this>");
        return asCommerceComponent(hKDLBaseViewModel.getApplication()).getCommonResourceManager().isResourceUpdated().getValue() == CommonResourceStatus.success;
    }
}
