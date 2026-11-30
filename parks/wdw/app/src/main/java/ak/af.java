package ak;

import android.os.Parcelable;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class af {

    public static final class a {

        @NotNull
        public final WeakReference<RecyclerView> a;

        @Nullable
        public final Parcelable b;

        public a(@NotNull WeakReference<RecyclerView> weakReference, @Nullable Parcelable parcelable) {
            Intrinsics.checkNotNullParameter(weakReference, "recyclerViewRef");
            this.a = weakReference;
            this.b = parcelable;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (kotlinx.coroutines.z0.c(r4, r0) == r8) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView r5, int r6, int r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ak.of
            if (r0 == 0) goto L13
            r0 = r8
            ak.of r0 = (ak.of) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            ak.of r0 = new ak.of
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r4 = r0.p
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.r
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r4)
            goto L62
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            int r7 = r0.o
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4f
        L3a:
            kotlin.ResultKt.throwOnFailure(r4)
            r4 = 0
            r5.scrollBy(r4, r6)
            r5.requestLayout()
            r0.o = r7
            r0.r = r3
            java.lang.Object r4 = ak.cm.b(r5, r0)
            if (r4 != r8) goto L4f
            goto L61
        L4f:
            if (r7 <= 0) goto L65
            kotlin.time.Duration$Companion r4 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.MILLISECONDS
            long r4 = kotlin.time.DurationKt.toDuration(r7, r4)
            r0.r = r2
            java.lang.Object r4 = kotlinx.coroutines.z0.c(r4, r0)
            if (r4 != r8) goto L62
        L61:
            return r8
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L65:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.af.a(androidx.recyclerview.widget.RecyclerView, int, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (kotlinx.coroutines.z0.c(r4, r0) == r7) goto L22;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull androidx.recyclerview.widget.RecyclerView r5, int r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ak.cg
            if (r0 == 0) goto L13
            r0 = r7
            ak.cg r0 = (ak.cg) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            ak.cg r0 = new ak.cg
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.p
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r0.r
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            kotlin.ResultKt.throwOnFailure(r4)
            goto L5f
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            int r6 = r0.o
            kotlin.ResultKt.throwOnFailure(r4)
            goto L4c
        L3a:
            kotlin.ResultKt.throwOnFailure(r4)
            r4 = 0
            r5.scrollToPosition(r4)
            r0.o = r6
            r0.r = r3
            java.lang.Object r4 = ak.cm.b(r5, r0)
            if (r4 != r7) goto L4c
            goto L5e
        L4c:
            if (r6 <= 0) goto L62
            kotlin.time.Duration$Companion r4 = kotlin.time.Duration.Companion
            kotlin.time.DurationUnit r4 = kotlin.time.DurationUnit.MILLISECONDS
            long r4 = kotlin.time.DurationKt.toDuration(r6, r4)
            r0.r = r2
            java.lang.Object r4 = kotlinx.coroutines.z0.c(r4, r0)
            if (r4 != r7) goto L5f
        L5e:
            return r7
        L5f:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L62:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.af.b(androidx.recyclerview.widget.RecyclerView, int, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
