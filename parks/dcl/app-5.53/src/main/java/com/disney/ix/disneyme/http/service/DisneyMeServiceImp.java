package com.disney.ix.disneyme.http.service;

import com.braze.models.FeatureFlag;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.ix.disneyme.core.domain.IxDisneyMeService;
import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.item.AvatarManifestItem;
import com.disney.ix.disneyme.core.models.item.Inventory;
import com.disney.ix.disneyme.core.models.item.InventoryItem;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.content.NullBody;
import io.ktor.http.content.OutgoingContent;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: DisneyMeServiceImp.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000fJ\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u001a\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\tH\u0096@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u0016H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0096@¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/ix/disneyme/http/service/DisneyMeServiceImp;", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "httpClient", "Lio/ktor/client/HttpClient;", "configuration", "Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;", "<init>", "(Lio/ktor/client/HttpClient;Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;)V", "watchDna", "Lkotlinx/coroutines/flow/Flow;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDna", "", "dna", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "watchInventory", "", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;", "watchManifest", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;", "watchOutfits", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "addOutfit", "outfits", "(Lcom/disney/ix/disneyme/core/models/outfits/Outfits;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOutfit", "markItemAsSeen", FeatureFlag.ID, "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ix-disneyme-http_release"}, k = 1, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nDisneyMeServiceImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 RequestBody.kt\nio/ktor/client/request/RequestBodyKt\n+ 4 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n*L\n1#1,82:1\n354#2:83\n241#2:84\n119#2,2:102\n22#2:104\n354#2:105\n241#2:106\n119#2,2:124\n22#2:126\n354#2:127\n241#2:128\n119#2,2:146\n22#2:148\n343#2:149\n233#2:150\n109#2,2:168\n22#2:170\n16#3,4:85\n21#3,10:92\n16#3,4:107\n21#3,10:114\n16#3,4:129\n21#3,10:136\n16#3,4:151\n21#3,10:158\n17#4,3:89\n17#4,3:111\n17#4,3:133\n17#4,3:155\n*S KotlinDebug\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp\n*L\n32#1:83\n32#1:84\n32#1:102,2\n32#1:104\n62#1:105\n62#1:106\n62#1:124,2\n62#1:126\n69#1:127\n69#1:128\n69#1:146,2\n69#1:148\n76#1:149\n76#1:150\n76#1:168,2\n76#1:170\n34#1:85,4\n34#1:92,10\n64#1:107,4\n64#1:114,10\n71#1:129,4\n71#1:136,10\n78#1:151,4\n78#1:158,10\n34#1:89,3\n64#1:111,3\n71#1:133,3\n78#1:155,3\n*E\n"})
public final class DisneyMeServiceImp implements IxDisneyMeService {
    private final DisneyMeServiceConfiguration configuration;
    private final HttpClient httpClient;

