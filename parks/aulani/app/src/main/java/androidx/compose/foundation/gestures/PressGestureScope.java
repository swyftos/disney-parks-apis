package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: TapGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "awaitRelease", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryAwaitRelease", "", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PressGestureScope extends Density {

    /* JADX INFO: compiled from: TapGestureDetector.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        /* JADX INFO: renamed from: roundToPx--R2X_6o, reason: not valid java name */
        public static int m677roundToPxR2X_6o(PressGestureScope r0, long r1) {
            return PressGestureScope.m665access$roundToPxR2X_6o$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: roundToPx-0680j_4, reason: not valid java name */
        public static int m678roundToPx0680j_4(PressGestureScope r0, float r1) {
            return PressGestureScope.m666access$roundToPx0680j_4$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m679toDpGaN1DYA(PressGestureScope r0, long r1) {
            return PressGestureScope.m667access$toDpGaN1DYA$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m680toDpu2uoSUM(PressGestureScope r0, float r1) {
            return PressGestureScope.m668access$toDpu2uoSUM$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDp-u2uoSUM, reason: not valid java name */
        public static float m681toDpu2uoSUM(PressGestureScope r0, int r1) {
            return PressGestureScope.m669access$toDpu2uoSUM$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toDpSize-k-rfVVM, reason: not valid java name */
        public static long m682toDpSizekrfVVM(PressGestureScope r0, long r1) {
            return PressGestureScope.m670access$toDpSizekrfVVM$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toPx--R2X_6o, reason: not valid java name */
        public static float m683toPxR2X_6o(PressGestureScope r0, long r1) {
            return PressGestureScope.m671access$toPxR2X_6o$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toPx-0680j_4, reason: not valid java name */
        public static float m684toPx0680j_4(PressGestureScope r0, float r1) {
            return PressGestureScope.m672access$toPx0680j_4$jd(r0, r1);
        }

        @Deprecated
        public static Rect toRect(PressGestureScope r0, DpRect r1) {
            return PressGestureScope.access$toRect$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSize-XkaWNTQ, reason: not valid java name */
        public static long m685toSizeXkaWNTQ(PressGestureScope r0, long r1) {
            return PressGestureScope.m673access$toSizeXkaWNTQ$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m686toSp0xMU5do(PressGestureScope r0, float r1) {
            return PressGestureScope.m674access$toSp0xMU5do$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m687toSpkPz2Gy4(PressGestureScope r0, float r1) {
            return PressGestureScope.m675access$toSpkPz2Gy4$jd(r0, r1);
        }

        @Deprecated
        /* JADX INFO: renamed from: toSp-kPz2Gy4, reason: not valid java name */
        public static long m688toSpkPz2Gy4(PressGestureScope r0, int r1) {
            return PressGestureScope.m676access$toSpkPz2Gy4$jd(r0, r1);
        }
    }

    Object awaitRelease(Continuation<? super Unit> r1);

    Object tryAwaitRelease(Continuation<? super Boolean> r1);

    /* JADX INFO: renamed from: access$roundToPx--R2X_6o$jd, reason: not valid java name */
    static /* synthetic */ int m665access$roundToPxR2X_6o$jd(PressGestureScope r0, long r1) {
        return super.roundToPx--R2X_6o(r1);
    }

    /* JADX INFO: renamed from: access$roundToPx-0680j_4$jd, reason: not valid java name */
    static /* synthetic */ int m666access$roundToPx0680j_4$jd(PressGestureScope r0, float r1) {
        return super.roundToPx-0680j_4(r1);
    }

    /* JADX INFO: renamed from: access$toDp-GaN1DYA$jd, reason: not valid java name */
    static /* synthetic */ float m667access$toDpGaN1DYA$jd(PressGestureScope r0, long r1) {
        return super.toDp-GaN1DYA(r1);
    }

    /* JADX INFO: renamed from: access$toDp-u2uoSUM$jd, reason: not valid java name */
    static /* synthetic */ float m668access$toDpu2uoSUM$jd(PressGestureScope r0, float r1) {
        return super.toDp-u2uoSUM(r1);
    }

    /* JADX INFO: renamed from: access$toDp-u2uoSUM$jd, reason: not valid java name */
    static /* synthetic */ float m669access$toDpu2uoSUM$jd(PressGestureScope r0, int r1) {
        return super.toDp-u2uoSUM(r1);
    }

    /* JADX INFO: renamed from: access$toDpSize-k-rfVVM$jd, reason: not valid java name */
    static /* synthetic */ long m670access$toDpSizekrfVVM$jd(PressGestureScope r0, long r1) {
        return super.toDpSize-k-rfVVM(r1);
    }

    /* JADX INFO: renamed from: access$toPx--R2X_6o$jd, reason: not valid java name */
    static /* synthetic */ float m671access$toPxR2X_6o$jd(PressGestureScope r0, long r1) {
        return super.toPx--R2X_6o(r1);
    }

    /* JADX INFO: renamed from: access$toPx-0680j_4$jd, reason: not valid java name */
    static /* synthetic */ float m672access$toPx0680j_4$jd(PressGestureScope r0, float r1) {
        return super.toPx-0680j_4(r1);
    }

    static /* synthetic */ Rect access$toRect$jd(PressGestureScope r0, DpRect r1) {
        return super.toRect(r1);
    }

    /* JADX INFO: renamed from: access$toSize-XkaWNTQ$jd, reason: not valid java name */
    static /* synthetic */ long m673access$toSizeXkaWNTQ$jd(PressGestureScope r0, long r1) {
        return super.toSize-XkaWNTQ(r1);
    }

    /* JADX INFO: renamed from: access$toSp-0xMU5do$jd, reason: not valid java name */
    static /* synthetic */ long m674access$toSp0xMU5do$jd(PressGestureScope r0, float r1) {
        return super.toSp-0xMU5do(r1);
    }

    /* JADX INFO: renamed from: access$toSp-kPz2Gy4$jd, reason: not valid java name */
    static /* synthetic */ long m675access$toSpkPz2Gy4$jd(PressGestureScope r0, float r1) {
        return super.toSp-kPz2Gy4(r1);
    }

    /* JADX INFO: renamed from: access$toSp-kPz2Gy4$jd, reason: not valid java name */
    static /* synthetic */ long m676access$toSpkPz2Gy4$jd(PressGestureScope r0, int r1) {
        return super.toSp-kPz2Gy4(r1);
    }
}
