package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdluilib.view.icontitle.IconTitleDisplayModel;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import jl.SectionDisplayModel;
import jl.ServeMethodDisplayModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lil/k;", C4Constants.LogDomain.DEFAULT, "Lil/e;", "myExperienceDetailUseCase", "Lil/a0;", "translationUseCase", "<init>", "(Lil/e;Lil/a0;)V", C4Constants.LogDomain.DEFAULT, "transactionId", "Ljl/s;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lil/e;", "b", "Lil/a0;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class k {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final e myExperienceDetailUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final a0 translationUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExperienceServeMethodUseCase", f = "MyExperienceServeMethodUseCase.kt", i = {0}, l = {22}, m = "getServeMethodDisplayModel", n = {"transactionId"}, s = {"L$0"}, v = 1)
    static final class a extends ContinuationImpl {
        Object j;
        /* synthetic */ Object k;
        int m;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.k = obj;
            this.m |= Integer.MIN_VALUE;
            return k.this.a(null, this);
        }
    }

    @Inject
    public k(e eVar, a0 a0Var) {
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        this.myExperienceDetailUseCase = eVar;
        this.translationUseCase = a0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(String str, Continuation<? super ServeMethodDisplayModel> continuation) throws Exception {
        a aVar;
        List<String> serveMethod;
        String str2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.m = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objA = aVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.m;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            e eVar = this.myExperienceDetailUseCase;
            aVar.j = SpillingKt.nullOutSpilledVariable(str);
            aVar.m = 1;
            objA = eVar.a(str, aVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
        }
        MyExpItem myExpItem = (MyExpItem) objA;
        if (myExpItem == null) {
            return null;
        }
        int iB = el.a.b(myExpItem);
        if ((iB != 10 && iB != 20 && iB != 30 && iB != 50 && iB != 60 && iB != 70) || (serveMethod = myExpItem.getServeMethod()) == null || (str2 = (String) CollectionsKt.firstOrNull(serveMethod)) == null) {
            return null;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str3 = "my_exp_serve_method.description." + lowerCase + ".text";
        String strA = this.translationUseCase.a(str3);
        String str4 = Intrinsics.areEqual(strA, str3) ? null : strA;
        IconTitleDisplayModel iconTitleDisplayModel = new IconTitleDisplayModel(this.translationUseCase.a("my_exp.title.serve_method.text"), 0, 0, Boxing.boxInt(zk.b.k), 0, bl.a.MY_EXP_TEXT_SERVE_METHOD_TITLE.getValue(), bl.a.MY_EXP_ICON_SERVE_METHOD.getValue(), 22, (DefaultConstructorMarker) null);
        a0 a0Var = this.translationUseCase;
        String lowerCase2 = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return new ServeMethodDisplayModel(iconTitleDisplayModel, new SectionDisplayModel(a0Var.a("my_exp_serve_method.label." + lowerCase2 + ".text"), str4, null, bl.a.MY_EXP_TEXT_SERVE_METHOD_NAME.getValue(), bl.a.MY_EXP_TEXT_SERVE_METHOD_DESCRIPTION.getValue(), null, 36, null), bl.a.MY_EXP_CONTAINER_SERVE_METHOD.getValue());
    }
}
