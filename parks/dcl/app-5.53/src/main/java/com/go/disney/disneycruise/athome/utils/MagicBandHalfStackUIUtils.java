package com.go.disney.disneycruise.athome.utils;

import android.content.Context;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.ButtonsLayoutViewRM;
import com.go.disney.disneycruise.common.adapter.ContentTextRM;
import com.go.disney.disneycruise.common.adapter.ListItemDividerRM;
import com.go.disney.disneycruise.common.model.RoundedButtonModel;
import com.go.disney.disneycruise.common.model.RoundedButtonTheme;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.items.HeaderHalfStackItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandHalfStackUIUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J(\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000fj\b\u0012\u0004\u0012\u00020\f`\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/athome/utils/MagicBandHalfStackUIUtils;", "", "<init>", "()V", "getMagicBandHalfStackDto", "Lcom/go/disney/disneycruise/halfstack/HalfStackDto;", "context", "Landroid/content/Context;", "localActionString", "", "getMagicBandHalfStackHeader", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "getMagicBandHalfStackContent", "getMagicBandHalfStackFooter", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class MagicBandHalfStackUIUtils {
    public static final int $stable = 0;
    public static final MagicBandHalfStackUIUtils INSTANCE = new MagicBandHalfStackUIUtils();

    private MagicBandHalfStackUIUtils() {
    }

    public final HalfStackDto getMagicBandHalfStackDto(Context context, String localActionString) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(localActionString, "localActionString");
        return new HalfStackDto(getMagicBandHalfStackHeader(context), getMagicBandHalfStackContent(context), getMagicBandHalfStackFooter(context, localActionString));
    }

    private final List<RecyclerViewType> getMagicBandHalfStackHeader(Context context) {
        String string = context.getString(R$string.magic_band_half_stack_header);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return CollectionsKt.listOf(new HeaderHalfStackItem(string, context.getString(R$string.magic_band_half_stack_header)));
    }

    private final List<RecyclerViewType> getMagicBandHalfStackContent(Context context) {
        return CollectionsKt.listOf(new RecyclerViewType[]{new ListItemDividerRM(true, Integer.valueOf(R$color.snowball_grey_chrome), null, null, null, 28, null), new ContentTextRM(context.getString(R$string.magic_band_half_stack_content), context.getString(R$string.magic_band_half_stack_content)), new ListItemDividerRM(true, Integer.valueOf(R$color.snowball_grey_chrome), null, null, null, 28, null)});
    }

    private final ArrayList<RecyclerViewType> getMagicBandHalfStackFooter(Context context, String localActionString) {
        BlankSpaceDelegate.Dimension dimension = new BlankSpaceDelegate.Dimension(Integer.valueOf(R.dimen.margin_normal), null, 2, null);
        String string = context.getString(R$string.magic_band_half_stack_footer);
        RoundedButtonTheme roundedButtonTheme = RoundedButtonTheme.SECONDARY;
        int i = R$style.Polaris_TextAvenir_B_3_W;
        int i2 = R.dimen.margin_normal;
        return CollectionsKt.arrayListOf(new RecyclerViewType[]{dimension, new ButtonsLayoutViewRM(CollectionsKt.listOf(new RoundedButtonModel(string, roundedButtonTheme, Integer.valueOf(i), true, null, null, Integer.valueOf(i2), Integer.valueOf(i2), localActionString, null, null, 1584, null)))});
    }
}
