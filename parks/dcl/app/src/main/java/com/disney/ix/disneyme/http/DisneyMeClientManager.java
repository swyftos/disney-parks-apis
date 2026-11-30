package com.disney.ix.disneyme.http;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.ix.disneyme.core.domain.IxDisneyMeRepository;
import com.disney.ix.disneyme.core.domain.IxDisneyMeService;
import com.disney.ix.disneyme.core.models.dna.Dna;
import com.disney.ix.disneyme.core.models.dna.Equipment;
import com.disney.ix.disneyme.core.models.item.Item;
import com.disney.ix.disneyme.core.models.outfits.Outfit;
import com.disney.ix.disneyme.core.models.outfits.Outfits;
import com.disney.ix.disneyme.http.repository.DisneyMeRepositoryImp;
import com.disney.ix.disneyme.http.service.DisneyMeServiceConfiguration;
import com.disney.ix.disneyme.http.service.DisneyMeServiceImp;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientJvmKt;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation;
import io.ktor.client.plugins.logging.LogLevel;
import io.ktor.client.plugins.logging.Logging;
import io.ktor.client.request.UtilsKt;
import io.ktor.serialization.kotlinx.json.JsonSupportKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: DisneyMeClientManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0087@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0087@¢\u0006\u0004\b\u000f\u0010\bJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0087@¢\u0006\u0004\b\u0011\u0010\bJ \u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0087@¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0087@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0087@¢\u0006\u0004\b\u001a\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u001a\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b\u001f\u0010 R \u0010\"\u001a\u00020!8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010 \u001a\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010-\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/disney/ix/disneyme/http/DisneyMeClientManager;", "", "Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;", "configuration", "<init>", "(Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;)V", "Lcom/disney/ix/disneyme/core/models/dna/Dna;", "getAvatarDNA", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dna", "", "updateAvatarDNA", "(Lcom/disney/ix/disneyme/core/models/dna/Dna;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/disney/ix/disneyme/core/models/item/Item;", "getAvatarInventory", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "getOutfits", "", "id", "Lcom/disney/ix/disneyme/core/models/dna/Equipment;", "equipment", "addOutfit", "(Ljava/lang/String;Lcom/disney/ix/disneyme/core/models/dna/Equipment;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeOutfit", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "markItemAsSeen", "Lcom/disney/ix/disneyme/http/service/DisneyMeServiceConfiguration;", "Lio/ktor/client/HttpClient;", AssuranceConstants.AssuranceEventType.CLIENT, "Lio/ktor/client/HttpClient;", "getClient$annotations", "()V", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope$ix_disneyme_http_release", "()Lkotlinx/coroutines/CoroutineScope;", "getCoroutineScope$ix_disneyme_http_release$annotations", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "service", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeService;", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeRepository;", "repository", "Lcom/disney/ix/disneyme/core/domain/IxDisneyMeRepository;", "outfits", "Lcom/disney/ix/disneyme/core/models/outfits/Outfits;", "ix-disneyme-http_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisneyMeClientManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisneyMeClientManager.kt\ncom/disney/ix/disneyme/http/DisneyMeClientManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1557#2:179\n1628#2,3:180\n1557#2:184\n1628#2,3:185\n1#3:183\n*S KotlinDebug\n*F\n+ 1 DisneyMeClientManager.kt\ncom/disney/ix/disneyme/http/DisneyMeClientManager\n*L\n139#1:179\n139#1:180,3\n155#1:184\n155#1:185,3\n*E\n"})
public final class DisneyMeClientManager {
    private final HttpClient client;
    private final DisneyMeServiceConfiguration configuration;
    private final CoroutineScope coroutineScope;
    private Outfits outfits;
    private final IxDisneyMeRepository repository;
    private final IxDisneyMeService service;

