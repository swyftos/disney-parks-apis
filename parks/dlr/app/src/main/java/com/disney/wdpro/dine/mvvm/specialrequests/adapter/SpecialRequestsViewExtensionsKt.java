package com.disney.wdpro.dine.mvvm.specialrequests.adapter;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TableLayout;
import android.widget.TableRow;
import androidx.core.widget.i;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.dine.mvvm.booking.confirm.review.resource.BookingConfirmResourceWrapper;
import com.disney.wdpro.dine.mvvm.common.model.CheckBoxExtensionsKt;
import com.disney.wdpro.dine.mvvm.common.model.ContextUtils;
import com.disney.wdpro.dine.mvvm.common.model.StringExtensionsKt;
import com.disney.wdpro.dine.ui.R;
import com.disney.wdpro.dine.util.DineConstants;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a[\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00010\r¨\u0006\u0011"}, d2 = {"buildSpecialRequestTableLayout", "", "Landroid/widget/TableLayout;", "selectedCalendar", "Ljava/util/Calendar;", "specialRequestList", "", "Lcom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestSelectionModel;", "rowMarginBottom", "", "confirmResourceWrapper", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/review/resource/BookingConfirmResourceWrapper;", "onCheckedChangeListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "changedModel", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpecialRequestsViewExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialRequestsViewExtensions.kt\ncom/disney/wdpro/dine/mvvm/specialrequests/adapter/SpecialRequestsViewExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,102:1\n1#2:103\n*E\n"})
public final class SpecialRequestsViewExtensionsKt {
    public static final void buildSpecialRequestTableLayout(@NotNull TableLayout tableLayout, @Nullable Calendar calendar, @NotNull List<SpecialRequestSelectionModel> list, int i, @Nullable BookingConfirmResourceWrapper bookingConfirmResourceWrapper, @NotNull final Function1<? super SpecialRequestSelectionModel, Unit> function1) {
        String name;
        String name2;
        Intrinsics.checkNotNullParameter(tableLayout, "<this>");
        Intrinsics.checkNotNullParameter(list, "specialRequestList");
        Intrinsics.checkNotNullParameter(function1, "onCheckedChangeListener");
        tableLayout.removeAllViews();
        List<SpecialRequestSelectionModel> list2 = list;
        if (com.disney.wdpro.commons.utils.d.a(list2)) {
            return;
        }
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, 1.0f);
        TableRow tableRow = new TableRow(tableLayout.getContext());
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            final SpecialRequestSelectionModel specialRequestSelectionModel = list.get(i2);
            String name3 = specialRequestSelectionModel.getName();
            CharSequence spannableColoredText = "";
            if (name3 != null && StringsKt.contains((CharSequence) name3, (CharSequence) DineConstants.SIGN_LANGUAGE, true) && bookingConfirmResourceWrapper != null) {
                spannableColoredText = StringExtensionsKt.getSpannableColoredText(bookingConfirmResourceWrapper.getSignLanguageAccessibilityInfo(), R.color.sb_native_blue, tableLayout.getContext());
            }
            CheckBox checkBox = new CheckBox(tableLayout.getContext());
            checkBox.setText(TextUtils.concat(specialRequestSelectionModel.getName(), spannableColoredText));
            checkBox.setLayoutParams(layoutParams);
            checkBox.setChecked(specialRequestSelectionModel.isSelected() || (specialRequestSelectionModel.isPreSelected() && (name2 = specialRequestSelectionModel.getName()) != null && StringsKt.contains((CharSequence) name2, (CharSequence) DineConstants.WHEELCHAIR_ACCESSIBILITY, true)));
            checkBox.setEnabled((specialRequestSelectionModel.isDinnerShow() && ((name = specialRequestSelectionModel.getName()) == null || StringsKt.contains((CharSequence) name, (CharSequence) DineConstants.WHEELCHAIR_ACCESSIBILITY, true))) ? false : true);
            i.n(checkBox, R.style.sb_B2N);
            if (checkBox.isEnabled()) {
                checkBox.setTextColor(androidx.core.content.a.getColor(checkBox.getContext(), R.color.sb_native_blue));
            } else {
                checkBox.setTextColor(androidx.core.content.a.getColor(checkBox.getContext(), R.color.h_grey));
            }
            checkBox.setTypeface(com.disney.wdpro.support.font.a.e(checkBox.getContext()));
            checkBox.setButtonDrawable(R.drawable.ic_dine_checkbox_square_with_only_right_padding);
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.dine.mvvm.specialrequests.adapter.g
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    SpecialRequestsViewExtensionsKt.buildSpecialRequestTableLayout$lambda$1$0(specialRequestSelectionModel, function1, compoundButton, z);
                }
            });
            String name4 = specialRequestSelectionModel.getName();
            if (name4 != null) {
                if (!StringsKt.contains((CharSequence) name4, (CharSequence) DineConstants.SIGN_LANGUAGE, true) || bookingConfirmResourceWrapper == null) {
                    checkBox.setGravity(8388627);
                    Context context = checkBox.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    checkBox.setPadding(ContextUtils.getDimensionPixelSize(context, R.dimen.margin_medium), 0, 0, 0);
                } else {
                    checkBox.setEnabled(calendar != null && com.disney.wdpro.support.calendar.d.a(Calendar.getInstance(), calendar) >= 14);
                    SpannableString spannableColoredText2 = StringExtensionsKt.getSpannableColoredText(bookingConfirmResourceWrapper.getSignLanguageAccessibilityInfo(), R.color.sb_native_blue, checkBox.getContext());
                    checkBox.setText(checkBox.isEnabled() ? TextUtils.concat(StringExtensionsKt.getSpannableColoredText(name4, R.color.sb_native_blue, checkBox.getContext()), spannableColoredText2) : TextUtils.concat(StringExtensionsKt.getSpannableColoredText(name4, R.color.h_grey, checkBox.getContext()), spannableColoredText2));
                    checkBox.setGravity(48);
                    Context context2 = checkBox.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int dimensionPixelSize = ContextUtils.getDimensionPixelSize(context2, R.dimen.margin_medium);
                    Context context3 = checkBox.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    checkBox.setPadding(dimensionPixelSize, 0, 0, ContextUtils.getDimensionPixelSize(context3, R.dimen.margin_medium));
                }
            }
            Context context4 = checkBox.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            checkBox.setLineSpacing(ContextUtils.getDimensionPixelSize(context4, R.dimen.margin_medium), 1.0f);
            CheckBoxExtensionsKt.applyDisneyStyle(checkBox);
            if (spannableColoredText == null || spannableColoredText.length() == 0) {
                tableRow.addView(checkBox);
            } else {
                tableLayout.addView(checkBox);
            }
            TableLayout.LayoutParams layoutParams2 = new TableLayout.LayoutParams(-2, -2);
            Context context5 = tableLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            layoutParams2.setMargins(0, 0, 0, ContextUtils.getDimensionPixelSize(context5, i));
            tableLayout.addView(tableRow, layoutParams2);
            tableRow = new TableRow(tableLayout.getContext());
        }
    }

    public static /* synthetic */ void buildSpecialRequestTableLayout$default(TableLayout tableLayout, Calendar calendar, List list, int i, BookingConfirmResourceWrapper bookingConfirmResourceWrapper, Function1 function1, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = R.dimen.zero_dimen;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            bookingConfirmResourceWrapper = null;
        }
        buildSpecialRequestTableLayout(tableLayout, calendar, list, i3, bookingConfirmResourceWrapper, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSpecialRequestTableLayout$lambda$1$0(SpecialRequestSelectionModel specialRequestSelectionModel, Function1 function1, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
        specialRequestSelectionModel.setSelected(z);
        function1.invoke(specialRequestSelectionModel);
    }
}
