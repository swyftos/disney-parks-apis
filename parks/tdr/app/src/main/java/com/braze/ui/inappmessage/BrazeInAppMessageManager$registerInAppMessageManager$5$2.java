package com.braze.ui.inappmessage;

import Ca.e;
import Da.b;
import Ka.p;
import Xa.J;
import com.braze.models.inappmessage.IInAppMessage;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import za.G;
import za.s;

/* JADX INFO: compiled from: BrazeInAppMessageManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@f(c = "com.braze.ui.inappmessage.BrazeInAppMessageManager$registerInAppMessageManager$5$2", f = "BrazeInAppMessageManager.kt", l = {252}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LXa/J;", "Lza/G;", "<anonymous>", "(LXa/J;)V"}, k = 3, mv = {2, 0, 0})
final class BrazeInAppMessageManager$registerInAppMessageManager$5$2 extends l implements p<J, e<? super G>, Object> {
    final /* synthetic */ IInAppMessage $it;
    int label;
    final /* synthetic */ BrazeInAppMessageManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BrazeInAppMessageManager$registerInAppMessageManager$5$2(BrazeInAppMessageManager brazeInAppMessageManager, IInAppMessage iInAppMessage, e<? super BrazeInAppMessageManager$registerInAppMessageManager$5$2> eVar) {
        super(2, eVar);
        this.this$0 = brazeInAppMessageManager;
        this.$it = iInAppMessage;
    }

    public final e<G> create(Object obj, e<?> eVar) {
        return new BrazeInAppMessageManager$registerInAppMessageManager$5$2(this.this$0, this.$it, eVar);
    }

    public final Object invoke(J j5, e<? super G> eVar) {
        return create(j5, eVar).invokeSuspend(G.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = b.f();
        int i5 = this.label;
        if (i5 == 0) {
            s.b(obj);
            BrazeInAppMessageManager brazeInAppMessageManager = this.this$0;
            IInAppMessage iInAppMessage = this.$it;
            this.label = 1;
            if (brazeInAppMessageManager.displayInAppMessage(iInAppMessage, true, this) == objF) {
                return objF;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
        }
        return G.a;
    }
}
