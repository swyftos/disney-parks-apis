package kotlin;

import android.os.Bundle;
import androidx.compose.animation.d;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.v2;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.ui.internal.screens.chatfeed.u;
import com.salesforce.android.smi.ui.internal.screens.chatfeed.z;
import com.salesforce.android.smi.ui.navigation.SMIDestination;
import java.util.Map;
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
import ll0.n;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import nl0.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rl0.e0;
import u8.f0;
import u8.k1;
import u8.n0;
import u8.q1;
import u8.v1;
import v1.v;
import w8.t;
import w8.t0;
import z.b;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lok0/l;", "globalState", "Lcom/salesforce/android/smi/ui/navigation/SMIDestination;", "startDestination", "", "u", "(Lok0/l;Lcom/salesforce/android/smi/ui/navigation/SMIDestination;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationHost.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 5 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 6 NavGraphBuilder.kt\nandroidx/navigation/compose/NavGraphBuilderKt\n+ 7 NavGraphBuilder.kt\nandroidx/navigation/NavGraphBuilderKt__NavGraphBuilderKt\n*L\n1#1,134:1\n75#2:135\n1282#3,6:136\n1282#3,6:157\n1282#3,6:283\n1282#3,6:289\n1282#3,6:295\n1282#3,6:301\n1282#3,6:307\n1282#3,6:313\n1282#3,6:319\n1282#3,6:377\n1282#3,6:383\n1282#3,6:389\n1282#3,6:395\n1282#3,6:401\n7#4,4:142\n68#5:146\n57#5,10:147\n185#6,37:163\n185#6,3:200\n199#6,23:203\n185#6,3:231\n199#6,23:234\n185#6,3:257\n199#6,23:260\n185#6,3:325\n199#6,23:328\n185#6,3:351\n199#6,23:354\n138#7,5:226\n*S KotlinDebug\n*F\n+ 1 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n*L\n29#1:135\n31#1:136,6\n44#1:157,6\n51#1:283,6\n52#1:289,6\n53#1:295,6\n54#1:301,6\n55#1:307,6\n69#1:313,6\n70#1:319,6\n95#1:377,6\n96#1:383,6\n105#1:389,6\n114#1:395,6\n128#1:401,6\n36#1:142,4\n34#1:146\n34#1:147,10\n45#1:163,37\n60#1:200,3\n60#1:203,23\n109#1:231,3\n109#1:234,23\n120#1:257,3\n120#1:260,23\n79#1:325,3\n79#1:328,23\n101#1:351,3\n101#1:354,23\n76#1:226,5\n*E\n"})
public final class a0 {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"yk0/a0$a", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 NavigationHost.kt\ncom/salesforce/android/smi/ui/internal/navigation/NavigationHostKt\n*L\n1#1,11:1\n37#2:12\n*E\n"})
    public static final class a implements u1.c {
        final /* synthetic */ ok0.l b;

        public a(ok0.l lVar) {
            this.b = lVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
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
            super(0, obj, ok0.l.class, "navigateBack", "navigateBack()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m348invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m348invoke() {
            ((ok0.l) ((CallableReference) this).receiver).l();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        c(Object obj) {
            super(0, obj, ok0.l.class, "navigateToOptions", "navigateToOptions()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m349invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m349invoke() {
            ((ok0.l) ((CallableReference) this).receiver).o();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<p001vl0.a, Unit> {
        d(Object obj) {
            super(1, obj, ok0.l.class, "navigateToPreChat", "navigateToPreChat(Lcom/salesforce/android/smi/ui/navigation/PreChatMode;)V", 0);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void a(p001vl0.a aVar) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(aVar, "p0");
            ((ok0.l) ((CallableReference) this).receiver).b(aVar);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
            a((p001vl0.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class e extends FunctionReferenceImpl implements Function1<String, Unit> {
        e(Object obj) {
            super(1, obj, ok0.l.class, "navigateToAttachmentViewer", "navigateToAttachmentViewer(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((ok0.l) ((CallableReference) this).receiver).m(str);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class f extends FunctionReferenceImpl implements Function1<String, Unit> {
        f(Object obj) {
            super(1, obj, ok0.l.class, "navigateToForm", "navigateToForm(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((ok0.l) ((CallableReference) this).receiver).n(str);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class g extends FunctionReferenceImpl implements Function1<String, Unit> {
        g(Object obj) {
            super(1, obj, ok0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((ok0.l) ((CallableReference) this).receiver).a(str);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class h extends FunctionReferenceImpl implements Function0<Unit> {
        h(Object obj) {
            super(0, obj, ok0.l.class, "navigateBack", "navigateBack()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m350invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m350invoke() {
            ((ok0.l) ((CallableReference) this).receiver).l();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class i extends AdaptedFunctionReference implements Function0<Unit> {
        i(Object obj) {
            super(0, obj, ok0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m351invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m351invoke() {
            vl0.e.a.a((ok0.l) ((AdaptedFunctionReference) this).receiver, null, 1, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class j extends FunctionReferenceImpl implements Function1<String, Unit> {
        j(Object obj) {
            super(1, obj, ok0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((ok0.l) ((CallableReference) this).receiver).a(str);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        k(Object obj) {
            super(0, obj, ok0.l.class, "navigateToTranscriptViewer", "navigateToTranscriptViewer()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m352invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m352invoke() {
            ((ok0.l) ((CallableReference) this).receiver).p();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class l extends FunctionReferenceImpl implements Function0<Unit> {
        l(Object obj) {
            super(0, obj, ok0.l.class, "navigateToOptions", "navigateToOptions()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m353invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m353invoke() {
            ((ok0.l) ((CallableReference) this).receiver).o();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final /* synthetic */ class m extends FunctionReferenceImpl implements Function1<String, Unit> {
        m(Object obj) {
            super(1, obj, ok0.l.class, "navigateToChatFeed", "navigateToChatFeed(Ljava/lang/String;)V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((String) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(String str) {
            ((ok0.l) ((CallableReference) this).receiver).a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j A(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(v2 v2Var, ok0.l lVar, z zVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (w.P()) {
            w.Y(2098348199, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:63)");
        }
        if (v2Var != null) {
            v2Var.hide();
        }
        p001vl0.a.Companion companion = p001vl0.a.INSTANCE;
        Bundle bundleB = f0Var.b();
        p001vl0.a aVarA = companion.a(bundleB != null ? bundleB.getString("mode") : null);
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new h(lVar);
            mVar.G(objN);
        }
        Function0 function0 = (KFunction) objN;
        boolean zP2 = mVar.P(lVar);
        Object objN2 = mVar.N();
        if (zP2 || objN2 == n1.m.a.a()) {
            objN2 = new i(lVar);
            mVar.G(objN2);
        }
        p.g(lVar, function0, (Function0) objN2, aVarA, zVar, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(final int i2, final ok0.l lVar, final z zVar, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$navigation");
        Function1 function1 = new Function1() { // from class: yk0.g
            public final Object invoke(Object obj) {
                return a0.D(i2, (d) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: yk0.r
            public final Object invoke(Object obj) {
                return a0.E(i2, (d) obj);
            }
        };
        v1.b bVarC = v.c(640920569, true, new Function4() { // from class: yk0.s
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.F(lVar, zVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.a.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function1, function2, function1, function2, (Function1) null, bVarC);
        Function1 function3 = new Function1() { // from class: yk0.t
            public final Object invoke(Object obj) {
                return a0.G(i2, (d) obj);
            }
        };
        Function1 function4 = new Function1() { // from class: yk0.u
            public final Object invoke(Object obj) {
                return a0.H(i2, (d) obj);
            }
        };
        v1.b bVarC2 = v.c(327843362, true, new Function4() { // from class: yk0.v
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.I(lVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.C0008b.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function3, function4, function3, function4, (Function1) null, bVarC2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h D(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        if (((f0) dVar.d()).d().p() == SMIDestination.b.C0008b.INSTANCE.hashCode()) {
            return null;
        }
        return pk0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j E(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        if (((f0) dVar.c()).d().p() == SMIDestination.b.C0008b.INSTANCE.hashCode()) {
            return null;
        }
        return pk0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(ok0.l lVar, z zVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(640920569, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:92)");
        }
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new j(lVar);
            mVar.G(objN);
        }
        Function1 function1 = (KFunction) objN;
        boolean zP2 = mVar.P(lVar);
        Object objN2 = mVar.N();
        if (zP2 || objN2 == n1.m.a.a()) {
            objN2 = new k(lVar);
            mVar.G(objN2);
        }
        n.m(lVar, function1, (KFunction) objN2, zVar, null, mVar, 0, 16);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h G(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j H(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(ok0.l lVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "it");
        if (w.P()) {
            w.Y(327843362, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:104)");
        }
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new l(lVar);
            mVar.G(objN);
        }
        e0.x(lVar, (KFunction) objN, null, mVar, 0, 4);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h J(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j K(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L(ok0.l lVar, z zVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (w.P()) {
            w.Y(1861730374, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:112)");
        }
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new m(lVar);
            mVar.G(objN);
        }
        p003zk0.Function1.s((KFunction) objN, f0Var, zVar, null, null, mVar, i2 & 112, 24);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h M(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.j N(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.e(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(ok0.l lVar, SMIDestination sMIDestination, int i2, int i3, n1.m mVar, int i4) {
        u(lVar, sMIDestination, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    public static final void u(@NotNull final ok0.l lVar, @Nullable SMIDestination sMIDestination, @Nullable n1.m mVar, final int i2, final int i3) {
        int i4;
        n1.m mVar2;
        int i5;
        final SMIDestination chatFeed = sMIDestination;
        Intrinsics.checkNotNullParameter(lVar, "globalState");
        n1.m mVarA = mVar.A(326473439);
        if ((i2 & 6) == 0) {
            i4 = (mVarA.P(lVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            if ((i3 & 2) != 0) {
                i5 = 16;
            } else {
                if ((i2 & 64) == 0 ? mVarA.changed(chatFeed) : mVarA.P(chatFeed)) {
                    i5 = 32;
                } else {
                    i5 = 16;
                }
            }
            i4 |= i5;
        }
        if (mVarA.e((i4 & 19) != 18, i4 & 1)) {
            mVarA.Q();
            if ((i2 & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i3 & 2) != 0) {
                    i4 &= -113;
                }
            } else if ((i3 & 2) != 0) {
                chatFeed = new SMIDestination.ChatFeed((String) null, 1, (DefaultConstructorMarker) null);
                i4 &= -113;
            }
            int i6 = i4;
            mVarA.H();
            if (w.P()) {
                w.Y(326473439, i6, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost (NavigationHost.kt:25)");
            }
            v1 navController = lVar.getNavController();
            final int animationDuration = lVar.getAnimationDuration();
            final v2 v2Var = (v2) mVarA.l(g1.p());
            boolean zChanged = mVarA.changed(v2Var);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new n0.c() { // from class: yk0.w
                    public final void onDestinationChanged(n0 n0Var, k1 k1Var, Bundle bundle) {
                        a0.v(v2Var, n0Var, k1Var, bundle);
                    }
                };
                mVarA.G(objN);
            }
            navController.i((n0.c) objN);
            a aVar = new a(lVar);
            s sVarC = a6.b.a.c(mVarA, 6);
            if (sVarC == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final z zVar = (z) a6.d.c(Reflection.getOrCreateKotlinClass(z.class), sVarC, (String) null, aVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
            boolean zChanged2 = mVarA.changed(v2Var) | mVarA.P(lVar) | mVarA.P(zVar) | mVarA.w(animationDuration);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: yk0.x
                    public final Object invoke(Object obj) {
                        return a0.w(v2Var, lVar, zVar, animationDuration, (q1) obj);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            SMIDestination sMIDestination2 = chatFeed;
            t0.u(navController, sMIDestination2, (androidx.compose.ui.e) null, (b2.e) null, (KClass) null, (Map) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) objN2, mVar2, i6 & 112, 0, 2044);
            if (w.P()) {
                w.X();
            }
            chatFeed = sMIDestination2;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: yk0.y
                public final Object invoke(Object obj, Object obj2) {
                    return a0.O(lVar, chatFeed, i2, i3, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(v2 v2Var, n0 n0Var, k1 k1Var, Bundle bundle) {
        Intrinsics.checkNotNullParameter(n0Var, "<unused var>");
        Intrinsics.checkNotNullParameter(k1Var, "<unused var>");
        if (v2Var != null) {
            v2Var.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(final v2 v2Var, final ok0.l lVar, final z zVar, final int i2, q1 q1Var) {
        Intrinsics.checkNotNullParameter(q1Var, "$this$NavHost");
        v1.b bVarC = v.c(-214899970, true, new Function4() { // from class: yk0.z
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.x(v2Var, lVar, zVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.ChatFeed.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, bVarC);
        Function1 function1 = new Function1() { // from class: yk0.i
            public final Object invoke(Object obj) {
                return a0.y(i2, (d) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: yk0.j
            public final Object invoke(Object obj) {
                return a0.A(i2, (d) obj);
            }
        };
        v1.b bVarC2 = v.c(2098348199, true, new Function4() { // from class: yk0.k
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.B(v2Var, lVar, zVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.PreChat.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function1, function2, function1, function2, (Function1) null, bVarC2);
        SMIDestination.b.a aVar = SMIDestination.b.a.INSTANCE;
        Function1 function3 = new Function1() { // from class: yk0.l
            public final Object invoke(Object obj) {
                return a0.C(i2, lVar, zVar, (q1) obj);
            }
        };
        u8.r1.a(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.b.class), aVar, MapsKt.emptyMap(), function3);
        Function1 function4 = new Function1() { // from class: yk0.m
            public final Object invoke(Object obj) {
                return a0.J(i2, (d) obj);
            }
        };
        Function1 function5 = new Function1() { // from class: yk0.n
            public final Object invoke(Object obj) {
                return a0.K(i2, (d) obj);
            }
        };
        v1.b bVarC3 = v.c(1861730374, true, new Function4() { // from class: yk0.o
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.L(lVar, zVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.AttachmentViewer.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function4, function5, function4, function5, (Function1) null, bVarC3);
        Function1 function6 = new Function1() { // from class: yk0.p
            public final Object invoke(Object obj) {
                return a0.M(i2, (d) obj);
            }
        };
        Function1 function7 = new Function1() { // from class: yk0.q
            public final Object invoke(Object obj) {
                return a0.N(i2, (d) obj);
            }
        };
        v1.b bVarC4 = v.c(1625112549, true, new Function4() { // from class: yk0.h
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return a0.z(v2Var, lVar, zVar, (b) obj, (f0) obj2, (m) obj3, ((Integer) obj4).intValue());
            }
        });
        t.c(q1Var, Reflection.getOrCreateKotlinClass(SMIDestination.Form.class), MapsKt.emptyMap(), CollectionsKt.emptyList(), function6, function7, function6, function7, (Function1) null, bVarC4);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(v2 v2Var, ok0.l lVar, z zVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (w.P()) {
            w.Y(-214899970, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:45)");
        }
        if (v2Var != null) {
            v2Var.hide();
        }
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new b(lVar);
            mVar.G(objN);
        }
        Function0 function0 = (KFunction) objN;
        boolean zP2 = mVar.P(lVar);
        Object objN2 = mVar.N();
        if (zP2 || objN2 == n1.m.a.a()) {
            objN2 = new c(lVar);
            mVar.G(objN2);
        }
        Function0 function1 = (KFunction) objN2;
        boolean zP3 = mVar.P(lVar);
        Object objN3 = mVar.N();
        if (zP3 || objN3 == n1.m.a.a()) {
            objN3 = new d(lVar);
            mVar.G(objN3);
        }
        Function1 function2 = (KFunction) objN3;
        boolean zP4 = mVar.P(lVar);
        Object objN4 = mVar.N();
        if (zP4 || objN4 == n1.m.a.a()) {
            objN4 = new e(lVar);
            mVar.G(objN4);
        }
        Function1 function3 = (KFunction) objN4;
        boolean zP5 = mVar.P(lVar);
        Object objN5 = mVar.N();
        if (zP5 || objN5 == n1.m.a.a()) {
            objN5 = new f(lVar);
            mVar.G(objN5);
        }
        u.F(f0Var, lVar, function0, function1, function2, function3, (KFunction) objN5, zVar, null, mVar, (i2 >> 3) & 14, 256);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.h y(int i2, androidx.compose.animation.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$composable");
        return pk0.e.a.c(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(v2 v2Var, ok0.l lVar, z zVar, z.b bVar, f0 f0Var, n1.m mVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "$this$composable");
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        if (w.P()) {
            w.Y(1625112549, i2, -1, "com.salesforce.android.smi.ui.internal.navigation.NavigationHost.<anonymous>.<anonymous>.<anonymous> (NavigationHost.kt:123)");
        }
        if (v2Var != null) {
            v2Var.hide();
        }
        boolean zP = mVar.P(lVar);
        Object objN = mVar.N();
        if (zP || objN == n1.m.a.a()) {
            objN = new g(lVar);
            mVar.G(objN);
        }
        po0.f0.j(f0Var, (KFunction) objN, zVar, null, null, mVar, (i2 >> 3) & 14, 24);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }
}
