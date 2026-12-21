package co.ujet.android.ui.adapters.viewholders;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.ContentCardButton;
import co.ujet.android.commons.extensions.ImageViewExtensionsKt;
import co.ujet.android.commons.util.AccessibilityUtil;
import co.ujet.android.modulemanager.common.ui.domain.BorderStyle;
import co.ujet.android.modulemanager.common.ui.domain.ButtonStyle;
import co.ujet.android.modulemanager.common.ui.domain.ContentCardStyle;
import co.ujet.android.modulemanager.common.ui.domain.FontStyle;
import co.ujet.android.modulemanager.common.ui.domain.ImageStyle;
import co.ujet.android.modulemanager.common.ui.domain.TextStyle;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import co.ujet.android.ui.R;
import co.ujet.android.ui.button.FancyButton;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.style.UjetViewStyler;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.StyleUtil;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ContentCardViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 02\u00020\u0001:\u0002/0B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002J\u0018\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0003J0\u0010&\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010*J\u0018\u0010+\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010,\u001a\u00020\u000fH\u0002J\u0018\u0010-\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u000fH\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000RJ\u0010\r\u001a>\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u00120\u000ej\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00110\u0010j\b\u0012\u0004\u0012\u00020\u0011`\u0012`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "contentCardStyle", "Lco/ujet/android/modulemanager/common/ui/domain/ContentCardStyle;", "ujetStyle", "Lco/ujet/android/ui/style/UjetStyle;", "adapterPosition", "", "(Landroid/view/View;Lco/ujet/android/modulemanager/common/ui/domain/ContentCardStyle;Lco/ujet/android/ui/style/UjetStyle;I)V", "buttonLayout", "Landroid/widget/LinearLayout;", "buttonMap", "Ljava/util/HashMap;", "", "Ljava/util/ArrayList;", "Lco/ujet/android/ui/button/FancyButton;", "Lkotlin/collections/ArrayList;", "Lkotlin/collections/HashMap;", "cardLayout", MessagingConstants.ContentCard.UIKeys.IMAGE, "Lcom/google/android/material/imageview/ShapeableImageView;", "isButtonContainsLink", "", "messageBody", "Landroid/widget/TextView;", "subtitle", "title", "applyButtonStyle", "", "button", MessagingConstants.ContentCard.UIKeys.STYLE, "applyCustomStyles", "context", "Landroid/content/Context;", "contentCard", "Lco/ujet/android/commons/domain/chat/ContentCard;", "bind", "accessibilityUserRole", "accessibilityLinkRole", "callback", "Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder$CardClickedCallback;", "openUrlInBrowser", "url", "updateButtonMap", "buttonIndex", "CardClickedCallback", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContentCardViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentCardViewHolder.kt\nco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1855#2,2:281\n1855#2,2:284\n1855#2,2:286\n1#3:283\n*S KotlinDebug\n*F\n+ 1 ContentCardViewHolder.kt\nco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder\n*L\n67#1:281,2\n240#1:284,2\n250#1:286,2\n*E\n"})
public final class ContentCardViewHolder extends RecyclerView.ViewHolder {
    public static final String PRIMARY_BUTTON = "primary";
    public static final String SECONDARY_BUTTON = "secondary";
    private final int adapterPosition;
    private final LinearLayout buttonLayout;
    private final HashMap<String, ArrayList<FancyButton>> buttonMap;
    private final View cardLayout;
    private final ContentCardStyle contentCardStyle;
    private final ShapeableImageView image;
    private boolean isButtonContainsLink;
    private final TextView messageBody;
    private final TextView subtitle;
    private final TextView title;
    private final UjetStyle ujetStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static LinkedHashMap<Integer, Boolean> autoReplyTriggerMap = new LinkedHashMap<>();

