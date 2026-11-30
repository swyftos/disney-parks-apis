package androidx.compose.foundation;

import android.view.KeyEvent;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aM\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aU\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u008f\u0001\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\b\u0002\u0010\u0017\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001b\u001a\u00020\u0001*\u00020\u001aH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\"\u0018\u0010\"\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\"\u0018\u0010$\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!\"\u0018\u0010&\u001a\u00020\u0001*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010!¨\u0006'"}, d2 = {"Landroidx/compose/ui/e;", "", "enabled", "", "onClickLabel", "Lg3/j;", "role", "Lkotlin/Function0;", "", "onClick", "g", "(Landroidx/compose/ui/e;ZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Lf0/m;", "interactionSource", "i", "(Landroidx/compose/ui/e;ZLjava/lang/String;Lg3/j;Lf0/m;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Landroidx/compose/foundation/e1;", "indication", "e", "(Landroidx/compose/ui/e;Lf0/m;Landroidx/compose/foundation/e1;ZLjava/lang/String;Lg3/j;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "onLongClickLabel", "onLongClick", "onDoubleClick", "hapticFeedbackEnabled", "k", "(Landroidx/compose/ui/e;Lf0/m;Landroidx/compose/foundation/e1;ZLjava/lang/String;Lg3/j;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/e;", "Lz2/k2;", "m", "(Lz2/k2;)Z", "r", "(Landroidx/compose/foundation/e1;)Ljava/lang/String;", "Lr2/b;", "q", "(Landroid/view/KeyEvent;)Z", "isPress", "o", "isClick", "p", "isEnter", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1799:1\n692#1,17:1802\n692#1,17:1822\n692#1,17:1839\n110#2:1800\n110#2:1801\n110#2:1819\n110#2:1820\n110#2:1821\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n303#1:1802,17\n632#1:1822,17\n663#1:1839,17\n130#1:1800\n221#1:1801\n371#1:1819\n484#1:1820\n535#1:1821\n*E\n"})
public final class z {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1799:1\n75#2:1800\n1282#3,6:1801\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$2\n*L\n138#1:1800\n147#1:1801,6\n*E\n"})
    static final class a implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f4504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4507d;

        a(boolean z5, String str, p002g3.j jVar, Function0<Unit> function0) {
            this.f4504a = z5;
            this.f4505b = str;
            this.f4506c = jVar;
            this.f4507d = function0;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            f0.m mVar2;
            mVar.s(-756081143);
            if (p008n1.w.P()) {
                p008n1.w.Y(-756081143, i6, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:137)");
            }
            e1 e1Var = (e1) mVar.l(h1.c());
            if (e1Var instanceof k1) {
                mVar.s(-1604682242);
                mVar.q();
                mVar2 = null;
            } else {
                mVar.s(-1604549624);
                Object objN = mVar.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = f0.l.a();
                    mVar.G(objN);
                }
                mVar2 = (f0.m) objN;
                mVar.q();
            }
            androidx.compose.ui.e eVarE = z.e(androidx.compose.ui.e.INSTANCE, mVar2, e1Var, this.f4504a, this.f4505b, this.f4506c, this.f4507d);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVarE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$4\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,1799:1\n75#2:1800\n1282#3,6:1801\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickable$4\n*L\n230#1:1800\n240#1:1801,6\n*E\n"})
    static final class b implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0.m f4508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Unit> f4512e;

