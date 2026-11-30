package com.disney.wdpro.zootopia_ui_lib.authentication;

import android.content.Context;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.hybrid_framework.hybridactions.HybridActionConstants;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaConstants;
import com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApiImpl;
import com.disney.wdpro.zootopia_ui_lib.model.AvatarImages;
import com.disney.wdpro.zootopia_ui_lib.model.SpeciesUniqueInfo;
import com.disney.wdpro.zootopia_ui_lib.model.ZidInfo;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaSpeciesInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaZidInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.standard.ZootopiaCommonStandardKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.bouncycastle.asn1.eac.EACTags;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Singleton
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0010\u001a\u00020\u000eJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u000eJ\u0006\u0010\u001a\u001a\u00020\u0013J\u0010\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0015J\u0006\u0010\u001d\u001a\u00020\u0015J\u0006\u0010\u001e\u001a\u00020\u0015J\u0010\u0010\u001f\u001a\u00020\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u0015J\u0006\u0010!\u001a\u00020\u0015J\u0006\u0010\"\u001a\u00020\u0015J\u0006\u0010#\u001a\u00020\u0015J\u000e\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015J&\u0010&\u001a\u00020\u000e2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010(J\u0012\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010/J\u0016\u00100\u001a\u00020\f2\u0006\u00101\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010/J\b\u00102\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/authentication/ZootopiaZidInfoManager;", "", "context", "Landroid/content/Context;", "requestApi", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiImpl;", "authenticationManager", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiImpl;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "mSpeciesInfoList", "", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaSpeciesInfoResponse;", "onFirstLoad", "", "requestZidInfo", HybridActionConstants.ACTION_LOGIN_SUCCESS, HybridActionConstants.ACTION_LOGOUT_SUCCESS, "isAlreadyRegisterZid", "", "getZid", "", "isAlreadyActivated", "getZidInfo", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZidInfo;", "clearZidInfo", "isAlreadyLogin", "updateZootopiaZidInfo", "zidInfoJson", "getSpeciesShortName", "getSpeciesId", HybridActionConstants.ACTION_SYNC_ZPROFILE_EDIT_INFO, "zProfileInfo", "getSAvatarBackground", "getSHalfAvatarBackground", "getImgBust", "getSpeciesImageUrl", "speciesType", "requestSpeciesInfo", "onSuccess", "Lkotlin/Function0;", "onFailed", "saveZidInfoToLocal", "zidInfo", "sendGetZidInfoRequest", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaZidInfoResponse;", "swid", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendGetSpeciesInfoRequest", "speciesId", "getSwid", "Companion", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaZidInfoManager {
    public static final String GUEST_AUTH_ZID_INFO = "com.disney.wdpro.android.mdx.guest.zootopia.zidinfo";
    private final AuthenticationManager authenticationManager;
    private final Context context;
    private List<ZootopiaSpeciesInfoResponse> mSpeciesInfoList;
    private final ZootopiaApiImpl requestApi;

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$requestSpeciesInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$requestSpeciesInfo$1", f = "ZootopiaZidInfoManager.kt", l = {220}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function0 $onFailed;
        final /* synthetic */ Function0 $onSuccess;
        final /* synthetic */ String $speciesId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Function0 function0, Function0 function1, Continuation continuation) {
            super(2, continuation);
            this.$speciesId = str;
            this.$onSuccess = function0;
            this.$onFailed = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZootopiaZidInfoManager.this.new AnonymousClass1(this.$speciesId, this.$onSuccess, this.$onFailed, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM3346constructorimpl;
            List<ZootopiaSpeciesInfoResponse> data;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ZootopiaZidInfoManager zootopiaZidInfoManager = ZootopiaZidInfoManager.this;
                    String str = this.$speciesId;
                    Result.Companion companion = Result.Companion;
                    this.label = 1;
                    obj = zootopiaZidInfoManager.sendGetSpeciesInfoRequest(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM3346constructorimpl = Result.m3346constructorimpl((ZootopiaSpeciesInfoResponse) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
            }
            ZootopiaZidInfoManager zootopiaZidInfoManager2 = ZootopiaZidInfoManager.this;
            Function0 function0 = this.$onSuccess;
            Function0 function1 = this.$onFailed;
            if (Result.m3351isSuccessimpl(objM3346constructorimpl)) {
                ZootopiaSpeciesInfoResponse zootopiaSpeciesInfoResponse = (ZootopiaSpeciesInfoResponse) objM3346constructorimpl;
                if (zootopiaSpeciesInfoResponse.isSuccess() && (data = zootopiaSpeciesInfoResponse.getData()) != null && !data.isEmpty()) {
                    zootopiaZidInfoManager2.mSpeciesInfoList = zootopiaSpeciesInfoResponse.getData();
                    SharedPreferenceUtility.putObject(zootopiaZidInfoManager2.context, ZootopiaConstants.CACHE_KEY_SAVE_SPECIES_INFO, zootopiaSpeciesInfoResponse.getData(), new TypeToken<List<ZootopiaSpeciesInfoResponse>>() { // from class: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$requestSpeciesInfo$1$2$type$1
                    }.getType());
                    if (function0 != null) {
                        function0.mo3339invoke();
                    }
                } else if (function1 != null) {
                    function1.mo3339invoke();
                }
            }
            Function0 function2 = this.$onFailed;
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl != null) {
                thM3348exceptionOrNullimpl.printStackTrace();
                if (function2 != null) {
                    function2.mo3339invoke();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$requestZidInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$requestZidInfo$1", f = "ZootopiaZidInfoManager.kt", l = {EACTags.CARD_SEQUENCE_NUMBER}, m = "invokeSuspend")
    static final class C04611 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04611(String str, Continuation continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZootopiaZidInfoManager.this.new C04611(this.$swid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM3346constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ZootopiaZidInfoManager zootopiaZidInfoManager = ZootopiaZidInfoManager.this;
                    String str = this.$swid;
                    Result.Companion companion = Result.Companion;
                    this.label = 1;
                    obj = zootopiaZidInfoManager.sendGetZidInfoRequest(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM3346constructorimpl = Result.m3346constructorimpl((ZootopiaZidInfoResponse) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM3346constructorimpl = Result.m3346constructorimpl(ResultKt.createFailure(th));
            }
            ZootopiaZidInfoManager zootopiaZidInfoManager2 = ZootopiaZidInfoManager.this;
            if (Result.m3351isSuccessimpl(objM3346constructorimpl)) {
                ZootopiaZidInfoResponse zootopiaZidInfoResponse = (ZootopiaZidInfoResponse) objM3346constructorimpl;
                if (zootopiaZidInfoResponse.isSuccess()) {
                    zootopiaZidInfoManager2.saveZidInfoToLocal(zootopiaZidInfoResponse.getData());
                } else if (Intrinsics.areEqual(zootopiaZidInfoResponse.getCode(), "2001B005")) {
                    zootopiaZidInfoManager2.clearZidInfo();
                }
            }
            Throwable thM3348exceptionOrNullimpl = Result.m3348exceptionOrNullimpl(objM3346constructorimpl);
            if (thM3348exceptionOrNullimpl != null) {
                thM3348exceptionOrNullimpl.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$sendGetSpeciesInfoRequest$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaSpeciesInfoResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$sendGetSpeciesInfoRequest$2", f = "ZootopiaZidInfoManager.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $speciesId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation continuation) {
            super(2, continuation);
            this.$speciesId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZootopiaZidInfoManager.this.new AnonymousClass2(this.$speciesId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ZootopiaZidInfoManager.this.requestApi.requestSpeciesInfo(this.$speciesId);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$sendGetZidInfoRequest$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaZidInfoResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$sendGetZidInfoRequest$2", f = "ZootopiaZidInfoManager.kt", l = {}, m = "invokeSuspend")
    static final class C04622 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04622(String str, Continuation continuation) {
            super(2, continuation);
            this.$swid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZootopiaZidInfoManager.this.new C04622(this.$swid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C04622) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return ZootopiaZidInfoManager.this.requestApi.requestZidInfo(this.$swid);
        }
    }

    @Inject
    public ZootopiaZidInfoManager(Context context, ZootopiaApiImpl requestApi, AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestApi, "requestApi");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.context = context;
        this.requestApi = requestApi;
        this.authenticationManager = authenticationManager;
    }

    private final String getSwid() {
        String userSwid = this.authenticationManager.getUserSwid();
        return userSwid == null ? "" : userSwid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveZidInfoToLocal(ZidInfo zidInfo) {
        String json = new Gson().toJson(zidInfo == null ? new ZidInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null) : zidInfo);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        this.authenticationManager.setExternalValue(GUEST_AUTH_ZID_INFO, json);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendGetSpeciesInfoRequest(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(str, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object sendGetZidInfoRequest(String str, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C04622(str, null), continuation);
    }

    public final void clearZidInfo() {
        saveZidInfoToLocal(new ZidInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null));
    }

    public final String getImgBust() {
        return getSpeciesImageUrl("img_bust");
    }

    public final String getSAvatarBackground() {
        return getSpeciesImageUrl("s_avatar_bkg");
    }

    public final String getSHalfAvatarBackground() {
        return getSpeciesImageUrl("s_half_avatar_bkg");
    }

    public final String getSpeciesId() {
        String speciesId = getZidInfo().getSpeciesId();
        return speciesId == null ? "" : speciesId;
    }

    public final String getSpeciesImageUrl(String speciesType) {
        Intrinsics.checkNotNullParameter(speciesType, "speciesType");
        List<ZootopiaSpeciesInfoResponse> list = this.mSpeciesInfoList;
        if (list == null || list.isEmpty()) {
            this.mSpeciesInfoList = (List) SharedPreferenceUtility.getObject(this.context, ZootopiaConstants.CACHE_KEY_SAVE_SPECIES_INFO, null, new TypeToken<List<ZootopiaSpeciesInfoResponse>>() { // from class: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$getSpeciesImageUrl$type$1
            }.getType());
        }
        List<ZootopiaSpeciesInfoResponse> list2 = this.mSpeciesInfoList;
        if (list2 != null && !list2.isEmpty()) {
            String speciesId = getSpeciesId();
            List<ZootopiaSpeciesInfoResponse> list3 = this.mSpeciesInfoList;
            if (list3 != null) {
                for (ZootopiaSpeciesInfoResponse zootopiaSpeciesInfoResponse : list3) {
                    if (Intrinsics.areEqual(speciesId, zootopiaSpeciesInfoResponse.getSpeciesId())) {
                        List<SpeciesUniqueInfo> speciesUniqueInfos = zootopiaSpeciesInfoResponse.getSpeciesUniqueInfos();
                        if (speciesUniqueInfos == null) {
                            break;
                        }
                        for (SpeciesUniqueInfo speciesUniqueInfo : speciesUniqueInfos) {
                            if (Intrinsics.areEqual(speciesType, speciesUniqueInfo.getSpeciesType())) {
                                String speciesImageUrl = speciesUniqueInfo.getSpeciesImageUrl();
                                return speciesImageUrl == null ? "" : speciesImageUrl;
                            }
                        }
                        break;
                    }
                }
            }
        }
        return "";
    }

    public final String getSpeciesShortName() {
        String speciesShortName = getZidInfo().getSpeciesShortName();
        return speciesShortName == null ? "" : speciesShortName;
    }

    public final String getZid() {
        String zid;
        return (!isAlreadyLogin() || (zid = getZidInfo().getZid()) == null) ? "" : zid;
    }

    public final ZidInfo getZidInfo() {
        String externalValue = this.authenticationManager.getExternalValue(GUEST_AUTH_ZID_INFO);
        if (externalValue == null || externalValue.length() == 0) {
            return new ZidInfo(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        }
        Object objFromJson = new Gson().fromJson(externalValue, ZidInfo.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (ZidInfo) objFromJson;
    }

    public final boolean isAlreadyActivated() {
        Boolean boolIsActivated;
        if (!isAlreadyLogin() || (boolIsActivated = getZidInfo().isActivated()) == null) {
            return false;
        }
        return boolIsActivated.booleanValue();
    }

    public final boolean isAlreadyLogin() {
        return this.authenticationManager.isUserAuthenticated();
    }

    public final boolean isAlreadyRegisterZid() {
        String zid;
        return (!isAlreadyLogin() || (zid = getZidInfo().getZid()) == null || zid.length() == 0) ? false : true;
    }

    public final void loginSuccess() {
        requestZidInfo();
    }

    public final void logoutSuccess() {
        clearZidInfo();
    }

    public final void onFirstLoad() {
        if (isAlreadyLogin()) {
            requestZidInfo();
        }
    }

    public final void requestSpeciesInfo(Function0 onSuccess, Function0 onFailed) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(getSpeciesId(), onSuccess, onFailed, null), 3, null);
    }

    public final void requestZidInfo() {
        String swid = getSwid();
        if (swid.length() == 0) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new C04611(swid, null), 3, null);
    }

    public final void syncZProfileEditInfo(String zProfileInfo) {
        if (zProfileInfo != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(zProfileInfo).optJSONObject("data");
                if (jSONObjectOptJSONObject != null) {
                    Gson gson = new Gson();
                    ZidInfo zidInfo = getZidInfo();
                    Type type = new TypeToken<Map<String, Object>>() { // from class: com.disney.wdpro.zootopia_ui_lib.authentication.ZootopiaZidInfoManager$syncZProfileEditInfo$1$1$typeToken$1
                    }.getType();
                    Map map = (Map) gson.fromJson(jSONObjectOptJSONObject.toString(), type);
                    if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (!Intrinsics.areEqual(str, "avatarImages")) {
                                ZootopiaCommonStandardKt.setObjectValueForKey(zidInfo, str, value);
                            } else if (value == null) {
                                ZootopiaCommonStandardKt.setObjectValueForKey(zidInfo, str, null);
                            } else {
                                Map map2 = (Map) gson.fromJson(gson.toJson(value), type);
                                if (map2 != null) {
                                    for (Map.Entry entry2 : map2.entrySet()) {
                                        String str2 = (String) entry2.getKey();
                                        Object value2 = entry2.getValue();
                                        if (zidInfo.getAvatarImages() == null) {
                                            zidInfo.setAvatarImages(new AvatarImages(null, null, null, 7, null));
                                        }
                                        AvatarImages avatarImages = zidInfo.getAvatarImages();
                                        Intrinsics.checkNotNull(avatarImages);
                                        ZootopiaCommonStandardKt.setObjectValueForKey(avatarImages, str2, value2);
                                    }
                                }
                            }
                        }
                    }
                    saveZidInfoToLocal(zidInfo);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Exception e) {
                e.printStackTrace();
                Unit unit2 = Unit.INSTANCE;
            }
        }
        requestZidInfo();
    }

    public final void updateZootopiaZidInfo(String zidInfoJson) {
        ZidInfo data;
        if (zidInfoJson != null) {
            try {
                if (zidInfoJson.length() != 0) {
                    ZootopiaZidInfoResponse zootopiaZidInfoResponse = (ZootopiaZidInfoResponse) new Gson().fromJson(zidInfoJson, ZootopiaZidInfoResponse.class);
                    if (zootopiaZidInfoResponse != null && (data = zootopiaZidInfoResponse.getData()) != null) {
                        saveZidInfoToLocal(data);
                    }
                    return;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            } finally {
                requestZidInfo();
            }
        }
        requestZidInfo();
    }
}
