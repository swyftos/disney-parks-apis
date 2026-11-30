package il;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.core.C4Replicator;
import com.disney.hkdlcore.constants.EndpointConstant;
import com.disney.hkdlcore.data.datasource.PreferenceDateDataSource;
import com.disney.hkdlcore.data.datasource.entity.A2SAccessTokenNotFoundError;
import com.disney.hkdlcore.data.datasource.entity.CustomError;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import com.disney.hkdlcore.domain.UiConfigUseCase;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdlfulfillment.data.model.MyExperienceResponse;
import com.disney.hkdlprofile.data.repository.LoginTokenRepository;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.column.ItemStatusRowDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u0000 .2\u00020\u0001:\u00015BI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010 \u001a\u0004\u0018\u00010\u001d*\u00020\u00152\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0018\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%H\u0086@¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b(\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0086@¢\u0006\u0004\b)\u0010'J\u0017\u0010*\u001a\u00020%*\b\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0004\b*\u0010+J \u0010.\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\u0006\u0010-\u001a\u00020,H\u0086@¢\u0006\u0004\b.\u0010/J*\u00101\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\b\b\u0002\u00100\u001a\u00020\u00192\u0006\u0010-\u001a\u00020,H\u0086@¢\u0006\u0004\b1\u00102J\u0018\u00104\u001a\u00020\"2\u0006\u00103\u001a\u00020\u001bH\u0086@¢\u0006\u0004\b4\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010?R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010A¨\u0006B"}, d2 = {"Lil/o;", C4Constants.LogDomain.DEFAULT, "Landroid/content/Context;", "applicationContext", "Lfl/a;", "myExperienceRepository", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "loginTokenRepository", "Lcl/n;", "remoteTransactionDataSource", "Lcom/disney/hkdlcore/data/datasource/PreferenceDateDataSource;", "preferenceDateDataSource", "Lil/a0;", "translationUseCase", "Lil/m;", "myExperienceTemplateUseCase", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "uiConfigUseCase", "<init>", "(Landroid/content/Context;Lfl/a;Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;Lcl/n;Lcom/disney/hkdlcore/data/datasource/PreferenceDateDataSource;Lil/a0;Lil/m;Lcom/disney/hkdlcore/domain/UiConfigUseCase;)V", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/MyExpItem;", "l", "(Ljava/util/List;)Ljava/util/List;", "j", C4Constants.LogDomain.DEFAULT, "index", C4Constants.LogDomain.DEFAULT, "templateNameId", "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "o", "(Lcom/disney/hkdlfulfillment/data/model/MyExpItem;ILjava/lang/String;)Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "q", "transactionHubId", C4Constants.LogDomain.DEFAULT, "f", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "m", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "h", "s", "(Ljava/util/List;)V", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "commonResourceManager", "i", "(Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startingIndex", "k", "(ILcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "txnhubId", "n", "a", "Landroid/content/Context;", "b", "Lfl/a;", "c", "Lcom/disney/hkdlprofile/data/repository/LoginTokenRepository;", "d", "Lcl/n;", "e", "Lcom/disney/hkdlcore/data/datasource/PreferenceDateDataSource;", "Lil/a0;", "Lil/m;", "Lcom/disney/hkdlcore/domain/UiConfigUseCase;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,267:1\n1761#2,3:268\n774#2:271\n865#2,2:272\n774#2:274\n865#2,2:275\n*S KotlinDebug\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase\n*L\n90#1:268,3\n151#1:271\n151#1:272,2\n166#1:274\n166#1:275,2\n*E\n"})
public final class o {
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context applicationContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final fl.a myExperienceRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LoginTokenRepository loginTokenRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final cl.n remoteTransactionDataSource;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PreferenceDateDataSource preferenceDateDataSource;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final m myExperienceTemplateUseCase;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final UiConfigUseCase uiConfigUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceUseCase", f = "MyExperienceUseCase.kt", i = {0, 1, 1}, l = {61, 65}, m = "fetchTransaction", n = {"transactionHubId", "transactionHubId", C4Replicator.REPLICATOR_AUTH_TOKEN}, s = {"L$0", "L$0", "L$1"}, v = 1)
    static final class b extends ContinuationImpl {
        Object j;
        Object k;
        /* synthetic */ Object l;
        int n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.l = obj;
            this.n |= Integer.MIN_VALUE;
            return o.this.f(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceUseCase$getLastUpdateTimeDisplay$2", f = "MyExperienceUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int j;

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new c(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            String strJ;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Date storedUpdatedTime = o.this.preferenceDateDataSource.getStoredUpdatedTime(HKDLCommonResourceManager.ResourcePath.INSTANCE.getFileNameFromString(EndpointConstant.ENDPOINT_MY_EXPERIENCES_SVC));
            String strA = o.this.translationUseCase.a("my_exp.label.pull_to_refresh_last_updated.text");
            if (storedUpdatedTime == null || (strJ = kl.g.j(storedUpdatedTime)) == null) {
                strJ = "-";
            }
            return strA + strJ;
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceUseCase", f = "MyExperienceUseCase.kt", i = {}, l = {83}, m = "getLocalMyExpItemList", n = {}, s = {}, v = 1)
    static final class d extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return o.this.h(this);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceUseCase$getNonUsedItemDisplayModelList$2", f = "MyExperienceUseCase.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {97, C4Constants.HttpError.SWITCH_PROTOCOL}, m = "invokeSuspend", n = {"myExpItemList", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-MyExperienceUseCase$getNonUsedItemDisplayModelList$2$1"}, s = {"L$0", "L$1", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nMyExperienceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getNonUsedItemDisplayModelList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n774#2:268\n865#2,2:269\n1068#2:271\n1583#2,11:272\n1878#2,2:283\n1880#2:286\n1594#2:287\n1#3:285\n*S KotlinDebug\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getNonUsedItemDisplayModelList$2\n*L\n99#1:268\n99#1:269,2\n105#1:271\n106#1:272,11\n106#1:283,2\n106#1:286\n106#1:287\n106#1:285\n*E\n"})
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ItemStatusRowDisplayModel>>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        int s;
        int t;
        int u;
        int v;
        final /* synthetic */ HKDLCommonResourceManager x;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getNonUsedItemDisplayModelList$2\n*L\n1#1,328:1\n105#2:329\n*E\n"})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(kl.d.b(((MyExpItem) t2).getCreatedDatetime(), null, 1, null), kl.d.b(((MyExpItem) t).getCreatedDatetime(), null, 1, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super e> continuation) {
            super(2, continuation);
            this.x = hKDLCommonResourceManager;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new e(this.x, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:25:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00f1  */
        /* JADX WARN: Code duplicated, block: B:32:0x010f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:33:0x010b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x00e2 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0057, code lost:
        
            if (r2 == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00af, code lost:
        
            if (r15 == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
        
            return r1;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00af -> B:19:0x00b2). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objH;
            List list;
            o oVar;
            int i;
            Iterable iterable;
            Iterable iterable2;
            Collection arrayList;
            Iterator it;
            o oVar2;
            int i2;
            HKDLCommonResourceManager hKDLCommonResourceManager;
            o oVar3;
            ArrayList arrayList2;
            Iterator it2;
            int i3;
            ItemStatusRowDisplayModel itemStatusRowDisplayModelP;
            Object next;
            MyExpItem myExpItem;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.v;
            int i5 = 0;
            if (i4 != 0) {
                if (i4 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objH = obj;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.t;
                    i2 = this.s;
                    oVar2 = (o) this.r;
                    myExpItem = (MyExpItem) this.q;
                    next = this.p;
                    it = (Iterator) this.o;
                    arrayList = (Collection) this.n;
                    iterable = (Iterable) this.m;
                    oVar = (o) this.l;
                    iterable2 = (Iterable) this.k;
                    list = (List) this.j;
                    ResultKt.throwOnFailure(obj);
                    objA = obj;
                }
                if (((List) objA).contains(myExpItem.getType())) {
                    arrayList.add(next);
                }
                if (it.hasNext()) {
                    next = it.next();
                    myExpItem = (MyExpItem) next;
                    m mVar = oVar.myExperienceTemplateUseCase;
                    this.j = SpillingKt.nullOutSpilledVariable(list);
                    this.k = SpillingKt.nullOutSpilledVariable(iterable2);
                    this.l = oVar;
                    this.m = SpillingKt.nullOutSpilledVariable(iterable);
                    this.n = arrayList;
                    this.o = it;
                    this.p = next;
                    this.q = myExpItem;
                    this.r = oVar2;
                    this.s = i2;
                    this.t = i;
                    this.u = 0;
                    this.v = 2;
                    objA = mVar.a(this);
                } else {
                    List listSortedWith = CollectionsKt.sortedWith(oVar2.j((List) arrayList), new a());
                    hKDLCommonResourceManager = this.x;
                    oVar3 = o.this;
                    arrayList2 = new ArrayList();
                    it2 = listSortedWith.iterator();
                    while (true) {
                        i3 = i5;
                        if (it2.hasNext()) {
                            return arrayList2;
                        }
                        Object next2 = it2.next();
                        i5 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        MyExpItem myExpItem2 = (MyExpItem) next2;
                        hKDLCommonResourceManager.setPageDynamicProperties(myExpItem2.getPoiCode(), myExpItem2.getType());
                        itemStatusRowDisplayModelP = o.p(oVar3, myExpItem2, i3, null, 2, null);
                        if (itemStatusRowDisplayModelP != null) {
                            arrayList2.add(itemStatusRowDisplayModelP);
                        }
                    }
                }
            } else {
                ResultKt.throwOnFailure(obj);
                o oVar4 = o.this;
                this.v = 1;
                objH = oVar4.h(this);
            }
            List list2 = (List) objH;
            List list3 = list2;
            list = list2;
            oVar = o.this;
            i = 0;
            iterable = list3;
            iterable2 = iterable;
            arrayList = new ArrayList();
            it = list3.iterator();
            oVar2 = oVar;
            i2 = 0;
            if (it.hasNext()) {
                next = it.next();
                myExpItem = (MyExpItem) next;
                m mVar2 = oVar.myExperienceTemplateUseCase;
                this.j = SpillingKt.nullOutSpilledVariable(list);
                this.k = SpillingKt.nullOutSpilledVariable(iterable2);
                this.l = oVar;
                this.m = SpillingKt.nullOutSpilledVariable(iterable);
                this.n = arrayList;
                this.o = it;
                this.p = next;
                this.q = myExpItem;
                this.r = oVar2;
                this.s = i2;
                this.t = i;
                this.u = 0;
                this.v = 2;
                objA = mVar2.a(this);
            } else {
                List listSortedWith2 = CollectionsKt.sortedWith(oVar2.j((List) arrayList), new a());
                hKDLCommonResourceManager = this.x;
                oVar3 = o.this;
                arrayList2 = new ArrayList();
                it2 = listSortedWith2.iterator();
                while (true) {
                    i3 = i5;
                    if (it2.hasNext()) {
                        return arrayList2;
                    }
                    Object next3 = it2.next();
                    i5 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MyExpItem myExpItem3 = (MyExpItem) next3;
                    hKDLCommonResourceManager.setPageDynamicProperties(myExpItem3.getPoiCode(), myExpItem3.getType());
                    itemStatusRowDisplayModelP = o.p(oVar3, myExpItem3, i3, null, 2, null);
                    if (itemStatusRowDisplayModelP != null) {
                        arrayList2.add(itemStatusRowDisplayModelP);
                    }
                }
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<ItemStatusRowDisplayModel>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceUseCase$getUsedItemDisplayModelList$2", f = "MyExperienceUseCase.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {126, 130}, m = "invokeSuspend", n = {"myExpItemList", "$this$filter$iv", "$this$filterTo$iv$iv", "destination$iv$iv", "element$iv$iv", "it", "$i$f$filter", "$i$f$filterTo", "$i$a$-filter-MyExperienceUseCase$getUsedItemDisplayModelList$2$1"}, s = {"L$0", "L$1", "L$3", "L$4", "L$6", "L$7", "I$0", "I$1", "I$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nMyExperienceUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getUsedItemDisplayModelList$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n774#2:268\n865#2,2:269\n1068#2:271\n1583#2,11:272\n1878#2,2:283\n1880#2:286\n1594#2:287\n1#3:285\n*S KotlinDebug\n*F\n+ 1 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getUsedItemDisplayModelList$2\n*L\n128#1:268\n128#1:269,2\n134#1:271\n135#1:272,11\n135#1:283,2\n135#1:286\n135#1:287\n135#1:285\n*E\n"})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends ItemStatusRowDisplayModel>>, Object> {
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        int s;
        int t;
        int u;
        int v;
        final /* synthetic */ HKDLCommonResourceManager x;
        final /* synthetic */ int y;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 MyExperienceUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceUseCase$getUsedItemDisplayModelList$2\n*L\n1#1,328:1\n134#2:329\n*E\n"})
        public static final class a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(kl.d.b(((MyExpItem) t2).getCreatedDatetime(), null, 1, null), kl.d.b(((MyExpItem) t).getCreatedDatetime(), null, 1, null));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(HKDLCommonResourceManager hKDLCommonResourceManager, int i, Continuation<? super f> continuation) {
            super(2, continuation);
            this.x = hKDLCommonResourceManager;
            this.y = i;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return o.this.new f(this.x, this.y, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0079  */
        /* JADX WARN: Code duplicated, block: B:22:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:27:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:30:0x010e  */
        /* JADX WARN: Code duplicated, block: B:35:0x0111 A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0057, code lost:
        
            if (r2 == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x00af, code lost:
        
            if (r15 == r1) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x00b1, code lost:
        
            return r1;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x00af -> B:19:0x00b2). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Object objH;
            List list;
            o oVar;
            int i;
            Iterable iterable;
            Iterable iterable2;
            Collection arrayList;
            Iterator it;
            o oVar2;
            int i2;
            HKDLCommonResourceManager hKDLCommonResourceManager;
            o oVar3;
            int i3;
            ArrayList arrayList2;
            ItemStatusRowDisplayModel itemStatusRowDisplayModelR;
            Object next;
            MyExpItem myExpItem;
            Object objA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i4 = this.v;
            int i5 = 0;
            if (i4 != 0) {
                if (i4 == 1) {
                    ResultKt.throwOnFailure(obj);
                    objH = obj;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.t;
                    i2 = this.s;
                    oVar2 = (o) this.r;
                    myExpItem = (MyExpItem) this.q;
                    next = this.p;
                    it = (Iterator) this.o;
                    arrayList = (Collection) this.n;
                    iterable = (Iterable) this.m;
                    oVar = (o) this.l;
                    iterable2 = (Iterable) this.k;
                    list = (List) this.j;
                    ResultKt.throwOnFailure(obj);
                    objA = obj;
                }
                if (((List) objA).contains(myExpItem.getType())) {
                    arrayList.add(next);
                }
                if (it.hasNext()) {
                    List listSortedWith = CollectionsKt.sortedWith(oVar2.l((List) arrayList), new a());
                    hKDLCommonResourceManager = this.x;
                    oVar3 = o.this;
                    i3 = this.y;
                    arrayList2 = new ArrayList();
                    for (Object obj2 : listSortedWith) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        MyExpItem myExpItem2 = (MyExpItem) obj2;
                        hKDLCommonResourceManager.setPageDynamicProperties(myExpItem2.getPoiCode(), myExpItem2.getType());
                        itemStatusRowDisplayModelR = o.r(oVar3, myExpItem2, i5 + i3, null, 2, null);
                        if (itemStatusRowDisplayModelR != null) {
                            arrayList2.add(itemStatusRowDisplayModelR);
                        }
                        i5 = i6;
                    }
                    return arrayList2;
                }
                next = it.next();
                myExpItem = (MyExpItem) next;
                m mVar = oVar.myExperienceTemplateUseCase;
                this.j = SpillingKt.nullOutSpilledVariable(list);
                this.k = SpillingKt.nullOutSpilledVariable(iterable2);
                this.l = oVar;
                this.m = SpillingKt.nullOutSpilledVariable(iterable);
                this.n = arrayList;
                this.o = it;
                this.p = next;
                this.q = myExpItem;
                this.r = oVar2;
                this.s = i2;
                this.t = i;
                this.u = 0;
                this.v = 2;
                objA = mVar.a(this);
            } else {
                ResultKt.throwOnFailure(obj);
                o oVar4 = o.this;
                this.v = 1;
                objH = oVar4.h(this);
            }
            List list2 = (List) objH;
            List list3 = list2;
            list = list2;
            oVar = o.this;
            i = 0;
            iterable = list3;
            iterable2 = iterable;
            arrayList = new ArrayList();
            it = list3.iterator();
            oVar2 = oVar;
            i2 = 0;
            if (it.hasNext()) {
                List listSortedWith2 = CollectionsKt.sortedWith(oVar2.l((List) arrayList), new a());
                hKDLCommonResourceManager = this.x;
                oVar3 = o.this;
                i3 = this.y;
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    int i7 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    MyExpItem myExpItem3 = (MyExpItem) obj2;
                    hKDLCommonResourceManager.setPageDynamicProperties(myExpItem3.getPoiCode(), myExpItem3.getType());
                    itemStatusRowDisplayModelR = o.r(oVar3, myExpItem3, i5 + i3, null, 2, null);
                    if (itemStatusRowDisplayModelR != null) {
                        arrayList2.add(itemStatusRowDisplayModelR);
                    }
                    i5 = i7;
                }
                return arrayList2;
            }
            next = it.next();
            myExpItem = (MyExpItem) next;
            m mVar2 = oVar.myExperienceTemplateUseCase;
            this.j = SpillingKt.nullOutSpilledVariable(list);
            this.k = SpillingKt.nullOutSpilledVariable(iterable2);
            this.l = oVar;
            this.m = SpillingKt.nullOutSpilledVariable(iterable);
            this.n = arrayList;
            this.o = it;
            this.p = next;
            this.q = myExpItem;
            this.r = oVar2;
            this.s = i2;
            this.t = i;
            this.u = 0;
            this.v = 2;
            objA = mVar2.a(this);
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<ItemStatusRowDisplayModel>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public o(Context context, fl.a aVar, LoginTokenRepository loginTokenRepository, cl.n nVar, PreferenceDateDataSource preferenceDateDataSource, a0 a0Var, m mVar, UiConfigUseCase uiConfigUseCase) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(aVar, "myExperienceRepository");
        Intrinsics.checkNotNullParameter(loginTokenRepository, "loginTokenRepository");
        Intrinsics.checkNotNullParameter(nVar, "remoteTransactionDataSource");
        Intrinsics.checkNotNullParameter(preferenceDateDataSource, "preferenceDateDataSource");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(mVar, "myExperienceTemplateUseCase");
        Intrinsics.checkNotNullParameter(uiConfigUseCase, "uiConfigUseCase");
        this.applicationContext = context;
        this.myExperienceRepository = aVar;
        this.loginTokenRepository = loginTokenRepository;
        this.remoteTransactionDataSource = nVar;
        this.preferenceDateDataSource = preferenceDateDataSource;
        this.translationUseCase = a0Var;
        this.myExperienceTemplateUseCase = mVar;
        this.uiConfigUseCase = uiConfigUseCase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MyExpItem> j(List<MyExpItem> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int iB = el.a.b((MyExpItem) obj);
            if (iB == 10 || iB == 20 || iB == 30) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<MyExpItem> l(List<MyExpItem> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (el.a.b((MyExpItem) obj) == 40) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final ItemStatusRowDisplayModel o(MyExpItem myExpItem, int i, String str) {
        int iB = el.a.b(myExpItem);
        String txnhubId = myExpItem.getTxnhubId();
        String strE = el.a.e(myExpItem);
        String strA = this.translationUseCase.a("pickup_status_listing.title." + iB + ".text");
        String strA2 = this.translationUseCase.a("store_listing.title.storename.text");
        int i2 = zk.b.a;
        Date dateB = kl.d.b(myExpItem.getCreatedDatetime(), null, 1, null);
        return new ItemStatusRowDisplayModel(txnhubId, strA, strA2, dateB != null ? kl.g.j(dateB) : null, Integer.valueOf(i2), BitmapDescriptorFactory.HUE_RED, strE, BitmapDescriptorFactory.HUE_RED, Integer.valueOf(R.drawable.next), 0, kl.a.a(bl.a.MY_EXP_TEMPLATE_CONTAINER_LISTING_ITEM, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_POI, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_STATUS, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_ICON_LISTING_ITEM_DATE_TIME, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_CREATE_DATE_TIME, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_ICON_LISTING_ITEM_ARROW, Integer.valueOf(i), str), 672, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ ItemStatusRowDisplayModel p(o oVar, MyExpItem myExpItem, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
        }
        return oVar.o(myExpItem, i, str);
    }

    private final ItemStatusRowDisplayModel q(MyExpItem myExpItem, int i, String str) {
        String txnhubId = myExpItem.getTxnhubId();
        String strE = el.a.e(myExpItem);
        String strA = this.translationUseCase.a("store_listing.title.storename.text");
        int i2 = zk.b.a;
        Date dateB = kl.d.b(myExpItem.getCreatedDatetime(), null, 1, null);
        String strJ = dateB != null ? kl.g.j(dateB) : null;
        int i3 = R.drawable.next;
        return new ItemStatusRowDisplayModel(txnhubId, (String) null, strA, strJ, Integer.valueOf(i2), BitmapDescriptorFactory.HUE_RED, strE, BitmapDescriptorFactory.HUE_RED, Integer.valueOf(i3), 0, kl.a.a(bl.a.MY_EXP_TEMPLATE_CONTAINER_LISTING_ITEM, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_IMAGE_LISTING_ITEM, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_POI, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_STATUS, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_ICON_LISTING_ITEM_DATE_TIME, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_TEXT_LISTING_ITEM_CREATE_DATE_TIME, Integer.valueOf(i), str), kl.a.a(bl.a.MY_EXP_TEMPLATE_ICON_LISTING_ITEM_ARROW, Integer.valueOf(i), str), 674, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ ItemStatusRowDisplayModel r(o oVar, MyExpItem myExpItem, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        if ((i2 & 2) != 0) {
            str = "MOBILE_ORDER".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(str, "toLowerCase(...)");
        }
        return oVar.q(myExpItem, i, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (r9 == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, Continuation<? super Boolean> continuation) throws NoWhenBranchMatchedException, CustomError {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.n = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object profileA2SAccessToken = bVar.l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.n;
        if (i2 == 0) {
            ResultKt.throwOnFailure(profileA2SAccessToken);
            LoginTokenRepository loginTokenRepository = this.loginTokenRepository;
            Context context = this.applicationContext;
            bVar.j = str;
            bVar.n = 1;
            profileA2SAccessToken = loginTokenRepository.getProfileA2SAccessToken(context, bVar);
            if (profileA2SAccessToken != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            str = (String) bVar.j;
            ResultKt.throwOnFailure(profileA2SAccessToken);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(profileA2SAccessToken);
        }
        return Boxing.boxBoolean(((Boolean) profileA2SAccessToken).booleanValue());
        String str2 = (String) profileA2SAccessToken;
        if (str2 == null) {
            throw new A2SAccessTokenNotFoundError(null, null, null, null, 15, null);
        }
        cl.n nVar = this.remoteTransactionDataSource;
        bVar.j = SpillingKt.nullOutSpilledVariable(str);
        bVar.k = SpillingKt.nullOutSpilledVariable(str2);
        bVar.n = 2;
        profileA2SAccessToken = nVar.a(str2, str, bVar);
    }

    public final Object g(Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new c(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Continuation<? super List<MyExpItem>> continuation) throws Exception {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i = dVar.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                dVar.l = i - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objA = dVar.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dVar.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            fl.a aVar = this.myExperienceRepository;
            dVar.l = 1;
            objA = aVar.a(dVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        List<MyExpItem> myExpItems = ((MyExperienceResponse) objA).getMyExpItems();
        s(myExpItems);
        return myExpItems;
    }

    public final Object i(HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super List<ItemStatusRowDisplayModel>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new e(hKDLCommonResourceManager, null), continuation);
    }

    public final Object k(int i, HKDLCommonResourceManager hKDLCommonResourceManager, Continuation<? super List<ItemStatusRowDisplayModel>> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new f(hKDLCommonResourceManager, i, null), continuation);
    }

    public final Object m(Continuation<? super Unit> continuation) throws CustomError {
        Object objB = this.myExperienceRepository.b(continuation);
        return objB == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objB : Unit.INSTANCE;
    }

    public final Object n(String str, Continuation<? super Boolean> continuation) {
        return this.myExperienceRepository.c(str, continuation);
    }

    public final void s(List<MyExpItem> list) throws Exception {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<MyExpItem> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((MyExpItem) it.next()).getRedemptionOrders() == null) {
                throw new Exception("listing page redemption orders null");
            }
        }
    }
}
