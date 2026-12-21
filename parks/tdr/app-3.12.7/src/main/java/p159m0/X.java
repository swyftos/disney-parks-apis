package p159m0;

import Da.b;
import Ka.p;
import Ta.j;
import Ta.l;
import Ta.m;
import android.view.View;
import android.view.ViewGroup;
import p144kotlin.Metadata;
import p144kotlin.coroutines.jvm.internal.f;
import p144kotlin.coroutines.jvm.internal.k;
import p314y0.e;
import p337za.G;
import p337za.s;

/* JADX INFO: compiled from: View.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001b\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroid/view/View;", "LTa/j;", "a", "(Landroid/view/View;)LTa/j;", "allViews", "core-ktx_release"}, k = 2, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class X {

    /* JADX INFO: compiled from: View.kt */
    @f(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {410, 412}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LTa/l;", "Landroid/view/View;", "Lza/G;", "<anonymous>", "(LTa/l;)V"}, k = 3, mv = {1, e.BYTES_FIELD_NUMBER, 0})
    static final class a extends k implements p<l<? super View>, Ca.e<? super G>, Object> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f47709k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f47710l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ View f47711m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, Ca.e<? super a> eVar) {
            super(2, eVar);
            this.f47711m = view;
        }

        @Override // Ka.p
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Object invoke(l<? super View> lVar, Ca.e<? super G> eVar) {
            return ((a) create(lVar, eVar)).invokeSuspend(G.f62060a);
        }

        @Override // p144kotlin.coroutines.jvm.internal.a
        public final Ca.e<G> create(Object obj, Ca.e<?> eVar) {
            a aVar = new a(this.f47711m, eVar);
            aVar.f47710l = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (r1.b(r5, r4) == r0) goto L17;
         */
        @Override // p144kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            l lVar;
            Object objF = b.f();
            int i10 = this.f47709k;
            if (i10 != 0) {
                if (i10 == 1) {
                    lVar = (l) this.f47710l;
                    s.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return G.f62060a;
            }
            s.b(obj);
            lVar = (l) this.f47710l;
            View view = this.f47711m;
            this.f47710l = lVar;
            this.f47709k = 1;
            if (lVar.a(view, this) != objF) {
            }
            return objF;
            View view2 = this.f47711m;
            if (view2 instanceof ViewGroup) {
                j<View> jVarB = W.b((ViewGroup) view2);
                this.f47710l = null;
                this.f47709k = 2;
            }
            return G.f62060a;
        }
    }

    public static final j<View> a(View view) {
        return m.b(new a(view, null));
    }
}
