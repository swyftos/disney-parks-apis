package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.p000activity.s;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.C0330m2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.s3;
import kotlin.text.StringsKt;
import p003d.n;
import p008k1.c0;
import p008k1.g;
import p008k1.h3;
import p008k1.m1;
import p008k1.q3;
import u2.d0;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Landroidx/activity/s;", "<init>", "()V", "", "composableFqn", "", "J1", "(Ljava/lang/String;)V", "className", "methodName", "parameterProvider", "L1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "TAG", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class PreviewActivity extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String TAG = "PreviewActivity";

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6046b;

        a(String str, String str2) {
            this.f6045a = str;
            this.f6046b = str2;
        }

        public final void a(Composer composer, int i6) throws Exception {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-840626948, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setComposableContent.<anonymous> (PreviewActivity.android.kt:74)");
            }
            s3.a.f21812a.g(this.f6045a, this.f6046b, composer, new Object[0]);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,139:1\n1282#2,6:140\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1\n*L\n104#1:140,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f6047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f6049c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,139:1\n1282#2,6:140\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$1\n*L\n120#1:140,6\n*E\n"})
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object[] f6050a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m1 f6051b;

            a(Object[] objArr, m1 m1Var) {
                this.f6050a = objArr;
                this.f6051b = m1Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit c(m1 m1Var, Object[] objArr) {
                m1Var.g((m1Var.c() + 1) % objArr.length);
                return Unit.INSTANCE;
            }

            public final void b(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(958604965, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:117)");
                }
                Function2<Composer, Integer, Unit> function2A = s3.b.f21813a.a();
                boolean zR = composer.R(this.f6050a);
                final m1 m1Var = this.f6051b;
                final Object[] objArr = this.f6050a;
                Object objO = composer.O();
                if (zR || objO == Composer.INSTANCE.a()) {
                    objO = new Function0() { // from class: androidx.compose.ui.tooling.a
                        public final Object invoke() {
                            return PreviewActivity.b.a.c(m1Var, objArr);
                        }
                    };
                    composer.I(objO);
                }
                C0330m2.d(function2A, (Function0) objO, null, null, null, null, 0L, 0L, null, composer, 6, 508);
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                b((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.PreviewActivity$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,139:1\n70#2:140\n67#2,9:141\n77#2:180\n80#3,6:150\n87#3,3:165\n90#3,2:174\n94#3:179\n391#4,9:156\n400#4,3:176\n4360#5,6:168\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$2\n*L\n108#1:140\n108#1:141,9\n108#1:180\n108#1:150,6\n108#1:165,3\n108#1:174,2\n108#1:179\n108#1:156,9\n108#1:176,3\n108#1:168,6\n*E\n"})
        static final class C0075b implements Function3<r2, Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f6052a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f6053b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object[] f6054c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ m1 f6055d;

            C0075b(String str, String str2, Object[] objArr, m1 m1Var) {
                this.f6052a = str;
                this.f6053b = str2;
                this.f6054c = objArr;
                this.f6055d = m1Var;
            }

            public final void a(r2 r2Var, Composer composer, int i6) throws Exception {
                if ((i6 & 6) == 0) {
                    i6 |= composer.changed(r2Var) ? 4 : 2;
                }
                if (!composer.g((i6 & 19) != 18, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (d.P()) {
                    d.Y(57310875, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:107)");
                }
                Modifier modifierL = o2.l(Modifier.INSTANCE, r2Var);
                String str = this.f6052a;
                String str2 = this.f6053b;
                Object[] objArr = this.f6054c;
                m1 m1Var = this.f6055d;
                d0 d0VarI = p.i(e.INSTANCE.o(), false);
                int iHashCode = Long.hashCode(g.b(composer, 0));
                c0 c0VarI = composer.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer, modifierL);
                w2.g.Companion companion = w2.g.INSTANCE;
                Function0<w2.g> function0A = companion.a();
                if (composer.E() == null) {
                    g.d();
                }
                composer.n();
                if (composer.getInserting()) {
                    composer.V(function0A);
                } else {
                    composer.j();
                }
                Composer composerA = q3.a(composer);
                q3.b(composerA, d0VarI, companion.e());
                q3.b(composerA, c0VarI, companion.g());
                Function2<w2.g, Integer, Unit> function2B = companion.b();
                if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, companion.f());
                v vVar = v.f3649a;
                s3.a.f21812a.g(str, str2, composer, objArr[m1Var.c()]);
                composer.l();
                if (d.P()) {
                    d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
                a((r2) obj, (Composer) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        b(Object[] objArr, String str, String str2) {
            this.f6047a = objArr;
            this.f6048b = str;
            this.f6049c = str2;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-861939235, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:103)");
            }
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = h3.a(0);
                composer.I(objO);
            }
            m1 m1Var = (m1) objO;
            s3.h(null, null, null, null, null, s1.v.e(958604965, true, new a(this.f6047a, m1Var), composer, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, s1.v.e(57310875, true, new C0075b(this.f6048b, this.f6049c, this.f6047a, m1Var), composer, 54), composer, 196608, 12582912, 131039);
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6057b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object[] f6058c;

        c(String str, String str2, Object[] objArr) {
            this.f6056a = str;
            this.f6057b = str2;
            this.f6058c = objArr;
        }

        public final void a(Composer composer, int i6) throws Exception {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (d.P()) {
                d.Y(-1901447514, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:128)");
            }
            s3.a aVar = s3.a.f21812a;
            String str = this.f6056a;
            String str2 = this.f6057b;
            Object[] objArr = this.f6058c;
            aVar.g(str, str2, composer, Arrays.copyOf(objArr, objArr.length));
            if (d.P()) {
                d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private final void J1(String composableFqn) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String stringExtra = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra != null) {
            L1(strSubstringBeforeLast$default, strSubstringAfterLast$default, stringExtra);
        } else {
            n.b(this, null, s1.v.c(-840626948, true, new a(strSubstringBeforeLast$default, strSubstringAfterLast$default)), 1, null);
        }
    }

    private final void L1(String className, String methodName, String parameterProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object[] objArrB = s3.d.b(s3.d.a(parameterProvider), getIntent().getIntExtra("parameterProviderIndex", -1));
        if (objArrB.length > 1) {
            n.b(this, null, s1.v.c(-861939235, true, new b(objArrB, className, methodName)), 1, null);
        } else {
            n.b(this, null, s1.v.c(-1901447514, true, new c(className, methodName, objArrB)), 1, null);
        }
    }

    @Override // androidx.p000activity.s, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String stringExtra;
        super.onCreate(savedInstanceState);
        if ((getApplicationInfo().flags & 2) == 0) {
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("composable")) == null) {
            return;
        }
        J1(stringExtra);
    }
}
