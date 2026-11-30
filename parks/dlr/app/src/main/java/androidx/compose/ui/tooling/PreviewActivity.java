package androidx.compose.ui.tooling;

import android.content.Intent;
import android.os.Bundle;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.e;
import androidx.p000activity.s;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.C0301n3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o6;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.e4;
import p008n1.h;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.z1;
import p008n1.z4;
import v1.v;
import v3.d;
import x2.d0;
import z2.g;
import zm0.n;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/tooling/PreviewActivity;", "Landroidx/activity/s;", "<init>", "()V", "", "composableFqn", "", "T", "(Ljava/lang/String;)V", "className", "methodName", "parameterProvider", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "a", "Ljava/lang/String;", "TAG", "ui-tooling"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
public final class PreviewActivity extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String TAG = "PreviewActivity";

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6104a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6105b;

        a(String str, String str2) {
            this.f6104a = str;
            this.f6105b = str2;
        }

        public final void a(m mVar, int i6) throws Exception {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-840626948, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setComposableContent.<anonymous> (PreviewActivity.android.kt:74)");
            }
            v3.a.f22554a.g(this.f6104a, this.f6105b, mVar, new Object[0]);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,139:1\n1282#2,6:140\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1\n*L\n104#1:140,6\n*E\n"})
    static final class b implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f6106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f6108c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,139:1\n1282#2,6:140\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$1\n*L\n120#1:140,6\n*E\n"})
        static final class a implements Function2<m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Object[] f6109a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ z1 f6110b;

            a(Object[] objArr, z1 z1Var) {
                this.f6109a = objArr;
                this.f6110b = z1Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit c(z1 z1Var, Object[] objArr) {
                z1Var.f((z1Var.c() + 1) % objArr.length);
                return Unit.INSTANCE;
            }

            public final void b(m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(958604965, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:117)");
                }
                Function2<m, Integer, Unit> function2A = v3.b.f22555a.a();
                boolean zP = mVar.P(this.f6109a);
                final z1 z1Var = this.f6110b;
                final Object[] objArr = this.f6109a;
                Object objN = mVar.N();
                if (zP || objN == m.INSTANCE.a()) {
                    objN = new Function0() { // from class: androidx.compose.ui.tooling.a
                        public final Object invoke() {
                            return PreviewActivity.b.a.c(z1Var, objArr);
                        }
                    };
                    mVar.G(objN);
                }
                C0301n3.d(function2A, (Function0) objN, null, null, null, null, 0L, 0L, null, mVar, 6, 508);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                b((m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: androidx.compose.ui.tooling.PreviewActivity$b$b, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nPreviewActivity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$2\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,139:1\n70#2:140\n67#2,9:141\n77#2:180\n80#3,6:150\n87#3,3:165\n90#3,2:174\n94#3:179\n391#4,9:156\n400#4,3:176\n4360#5,6:168\n*S KotlinDebug\n*F\n+ 1 PreviewActivity.android.kt\nandroidx/compose/ui/tooling/PreviewActivity$setParameterizedContent$1$2\n*L\n108#1:140\n108#1:141,9\n108#1:180\n108#1:150,6\n108#1:165,3\n108#1:174,2\n108#1:179\n108#1:156,9\n108#1:176,3\n108#1:168,6\n*E\n"})
        static final class C0072b implements Function3<s2, m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f6111a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f6112b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Object[] f6113c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ z1 f6114d;

            C0072b(String str, String str2, Object[] objArr, z1 z1Var) {
                this.f6111a = str;
                this.f6112b = str2;
                this.f6113c = objArr;
                this.f6114d = z1Var;
            }

            public final void a(s2 s2Var, m mVar, int i6) throws Exception {
                if ((i6 & 6) == 0) {
                    i6 |= mVar.changed(s2Var) ? 4 : 2;
                }
                if (!mVar.e((i6 & 19) != 18, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(57310875, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous>.<anonymous> (PreviewActivity.android.kt:107)");
                }
                e eVarL = p2.l(e.INSTANCE, s2Var);
                String str = this.f6111a;
                String str2 = this.f6112b;
                Object[] objArr = this.f6113c;
                z1 z1Var = this.f6114d;
                d0 d0VarI = q.i(b2.e.INSTANCE.o(), false);
                int iHashCode = Long.hashCode(h.b(mVar, 0));
                i0 i0VarF = mVar.f();
                e eVarE = androidx.compose.ui.c.e(mVar, eVarL);
                g.Companion companion = g.INSTANCE;
                Function0<g> function0A = companion.a();
                if (mVar.B() == null) {
                    h.d();
                }
                mVar.k();
                if (mVar.getInserting()) {
                    mVar.T(function0A);
                } else {
                    mVar.g();
                }
                m mVarA = z4.a(mVar);
                z4.b(mVarA, d0VarI, companion.e());
                z4.b(mVarA, i0VarF, companion.g());
                Function2<g, Integer, Unit> function2B = companion.b();
                if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                v3.a.f22554a.g(str, str2, mVar, objArr[z1Var.c()]);
                mVar.i();
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws Exception {
                a((s2) obj, (m) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        b(Object[] objArr, String str, String str2) {
            this.f6106a = objArr;
            this.f6107b = str;
            this.f6108c = str2;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-861939235, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:103)");
            }
            Object objN = mVar.N();
            if (objN == m.INSTANCE.a()) {
                objN = e4.a(0);
                mVar.G(objN);
            }
            z1 z1Var = (z1) objN;
            o6.h(null, null, null, null, null, v.e(958604965, true, new a(this.f6106a, z1Var), mVar, 54), 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, v.e(57310875, true, new C0072b(this.f6107b, this.f6108c, this.f6106a, z1Var), mVar, 54), mVar, 196608, 12582912, 131039);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6116b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object[] f6117c;

        c(String str, String str2, Object[] objArr) {
            this.f6115a = str;
            this.f6116b = str2;
            this.f6117c = objArr;
        }

        public final void a(m mVar, int i6) throws Exception {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1901447514, i6, -1, "androidx.compose.ui.tooling.PreviewActivity.setParameterizedContent.<anonymous> (PreviewActivity.android.kt:128)");
            }
            v3.a aVar = v3.a.f22554a;
            String str = this.f6115a;
            String str2 = this.f6116b;
            Object[] objArr = this.f6117c;
            aVar.g(str, str2, mVar, Arrays.copyOf(objArr, objArr.length));
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Exception {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    private final void T(String composableFqn) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        String strSubstringBeforeLast$default = StringsKt.substringBeforeLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(composableFqn, '.', (String) null, 2, (Object) null);
        String stringExtra = getIntent().getStringExtra("parameterProviderClassName");
        if (stringExtra != null) {
            U(strSubstringBeforeLast$default, strSubstringAfterLast$default, stringExtra);
        } else {
            n.b(this, null, v.c(-840626948, true, new a(strSubstringBeforeLast$default, strSubstringAfterLast$default)), 1, null);
        }
    }

    private final void U(String className, String methodName, String parameterProvider) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object[] objArrB = d.b(d.a(parameterProvider), getIntent().getIntExtra("parameterProviderIndex", -1));
        if (objArrB.length > 1) {
            n.b(this, null, v.c(-861939235, true, new b(objArrB, className, methodName)), 1, null);
        } else {
            n.b(this, null, v.c(-1901447514, true, new c(className, methodName, objArrB)), 1, null);
        }
    }

    @Override // androidx.p000activity.s, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) throws IllegalAccessException, InstantiationException, InvocationTargetException {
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
        T(stringExtra);
    }
}
