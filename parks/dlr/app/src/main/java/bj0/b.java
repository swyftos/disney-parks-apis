package bj0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import hb.s;
import hb.v;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l2.y;
import lb.f;
import nb.i;
import nb.j;
import nb.l;
import org.bouncycastle.iana.AEADAlgorithm;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.p;
import zb.h;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u000e2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\t\u001a\u0004\u0018\u00010\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lbj0/b;", "Lnb/j;", "Lbj0/c;", "page", "Lyb/p;", "options", "<init>", "(Lbj0/c;Lyb/p;)V", "Lnb/i;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbj0/c;", "b", "Lyb/p;", "c", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b implements j {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final PdfPageReference page;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final p options;

    /* JADX INFO: renamed from: bj0.b$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lbj0/b$a;", "Lnb/j$a;", "Lbj0/c;", "<init>", "()V", "data", "Lyb/p;", "options", "Lhb/s;", "imageLoader", "Lnb/j;", "b", "(Lbj0/c;Lyb/p;Lhb/s;)Lnb/j;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion implements j.a<PdfPageReference> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public j a(@NotNull PdfPageReference data, @NotNull p options, @NotNull s imageLoader) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            return new b(data, options);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: bj0.b$b, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.salesforce.android.smi.ui.internal.common.domain.imageLoader.pdf.PdfPageFetcher", f = "PdfPageFetcher.kt", i = {}, l = {AEADAlgorithm.AEAD_AES_128_CCM_8}, m = "fetch", n = {}, s = {}, v = 1)
    static final class C0000b extends ContinuationImpl {
        /* synthetic */ Object o;
        int q;

        C0000b(Continuation<? super C0000b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return b.this.a(this);
        }
    }

    public b(@NotNull PdfPageReference pdfPageReference, @NotNull p pVar) {
        Intrinsics.checkNotNullParameter(pdfPageReference, "page");
        Intrinsics.checkNotNullParameter(pVar, "options");
        this.page = pdfPageReference;
        this.options = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public Object a(@NotNull Continuation<? super i> continuation) {
        C0000b c0000b;
        if (continuation instanceof C0000b) {
            c0000b = (C0000b) continuation;
            int i = c0000b.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0000b.q = i - Integer.MIN_VALUE;
            } else {
                c0000b = new C0000b(continuation);
            }
        } else {
            c0000b = new C0000b(continuation);
        }
        Object objM = c0000b.o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c0000b.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objM);
            Context contextC = this.options.c();
            PdfPageReference pdfPageReference = this.page;
            h hVarK = this.options.k();
            c0000b.q = 1;
            objM = y.m(contextC, pdfPageReference, hVarK, c0000b);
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