        b(f0.m mVar, boolean z5, String str, p002g3.j jVar, Function0<Unit> function0) {
            this.f4508a = mVar;
            this.f4509b = z5;
            this.f4510c = str;
            this.f4511d = jVar;
            this.f4512e = function0;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-691633986);
            if (p008n1.w.P()) {
                p008n1.w.Y(-691633986, i6, -1, "androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:229)");
            }
            e1 e1Var = (e1) mVar.l(h1.c());
            f0.m mVar2 = this.f4508a;
            if (mVar2 == null) {
                if (e1Var instanceof k1) {
                    mVar.s(-1509763983);
                    mVar.q();
                    mVar2 = null;
                } else {
                    mVar.s(-1509607061);
                    Object objN = mVar.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = f0.l.a();
                        mVar.G(objN);
                    }
                    mVar2 = (f0.m) objN;
                    mVar.q();
                }
            }
            androidx.compose.ui.e eVarE = z.e(androidx.compose.ui.e.INSTANCE, mVar2, e1Var, this.f4509b, this.f4510c, this.f4511d, this.f4512e);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVarE;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n307#3,9:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class c implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4517e;

        public c(e1 e1Var, boolean z5, String str, p002g3.j jVar, Function0 function0) {
            this.f4513a = e1Var;
            this.f4514b = z5;
            this.f4515c = str;
            this.f4516d = jVar;
            this.f4517e = function0;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-1525724089);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = f0.l.a();
                mVar.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            androidx.compose.ui.e eVarThen = h1.d(androidx.compose.ui.e.INSTANCE, mVar2, this.f4513a).then(new ClickableElement(mVar2, null, false, this.f4514b, this.f4515c, this.f4516d, this.f4517e, null));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVarThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,110:1\n131#2,6:111\n*E\n"})
    public static final class d extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4518l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f4519p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4520q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function0 f4521r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z5, String str, p002g3.j jVar, Function0 function0) {
            super(1);
            this.f4518l = z5;
            this.f4519p = str;
            this.f4520q = jVar;
            this.f4521r = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("clickable");
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4518l));
            y1Var.getProperties().a("onClickLabel", this.f4519p);
            y1Var.getProperties().a("role", this.f4520q);
            y1Var.getProperties().a("onClick", this.f4521r);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/y1;", "", "invoke", "(Landroidx/compose/ui/platform/y1;)V", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,110:1\n222#2,7:111\n*E\n"})
    public static final class e extends Lambda implements Function1<androidx.compose.ui.platform.y1, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f4522l;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f4523p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4524q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ f0.m f4525r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Function0 f4526s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z5, String str, p002g3.j jVar, f0.m mVar, Function0 function0) {
            super(1);
            this.f4522l = z5;
            this.f4523p = str;
            this.f4524q = jVar;
            this.f4525r = mVar;
            this.f4526s = function0;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.platform.y1) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
            y1Var.d("clickable");
            y1Var.getProperties().a("enabled", Boolean.valueOf(this.f4522l));
            y1Var.getProperties().a("onClickLabel", this.f4523p);
            y1Var.getProperties().a("role", this.f4524q);
            y1Var.getProperties().a("interactionSource", this.f4525r);
            y1Var.getProperties().a("onClick", this.f4526s);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,1799:1\n1282#2,6:1800\n636#3,13:1806\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n709#1:1800,6\n*E\n"})
    public static final class f implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e1 f4527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4528b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4529c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ p002g3.j f4530d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0 f4531e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ String f4532f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function0 f4533g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ Function0 f4534h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ boolean f4535i;

        public f(e1 e1Var, boolean z5, String str, p002g3.j jVar, Function0 function0, String str2, Function0 function1, Function0 function2, boolean z6) {
            this.f4527a = e1Var;
            this.f4528b = z5;
            this.f4529c = str;
            this.f4530d = jVar;
            this.f4531e = function0;
            this.f4532f = str2;
            this.f4533g = function1;
            this.f4534h = function2;
            this.f4535i = z6;
        }

        public final androidx.compose.ui.e a(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(-1525724089);
            if (p008n1.w.P()) {
                p008n1.w.Y(-1525724089, i6, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:708)");
            }
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = f0.l.a();
                mVar.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            androidx.compose.ui.e eVarThen = h1.d(androidx.compose.ui.e.INSTANCE, mVar2, this.f4527a).then(new CombinedClickableElement(mVar2, null, false, this.f4528b, this.f4529c, this.f4530d, this.f4531e, this.f4532f, this.f4533g, this.f4534h, this.f4535i, null));
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVarThen;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return a((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @NotNull
    public static final androidx.compose.ui.e e(@NotNull androidx.compose.ui.e eVar, @Nullable f0.m mVar, @Nullable e1 e1Var, boolean z5, @Nullable String str, @Nullable p002g3.j jVar, @NotNull Function0<Unit> function0) {
        androidx.compose.ui.e eVarC;
        if (e1Var instanceof k1) {
            eVarC = new ClickableElement(mVar, (k1) e1Var, false, z5, str, jVar, function0, null);
        } else if (e1Var == null) {
            eVarC = new ClickableElement(mVar, null, false, z5, str, jVar, function0, null);
        } else if (mVar != null) {
            eVarC = h1.d(androidx.compose.ui.e.INSTANCE, mVar, e1Var).then(new ClickableElement(mVar, null, false, z5, str, jVar, function0, null));
        } else {
            eVarC = androidx.compose.ui.c.c(androidx.compose.ui.e.INSTANCE, null, new c(e1Var, z5, str, jVar, function0), 1, null);
        }
        return eVar.then(eVarC);
    }

    public static /* synthetic */ androidx.compose.ui.e f(androidx.compose.ui.e eVar, f0.m mVar, e1 e1Var, boolean z5, String str, p002g3.j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
        }
        return e(eVar, mVar, e1Var, z5, (i6 & 8) != 0 ? null : str, (i6 & 16) != 0 ? null : jVar, function0);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Replaced with new overload that only supports IndicationNodeFactory instances inside LocalIndication, and does not use composed")
    public static final /* synthetic */ androidx.compose.ui.e g(androidx.compose.ui.e eVar, boolean z5, String str, p002g3.j jVar, Function0 function0) {
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new d(z5, str, jVar, function0) : androidx.compose.ui.platform.w1.a(), new a(z5, str, jVar, function0));
    }

    public static /* synthetic */ androidx.compose.ui.e h(androidx.compose.ui.e eVar, boolean z5, String str, p002g3.j jVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        if ((i6 & 4) != 0) {
            jVar = null;
        }
        return g(eVar, z5, str, jVar, function0);
    }

    @NotNull
    public static final androidx.compose.ui.e i(@NotNull androidx.compose.ui.e eVar, boolean z5, @Nullable String str, @Nullable p002g3.j jVar, @Nullable f0.m mVar, @NotNull Function0<Unit> function0) {
        if (j0.isNonComposedClickableEnabled) {
            return eVar.then(new ClickableElement(mVar, null, true, z5, str, jVar, function0, null));
        }
        return androidx.compose.ui.c.b(eVar, androidx.compose.ui.platform.w1.b() ? new e(z5, str, jVar, mVar, function0) : androidx.compose.ui.platform.w1.a(), new b(mVar, z5, str, jVar, function0));
    }

    public static /* synthetic */ androidx.compose.ui.e j(androidx.compose.ui.e eVar, boolean z5, String str, p002g3.j jVar, f0.m mVar, Function0 function0, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = true;
        }
        if ((i6 & 2) != 0) {
            str = null;
        }
        if ((i6 & 4) != 0) {
            jVar = null;
        }
        return i(eVar, z5, str, jVar, (i6 & 8) != 0 ? null : mVar, function0);
    }

    @NotNull
    public static final androidx.compose.ui.e k(@NotNull androidx.compose.ui.e eVar, @Nullable f0.m mVar, @Nullable e1 e1Var, boolean z5, @Nullable String str, @Nullable p002g3.j jVar, @Nullable String str2, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, boolean z6, @NotNull Function0<Unit> function2) {
        androidx.compose.ui.e eVarC;
        if (e1Var instanceof k1) {
            eVarC = new CombinedClickableElement(mVar, (k1) e1Var, false, z5, str, jVar, function2, str2, function0, function1, z6, null);
        } else if (e1Var == null) {
            eVarC = new CombinedClickableElement(mVar, null, false, z5, str, jVar, function2, str2, function0, function1, z6, null);
        } else if (mVar != null) {
            eVarC = h1.d(androidx.compose.ui.e.INSTANCE, mVar, e1Var).then(new CombinedClickableElement(mVar, null, false, z5, str, jVar, function2, str2, function0, function1, z6, null));
        } else {
            eVarC = androidx.compose.ui.c.c(androidx.compose.ui.e.INSTANCE, null, new f(e1Var, z5, str, jVar, function2, str2, function0, function1, z6), 1, null);
        }
        return eVar.then(eVarC);
    }

    public static /* synthetic */ androidx.compose.ui.e l(androidx.compose.ui.e eVar, f0.m mVar, e1 e1Var, boolean z5, String str, p002g3.j jVar, String str2, Function0 function0, Function0 function1, boolean z6, Function0 function2, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z5 = true;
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
            z6 = true;
        }
        return k(eVar, mVar, e1Var, z5, str, jVar, str2, function0, function1, z6, function2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final boolean m(@NotNull z2.k2 k2Var) throws KotlinNothingValueException {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        z2.l2.c(k2Var, p001d0.r1.INSTANCE, new Function1() { // from class: androidx.compose.foundation.y
            public final Object invoke(Object obj) {
                return Boolean.valueOf(z.n(booleanRef, (z2.k2) obj));
            }
        });
        return booleanRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final boolean n(Ref.BooleanRef booleanRef, z2.k2 k2Var) {
        boolean z5;
        if (booleanRef.element) {
            z5 = true;
        } else {
            Intrinsics.checkNotNull(k2Var, "null cannot be cast to non-null type androidx.compose.foundation.gestures.ScrollableContainerNode");
            if (((p001d0.r1) k2Var).getEnabled()) {
                z5 = true;
            } else {
                z5 = false;
            }
        }
        booleanRef.element = z5;
        return !z5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(KeyEvent keyEvent) {
        return r2.c.e(r2.d.b(keyEvent), r2.c.INSTANCE.b()) && p(keyEvent);
    }

    private static final boolean p(KeyEvent keyEvent) {
        long jA = r2.d.a(keyEvent);
        r2.a.Companion companion = r2.a.INSTANCE;
        return r2.a.s(jA, companion.b()) || r2.a.s(jA, companion.g()) || r2.a.s(jA, companion.m()) || r2.a.s(jA, companion.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q(KeyEvent keyEvent) {
        return r2.c.e(r2.d.b(keyEvent), r2.c.INSTANCE.a()) && p(keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String r(e1 e1Var) {
        return "clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. You can also use ComposeFoundationFlags.isNonComposedClickableEnabled to temporarily opt-out; note that this flag will be removed in a future release and is only intended to be a temporary migration aid. The Indication instance provided here was: " + e1Var;
    }
}
