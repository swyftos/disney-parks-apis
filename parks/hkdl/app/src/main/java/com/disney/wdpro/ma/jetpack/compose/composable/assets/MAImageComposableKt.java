package com.disney.wdpro.ma.jetpack.compose.composable.assets;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.google.ar.core.ImageMetadata;
import com.squareup.picasso.c0;
import com.squareup.picasso.h0;
import com.squareup.picasso.v;
import g2.g;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.m0;
import k1.n0;
import k1.o1;
import k1.q0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import u2.h;
import ya.m;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001a²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "assetType", "", "contentDescription", "Lu2/h;", "contentScale", "", "MAImageTypeComposable", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/lang/String;Lu2/h;Landroidx/compose/runtime/Composer;II)V", "url", "", "placeholder", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "MAInternalUrlImageComposable", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Ljava/lang/String;Lu2/h;Landroidx/compose/runtime/Composer;II)V", "getContentScale", "(Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Lu2/h;", "adjustClippingOfCropStrategy", "(Landroidx/compose/ui/Modifier;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/graphics/z0;", "imageToBeLoaded", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAImageComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAImageComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/assets/MAImageComposableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,159:1\n1#2:160\n123#3:161\n123#3:162\n1282#4,6:163\n1282#4,6:169\n1282#4,6:175\n1282#4,6:181\n85#5:187\n117#5,2:188\n85#5:190\n117#5,2:191\n66#6,5:193\n57#7:198\n61#7:201\n60#8:199\n70#8:202\n22#9:200\n*S KotlinDebug\n*F\n+ 1 MAImageComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/assets/MAImageComposableKt\n*L\n52#1:161\n65#1:162\n99#1:163,6\n100#1:169,6\n102#1:175,6\n138#1:181,6\n99#1:187\n99#1:188,2\n100#1:190\n100#1:191,2\n128#1:193,5\n139#1:198\n139#1:201\n139#1:199\n139#1:202\n139#1:200\n*E\n"})
public final class MAImageComposableKt {

