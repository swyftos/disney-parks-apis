package ys;

import com.disney.wdpro.hawkeye.headless.agt.directive.i;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lys/b;", StringUtils.EMPTY, "<init>", "()V", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$h;", "gestureResponse", "Lys/c;", "a", "(Lcom/disney/wdpro/hawkeye/headless/agt/directive/i$h;)Lys/c;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyeAGTGestureMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeAGTGestureMapper.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureMapper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,37:1\n1400#2,2:38\n*S KotlinDebug\n*F\n+ 1 HawkeyeAGTGestureMapper.kt\ncom/disney/wdpro/hawkeye/headless/agt/directive/gesture/HawkeyeAGTGestureMapper\n*L\n20#1:38,2\n*E\n"})
public final class b {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ys.a.values().length];
            try {
                iArr[ys.a.NO_GESTURE_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ys.a.SINGLE_TAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ys.a.DOUBLE_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ys.a.TRIPLE_TAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ys.a.QUICK_PUSH_PUNCH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ys.a.QUICK_BACKWARD_PULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ys.a.WAVE_WASHING.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ys.a.CIRCLE_FRONT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ys.a.PERFECT_CAST.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ys.a.DIAGONAL_ACROSS_DOWN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ys.a.SLASH_Z.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Nullable
    public final c a(@NotNull i.GestureDetected gestureResponse) {
        ys.a aVar;
        Intrinsics.checkNotNullParameter(gestureResponse, "gestureResponse");
        ys.a[] aVarArrValues = ys.a.values();
        int length = aVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                aVar = null;
                break;
            }
            aVar = aVarArrValues[i];
            if (aVar.getValue() == gestureResponse.getGesturePayload().getDetectedGestureBitmap()) {
                break;
            }
            i++;
        }
        if (aVar == null) {
            return null;
        }
        switch (a.$EnumSwitchMapping$0[aVar.ordinal()]) {
            case 1:
                return c.NO_GESTURE_DETECTED;
            case 2:
                return c.SINGLE_TAP;
            case 3:
                return c.DOUBLE_TAP;
            case 4:
                return c.TRIPLE_TAP;
            case 5:
                return c.QUICK_PUSH_PUNCH;
            case 6:
                return c.QUICK_BACKWARD_PULL;
            case 7:
                return c.WAVE_WASHING;
            case 8:
                return c.CIRCLE_FRONT;
            case 9:
                return c.PERFECT_CAST;
            case 10:
                return c.DIAGONAL_ACROSS_DOWN;
            case 11:
                return c.SLASH_Z;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