    /* JADX INFO: compiled from: ContentCardViewHolder.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\u000b"}, d2 = {"Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder$CardClickedCallback;", "", "onCardButtonClicked", "", "button", "Lco/ujet/android/commons/domain/chat/ContentCardButton;", "contentCard", "Lco/ujet/android/commons/domain/chat/ContentCard;", "adapterPosition", "", "onCardClicked", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface CardClickedCallback {
        void onCardButtonClicked(ContentCardButton button, ContentCard contentCard, int adapterPosition);

        void onCardClicked(ContentCard contentCard);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentCardViewHolder(View view, ContentCardStyle contentCardStyle, UjetStyle ujetStyle, int i) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        this.contentCardStyle = contentCardStyle;
        this.ujetStyle = ujetStyle;
        this.adapterPosition = i;
        View viewFindViewById = view.findViewById(R.id.card_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.card_layout)");
        this.cardLayout = viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.button_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.button_container)");
        this.buttonLayout = (LinearLayout) viewFindViewById2;
        ShapeableImageView shapeableImageViewFindViewById = view.findViewById(R.id.image);
        Intrinsics.checkNotNullExpressionValue(shapeableImageViewFindViewById, "itemView.findViewById(R.id.image)");
        this.image = shapeableImageViewFindViewById;
        View viewFindViewById3 = view.findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.title)");
        this.title = (TextView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.subtitle);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.subtitle)");
        this.subtitle = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R.id.message_body);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.message_body)");
        this.messageBody = (TextView) viewFindViewById5;
        this.buttonMap = new HashMap<>();
    }

    public final void bind(Context context, ContentCard contentCard, String accessibilityUserRole, String accessibilityLinkRole, CardClickedCallback callback) {
        String link;
        final ContentCardViewHolder contentCardViewHolder;
        final Context context2;
        final ContentCard contentCard2;
        final CardClickedCallback cardClickedCallback;
        String link2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentCard, "contentCard");
        Intrinsics.checkNotNullParameter(accessibilityUserRole, "accessibilityUserRole");
        Intrinsics.checkNotNullParameter(accessibilityLinkRole, "accessibilityLinkRole");
        this.image.setVisibility(0);
        this.title.setText(contentCard.getTitle());
        this.subtitle.setText(contentCard.getSubtitle());
        this.messageBody.setText(contentCard.getBody());
        UjetViewStyler.stylePrimaryText(this.ujetStyle, this.title);
        UjetViewStyler.stylePrimaryText(this.ujetStyle, this.subtitle);
        UjetViewStyler.stylePrimaryText(this.ujetStyle, this.messageBody);
        this.title.setTextSize(this.ujetStyle.pxToSp(20.0f));
        this.subtitle.setTextSize(this.ujetStyle.pxToSp(14.0f));
        this.messageBody.setTextSize(this.ujetStyle.pxToSp(14.0f));
        List<ContentCardButton> buttons = contentCard.getButtons();
        if (buttons != null) {
            for (final ContentCardButton contentCardButton : buttons) {
                String title = contentCardButton.getTitle();
                if (title == null || title.length() == 0) {
                    contentCardViewHolder = this;
                    context2 = context;
                    contentCard2 = contentCard;
                    cardClickedCallback = callback;
                } else {
                    FancyButton fancyButton = new FancyButton(context);
                    fancyButton.setText(contentCardButton.getTitle());
                    this.applyButtonStyle(fancyButton, contentCardButton.getStyle());
                    contentCardViewHolder = this;
                    context2 = context;
                    contentCard2 = contentCard;
                    cardClickedCallback = callback;
                    fancyButton.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ContentCardViewHolder.bind$lambda$2$lambda$1(cardClickedCallback, contentCardButton, contentCard2, contentCardViewHolder, context2, view);
                        }
                    });
                    if (autoReplyTriggerMap.containsKey(Integer.valueOf(contentCardViewHolder.adapterPosition)) && (((link2 = contentCardButton.getLink()) == null || link2.length() == 0) && Intrinsics.areEqual(contentCardButton.getAutoReply(), Boolean.TRUE))) {
                        fancyButton.setEnabled(false);
                    }
                    String link3 = contentCardButton.getLink();
                    contentCardViewHolder.isButtonContainsLink = !(link3 == null || link3.length() == 0) || contentCardViewHolder.isButtonContainsLink;
                    contentCardViewHolder.buttonLayout.addView(fancyButton);
                }
                callback = cardClickedCallback;
                contentCard = contentCard2;
                this = contentCardViewHolder;
                context = context2;
            }
        }
        final ContentCardViewHolder contentCardViewHolder2 = this;
        final Context context3 = context;
        final ContentCard contentCard3 = contentCard;
        final CardClickedCallback cardClickedCallback2 = callback;
        contentCardViewHolder2.applyCustomStyles(context3, contentCard3);
        TextView textView = contentCardViewHolder2.subtitle;
        String subtitle = contentCard3.getSubtitle();
        textView.setVisibility((subtitle == null || StringsKt.isBlank(subtitle)) ? 8 : 0);
        contentCardViewHolder2.cardLayout.setOnClickListener(new View.OnClickListener() { // from class: co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContentCardViewHolder.bind$lambda$4(this.f$0, cardClickedCallback2, contentCard3, context3, view);
            }
        });
        if (contentCardViewHolder2.isButtonContainsLink || (link = contentCard3.getLink()) == null || link.length() == 0) {
            contentCardViewHolder2.cardLayout.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder.bind.3
                @Override // android.view.View.AccessibilityDelegate
                public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(view, info);
                    AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(info);
                    accessibilityNodeInfoCompatWrap.setRoleDescription("");
                    accessibilityNodeInfoCompatWrap.removeAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_CLICK);
                    accessibilityNodeInfoCompatWrap.setClickable(false);
                }
            });
        } else {
            AccessibilityUtil.INSTANCE.changeAccessibilityClickDescription(contentCardViewHolder2.cardLayout, accessibilityLinkRole);
        }
        View view = contentCardViewHolder2.cardLayout;
        String title2 = contentCard3.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        String subtitle2 = contentCard3.getSubtitle();
        if (subtitle2 == null) {
            subtitle2 = "";
        }
        String body = contentCard3.getBody();
        view.setContentDescription(accessibilityUserRole + ". " + title2 + ". " + subtitle2 + ". " + (body != null ? body : ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$lambda$1(CardClickedCallback cardClickedCallback, ContentCardButton contentCardButton, ContentCard contentCard, ContentCardViewHolder contentCardViewHolder, Context context, View view) {
        Intrinsics.checkNotNullParameter(contentCardButton, "$contentCardButton");
        Intrinsics.checkNotNullParameter(contentCard, "$contentCard");
        Intrinsics.checkNotNullParameter(contentCardViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (cardClickedCallback != null) {
            cardClickedCallback.onCardButtonClicked(contentCardButton, contentCard, contentCardViewHolder.adapterPosition);
        }
        String link = contentCardButton.getLink();
        if (link != null) {
            contentCardViewHolder.openUrlInBrowser(context, link);
        }
        Boolean autoReply = contentCardButton.getAutoReply();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(autoReply, bool)) {
            autoReplyTriggerMap.put(Integer.valueOf(contentCardViewHolder.adapterPosition), bool);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4(ContentCardViewHolder contentCardViewHolder, CardClickedCallback cardClickedCallback, ContentCard contentCard, Context context, View view) {
        Intrinsics.checkNotNullParameter(contentCardViewHolder, "this$0");
        Intrinsics.checkNotNullParameter(contentCard, "$contentCard");
        Intrinsics.checkNotNullParameter(context, "$context");
        if (contentCardViewHolder.isButtonContainsLink) {
            return;
        }
        if (cardClickedCallback != null) {
            cardClickedCallback.onCardClicked(contentCard);
        }
        String link = contentCard.getLink();
        if (link != null) {
            contentCardViewHolder.openUrlInBrowser(context, link);
        }
    }

    private final void openUrlInBrowser(Context context, String url) {
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (ActivityNotFoundException e) {
            Logger.INSTANCE.w(e, e.getMessage(), new Object[0]);
        }
    }

    private final void applyButtonStyle(FancyButton button, String style) {
        if (Intrinsics.areEqual(style, PRIMARY_BUTTON)) {
            UjetViewStyler.stylePrimaryContentCardButton(this.ujetStyle, button);
            updateButtonMap(button, PRIMARY_BUTTON);
        } else if (Intrinsics.areEqual(style, SECONDARY_BUTTON)) {
            UjetViewStyler.styleSecondaryContentCardButton(this.ujetStyle, button);
            updateButtonMap(button, SECONDARY_BUTTON);
        }
        button.setCustomTypeFace(this.ujetStyle.getTypeFace());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        Context context = button.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "button.context");
        layoutParams.topMargin = (int) DesignUtil.dpToPx(context, 8);
        button.setLayoutParams(layoutParams);
        button.setMinimumHeight((int) this.ujetStyle.dpToPx(48.0f));
    }

    @SuppressLint({"DiscouragedApi"})
    private final void applyCustomStyles(Context context, ContentCard contentCard) {
        String strValueOf;
        String style;
        FontStyle font;
        String str;
        FontStyle font2;
        Integer num;
        FontStyle font3;
        String str2;
        FontStyle font4;
        String style2;
        FontStyle font5;
        String str3;
        FontStyle font6;
        Integer num2;
        FontStyle font7;
        String str4;
        FontStyle font8;
        String str5;
        FontStyle font9;
        String str6;
        FontStyle font10;
        Integer num3;
        FontStyle font11;
        String str7;
        FontStyle font12;
        ButtonStyle secondaryButton;
        ButtonStyle secondaryButton2;
        ButtonStyle secondaryButton3;
        ButtonStyle secondaryButton4;
        ButtonStyle primaryButton;
        ButtonStyle primaryButton2;
        ButtonStyle primaryButton3;
        ButtonStyle primaryButton4;
        TextStyle body;
        FontStyle font13;
        TextStyle body2;
        FontStyle font14;
        TextStyle body3;
        FontStyle font15;
        TextStyle body4;
        FontStyle font16;
        TextStyle subtitle;
        FontStyle font17;
        TextStyle subtitle2;
        FontStyle font18;
        TextStyle subtitle3;
        FontStyle font19;
        TextStyle subtitle4;
        FontStyle font20;
        TextStyle title;
        FontStyle font21;
        TextStyle title2;
        FontStyle font22;
        TextStyle title3;
        FontStyle font23;
        TextStyle title4;
        FontStyle font24;
        FontStyle font25;
        FontStyle font26;
        FontStyle font27;
        FontStyle font28;
        BorderStyle border;
        Integer width;
        BorderStyle border2;
        ImageStyle image;
        Integer height;
        String cornerRadius;
        ContentCardStyle contentCardStyle = this.contentCardStyle;
        float fDpToPx = DesignUtil.dpToPx(context, (contentCardStyle == null || (cornerRadius = contentCardStyle.getCornerRadius()) == null) ? 16 : Integer.parseInt(cornerRadius));
        UjetStyle ujetStyle = this.ujetStyle;
        ContentCardStyle contentCardStyle2 = this.contentCardStyle;
        int iDpToPx = (int) ujetStyle.dpToPx((contentCardStyle2 == null || (image = contentCardStyle2.getImage()) == null || (height = image.getHeight()) == null) ? 160 : height.intValue());
        StyleUtil styleUtil = StyleUtil.INSTANCE;
        styleUtil.applyCornerRadiusToImageView(this.image, fDpToPx);
        List<String> images = contentCard.getImages();
        String str8 = images != null ? images.get(0) : null;
        int identifier = str8 != null ? context.getResources().getIdentifier(str8, "drawable", context.getPackageName()) : 0;
        if (identifier != 0) {
            this.image.setImageDrawable(ContextCompat.getDrawable(context, identifier));
        } else {
            ImageViewExtensionsKt.loadRemoteImage$default(this.image, str8, 0.0f, null, new Function0<Unit>() { // from class: co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder.applyCustomStyles.2
                {
                    super(0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m263invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m263invoke() {
                    ContentCardViewHolder.this.image.setVisibility(8);
                }
            }, 6, null);
        }
        this.image.setLayoutParams(new ConstraintLayout.LayoutParams(-1, iDpToPx));
        ContentCardStyle contentCardStyle3 = this.contentCardStyle;
        int colorResIdByName = styleUtil.getColorResIdByName(context, contentCardStyle3 != null ? contentCardStyle3.getBackgroundColor() : null);
        if (colorResIdByName == 0) {
            if (this.ujetStyle.isDarkModeEnabled()) {
                colorResIdByName = R.color.ujet_content_card_background_color_dark;
            } else {
                colorResIdByName = R.color.ujet_content_card_background_color;
            }
        }
        View view = this.cardLayout;
        ContentCardStyle contentCardStyle4 = this.contentCardStyle;
        if (contentCardStyle4 == null || (strValueOf = contentCardStyle4.getCornerRadius()) == null) {
            strValueOf = String.valueOf(16);
        }
        ContentCardStyle contentCardStyle5 = this.contentCardStyle;
        styleUtil.updateBackgroundStyle(view, colorResIdByName, strValueOf, contentCardStyle5 != null ? contentCardStyle5.getBorder() : null);
        ContentCardStyle contentCardStyle6 = this.contentCardStyle;
        if (styleUtil.getColorResIdByName(context, (contentCardStyle6 == null || (border2 = contentCardStyle6.getBorder()) == null) ? null : border2.getColor()) != 0) {
            UjetStyle ujetStyle2 = this.ujetStyle;
            ContentCardStyle contentCardStyle7 = this.contentCardStyle;
            int iDpToPx2 = (int) ujetStyle2.dpToPx((contentCardStyle7 == null || (border = contentCardStyle7.getBorder()) == null || (width = border.getWidth()) == null) ? 0.0f : width.intValue());
            if (iDpToPx2 != 0) {
                styleUtil.applyCornerRadiusToImageView(this.image, fDpToPx - (iDpToPx2 / 2.0f));
            }
        }
        UjetStyle ujetStyle3 = this.ujetStyle;
        ContentCardStyle contentCardStyle8 = this.contentCardStyle;
        BorderStyle border3 = contentCardStyle8 != null ? contentCardStyle8.getBorder() : null;
        View view2 = this.cardLayout;
        List<String> images2 = contentCard.getImages();
        styleUtil.applyPaddingToCardLayout(context, fDpToPx, ujetStyle3, border3, view2, images2 == null || images2.isEmpty());
        TextView textView = this.title;
        ContentCardStyle contentCardStyle9 = this.contentCardStyle;
        String style3 = (contentCardStyle9 == null || (font28 = contentCardStyle9.getFont()) == null) ? null : font28.getStyle();
        ContentCardStyle contentCardStyle10 = this.contentCardStyle;
        String family = (contentCardStyle10 == null || (font27 = contentCardStyle10.getFont()) == null) ? null : font27.getFamily();
        ContentCardStyle contentCardStyle11 = this.contentCardStyle;
        Integer size = (contentCardStyle11 == null || (font26 = contentCardStyle11.getFont()) == null) ? null : font26.getSize();
        ContentCardStyle contentCardStyle12 = this.contentCardStyle;
        styleUtil.updateFontStyle(context, textView, style3, family, size, (contentCardStyle12 == null || (font25 = contentCardStyle12.getFont()) == null) ? null : font25.getColorReference(), this.ujetStyle);
        TextView textView2 = this.title;
        ContentCardStyle contentCardStyle13 = this.contentCardStyle;
        if (contentCardStyle13 == null || (title4 = contentCardStyle13.getTitle()) == null || (font24 = title4.getFont()) == null || (style = font24.getStyle()) == null) {
            ContentCardStyle contentCardStyle14 = this.contentCardStyle;
            style = (contentCardStyle14 == null || (font = contentCardStyle14.getFont()) == null) ? null : font.getStyle();
            if (style == null) {
                style = FontStyle.Style.BOLD.getValue();
            }
        }
        String str9 = style;
        ContentCardStyle contentCardStyle15 = this.contentCardStyle;
        if (contentCardStyle15 == null || (title3 = contentCardStyle15.getTitle()) == null || (font23 = title3.getFont()) == null || (family = font23.getFamily()) == null) {
            ContentCardStyle contentCardStyle16 = this.contentCardStyle;
            if (contentCardStyle16 == null || (font2 = contentCardStyle16.getFont()) == null) {
                str = null;
            } else {
                String family2 = font2.getFamily();
                str = family2;
            }
        } else {
            str = family2;
        }
        ContentCardStyle contentCardStyle17 = this.contentCardStyle;
        if (contentCardStyle17 == null || (title2 = contentCardStyle17.getTitle()) == null || (font22 = title2.getFont()) == null || (size = font22.getSize()) == null) {
            ContentCardStyle contentCardStyle18 = this.contentCardStyle;
            if (contentCardStyle18 == null || (font3 = contentCardStyle18.getFont()) == null) {
                num = null;
            } else {
                Integer size2 = font3.getSize();
                num = size2;
            }
        } else {
            num = size2;
        }
        ContentCardStyle contentCardStyle19 = this.contentCardStyle;
        if (contentCardStyle19 == null || (title = contentCardStyle19.getTitle()) == null || (font21 = title.getFont()) == null || (colorReference = font21.getColorReference()) == null) {
            ContentCardStyle contentCardStyle20 = this.contentCardStyle;
            if (contentCardStyle20 == null || (font4 = contentCardStyle20.getFont()) == null) {
                str2 = null;
            } else {
                String colorReference = font4.getColorReference();
                str2 = colorReference;
            }
        } else {
            str2 = colorReference;
        }
        styleUtil.updateFontStyle(context, textView2, str9, str, num, str2, this.ujetStyle);
        TextView textView3 = this.subtitle;
        ContentCardStyle contentCardStyle21 = this.contentCardStyle;
        if (contentCardStyle21 == null || (subtitle4 = contentCardStyle21.getSubtitle()) == null || (font20 = subtitle4.getFont()) == null || (style2 = font20.getStyle()) == null) {
            ContentCardStyle contentCardStyle22 = this.contentCardStyle;
            style2 = (contentCardStyle22 == null || (font5 = contentCardStyle22.getFont()) == null) ? null : font5.getStyle();
            if (style2 == null) {
                style2 = FontStyle.Style.BOLD.getValue();
            }
        }
        String str10 = style2;
        ContentCardStyle contentCardStyle23 = this.contentCardStyle;
        if (contentCardStyle23 == null || (subtitle3 = contentCardStyle23.getSubtitle()) == null || (font19 = subtitle3.getFont()) == null || (family = font19.getFamily()) == null) {
            ContentCardStyle contentCardStyle24 = this.contentCardStyle;
            if (contentCardStyle24 == null || (font6 = contentCardStyle24.getFont()) == null) {
                str3 = null;
            } else {
                String family3 = font6.getFamily();
                str3 = family3;
            }
        } else {
            str3 = family3;
        }
        ContentCardStyle contentCardStyle25 = this.contentCardStyle;
        if (contentCardStyle25 == null || (subtitle2 = contentCardStyle25.getSubtitle()) == null || (font18 = subtitle2.getFont()) == null || (size = font18.getSize()) == null) {
            ContentCardStyle contentCardStyle26 = this.contentCardStyle;
            if (contentCardStyle26 == null || (font7 = contentCardStyle26.getFont()) == null) {
                num2 = null;
            } else {
                Integer size3 = font7.getSize();
                num2 = size3;
            }
        } else {
            num2 = size3;
        }
        ContentCardStyle contentCardStyle27 = this.contentCardStyle;
        if (contentCardStyle27 == null || (subtitle = contentCardStyle27.getSubtitle()) == null || (font17 = subtitle.getFont()) == null || (colorReference = font17.getColorReference()) == null) {
            ContentCardStyle contentCardStyle28 = this.contentCardStyle;
            if (contentCardStyle28 == null || (font8 = contentCardStyle28.getFont()) == null) {
                str4 = null;
            } else {
                String colorReference2 = font8.getColorReference();
                str4 = colorReference2;
            }
        } else {
            str4 = colorReference2;
        }
        styleUtil.updateFontStyle(context, textView3, str10, str3, num2, str4, this.ujetStyle);
        TextView textView4 = this.messageBody;
        ContentCardStyle contentCardStyle29 = this.contentCardStyle;
        if (contentCardStyle29 == null || (body4 = contentCardStyle29.getBody()) == null || (font16 = body4.getFont()) == null || (style = font16.getStyle()) == null) {
            ContentCardStyle contentCardStyle30 = this.contentCardStyle;
            if (contentCardStyle30 == null || (font9 = contentCardStyle30.getFont()) == null) {
                str5 = null;
            } else {
                String style4 = font9.getStyle();
                str5 = style4;
            }
        } else {
            str5 = style4;
        }
        ContentCardStyle contentCardStyle31 = this.contentCardStyle;
        if (contentCardStyle31 == null || (body3 = contentCardStyle31.getBody()) == null || (font15 = body3.getFont()) == null || (family = font15.getFamily()) == null) {
            ContentCardStyle contentCardStyle32 = this.contentCardStyle;
            if (contentCardStyle32 == null || (font10 = contentCardStyle32.getFont()) == null) {
                str6 = null;
            } else {
                String family4 = font10.getFamily();
                str6 = family4;
            }
        } else {
            str6 = family4;
        }
        ContentCardStyle contentCardStyle33 = this.contentCardStyle;
        if (contentCardStyle33 == null || (body2 = contentCardStyle33.getBody()) == null || (font14 = body2.getFont()) == null || (size = font14.getSize()) == null) {
            ContentCardStyle contentCardStyle34 = this.contentCardStyle;
            if (contentCardStyle34 == null || (font11 = contentCardStyle34.getFont()) == null) {
                num3 = null;
            } else {
                Integer size4 = font11.getSize();
                num3 = size4;
            }
        } else {
            num3 = size4;
        }
        ContentCardStyle contentCardStyle35 = this.contentCardStyle;
        if (contentCardStyle35 == null || (body = contentCardStyle35.getBody()) == null || (font13 = body.getFont()) == null || (colorReference = font13.getColorReference()) == null) {
            ContentCardStyle contentCardStyle36 = this.contentCardStyle;
            if (contentCardStyle36 == null || (font12 = contentCardStyle36.getFont()) == null) {
                str7 = null;
            } else {
                String colorReference3 = font12.getColorReference();
                str7 = colorReference3;
            }
        } else {
            str7 = colorReference3;
        }
        styleUtil.updateFontStyle(context, textView4, str5, str6, num3, str7, this.ujetStyle);
        ArrayList<FancyButton> arrayList = this.buttonMap.get(PRIMARY_BUTTON);
        if (arrayList != null) {
            for (FancyButton fancyButton : arrayList) {
                StyleUtil styleUtil2 = StyleUtil.INSTANCE;
                ContentCardStyle contentCardStyle37 = this.contentCardStyle;
                styleUtil2.updateFontStyle(context, fancyButton, (contentCardStyle37 == null || (primaryButton4 = contentCardStyle37.getPrimaryButton()) == null) ? null : primaryButton4.getFont(), this.ujetStyle);
                ContentCardStyle contentCardStyle38 = this.contentCardStyle;
                String backgroundColor = (contentCardStyle38 == null || (primaryButton3 = contentCardStyle38.getPrimaryButton()) == null) ? null : primaryButton3.getBackgroundColor();
                ContentCardStyle contentCardStyle39 = this.contentCardStyle;
                String cornerRadius2 = (contentCardStyle39 == null || (primaryButton2 = contentCardStyle39.getPrimaryButton()) == null) ? null : primaryButton2.getCornerRadius();
                ContentCardStyle contentCardStyle40 = this.contentCardStyle;
                styleUtil2.updateBackgroundStyle(fancyButton, backgroundColor, cornerRadius2, (contentCardStyle40 == null || (primaryButton = contentCardStyle40.getPrimaryButton()) == null) ? null : primaryButton.getBorder());
            }
        }
        ArrayList<FancyButton> arrayList2 = this.buttonMap.get(SECONDARY_BUTTON);
        if (arrayList2 != null) {
            for (FancyButton fancyButton2 : arrayList2) {
                StyleUtil styleUtil3 = StyleUtil.INSTANCE;
                ContentCardStyle contentCardStyle41 = this.contentCardStyle;
                styleUtil3.updateFontStyle(context, fancyButton2, (contentCardStyle41 == null || (secondaryButton4 = contentCardStyle41.getSecondaryButton()) == null) ? null : secondaryButton4.getFont(), this.ujetStyle);
                ContentCardStyle contentCardStyle42 = this.contentCardStyle;
                String backgroundColor2 = (contentCardStyle42 == null || (secondaryButton3 = contentCardStyle42.getSecondaryButton()) == null) ? null : secondaryButton3.getBackgroundColor();
                ContentCardStyle contentCardStyle43 = this.contentCardStyle;
                String cornerRadius3 = (contentCardStyle43 == null || (secondaryButton2 = contentCardStyle43.getSecondaryButton()) == null) ? null : secondaryButton2.getCornerRadius();
                ContentCardStyle contentCardStyle44 = this.contentCardStyle;
                styleUtil3.updateBackgroundStyle(fancyButton2, backgroundColor2, cornerRadius3, (contentCardStyle44 == null || (secondaryButton = contentCardStyle44.getSecondaryButton()) == null) ? null : secondaryButton.getBorder());
            }
        }
    }

    private final void updateButtonMap(FancyButton button, String buttonIndex) {
        if (this.buttonMap.get(buttonIndex) == null) {
            this.buttonMap.put(buttonIndex, CollectionsKt.arrayListOf(new FancyButton[]{button}));
            return;
        }
        ArrayList<FancyButton> arrayList = this.buttonMap.get(buttonIndex);
        if (arrayList != null) {
            arrayList.add(button);
        }
    }

    /* JADX INFO: compiled from: ContentCardViewHolder.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R6\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lco/ujet/android/ui/adapters/viewholders/ContentCardViewHolder$Companion;", "", "()V", "PRIMARY_BUTTON", "", "SECONDARY_BUTTON", "autoReplyTriggerMap", "Ljava/util/LinkedHashMap;", "", "", "Lkotlin/collections/LinkedHashMap;", "getAutoReplyTriggerMap", "()Ljava/util/LinkedHashMap;", "setAutoReplyTriggerMap", "(Ljava/util/LinkedHashMap;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LinkedHashMap<Integer, Boolean> getAutoReplyTriggerMap() {
            return ContentCardViewHolder.autoReplyTriggerMap;
        }

        public final void setAutoReplyTriggerMap(LinkedHashMap<Integer, Boolean> linkedHashMap) {
            Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
            ContentCardViewHolder.autoReplyTriggerMap = linkedHashMap;
        }
    }
}
