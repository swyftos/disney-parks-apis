package com.disney.wdpro.ma.orion.ui.legal;

import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.cms.dynamicdata.legal.OrionLegalItemContent;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory;", "", "<init>", "()V", "createViewState", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "legalItems", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/legal/OrionLegalItemContent;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsViewItemsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1573#2:82\n1604#2,4:83\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsViewItemsFactory.kt\ncom/disney/wdpro/ma/orion/ui/legal/OrionLegalDetailsViewItemsFactory\n*L\n33#1:82\n33#1:83,4\n*E\n"})
public final class OrionLegalDetailsViewItemsFactory {
    public static final int $stable = 0;
    private static final float LEGAL_DETAIL_FONT_SIZE = 16.0f;

    @Inject
    public OrionLegalDetailsViewItemsFactory() {
    }

    @NotNull
    public final List<MADiffUtilAdapterItem> createViewState(@NotNull TextWithAccessibility screenTitle, @NotNull List<OrionLegalItemContent> legalItems) {
        int i;
        String accessibilityText;
        String accessibilityText2;
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(legalItems, "legalItems");
        ArrayList arrayList = new ArrayList();
        String text = screenTitle.getText();
        Float fValueOf = Float.valueOf(LEGAL_DETAIL_FONT_SIZE);
        int i2 = R.style.OrionImportantDetailsHeader;
        Float f = fValueOf;
        int i3 = R.dimen.margin_normal;
        arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text, f, i2, 4, new ViewMargins(i3, i3, i3, i3), (MADisplayMessageDelegateAdapter.MessageType) null, screenTitle.getAccessibilityText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE, 928, (DefaultConstructorMarker) null));
        int i4 = R.dimen.margin_normal;
        int i5 = R.dimen.ma_0dp;
        arrayList.add(new MAHorzLineDelegateAdapter.MAHorzLineViewType((MAHorzLineDelegateAdapter.DividerType) null, new ViewMargins(i4, i5, i4, i5), (Integer) null, (MADimensionSpec) null, 13, (DefaultConstructorMarker) null));
        List<OrionLegalItemContent> list = legalItems;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            OrionLegalItemContent orionLegalItemContent = (OrionLegalItemContent) obj;
            TextWithAccessibility header = orionLegalItemContent.getHeader();
            String text2 = header != null ? header.getText() : null;
            if (text2 == null || text2.length() <= 0) {
                f = f;
                i = i6;
            } else {
                int i8 = i6;
                int i9 = R.style.TWDCFont_Heavy_B1_Hyperion900;
                int i11 = R.dimen.margin_normal;
                ViewMargins viewMargins = new ViewMargins(i11, i11, i11, R.dimen.orion_margin_5);
                TextWithAccessibility header2 = orionLegalItemContent.getHeader();
                f = f;
                i = i8;
                arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text2, f, i9, 2, viewMargins, (MADisplayMessageDelegateAdapter.MessageType) null, (header2 == null || (accessibilityText2 = header2.getAccessibilityText()) == null) ? "" : accessibilityText2, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE, 928, (DefaultConstructorMarker) null));
            }
            TextWithAccessibility paragraph = orionLegalItemContent.getParagraph();
            String text3 = paragraph != null ? paragraph.getText() : null;
            if (text3 != null && text3.length() > 0) {
                int i12 = (text2 == null || text2.length() != 0) ? R.dimen.no_margin : R.dimen.margin_normal;
                int i13 = CollectionsKt.getLastIndex(legalItems) == i ? R.dimen.margin_normal : R.dimen.no_margin;
                int i14 = R.style.TWDCFont_Light_B2_Slate900;
                int i15 = R.dimen.margin_normal;
                ViewMargins viewMargins2 = new ViewMargins(i15, i12, i15, i13);
                TextWithAccessibility paragraph2 = orionLegalItemContent.getParagraph();
                arrayList.add(new MADisplayMessageDelegateAdapter.DisplayMessageViewType(text3, f, i14, 2, viewMargins2, (MADisplayMessageDelegateAdapter.MessageType) null, (paragraph2 == null || (accessibilityText = paragraph2.getAccessibilityText()) == null) ? "" : accessibilityText, (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, new MADimensionSpec.MADimensionRes(R.dimen.ma_3dp), (MAAccessibleViewType) null, 1440, (DefaultConstructorMarker) null));
            }
            arrayList2.add(Unit.INSTANCE);
            i6 = i7;
        }
        return CollectionsKt.toList(arrayList);
    }
}