    public DisneyMeServiceImp(HttpClient httpClient, DisneyMeServiceConfiguration disneyMeServiceConfiguration) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(disneyMeServiceConfiguration, "configuration");
        this.httpClient = httpClient;
        this.configuration = disneyMeServiceConfiguration;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchDna$2, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyMeServiceImp.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/disneyme/core/models/dna/Dna;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchDna$2", f = "DisneyMeServiceImp.kt", i = {0, 1}, l = {91, 92, 28}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDisneyMeServiceImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchDna$2\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 4 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 5 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n*L\n1#1,82:1\n329#2,4:83\n225#2:87\n99#2,2:89\n22#2:91\n331#3:88\n156#4:92\n17#5,3:93\n*S KotlinDebug\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchDna$2\n*L\n27#1:83,4\n27#1:87\n27#1:89,2\n27#1:91\n27#1:88\n27#1:92\n27#1:93,3\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Dna>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = DisneyMeServiceImp.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        public final Object invoke(FlowCollector<? super Dna> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r1.emit((com.disney.ix.disneyme.core.models.dna.Dna) r9, r8) == r0) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                HttpClient httpClient = DisneyMeServiceImp.this.httpClient;
                String getAvatarDnaUrl = DisneyMeServiceImp.this.configuration.getGetAvatarDnaUrl();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, getAvatarDnaUrl);
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.L$0 = flowCollector2;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = objExecute;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = null;
                this.label = 3;
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            HttpClientCall call = ((HttpResponse) obj).getCall();
            KType kTypeNullableTypeOf = Reflection.nullableTypeOf(Dna.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeNullableTypeOf), Reflection.getOrCreateKotlinClass(Dna.class), kTypeNullableTypeOf);
            this.L$0 = flowCollector;
            this.label = 2;
            obj = call.bodyNullable(typeInfoTypeInfoImpl, this);
            if (obj != coroutine_suspended) {
                this.L$0 = null;
                this.label = 3;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object watchDna(Continuation<? super Flow<Dna>> continuation) {
        return FlowKt.flow(new AnonymousClass2(null));
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object updateDna(Dna dna, Continuation<? super Unit> continuation) {
        HttpClient httpClient = this.httpClient;
        String updateAvatarDnaUrl = this.configuration.getUpdateAvatarDnaUrl();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, updateAvatarDnaUrl);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        if (dna == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KType kTypeTypeOf = Reflection.typeOf(Dna.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Dna.class), kTypeTypeOf));
        } else {
            httpRequestBuilder.setBody(dna);
            KType kTypeTypeOf2 = Reflection.typeOf(Dna.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(Dna.class), kTypeTypeOf2));
        }
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        Object objExecute = new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
        return objExecute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecute : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchInventory$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeServiceImp.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/disney/ix/disneyme/core/models/item/InventoryItem;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchInventory$2", f = "DisneyMeServiceImp.kt", i = {0, 1}, l = {91, 92, 43, 45}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDisneyMeServiceImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchInventory$2\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 4 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 5 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n*L\n1#1,82:1\n329#2,4:83\n225#2:87\n99#2,2:89\n22#2:91\n331#3:88\n156#4:92\n17#5,3:93\n*S KotlinDebug\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchInventory$2\n*L\n40#1:83,4\n40#1:87\n40#1:89,2\n40#1:91\n40#1:88\n42#1:92\n42#1:93,3\n*E\n"})
    static final class C03262 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends InventoryItem>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C03262(Continuation<? super C03262> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03262 c03262 = DisneyMeServiceImp.this.new C03262(continuation);
            c03262.L$0 = obj;
            return c03262;
        }

        public final Object invoke(FlowCollector<? super List<InventoryItem>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00b2, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x00d6, code lost:
        
            if (r1.emit(r11, r10) == r0) goto L35;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                HttpClient httpClient = DisneyMeServiceImp.this.httpClient;
                String getInventoryDataUrl = DisneyMeServiceImp.this.configuration.getGetInventoryDataUrl();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, getInventoryDataUrl);
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.L$0 = flowCollector2;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = objExecute;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (obj != null) {
                    List<InventoryItem> inventory = ((Inventory) obj).getInventory();
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.disney.ix.disneyme.core.models.item.Inventory");
                }
            } else {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            HttpResponse httpResponse = (HttpResponse) obj;
            int value = httpResponse.getStatus().getValue();
            if (200 > value || value >= 300) {
                if (httpResponse.getStatus().getValue() == 404) {
                    List listEmptyList = CollectionsKt.emptyList();
                    this.L$0 = null;
                    this.label = 4;
                }
                return Unit.INSTANCE;
            }
            HttpClientCall call = httpResponse.getCall();
            KType kTypeTypeOf = Reflection.typeOf(Inventory.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Inventory.class), kTypeTypeOf);
            this.L$0 = flowCollector;
            this.label = 2;
            obj = call.bodyNullable(typeInfoTypeInfoImpl, this);
            if (obj != coroutine_suspended) {
                if (obj != null) {
                    List<InventoryItem> inventory2 = ((Inventory) obj).getInventory();
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.disney.ix.disneyme.core.models.item.Inventory");
                }
            }
            return coroutine_suspended;
        }
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object watchInventory(Continuation<? super Flow<? extends List<InventoryItem>>> continuation) {
        return FlowKt.flow(new C03262(null));
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchManifest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeServiceImp.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/disney/ix/disneyme/core/models/item/AvatarManifestItem;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchManifest$2", f = "DisneyMeServiceImp.kt", i = {0, 1}, l = {91, 92, 52}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDisneyMeServiceImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchManifest$2\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 4 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 5 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n*L\n1#1,82:1\n329#2,4:83\n225#2:87\n99#2,2:89\n22#2:91\n331#3:88\n156#4:92\n17#5,3:93\n*S KotlinDebug\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchManifest$2\n*L\n51#1:83,4\n51#1:87\n51#1:89,2\n51#1:91\n51#1:88\n51#1:92\n51#1:93,3\n*E\n"})
    static final class C03272 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends AvatarManifestItem>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C03272(Continuation<? super C03272> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03272 c03272 = DisneyMeServiceImp.this.new C03272(continuation);
            c03272.L$0 = obj;
            return c03272;
        }

        public final Object invoke(FlowCollector<? super List<AvatarManifestItem>> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x009b  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ac  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x00a6, code lost:
        
            if (r1.emit((java.util.List) r9, r8) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                HttpClient httpClient = DisneyMeServiceImp.this.httpClient;
                String avatarManifestUrl = DisneyMeServiceImp.this.configuration.getAvatarManifestUrl();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, avatarManifestUrl);
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.L$0 = flowCollector2;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = objExecute;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (obj != null) {
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.disney.ix.disneyme.core.models.item.AvatarManifestItem>");
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            HttpClientCall call = ((HttpResponse) obj).getCall();
            KType kTypeTypeOf = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(AvatarManifestItem.class)));
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(List.class), kTypeTypeOf);
            this.L$0 = flowCollector;
            this.label = 2;
            obj = call.bodyNullable(typeInfoTypeInfoImpl, this);
            if (obj != coroutine_suspended) {
                if (obj != null) {
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.disney.ix.disneyme.core.models.item.AvatarManifestItem>");
                }
            }
            return coroutine_suspended;
        }
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object watchManifest(Continuation<? super Flow<? extends List<AvatarManifestItem>>> continuation) {
        return FlowKt.flow(new C03272(null));
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchOutfits$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeServiceImp.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;"}, k = 3, mv = {2, 0, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.service.DisneyMeServiceImp$watchOutfits$2", f = "DisneyMeServiceImp.kt", i = {0, 1}, l = {91, 92, 58}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDisneyMeServiceImp.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchOutfits$2\n+ 2 builders.kt\nio/ktor/client/request/BuildersKt\n+ 3 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 4 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 5 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n*L\n1#1,82:1\n329#2,4:83\n225#2:87\n99#2,2:89\n22#2:91\n331#3:88\n156#4:92\n17#5,3:93\n*S KotlinDebug\n*F\n+ 1 DisneyMeServiceImp.kt\ncom/disney/ix/disneyme/http/service/DisneyMeServiceImp$watchOutfits$2\n*L\n57#1:83,4\n57#1:87\n57#1:89,2\n57#1:91\n57#1:88\n57#1:92\n57#1:93,3\n*E\n"})
    static final class C03282 extends SuspendLambda implements Function2<FlowCollector<? super Outfits>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C03282(Continuation<? super C03282> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03282 c03282 = DisneyMeServiceImp.this.new C03282(continuation);
            c03282.L$0 = obj;
            return c03282;
        }

        public final Object invoke(FlowCollector<? super Outfits> flowCollector, Continuation<? super Unit> continuation) {
            return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x008e  */
        /* JADX WARN: Code duplicated, block: B:25:0x009f  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            if (r1.emit((com.disney.ix.disneyme.core.models.outfits.Outfits) r9, r8) == r0) goto L22;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector2 = (FlowCollector) this.L$0;
                HttpClient httpClient = DisneyMeServiceImp.this.httpClient;
                String getOutfitDataUrl = DisneyMeServiceImp.this.configuration.getGetOutfitDataUrl();
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, getOutfitDataUrl);
                httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getGet());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                this.L$0 = flowCollector2;
                this.label = 1;
                Object objExecute = httpStatement.execute(this);
                if (objExecute != coroutine_suspended) {
                    flowCollector = flowCollector2;
                    obj = objExecute;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else if (i == 2) {
                flowCollector = (FlowCollector) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (obj != null) {
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.disney.ix.disneyme.core.models.outfits.Outfits");
                }
            } else {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            HttpClientCall call = ((HttpResponse) obj).getCall();
            KType kTypeTypeOf = Reflection.typeOf(Outfits.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Outfits.class), kTypeTypeOf);
            this.L$0 = flowCollector;
            this.label = 2;
            obj = call.bodyNullable(typeInfoTypeInfoImpl, this);
            if (obj != coroutine_suspended) {
                if (obj != null) {
                    this.L$0 = null;
                    this.label = 3;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.disney.ix.disneyme.core.models.outfits.Outfits");
                }
            }
            return coroutine_suspended;
        }
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object watchOutfits(Continuation<? super Flow<Outfits>> continuation) {
        return FlowKt.flow(new C03282(null));
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object addOutfit(Outfits outfits, Continuation<? super Unit> continuation) {
        HttpClient httpClient = this.httpClient;
        String saveOutfitDataUrl = this.configuration.getSaveOutfitDataUrl();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, saveOutfitDataUrl);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        if (outfits == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KType kTypeTypeOf = Reflection.typeOf(Outfits.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Outfits.class), kTypeTypeOf));
        } else {
            httpRequestBuilder.setBody(outfits);
            KType kTypeTypeOf2 = Reflection.typeOf(Outfits.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(Outfits.class), kTypeTypeOf2));
        }
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        Object objExecute = new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
        return objExecute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecute : Unit.INSTANCE;
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object removeOutfit(Outfits outfits, Continuation<? super Unit> continuation) {
        HttpClient httpClient = this.httpClient;
        String removeOutfitDataUrl = this.configuration.getRemoveOutfitDataUrl();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, removeOutfitDataUrl);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        if (outfits == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KType kTypeTypeOf = Reflection.typeOf(Outfits.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Outfits.class), kTypeTypeOf));
        } else {
            httpRequestBuilder.setBody(outfits);
            KType kTypeTypeOf2 = Reflection.typeOf(Outfits.class);
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(Outfits.class), kTypeTypeOf2));
        }
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPut());
        Object objExecute = new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
        return objExecute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecute : Unit.INSTANCE;
    }

    @Override // com.disney.ix.disneyme.core.domain.IxDisneyMeService
    public Object markItemAsSeen(String str, Continuation<? super Unit> continuation) {
        HttpClient httpClient = this.httpClient;
        String markItemAsSeenUrl = this.configuration.getMarkItemAsSeenUrl();
        HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url(httpRequestBuilder, markItemAsSeenUrl);
        HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("inventoryItemId", str));
        if (mapMapOf == null) {
            httpRequestBuilder.setBody(NullBody.INSTANCE);
            KTypeProjection.Companion companion = KTypeProjection.Companion;
            KType kTypeTypeOf = Reflection.typeOf(Map.class, companion.invariant(Reflection.typeOf(String.class)), companion.invariant(Reflection.typeOf(String.class)));
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(Map.class), kTypeTypeOf));
        } else if (mapMapOf instanceof OutgoingContent) {
            httpRequestBuilder.setBody(mapMapOf);
            httpRequestBuilder.setBodyType(null);
        } else {
            httpRequestBuilder.setBody(mapMapOf);
            KTypeProjection.Companion companion2 = KTypeProjection.Companion;
            KType kTypeTypeOf2 = Reflection.typeOf(Map.class, companion2.invariant(Reflection.typeOf(String.class)), companion2.invariant(Reflection.typeOf(String.class)));
            httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(Map.class), kTypeTypeOf2));
        }
        httpRequestBuilder.setMethod(HttpMethod.INSTANCE.getPost());
        Object objExecute = new HttpStatement(httpRequestBuilder, httpClient).execute(continuation);
        return objExecute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExecute : Unit.INSTANCE;
    }
}
