package co.ujet.android.commons.extensions;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.concurrent.TimersKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: AnyExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aA\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f\u001a-\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e*\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u0002H\u000e2\u0006\u0010\u0012\u001a\u0002H\u000e¢\u0006\u0002\u0010\u0013\u001aS\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\u0017\"\u0004\b\u0002\u0010\u0015*\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u0001H\u00162\b\u0010\u0019\u001a\u0004\u0018\u0001H\u00172\u001a\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\u0017\u0012\u0006\u0012\u0004\u0018\u0001H\u00150\u001b¢\u0006\u0002\u0010\u001c¨\u0006\u001d"}, d2 = {"fixedRateTimer", "Ljava/util/Timer;", "", "period", "", SignalConstants.EventDataKeys.RuleEngine.TIMEOUT, "action", "Lkotlin/Function1;", "Ljava/util/TimerTask;", "", "Lkotlin/ExtensionFunctionType;", "onTimeout", "Lkotlin/Function0;", "getValueOrDefault", "T", "condition", "", "value", PushTemplateConstants.DefaultValues.DEFAULT_MANUAL_CAROUSEL_MODE, "(Ljava/lang/Object;ZLjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "let", CoreConstants.Wrapper.Type.REACT_NATIVE, "A", "B", "a", "b", "block", "Lkotlin/Function2;", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "commons_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnyExtensionsKt {
    public static final <T> T getValueOrDefault(Object obj, boolean z, T t, T t2) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return z ? t : t2;
    }

    public static final <A, B, R> R let(Object obj, A a, B b, Function2<? super A, ? super B, ? extends R> function2) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(function2, "block");
        if (a == null || b == null) {
            return null;
        }
        return (R) function2.invoke(a, b);
    }

    public static final Timer fixedRateTimer(Object obj, long j, long j2, final Function1<? super TimerTask, Unit> function1, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        Intrinsics.checkNotNullParameter(function1, "action");
        Intrinsics.checkNotNullParameter(function0, "onTimeout");
        final long j3 = j2 / j;
        final Ref.IntRef intRef = new Ref.IntRef();
        Timer timer = TimersKt.timer((String) null, false);
        timer.scheduleAtFixedRate(new TimerTask() { // from class: co.ujet.android.commons.extensions.AnyExtensionsKt$fixedRateTimer$$inlined$fixedRateTimer$default$1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                Ref.IntRef intRef2 = intRef;
                int i = intRef2.element;
                intRef2.element = i + 1;
                if (i >= j3) {
                    function0.invoke();
                    cancel();
                } else {
                    function1.invoke(this);
                }
            }
        }, 0L, j);
        return timer;
    }
}
