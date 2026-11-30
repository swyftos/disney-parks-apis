package com.disney.wdpro.facilityui.fragments.detail.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.DeepLinkNavigationEntry;
import com.disney.wdpro.facilityui.fragments.detail.Description;
import com.disney.wdpro.facilityui.fragments.detail.ExpeditedAccessDataModel;
import com.disney.wdpro.facilityui.fragments.detail.PartyMember;
import com.disney.wdpro.facilityui.h2;
import com.disney.wdpro.facilityui.j2;
import com.disney.wdpro.facilityui.l2;
import com.disney.wdpro.facilityui.n2;
import com.disney.wdpro.family_and_friends_ui.util.AnalyticsConstants;
import com.disney.wdpro.family_and_friends_ui.util.Constants;
import com.disney.wdpro.support.views.CTASection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import jo.ExpeditedAccessItem;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001f2\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003 !\"B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\f2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$b;", "Ljo/r;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "actionName", "Lro/x;", "finderItem", "", "i", "(Ljava/lang/String;Lro/x;)V", "Landroid/view/ViewGroup;", "parent", "h", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$b;", "holder", "item", "e", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$b;Ljo/r;)V", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lcom/disney/wdpro/commons/utils/l;", "d", "()Lcom/disney/wdpro/commons/utils/l;", "setGlueTextUtil", "(Lcom/disney/wdpro/commons/utils/l;)V", "Companion", "a", "b", "c", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFacilityExpeditedAccessDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilityExpeditedAccessDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityExpeditedAccessDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,209:1\n1915#2,2:210\n*S KotlinDebug\n*F\n+ 1 FacilityExpeditedAccessDelegateAdapter.kt\ncom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/FacilityExpeditedAccessDelegateAdapter\n*L\n87#1:210,2\n*E\n"})
public final class d0 implements com.disney.wdpro.commons.adapter.c<b, ExpeditedAccessItem> {
    public static final int HEXADECIMAL_RADIX = 16;

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @Inject
    public com.disney.wdpro.commons.utils.l glueTextUtil;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\n\"\u0004\b\u001c\u0010\fR\"\u0010\u001d\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u000f\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u0013R\"\u0010 \u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u000f\u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010\u0013R\"\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\b\u001a\u0004\b$\u0010\n\"\u0004\b%\u0010\fR\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u00105\u001a\u0002048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0;Landroid/view/View;)V", "Landroid/widget/LinearLayout;", "headerSection", "Landroid/widget/LinearLayout;", "i", "()Landroid/widget/LinearLayout;", "setHeaderSection", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/TextView;", "header", "Landroid/widget/TextView;", "getHeader", "()Landroid/widget/TextView;", "setHeader", "(Landroid/widget/TextView;)V", "headerIcon", "getHeaderIcon", "setHeaderIcon", "partyTitle", "j", "setPartyTitle", "bottomCTASection", "e", "setBottomCTASection", "bottomCTA", "c", "setBottomCTA", "bottomCTAIcon", "d", "setBottomCTAIcon", "descriptionContainer", "h", "setDescriptionContainer", "Landroidx/recyclerview/widget/RecyclerView;", "rvPartyMembers", "Landroidx/recyclerview/widget/RecyclerView;", "getRvPartyMembers", "()Landroidx/recyclerview/widget/RecyclerView;", "setRvPartyMembers", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Lcom/disney/wdpro/support/views/CTASection;", "ctaSection", "Lcom/disney/wdpro/support/views/CTASection;", "f", "()Lcom/disney/wdpro/support/views/CTASection;", "setCtaSection", "(Lcom/disney/wdpro/support/views/CTASection;)V", "Landroid/view/ViewGroup;", "ctaSectionContainer", "Landroid/view/ViewGroup;", "g", "()Landroid/view/ViewGroup;", "setCtaSectionContainer", "(Landroid/view/ViewGroup;)V", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 {

        @NotNull
        private TextView bottomCTA;

        @NotNull
        private TextView bottomCTAIcon;

        @NotNull
        private LinearLayout bottomCTASection;

        @NotNull
        private CTASection ctaSection;

        @NotNull
        private ViewGroup ctaSectionContainer;

        @NotNull
        private LinearLayout descriptionContainer;

        @NotNull
        private TextView header;

        @NotNull
        private TextView headerIcon;

        @NotNull
        private LinearLayout headerSection;

        @NotNull
        private TextView partyTitle;

        @NotNull
        private RecyclerView rvPartyMembers;
        final /* synthetic */ d0 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull d0 d0Var, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = d0Var;
            View viewFindViewById = view.findViewById(j2.lin_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.headerSection = (LinearLayout) viewFindViewById;
            View viewFindViewById2 = view.findViewById(j2.txt_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.header = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(j2.txt_header_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.headerIcon = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(j2.txt_party_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.partyTitle = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(j2.lin_bottom_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.bottomCTASection = (LinearLayout) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(j2.txt_bottom_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.bottomCTA = (TextView) viewFindViewById6;
            View viewFindViewById7 = view.findViewById(j2.txt_bottom_cta_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
            this.bottomCTAIcon = (TextView) viewFindViewById7;
            View viewFindViewById8 = view.findViewById(j2.lin_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
            this.descriptionContainer = (LinearLayout) viewFindViewById8;
            RecyclerView recyclerViewFindViewById = view.findViewById(j2.rv_sub_party_members);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.rvPartyMembers = recyclerViewFindViewById;
            CTASection cTASectionFindViewById = view.findViewById(j2.section_cta);
            Intrinsics.checkNotNullExpressionValue(cTASectionFindViewById, "findViewById(...)");
            this.ctaSection = cTASectionFindViewById;
            View viewFindViewById9 = view.findViewById(j2.section_cta_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
            this.ctaSectionContainer = (ViewGroup) viewFindViewById9;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextView getBottomCTA() {
            return this.bottomCTA;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextView getBottomCTAIcon() {
            return this.bottomCTAIcon;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final LinearLayout getBottomCTASection() {
            return this.bottomCTASection;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final CTASection getCtaSection() {
            return this.ctaSection;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final ViewGroup getCtaSectionContainer() {
            return this.ctaSectionContainer;
        }

        @NotNull
        public final TextView getHeader() {
            return this.header;
        }

        @NotNull
        public final TextView getHeaderIcon() {
            return this.headerIcon;
        }

        @NotNull
        public final RecyclerView getRvPartyMembers() {
            return this.rvPartyMembers;
        }

        @NotNull
        /* JADX INFO: renamed from: h, reason: from getter */
        public final LinearLayout getDescriptionContainer() {
            return this.descriptionContainer;
        }

        @NotNull
        /* JADX INFO: renamed from: i, reason: from getter */
        public final LinearLayout getHeaderSection() {
            return this.headerSection;
        }

        @NotNull
        /* JADX INFO: renamed from: j, reason: from getter */
        public final TextView getPartyTitle() {
            return this.partyTitle;
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0017B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u0011\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c$a;", "Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0;", "", "Lcom/disney/wdpro/facilityui/fragments/detail/s;", "partyMembers", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0;Ljava/util/List;)V", "", "getItemCount", "()I", "Landroid/view/ViewGroup;", "parent", "viewType", "J", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c$a;", "holder", "position", "", "I", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c$a;I)V", "Ljava/util/List;", "a", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private final class c extends RecyclerView.h<a> {

        @NotNull
        private final List<PartyMember> partyMembers;
        final /* synthetic */ d0 this$0;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/adapter/delegate/d0$c;Landroid/view/View;)V", "Landroid/widget/ImageView;", "avatar", "Landroid/widget/ImageView;", "c", "()Landroid/widget/ImageView;", "setAvatar", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "peptasiaIcon", "Landroid/widget/TextView;", "f", "()Landroid/widget/TextView;", "setPeptasiaIcon", "(Landroid/widget/TextView;)V", "firstName", "d", "setFirstName", "lastName", "e", "setLastName", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class a extends RecyclerView.g0 {

            @NotNull
            private ImageView avatar;

            @NotNull
            private TextView firstName;

            @NotNull
            private TextView lastName;

            @NotNull
            private TextView peptasiaIcon;
            final /* synthetic */ c this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull c cVar, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
                this.this$0 = cVar;
                View viewFindViewById = view.findViewById(j2.img_avatar);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.avatar = (ImageView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(j2.peptasia_ticket_text_view);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.peptasiaIcon = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(j2.guest_first_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
                this.firstName = (TextView) viewFindViewById3;
                View viewFindViewById4 = view.findViewById(j2.guest_last_name);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
                this.lastName = (TextView) viewFindViewById4;
            }

            @NotNull
            /* JADX INFO: renamed from: c, reason: from getter */
            public final ImageView getAvatar() {
                return this.avatar;
            }

            @NotNull
            /* JADX INFO: renamed from: d, reason: from getter */
            public final TextView getFirstName() {
                return this.firstName;
            }

            @NotNull
            /* JADX INFO: renamed from: e, reason: from getter */
            public final TextView getLastName() {
                return this.lastName;
            }

            @NotNull
            /* JADX INFO: renamed from: f, reason: from getter */
            public final TextView getPeptasiaIcon() {
                return this.peptasiaIcon;
            }
        }

        public c(@NotNull d0 d0Var, List<PartyMember> list) {
            Intrinsics.checkNotNullParameter(list, "partyMembers");
            this.this$0 = d0Var;
            this.partyMembers = list;
        }

        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull a holder, int position) {
            String strValueOf;
            Intrinsics.checkNotNullParameter(holder, "holder");
            String avatarURL = this.partyMembers.get(position).getAvatarURL();
            String strReplaceFirst$default = StringsKt.replaceFirst$default(this.partyMembers.get(position).getFullName(), Constants.WHITE_SPACE_STRING, "\n", false, 4, (Object) null);
            String firstName = this.partyMembers.get(position).getFirstName();
            String lastName = this.partyMembers.get(position).getLastName();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            com.disney.wdpro.commons.utils.l lVarD = this.this$0.d();
            String string = ((RecyclerView.g0) holder).itemView.getContext().getString(n2.cb_index_count_format);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(lVarD.c(string), Arrays.copyOf(new Object[]{strReplaceFirst$default, Integer.valueOf(position + 1), Integer.valueOf(getItemCount())}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            com.disney.wdpro.support.extensions.a.g(holder.getFirstName(), firstName, 0, 2, (Object) null);
            com.disney.wdpro.support.extensions.a.g(holder.getLastName(), lastName, 0, 2, (Object) null);
            ((RecyclerView.g0) holder).itemView.setContentDescription(str);
            if (URLUtil.isValidUrl(avatarURL) || avatarURL == null || avatarURL.length() == 0) {
                com.bumptech.glide.b.u(holder.getAvatar()).l(avatarURL).Y(h2.default_avatar_square).D0(holder.getAvatar());
                holder.getFirstName().setVisibility(0);
                holder.getLastName().setVisibility(0);
                holder.getAvatar().setVisibility(0);
                holder.getPeptasiaIcon().setVisibility(4);
                return;
            }
            Integer intOrNull = StringsKt.toIntOrNull(avatarURL, 16);
            if (intOrNull == null || (strValueOf = String.valueOf((char) intOrNull.intValue())) == null) {
                return;
            }
            holder.getPeptasiaIcon().setText(strValueOf);
            holder.getFirstName().setVisibility(0);
            holder.getLastName().setVisibility(0);
            holder.getAvatar().setVisibility(4);
            holder.getPeptasiaIcon().setVisibility(0);
        }

        @NotNull
        /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.finderitem_row_party_member, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new a(this, viewInflate);
        }

        public int getItemCount() {
            return this.partyMembers.size();
        }
    }

    @Inject
    public d0(@NotNull com.disney.wdpro.analytics.k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(d0 d0Var, ExpeditedAccessDataModel expeditedAccessDataModel, ExpeditedAccessItem expeditedAccessItem, com.disney.wdpro.support.recyclerview.e eVar, Ref.ObjectRef objectRef, View view) {
        String bottomCTAAnalytics = expeditedAccessDataModel.getBottomCTAAnalytics();
        ro.x xVarN = expeditedAccessItem.getViewModel().n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        d0Var.i(bottomCTAAnalytics, xVarN);
        eVar.onItemClicked(new DeepLinkNavigationEntry.b((String) objectRef.element).k(), expeditedAccessItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(b bVar, d0 d0Var, ExpeditedAccessItem expeditedAccessItem, com.disney.wdpro.support.views.j jVar) {
        String strText;
        CTASection.c context = ((RecyclerView.g0) bVar).itemView.getContext();
        ho.g gVar = jVar instanceof ho.g ? (ho.g) jVar : null;
        if (gVar == null || (strText = gVar.getAnalytics()) == null) {
            strText = jVar != null ? jVar.text(context) : null;
        }
        ro.x xVarN = expeditedAccessItem.getViewModel().n();
        Intrinsics.checkNotNullExpressionValue(xVarN, "getFinderItem(...)");
        d0Var.i(strText, xVarN);
        CTASection.c cVar = context instanceof CTASection.c ? context : null;
        if (cVar != null) {
            cVar.onCallToActionClicked(jVar);
        }
    }

    private final void i(String actionName, ro.x finderItem) {
        if (actionName == null || actionName.length() == 0) {
            return;
        }
        String type = finderItem.getType().getType();
        String name = finderItem.getName();
        String ancestorLand = finderItem.getAncestorLand();
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(id, new String[]{";"}, false, 0, 6, (Object) null));
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        Map.Entry entryM = com.google.common.collect.q1.m(AnalyticsConstants.LINK_CATEGORY, "Finder");
        Map.Entry entryM2 = com.google.common.collect.q1.m("entity.type", type);
        Map.Entry entryM3 = com.google.common.collect.q1.m("page.detailName", name);
        Map.Entry entryM4 = com.google.common.collect.q1.m("location", ancestorLand);
        Map.Entry entryM5 = com.google.common.collect.q1.m("view.type", a1.ANALYTICS_VIEW_TYPE_VALUE);
        if (str == null) {
            str = "";
        }
        kVar.e(actionName, new Map.Entry[]{entryM, entryM2, entryM3, entryM4, entryM5, com.google.common.collect.q1.m("oneSourceId", str)});
    }

    @NotNull
    public final com.disney.wdpro.commons.utils.l d() {
        com.disney.wdpro.commons.utils.l lVar = this.glueTextUtil;
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("glueTextUtil");
        return null;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final b holder, @NotNull final ExpeditedAccessItem item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        final ExpeditedAccessDataModel expeditedAccessDataModelF = item.getViewModel().f();
        if (expeditedAccessDataModelF != null) {
            com.disney.wdpro.support.extensions.a.g(holder.getHeader(), expeditedAccessDataModelF.getHeader(), 0, 2, (Object) null);
            com.disney.wdpro.support.extensions.a.b(holder.getHeaderIcon(), expeditedAccessDataModelF.getHeaderIcon(), (String) null, (String) null);
            holder.getHeaderSection().setContentDescription(expeditedAccessDataModelF.getHeader());
            com.disney.wdpro.support.extensions.a.g(holder.getPartyTitle(), expeditedAccessDataModelF.getPartyTitle(), 0, 2, (Object) null);
            com.disney.wdpro.support.extensions.a.g(holder.getBottomCTA(), expeditedAccessDataModelF.getBottomCTATitle(), 0, 2, (Object) null);
            com.disney.wdpro.support.extensions.a.b(holder.getBottomCTAIcon(), expeditedAccessDataModelF.getBottomCTAIcon(), (String) null, (String) null);
            holder.getBottomCTASection().setContentDescription(expeditedAccessDataModelF.getBottomCTAAccessibility());
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = expeditedAccessDataModelF.getBottomCTADeeplink();
            String ancestorThemeParkId = item.getViewModel().n().getAncestorThemeParkId();
            Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
            String str = (String) CollectionsKt.firstOrNull(StringsKt.split$default(ancestorThemeParkId, new String[]{";"}, false, 0, 6, (Object) null));
            if (str != null) {
                String str2 = (String) objectRef.element;
                objectRef.element = str2 != null ? StringsKt.replace$default(str2, "[parkId]", str, false, 4, (Object) null) : null;
            }
            if (((RecyclerView.g0) holder).itemView.getContext() instanceof com.disney.wdpro.support.recyclerview.e) {
                final com.disney.wdpro.support.recyclerview.e eVarC = com.disney.wdpro.support.recyclerview.h.c(holder.getBottomCTA());
                Intrinsics.checkNotNullExpressionValue(eVarC, "extractRecyclerViewClickListener(...)");
                CharSequence charSequence = (CharSequence) objectRef.element;
                if (charSequence != null && charSequence.length() != 0) {
                    holder.getBottomCTASection().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.b0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            d0.f(this.a, expeditedAccessDataModelF, item, eVarC, objectRef, view);
                        }
                    });
                }
            }
            List<Description> listJ = expeditedAccessDataModelF.j();
            if (listJ != null) {
                holder.getDescriptionContainer().removeAllViews();
                for (Description description : listJ) {
                    View viewInflate = LayoutInflater.from(((RecyclerView.g0) holder).itemView.getContext()).inflate(l2.finderitem_row_description_title_subtitle, (ViewGroup) holder.getDescriptionContainer(), false);
                    ((TextView) viewInflate.findViewById(j2.txt_description_title)).setText(description.getTitle());
                    ((TextView) viewInflate.findViewById(j2.txt_description_subtitle)).setText(description.getSubtitle());
                    viewInflate.setContentDescription(description.getAccessibility());
                    holder.getDescriptionContainer().addView(viewInflate);
                }
                holder.getDescriptionContainer().setVisibility(0);
            }
            List<PartyMember> listQ = expeditedAccessDataModelF.q();
            if (listQ != null) {
                holder.getRvPartyMembers().setAdapter(new c(this, listQ));
                holder.getRvPartyMembers().setLayoutManager(new LinearLayoutManager(((RecyclerView.g0) holder).itemView.getContext(), 0, false));
            }
            ho.c cVar = new ho.c(item.getViewModel());
            if (cVar.b()) {
                holder.getCtaSectionContainer().setVisibility(0);
                holder.getCtaSection().setUpCTAs(cVar.a(item.getViewModel()));
                holder.getCtaSection().setCtaListener(new CTASection.c() { // from class: com.disney.wdpro.facilityui.fragments.detail.adapter.delegate.c0
                    public final void onCallToActionClicked(com.disney.wdpro.support.views.j jVar) {
                        d0.g(holder, this, item, jVar);
                    }
                });
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(l2.finderitem_row_expedited_accesss, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new b(this, viewInflate);
    }
}
