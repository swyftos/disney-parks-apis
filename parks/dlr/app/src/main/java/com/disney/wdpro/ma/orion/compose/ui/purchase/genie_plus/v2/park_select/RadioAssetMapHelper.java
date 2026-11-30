package com.disney.wdpro.ma.orion.compose.ui.purchase.genie_plus.v2.park_select;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.ui.graphics.z0;
import com.disney.wdpro.ma.orion.compose.ui.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u001c\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/RadioAssetMapHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lx3/d;", "density", "", "Lkotlin/Pair;", "", "Landroidx/compose/ui/graphics/z0;", "createRadioAssetMap", "(Landroid/content/Context;Lx3/d;)Ljava/util/Map;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRadioAssetMapHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioAssetMapHelper.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/RadioAssetMapHelper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n113#2:65\n1222#3,2:66\n1252#3,4:68\n*S KotlinDebug\n*F\n+ 1 RadioAssetMapHelper.kt\ncom/disney/wdpro/ma/orion/compose/ui/purchase/genie_plus/v2/park_select/RadioAssetMapHelper\n*L\n49#1:65\n58#1:66,2\n58#1:68,4\n*E\n"})
public final class RadioAssetMapHelper {
    public static final int $stable = 0;

    private static final z0 createRadioAssetMap$createBitmap(Context context, int i, int i2, int i3) {
        Bitmap bitmapB;
        Drawable drawable = androidx.core.content.a.getDrawable(context, i);
        if (drawable == null || (bitmapB = n4.b.b(drawable, i2, i3, (Bitmap.Config) null, 4, (Object) null)) == null) {
            return null;
        }
        return androidx.compose.ui.graphics.j.c(bitmapB);
    }

    private static final int createRadioAssetMap$getRadioIcon(boolean z, boolean z2) {
        if (z) {
            return z2 ? R.drawable.ma_selected_radio_btn : R.drawable.ma_selected_disabled_radio_btn;
        }
        return z2 ? R.drawable.ma_default_radio_btn : R.drawable.ma_disabled_radio_btn;
    }

    @NotNull
    public final Map<Pair<Boolean, Boolean>, z0> createRadioAssetMap(@NotNull Context context, @NotNull x3.d density) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(density, "density");
        float f = 20;
        Pair pair = TuplesKt.to(Integer.valueOf(density.r1(x3.h.h(f))), Integer.valueOf(density.r1(x3.h.h(f))));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        Boolean bool = Boolean.TRUE;
        Pair pair2 = TuplesKt.to(bool, bool);
        Boolean bool2 = Boolean.FALSE;
        List<Pair> listListOf = CollectionsKt.listOf(new Pair[]{pair2, TuplesKt.to(bool, bool2), TuplesKt.to(bool2, bool), TuplesKt.to(bool2, bool2)});
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Pair pair3 : listListOf) {
            Boolean bool3 = (Boolean) pair3.component1();
            bool3.booleanValue();
            Boolean bool4 = (Boolean) pair3.component2();
            bool4.booleanValue();
            linkedHashMap.put(TuplesKt.to(bool3, bool4), createRadioAssetMap$createBitmap(context, createRadioAssetMap$getRadioIcon(((Boolean) pair3.component1()).booleanValue(), ((Boolean) pair3.component2()).booleanValue()), iIntValue, iIntValue2));
        }
        return linkedHashMap;
    }
}
