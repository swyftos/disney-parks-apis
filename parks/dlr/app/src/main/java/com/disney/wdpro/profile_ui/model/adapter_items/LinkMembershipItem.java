package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.service.model.Affiliations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000  2\u00020\u0001:\u0002 !B\u0011\b\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0017\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001b¨\u0006\""}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;)V", "", "showLinkAnnualPass", "showLinkMainEntrancePass", "linkedAnnualPass", "linkedMainEntrancePass", "(ZZZZ)V", "", "getViewType", "()I", "Lcom/disney/wdpro/service/model/Affiliations;", AnalyticsConstants.AFFILIATIONS, "", "onAffiliationResult", "(Lcom/disney/wdpro/service/model/Affiliations;)V", "", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getShowLinkAnnualPass", "()Z", "getShowLinkAnnualPass$annotations", "()V", "getShowLinkMainEntrancePass", "getShowLinkMainEntrancePass$annotations", "Companion", "Builder", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLinkMembershipItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkMembershipItem.kt\ncom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,118:1\n808#2,11:119\n808#2,11:130\n1869#2,2:141\n*S KotlinDebug\n*F\n+ 1 LinkMembershipItem.kt\ncom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem\n*L\n43#1:119,11\n47#1:130,11\n55#1:141,2\n*E\n"})
public final class LinkMembershipItem implements g {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<LinkItem> items;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007J\u0012\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007J\u0006\u0010\u000e\u001a\u00020\u000fR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "", "<init>", "()V", "items", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkItem;", "Lkotlin/collections/ArrayList;", "getItems", "()Ljava/util/ArrayList;", "withLinkAnnualPass", "isLinked", "", "withLinkMainEntrancePass", "build", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final ArrayList<LinkItem> items = new ArrayList<>();

        public static /* synthetic */ Builder withLinkAnnualPass$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return builder.withLinkAnnualPass(z);
        }

        public static /* synthetic */ Builder withLinkMainEntrancePass$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return builder.withLinkMainEntrancePass(z);
        }

        @NotNull
        public final LinkMembershipItem build() {
            return new LinkMembershipItem(this, null);
        }

        @NotNull
        public final ArrayList<LinkItem> getItems() {
            return this.items;
        }

        @JvmOverloads
        @NotNull
        public final Builder withLinkAnnualPass() {
            return withLinkAnnualPass$default(this, false, 1, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder withLinkMainEntrancePass() {
            return withLinkMainEntrancePass$default(this, false, 1, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder withLinkAnnualPass(boolean isLinked) {
            this.items.add(new LinkAnnualPassItem(isLinked));
            return this;
        }

        @JvmOverloads
        @NotNull
        public final Builder withLinkMainEntrancePass(boolean isLinked) {
            this.items.add(new LinkMainEntrancePassItem(isLinked));
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Companion;", "", "<init>", "()V", "build", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem;", "builder", "Lcom/disney/wdpro/profile_ui/model/adapter_items/LinkMembershipItem$Builder;", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LinkMembershipItem build(@NotNull Builder builder) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            return builder.build();
        }

        private Companion() {
        }
    }

    public /* synthetic */ LinkMembershipItem(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Deprecated(message = "please, use 'items' instead", replaceWith = @ReplaceWith(expression = "items", imports = {}))
    public static /* synthetic */ void getShowLinkAnnualPass$annotations() {
    }

    @Deprecated(message = "please, use 'items' instead", replaceWith = @ReplaceWith(expression = "items", imports = {}))
    public static /* synthetic */ void getShowLinkMainEntrancePass$annotations() {
    }

    @NotNull
    public final List<LinkItem> getItems() {
        return this.items;
    }

    public final boolean getShowLinkAnnualPass() {
        List<LinkItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof LinkAnnualPassItem) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public final boolean getShowLinkMainEntrancePass() {
        List<LinkItem> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof LinkMainEntrancePassItem) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public int getViewType() {
        return 15;
    }

    public final void onAffiliationResult(@Nullable Affiliations affiliations) {
        Iterator<T> it = this.items.iterator();
        while (it.hasNext()) {
            ((LinkItem) it.next()).updateWith(affiliations);
        }
    }

    private LinkMembershipItem(Builder builder) {
        this.items = builder.getItems();
    }

    public /* synthetic */ LinkMembershipItem(boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, z3, z4);
    }

    @Deprecated(message = "use builder instead")
    public LinkMembershipItem(boolean z, boolean z2, boolean z3, boolean z4) {
        Builder builder = new Builder();
        if (z) {
            builder.withLinkAnnualPass(z3);
        }
        if (z2) {
            builder.withLinkMainEntrancePass(z4);
        }
        this.items = builder.getItems();
    }
}
