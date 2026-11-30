package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import android.annotation.SuppressLint;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import c1.h8;
import c1.oa;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0088\u0001\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u00020\u00030\u0002j\u0002`\u000428\b\u0002\u0010\f\u001a2\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062#\b\u0002\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u000b0\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;", "model", "Lc1/h8;", "Lvp/j;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/swipe/SwipeState;", "swipeState", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Lkp/e;", "action", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onEdit", "Lkotlin/Function1;", "onRemove", "MobileOrderSwipeableCartItemBackground", "(Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartItemModel;Lc1/h8;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "MobileOrderSwipeableCartItemBackgroundPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderSwipeableCartItemBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderSwipeableCartItemBackground.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderSwipeableCartItemBackgroundKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 10 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 11 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,228:1\n1282#2,6:229\n1282#2,6:235\n1282#2,3:252\n1285#2,3:256\n1282#2,6:259\n1282#2,6:265\n1282#2,6:271\n1282#2,6:277\n1282#2,6:319\n1282#2,6:366\n1282#2,6:417\n113#3:241\n113#3:244\n75#4:242\n1#5:243\n607#6:245\n604#6,6:246\n605#7:255\n70#8:283\n68#8,8:284\n70#8:325\n67#8,9:326\n77#8:365\n70#8:372\n67#8,9:373\n77#8:412\n77#8:416\n80#9,6:292\n87#9,3:307\n90#9,2:316\n80#9,6:335\n87#9,3:350\n90#9,2:359\n94#9:364\n80#9,6:382\n87#9,3:397\n90#9,2:406\n94#9:411\n94#9:415\n391#10,9:298\n400#10:318\n391#10,9:341\n400#10,3:361\n391#10,9:388\n400#10,3:408\n401#10,2:413\n4360#11,6:310\n4360#11,6:353\n4360#11,6:400\n*S KotlinDebug\n*F\n+ 1 MobileOrderSwipeableCartItemBackground.kt\ncom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderSwipeableCartItemBackgroundKt\n*L\n47#1:229,6\n48#1:235,6\n85#1:252,3\n85#1:256,3\n86#1:259,6\n87#1:265,6\n123#1:271,6\n130#1:277,6\n146#1:319,6\n169#1:366,6\n226#1:417,6\n53#1:241\n59#1:244\n59#1:242\n85#1:245\n85#1:246,6\n85#1:255\n139#1:283\n139#1:284,8\n143#1:325\n143#1:326,9\n143#1:365\n165#1:372\n165#1:373,9\n165#1:412\n139#1:416\n139#1:292,6\n139#1:307,3\n139#1:316,2\n143#1:335,6\n143#1:350,3\n143#1:359,2\n143#1:364\n165#1:382,6\n165#1:397,3\n165#1:406,2\n165#1:411\n139#1:415\n139#1:298,9\n139#1:318\n143#1:341,9\n143#1:361,3\n165#1:388,9\n165#1:408,3\n139#1:413,2\n139#1:310,6\n143#1:353,6\n165#1:400,6\n*E\n"})
public final class MobileOrderSwipeableCartItemBackgroundKt {

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[vp.j.values().length];
            try {
                iArr[vp.j.SwipedStart.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[vp.j.Default.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x026f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0273  */
    /* JADX WARN: Code duplicated, block: B:106:0x0292  */
    /* JADX WARN: Code duplicated, block: B:108:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:112:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:115:0x0306  */
    /* JADX WARN: Code duplicated, block: B:117:0x030c  */
    /* JADX WARN: Code duplicated, block: B:120:0x034b  */
    /* JADX WARN: Code duplicated, block: B:123:0x0357  */
    /* JADX WARN: Code duplicated, block: B:124:0x035b  */
    /* JADX WARN: Code duplicated, block: B:127:0x037c  */
    /* JADX WARN: Code duplicated, block: B:129:0x038a  */
    /* JADX WARN: Code duplicated, block: B:132:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:167:0x0623  */
    /* JADX WARN: Code duplicated, block: B:170:0x0631  */
    /* JADX WARN: Code duplicated, block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x011f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0138  */
    /* JADX WARN: Code duplicated, block: B:66:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x014e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x016b  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:75:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:81:0x0196  */
    /* JADX WARN: Code duplicated, block: B:84:0x019f  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:92:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0219  */
    /* JADX WARN: Code duplicated, block: B:99:0x0263  */
    @SuppressLint({"CoroutineCreationDuringComposition"})
    public static final void MobileOrderSwipeableCartItemBackground(@NotNull final MobileOrderCartItemModel mobileOrderCartItemModel, @NotNull final h8<vp.j> h8Var, @Nullable Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function2, @Nullable Function1<? super MobileOrderCartItemModel, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function3;
        int i4;
        int i5;
        boolean z;
        n1.m mVar2;
        final Function1<? super MobileOrderCartItemModel, Unit> function4;
        final Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function5;
        w3 w3VarC;
        final Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function6;
        Function1<? super MobileOrderCartItemModel, Unit> function7;
        long jD;
        float fFloatValue;
        float f;
        float f2;
        Object objN;
        n1.m.a aVar;
        Object objN2;
        int i6;
        a0.b bVar;
        Object objN3;
        a0.b bVar2;
        int i7;
        float fFloatValue2;
        int i8;
        boolean z2;
        androidx.compose.ui.e eVarD;
        boolean zP;
        Object objN4;
        a0.b bVar3;
        a0.b bVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        boolean z3;
        boolean zP2;
        Object objN5;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        int modifyIcon;
        Object objN6;
        Object objN7;
        Object objN8;
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "model");
        Intrinsics.checkNotNullParameter(h8Var, "swipeState");
        n1.m mVarA3 = mVar.A(-1007481946);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(mobileOrderCartItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(h8Var) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                function3 = function2;
                i3 |= mVarA3.P(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    if (mVarA3.P(function1)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i9 != 0) {
                        objN8 = mVarA3.N();
                        if (objN8 == n1.m.a.a()) {
                            objN8 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b2
                                public final Object invoke(Object obj, Object obj2) {
                                    return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                                }
                            };
                            mVarA3.G(objN8);
                        }
                        function6 = (Function2) objN8;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        objN7 = mVarA3.N();
                        if (objN7 == n1.m.a.a()) {
                            objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$1$0((MobileOrderCartItemModel) obj);
                                }
                            };
                            mVarA3.G(objN7);
                        }
                        function7 = (Function1) objN7;
                    } else {
                        function7 = function1;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-1007481946, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackground (MobileOrderSwipeableCartItemBackground.kt:48)");
                    }
                    jD = androidx.compose.ui.graphics.k0.d(4294441980L);
                    long jD2 = androidx.compose.ui.graphics.k0.d(4292687616L);
                    float fH = x3.h.h(50);
                    long jI = x3.w.i(15);
                    mVarA3.s(-1822492937);
                    float fT1 = ((x3.d) mVarA3.l(androidx.compose.ui.platform.g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
                    mVarA3.q();
                    fFloatValue = fT1 / 15;
                    f = 0.23f * fT1;
                    f2 = fT1 / 30;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                        mVarA3.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        i6 = 2;
                        objN2 = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                        mVarA3.G(objN2);
                    } else {
                        i6 = 2;
                    }
                    bVar = (a0.b) objN2;
                    objN3 = mVarA3.N();
                    if (objN3 == aVar.a()) {
                        objN3 = a0.c.b(fFloatValue, 0.0f, i6, (Object) null);
                        mVarA3.G(objN3);
                    }
                    bVar2 = (a0.b) objN3;
                    vp.j jVar = (vp.j) h8Var.u();
                    int[] iArr = WhenMappings.$EnumSwitchMapping$0;
                    i7 = iArr[jVar.ordinal()];
                    if (i7 != 1) {
                        fFloatValue2 = -f;
                    } else if (i7 != i6) {
                        fFloatValue2 = ((Number) bVar.n()).floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    i8 = iArr[((vp.j) h8Var.u()).ordinal()];
                    if (i8 != 1) {
                        fFloatValue = -f2;
                    } else if (i8 != 2) {
                        fFloatValue = ((Number) bVar2.n()).floatValue();
                    }
                    if (h8Var.u() == vp.j.Default) {
                        mVarA3.s(-660538181);
                        androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                        objN6 = mVarA3.N();
                        if (objN6 == aVar.a()) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d2
                                public final Object invoke(Object obj) {
                                    return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$5$0((g3.g0) obj);
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        eVarD = g3.u.c(eVarD2, (Function1) objN6);
                        mVarA3.q();
                        z2 = true;
                    } else {
                        mVarA3.s(-660405408);
                        mVarA3.q();
                        z2 = true;
                        eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    }
                    zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue2) | mVarA3.P(bVar2) | mVarA3.u(fFloatValue);
                    objN4 = mVarA3.N();
                    if (!zP || objN4 == aVar.a()) {
                        bVar3 = bVar2;
                        bVar4 = bVar;
                        objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                        mVarA3.G(objN4);
                    } else {
                        bVar3 = bVar2;
                        bVar4 = bVar;
                    }
                    kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, (Function2) objN4, 3, (Object) null);
                    b2.e.a aVar2 = b2.e.a;
                    x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar2.f(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF = mVarA3.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarD);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI, aVar3.e());
                    z4.b(mVarA, i0VarF, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar3.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                    androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.graphics.w0.e(aVar4, 0.0f, 0.0f, 0.0f, ((Number) bVar4.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (androidx.compose.ui.graphics.x1) null, false, (androidx.compose.ui.graphics.r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524279, (Object) null);
                    if ((i3 & 896) == 256) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    zP2 = z3 | mVarA3.P(mobileOrderCartItemModel);
                    objN5 = mVarA3.N();
                    if (zP2 || objN5 == aVar.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarE2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
                    x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF2 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarJ);
                    function0A2 = aVar3.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarI2, aVar3.e());
                    z4.b(mVarA2, i0VarF2, aVar3.g());
                    function2B2 = aVar3.b();
                    if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE3, aVar3.f());
                    Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function8 = function6;
                    androidx.compose.ui.e eVarR = i3.r(aVar4, fH);
                    modifyIcon = mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon();
                    if (modifyIcon >= 0 || modifyIcon > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + modifyIcon);
                    }
                    String strValueOf = String.valueOf((char) modifyIcon);
                    g3 g3VarA = xp.b.a();
                    final Function1<? super MobileOrderCartItemModel, Unit> function9 = function7;
                    long jD3 = xp.a.d();
                    u3.j.a aVar5 = u3.j.b;
                    oa.l(strValueOf, eVarR, jD3, jI, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVarA3, 3120, 0, 65008);
                    oa.l(mobileOrderCartItemModel.getSwipeToRemove().getModifyText(), wVar.h(aVar4, aVar2.b()), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.k(), mVarA3, 0, 0, 65532);
                    mVarA3.i();
                    androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(androidx.compose.ui.graphics.w0.e(aVar4, 0.0f, 0.0f, 0.0f, ((Number) bVar3.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (androidx.compose.ui.graphics.x1) null, false, (androidx.compose.ui.graphics.r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524279, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    boolean zP3 = mVarA3.P(mobileOrderCartItemModel) | ((i3 & 7168) == 2048);
                    Object objN9 = mVarA3.N();
                    if (zP3 || objN9 == aVar.a()) {
                        objN9 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.f2
                            public final Object invoke() {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$2$0(function9, mobileOrderCartItemModel);
                            }
                        };
                        mVarA3.G(objN9);
                    }
                    androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarD3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN9, 15, (Object) null);
                    x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar2.o(), false);
                    int iHashCode3 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF3 = mVarA3.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarJ2);
                    Function0 function0A3 = aVar3.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A3);
                    } else {
                        mVarA3.g();
                    }
                    n1.m mVarA4 = z4.a(mVarA3);
                    z4.b(mVarA4, d0VarI3, aVar3.e());
                    z4.b(mVarA4, i0VarF3, aVar3.g());
                    Function2 function2B3 = aVar3.b();
                    if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                        mVarA4.G(Integer.valueOf(iHashCode3));
                        mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
                    }
                    z4.b(mVarA4, eVarE4, aVar3.f());
                    androidx.compose.ui.e eVarR2 = i3.r(aVar4, fH);
                    int removeIcon = mobileOrderCartItemModel.getSwipeToRemove().getRemoveIcon();
                    if (removeIcon < 0 || removeIcon > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + removeIcon);
                    }
                    oa.l(String.valueOf((char) removeIcon), eVarR2, androidx.compose.ui.graphics.i0.b.h(), jI, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, xp.b.a(), mVarA3, 3504, 0, 65008);
                    mVar2 = mVarA3;
                    oa.l(mobileOrderCartItemModel.getSwipeToRemove().getRemoveText(), wVar.h(aVar4, aVar2.b()), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(xp.b.k(), jD2, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (androidx.compose.ui.graphics.v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVar2, 0, 0, 65532);
                    mVar2.i();
                    mVar2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function4 = function9;
                    function5 = function8;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    function4 = function1;
                    function5 = function3;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$8(mobileOrderCartItemModel, h8Var, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN8 = mVarA3.N();
                    if (objN8 == n1.m.a.a()) {
                        objN8 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                            }
                        };
                        mVarA3.G(objN8);
                    }
                    function6 = (Function2) objN8;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objN7 = mVarA3.N();
                    if (objN7 == n1.m.a.a()) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$1$0((MobileOrderCartItemModel) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1007481946, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackground (MobileOrderSwipeableCartItemBackground.kt:48)");
                }
                jD = androidx.compose.ui.graphics.k0.d(4294441980L);
                long jD4 = androidx.compose.ui.graphics.k0.d(4292687616L);
                float fH2 = x3.h.h(50);
                long jI2 = x3.w.i(15);
                mVarA3.s(-1822492937);
                float fT2 = ((x3.d) mVarA3.l(androidx.compose.ui.platform.g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
                mVarA3.q();
                fFloatValue = fT2 / 15;
                f = 0.23f * fT2;
                f2 = fT2 / 30;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                    mVarA3.G(objN);
                }
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    i6 = 2;
                    objN2 = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                    mVarA3.G(objN2);
                } else {
                    i6 = 2;
                }
                bVar = (a0.b) objN2;
                objN3 = mVarA3.N();
                if (objN3 == aVar.a()) {
                    objN3 = a0.c.b(fFloatValue, 0.0f, i6, (Object) null);
                    mVarA3.G(objN3);
                }
                bVar2 = (a0.b) objN3;
                vp.j jVar2 = (vp.j) h8Var.u();
                int[] iArr2 = WhenMappings.$EnumSwitchMapping$0;
                i7 = iArr2[jVar2.ordinal()];
                if (i7 != 1) {
                    fFloatValue2 = -f;
                } else if (i7 != i6) {
                    fFloatValue2 = ((Number) bVar.n()).floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                i8 = iArr2[((vp.j) h8Var.u()).ordinal()];
                if (i8 != 1) {
                    fFloatValue = -f2;
                } else if (i8 != 2) {
                    fFloatValue = ((Number) bVar2.n()).floatValue();
                }
                if (h8Var.u() == vp.j.Default) {
                    mVarA3.s(-660538181);
                    androidx.compose.ui.e eVarD4 = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    objN6 = mVarA3.N();
                    if (objN6 == aVar.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$5$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    eVarD = g3.u.c(eVarD4, (Function1) objN6);
                    mVarA3.q();
                    z2 = true;
                } else {
                    mVarA3.s(-660405408);
                    mVarA3.q();
                    z2 = true;
                    eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                }
                zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue2) | mVarA3.P(bVar2) | mVarA3.u(fFloatValue);
                objN4 = mVarA3.N();
                if (zP) {
                    bVar3 = bVar2;
                    bVar4 = bVar;
                    objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                    mVarA3.G(objN4);
                } else {
                    bVar3 = bVar2;
                    bVar4 = bVar;
                    objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                    mVarA3.G(objN4);
                }
                kotlinx.coroutines.i.d(p0Var2, (CoroutineContext) null, (kotlinx.coroutines.r0) null, (Function2) objN4, 3, (Object) null);
                b2.e.a aVar6 = b2.e.a;
                x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar6.f(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF4 = mVarA3.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarD);
                z2.g.a aVar7 = z2.g.k0;
                function0A = aVar7.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI4, aVar7.e());
                z4.b(mVarA, i0VarF4, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE5, aVar7.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.graphics.w0.e(aVar8, 0.0f, 0.0f, 0.0f, ((Number) bVar4.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (androidx.compose.ui.graphics.x1) null, false, (androidx.compose.ui.graphics.r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524279, (Object) null);
                if ((i3 & 896) == 256) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                zP2 = z3 | mVarA3.P(mobileOrderCartItemModel);
                objN5 = mVarA3.N();
                if (zP2) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                }
                androidx.compose.ui.e eVarJ3 = androidx.compose.foundation.z.j(eVarE6, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
                x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(aVar6.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF5 = mVarA3.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarJ3);
                function0A2 = aVar7.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarI5, aVar7.e());
                z4.b(mVarA2, i0VarF5, aVar7.g());
                function2B2 = aVar7.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE7, aVar7.f());
                Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function10 = function6;
                androidx.compose.ui.e eVarR3 = i3.r(aVar8, fH2);
                modifyIcon = mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon();
                if (modifyIcon >= 0) {
                }
                throw new IllegalArgumentException("Invalid Char code: " + modifyIcon);
            }
            mVar2 = mVarA3;
            mVar2.n();
            function4 = function1;
            function5 = function3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$8(mobileOrderCartItemModel, h8Var, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function2;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                if (mVarA3.P(function1)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i9 != 0) {
                    objN8 = mVarA3.N();
                    if (objN8 == n1.m.a.a()) {
                        objN8 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b2
                            public final Object invoke(Object obj, Object obj2) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                            }
                        };
                        mVarA3.G(objN8);
                    }
                    function6 = (Function2) objN8;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objN7 = mVarA3.N();
                    if (objN7 == n1.m.a.a()) {
                        objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$1$0((MobileOrderCartItemModel) obj);
                            }
                        };
                        mVarA3.G(objN7);
                    }
                    function7 = (Function1) objN7;
                } else {
                    function7 = function1;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1007481946, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackground (MobileOrderSwipeableCartItemBackground.kt:48)");
                }
                jD = androidx.compose.ui.graphics.k0.d(4294441980L);
                long jD5 = androidx.compose.ui.graphics.k0.d(4292687616L);
                float fH3 = x3.h.h(50);
                long jI3 = x3.w.i(15);
                mVarA3.s(-1822492937);
                float fT3 = ((x3.d) mVarA3.l(androidx.compose.ui.platform.g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
                mVarA3.q();
                fFloatValue = fT3 / 15;
                f = 0.23f * fT3;
                f2 = fT3 / 30;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                    mVarA3.G(objN);
                }
                kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    i6 = 2;
                    objN2 = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                    mVarA3.G(objN2);
                } else {
                    i6 = 2;
                }
                bVar = (a0.b) objN2;
                objN3 = mVarA3.N();
                if (objN3 == aVar.a()) {
                    objN3 = a0.c.b(fFloatValue, 0.0f, i6, (Object) null);
                    mVarA3.G(objN3);
                }
                bVar2 = (a0.b) objN3;
                vp.j jVar3 = (vp.j) h8Var.u();
                int[] iArr3 = WhenMappings.$EnumSwitchMapping$0;
                i7 = iArr3[jVar3.ordinal()];
                if (i7 != 1) {
                    fFloatValue2 = -f;
                } else if (i7 != i6) {
                    fFloatValue2 = ((Number) bVar.n()).floatValue();
                } else {
                    fFloatValue2 = 0.0f;
                }
                i8 = iArr3[((vp.j) h8Var.u()).ordinal()];
                if (i8 != 1) {
                    fFloatValue = -f2;
                } else if (i8 != 2) {
                    fFloatValue = ((Number) bVar2.n()).floatValue();
                }
                if (h8Var.u() == vp.j.Default) {
                    mVarA3.s(-660538181);
                    androidx.compose.ui.e eVarD5 = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                    objN6 = mVarA3.N();
                    if (objN6 == aVar.a()) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d2
                            public final Object invoke(Object obj) {
                                return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$5$0((g3.g0) obj);
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    eVarD = g3.u.c(eVarD5, (Function1) objN6);
                    mVarA3.q();
                    z2 = true;
                } else {
                    mVarA3.s(-660405408);
                    mVarA3.q();
                    z2 = true;
                    eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                }
                zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue2) | mVarA3.P(bVar2) | mVarA3.u(fFloatValue);
                objN4 = mVarA3.N();
                if (zP) {
                    bVar3 = bVar2;
                    bVar4 = bVar;
                    objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                    mVarA3.G(objN4);
                } else {
                    bVar3 = bVar2;
                    bVar4 = bVar;
                    objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                    mVarA3.G(objN4);
                }
                kotlinx.coroutines.i.d(p0Var3, (CoroutineContext) null, (kotlinx.coroutines.r0) null, (Function2) objN4, 3, (Object) null);
                b2.e.a aVar9 = b2.e.a;
                x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(aVar9.f(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF6 = mVarA3.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarD);
                z2.g.a aVar10 = z2.g.k0;
                function0A = aVar10.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI6, aVar10.e());
                z4.b(mVarA, i0VarF6, aVar10.g());
                function2B = aVar10.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE8, aVar10.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarE9 = androidx.compose.ui.graphics.w0.e(aVar11, 0.0f, 0.0f, 0.0f, ((Number) bVar4.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (androidx.compose.ui.graphics.x1) null, false, (androidx.compose.ui.graphics.r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524279, (Object) null);
                if ((i3 & 896) == 256) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                zP2 = z3 | mVarA3.P(mobileOrderCartItemModel);
                objN5 = mVarA3.N();
                if (zP2) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                        public final Object invoke() {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                        }
                    };
                    mVarA3.G(objN5);
                }
                androidx.compose.ui.e eVarJ4 = androidx.compose.foundation.z.j(eVarE9, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
                x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(aVar9.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF7 = mVarA3.f();
                androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarJ4);
                function0A2 = aVar10.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarI7, aVar10.e());
                z4.b(mVarA2, i0VarF7, aVar10.g());
                function2B2 = aVar10.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE10, aVar10.f());
                Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function11 = function6;
                androidx.compose.ui.e eVarR4 = i3.r(aVar11, fH3);
                modifyIcon = mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon();
                if (modifyIcon >= 0) {
                }
                throw new IllegalArgumentException("Invalid Char code: " + modifyIcon);
            }
            mVar2 = mVarA3;
            mVar2.n();
            function4 = function1;
            function5 = function3;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g2
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$8(mobileOrderCartItemModel, h8Var, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i9 != 0) {
                objN8 = mVarA3.N();
                if (objN8 == n1.m.a.a()) {
                    objN8 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.b2
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$0$0((MobileOrderCartItemModel) obj, (kp.e) obj2);
                        }
                    };
                    mVarA3.G(objN8);
                }
                function6 = (Function2) objN8;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                objN7 = mVarA3.N();
                if (objN7 == n1.m.a.a()) {
                    objN7 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.c2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$1$0((MobileOrderCartItemModel) obj);
                        }
                    };
                    mVarA3.G(objN7);
                }
                function7 = (Function1) objN7;
            } else {
                function7 = function1;
            }
            if (n1.w.P()) {
                n1.w.Y(-1007481946, i3, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackground (MobileOrderSwipeableCartItemBackground.kt:48)");
            }
            jD = androidx.compose.ui.graphics.k0.d(4294441980L);
            long jD6 = androidx.compose.ui.graphics.k0.d(4292687616L);
            float fH4 = x3.h.h(50);
            long jI4 = x3.w.i(15);
            mVarA3.s(-1822492937);
            float fT4 = ((x3.d) mVarA3.l(androidx.compose.ui.platform.g1.f())).T1(x3.h.h(((Configuration) mVarA3.l(AndroidCompositionLocals_androidKt.f())).screenWidthDp));
            mVarA3.q();
            fFloatValue = fT4 / 15;
            f = 0.23f * fT4;
            f2 = fT4 / 30;
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = n1.z0.k(EmptyCoroutineContext.INSTANCE, mVarA3);
                mVarA3.G(objN);
            }
            kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objN;
            objN2 = mVarA3.N();
            if (objN2 == aVar.a()) {
                i6 = 2;
                objN2 = a0.c.b(0.0f, 0.0f, 2, (Object) null);
                mVarA3.G(objN2);
            } else {
                i6 = 2;
            }
            bVar = (a0.b) objN2;
            objN3 = mVarA3.N();
            if (objN3 == aVar.a()) {
                objN3 = a0.c.b(fFloatValue, 0.0f, i6, (Object) null);
                mVarA3.G(objN3);
            }
            bVar2 = (a0.b) objN3;
            vp.j jVar4 = (vp.j) h8Var.u();
            int[] iArr4 = WhenMappings.$EnumSwitchMapping$0;
            i7 = iArr4[jVar4.ordinal()];
            if (i7 != 1) {
                fFloatValue2 = -f;
            } else if (i7 != i6) {
                fFloatValue2 = ((Number) bVar.n()).floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            i8 = iArr4[((vp.j) h8Var.u()).ordinal()];
            if (i8 != 1) {
                fFloatValue = -f2;
            } else if (i8 != 2) {
                fFloatValue = ((Number) bVar2.n()).floatValue();
            }
            if (h8Var.u() == vp.j.Default) {
                mVarA3.s(-660538181);
                androidx.compose.ui.e eVarD6 = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                objN6 = mVarA3.N();
                if (objN6 == aVar.a()) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.d2
                        public final Object invoke(Object obj) {
                            return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$5$0((g3.g0) obj);
                        }
                    };
                    mVarA3.G(objN6);
                }
                eVarD = g3.u.c(eVarD6, (Function1) objN6);
                mVarA3.q();
                z2 = true;
            } else {
                mVarA3.s(-660405408);
                mVarA3.q();
                z2 = true;
                eVarD = androidx.compose.foundation.h.d(i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), jD, (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            }
            zP = mVarA3.P(bVar) | mVarA3.u(fFloatValue2) | mVarA3.P(bVar2) | mVarA3.u(fFloatValue);
            objN4 = mVarA3.N();
            if (zP) {
                bVar3 = bVar2;
                bVar4 = bVar;
                objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                mVarA3.G(objN4);
            } else {
                bVar3 = bVar2;
                bVar4 = bVar;
                objN4 = new MobileOrderSwipeableCartItemBackgroundKt$MobileOrderSwipeableCartItemBackground$3$1(bVar4, fFloatValue2, bVar3, fFloatValue, null);
                mVarA3.G(objN4);
            }
            kotlinx.coroutines.i.d(p0Var4, (CoroutineContext) null, (kotlinx.coroutines.r0) null, (Function2) objN4, 3, (Object) null);
            b2.e.a aVar12 = b2.e.a;
            x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(aVar12.f(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF8 = mVarA3.f();
            androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarD);
            z2.g.a aVar13 = z2.g.k0;
            function0A = aVar13.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarI8, aVar13.e());
            z4.b(mVarA, i0VarF8, aVar13.g());
            function2B = aVar13.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE11, aVar13.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarE12 = androidx.compose.ui.graphics.w0.e(aVar14, 0.0f, 0.0f, 0.0f, ((Number) bVar4.n()).floatValue(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, (androidx.compose.ui.graphics.x1) null, false, (androidx.compose.ui.graphics.r1) null, 0L, 0L, 0, 0, (androidx.compose.ui.graphics.j0) null, 524279, (Object) null);
            if ((i3 & 896) == 256) {
                z3 = z2;
            } else {
                z3 = false;
            }
            zP2 = z3 | mVarA3.P(mobileOrderCartItemModel);
            objN5 = mVarA3.N();
            if (zP2) {
                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                    public final Object invoke() {
                        return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                    }
                };
                mVarA3.G(objN5);
            } else {
                objN5 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.e2
                    public final Object invoke() {
                        return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$7$0$0(function6, mobileOrderCartItemModel);
                    }
                };
                mVarA3.G(objN5);
            }
            androidx.compose.ui.e eVarJ5 = androidx.compose.foundation.z.j(eVarE12, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN5, 15, (Object) null);
            x2.d0 d0VarI9 = androidx.compose.foundation.layout.q.i(aVar12.o(), false);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF9 = mVarA3.f();
            androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarJ5);
            function0A2 = aVar13.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarI9, aVar13.e());
            z4.b(mVarA2, i0VarF9, aVar13.g());
            function2B2 = aVar13.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE13, aVar13.f());
            Function2<? super MobileOrderCartItemModel, ? super kp.e, Unit> function12 = function6;
            androidx.compose.ui.e eVarR5 = i3.r(aVar14, fH4);
            modifyIcon = mobileOrderCartItemModel.getSwipeToRemove().getModifyIcon();
            if (modifyIcon >= 0) {
            }
            throw new IllegalArgumentException("Invalid Char code: " + modifyIcon);
        }
        mVar2 = mVarA3;
        mVar2.n();
        function4 = function1;
        function5 = function3;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.g2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackground$lambda$8(mobileOrderCartItemModel, h8Var, function5, function4, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel, kp.e eVar) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "<unused var>");
        Intrinsics.checkNotNullParameter(eVar, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$1$0(MobileOrderCartItemModel mobileOrderCartItemModel) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$5$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$7$0$0(Function2 function2, MobileOrderCartItemModel mobileOrderCartItemModel) {
        function2.invoke(mobileOrderCartItemModel, kp.e.SWIPE_MODIFY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$7$2$0(Function1 function1, MobileOrderCartItemModel mobileOrderCartItemModel) {
        function1.invoke(mobileOrderCartItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackground$lambda$8(MobileOrderCartItemModel mobileOrderCartItemModel, h8 h8Var, Function2 function2, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        MobileOrderSwipeableCartItemBackground(mobileOrderCartItemModel, h8Var, function2, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileOrderSwipeableCartItemBackgroundPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(498361236);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(498361236, i, -1, "com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.MobileOrderSwipeableCartItemBackgroundPreview (MobileOrderSwipeableCartItemBackground.kt:192)");
            }
            MobileOrderCartItemModel mobileOrderCartItemModel = new MobileOrderCartItemModel(CollectionsKt.listOf("1"), "1", "1/3 lb Angus Cheeseburger", "$4.45", null, CollectionsKt.listOf(new MobileOrderCartItemModifierModel(null, "French Fries", null, 5, null)), null, null, new MobileOrderCartItemSummaryModel("1 Meal", "+ $3.18", null, 4, null), new SwipeToRemoveCopy(57610, "Modify", 58160, "Remove", 58155), new MobileOrderCartStepperModel(0, 0, 1, 58155, "1/3 lb Angus Cheeseburger", false, 34, null), "$4.45 times quantity 1", false, 208, null);
            h8 h8VarJ = vp.h.j((vp.j) null, (Function1) null, mVarA, 0, 3);
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.h2
                    public final Object invoke(Object obj) {
                        return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackgroundPreview$lambda$0$0((MobileOrderCartItemModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            MobileOrderSwipeableCartItemBackground(mobileOrderCartItemModel, h8VarJ, null, (Function1) objN, mVarA, 3072, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.cart.presentation.components.i2
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderSwipeableCartItemBackgroundKt.MobileOrderSwipeableCartItemBackgroundPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackgroundPreview$lambda$0$0(MobileOrderCartItemModel mobileOrderCartItemModel) {
        Intrinsics.checkNotNullParameter(mobileOrderCartItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderSwipeableCartItemBackgroundPreview$lambda$1(int i, n1.m mVar, int i2) {
        MobileOrderSwipeableCartItemBackgroundPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
