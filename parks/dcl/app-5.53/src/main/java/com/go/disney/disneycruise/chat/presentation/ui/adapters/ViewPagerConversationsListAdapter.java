package com.go.disney.disneycruise.chat.presentation.ui.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.widget.TextViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ViewPagerConversationsListAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001(BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\nJ\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010 \u001a\u00020!J\u000e\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\nJ\u0018\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "tabClickListener", "Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter$TabClickListener;", "context", "Landroid/content/Context;", "titleList", "", "", "imageReadList", "imageNotReadList", "fragmentList", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "(Landroidx/fragment/app/FragmentManager;Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter$TabClickListener;Landroid/content/Context;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "tabImageViewList", "", "Landroid/widget/ImageView;", "tabTextViewList", "Landroid/widget/TextView;", "getItem", "Landroidx/fragment/app/Fragment;", "position", "getCount", "getPageTitle", "", "getTabView", "Landroid/view/View;", "getTabContentDescription", "", "isAllRead", "", "updateTabIcon", "", "updateTabTextAppearance", "tabSelectedPosition", "addClickListenerForTab", "tabView", "TabClickListener", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nViewPagerConversationsListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewPagerConversationsListAdapter.kt\ncom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1872#2,3:107\n*S KotlinDebug\n*F\n+ 1 ViewPagerConversationsListAdapter.kt\ncom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter\n*L\n83#1:107,3\n*E\n"})
public final class ViewPagerConversationsListAdapter extends FragmentPagerAdapter {
    private final Context context;
    private final List<DclFragment> fragmentList;
    private final List<Integer> imageNotReadList;
    private final List<Integer> imageReadList;
    private final TabClickListener tabClickListener;
    private final List<ImageView> tabImageViewList;
    private final List<TextView> tabTextViewList;
    private final List<Integer> titleList;

    /* JADX INFO: compiled from: ViewPagerConversationsListAdapter.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/ui/adapters/ViewPagerConversationsListAdapter$TabClickListener;", "", "onTabClickListener", "", "position", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public interface TabClickListener {
        void onTabClickListener(int position);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewPagerConversationsListAdapter(FragmentManager fragmentManager, TabClickListener tabClickListener, Context context, List<Integer> list, List<Integer> list2, List<Integer> list3, List<? extends DclFragment> list4) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(tabClickListener, "tabClickListener");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(list, "titleList");
        Intrinsics.checkNotNullParameter(list2, "imageReadList");
        Intrinsics.checkNotNullParameter(list3, "imageNotReadList");
        Intrinsics.checkNotNullParameter(list4, "fragmentList");
        this.tabClickListener = tabClickListener;
        this.context = context;
        this.titleList = list;
        this.imageReadList = list2;
        this.imageNotReadList = list3;
        this.fragmentList = list4;
        this.tabImageViewList = new ArrayList();
        this.tabTextViewList = new ArrayList();
    }

    public Fragment getItem(int position) {
        return this.fragmentList.get(position);
    }

    public int getCount() {
        return this.fragmentList.size();
    }

    public CharSequence getPageTitle(int position) {
        return this.context.getString(this.titleList.get(position).intValue());
    }

    public final View getTabView(int position) {
        View viewInflate = LayoutInflater.from(this.context).inflate(R$layout.chat_tab_view, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        addClickListenerForTab(viewInflate, position);
        View viewFindViewById = viewInflate.findViewById(R$id.tab_textview);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById;
        textView.setText(this.context.getString(this.titleList.get(position).intValue()));
        this.tabTextViewList.add(position, textView);
        View viewFindViewById2 = viewInflate.findViewById(R$id.tab_imageview);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) viewFindViewById2;
        imageView.setImageResource(this.imageReadList.get(position).intValue());
        this.tabImageViewList.add(position, imageView);
        return viewInflate;
    }

    public final String getTabContentDescription(int position, boolean isAllRead) {
        if (position == 0) {
            if (isAllRead) {
                String string = this.context.getString(R$string.accessibility_conversations_all_read);
                Intrinsics.checkNotNull(string);
                return string;
            }
            String string2 = this.context.getString(R$string.accessibility_conversations_unread);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (position != 1) {
            return "";
        }
        if (isAllRead) {
            String string3 = this.context.getString(R$string.accessibility_notifications_all_read);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        String string4 = this.context.getString(R$string.accessibility_notifications_unread);
        Intrinsics.checkNotNull(string4);
        return string4;
    }

    public final void updateTabIcon(int position, boolean isAllRead) {
        if (this.tabImageViewList.size() > position) {
            if (isAllRead) {
                this.tabImageViewList.get(position).setImageResource(this.imageReadList.get(position).intValue());
            } else {
                this.tabImageViewList.get(position).setImageResource(this.imageNotReadList.get(position).intValue());
            }
        }
    }

    public final void updateTabTextAppearance(int tabSelectedPosition) {
        int i = 0;
        for (Object obj : this.tabTextViewList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextView textView = (TextView) obj;
            if (i == tabSelectedPosition) {
                TextViewCompat.setTextAppearance(textView, R$style.TextAvenir_B_1_N);
            } else {
                TextViewCompat.setTextAppearance(textView, R$style.TextAppearance_LuxLite_E_4_AT);
            }
            i = i2;
        }
    }

    private final void addClickListenerForTab(View tabView, final int position) {
        tabView.setOnTouchListener(new View.OnTouchListener() { // from class: com.go.disney.disneycruise.chat.presentation.ui.adapters.ViewPagerConversationsListAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return ViewPagerConversationsListAdapter.addClickListenerForTab$lambda$1(this.f$0, position, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addClickListenerForTab$lambda$1(ViewPagerConversationsListAdapter viewPagerConversationsListAdapter, int i, View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            viewPagerConversationsListAdapter.tabClickListener.onTabClickListener(i);
        }
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return true;
    }
}
