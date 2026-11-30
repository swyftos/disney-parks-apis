package rj0;

import ab.s;
import ab.v;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnlocationservice.Analytics;
import eb.f;
import gb.i;
import gb.j;
import gb.l;
import i2.y;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rb.q;
import sb.h;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lrj0/b;", "Lgb/j;", "Lrj0/c;", "page", "Lrb/q;", "options", "<init>", "(Lrj0/c;Lrb/q;)V", "Lgb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lrj0/c;", "b", "Lrb/q;", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements j {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PdfPageReference page;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final q options;

    /* JADX INFO: renamed from: rj0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lrj0/b$a;", "Lgb/j$a;", "Lrj0/c;", "<init>", "()V", Analytics.DataStore.COLUMN, "Lrb/q;", "options", "Lab/s;", "imageLoader", "Lgb/j;", "b", "(Lrj0/c;Lrb/q;Lab/s;)Lgb/j;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements j.a<PdfPageReference> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(PdfPageReference data, q options, s imageLoader) {
            Intrinsics.checkNotNullParameter(data, Analytics.DataStore.COLUMN);
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            return new b(data, options);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: rj0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.imageLoader.pdf.PdfPageFetcher", f = "PdfPageFetcher.kt", i = {}, l = {Order.State.PARTIALLY_REFUNDED}, m = "fetch", n = {}, s = {}, v = 1)
    static final class C0042b extends ContinuationImpl {
        /* synthetic */ Object j;
        int l;

        C0042b(Continuation<? super C0042b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.j = obj;
            this.l |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    public b(PdfPageReference pdfPageReference, q qVar) {
        Intrinsics.checkNotNullParameter(pdfPageReference, "page");
        Intrinsics.checkNotNullParameter(qVar, "options");
        this.page = pdfPageReference;
        this.options = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(Continuation<? super i> continuation) {
        C0042b c0042b;
        if (continuation instanceof C0042b) {
            c0042b = (C0042b) continuation;
            int i = c0042b.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0042b.l = i - Integer.MIN_VALUE;
            } else {
                c0042b = new C0042b(continuation);
            }
        } else {
            c0042b = new C0042b(continuation);
        }
        Object objM = c0042b.j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0042b.l;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            Context contextC = this.options.c();
            PdfPageReference pdfPageReference = this.page;
            h hVarK = this.options.k();
            c0042b.l = 1;
            objM = y.m(contextC, pdfPageReference, hVarK, c0042b);
            if (objM == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objM);
        }
        Drawable drawable = (Drawable) objM;
        if (drawable != null) {
            return new l(v.c(drawable), true, f.DISK);
        }
        return null;
    }
}
