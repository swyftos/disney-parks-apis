package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.gallery.ui.model.MediaType;
import com.disney.wdpro.photopasslib.ui.util.PhotoPassNewRelic;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u001an\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00052\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\u0019\b\u0002\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\u0004*\u00020\u0003H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u000f\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u000f\u0010\u0012\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;", PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE, "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/v;", "", "Lkotlin/ExtensionFunctionType;", "photoContent", "videoContent", "Landroidx/compose/ui/e;", "modifier", "invalidContent", "MediaPage", "(Lcom/disney/wdpro/photopasslib/gallery/ui/model/MediaType;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "DefaultInvalidMediaContent", "(Landroidx/compose/foundation/layout/v;Ln1/m;I)V", "MediaPagePhotoPreview", "(Ln1/m;I)V", "MediaPageVideoPreview", "MediaPageInvalidPreview", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaPage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaPageKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,128:1\n70#2:129\n67#2,9:130\n77#2:169\n80#3,6:139\n87#3,3:154\n90#3,2:163\n94#3:168\n391#4,9:145\n400#4,3:165\n4360#5,6:157\n*S KotlinDebug\n*F\n+ 1 MediaPage.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/MediaPageKt\n*L\n40#1:129\n40#1:130,9\n40#1:169\n40#1:139,6\n40#1:154,3\n40#1:163,2\n40#1:168\n40#1:145,9\n40#1:165,3\n40#1:157,6\n*E\n"})
public final class MediaPageKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MediaType.values().length];
            try {
                iArr[MediaType.PICTURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaType.INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DefaultInvalidMediaContent(final androidx.compose.foundation.layout.v vVar, n1.m mVar, final int i) {
        int i2;
        n1.m mVarA = mVar.A(1014653209);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1014653209, i2, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DefaultInvalidMediaContent (MediaPage.kt:56)");
            }
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.no_image, mVarA, 0), (String) null, androidx.compose.ui.platform.x2.a(vVar.h(androidx.compose.ui.e.a, b2.e.a.e()), DetailViewTestTags.MEDIA_PAGE_INVALID), (b2.e) null, x2.h.a.e(), 0.0f, (androidx.compose.ui.graphics.j0) null, mVarA, 24624, 104);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.k2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPageKt.DefaultInvalidMediaContent$lambda$0(vVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DefaultInvalidMediaContent$lambda$0(androidx.compose.foundation.layout.v vVar, int i, n1.m mVar, int i2) {
        DefaultInvalidMediaContent(vVar, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:75:0x014a  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0150  */
    /* JADX WARN: Code duplicated, block: B:79:0x0166  */
    /* JADX WARN: Code duplicated, block: B:81:0x0175  */
    /* JADX WARN: Code duplicated, block: B:82:0x018a  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void MediaPage(@NotNull final MediaType mediaType, @NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function3, @NotNull final Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function4, @Nullable androidx.compose.ui.e eVar, @Nullable Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function5, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function6;
        int i5;
        boolean z;
        androidx.compose.ui.e eVar3;
        final Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> function7;
        w3 w3VarC;
        Function3<? super androidx.compose.foundation.layout.v, ? super n1.m, ? super Integer, Unit> lambda$1582723696$photopass_release;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        androidx.compose.foundation.layout.w wVar;
        int i6;
        Intrinsics.checkNotNullParameter(mediaType, PhotoPassNewRelic.DownloadMetrics.MEDIA_TYPE);
        Intrinsics.checkNotNullParameter(function3, "photoContent");
        Intrinsics.checkNotNullParameter(function4, "videoContent");
        n1.m mVarA2 = mVar.A(-844748521);
        if ((i & 6) == 0) {
            i3 = (mVarA2.w(mediaType.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA2.P(function4) ? 256 : 128;
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function5;
                    if (mVarA2.P(function6)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA2.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i4 != 0) {
                        lambda$1582723696$photopass_release = ComposableSingletons$MediaPageKt.INSTANCE.getLambda$1582723696$photopass_release();
                    } else {
                        lambda$1582723696$photopass_release = function6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-844748521, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPage (MediaPage.kt:38)");
                    }
                    androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar3, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_PAGE);
                    x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                    z2.g.a aVar = z2.g.k0;
                    function0A = aVar.a();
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
                    z4.b(mVarA, d0VarI, aVar.e());
                    z4.b(mVarA, i0VarF, aVar.g());
                    function2B = aVar.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar.f());
                    wVar = androidx.compose.foundation.layout.w.a;
                    i6 = WhenMappings.$EnumSwitchMapping$0[mediaType.ordinal()];
                    if (i6 != 1) {
                        mVarA2.s(-733122773);
                        function3.invoke(wVar, mVarA2, Integer.valueOf((i3 & 112) | 6));
                        mVarA2.q();
                    } else if (i6 != 2) {
                        mVarA2.s(-733121301);
                        function4.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                        mVarA2.q();
                    } else {
                        if (i6 == 3) {
                            mVarA2.s(-733124279);
                            mVarA2.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA2.s(-733119763);
                        lambda$1582723696$photopass_release.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 9) & 112) | 6));
                        mVarA2.q();
                    }
                    mVarA2.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function7 = lambda$1582723696$photopass_release;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    function7 = function6;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar4 = eVar3;
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i2
                        public final Object invoke(Object obj, Object obj2) {
                            return MediaPageKt.MediaPage$lambda$1(mediaType, function3, function4, eVar4, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function6 = function5;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    lambda$1582723696$photopass_release = ComposableSingletons$MediaPageKt.INSTANCE.getLambda$1582723696$photopass_release();
                } else {
                    lambda$1582723696$photopass_release = function6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-844748521, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPage (MediaPage.kt:38)");
                }
                androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar3, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_PAGE);
                x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA2);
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
                z4.b(mVarA, d0VarI2, aVar2.e());
                z4.b(mVarA, i0VarF2, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar2.f());
                wVar = androidx.compose.foundation.layout.w.a;
                i6 = WhenMappings.$EnumSwitchMapping$0[mediaType.ordinal()];
                if (i6 != 1) {
                    mVarA2.s(-733122773);
                    function3.invoke(wVar, mVarA2, Integer.valueOf((i3 & 112) | 6));
                    mVarA2.q();
                } else if (i6 != 2) {
                    mVarA2.s(-733121301);
                    function4.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                } else {
                    if (i6 == 3) {
                        mVarA2.s(-733124279);
                        mVarA2.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA2.s(-733119763);
                    lambda$1582723696$photopass_release.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 9) & 112) | 6));
                    mVarA2.q();
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = lambda$1582723696$photopass_release;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function6;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar5 = eVar3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i2
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaPageKt.MediaPage$lambda$1(mediaType, function3, function4, eVar5, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        eVar2 = eVar;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function6 = function5;
                if (mVarA2.P(function6)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i7 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i4 != 0) {
                    lambda$1582723696$photopass_release = ComposableSingletons$MediaPageKt.INSTANCE.getLambda$1582723696$photopass_release();
                } else {
                    lambda$1582723696$photopass_release = function6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-844748521, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPage (MediaPage.kt:38)");
                }
                androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar3, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_PAGE);
                x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarA3);
                z2.g.a aVar3 = z2.g.k0;
                function0A = aVar3.a();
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
                z4.b(mVarA, d0VarI3, aVar3.e());
                z4.b(mVarA, i0VarF3, aVar3.g());
                function2B = aVar3.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar3.f());
                wVar = androidx.compose.foundation.layout.w.a;
                i6 = WhenMappings.$EnumSwitchMapping$0[mediaType.ordinal()];
                if (i6 != 1) {
                    mVarA2.s(-733122773);
                    function3.invoke(wVar, mVarA2, Integer.valueOf((i3 & 112) | 6));
                    mVarA2.q();
                } else if (i6 != 2) {
                    mVarA2.s(-733121301);
                    function4.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                    mVarA2.q();
                } else {
                    if (i6 == 3) {
                        mVarA2.s(-733124279);
                        mVarA2.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA2.s(-733119763);
                    lambda$1582723696$photopass_release.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 9) & 112) | 6));
                    mVarA2.q();
                }
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                function7 = lambda$1582723696$photopass_release;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                function7 = function6;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar6 = eVar3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i2
                    public final Object invoke(Object obj, Object obj2) {
                        return MediaPageKt.MediaPage$lambda$1(mediaType, function3, function4, eVar6, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function6 = function5;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i7 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i4 != 0) {
                lambda$1582723696$photopass_release = ComposableSingletons$MediaPageKt.INSTANCE.getLambda$1582723696$photopass_release();
            } else {
                lambda$1582723696$photopass_release = function6;
            }
            if (n1.w.P()) {
                n1.w.Y(-844748521, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPage (MediaPage.kt:38)");
            }
            androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(eVar3, 0.0f, 1, (Object) null), DetailViewTestTags.MEDIA_PAGE);
            x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarA4);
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
            z4.b(mVarA, d0VarI4, aVar4.e());
            z4.b(mVarA, i0VarF4, aVar4.g());
            function2B = aVar4.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar4.f());
            wVar = androidx.compose.foundation.layout.w.a;
            i6 = WhenMappings.$EnumSwitchMapping$0[mediaType.ordinal()];
            if (i6 != 1) {
                mVarA2.s(-733122773);
                function3.invoke(wVar, mVarA2, Integer.valueOf((i3 & 112) | 6));
                mVarA2.q();
            } else if (i6 != 2) {
                mVarA2.s(-733121301);
                function4.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 3) & 112) | 6));
                mVarA2.q();
            } else {
                if (i6 == 3) {
                    mVarA2.s(-733124279);
                    mVarA2.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA2.s(-733119763);
                lambda$1582723696$photopass_release.invoke(wVar, mVarA2, Integer.valueOf(((i3 >> 9) & 112) | 6));
                mVarA2.q();
            }
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            function7 = lambda$1582723696$photopass_release;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            function7 = function6;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar7 = eVar3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.i2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPageKt.MediaPage$lambda$1(mediaType, function3, function4, eVar7, function7, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MediaPage$lambda$1(MediaType mediaType, Function3 function3, Function3 function4, androidx.compose.ui.e eVar, Function3 function5, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        MediaPage(mediaType, function3, function4, eVar, function5, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void MediaPageInvalidPreview(n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        n1.m mVarA = mVar.A(-2026649619);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-2026649619, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPageInvalidPreview (MediaPage.kt:120)");
            }
            MediaType mediaType = MediaType.INVALID;
            ComposableSingletons$MediaPageKt composableSingletons$MediaPageKt = ComposableSingletons$MediaPageKt.INSTANCE;
            MediaPage(mediaType, composableSingletons$MediaPageKt.m246getLambda$255818755$photopass_release(), composableSingletons$MediaPageKt.m243getLambda$111409060$photopass_release(), null, null, mVarA, 438, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.j2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPageKt.MediaPageInvalidPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MediaPageInvalidPreview$lambda$0(int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        MediaPageInvalidPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void MediaPagePhotoPreview(n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        n1.m mVarA = mVar.A(-184628846);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-184628846, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPagePhotoPreview (MediaPage.kt:69)");
            }
            MediaType mediaType = MediaType.PICTURE;
            ComposableSingletons$MediaPageKt composableSingletons$MediaPageKt = ComposableSingletons$MediaPageKt.INSTANCE;
            MediaPage(mediaType, composableSingletons$MediaPageKt.getLambda$1470843298$photopass_release(), composableSingletons$MediaPageKt.m247getLambda$339060287$photopass_release(), null, null, mVarA, 438, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.h2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPageKt.MediaPagePhotoPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MediaPagePhotoPreview$lambda$0(int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        MediaPagePhotoPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void MediaPageVideoPreview(n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        n1.m mVarA = mVar.A(205599273);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(205599273, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.MediaPageVideoPreview (MediaPage.kt:87)");
            }
            MediaType mediaType = MediaType.VIDEO;
            ComposableSingletons$MediaPageKt composableSingletons$MediaPageKt = ComposableSingletons$MediaPageKt.INSTANCE;
            MediaPage(mediaType, composableSingletons$MediaPageKt.getLambda$1861071417$photopass_release(), composableSingletons$MediaPageKt.getLambda$51167832$photopass_release(), null, null, mVarA, 438, 24);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.l2
                public final Object invoke(Object obj, Object obj2) {
                    return MediaPageKt.MediaPageVideoPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MediaPageVideoPreview$lambda$0(int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        MediaPageVideoPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
