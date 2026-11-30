package com.disney.hkdlfulfillment.view.myexperience;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.core.view.e1;
import androidx.navigation.c0;
import androidx.navigation.c2;
import androidx.navigation.f0;
import androidx.navigation.m2;
import androidx.navigation.q1;
import androidx.navigation.v1;
import androidx.navigation.y1;
import bp.k;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity;
import com.disney.wdpro.commons.d;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.androidx.navigation.NavigationController;
import d.n;
import java.util.List;
import k1.l3;
import k1.o1;
import k1.q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import p4.e;
import pl.g0;
import q8.s;
import q8.s0;
import q8.t;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/hkdlfulfillment/view/myexperience/MyExperienceActivity;", "Lcom/disney/wdpro/commons/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", C4Constants.LogDomain.DEFAULT, "onCreate", "(Landroid/os/Bundle;)V", "a", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMyExperienceActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyExperienceActivity.kt\ncom/disney/hkdlfulfillment/view/myexperience/MyExperienceActivity\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,101:1\n1282#2,6:102\n1282#2,6:108\n1282#2,6:114\n*S KotlinDebug\n*F\n+ 1 MyExperienceActivity.kt\ncom/disney/hkdlfulfillment/view/myexperience/MyExperienceActivity\n*L\n70#1:102,6\n90#1:108,6\n91#1:114,6\n*E\n"})
public final class MyExperienceActivity extends d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int b = 8;

    /* JADX INFO: renamed from: com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlfulfillment/view/myexperience/MyExperienceActivity$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Landroid/content/Context;", "context", C4Constants.LogDomain.DEFAULT, "tnxId", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;", "SCREEN_NAME_LISTING", "Ljava/lang/String;", "SCREEN_NAME_DETAIL", "ARGUMENT_KEY_TXN_ID", "ARGUMENT_KEY_ENTRY_POINT", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String tnxId, String entryPoint) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MyExperienceActivity.class);
            intent.putExtras(e.a(new Pair[]{new Pair("transactionId", tnxId)}));
            if (entryPoint != null) {
                intent.putExtra(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, entryPoint);
            }
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity$onCreate$2$2$1", f = "MyExperienceActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @Instrumented
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ String k;
        final /* synthetic */ o1<Boolean> l;
        final /* synthetic */ v1 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, o1<Boolean> o1Var, v1 v1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = str;
            this.l = o1Var;
            this.m = v1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, this.m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.k;
            if (str != null && str.length() != 0 && !((Boolean) this.l.getValue()).booleanValue()) {
                this.l.setValue(Boxing.boxBoolean(true));
                NavigationController.navigate$default(this.m, "SCREEN_NAME_DETAIL/" + this.k, (y1) null, (m2.a) null, 6, (Object) null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y1(final String str, String str2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(273725547, i, -1, "com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity.onCreate.<anonymous> (MyExperienceActivity.kt:68)");
            }
            final v1 v1VarA = t.a(new m2[0], composer, 0);
            boolean zR = composer.R(v1VarA) | composer.changed(str);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: rl.b
                    public final Object invoke(Object obj) {
                        return MyExperienceActivity.Z1(v1VarA, str, (q1) obj);
                    }
                };
                composer.I(objO);
            }
            s0.x(v1VarA, "SCREEN_NAME_LISTING", (Modifier) null, (y1.e) null, (String) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objO, composer, 48, 0, 1020);
            Object objO2 = composer.O();
            Composer.a aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composer.I(objO2);
            }
            o1 o1Var = (o1) objO2;
            boolean zChanged = composer.changed(str2) | composer.R(v1VarA);
            Object objO3 = composer.O();
            if (zChanged || objO3 == aVar.a()) {
                objO3 = new b(str2, o1Var, v1VarA, null);
                composer.I(objO3);
            }
            q0.g(str2, (Function2) objO3, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z1(final v1 v1Var, final String str, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        s.d(q1Var, "SCREEN_NAME_LISTING", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v.c(-894810994, true, new Function4() { // from class: rl.c
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyExperienceActivity.c2(v1Var, (y.b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        s.d(q1Var, "SCREEN_NAME_DETAIL/{ARGUMENT_KEY_TXN_ID}", CollectionsKt.listOf(androidx.navigation.v.a("ARGUMENT_KEY_TXN_ID", new Function1() { // from class: rl.d
            public final Object invoke(Object obj) {
                return MyExperienceActivity.f2((c0) obj);
            }
        })), (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, v.c(1772755717, true, new Function4() { // from class: rl.e
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MyExperienceActivity.g2(v1Var, str, (y.b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 252, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit c2(v1 v1Var, y.b bVar, f0 f0Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-894810994, i, -1, "com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceActivity.kt:71)");
        }
        ql.f0.F(v1Var, null, composer, 0, 2);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f2(c0 c0Var) {
        Intrinsics.checkNotNullParameter(c0Var, "$this$navArgument");
        c0Var.d(c2.q);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g2(v1 v1Var, String str, y.b bVar, f0 f0Var, Composer composer, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1772755717, i, -1, "com.disney.hkdlfulfillment.view.myexperience.MyExperienceActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MyExperienceActivity.kt:80)");
        }
        Bundle bundleB = f0Var.b();
        g0.E(v1Var, bundleB != null ? bundleB.getString("ARGUMENT_KEY_TXN_ID") : null, str, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        final String stringExtra = intent != null ? intent.getStringExtra("transactionId") : null;
        Intent intent2 = getIntent();
        final String stringExtra2 = intent2 != null ? intent2.getStringExtra(VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT) : null;
        k.e(this, false, 1, (Object) null);
        try {
            Result.Companion companion = Result.Companion;
            e1.c(getWindow(), false);
            getWindow().setNavigationBarColor((getResources().getConfiguration().uiMode & 48) == 32 ? -16777216 : -1);
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        n.b(this, (k1.t) null, v.c(273725547, true, new Function2() { // from class: rl.a
            public final Object invoke(Object obj, Object obj2) {
                return MyExperienceActivity.Y1(stringExtra2, stringExtra, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }
}
