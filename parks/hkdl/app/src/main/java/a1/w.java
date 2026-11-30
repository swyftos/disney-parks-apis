package a1;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.baidu.location.LocationConst;
import g3.x2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n3.LocaleList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u001a#\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a#\u0010\r\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001aZ\u0010\u0018\u001a\u00020\u0015*\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0017\u001a\u0013\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00150\u0014¢\u0006\u0002\b\u0016H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"J\u0010*\u001a$\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040!8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, d2 = {"La1/z;", "selectedTextType", "Ln3/e;", "localeList", "La1/s;", "h", "(La1/z;Ln3/e;Landroidx/compose/runtime/Composer;I)La1/s;", "La1/i1;", "", "text", "Lg3/x2;", "selection", "", "g", "(La1/i1;Ljava/lang/CharSequence;J)Z", "Lq0/a;", "Landroid/content/Context;", "context", "editable", "platformSelectionBehaviors", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "child", "f", "(Lq0/a;Landroid/content/Context;ZLjava/lang/CharSequence;Lg3/x2;La1/s;Lkotlin/jvm/functions/Function1;)V", "Lk1/g2;", "Lkotlin/coroutines/CoroutineContext;", "a", "Lk1/g2;", "getLocalTextClassifierCoroutineContext", "()Lk1/g2;", "LocalTextClassifierCoroutineContext", "Lkotlin/Function4;", "b", "Lkotlin/jvm/functions/Function4;", "getPlatformSelectionBehaviorsFactory", "()Lkotlin/jvm/functions/Function4;", "setPlatformSelectionBehaviorsFactory", "(Lkotlin/jvm/functions/Function4;)V", "getPlatformSelectionBehaviorsFactory$annotations", "()V", "PlatformSelectionBehaviorsFactory", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformSelectionBehaviors.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviors_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,346:1\n75#2:347\n75#2:348\n1282#3,6:349\n*S KotlinDebug\n*F\n+ 1 PlatformSelectionBehaviors.android.kt\nandroidx/compose/foundation/text/selection/PlatformSelectionBehaviors_androidKt\n*L\n100#1:347\n101#1:348\n102#1:349,6\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p008k1.g2<CoroutineContext> f315a = p008k1.b0.j(new Function0() { // from class: a1.u
        public final Object invoke() {
            return w.c();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Function4<? super CoroutineContext, ? super Context, ? super z, ? super LocaleList, ? extends s> f316b = new Function4() { // from class: a1.v
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return w.d((CoroutineContext) obj, (Context) obj2, (z) obj3, (LocaleList) obj4);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final CoroutineContext c() {
        return kotlinx.coroutines.g1.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t d(CoroutineContext coroutineContext, Context context, z zVar, LocaleList localeList) {
        return new t(coroutineContext, context, zVar, localeList);
    }

    public static final void f(q0.a aVar, Context context, boolean z6, CharSequence charSequence, x2 x2Var, s sVar, Function1<? super q0.a, Unit> function1) {
        if (charSequence != null && x2Var != null && sVar != null && (sVar instanceof t)) {
            ((t) sVar).k(aVar, charSequence, x2Var.getPackedValue(), function1);
            p0.e.b(aVar, context, z6, charSequence, x2Var.getPackedValue());
            return;
        }
        function1.invoke(aVar);
        if (charSequence == null || x2Var == null) {
            return;
        }
        p0.e.b(aVar, context, z6, charSequence, x2Var.getPackedValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(TextClassificationResult textClassificationResult, CharSequence charSequence, long j6) {
        return x2.g(j6, textClassificationResult.getSelection()) && Intrinsics.areEqual(charSequence, textClassificationResult.getText());
    }

    public static final s h(z zVar, LocaleList localeList, Composer composer, int i6) {
        composer.v(430530635);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(430530635, i6, -1, "androidx.compose.foundation.text.selection.rememberPlatformSelectionBehaviors (PlatformSelectionBehaviors.android.kt:94)");
        }
        Context context = (Context) composer.p(AndroidCompositionLocals_androidKt.g());
        CoroutineContext coroutineContext = (CoroutineContext) composer.p(f315a);
        boolean zChanged = composer.changed(coroutineContext) | composer.changed(context) | ((((i6 & 14) ^ 6) > 4 && composer.z(zVar.ordinal())) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.changed(localeList)) || (i6 & 48) == 32);
        Object objO = composer.O();
        if (zChanged || objO == Composer.INSTANCE.a()) {
            objO = (s) f316b.invoke(coroutineContext, context, zVar, localeList);
            composer.I(objO);
        }
        s sVar = (s) objO;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return sVar;
    }
}
