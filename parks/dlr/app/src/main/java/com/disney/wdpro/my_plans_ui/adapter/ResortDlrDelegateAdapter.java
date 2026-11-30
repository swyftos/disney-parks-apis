package com.disney.wdpro.my_plans_ui.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.itinerary_cache.couchbase.CBMedia;
import com.disney.wdpro.itinerary_cache.couchbase.CardCTA;
import com.disney.wdpro.itinerary_cache.couchbase.CardConfig;
import com.disney.wdpro.itinerary_cache.couchbase.DScribeUtils;
import com.disney.wdpro.itinerary_cache.couchbase.MyPlansRepository;
import com.disney.wdpro.my_plans_ui.R;
import com.disney.wdpro.my_plans_ui.decorator.AdapterUtils;
import com.disney.wdpro.my_plans_ui.manager.MyPlansManager;
import com.disney.wdpro.my_plans_ui.model.UIDlrResortItem;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import com.disney.wdpro.service.model.resort_dlr.AccommodationStatus;
import com.disney.wdpro.service.model.resort_dlr.DlrAccommodation;
import com.disney.wdpro.service.model.resort_dlr.DlrResortItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.disney.wdpro.support.views.AnimatedImageView;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u00015B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u00122\n\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\"\u0010&\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010.\u001a\n -*\u0004\u0018\u00010,0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R(\u00103\u001a\u0016\u0012\u0004\u0012\u000201 -*\n\u0012\u0004\u0012\u000201\u0018\u000102008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter$DlrResortViewHolder;", "Lcom/disney/wdpro/my_plans_ui/model/UIDlrResortItem;", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "myPlansRepository", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "myPlansManager", "Landroid/content/Context;", "context", "<init>", "(Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;Landroid/content/Context;)V", "Landroid/widget/TextView;", "tv", "", "message", "", "verified", "", "setCtaMessage", "(Landroid/widget/TextView;Ljava/lang/String;Z)V", "textView", "", "color", "setTextViewDrawableColor", "(Landroid/widget/TextView;I)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter$DlrResortViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter$DlrResortViewHolder;Lcom/disney/wdpro/my_plans_ui/model/UIDlrResortItem;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansRepository;", "Lcom/disney/wdpro/my_plans_ui/manager/MyPlansManager;", "Landroid/content/Context;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/x;", "getTime", "()Lcom/disney/wdpro/commons/x;", "setTime", "(Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "kotlin.jvm.PlatformType", "cardConfig", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardConfig;", "", "Lcom/disney/wdpro/itinerary_cache/couchbase/CardCTA;", "", "cardCTAs", "Ljava/util/List;", "DlrResortViewHolder", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Singleton
@SourceDebugExtension({"SMAP\nResortDlrDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResortDlrDelegateAdapter.kt\ncom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n669#2,11:183\n669#2,11:194\n669#2,11:205\n669#2,11:216\n669#2,11:227\n669#2,11:238\n*S KotlinDebug\n*F\n+ 1 ResortDlrDelegateAdapter.kt\ncom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter\n*L\n71#1:183,11\n81#1:194,11\n87#1:205,11\n99#1:216,11\n109#1:227,11\n119#1:238,11\n*E\n"})
public final class ResortDlrDelegateAdapter implements com.disney.wdpro.commons.adapter.c<DlrResortViewHolder, UIDlrResortItem> {
    private final List<CardCTA> cardCTAs;
    private final CardConfig cardConfig;

    @NotNull
    private final Context context;

    @NotNull
    private final MyPlansManager myPlansManager;

    @NotNull
    private final MyPlansRepository myPlansRepository;

