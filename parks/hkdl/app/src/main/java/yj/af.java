package yj;

import android.os.Parcelable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class af {

    public static final class a {
        public final WeakReference<RecyclerView> a;
        public final Parcelable b;

        public a(WeakReference<RecyclerView> weakReference, Parcelable parcelable) {
            Intrinsics.checkNotNullParameter(weakReference, "recyclerViewRef");
            this.a = weakReference;
            this.b = parcelable;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        if (kotlinx.coroutines.z0.c(r4, r0) == r8) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(RecyclerView recyclerView, int i, int i2, ContinuationImpl continuationImpl) {
        of ofVar;
        if (continuationImpl instanceof of) {
            ofVar = (of) continuationImpl;
            int i3 = ofVar.m;
            if ((i3 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                ofVar.m = i3 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                ofVar = new of(this, continuationImpl);
            }
        } else {
            ofVar = new of(this, continuationImpl);
        }
        Object obj = ofVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = ofVar.m;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = ofVar.j;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        recyclerView.scrollBy(0, i);
        recyclerView.requestLayout();
        ofVar.j = i2;
        ofVar.m = 1;
        if (cm.a(recyclerView, ofVar) != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (i2 <= 0) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(i2, DurationUnit.MILLISECONDS);
        ofVar.m = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (kotlinx.coroutines.z0.c(r4, r0) == r7) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(RecyclerView recyclerView, int i, ContinuationImpl continuationImpl) {
        cg cgVar;
        if (continuationImpl instanceof cg) {
            cgVar = (cg) continuationImpl;
            int i2 = cgVar.m;
            if ((i2 & LinearLayoutManager.INVALID_OFFSET) != 0) {
                cgVar.m = i2 - LinearLayoutManager.INVALID_OFFSET;
            } else {
                cgVar = new cg(this, continuationImpl);
            }
        } else {
            cgVar = new cg(this, continuationImpl);
        }
        Object obj = cgVar.k;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cgVar.m;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            recyclerView.K1(0);
            cgVar.j = i;
            cgVar.m = 1;
            if (cm.a(recyclerView, cgVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            i = cgVar.j;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        if (i <= 0) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(i, DurationUnit.MILLISECONDS);
        cgVar.m = 2;
    }
}
