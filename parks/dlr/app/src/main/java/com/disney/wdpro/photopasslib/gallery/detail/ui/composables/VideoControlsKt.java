package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.VideoControlsUiState;
import com.disney.wdpro.photopasslib.ui.util.DateTimeFormatUtils;
import i1.de;
import i1.he;
import i1.jg;
import i1.nd;
import i1.wd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001a{\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u00072#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\u001fH\u0003¢\u0006\u0004\b \u0010!\u001a\u000f\u0010\"\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u000f\u0010$\u001a\u00020\u0005H\u0003¢\u0006\u0004\b$\u0010#\u001a\u000f\u0010%\u001a\u00020\u0005H\u0003¢\u0006\u0004\b%\u0010#¨\u0006'²\u0006\u0010\u0010&\u001a\u0004\u0018\u00010\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;", "state", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onSeekStart", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "positionMs", "onSeek", "onSeekEnd", "VideoControls", "(Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoControlsUiState;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "", "text", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/h;", "minWidth", "TimeLabel-BazWgJc", "(Ljava/lang/String;JFLandroidx/compose/ui/e;Ln1/m;II)V", "TimeLabel", "Li1/he;", "sliderState", "", "bufferedFraction", "VideoProgressTrack", "(Li1/he;FLn1/m;I)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsDimensions;", "videoControlsDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsDimensions;", "VideoControlsPreview", "(Ln1/m;I)V", "VideoControlsNotReadyPreview", "VideoControlsLongDurationPreview", "dragPositionMs", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoControls.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoControls.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,216:1\n1282#2,6:217\n1282#2,6:223\n1282#2,6:229\n1282#2,6:235\n1282#2,6:279\n1282#2,6:285\n1282#2,6:297\n1282#2,6:303\n75#3:241\n75#3:295\n99#4:242\n96#4,9:243\n106#4:294\n80#5,6:252\n87#5,3:267\n90#5,2:276\n94#5:293\n391#6,9:258\n400#6:278\n401#6,2:291\n4360#7,6:270\n1#8:296\n85#9:309\n117#9,2:310\n33#10:312\n53#11,3:313\n60#11:317\n60#11:320\n57#12:316\n57#12:319\n22#13:318\n22#13:321\n*S KotlinDebug\n*F\n+ 1 VideoControls.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoControlsKt\n*L\n47#1:217,6\n48#1:223,6\n49#1:229,6\n53#1:235,6\n74#1:279,6\n80#1:285,6\n142#1:297,6\n181#1:303,6\n56#1:241\n136#1:295\n59#1:242\n59#1:243,9\n59#1:294\n59#1:252,6\n59#1:267,3\n59#1:276,2\n59#1:293\n59#1:258,9\n59#1:278\n59#1:291,2\n59#1:270,6\n53#1:309\n53#1:310,2\n143#1:312\n143#1:313,3\n144#1:317\n145#1:320\n144#1:316\n145#1:319\n144#1:318\n145#1:321\n*E\n"})
public final class VideoControlsKt {
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: TimeLabel-BazWgJc, reason: not valid java name */
    private static final void m304TimeLabelBazWgJc(final String str, final long j, final float f, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        n1.m mVarA = mVar.A(817760671);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.x(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.u(f) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(817760671, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.TimeLabel (VideoControls.kt:113)");
                }
                mVar2 = mVarA;
                jg.j(str, androidx.compose.foundation.layout.i3.y(eVar3, f, 0.0f, 2, (Object) null), j, (p0.i3) null, x3.w.i(14), (n3.z) null, n3.e0.b.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, (i3 & 14) | 1597440 | ((i3 << 3) & 896), 0, 262056);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r2
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoControlsKt.TimeLabel_BazWgJc$lambda$0(str, j, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(817760671, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.TimeLabel (VideoControls.kt:113)");
            }
            mVar2 = mVarA;
            jg.j(str, androidx.compose.foundation.layout.i3.y(eVar3, f, 0.0f, 2, (Object) null), j, (p0.i3) null, x3.w.i(14), (n3.z) null, n3.e0.b.b(), (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, (i3 & 14) | 1597440 | ((i3 << 3) & 896), 0, 262056);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.r2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.TimeLabel_BazWgJc$lambda$0(str, j, f, eVar3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeLabel_BazWgJc$lambda$0(String str, long j, float f, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        m304TimeLabelBazWgJc(str, j, f, eVar, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:102:0x01be  */
    /* JADX WARN: Code duplicated, block: B:105:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:106:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:110:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:113:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:126:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:129:0x035b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0364  */
    /* JADX WARN: Code duplicated, block: B:134:0x0372  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:85:0x0111  */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:90:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x017f  */
    /* JADX WARN: Code duplicated, block: B:96:0x018b  */
    /* JADX WARN: Code duplicated, block: B:97:0x018f  */
    public static final void VideoControls(@NotNull VideoControlsUiState videoControlsUiState, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable Function1<? super Long, Unit> function1, @Nullable Function1<? super Long, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        Function0<Unit> function3;
        int i5;
        int i6;
        Function1<? super Long, Unit> function4;
        int i7;
        int i8;
        Function1<? super Long, Unit> function5;
        int i9;
        boolean z;
        final VideoControlsUiState videoControlsUiState2;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function6;
        final Function1<? super Long, Unit> function7;
        final Function1<? super Long, Unit> function8;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final Function0<Unit> function9;
        Function1<? super Long, Unit> function10;
        Object objN;
        n1.m.a aVar;
        n1.b2 b2Var;
        Long lVideoControls$lambda$4;
        long currentPositionMs;
        final Function1<? super Long, Unit> function11;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        final Function1<? super Long, Unit> function12;
        Function2 function2B;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objN2;
        final n1.b2 b2Var2;
        boolean z5;
        Object objN3;
        Object objN4;
        Object objN5;
        Object objN6;
        Intrinsics.checkNotNullParameter(videoControlsUiState, "state");
        n1.m mVarA2 = mVar.A(821192105);
        if ((i & 6) == 0) {
            i3 = (mVarA2.changed(videoControlsUiState) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function3 = function0;
                    if (mVarA2.P(function3)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function4 = function1;
                        if (mVarA2.P(function4)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            function5 = function2;
                            if (mVarA2.P(function5)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (mVarA2.e(z, i3 & 1)) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i4 != 0) {
                                objN6 = mVarA2.N();
                                if (objN6 == n1.m.a.a()) {
                                    objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    mVarA2.G(objN6);
                                }
                                function9 = (Function0) objN6;
                            } else {
                                function9 = function3;
                            }
                            if (i6 != 0) {
                                objN5 = mVarA2.N();
                                if (objN5 == n1.m.a.a()) {
                                    objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                        public final Object invoke(Object obj) {
                                            return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                        }
                                    };
                                    mVarA2.G(objN5);
                                }
                                function10 = (Function1) objN5;
                            } else {
                                function10 = function4;
                            }
                            if (i8 != 0) {
                                objN4 = mVarA2.N();
                                if (objN4 == n1.m.a.a()) {
                                    objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                        public final Object invoke(Object obj) {
                                            return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                        }
                                    };
                                    mVarA2.G(objN4);
                                }
                                function5 = (Function1) objN4;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                            }
                            objN = mVarA2.N();
                            aVar = n1.m.a;
                            if (objN == aVar.a()) {
                                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                                mVarA2.G(objN);
                            }
                            b2Var = (n1.b2) objN;
                            lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                            if (lVideoControls$lambda$4 != null) {
                                currentPositionMs = lVideoControls$lambda$4.longValue();
                            } else {
                                currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                            }
                            function11 = function10;
                            long j = currentPositionMs;
                            androidx.compose.ui.e eVar5 = eVar4;
                            long jCoerceAtLeast = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                            Context context = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                            VideoControlsDimensions videoControlsDimensions = videoControlsDimensions(mVarA2, 0);
                            androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(eVar5, DetailViewTestTags.VIDEO_CONTROLS);
                            x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                            n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                            z2.g.a aVar2 = z2.g.k0;
                            function0A = aVar2.a();
                            if (mVarA2.B() == null) {
                                n1.h.d();
                            }
                            mVarA2.k();
                            if (mVarA2.z()) {
                                mVarA2.T(function0A);
                            } else {
                                mVarA2.g();
                            }
                            mVarA = z4.a(mVarA2);
                            function12 = function5;
                            z4.b(mVarA, d0VarB, aVar2.e());
                            z4.b(mVarA, i0VarF, aVar2.g());
                            function2B = aVar2.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE, aVar2.f());
                            androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                            DateTimeFormatUtils dateTimeFormatUtils = DateTimeFormatUtils.INSTANCE;
                            String time = dateTimeFormatUtils.formatTime(context, (int) j);
                            long jA = e3.a.a(R.color.pp_white, mVarA2, 0);
                            androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                            m304TimeLabelBazWgJc(time, jA, videoControlsDimensions.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar3, videoControlsDimensions.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                            float f = j;
                            ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast, 1.0f));
                            boolean zIsEnabled = videoControlsUiState.isEnabled();
                            nd ndVarS = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                            androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var, aVar3, 1.0f, false, 2, (Object) null), videoControlsDimensions.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                            if ((i3 & 896) == 256) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((i3 & 7168) == 2048) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            z4 = z3 | z2;
                            objN2 = mVarA2.N();
                            if (!z4 || objN2 == aVar.a()) {
                                b2Var2 = b2Var;
                                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                    }
                                };
                                mVarA2.G(objN2);
                            } else {
                                b2Var2 = b2Var;
                            }
                            Function1 function13 = (Function1) objN2;
                            if ((i3 & 57344) == 16384) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z5 || objN3 == aVar.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                    public final Object invoke() {
                                        return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            videoControlsUiState2 = videoControlsUiState;
                            de.g(f, function13, eVarA2, zIsEnabled, (Function0) objN3, ndVarS, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            }, mVarA2, 54), closedFloatingPointRangeRangeTo, mVarA2, 805306368, 0, 448);
                            mVarA2 = mVarA2;
                            m304TimeLabelBazWgJc(dateTimeFormatUtils.formatTime(context, (int) jCoerceAtLeast), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, 0.0f, videoControlsDimensions.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                            mVarA2.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            function8 = function11;
                            function6 = function9;
                            eVar3 = eVar5;
                            function7 = function12;
                        } else {
                            videoControlsUiState2 = videoControlsUiState;
                            mVarA2.n();
                            eVar3 = eVar2;
                            function6 = function3;
                            function7 = function5;
                            function8 = function4;
                        }
                        w3VarC = mVarA2.C();
                        if (w3VarC != null) {
                            final VideoControlsUiState videoControlsUiState3 = videoControlsUiState2;
                            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                                public final Object invoke(Object obj, Object obj2) {
                                    return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState3, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    function5 = function2;
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN6);
                            }
                            function9 = (Function0) objN6;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objN5 = mVarA2.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN5);
                            }
                            function10 = (Function1) objN5;
                        } else {
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function5 = (Function1) objN4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                        if (lVideoControls$lambda$4 != null) {
                            currentPositionMs = lVideoControls$lambda$4.longValue();
                        } else {
                            currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                        }
                        function11 = function10;
                        long j2 = currentPositionMs;
                        androidx.compose.ui.e eVar6 = eVar4;
                        long jCoerceAtLeast2 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                        Context context2 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                        VideoControlsDimensions videoControlsDimensions2 = videoControlsDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(eVar6, DetailViewTestTags.VIDEO_CONTROLS);
                        x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA3);
                        z2.g.a aVar4 = z2.g.k0;
                        function0A = aVar4.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        function12 = function5;
                        z4.b(mVarA, d0VarB2, aVar4.e());
                        z4.b(mVarA, i0VarF2, aVar4.g());
                        function2B = aVar4.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE2, aVar4.f());
                        androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                        DateTimeFormatUtils dateTimeFormatUtils2 = DateTimeFormatUtils.INSTANCE;
                        String time2 = dateTimeFormatUtils2.formatTime(context2, (int) j2);
                        long jA2 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                        m304TimeLabelBazWgJc(time2, jA2, videoControlsDimensions2.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar5, videoControlsDimensions2.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                        float f2 = j2;
                        ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast2, 1.0f));
                        boolean zIsEnabled2 = videoControlsUiState.isEnabled();
                        nd ndVarS2 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                        androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var2, aVar5, 1.0f, false, 2, (Object) null), videoControlsDimensions2.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                        if ((i3 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objN2 = mVarA2.N();
                        if (z4) {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        Function1 function14 = (Function1) objN2;
                        if ((i3 & 57344) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z5) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        videoControlsUiState2 = videoControlsUiState;
                        de.g(f2, function14, eVarA4, zIsEnabled2, (Function0) objN3, ndVarS2, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), closedFloatingPointRangeRangeTo2, mVarA2, 805306368, 0, 448);
                        mVarA2 = mVarA2;
                        m304TimeLabelBazWgJc(dateTimeFormatUtils2.formatTime(context2, (int) jCoerceAtLeast2), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions2.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar5, 0.0f, 0.0f, videoControlsDimensions2.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function11;
                        function6 = function9;
                        eVar3 = eVar6;
                        function7 = function12;
                    } else {
                        videoControlsUiState2 = videoControlsUiState;
                        mVarA2.n();
                        eVar3 = eVar2;
                        function6 = function3;
                        function7 = function5;
                        function8 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final VideoControlsUiState videoControlsUiState4 = videoControlsUiState2;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState4, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function4 = function1;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN6);
                            }
                            function9 = (Function0) objN6;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objN5 = mVarA2.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN5);
                            }
                            function10 = (Function1) objN5;
                        } else {
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function5 = (Function1) objN4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                        if (lVideoControls$lambda$4 != null) {
                            currentPositionMs = lVideoControls$lambda$4.longValue();
                        } else {
                            currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                        }
                        function11 = function10;
                        long j3 = currentPositionMs;
                        androidx.compose.ui.e eVar7 = eVar4;
                        long jCoerceAtLeast3 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                        Context context3 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                        VideoControlsDimensions videoControlsDimensions3 = videoControlsDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA5 = androidx.compose.ui.platform.x2.a(eVar7, DetailViewTestTags.VIDEO_CONTROLS);
                        x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarA5);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A = aVar6.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        function12 = function5;
                        z4.b(mVarA, d0VarB3, aVar6.e());
                        z4.b(mVarA, i0VarF3, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE3, aVar6.f());
                        androidx.compose.foundation.layout.g3 g3Var3 = androidx.compose.foundation.layout.g3.a;
                        DateTimeFormatUtils dateTimeFormatUtils3 = DateTimeFormatUtils.INSTANCE;
                        String time3 = dateTimeFormatUtils3.formatTime(context3, (int) j3);
                        long jA3 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        androidx.compose.ui.e.a aVar7 = androidx.compose.ui.e.a;
                        m304TimeLabelBazWgJc(time3, jA3, videoControlsDimensions3.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar7, videoControlsDimensions3.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                        float f3 = j3;
                        ClosedFloatingPointRange closedFloatingPointRangeRangeTo3 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast3, 1.0f));
                        boolean zIsEnabled3 = videoControlsUiState.isEnabled();
                        nd ndVarS3 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                        androidx.compose.ui.e eVarA6 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var3, aVar7, 1.0f, false, 2, (Object) null), videoControlsDimensions3.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                        if ((i3 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objN2 = mVarA2.N();
                        if (z4) {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        Function1 function15 = (Function1) objN2;
                        if ((i3 & 57344) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z5) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        videoControlsUiState2 = videoControlsUiState;
                        de.g(f3, function15, eVarA6, zIsEnabled3, (Function0) objN3, ndVarS3, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), closedFloatingPointRangeRangeTo3, mVarA2, 805306368, 0, 448);
                        mVarA2 = mVarA2;
                        m304TimeLabelBazWgJc(dateTimeFormatUtils3.formatTime(context3, (int) jCoerceAtLeast3), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions3.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar7, 0.0f, 0.0f, videoControlsDimensions3.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function11;
                        function6 = function9;
                        eVar3 = eVar7;
                        function7 = function12;
                    } else {
                        videoControlsUiState2 = videoControlsUiState;
                        mVarA2.n();
                        eVar3 = eVar2;
                        function6 = function3;
                        function7 = function5;
                        function8 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final VideoControlsUiState videoControlsUiState5 = videoControlsUiState2;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState5, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j4 = currentPositionMs;
                    androidx.compose.ui.e eVar8 = eVar4;
                    long jCoerceAtLeast4 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context4 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions4 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA7 = androidx.compose.ui.platform.x2.a(eVar8, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarA7);
                    z2.g.a aVar8 = z2.g.k0;
                    function0A = aVar8.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB4, aVar8.e());
                    z4.b(mVarA, i0VarF4, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar8.f());
                    androidx.compose.foundation.layout.g3 g3Var4 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils4 = DateTimeFormatUtils.INSTANCE;
                    String time4 = dateTimeFormatUtils4.formatTime(context4, (int) j4);
                    long jA4 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time4, jA4, videoControlsDimensions4.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar9, videoControlsDimensions4.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f4 = j4;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo4 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast4, 1.0f));
                    boolean zIsEnabled4 = videoControlsUiState.isEnabled();
                    nd ndVarS4 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA8 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var4, aVar9, 1.0f, false, 2, (Object) null), videoControlsDimensions4.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function16 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f4, function16, eVarA8, zIsEnabled4, (Function0) objN3, ndVarS4, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo4, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils4.formatTime(context4, (int) jCoerceAtLeast4), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions4.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, 0.0f, videoControlsDimensions4.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar8;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState6 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState6, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function3 = function0;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (mVarA2.P(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN6);
                            }
                            function9 = (Function0) objN6;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objN5 = mVarA2.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN5);
                            }
                            function10 = (Function1) objN5;
                        } else {
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function5 = (Function1) objN4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                        if (lVideoControls$lambda$4 != null) {
                            currentPositionMs = lVideoControls$lambda$4.longValue();
                        } else {
                            currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                        }
                        function11 = function10;
                        long j5 = currentPositionMs;
                        androidx.compose.ui.e eVar9 = eVar4;
                        long jCoerceAtLeast5 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                        Context context5 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                        VideoControlsDimensions videoControlsDimensions5 = videoControlsDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA9 = androidx.compose.ui.platform.x2.a(eVar9, DetailViewTestTags.VIDEO_CONTROLS);
                        x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarA9);
                        z2.g.a aVar10 = z2.g.k0;
                        function0A = aVar10.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        function12 = function5;
                        z4.b(mVarA, d0VarB5, aVar10.e());
                        z4.b(mVarA, i0VarF5, aVar10.g());
                        function2B = aVar10.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE5, aVar10.f());
                        androidx.compose.foundation.layout.g3 g3Var5 = androidx.compose.foundation.layout.g3.a;
                        DateTimeFormatUtils dateTimeFormatUtils5 = DateTimeFormatUtils.INSTANCE;
                        String time5 = dateTimeFormatUtils5.formatTime(context5, (int) j5);
                        long jA5 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                        m304TimeLabelBazWgJc(time5, jA5, videoControlsDimensions5.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar11, videoControlsDimensions5.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                        float f5 = j5;
                        ClosedFloatingPointRange closedFloatingPointRangeRangeTo5 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast5, 1.0f));
                        boolean zIsEnabled5 = videoControlsUiState.isEnabled();
                        nd ndVarS5 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                        androidx.compose.ui.e eVarA10 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var5, aVar11, 1.0f, false, 2, (Object) null), videoControlsDimensions5.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                        if ((i3 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objN2 = mVarA2.N();
                        if (z4) {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        Function1 function17 = (Function1) objN2;
                        if ((i3 & 57344) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z5) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        videoControlsUiState2 = videoControlsUiState;
                        de.g(f5, function17, eVarA10, zIsEnabled5, (Function0) objN3, ndVarS5, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), closedFloatingPointRangeRangeTo5, mVarA2, 805306368, 0, 448);
                        mVarA2 = mVarA2;
                        m304TimeLabelBazWgJc(dateTimeFormatUtils5.formatTime(context5, (int) jCoerceAtLeast5), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions5.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar11, 0.0f, 0.0f, videoControlsDimensions5.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function11;
                        function6 = function9;
                        eVar3 = eVar9;
                        function7 = function12;
                    } else {
                        videoControlsUiState2 = videoControlsUiState;
                        mVarA2.n();
                        eVar3 = eVar2;
                        function6 = function3;
                        function7 = function5;
                        function8 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final VideoControlsUiState videoControlsUiState7 = videoControlsUiState2;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState7, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j6 = currentPositionMs;
                    androidx.compose.ui.e eVar10 = eVar4;
                    long jCoerceAtLeast6 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context6 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions6 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA11 = androidx.compose.ui.platform.x2.a(eVar10, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarA11);
                    z2.g.a aVar12 = z2.g.k0;
                    function0A = aVar12.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB6, aVar12.e());
                    z4.b(mVarA, i0VarF6, aVar12.g());
                    function2B = aVar12.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE6, aVar12.f());
                    androidx.compose.foundation.layout.g3 g3Var6 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils6 = DateTimeFormatUtils.INSTANCE;
                    String time6 = dateTimeFormatUtils6.formatTime(context6, (int) j6);
                    long jA6 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar13 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time6, jA6, videoControlsDimensions6.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar13, videoControlsDimensions6.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f6 = j6;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo6 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast6, 1.0f));
                    boolean zIsEnabled6 = videoControlsUiState.isEnabled();
                    nd ndVarS6 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA12 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var6, aVar13, 1.0f, false, 2, (Object) null), videoControlsDimensions6.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function18 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f6, function18, eVarA12, zIsEnabled6, (Function0) objN3, ndVarS6, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo6, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils6.formatTime(context6, (int) jCoerceAtLeast6), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions6.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar13, 0.0f, 0.0f, videoControlsDimensions6.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar10;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState8 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState8, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function1;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j7 = currentPositionMs;
                    androidx.compose.ui.e eVar11 = eVar4;
                    long jCoerceAtLeast7 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context7 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions7 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA13 = androidx.compose.ui.platform.x2.a(eVar11, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarA13);
                    z2.g.a aVar14 = z2.g.k0;
                    function0A = aVar14.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB7, aVar14.e());
                    z4.b(mVarA, i0VarF7, aVar14.g());
                    function2B = aVar14.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar14.f());
                    androidx.compose.foundation.layout.g3 g3Var7 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils7 = DateTimeFormatUtils.INSTANCE;
                    String time7 = dateTimeFormatUtils7.formatTime(context7, (int) j7);
                    long jA7 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time7, jA7, videoControlsDimensions7.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar15, videoControlsDimensions7.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f7 = j7;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo7 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast7, 1.0f));
                    boolean zIsEnabled7 = videoControlsUiState.isEnabled();
                    nd ndVarS7 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA14 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var7, aVar15, 1.0f, false, 2, (Object) null), videoControlsDimensions7.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function19 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f7, function19, eVarA14, zIsEnabled7, (Function0) objN3, ndVarS7, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo7, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils7.formatTime(context7, (int) jCoerceAtLeast7), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions7.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar15, 0.0f, 0.0f, videoControlsDimensions7.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar11;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState9 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState9, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN6);
                    }
                    function9 = (Function0) objN6;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA2.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    function10 = (Function1) objN5;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function5 = (Function1) objN4;
                }
                if (n1.w.P()) {
                    n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                if (lVideoControls$lambda$4 != null) {
                    currentPositionMs = lVideoControls$lambda$4.longValue();
                } else {
                    currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                }
                function11 = function10;
                long j8 = currentPositionMs;
                androidx.compose.ui.e eVar12 = eVar4;
                long jCoerceAtLeast8 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                Context context8 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                VideoControlsDimensions videoControlsDimensions8 = videoControlsDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA15 = androidx.compose.ui.platform.x2.a(eVar12, DetailViewTestTags.VIDEO_CONTROLS);
                x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarA15);
                z2.g.a aVar16 = z2.g.k0;
                function0A = aVar16.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                function12 = function5;
                z4.b(mVarA, d0VarB8, aVar16.e());
                z4.b(mVarA, i0VarF8, aVar16.g());
                function2B = aVar16.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE8, aVar16.f());
                androidx.compose.foundation.layout.g3 g3Var8 = androidx.compose.foundation.layout.g3.a;
                DateTimeFormatUtils dateTimeFormatUtils8 = DateTimeFormatUtils.INSTANCE;
                String time8 = dateTimeFormatUtils8.formatTime(context8, (int) j8);
                long jA8 = e3.a.a(R.color.pp_white, mVarA2, 0);
                androidx.compose.ui.e.a aVar17 = androidx.compose.ui.e.a;
                m304TimeLabelBazWgJc(time8, jA8, videoControlsDimensions8.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar17, videoControlsDimensions8.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                float f8 = j8;
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo8 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast8, 1.0f));
                boolean zIsEnabled8 = videoControlsUiState.isEnabled();
                nd ndVarS8 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                androidx.compose.ui.e eVarA16 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var8, aVar17, 1.0f, false, 2, (Object) null), videoControlsDimensions8.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objN2 = mVarA2.N();
                if (z4) {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function1 function110 = (Function1) objN2;
                if ((i3 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN3 = mVarA2.N();
                if (z5) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                }
                videoControlsUiState2 = videoControlsUiState;
                de.g(f8, function110, eVarA16, zIsEnabled8, (Function0) objN3, ndVarS8, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), closedFloatingPointRangeRangeTo8, mVarA2, 805306368, 0, 448);
                mVarA2 = mVarA2;
                m304TimeLabelBazWgJc(dateTimeFormatUtils8.formatTime(context8, (int) jCoerceAtLeast8), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions8.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar17, 0.0f, 0.0f, videoControlsDimensions8.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function6 = function9;
                eVar3 = eVar12;
                function7 = function12;
            } else {
                videoControlsUiState2 = videoControlsUiState;
                mVarA2.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function5;
                function8 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final VideoControlsUiState videoControlsUiState10 = videoControlsUiState2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState10, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function3 = function0;
                if (mVarA2.P(function3)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (mVarA2.P(function4)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (mVarA2.P(function5)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA2.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN6 = mVarA2.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA2.G(objN6);
                            }
                            function9 = (Function0) objN6;
                        } else {
                            function9 = function3;
                        }
                        if (i6 != 0) {
                            objN5 = mVarA2.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN5);
                            }
                            function10 = (Function1) objN5;
                        } else {
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objN4 = mVarA2.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                    public final Object invoke(Object obj) {
                                        return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                    }
                                };
                                mVarA2.G(objN4);
                            }
                            function5 = (Function1) objN4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                        }
                        objN = mVarA2.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                            mVarA2.G(objN);
                        }
                        b2Var = (n1.b2) objN;
                        lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                        if (lVideoControls$lambda$4 != null) {
                            currentPositionMs = lVideoControls$lambda$4.longValue();
                        } else {
                            currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                        }
                        function11 = function10;
                        long j9 = currentPositionMs;
                        androidx.compose.ui.e eVar13 = eVar4;
                        long jCoerceAtLeast9 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                        Context context9 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                        VideoControlsDimensions videoControlsDimensions9 = videoControlsDimensions(mVarA2, 0);
                        androidx.compose.ui.e eVarA17 = androidx.compose.ui.platform.x2.a(eVar13, DetailViewTestTags.VIDEO_CONTROLS);
                        x2.d0 d0VarB9 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                        n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarA17);
                        z2.g.a aVar18 = z2.g.k0;
                        function0A = aVar18.a();
                        if (mVarA2.B() == null) {
                            n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.z()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        function12 = function5;
                        z4.b(mVarA, d0VarB9, aVar18.e());
                        z4.b(mVarA, i0VarF9, aVar18.g());
                        function2B = aVar18.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE9, aVar18.f());
                        androidx.compose.foundation.layout.g3 g3Var9 = androidx.compose.foundation.layout.g3.a;
                        DateTimeFormatUtils dateTimeFormatUtils9 = DateTimeFormatUtils.INSTANCE;
                        String time9 = dateTimeFormatUtils9.formatTime(context9, (int) j9);
                        long jA9 = e3.a.a(R.color.pp_white, mVarA2, 0);
                        androidx.compose.ui.e.a aVar19 = androidx.compose.ui.e.a;
                        m304TimeLabelBazWgJc(time9, jA9, videoControlsDimensions9.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar19, videoControlsDimensions9.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                        float f9 = j9;
                        ClosedFloatingPointRange closedFloatingPointRangeRangeTo9 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast9, 1.0f));
                        boolean zIsEnabled9 = videoControlsUiState.isEnabled();
                        nd ndVarS9 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                        androidx.compose.ui.e eVarA18 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var9, aVar19, 1.0f, false, 2, (Object) null), videoControlsDimensions9.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                        if ((i3 & 896) == 256) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if ((i3 & 7168) == 2048) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | z2;
                        objN2 = mVarA2.N();
                        if (z4) {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        } else {
                            b2Var2 = b2Var;
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                                }
                            };
                            mVarA2.G(objN2);
                        }
                        Function1 function111 = (Function1) objN2;
                        if ((i3 & 57344) == 16384) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z5) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                                public final Object invoke() {
                                    return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        videoControlsUiState2 = videoControlsUiState;
                        de.g(f9, function111, eVarA18, zIsEnabled9, (Function0) objN3, ndVarS9, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA2, 54), closedFloatingPointRangeRangeTo9, mVarA2, 805306368, 0, 448);
                        mVarA2 = mVarA2;
                        m304TimeLabelBazWgJc(dateTimeFormatUtils9.formatTime(context9, (int) jCoerceAtLeast9), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions9.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar19, 0.0f, 0.0f, videoControlsDimensions9.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                        mVarA2.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function8 = function11;
                        function6 = function9;
                        eVar3 = eVar13;
                        function7 = function12;
                    } else {
                        videoControlsUiState2 = videoControlsUiState;
                        mVarA2.n();
                        eVar3 = eVar2;
                        function6 = function3;
                        function7 = function5;
                        function8 = function4;
                    }
                    w3VarC = mVarA2.C();
                    if (w3VarC != null) {
                        final VideoControlsUiState videoControlsUiState11 = videoControlsUiState2;
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                            public final Object invoke(Object obj, Object obj2) {
                                return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState11, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j10 = currentPositionMs;
                    androidx.compose.ui.e eVar14 = eVar4;
                    long jCoerceAtLeast10 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context10 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions10 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA19 = androidx.compose.ui.platform.x2.a(eVar14, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB10 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, eVarA19);
                    z2.g.a aVar110 = z2.g.k0;
                    function0A = aVar110.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB10, aVar110.e());
                    z4.b(mVarA, i0VarF10, aVar110.g());
                    function2B = aVar110.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE10, aVar110.f());
                    androidx.compose.foundation.layout.g3 g3Var10 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils10 = DateTimeFormatUtils.INSTANCE;
                    String time10 = dateTimeFormatUtils10.formatTime(context10, (int) j10);
                    long jA10 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar111 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time10, jA10, videoControlsDimensions10.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar111, videoControlsDimensions10.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f10 = j10;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo10 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast10, 1.0f));
                    boolean zIsEnabled10 = videoControlsUiState.isEnabled();
                    nd ndVarS10 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA110 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var10, aVar111, 1.0f, false, 2, (Object) null), videoControlsDimensions10.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function112 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f10, function112, eVarA110, zIsEnabled10, (Function0) objN3, ndVarS10, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo10, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils10.formatTime(context10, (int) jCoerceAtLeast10), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions10.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar111, 0.0f, 0.0f, videoControlsDimensions10.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar14;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState12 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState12, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function1;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j11 = currentPositionMs;
                    androidx.compose.ui.e eVar15 = eVar4;
                    long jCoerceAtLeast11 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context11 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions11 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA111 = androidx.compose.ui.platform.x2.a(eVar15, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB11 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, eVarA111);
                    z2.g.a aVar112 = z2.g.k0;
                    function0A = aVar112.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB11, aVar112.e());
                    z4.b(mVarA, i0VarF11, aVar112.g());
                    function2B = aVar112.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE11, aVar112.f());
                    androidx.compose.foundation.layout.g3 g3Var11 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils11 = DateTimeFormatUtils.INSTANCE;
                    String time11 = dateTimeFormatUtils11.formatTime(context11, (int) j11);
                    long jA11 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar113 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time11, jA11, videoControlsDimensions11.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar113, videoControlsDimensions11.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f11 = j11;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo11 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast11, 1.0f));
                    boolean zIsEnabled11 = videoControlsUiState.isEnabled();
                    nd ndVarS11 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA112 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var11, aVar113, 1.0f, false, 2, (Object) null), videoControlsDimensions11.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function113 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f11, function113, eVarA112, zIsEnabled11, (Function0) objN3, ndVarS11, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo11, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils11.formatTime(context11, (int) jCoerceAtLeast11), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions11.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar113, 0.0f, 0.0f, videoControlsDimensions11.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar15;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState13 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState13, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN6);
                    }
                    function9 = (Function0) objN6;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA2.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    function10 = (Function1) objN5;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function5 = (Function1) objN4;
                }
                if (n1.w.P()) {
                    n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                if (lVideoControls$lambda$4 != null) {
                    currentPositionMs = lVideoControls$lambda$4.longValue();
                } else {
                    currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                }
                function11 = function10;
                long j12 = currentPositionMs;
                androidx.compose.ui.e eVar16 = eVar4;
                long jCoerceAtLeast12 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                Context context12 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                VideoControlsDimensions videoControlsDimensions12 = videoControlsDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA113 = androidx.compose.ui.platform.x2.a(eVar16, DetailViewTestTags.VIDEO_CONTROLS);
                x2.d0 d0VarB12 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, eVarA113);
                z2.g.a aVar114 = z2.g.k0;
                function0A = aVar114.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                function12 = function5;
                z4.b(mVarA, d0VarB12, aVar114.e());
                z4.b(mVarA, i0VarF12, aVar114.g());
                function2B = aVar114.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE12, aVar114.f());
                androidx.compose.foundation.layout.g3 g3Var12 = androidx.compose.foundation.layout.g3.a;
                DateTimeFormatUtils dateTimeFormatUtils12 = DateTimeFormatUtils.INSTANCE;
                String time12 = dateTimeFormatUtils12.formatTime(context12, (int) j12);
                long jA12 = e3.a.a(R.color.pp_white, mVarA2, 0);
                androidx.compose.ui.e.a aVar115 = androidx.compose.ui.e.a;
                m304TimeLabelBazWgJc(time12, jA12, videoControlsDimensions12.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar115, videoControlsDimensions12.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                float f12 = j12;
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo12 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast12, 1.0f));
                boolean zIsEnabled12 = videoControlsUiState.isEnabled();
                nd ndVarS12 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                androidx.compose.ui.e eVarA114 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var12, aVar115, 1.0f, false, 2, (Object) null), videoControlsDimensions12.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objN2 = mVarA2.N();
                if (z4) {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function1 function114 = (Function1) objN2;
                if ((i3 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN3 = mVarA2.N();
                if (z5) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                }
                videoControlsUiState2 = videoControlsUiState;
                de.g(f12, function114, eVarA114, zIsEnabled12, (Function0) objN3, ndVarS12, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), closedFloatingPointRangeRangeTo12, mVarA2, 805306368, 0, 448);
                mVarA2 = mVarA2;
                m304TimeLabelBazWgJc(dateTimeFormatUtils12.formatTime(context12, (int) jCoerceAtLeast12), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions12.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar115, 0.0f, 0.0f, videoControlsDimensions12.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function6 = function9;
                eVar3 = eVar16;
                function7 = function12;
            } else {
                videoControlsUiState2 = videoControlsUiState;
                mVarA2.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function5;
                function8 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final VideoControlsUiState videoControlsUiState14 = videoControlsUiState2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState14, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function0;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function4 = function1;
                if (mVarA2.P(function4)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (mVarA2.P(function5)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA2.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA2.G(objN6);
                        }
                        function9 = (Function0) objN6;
                    } else {
                        function9 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA2.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        function10 = (Function1) objN5;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objN4 = mVarA2.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                                public final Object invoke(Object obj) {
                                    return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                                }
                            };
                            mVarA2.G(objN4);
                        }
                        function5 = (Function1) objN4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                    }
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (n1.b2) objN;
                    lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                    if (lVideoControls$lambda$4 != null) {
                        currentPositionMs = lVideoControls$lambda$4.longValue();
                    } else {
                        currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                    }
                    function11 = function10;
                    long j13 = currentPositionMs;
                    androidx.compose.ui.e eVar17 = eVar4;
                    long jCoerceAtLeast13 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                    Context context13 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                    VideoControlsDimensions videoControlsDimensions13 = videoControlsDimensions(mVarA2, 0);
                    androidx.compose.ui.e eVarA115 = androidx.compose.ui.platform.x2.a(eVar17, DetailViewTestTags.VIDEO_CONTROLS);
                    x2.d0 d0VarB13 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, eVarA115);
                    z2.g.a aVar116 = z2.g.k0;
                    function0A = aVar116.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    function12 = function5;
                    z4.b(mVarA, d0VarB13, aVar116.e());
                    z4.b(mVarA, i0VarF13, aVar116.g());
                    function2B = aVar116.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar116.f());
                    androidx.compose.foundation.layout.g3 g3Var13 = androidx.compose.foundation.layout.g3.a;
                    DateTimeFormatUtils dateTimeFormatUtils13 = DateTimeFormatUtils.INSTANCE;
                    String time13 = dateTimeFormatUtils13.formatTime(context13, (int) j13);
                    long jA13 = e3.a.a(R.color.pp_white, mVarA2, 0);
                    androidx.compose.ui.e.a aVar117 = androidx.compose.ui.e.a;
                    m304TimeLabelBazWgJc(time13, jA13, videoControlsDimensions13.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar117, videoControlsDimensions13.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                    float f13 = j13;
                    ClosedFloatingPointRange closedFloatingPointRangeRangeTo13 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast13, 1.0f));
                    boolean zIsEnabled13 = videoControlsUiState.isEnabled();
                    nd ndVarS13 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                    androidx.compose.ui.e eVarA116 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var13, aVar117, 1.0f, false, 2, (Object) null), videoControlsDimensions13.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                    if ((i3 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i3 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | z2;
                    objN2 = mVarA2.N();
                    if (z4) {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    } else {
                        b2Var2 = b2Var;
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                            }
                        };
                        mVarA2.G(objN2);
                    }
                    Function1 function115 = (Function1) objN2;
                    if ((i3 & 57344) == 16384) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z5) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                            public final Object invoke() {
                                return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    videoControlsUiState2 = videoControlsUiState;
                    de.g(f13, function115, eVarA116, zIsEnabled13, (Function0) objN3, ndVarS13, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA2, 54), closedFloatingPointRangeRangeTo13, mVarA2, 805306368, 0, 448);
                    mVarA2 = mVarA2;
                    m304TimeLabelBazWgJc(dateTimeFormatUtils13.formatTime(context13, (int) jCoerceAtLeast13), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions13.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar117, 0.0f, 0.0f, videoControlsDimensions13.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function8 = function11;
                    function6 = function9;
                    eVar3 = eVar17;
                    function7 = function12;
                } else {
                    videoControlsUiState2 = videoControlsUiState;
                    mVarA2.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function5;
                    function8 = function4;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final VideoControlsUiState videoControlsUiState15 = videoControlsUiState2;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState15, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN6);
                    }
                    function9 = (Function0) objN6;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA2.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    function10 = (Function1) objN5;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function5 = (Function1) objN4;
                }
                if (n1.w.P()) {
                    n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                if (lVideoControls$lambda$4 != null) {
                    currentPositionMs = lVideoControls$lambda$4.longValue();
                } else {
                    currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                }
                function11 = function10;
                long j14 = currentPositionMs;
                androidx.compose.ui.e eVar18 = eVar4;
                long jCoerceAtLeast14 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                Context context14 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                VideoControlsDimensions videoControlsDimensions14 = videoControlsDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA117 = androidx.compose.ui.platform.x2.a(eVar18, DetailViewTestTags.VIDEO_CONTROLS);
                x2.d0 d0VarB14 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, eVarA117);
                z2.g.a aVar118 = z2.g.k0;
                function0A = aVar118.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                function12 = function5;
                z4.b(mVarA, d0VarB14, aVar118.e());
                z4.b(mVarA, i0VarF14, aVar118.g());
                function2B = aVar118.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE14, aVar118.f());
                androidx.compose.foundation.layout.g3 g3Var14 = androidx.compose.foundation.layout.g3.a;
                DateTimeFormatUtils dateTimeFormatUtils14 = DateTimeFormatUtils.INSTANCE;
                String time14 = dateTimeFormatUtils14.formatTime(context14, (int) j14);
                long jA14 = e3.a.a(R.color.pp_white, mVarA2, 0);
                androidx.compose.ui.e.a aVar119 = androidx.compose.ui.e.a;
                m304TimeLabelBazWgJc(time14, jA14, videoControlsDimensions14.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar119, videoControlsDimensions14.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                float f14 = j14;
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo14 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast14, 1.0f));
                boolean zIsEnabled14 = videoControlsUiState.isEnabled();
                nd ndVarS14 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                androidx.compose.ui.e eVarA118 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var14, aVar119, 1.0f, false, 2, (Object) null), videoControlsDimensions14.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objN2 = mVarA2.N();
                if (z4) {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function1 function116 = (Function1) objN2;
                if ((i3 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN3 = mVarA2.N();
                if (z5) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                }
                videoControlsUiState2 = videoControlsUiState;
                de.g(f14, function116, eVarA118, zIsEnabled14, (Function0) objN3, ndVarS14, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), closedFloatingPointRangeRangeTo14, mVarA2, 805306368, 0, 448);
                mVarA2 = mVarA2;
                m304TimeLabelBazWgJc(dateTimeFormatUtils14.formatTime(context14, (int) jCoerceAtLeast14), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions14.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar119, 0.0f, 0.0f, videoControlsDimensions14.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function6 = function9;
                eVar3 = eVar18;
                function7 = function12;
            } else {
                videoControlsUiState2 = videoControlsUiState;
                mVarA2.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function5;
                function8 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final VideoControlsUiState videoControlsUiState16 = videoControlsUiState2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState16, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function1;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                function5 = function2;
                if (mVarA2.P(function5)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA2.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA2.G(objN6);
                    }
                    function9 = (Function0) objN6;
                } else {
                    function9 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA2.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    function10 = (Function1) objN5;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objN4 = mVarA2.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                            public final Object invoke(Object obj) {
                                return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    function5 = (Function1) objN4;
                }
                if (n1.w.P()) {
                    n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (n1.b2) objN;
                lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
                if (lVideoControls$lambda$4 != null) {
                    currentPositionMs = lVideoControls$lambda$4.longValue();
                } else {
                    currentPositionMs = videoControlsUiState.getCurrentPositionMs();
                }
                function11 = function10;
                long j15 = currentPositionMs;
                androidx.compose.ui.e eVar19 = eVar4;
                long jCoerceAtLeast15 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
                Context context15 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
                VideoControlsDimensions videoControlsDimensions15 = videoControlsDimensions(mVarA2, 0);
                androidx.compose.ui.e eVarA119 = androidx.compose.ui.platform.x2.a(eVar19, DetailViewTestTags.VIDEO_CONTROLS);
                x2.d0 d0VarB15 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, eVarA119);
                z2.g.a aVar1110 = z2.g.k0;
                function0A = aVar1110.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                function12 = function5;
                z4.b(mVarA, d0VarB15, aVar1110.e());
                z4.b(mVarA, i0VarF15, aVar1110.g());
                function2B = aVar1110.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE15, aVar1110.f());
                androidx.compose.foundation.layout.g3 g3Var15 = androidx.compose.foundation.layout.g3.a;
                DateTimeFormatUtils dateTimeFormatUtils15 = DateTimeFormatUtils.INSTANCE;
                String time15 = dateTimeFormatUtils15.formatTime(context15, (int) j15);
                long jA15 = e3.a.a(R.color.pp_white, mVarA2, 0);
                androidx.compose.ui.e.a aVar1111 = androidx.compose.ui.e.a;
                m304TimeLabelBazWgJc(time15, jA15, videoControlsDimensions15.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar1111, videoControlsDimensions15.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
                float f15 = j15;
                ClosedFloatingPointRange closedFloatingPointRangeRangeTo15 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast15, 1.0f));
                boolean zIsEnabled15 = videoControlsUiState.isEnabled();
                nd ndVarS15 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
                androidx.compose.ui.e eVarA1110 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var15, aVar1111, 1.0f, false, 2, (Object) null), videoControlsDimensions15.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i3 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objN2 = mVarA2.N();
                if (z4) {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                } else {
                    b2Var2 = b2Var;
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                        }
                    };
                    mVarA2.G(objN2);
                }
                Function1 function117 = (Function1) objN2;
                if ((i3 & 57344) == 16384) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objN3 = mVarA2.N();
                if (z5) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                        public final Object invoke() {
                            return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                        }
                    };
                    mVarA2.G(objN3);
                }
                videoControlsUiState2 = videoControlsUiState;
                de.g(f15, function117, eVarA1110, zIsEnabled15, (Function0) objN3, ndVarS15, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA2, 54), closedFloatingPointRangeRangeTo15, mVarA2, 805306368, 0, 448);
                mVarA2 = mVarA2;
                m304TimeLabelBazWgJc(dateTimeFormatUtils15.formatTime(context15, (int) jCoerceAtLeast15), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions15.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar1111, 0.0f, 0.0f, videoControlsDimensions15.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function8 = function11;
                function6 = function9;
                eVar3 = eVar19;
                function7 = function12;
            } else {
                videoControlsUiState2 = videoControlsUiState;
                mVarA2.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function5;
                function8 = function4;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final VideoControlsUiState videoControlsUiState17 = videoControlsUiState2;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState17, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function5 = function2;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                objN6 = mVarA2.N();
                if (objN6 == n1.m.a.a()) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z2
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA2.G(objN6);
                }
                function9 = (Function0) objN6;
            } else {
                function9 = function3;
            }
            if (i6 != 0) {
                objN5 = mVarA2.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$1$0(((Long) obj).longValue());
                        }
                    };
                    mVarA2.G(objN5);
                }
                function10 = (Function1) objN5;
            } else {
                function10 = function4;
            }
            if (i8 != 0) {
                objN4 = mVarA2.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b3
                        public final Object invoke(Object obj) {
                            return VideoControlsKt.VideoControls$lambda$2$0(((Long) obj).longValue());
                        }
                    };
                    mVarA2.G(objN4);
                }
                function5 = (Function1) objN4;
            }
            if (n1.w.P()) {
                n1.w.Y(821192105, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls (VideoControls.kt:49)");
            }
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA2.G(objN);
            }
            b2Var = (n1.b2) objN;
            lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
            if (lVideoControls$lambda$4 != null) {
                currentPositionMs = lVideoControls$lambda$4.longValue();
            } else {
                currentPositionMs = videoControlsUiState.getCurrentPositionMs();
            }
            function11 = function10;
            long j16 = currentPositionMs;
            androidx.compose.ui.e eVar110 = eVar4;
            long jCoerceAtLeast16 = RangesKt.coerceAtLeast(videoControlsUiState.getDurationMs(), 0L);
            Context context16 = (Context) mVarA2.l(AndroidCompositionLocals_androidKt.g());
            VideoControlsDimensions videoControlsDimensions16 = videoControlsDimensions(mVarA2, 0);
            androidx.compose.ui.e eVarA1111 = androidx.compose.ui.platform.x2.a(eVar110, DetailViewTestTags.VIDEO_CONTROLS);
            x2.d0 d0VarB16 = androidx.compose.foundation.layout.c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, eVarA1111);
            z2.g.a aVar1112 = z2.g.k0;
            function0A = aVar1112.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            function12 = function5;
            z4.b(mVarA, d0VarB16, aVar1112.e());
            z4.b(mVarA, i0VarF16, aVar1112.g());
            function2B = aVar1112.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE16, aVar1112.f());
            androidx.compose.foundation.layout.g3 g3Var16 = androidx.compose.foundation.layout.g3.a;
            DateTimeFormatUtils dateTimeFormatUtils16 = DateTimeFormatUtils.INSTANCE;
            String time16 = dateTimeFormatUtils16.formatTime(context16, (int) j16);
            long jA16 = e3.a.a(R.color.pp_white, mVarA2, 0);
            androidx.compose.ui.e.a aVar1113 = androidx.compose.ui.e.a;
            m304TimeLabelBazWgJc(time16, jA16, videoControlsDimensions16.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar1113, videoControlsDimensions16.getLabelPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_CURRENT_TIME), mVarA2, 0, 0);
            float f16 = j16;
            ClosedFloatingPointRange closedFloatingPointRangeRangeTo16 = RangesKt.rangeTo(0.0f, RangesKt.coerceAtLeast(jCoerceAtLeast16, 1.0f));
            boolean zIsEnabled16 = videoControlsUiState.isEnabled();
            nd ndVarS16 = wd.a.s(e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, e3.a.a(R.color.pp_white, mVarA2, 0), 0L, 0L, 0L, 0L, mVarA2, 0, 6, 990);
            androidx.compose.ui.e eVarA1112 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.p(androidx.compose.foundation.layout.f3.d(g3Var16, aVar1113, 1.0f, false, 2, (Object) null), videoControlsDimensions16.getProgressMargin(), 0.0f, 2, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_SEEK_BAR);
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objN2 = mVarA2.N();
            if (z4) {
                b2Var2 = b2Var;
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                    public final Object invoke(Object obj) {
                        return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                    }
                };
                mVarA2.G(objN2);
            } else {
                b2Var2 = b2Var;
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c3
                    public final Object invoke(Object obj) {
                        return VideoControlsKt.VideoControls$lambda$6$0$0(function9, function11, b2Var2, ((Float) obj).floatValue());
                    }
                };
                mVarA2.G(objN2);
            }
            Function1 function118 = (Function1) objN2;
            if ((i3 & 57344) == 16384) {
                z5 = true;
            } else {
                z5 = false;
            }
            objN3 = mVarA2.N();
            if (z5) {
                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                    public final Object invoke() {
                        return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                    }
                };
                mVarA2.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d3
                    public final Object invoke() {
                        return VideoControlsKt.VideoControls$lambda$6$1$0(function12, b2Var2);
                    }
                };
                mVarA2.G(objN3);
            }
            videoControlsUiState2 = videoControlsUiState;
            de.g(f16, function118, eVarA1112, zIsEnabled16, (Function0) objN3, ndVarS16, (f0.m) null, 0, (Function3) null, v1.v.e(864073576, true, new Function3() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.s2
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VideoControlsKt.VideoControls$lambda$6$2(videoControlsUiState2, (he) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA2, 54), closedFloatingPointRangeRangeTo16, mVarA2, 805306368, 0, 448);
            mVarA2 = mVarA2;
            m304TimeLabelBazWgJc(dateTimeFormatUtils16.formatTime(context16, (int) jCoerceAtLeast16), e3.a.a(R.color.pp_media_detail_video_time_remain_text_color, mVarA2, 0), videoControlsDimensions16.getTimeLabelMinWidth(), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar1113, 0.0f, 0.0f, videoControlsDimensions16.getLabelPadding(), 0.0f, 11, (Object) null), DetailViewTestTags.VIDEO_CONTROLS_DURATION), mVarA2, 0, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function8 = function11;
            function6 = function9;
            eVar3 = eVar110;
            function7 = function12;
        } else {
            videoControlsUiState2 = videoControlsUiState;
            mVarA2.n();
            eVar3 = eVar2;
            function6 = function3;
            function7 = function5;
            function8 = function4;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final VideoControlsUiState videoControlsUiState18 = videoControlsUiState2;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.t2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.VideoControls$lambda$7(videoControlsUiState18, eVar3, function6, function8, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$1$0(long j) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$2$0(long j) {
        return Unit.INSTANCE;
    }

    private static final Long VideoControls$lambda$4(n1.b2<Long> b2Var) {
        return (Long) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$6$0$0(Function0 function0, Function1 function1, n1.b2 b2Var, float f) {
        if (VideoControls$lambda$4(b2Var) == null) {
            function0.invoke();
        }
        long j = (long) f;
        b2Var.setValue(Long.valueOf(j));
        function1.invoke(Long.valueOf(j));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$6$1$0(Function1 function1, n1.b2 b2Var) {
        Long lVideoControls$lambda$4 = VideoControls$lambda$4(b2Var);
        if (lVideoControls$lambda$4 != null) {
            function1.invoke(lVideoControls$lambda$4);
        }
        b2Var.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$6$2(VideoControlsUiState videoControlsUiState, he heVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(heVar, "sliderState");
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? mVar.changed(heVar) : mVar.P(heVar) ? 4 : 2;
        }
        if (mVar.e((i & 19) != 18, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(864073576, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControls.<anonymous>.<anonymous> (VideoControls.kt:90)");
            }
            VideoProgressTrack(heVar, videoControlsUiState.getBufferedPercentage() / 100.0f, mVar, (i & 14) | he.v);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControls$lambda$7(VideoControlsUiState videoControlsUiState, androidx.compose.ui.e eVar, Function0 function0, Function1 function1, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        VideoControls(videoControlsUiState, eVar, function0, function1, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void VideoControlsLongDurationPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1830064046);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1830064046, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsLongDurationPreview (VideoControls.kt:205)");
            }
            VideoControls(new VideoControlsUiState(3700000L, 7265000L, 70, true), null, null, null, null, mVarA, 0, 30);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.u2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.VideoControlsLongDurationPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControlsLongDurationPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoControlsLongDurationPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void VideoControlsNotReadyPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-887604274);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-887604274, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsNotReadyPreview (VideoControls.kt:199)");
            }
            VideoControls(new VideoControlsUiState(0L, 0L, 0, false, 7, null), null, null, null, null, mVarA, 0, 30);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.VideoControlsNotReadyPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControlsNotReadyPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoControlsNotReadyPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void VideoControlsPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(698692990);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(698692990, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoControlsPreview (VideoControls.kt:186)");
            }
            VideoControls(new VideoControlsUiState(45000L, 180000L, 40, true), null, null, null, null, mVarA, 0, 30);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.VideoControlsPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoControlsPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoControlsPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void VideoProgressTrack(final he heVar, final float f, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(548815576);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(heVar) : mVarA.P(heVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.u(f) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(548815576, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoProgressTrack (VideoControls.kt:130)");
            }
            final long jA = e3.a.a(R.color.pp_media_detail_video_secondary_progress, mVarA, 0);
            final long jA2 = e3.a.a(R.color.pp_media_detail_video_progress, mVarA, 0);
            final long jA3 = e3.a.a(R.color.pp_media_detail_video_buffer_progress, mVarA, 0);
            VideoControlsDimensions videoControlsDimensions = videoControlsDimensions(mVarA, 0);
            final float fT1 = ((x3.d) mVarA.l(androidx.compose.ui.platform.g1.f())).T1(videoControlsDimensions.getTrackCornerRadius());
            androidx.compose.ui.e eVarI = androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.h(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), videoControlsDimensions.getTrackHeight());
            boolean zU = mVarA.u(fT1) | ((i2 & 14) == 4 || ((i2 & 8) != 0 && mVarA.P(heVar))) | ((i2 & 112) == 32) | mVarA.x(jA) | mVarA.x(jA2) | mVarA.x(jA3);
            Object objN = mVarA.N();
            if (zU || objN == n1.m.a.a()) {
                Function1 function1 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v2
                    public final Object invoke(Object obj) {
                        return VideoControlsKt.VideoProgressTrack$lambda$1$0(fT1, heVar, f, jA, jA2, jA3, (j2.f) obj);
                    }
                };
                mVarA.G(function1);
                objN = function1;
            }
            androidx.compose.foundation.w.b(eVarI, (Function1) objN, mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w2
                public final Object invoke(Object obj, Object obj2) {
                    return VideoControlsKt.VideoProgressTrack$lambda$2(heVar, f, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoProgressTrack$lambda$1$0(float f, he heVar, float f2, long j, long j2, long j3, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        long jB = h2.a.b((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.b() >> 32)) * heVar.j();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() >> 32)) * RangesKt.coerceIn(f2, 0.0f, 1.0f);
        j2.f.T(fVar, j, 0L, 0L, jB, (j2.g) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, 246, (Object) null);
        if (fIntBitsToFloat > 0.0f) {
            j2.f.T(fVar, j2, 0L, h2.k.f(fVar.b(), fIntBitsToFloat, 0.0f, 2, (Object) null), jB, (j2.g) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, 242, (Object) null);
        }
        if (fIntBitsToFloat2 > 0.0f) {
            j2.f.T(fVar, j3, 0L, h2.k.f(fVar.b(), fIntBitsToFloat2, 0.0f, 2, (Object) null), jB, (j2.g) null, 0.0f, (androidx.compose.ui.graphics.j0) null, 0, 242, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoProgressTrack$lambda$2(he heVar, float f, int i, n1.m mVar, int i2) {
        VideoProgressTrack(heVar, f, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final VideoControlsDimensions videoControlsDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-738698495, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.videoControlsDimensions (VideoControls.kt:180)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new VideoControlsPortraitDimensions();
            mVar.G(objN);
        }
        VideoControlsPortraitDimensions videoControlsPortraitDimensions = (VideoControlsPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return videoControlsPortraitDimensions;
    }
}
