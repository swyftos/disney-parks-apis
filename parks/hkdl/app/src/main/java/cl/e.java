package cl;

import ab.d0;
import ab.s;
import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.hkdlcore.constants.EndpointConstant;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.data.datasource.LocalPreferenceDataSource;
import com.disney.hkdlcore.data.datasource.entity.AkamaiResponse;
import com.disney.hkdlcore.data.datasource.entity.AkamaiUDSErrorResponse;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.data.datasource.entity.GenericError;
import com.disney.hkdlcore.data.datasource.entity.HTTPMethod;
import com.disney.hkdlcore.data.datasource.entity.HttpResult;
import com.disney.hkdlcore.data.datasource.entity.NetworkDomain;
import com.disney.hkdlcore.data.datasource.entity.NotFoundError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.di.managers.NetworkManager;
import com.disney.hkdlcore.networks.decoder.DecoderType;
import com.disney.hkdlcore.utilities.LocalFileUtils;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.squareup.moshi.adapters.Rfc3339DateJsonAdapter;
import com.squareup.moshi.q;
import il.a0;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import rb.u;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u0000 32\u00020\u0001:\u0001)BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\"\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00142\b\b\u0002\u0010\u001e\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b!\u0010\u0016J0\u0010$\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010#\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b$\u0010%J \u0010'\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00102¨\u00064"}, d2 = {"Lcl/e;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "context", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "networkManager", "Lcom/disney/hkdlcore/data/datasource/LocalPreferenceDataSource;", "localPreferenceDataSource", "Lil/a0;", "translationUseCase", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "Lcl/a;", "localMyExperienceDataSource", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/hkdlcore/di/managers/NetworkManager;Lcom/disney/hkdlcore/data/datasource/LocalPreferenceDataSource;Lil/a0;Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lcl/a;Lqm/n;)V", "Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "e", "(Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "myExperienceResponse", "lastUpdateTime", C4Constants.LogDomain.DEFAULT, "j", "(Landroid/content/Context;Lcom/disney/hkdlfulfillment/data/model/MyExperienceResponse;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profileA2SAccessToken", C4Constants.LogDomain.DEFAULT, "isLocalMyExperienceNotExist", "d", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "imageUrlList", "isCacheCheckRequired", "f", "(Landroid/content/Context;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "txnhubId", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroid/content/Context;", "b", "Lcom/disney/hkdlcore/di/managers/NetworkManager;", "c", "Lcom/disney/hkdlcore/data/datasource/LocalPreferenceDataSource;", "Lil/a0;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lcl/a;", "Lqm/n;", "h", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nRemoteMyExperienceDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource\n+ 2 Type.kt\ncom/disney/hkdlcore/extensions/TypeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n3#2:285\n1563#3:286\n1634#3,3:287\n*S KotlinDebug\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource\n*L\n83#1:285\n120#1:286\n120#1:287,3\n*E\n"})
public final class e {
    public static final int i = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LocalPreferenceDataSource localPreferenceDataSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final HKDLCommonResourceManager commonResourceManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final a localMyExperienceDataSource;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final qm.n crashHelper;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource", f = "RemoteMyExperienceDataSource.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6}, l = {76, 63, 90, 97, 110, 119, 121}, m = "getMyExperience", n = {"profileA2SAccessToken", "isLocalMyExperienceNotExist", "profileA2SAccessToken", "isLocalMyExperienceNotExist", "profileA2SAccessToken", "response", MethodChannelParams.DATA, "myExperience", "it", "isLocalMyExperienceNotExist", "$i$a$-let-RemoteMyExperienceDataSource$getMyExperience$2", "profileA2SAccessToken", "response", MethodChannelParams.DATA, "myExperience", "isLocalMyExperienceNotExist", "profileA2SAccessToken", "response", "exception", "response", "isLocalMyExperienceNotExist", "profileA2SAccessToken", "response", "exception", "$this$getMyExperience_u24lambda_u241", "isLocalMyExperienceNotExist", "$i$a$-runCatching-RemoteMyExperienceDataSource$getMyExperience$3", "profileA2SAccessToken", "response", "exception", "$this$getMyExperience_u24lambda_u241", "localMyExperience", "qrUrls", "isLocalMyExperienceNotExist", "$i$a$-runCatching-RemoteMyExperienceDataSource$getMyExperience$3"}, s = {"L$0", "Z$0", "L$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "I$0"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        boolean r;
        int s;
        /* synthetic */ Object t;
        int v;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.t = obj;
            this.v |= Integer.MIN_VALUE;
            return e.this.d(null, false, this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource$getPreDownloadImageList$2", f = "RemoteMyExperienceDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nRemoteMyExperienceDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource$getPreDownloadImageList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,284:1\n1563#2:285\n1634#2,3:286\n1617#2,9:289\n1869#2:298\n1870#2:300\n1626#2:301\n1563#2:302\n1634#2,3:303\n774#2:306\n865#2,2:307\n1#3:299\n*S KotlinDebug\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource$getPreDownloadImageList$2\n*L\n197#1:285\n197#1:286,3\n199#1:289,9\n199#1:298\n199#1:300\n199#1:301\n202#1:302\n202#1:303,3\n216#1:306\n216#1:307,2\n199#1:299\n*E\n"})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends String>>, Object> {
        int j;
        final /* synthetic */ MyExperienceResponse k;
        final /* synthetic */ e l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(MyExperienceResponse myExperienceResponse, e eVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = myExperienceResponse;
            this.l = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<MyExpItem> myExpItems = this.k.getMyExpItems();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems, 10));
            Iterator<T> it = myExpItems.iterator();
            while (it.hasNext()) {
                arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
            }
            List<MyExpItem> myExpItems2 = this.k.getMyExpItems();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = myExpItems2.iterator();
            while (it2.hasNext()) {
                String strE = el.a.e((MyExpItem) it2.next());
                if (strE != null) {
                    arrayList2.add(strE);
                }
            }
            List listPlus = CollectionsKt.plus(arrayList, arrayList2);
            List<MyExpItem> myExpItems3 = this.k.getMyExpItems();
            e eVar = this.l;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems3, 10));
            for (MyExpItem myExpItem : myExpItems3) {
                eVar.commonResourceManager.setPageDynamicProperties(myExpItem.getPoiCode(), myExpItem.getType());
                String strA = eVar.translationUseCase.a("store_listing.image.pickup_counter.url");
                if (Intrinsics.areEqual(strA, "store_listing.image.pickup_counter.url")) {
                    strA = C4Constants.LogDomain.DEFAULT;
                }
                arrayList3.add(strA);
            }
            List listPlus2 = CollectionsKt.plus(listPlus, arrayList3);
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : listPlus2) {
                if (((String) obj2).length() > 0) {
                    arrayList4.add(obj2);
                }
            }
            return arrayList4;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<String>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource", f = "RemoteMyExperienceDataSource.kt", i = {0, 1}, l = {134, 132}, m = "preDownloadImageList", n = {"myExperienceResponse", "myExperienceResponse"}, s = {"L$0", "L$0"}, v = 1)
    static final class d extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        /* synthetic */ Object m;
        int o;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return e.this.g(null, this);
        }
    }

    /* JADX INFO: renamed from: cl.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)I"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource$preDownloadImageList$3", f = "RemoteMyExperienceDataSource.kt", i = {0, 0, 0}, l = {188}, m = "invokeSuspend", n = {"$this$withContext", "imageLoader", "updatedImageUrlList"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nRemoteMyExperienceDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource$preDownloadImageList$3\n+ 2 singletonImageLoaders.android.kt\ncoil3/SingletonImageLoaders_androidKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,284:1\n17#2:285\n774#3:286\n865#3,2:287\n1563#3:289\n1634#3,3:290\n*S KotlinDebug\n*F\n+ 1 RemoteMyExperienceDataSource.kt\ncom/disney/hkdlfulfillment/data/datasource/RemoteMyExperienceDataSource$preDownloadImageList$3\n*L\n145#1:285\n157#1:286\n157#1:287,2\n164#1:289\n164#1:290,3\n*E\n"})
    static final class C0003e extends SuspendLambda implements Function2<p0, Continuation<? super Integer>, Object> {
        Object j;
        Object k;
        int l;
        private /* synthetic */ Object m;
        final /* synthetic */ Context n;
        final /* synthetic */ boolean o;
        final /* synthetic */ List<String> p;
        final /* synthetic */ e q;

        /* JADX INFO: renamed from: cl.e$e$a */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/Object;"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource$preDownloadImageList$3$1$1", f = "RemoteMyExperienceDataSource.kt", i = {0}, l = {173}, m = "invokeSuspend", n = {"request"}, s = {"L$0"}, v = 1)
        static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Object>, Object> {
            Object j;
            int k;
            final /* synthetic */ Context l;
            final /* synthetic */ String m;
            final /* synthetic */ s n;
            final /* synthetic */ e o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Context context, String str, s sVar, e eVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = context;
                this.m = str;
                this.n = sVar;
                this.o = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.l, this.m, this.n, this.o, continuation);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.k;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    rb.f.a aVarE = new rb.f.a(this.l).c(this.m).e(this.m);
                    rb.c cVar = rb.c.ENABLED;
                    rb.f fVarA = aVarE.f(cVar).m(cVar).a();
                    s sVar = this.n;
                    this.j = SpillingKt.nullOutSpilledVariable(fVarA);
                    this.k = 1;
                    obj = sVar.e(fVarA, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                rb.e eVar = (rb.l) obj;
                if (eVar instanceof u) {
                    return Boxing.boxInt(jr.e.a("Download with cache checking; success url: " + this.m, new Object[0]));
                }
                if (!(eVar instanceof rb.e)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.n.a();
                fb.a aVarA = this.n.a();
                boolean z = (aVarA != null ? aVarA.b(this.m) : null) != null;
                Objects.toString(eVar.a());
                this.o.crashHelper.recordHandledException(new Exception("Async image download error: preDownloadImageList isImageExist=" + z + "; url=" + this.m));
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<Object> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0003e(Context context, boolean z, List<String> list, e eVar, Continuation<? super C0003e> continuation) {
            super(2, continuation);
            this.n = context;
            this.o = z;
            this.p = list;
            this.q = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fb.a c(Context context) {
            fb.a.a aVar = new fb.a.a();
            File cacheDir = context.getCacheDir();
            Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
            return fb.b.a(aVar, FilesKt.resolve(cacheDir, "image_cache")).c(104857600L).a();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0003e c0003e = new C0003e(this.n, this.o, this.p, this.q, continuation);
            c0003e.m = obj;
            return c0003e;
        }

        public final Object invokeSuspend(Object obj) {
            Collection arrayList;
            p0 p0Var = (p0) this.m;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.l;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                s.a aVarC = d0.a(this.n).c();
                final Context context = this.n;
                s.a aVarJ = aVarC.j(new Function0() { // from class: cl.f
                    public final Object invoke() {
                        return e.C0003e.c(context);
                    }
                });
                rb.c cVar = rb.c.ENABLED;
                s sVarD = aVarJ.k(cVar).m(cVar).d();
                if (this.o) {
                    List<String> list = this.p;
                    arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        String str = (String) obj2;
                        fb.a aVarA = sVarD.a();
                        if ((aVarA != null ? aVarA.b(str) : null) == null) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = this.p;
                }
                Collection collection = arrayList;
                if (!collection.isEmpty()) {
                    this.p.size();
                }
                Collection collection2 = collection;
                Context context2 = this.n;
                e eVar = this.q;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection2, 10));
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    ArrayList arrayList3 = arrayList2;
                    arrayList3.add(kotlinx.coroutines.i.b(p0Var, (CoroutineContext) null, (r0) null, new a(context2, (String) it.next(), sVarD, eVar, null), 3, (Object) null));
                    arrayList2 = arrayList3;
                }
                this.m = SpillingKt.nullOutSpilledVariable(p0Var);
                this.j = SpillingKt.nullOutSpilledVariable(sVarD);
                this.k = SpillingKt.nullOutSpilledVariable(collection);
                this.l = 1;
                if (kotlinx.coroutines.f.a(arrayList2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Boxing.boxInt(jr.e.a("Did download image list", new Object[0]));
        }

        public final Object invoke(p0 p0Var, Continuation<? super Integer> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.data.datasource.RemoteMyExperienceDataSource", f = "RemoteMyExperienceDataSource.kt", i = {0, 0, 0}, l = {247}, m = "prepareRedemptionOrder", n = {"profileA2SAccessToken", "txnhubId", "body"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class f extends ContinuationImpl {
        Object j;
        Object k;
        Object l;
        /* synthetic */ Object m;
        int o;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.m = obj;
            this.o |= Integer.MIN_VALUE;
            return e.this.i(null, null, this);
        }
    }

    @Inject
    public e(Context context, NetworkManager networkManager, LocalPreferenceDataSource localPreferenceDataSource, a0 a0Var, HKDLCommonResourceManager hKDLCommonResourceManager, a aVar, qm.n nVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        Intrinsics.checkNotNullParameter(localPreferenceDataSource, "localPreferenceDataSource");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(hKDLCommonResourceManager, "commonResourceManager");
        Intrinsics.checkNotNullParameter(aVar, "localMyExperienceDataSource");
        Intrinsics.checkNotNullParameter(nVar, "crashHelper");
        this.context = context;
        this.networkManager = networkManager;
        this.localPreferenceDataSource = localPreferenceDataSource;
        this.translationUseCase = a0Var;
        this.commonResourceManager = hKDLCommonResourceManager;
        this.localMyExperienceDataSource = aVar;
        this.crashHelper = nVar;
    }

    private final Object e(MyExperienceResponse myExperienceResponse, Continuation<? super List<String>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new c(myExperienceResponse, this, null), continuation);
    }

    public static /* synthetic */ Object h(e eVar, Context context, List list, boolean z, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return eVar.f(context, list, z, continuation);
    }

    private final Object j(Context context, MyExperienceResponse myExperienceResponse, String str, Continuation<? super Unit> continuation) {
        Object preferenceString;
        String json = new q.b().a(new com.squareup.moshi.kotlin.reflect.a()).c(Date.class, new Rfc3339DateJsonAdapter()).e().c(MyExperienceResponse.class).toJson(myExperienceResponse);
        LocalFileUtils localFileUtils = LocalFileUtils.INSTANCE;
        HKDLCommonResourceManager.ResourcePath.Companion companion = HKDLCommonResourceManager.ResourcePath.INSTANCE;
        String fileNameFromString = companion.getFileNameFromString(EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC);
        Intrinsics.checkNotNull(json);
        localFileUtils.writeFile(context, fileNameFromString, json);
        return (str == null || (preferenceString = this.localPreferenceDataSource.setPreferenceString(companion.getFileNameFromString(EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC), str, continuation)) != IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : preferenceString;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:0x035f  */
    /* JADX WARN: Code duplicated, block: B:104:0x036b  */
    /* JADX WARN: Code duplicated, block: B:106:0x0379  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x016f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0171  */
    /* JADX WARN: Code duplicated, block: B:43:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:46:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:50:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:54:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0237  */
    /* JADX WARN: Code duplicated, block: B:66:0x025f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x0260  */
    /* JADX WARN: Code duplicated, block: B:69:0x026d  */
    /* JADX WARN: Code duplicated, block: B:71:0x027a  */
    /* JADX WARN: Code duplicated, block: B:73:0x027f  */
    /* JADX WARN: Code duplicated, block: B:75:0x028a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0293  */
    /* JADX WARN: Code duplicated, block: B:78:0x0298  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:81:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:86:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:90:0x0309 A[Catch: all -> 0x0076, LOOP:0: B:88:0x0303->B:90:0x0309, LOOP_END, TryCatch #1 {all -> 0x0076, blocks: (B:18:0x0068, B:87:0x02ec, B:88:0x0303, B:90:0x0309, B:91:0x0317, B:84:0x02c9), top: B:110:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0347  */
    public final Object d(String str, boolean z, Continuation<? super MyExperienceResponse> continuation) throws NoWhenBranchMatchedException, CustomError {
        b bVar;
        HttpResult httpResult;
        Object obj;
        Throwable th;
        CustomError exception;
        boolean z2;
        NetworkManager networkManager;
        HTTPMethod hTTPMethod;
        Class<AkamaiResponse> cls;
        Type typeJ;
        String str2;
        String str3;
        String str4;
        Object obj2;
        String str5;
        int i2;
        boolean z3;
        String str6;
        String str7;
        boolean z4;
        NetworkManager networkManager2;
        String str8;
        Map map;
        Object obj3;
        String str9;
        boolean z5;
        Object objRequest;
        b bVar2;
        String str10;
        boolean z6;
        CustomError exception2;
        AkamaiUDSErrorResponse<?> errorResponse;
        String errorDescription;
        MyExperienceResponse myExperienceResponse;
        Context context;
        HttpResult.Success success;
        AkamaiResponse akamaiResponse;
        AkamaiResponse akamaiResponse2;
        MyExperienceResponse myExperienceResponse2;
        Map<String, List<String>> headers;
        List<String> list;
        String str11;
        Context context2;
        boolean z7;
        HttpResult httpResult2;
        int i3;
        Object objB;
        ArrayList arrayList;
        Iterator<T> it;
        Context context3;
        e eVar = this;
        boolean z8 = z;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i4 = bVar.v;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                bVar.v = i4 - Integer.MIN_VALUE;
            } else {
                bVar = eVar.new b(continuation);
            }
        } else {
            bVar = eVar.new b(continuation);
        }
        Object obj4 = bVar.t;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        HttpResult httpResult3 = null;
        try {
            switch (bVar.v) {
                case 0:
                    z2 = false;
                    ResultKt.throwOnFailure(obj4);
                    networkManager = eVar.networkManager;
                    hTTPMethod = HTTPMethod.GET;
                    cls = AkamaiResponse.class;
                    typeJ = com.squareup.moshi.s.j(cls, new Type[]{MyExperienceResponse.class});
                    Intrinsics.checkNotNullExpressionValue(typeJ, "newParameterizedType(...)");
                    str2 = EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC;
                    if (z8) {
                        z3 = true;
                        str6 = EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC;
                        str7 = str;
                        z4 = z8;
                        networkManager2 = networkManager;
                        str8 = str7;
                        map = null;
                    } else {
                        LocalPreferenceDataSource localPreferenceDataSource = eVar.localPreferenceDataSource;
                        String fileNameFromString = HKDLCommonResourceManager.ResourcePath.INSTANCE.getFileNameFromString(EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC);
                        bVar.j = SpillingKt.nullOutSpilledVariable(str);
                        bVar.k = networkManager;
                        bVar.l = EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC;
                        bVar.m = hTTPMethod;
                        str3 = str;
                        bVar.n = str3;
                        bVar.o = cls;
                        bVar.p = typeJ;
                        str4 = NetworkConstant.HEADER_IF_MODIFIED_SINCE;
                        bVar.q = NetworkConstant.HEADER_IF_MODIFIED_SINCE;
                        bVar.r = z8;
                        bVar.s = 1;
                        bVar.v = 1;
                        Object preferenceString = localPreferenceDataSource.getPreferenceString(fileNameFromString, bVar);
                        if (preferenceString == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        obj2 = preferenceString;
                        str5 = str3;
                        i2 = 1;
                        if (i2 != 0) {
                            z6 = true;
                        } else {
                            z6 = z2;
                        }
                        Map mapMapOf = MapsKt.mapOf(new Pair(str4, obj2));
                        str7 = str5;
                        str6 = str2;
                        z3 = z6;
                        z4 = z8;
                        str8 = str3;
                        networkManager2 = networkManager;
                        map = mapMapOf;
                    }
                    Class<AkamaiResponse> cls2 = cls;
                    HTTPMethod hTTPMethod2 = hTTPMethod;
                    Type type = typeJ;
                    bVar.j = SpillingKt.nullOutSpilledVariable(str8);
                    bVar.k = null;
                    bVar.l = null;
                    bVar.m = null;
                    bVar.n = null;
                    bVar.o = null;
                    bVar.p = null;
                    bVar.q = null;
                    bVar.r = z4;
                    bVar.v = 2;
                    b bVar3 = bVar;
                    obj3 = coroutine_suspended;
                    str9 = str8;
                    z5 = true;
                    objRequest = networkManager2.request((3650 & 1) != 0 ? null : null, (3650 & 2) != 0 ? null : null, str6, hTTPMethod2, (3650 & 16) != 0 ? null : str7, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, cls2, type, (3650 & 512) != 0 ? true : z3, (3650 & 1024) != 0 ? null : map, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                        public final Object invoke(Object obj5) {
                            return NetworkManager.request$lambda$0((q.b) obj5);
                        }
                    } : null, bVar3);
                    bVar2 = bVar3;
                    if (objRequest == obj3) {
                        return obj3;
                    }
                    str10 = str9;
                    httpResult3 = (HttpResult) objRequest;
                    if (httpResult3 instanceof HttpResult.Success) {
                        success = (HttpResult.Success) httpResult3;
                        akamaiResponse = (AkamaiResponse) success.getData();
                        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
                        if (akamaiResponse == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        if (akamaiResponse != null) {
                            akamaiResponse2 = akamaiResponse;
                        } else {
                            akamaiResponse2 = null;
                        }
                        if (akamaiResponse2 == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        myExperienceResponse2 = (MyExperienceResponse) akamaiResponse.getData();
                        headers = success.getHeaders();
                        if (headers != null && (list = headers.get(NetworkConstant.HEADER_LAST_MODIFIED)) != null && (str11 = (String) CollectionsKt.firstOrNull(list)) != null) {
                            context2 = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                            bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                            bVar2.m = myExperienceResponse2;
                            bVar2.n = SpillingKt.nullOutSpilledVariable(str11);
                            bVar2.r = z4;
                            bVar2.s = 0;
                            bVar2.v = 3;
                            if (eVar.j(context2, myExperienceResponse2, str11, bVar2) == obj3) {
                                return obj3;
                            }
                            z7 = z4;
                            httpResult2 = httpResult3;
                            z4 = z7;
                            httpResult3 = httpResult2;
                        }
                        bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                        bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                        bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                        bVar2.m = myExperienceResponse2;
                        bVar2.n = null;
                        bVar2.r = z4;
                        bVar2.v = 4;
                        if (eVar.g(myExperienceResponse2, bVar2) == obj3) {
                            return obj3;
                        }
                        return myExperienceResponse2;
                    }
                    if (!(httpResult3 instanceof HttpResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    exception2 = ((HttpResult.Failure) httpResult3).getException();
                    if (exception2 instanceof NotFoundError) {
                        errorResponse = ((NotFoundError) exception2).getErrorResponse();
                        if (errorResponse != null) {
                            errorDescription = errorResponse.getErrorDescription();
                        } else {
                            errorDescription = null;
                        }
                        if (Intrinsics.areEqual(errorDescription, "RECORD_NOT_FOUND")) {
                            myExperienceResponse = new MyExperienceResponse(CollectionsKt.emptyList());
                            context = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = httpResult3;
                            bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                            bVar2.m = myExperienceResponse;
                            bVar2.r = z4;
                            bVar2.v = 5;
                            if (eVar.j(context, myExperienceResponse, null, bVar2) == obj3) {
                                return obj3;
                            }
                        }
                    }
                    Result.Companion companion = Result.Companion;
                    a aVar = eVar.localMyExperienceDataSource;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = eVar;
                    bVar2.r = z4;
                    i3 = 0;
                    bVar2.s = 0;
                    bVar2.v = 6;
                    objB = aVar.b(bVar2);
                    if (objB == obj3) {
                        return obj3;
                    }
                    MyExperienceResponse myExperienceResponse3 = (MyExperienceResponse) objB;
                    List<MyExpItem> myExpItems = myExperienceResponse3.getMyExpItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems, 10));
                    it = myExpItems.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
                    }
                    context3 = eVar.context;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = SpillingKt.nullOutSpilledVariable(eVar);
                    bVar2.n = SpillingKt.nullOutSpilledVariable(myExperienceResponse3);
                    bVar2.o = SpillingKt.nullOutSpilledVariable(arrayList);
                    bVar2.r = z4;
                    bVar2.s = i3;
                    bVar2.v = 7;
                    if (eVar.f(context3, arrayList, z5, bVar2) == obj3) {
                        return obj3;
                    }
                    httpResult = httpResult3;
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                case 1:
                    int i5 = bVar.s;
                    boolean z9 = bVar.r;
                    str4 = (String) bVar.q;
                    typeJ = (Type) bVar.p;
                    cls = (Class) bVar.o;
                    str5 = (String) bVar.n;
                    hTTPMethod = (HTTPMethod) bVar.m;
                    str2 = (String) bVar.l;
                    networkManager = (NetworkManager) bVar.k;
                    z2 = false;
                    str3 = (String) bVar.j;
                    ResultKt.throwOnFailure(obj4);
                    i2 = i5;
                    z8 = z9;
                    obj2 = obj4;
                    if (i2 != 0) {
                        z6 = true;
                    } else {
                        z6 = z2;
                    }
                    Map mapMapOf2 = MapsKt.mapOf(new Pair(str4, obj2));
                    str7 = str5;
                    str6 = str2;
                    z3 = z6;
                    z4 = z8;
                    str8 = str3;
                    networkManager2 = networkManager;
                    map = mapMapOf2;
                    Class<AkamaiResponse> cls3 = cls;
                    HTTPMethod hTTPMethod3 = hTTPMethod;
                    Type type2 = typeJ;
                    bVar.j = SpillingKt.nullOutSpilledVariable(str8);
                    bVar.k = null;
                    bVar.l = null;
                    bVar.m = null;
                    bVar.n = null;
                    bVar.o = null;
                    bVar.p = null;
                    bVar.q = null;
                    bVar.r = z4;
                    bVar.v = 2;
                    b bVar4 = bVar;
                    obj3 = coroutine_suspended;
                    str9 = str8;
                    z5 = true;
                    objRequest = networkManager2.request((3650 & 1) != 0 ? null : null, (3650 & 2) != 0 ? null : null, str6, hTTPMethod3, (3650 & 16) != 0 ? null : str7, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : null, cls3, type2, (3650 & 512) != 0 ? true : z3, (3650 & 1024) != 0 ? null : map, (3650 & 2048) != 0 ? DecoderType.JSONObject : null, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                        public final Object invoke(Object obj5) {
                            return NetworkManager.request$lambda$0((q.b) obj5);
                        }
                    } : null, bVar4);
                    bVar2 = bVar4;
                    if (objRequest == obj3) {
                        return obj3;
                    }
                    str10 = str9;
                    httpResult3 = (HttpResult) objRequest;
                    if (httpResult3 instanceof HttpResult.Success) {
                        success = (HttpResult.Success) httpResult3;
                        akamaiResponse = (AkamaiResponse) success.getData();
                        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
                        if (akamaiResponse == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        if (akamaiResponse != null) {
                            akamaiResponse2 = akamaiResponse;
                        } else {
                            akamaiResponse2 = null;
                        }
                        if (akamaiResponse2 == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        myExperienceResponse2 = (MyExperienceResponse) akamaiResponse.getData();
                        headers = success.getHeaders();
                        if (headers != null) {
                            context2 = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                            bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                            bVar2.m = myExperienceResponse2;
                            bVar2.n = SpillingKt.nullOutSpilledVariable(str11);
                            bVar2.r = z4;
                            bVar2.s = 0;
                            bVar2.v = 3;
                            if (eVar.j(context2, myExperienceResponse2, str11, bVar2) == obj3) {
                                return obj3;
                            }
                            z7 = z4;
                            httpResult2 = httpResult3;
                            z4 = z7;
                            httpResult3 = httpResult2;
                        }
                        bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                        bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                        bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                        bVar2.m = myExperienceResponse2;
                        bVar2.n = null;
                        bVar2.r = z4;
                        bVar2.v = 4;
                        if (eVar.g(myExperienceResponse2, bVar2) == obj3) {
                            return obj3;
                        }
                        return myExperienceResponse2;
                    }
                    if (!(httpResult3 instanceof HttpResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    exception2 = ((HttpResult.Failure) httpResult3).getException();
                    if (exception2 instanceof NotFoundError) {
                        errorResponse = ((NotFoundError) exception2).getErrorResponse();
                        if (errorResponse != null) {
                            errorDescription = errorResponse.getErrorDescription();
                        } else {
                            errorDescription = null;
                        }
                        if (Intrinsics.areEqual(errorDescription, "RECORD_NOT_FOUND")) {
                            myExperienceResponse = new MyExperienceResponse(CollectionsKt.emptyList());
                            context = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = httpResult3;
                            bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                            bVar2.m = myExperienceResponse;
                            bVar2.r = z4;
                            bVar2.v = 5;
                            if (eVar.j(context, myExperienceResponse, null, bVar2) == obj3) {
                                return obj3;
                            }
                        }
                    }
                    Result.Companion companion2 = Result.Companion;
                    a aVar2 = eVar.localMyExperienceDataSource;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = eVar;
                    bVar2.r = z4;
                    i3 = 0;
                    bVar2.s = 0;
                    bVar2.v = 6;
                    objB = aVar2.b(bVar2);
                    if (objB == obj3) {
                        return obj3;
                    }
                    MyExperienceResponse myExperienceResponse4 = (MyExperienceResponse) objB;
                    List<MyExpItem> myExpItems2 = myExperienceResponse4.getMyExpItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems2, 10));
                    it = myExpItems2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
                    }
                    context3 = eVar.context;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = SpillingKt.nullOutSpilledVariable(eVar);
                    bVar2.n = SpillingKt.nullOutSpilledVariable(myExperienceResponse4);
                    bVar2.o = SpillingKt.nullOutSpilledVariable(arrayList);
                    bVar2.r = z4;
                    bVar2.s = i3;
                    bVar2.v = 7;
                    if (eVar.f(context3, arrayList, z5, bVar2) == obj3) {
                        return obj3;
                    }
                    httpResult = httpResult3;
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                case 2:
                    boolean z10 = bVar.r;
                    String str12 = (String) bVar.j;
                    ResultKt.throwOnFailure(obj4);
                    str10 = str12;
                    bVar2 = bVar;
                    obj3 = coroutine_suspended;
                    objRequest = obj4;
                    z4 = z10;
                    z5 = true;
                    httpResult3 = (HttpResult) objRequest;
                    if (httpResult3 instanceof HttpResult.Success) {
                        success = (HttpResult.Success) httpResult3;
                        akamaiResponse = (AkamaiResponse) success.getData();
                        Intrinsics.checkNotNull(akamaiResponse, "null cannot be cast to non-null type kotlin.Any");
                        if (akamaiResponse == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        if (akamaiResponse != null) {
                            akamaiResponse2 = akamaiResponse;
                        } else {
                            akamaiResponse2 = null;
                        }
                        if (akamaiResponse2 == null) {
                            throw new GenericError(null, null, null, null, 15, null);
                        }
                        myExperienceResponse2 = (MyExperienceResponse) akamaiResponse.getData();
                        headers = success.getHeaders();
                        if (headers != null) {
                            context2 = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                            bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                            bVar2.m = myExperienceResponse2;
                            bVar2.n = SpillingKt.nullOutSpilledVariable(str11);
                            bVar2.r = z4;
                            bVar2.s = 0;
                            bVar2.v = 3;
                            if (eVar.j(context2, myExperienceResponse2, str11, bVar2) == obj3) {
                                return obj3;
                            }
                            z7 = z4;
                            httpResult2 = httpResult3;
                            z4 = z7;
                            httpResult3 = httpResult2;
                        }
                        bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                        bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                        bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                        bVar2.m = myExperienceResponse2;
                        bVar2.n = null;
                        bVar2.r = z4;
                        bVar2.v = 4;
                        if (eVar.g(myExperienceResponse2, bVar2) == obj3) {
                            return obj3;
                        }
                        return myExperienceResponse2;
                    }
                    if (!(httpResult3 instanceof HttpResult.Failure)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    exception2 = ((HttpResult.Failure) httpResult3).getException();
                    if (exception2 instanceof NotFoundError) {
                        errorResponse = ((NotFoundError) exception2).getErrorResponse();
                        if (errorResponse != null) {
                            errorDescription = errorResponse.getErrorDescription();
                        } else {
                            errorDescription = null;
                        }
                        if (Intrinsics.areEqual(errorDescription, "RECORD_NOT_FOUND")) {
                            myExperienceResponse = new MyExperienceResponse(CollectionsKt.emptyList());
                            context = eVar.context;
                            bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                            bVar2.k = httpResult3;
                            bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                            bVar2.m = myExperienceResponse;
                            bVar2.r = z4;
                            bVar2.v = 5;
                            if (eVar.j(context, myExperienceResponse, null, bVar2) == obj3) {
                                return obj3;
                            }
                        }
                    }
                    Result.Companion companion3 = Result.Companion;
                    a aVar3 = eVar.localMyExperienceDataSource;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = eVar;
                    bVar2.r = z4;
                    i3 = 0;
                    bVar2.s = 0;
                    bVar2.v = 6;
                    objB = aVar3.b(bVar2);
                    if (objB == obj3) {
                        return obj3;
                    }
                    MyExperienceResponse myExperienceResponse5 = (MyExperienceResponse) objB;
                    List<MyExpItem> myExpItems3 = myExperienceResponse5.getMyExpItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems3, 10));
                    it = myExpItems3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
                    }
                    context3 = eVar.context;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = SpillingKt.nullOutSpilledVariable(eVar);
                    bVar2.n = SpillingKt.nullOutSpilledVariable(myExperienceResponse5);
                    bVar2.o = SpillingKt.nullOutSpilledVariable(arrayList);
                    bVar2.r = z4;
                    bVar2.s = i3;
                    bVar2.v = 7;
                    if (eVar.f(context3, arrayList, z5, bVar2) == obj3) {
                        return obj3;
                    }
                    httpResult = httpResult3;
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                case 3:
                    z7 = bVar.r;
                    MyExperienceResponse myExperienceResponse6 = (MyExperienceResponse) bVar.m;
                    AkamaiResponse akamaiResponse3 = (AkamaiResponse) bVar.l;
                    httpResult2 = (HttpResult) bVar.k;
                    str10 = (String) bVar.j;
                    ResultKt.throwOnFailure(obj4);
                    bVar2 = bVar;
                    obj3 = coroutine_suspended;
                    akamaiResponse = akamaiResponse3;
                    myExperienceResponse2 = myExperienceResponse6;
                    z4 = z7;
                    httpResult3 = httpResult2;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = SpillingKt.nullOutSpilledVariable(httpResult3);
                    bVar2.l = SpillingKt.nullOutSpilledVariable(akamaiResponse);
                    bVar2.m = myExperienceResponse2;
                    bVar2.n = null;
                    bVar2.r = z4;
                    bVar2.v = 4;
                    if (eVar.g(myExperienceResponse2, bVar2) == obj3) {
                        return obj3;
                    }
                    return myExperienceResponse2;
                case 4:
                    MyExperienceResponse myExperienceResponse7 = (MyExperienceResponse) bVar.m;
                    ResultKt.throwOnFailure(obj4);
                    return myExperienceResponse7;
                case 5:
                    boolean z11 = bVar.r;
                    CustomError customError = (CustomError) bVar.l;
                    httpResult3 = (HttpResult) bVar.k;
                    str10 = (String) bVar.j;
                    ResultKt.throwOnFailure(obj4);
                    bVar2 = bVar;
                    obj3 = coroutine_suspended;
                    exception2 = customError;
                    z4 = z11;
                    z5 = true;
                    Result.Companion companion4 = Result.Companion;
                    a aVar4 = eVar.localMyExperienceDataSource;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = eVar;
                    bVar2.r = z4;
                    i3 = 0;
                    bVar2.s = 0;
                    bVar2.v = 6;
                    objB = aVar4.b(bVar2);
                    if (objB == obj3) {
                        return obj3;
                    }
                    MyExperienceResponse myExperienceResponse8 = (MyExperienceResponse) objB;
                    List<MyExpItem> myExpItems4 = myExperienceResponse8.getMyExpItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems4, 10));
                    it = myExpItems4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
                    }
                    context3 = eVar.context;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = SpillingKt.nullOutSpilledVariable(eVar);
                    bVar2.n = SpillingKt.nullOutSpilledVariable(myExperienceResponse8);
                    bVar2.o = SpillingKt.nullOutSpilledVariable(arrayList);
                    bVar2.r = z4;
                    bVar2.s = i3;
                    bVar2.v = 7;
                    if (eVar.f(context3, arrayList, z5, bVar2) == obj3) {
                        return obj3;
                    }
                    httpResult = httpResult3;
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                case 6:
                    int i6 = bVar.s;
                    boolean z12 = bVar.r;
                    e eVar2 = (e) bVar.m;
                    CustomError customError2 = (CustomError) bVar.l;
                    httpResult3 = (HttpResult) bVar.k;
                    str10 = (String) bVar.j;
                    ResultKt.throwOnFailure(obj4);
                    bVar2 = bVar;
                    obj3 = coroutine_suspended;
                    exception2 = customError2;
                    i3 = i6;
                    objB = obj4;
                    z4 = z12;
                    eVar = eVar2;
                    z5 = true;
                    MyExperienceResponse myExperienceResponse9 = (MyExperienceResponse) objB;
                    List<MyExpItem> myExpItems5 = myExperienceResponse9.getMyExpItems();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(myExpItems5, 10));
                    it = myExpItems5.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MyExpItem) it.next()).getQrCodeImageUrl());
                    }
                    context3 = eVar.context;
                    bVar2.j = SpillingKt.nullOutSpilledVariable(str10);
                    bVar2.k = httpResult3;
                    bVar2.l = SpillingKt.nullOutSpilledVariable(exception2);
                    bVar2.m = SpillingKt.nullOutSpilledVariable(eVar);
                    bVar2.n = SpillingKt.nullOutSpilledVariable(myExperienceResponse9);
                    bVar2.o = SpillingKt.nullOutSpilledVariable(arrayList);
                    bVar2.r = z4;
                    bVar2.s = i3;
                    bVar2.v = 7;
                    if (eVar.f(context3, arrayList, z5, bVar2) == obj3) {
                        return obj3;
                    }
                    httpResult = httpResult3;
                    obj = Result.constructor-impl(Unit.INSTANCE);
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                case 7:
                    httpResult = (HttpResult) bVar.k;
                    try {
                        ResultKt.throwOnFailure(obj4);
                        obj = Result.constructor-impl(Unit.INSTANCE);
                        break;
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion5 = Result.Companion;
                        obj = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                    th = Result.exceptionOrNull-impl(obj);
                    if (th != null) {
                        th.getLocalizedMessage();
                    }
                    exception = ((HttpResult.Failure) httpResult).getException();
                    if (exception != null) {
                        throw exception;
                    }
                    throw new GenericError(null, null, null, null, 15, null);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th3) {
            th = th3;
            httpResult = httpResult3;
        }
    }

    public final Object f(Context context, List<String> list, boolean z, Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.i.g(g1.b(), new C0003e(context, z, list, this, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0081, code lost:
    
        if (h(r1, r9, (java.util.List) r11, false, r5, 4, null) == r0) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(MyExperienceResponse myExperienceResponse, Continuation<? super Unit> continuation) {
        d dVar;
        e eVar;
        Context context;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.o = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        d dVar2 = dVar;
        Object obj = dVar2.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar2.o;
        if (i3 != 0) {
            if (i3 == 1) {
                context = (Context) dVar2.l;
                e eVar2 = (e) dVar2.k;
                MyExperienceResponse myExperienceResponse2 = (MyExperienceResponse) dVar2.j;
                ResultKt.throwOnFailure(obj);
                eVar = eVar2;
                myExperienceResponse = myExperienceResponse2;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Context context2 = this.context;
        dVar2.j = SpillingKt.nullOutSpilledVariable(myExperienceResponse);
        dVar2.k = this;
        dVar2.l = context2;
        dVar2.o = 1;
        Object objE = e(myExperienceResponse, dVar2);
        if (objE != coroutine_suspended) {
            eVar = this;
            context = context2;
            obj = objE;
        }
        return coroutine_suspended;
        dVar2.j = SpillingKt.nullOutSpilledVariable(myExperienceResponse);
        dVar2.k = null;
        dVar2.l = null;
        dVar2.o = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object i(String str, String str2, Continuation<? super Boolean> continuation) {
        f fVar;
        Object objRequest;
        if (continuation instanceof f) {
            fVar = (f) continuation;
            int i2 = fVar.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fVar.o = i2 - Integer.MIN_VALUE;
            } else {
                fVar = new f(continuation);
            }
        } else {
            fVar = new f(continuation);
        }
        Object obj = fVar.m;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = fVar.o;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            Map mapMapOf = MapsKt.mapOf(TuplesKt.to("txnhubId", str2));
            NetworkManager networkManager = this.networkManager;
            NetworkDomain networkDomain = NetworkDomain.UDS_SVC;
            HTTPMethod hTTPMethod = HTTPMethod.POST;
            ParameterizedType parameterizedTypeJ = com.squareup.moshi.s.j(AkamaiResponse.class, new Type[]{String.class});
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeJ, "newParameterizedType(...)");
            DecoderType decoderType = DecoderType.PlainText;
            fVar.j = SpillingKt.nullOutSpilledVariable(str);
            fVar.k = SpillingKt.nullOutSpilledVariable(str2);
            fVar.l = SpillingKt.nullOutSpilledVariable(mapMapOf);
            fVar.o = 1;
            objRequest = networkManager.request((3650 & 1) != 0 ? null : networkDomain, (3650 & 2) != 0 ? null : null, "/redemptions/prepare", hTTPMethod, (3650 & 16) != 0 ? null : str, (3650 & 32) != 0 ? null : null, (3650 & 64) != 0 ? null : mapMapOf, Unit.class, parameterizedTypeJ, (3650 & 512) != 0 ? true : true, (3650 & 1024) != 0 ? null : null, (3650 & 2048) != 0 ? DecoderType.JSONObject : decoderType, (3650 & C4Constants.DocumentFlags.EXISTS) != 0 ? new Function1() { // from class: com.disney.hkdlcore.di.managers.f
                public final Object invoke(Object obj5) {
                    return NetworkManager.request$lambda$0((q.b) obj5);
                }
            } : null, fVar);
            if (objRequest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objRequest = obj;
        }
        HttpResult httpResult = (HttpResult) objRequest;
        if (httpResult instanceof HttpResult.Success) {
            LogInstrumentation.d("prepareRedemptionOrder success response", ((HttpResult.Success) httpResult).toString());
            return Boxing.boxBoolean(true);
        }
        if (!(httpResult instanceof HttpResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        CustomError exception = ((HttpResult.Failure) httpResult).getException();
        if (exception != null) {
            throw exception;
        }
        throw new GenericError(null, null, null, null, 15, null);
    }
}
