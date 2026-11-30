package com.disney.wdpro.ticketsandpasses.linking.ui.views;

import android.content.Context;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import com.disney.wdpro.ticket_sales_managers.models.ViewType;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.linking.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ticketsandpasses/linking/ui/views/HyperionFloatLabelTextField;", "Lcom/disney/wdpro/ticketsandpasses/linking/ui/views/HyperionAbstractFloatLabelTextField;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "addAlphanumericFilter", "()V", "initialize", "Lcom/disney/wdpro/support/accessibility/d;", "builder", "appendAccessibilityTextAtTheBeginning", "(Lcom/disney/wdpro/support/accessibility/d;)V", "tickets-and-passes-linking_release"}, k = 1, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
public class HyperionFloatLabelTextField extends HyperionAbstractFloatLabelTextField {

    @Metadata(k = 3, mv = {TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, TicketsAndPassesConstants.APUPGRADES_REQUEST_CODE, ViewType.PARTY_MEMBER}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HyperionAbstractFloatLabelTextField.DataType.values().length];
            try {
                iArr[HyperionAbstractFloatLabelTextField.DataType.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HyperionAbstractFloatLabelTextField.DataType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HyperionAbstractFloatLabelTextField.DataType.ALPHANUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[HyperionAbstractFloatLabelTextField.DataType.NUMERIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[HyperionAbstractFloatLabelTextField.DataType.PASSWORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HyperionFloatLabelTextField(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private final void addAlphanumericFilter() {
        getEditText().setFilters(new InputFilter[]{new com.disney.wdpro.support.input.filter.b()});
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.views.HyperionAbstractFloatLabelTextField
    protected void appendAccessibilityTextAtTheBeginning(@Nullable com.disney.wdpro.support.accessibility.d builder) {
        super.appendAccessibilityTextAtTheBeginning(builder);
        Intrinsics.checkNotNull(builder);
        builder.a(R.string.accessibility_float_label_text_field);
    }

    @Override // com.disney.wdpro.ticketsandpasses.linking.ui.views.HyperionAbstractFloatLabelTextField
    protected void initialize() {
        super.initialize();
        HyperionAbstractFloatLabelTextField.DataType dataType = getDataType();
        int i = dataType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dataType.ordinal()];
        if (i == 1) {
            getEditText().setInputType(540673);
            return;
        }
        if (i == 2) {
            getEditText().setInputType(16385);
            return;
        }
        if (i == 3) {
            getEditText().setInputType(540672);
            addAlphanumericFilter();
        } else if (i == 4) {
            getEditText().setInputType(2);
        } else {
            if (i != 5) {
                return;
            }
            getEditText().setInputType(129);
            getEditText().setTransformationMethod(new PasswordTransformationMethod());
        }
    }
}
