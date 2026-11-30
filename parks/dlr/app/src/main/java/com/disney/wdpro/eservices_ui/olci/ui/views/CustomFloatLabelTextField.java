package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class CustomFloatLabelTextField extends FloatLabelTextField {
    String contentDescription;

    public CustomFloatLabelTextField(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ((AbstractFloatLabelTextField) this).closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$new$0(view);
            }
        });
        ((AbstractFloatLabelTextField) this).editText.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.disney.wdpro.eservices_ui.olci.ui.views.CustomFloatLabelTextField.1
            @Override // android.view.View.AccessibilityDelegate
            public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                super.onPopulateAccessibilityEvent(view, accessibilityEvent);
                if (accessibilityEvent.getEventType() == 1) {
                    CustomFloatLabelTextField.this.enableInnerElementsAccessibility(true);
                }
                view.setContentDescription(new com.disney.wdpro.support.accessibility.d(context).f(CustomFloatLabelTextField.this.contentDescription).toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view) {
        if (((AbstractFloatLabelTextField) this).isClearButtonEnable) {
            clear();
            showClearButton(false);
            enableInnerElementsAccessibility(true);
        }
    }

    public void clearText() {
        ((AbstractFloatLabelTextField) this).closeButtonView.performClick();
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }
}
