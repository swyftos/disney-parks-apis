package com.disney.wdpro.sag.common.ext;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\f\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0007*\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0012\u001a\u00020\u0007*\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013\"!\u0010\u0016\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "", "decimals", "round", "(FI)F", "", "rounded", "", "toFormattedPrice", "(Ljava/lang/Float;Z)Ljava/lang/String;", "Lkotlin/text/Regex;", "filter", "removeSpecialCharacters", "(Ljava/lang/String;Lkotlin/text/Regex;)Ljava/lang/String;", "separateCharsBySpace", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "separator", "getCartItemsSku", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;Ljava/lang/String;)Ljava/lang/String;", "T", "Lcom/disney/wdpro/httpclient/f0;", "isSuccessful", "(Lcom/disney/wdpro/httpclient/f0;)Z", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoExtensions.kt\ncom/disney/wdpro/sag/common/ext/ScanAndGoExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1#2:42\n1563#3:43\n1634#3,3:44\n*S KotlinDebug\n*F\n+ 1 ScanAndGoExtensions.kt\ncom/disney/wdpro/sag/common/ext/ScanAndGoExtensionsKt\n*L\n39#1:43\n39#1:44,3\n*E\n"})
public final class ScanAndGoExtensionsKt {
    /* JADX WARN: Code duplicated, block: B:15:0x004f  */
    @NotNull
    public static final String getCartItemsSku(@Nullable CartSession cartSession, @NotNull String str) {
        String strJoinToString$default;
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        Intrinsics.checkNotNullParameter(str, "separator");
        if (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null) {
            strJoinToString$default = null;
        } else {
            List<CartItemWithDiscounts> list = cartItems;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CartItemWithDiscounts) it.next()).getSku());
            }
            List list2 = CollectionsKt.toList(arrayList);
            if (list2 != null) {
                strJoinToString$default = CollectionsKt.joinToString$default(list2, str, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
            } else {
                strJoinToString$default = null;
            }
        }
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    public static /* synthetic */ String getCartItemsSku$default(CartSession cartSession, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE;
        }
        return getCartItemsSku(cartSession, str);
    }

    public static final <T> boolean isSuccessful(@NotNull f0<T> f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "<this>");
        int iD = f0Var.d();
        return 200 <= iD && iD < 301;
    }

    @NotNull
    public static final String removeSpecialCharacters(@NotNull String str, @NotNull Regex regex) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(regex, "filter");
        return regex.replace(str, "");
    }

    public static final float round(float f, int i) {
        float f2 = 1.0f;
        for (int i2 = 0; i2 < i; i2++) {
            f2 *= 10;
        }
        return ((float) Math.rint(f * f2)) / f2;
    }

    @NotNull
    public static final String separateCharsBySpace(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        char[] charArray = str.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        return ArraysKt.joinToString$default(charArray, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public static final String toFormattedPrice(@Nullable Float f, boolean z) {
        if (f == null) {
            return "";
        }
        float fFloatValue = f.floatValue();
        if (z) {
            fFloatValue = round(fFloatValue, 2);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(ScanAndGoConstantsKt.NUMBER_FORMAT_DECIMALS, Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* synthetic */ String toFormattedPrice$default(Float f, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toFormattedPrice(f, z);
    }
}
