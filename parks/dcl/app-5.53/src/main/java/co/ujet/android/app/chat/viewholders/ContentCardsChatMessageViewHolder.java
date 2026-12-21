package co.ujet.android.app.chat.viewholders;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import co.ujet.android.app.chat.ChatAdapter;
import co.ujet.android.app.chat.ChatAdapterInteractor;
import co.ujet.android.commons.domain.chat.ContentCard;
import co.ujet.android.commons.domain.chat.ContentCardButton;
import co.ujet.android.commons.domain.chat.message.ContentCardChatMessage;
import co.ujet.android.modulemanager.common.ui.UjetStylesOptions;
import co.ujet.android.modulemanager.common.ui.domain.ChatStyles;
import co.ujet.android.modulemanager.common.ui.domain.ContentCardStyle;
import co.ujet.android.ui.R;
import co.ujet.android.ui.adapters.ContentCardsAdapter;
import co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder;
import co.ujet.android.ui.style.UjetStyle;
import co.ujet.android.ui.util.DesignUtil;
import co.ujet.android.ui.util.viewpager.DynamicHeightPageTransformer;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/chat/viewholders/ContentCardsChatMessageViewHolder;", "Lco/ujet/android/app/chat/viewholders/BaseChatMessageViewHolder;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ContentCardsChatMessageViewHolder extends BaseChatMessageViewHolder {
    public final UjetStyle d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContentCardsChatMessageViewHolder(ChatAdapterInteractor chatAdapterInteractor, ViewGroup viewGroup, FragmentActivity fragmentActivity, UjetStyle ujetStyle) {
        super(chatAdapterInteractor, BaseChatMessageViewHolder.Companion.a((Context) fragmentActivity, viewGroup, R.layout.chat_content_cards_container_layout));
        Intrinsics.checkNotNullParameter(chatAdapterInteractor, "adapter");
        Intrinsics.checkNotNullParameter(viewGroup, "parent");
        Intrinsics.checkNotNullParameter(fragmentActivity, "context");
        Intrinsics.checkNotNullParameter(ujetStyle, "ujetStyle");
        this.d = ujetStyle;
    }

    public final void a(ContentCardChatMessage contentCardChatMessage) {
        ChatStyles chatStyles;
        Intrinsics.checkNotNullParameter(contentCardChatMessage, "message");
        final ViewPager2 viewPager2FindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R.id.view_pager);
        final Context context = viewPager2FindViewById.getContext();
        List<ContentCard> contentCards = contentCardChatMessage.getContentCards();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        int iDpToPx = (int) DesignUtil.dpToPx(context, 48);
        int iDpToPx2 = (int) DesignUtil.dpToPx(context, 16);
        UjetStylesOptions ujetStylesOptions = this.b.v;
        ContentCardStyle contentCard = (ujetStylesOptions == null || (chatStyles = ujetStylesOptions.getChatStyles()) == null) ? null : chatStyles.getContentCard();
        viewPager2FindViewById.setOffscreenPageLimit(contentCards.size());
        UjetStyle ujetStyle = this.d;
        int adapterPosition = getAdapterPosition();
        String string = context.getString(co.ujet.android.R.string.ujet_chat_content_card_accessibility);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(co.uje…ntent_card_accessibility)");
        String string2 = context.getString(co.ujet.android.R.string.ujet_chat_content_card_link_accessibility);
        Intrinsics.checkNotNullExpressionValue(string2, "context.getString(co.uje…_card_link_accessibility)");
        viewPager2FindViewById.setAdapter(new ContentCardsAdapter(contentCards, ujetStyle, contentCard, adapterPosition, string, string2, new ContentCardViewHolder.CardClickedCallback() { // from class: co.ujet.android.app.chat.viewholders.ContentCardsChatMessageViewHolder$bind$1
            @Override // co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder.CardClickedCallback
            public final void onCardButtonClicked(ContentCardButton contentCardButton, ContentCard contentCard2, int i) {
                Intrinsics.checkNotNullParameter(contentCardButton, "button");
                Intrinsics.checkNotNullParameter(contentCard2, "contentCard");
                ChatAdapter.ChatItemClickListener e = this.a.a.getE();
                if (e != null) {
                    e.a(contentCardButton, contentCard2, i);
                }
            }

            @Override // co.ujet.android.ui.adapters.viewholders.ContentCardViewHolder.CardClickedCallback
            public final void onCardClicked(ContentCard contentCard2) {
                Intrinsics.checkNotNullParameter(contentCard2, "contentCard");
                ChatAdapter.ChatItemClickListener e = this.a.a.getE();
                if (e != null) {
                    e.a(contentCard2);
                }
            }
        }));
        viewPager2FindViewById.setPaddingRelative(iDpToPx, 0, iDpToPx, 0);
        View childAt = viewPager2FindViewById.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            childAt.setOverScrollMode(2);
        }
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer(iDpToPx2));
        Intrinsics.checkNotNullExpressionValue(viewPager2FindViewById, "viewPager");
        compositePageTransformer.addTransformer(new DynamicHeightPageTransformer(viewPager2FindViewById));
        compositePageTransformer.addTransformer(new ViewPager2.PageTransformer() { // from class: co.ujet.android.app.chat.viewholders.ContentCardsChatMessageViewHolder$$ExternalSyntheticLambda0
            public final void transformPage(View view, float f) {
                ContentCardsChatMessageViewHolder.a(viewPager2FindViewById, context, view, f);
            }
        });
        viewPager2FindViewById.setPageTransformer(compositePageTransformer);
    }

    public static final void a(ViewPager2 viewPager2, Context context, View view, float f) {
        int i;
        Intrinsics.checkNotNullParameter(view, "page");
        if (viewPager2.getCurrentItem() == 0) {
            int layoutDirection = view.getParent().getLayoutDirection();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            int iDpToPx = (int) DesignUtil.dpToPx(context, 48);
            if (layoutDirection == 0) {
                viewPager2.setScrollX(iDpToPx);
                return;
            }
            i = -iDpToPx;
        } else {
            i = 0;
        }
        viewPager2.setScrollX(i);
    }
}
