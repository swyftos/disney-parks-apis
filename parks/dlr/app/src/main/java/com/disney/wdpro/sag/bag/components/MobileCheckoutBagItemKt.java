package com.disney.wdpro.sag.bag.components;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.q0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.platform.g1;
import c1.oa;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.common.custom.DiscountItemView;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.databinding.ItemScanngoProductBinding;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import j3.g3;
import j3.o0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001ae\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002%\b\u0002\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00022%\b\u0002\u0010\t\u001a\u001f\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0001\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;", "model", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", ServicesConstants.NAME, ServicesConstants.VALUE, "", "onQuantityChanged", "onRemove", "MobileCheckoutBagItem", "(Lcom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCheckoutBagItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCheckoutBagItem.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,159:1\n75#2:160\n1#3:161\n113#4:162\n113#4:210\n113#4:211\n113#4:218\n1282#5,6:163\n1282#5,6:212\n1282#5,6:223\n1878#6,3:169\n87#7:172\n83#7,10:173\n94#7:222\n80#8,6:183\n87#8,3:198\n90#8,2:207\n94#8:221\n391#9,9:189\n400#9:209\n401#9,2:219\n4360#10,6:201\n*S KotlinDebug\n*F\n+ 1 MobileCheckoutBagItem.kt\ncom/disney/wdpro/sag/bag/components/MobileCheckoutBagItemKt\n*L\n54#1:160\n55#1:162\n106#1:210\n108#1:211\n129#1:218\n58#1:163,6\n110#1:212,6\n143#1:223,6\n83#1:169,3\n102#1:172\n102#1:173,10\n102#1:222\n102#1:183,6\n102#1:198,3\n102#1:207,2\n102#1:221\n102#1:189,9\n102#1:209\n102#1:219,2\n102#1:201,6\n*E\n"})
public final class MobileCheckoutBagItemKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0070  */
    /* JADX WARN: Code duplicated, block: B:42:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:71:0x0102  */
    /* JADX WARN: Code duplicated, block: B:73:0x0108  */
    /* JADX WARN: Code duplicated, block: B:76:0x0113  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    public static final void MobileCheckoutBagItem(@NotNull final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, @Nullable Function1<? super Integer, Unit> function1, @Nullable Function1<? super MobileCheckoutBagItemModel, Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        Function1<? super Integer, Unit> function3;
        int i4;
        Function1<? super MobileCheckoutBagItemModel, Unit> function4;
        int i5;
        boolean z;
        final Function1<? super Integer, Unit> function5;
        final Function1<? super MobileCheckoutBagItemModel, Unit> function6;
        w3 w3VarC;
        final Function1<? super MobileCheckoutBagItemModel, Unit> function7;
        int i6;
        final int iT1;
        Object objN;
        n1.m.a aVar;
        boolean z2;
        boolean z3;
        Object objN2;
        final Function1<? super Integer, Unit> function8;
        Intrinsics.checkNotNullParameter(mobileCheckoutBagItemModel, "model");
        n1.m mVarA = mVar.A(263053788);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(mobileCheckoutBagItemModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function3 = function1;
                i3 |= mVarA.P(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i7 != 0) {
                        function3 = null;
                    }
                    if (i4 != 0) {
                        function7 = null;
                    } else {
                        function7 = function4;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(263053788, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutBagItem (MobileCheckoutBagItem.kt:51)");
                    }
                    x3.d dVar = (x3.d) mVarA.l(g1.f());
                    if (function3 != 0) {
                        i6 = 12;
                    } else {
                        i6 = 18;
                    }
                    iT1 = (int) dVar.T1(x3.h.h(i6));
                    objN = mVarA.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1.INSTANCE;
                        mVarA.G(objN);
                    }
                    Function3 function9 = (KFunction) objN;
                    boolean zW = mVarA.w(iT1) | mVarA.P(mobileCheckoutBagItemModel) | mVarA.P(mobileCheckoutBagItemModel);
                    if ((i3 & 112) == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zW | z2 | ((i3 & 896) == 256);
                    objN2 = mVarA.N();
                    if (!z3 || objN2 == aVar.a()) {
                        function8 = function3;
                        Function1 function10 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                            public final Object invoke(Object obj) {
                                return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                            }
                        };
                        mVarA.G(function10);
                        objN2 = function10;
                    } else {
                        function8 = function3;
                    }
                    androidx.compose.ui.viewinterop.k.l(function9, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 6, 2);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function5 = function8;
                    function6 = function7;
                } else {
                    mVarA.n();
                    function5 = function3;
                    function6 = function4;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.b
                        public final Object invoke(Object obj, Object obj2) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$2(mobileCheckoutBagItemModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function4 = function2;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i7 != 0) {
                    function3 = null;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(263053788, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutBagItem (MobileCheckoutBagItem.kt:51)");
                }
                x3.d dVar2 = (x3.d) mVarA.l(g1.f());
                if (function3 != 0) {
                    i6 = 12;
                } else {
                    i6 = 18;
                }
                iT1 = (int) dVar2.T1(x3.h.h(i6));
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1.INSTANCE;
                    mVarA.G(objN);
                }
                Function3 function11 = (KFunction) objN;
                boolean zW2 = mVarA.w(iT1) | mVarA.P(mobileCheckoutBagItemModel) | mVarA.P(mobileCheckoutBagItemModel);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zW2 | z2 | ((i3 & 896) == 256);
                objN2 = mVarA.N();
                if (z3) {
                    function8 = function3;
                    Function1 function12 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                        }
                    };
                    mVarA.G(function12);
                    objN2 = function12;
                } else {
                    function8 = function3;
                    Function1 function13 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                        }
                    };
                    mVarA.G(function13);
                    objN2 = function13;
                }
                androidx.compose.ui.viewinterop.k.l(function11, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 6, 2);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function5 = function8;
                function6 = function7;
            } else {
                mVarA.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$2(mobileCheckoutBagItemModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function3 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function4 = function2;
                if (mVarA.P(function4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i7 != 0) {
                    function3 = null;
                }
                if (i4 != 0) {
                    function7 = null;
                } else {
                    function7 = function4;
                }
                if (n1.w.P()) {
                    n1.w.Y(263053788, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutBagItem (MobileCheckoutBagItem.kt:51)");
                }
                x3.d dVar3 = (x3.d) mVarA.l(g1.f());
                if (function3 != 0) {
                    i6 = 12;
                } else {
                    i6 = 18;
                }
                iT1 = (int) dVar3.T1(x3.h.h(i6));
                objN = mVarA.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1.INSTANCE;
                    mVarA.G(objN);
                }
                Function3 function14 = (KFunction) objN;
                boolean zW3 = mVarA.w(iT1) | mVarA.P(mobileCheckoutBagItemModel) | mVarA.P(mobileCheckoutBagItemModel);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zW3 | z2 | ((i3 & 896) == 256);
                objN2 = mVarA.N();
                if (z3) {
                    function8 = function3;
                    Function1 function15 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                        }
                    };
                    mVarA.G(function15);
                    objN2 = function15;
                } else {
                    function8 = function3;
                    Function1 function16 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                        }
                    };
                    mVarA.G(function16);
                    objN2 = function16;
                }
                androidx.compose.ui.viewinterop.k.l(function14, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 6, 2);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function5 = function8;
                function6 = function7;
            } else {
                mVarA.n();
                function5 = function3;
                function6 = function4;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.b
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$2(mobileCheckoutBagItemModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i7 != 0) {
                function3 = null;
            }
            if (i4 != 0) {
                function7 = null;
            } else {
                function7 = function4;
            }
            if (n1.w.P()) {
                n1.w.Y(263053788, i3, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutBagItem (MobileCheckoutBagItem.kt:51)");
            }
            x3.d dVar4 = (x3.d) mVarA.l(g1.f());
            if (function3 != 0) {
                i6 = 12;
            } else {
                i6 = 18;
            }
            iT1 = (int) dVar4.T1(x3.h.h(i6));
            objN = mVarA.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = MobileCheckoutBagItemKt$MobileCheckoutBagItem$1$1$1.INSTANCE;
                mVarA.G(objN);
            }
            Function3 function17 = (KFunction) objN;
            boolean zW4 = mVarA.w(iT1) | mVarA.P(mobileCheckoutBagItemModel) | mVarA.P(mobileCheckoutBagItemModel);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zW4 | z2 | ((i3 & 896) == 256);
            objN2 = mVarA.N();
            if (z3) {
                function8 = function3;
                Function1 function18 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                    public final Object invoke(Object obj) {
                        return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                    }
                };
                mVarA.G(function18);
                objN2 = function18;
            } else {
                function8 = function3;
                Function1 function19 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.a
                    public final Object invoke(Object obj) {
                        return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0(iT1, mobileCheckoutBagItemModel, mobileCheckoutBagItemModel, function8, function7, (ItemScanngoProductBinding) obj);
                    }
                };
                mVarA.G(function19);
                objN2 = function19;
            }
            androidx.compose.ui.viewinterop.k.l(function17, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 6, 2);
            if (n1.w.P()) {
                n1.w.X();
            }
            function5 = function8;
            function6 = function7;
        } else {
            mVarA.n();
            function5 = function3;
            function6 = function4;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.bag.components.b
                public final Object invoke(Object obj, Object obj2) {
                    return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$2(mobileCheckoutBagItemModel, function5, function6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.View, com.disney.wdpro.sag.common.custom.DiscountItemView] */
    public static final Unit MobileCheckoutBagItem$lambda$1$1$0(int i, final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, final MobileCheckoutBagItemModel mobileCheckoutBagItemModel2, final Function1 function1, final Function1 function2, ItemScanngoProductBinding itemScanngoProductBinding) {
        Intrinsics.checkNotNullParameter(itemScanngoProductBinding, "$this$AndroidViewBinding");
        Context context = itemScanngoProductBinding.itemPrice.getContext();
        int i2 = 0;
        itemScanngoProductBinding.productContainer.setPadding(0, 0, 0, i);
        itemScanngoProductBinding.productName.setText(mobileCheckoutBagItemModel.getName());
        itemScanngoProductBinding.productSku.setText(mobileCheckoutBagItemModel.getSku());
        String image = mobileCheckoutBagItemModel.getImage();
        if (image == null || image.length() <= 0) {
            itemScanngoProductBinding.productImage.setImageResource(R.drawable.ic_product_placeholder);
        } else {
            com.squareup.picasso.v.h().l(mobileCheckoutBagItemModel.getImage()).q(R.drawable.ic_product_placeholder).d(R.drawable.ic_product_placeholder).j(itemScanngoProductBinding.productImage);
        }
        itemScanngoProductBinding.accessibilityNameSkuProduct.setContentDescription(mobileCheckoutBagItemModel.getContentDescriptionForProductSku());
        String string = context.getString(R.string.scanngo_price_format, Float.valueOf(mobileCheckoutBagItemModel.getCost()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        itemScanngoProductBinding.itemPrice.setText(string);
        itemScanngoProductBinding.itemPrice.setContentDescription(context.getString(R.string.scanngo_accessibility_base_price, string));
        itemScanngoProductBinding.totalPriceContainer.setText(context.getString(R.string.scanngo_subtotal_amount, Float.valueOf(mobileCheckoutBagItemModel.getTotal())));
        TextView textView = itemScanngoProductBinding.totalPriceContainer;
        textView.setContentDescription(context.getString(R.string.scanngo_accessibility_item_total, textView.getText()));
        List<CartItemWithDiscounts.DiscountResponse> discounts = mobileCheckoutBagItemModel.getDiscounts();
        Integer numValueOf = discounts != null ? Integer.valueOf(discounts.size()) : null;
        itemScanngoProductBinding.discountAndPromotionsContainer.removeAllViews();
        List<CartItemWithDiscounts.DiscountResponse> discounts2 = mobileCheckoutBagItemModel.getDiscounts();
        if (discounts2 != null) {
            for (Object obj : discounts2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                CartItemWithDiscounts.DiscountResponse discountResponse = (CartItemWithDiscounts.DiscountResponse) obj;
                Intrinsics.checkNotNull(context);
                ?? discountItemView = new DiscountItemView(context, null, 0, 6, null);
                discountItemView.setPrice(discountResponse.getShortDescription(), discountResponse.getDiscountValue());
                String string2 = context.getString(R.string.scanngo_accessibility_item_promos_count, Integer.valueOf(i3), numValueOf, discountResponse.getShortDescription());
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                discountItemView.setItemDiscountNameContentDescription(string2);
                itemScanngoProductBinding.discountAndPromotionsContainer.addView(discountItemView);
                i2 = i3;
            }
        }
        itemScanngoProductBinding.quantityStepperComposeView.setContent(v1.v.c(1894389314, true, new Function2() { // from class: com.disney.wdpro.sag.bag.components.c
            public final Object invoke(Object obj2, Object obj3) {
                return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0$1(mobileCheckoutBagItemModel2, function1, function2, mobileCheckoutBagItemModel, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutBagItem$lambda$1$1$0$1(final MobileCheckoutBagItemModel mobileCheckoutBagItemModel, final Function1 function1, final Function1 function2, MobileCheckoutBagItemModel mobileCheckoutBagItemModel2, n1.m mVar, int i) {
        f0.m mVar2;
        n1.m mVar3 = mVar;
        if (mVar3.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1894389314, i, -1, "com.disney.wdpro.sag.bag.components.MobileCheckoutBagItem.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MobileCheckoutBagItem.kt:95)");
            }
            String strB = e3.h.b(R.string.scanngo_accessibility_quantity_number, new Object[]{mobileCheckoutBagItemModel.getName(), Integer.valueOf(mobileCheckoutBagItemModel.getQuantity())}, mVar3, 0);
            Unit unit = null;
            if (function1 == null) {
                mVar3.s(-117898842);
                mVar3.q();
                mVar2 = null;
                strB = strB;
            } else {
                mVar3.s(-117898841);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar3, 0);
                int iHashCode = Long.hashCode(n1.h.b(mVar3, 0));
                i0 i0VarF = mVar3.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar3, aVar);
                z2.g.a aVar2 = z2.g.k0;
                Function0 function0A = aVar2.a();
                if (mVar3.B() == null) {
                    n1.h.d();
                }
                mVar3.k();
                if (mVar3.z()) {
                    mVar3.T(function0A);
                } else {
                    mVar3.g();
                }
                n1.m mVarA = z4.a(mVar3);
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                Function2 function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                Integer maxQuantity = mobileCheckoutBagItemModel.getMaxQuantity();
                int iIntValue = maxQuantity != null ? maxQuantity.intValue() : Integer.MAX_VALUE;
                androidx.compose.ui.e eVarR = i3.r(aVar, x3.h.h(32));
                long jI = x3.w.i(24);
                float fH = x3.h.h(8);
                int quantity = mobileCheckoutBagItemModel.getQuantity();
                String strA = e3.h.a(R.string.scanngo_accessibility_button_minus, mVar3, 0);
                String strA2 = e3.h.a(R.string.scanngo_accessibility_button_plus, mVar3, 0);
                boolean zChanged = mVar3.changed(function1) | mVar3.changed(function2) | mVar3.P(mobileCheckoutBagItemModel);
                Object objN = mVar3.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.sag.bag.components.d
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0$1$0$0$0$0(function1, function2, mobileCheckoutBagItemModel, ((Integer) obj).intValue());
                        }
                    };
                    mVar3.G(objN);
                }
                up.g.g((androidx.compose.ui.e) null, new up.h(0, iIntValue, quantity, eVarR, jI, fH, (Function1) objN, strA, strA2, strB, 1, (DefaultConstructorMarker) null), mVar3, up.h.$stable << 3, 1);
                Integer maxQuantity2 = mobileCheckoutBagItemModel2.getMaxQuantity();
                if (maxQuantity2 == null) {
                    mVar3.s(-683321236);
                    mVar3.q();
                    mVar2 = null;
                    strB = strB;
                } else {
                    mVar3.s(-683321235);
                    if (mobileCheckoutBagItemModel.getQuantity() >= maxQuantity2.intValue()) {
                        mVar3.s(-739395655);
                        androidx.compose.ui.e eVarR2 = p2.r(aVar, 0.0f, x3.h.h(4), 0.0f, 0.0f, 13, (Object) null);
                        String maxQuantityReachedMessage = mobileCheckoutBagItemModel2.getMaxQuantityReachedMessage();
                        if (maxQuantityReachedMessage == null) {
                            maxQuantityReachedMessage = "";
                        }
                        mVar2 = null;
                        oa.l(maxQuantityReachedMessage, eVarR2, 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(e3.a.a(R.color.text_gray2, mVar3, 0), x3.w.i(12), (e0) null, (z) null, (a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar, 48, 0, 65532);
                        mVar3 = mVar;
                    } else {
                        mVar2 = null;
                        mVar3.s(-745428875);
                    }
                    mVar3.q();
                    Unit unit2 = Unit.INSTANCE;
                    mVar3.q();
                }
                mVar3.i();
                Unit unit3 = Unit.INSTANCE;
                mVar3.q();
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                mVar3.s(-115882725);
                androidx.compose.ui.e eVarB = q0.b(androidx.compose.ui.e.a, true, mVar2, 2, mVar2);
                final String str = strB;
                boolean zChanged2 = mVar3.changed(str);
                Object objN2 = mVar3.N();
                if (zChanged2 || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.sag.bag.components.e
                        public final Object invoke(Object obj) {
                            return MobileCheckoutBagItemKt.MobileCheckoutBagItem$lambda$1$1$0$1$1$0(str, (g3.g0) obj);
                        }
                    };
                    mVar3.G(objN2);
                }
                oa.l(e3.h.b(R.string.scanngo_confirm_and_purchase_quantity_label, new Object[]{Integer.valueOf(mobileCheckoutBagItemModel.getQuantity())}, mVar3, 0), g3.u.f(eVarB, false, (Function1) objN2, 1, mVar2), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, new g3(xp.a.E(), x3.w.i(14), (e0) null, (z) null, (a0) null, xp.c.d(), (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777180, (DefaultConstructorMarker) null), mVar, 0, 0, 65532);
                mVar.q();
            } else {
                mVar3.s(-557992457);
                mVar3.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar3.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutBagItem$lambda$1$1$0$1$0$0$0$0(Function1 function1, Function1 function2, MobileCheckoutBagItemModel mobileCheckoutBagItemModel, int i) {
        if (i > 0) {
            function1.invoke(Integer.valueOf(i));
        } else if (function2 != null) {
            function2.invoke(mobileCheckoutBagItemModel);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutBagItem$lambda$1$1$0$1$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutBagItem$lambda$2(MobileCheckoutBagItemModel mobileCheckoutBagItemModel, Function1 function1, Function1 function2, int i, int i2, n1.m mVar, int i3) {
        MobileCheckoutBagItem(mobileCheckoutBagItemModel, function1, function2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
