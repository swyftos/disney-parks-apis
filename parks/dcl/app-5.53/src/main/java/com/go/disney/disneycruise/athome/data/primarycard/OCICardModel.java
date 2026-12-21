package com.go.disney.disneycruise.athome.data.primarycard;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.athome.model.reservation.MyOnlineCheckIn;
import com.go.disney.disneycruise.athome.model.reservation.OlciResStatus;
import com.go.disney.disneycruise.athome.model.reservation.OnlineCheckIn;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OCICardModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\u0006\u0010\u000f\u001a\u00020\tJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/data/primarycard/OCICardModel;", "", "myOnlineCheckIn", "Lcom/go/disney/disneycruise/athome/model/reservation/MyOnlineCheckIn;", "onlineCheckIn", "Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;", "<init>", "(Lcom/go/disney/disneycruise/athome/model/reservation/MyOnlineCheckIn;Lcom/go/disney/disneycruise/athome/model/reservation/OnlineCheckIn;)V", "getTitle", "", "getDescription", "getFooter", "getButtonText", "getTitleAccessibility", "getDescriptionAccessibility", "getFooterAccessibility", "isCompleted", "", "shouldBeCollapsed", "isMyOnlineCheckinEmpty", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nOCICardModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OCICardModel.kt\ncom/go/disney/disneycruise/athome/data/primarycard/OCICardModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,51:1\n1#2:52\n*E\n"})
public final class OCICardModel {
    public static final int $stable = 8;
    private final MyOnlineCheckIn myOnlineCheckIn;
    private final OnlineCheckIn onlineCheckIn;

    public OCICardModel(MyOnlineCheckIn myOnlineCheckIn, OnlineCheckIn onlineCheckIn) {
        this.myOnlineCheckIn = myOnlineCheckIn;
        this.onlineCheckIn = onlineCheckIn;
    }

    public final String getTitle() {
        ContentCardDetail dashboardCard;
        ContentModel content;
        String title;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (content = dashboardCard.getContent()) == null || (title = content.getTitle()) == null) ? "" : title;
    }

    public final String getDescription() {
        ContentCardDetail dashboardCard;
        ContentModel content;
        List<TextItemModel> descriptions;
        TextItemModel textItemModel;
        String text;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (content = dashboardCard.getContent()) == null || (descriptions = content.getDescriptions()) == null || (textItemModel = (TextItemModel) CollectionsKt.first(descriptions)) == null || (text = textItemModel.getText()) == null) ? "" : text;
    }

    public final String getFooter() {
        ContentCardDetail dashboardCard;
        ContentModel content;
        String footer;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (content = dashboardCard.getContent()) == null || (footer = content.getFooter()) == null) ? "" : footer;
    }

    public final String getButtonText() {
        ContentCardDetail dashboardCard;
        Map<String, AssemblyButtonModel> buttons;
        Set<Map.Entry<String, AssemblyButtonModel>> setEntrySet;
        Map.Entry entry;
        AssemblyButtonModel assemblyButtonModel;
        String label;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (buttons = dashboardCard.getButtons()) == null || (setEntrySet = buttons.entrySet()) == null || (entry = (Map.Entry) CollectionsKt.firstOrNull(setEntrySet)) == null || (assemblyButtonModel = (AssemblyButtonModel) entry.getValue()) == null || (label = assemblyButtonModel.getLabel()) == null) ? "" : label;
    }

    public final String getTitleAccessibility() {
        ContentCardDetail dashboardCard;
        ContentModel contentAccessibility;
        String title;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (contentAccessibility = dashboardCard.getContentAccessibility()) == null || (title = contentAccessibility.getTitle()) == null) ? "" : title;
    }

    public final String getDescriptionAccessibility() {
        ContentCardDetail dashboardCard;
        ContentModel contentAccessibility;
        List<TextItemModel> descriptions;
        TextItemModel textItemModel;
        String text;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (contentAccessibility = dashboardCard.getContentAccessibility()) == null || (descriptions = contentAccessibility.getDescriptions()) == null || (textItemModel = (TextItemModel) CollectionsKt.first(descriptions)) == null || (text = textItemModel.getText()) == null) ? "" : text;
    }

    public final String getFooterAccessibility() {
        ContentCardDetail dashboardCard;
        ContentModel contentAccessibility;
        String footer;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (contentAccessibility = dashboardCard.getContentAccessibility()) == null || (footer = contentAccessibility.getFooter()) == null) ? "" : footer;
    }

    public final boolean isCompleted() {
        OnlineCheckIn onlineCheckIn = this.onlineCheckIn;
        return (onlineCheckIn != null ? onlineCheckIn.getOlciResStatus() : null) == OlciResStatus.COMPLETE;
    }

    public final boolean shouldBeCollapsed() {
        ContentCardDetail dashboardCard;
        ContentModel content;
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn == null || (dashboardCard = myOnlineCheckIn.getDashboardCard()) == null || (content = dashboardCard.getContent()) == null || content.getTitle() != null || content.getFooter() != null) ? false : true;
    }

    public final boolean isMyOnlineCheckinEmpty() {
        MyOnlineCheckIn myOnlineCheckIn = this.myOnlineCheckIn;
        return (myOnlineCheckIn != null ? myOnlineCheckIn.getDashboardCard() : null) == null;
    }
}
