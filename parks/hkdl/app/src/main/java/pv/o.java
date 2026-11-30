package pv;

import com.disney.wdpro.facility.model.Facility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\f"}, d2 = {"Lpv/o;", "Lk20/a;", "Lw00/p;", "fdsFacilityProvider", "<init>", "(Lw00/p;)V", "", "", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lw00/p;", "Companion", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHKDLFDSFacilityProviderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HKDLFDSFacilityProviderImpl.kt\ncom/disney/wdpro/hkdl/HKDLFDSFacilityProviderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,55:1\n1391#2:56\n1480#2,2:57\n1586#2:59\n1661#2,3:60\n1482#2,3:63\n1586#2:66\n1661#2,3:67\n*S KotlinDebug\n*F\n+ 1 HKDLFDSFacilityProviderImpl.kt\ncom/disney/wdpro/hkdl/HKDLFDSFacilityProviderImpl\n*L\n28#1:56\n28#1:57,2\n33#1:59\n33#1:60,3\n28#1:63,3\n52#1:66\n52#1:67,3\n*E\n"})
public final class o implements k20.a {
    private static final a Companion = new a(null);
    private static final List<String> HKDL_ENTITY_TYPES;
    private final w00.p fdsFacilityProvider;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lpv/o$a;", "", "<init>", "()V", "", "HKDL_DESTINATION", "Ljava/lang/String;", "ENTITY_TYPE_KEY", "DESTINATION_KEY", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hkdl.HKDLFDSFacilityProviderImpl", f = "HKDLFDSFacilityProviderImpl.kt", i = {}, l = {28}, m = "getFacilityIds", n = {}, s = {}, v = 1)
    static final class b extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return o.this.a(this);
        }
    }

    static {
        List listListOf = CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.ATTRACTIONS, Facility.FacilityDataType.ENTERTAINMENT, Facility.FacilityDataType.SHOPPING, Facility.FacilityDataType.DINING});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((Facility.FacilityDataType) it.next()).getType());
        }
        HKDL_ENTITY_TYPES = arrayList;
    }

    @Inject
    public o(w00.p pVar) {
        Intrinsics.checkNotNullParameter(pVar, "fdsFacilityProvider");
        this.fdsFacilityProvider = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(Continuation<? super List<String>> continuation) {
        b bVar;
        List listListOf;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.label = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objA = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            w00.p pVar = this.fdsFacilityProvider;
            bVar.label = 1;
            objA = pVar.a(bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        ArrayList arrayList = new ArrayList();
        for (String str : (Iterable) objA) {
            if (StringsKt.contains$default(str, ";destination=", false, 2, (Object) null)) {
                listListOf = CollectionsKt.listOf(str);
            } else {
                String strSubstringBefore$default = StringsKt.substringBefore$default(str, ";entityType=", (String) null, 2, (Object) null);
                List<String> list = HKDL_ENTITY_TYPES;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList2.add(strSubstringBefore$default + ";entityType=" + ((String) it.next()) + ";destination=hkdl");
                }
                listListOf = arrayList2;
            }
            CollectionsKt.addAll(arrayList, listListOf);
        }
        return arrayList;
    }
}
