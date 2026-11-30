package com.disney.wdpro.ma.jetpack.compose.composable.assets;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.j;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.z0;
import com.disney.wdpro.ma.jetpack.compose.composable.MAPeptasiaComposableKt;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import com.squareup.picasso.Target;
import j2.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v0;
import n1.w;
import n1.w0;
import n1.w3;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aG\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u001a²\u0006\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "assetType", _UrlKt.FRAGMENT_ENCODE_SET, "contentDescription", "Lx2/h;", "contentScale", _UrlKt.FRAGMENT_ENCODE_SET, "MAImageTypeComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/lang/String;Lx2/h;Ln1/m;II)V", "url", _UrlKt.FRAGMENT_ENCODE_SET, "placeholder", "Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;", "cropStrategy", "MAInternalUrlImageComposable", "(Landroidx/compose/ui/e;Ljava/lang/String;Ljava/lang/Integer;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;Ljava/lang/String;Lx2/h;Ln1/m;II)V", "getContentScale", "(Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Lx2/h;", "adjustClippingOfCropStrategy", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/images/MAImageCropStrategy;)Landroidx/compose/ui/e;", "Landroidx/compose/ui/graphics/z0;", "imageToBeLoaded", "Landroid/graphics/drawable/Drawable;", "placeholderDrawable", "ma-jetpack-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAImageComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAImageComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/assets/MAImageComposableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n+ 7 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 8 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 9 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,159:1\n1#2:160\n123#3:161\n123#3:162\n1282#4,6:163\n1282#4,6:169\n1282#4,6:175\n1282#4,6:181\n85#5:187\n117#5,2:188\n85#5:190\n117#5,2:191\n66#6,5:193\n57#7:198\n61#7:201\n60#8:199\n70#8:202\n22#9:200\n*S KotlinDebug\n*F\n+ 1 MAImageComposable.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/assets/MAImageComposableKt\n*L\n52#1:161\n65#1:162\n99#1:163,6\n100#1:169,6\n102#1:175,6\n138#1:181,6\n99#1:187\n99#1:188,2\n100#1:190\n100#1:191,2\n128#1:193,5\n139#1:198\n139#1:201\n139#1:199\n139#1:202\n139#1:200\n*E\n"})
public final class MAImageComposableKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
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
    public static final void MAImageTypeComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final MAAssetType.MAImageAsset mAImageAsset, @Nullable String str, @Nullable h hVar, @Nullable m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        androidx.compose.ui.e eVar2;
        int i3;
        String str2;
        int i4;
        h hVar2;
        int i5;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final String str3;
        final h hVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        String str4;
        h hVar4;
        MAImageAssetType.MAImageUrl imageType;
        MAImageCropStrategy cropStrategy;
        androidx.compose.ui.e eVar5;
        Float sizeInDp;
        androidx.compose.ui.e eVarR;
        h contentScale;
        Float sizeInDp2;
        androidx.compose.ui.e eVarR2;
        h hVarG;
        Intrinsics.checkNotNullParameter(mAImageAsset, "assetType");
        m mVarA = mVar.A(347411673);
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(mAImageAsset) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                str2 = str;
                i3 |= mVarA.changed(str2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    hVar2 = hVar;
                    if (mVarA.changed(hVar2)) {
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
                if (mVarA.e(z, i3 & 1)) {
                    if (i6 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i7 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    hVar4 = i4 == 0 ? hVar2 : null;
                    if (w.P()) {
                        w.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                    }
                    imageType = mAImageAsset.getImageType();
                    cropStrategy = mAImageAsset.getCropStrategy();
                    if (imageType instanceof MAImageAssetType.MAImageUrl) {
                        mVarA.s(-1129709623);
                        MAImageAssetType.MAImageUrl mAImageUrl = imageType;
                        sizeInDp2 = mAImageUrl.getSizeInDp();
                        if (sizeInDp2 != null || (eVarR2 = i3.r(eVar4, x3.h.h(sizeInDp2.floatValue()))) == null) {
                            eVarR2 = eVar4;
                        }
                        String url = mAImageUrl.getUrl();
                        Integer placeholderResId = mAImageUrl.getPlaceholderResId();
                        if (hVar4 == null) {
                            hVarG = h.a.g();
                        } else {
                            hVarG = hVar4;
                        }
                        MAInternalUrlImageComposable(eVarR2, url, placeholderResId, cropStrategy, str4, hVarG, mVarA, (i3 << 6) & 57344, 0);
                        mVarA.q();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAResourceImage) {
                            mVarA.s(-1129139874);
                            MAImageAssetType.MAResourceImage mAResourceImage = (MAImageAssetType.MAResourceImage) imageType;
                            sizeInDp = mAResourceImage.getSizeInDp();
                            if (sizeInDp != null || (eVarR = i3.r(eVar4, x3.h.h(sizeInDp.floatValue()))) == null) {
                                eVarR = eVar4;
                            }
                            androidx.compose.ui.e eVarAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(eVarR, cropStrategy);
                            l2.d dVarC = e3.d.c(mAResourceImage.getResourceId(), mVarA, 0);
                            if (hVar4 == null) {
                                contentScale = getContentScale(cropStrategy);
                            } else {
                                contentScale = hVar4;
                            }
                            String str5 = str4;
                            d1.c(dVarC, str5, eVarAdjustClippingOfCropStrategy, (b2.e) null, contentScale, 0.0f, (j0) null, mVarA, (i3 >> 3) & 112, 104);
                            str4 = str5;
                            mVarA = mVarA;
                            mVarA.q();
                        } else {
                            if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                                mVarA.s(-1144821322);
                                mVarA.q();
                                throw new NoWhenBranchMatchedException();
                            }
                            mVarA.s(-1128625336);
                            MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = (MAImageAssetType.MAPeptasiaIcon) imageType;
                            String str6 = str4;
                            eVar5 = eVar4;
                            MAPeptasiaComposableKt.MAPeptasiaComposable(eVar5, mAPeptasiaIcon.getPeptasiaText(), mAPeptasiaIcon.getColorType(), mAPeptasiaIcon.getSize(), null, str6, mVarA, (i3 & 14) | ((i3 << 9) & 458752), 16);
                            str4 = str6;
                            mVarA.q();
                        }
                        if (w.P()) {
                            w.X();
                        }
                        hVar3 = hVar4;
                        eVar3 = eVar5;
                        str3 = str4;
                    }
                    eVar5 = eVar4;
                    if (w.P()) {
                        w.X();
                    }
                    hVar3 = hVar4;
                    eVar3 = eVar5;
                    str3 = str4;
                } else {
                    mVarA.n();
                    eVar3 = eVar2;
                    str3 = str2;
                    hVar3 = hVar2;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                        public final Object invoke(Object obj, Object obj2) {
                            return MAImageComposableKt.MAImageTypeComposable$lambda$2(eVar3, mAImageAsset, str3, hVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 == 0) {
                }
                if (w.P()) {
                    w.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                }
                imageType = mAImageAsset.getImageType();
                cropStrategy = mAImageAsset.getCropStrategy();
                if (imageType instanceof MAImageAssetType.MAImageUrl) {
                    mVarA.s(-1129709623);
                    MAImageAssetType.MAImageUrl mAImageUrl2 = imageType;
                    sizeInDp2 = mAImageUrl2.getSizeInDp();
                    if (sizeInDp2 != null) {
                        eVarR2 = eVar4;
                    } else {
                        eVarR2 = eVar4;
                    }
                    String url2 = mAImageUrl2.getUrl();
                    Integer placeholderResId2 = mAImageUrl2.getPlaceholderResId();
                    if (hVar4 == null) {
                        hVarG = h.a.g();
                    } else {
                        hVarG = hVar4;
                    }
                    MAInternalUrlImageComposable(eVarR2, url2, placeholderResId2, cropStrategy, str4, hVarG, mVarA, (i3 << 6) & 57344, 0);
                    mVarA.q();
                } else {
                    if (imageType instanceof MAImageAssetType.MAResourceImage) {
                        mVarA.s(-1129139874);
                        MAImageAssetType.MAResourceImage mAResourceImage2 = (MAImageAssetType.MAResourceImage) imageType;
                        sizeInDp = mAResourceImage2.getSizeInDp();
                        if (sizeInDp != null) {
                            eVarR = eVar4;
                        } else {
                            eVarR = eVar4;
                        }
                        androidx.compose.ui.e eVarAdjustClippingOfCropStrategy2 = adjustClippingOfCropStrategy(eVarR, cropStrategy);
                        l2.d dVarC2 = e3.d.c(mAResourceImage2.getResourceId(), mVarA, 0);
                        if (hVar4 == null) {
                            contentScale = getContentScale(cropStrategy);
                        } else {
                            contentScale = hVar4;
                        }
                        String str7 = str4;
                        d1.c(dVarC2, str7, eVarAdjustClippingOfCropStrategy2, (b2.e) null, contentScale, 0.0f, (j0) null, mVarA, (i3 >> 3) & 112, 104);
                        str4 = str7;
                        mVarA = mVarA;
                        mVarA.q();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                            mVarA.s(-1144821322);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(-1128625336);
                        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon2 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                        String str8 = str4;
                        eVar5 = eVar4;
                        MAPeptasiaComposableKt.MAPeptasiaComposable(eVar5, mAPeptasiaIcon2.getPeptasiaText(), mAPeptasiaIcon2.getColorType(), mAPeptasiaIcon2.getSize(), null, str8, mVarA, (i3 & 14) | ((i3 << 9) & 458752), 16);
                        str4 = str8;
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    hVar3 = hVar4;
                    eVar3 = eVar5;
                    str3 = str4;
                }
                eVar5 = eVar4;
                if (w.P()) {
                    w.X();
                }
                hVar3 = hVar4;
                eVar3 = eVar5;
                str3 = str4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str3 = str2;
                hVar3 = hVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAImageTypeComposable$lambda$2(eVar3, mAImageAsset, str3, hVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.changed(hVar2)) {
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
            if (mVarA.e(z, i3 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i7 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                if (i4 == 0) {
                }
                if (w.P()) {
                    w.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
                }
                imageType = mAImageAsset.getImageType();
                cropStrategy = mAImageAsset.getCropStrategy();
                if (imageType instanceof MAImageAssetType.MAImageUrl) {
                    mVarA.s(-1129709623);
                    MAImageAssetType.MAImageUrl mAImageUrl3 = imageType;
                    sizeInDp2 = mAImageUrl3.getSizeInDp();
                    if (sizeInDp2 != null) {
                        eVarR2 = eVar4;
                    } else {
                        eVarR2 = eVar4;
                    }
                    String url3 = mAImageUrl3.getUrl();
                    Integer placeholderResId3 = mAImageUrl3.getPlaceholderResId();
                    if (hVar4 == null) {
                        hVarG = h.a.g();
                    } else {
                        hVarG = hVar4;
                    }
                    MAInternalUrlImageComposable(eVarR2, url3, placeholderResId3, cropStrategy, str4, hVarG, mVarA, (i3 << 6) & 57344, 0);
                    mVarA.q();
                } else {
                    if (imageType instanceof MAImageAssetType.MAResourceImage) {
                        mVarA.s(-1129139874);
                        MAImageAssetType.MAResourceImage mAResourceImage3 = (MAImageAssetType.MAResourceImage) imageType;
                        sizeInDp = mAResourceImage3.getSizeInDp();
                        if (sizeInDp != null) {
                            eVarR = eVar4;
                        } else {
                            eVarR = eVar4;
                        }
                        androidx.compose.ui.e eVarAdjustClippingOfCropStrategy3 = adjustClippingOfCropStrategy(eVarR, cropStrategy);
                        l2.d dVarC3 = e3.d.c(mAResourceImage3.getResourceId(), mVarA, 0);
                        if (hVar4 == null) {
                            contentScale = getContentScale(cropStrategy);
                        } else {
                            contentScale = hVar4;
                        }
                        String str9 = str4;
                        d1.c(dVarC3, str9, eVarAdjustClippingOfCropStrategy3, (b2.e) null, contentScale, 0.0f, (j0) null, mVarA, (i3 >> 3) & 112, 104);
                        str4 = str9;
                        mVarA = mVarA;
                        mVarA.q();
                    } else {
                        if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                            mVarA.s(-1144821322);
                            mVarA.q();
                            throw new NoWhenBranchMatchedException();
                        }
                        mVarA.s(-1128625336);
                        MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon3 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                        String str10 = str4;
                        eVar5 = eVar4;
                        MAPeptasiaComposableKt.MAPeptasiaComposable(eVar5, mAPeptasiaIcon3.getPeptasiaText(), mAPeptasiaIcon3.getColorType(), mAPeptasiaIcon3.getSize(), null, str10, mVarA, (i3 & 14) | ((i3 << 9) & 458752), 16);
                        str4 = str10;
                        mVarA.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    hVar3 = hVar4;
                    eVar3 = eVar5;
                    str3 = str4;
                }
                eVar5 = eVar4;
                if (w.P()) {
                    w.X();
                }
                hVar3 = hVar4;
                eVar3 = eVar5;
                str3 = str4;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                str3 = str2;
                hVar3 = hVar2;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAImageTypeComposable$lambda$2(eVar3, mAImageAsset, str3, hVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z, i3 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i7 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            if (i4 == 0) {
            }
            if (w.P()) {
                w.Y(347411673, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageTypeComposable (MAImageComposable.kt:46)");
            }
            imageType = mAImageAsset.getImageType();
            cropStrategy = mAImageAsset.getCropStrategy();
            if (imageType instanceof MAImageAssetType.MAImageUrl) {
                mVarA.s(-1129709623);
                MAImageAssetType.MAImageUrl mAImageUrl4 = imageType;
                sizeInDp2 = mAImageUrl4.getSizeInDp();
                if (sizeInDp2 != null) {
                    eVarR2 = eVar4;
                } else {
                    eVarR2 = eVar4;
                }
                String url4 = mAImageUrl4.getUrl();
                Integer placeholderResId4 = mAImageUrl4.getPlaceholderResId();
                if (hVar4 == null) {
                    hVarG = h.a.g();
                } else {
                    hVarG = hVar4;
                }
                MAInternalUrlImageComposable(eVarR2, url4, placeholderResId4, cropStrategy, str4, hVarG, mVarA, (i3 << 6) & 57344, 0);
                mVarA.q();
            } else {
                if (imageType instanceof MAImageAssetType.MAResourceImage) {
                    mVarA.s(-1129139874);
                    MAImageAssetType.MAResourceImage mAResourceImage4 = (MAImageAssetType.MAResourceImage) imageType;
                    sizeInDp = mAResourceImage4.getSizeInDp();
                    if (sizeInDp != null) {
                        eVarR = eVar4;
                    } else {
                        eVarR = eVar4;
                    }
                    androidx.compose.ui.e eVarAdjustClippingOfCropStrategy4 = adjustClippingOfCropStrategy(eVarR, cropStrategy);
                    l2.d dVarC4 = e3.d.c(mAResourceImage4.getResourceId(), mVarA, 0);
                    if (hVar4 == null) {
                        contentScale = getContentScale(cropStrategy);
                    } else {
                        contentScale = hVar4;
                    }
                    String str11 = str4;
                    d1.c(dVarC4, str11, eVarAdjustClippingOfCropStrategy4, (b2.e) null, contentScale, 0.0f, (j0) null, mVarA, (i3 >> 3) & 112, 104);
                    str4 = str11;
                    mVarA = mVarA;
                    mVarA.q();
                } else {
                    if (imageType instanceof MAImageAssetType.MAPeptasiaIcon) {
                        mVarA.s(-1144821322);
                        mVarA.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVarA.s(-1128625336);
                    MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon4 = (MAImageAssetType.MAPeptasiaIcon) imageType;
                    String str12 = str4;
                    eVar5 = eVar4;
                    MAPeptasiaComposableKt.MAPeptasiaComposable(eVar5, mAPeptasiaIcon4.getPeptasiaText(), mAPeptasiaIcon4.getColorType(), mAPeptasiaIcon4.getSize(), null, str12, mVarA, (i3 & 14) | ((i3 << 9) & 458752), 16);
                    str4 = str12;
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                hVar3 = hVar4;
                eVar3 = eVar5;
                str3 = str4;
            }
            eVar5 = eVar4;
            if (w.P()) {
                w.X();
            }
            hVar3 = hVar4;
            eVar3 = eVar5;
            str3 = str4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            str3 = str2;
            hVar3 = hVar2;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAImageComposableKt.MAImageTypeComposable$lambda$2(eVar3, mAImageAsset, str3, hVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit MAImageTypeComposable$lambda$2(androidx.compose.ui.e eVar, MAAssetType.MAImageAsset mAImageAsset, String str, h hVar, int i, int i2, m mVar, int i3) throws NoWhenBranchMatchedException {
        MAImageTypeComposable(eVar, mAImageAsset, str, hVar, mVar, b3.a(i | 1), i2);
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
    public static final void MAInternalUrlImageComposable(@NotNull final androidx.compose.ui.e eVar, @NotNull final String str, @Nullable final Integer num, @NotNull final MAImageCropStrategy mAImageCropStrategy, @Nullable String str2, @NotNull final h hVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        String str3;
        boolean z;
        final String str4;
        w3 w3VarC;
        Unit unit;
        androidx.compose.ui.e eVarAdjustClippingOfCropStrategy;
        Object objN;
        m.a aVar;
        final b2 b2Var;
        Object objN2;
        final b2 b2Var2;
        boolean z2;
        boolean z3;
        Object objN3;
        int i4;
        z0 z0VarMAInternalUrlImageComposable$lambda$1;
        androidx.compose.ui.e eVar2;
        b2 b2Var3;
        String str5;
        int i5;
        final Drawable drawableMAInternalUrlImageComposable$lambda$4;
        boolean zP;
        Object objN4;
        int i6;
        Intrinsics.checkNotNullParameter(eVar, "modifier");
        Intrinsics.checkNotNullParameter(str, "url");
        Intrinsics.checkNotNullParameter(mAImageCropStrategy, "cropStrategy");
        Intrinsics.checkNotNullParameter(hVar, "contentScale");
        m mVarA = mVar.A(-1534992488);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(num) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.w(mAImageCropStrategy.ordinal()) ? 2048 : 1024;
        }
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                str3 = str2;
                i3 |= mVarA.changed(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
            }
            if ((196608 & i) == 0) {
                if (mVarA.changed(hVar)) {
                    i6 = 131072;
                } else {
                    i6 = 65536;
                }
                i3 |= i6;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                unit = null;
                if (i7 != 0) {
                    str3 = null;
                }
                if (w.P()) {
                    w.Y(-1534992488, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAInternalUrlImageComposable (MAImageComposable.kt:95)");
                }
                eVarAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(eVar, mAImageCropStrategy);
                objN = mVarA.N();
                aVar = m.a;
                if (objN == aVar.a()) {
                    objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                objN2 = mVarA.N();
                if (objN2 == aVar.a()) {
                    objN2 = j4.i((Object) null, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                b2Var2 = (b2) objN2;
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = z2 | ((i3 & 896) == 256);
                objN3 = mVarA.N();
                if (z3 || objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                        public final Object invoke(Object obj) {
                            return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(b2Var, b2Var2, str, num, (w0) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                i4 = i3 >> 3;
                n1.z0.c(str, (Function1) objN3, mVarA, i4 & 14);
                z0VarMAInternalUrlImageComposable$lambda$1 = MAInternalUrlImageComposable$lambda$1(b2Var);
                if (z0VarMAInternalUrlImageComposable$lambda$1 == null) {
                    mVarA.s(-442844708);
                    mVarA.q();
                    b2Var3 = b2Var2;
                    str5 = str3;
                    i5 = 0;
                    eVar2 = eVarAdjustClippingOfCropStrategy;
                } else {
                    mVarA.s(-442844707);
                    int i8 = ((i3 >> 9) & 112) | (i4 & 57344);
                    eVar2 = eVarAdjustClippingOfCropStrategy;
                    b2Var3 = b2Var2;
                    str5 = str3;
                    i5 = 0;
                    d1.g(z0VarMAInternalUrlImageComposable$lambda$1, str5, eVar2, (b2.e) null, hVar, 0.0f, (j0) null, 0, mVarA, i8, 232);
                    mVarA.q();
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    mVarA.s(-442677865);
                    drawableMAInternalUrlImageComposable$lambda$4 = MAInternalUrlImageComposable$lambda$4(b2Var3);
                    if (drawableMAInternalUrlImageComposable$lambda$4 == null) {
                        mVarA.s(-442677866);
                        mVarA.q();
                    } else {
                        mVarA.s(-442677865);
                        zP = mVarA.P(drawableMAInternalUrlImageComposable$lambda$4);
                        objN4 = mVarA.N();
                        if (zP || objN4 == aVar.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                                public final Object invoke(Object obj) {
                                    return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (j2.f) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        androidx.compose.foundation.w.b(eVar2, (Function1) objN4, mVarA, i5);
                        mVarA.q();
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVarA.q();
                } else {
                    mVarA.s(-1953948254);
                    mVarA.q();
                }
                if (w.P()) {
                    w.X();
                }
                str4 = str5;
            } else {
                mVarA.n();
                str4 = str3;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$9(eVar, str, num, mAImageCropStrategy, str4, hVar, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str3 = str2;
        if ((196608 & i) == 0) {
            if (mVarA.changed(hVar)) {
                i6 = 131072;
            } else {
                i6 = 65536;
            }
            i3 |= i6;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            unit = null;
            if (i7 != 0) {
                str3 = null;
            }
            if (w.P()) {
                w.Y(-1534992488, i3, -1, "com.disney.wdpro.ma.jetpack.compose.composable.assets.MAInternalUrlImageComposable (MAImageComposable.kt:95)");
            }
            eVarAdjustClippingOfCropStrategy = adjustClippingOfCropStrategy(eVar, mAImageCropStrategy);
            objN = mVarA.N();
            aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = j4.i((Object) null, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            b2Var2 = (b2) objN2;
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = z2 | ((i3 & 896) == 256);
            objN3 = mVarA.N();
            if (z3) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                    public final Object invoke(Object obj) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(b2Var, b2Var2, str, num, (w0) obj);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.d
                    public final Object invoke(Object obj) {
                        return MAImageComposableKt.MAInternalUrlImageComposable$lambda$6$0(b2Var, b2Var2, str, num, (w0) obj);
                    }
                };
                mVarA.G(objN3);
            }
            i4 = i3 >> 3;
            n1.z0.c(str, (Function1) objN3, mVarA, i4 & 14);
            z0VarMAInternalUrlImageComposable$lambda$1 = MAInternalUrlImageComposable$lambda$1(b2Var);
            if (z0VarMAInternalUrlImageComposable$lambda$1 == null) {
                mVarA.s(-442844708);
                mVarA.q();
                b2Var3 = b2Var2;
                str5 = str3;
                i5 = 0;
                eVar2 = eVarAdjustClippingOfCropStrategy;
            } else {
                mVarA.s(-442844707);
                int i9 = ((i3 >> 9) & 112) | (i4 & 57344);
                eVar2 = eVarAdjustClippingOfCropStrategy;
                b2Var3 = b2Var2;
                str5 = str3;
                i5 = 0;
                d1.g(z0VarMAInternalUrlImageComposable$lambda$1, str5, eVar2, (b2.e) null, hVar, 0.0f, (j0) null, 0, mVarA, i9, 232);
                mVarA.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVarA.s(-442677865);
                drawableMAInternalUrlImageComposable$lambda$4 = MAInternalUrlImageComposable$lambda$4(b2Var3);
                if (drawableMAInternalUrlImageComposable$lambda$4 == null) {
                    mVarA.s(-442677866);
                    mVarA.q();
                } else {
                    mVarA.s(-442677865);
                    zP = mVarA.P(drawableMAInternalUrlImageComposable$lambda$4);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                            public final Object invoke(Object obj) {
                                return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (j2.f) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.e
                            public final Object invoke(Object obj) {
                                return MAImageComposableKt.MAInternalUrlImageComposable$lambda$8$0$0(drawableMAInternalUrlImageComposable$lambda$4, (j2.f) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    androidx.compose.foundation.w.b(eVar2, (Function1) objN4, mVarA, i5);
                    mVarA.q();
                    Unit unit3 = Unit.INSTANCE;
                }
                mVarA.q();
            } else {
                mVarA.s(-1953948254);
                mVarA.q();
            }
            if (w.P()) {
                w.X();
            }
            str4 = str5;
        } else {
            mVarA.n();
            str4 = str3;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.f
                public final Object invoke(Object obj, Object obj2) {
                    return MAImageComposableKt.MAInternalUrlImageComposable$lambda$9(eVar, str, num, mAImageCropStrategy, str4, hVar, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final z0 MAInternalUrlImageComposable$lambda$1(b2<z0> b2Var) {
        return (z0) b2Var.getValue();
    }

    private static final Drawable MAInternalUrlImageComposable$lambda$4(b2<Drawable> b2Var) {
        return (Drawable) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$1$1$picassoTarget$1, com.squareup.picasso.Target] */
    public static final v0 MAInternalUrlImageComposable$lambda$6$0(final b2 b2Var, final b2 b2Var2, String str, Integer num, w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        final ?? r6 = new Target() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$1$1$picassoTarget$1
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                b2Var2.setValue(errorDrawable);
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                b2Var.setValue(bitmap != null ? j.c(bitmap) : null);
            }

            public void onPrepareLoad(Drawable placeHolderDrawable) {
                b2Var2.setValue(placeHolderDrawable);
            }
        };
        final Picasso picasso = Picasso.get();
        if (fb.m.b(str)) {
            RequestCreator requestCreatorLoad = picasso.load(str);
            if (num != null) {
                requestCreatorLoad.placeholder(num.intValue());
                requestCreatorLoad.error(num.intValue());
            }
            requestCreatorLoad.into((Target) r6);
        }
        return new v0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.assets.MAImageComposableKt$MAInternalUrlImageComposable$lambda$6$0$$inlined$onDispose$1
            public void dispose() {
                b2Var.setValue(null);
                b2Var2.setValue(null);
                picasso.cancelRequest(r6);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAInternalUrlImageComposable$lambda$8$0$0(Drawable drawable, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        j2.f.J(fVar, j.c(n4.b.b(drawable, MathKt.roundToInt(Float.intBitsToFloat((int) (fVar.b() >> 32))), MathKt.roundToInt(Float.intBitsToFloat((int) (fVar.b() & 4294967295L))), (Bitmap.Config) null, 4, (Object) null)), 0L, 0.0f, (g) null, (j0) null, 0, 62, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAInternalUrlImageComposable$lambda$9(androidx.compose.ui.e eVar, String str, Integer num, MAImageCropStrategy mAImageCropStrategy, String str2, h hVar, int i, int i2, m mVar, int i3) {
        MAInternalUrlImageComposable(eVar, str, num, mAImageCropStrategy, str2, hVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final androidx.compose.ui.e adjustClippingOfCropStrategy(androidx.compose.ui.e eVar, MAImageCropStrategy mAImageCropStrategy) {
        return (mAImageCropStrategy == MAImageCropStrategy.CIRCULAR || mAImageCropStrategy == MAImageCropStrategy.CENTER_CIRCULAR) ? f2.e.a(eVar, o0.h.g()) : eVar;
    }

    private static final h getContentScale(MAImageCropStrategy mAImageCropStrategy) {
        int i = WhenMappings.$EnumSwitchMapping$0[mAImageCropStrategy.ordinal()];
        if (i != 1 && i != 2) {
            return h.a.e();
        }
        return h.a.a();
    }
}
