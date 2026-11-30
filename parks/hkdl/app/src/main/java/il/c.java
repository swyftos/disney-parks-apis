package il;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlfulfillment.data.model.MyExpItem;
import com.disney.hkdluilib.view.alert.AlertMessageBarDisplayModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lil/c;", C4Constants.LogDomain.DEFAULT, "Lil/a0;", "translationUseCase", "Lil/e;", "myExperienceDetailUseCase", "<init>", "(Lil/a0;Lil/e;)V", C4Constants.LogDomain.DEFAULT, "transactionId", "Lcom/disney/hkdluilib/view/alert/AlertMessageBarDisplayModel;", "a", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lil/a0;", "b", "Lil/e;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final a0 translationUseCase;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final e myExperienceDetailUseCase;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.hkdlfulfillment.domain.MyExpAlertMessageUseCase", f = "MyExpAlertMessageUseCase.kt", i = {0}, l = {16}, m = "getAlertMessageDisplayModel", n = {"transactionId"}, s = {"L$0"}, v = 1)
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
            return c.this.a(null, this);
        }
    }

    @Inject
    public c(a0 a0Var, e eVar) {
        Intrinsics.checkNotNullParameter(a0Var, "translationUseCase");
        Intrinsics.checkNotNullParameter(eVar, "myExperienceDetailUseCase");
        this.translationUseCase = a0Var;
        this.myExperienceDetailUseCase = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(String str, Continuation<? super AlertMessageBarDisplayModel> continuation) throws Exception {
        a aVar;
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
        if (iB != 10 && iB != 20) {
            return null;
        }
        String strA = this.translationUseCase.a("store_listing.title.alert_msg_last.text");
        String strA2 = this.translationUseCase.a("store_listing.text.alert_msg_last.text");
        String str2 = !Intrinsics.areEqual("store_listing.title.alert_msg_last.text", strA) ? strA : null;
        String str3 = !Intrinsics.areEqual("store_listing.text.alert_msg_last.text", strA2) ? strA2 : null;
        if (str2 != null && str3 != null) {
            int i3 = zk.b.b;
            int i4 = j70.c.hyperion_violet_100;
            int i5 = j70.d.font_size_14;
            String strA3 = this.translationUseCase.a("page_intro.accordion.showmore.text");
            String strA4 = this.translationUseCase.a("page_intro.accordion.showless.text");
            int i6 = j70.c.hyperion_violet_000;
            String value = bl.a.MY_EXP_CONTAINER_ALERT_MSG.getValue();
            String value2 = bl.a.MY_EXP_TITLE_ALERT_MSG.getValue();
            bl.a aVar2 = bl.a.MY_EXP_LINK_ALERT_MSG;
            return new AlertMessageBarDisplayModel(Boxing.boxInt(i3), Boxing.boxInt(i4), str2, str3, true, strA3, strA4, Boxing.boxInt(i6), i5, 0, 0, i5, 0, 0, 0, i5, 0, value, value2, aVar2.getValue(), aVar2.getValue(), bl.a.MY_EXP_TEXT_ALERT_MSG.getValue(), bl.a.MY_EXP_ICON_ALERT_MSG.getValue(), 95744, (DefaultConstructorMarker) null);
        }
        if (str2 == null || str3 != null) {
            return null;
        }
        int i7 = zk.b.b;
        int i8 = j70.c.hyperion_violet_100;
        int i9 = j70.d.font_size_14;
        int i10 = j70.c.hyperion_violet_000;
        String value3 = bl.a.MY_EXP_CONTAINER_ALERT_MSG.getValue();
        String value4 = bl.a.MY_EXP_TITLE_ALERT_MSG.getValue();
        bl.a aVar3 = bl.a.MY_EXP_LINK_ALERT_MSG;
        return new AlertMessageBarDisplayModel(Boxing.boxInt(i7), Boxing.boxInt(i8), str2, (CharSequence) null, false, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, Boxing.boxInt(i10), i9, 0, 0, i9, 0, 0, 0, i9, 0, value3, value4, aVar3.getValue(), aVar3.getValue(), bl.a.MY_EXP_TEXT_ALERT_MSG.getValue(), bl.a.MY_EXP_ICON_ALERT_MSG.getValue(), 95744, (DefaultConstructorMarker) null);
    }
}
