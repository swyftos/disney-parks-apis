package ak;

import android.os.Parcelable;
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(@NotNull RecyclerView recyclerView, int i, int i2, @NotNull ContinuationImpl continuationImpl) {
        of ofVar;
        if (continuationImpl instanceof of) {
            ofVar = (of) continuationImpl;
            int i3 = ofVar.r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ofVar.r = i3 - Integer.MIN_VALUE;
            } else {
                ofVar = new of(this, continuationImpl);
            }
        } else {
            ofVar = new of(this, continuationImpl);
        }
        Object obj = ofVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = ofVar.r;
        if (i4 != 0) {
            if (i4 == 1) {
                i2 = ofVar.o;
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
        ofVar.o = i2;
        ofVar.r = 1;
        if (cm.b(recyclerView, ofVar) != coroutine_suspended) {
        }
        return coroutine_suspended;
        if (i2 <= 0) {
            return Unit.INSTANCE;
        }
        Duration.Companion companion = Duration.Companion;
        long duration = DurationKt.toDuration(i2, DurationUnit.MILLISECONDS);
        ofVar.r = 2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (kotlinx.coroutines.z0.c(r4, r0) == r7) goto L22;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(@NotNull RecyclerView recyclerView, int i, @NotNull ContinuationImpl continuationImpl) {
        cg cgVar;
        if (continuationImpl instanceof cg) {
            cgVar = (cg) continuationImpl;
            int i2 = cgVar.r;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cgVar.r = i2 - Integer.MIN_VALUE;
            } else {
                cgVar = new cg(this, continuationImpl);
            }
        } else {
            cgVar = new cg(this, continuationImpl);
        }
        Object obj = cgVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cgVar.r;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            recyclerView.scrollToPosition(0);
            cgVar.o = i;
            cgVar.r = 1;
            if (cm.b(recyclerView, cgVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            i = cgVar.o;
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
        cgVar.r = 2;
    }
}