    public DisneyMeClientManager(DisneyMeServiceConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.configuration = configuration;
        HttpClient HttpClient = HttpClientJvmKt.HttpClient(new Function1() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyMeClientManager.client$lambda$4(this.f$0, (HttpClientConfig) obj);
            }
        });
        this.client = HttpClient;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getDefault()));
        DisneyMeServiceImp disneyMeServiceImp = new DisneyMeServiceImp(HttpClient, configuration);
        this.service = disneyMeServiceImp;
        this.repository = new DisneyMeRepositoryImp(disneyMeServiceImp);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$4(final DisneyMeClientManager disneyMeClientManager, HttpClientConfig HttpClient) {
        Intrinsics.checkNotNullParameter(HttpClient, "$this$HttpClient");
        HttpClient.install(Logging.INSTANCE, new Function1() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyMeClientManager.client$lambda$4$lambda$0((Logging.Config) obj);
            }
        });
        DefaultRequestKt.defaultRequest(HttpClient, new Function1() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyMeClientManager.client$lambda$4$lambda$1(this.f$0, (DefaultRequest.DefaultRequestBuilder) obj);
            }
        });
        HttpClient.install(ContentNegotiation.INSTANCE, new Function1() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyMeClientManager.client$lambda$4$lambda$3((ContentNegotiation.Config) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$4$lambda$0(Logging.Config install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        install.setLevel(LogLevel.ALL);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$4$lambda$1(DisneyMeClientManager disneyMeClientManager, DefaultRequest.DefaultRequestBuilder defaultRequest) {
        Intrinsics.checkNotNullParameter(defaultRequest, "$this$defaultRequest");
        UtilsKt.header(defaultRequest, "Content-Type", "application/json");
        UtilsKt.header(defaultRequest, AbstractCBLWebSocket.HEADER_AUTH, "Bearer " + disneyMeClientManager.configuration.getAuthToken());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$4$lambda$3(ContentNegotiation.Config install) {
        Intrinsics.checkNotNullParameter(install, "$this$install");
        JsonSupportKt.json$default(install, JsonKt.Json$default(null, new Function1() { // from class: com.disney.ix.disneyme.http.DisneyMeClientManager$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DisneyMeClientManager.client$lambda$4$lambda$3$lambda$2((JsonBuilder) obj);
            }
        }, 1, null), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit client$lambda$4$lambda$3$lambda$2(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setExplicitNulls(false);
        Json.setPrettyPrint(true);
        Json.setLenient(true);
        return Unit.INSTANCE;
    }

    public final Object getAvatarDNA(Continuation<? super Dna> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new DisneyMeClientManager$getAvatarDNA$2$1(this, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.DisneyMeClientManager$updateAvatarDNA$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeClientManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$updateAvatarDNA$2", f = "DisneyMeClientManager.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class C12032 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Dna $dna;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12032(Dna dna, Continuation<? super C12032> continuation) {
            super(2, continuation);
            this.$dna = dna;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyMeClientManager.this.new C12032(this.$dna, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12032) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IxDisneyMeRepository ixDisneyMeRepository = DisneyMeClientManager.this.repository;
                Dna dna = this.$dna;
                this.label = 1;
                if (ixDisneyMeRepository.updateDna(dna, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object updateAvatarDNA(Dna dna, Continuation<? super Unit> continuation) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C12032(dna, null), 3, null);
        return Unit.INSTANCE;
    }

    public final Object getAvatarInventory(Continuation<? super List<Item>> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new DisneyMeClientManager$getAvatarInventory$2$1(this, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    public final Object getOutfits(Continuation<? super Outfits> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new DisneyMeClientManager$getOutfits$2$1(this, safeContinuation, null), 3, null);
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object addOutfit(String str, Equipment equipment, Continuation<? super Unit> continuation) {
        List mutableList;
        Outfits outfits;
        List<Outfit> outfits2;
        Outfit outfit = new Outfit(str, equipment);
        Outfits outfits3 = this.outfits;
        int i = 2;
        String str2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (outfits3 == null) {
            List listListOf = CollectionsKt.listOf(outfit);
            Outfits outfits4 = new Outfits(listListOf, str2, i, (DefaultConstructorMarker) (objArr5 == true ? 1 : 0));
            this.outfits = new Outfits(listListOf, (String) (objArr4 == true ? 1 : 0), i, (DefaultConstructorMarker) (objArr3 == true ? 1 : 0));
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass2(outfits4, null), 3, null);
        } else {
            if (outfits3 == null || (outfits2 = outfits3.getOutfits()) == null) {
                mutableList = null;
            } else {
                List<Outfit> list = outfits2;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((Outfit) it.next());
                }
                mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            }
            if (mutableList != null) {
                Boxing.boxBoolean(mutableList.add(outfit));
            }
            if (mutableList != null) {
                outfits = new Outfits(mutableList, (String) (objArr2 == true ? 1 : 0), i, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
            } else {
                outfits = null;
            }
            this.outfits = outfits;
            BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new AnonymousClass3(outfits, this, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.DisneyMeClientManager$addOutfit$2, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyMeClientManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$addOutfit$2", f = "DisneyMeClientManager.kt", i = {}, l = {136}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Outfits $newOutfitList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Outfits outfits, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$newOutfitList = outfits;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyMeClientManager.this.new AnonymousClass2(this.$newOutfitList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IxDisneyMeRepository ixDisneyMeRepository = DisneyMeClientManager.this.repository;
                Outfits outfits = this.$newOutfitList;
                this.label = 1;
                if (ixDisneyMeRepository.addOutfit(outfits, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.DisneyMeClientManager$addOutfit$3, reason: invalid class name */
    /* JADX INFO: compiled from: DisneyMeClientManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$addOutfit$3", f = "DisneyMeClientManager.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Outfits $newOutfits;
        int label;
        final /* synthetic */ DisneyMeClientManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Outfits outfits, DisneyMeClientManager disneyMeClientManager, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$newOutfits = outfits;
            this.this$0 = disneyMeClientManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$newOutfits, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$newOutfits != null) {
                    IxDisneyMeRepository ixDisneyMeRepository = this.this$0.repository;
                    Outfits outfits = this.$newOutfits;
                    this.label = 1;
                    if (ixDisneyMeRepository.addOutfit(outfits, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object removeOutfit(String str, Continuation<? super Unit> continuation) {
        List mutableList;
        Outfit outfit;
        Outfits outfits;
        Object next;
        List<Outfit> outfits2;
        Outfits outfits3 = this.outfits;
        String str2 = null;
        Object[] objArr = 0;
        if (outfits3 == null || (outfits2 = outfits3.getOutfits()) == null) {
            mutableList = null;
        } else {
            List<Outfit> list = outfits2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((Outfit) it.next());
            }
            mutableList = CollectionsKt.toMutableList((Collection) arrayList);
        }
        if (mutableList != null) {
            Iterator it2 = mutableList.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((Outfit) next).getOutfitId(), str));
            outfit = (Outfit) next;
        } else {
            outfit = null;
        }
        if (outfit != null) {
            mutableList.remove(outfit);
        }
        if (mutableList != null) {
            outfits = new Outfits(mutableList, str2, 2, (DefaultConstructorMarker) (objArr == true ? 1 : 0));
        } else {
            outfits = null;
        }
        this.outfits = outfits;
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C12022(outfits, this, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.DisneyMeClientManager$removeOutfit$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeClientManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$removeOutfit$2", f = "DisneyMeClientManager.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class C12022 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Outfits $newOutfits;
        int label;
        final /* synthetic */ DisneyMeClientManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12022(Outfits outfits, DisneyMeClientManager disneyMeClientManager, Continuation<? super C12022> continuation) {
            super(2, continuation);
            this.$newOutfits = outfits;
            this.this$0 = disneyMeClientManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C12022(this.$newOutfits, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12022) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$newOutfits != null) {
                    IxDisneyMeRepository ixDisneyMeRepository = this.this$0.repository;
                    Outfits outfits = this.$newOutfits;
                    this.label = 1;
                    if (ixDisneyMeRepository.removeOutfit(outfits, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.ix.disneyme.http.DisneyMeClientManager$markItemAsSeen$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DisneyMeClientManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.ix.disneyme.http.DisneyMeClientManager$markItemAsSeen$2", f = "DisneyMeClientManager.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    static final class C12012 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12012(String str, Continuation<? super C12012> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DisneyMeClientManager.this.new C12012(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C12012) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                IxDisneyMeRepository ixDisneyMeRepository = DisneyMeClientManager.this.repository;
                String str = this.$id;
                this.label = 1;
                if (ixDisneyMeRepository.markItemAsSeen(str, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object markItemAsSeen(String str, Continuation<? super Unit> continuation) {
        BuildersKt__Builders_commonKt.launch$default(this.coroutineScope, null, null, new C12012(str, null), 3, null);
        return Unit.INSTANCE;
    }
}
