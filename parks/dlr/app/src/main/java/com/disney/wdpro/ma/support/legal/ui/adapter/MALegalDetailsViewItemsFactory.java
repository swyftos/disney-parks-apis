package com.disney.wdpro.ma.support.legal.ui.adapter;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.legal.R;
import com.disney.wdpro.ma.support.legal.ui.MALegalDetailsScreenContent;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAStickySectionTitleDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/legal/ui/adapter/MALegalDetailsViewItemsFactory;", "", "<init>", "()V", "createViewState", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "legalItems", "Lcom/disney/wdpro/ma/support/legal/ui/MALegalDetailsScreenContent$MALegalItem;", "Companion", "ma-legal_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALegalDetailsViewItemsFactory {
    private static final float LEGAL_DETAIL_FONT_SIZE = 16.0f;

    @Inject
    public MALegalDetailsViewItemsFactory() {
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> createViewState(@NotNull List<MALegalDetailsScreenContent.MALegalItem> legalItems) {
        Intrinsics.checkNotNullParameter(legalItems, "legalItems");
        ArrayList arrayList = new ArrayList();
        for (MALegalDetailsScreenContent.MALegalItem mALegalItem : legalItems) {
            String header = mALegalItem.getHeader();
            if (header != null && header.length() != 0) {
                arrayList.add(new MAStickySectionTitleDelegateAdapter.MAStickySectionTitleViewType(header, LEGAL_DETAIL_FONT_SIZE, R.style.TWDCFont_Heavy_B1_Hyperion900, false, false, 0, (String) null, 0, false, (Drawable) null, (MACtaConfig) null, 0, (MAAccessibleViewType) null, 8184, (DefaultConstructorMarker) null));
            }
            String paragraph = mALegalItem.getParagraph();
            Float fValueOf = Float.valueOf(LEGAL_DETAIL_FONT_SIZE);
            int i = R.style.TWDCFont_Light_B2_Slate900;
            int i2 = R.dimen.margin_normal;
            arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(paragraph, fValueOf, i, 2, new ViewMargins(i2, R.dimen.ma_0dp, i2, R.dimen.margin_small), (MADisplayMessageDelegateAdapter.MessageType) null, (String) null, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, (MAAccessibleViewType) null, 2016, (DefaultConstructorMarker) null));
        }
        return CollectionsKt.toList(arrayList);
    }
}
