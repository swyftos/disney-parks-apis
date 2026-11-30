package com.disney.wdpro.family_and_friends_ui.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.family_and_friends_ui.R;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonAdapter.RadioButtonViewType;
import com.disney.wdpro.family_and_friends_ui.adapter.RadioButtonHolder;
import com.disney.wdpro.family_and_friends_ui.ui.view.AlertDialogFragment;
import com.disney.wdpro.family_and_friends_ui.ui.view.FadeRecyclerViewType;
import com.disney.wdpro.family_and_friends_ui.util.ProfileGlueTextUtilsKt;
import com.disney.wdpro.family_and_friends_ui.util.RecyclerViewConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0002\u001b\u001cB!\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonHolder;", "VH", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "optionSelectedListener", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonHolder;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "getOptionSelectedListener", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "OptionSelectedListener", "RadioButtonViewType", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class RadioButtonAdapter<VH extends RadioButtonHolder<T>, T extends RadioButtonViewType> implements com.disney.wdpro.commons.adapter.c<VH, T> {

    @Nullable
    private final Context context;

    @Nullable
    private final OptionSelectedListener<T> optionSelectedListener;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0001\tJ\u001d\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u0010\b¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener;", "T", "", "onCheckedOptionSelected", "", "item", "selectedOption", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "(Ljava/lang/Object;Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "SelectedOption", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface OptionSelectedListener<T> {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "", "<init>", "(Ljava/lang/String;I)V", "FIRST_OPTION", "SECOND_OPTION", "THIRD_OPTION", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum SelectedOption {
            FIRST_OPTION,
            SECOND_OPTION,
            THIRD_OPTION;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<SelectedOption> getEntries() {
                return $ENTRIES;
            }
        }

        void onCheckedOptionSelected(T item, @NotNull SelectedOption selectedOption);
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OptionSelectedListener.SelectedOption.values().length];
            try {
                iArr[OptionSelectedListener.SelectedOption.SECOND_OPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OptionSelectedListener.SelectedOption.THIRD_OPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public RadioButtonAdapter(@Nullable Context context, @Nullable OptionSelectedListener<T> optionSelectedListener) {
        this.context = context;
        this.optionSelectedListener = optionSelectedListener;
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final OptionSelectedListener<T> getOptionSelectedListener() {
        return this.optionSelectedListener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // 
    @NotNull
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return (VH) new RadioButtonHolder(parent, R.layout.item_two_options_generic, this.optionSelectedListener);
    }

    @Override // 
    public void onBindViewHolder(@NotNull VH holder, @NotNull T item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        new com.disney.wdpro.support.accessibility.d(holder.getOptionsTitle().getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getTitle(), new String[0]));
        holder.setItem(item);
        holder.getOptionsTitle().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getTitle(), new String[0]));
        holder.getOptionsTitle().setContentDescription(new com.disney.wdpro.support.accessibility.d(holder.getOptionsTitle().getContext()).f(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getTitle(), new String[0])).toString());
        if (item.getDescriptionText() != -1) {
            holder.getDescriptionText().setVisibility(0);
            holder.getDescriptionText().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getDescriptionText(), new String[0]));
        } else {
            holder.getDescriptionText().setVisibility(8);
        }
        holder.getRadioButtonFirstOption().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getFirstOptionText(), new String[0]));
        if (item.getFirstEndContentDescription() != -1) {
            holder.getRadioButtonFirstOption().appendContentDescriptionAtTheEnd(item.getIsFriendsAvailable() ? "" : holder.getRadioButtonFirstOption().getText().toString());
        }
        holder.getRadioButtonSecondOption().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getSecondOptionText(), new String[0]));
        if (item.getThirdOptionText() != -1) {
            holder.getRadioButtonThirdOption().setText(ProfileGlueTextUtilsKt.resolveGlueTextFromRes(this.context, item.getThirdOptionText(), new String[0]));
            holder.getRadioButtonThirdOption().setVisibility(0);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[item.getSelectedOption().ordinal()];
        if (i == 1) {
            holder.getRadioButtonSecondOption().setChecked(true);
        } else if (i != 2) {
            holder.getRadioButtonFirstOption().setChecked(true);
        } else {
            holder.getRadioButtonThirdOption().setChecked(true);
        }
        holder.changeFade(item.getFade());
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 !2\u00020\u0001:\u0001!B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB9\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$RadioButtonViewType;", "Lcom/disney/wdpro/family_and_friends_ui/ui/view/FadeRecyclerViewType;", AlertDialogFragment.TITLE, "", "descriptionText", "firstOptionText", "firstEndContentDescription", "secondOptionText", "<init>", "(IIIII)V", "thirdOptionText", "(IIIIII)V", "getTitle", "()I", "getDescriptionText", "getFirstOptionText", "getFirstEndContentDescription", "setFirstEndContentDescription", "(I)V", "getSecondOptionText", "getThirdOptionText", "setThirdOptionText", "isFriendsAvailable", "", "()Z", "setFriendsAvailable", "(Z)V", "selectedOption", "Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "getSelectedOption", "()Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;", "setSelectedOption", "(Lcom/disney/wdpro/family_and_friends_ui/adapter/RadioButtonAdapter$OptionSelectedListener$SelectedOption;)V", "Companion", "family-and-friends-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static class RadioButtonViewType extends FadeRecyclerViewType {
        public static final int NO_RESOURCE = -1;
        private final int descriptionText;
        private int firstEndContentDescription;
        private final int firstOptionText;
        private boolean isFriendsAvailable;
        private final int secondOptionText;

        @NotNull
        private OptionSelectedListener.SelectedOption selectedOption;
        private int thirdOptionText;
        private final int title;

        public RadioButtonViewType(int i, int i2, int i3, int i4, int i5) {
            super(RecyclerViewConstants.SELECT_OPTIONS_TYPE);
            this.title = i;
            this.descriptionText = i2;
            this.firstOptionText = i3;
            this.firstEndContentDescription = i4;
            this.secondOptionText = i5;
            this.thirdOptionText = -1;
            this.selectedOption = OptionSelectedListener.SelectedOption.FIRST_OPTION;
        }

        public final int getDescriptionText() {
            return this.descriptionText;
        }

        public final int getFirstEndContentDescription() {
            return this.firstEndContentDescription;
        }

        public final int getFirstOptionText() {
            return this.firstOptionText;
        }

        public final int getSecondOptionText() {
            return this.secondOptionText;
        }

        @NotNull
        public final OptionSelectedListener.SelectedOption getSelectedOption() {
            return this.selectedOption;
        }

        public final int getThirdOptionText() {
            return this.thirdOptionText;
        }

        public final int getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: isFriendsAvailable, reason: from getter */
        public final boolean getIsFriendsAvailable() {
            return this.isFriendsAvailable;
        }

        public final void setFirstEndContentDescription(int i) {
            this.firstEndContentDescription = i;
        }

        public final void setFriendsAvailable(boolean z) {
            this.isFriendsAvailable = z;
        }

        public final void setSelectedOption(@NotNull OptionSelectedListener.SelectedOption selectedOption) {
            Intrinsics.checkNotNullParameter(selectedOption, "<set-?>");
            this.selectedOption = selectedOption;
        }

        public final void setThirdOptionText(int i) {
            this.thirdOptionText = i;
        }

        public RadioButtonViewType(int i, int i2, int i3, int i4, int i5, int i6) {
            this(i, i2, i3, i4, i5);
            this.thirdOptionText = i6;
        }
    }
}
