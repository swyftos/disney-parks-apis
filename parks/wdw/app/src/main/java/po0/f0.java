package po0;

import a6.d;
import android.os.Bundle;
import androidx.compose.ui.e;
import androidx.lifecycle.e0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s;
import androidx.lifecycle.u;
import androidx.lifecycle.u1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.InputSection;
import e3.h;
import g3.d0;
import g3.g0;
import i1.z7;
import il0.o;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import n1.b3;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import org.bouncycastle.i18n.MessageBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000qk0.LeaveScreenDialogColors;
import p000qk0.LeaveScreenDialogText;
import p000qk0.m2;
import p000qk0.y0;
import sl0.k;
import v1.v;

/* JADX INFO: renamed from: hl0.j, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\\\u0010\r\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002#\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a_\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00142\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00070\u0002H\u0001¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d²\u0006\f\u0010\u0011\u001a\u00020\u00108\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\u001a\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00148\nX\u008a\u0084\u0002"}, d2 = {"Lu8/f0;", "backStackEntry", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "entryId", "", "navigateToChatFeed", "Lhl0/l;", "sharedViewModel", "Lhl0/k;", "viewModel", "j", "(Lu8/f0;Lkotlin/jvm/functions/Function1;Lhl0/l;Ljava/lang/String;Lhl0/k;Ln1/m;II)V", MessageBundle.TITLE_ENTRY, "", "isLeaveScreenVisible", "", "progress", "Lkotlin/Pair;", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/InputSection;", "currentSection", "Lkotlin/Function0;", "Lil0/o;", "onMoveSection", "q", "(Ljava/lang/String;ZFLkotlin/Pair;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormMessageScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormMessageScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageScreenKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt\n+ 4 ViewModel.kt\nandroidx/lifecycle/viewmodel/compose/ViewModelKt__ViewModelKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,125:1\n1#2:126\n7#3,4:127\n68#4:131\n57#4,10:132\n1282#5,6:142\n1282#5,6:148\n1282#5,6:154\n1282#5,6:160\n1282#5,6:169\n1282#5,6:175\n85#6:166\n85#6:167\n85#6:168\n*S KotlinDebug\n*F\n+ 1 FormMessageScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageScreenKt\n*L\n36#1:127,4\n34#1:131\n34#1:132,10\n52#1:142,6\n53#1:148,6\n72#1:154,6\n78#1:160,6\n89#1:169,6\n111#1:175,6\n43#1:166\n44#1:167\n45#1:168\n*E\n"})
public final class f0 {

    /* JADX INFO: renamed from: hl0.j$a */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class a implements Function0<Boolean> {
        final /* synthetic */ l a;
        final /* synthetic */ nk0.a b;

        a(l lVar, nk0.a aVar) {
            this.a = lVar;
            this.b = aVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(this.a.i(this.b));
        }
    }

    /* JADX INFO: renamed from: hl0.j$b */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"hl0/j$b", "Landroidx/lifecycle/u1$c;", "Landroidx/lifecycle/r1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/r1;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewModelFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewModelFactory.kt\ncom/salesforce/android/smi/ui/internal/common/ViewModelFactoryKt$viewModelFactory$1\n+ 2 FormMessageScreen.kt\ncom/salesforce/android/smi/ui/internal/screens/form/FormMessageScreenKt\n*L\n1#1,11:1\n37#2:12\n*E\n"})
    public static final class b implements u1.c {
        final /* synthetic */ nk0.a b;
        final /* synthetic */ l c;

        public b(nk0.a aVar, l lVar) {
            this.b = aVar;
            this.c = lVar;
        }

        public /* bridge */ <T extends r1> T create(Class<T> cls, z5.a aVar) {
            return (T) super.create(cls, aVar);
        }

        public /* bridge */ <T extends r1> T create(KClass<T> kClass, z5.a aVar) {
            return (T) super.create(kClass, aVar);
        }

        public <T extends r1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            nk0.a aVar = this.b;
            return new k(aVar, new a(this.c, aVar));
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:115:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:93:0x014c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0154  */
    /* JADX WARN: Code duplicated, block: B:96:0x0160  */
    /* JADX WARN: Code duplicated, block: B:98:0x0198  */
    /* JADX WARN: Code duplicated, block: B:99:0x019b  */
    public static final void j(@NotNull final u8.f0 f0Var, @NotNull final Function1<? super String, Unit> function1, @NotNull final l lVar, @Nullable String str, @Nullable k kVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String string;
        k kVar2;
        final String str2;
        final k kVar3;
        int i4;
        final k kVar4;
        int i5;
        boolean z;
        Object objN;
        boolean zP;
        Object objN2;
        Unit unit;
        Intrinsics.checkNotNullParameter(f0Var, "backStackEntry");
        Intrinsics.checkNotNullParameter(function1, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(lVar, "sharedViewModel");
        m mVarA = mVar.A(969554190);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(f0Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? mVarA.changed(lVar) : mVarA.P(lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                string = str;
                int i6 = mVarA.changed(string) ? 2048 : 1024;
                i3 |= i6;
            } else {
                string = str;
            }
            i3 |= i6;
        } else {
            string = str;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                kVar2 = kVar;
                int i7 = mVarA.P(kVar2) ? 16384 : 8192;
                i3 |= i7;
            } else {
                kVar2 = kVar;
            }
            i3 |= i7;
        } else {
            kVar2 = kVar;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            k kVar5 = null;
            if ((i & 1) == 0 || mVarA.p()) {
                if ((i2 & 8) != 0) {
                    Bundle bundleB = f0Var.b();
                    string = bundleB != null ? bundleB.getString("entryId") : null;
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    nk0.a aVarG = string != null ? lVar.g(string) : null;
                    if (aVarG == null) {
                        mVarA.s(334138469);
                        mVarA.q();
                    } else {
                        mVarA.s(334138470);
                        b bVar = new b(aVarG, lVar);
                        s sVarC = a6.b.a.c(mVarA, 6);
                        if (sVarC == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        r1 r1VarC = d.c(Reflection.getOrCreateKotlinClass(k.class), sVarC, (String) null, bVar, sVarC instanceof s ? sVarC.getDefaultViewModelCreationExtras() : z5.a.b.c, mVarA, 0, 0);
                        mVarA = mVarA;
                        mVarA.q();
                        kVar5 = (k) r1VarC;
                    }
                    i4 = i3 & (-57345);
                    kVar4 = kVar5;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(969554190, i4, -1, "com.salesforce.android.smi.ui.internal.screens.form.FormMessageRoute (FormMessageScreen.kt:40)");
                }
                if (kVar4 == null) {
                    mVarA.s(334410742);
                    mVarA.q();
                    unit = null;
                } else {
                    mVarA.s(334410743);
                    v4 v4VarA = w5.a.a(kVar4.u(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                    v4 v4VarA2 = w5.a.a(kVar4.w(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                    v4 v4VarA3 = w5.a.a(kVar4.t(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                    String formTitle = kVar4.getFormTitle();
                    boolean zK = k(v4VarA);
                    float fL = l(v4VarA2);
                    Pair<Integer, InputSection> pairM = m(v4VarA3);
                    i5 = i4 & 112;
                    if (i5 == 32) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objN = mVarA.N();
                    if (z || objN == m.a.a()) {
                        objN = new Function0() { // from class: hl0.a
                            public final Object invoke() {
                                return f0.n(function1);
                            }
                        };
                        mVarA.G(objN);
                    }
                    Function0 function0 = (Function0) objN;
                    zP = mVarA.P(kVar4) | (i5 == 32);
                    objN2 = mVarA.N();
                    if (zP || objN2 == m.a.a()) {
                        objN2 = new Function1() { // from class: hl0.b
                            public final Object invoke(Object obj) {
                                return f0.o(kVar4, function1, (o) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    m mVar2 = mVarA;
                    q(formTitle, zK, fL, pairM, function0, (Function1) objN2, mVar2, 0);
                    mVarA = mVar2;
                    mVarA.q();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    function1.invoke((Object) null);
                }
                if (w.P()) {
                    w.X();
                }
                String str3 = string;
                kVar3 = kVar4;
                str2 = str3;
            } else {
                mVarA.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            }
            i4 = i3;
            kVar4 = kVar2;
            mVarA.H();
            if (w.P()) {
                w.Y(969554190, i4, -1, "com.salesforce.android.smi.ui.internal.screens.form.FormMessageRoute (FormMessageScreen.kt:40)");
            }
            if (kVar4 == null) {
                mVarA.s(334410742);
                mVarA.q();
                unit = null;
            } else {
                mVarA.s(334410743);
                v4 v4VarA4 = w5.a.a(kVar4.u(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                v4 v4VarA5 = w5.a.a(kVar4.w(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                v4 v4VarA6 = w5.a.a(kVar4.t(), (e0) null, (u.b) null, (CoroutineContext) null, mVarA, 0, 7);
                String formTitle2 = kVar4.getFormTitle();
                boolean zK2 = k(v4VarA4);
                float fL2 = l(v4VarA5);
                Pair<Integer, InputSection> pairM2 = m(v4VarA6);
                i5 = i4 & 112;
                if (i5 == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objN = mVarA.N();
                if (z) {
                    objN = new Function0() { // from class: hl0.a
                        public final Object invoke() {
                            return f0.n(function1);
                        }
                    };
                    mVarA.G(objN);
                } else {
                    objN = new Function0() { // from class: hl0.a
                        public final Object invoke() {
                            return f0.n(function1);
                        }
                    };
                    mVarA.G(objN);
                }
                Function0 function2 = (Function0) objN;
                zP = mVarA.P(kVar4) | (i5 == 32);
                objN2 = mVarA.N();
                if (zP) {
                    objN2 = new Function1() { // from class: hl0.b
                        public final Object invoke(Object obj) {
                            return f0.o(kVar4, function1, (o) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: hl0.b
                        public final Object invoke(Object obj) {
                            return f0.o(kVar4, function1, (o) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                m mVar3 = mVarA;
                q(formTitle2, zK2, fL2, pairM2, function2, (Function1) objN2, mVar3, 0);
                mVarA = mVar3;
                mVarA.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                function1.invoke((Object) null);
            }
            if (w.P()) {
                w.X();
            }
            String str4 = string;
            kVar3 = kVar4;
            str2 = str4;
        } else {
            mVarA.n();
            str2 = string;
            kVar3 = kVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hl0.c
                public final Object invoke(Object obj, Object obj2) {
                    return f0.p(f0Var, function1, lVar, str2, kVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean k(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    private static final float l(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    private static final Pair<Integer, InputSection> m(v4<? extends Pair<Integer, ? extends InputSection>> v4Var) {
        return (Pair) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1) {
        function1.invoke((Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit o(k kVar, Function1 function1, o oVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(oVar, "it");
        boolean zY = kVar.y(oVar);
        if (oVar == o.Leave && zY) {
            function1.invoke((Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(u8.f0 f0Var, Function1 function1, l lVar, String str, k kVar, int i, int i2, m mVar, int i3) {
        j(f0Var, function1, lVar, str, kVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void q(@NotNull final String str, final boolean z, final float f, @NotNull final Pair<Integer, ? extends InputSection> pair, @NotNull final Function0<Unit> function0, @NotNull final Function1<? super o, Unit> function1, @Nullable m mVar, final int i) {
        int i2;
        boolean z2;
        float f2;
        Intrinsics.checkNotNullParameter(str, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(pair, "currentSection");
        Intrinsics.checkNotNullParameter(function0, "navigateToChatFeed");
        Intrinsics.checkNotNullParameter(function1, "onMoveSection");
        m mVarA = mVar.A(1394287982);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= mVarA.t(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            f2 = f;
            i2 |= mVarA.u(f2) ? 256 : 128;
        } else {
            f2 = f;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(pair) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= mVarA.P(function1) ? 131072 : 65536;
        }
        int i3 = i2;
        if (mVarA.e((74899 & i3) != 74898, i3 & 1)) {
            if (w.P()) {
                w.Y(1394287982, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.FormMessageScreen (FormMessageScreen.kt:70)");
            }
            int i4 = 458752 & i3;
            boolean z3 = i4 == 131072;
            Object objN = mVarA.N();
            if (z3 || objN == m.a.a()) {
                objN = new Function0() { // from class: hl0.d
                    public final Object invoke() {
                        return f0.r(function1);
                    }
                };
                mVarA.G(objN);
            }
            d.m.g(true, (Function0) objN, mVarA, 6, 0);
            boolean z4 = i4 == 131072;
            Object objN2 = mVarA.N();
            if (z4 || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: hl0.e
                    public final Object invoke() {
                        return f0.s(function1);
                    }
                };
                mVarA.G(objN2);
            }
            final boolean z5 = z2;
            final float f3 = f2;
            m2.x(str, (Function0) objN2, null, null, k.j(z7.a, mVarA, z7.b).getForm().getFormBackground(), v.e(-1681702659, true, new Function3() { // from class: hl0.f
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return f0.t(pair, z5, function0, function1, f3, (Function1) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, (i3 & 14) | 196608, 12);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: hl0.g
                public final Object invoke(Object obj, Object obj2) {
                    return f0.w(str, z, f, pair, function0, function1, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function1 function1) {
        function1.invoke(o.Leave);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function1 function1) {
        function1.invoke(o.Leave);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit t(Pair pair, boolean z, Function0 function0, final Function1 function1, float f, Function1 function2, m mVar, int i) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(function2, "$unused$var$");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(-1681702659, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.FormMessageScreen.<anonymous> (FormMessageScreen.kt:80)");
            }
            Object second = pair.getSecond();
            InputSection.SingleInputSection singleInputSection = second instanceof InputSection.SingleInputSection ? (InputSection.SingleInputSection) second : null;
            final String strA = h.a(nk0.h.smi_form_message_exit_screen_title, mVar, 0);
            boolean z2 = z || singleInputSection == null;
            if (z2) {
                mVar.s(-1208540852);
                e.a aVar = e.a;
                boolean zChanged = mVar.changed(strA);
                Object objN = mVar.N();
                if (zChanged || objN == m.a.a()) {
                    objN = new Function1() { // from class: hl0.h
                        public final Object invoke(Object obj) {
                            return f0.u(strA, (g0) obj);
                        }
                    };
                    mVar.G(objN);
                }
                e eVarF = g3.u.f(aVar, false, (Function1) objN, 1, (Object) null);
                LeaveScreenDialogText leaveScreenDialogText = new LeaveScreenDialogText(strA, h.a(nk0.h.smi_form_message_exit_screen_subtitle, mVar, 0), h.a(nk0.h.smi_form_message_exit_screen_confirm, mVar, 0), h.a(nk0.h.smi_form_message_exit_screen_cancel, mVar, 0), null, null, 48, null);
                z7 z7Var = z7.a;
                int i2 = z7.b;
                LeaveScreenDialogColors leaveScreenDialogColors = new LeaveScreenDialogColors(k.j(z7Var, mVar, i2).getForm().getFormBackground(), 0L, k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonLeave(), k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonLeaveText(), k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonLeave(), k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonCancel(), k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonCancelText(), k.j(z7Var, mVar, i2).getForm().getFormConfirmationButtonCancelBorder(), 2, null);
                boolean zChanged2 = mVar.changed(function1);
                Object objN2 = mVar.N();
                if (zChanged2 || objN2 == m.a.a()) {
                    objN2 = new Function0() { // from class: hl0.i
                        public final Object invoke() {
                            return f0.v(function1);
                        }
                    };
                    mVar.G(objN2);
                }
                y0.g(eVarF, leaveScreenDialogText, leaveScreenDialogColors, function0, (Function0) objN2, mVar, 0, 0);
                mVar.q();
            } else {
                if (z2) {
                    mVar.s(-1208543603);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(1191613254);
                il0.h.h(e.a, f, function1, singleInputSection, mVar, 6, 0);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.m0(g0Var, str);
        d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function1 function1) {
        function1.invoke(o.CancelLeave);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(String str, boolean z, float f, Pair pair, Function0 function0, Function1 function1, int i, m mVar, int i2) {
        q(str, z, f, pair, function0, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