    @Inject
    public x time;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0014\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011\"\u0004\b\u0019\u0010\u0013R\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u000f\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter$DlrResortViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/my_plans_ui/adapter/ResortDlrDelegateAdapter;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "resortIcon", "Lcom/disney/wdpro/support/views/AnimatedImageView;", "getResortIcon", "()Lcom/disney/wdpro/support/views/AnimatedImageView;", "setResortIcon", "(Lcom/disney/wdpro/support/views/AnimatedImageView;)V", "Landroid/widget/TextView;", "resortHeaderName", "Landroid/widget/TextView;", "getResortHeaderName", "()Landroid/widget/TextView;", "setResortHeaderName", "(Landroid/widget/TextView;)V", "resortName", "getResortName", "setResortName", "detailText", "getDetailText", "setDetailText", "Landroid/view/View;", "ctaContainer", "Landroid/view/View;", "getCtaContainer", "()Landroid/view/View;", "setCtaContainer", "(Landroid/view/View;)V", "ctaMessage", "getCtaMessage", "setCtaMessage", "Landroid/widget/Button;", "ctaButton", "Landroid/widget/Button;", "getCtaButton", "()Landroid/widget/Button;", "setCtaButton", "(Landroid/widget/Button;)V", "my-plans-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class DlrResortViewHolder extends RecyclerView.g0 {

        @NotNull
        private Button ctaButton;

        @NotNull
        private View ctaContainer;

        @NotNull
        private TextView ctaMessage;

        @NotNull
        private TextView detailText;

        @NotNull
        private TextView resortHeaderName;

        @NotNull
        private AnimatedImageView resortIcon;

        @NotNull
        private TextView resortName;
        final /* synthetic */ ResortDlrDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DlrResortViewHolder(@NotNull ResortDlrDelegateAdapter resortDlrDelegateAdapter, ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.view_card_resort_dlr, viewGroup, false));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = resortDlrDelegateAdapter;
            AnimatedImageView animatedImageViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.iv_header_icon);
            Intrinsics.checkNotNullExpressionValue(animatedImageViewFindViewById, "findViewById(...)");
            this.resortIcon = animatedImageViewFindViewById;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_card_header);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.resortHeaderName = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_resort_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.resortName = (TextView) viewFindViewById2;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_dlr_resort_detail_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.detailText = (TextView) viewFindViewById3;
            View viewFindViewById4 = ((RecyclerView.g0) this).itemView.findViewById(R.id.container_dlr_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.ctaContainer = viewFindViewById4;
            View viewFindViewById5 = ((RecyclerView.g0) this).itemView.findViewById(R.id.tv_dlr_resort_cta_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.ctaMessage = (TextView) viewFindViewById5;
            View viewFindViewById6 = ((RecyclerView.g0) this).itemView.findViewById(R.id.btn_dlr_resort_cta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.ctaButton = (Button) viewFindViewById6;
        }

        @NotNull
        public final Button getCtaButton() {
            return this.ctaButton;
        }

        @NotNull
        public final View getCtaContainer() {
            return this.ctaContainer;
        }

        @NotNull
        public final TextView getCtaMessage() {
            return this.ctaMessage;
        }

        @NotNull
        public final TextView getDetailText() {
            return this.detailText;
        }

        @NotNull
        public final TextView getResortHeaderName() {
            return this.resortHeaderName;
        }

        @NotNull
        public final AnimatedImageView getResortIcon() {
            return this.resortIcon;
        }

        @NotNull
        public final TextView getResortName() {
            return this.resortName;
        }

        public final void setCtaButton(@NotNull Button button) {
            Intrinsics.checkNotNullParameter(button, "<set-?>");
            this.ctaButton = button;
        }

        public final void setCtaContainer(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "<set-?>");
            this.ctaContainer = view;
        }

        public final void setCtaMessage(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.ctaMessage = textView;
        }

        public final void setDetailText(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.detailText = textView;
        }

        public final void setResortHeaderName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.resortHeaderName = textView;
        }

        public final void setResortIcon(@NotNull AnimatedImageView animatedImageView) {
            Intrinsics.checkNotNullParameter(animatedImageView, "<set-?>");
            this.resortIcon = animatedImageView;
        }

        public final void setResortName(@NotNull TextView textView) {
            Intrinsics.checkNotNullParameter(textView, "<set-?>");
            this.resortName = textView;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccommodationStatus.values().length];
            try {
                iArr[AccommodationStatus.OLCI_ELIGIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccommodationStatus.OLCI_COMPLETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccommodationStatus.ROOM_ASSIGNED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccommodationStatus.ROOM_READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AccommodationStatus.OLCO_ELIGIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AccommodationStatus.CHECKED_OUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public ResortDlrDelegateAdapter(@NotNull MyPlansRepository myPlansRepository, @NotNull MyPlansManager myPlansManager, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(myPlansRepository, "myPlansRepository");
        Intrinsics.checkNotNullParameter(myPlansManager, "myPlansManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.myPlansRepository = myPlansRepository;
        this.myPlansManager = myPlansManager;
        this.context = context;
        this.cardConfig = myPlansRepository.getResortCardConfig();
        List resortCardCTAs = myPlansRepository.getResortCardCTAs();
        this.cardCTAs = (resortCardCTAs == null || resortCardCTAs.isEmpty()) ? DScribeUtils.getLocalDlrMyPlansResortCardCTAs(context) : myPlansRepository.getResortCardCTAs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(ResortDlrDelegateAdapter resortDlrDelegateAdapter, UIDlrResortItem uIDlrResortItem, View view) {
        MyPlansManager myPlansManager = resortDlrDelegateAdapter.myPlansManager;
        ItineraryItem itineraryItem = uIDlrResortItem.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        myPlansManager.startCheckInCTAEventClicked((DlrResortItem) itineraryItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$10(ResortDlrDelegateAdapter resortDlrDelegateAdapter, UIDlrResortItem uIDlrResortItem, View view) {
        MyPlansManager myPlansManager = resortDlrDelegateAdapter.myPlansManager;
        DlrResortItem itineraryItem = uIDlrResortItem.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        myPlansManager.unlockDoorCTAEventClicked(itineraryItem.getReservationNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$4(ResortDlrDelegateAdapter resortDlrDelegateAdapter, UIDlrResortItem uIDlrResortItem, View view) {
        MyPlansManager myPlansManager = resortDlrDelegateAdapter.myPlansManager;
        DlrResortItem itineraryItem = uIDlrResortItem.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        myPlansManager.unlockDoorCTAEventClicked(itineraryItem.getReservationNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$6(ResortDlrDelegateAdapter resortDlrDelegateAdapter, UIDlrResortItem uIDlrResortItem, View view) {
        MyPlansManager myPlansManager = resortDlrDelegateAdapter.myPlansManager;
        DlrResortItem itineraryItem = uIDlrResortItem.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        myPlansManager.unlockDoorCTAEventClicked(itineraryItem.getReservationNumber());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$8(ResortDlrDelegateAdapter resortDlrDelegateAdapter, UIDlrResortItem uIDlrResortItem, View view) {
        MyPlansManager myPlansManager = resortDlrDelegateAdapter.myPlansManager;
        DlrResortItem itineraryItem = uIDlrResortItem.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        myPlansManager.unlockDoorCTAEventClicked(itineraryItem.getReservationNumber());
    }

    private final void setCtaMessage(TextView tv, String message, boolean verified) {
        if (message == null || StringsKt.isBlank(message)) {
            tv.setVisibility(8);
            return;
        }
        Text text = new Text(message, message, verified ? TextStyle.VERIFIED : TextStyle.DEFAULT, (String) null, (ColorUI) null, (ColorUI) null, 56, (DefaultConstructorMarker) null);
        tv.setVisibility(0);
        tv.setText(text.getText());
        tv.setContentDescription(text.getAccessibilityText());
        if (TextStyle.VERIFIED == text.getTextStyle()) {
            Context context = tv.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            tv.setCompoundDrawablesWithIntrinsicBounds((Drawable) new r70.a(context, R.font.peptasia, R.string.icon_dashboard_checkmark, 20.0f, (Integer) null, 16, (DefaultConstructorMarker) null), (Drawable) null, (Drawable) null, (Drawable) null);
            setTextViewDrawableColor(tv, androidx.core.content.a.getColor(tv.getContext(), R.color.snowball_active_green));
        } else {
            tv.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            androidx.core.widget.i.n(tv, TextStyle.IMPORTANT == text.getTextStyle() ? R.style.DashboardTextMedium_Alert : R.style.DashboardTextMedium);
        }
        String accessibilityText = text.getAccessibilityText();
        if (accessibilityText == null) {
            accessibilityText = text.getText();
        }
        tv.setContentDescription(accessibilityText);
    }

    private final void setTextViewDrawableColor(TextView textView, int color) {
        Intrinsics.checkNotNull(textView);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        for (Drawable drawable : compoundDrawables) {
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @NotNull
    public final x getTime() {
        x xVar = this.time;
        if (xVar != null) {
            return xVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("time");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setTime(@NotNull x xVar) {
        Intrinsics.checkNotNullParameter(xVar, "<set-?>");
        this.time = xVar;
    }

    @NotNull
    public DlrResortViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new DlrResortViewHolder(this, parent);
    }

    public void onBindViewHolder(@NotNull DlrResortViewHolder holder, @NotNull final UIDlrResortItem item) {
        String string;
        String string2;
        Boolean boolValueOf;
        CBMedia headerIcon;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        AdapterUtils adapterUtils = AdapterUtils.INSTANCE;
        CardConfig cardConfig = this.cardConfig;
        String url = (cardConfig == null || (headerIcon = cardConfig.getHeaderIcon()) == null) ? null : headerIcon.getUrl();
        ImageView staticImageView = holder.getResortIcon().getStaticImageView();
        Intrinsics.checkNotNullExpressionValue(staticImageView, "getStaticImageView(...)");
        adapterUtils.displayDScribeHeaderIcon(url, staticImageView);
        TextView resortHeaderName = holder.getResortHeaderName();
        CardConfig cardConfig2 = this.cardConfig;
        if (cardConfig2 == null || (string = cardConfig2.getHeader()) == null) {
            string = this.context.getString(R.string.empty_string);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        resortHeaderName.setText(string);
        holder.getResortName().setText(item.getName());
        TextView detailText = holder.getDetailText();
        CardConfig cardConfig3 = this.cardConfig;
        if (cardConfig3 == null || (string2 = cardConfig3.getDetailText()) == null) {
            string2 = this.myPlansRepository.getString(this.context.getString(R.string.resort_view_room_details));
        }
        detailText.setText(string2);
        DlrResortItem itineraryItem = item.getItineraryItem();
        Intrinsics.checkNotNull(itineraryItem, "null cannot be cast to non-null type com.disney.wdpro.service.model.resort_dlr.DlrResortItem");
        DlrResortItem dlrResortItem = itineraryItem;
        List accommodations = dlrResortItem.getAccommodations();
        if (accommodations != null && !accommodations.isEmpty()) {
            DlrAccommodation dlrAccommodation = (DlrAccommodation) dlrResortItem.getAccommodations().get(0);
            AccommodationStatus status = dlrAccommodation.getStatus();
            switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case 1:
                    List<CardCTA> list = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list, "cardCTAs");
                    Iterator<T> it = list.iterator();
                    boolean z = false;
                    Object obj = null;
                    while (true) {
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (Intrinsics.areEqual(((CardCTA) next).getValue(), "RESORT_OLCI_ELIGIBLE")) {
                                if (!z) {
                                    z = true;
                                    obj = next;
                                }
                            }
                        } else if (!z) {
                        }
                        obj = null;
                    }
                    CardCTA cardCTA = (CardCTA) obj;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(0);
                    holder.getCtaButton().setText(cardCTA != null ? cardCTA.getPrimaryCTATitle() : null);
                    holder.getCtaButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.i
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ResortDlrDelegateAdapter.onBindViewHolder$lambda$1(this.a, item, view);
                        }
                    });
                    TextView ctaMessage = holder.getCtaMessage();
                    String message = cardCTA != null ? cardCTA.getMessage() : null;
                    boolValueOf = cardCTA != null ? Boolean.valueOf(cardCTA.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage, message, boolValueOf.booleanValue());
                    break;
                case 2:
                    List<CardCTA> list2 = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list2, "cardCTAs");
                    Iterator<T> it2 = list2.iterator();
                    boolean z2 = false;
                    Object obj2 = null;
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((CardCTA) next2).getValue(), "RESORT_OLCI_COMPLETE")) {
                                if (!z2) {
                                    z2 = true;
                                    obj2 = next2;
                                }
                            }
                        } else if (!z2) {
                        }
                        obj2 = null;
                    }
                    CardCTA cardCTA2 = (CardCTA) obj2;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(8);
                    TextView ctaMessage2 = holder.getCtaMessage();
                    String message2 = cardCTA2 != null ? cardCTA2.getMessage() : null;
                    boolValueOf = cardCTA2 != null ? Boolean.valueOf(cardCTA2.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage2, message2, boolValueOf.booleanValue());
                    break;
                case 3:
                    List<CardCTA> list3 = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list3, "cardCTAs");
                    Iterator<T> it3 = list3.iterator();
                    boolean z3 = false;
                    Object obj3 = null;
                    while (true) {
                        if (it3.hasNext()) {
                            Object next3 = it3.next();
                            if (Intrinsics.areEqual(((CardCTA) next3).getValue(), "RESORT_ROOM_ASSIGNED")) {
                                if (!z3) {
                                    z3 = true;
                                    obj3 = next3;
                                }
                            }
                        } else if (!z3) {
                        }
                        obj3 = null;
                    }
                    CardCTA cardCTA3 = (CardCTA) obj3;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(0);
                    holder.getCtaButton().setText(cardCTA3 != null ? cardCTA3.getPrimaryCTATitle() : null);
                    holder.getCtaButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.j
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ResortDlrDelegateAdapter.onBindViewHolder$lambda$4(this.a, item, view);
                        }
                    });
                    TextView ctaMessage3 = holder.getCtaMessage();
                    String message3 = cardCTA3 != null ? cardCTA3.getMessage() : null;
                    boolValueOf = cardCTA3 != null ? Boolean.valueOf(cardCTA3.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage3, message3, boolValueOf.booleanValue());
                    break;
                case 4:
                    String str = getTime().K(getTime().R(dlrAccommodation.getArrivalDateTime()), getTime().w()) ? "RESORT_ROOM_READY_DAY_OF_ARRIVAL" : "RESORT_ROOM_READY";
                    List<CardCTA> list4 = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list4, "cardCTAs");
                    Iterator<T> it4 = list4.iterator();
                    boolean z4 = false;
                    Object obj4 = null;
                    while (true) {
                        if (it4.hasNext()) {
                            Object next4 = it4.next();
                            if (Intrinsics.areEqual(((CardCTA) next4).getValue(), str)) {
                                if (!z4) {
                                    z4 = true;
                                    obj4 = next4;
                                }
                            }
                        } else if (!z4) {
                        }
                        obj4 = null;
                    }
                    CardCTA cardCTA4 = (CardCTA) obj4;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(0);
                    holder.getCtaButton().setText(cardCTA4 != null ? cardCTA4.getPrimaryCTATitle() : null);
                    holder.getCtaButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.k
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ResortDlrDelegateAdapter.onBindViewHolder$lambda$6(this.a, item, view);
                        }
                    });
                    TextView ctaMessage4 = holder.getCtaMessage();
                    String message4 = cardCTA4 != null ? cardCTA4.getMessage() : null;
                    boolValueOf = cardCTA4 != null ? Boolean.valueOf(cardCTA4.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage4, message4, boolValueOf.booleanValue());
                    break;
                case 5:
                    List<CardCTA> list5 = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list5, "cardCTAs");
                    Iterator<T> it5 = list5.iterator();
                    boolean z5 = false;
                    Object obj5 = null;
                    while (true) {
                        if (it5.hasNext()) {
                            Object next5 = it5.next();
                            if (Intrinsics.areEqual(((CardCTA) next5).getValue(), "RESORT_OLCO_ELIGIBLE")) {
                                if (!z5) {
                                    z5 = true;
                                    obj5 = next5;
                                }
                            }
                        } else if (!z5) {
                        }
                        obj5 = null;
                    }
                    CardCTA cardCTA5 = (CardCTA) obj5;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(0);
                    holder.getCtaButton().setText(cardCTA5 != null ? cardCTA5.getPrimaryCTATitle() : null);
                    holder.getCtaButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.l
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ResortDlrDelegateAdapter.onBindViewHolder$lambda$8(this.a, item, view);
                        }
                    });
                    TextView ctaMessage5 = holder.getCtaMessage();
                    String message5 = cardCTA5 != null ? cardCTA5.getMessage() : null;
                    boolValueOf = cardCTA5 != null ? Boolean.valueOf(cardCTA5.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage5, message5, boolValueOf.booleanValue());
                    break;
                case 6:
                    List<CardCTA> list6 = this.cardCTAs;
                    Intrinsics.checkNotNullExpressionValue(list6, "cardCTAs");
                    Iterator<T> it6 = list6.iterator();
                    boolean z6 = false;
                    Object obj6 = null;
                    while (true) {
                        if (it6.hasNext()) {
                            Object next6 = it6.next();
                            if (Intrinsics.areEqual(((CardCTA) next6).getValue(), "RESORT_CHECKED_OUT")) {
                                if (!z6) {
                                    z6 = true;
                                    obj6 = next6;
                                }
                            }
                        } else if (!z6) {
                        }
                        obj6 = null;
                    }
                    CardCTA cardCTA6 = (CardCTA) obj6;
                    holder.getCtaContainer().setVisibility(0);
                    holder.getCtaButton().setVisibility(0);
                    holder.getCtaButton().setText(cardCTA6 != null ? cardCTA6.getPrimaryCTATitle() : null);
                    holder.getCtaButton().setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.my_plans_ui.adapter.m
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ResortDlrDelegateAdapter.onBindViewHolder$lambda$10(this.a, item, view);
                        }
                    });
                    TextView ctaMessage6 = holder.getCtaMessage();
                    String message6 = cardCTA6 != null ? cardCTA6.getMessage() : null;
                    boolValueOf = cardCTA6 != null ? Boolean.valueOf(cardCTA6.getDisplayMessageCheckmark()) : null;
                    Intrinsics.checkNotNull(boolValueOf);
                    setCtaMessage(ctaMessage6, message6, boolValueOf.booleanValue());
                    break;
                default:
                    holder.getCtaContainer().setVisibility(8);
                    break;
            }
            return;
        }
        holder.getCtaContainer().setVisibility(8);
    }
}
