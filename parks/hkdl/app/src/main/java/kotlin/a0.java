package kotlin;

import android.os.Bundle;
import androidx.compose.animation.d;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.t2;
import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import androidx.navigation.f0;
import androidx.navigation.k1;
import androidx.navigation.n0;
import androidx.navigation.q1;
import androidx.navigation.v1;
import com.salesforce.android.smi.ui.internal.screens.chatfeed.u;
import com.salesforce.android.smi.ui.internal.screens.chatfeed.z;
import com.salesforce.android.smi.ui.navigation.SMIDestination;
import com.twobigears.audio360.AudioEngine;
import ik0.n;
import java.util.Map;
import k1.d3;
import k1.k2;
import kk0.p;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import ok0.e0;
import q8.s;
import q8.s0;
import s1.v;
import y.b;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Llj0/l;", "globalState", "Lcom/salesforce/android/smi/ui/navigation/SMIDestination;", "startDestination", "", "u", "(Llj0/l;Lcom/salesforce/android/smi/ui/navigation/SMIDestination;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 5 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 6 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 7 NavGraphBuilder.kt\nandroidx/navigation/NavGraphBuilderKt__NavGraphBuilderKt\n*L\n1#1,134:1\n75#2:135\n1282#3,6:136\n1282#3,6:157\n1282#3,6:283\n1282#3,6:289\n1282#3,6:295\n1282#3,6:301\n1282#3,6:307\n1282#3,6:313\n1282#3,6:319\n1282#3,6:377\n1282#3,6:383\n1282#3,6:389\n1282#3,6:395\n1282#3,6:401\n7#4,4:142\n68#5:146\n57#5,10:147\n185#6,37:163\n185#6,3:200\n199#6,23:203\n185#6,3:231\n199#6,23:234\n185#6,3:257\n199#6,23:260\n185#6,3:325\n199#6,23:328\n185#6,3:351\n199#6,23:354\n138#7,5:226\n*S KotlinDebug\n*F\n+ 1 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n*L\n29#1:135\n31#1:136,6\n44#1:157,6\n51#1:283,6\n52#1:289,6\n53#1:295,6\n54#1:301,6\n55#1:307,6\n69#1:313,6\n70#1:319,6\n95#1:377,6\n96#1:383,6\n105#1:389,6\n114#1:395,6\n128#1:401,6\n36#1:142,4\n34#1:146\n34#1:147,10\n45#1:163,37\n60#1:200,3\n60#1:203,23\n109#1:231,3\n109#1:234,23\n120#1:257,3\n120#1:260,23\n79#1:325,3\n79#1:328,23\n101#1:351,3\n101#1:354,23\n76#1:226,5\n*E\n"})
public final class a0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"vj0/a0$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n*L\n1#1,11:1\n37#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ lj0.l b;

        public a(lj0.l lVar) {
            this.b = lVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, t5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, t5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new z(this.b, null, null, null, null, 30, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        b(Object obj) {
            super(0, obj, lj0.l.class, "navigateBack", "navigateBack()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m30invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m30invoke() {
            ((lj0.l) ((CallableReference) this).receiver).l();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        c(Object obj) {
            super(0, obj, lj0.l.class, "navigateToOptions", "navigateToOptions()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m31invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m31invoke() {
            ((lj0.l) ((CallableReference) this).receiver).o();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<p000sk0.a, Unit> {
        d(Object obj) {
            super(1, obj, lj0.l.class, "navigateToPreChat", "navigateToPreChat(Lcom/salesforce/android/smi/ui/navigation/PreChatMode;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(p000sk0.a aVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((lj0.l) ((CallableReference) this).receiver).b(aVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((p000sk0.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
        e(Object obj) {
            super(1, obj, lj0.l.class, "navigateToAttachmentViewer", "navigateToAttachmentViewer(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            ((lj0.l) ((CallableReference) this).receiver).m(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        f(Object obj) {
            super(1, obj, lj0.l.class, "navigateToForm", "navigateToForm(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            ((lj0.l) ((CallableReference) this).receiver).n(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
        g(Object obj) {
            super(1, obj, lj0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            ((lj0.l) ((CallableReference) this).receiver).a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, lj0.l.class, "navigateBack", "navigateBack()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m32invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m32invoke() {
            ((lj0.l) ((CallableReference) this).receiver).l();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class i extends AdaptedFunctionReference implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, lj0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public final void a() {
            sk0.e.a.a((lj0.l) ((AdaptedFunctionReference) this).receiver, null, 1, null);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function1<String, Unit> {
        j(Object obj) {
            super(1, obj, lj0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            ((lj0.l) ((CallableReference) this).receiver).a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        k(Object obj) {
            super(0, obj, lj0.l.class, "navigateToTranscriptViewer", "navigateToTranscriptViewer()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m33invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m33invoke() {
            ((lj0.l) ((CallableReference) this).receiver).p();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class l extends FunctionReferenceImpl implements Function0<Unit> {
        l(Object obj) {
            super(0, obj, lj0.l.class, "navigateToOptions", "navigateToOptions()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m34invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m34invoke() {
            ((lj0.l) ((CallableReference) this).receiver).o();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class m extends FunctionReferenceImpl implements Function1<String, Unit> {
        m(Object obj) {
            super(1, obj, lj0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public final void a(String str) {
            ((lj0.l) ((CallableReference) this).receiver).a(str);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((String) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j A(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(t2 t2Var, lj0.l lVar, z zVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(2098348199, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:63)");
        }
        if (t2Var != null) {
            t2Var.hide();
        }
        p000sk0.a.Companion companion = p000sk0.a.INSTANCE;
        Bundle bundleB = f0Var.b();
        p000sk0.a aVarA = companion.a(bundleB != null ? bundleB.getString("mode") : null);
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new h(lVar);
            composer.I(objO);
        }
        Function0 function0 = (KFunction) objO;
        boolean zR2 = composer.R(lVar);
        Object objO2 = composer.O();
        if (zR2 || objO2 == Composer.a.a()) {
            objO2 = new i(lVar);
            composer.I(objO2);
        }
        p.g(lVar, function0, (Function0) objO2, aVarA, zVar, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(final int i2, final lj0.l lVar, final z zVar, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$navigation");
        Function1 function1 = new Function1() { // from class: vj0.g
            public final Object invoke(Object obj) {
                return a0.D(i2, (d) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: vj0.r
            public final Object invoke(Object obj) {
                return a0.E(i2, (d) obj);
            }
        };
        s1.b bVarC = v.c(640920569, true, new Function4() { // from class: vj0.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.F(lVar, zVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.a.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function1, function2, function1, function2, (Function1) null, bVarC);
        Function1 function3 = new Function1() { // from class: vj0.t
            public final Object invoke(Object obj) {
                return a0.G(i2, (d) obj);
            }
        };
        Function1 function4 = new Function1() { // from class: vj0.u
            public final Object invoke(Object obj) {
                return a0.H(i2, (d) obj);
            }
        };
        s1.b bVarC2 = v.c(327843362, true, new Function4() { // from class: vj0.v
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.I(lVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.C0007b.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function3, function4, function3, function4, (Function1) null, bVarC2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h D(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        if (((f0) dVar.d()).d().o() == SMIDestination.b.C0007b.INSTANCE.hashCode()) {
            return null;
        }
        return mj0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j E(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        if (((f0) dVar.c()).d().o() == SMIDestination.b.C0007b.INSTANCE.hashCode()) {
            return null;
        }
        return mj0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(lj0.l lVar, z zVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(640920569, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:92)");
        }
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new j(lVar);
            composer.I(objO);
        }
        Function1 function1 = (KFunction) objO;
        boolean zR2 = composer.R(lVar);
        Object objO2 = composer.O();
        if (zR2 || objO2 == Composer.a.a()) {
            objO2 = new k(lVar);
            composer.I(objO2);
        }
        n.m(lVar, function1, (KFunction) objO2, zVar, null, composer, 0, 16);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h G(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j H(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(lj0.l lVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(327843362, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:104)");
        }
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new l(lVar);
            composer.I(objO);
        }
        e0.x(lVar, (KFunction) objO, null, composer, 0, 4);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h J(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j K(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(lj0.l lVar, z zVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1861730374, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:112)");
        }
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new m(lVar);
            composer.I(objO);
        }
        p002wj0.Function1.s((KFunction) objO, f0Var, zVar, null, null, composer, i2 & 112, 24);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h M(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j N(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(lj0.l lVar, SMIDestination sMIDestination, int i2, int i3, Composer composer, int i4) {
        u(lVar, sMIDestination, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    public static final void u(final lj0.l lVar, SMIDestination sMIDestination, Composer composer, final int i2, final int i3) {
        int i4;
        Composer composer2;
        int i5;
        final SMIDestination chatFeed = sMIDestination;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        Composer composerD = composer.D(326473439);
        if ((i2 & 6) == 0) {
            i4 = (composerD.R(lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) != 0) {
                i5 = 16;
            } else {
                if ((i2 & 64) == 0 ? composerD.changed(chatFeed) : composerD.R(chatFeed)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            i4 |= i5;
        }
        if (composerD.g((i4 & 19) != 18, i4 & 1)) {
            composerD.S();
            if ((i2 & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                chatFeed = new SMIDestination.ChatFeed((String) null, 1, (DefaultConstructorMarker) null);
                i4 &= -113;
            }
            int i6 = i4;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(326473439, i6, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost (NavigationHost.kt:25)");
            }
            v1 navController = lVar.getNavController();
            final int animationDuration = lVar.getAnimationDuration();
            final t2 t2Var = (t2) composerD.p(g1.p());
            boolean zChanged = composerD.changed(t2Var);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new n0.c() { // from class: vj0.w
                    public final void onDestinationChanged(n0 n0Var, k1 k1Var, Bundle bundle) {
                        a0.v(t2Var, n0Var, k1Var, bundle);
                    }
                };
                composerD.I(objO);
            }
            navController.i((n0.c) objO);
            a aVar = new a(lVar);
            androidx.lifecycle.s sVarC = u5.b.a.c(composerD, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final z zVar = (z) u5.d.c(Reflection.getOrCreateKotlinClass(z.class), sVarC, (String) null, aVar, sVarC instanceof androidx.lifecycle.s ? sVarC.getDefaultViewModelCreationExtras() : t5.a.b.c, composerD, 0, 0);
            boolean zChanged2 = composerD.changed(t2Var) | composerD.R(lVar) | composerD.R(zVar) | composerD.z(animationDuration);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: vj0.x
                    public final Object invoke(Object obj) {
                        return a0.w(t2Var, lVar, zVar, animationDuration, (q1) obj);
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            SMIDestination sMIDestination2 = chatFeed;
            s0.v(navController, sMIDestination2, (Modifier) null, (y1.e) null, (KClass) null, (Map) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objO2, composer2, i6 & 112, 0, 2044);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            chatFeed = sMIDestination2;
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: vj0.y
                public final Object invoke(Object obj, Object obj2) {
                    return a0.O(lVar, chatFeed, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(t2 t2Var, n0 n0Var, k1 k1Var, Bundle bundle) {
        Intrinsics.checkNotNullParameter(n0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(k1Var, "<unused var>");
        if (t2Var != null) {
            t2Var.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(final t2 t2Var, final lj0.l lVar, final z zVar, final int i2, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        s1.b bVarC = v.c(-214899970, true, new Function4() { // from class: vj0.z
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.x(t2Var, lVar, zVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.ChatFeed.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, bVarC);
        Function1 function1 = new Function1() { // from class: vj0.i
            public final Object invoke(Object obj) {
                return a0.y(i2, (d) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: vj0.j
            public final Object invoke(Object obj) {
                return a0.A(i2, (d) obj);
            }
        };
        s1.b bVarC2 = v.c(2098348199, true, new Function4() { // from class: vj0.k
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.B(t2Var, lVar, zVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.PreChat.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function1, function2, function1, function2, (Function1) null, bVarC2);
        SMIDestination.b.a aVar = SMIDestination.b.a.INSTANCE;
        Function1 function3 = new Function1() { // from class: vj0.l
            public final Object invoke(Object obj) {
                return a0.C(i2, lVar, zVar, (q1) obj);
            }
        };
        androidx.navigation.r1.a(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.class), aVar, MapsKt.emptyMap(), function3);
        Function1 function4 = new Function1() { // from class: vj0.m
            public final Object invoke(Object obj) {
                return a0.J(i2, (d) obj);
            }
        };
        Function1 function5 = new Function1() { // from class: vj0.n
            public final Object invoke(Object obj) {
                return a0.K(i2, (d) obj);
            }
        };
        s1.b bVarC3 = v.c(1861730374, true, new Function4() { // from class: vj0.o
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.L(lVar, zVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.AttachmentViewer.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function4, function5, function4, function5, (Function1) null, bVarC3);
        Function1 function6 = new Function1() { // from class: vj0.p
            public final Object invoke(Object obj) {
                return a0.M(i2, (d) obj);
            }
        };
        Function1 function7 = new Function1() { // from class: vj0.q
            public final Object invoke(Object obj) {
                return a0.N(i2, (d) obj);
            }
        };
        s1.b bVarC4 = v.c(1625112549, true, new Function4() { // from class: vj0.h
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.z(t2Var, lVar, zVar, (b) obj, (f0) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        s.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.Form.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function6, function7, function6, function7, (Function1) null, bVarC4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(t2 t2Var, lj0.l lVar, z zVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-214899970, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:45)");
        }
        if (t2Var != null) {
            t2Var.hide();
        }
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new b(lVar);
            composer.I(objO);
        }
        Function0 function0 = (KFunction) objO;
        boolean zR2 = composer.R(lVar);
        Object objO2 = composer.O();
        if (zR2 || objO2 == Composer.a.a()) {
            objO2 = new c(lVar);
            composer.I(objO2);
        }
        Function0 function1 = (KFunction) objO2;
        boolean zR3 = composer.R(lVar);
        Object objO3 = composer.O();
        if (zR3 || objO3 == Composer.a.a()) {
            objO3 = new d(lVar);
            composer.I(objO3);
        }
        Function1 function2 = (KFunction) objO3;
        boolean zR4 = composer.R(lVar);
        Object objO4 = composer.O();
        if (zR4 || objO4 == Composer.a.a()) {
            objO4 = new e(lVar);
            composer.I(objO4);
        }
        Function1 function3 = (KFunction) objO4;
        boolean zR5 = composer.R(lVar);
        Object objO5 = composer.O();
        if (zR5 || objO5 == Composer.a.a()) {
            objO5 = new f(lVar);
            composer.I(objO5);
        }
        u.F(f0Var, lVar, function0, function1, function2, function3, (KFunction) objO5, zVar, null, composer, (i2 >> 3) & 14, AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h y(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return mj0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(t2 t2Var, lj0.l lVar, z zVar, y.b bVar, f0 f0Var, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1625112549, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:123)");
        }
        if (t2Var != null) {
            t2Var.hide();
        }
        boolean zR = composer.R(lVar);
        Object objO = composer.O();
        if (zR || objO == Composer.a.a()) {
            objO = new g(lVar);
            composer.I(objO);
        }
        ln0.j.j(f0Var, (KFunction) objO, zVar, null, null, composer, (i2 >> 3) & 14, 24);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }
}
