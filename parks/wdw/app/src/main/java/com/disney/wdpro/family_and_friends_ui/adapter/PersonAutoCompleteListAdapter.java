package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.model.UIManagedFriend;
import com.disney.wdpro.family_and_friends_ui.model.UIPerson;
import com.disney.wdpro.family_and_friends_ui.model.UIRegisterFriend;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.google.common.base.y;
import com.google.common.collect.q1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.picasso.Picasso;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0002;<B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\u0010\u0010$\u001a\u00020%2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020\u0019H\u0016J\b\u0010'\u001a\u00020(H\u0016J$\u0010)\u001a\u00020*2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u000e\u0010.\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010/\u001a\u00020\u001d2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u0007H\u0002J\u001a\u00103\u001a\u00020\u001d2\b\u00104\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020\u0007H\u0002J\u001a\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00102\u001a\u00020\u0007H\u0002J$\u00105\u001a\u00020\u001d2\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter;", "Landroid/widget/ListAdapter;", "Landroid/widget/Filterable;", "context", "Landroid/content/Context;", "people", "Ljava/util/ArrayList;", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "Lkotlin/collections/ArrayList;", "filter", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$FilterType;", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$FilterType;)V", "clickListener", "Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$ClickListener;", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "filteredPeople", "", "getItemViewType", "", "position", "getViewTypeCount", "isEnabled", "", "hasStableIds", "areAllItemsEnabled", "unregisterDataSetObserver", "", "observer", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "getCount", "getItem", "", "getItemId", "", "isEmpty", "getFilter", "Landroid/widget/Filter;", "getView", "Landroid/view/View;", "convertView", "parent", "Landroid/view/ViewGroup;", "setClickListener", "updateAgeText", "ageTextView", "Landroid/widget/TextView;", "person", "updateManagedText", "managedTextView", "loadAvatar", "imageView", "Landroid/widget/ImageView;", "avatarUrl", "", ComposeSessionReplayConstants.CSS.PLACEHOLDER, "ClickListener", "FilterType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPersonAutoCompleteListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonAutoCompleteListAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,201:1\n1761#2,3:202\n*S KotlinDebug\n*F\n+ 1 PersonAutoCompleteListAdapter.kt\ncom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter\n*L\n61#1:202,3\n*E\n"})
public final class PersonAutoCompleteListAdapter implements ListAdapter, Filterable {

    @Nullable
    private ClickListener clickListener;

    @NotNull
    private final Context context;

    @NotNull
    private final FilterType filter;

    @NotNull
    private List<? extends UIPerson> filteredPeople;
    private final LayoutInflater inflater;

