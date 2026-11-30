package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import android.text.SpannableString;
import com.disney.wdpro.ma.accessibility.model.MAAccessibleViewType;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u0012\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\fH\u0002J\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider;", "", "displayMessageFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "<init>", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;)V", "getProductFlowViewTypes", "", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "productFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "getViewTypes", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "getProductNameViewType", "Lcom/disney/wdpro/ma/support/list_ui/adapter/delegates/MADisplayMessageDelegateAdapter$DisplayMessageViewType;", "name", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getProductDisclaimerViewType", "message", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPartyProductFlowViewTypesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPartyProductFlowViewTypesProvider.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowViewTypesProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,98:1\n1#2:99\n*E\n"})
public final class OrionPartyProductFlowViewTypesProvider {
    public static final int $stable = 8;

    @NotNull
    private final MADisplayMessageViewTypeFactory displayMessageFactory;

    @Inject
    public OrionPartyProductFlowViewTypesProvider(@NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory) {
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "displayMessageFactory");
        this.displayMessageFactory = mADisplayMessageViewTypeFactory;
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getProductDisclaimerViewType(TextWithAccessibility message) {
        if (message.getText().length() <= 0) {
            return null;
        }
        MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory = this.displayMessageFactory;
        int i = R.style.OrionProductDisclaimer;
        int i2 = R.dimen.margin_normal;
        return MADisplayMessageViewTypeFactory.getPlainTextViewType$default(mADisplayMessageViewTypeFactory, message, 12.0f, i, new ViewMargins(i2, R.dimen.margin_xsmall, i2, R.dimen.margin_large), 0, 16, (Object) null);
    }

    private final MADisplayMessageDelegateAdapter.DisplayMessageViewType getProductNameViewType(TextWithAccessibility name, ViewMargins viewMargins) {
        if (name.getText().length() > 0) {
            return new MADisplayMessageDelegateAdapter.DisplayMessageViewType(name.getText(), Float.valueOf(18.0f), R.style.TWDCFont_Heavy_B1_D, 2, viewMargins, MADisplayMessageDelegateAdapter.MessageType.PLAIN_STRING, name.getText(), (SpannableString) null, (MADisplayMessageDelegateAdapter.ClickableConfig) null, (MADimensionSpec) null, MAAccessibleViewType.Header.INSTANCE);
        }
        return null;
    }

    private final List<MADiffUtilAdapterItem> getViewTypes(OrionPartyExperienceInfoFactory.OrionExperienceInfo orionExperienceInfo) {
        ArrayList arrayList = new ArrayList();
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productDisclaimerViewType = getProductDisclaimerViewType(orionExperienceInfo.getDescription());
        TextWithAccessibility name = orionExperienceInfo.getName();
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.margin_large;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productNameViewType = getProductNameViewType(name, new ViewMargins(i, i2, i, productDisclaimerViewType != null ? R.dimen.margin_xsmall : i2));
        if (productNameViewType != null) {
            arrayList.add(productNameViewType);
        }
        if (productDisclaimerViewType != null) {
            arrayList.add(productDisclaimerViewType);
        }
        return arrayList;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final List<MADiffUtilAdapterItem> getProductFlowViewTypes(@NotNull OrionPartyProductFlowFactory.OrionPartyProductFlow productFlow) throws NoWhenBranchMatchedException {
        List<MADiffUtilAdapterItem> listListOf;
        Intrinsics.checkNotNullParameter(productFlow, "productFlow");
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) {
            return getViewTypes(((OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionIndividual) productFlow).getExperienceInfo());
        }
        if (productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) {
            return getViewTypes(((OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionFlex) productFlow).getExperienceInfo());
        }
        if (!(productFlow instanceof OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie)) {
            throw new NoWhenBranchMatchedException();
        }
        TextWithAccessibility genieName = ((OrionPartyProductFlowFactory.OrionPartyProductFlow.OrionGenie) productFlow).getGenieName();
        int i = R.dimen.margin_normal;
        int i2 = R.dimen.margin_large;
        MADisplayMessageDelegateAdapter.DisplayMessageViewType productNameViewType = getProductNameViewType(genieName, new ViewMargins(i, i2, i, i2));
        return (productNameViewType == null || (listListOf = CollectionsKt.listOf(productNameViewType)) == null) ? CollectionsKt.emptyList() : listListOf;
    }
}
