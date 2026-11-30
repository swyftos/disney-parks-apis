package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008f\u0001\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u0001*\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\"\u0018\u0010\"\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010$\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!\"\u0018\u0010&\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010!¨\u0006'"}, d2 = {"Landroidx/compose/ui/Modifier;", "", "enabled", "", "onClickLabel", "Ld3/j;", "role", "Lkotlin/Function0;", "", "onClick", "g", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ld3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Le0/m;", "interactionSource", "i", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ld3/j;Le0/m;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/e1;", "indication", "e", "(Landroidx/compose/ui/Modifier;Le0/m;Landroidx/compose/foundation/e1;ZLjava/lang/String;Ld3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "k", "(Landroidx/compose/ui/Modifier;Le0/m;Landroidx/compose/foundation/e1;ZLjava/lang/String;Ld3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Lw2/k2;", "m", "(Lw2/k2;)Z", "r", "(Landroidx/compose/foundation/e1;)Ljava/lang/String;", "Lo2/b;", "q", "(Landroid/view/KeyEvent;)Z", "isPress", "o", "isClick", "p", "isEnter", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1799:1\n692#1,17:1802\n692#1,17:1822\n692#1,17:1839\n110#2:1800\n110#2:1801\n110#2:1819\n110#2:1820\n110#2:1821\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n303#1:1802,17\n632#1:1822,17\n663#1:1839,17\n130#1:1800\n221#1:1801\n371#1:1819\n484#1:1820\n535#1:1821\n*E\n"})
public final class z {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1799:1\n75#2:1800\n1282#3,6:1801\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n*L\n138#1:1800\n147#1:1801,6\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4311a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4312b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4313c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4314d;

