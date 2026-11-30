package com.disney.wdpro.park.adapters;

import android.content.Context;
import android.graphics.Color;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.utils.a0;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.ManualLinkTabModule;
import com.disney.wdpro.park.linking.b0;
import com.disney.wdpro.park.s6;
import com.disney.wdpro.park.u6;
import com.disney.wdpro.park.v6;
import com.disney.wdpro.park.x6;
import com.disney.wdpro.park.z6;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.util.f0;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.support.views.HyperionButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001*BU\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012<\u0010\u0010\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010!J#\u0010$\u001a\u00020\u000f2\n\u0010\"\u001a\u00060\u0002R\u00020\u00002\u0006\u0010#\u001a\u00020\u001cH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010&R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'RJ\u0010\u0010\u001a8\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\r0\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010(R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010)¨\u0006+"}, d2 = {"Lcom/disney/wdpro/park/adapters/e;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/park/adapters/e$a;", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule;", "manualEntryModule", "Lcom/disney/wdpro/commons/utils/l;", "glueTextUtil", "Lkotlin/Function2;", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "Lkotlin/ParameterName;", "name", "manualEntry", "", "", "strings", "", "onClickListener", "<init>", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule;Lcom/disney/wdpro/commons/utils/l;Lkotlin/jvm/functions/Function2;)V", "", "f0", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/park/linking/b0$a;", "errorMessage", "i0", "(Lcom/disney/wdpro/park/linking/b0$a;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "h0", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/park/adapters/e$a;", "getItemCount", "()I", "holder", "position", "g0", "(Lcom/disney/wdpro/park/adapters/e$a;I)V", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule;", "Lcom/disney/wdpro/commons/utils/l;", "Lkotlin/jvm/functions/Function2;", "Lcom/disney/wdpro/park/linking/b0$a;", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nManualEntryAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualEntryAdapter.kt\ncom/disney/wdpro/park/adapters/ManualEntryAdapter\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,221:1\n1179#2,2:222\n*S KotlinDebug\n*F\n+ 1 ManualEntryAdapter.kt\ncom/disney/wdpro/park/adapters/ManualEntryAdapter\n*L\n217#1:222,2\n*E\n"})
public final class e extends RecyclerView.h<a> {
    public static final int $stable = 8;

    @Nullable
    private b0.LinkError errorMessage;

    @NotNull
    private final l glueTextUtil;

    @NotNull
    private final ManualLinkTabModule manualEntryModule;

