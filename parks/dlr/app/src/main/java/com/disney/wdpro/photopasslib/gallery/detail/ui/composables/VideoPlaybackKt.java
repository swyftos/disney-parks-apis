package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.detail.ui.model.VideoPlaybackUiState;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopasslib.ui.dashboard.PhotoPassDashboardManagerImpl;
import com.disney.wdpro.support.widget.ProgressWheel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001aY\u0010\u000b\u001a\u00020\u00072\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u000f\u0010\u0010\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0011\u001a\u000f\u0010\u0013\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0011\u001a\u000f\u0010\u0014\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, d2 = {"Landroidx/media3/exoplayer/ExoPlayer;", "player", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;", "state", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onPlayClick", "onPauseClick", "posterContent", "VideoPlayback", "(Landroidx/media3/exoplayer/ExoPlayer;Lcom/disney/wdpro/photopasslib/gallery/detail/ui/model/VideoPlaybackUiState;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackDimensions;", "videoPlaybackDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackDimensions;", "VideoPlaybackPosterPreview", "(Ln1/m;I)V", "VideoPlaybackBufferingPreview", "VideoPlaybackWatermarkedPausedPreview", "PlaceholderPoster", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoPlayback.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoPlayback.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,177:1\n1282#2,6:178\n1282#2,6:184\n1282#2,6:226\n1282#2,6:232\n1282#2,6:238\n1282#2,6:285\n1282#2,6:295\n70#3:190\n68#3,8:191\n70#3:244\n67#3,9:245\n77#3:284\n77#3:294\n80#4,6:199\n87#4,3:214\n90#4,2:223\n80#4,6:254\n87#4,3:269\n90#4,2:278\n94#4:283\n94#4:293\n391#5,9:205\n400#5:225\n391#5,9:260\n400#5,3:280\n401#5,2:291\n4360#6,6:217\n4360#6,6:272\n113#7:301\n113#7:302\n113#7:303\n*S KotlinDebug\n*F\n+ 1 VideoPlayback.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/VideoPlaybackKt\n*L\n45#1:178,6\n46#1:184,6\n59#1:226,6\n66#1:232,6\n65#1:238,6\n90#1:285,6\n129#1:295,6\n51#1:190\n51#1:191,8\n70#1:244\n70#1:245,9\n70#1:284\n51#1:294\n51#1:199,6\n51#1:214,3\n51#1:223,2\n70#1:254,6\n70#1:269,3\n70#1:278,2\n70#1:283\n51#1:293\n51#1:205,9\n51#1:225\n70#1:260,9\n70#1:280,3\n51#1:291,2\n51#1:217,6\n70#1:272,6\n137#1:301\n149#1:302\n161#1:303\n*E\n"})
public final class VideoPlaybackKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void PlaceholderPoster(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-21545914);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-21545914, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.PlaceholderPoster (VideoPlayback.kt:169)");
            }
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(androidx.compose.foundation.layout.i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.d(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e3
                public final Object invoke(Object obj, Object obj2) {
                    return VideoPlaybackKt.PlaceholderPoster$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PlaceholderPoster$lambda$0(int i, n1.m mVar, int i2) {
        PlaceholderPoster(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:106:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:108:0x022b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0237  */
    /* JADX WARN: Code duplicated, block: B:112:0x023b  */
    /* JADX WARN: Code duplicated, block: B:115:0x025a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0268  */
    /* JADX WARN: Code duplicated, block: B:120:0x028f  */
    /* JADX WARN: Code duplicated, block: B:123:0x029a  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:130:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:135:0x033d  */
    /* JADX WARN: Code duplicated, block: B:138:0x037f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0388  */
    /* JADX WARN: Code duplicated, block: B:143:0x0394  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    /* JADX WARN: Code duplicated, block: B:86:0x013d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0141  */
    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    /* JADX WARN: Code duplicated, block: B:92:0x016e  */
    /* JADX WARN: Code duplicated, block: B:95:0x019f  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b3  */
    public static final void VideoPlayback(@Nullable final ExoPlayer exoPlayer, @NotNull final VideoPlaybackUiState videoPlaybackUiState, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        Function0<Unit> function3;
        int i5;
        int i6;
        Function0<Unit> function4;
        int i7;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function5;
        final Function0<Unit> function6;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function7;
        Function0<Unit> function8;
        VideoPlaybackDimensions videoPlaybackDimensions;
        b2.e.a aVar;
        int iHashCode;
        z2.g.a aVar2;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.ui.e.a aVar3;
        Object objN;
        n1.m.a aVar4;
        Object objN2;
        boolean zP;
        Object objN3;
        int i8;
        Object objN4;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN5;
        Object objN6;
        int i9;
        Intrinsics.checkNotNullParameter(videoPlaybackUiState, "state");
        Intrinsics.checkNotNullParameter(function2, "posterContent");
        n1.m mVarA3 = mVar.A(-113620520);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(exoPlayer) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(videoPlaybackUiState) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function0;
                    if (mVarA3.P(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function4 = function1;
                        if (mVarA3.P(function4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) == 0) {
                        if (mVarA3.P(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    if ((74899 & i3) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA3.e(z, i3 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            objN6 = mVarA3.N();
                            if (objN6 == n1.m.a.a()) {
                                objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN6);
                            }
                            function7 = (Function0) objN6;
                        } else {
                            function7 = function3;
                        }
                        if (i6 != 0) {
                            objN5 = mVarA3.N();
                            if (objN5 == n1.m.a.a()) {
                                objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN5);
                            }
                            function8 = (Function0) objN5;
                        } else {
                            function8 = function4;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                        }
                        videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                        androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                        aVar = b2.e.a;
                        x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF = mVarA3.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarA);
                        aVar2 = z2.g.k0;
                        function0A = aVar2.a();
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
                        z4.b(mVarA, d0VarI, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                        aVar3 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                        objN = mVarA3.N();
                        aVar4 = n1.m.a;
                        if (objN == aVar4.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                                }
                            };
                            mVarA3.G(objN);
                        }
                        Function1 function9 = (Function1) objN;
                        objN2 = mVarA3.N();
                        if (objN2 == aVar4.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        Function1 function10 = (Function1) objN2;
                        zP = mVarA3.P(exoPlayer);
                        objN3 = mVarA3.N();
                        if (zP || objN3 == aVar4.a()) {
                            objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        androidx.compose.ui.viewinterop.o.a(function9, eVarA2, (Function1) null, function10, (Function1) objN3, mVarA3, 3126, 4);
                        mVarA3 = mVarA3;
                        if (videoPlaybackUiState.getHasStartedPlayback()) {
                            i8 = 0;
                            mVarA3.s(-1433575856);
                        } else {
                            mVarA3.s(-1430823800);
                            androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                            i8 = 0;
                            x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                            n1.i0 i0VarF2 = mVarA3.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarA3);
                            function0A2 = aVar2.a();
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
                            z4.b(mVarA2, d0VarI2, aVar2.e());
                            z4.b(mVarA2, i0VarF2, aVar2.g());
                            function2B2 = aVar2.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE2, aVar2.f());
                            function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                            mVarA3.i();
                        }
                        mVarA3.q();
                        if (videoPlaybackUiState.getShowWatermark()) {
                            mVarA3.s(-1430558161);
                            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                        } else {
                            mVarA3.s(-1433575856);
                        }
                        mVarA3.q();
                        if (videoPlaybackUiState.isBuffering()) {
                            mVarA3.s(-1430256004);
                            androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                            objN4 = mVarA3.N();
                            if (objN4 == aVar4.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                                    public final Object invoke(Object obj) {
                                        return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                                    }
                                };
                                mVarA3.G(objN4);
                            }
                            androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA4, (Function1) null, mVarA3, 54, 4);
                            mVarA3.q();
                        } else if (videoPlaybackUiState.isPlaying()) {
                            mVarA3.s(508073671);
                            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                            mVarA3.q();
                        } else {
                            mVarA3.s(508059263);
                            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                            mVarA3.q();
                        }
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar4;
                        function5 = function7;
                        function6 = function8;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        function5 = function3;
                        function6 = function4;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                            public final Object invoke(Object obj, Object obj2) {
                                return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function4 = function1;
                if ((196608 & i) == 0) {
                    if (mVarA3.P(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function7 = (Function0) objN6;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function8 = (Function0) objN5;
                    } else {
                        function8 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                    }
                    videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                    androidx.compose.ui.e eVarA5 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                    aVar = b2.e.a;
                    x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF3 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarA5);
                    aVar2 = z2.g.k0;
                    function0A = aVar2.a();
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
                    z4.b(mVarA, d0VarI3, aVar2.e());
                    z4.b(mVarA, i0VarF3, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar2.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                    aVar3 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarA6 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                    objN = mVarA3.N();
                    aVar4 = n1.m.a;
                    if (objN == aVar4.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    Function1 function11 = (Function1) objN;
                    objN2 = mVarA3.N();
                    if (objN2 == aVar4.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    Function1 function12 = (Function1) objN2;
                    zP = mVarA3.P(exoPlayer);
                    objN3 = mVarA3.N();
                    if (zP) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.viewinterop.o.a(function11, eVarA6, (Function1) null, function12, (Function1) objN3, mVarA3, 3126, 4);
                    mVarA3 = mVarA3;
                    if (videoPlaybackUiState.getHasStartedPlayback()) {
                        mVarA3.s(-1430823800);
                        androidx.compose.ui.e eVarA7 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                        i8 = 0;
                        x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF4 = mVarA3.f();
                        androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarA7);
                        function0A2 = aVar2.a();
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
                        z4.b(mVarA2, d0VarI4, aVar2.e());
                        z4.b(mVarA2, i0VarF4, aVar2.g());
                        function2B2 = aVar2.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE4, aVar2.f());
                        function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                        mVarA3.i();
                    } else {
                        i8 = 0;
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.getShowWatermark()) {
                        mVarA3.s(-1430558161);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    } else {
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.isBuffering()) {
                        mVarA3.s(-1430256004);
                        androidx.compose.ui.e eVarA8 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                        objN4 = mVarA3.N();
                        if (objN4 == aVar4.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA8, (Function1) null, mVarA3, 54, 4);
                        mVarA3.q();
                    } else if (videoPlaybackUiState.isPlaying()) {
                        mVarA3.s(508059263);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                        mVarA3.q();
                    } else {
                        mVarA3.s(508073671);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                        mVarA3.q();
                    }
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    function5 = function7;
                    function6 = function8;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function1;
                    if (mVarA3.P(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if (mVarA3.P(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function7 = (Function0) objN6;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function8 = (Function0) objN5;
                    } else {
                        function8 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                    }
                    videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                    androidx.compose.ui.e eVarA9 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                    aVar = b2.e.a;
                    x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF5 = mVarA3.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarA9);
                    aVar2 = z2.g.k0;
                    function0A = aVar2.a();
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
                    z4.b(mVarA, d0VarI5, aVar2.e());
                    z4.b(mVarA, i0VarF5, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar2.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                    aVar3 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarA10 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                    objN = mVarA3.N();
                    aVar4 = n1.m.a;
                    if (objN == aVar4.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    Function1 function13 = (Function1) objN;
                    objN2 = mVarA3.N();
                    if (objN2 == aVar4.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    Function1 function14 = (Function1) objN2;
                    zP = mVarA3.P(exoPlayer);
                    objN3 = mVarA3.N();
                    if (zP) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.viewinterop.o.a(function13, eVarA10, (Function1) null, function14, (Function1) objN3, mVarA3, 3126, 4);
                    mVarA3 = mVarA3;
                    if (videoPlaybackUiState.getHasStartedPlayback()) {
                        mVarA3.s(-1430823800);
                        androidx.compose.ui.e eVarA11 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                        i8 = 0;
                        x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF6 = mVarA3.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarA11);
                        function0A2 = aVar2.a();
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
                        z4.b(mVarA2, d0VarI6, aVar2.e());
                        z4.b(mVarA2, i0VarF6, aVar2.g());
                        function2B2 = aVar2.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar2.f());
                        function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                        mVarA3.i();
                    } else {
                        i8 = 0;
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.getShowWatermark()) {
                        mVarA3.s(-1430558161);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    } else {
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.isBuffering()) {
                        mVarA3.s(-1430256004);
                        androidx.compose.ui.e eVarA12 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                        objN4 = mVarA3.N();
                        if (objN4 == aVar4.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA12, (Function1) null, mVarA3, 54, 4);
                        mVarA3.q();
                    } else if (videoPlaybackUiState.isPlaying()) {
                        mVarA3.s(508059263);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                        mVarA3.q();
                    } else {
                        mVarA3.s(508073671);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                        mVarA3.q();
                    }
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    function5 = function7;
                    function6 = function8;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function1;
            if ((196608 & i) == 0) {
                if (mVarA3.P(function2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function7 = (Function0) objN6;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function8 = (Function0) objN5;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                }
                videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                androidx.compose.ui.e eVarA13 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                aVar = b2.e.a;
                x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF7 = mVarA3.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarA13);
                aVar2 = z2.g.k0;
                function0A = aVar2.a();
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
                z4.b(mVarA, d0VarI7, aVar2.e());
                z4.b(mVarA, i0VarF7, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar2.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarA14 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                objN = mVarA3.N();
                aVar4 = n1.m.a;
                if (objN == aVar4.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                Function1 function15 = (Function1) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar4.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                Function1 function16 = (Function1) objN2;
                zP = mVarA3.P(exoPlayer);
                objN3 = mVarA3.N();
                if (zP) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.viewinterop.o.a(function15, eVarA14, (Function1) null, function16, (Function1) objN3, mVarA3, 3126, 4);
                mVarA3 = mVarA3;
                if (videoPlaybackUiState.getHasStartedPlayback()) {
                    mVarA3.s(-1430823800);
                    androidx.compose.ui.e eVarA15 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                    i8 = 0;
                    x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF8 = mVarA3.f();
                    androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarA15);
                    function0A2 = aVar2.a();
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
                    z4.b(mVarA2, d0VarI8, aVar2.e());
                    z4.b(mVarA2, i0VarF8, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE8, aVar2.f());
                    function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                    mVarA3.i();
                } else {
                    i8 = 0;
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.getShowWatermark()) {
                    mVarA3.s(-1430558161);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                } else {
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.isBuffering()) {
                    mVarA3.s(-1430256004);
                    androidx.compose.ui.e eVarA16 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                    objN4 = mVarA3.N();
                    if (objN4 == aVar4.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA16, (Function1) null, mVarA3, 54, 4);
                    mVarA3.q();
                } else if (videoPlaybackUiState.isPlaying()) {
                    mVarA3.s(508059263);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                    mVarA3.q();
                } else {
                    mVarA3.s(508073671);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                    mVarA3.q();
                }
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                function5 = function7;
                function6 = function8;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function0;
                if (mVarA3.P(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function4 = function1;
                    if (mVarA3.P(function4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if (mVarA3.P(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                if ((74899 & i3) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        objN6 = mVarA3.N();
                        if (objN6 == n1.m.a.a()) {
                            objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN6);
                        }
                        function7 = (Function0) objN6;
                    } else {
                        function7 = function3;
                    }
                    if (i6 != 0) {
                        objN5 = mVarA3.N();
                        if (objN5 == n1.m.a.a()) {
                            objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        function8 = (Function0) objN5;
                    } else {
                        function8 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                    }
                    videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                    androidx.compose.ui.e eVarA17 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                    aVar = b2.e.a;
                    x2.d0 d0VarI9 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF9 = mVarA3.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarA17);
                    aVar2 = z2.g.k0;
                    function0A = aVar2.a();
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
                    z4.b(mVarA, d0VarI9, aVar2.e());
                    z4.b(mVarA, i0VarF9, aVar2.g());
                    function2B = aVar2.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE9, aVar2.f());
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.a;
                    aVar3 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarA18 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                    objN = mVarA3.N();
                    aVar4 = n1.m.a;
                    if (objN == aVar4.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN);
                    }
                    Function1 function17 = (Function1) objN;
                    objN2 = mVarA3.N();
                    if (objN2 == aVar4.a()) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    Function1 function18 = (Function1) objN2;
                    zP = mVarA3.P(exoPlayer);
                    objN3 = mVarA3.N();
                    if (zP) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    androidx.compose.ui.viewinterop.o.a(function17, eVarA18, (Function1) null, function18, (Function1) objN3, mVarA3, 3126, 4);
                    mVarA3 = mVarA3;
                    if (videoPlaybackUiState.getHasStartedPlayback()) {
                        mVarA3.s(-1430823800);
                        androidx.compose.ui.e eVarA19 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                        i8 = 0;
                        x2.d0 d0VarI10 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF10 = mVarA3.f();
                        androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarA19);
                        function0A2 = aVar2.a();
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
                        z4.b(mVarA2, d0VarI10, aVar2.e());
                        z4.b(mVarA2, i0VarF10, aVar2.g());
                        function2B2 = aVar2.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE10, aVar2.f());
                        function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                        mVarA3.i();
                    } else {
                        i8 = 0;
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.getShowWatermark()) {
                        mVarA3.s(-1430558161);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                    } else {
                        mVarA3.s(-1433575856);
                    }
                    mVarA3.q();
                    if (videoPlaybackUiState.isBuffering()) {
                        mVarA3.s(-1430256004);
                        androidx.compose.ui.e eVarA110 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                        objN4 = mVarA3.N();
                        if (objN4 == aVar4.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                                public final Object invoke(Object obj) {
                                    return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                                }
                            };
                            mVarA3.G(objN4);
                        }
                        androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA110, (Function1) null, mVarA3, 54, 4);
                        mVarA3.q();
                    } else if (videoPlaybackUiState.isPlaying()) {
                        mVarA3.s(508059263);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                        mVarA3.q();
                    } else {
                        mVarA3.s(508073671);
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                        mVarA3.q();
                    }
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    function5 = function7;
                    function6 = function8;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                        public final Object invoke(Object obj, Object obj2) {
                            return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function4 = function1;
            if ((196608 & i) == 0) {
                if (mVarA3.P(function2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function7 = (Function0) objN6;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function8 = (Function0) objN5;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                }
                videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                androidx.compose.ui.e eVarA111 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                aVar = b2.e.a;
                x2.d0 d0VarI11 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF11 = mVarA3.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarA111);
                aVar2 = z2.g.k0;
                function0A = aVar2.a();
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
                z4.b(mVarA, d0VarI11, aVar2.e());
                z4.b(mVarA, i0VarF11, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11, aVar2.f());
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.a;
                aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarA112 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                objN = mVarA3.N();
                aVar4 = n1.m.a;
                if (objN == aVar4.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                Function1 function19 = (Function1) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar4.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                Function1 function110 = (Function1) objN2;
                zP = mVarA3.P(exoPlayer);
                objN3 = mVarA3.N();
                if (zP) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.viewinterop.o.a(function19, eVarA112, (Function1) null, function110, (Function1) objN3, mVarA3, 3126, 4);
                mVarA3 = mVarA3;
                if (videoPlaybackUiState.getHasStartedPlayback()) {
                    mVarA3.s(-1430823800);
                    androidx.compose.ui.e eVarA113 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                    i8 = 0;
                    x2.d0 d0VarI12 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF12 = mVarA3.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarA113);
                    function0A2 = aVar2.a();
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
                    z4.b(mVarA2, d0VarI12, aVar2.e());
                    z4.b(mVarA2, i0VarF12, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar2.f());
                    function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                    mVarA3.i();
                } else {
                    i8 = 0;
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.getShowWatermark()) {
                    mVarA3.s(-1430558161);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                } else {
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.isBuffering()) {
                    mVarA3.s(-1430256004);
                    androidx.compose.ui.e eVarA114 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                    objN4 = mVarA3.N();
                    if (objN4 == aVar4.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA114, (Function1) null, mVarA3, 54, 4);
                    mVarA3.q();
                } else if (videoPlaybackUiState.isPlaying()) {
                    mVarA3.s(508059263);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                    mVarA3.q();
                } else {
                    mVarA3.s(508073671);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                    mVarA3.q();
                }
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                function5 = function7;
                function6 = function8;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function4 = function1;
                if (mVarA3.P(function4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((196608 & i) == 0) {
                if (mVarA3.P(function2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    objN6 = mVarA3.N();
                    if (objN6 == n1.m.a.a()) {
                        objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN6);
                    }
                    function7 = (Function0) objN6;
                } else {
                    function7 = function3;
                }
                if (i6 != 0) {
                    objN5 = mVarA3.N();
                    if (objN5 == n1.m.a.a()) {
                        objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    function8 = (Function0) objN5;
                } else {
                    function8 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
                }
                videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
                androidx.compose.ui.e eVarA115 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
                aVar = b2.e.a;
                x2.d0 d0VarI13 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF13 = mVarA3.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarA115);
                aVar2 = z2.g.k0;
                function0A = aVar2.a();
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
                z4.b(mVarA, d0VarI13, aVar2.e());
                z4.b(mVarA, i0VarF13, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE13, aVar2.f());
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.a;
                aVar3 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarA116 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
                objN = mVarA3.N();
                aVar4 = n1.m.a;
                if (objN == aVar4.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                        }
                    };
                    mVarA3.G(objN);
                }
                Function1 function111 = (Function1) objN;
                objN2 = mVarA3.N();
                if (objN2 == aVar4.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN2);
                }
                Function1 function112 = (Function1) objN2;
                zP = mVarA3.P(exoPlayer);
                objN3 = mVarA3.N();
                if (zP) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                        }
                    };
                    mVarA3.G(objN3);
                }
                androidx.compose.ui.viewinterop.o.a(function111, eVarA116, (Function1) null, function112, (Function1) objN3, mVarA3, 3126, 4);
                mVarA3 = mVarA3;
                if (videoPlaybackUiState.getHasStartedPlayback()) {
                    mVarA3.s(-1430823800);
                    androidx.compose.ui.e eVarA117 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                    i8 = 0;
                    x2.d0 d0VarI14 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF14 = mVarA3.f();
                    androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA3, eVarA117);
                    function0A2 = aVar2.a();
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
                    z4.b(mVarA2, d0VarI14, aVar2.e());
                    z4.b(mVarA2, i0VarF14, aVar2.g());
                    function2B2 = aVar2.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE14, aVar2.f());
                    function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                    mVarA3.i();
                } else {
                    i8 = 0;
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.getShowWatermark()) {
                    mVarA3.s(-1430558161);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
                } else {
                    mVarA3.s(-1433575856);
                }
                mVarA3.q();
                if (videoPlaybackUiState.isBuffering()) {
                    mVarA3.s(-1430256004);
                    androidx.compose.ui.e eVarA118 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                    objN4 = mVarA3.N();
                    if (objN4 == aVar4.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                            public final Object invoke(Object obj) {
                                return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                            }
                        };
                        mVarA3.G(objN4);
                    }
                    androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA118, (Function1) null, mVarA3, 54, 4);
                    mVarA3.q();
                } else if (videoPlaybackUiState.isPlaying()) {
                    mVarA3.s(508059263);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                    mVarA3.q();
                } else {
                    mVarA3.s(508073671);
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                    mVarA3.q();
                }
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                function5 = function7;
                function6 = function8;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                    public final Object invoke(Object obj, Object obj2) {
                        return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function4 = function1;
        if ((196608 & i) == 0) {
            if (mVarA3.P(function2)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i3 |= i9;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                objN6 = mVarA3.N();
                if (objN6 == n1.m.a.a()) {
                    objN6 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h3
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN6);
                }
                function7 = (Function0) objN6;
            } else {
                function7 = function3;
            }
            if (i6 != 0) {
                objN5 = mVarA3.N();
                if (objN5 == n1.m.a.a()) {
                    objN5 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i3
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN5);
                }
                function8 = (Function0) objN5;
            } else {
                function8 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(-113620520, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlayback (VideoPlayback.kt:47)");
            }
            videoPlaybackDimensions = videoPlaybackDimensions(mVarA3, 0);
            androidx.compose.ui.e eVarA119 = androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.VIDEO_PLAYBACK);
            aVar = b2.e.a;
            x2.d0 d0VarI15 = androidx.compose.foundation.layout.q.i(aVar.e(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF15 = mVarA3.f();
            androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarA119);
            aVar2 = z2.g.k0;
            function0A = aVar2.a();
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
            z4.b(mVarA, d0VarI15, aVar2.e());
            z4.b(mVarA, i0VarF15, aVar2.g());
            function2B = aVar2.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE15, aVar2.f());
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.a;
            aVar3 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarA1110 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_SURFACE);
            objN = mVarA3.N();
            aVar4 = n1.m.a;
            if (objN == aVar4.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j3
                    public final Object invoke(Object obj) {
                        return VideoPlaybackKt.VideoPlayback$lambda$2$0$0((Context) obj);
                    }
                };
                mVarA3.G(objN);
            }
            Function1 function113 = (Function1) objN;
            objN2 = mVarA3.N();
            if (objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k3
                    public final Object invoke(Object obj) {
                        return VideoPlaybackKt.VideoPlayback$lambda$2$1$0((PlayerView) obj);
                    }
                };
                mVarA3.G(objN2);
            }
            Function1 function114 = (Function1) objN2;
            zP = mVarA3.P(exoPlayer);
            objN3 = mVarA3.N();
            if (zP) {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                    public final Object invoke(Object obj) {
                        return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                    }
                };
                mVarA3.G(objN3);
            } else {
                objN3 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l3
                    public final Object invoke(Object obj) {
                        return VideoPlaybackKt.VideoPlayback$lambda$2$2$0(exoPlayer, (PlayerView) obj);
                    }
                };
                mVarA3.G(objN3);
            }
            androidx.compose.ui.viewinterop.o.a(function113, eVarA1110, (Function1) null, function114, (Function1) objN3, mVarA3, 3126, 4);
            mVarA3 = mVarA3;
            if (videoPlaybackUiState.getHasStartedPlayback()) {
                mVarA3.s(-1430823800);
                androidx.compose.ui.e eVarA1111 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar3, 0.0f, 1, (Object) null), DetailViewTestTags.VIDEO_PLAYBACK_POSTER);
                i8 = 0;
                x2.d0 d0VarI16 = androidx.compose.foundation.layout.q.i(aVar.o(), false);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF16 = mVarA3.f();
                androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarA1111);
                function0A2 = aVar2.a();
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
                z4.b(mVarA2, d0VarI16, aVar2.e());
                z4.b(mVarA2, i0VarF16, aVar2.g());
                function2B2 = aVar2.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE16, aVar2.f());
                function2.invoke(mVarA3, Integer.valueOf((i3 >> 15) & 14));
                mVarA3.i();
            } else {
                i8 = 0;
                mVarA3.s(-1433575856);
            }
            mVarA3.q();
            if (videoPlaybackUiState.getShowWatermark()) {
                mVarA3.s(-1430558161);
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_landscape_watermark, mVarA3, i8), (String) null, androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_WATERMARK), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 432, 120);
            } else {
                mVarA3.s(-1433575856);
            }
            mVarA3.q();
            if (videoPlaybackUiState.isBuffering()) {
                mVarA3.s(-1430256004);
                androidx.compose.ui.e eVarA1112 = androidx.compose.ui.platform.x2.a(aVar3, DetailViewTestTags.VIDEO_PLAYBACK_BUFFERING);
                objN4 = mVarA3.N();
                if (objN4 == aVar4.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.m3
                        public final Object invoke(Object obj) {
                            return VideoPlaybackKt.VideoPlayback$lambda$2$4$0((Context) obj);
                        }
                    };
                    mVarA3.G(objN4);
                }
                androidx.compose.ui.viewinterop.o.b((Function1) objN4, eVarA1112, (Function1) null, mVarA3, 54, 4);
                mVarA3.q();
            } else if (videoPlaybackUiState.isPlaying()) {
                mVarA3.s(508059263);
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_play_image, mVarA3, i8), PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.play_video_button_accessibility, mVarA3, i8)), androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PLAY_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function7, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 0, 120);
                mVarA3.q();
            } else {
                mVarA3.s(508073671);
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.video_badge_pause_image, mVarA3, i8), (String) null, androidx.compose.foundation.z.j(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.r(aVar3, videoPlaybackDimensions.getPlayButtonSize()), DetailViewTestTags.VIDEO_PLAYBACK_PAUSE_BADGE), false, (String) null, (g3.j) null, (f0.m) null, function8, 15, (Object) null), (b2.e) null, (x2.h) null, 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA3, 48, 120);
                mVarA3.q();
            }
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            function5 = function7;
            function6 = function8;
        } else {
            mVarA3.n();
            eVar3 = eVar2;
            function5 = function3;
            function6 = function4;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.n3
                public final Object invoke(Object obj, Object obj2) {
                    return VideoPlaybackKt.VideoPlayback$lambda$3(exoPlayer, videoPlaybackUiState, eVar3, function5, function6, function2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PlayerView VideoPlayback$lambda$2$0$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlayerView playerView = new PlayerView(context);
        playerView.setUseController(false);
        playerView.setResizeMode(0);
        return playerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayback$lambda$2$1$0(PlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        playerView.setPlayer((e6.z) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayback$lambda$2$2$0(ExoPlayer exoPlayer, PlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        playerView.setPlayer(exoPlayer);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProgressWheel VideoPlayback$lambda$2$4$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ProgressWheel(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlayback$lambda$3(ExoPlayer exoPlayer, VideoPlaybackUiState videoPlaybackUiState, androidx.compose.ui.e eVar, Function0 function0, Function0 function1, Function2 function2, int i, int i2, n1.m mVar, int i3) {
        VideoPlayback(exoPlayer, videoPlaybackUiState, eVar, function0, function1, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void VideoPlaybackBufferingPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-1787947966);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1787947966, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlaybackBufferingPreview (VideoPlayback.kt:146)");
            }
            VideoPlayback(null, new VideoPlaybackUiState(false, true, true, false, 9, null), androidx.compose.foundation.layout.i3.t(androidx.compose.ui.e.a, x3.h.h(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT), x3.h.h(200)), null, null, ComposableSingletons$VideoPlaybackKt.INSTANCE.m248getLambda$1167701208$photopass_release(), mVarA, 196998, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.o3
                public final Object invoke(Object obj, Object obj2) {
                    return VideoPlaybackKt.VideoPlaybackBufferingPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlaybackBufferingPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoPlaybackBufferingPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void VideoPlaybackPosterPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-2021704729);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2021704729, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlaybackPosterPreview (VideoPlayback.kt:134)");
            }
            VideoPlayback(null, new VideoPlaybackUiState(false, false, false, false, 11, null), androidx.compose.foundation.layout.i3.t(androidx.compose.ui.e.a, x3.h.h(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT), x3.h.h(200)), null, null, ComposableSingletons$VideoPlaybackKt.INSTANCE.m250getLambda$97591615$photopass_release(), mVarA, 196998, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g3
                public final Object invoke(Object obj, Object obj2) {
                    return VideoPlaybackKt.VideoPlaybackPosterPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlaybackPosterPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoPlaybackPosterPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void VideoPlaybackWatermarkedPausedPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1074146931);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1074146931, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.VideoPlaybackWatermarkedPausedPreview (VideoPlayback.kt:158)");
            }
            VideoPlayback(null, new VideoPlaybackUiState(false, false, true, true, 3, null), androidx.compose.foundation.layout.i3.t(androidx.compose.ui.e.a, x3.h.h(PhotoPassDashboardManagerImpl.DASHBOARD_BITMAP_HEIGHT), x3.h.h(200)), null, null, ComposableSingletons$VideoPlaybackKt.INSTANCE.m249getLambda$1847320743$photopass_release(), mVarA, 196998, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f3
                public final Object invoke(Object obj, Object obj2) {
                    return VideoPlaybackKt.VideoPlaybackWatermarkedPausedPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoPlaybackWatermarkedPausedPreview$lambda$0(int i, n1.m mVar, int i2) {
        VideoPlaybackWatermarkedPausedPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final VideoPlaybackDimensions videoPlaybackDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(1069842716, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.videoPlaybackDimensions (VideoPlayback.kt:128)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new VideoPlaybackPortraitDimensions();
            mVar.G(objN);
        }
        VideoPlaybackPortraitDimensions videoPlaybackPortraitDimensions = (VideoPlaybackPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return videoPlaybackPortraitDimensions;
    }
}