    @NotNull
    private final ArrayList<UIPerson> people;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$ClickListener;", "", "onAutoCompletePersonClick", "", "uiPerson", "Lcom/disney/wdpro/family_and_friends_ui/model/UIPerson;", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ClickListener {
        void onAutoCompletePersonClick(@NotNull UIPerson uiPerson);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/PersonAutoCompleteListAdapter$FilterType;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST_NAME", "LAST_NAME", "EMAIL", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum FilterType {
        FIRST_NAME,
        LAST_NAME,
        EMAIL;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<FilterType> getEntries() {
            return $ENTRIES;
        }
    }

    public PersonAutoCompleteListAdapter(@NotNull Context context, @NotNull ArrayList<UIPerson> arrayList, @NotNull FilterType filterType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(arrayList, "people");
        Intrinsics.checkNotNullParameter(filterType, "filter");
        this.context = context;
        this.people = arrayList;
        this.filter = filterType;
        this.inflater = LayoutInflater.from(context);
        this.filteredPeople = CollectionsKt.toList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getView$lambda$0(PersonAutoCompleteListAdapter personAutoCompleteListAdapter, UIPerson uIPerson, View view) {
        ClickListener clickListener = personAutoCompleteListAdapter.clickListener;
        if (clickListener != null) {
            clickListener.onAutoCompletePersonClick(uIPerson);
        }
    }

    private final void loadAvatar(ImageView imageView, UIPerson person) {
        loadAvatar(imageView, person.getAvatarURL(), R.drawable.default_avatar);
    }

    private final void updateAgeText(TextView ageTextView, UIPerson person) {
        String strResolveGlueTextFromRes;
        if (!(person instanceof UIRegisterFriend)) {
            if (ageTextView != null) {
                ageTextView.setVisibility(8);
                return;
            }
            return;
        }
        int age = ((UIRegisterFriend) person).getAge();
        if (ageTextView != null) {
            if (age == 0) {
                strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_friend_item_age_infant, new String[0]);
            } else {
                strResolveGlueTextFromRes = age >= 18 ? ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_friend_item_age_18, new String[0]) : ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_friend_item_age, String.valueOf(age));
            }
            ageTextView.setText(strResolveGlueTextFromRes);
        }
        if (ageTextView != null) {
            ageTextView.setVisibility(0);
        }
    }

    private final void updateManagedText(TextView managedTextView, UIPerson person) {
        String strResolveGlueTextFromRes;
        if (!(person instanceof UIManagedFriend)) {
            if (managedTextView != null) {
                managedTextView.setVisibility(8);
                return;
            }
            return;
        }
        if (managedTextView != null) {
            UIManagedFriend uIManagedFriend = (UIManagedFriend) person;
            if (uIManagedFriend.isInvitationPending()) {
                strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_friend_item_pending_invite, new String[0]);
            } else if (uIManagedFriend.getIsManagedByMe()) {
                strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_friend_item_managed_by_me, new String[0]);
            } else {
                Context context = this.context;
                int i = R.array.fnf_friend_item_managed_by;
                String managedBy = uIManagedFriend.getManagedBy();
                if (managedBy == null) {
                    managedBy = "";
                }
                strResolveGlueTextFromRes = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(context, i, managedBy);
            }
            managedTextView.setText(strResolveGlueTextFromRes);
        }
        if (managedTextView != null) {
            managedTextView.setVisibility(0);
        }
    }

    @Override // android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        List<? extends UIPerson> list = this.filteredPeople;
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((UIPerson) it.next()).getIsLoggedUser()) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.filteredPeople.size();
    }

    @Override // android.widget.Filterable
    @NotNull
    public Filter getFilter() {
        return new Filter() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.PersonAutoCompleteListAdapter.getFilter.1

            /* JADX INFO: renamed from: com.disney.wdpro.family_and_friends_ui.adapter.PersonAutoCompleteListAdapter$getFilter$1$WhenMappings */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[FilterType.values().length];
                    try {
                        iArr[FilterType.FIRST_NAME.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[FilterType.LAST_NAME.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[FilterType.EMAIL.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Code duplicated, block: B:19:0x004d  */
            @Override // android.widget.Filter
            protected Filter.FilterResults performFiltering(CharSequence constraint) throws NoWhenBranchMatchedException {
                ArrayList arrayList = PersonAutoCompleteListAdapter.this.people;
                PersonAutoCompleteListAdapter personAutoCompleteListAdapter = PersonAutoCompleteListAdapter.this;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    UIPerson uIPerson = (UIPerson) obj;
                    int i = WhenMappings.$EnumSwitchMapping$0[personAutoCompleteListAdapter.filter.ordinal()];
                    boolean zContains = true;
                    if (i == 1) {
                        zContains = StringsKt.contains((CharSequence) uIPerson.getFirstName(), (CharSequence) String.valueOf(constraint), true);
                    } else if (i == 2) {
                        zContains = StringsKt.contains((CharSequence) uIPerson.getLastName(), (CharSequence) String.valueOf(constraint), true);
                    } else {
                        if (i != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (uIPerson instanceof UIManagedFriend) {
                            String email = ((UIManagedFriend) uIPerson).getEmail();
                            if (!(email != null ? StringsKt.contains((CharSequence) email, (CharSequence) String.valueOf(constraint), true) : false)) {
                                zContains = false;
                            }
                        } else {
                            zContains = false;
                        }
                    }
                    if (zContains) {
                        arrayList2.add(obj);
                    }
                }
                Filter.FilterResults filterResults = new Filter.FilterResults();
                filterResults.count = arrayList2.size();
                filterResults.values = arrayList2;
                return filterResults;
            }

            @Override // android.widget.Filter
            protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
                ArrayList arrayListI;
                PersonAutoCompleteListAdapter personAutoCompleteListAdapter = PersonAutoCompleteListAdapter.this;
                Object obj = results != null ? results.values : null;
                if ((obj instanceof List ? (List) obj : null) == null || results.count <= 0) {
                    arrayListI = q1.i();
                } else {
                    Object obj2 = results.values;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.disney.wdpro.family_and_friends_ui.model.UIPerson>");
                    arrayListI = q1.j((List) obj2);
                }
                Intrinsics.checkNotNull(arrayListI);
                personAutoCompleteListAdapter.filteredPeople = arrayListI;
            }
        };
    }

    @Override // android.widget.Adapter
    @NotNull
    public Object getItem(int position) {
        return this.filteredPeople.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.filteredPeople.get(position).hashCode();
    }

    @Override // android.widget.Adapter
    public int getItemViewType(int position) {
        return 0;
    }

    @Override // android.widget.Adapter
    @NotNull
    public View getView(int position, @Nullable View convertView, @Nullable ViewGroup parent) {
        if (convertView == null) {
            convertView = this.inflater.inflate(R.layout.item_friend, parent, false);
        }
        ImageView imageView = convertView != null ? (ImageView) convertView.findViewById(R.id.image_avatar) : null;
        TextView textView = convertView != null ? (TextView) convertView.findViewById(R.id.textview_fullname) : null;
        TextView textView2 = convertView != null ? (TextView) convertView.findViewById(R.id.textview_age) : null;
        TextView textView3 = convertView != null ? (TextView) convertView.findViewById(R.id.textview_description) : null;
        TextView textView4 = convertView != null ? (TextView) convertView.findViewById(R.id.play_icon) : null;
        TextView textView5 = convertView != null ? (TextView) convertView.findViewById(R.id.textview_qr_code) : null;
        if (textView5 != null) {
            textView5.setVisibility(8);
        }
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        Object item = getItem(position);
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.family_and_friends_ui.model.UIPerson");
        final UIPerson uIPerson = (UIPerson) item;
        loadAvatar(imageView, uIPerson);
        String fullName = uIPerson.getFullName();
        if (uIPerson.getIsLoggedUser()) {
            fullName = ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, R.array.fnf_fullname_with_me_label, fullName);
            if (convertView != null) {
                convertView.setClickable(false);
            }
            if (convertView != null) {
                convertView.setFocusableInTouchMode(true);
            }
        } else if (convertView != null) {
            convertView.setClickable(true);
        }
        if (textView != null) {
            textView.setText(fullName);
        }
        updateAgeText(textView2, uIPerson);
        updateManagedText(textView3, uIPerson);
        if (convertView != null) {
            convertView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.family_and_friends_ui.adapter.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PersonAutoCompleteListAdapter.getView$lambda$0(this.a, uIPerson, view);
                }
            });
        }
        Intrinsics.checkNotNull(convertView);
        return convertView;
    }

    @Override // android.widget.Adapter
    public int getViewTypeCount() {
        return 1;
    }

    @Override // android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.Adapter
    public boolean isEmpty() {
        return this.filteredPeople.isEmpty();
    }

    @Override // android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return position >= 0 && position < this.filteredPeople.size();
    }

    @Override // android.widget.Adapter
    public void registerDataSetObserver(@Nullable DataSetObserver observer) {
    }

    public final void setClickListener(@NotNull ClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.clickListener = clickListener;
    }

    @Override // android.widget.Adapter
    public void unregisterDataSetObserver(@Nullable DataSetObserver observer) {
    }

    private final void loadAvatar(ImageView imageView, String avatarUrl, int placeholder) {
        if (imageView == null || y.b(avatarUrl)) {
            return;
        }
        Picasso.get().load(avatarUrl).placeholder(placeholder).error(placeholder).fit().transform(new com.disney.wdpro.support.widget.b()).into(imageView);
    }
}
