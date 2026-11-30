package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.service.model.Affiliations;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LinkMembershipItem.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0015\u0014B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;)V", "", "getViewType", "()I", "Lcom/disney/wdpro/service/model/Affiliations;", AnalyticsConstants.AFFILIATIONS, "", "onAffiliationResult", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", OnBoardMetricsAnalyticsConstants.ITEMS, "Ljava/util/List;", "getItems", "()Ljava/util/List;", "Companion", "Builder", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkMembershipItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkMembershipItem.kt\ncom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,114:1\n800#2,11:115\n800#2,11:126\n1855#2,2:137\n*S KotlinDebug\n*F\n+ 1 LinkMembershipItem.kt\ncom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem\n*L\n42#1:115,11\n46#1:126,11\n54#1:137,2\n*E\n"})
public final class LinkMembershipItem implements RecyclerViewType {
    private final List<LinkItem> items;

    public /* synthetic */ LinkMembershipItem(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    /* JADX INFO: renamed from: getViewType */
    public int getRecyclerViewType() {
        return 15;
    }

    public final List<LinkItem> getItems() {
        return this.items;
    }

    private LinkMembershipItem(Builder builder) {
        this.items = builder.getItems();
    }

    public final void onAffiliationResult(Affiliations affiliations) {
        Iterator<T> it = this.items.iterator();
        while (it.hasNext()) {
            ((LinkItem) it.next()).updateWith(affiliations);
        }
    }

    /* JADX INFO: compiled from: LinkMembershipItem.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR'\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "", "<init>", "()V", "", "isLinked", "withLinkMainEntrancePass", "(Z)Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "build", "()Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "Lkotlin/collections/ArrayList;", OnBoardMetricsAnalyticsConstants.ITEMS, "Ljava/util/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private final ArrayList<LinkItem> items = new ArrayList<>();

        public final ArrayList<LinkItem> getItems() {
            return this.items;
        }

        public static /* synthetic */ Builder withLinkMainEntrancePass$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return builder.withLinkMainEntrancePass(z);
        }

        @JvmOverloads
        public final Builder withLinkMainEntrancePass(boolean isLinked) {
            this.items.add(new LinkMainEntrancePassItem(isLinked));
            return this;
        }

        public final LinkMembershipItem build() {
            return new LinkMembershipItem(this, null);
        }
    }
}
