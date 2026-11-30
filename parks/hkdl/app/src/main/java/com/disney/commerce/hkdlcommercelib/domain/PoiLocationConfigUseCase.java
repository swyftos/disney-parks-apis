package com.disney.commerce.hkdlcommercelib.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.entity.PreferencesSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.entity.ServeMethodSectionDisplayModel;
import com.disney.commerce.hkdlcommercelib.extensions.ViewXKt;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.data.model.OrderOptions;
import com.disney.hkdlcore.data.model.PoiLocationConfig;
import com.disney.hkdlcore.data.model.SalesConfig;
import com.disney.hkdlcore.data.repository.PoiLocationConfigRepository;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerComposeDisplayModel;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemAccessibility;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionPickerItemDisplayModel;
import com.disney.hkdluilib.view.selectorrow.CircleOptionPickerAccessibility;
import com.disney.hkdluilib.view.selectorrow.CircleOptionSelectorRowComposeDisplayModel;
import com.disney.hkdluilib.view.selectorrow.OptionCircleButtonDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import javax.inject.Inject;
import k3.d0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import r3.j;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0015\u001a\u00020\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001a\u0010\u001c\u001a\u0004\u0018\u00010\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\"J\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010 2\u0006\u0010!\u001a\u00020\u0018H\u0086@¢\u0006\u0002\u0010\"J\u0018\u0010$\u001a\u00020\u001e2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u000eJ$\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010'\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0013J$\u0010(\u001a\u0004\u0018\u00010)2\b\u0010\u0019\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase;", C4Constants.LogDomain.DEFAULT, "poiLocationConfigRepository", "Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;", "uiConfigUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "translationUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;", "<init>", "(Lcom/disney/hkdlcore/data/repository/PoiLocationConfigRepository;Lcom/disney/hkdlcore/domain/UiConfigUseCase;Lcom/disney/commerce/hkdlcommercelib/domain/TranslationUseCase;)V", "validatePoiLocationConfig", "Ljava/io/Serializable;", "url", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "constructOrderOptions", "Lcom/disney/hkdlcore/data/model/OrderOptions;", "pickupMethod", "serveMethod", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPickupMethodDescription", MethodChannelParams.ID, "getServeMethodDescription", "getPoiLocationConfig", "Lcom/disney/hkdlcore/data/model/PoiLocationConfig;", "poiLocationConfigUrl", "getSalesConfig", "Lcom/disney/hkdlcore/data/model/SalesConfig;", "getOrderFlowFromSalesConfig", "isOfferEnabled", C4Constants.LogDomain.DEFAULT, "getPickupMethodKeyList", C4Constants.LogDomain.DEFAULT, "poiLocationConfig", "(Lcom/disney/hkdlcore/data/model/PoiLocationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getServeMethodKeyList", "isGuestSelectionEnabled", "getServeMethodDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/entity/ServeMethodSectionDisplayModel;", "waitTimeLabel", "getPreferencesDisplayModel", "Lcom/disney/commerce/hkdlcommercelib/entity/PreferencesSectionDisplayModel;", "selectedPreferenceId", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nPoiLocationConfigUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PoiLocationConfigUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1#2:282\n113#3:283\n113#3:288\n1563#4:284\n1634#4,3:285\n1563#4:289\n1634#4,3:290\n1563#4:293\n1634#4,3:294\n*S KotlinDebug\n*F\n+ 1 PoiLocationConfigUseCase.kt\ncom/disney/commerce/hkdlcommercelib/domain/PoiLocationConfigUseCase\n*L\n168#1:283\n219#1:288\n169#1:284\n169#1:285,3\n220#1:289\n220#1:290,3\n271#1:293\n271#1:294,3\n*E\n"})
public final class PoiLocationConfigUseCase {
    private final PoiLocationConfigRepository poiLocationConfigRepository;
    private final TranslationUseCase translationUseCase;
    private final UiConfigUseCase uiConfigUseCase;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$getOrderFlowFromSalesConfig$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0}, l = {110}, m = "getOrderFlowFromSalesConfig", n = {"poiLocationConfigUrl", "$this$getOrderFlowFromSalesConfig_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$getOrderFlowFromSalesConfig$salesConfig$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return PoiLocationConfigUseCase.this.getOrderFlowFromSalesConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$getPoiLocationConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0}, l = {91}, m = "getPoiLocationConfig", n = {"poiLocationConfigUrl", "$this$getPoiLocationConfig_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$getPoiLocationConfig$poiLocationConfig$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01771 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01771(Continuation<? super C01771> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.getPoiLocationConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$getPreferencesDisplayModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0}, l = {250}, m = "getPreferencesDisplayModel", n = {"poiLocationConfigUrl", "selectedPreferenceId"}, s = {"L$0", "L$1"}, v = 1)
    static final class C01781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01781(Continuation<? super C01781> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.getPreferencesDisplayModel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$getSalesConfig$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0}, l = {C4Constants.HttpError.SWITCH_PROTOCOL}, m = "getSalesConfig", n = {"poiLocationConfigUrl", "$this$getSalesConfig_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$getSalesConfig$poiLocationConfig$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01791 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01791(Continuation<? super C01791> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.getSalesConfig(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$getServeMethodDisplayModel$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2}, l = {149, 150, 151}, m = "getServeMethodDisplayModel", n = {"poiLocationConfigUrl", "waitTimeLabel", "poiLocationConfigUrl", "waitTimeLabel", "poiLocationConfig", "poiLocationConfigUrl", "waitTimeLabel", "poiLocationConfig", "pickupMethodKeyList"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C01801 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01801(Continuation<? super C01801> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.getServeMethodDisplayModel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$isGuestSelectionEnabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0}, l = {139}, m = "isGuestSelectionEnabled", n = {"poiLocationConfigUrl", "$this$isGuestSelectionEnabled_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$isGuestSelectionEnabled$poiLocationConfig$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01811 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01811(Continuation<? super C01811> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.isGuestSelectionEnabled(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$isOfferEnabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0}, l = {118}, m = "isOfferEnabled", n = {"poiLocationConfigUrl", "$this$isOfferEnabled_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$isOfferEnabled$salesConfig$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class C01821 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01821(Continuation<? super C01821> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoiLocationConfigUseCase.this.isOfferEnabled(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$validatePoiLocationConfig$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Ljava/io/Serializable;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/io/Serializable;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.domain.PoiLocationConfigUseCase$validatePoiLocationConfig$2", f = "PoiLocationConfigUseCase.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {53, 57, 59}, m = "invokeSuspend", n = {"$this$withContext", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-PoiLocationConfigUseCase$validatePoiLocationConfig$2$1", "$this$withContext", "it", "$i$a$-onFailure-PoiLocationConfigUseCase$validatePoiLocationConfig$2$2", "$this$withContext", "it", "$i$a$-onFailure-PoiLocationConfigUseCase$validatePoiLocationConfig$2$2"}, s = {"L$0", "L$1", "I$0", "L$0", "L$4", "I$0", "L$0", "L$2", "I$0"}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Serializable>, Object> {
        final /* synthetic */ String $url;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ PoiLocationConfigUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, PoiLocationConfigUseCase poiLocationConfigUseCase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = str;
            this.this$0 = poiLocationConfigUseCase;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$url, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object obj2;
            PoiLocationConfigUseCase poiLocationConfigUseCase;
            String str;
            Throwable th;
            PoiLocationConfigRepository poiLocationConfigRepository;
            Object obj3;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 0;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str2 = this.$url;
                    if (str2 == null) {
                        return Boxing.boxBoolean(true);
                    }
                    if (StringsKt.isBlank(str2)) {
                        throw new Exception("POI location config URL is not null but blank");
                    }
                    PoiLocationConfigUseCase poiLocationConfigUseCase2 = this.this$0;
                    String str3 = this.$url;
                    Result.Companion companion = Result.Companion;
                    PoiLocationConfigRepository poiLocationConfigRepository2 = poiLocationConfigUseCase2.poiLocationConfigRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    obj = poiLocationConfigRepository2.getLocalPoiLocationConfigWithException(str3, this);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        i2 = this.I$0;
                        th = (Throwable) this.L$4;
                        str = (String) this.L$3;
                        poiLocationConfigUseCase = (PoiLocationConfigUseCase) this.L$2;
                        Object obj4 = this.L$1;
                        ResultKt.throwOnFailure(obj);
                        obj2 = obj4;
                        poiLocationConfigRepository = poiLocationConfigUseCase.poiLocationConfigRepository;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = obj2;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i2;
                        this.label = 3;
                        if (poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, this) != coroutine_suspended) {
                            obj3 = obj2;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj3 = this.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                obj2 = obj3;
                if (Result.isSuccess-impl(obj2)) {
                }
                return Result.box-impl(obj2);
                obj2 = Result.constructor-impl((PoiLocationConfig) obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            poiLocationConfigUseCase = this.this$0;
            String str4 = this.$url;
            Throwable th3 = Result.exceptionOrNull-impl(obj2);
            if (th3 != null) {
                PoiLocationConfigRepository poiLocationConfigRepository3 = poiLocationConfigUseCase.poiLocationConfigRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = obj2;
                this.L$2 = poiLocationConfigUseCase;
                this.L$3 = str4;
                this.L$4 = SpillingKt.nullOutSpilledVariable(th3);
                this.I$0 = 0;
                this.label = 2;
                if (poiLocationConfigRepository3.getRemotePoiLocationConfig(str4, this) != coroutine_suspended) {
                    str = str4;
                    th = th3;
                    poiLocationConfigRepository = poiLocationConfigUseCase.poiLocationConfigRepository;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = obj2;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$3 = null;
                    this.L$4 = null;
                    this.I$0 = i2;
                    this.label = 3;
                    if (poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, this) != coroutine_suspended) {
                        obj3 = obj2;
                        obj2 = obj3;
                    }
                }
                return coroutine_suspended;
            }
            if (Result.isSuccess-impl(obj2)) {
            }
            return Result.box-impl(obj2);
        }

        public final Object invoke(p0 p0Var, Continuation<? super Serializable> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PoiLocationConfigUseCase(PoiLocationConfigRepository poiLocationConfigRepository, UiConfigUseCase uiConfigUseCase, TranslationUseCase translationUseCase) {
        Intrinsics.checkNotNullParameter(poiLocationConfigRepository, "poiLocationConfigRepository");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        Intrinsics.checkNotNullParameter(translationUseCase, "translationUseCase");
        this.poiLocationConfigRepository = poiLocationConfigRepository;
        this.uiConfigUseCase = uiConfigUseCase;
        this.translationUseCase = translationUseCase;
    }

    public final Object constructOrderOptions(String str, String str2, Continuation<? super OrderOptions> continuation) {
        if (str == null && str2 == null) {
            return null;
        }
        return new OrderOptions(null, str2 != null ? CollectionsKt.listOf(str2) : null, str != null ? CollectionsKt.listOf(str) : null, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getOrderFlowFromSalesConfig(String str, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        Object obj;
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
        Object salesConfig = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(salesConfig);
                Result.Companion companion = Result.Companion;
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(this);
                anonymousClass1.I$0 = 0;
                anonymousClass1.label = 1;
                salesConfig = getSalesConfig(str, anonymousClass1);
                if (salesConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(salesConfig);
            }
            obj = Result.constructor-impl((SalesConfig) salesConfig);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        SalesConfig salesConfig2 = (SalesConfig) obj;
        if (salesConfig2 == null) {
            return null;
        }
        return salesConfig2.getOrderFlow();
    }

    public final Object getPickupMethodDescription(String str, Continuation<? super String> continuation) {
        TranslationUseCase translationUseCase = this.translationUseCase;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return translationUseCase.localize("pickup_method.description." + lowerCase + ".text");
    }

    public final Object getPickupMethodKeyList(PoiLocationConfig poiLocationConfig, Continuation<? super List<String>> continuation) {
        OrderOptions orderOptions;
        List<String> pickup_method;
        SalesConfig salesConfig = poiLocationConfig.getSalesConfig();
        if (salesConfig == null || (orderOptions = salesConfig.getOrderOptions()) == null || (pickup_method = orderOptions.getPICKUP_METHOD()) == null) {
            return null;
        }
        return pickup_method;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPoiLocationConfig(String str, Continuation<? super PoiLocationConfig> continuation) {
        C01771 c01771;
        Object obj;
        if (continuation instanceof C01771) {
            c01771 = (C01771) continuation;
            int i = c01771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01771.label = i - Integer.MIN_VALUE;
            } else {
                c01771 = new C01771(continuation);
            }
        } else {
            c01771 = new C01771(continuation);
        }
        Object localPoiLocationConfigWithException = c01771.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01771.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
                if (str == null) {
                    return null;
                }
                Result.Companion companion = Result.Companion;
                PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
                c01771.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01771.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c01771.I$0 = 0;
                c01771.label = 1;
                localPoiLocationConfigWithException = poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, c01771);
                if (localPoiLocationConfigWithException == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
            }
            obj = Result.constructor-impl((PoiLocationConfig) localPoiLocationConfigWithException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return (PoiLocationConfig) (Result.isFailure-impl(obj) ? null : obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getPreferencesDisplayModel(String str, String str2, Continuation<? super PreferencesSectionDisplayModel> continuation) {
        C01781 c01781;
        if (continuation instanceof C01781) {
            c01781 = (C01781) continuation;
            int i = c01781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01781.label = i - Integer.MIN_VALUE;
            } else {
                c01781 = new C01781(continuation);
            }
        } else {
            c01781 = new C01781(continuation);
        }
        Object objIsGuestSelectionEnabled = c01781.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01781.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objIsGuestSelectionEnabled);
            c01781.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c01781.L$1 = str2;
            c01781.label = 1;
            objIsGuestSelectionEnabled = isGuestSelectionEnabled(str, c01781);
            if (objIsGuestSelectionEnabled == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01781.L$1;
            ResultKt.throwOnFailure(objIsGuestSelectionEnabled);
        }
        if (!((Boolean) objIsGuestSelectionEnabled).booleanValue()) {
            return null;
        }
        IconTitleDisplayModel iconTitleDisplayModel = new IconTitleDisplayModel(this.translationUseCase.localize("checkout.title.other_preferences.text"), 0, 0, Boxing.boxInt(R.drawable.icon_order_preferences), 0, AutomationID.CHECKOUT_TEXT_OTHER_PREFERENCES_NUMBER_OF_GUESTS_TITLE.getValue(), (String) null, 86, (DefaultConstructorMarker) null);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        ArrayList<OptionCircleButtonDisplayModel> arrayList = new ArrayList(12);
        int i3 = 0;
        while (i3 < 12) {
            int i4 = i3 + 1;
            arrayList.add(new OptionCircleButtonDisplayModel(String.valueOf(i4), false, String.valueOf(i4), new CircleOptionPickerAccessibility(ViewXKt.applyValue(AutomationID.CHECKOUT_BTN_OTHER_PREFERENCES_NUMBER_OF_GUESTS, MapsKt.mapOf(TuplesKt.to("{# of cta}", String.valueOf(i3))))), 2, (DefaultConstructorMarker) null));
            i3 = i4;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (OptionCircleButtonDisplayModel optionCircleButtonDisplayModel : arrayList) {
            arrayList2.add(OptionCircleButtonDisplayModel.copy$default(optionCircleButtonDisplayModel, (String) null, Intrinsics.areEqual(optionCircleButtonDisplayModel.getId(), str2), (String) null, (CircleOptionPickerAccessibility) null, 13, (Object) null));
        }
        return new PreferencesSectionDisplayModel(iconTitleDisplayModel, new CircleOptionSelectorRowComposeDisplayModel(string, (String) null, arrayList2, 2, (DefaultConstructorMarker) null), null, null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getSalesConfig(String str, Continuation<? super SalesConfig> continuation) {
        C01791 c01791;
        Object obj;
        if (continuation instanceof C01791) {
            c01791 = (C01791) continuation;
            int i = c01791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01791.label = i - Integer.MIN_VALUE;
            } else {
                c01791 = new C01791(continuation);
            }
        } else {
            c01791 = new C01791(continuation);
        }
        Object localPoiLocationConfigWithException = c01791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01791.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
                if (str == null) {
                    return null;
                }
                Result.Companion companion = Result.Companion;
                PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
                c01791.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01791.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c01791.I$0 = 0;
                c01791.label = 1;
                localPoiLocationConfigWithException = poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, c01791);
                if (localPoiLocationConfigWithException == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
            }
            obj = Result.constructor-impl((PoiLocationConfig) localPoiLocationConfigWithException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        PoiLocationConfig poiLocationConfig = (PoiLocationConfig) obj;
        if (poiLocationConfig == null) {
            return null;
        }
        return poiLocationConfig.getSalesConfig();
    }

    public final Object getServeMethodDescription(String str, Continuation<? super String> continuation) {
        TranslationUseCase translationUseCase = this.translationUseCase;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return translationUseCase.localize("serve_method.description." + lowerCase + ".text");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:70:0x0372  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getServeMethodDisplayModel(String str, String str2, Continuation<? super ServeMethodSectionDisplayModel> continuation) {
        C01801 c01801;
        String str3;
        String str4;
        Object poiLocationConfig;
        String str5;
        String str6;
        PoiLocationConfig poiLocationConfig2;
        List list;
        Object serveMethodKeyList;
        List list2;
        String str7;
        List list3;
        List list4;
        List list5;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel2;
        List list6;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel3;
        String strLocalize;
        String str8;
        if (continuation instanceof C01801) {
            c01801 = (C01801) continuation;
            int i = c01801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01801.label = i - Integer.MIN_VALUE;
            } else {
                c01801 = new C01801(continuation);
            }
        } else {
            c01801 = new C01801(continuation);
        }
        Object obj = c01801.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01801.label;
        int i3 = 2;
        OptionPickerComposeDisplayModel optionPickerComposeDisplayModel4 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c01801.L$0 = SpillingKt.nullOutSpilledVariable(str);
            str3 = str2;
            c01801.L$1 = str3;
            c01801.label = 1;
            str4 = str;
            poiLocationConfig = getPoiLocationConfig(str4, c01801);
            if (poiLocationConfig != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            String str9 = (String) c01801.L$1;
            String str10 = (String) c01801.L$0;
            ResultKt.throwOnFailure(obj);
            poiLocationConfig = obj;
            str3 = str9;
            str4 = str10;
        } else {
            if (i2 == 2) {
                poiLocationConfig2 = (PoiLocationConfig) c01801.L$2;
                str5 = (String) c01801.L$1;
                str6 = (String) c01801.L$0;
                ResultKt.throwOnFailure(obj);
                list = (List) obj;
                c01801.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                c01801.L$1 = str5;
                c01801.L$2 = SpillingKt.nullOutSpilledVariable(poiLocationConfig2);
                c01801.L$3 = list;
                c01801.label = 3;
                serveMethodKeyList = getServeMethodKeyList(poiLocationConfig2, c01801);
                if (serveMethodKeyList != coroutine_suspended) {
                    list2 = list;
                    obj = serveMethodKeyList;
                    str7 = str5;
                }
                return coroutine_suspended;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list2 = (List) c01801.L$3;
            str7 = (String) c01801.L$1;
            ResultKt.throwOnFailure(obj);
        }
        list3 = (List) obj;
        list4 = list2;
        if ((list4 == null && !list4.isEmpty()) || ((list5 = list3) != null && !list5.isEmpty())) {
            IconTitleDisplayModel iconTitleDisplayModel = new IconTitleDisplayModel(this.translationUseCase.localize("section.title.serve_method.text"), 0, 0, Boxing.boxInt(R.drawable.servemethod), 0, AutomationID.DINNING_OPTION_TITLE.getValue(), (String) null, 86, (DefaultConstructorMarker) null);
            if (list4 != null || list4.isEmpty()) {
                optionPickerComposeDisplayModel = null;
                optionPickerComposeDisplayModel2 = null;
            } else {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                int i4 = j70.c.hyperion_slate_900;
                float fH = h.h(0);
                List<String> list7 = list2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list7, 10));
                for (String str11 : list7) {
                    Locale locale = Locale.ROOT;
                    int i5 = i3;
                    String lowerCase = str11.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    OptionPickerComposeDisplayModel optionPickerComposeDisplayModel5 = optionPickerComposeDisplayModel4;
                    if (Intrinsics.areEqual(lowerCase, "now")) {
                        if (str7 == null) {
                            strLocalize = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str7;
                        }
                        TranslationUseCase translationUseCase = this.translationUseCase;
                        String lowerCase2 = str11.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        String strLocalize2 = translationUseCase.localize("pickup_method.label." + lowerCase2 + ".text");
                        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("{pickup_method}", str11));
                        j.a aVar = j.b;
                        int iF = aVar.f();
                        int iF2 = aVar.f();
                        Integer numBoxInt = Boxing.boxInt(42);
                        Integer numBoxInt2 = Boxing.boxInt(i5);
                        String strApplyValue = ViewXKt.applyValue(AutomationID.CHECKOUT_BTN_PICKUP_METHOD, mapMapOf);
                        AutomationID automationID = AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_BTN_DESCRIPTION;
                        arrayList.add(new OptionPickerItemDisplayModel(str11, false, strLocalize2, iF, BitmapDescriptorFactory.HUE_RED, str8, iF2, numBoxInt, numBoxInt2, (String) null, (Integer) null, (Object) null, new OptionPickerItemAccessibility(strApplyValue, (String) null, ViewXKt.applyValue(automationID, mapMapOf), ViewXKt.applyValue(AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_DESCRIPTION, mapMapOf), ViewXKt.applyValue(automationID, mapMapOf), (String) null, (String) null, 98, (DefaultConstructorMarker) null), 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2092560, (DefaultConstructorMarker) null));
                        i3 = i5;
                        optionPickerComposeDisplayModel4 = optionPickerComposeDisplayModel5;
                    } else {
                        TranslationUseCase translationUseCase2 = this.translationUseCase;
                        String lowerCase3 = str11.toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                        strLocalize = translationUseCase2.localize("pickup_method.option_description." + lowerCase3 + ".text");
                    }
                    str8 = strLocalize;
                    TranslationUseCase translationUseCase3 = this.translationUseCase;
                    String lowerCase4 = str11.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                    String strLocalize3 = translationUseCase3.localize("pickup_method.label." + lowerCase4 + ".text");
                    Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("{pickup_method}", str11));
                    j.a aVar2 = j.b;
                    int iF3 = aVar2.f();
                    int iF4 = aVar2.f();
                    Integer numBoxInt3 = Boxing.boxInt(42);
                    Integer numBoxInt4 = Boxing.boxInt(i5);
                    String strApplyValue2 = ViewXKt.applyValue(AutomationID.CHECKOUT_BTN_PICKUP_METHOD, mapMapOf2);
                    AutomationID automationID2 = AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_BTN_DESCRIPTION;
                    arrayList.add(new OptionPickerItemDisplayModel(str11, false, strLocalize3, iF3, BitmapDescriptorFactory.HUE_RED, str8, iF4, numBoxInt3, numBoxInt4, (String) null, (Integer) null, (Object) null, new OptionPickerItemAccessibility(strApplyValue2, (String) null, ViewXKt.applyValue(automationID2, mapMapOf2), ViewXKt.applyValue(AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_DESCRIPTION, mapMapOf2), ViewXKt.applyValue(automationID2, mapMapOf2), (String) null, (String) null, 98, (DefaultConstructorMarker) null), 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2092560, (DefaultConstructorMarker) null));
                    i3 = i5;
                    optionPickerComposeDisplayModel4 = optionPickerComposeDisplayModel5;
                }
                optionPickerComposeDisplayModel = optionPickerComposeDisplayModel4;
                optionPickerComposeDisplayModel2 = new OptionPickerComposeDisplayModel(string, false, 2, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, i4, 0, (Integer) null, (String) null, 0L, (d0) null, fH, false, arrayList, new OptionPickerAccessibility((String) null, (String) null, AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_TITLE.getValue(), AutomationID.CHECKOUT_TEXT_PICKUP_METHOD_DESCRIPTION.getValue(), (String) null, (String) null, (String) null, 115, (DefaultConstructorMarker) null), 32248, (DefaultConstructorMarker) null);
            }
            list6 = list3;
            if (list6 != null || list6.isEmpty()) {
                optionPickerComposeDisplayModel3 = optionPickerComposeDisplayModel;
            } else {
                String string2 = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                int i6 = j70.c.hyperion_slate_900;
                float fH2 = h.h(0);
                List<String> list8 = list3;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list8, 10));
                for (String str12 : list8) {
                    TranslationUseCase translationUseCase4 = this.translationUseCase;
                    Locale locale2 = Locale.ROOT;
                    String lowerCase5 = str12.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    String strLocalize4 = translationUseCase4.localize("serve_method.label." + lowerCase5 + ".text");
                    int iF5 = j.b.f();
                    AutomationID automationID3 = AutomationID.DINNING_METHOD_METHOD;
                    String lowerCase6 = str12.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase6, "toLowerCase(...)");
                    arrayList2.add(new OptionPickerItemDisplayModel(str12, false, strLocalize4, iF5, BitmapDescriptorFactory.HUE_RED, (String) null, 0, (Integer) null, (Integer) null, (String) null, (Integer) null, (Object) null, new OptionPickerItemAccessibility(ViewXKt.applyValue(automationID3, MapsKt.mapOf(TuplesKt.to("{method}", lowerCase6))), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 126, (DefaultConstructorMarker) null), 0, 0, (Integer) null, (CharSequence) null, (Integer) null, 0, 0, false, 2093040, (DefaultConstructorMarker) null));
                }
                optionPickerComposeDisplayModel3 = new OptionPickerComposeDisplayModel(string2, false, 2, (String) null, (String) null, (String) null, 0, 0, BitmapDescriptorFactory.HUE_RED, i6, 0, (Integer) null, (String) null, 0L, (d0) null, fH2, false, arrayList2, new OptionPickerAccessibility((String) null, (String) null, AutomationID.DINNING_METHOD_TITLE.getValue(), AutomationID.DINNING_METHOD_DESCRIPTION.getValue(), (String) null, (String) null, (String) null, 115, (DefaultConstructorMarker) null), 32248, (DefaultConstructorMarker) null);
            }
            return new ServeMethodSectionDisplayModel(iconTitleDisplayModel, optionPickerComposeDisplayModel2, null, null, optionPickerComposeDisplayModel3, null, null, false, null, null, BitmapDescriptorFactory.HUE_RED, 0L, null, 0, 0, 32676, null);
        }
        PoiLocationConfig poiLocationConfig3 = (PoiLocationConfig) poiLocationConfig;
        if (poiLocationConfig3 == null) {
            return null;
        }
        c01801.L$0 = SpillingKt.nullOutSpilledVariable(str4);
        c01801.L$1 = str3;
        c01801.L$2 = poiLocationConfig3;
        c01801.label = 2;
        Object pickupMethodKeyList = getPickupMethodKeyList(poiLocationConfig3, c01801);
        if (pickupMethodKeyList != coroutine_suspended) {
            str5 = str3;
            obj = pickupMethodKeyList;
            str6 = str4;
            poiLocationConfig2 = poiLocationConfig3;
            list = (List) obj;
            c01801.L$0 = SpillingKt.nullOutSpilledVariable(str6);
            c01801.L$1 = str5;
            c01801.L$2 = SpillingKt.nullOutSpilledVariable(poiLocationConfig2);
            c01801.L$3 = list;
            c01801.label = 3;
            serveMethodKeyList = getServeMethodKeyList(poiLocationConfig2, c01801);
            if (serveMethodKeyList != coroutine_suspended) {
                list2 = list;
                obj = serveMethodKeyList;
                str7 = str5;
                list3 = (List) obj;
                list4 = list2;
                return list4 == null ? null : null;
                IconTitleDisplayModel iconTitleDisplayModel2 = new IconTitleDisplayModel(this.translationUseCase.localize("section.title.serve_method.text"), 0, 0, Boxing.boxInt(R.drawable.servemethod), 0, AutomationID.DINNING_OPTION_TITLE.getValue(), (String) null, 86, (DefaultConstructorMarker) null);
                if (list4 != null) {
                    optionPickerComposeDisplayModel = null;
                    optionPickerComposeDisplayModel2 = null;
                } else {
                    optionPickerComposeDisplayModel = null;
                    optionPickerComposeDisplayModel2 = null;
                }
                list6 = list3;
                if (list6 != null) {
                    optionPickerComposeDisplayModel3 = optionPickerComposeDisplayModel;
                } else {
                    optionPickerComposeDisplayModel3 = optionPickerComposeDisplayModel;
                }
                return new ServeMethodSectionDisplayModel(iconTitleDisplayModel2, optionPickerComposeDisplayModel2, null, null, optionPickerComposeDisplayModel3, null, null, false, null, null, BitmapDescriptorFactory.HUE_RED, 0L, null, 0, 0, 32676, null);
            }
        }
        return coroutine_suspended;
    }

    public final Object getServeMethodKeyList(PoiLocationConfig poiLocationConfig, Continuation<? super List<String>> continuation) {
        OrderOptions orderOptions;
        List<String> serve_method;
        SalesConfig salesConfig = poiLocationConfig.getSalesConfig();
        if (salesConfig == null || (orderOptions = salesConfig.getOrderOptions()) == null || (serve_method = orderOptions.getSERVE_METHOD()) == null) {
            return null;
        }
        return serve_method;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isGuestSelectionEnabled(String str, Continuation<? super Boolean> continuation) {
        C01811 c01811;
        Object obj;
        OrderOptions orderOptions;
        Boolean no_of_guest;
        if (continuation instanceof C01811) {
            c01811 = (C01811) continuation;
            int i = c01811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01811.label = i - Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(continuation);
            }
        } else {
            c01811 = new C01811(continuation);
        }
        Object localPoiLocationConfigWithException = c01811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01811.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
                if (str == null) {
                    return Boxing.boxBoolean(false);
                }
                Result.Companion companion = Result.Companion;
                PoiLocationConfigRepository poiLocationConfigRepository = this.poiLocationConfigRepository;
                c01811.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01811.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c01811.I$0 = 0;
                c01811.label = 1;
                localPoiLocationConfigWithException = poiLocationConfigRepository.getLocalPoiLocationConfigWithException(str, c01811);
                if (localPoiLocationConfigWithException == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(localPoiLocationConfigWithException);
            }
            obj = Result.constructor-impl((PoiLocationConfig) localPoiLocationConfigWithException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        PoiLocationConfig poiLocationConfig = (PoiLocationConfig) obj;
        if (poiLocationConfig == null) {
            return Boxing.boxBoolean(false);
        }
        SalesConfig salesConfig = poiLocationConfig.getSalesConfig();
        return (salesConfig == null || (orderOptions = salesConfig.getOrderOptions()) == null || (no_of_guest = orderOptions.getNO_OF_GUEST()) == null) ? Boxing.boxBoolean(false) : Boxing.boxBoolean(no_of_guest.booleanValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isOfferEnabled(String str, Continuation<? super Boolean> continuation) {
        C01821 c01821;
        Object obj;
        if (continuation instanceof C01821) {
            c01821 = (C01821) continuation;
            int i = c01821.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01821.label = i - Integer.MIN_VALUE;
            } else {
                c01821 = new C01821(continuation);
            }
        } else {
            c01821 = new C01821(continuation);
        }
        Object salesConfig = c01821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01821.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(salesConfig);
                Result.Companion companion = Result.Companion;
                c01821.L$0 = SpillingKt.nullOutSpilledVariable(str);
                c01821.L$1 = SpillingKt.nullOutSpilledVariable(this);
                c01821.I$0 = 0;
                c01821.label = 1;
                salesConfig = getSalesConfig(str, c01821);
                if (salesConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(salesConfig);
            }
            obj = Result.constructor-impl((SalesConfig) salesConfig);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        SalesConfig salesConfig2 = (SalesConfig) obj;
        if (salesConfig2 == null) {
            return Boxing.boxBoolean(false);
        }
        Boolean allowOffer = salesConfig2.getAllowOffer();
        return Boxing.boxBoolean(allowOffer != null ? allowOffer.booleanValue() : false);
    }

    public final Object validatePoiLocationConfig(String str, Continuation<? super Serializable> continuation) {
        return i.g(g1.b(), new AnonymousClass2(str, this, null), continuation);
    }
}
