package com.disney.wdpro.dine.mvvm.modify.party.adapter;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.adapter.HorizontalGrayLineDA;
import com.disney.wdpro.support.section.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0017\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b!\u0010\u0019\"\u0004\b\"\u0010\u001bR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/UpdatePartyRecyclerModelWrapper;", "", "Lcom/disney/wdpro/support/section/e;", "Lcom/disney/wdpro/commons/adapter/g;", "diningPartySection", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "separator", "familyAndFriendsSection", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;", "addGuestDA", "<init>", "(Lcom/disney/wdpro/support/section/e;Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;Lcom/disney/wdpro/support/section/e;Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;)V", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;", "model", "", "newIndexOfModel", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/ParticipantDA$Model;)I", "", "toRecyclerViewTypeList", "()Ljava/util/List;", "listOfItemsToExcludeFromFade", "moveModelToParty", "moveModelToFamilyAndFriends", "Lcom/disney/wdpro/support/section/e;", "getDiningPartySection", "()Lcom/disney/wdpro/support/section/e;", "setDiningPartySection", "(Lcom/disney/wdpro/support/section/e;)V", "Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "getSeparator", "()Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;", "setSeparator", "(Lcom/disney/wdpro/dine/mvvm/common/adapter/HorizontalGrayLineDA$Model;)V", "getFamilyAndFriendsSection", "setFamilyAndFriendsSection", "Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;", "getAddGuestDA", "()Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;", "setAddGuestDA", "(Lcom/disney/wdpro/dine/mvvm/modify/party/adapter/DiningPartyAddGuestDA$Model;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdatePartyRecyclerModelWrapper {

    @NotNull
    private DiningPartyAddGuestDA.Model addGuestDA;

    @NotNull
    private e<g> diningPartySection;

    @NotNull
    private e<g> familyAndFriendsSection;

    @NotNull
    private HorizontalGrayLineDA.Model separator;

    public UpdatePartyRecyclerModelWrapper(@NotNull e<g> eVar, @NotNull HorizontalGrayLineDA.Model model, @NotNull e<g> eVar2, @NotNull DiningPartyAddGuestDA.Model model2) {
        Intrinsics.checkNotNullParameter(eVar, "diningPartySection");
        Intrinsics.checkNotNullParameter(model, "separator");
        Intrinsics.checkNotNullParameter(eVar2, "familyAndFriendsSection");
        Intrinsics.checkNotNullParameter(model2, "addGuestDA");
        this.diningPartySection = eVar;
        this.separator = model;
        this.familyAndFriendsSection = eVar2;
        this.addGuestDA = model2;
    }

    private final int newIndexOfModel(ParticipantDA.Model model) {
        ArrayList arrayList = new ArrayList();
        Iterator<g> it = toRecyclerViewTypeList().iterator();
        while (it.hasNext()) {
            e eVar = (g) it.next();
            if (eVar instanceof e) {
                arrayList.add(eVar);
                List items = eVar.getItems();
                Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
                arrayList.addAll(items);
            } else {
                arrayList.add(eVar);
            }
        }
        return arrayList.indexOf(model);
    }

    @NotNull
    public final DiningPartyAddGuestDA.Model getAddGuestDA() {
        return this.addGuestDA;
    }

    @NotNull
    public final e<g> getDiningPartySection() {
        return this.diningPartySection;
    }

    @NotNull
    public final e<g> getFamilyAndFriendsSection() {
        return this.familyAndFriendsSection;
    }

    @NotNull
    public final HorizontalGrayLineDA.Model getSeparator() {
        return this.separator;
    }

    @NotNull
    public final List<Integer> listOfItemsToExcludeFromFade() {
        return CollectionsKt.toList(new IntRange(0, this.diningPartySection.getItems().size() + 1));
    }

    public final int moveModelToFamilyAndFriends(@NotNull ParticipantDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.diningPartySection.remove(model);
        this.familyAndFriendsSection.add(model);
        return newIndexOfModel(model);
    }

    public final int moveModelToParty(@NotNull ParticipantDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.familyAndFriendsSection.remove(model);
        this.diningPartySection.add(model);
        return newIndexOfModel(model);
    }

    public final void setAddGuestDA(@NotNull DiningPartyAddGuestDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "<set-?>");
        this.addGuestDA = model;
    }

    public final void setDiningPartySection(@NotNull e<g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.diningPartySection = eVar;
    }

    public final void setFamilyAndFriendsSection(@NotNull e<g> eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<set-?>");
        this.familyAndFriendsSection = eVar;
    }

    public final void setSeparator(@NotNull HorizontalGrayLineDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "<set-?>");
        this.separator = model;
    }

    @NotNull
    public final List<g> toRecyclerViewTypeList() {
        g gVar = this.diningPartySection;
        HorizontalGrayLineDA.Model model = this.separator;
        return CollectionsKt.listOf(new g[]{gVar, model, this.familyAndFriendsSection, model, this.addGuestDA});
    }
}