        a(boolean z6, String str, p004d3.j jVar, Function0<Unit> function0) {
            this.f4311a = z6;
            this.f4312b = str;
            this.f4313c = jVar;
            this.f4314d = function0;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            e0.m mVar;
            composer.v(-756081143);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-756081143, i6, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:137)");
            }
            e1 e1Var = (e1) composer.p(h1.c());
            if (e1Var instanceof k1) {
                composer.v(-1604682242);
                composer.t();
                mVar = null;
            } else {
                composer.v(-1604549624);
                Object objO = composer.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = e0.l.a();
                    composer.I(objO);
                }
                mVar = (e0.m) objO;
                composer.t();
            }
            Modifier modifierE = z.e(Modifier.INSTANCE, mVar, e1Var, this.f4311a, this.f4312b, this.f4313c, this.f4314d);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$4\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1799:1\n75#2:1800\n1282#3,6:1801\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$4\n*L\n230#1:1800\n240#1:1801,6\n*E\n"})
    static final class b implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e0.m f4315a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4316b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4317c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4318d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4319e;

        b(e0.m mVar, boolean z6, String str, p004d3.j jVar, Function0<Unit> function0) {
            this.f4315a = mVar;
            this.f4316b = z6;
            this.f4317c = str;
            this.f4318d = jVar;
            this.f4319e = function0;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-691633986);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-691633986, i6, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:229)");
            }
            e1 e1Var = (e1) composer.p(h1.c());
            e0.m mVar = this.f4315a;
            if (mVar == null) {
                if (e1Var instanceof k1) {
                    composer.v(-1509763983);
                    composer.t();
                    mVar = null;
                } else {
                    composer.v(-1509607061);
                    Object objO = composer.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = e0.l.a();
                        composer.I(objO);
                    }
                    mVar = (e0.m) objO;
                    composer.t();
                }
            }
            Modifier modifierE = z.e(Modifier.INSTANCE, mVar, e1Var, this.f4316b, this.f4317c, this.f4318d, this.f4319e);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n307#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class c implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4324e;

        public c(e1 e1Var, boolean z6, String str, p004d3.j jVar, Function0 function0) {
            this.f4320a = e1Var;
            this.f4321b = z6;
            this.f4322c = str;
            this.f4323d = jVar;
            this.f4324e = function0;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1525724089);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = e0.l.a();
                composer.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            Modifier modifierThen = h1.d(Modifier.INSTANCE, mVar, this.f4320a).then(new ClickableElement(mVar, null, false, this.f4321b, this.f4322c, this.f4323d, this.f4324e, null));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,110:1\n131#2,6:111\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4327c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0 f4328d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z6, String str, p004d3.j jVar, Function0 function0) {
            super(1);
            this.f4325a = z6;
            this.f4326b = str;
            this.f4327c = jVar;
            this.f4328d = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("clickable");
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4325a));
            y1Var.getProperties().a("onClickLabel", this.f4326b);
            y1Var.getProperties().a("role", this.f4327c);
            y1Var.getProperties().a("onClick", this.f4328d);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,110:1\n222#2,7:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e0.m f4332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4333e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z6, String str, p004d3.j jVar, e0.m mVar, Function0 function0) {
            super(1);
            this.f4329a = z6;
            this.f4330b = str;
            this.f4331c = jVar;
            this.f4332d = mVar;
            this.f4333e = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("clickable");
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4329a));
            y1Var.getProperties().a("onClickLabel", this.f4330b);
            y1Var.getProperties().a("role", this.f4331c);
            y1Var.getProperties().a("interactionSource", this.f4332d);
            y1Var.getProperties().a("onClick", this.f4333e);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n636#3,13:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class f implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4336c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p004d3.j f4337d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4338e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4339f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f4340g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0 f4341h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f4342i;

        public f(e1 e1Var, boolean z6, String str, p004d3.j jVar, Function0 function0, String str2, Function0 function1, Function0 function2, boolean z7) {
            this.f4334a = e1Var;
            this.f4335b = z6;
            this.f4336c = str;
            this.f4337d = jVar;
            this.f4338e = function0;
            this.f4339f = str2;
            this.f4340g = function1;
            this.f4341h = function2;
            this.f4342i = z7;
        }

        public final Modifier a(Modifier modifier, Composer composer, int i6) {
            composer.v(-1525724089);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = e0.l.a();
                composer.I(objO);
            }
            e0.m mVar = (e0.m) objO;
            Modifier modifierThen = h1.d(Modifier.INSTANCE, mVar, this.f4334a).then(new CombinedClickableElement(mVar, null, false, this.f4335b, this.f4336c, this.f4337d, this.f4338e, this.f4339f, this.f4340g, this.f4341h, this.f4342i, null));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifierThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    public static final Modifier e(Modifier modifier, e0.m mVar, e1 e1Var, boolean z6, String str, p004d3.j jVar, Function0<Unit> function0) {
        Modifier modifierC;
        if (e1Var instanceof k1) {
            modifierC = new ClickableElement(mVar, (k1) e1Var, false, z6, str, jVar, function0, null);
        } else if (e1Var == null) {
            modifierC = new ClickableElement(mVar, null, false, z6, str, jVar, function0, null);
        } else if (mVar != null) {
            modifierC = h1.d(Modifier.INSTANCE, mVar, e1Var).then(new ClickableElement(mVar, null, false, z6, str, jVar, function0, null));
        } else {
            modifierC = androidx.compose.ui.c.c(Modifier.INSTANCE, null, new c(e1Var, z6, str, jVar, function0), 1, null);
        }
        return modifier.then(modifierC);
    }

    public static /* synthetic */ Modifier f(Modifier modifier, e0.m mVar, e1 e1Var, boolean z6, String str, p004d3.j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        return e(modifier, mVar, e1Var, z6, (i6 & 8) != 0 ? null : str, (i6 & 16) != 0 ? null : jVar, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ Modifier g(Modifier modifier, boolean z6, String str, p004d3.j jVar, Function0 function0) {
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new d(z6, str, jVar, function0) : androidx.compose.ui.platform.w1.a(), new a(z6, str, jVar, function0));
    }

    public static /* synthetic */ Modifier h(Modifier modifier, boolean z6, String str, p004d3.j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        if ((i6 & 4) != 0) {
            jVar = null;
        }
        return g(modifier, z6, str, jVar, function0);
    }

    public static final Modifier i(Modifier modifier, boolean z6, String str, p004d3.j jVar, e0.m mVar, Function0<Unit> function0) {
        if (j0.isNonComposedClickableEnabled) {
            return modifier.then(new ClickableElement(mVar, null, true, z6, str, jVar, function0, null));
        }
        return androidx.compose.ui.c.b(modifier, androidx.compose.ui.platform.w1.b() ? new e(z6, str, jVar, mVar, function0) : androidx.compose.ui.platform.w1.a(), new b(mVar, z6, str, jVar, function0));
    }

    public static /* synthetic */ Modifier j(Modifier modifier, boolean z6, String str, p004d3.j jVar, e0.m mVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = true;
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        if ((i6 & 4) != 0) {
            jVar = null;
        }
        return i(modifier, z6, str, jVar, (i6 & 8) != 0 ? null : mVar, function0);
    }

    public static final Modifier k(Modifier modifier, e0.m mVar, e1 e1Var, boolean z6, String str, p004d3.j jVar, String str2, Function0<Unit> function0, Function0<Unit> function1, boolean z7, Function0<Unit> function2) {
        Modifier modifierC;
        if (e1Var instanceof k1) {
            modifierC = new CombinedClickableElement(mVar, (k1) e1Var, false, z6, str, jVar, function2, str2, function0, function1, z7, null);
        } else if (e1Var == null) {
            modifierC = new CombinedClickableElement(mVar, null, false, z6, str, jVar, function2, str2, function0, function1, z7, null);
        } else if (mVar != null) {
            modifierC = h1.d(Modifier.INSTANCE, mVar, e1Var).then(new CombinedClickableElement(mVar, null, false, z6, str, jVar, function2, str2, function0, function1, z7, null));
        } else {
            modifierC = androidx.compose.ui.c.c(Modifier.INSTANCE, null, new f(e1Var, z6, str, jVar, function2, str2, function0, function1, z7), 1, null);
        }
        return modifier.then(modifierC);
    }

    public static /* synthetic */ Modifier l(Modifier modifier, e0.m mVar, e1 e1Var, boolean z6, String str, p004d3.j jVar, String str2, Function0 function0, Function0 function1, boolean z7, Function0 function2, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = true;
        }
        if ((i6 & 8) != 0) {
            str = null;
        }
        if ((i6 & 16) != 0) {
            jVar = null;
        }
        if ((i6 & 32) != 0) {
            str2 = null;
        }
        if ((i6 & 64) != 0) {
            function0 = null;
        }
        if ((i6 & 128) != 0) {
            function1 = null;
        }
        if ((i6 & 256) != 0) {
            z7 = true;
        }
        return k(modifier, mVar, e1Var, z6, str, jVar, str2, function0, function1, z7, function2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final boolean m(w2.k2 k2Var) throws KotlinNothingValueException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        w2.l2.c(k2Var, p002c0.q1.INSTANCE, new Function1() { // from class: androidx.compose.foundation.y
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z.n(booleanRef, (w2.k2) obj));
            }
        });
        return booleanRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final boolean n(Ref.BooleanRef booleanRef, w2.k2 k2Var) {
        boolean z6;
        if (booleanRef.element) {
            z6 = true;
        } else {
            Intrinsics.checkNotNull(k2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
            if (((p002c0.q1) k2Var).getEnabled()) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        booleanRef.element = z6;
        return !z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(KeyEvent keyEvent) {
        return o2.c.e(o2.d.b(keyEvent), o2.c.INSTANCE.b()) && p(keyEvent);
    }

    private static final boolean p(KeyEvent keyEvent) {
        long jA = o2.d.a(keyEvent);
        o2.a.Companion companion = o2.a.INSTANCE;
        return o2.a.q(jA, companion.b()) || o2.a.q(jA, companion.g()) || o2.a.q(jA, companion.k()) || o2.a.q(jA, companion.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(KeyEvent keyEvent) {
        return o2.c.e(o2.d.b(keyEvent), o2.c.INSTANCE.a()) && p(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(e1 e1Var) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + e1Var;
    }
}
