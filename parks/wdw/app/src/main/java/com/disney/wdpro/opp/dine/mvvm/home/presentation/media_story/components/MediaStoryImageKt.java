package com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components;

import android.view.View;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.theme.ThemeKt;
import d0.j1;
import d0.u0;
import d0.v0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.v4;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.t0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aÃ\u0001\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\r2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0019\u001a\u00020\u00132\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006 ²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", "imageContentDescription", "errorLoadUrl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderMediaStoryNavigationKt.MEDIA_STORY_CURRENT_STEPS, "totalSteps", "La0/b;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "La0/o;", "offsetX", "Ln1/b2;", "offsetY", "Lkotlinx/coroutines/p0;", "coroutineScope", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dragTapTime", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isProgressPaused", "displayStoryDetails", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorPlaceHolder", "touchEvent", "onPreviousArrow", "onNextArrow", "MediaStoryImage", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILa0/b;Ln1/b2;Lkotlinx/coroutines/p0;JLn1/b2;Ln1/b2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;III)V", "Lib/e$c;", "state", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaStoryImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,166:1\n1282#2,6:167\n1282#2,6:210\n1282#2,6:216\n1282#2,6:222\n1282#2,6:228\n1282#2,6:239\n1282#2,6:245\n70#3:173\n67#3,9:174\n77#3:237\n80#4,6:183\n87#4,3:198\n90#4,2:207\n94#4:236\n391#5,9:189\n400#5:209\n401#5,2:234\n4360#6,6:201\n75#7:238\n85#8:251\n*S KotlinDebug\n*F\n+ 1 MediaStoryImage.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/media_story/components/MediaStoryImageKt\n*L\n59#1:167,6\n67#1:210,6\n75#1:216,6\n89#1:222,6\n101#1:228,6\n117#1:239,6\n149#1:245,6\n61#1:173\n61#1:174,9\n61#1:237\n61#1:183,6\n61#1:198,3\n61#1:207,2\n61#1:236\n61#1:189,9\n61#1:209\n61#1:234,2\n61#1:201,6\n103#1:238\n104#1:251\n*E\n"})
public final class MediaStoryImageKt {
    public static final void MediaStoryImage(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @Nullable final String str2, @NotNull final String str3, final int i, final int i2, @NotNull final a0.b<Float, a0.o> bVar, @NotNull final b2<Float> b2Var, @NotNull final kotlinx.coroutines.p0 p0Var, final long j, @NotNull final b2<Boolean> b2Var2, @NotNull final b2<Boolean> b2Var3, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, final boolean z, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable n1.m mVar, final int i3, final int i4, final int i5) {
        androidx.compose.ui.e eVar2;
        int i6;
        int i7;
        int i8;
        int i9;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        n1.m mVar3;
        Object obj;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(str3, "errorLoadUrl");
        Intrinsics.checkNotNullParameter(bVar, "offsetX");
        Intrinsics.checkNotNullParameter(b2Var, "offsetY");
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(b2Var2, "isProgressPaused");
        Intrinsics.checkNotNullParameter(b2Var3, "displayStoryDetails");
        Intrinsics.checkNotNullParameter(function2, "errorPlaceHolder");
        Intrinsics.checkNotNullParameter(function0, "onPreviousArrow");
        Intrinsics.checkNotNullParameter(function1, "onNextArrow");
        n1.m mVarA = mVar.A(-483720687);
        int i10 = i5 & 1;
        if (i10 != 0) {
            eVar2 = eVar;
            i6 = i3 | 6;
        } else {
            eVar2 = eVar;
            if ((i3 & 6) == 0) {
                i6 = i3 | (mVarA.changed(eVar2) ? 4 : 2);
            } else {
                i6 = i3;
            }
        }
        if ((i3 & 48) == 0) {
            i6 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= mVarA.changed(str2) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= mVarA.changed(str3) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= mVarA.w(i) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= mVarA.w(i2) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= (i3 & 2097152) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= mVarA.changed(b2Var) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= mVarA.P(p0Var) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= mVarA.x(j) ? 536870912 : 268435456;
        }
        int i11 = i6;
        if ((i4 & 6) == 0) {
            i7 = i4 | (mVarA.changed(b2Var2) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= mVarA.changed(b2Var3) ? 32 : 16;
        }
        int i12 = i7;
        if ((i4 & 384) == 0) {
            i8 = i12 | (mVarA.P(function2) ? 256 : 128);
        } else {
            i8 = i12;
        }
        int i13 = i8;
        if ((i4 & 3072) == 0) {
            i9 = i13 | (mVarA.t(z) ? 2048 : 1024);
        } else {
            i9 = i13;
        }
        if ((i4 & 24576) == 0) {
            i9 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i9 |= mVarA.P(function1) ? 131072 : 65536;
        }
        int i14 = i9;
        if (mVarA.e(((i11 & 306783379) == 306783378 && (74899 & i14) == 74898) ? false : true, i11 & 1)) {
            androidx.compose.ui.e eVar4 = i10 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(-483720687, i11, i14, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImage (MediaStoryImage.kt:57)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var4 = (b2) objN;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar4);
            z2.g.a aVar2 = z2.g.k0;
            androidx.compose.ui.e eVar5 = eVar4;
            Function0 function0A = aVar2.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            androidx.compose.ui.e eVarD = i3.d(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            Unit unit = Unit.INSTANCE;
            int i15 = i11 & 29360128;
            boolean z2 = i15 == 8388608;
            Object objN2 = mVarA.N();
            if (z2 || objN2 == aVar.a()) {
                objN2 = new MediaStoryImageKt$MediaStoryImage$1$1$1(b2Var);
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarC = t0.c(eVarD, unit, (PointerInputEventHandler) objN2);
            j1 j1Var = j1.Horizontal;
            int i16 = i11 & 3670016;
            boolean zP = mVarA.P(p0Var) | (i16 == 1048576 || ((i11 & 2097152) != 0 && mVarA.P(bVar))) | (i15 == 8388608) | ((i11 & 1879048192) == 536870912) | ((i14 & 57344) == 16384) | ((i14 & 458752) == 131072);
            Object objN3 = mVarA.N();
            if (zP || objN3 == aVar.a()) {
                mVar3 = mVarA;
                continuation = null;
                obj = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.t
                    public final Object invoke(Object obj2) {
                        return MediaStoryImageKt.MediaStoryImage$lambda$1$1$0(p0Var, bVar, b2Var, j, function0, function1, ((Float) obj2).floatValue());
                    }
                };
                mVar3.G(obj);
            } else {
                mVar3 = mVarA;
                obj = objN3;
                continuation = null;
            }
            boolean z3 = false;
            v0 v0VarJ = u0.j((Function1) obj, mVar3, 0);
            boolean zP2 = mVar3.P((Object) r6);
            if (i16 == 1048576 || ((i11 & 2097152) != 0 && mVar3.P(bVar))) {
                z3 = true;
            }
            boolean z4 = zP2 | z3;
            Object objN4 = mVar3.N();
            if (z4 || objN4 == aVar.a()) {
                objN4 = new MediaStoryImageKt$MediaStoryImage$1$3$1(p0Var, r7, continuation);
                mVar3.G(objN4);
            }
            androidx.compose.ui.e eVarI = u0.i(eVarC, v0VarJ, j1Var, false, (f0.m) null, false, (Function3) null, (Function3) objN4, false, 188, (Object) null);
            Object objN5 = mVar3.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.u
                    public final Object invoke(Object obj2) {
                        return MediaStoryImageKt.MediaStoryImage$lambda$1$3$0((g3.g0) obj2);
                    }
                };
                mVar3.G(objN5);
            }
            n1.m mVar4 = mVar3;
            ib.v.a(str, (String) null, g3.u.c(eVarI, (Function1) objN5), (Function1) null, (Function1) null, (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, v1.v.e(-125818550, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.v
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return MediaStoryImageKt.MediaStoryImage$lambda$1$4(b2Var2, b2Var3, function2, str3, i, i2, b2Var4, z, str2, (ib.a0) obj2, (n1.m) obj3, ((Integer) obj4).intValue());
                }
            }, mVar3, 54), mVar4, ((i11 >> 3) & 14) | 48, 48, 2040);
            mVar2 = mVar4;
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.w
                public final Object invoke(Object obj2, Object obj3) {
                    return MediaStoryImageKt.MediaStoryImage$lambda$2(eVar3, str, str2, str3, i, i2, bVar, b2Var, p0Var, j, b2Var2, b2Var3, function2, z, function0, function1, i3, i4, i5, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryImage$lambda$1$1$0(kotlinx.coroutines.p0 p0Var, a0.b bVar, b2 b2Var, long j, Function0 function0, Function0 function1, float f) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new MediaStoryImageKt$MediaStoryImage$1$2$1$1(bVar, f, b2Var, j, function0, function1, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryImage$lambda$1$3$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MediaStoryImage$lambda$1$4(b2 b2Var, b2 b2Var2, Function2 function2, String str, int i, int i2, b2 b2Var3, boolean z, String str2, ib.a0 a0Var, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        int i4;
        View view;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(a0Var, "$this$SubcomposeAsyncImage");
        if ((i3 & 6) == 0) {
            i4 = i3 | (mVar.changed(a0Var) ? 4 : 2);
        } else {
            i4 = i3;
        }
        if (mVar.e((i4 & 19) != 18, i4 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-125818550, i4, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImage.<anonymous>.<anonymous> (MediaStoryImage.kt:102)");
            }
            View view2 = (View) mVar.l(AndroidCompositionLocals_androidKt.k());
            v4 v4VarA = j4.a(a0Var.c().x(), (CoroutineContext) null, mVar, 0, 1);
            ib.e.c cVarMediaStoryImage$lambda$1$4$0 = MediaStoryImage$lambda$1$4$0(v4VarA);
            if (cVarMediaStoryImage$lambda$1$4$0 instanceof ib.e.c.a) {
                mVar.s(1246202998);
                mVar.q();
            } else if (cVarMediaStoryImage$lambda$1$4$0 instanceof ib.e.c.b) {
                mVar.s(1246280684);
                b2Var.setValue(Boolean.TRUE);
                b2Var2.setValue(Boolean.FALSE);
                function2.invoke(mVar, 0);
                String strB = e3.h.b(R.string.mobile_order_media_story_count_images, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2)}, mVar, 0);
                Object value = b2Var3.getValue();
                boolean zP = mVar.P(view2) | mVar.changed(strB);
                Object objN = mVar.N();
                if (zP || objN == n1.m.a.a()) {
                    objN = new MediaStoryImageKt$MediaStoryImage$1$5$1$1(b2Var3, view2, strB, null);
                    mVar.G(objN);
                }
                z0.g(value, (Function2) objN, mVar, 0);
                mVar.q();
            } else if (cVarMediaStoryImage$lambda$1$4$0 instanceof ib.e.c.c) {
                mVar.s(1247063248);
                b2Var.setValue(Boolean.TRUE);
                b2Var2.setValue(Boolean.FALSE);
                iq.b.b(ThemeKt.getMediaStoryBackground(), androidx.compose.ui.graphics.i0.b.k(), mVar, 54);
                mVar.q();
            } else {
                if (!(cVarMediaStoryImage$lambda$1$4$0 instanceof ib.e.c.d)) {
                    mVar.s(-652536358);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(1247435186);
                if (!z) {
                    b2Var.setValue(Boolean.FALSE);
                }
                b2Var2.setValue(Boolean.TRUE);
                l2.d dVarC = MediaStoryImage$lambda$1$4$0(v4VarA).c();
                if (dVarC == null) {
                    mVar.s(1247618705);
                    mVar.q();
                    view = view2;
                    continuation = null;
                } else {
                    mVar.s(1247618706);
                    view = view2;
                    continuation = null;
                    ib.z.f(a0Var, (androidx.compose.ui.e) null, dVarC, (String) null, (b2.e) null, x2.h.a.d(), 0.0f, (androidx.compose.ui.graphics.j0) null, false, mVar, (i4 & 14) | 196608, 237);
                    mVar.q();
                }
                String strB2 = e3.h.b(R.string.mobile_order_media_story_count_images, new Object[]{str2 == null ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str2, Integer.valueOf(i), Integer.valueOf(i2)}, mVar, 0);
                Object value2 = b2Var3.getValue();
                boolean zP2 = mVar.P(view) | mVar.changed(strB2);
                Object objN2 = mVar.N();
                if (zP2 || objN2 == n1.m.a.a()) {
                    objN2 = new MediaStoryImageKt$MediaStoryImage$1$5$3$1(b2Var3, view, strB2, continuation);
                    mVar.G(objN2);
                }
                z0.g(value2, (Function2) objN2, mVar, 0);
                mVar.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final ib.e.c MediaStoryImage$lambda$1$4$0(v4<? extends ib.e.c> v4Var) {
        return (ib.e.c) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MediaStoryImage$lambda$2(androidx.compose.ui.e eVar, String str, String str2, String str3, int i, int i2, a0.b bVar, b2 b2Var, kotlinx.coroutines.p0 p0Var, long j, b2 b2Var2, b2 b2Var3, Function2 function2, boolean z, Function0 function0, Function0 function1, int i3, int i4, int i5, n1.m mVar, int i6) {
        MediaStoryImage(eVar, str, str2, str3, i, i2, bVar, b2Var, p0Var, j, b2Var2, b2Var3, function2, z, function0, function1, mVar, b3.a(i3 | 1), b3.a(i4), i5);
        return Unit.INSTANCE;
    }
}
