package com.go.disney.disneycruise.athome.adapter.delegate;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity;
import com.go.disney.disneycruise.athome.model.reservation.EmptyCardContentElement;
import com.go.disney.disneycruise.athome.model.reservation.ReservationListEmptyCard;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UpcomingVoyageEmptyDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0014\u0015B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0014\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0016J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u0013R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "atHomeAnalytics", "Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;", "<init>", "(Lcom/go/disney/disneycruise/athome/utils/AtHomeAnalytics;)V", "context", "Landroid/content/Context;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "isForViewType", "", "", "UpcomingVoyageEmptyViewHolder", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class UpcomingVoyageEmptyDelegate implements Delegate<UpcomingVoyageEmptyViewHolder, ReservationListEmptyCard> {
    private final AtHomeAnalytics atHomeAnalytics;
    private Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String DEEPLINK_TYPE = OnBoardMetricsAnalyticsConstants.NAV_PLUGIN_DEEPLINK;
    private static final String URL_TYPE = "url";
    private static final String ADD_RESERVATION_VALUE = "Add reservation";
    private static final String FIND_A_CRUISE_VALUE = "Find a cruise";

    public UpcomingVoyageEmptyDelegate(AtHomeAnalytics atHomeAnalytics) {
        Intrinsics.checkNotNullParameter(atHomeAnalytics, "atHomeAnalytics");
        this.atHomeAnalytics = atHomeAnalytics;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public UpcomingVoyageEmptyViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.upcoming_voyage_empty_delegate, parent, false);
        this.context = viewInflate.getContext();
        Intrinsics.checkNotNull(viewInflate);
        return new UpcomingVoyageEmptyViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(UpcomingVoyageEmptyViewHolder holder, ReservationListEmptyCard item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    public final boolean isForViewType(Object item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item instanceof ReservationListEmptyCard;
    }

    /* JADX INFO: compiled from: UpcomingVoyageEmptyDelegate.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u001b\u0010\u0012\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0002\u0010\u0016J\"\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\"\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate;Landroid/view/View;)V", "card", "Landroidx/cardview/widget/CardView;", "icon", "Landroid/widget/ImageView;", "contentContainer", "Landroidx/constraintlayout/helper/widget/Flow;", "constraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "bind", "", "item", "Lcom/go/disney/disneycruise/athome/model/reservation/ReservationListEmptyCard;", "processContentElements", "contentElements", "", "Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;", "([Lcom/go/disney/disneycruise/athome/model/reservation/EmptyCardContentElement;)V", "deeplinkClickListener", "textView", "Landroid/widget/TextView;", "element", "context", "Landroid/content/Context;", "urlClickListener", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nUpcomingVoyageEmptyDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpcomingVoyageEmptyDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,149:1\n257#2,2:150\n1863#3,2:152\n13467#4,3:154\n1#5:157\n*S KotlinDebug\n*F\n+ 1 UpcomingVoyageEmptyDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder\n*L\n65#1:150,2\n79#1:152,2\n81#1:154,3\n*E\n"})
    public final class UpcomingVoyageEmptyViewHolder extends RecyclerView.ViewHolder {
        private final CardView card;
        private final ConstraintLayout constraintLayout;
        private final Flow contentContainer;
        private final ImageView icon;
        final /* synthetic */ UpcomingVoyageEmptyDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UpcomingVoyageEmptyViewHolder(UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = upcomingVoyageEmptyDelegate;
            CardView cardViewFindViewById = view.findViewById(R.id.upcoming_voyage_empty_card);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.card = cardViewFindViewById;
            View viewFindViewById = view.findViewById(R.id.upcoming_voyage_icon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.icon = (ImageView) viewFindViewById;
            Flow flowFindViewById = view.findViewById(R.id.upcoming_voyage_content_container_flow);
            Intrinsics.checkNotNullExpressionValue(flowFindViewById, "findViewById(...)");
            this.contentContainer = flowFindViewById;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(R.id.upcoming_voyage_empty_layout);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            this.constraintLayout = constraintLayoutFindViewById;
        }

        public final void bind(ReservationListEmptyCard item) {
            String url;
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.getMedia() != null && (url = item.getMedia().getUrl()) != null && url.length() != 0) {
                Picasso.get().load(item.getMedia().getUrl()).into(this.icon);
                this.icon.setVisibility(0);
            }
            String accessibility = item.getAccessibility();
            if (accessibility != null && accessibility.length() != 0) {
                this.card.setContentDescription(item.getAccessibility());
            }
            EmptyCardContentElement[] content = item.getContent();
            if (content == null || content.length == 0) {
                return;
            }
            processContentElements(item.getContent());
        }

        private final void processContentElements(EmptyCardContentElement[] contentElements) {
            String value;
            Iterator it = SequencesKt.toList(SequencesKt.filter(ViewGroupKt.getChildren(this.constraintLayout), new Function1() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(UpcomingVoyageEmptyDelegate.UpcomingVoyageEmptyViewHolder.processContentElements$lambda$0((View) obj));
                }
            })).iterator();
            while (it.hasNext()) {
                this.constraintLayout.removeView((View) it.next());
            }
            ArrayList arrayList = new ArrayList();
            UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate = this.this$0;
            int length = contentElements.length;
            int i = 0;
            int i2 = 0;
            while (i < length) {
                EmptyCardContentElement emptyCardContentElement = contentElements[i];
                int i3 = i2 + 1;
                TextView textView = new TextView(((RecyclerView.ViewHolder) this).itemView.getContext());
                textView.setTextSize(20.0f);
                textView.setId(View.generateViewId());
                textView.setLayoutParams(new ConstraintLayout.LayoutParams(-2, -2));
                if (contentElements.length != i2) {
                    value = emptyCardContentElement.getValue() + " ";
                } else {
                    value = emptyCardContentElement.getValue();
                }
                textView.setText(value);
                arrayList.add(Integer.valueOf(textView.getId()));
                String type = emptyCardContentElement.getType();
                Companion companion = UpcomingVoyageEmptyDelegate.INSTANCE;
                if (Intrinsics.areEqual(type, companion.getDEEPLINK_TYPE()) || Intrinsics.areEqual(type, companion.getURL_TYPE())) {
                    textView.setTextAppearance(R$style.TextAppearance_LuxLite_E_2_DB);
                    textView.setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R.color.lux_lite_blue));
                    if (Intrinsics.areEqual(emptyCardContentElement.getType(), companion.getDEEPLINK_TYPE())) {
                        deeplinkClickListener(textView, emptyCardContentElement, upcomingVoyageEmptyDelegate.context);
                    } else {
                        urlClickListener(textView, emptyCardContentElement, upcomingVoyageEmptyDelegate.context);
                    }
                } else {
                    textView.setTextAppearance(R$style.TextAppearance_LuxLite_E_2_DB);
                    textView.setTextColor(ContextCompat.getColor(((RecyclerView.ViewHolder) this).itemView.getContext(), R$color.luxlite_active_dark_blue));
                }
                this.constraintLayout.addView(textView);
                i++;
                i2 = i3;
            }
            this.contentContainer.setReferencedIds(CollectionsKt.toIntArray(arrayList));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean processContentElements$lambda$0(View view) {
            Intrinsics.checkNotNullParameter(view, "it");
            return view instanceof TextView;
        }

        private final void deeplinkClickListener(TextView textView, final EmptyCardContentElement element, final Context context) {
            final Uri uri = Uri.parse(element.getLink());
            final UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpcomingVoyageEmptyDelegate.UpcomingVoyageEmptyViewHolder.deeplinkClickListener$lambda$6(element, upcomingVoyageEmptyDelegate, context, uri, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void deeplinkClickListener$lambda$6(EmptyCardContentElement emptyCardContentElement, UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate, Context context, Uri uri, View view) {
            String value = emptyCardContentElement.getValue();
            if (value != null && StringsKt.contains(value, UpcomingVoyageEmptyDelegate.INSTANCE.getADD_RESERVATION_VALUE(), true)) {
                upcomingVoyageEmptyDelegate.atHomeAnalytics.trackAddDeepLinkClicked();
            }
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
            ((DclFoundationAtHomeActivity) context).deeplinkWith(uri);
        }

        private final void urlClickListener(TextView textView, final EmptyCardContentElement element, final Context context) {
            final UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate = this.this$0;
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.UpcomingVoyageEmptyDelegate$UpcomingVoyageEmptyViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UpcomingVoyageEmptyDelegate.UpcomingVoyageEmptyViewHolder.urlClickListener$lambda$8(element, upcomingVoyageEmptyDelegate, context, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void urlClickListener$lambda$8(EmptyCardContentElement emptyCardContentElement, UpcomingVoyageEmptyDelegate upcomingVoyageEmptyDelegate, Context context, View view) {
            String value = emptyCardContentElement.getValue();
            if (value != null && StringsKt.contains(value, UpcomingVoyageEmptyDelegate.INSTANCE.getFIND_A_CRUISE_VALUE(), true)) {
                upcomingVoyageEmptyDelegate.atHomeAnalytics.trackUrlClicked();
            }
            String link = emptyCardContentElement.getLink();
            if (link != null) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.activity.DclFoundationAtHomeActivity");
                ((DclFoundationAtHomeActivity) context).openInBrowser(link);
            }
        }
    }

    /* JADX INFO: compiled from: UpcomingVoyageEmptyDelegate.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/UpcomingVoyageEmptyDelegate$Companion;", "", "<init>", "()V", "DEEPLINK_TYPE", "", "getDEEPLINK_TYPE", "()Ljava/lang/String;", "URL_TYPE", "getURL_TYPE", "ADD_RESERVATION_VALUE", "getADD_RESERVATION_VALUE", "FIND_A_CRUISE_VALUE", "getFIND_A_CRUISE_VALUE", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getDEEPLINK_TYPE() {
            return UpcomingVoyageEmptyDelegate.DEEPLINK_TYPE;
        }

        public final String getURL_TYPE() {
            return UpcomingVoyageEmptyDelegate.URL_TYPE;
        }

        public final String getADD_RESERVATION_VALUE() {
            return UpcomingVoyageEmptyDelegate.ADD_RESERVATION_VALUE;
        }

        public final String getFIND_A_CRUISE_VALUE() {
            return UpcomingVoyageEmptyDelegate.FIND_A_CRUISE_VALUE;
        }
    }
}