    @Metadata(k = ImageMetadata.COLOR_CORRECTION_ABERRATION_MODE, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MAImageCropStrategy.values().length];
            try {
                iArr[MAImageCropStrategy.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MAImageCropStrategy.CENTER_CIRCULAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:78:0x0103  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111  */
    /* JADX WARN: Code duplicated, block: B:83:0x0120  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125  */
    /* JADX WARN: Code duplicated, block: B:86:0x013b  */
    /* JADX WARN: Code duplicated, block: B:88:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x016e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0175  */
    /* JADX WARN: Code duplicated, block: B:95:0x0184  */
    /* JADX WARN: Code duplicated, block: B:98:0x0190  */
    public static final void MAImageTypeComposable(Modifier modifier, final MAAssetType.MAImageAsset mAImageAsset, String str, h hVar, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        String str2;
        int i4;
        h hVar2;
        int i5;
        boolean z;
        final Modifier modifier3;
        final String str3;
        final h hVar3;
        d3 d3VarF;
        Modifier modifier4;
        String str4;
        h hVar4;
        MAImageAssetType.MAImageUrl imageType;
        MAImageCropStrategy cropStrategy;
        Modifier modifier5;
        Float sizeInDp;
        Modifier modifierR;
        h contentScale;
        Float sizeInDp2;
        Modifier modifierR2;
        h hVarG;
        Intrinsics.checkNotNullParameter(mAImageAsset, "assetType");
        Composer composerD = composer.D(347411673);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(mAImageAsset) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= composerD.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    hVar2 = hVar;
                    if (composerD.changed(hVar2)) {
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
                if (composerD.g(z, i3 & 1)) {
                    if (i6 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    hVar4 = i4 == 0 ? hVar2 : null;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                    }
                    imageType = mAImageAsset.getImageType();
                    cropStrategy = mAImageAsset.getCropStrategy();
                    if (imageType instanceof MAImageAssetType.MAImageUrl) {
                        composerD.v(-1129709623);
                        MAImageAssetType.MAImageUrl mAImageUrl = imageType;
                        sizeInDp2 = mAImageUrl.getSizeInDp();
                        if (sizeInDp2 != null || (modifierR2 = g3.r(modifier4, u3.h.h(sizeInDp2.floatValue()))) == null) {
                            modifierR2 = modifier4;
                        }
                        String url = mAImageUrl.getUrl();
                        Integer placeholderResId = mAImageUrl.getPlaceholderResId();
                        if (hVar4 == null) {
                            hVarG = h.a.g();
                        } else {
                            hVarG = hVar4;
                        }
                        MAInternalUrlImageComposable(modifierR2, url, placeholderResId, cropStrategy, str4, hVarG, composerD, (i3 << 6) & 57344, 0);
                        composerD.t();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAResourceImage) {
                            composerD.v(-1129139874);
                            MAImageAssetType.MAResourceImage mAResourceImage = (MAImageAssetType.MAResourceImage) imageType;
                            sizeInDp = mAResourceImage.getSizeInDp();
                            if (sizeInDp != null || (modifierR = g3.r(modifier4, u3.h.h(sizeInDp.floatValue()))) == null) {
                                modifierR = modifier4;
                            }
                            Modifier modifierAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(modifierR, cropStrategy);
                            i2.d dVarC = b3.d.c(mAResourceImage.getResourceId(), composerD, 0);
                            if (hVar4 == null) {
                                contentScale = getContentScale(cropStrategy);
                            } else {
                                contentScale = hVar4;
                            }
                            String str5 = str4;
                            d1.c(dVarC, str5, modifierAdjustClippingOfCropStrategy, (y1.e) null, contentScale, 0.0f, (j0) null, composerD, (i3 >> 3) & 112, 104);
                            str4 = str5;
                            composerD = composerD;
                            composerD.t();
                        } else {
                            if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                                composerD.v(-1144821322);
                                composerD.t();
                                throw new NoWhenBranchMatchedException();
                            }
                            composerD.v(-1128625336);
                            MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = (MAImageAssetType.MAPeptasiaIcon) imageType;
                            String str6 = str4;
                            modifier5 = modifier4;
                            MAPeptasiaComposableKt.MAPeptasiaComposable(modifier5, mAPeptasiaIcon.getPeptasiaText(), mAPeptasiaIcon.getColorType(), mAPeptasiaIcon.getSize(), null, str6, composerD, (i3 & 14) | ((i3 << 9) & ImageMetadata.JPEG_GPS_COORDINATES), 16);
                            str4 = str6;
                            composerD.t();
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        hVar3 = hVar4;
                        modifier3 = modifier5;
                        str3 = str4;
                    }
                    modifier5 = modifier4;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    hVar3 = hVar4;
                    modifier3 = modifier5;
                    str3 = str4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    str3 = str2;
                    hVar3 = hVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                        public final Object invoke(Object obj, Object obj2) {
                            return MAImageComposableKt.MAImageTypeComposable$lambda$2(modifier3, mAImageAsset, str3, hVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            hVar2 = hVar;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 == 0) {
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                }
                imageType = mAImageAsset.getImageType();
                cropStrategy = mAImageAsset.getCropStrategy();
                if (imageType instanceof MAImageAssetType.MAImageUrl) {
                    composerD.v(-1129709623);
                    MAImageAssetType.MAImageUrl mAImageUrl2 = imageType;
                    sizeInDp2 = mAImageUrl2.getSizeInDp();
                    if (sizeInDp2 != null) {
                        modifierR2 = modifier4;
                    } else {
                        modifierR2 = modifier4;
                    }
                    String url2 = mAImageUrl2.getUrl();
                    Integer placeholderResId2 = mAImageUrl2.getPlaceholderResId();
                    if (hVar4 == null) {
                        hVarG = h.a.g();
                    } else {
                        hVarG = hVar4;
                    }
                    MAInternalUrlImageComposable(modifierR2, url2, placeholderResId2, cropStrategy, str4, hVarG, composerD, (i3 << 6) & 57344, 0);
                    composerD.t();
                } else {
                    if (imageType instanceof MAImageAssetType.MAResourceImage) {
                        composerD.v(-1129139874);
                        MAImageAssetType.MAResourceImage mAResourceImage2 = (MAImageAssetType.MAResourceImage) imageType;
                        sizeInDp = mAResourceImage2.getSizeInDp();
                        if (sizeInDp != null) {
                            modifierR = modifier4;
                        } else {
                            modifierR = modifier4;
                        }
                        Modifier modifierAdjustClippingOfCropStrategy2 = adjustClippingOfCropStrategy(modifierR, cropStrategy);
                        i2.d dVarC2 = b3.d.c(mAResourceImage2.getResourceId(), composerD, 0);
                        if (hVar4 == null) {
                            contentScale = getContentScale(cropStrategy);
                        } else {
                            contentScale = hVar4;
                        }
                        String str7 = str4;
                        d1.c(dVarC2, str7, modifierAdjustClippingOfCropStrategy2, (y1.e) null, contentScale, 0.0f, (j0) null, composerD, (i3 >> 3) & 112, 104);
                        str4 = str7;
                        composerD = composerD;
                        composerD.t();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                            composerD.v(-1144821322);
                            composerD.t();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerD.v(-1128625336);
                        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon2 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                        String str8 = str4;
                        modifier5 = modifier4;
                        MAPeptasiaComposableKt.MAPeptasiaComposable(modifier5, mAPeptasiaIcon2.getPeptasiaText(), mAPeptasiaIcon2.getColorType(), mAPeptasiaIcon2.getSize(), null, str8, composerD, (i3 & 14) | ((i3 << 9) & ImageMetadata.JPEG_GPS_COORDINATES), 16);
                        str4 = str8;
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    hVar3 = hVar4;
                    modifier3 = modifier5;
                    str3 = str4;
                }
                modifier5 = modifier4;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                hVar3 = hVar4;
                modifier3 = modifier5;
                str3 = str4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                str3 = str2;
                hVar3 = hVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAImageTypeComposable$lambda$2(modifier3, mAImageAsset, str3, hVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        str2 = str;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                hVar2 = hVar;
                if (composerD.changed(hVar2)) {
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
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i7 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 == 0) {
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                }
                imageType = mAImageAsset.getImageType();
                cropStrategy = mAImageAsset.getCropStrategy();
                if (imageType instanceof MAImageAssetType.MAImageUrl) {
                    composerD.v(-1129709623);
                    MAImageAssetType.MAImageUrl mAImageUrl3 = imageType;
                    sizeInDp2 = mAImageUrl3.getSizeInDp();
                    if (sizeInDp2 != null) {
                        modifierR2 = modifier4;
                    } else {
                        modifierR2 = modifier4;
                    }
                    String url3 = mAImageUrl3.getUrl();
                    Integer placeholderResId3 = mAImageUrl3.getPlaceholderResId();
                    if (hVar4 == null) {
                        hVarG = h.a.g();
                    } else {
                        hVarG = hVar4;
                    }
                    MAInternalUrlImageComposable(modifierR2, url3, placeholderResId3, cropStrategy, str4, hVarG, composerD, (i3 << 6) & 57344, 0);
                    composerD.t();
                } else {
                    if (imageType instanceof MAImageAssetType.MAResourceImage) {
                        composerD.v(-1129139874);
                        MAImageAssetType.MAResourceImage mAResourceImage3 = (MAImageAssetType.MAResourceImage) imageType;
                        sizeInDp = mAResourceImage3.getSizeInDp();
                        if (sizeInDp != null) {
                            modifierR = modifier4;
                        } else {
                            modifierR = modifier4;
                        }
                        Modifier modifierAdjustClippingOfCropStrategy3 = adjustClippingOfCropStrategy(modifierR, cropStrategy);
                        i2.d dVarC3 = b3.d.c(mAResourceImage3.getResourceId(), composerD, 0);
                        if (hVar4 == null) {
                            contentScale = getContentScale(cropStrategy);
                        } else {
                            contentScale = hVar4;
                        }
                        String str9 = str4;
                        d1.c(dVarC3, str9, modifierAdjustClippingOfCropStrategy3, (y1.e) null, contentScale, 0.0f, (j0) null, composerD, (i3 >> 3) & 112, 104);
                        str4 = str9;
                        composerD = composerD;
                        composerD.t();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                            composerD.v(-1144821322);
                            composerD.t();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerD.v(-1128625336);
                        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon3 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                        String str10 = str4;
                        modifier5 = modifier4;
                        MAPeptasiaComposableKt.MAPeptasiaComposable(modifier5, mAPeptasiaIcon3.getPeptasiaText(), mAPeptasiaIcon3.getColorType(), mAPeptasiaIcon3.getSize(), null, str10, composerD, (i3 & 14) | ((i3 << 9) & ImageMetadata.JPEG_GPS_COORDINATES), 16);
                        str4 = str10;
                        composerD.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    hVar3 = hVar4;
                    modifier3 = modifier5;
                    str3 = str4;
                }
                modifier5 = modifier4;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                hVar3 = hVar4;
                modifier3 = modifier5;
                str3 = str4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                str3 = str2;
                hVar3 = hVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAImageTypeComposable$lambda$2(modifier3, mAImageAsset, str3, hVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        hVar2 = hVar;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i6 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i7 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i4 == 0) {
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
            }
            imageType = mAImageAsset.getImageType();
            cropStrategy = mAImageAsset.getCropStrategy();
            if (imageType instanceof MAImageAssetType.MAImageUrl) {
                composerD.v(-1129709623);
                MAImageAssetType.MAImageUrl mAImageUrl4 = imageType;
                sizeInDp2 = mAImageUrl4.getSizeInDp();
                if (sizeInDp2 != null) {
                    modifierR2 = modifier4;
                } else {
                    modifierR2 = modifier4;
                }
                String url4 = mAImageUrl4.getUrl();
                Integer placeholderResId4 = mAImageUrl4.getPlaceholderResId();
                if (hVar4 == null) {
                    hVarG = h.a.g();
                } else {
                    hVarG = hVar4;
                }
                MAInternalUrlImageComposable(modifierR2, url4, placeholderResId4, cropStrategy, str4, hVarG, composerD, (i3 << 6) & 57344, 0);
                composerD.t();
            } else {
                if (imageType instanceof MAImageAssetType.MAResourceImage) {
                    composerD.v(-1129139874);
                    MAImageAssetType.MAResourceImage mAResourceImage4 = (MAImageAssetType.MAResourceImage) imageType;
                    sizeInDp = mAResourceImage4.getSizeInDp();
                    if (sizeInDp != null) {
                        modifierR = modifier4;
                    } else {
                        modifierR = modifier4;
                    }
                    Modifier modifierAdjustClippingOfCropStrategy4 = adjustClippingOfCropStrategy(modifierR, cropStrategy);
                    i2.d dVarC4 = b3.d.c(mAResourceImage4.getResourceId(), composerD, 0);
                    if (hVar4 == null) {
                        contentScale = getContentScale(cropStrategy);
                    } else {
                        contentScale = hVar4;
                    }
                    String str11 = str4;
                    d1.c(dVarC4, str11, modifierAdjustClippingOfCropStrategy4, (y1.e) null, contentScale, 0.0f, (j0) null, composerD, (i3 >> 3) & 112, 104);
                    str4 = str11;
                    composerD = composerD;
                    composerD.t();
                } else {
                    if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                        composerD.v(-1144821322);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-1128625336);
                    MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon4 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                    String str12 = str4;
                    modifier5 = modifier4;
                    MAPeptasiaComposableKt.MAPeptasiaComposable(modifier5, mAPeptasiaIcon4.getPeptasiaText(), mAPeptasiaIcon4.getColorType(), mAPeptasiaIcon4.getSize(), null, str12, composerD, (i3 & 14) | ((i3 << 9) & ImageMetadata.JPEG_GPS_COORDINATES), 16);
                    str4 = str12;
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                hVar3 = hVar4;
                modifier3 = modifier5;
                str3 = str4;
            }
            modifier5 = modifier4;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            hVar3 = hVar4;
            modifier3 = modifier5;
            str3 = str4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            str3 = str2;
            hVar3 = hVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAImageComposableKt.MAImageTypeComposable$lambda$2(modifier3, mAImageAsset, str3, hVar3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAImageTypeComposable$lambda$2(Modifier modifier, MAAssetType.MAImageAsset mAImageAsset, String str, h hVar, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        MAImageTypeComposable(modifier, mAImageAsset, str, hVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0100  */
    /* JADX WARN: Code duplicated, block: B:79:0x0110  */
    /* JADX WARN: Code duplicated, block: B:82:0x0127  */
    /* JADX WARN: Code duplicated, block: B:83:0x0136  */
    /* JADX WARN: Code duplicated, block: B:85:0x015d  */
    /* JADX WARN: Code duplicated, block: B:87:0x0169  */
    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    /* JADX WARN: Code duplicated, block: B:92:0x0186  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01ab  */
    public static final void MAInternalUrlImageComposable(final Modifier modifier, final String str, final Integer num, final MAImageCropStrategy mAImageCropStrategy, String str2, final h hVar, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        boolean z;
        final String str4;
        d3 d3VarF;
        Unit unit;
        Modifier modifierAdjustClippingOfCropStrategy;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        Object objO2;
        final o1 o1Var2;
        boolean z2;
        boolean z3;
        Object objO3;
        int i4;
        z0 z0VarMAInternalUrlImageComposable$lambda$1;
        Modifier modifier2;
        o1 o1Var3;
        String str5;
        int i5;
        final Drawable drawableMAInternalUrlImageComposable$lambda$4;
        boolean zR;
        Object objO4;
        int i6;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        Intrinsics.checkNotNullParameter(hVar, "contentScale");
        Composer composerD = composer.D(-1534992488);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(num) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerD.z(mAImageCropStrategy.ordinal()) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                str3 = str2;
                i3 |= composerD.changed(str3) ? 16384 : 8192;
            }
            if ((196608 & i) == 0) {
                if (composerD.changed(hVar)) {
                    i6 = 131072;
                } else {
                    i6 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                }
                i3 |= i6;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                unit = null;
                if (i7 != 0) {
                    str3 = null;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1534992488, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAInternalUrlImageComposable (MAImageComposable.kt:95)");
                }
                modifierAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(modifier, mAImageCropStrategy);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var2 = (o1) objO2;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i3 & 896) == 256);
                objO3 = composerD.O();
                if (z3 || objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                        public final Object invoke(Object obj) {
                            return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(o1Var, o1Var2, str, num, (n0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                i4 = i3 >> 3;
                q0.c(str, (Function1) objO3, composerD, i4 & 14);
                z0VarMAInternalUrlImageComposable$lambda$1 = MAInternalUrlImageComposable$lambda$1(o1Var);
                if (z0VarMAInternalUrlImageComposable$lambda$1 == null) {
                    composerD.v(-442844708);
                    composerD.t();
                    o1Var3 = o1Var2;
                    str5 = str3;
                    i5 = 0;
                    modifier2 = modifierAdjustClippingOfCropStrategy;
                } else {
                    composerD.v(-442844707);
                    int i8 = ((i3 >> 9) & 112) | (i4 & 57344);
                    modifier2 = modifierAdjustClippingOfCropStrategy;
                    o1Var3 = o1Var2;
                    str5 = str3;
                    i5 = 0;
                    d1.f(z0VarMAInternalUrlImageComposable$lambda$1, str5, modifier2, (y1.e) null, hVar, 0.0f, (j0) null, 0, composerD, i8, 232);
                    composerD.t();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    composerD.v(-442677865);
                    drawableMAInternalUrlImageComposable$lambda$4 = MAInternalUrlImageComposable$lambda$4(o1Var3);
                    if (drawableMAInternalUrlImageComposable$lambda$4 == null) {
                        composerD.v(-442677866);
                        composerD.t();
                    } else {
                        composerD.v(-442677865);
                        zR = composerD.R(drawableMAInternalUrlImageComposable$lambda$4);
                        objO4 = composerD.O();
                        if (zR || objO4 == aVar.a()) {
                            objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                                public final Object invoke(Object obj) {
                                    return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (g2.f) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        w.b(modifier2, (Function1) objO4, composerD, i5);
                        composerD.t();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    composerD.t();
                } else {
                    composerD.v(-1953948254);
                    composerD.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str5;
            } else {
                composerD.r();
                str4 = str3;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$9(modifier, str, num, mAImageCropStrategy, str4, hVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str3 = str2;
        if ((196608 & i) == 0) {
            if (composerD.changed(hVar)) {
                i6 = 131072;
            } else {
                i6 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
            }
            i3 |= i6;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            unit = null;
            if (i7 != 0) {
                str3 = null;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1534992488, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAInternalUrlImageComposable (MAImageComposable.kt:95)");
            }
            modifierAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(modifier, mAImageCropStrategy);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO2);
            }
            o1Var2 = (o1) objO2;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i3 & 896) == 256);
            objO3 = composerD.O();
            if (z3) {
                objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                    public final Object invoke(Object obj) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(o1Var, o1Var2, str, num, (n0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                    public final Object invoke(Object obj) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(o1Var, o1Var2, str, num, (n0) obj);
                    }
                };
                composerD.I(objO3);
            }
            i4 = i3 >> 3;
            q0.c(str, (Function1) objO3, composerD, i4 & 14);
            z0VarMAInternalUrlImageComposable$lambda$1 = MAInternalUrlImageComposable$lambda$1(o1Var);
            if (z0VarMAInternalUrlImageComposable$lambda$1 == null) {
                composerD.v(-442844708);
                composerD.t();
                o1Var3 = o1Var2;
                str5 = str3;
                i5 = 0;
                modifier2 = modifierAdjustClippingOfCropStrategy;
            } else {
                composerD.v(-442844707);
                int i9 = ((i3 >> 9) & 112) | (i4 & 57344);
                modifier2 = modifierAdjustClippingOfCropStrategy;
                o1Var3 = o1Var2;
                str5 = str3;
                i5 = 0;
                d1.f(z0VarMAInternalUrlImageComposable$lambda$1, str5, modifier2, (y1.e) null, hVar, 0.0f, (j0) null, 0, composerD, i9, 232);
                composerD.t();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                composerD.v(-442677865);
                drawableMAInternalUrlImageComposable$lambda$4 = MAInternalUrlImageComposable$lambda$4(o1Var3);
                if (drawableMAInternalUrlImageComposable$lambda$4 == null) {
                    composerD.v(-442677866);
                    composerD.t();
                } else {
                    composerD.v(-442677865);
                    zR = composerD.R(drawableMAInternalUrlImageComposable$lambda$4);
                    objO4 = composerD.O();
                    if (zR) {
                        objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                            public final Object invoke(Object obj) {
                                return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (g2.f) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                            public final Object invoke(Object obj) {
                                return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (g2.f) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    w.b(modifier2, (Function1) objO4, composerD, i5);
                    composerD.t();
                    Unit unit3 = Unit.INSTANCE;
                }
                composerD.t();
            } else {
                composerD.v(-1953948254);
                composerD.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str4 = str5;
        } else {
            composerD.r();
            str4 = str3;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAImageComposableKt.MAInternalUrlImageComposable$lambda$9(modifier, str, num, mAImageCropStrategy, str4, hVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final z0 MAInternalUrlImageComposable$lambda$1(o1<z0> o1Var) {
        return (z0) o1Var.getValue();
    }

    private static final Drawable MAInternalUrlImageComposable$lambda$4(o1<Drawable> o1Var) {
        return (Drawable) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$1$1$picassoTarget$1, com.squareup.picasso.h0] */
    public static final m0 MAInternalUrlImageComposable$lambda$6$0(final o1 o1Var, final o1 o1Var2, String str, Integer num, n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        final ?? r6 = new h0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$1$1$picassoTarget$1
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                o1Var2.setValue(errorDrawable);
            }

            public void onBitmapLoaded(Bitmap bitmap, v.e from) {
                o1Var.setValue(bitmap != null ? j.c(bitmap) : null);
            }

            public void onPrepareLoad(Drawable placeHolderDrawable) {
                o1Var2.setValue(placeHolderDrawable);
            }
        };
        final v vVarH = v.h();
        if (m.b(str)) {
            c0 c0VarL = vVarH.l(str);
            if (num != null) {
                c0VarL.o(num.intValue());
                c0VarL.d(num.intValue());
            }
            c0VarL.k((h0) r6);
        }
        return new m0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$lambda$6$0$$inlined$onDispose$1
            public void dispose() {
                o1Var.setValue(null);
                o1Var2.setValue(null);
                vVarH.c(r6);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAInternalUrlImageComposable$lambda$8$0$0(Drawable drawable, g2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        g2.f.f2(fVar, j.c(j4.b.b(drawable, MathKt.roundToInt(Float.intBitsToFloat((int) (fVar.b() >> 32))), MathKt.roundToInt(Float.intBitsToFloat((int) (fVar.b() & 4294967295L))), (Bitmap.Config) null, 4, (Object) null)), 0L, 0.0f, (g) null, (j0) null, 0, 62, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAInternalUrlImageComposable$lambda$9(Modifier modifier, String str, Integer num, MAImageCropStrategy mAImageCropStrategy, String str2, h hVar, int i, int i2, Composer composer, int i3) {
        MAInternalUrlImageComposable(modifier, str, num, mAImageCropStrategy, str2, hVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Modifier adjustClippingOfCropStrategy(Modifier modifier, MAImageCropStrategy mAImageCropStrategy) {
        return (mAImageCropStrategy == MAImageCropStrategy.CIRCULAR || mAImageCropStrategy == MAImageCropStrategy.CENTER_CIRCULAR) ? c2.e.a(modifier, n0.h.g()) : modifier;
    }

    private static final h getContentScale(MAImageCropStrategy mAImageCropStrategy) {
        int i = WhenMappings.$EnumSwitchMapping$0[mAImageCropStrategy.ordinal()];
        if (i != 1 && i != 2) {
            return h.a.e();
        }
        return h.a.a();
    }
}