    @NotNull
    private final Function2<ManualLinkTabModule.ManualEntry, List<String>, Unit> onClickListener;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0019\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0010R\u0014\u0010\u001e\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/park/adapters/e$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/park/adapters/e;Landroid/view/View;)V", "Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;", "manualEntry", "", "g", "(Lcom/disney/wdpro/facility/model/ManualLinkTabModule$ManualEntry;)V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mediaItemInfo", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/widget/TextView;", "manualEntryIcon", "Landroid/widget/TextView;", "manualEntryTitle", "Landroidx/recyclerview/widget/RecyclerView;", "mediaItemsList", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "confirmationNumberInput", "Lcom/disney/wdpro/support/input/FloatLabelTextField;", "linkMainEntrance", "nameInput", "Lcom/disney/wdpro/support/views/HyperionButton;", "manualEntryButton", "Lcom/disney/wdpro/support/views/HyperionButton;", "errorIconLine", "errorMessageLine", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 {

        @NotNull
        private final FloatLabelTextField confirmationNumberInput;

        @NotNull
        private final TextView errorIconLine;

        @NotNull
        private final TextView errorMessageLine;

        @NotNull
        private final TextView linkMainEntrance;

        @NotNull
        private final HyperionButton manualEntryButton;

        @NotNull
        private final TextView manualEntryIcon;

        @NotNull
        private final TextView manualEntryTitle;

        @NotNull
        private final ConstraintLayout mediaItemInfo;

        @NotNull
        private final RecyclerView mediaItemsList;

        @NotNull
        private final FloatLabelTextField nameInput;
        final /* synthetic */ e this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.park.adapters.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ1\u0010\u000f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\n¨\u0006\u0010"}, d2 = {"com/disney/wdpro/park/adapters/e$a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "before", "onTextChanged", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class C0003a implements TextWatcher {
            final /* synthetic */ ManualLinkTabModule.TextEntry $confirmationNumberTextEntry;
            final /* synthetic */ ManualLinkTabModule.TextEntry $nameTextEntry;
            final /* synthetic */ e this$1;

            C0003a(ManualLinkTabModule.TextEntry textEntry, e eVar, ManualLinkTabModule.TextEntry textEntry2) {
                this.$confirmationNumberTextEntry = textEntry;
                this.this$1 = eVar;
                this.$nameTextEntry = textEntry2;
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            /* JADX WARN: Code duplicated, block: B:25:0x007e  */
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                boolean z;
                String text;
                String text2 = a.this.confirmationNumberInput.getText();
                if (text2 == null || text2.length() == 0) {
                    z = false;
                } else {
                    int length = a.this.confirmationNumberInput.getText().length();
                    ManualLinkTabModule.TextEntry textEntry = this.$confirmationNumberTextEntry;
                    Integer numValueOf = textEntry != null ? Integer.valueOf(textEntry.getMinRequiredChars()) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (length >= numValueOf.intValue()) {
                        e eVar = this.this$1;
                        String text3 = a.this.confirmationNumberInput.getText();
                        Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                        if (!eVar.f0(text3) || (this.$nameTextEntry != null && ((text = a.this.nameInput.getText()) == null || text.length() == 0 || a.this.nameInput.getText().length() < this.$nameTextEntry.getMinRequiredChars()))) {
                            z = false;
                        } else {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                a.this.manualEntryButton.setEnabled(z);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull e eVar, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = eVar;
            ConstraintLayout constraintLayoutFindViewById = view.findViewById(v6.media_info_item);
            Intrinsics.checkNotNullExpressionValue(constraintLayoutFindViewById, "findViewById(...)");
            ConstraintLayout constraintLayout = constraintLayoutFindViewById;
            this.mediaItemInfo = constraintLayout;
            View viewFindViewById = constraintLayout.findViewById(v6.manualEntryIcon);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.manualEntryIcon = (TextView) viewFindViewById;
            View viewFindViewById2 = constraintLayout.findViewById(v6.manualEntryTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.manualEntryTitle = (TextView) viewFindViewById2;
            RecyclerView recyclerViewFindViewById = constraintLayout.findViewById(v6.media_items_list);
            Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
            this.mediaItemsList = recyclerViewFindViewById;
            FloatLabelTextField floatLabelTextFieldFindViewById = view.findViewById(v6.confirmationNumberInput);
            Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById, "findViewById(...)");
            this.confirmationNumberInput = floatLabelTextFieldFindViewById;
            View viewFindViewById3 = view.findViewById(v6.link_main_entrance);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.linkMainEntrance = (TextView) viewFindViewById3;
            FloatLabelTextField floatLabelTextFieldFindViewById2 = view.findViewById(v6.nameInput);
            Intrinsics.checkNotNullExpressionValue(floatLabelTextFieldFindViewById2, "findViewById(...)");
            this.nameInput = floatLabelTextFieldFindViewById2;
            HyperionButton hyperionButtonFindViewById = view.findViewById(v6.manualEntryButton);
            Intrinsics.checkNotNullExpressionValue(hyperionButtonFindViewById, "findViewById(...)");
            this.manualEntryButton = hyperionButtonFindViewById;
            View viewFindViewById4 = view.findViewById(v6.errorIconLine);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.errorIconLine = (TextView) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(v6.errorMessageLine);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.errorMessageLine = (TextView) viewFindViewById5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(e eVar, ManualLinkTabModule.ManualEntry manualEntry, a aVar, View view) {
            eVar.onClickListener.invoke(manualEntry, CollectionsKt.listOf(new String[]{aVar.confirmationNumberInput.getText().toString(), aVar.nameInput.getText().toString()}));
        }

        public final void g(@NotNull final ManualLinkTabModule.ManualEntry manualEntry) {
            Intrinsics.checkNotNullParameter(manualEntry, "manualEntry");
            Context context = ((RecyclerView.g0) this).itemView.getContext();
            this.manualEntryTitle.setText(manualEntry.getMediaLinkInfo().getTitle());
            String icon = manualEntry.getMediaLinkInfo().getIcon();
            if (icon != null) {
                this.manualEntryIcon.setVisibility(0);
                this.manualEntryIcon.setText(p.c(icon, (String) null, 1, (Object) null));
            } else {
                this.manualEntryIcon.setVisibility(8);
            }
            this.mediaItemsList.setLayoutManager(new LinearLayoutManager(context));
            List items = manualEntry.getMediaLinkInfo().getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            this.mediaItemsList.setAdapter(new f(items));
            String linkString = manualEntry.getMediaLinkInfo().getLinkString();
            if (linkString != null) {
                TextView textView = this.linkMainEntrance;
                SpannableString spannableString = new SpannableString(f0.n(linkString));
                a0.h(spannableString);
                spannableString.setSpan(new ForegroundColorSpan(androidx.core.content.a.getColor(textView.getContext(), s6.link)), 0, spannableString.length(), 0);
                textView.setText(spannableString);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }
            List textEntries = manualEntry.getTextEntries();
            ManualLinkTabModule.TextEntry textEntry = textEntries != null ? (ManualLinkTabModule.TextEntry) CollectionsKt.getOrNull(textEntries, 0) : null;
            List textEntries2 = manualEntry.getTextEntries();
            ManualLinkTabModule.TextEntry textEntry2 = textEntries2 != null ? (ManualLinkTabModule.TextEntry) CollectionsKt.getOrNull(textEntries2, 1) : null;
            this.confirmationNumberInput.getTextView().setTextColor(-16777216);
            Object tag = this.confirmationNumberInput.getTag();
            TextWatcher textWatcher = tag instanceof TextWatcher ? (TextWatcher) tag : null;
            if (textWatcher != null) {
                this.confirmationNumberInput.getEditText().removeTextChangedListener(textWatcher);
                this.nameInput.getEditText().removeTextChangedListener(textWatcher);
            }
            List textEntries3 = manualEntry.getTextEntries();
            if (textEntries3 == null || textEntries3.isEmpty()) {
                this.manualEntryButton.setEnabled(true);
            } else {
                C0003a c0003a = new C0003a(textEntry, this.this$0, textEntry2);
                this.manualEntryButton.setEnabled(false);
                this.confirmationNumberInput.setTag(c0003a);
                this.confirmationNumberInput.getEditText().addTextChangedListener(c0003a);
                this.nameInput.getEditText().addTextChangedListener(c0003a);
            }
            this.confirmationNumberInput.setText("");
            this.nameInput.setText("");
            if (textEntry != null) {
                this.confirmationNumberInput.setVisibility(0);
                this.confirmationNumberInput.setLabel(textEntry.getEntryHintText());
            } else {
                this.confirmationNumberInput.setVisibility(8);
            }
            if (textEntry2 != null) {
                this.nameInput.setVisibility(0);
                this.nameInput.setLabel(textEntry2.getEntryHintText());
            } else {
                this.nameInput.setVisibility(8);
            }
            this.errorMessageLine.setVisibility(8);
            this.errorIconLine.setVisibility(8);
            this.confirmationNumberInput.setBackground(androidx.core.content.a.getDrawable(context, u6.rounded_edittext_gray_border));
            this.nameInput.setBackground(androidx.core.content.a.getDrawable(context, u6.rounded_edittext_gray_border));
            b0.LinkError linkError = this.this$0.errorMessage;
            if (linkError != null) {
                e eVar = this.this$0;
                if (Intrinsics.areEqual(linkError.getManualEntry(), manualEntry) && linkError.getDisplayErrorMessage()) {
                    this.confirmationNumberInput.setText(linkError.getConfirmationNumber());
                    this.nameInput.setText(linkError.getName());
                    this.confirmationNumberInput.getTextView().setTextColor(androidx.core.content.a.getColor(context, s6.hyperion_color_orange_700));
                    this.confirmationNumberInput.setBackground(androidx.core.content.a.getDrawable(context, u6.rounded_edittext_gray_border_bottom_red));
                    this.nameInput.getTextView().setTextColor(androidx.core.content.a.getColor(context, s6.hyperion_color_orange_700));
                    this.nameInput.setBackground(androidx.core.content.a.getDrawable(context, u6.rounded_edittext_gray_border_bottom_red));
                    String message = linkError.getMessage();
                    if (message != null && message.length() != 0) {
                        this.errorMessageLine.setVisibility(0);
                        this.errorMessageLine.setText(linkError.getMessage());
                        SpannableString spannableString2 = new SpannableString(this.errorMessageLine.getText());
                        TextView textView2 = this.errorMessageLine;
                        textView2.setText(a0.f(spannableString2, textView2));
                        try {
                            this.errorMessageLine.setTextColor(Color.parseColor(linkError.getMessageColor()));
                        } catch (Exception unused) {
                        }
                        String strC = p.c(linkError.getErrorIcon(), (String) null, 1, (Object) null);
                        if (strC != null) {
                            try {
                                this.errorIconLine.setTextColor(Color.parseColor(linkError.getErrorIconColor()));
                            } catch (Exception unused2) {
                            }
                            this.errorIconLine.setVisibility(0);
                            this.errorIconLine.setText(strC);
                            l lVar = eVar.glueTextUtil;
                            String string = context.getString(z6.cb_error_accessibility);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            this.errorIconLine.setContentDescription(lVar.c(string));
                        }
                        com.disney.wdpro.support.util.b.u(context).B(this.errorMessageLine);
                    }
                }
            }
            this.manualEntryButton.setText(manualEntry.getCta().getTitle().getText());
            HyperionButton hyperionButton = this.manualEntryButton;
            final e eVar2 = this.this$0;
            hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.adapters.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    e.a.h(eVar2, manualEntry, this, view);
                }
            });
        }
    }

    public e(@NotNull ManualLinkTabModule manualLinkTabModule, @NotNull l lVar, @NotNull Function2<? super ManualLinkTabModule.ManualEntry, ? super List<String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(manualLinkTabModule, "manualEntryModule");
        Intrinsics.checkNotNullParameter(lVar, "glueTextUtil");
        Intrinsics.checkNotNullParameter(function2, "onClickListener");
        this.manualEntryModule = manualLinkTabModule;
        this.glueTextUtil = lVar;
        this.onClickListener = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f0(String str) {
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isLetterOrDigit(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ManualLinkTabModule.ManualEntry manualEntry = (ManualLinkTabModule.ManualEntry) this.manualEntryModule.getManualEntries().get(position);
        Intrinsics.checkNotNull(manualEntry);
        holder.g(manualEntry);
    }

    public int getItemCount() {
        return this.manualEntryModule.getManualEntries().size();
    }

    @NotNull
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(x6.manual_entry_item, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new a(this, viewInflate);
    }

    public final void i0(@NotNull b0.LinkError errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
    }
}
