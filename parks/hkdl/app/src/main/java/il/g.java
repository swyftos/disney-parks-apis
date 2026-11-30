package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.utilities.LocaleUtility;
import com.disney.hkdlfulfillment.data.model.MyExpOrderItemListItem;
import com.disney.hkdlfulfillment.data.model.MyExpOrderItemListItemOption;
import com.disney.hkdlfulfillment.data.model.MyExpOrderItemListItemOptionGroup;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0010\u001a\u0004\u0018\u00010\b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0014"}, d2 = {"Lil/g;", C4Constants.LogDomain.DEFAULT, "Lil/e;", "myExperienceDetailUseCase", "Lil/a0;", "translationUseCase", "<init>", "(Lil/e;Lil/a0;)V", C4Constants.LogDomain.DEFAULT, "transactionId", "Ljl/d;", "b", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlfulfillment/data/model/MyExpOrderItemListItem;", "myExpOrderItemList", "a", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lil/e;", "Lil/a0;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceMyOrderSectionUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceMyOrderSectionUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceMyOrderSectionUseCase\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1#2:111\n1573#3:112\n1604#3,4:113\n*S KotlinDebug\n*F\n+ 1 MyExperienceMyOrderSectionUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceMyOrderSectionUseCase\n*L\n30#1:112\n30#1:113,4\n*E\n"})
public final class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e myExperienceDetailUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a0 translationUseCase;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/lang/String;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceMyOrderSectionUseCase$getItemDescriptionDisplayString$2", f = "MyExperienceMyOrderSectionUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nMyExperienceMyOrderSectionUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceMyOrderSectionUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceMyOrderSectionUseCase$getItemDescriptionDisplayString$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1869#2:111\n1869#2:112\n1878#2,2:113\n1878#2,2:115\n1878#2,3:117\n1880#2:120\n1880#2:121\n1870#2:122\n1870#2:123\n*S KotlinDebug\n*F\n+ 1 MyExperienceMyOrderSectionUseCase.kt\ncom/disney/hkdlfulfillment/domain/MyExperienceMyOrderSectionUseCase$getItemDescriptionDisplayString$2\n*L\n68#1:111\n69#1:112\n70#1:113,2\n77#1:115,2\n79#1:117,3\n77#1:120\n70#1:121\n69#1:122\n68#1:123\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super String>, Object> {
        int j;
        final /* synthetic */ List<MyExpOrderItemListItem> k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<MyExpOrderItemListItem> list, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder();
            String locale = LocaleUtility.INSTANCE.getLocale(LocaleUtility.LocaleType.APICall);
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                for (MyExpOrderItemListItemOptionGroup myExpOrderItemListItemOptionGroup : ((MyExpOrderItemListItem) it.next()).getMyExpOrderItemListItemOptionGroupList()) {
                    int i = 0;
                    for (Object obj2 : myExpOrderItemListItemOptionGroup.getMyExpOrderItemListItemOptionList()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        MyExpOrderItemListItemOption myExpOrderItemListItemOption = (MyExpOrderItemListItemOption) obj2;
                        String str = myExpOrderItemListItemOption.getMyExpOrderItemListItemOptionName().get(locale);
                        if (str == null) {
                            str = C4Constants.LogDomain.DEFAULT;
                        }
                        sb.append(str);
                        List<MyExpOrderItemListItemOptionGroup> myExpOrderItemListItemOptionGroupList = myExpOrderItemListItemOption.getMyExpOrderItemListItemOptionGroupList();
                        StringBuilder sb2 = new StringBuilder();
                        if (myExpOrderItemListItemOptionGroupList != null) {
                            int i3 = 0;
                            for (Object obj3 : myExpOrderItemListItemOptionGroupList) {
                                int i4 = i3 + 1;
                                if (i3 < 0) {
                                    CollectionsKt.throwIndexOverflow();
                                }
                                int i5 = 0;
                                for (Object obj4 : ((MyExpOrderItemListItemOptionGroup) obj3).getMyExpOrderItemListItemOptionList()) {
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    String str2 = ((MyExpOrderItemListItemOption) obj4).getMyExpOrderItemListItemOptionName().get(locale);
                                    if (str2 == null) {
                                        str2 = C4Constants.LogDomain.DEFAULT;
                                    }
                                    Iterator it2 = it;
                                    String str3 = i3 == myExpOrderItemListItemOptionGroupList.size() + (-1) ? C4Constants.LogDomain.DEFAULT : ", ";
                                    if (!StringsKt.isBlank(str2)) {
                                        sb2.append(str2);
                                        sb2.append(str3);
                                    }
                                    it = it2;
                                    i5 = i6;
                                }
                                i3 = i4;
                            }
                        }
                        Iterator it3 = it;
                        String string = sb2.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        if (!StringsKt.isBlank(string)) {
                            sb.append(" (");
                            sb.append(string);
                            sb.append(")");
                        }
                        if (i != myExpOrderItemListItemOptionGroup.getMyExpOrderItemListItemOptionList().size()) {
                            sb.append("; ");
                        }
                        it = it3;
                        i = i2;
                    }
                }
            }
            return sb.toString();
        }

        public final Object invoke(p0 p0Var, Continuation<? super String> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceMyOrderSectionUseCase", f = "MyExperienceMyOrderSectionUseCase.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {22, 35}, m = "getMyOrderSectionDisplayModel", n = {"transactionId", "transactionId", "myExpItem", "$this$mapIndexed$iv", "$this$mapIndexedTo$iv$iv", "destination$iv$iv", "item$iv$iv", "orderItem", "$i$f$mapIndexed", "$i$f$mapIndexedTo", "index$iv$iv", "index", "$i$a$-mapIndexed-MyExperienceMyOrderSectionUseCase$getMyOrderSectionDisplayModel$3"}, s = {"L$0", "L$0", "L$1", "L$4", "L$5", "L$6", "L$8", "L$9", "I$0", "I$1", "I$2", "I$3", "I$4"}, v = 1)
    static final class b extends ContinuationImpl {
        int A;
        /* synthetic */ Object B;
        int D;
        Object j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        Object q;
        Object r;
        Object s;
        Object t;
        Object u;
        Object v;
        int w;
        int x;
        int y;
        int z;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.B = obj;
            this.D |= Integer.MIN_VALUE;
            return g.this.b(null, this);
        }
    }

    @Inject
    public g(e eVar, a0 a0Var) {
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        this.myExperienceDetailUseCase = eVar;
        this.translationUseCase = a0Var;
    }

    public final Object a(List<MyExpOrderItemListItem> list, Continuation<? super String> continuation) {
        return kotlinx.coroutines.i.g(g1.b(), new a(list, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0129  */
    /* JADX WARN: Code duplicated, block: B:32:0x0131  */
    /* JADX WARN: Code duplicated, block: B:35:0x0159  */
    /* JADX WARN: Code duplicated, block: B:39:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x01a1 -> B:40:0x01b8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r43, kotlin.coroutines.Continuation<? super jl.MyOrderSectionDisplayModel> r44) {
        /*
            Method dump skipped, instruction units count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: il.g.b(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
