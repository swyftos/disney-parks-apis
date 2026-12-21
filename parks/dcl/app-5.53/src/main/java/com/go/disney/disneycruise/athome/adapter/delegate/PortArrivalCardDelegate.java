package com.go.disney.disneycruise.athome.adapter.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.reservation.Content;
import com.go.disney.disneycruise.athome.model.reservation.ContentCardDetail;
import com.go.disney.disneycruise.common.adapter.listeners.DelegateClickEventListener;
import com.go.disney.disneycruise.common.model.AssemblyButtonModel;
import com.go.disney.disneycruise.common.model.ContentModel;
import com.go.disney.disneycruise.common.model.MediaModel;
import com.go.disney.disneycruise.common.model.TextItemModel;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.RequestCreator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PortArrivalCardDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001e\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/athome/model/reservation/Content;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "shipName", "", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;Ljava/lang/String;)V", "getListener", "()Lcom/go/disney/disneycruise/common/adapter/listeners/DelegateClickEventListener;", "getShipName", "()Ljava/lang/String;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "portArrivalModel", "ViewHolder", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class PortArrivalCardDelegate implements Delegate<ViewHolder, Content> {
    private static final String PORT_ARRIVAL_BUTTON_KEY = "getPassesButton";
    private final DelegateClickEventListener listener;
    private final String shipName;
    public static final int $stable = 8;

    public PortArrivalCardDelegate(DelegateClickEventListener delegateClickEventListener, String str) {
        Intrinsics.checkNotNullParameter(delegateClickEventListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Intrinsics.checkNotNullParameter(str, "shipName");
        this.listener = delegateClickEventListener;
        this.shipName = str;
    }

    public final DelegateClickEventListener getListener() {
        return this.listener;
    }

    public final String getShipName() {
        return this.shipName;
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.primary_port_arrival_card, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(this, viewInflate);
    }

    @Override // com.go.disney.disneycruise.widget.adapter.Delegate
    public void onBindViewHolder(ViewHolder holder, Content portArrivalModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(portArrivalModel);
    }

    /* JADX INFO: compiled from: PortArrivalCardDelegate.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\r\u001a\n \b*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0018\u0010\u000e\u001a\n \b*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "<init>", "(Lcom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate;Landroid/view/View;)V", "image", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "Landroid/widget/ImageView;", "title", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "description", "button", "Landroid/widget/Button;", "Landroid/widget/Button;", "bind", "", "portArrivalModel", "Lcom/go/disney/disneycruise/athome/model/reservation/Content;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @SourceDebugExtension({"SMAP\nPortArrivalCardDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PortArrivalCardDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate$ViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1611#2,9:80\n1863#2:89\n1864#2:91\n1620#2:92\n1611#2,9:93\n1863#2:102\n1864#2:104\n1620#2:105\n1#3:90\n1#3:103\n*S KotlinDebug\n*F\n+ 1 PortArrivalCardDelegate.kt\ncom/go/disney/disneycruise/athome/adapter/delegate/PortArrivalCardDelegate$ViewHolder\n*L\n59#1:80,9\n59#1:89\n59#1:91\n59#1:92\n60#1:93,9\n60#1:102\n60#1:104\n60#1:105\n59#1:90\n60#1:103\n*E\n"})
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final Button button;
        private final TextView description;
        private final ImageView image;
        final /* synthetic */ PortArrivalCardDelegate this$0;
        private final TextView title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PortArrivalCardDelegate portArrivalCardDelegate, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = portArrivalCardDelegate;
            this.image = (ImageView) view.findViewById(R.id.port_arrival_image);
            this.title = (TextView) view.findViewById(R.id.port_arrival_title);
            this.description = (TextView) view.findViewById(R.id.port_arrival_description);
            this.button = (Button) view.findViewById(R.id.port_arrival_button);
        }

        /* JADX WARN: Code duplicated, block: B:50:0x00eb  */
        public final void bind(Content portArrivalModel) {
            String strJoinToString$default;
            ContentCardDetail dashboardCard;
            Map<String, AssemblyButtonModel> buttons;
            final AssemblyButtonModel assemblyButtonModel;
            ContentCardDetail dashboardCard2;
            ContentModel contentAccessibility;
            List<TextItemModel> descriptions;
            ContentCardDetail dashboardCard3;
            ContentModel content;
            List<TextItemModel> descriptions2;
            ContentCardDetail dashboardCard4;
            ContentModel contentAccessibility2;
            ContentCardDetail dashboardCard5;
            ContentModel content2;
            ContentCardDetail dashboardCard6;
            MediaModel image;
            ContentCardDetail dashboardCard7;
            MediaModel image2;
            ImageView imageView = this.image;
            PortArrivalCardDelegate portArrivalCardDelegate = this.this$0;
            String title = null;
            RequestCreator requestCreatorLoad = Picasso.get().load((portArrivalModel == null || (dashboardCard7 = portArrivalModel.getDashboardCard()) == null || (image2 = dashboardCard7.getImage()) == null) ? null : image2.getUrl());
            String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(portArrivalCardDelegate.getShipName(), " ", (String) null, 2, (Object) null);
            Locale locale = Locale.ROOT;
            String lowerCase = strSubstringAfterLast$default.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            RequestCreator requestCreatorPlaceholder = requestCreatorLoad.placeholder(ShipImageUtils.resolveShipPlaceholderImage(lowerCase));
            String lowerCase2 = StringsKt.substringAfterLast$default(portArrivalCardDelegate.getShipName(), " ", (String) null, 2, (Object) null).toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            requestCreatorPlaceholder.error(ShipImageUtils.resolveShipPlaceholderImage(lowerCase2)).into(this.image);
            imageView.setContentDescription((portArrivalModel == null || (dashboardCard6 = portArrivalModel.getDashboardCard()) == null || (image = dashboardCard6.getImage()) == null) ? null : image.getAlt());
            TextView textView = this.title;
            textView.setText((portArrivalModel == null || (dashboardCard5 = portArrivalModel.getDashboardCard()) == null || (content2 = dashboardCard5.getContent()) == null) ? null : content2.getTitle());
            if (portArrivalModel != null && (dashboardCard4 = portArrivalModel.getDashboardCard()) != null && (contentAccessibility2 = dashboardCard4.getContentAccessibility()) != null) {
                title = contentAccessibility2.getTitle();
            }
            textView.setContentDescription(title);
            TextView textView2 = this.description;
            String str = "";
            if (portArrivalModel == null || (dashboardCard3 = portArrivalModel.getDashboardCard()) == null || (content = dashboardCard3.getContent()) == null || (descriptions2 = content.getDescriptions()) == null) {
                strJoinToString$default = "";
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = descriptions2.iterator();
                while (it.hasNext()) {
                    String text = ((TextItemModel) it.next()).getText();
                    if (text != null) {
                        arrayList.add(text);
                    }
                }
                strJoinToString$default = CollectionsKt.joinToString$default(arrayList, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (strJoinToString$default == null) {
                    strJoinToString$default = "";
                }
            }
            textView2.setText(strJoinToString$default);
            if (portArrivalModel != null && (dashboardCard2 = portArrivalModel.getDashboardCard()) != null && (contentAccessibility = dashboardCard2.getContentAccessibility()) != null && (descriptions = contentAccessibility.getDescriptions()) != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it2 = descriptions.iterator();
                while (it2.hasNext()) {
                    String text2 = ((TextItemModel) it2.next()).getText();
                    if (text2 != null) {
                        arrayList2.add(text2);
                    }
                }
                String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList2, " ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                if (strJoinToString$default2 != null) {
                    str = strJoinToString$default2;
                }
            }
            textView2.setContentDescription(str);
            Button button = this.button;
            final PortArrivalCardDelegate portArrivalCardDelegate2 = this.this$0;
            if (portArrivalModel == null || (dashboardCard = portArrivalModel.getDashboardCard()) == null || (buttons = dashboardCard.getButtons()) == null || (assemblyButtonModel = buttons.get(PortArrivalCardDelegate.PORT_ARRIVAL_BUTTON_KEY)) == null) {
                return;
            }
            button.setText(assemblyButtonModel.getLabel());
            button.setContentDescription(assemblyButtonModel.getAlt());
            button.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.athome.adapter.delegate.PortArrivalCardDelegate$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortArrivalCardDelegate.ViewHolder.bind$lambda$7$lambda$6$lambda$5(portArrivalCardDelegate2, assemblyButtonModel, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$7$lambda$6$lambda$5(PortArrivalCardDelegate portArrivalCardDelegate, AssemblyButtonModel assemblyButtonModel, View view) {
            portArrivalCardDelegate.getListener().onClickEvent(1130, assemblyButtonModel.getAction());
        }
    }
}
