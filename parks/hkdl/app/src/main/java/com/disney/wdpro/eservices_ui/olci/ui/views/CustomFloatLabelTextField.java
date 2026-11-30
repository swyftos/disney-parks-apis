package com.disney.wdpro.eservices_ui.olci.ui.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import k70.d;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class CustomFloatLabelTextField extends FloatLabelTextField {
    String contentDescription;

    class a extends View.AccessibilityDelegate {
        final /* synthetic */ Context val$context;

        a(Context context) {
            this.val$context = context;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            if (accessibilityEvent.getEventType() == 1) {
                CustomFloatLabelTextField.this.enableInnerElementsAccessibility(true);
            }
            view.setContentDescription(new d(this.val$context).e(CustomFloatLabelTextField.this.contentDescription).toString());
        }
    }

    public CustomFloatLabelTextField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ((AbstractFloatLabelTextField) this).closeButtonView.setOnClickListener(new View.OnClickListener() { // from class: ds.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.k(view);
            }
        });
        ((AbstractFloatLabelTextField) this).editText.setAccessibilityDelegate(new a(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view) {
        if (((AbstractFloatLabelTextField) this).isClearButtonEnable) {
            clear();
            showClearButton(false);
            enableInnerElementsAccessibility(true);
        }
    }

    public void j() {
        ((AbstractFloatLabelTextField) this).closeButtonView.performClick();
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
    }
}
